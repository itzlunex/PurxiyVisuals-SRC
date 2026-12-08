package dev.purxiy.hud;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.loader.fabric.FabricProfile;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3928;
import net.minecraft.class_9779;
import javax.annotation.Nullable;

public final class HudHUDAlreadyOwned {
   public static final float GAP = 3.0F;
   private static final float PIN_FLIGHT = 0.5F;
   private static final List<HudElement> ELEMENTS = new ArrayList<>();
   private static final List<HudColumn2> GROUPS = new ArrayList<>();
   private static final Map<String, HudElement> BY_ID = new HashMap<>();
   private static final Set<HudElement> CLAIMED = new HashSet<>();
   private static final HudHelper_W CONTEXT = new HudHelper_W();
   private static final HudHelper_R VANILLA = new HudHelper_R();
   private static long laidOutFrame = -1L;
   private static long drawnFrame = -1L;

   private HudHUDAlreadyOwned() {
   }

   public static void registerElements(Consumer<SettingGroup> registry) {
      throw new UnsupportedOperationException("Payloads register their own HUD elements");
   }

   public static List<HudElement> elements() {
      return ELEMENTS;
   }

   static List<HudColumn2> groups() {
      return GROUPS;
   }

   public static boolean layout(dev.purxiy.core.setting.Setting<?> setting) {
      for (HudElement element : ELEMENTS) {
         if (setting != element.posX && setting != element.posY && setting != element.placed) {
            if (!(element instanceof HudColumn2 group) || setting != group.members && setting != group.axis && setting != group.size) {
               continue;
            }

            return true;
         }

         return true;
      }

      return false;
   }

   @Nullable
   static HudColumn2 freeGroup() {
      for (HudColumn2 group : GROUPS) {
         if (group.free()) {
            return group;
         }
      }

      return null;
   }

   public static void init() {
   }

   private static boolean shouldRender() {
      class_310 mc = class_310.method_1551();
      if (MixinListener_YN.active()) {
         return false;
      } else {
         return HudColumn.previewing() ? true : mc.field_1687 != null && mc.field_1724 != null && !mc.field_1690.field_1842 && !(mc.field_1755 instanceof class_3928);
      }
   }

   public static void extract(class_332 graphics, class_9779 delta) {
      if (shouldRender()) {
         HudHelper_W ctx = layout();
         if (!(HudColumn.hudShown() < 0.5F)) {
            float k = dev.purxiy.gfx.GfxPurxiyHUD.get().hudToGui();

            for (HudElement element : ELEMENTS) {
               if (element.laidOut && !(element.presence.value() < 0.85F)) {
                  float s = element.renderScale.value();
                  VANILLA.begin(graphics, element.renderX.value() * k, element.renderY.value() * k, s * k);

                  try {
                     element.renderVanilla(VANILLA, ctx);
                  } finally {
                     VANILLA.end();
                  }
               }
            }
         }
      }
   }

   public static void renderLayer() {
      if (drawnFrame != dev.purxiy.gfx.GfxPurxiyHUD.get().frame()) {
         drawnFrame = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
         dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
         renderer.setHudScale(dev.purxiy.loader.fabric.bridge.RenderBridge.hudLook().scale());
         if (shouldRender()) {
            HudHelper_W ctx = layout();
            dev.purxiy.gfx.GfxAlphaDepth c = renderer.hudCanvas();
            HudColumn.renderBackdrop(c, ctx);
            float shown = HudColumn.hudShown();
            if (shown > 0.005F) {
               c.pushAlpha(shown);
               HudElement dragged = HudColumn.dragged();

               for (HudElement element : ELEMENTS) {
                  if (element != dragged && element.group == null) {
                     drawUnit(c, element, ctx);
                  }
               }

               if (dragged != null) {
                  drawUnit(c, dragged, ctx);
               }

               c.popAlpha();
            }
         }
      }
   }

   private static void drawUnit(dev.purxiy.gfx.GfxAlphaDepth c, HudElement element, HudHelper_W ctx) {
      float ghost = HudColumn.ghost(element);
      c.pushAlpha(ghost);
      draw(c, element, ctx);
      if (element instanceof HudColumn2 group) {
         for (HudElement member : group.list) {
            float away = Math.abs(member.dockX.value()) + Math.abs(member.dockY.value());
            c.pushAlpha(1.0F - 0.55F * Math.min(1.0F, away / 24.0F));
            draw(c, member, ctx);
            c.popAlpha();
         }
      }

      c.popAlpha();
   }

   private static void draw(dev.purxiy.gfx.GfxAlphaDepth c, HudElement element, HudHelper_W ctx) {
      float p = element.presence.value();
      if (element.laidOut && !(p <= 0.005F)) {
         float s = element.renderScale.value();
         float w = element.width;
         float h = element.height;
         c.push();
         c.translate(element.renderX.value() + w * s / 2.0F, element.renderY.value() + h * s / 2.0F);
         c.scale(s * (0.92F + 0.08F * Math.min(1.0F, p)));
         c.translate(-w / 2.0F, -h / 2.0F);
         c.pushAlpha(Math.min(1.0F, p));
         element.render(c, ctx);
         c.popAlpha();
         c.pop();
      }
   }

   static HudHelper_W layout() {
      dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
      HudHelper_W ctx = CONTEXT;
      if (laidOutFrame == renderer.frame()) {
         return ctx;
      } else {
         laidOutFrame = renderer.frame();
         class_310 mc = class_310.method_1551();
         dev.purxiy.gfx.GfxAlphaDepth c = renderer.hudCanvas();
         ctx.mc = mc;
         ctx.player = mc.field_1724;
         ctx.level = mc.field_1687;
         ctx.time = renderer.time();
         ctx.dt = renderer.delta();
         ctx.partialTick = mc.method_61966().method_60637(true);
         ctx.editing = HudColumn.active();
         ctx.width = c.width();
         ctx.height = c.height();
         HudHelper_C.frame(ctx.dt);
         resolveGroups();

         for (HudElement element : ELEMENTS) {
            if (element instanceof HudColumn2 group && group.list.isEmpty()) {
               group.laidOut = false;
               group.positioned = false;
               group.presence.snap(0.0F);
               continue;
            }

            boolean visible = element.shown() && (ctx.editing || element.hasContent(ctx));
            element.wanted = visible;
            element.updatePresence(visible, ctx.dt);
            if (!visible && element.presence.value() <= 0.005F) {
               element.laidOut = false;
               element.positioned = false;
            } else {
               element.measure(ctx, element.measure);
               element.width = Math.max(1.0F, element.measure[0]);
               element.height = Math.max(1.0F, element.measure[1]);
               if (element.group != null) {
                  element.laidOut = true;
                  element.pinned = false;
               } else {
                  float freeW = ctx.width - 12.0F - element.screenWidth();
                  float freeH = ctx.height - 12.0F - element.screenHeight();
                  element.x = 6.0F + (freeW > 0.0F ? element.posX.floatValue() * freeW : freeW / 2.0F);
                  element.y = 6.0F + (freeH > 0.0F ? element.posY.floatValue() * freeH : freeH / 2.0F);
                  element.laidOut = true;
                  boolean was = element.pinned;
                  element.pinned = element.pin(ctx, element.pin);
                  if (element.pinned) {
                     element.x = element.pin[0];
                     element.y = element.pin[1];
                     element.pinScale = element.pin[2];
                     if (!was && element.positioned) {
                        element.pinFromX = element.renderX.value();
                        element.pinFromY = element.renderY.value();
                        element.pinFromScale = element.renderScale.value();
                        element.pinFlight = 0.0F;
                     }
                  }
               }
            }
         }

         flowUnplaced(ctx);

         for (HudElement element : ELEMENTS) {
            if (element.laidOut && element.group == null) {
               element.dockedTo = null;
               if (element.pinned) {
                  follow(element, ctx.dt);
               } else if (!element.positioned) {
                  element.renderX.snap(element.x);
                  element.renderY.snap(element.y);
                  element.renderScale.snap(element.scale());
                  element.positioned = true;
               } else {
                  element.renderX.target(element.x).update(ctx.dt);
                  element.renderY.target(element.y).update(ctx.dt);
                  element.renderScale.target(element.scale()).update(ctx.dt);
               }
            }
         }

         for (HudColumn2 group : GROUPS) {
            if (group.laidOut) {
               group.placeMembers(ctx);
            }
         }

         return ctx;
      }
   }

   private static void resolveGroups() {
      CLAIMED.clear();

      for (HudElement element : ELEMENTS) {
         element.group = null;
      }

      for (HudColumn2 group : GROUPS) {
         group.resolve(BY_ID, CLAIMED);

         for (HudElement member : group.list) {
            member.group = group;
         }
      }
   }

   private static void follow(HudElement element, float dt) {
      float x = element.x;
      float y = element.y;
      float s = element.pinScale;
      if (!element.positioned) {
         element.pinFlight = 1.0F;
         element.positioned = true;
      }

      if (element.pinFlight < 1.0F) {
         element.pinFlight = Math.min(1.0F, element.pinFlight + dev.purxiy.core.asset.AssetMode.MENU.dt(dt) / 0.5F);
         float k = AssetListener_U.STANDARD.apply(element.pinFlight);
         x = element.pinFromX + (x - element.pinFromX) * k;
         y = element.pinFromY + (y - element.pinFromY) * k;
         s = element.pinFromScale + (s - element.pinFromScale) * k;
      }

      element.renderX.snap(x);
      element.renderY.snap(y);
      element.renderScale.snap(s);
   }

   private static void flowUnplaced(HudHelper_W ctx) {
      for (int i = 0; i < ELEMENTS.size(); i++) {
         HudElement element = ELEMENTS.get(i);
         if (element.arranged() && !element.placed.enabled()) {
            boolean up = element.y + element.screenHeight() / 2.0F > ctx.height / 2.0F;

            for (int pass = 0; pass < ELEMENTS.size(); pass++) {
               boolean moved = false;

               for (int j = 0; j < ELEMENTS.size(); j++) {
                  HudElement other = ELEMENTS.get(j);
                  if (j != i
                     && (j < i || other.placed.enabled())
                     && other.arranged()
                     && other.presence.value() > 0.05F
                     && overlaps(element, element.x, element.y, other, 3.0F)) {
                     element.y = up ? other.y - element.screenHeight() - 3.0F : other.y + other.screenHeight() + 3.0F;
                     moved = true;
                  }
               }

               if (!moved) {
                  break;
               }
            }

            element.y = Math.max(6.0F, Math.min(ctx.height - 6.0F - element.screenHeight(), element.y));
         }
      }
   }

   static boolean overlaps(HudElement a, float ax, float ay, HudElement b, float gap) {
      return ax < b.x + b.screenWidth() + gap && ax + a.screenWidth() + gap > b.x && ay < b.y + b.screenHeight() + gap && ay + a.screenHeight() + gap > b.y;
   }

   public static void invalidate() {
      laidOutFrame = -1L;
      drawnFrame = -1L;
   }

   public static AutoCloseable install(HudElement element) {
      if (BY_ID.putIfAbsent(element.id(), element) != null) {
         throw new IllegalStateException("HUD already owned");
      } else {
         if (GROUPS.isEmpty()) {
            for (int i = 1; i <= 8; i++) {
               HudColumn2 g = new HudColumn2(i);
               GROUPS.add(g);
               ELEMENTS.add(g);
            }

            FabricProfile.loadGroups();
         }

         ELEMENTS.add(ELEMENTS.size() - GROUPS.size(), element);
         invalidate();
         return () -> {
            HudColumn.releaseOwnedState();
            ELEMENTS.remove(element);
            BY_ID.remove(element.id(), element);
            CLAIMED.clear();

            for (HudColumn2 group : GROUPS) {
               group.list.remove(element);
            }

            element.group = null;
            element.dockedTo = null;
            invalidate();
            CONTEXT.mc = null;
            CONTEXT.level = null;
            CONTEXT.player = null;
         };
      }
   }

   public static void persist() {
      for (HudElement element : List.copyOf(ELEMENTS)) {
         if (!(element instanceof HudColumn2)) {
            FabricProfile.persistHud(element);
         }
      }

      FabricProfile.saveGroups(GROUPS);
   }

   public static List<HudElement> parts(String owner) {
      return ELEMENTS.stream().filter(e -> !(e instanceof HudColumn2) && e.settingsModule().id().equals(owner)).toList();
   }

   public static boolean applyValues(String owner, Map<String, String> values) {
      boolean applied = false;

      for (HudElement element : parts(owner)) {
         for (dev.purxiy.core.setting.Setting<?> setting : element.settingsModule().settings()) {
            if (values.containsKey(setting.id())) {
               FabricProfile.loadValue(setting, values.get(setting.id()));
            }
         }

         applied = true;
      }

      invalidate();
      return applied;
   }
}
