package dev.purxiy.hud;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.core.math.MathHelper_L;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.fabric.FabricProfile;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11876;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import javax.annotation.Nullable;

public final class HudColumn {
   private static final float SNAP = 6.0F;
   private static final float DRAG_THRESHOLD = 2.0F;
   private static final long DOUBLE_CLICK = 300L;
   private static final float LABEL_H = 18.0F;
   private static final float HINT_H = 16.0F;
   private static final float SEAM_REACH = 5.0F;
   private static final float LINK_GAP = 14.0F;
   private static final float SEAM_H = 18.0F;
   private static boolean inChat;
   private static boolean inScreen;
   @Nullable
   private static class_437 host;
   @Nullable
   private static HudElement hovered;
   @Nullable
   private static HudElement hoveredMember;
   @Nullable
   private static HudElement dragging;
   @Nullable
   private static HudElement pressed;
   private static float grabX;
   private static float grabY;
   private static float downX;
   private static float downY;
   private static boolean moved;
   private static List<HudColumn.b> guides = new ArrayList<>();
   private static float guideFade = -10.0F;
   @Nullable
   private static HudElement scaled;
   private static float scaledAt = -10.0F;
   @Nullable
   private static HudElement lastClicked;
   private static long lastClickTime;
   private static float lastHoverAt = -10.0F;
   private static final dev.purxiy.core.asset.AssetHelper_O APPEAR = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static final Map<HudElement, dev.purxiy.core.asset.AssetHelper_O> HIGHLIGHT = new HashMap<>();
   @Nullable
   private static HudElement flashed;
   private static float flashedAt = -10.0F;
   @Nullable
   private static HudElement settle;
   @Nullable
   private static HudElement mergeTarget;
   private static int mergeIndex;
   private static boolean mergeRow;
   private static final dev.purxiy.core.asset.AssetHelper_O MERGE = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O CARET_X = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 520.0F, 46.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O CARET_Y = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 520.0F, 46.0F);
   @Nullable
   private static HudElement caretFor;
   @Nullable
   private static HudColumn.f seam;
   @Nullable
   private static HudColumn.f shownSeam;
   private static final dev.purxiy.core.asset.AssetHelper_O SEAM_ALPHA = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static float seamSince = -10.0F;
   @Nullable
   private static HudElement labelFor;
   @Nullable
   private static HudElement labelMember;
   private static float labelX;
   private static float labelY;
   private static float labelSwitchedAt = -10.0F;
   private static int labelSide = 1;
   private static int labelPlace = 1;
   private static int labelChoice;
   private static final float[] LABEL = new float[4];
   private static final float[] GEAR = new float[4];
   private static final dev.purxiy.core.asset.AssetHelper_O GEAR_HOVER = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O LABEL_ALPHA = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O LABEL_DX = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 600.0F, 49.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O LABEL_DY = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 600.0F, 49.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O LABEL_W = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 600.0F, 49.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O SIZE_POP = dev.purxiy.core.asset.AssetHelper_O.bouncy(0.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O HINT_Y = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 32.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O HINT_FADE = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static final dev.purxiy.core.asset.AssetHelper_O HINT_W = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 41.0F);
   private static String hint = "";
   private static String previousHint = "";
   private static float hintChangedAt = -10.0F;
   static final HudMergedGroup POPOVER = new HudMergedGroup();
   static final HudLayoutGrid OVERVIEW = new HudLayoutGrid();
   private static float devX = Float.NaN;
   private static float devY = Float.NaN;

   private HudColumn() {
   }

   public static boolean active() {
      return inChat || inScreen;
   }

   public static boolean previewing() {
      return inScreen;
   }

   @Nullable
   public static HudElement dragged() {
      return dragging;
   }

   public static float hudShown() {
      return OVERVIEW.hudShown();
   }

   static float ghost(HudElement element) {
      return element == dragging && MERGE.value() > 0.005F ? 1.0F - 0.45F * MERGE.value() : 1.0F;
   }

   static void beginChat(class_437 screen) {
      begin();
      inChat = true;
      host = screen;
   }

   static void endChat() {
      inChat = false;
      finish();
   }

   static void beginScreen(class_437 screen) {
      begin();
      inScreen = true;
      host = screen;
   }

   static void endScreen() {
      inScreen = false;
      finish();
   }

   private static void begin() {
      if (!active()) {
         APPEAR.snap(0.0F);
      }
   }

   public static void releaseOwnedState() {
      finish();
      HIGHLIGHT.clear();
      scaled = null;
      lastClicked = null;
      flashed = null;
      settle = null;
      caretFor = null;
      labelFor = null;
      labelMember = null;
      host = null;
   }

   private static void finish() {
      if (pressed != null) {
         pressed.pointerUp(Float.NaN, Float.NaN);
         pressed = null;
      }

      dragging = null;
      mergeTarget = null;
      MERGE.snap(0.0F);
      guides = new ArrayList<>();
      hovered = null;
      hoveredMember = null;
      seam = null;
      shownSeam = null;
      SEAM_ALPHA.snap(0.0F);
      POPOVER.reset();
      OVERVIEW.reset();
      MathHelper_L.save();
   }

   private static FabricProfile.v settings() {
      return dev.purxiy.core.module.ModuleRegistry.HUD;
   }

   public static boolean mouseClicked(float mx, float my, int button) {
      if (!active()) {
         return false;
      } else {
         if (POPOVER.visible()) {
            if (POPOVER.mouseDown(mx, my, button)) {
               return true;
            }

            if (POPOVER.active()) {
               HudElement other = button == 1 ? unitOrMemberAt(mx, my) : null;
               if (other != null && !OVERVIEW.active()) {
                  POPOVER.open(other);
               } else {
                  POPOVER.close();
               }

               return true;
            }
         }

         if (OVERVIEW.visible()) {
            if (!OVERVIEW.mouseDown(mx, my, button) && OVERVIEW.active()) {
               OVERVIEW.close();
            }

            return true;
         } else if (button == 0 && seamClick(mx, my)) {
            return true;
         } else if (labelClick(mx, my, button)) {
            return true;
         } else {
            HudElement target = elementAt(mx, my);
            if (target == null) {
               if (button == 1) {
                  OVERVIEW.open(mx, my);
                  return true;
               } else {
                  return false;
               }
            } else {
               HudElement member = memberAt(target, mx, my);
               HudElement touched = member != null ? member : target;
               if (button == 0 && touched.pointerDown(touched.localX(mx), touched.localY(my), button)) {
                  pressed = touched;
                  return true;
               } else if (button == 1) {
                  POPOVER.open(touched);
                  return true;
               } else if (button != 0) {
                  return false;
               } else {
                  long now = System.currentTimeMillis();
                  if (lastClicked == target && now - lastClickTime < 300L) {
                     lastClicked = null;
                     centre(target);
                     return true;
                  } else {
                     lastClicked = target;
                     lastClickTime = now;
                     guides = new ArrayList<>();
                     dragging = target;
                     grabX = mx - target.x;
                     grabY = my - target.y;
                     downX = mx;
                     downY = my;
                     moved = false;
                     mergeTarget = null;
                     SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK, 1.05F, 0.8F);
                     return true;
                  }
               }
            }
         }
      }
   }

   public static boolean mouseDragged(float mx, float my) {
      if (POPOVER.dragging()) {
         POPOVER.mouseDrag(mx, my);
         return true;
      } else if (pressed != null) {
         pressed.pointerDrag(pressed.localX(mx), pressed.localY(my));
         return true;
      } else {
         HudElement element = dragging;
         if (element == null) {
            return false;
         } else if (!moved && Math.hypot((double)(mx - downX), (double)(my - downY)) < 2.0) {
            return true;
         } else {
            moved = true;
            element.placed.set(Boolean.valueOf(true));
            HudElement before = mergeTarget;
            findMerge(element, mx, my);
            if (mergeTarget != null) {
               HudHelper_W ctx = HudHUDAlreadyOwned.layout();
               float tx = clamp(mx - grabX, 6.0F, ctx.width - 6.0F - element.screenWidth());
               float ty = clamp(my - grabY, 6.0F, ctx.height - 6.0F - element.screenHeight());
               element.moveTo(tx, ty, ctx.width, ctx.height);
               guides = new ArrayList<>();
               if (before != mergeTarget) {
                  SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.ORBIT_TICK, 1.25F, 0.7F);
               }
            } else {
               place(element, mx - grabX, my - grabY, true);
            }

            return true;
         }
      }
   }

   public static boolean mouseReleased(float mx, float my) {
      POPOVER.mouseUp();
      OVERVIEW.mouseUp();
      if (pressed != null) {
         HudElement element = pressed;
         pressed = null;
         element.pointerUp(element.localX(mx), element.localY(my));
         return true;
      } else {
         HudElement element = dragging;
         if (element == null) {
            return false;
         } else {
            dragging = null;
            guides = new ArrayList<>();
            HudElement target = mergeTarget;
            mergeTarget = null;
            if (moved && target != null) {
               merge(element, target, mergeIndex, mergeRow);
            } else if (moved) {
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB, 0.95F);
            }

            return true;
         }
      }
   }

   public static boolean mouseScrolled(float mx, float my, double amount) {
      if (!active() || amount == 0.0) {
         return false;
      } else if (!POPOVER.visible() && !OVERVIEW.visible()) {
         HudElement target = dragging != null ? dragging : elementAt(mx, my);
         if (target == null) {
            return false;
         } else {
            HudElement member = dragging == null ? memberAt(target, mx, my) : null;
            HudElement touched = member != null ? member : target;
            if (dragging == null && touched.pointerScroll(touched.localX(mx), touched.localY(my), amount)) {
               return true;
            } else {
               rescale(target, amount > 0.0 ? 1 : -1);
               return true;
            }
         }
      } else {
         if (!POPOVER.scroll(mx, my, amount)) {
            OVERVIEW.scroll(mx, my, amount);
         }

         return true;
      }
   }

   public static boolean keyPressed(int key) {
      if (!active() || key != 256) {
         return false;
      } else if (POPOVER.active()) {
         POPOVER.close();
         return true;
      } else if (OVERVIEW.active()) {
         OVERVIEW.close();
         return true;
      } else {
         return false;
      }
   }

   @Nullable
   private static HudElement elementAt(float mx, float my) {
      return elementAt(mx, my, null);
   }

   @Nullable
   private static HudElement elementAt(float mx, float my, @Nullable HudElement except) {
      List<HudElement> elements = HudHUDAlreadyOwned.elements();

      for (int i = elements.size() - 1; i >= 0; i--) {
         HudElement element = elements.get(i);
         if (element != except
            && element.arranged()
            && !(element.presence.value() < 0.5F)
            && mx >= element.x - 3.0F
            && mx <= element.x + element.screenWidth() + 3.0F
            && my >= element.y - 3.0F
            && my <= element.y + element.screenHeight() + 3.0F) {
            return element;
         }
      }

      return null;
   }

   @Nullable
   private static HudElement memberAt(@Nullable HudElement unit, float mx, float my) {
      if (unit instanceof HudColumn2 group) {
         float[] r = new float[4];
         HudElement best = null;
         float bestDistance = Float.MAX_VALUE;

         for (int i = 0; i < group.list.size(); i++) {
            HudElement member = group.list.get(i);
            if (member.laidOut && !(member.presence.value() < 0.3F)) {
               group.slotRect(i, r);
               float along = group.row() ? mx : my;
               float from = group.row() ? r[0] : r[1];
               float length = group.row() ? r[2] : r[3];
               float distance = along < from ? from - along : (along > from + length ? along - from - length : 0.0F);
               if (distance < bestDistance) {
                  bestDistance = distance;
                  best = member;
               }
            }
         }

         return best;
      } else {
         return null;
      }
   }

   @Nullable
   private static HudElement unitOrMemberAt(float mx, float my) {
      HudElement unit = elementAt(mx, my);
      HudElement member = memberAt(unit, mx, my);
      return member != null ? member : unit;
   }

   private static void place(HudElement element, float tx, float ty, boolean snap) {
      HudHelper_W ctx = HudHUDAlreadyOwned.layout();
      float w = element.screenWidth();
      float h = element.screenHeight();
      float maxX = ctx.width - 6.0F - w;
      float maxY = ctx.height - 6.0F - h;
      tx = clamp(tx, 6.0F, maxX);
      ty = clamp(ty, 6.0F, maxY);
      List<HudColumn.b> found = new ArrayList<>();
      if (snap && settings().snap.enabled() && !altDown()) {
         float[] x = snapAxis(element, tx, ty, w, h, true, ctx, found);
         tx = clamp(x[0], 6.0F, maxX);
         float[] y = snapAxis(element, tx, ty, w, h, false, ctx, found);
         ty = clamp(y[0], 6.0F, maxY);
      }

      if (settings().noOverlap.enabled()) {
         float[] resolved = resolve(element, tx, ty, ctx);
         if (resolved == null) {
            return;
         }

         tx = resolved[0];
         ty = resolved[1];
      }

      if (!found.isEmpty() && (guides.isEmpty() || !sameGuides(guides, found))) {
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.ORBIT_TICK, 1.1F, 0.6F);
      }

      guides = found;
      element.moveTo(tx, ty, ctx.width, ctx.height);
   }

   private static boolean altDown() {
      return class_3675.method_15987(class_310.method_1551().method_22683(), 342);
   }

   private static float[] snapAxis(HudElement element, float tx, float ty, float w, float h, boolean vertical, HudHelper_W ctx, List<HudColumn.b> out) {
      float pos = vertical ? tx : ty;
      float size = vertical ? w : h;
      float best = 6.001F;
      float line = 0.0F;
      boolean screenCenter = false;
      HudElement ref = null;
      float center = (vertical ? ctx.width : ctx.height) / 2.0F;
      float d = center - (pos + size / 2.0F);
      if (Math.abs(d) < Math.abs(best)) {
         best = d;
         line = center;
         screenCenter = true;
      }

      for (HudElement other : HudHUDAlreadyOwned.elements()) {
         if (other != element && other.arranged() && !(other.presence.value() < 0.5F)) {
            float o = vertical ? other.x : other.y;
            float os = vertical ? other.screenWidth() : other.screenHeight();
            float[][] pairs = new float[][]{{o, 0.0F}, {o + os / 2.0F, size / 2.0F}, {o + os, size}, {o + os + 3.0F, 0.0F}, {o - 3.0F, size}};

            for (float[] pair : pairs) {
               float delta = pair[0] - (pos + pair[1]);
               if (Math.abs(delta) < Math.abs(best)) {
                  best = delta;
                  line = pair[0];
                  screenCenter = false;
                  ref = other;
               }
            }
         }
      }

      if (Math.abs(best) > 6.0F) {
         return new float[]{pos};
      } else {
         float snapped = pos + best;
         if (screenCenter) {
            out.add(new HudColumn.b(vertical, line, 0.0F, vertical ? ctx.height : ctx.width, true));
         } else if (ref != null) {
            float a = vertical ? Math.min(ty, ref.y) : Math.min(tx, ref.x);
            float b = vertical ? Math.max(ty + h, ref.y + ref.screenHeight()) : Math.max(tx + w, ref.x + ref.screenWidth());
            out.add(new HudColumn.b(vertical, line, a - 8.0F, b + 8.0F, false));
         }

         return new float[]{snapped};
      }
   }

   @Nullable
   private static float[] resolve(HudElement element, float tx, float ty, HudHelper_W ctx) {
      float w = element.screenWidth();
      float h = element.screenHeight();
      float gap = 3.0F;

      for (int iteration = 0; iteration < 8; iteration++) {
         HudElement hit = null;

         for (HudElement other : HudHUDAlreadyOwned.elements()) {
            if (blocks(element, other) && HudHUDAlreadyOwned.overlaps(element, tx, ty, other, gap)) {
               hit = other;
               break;
            }
         }

         if (hit == null) {
            return new float[]{tx, ty};
         }

         float[][] options = new float[][]{
            {hit.x - gap - w, ty}, {hit.x + hit.screenWidth() + gap, ty}, {tx, hit.y - gap - h}, {tx, hit.y + hit.screenHeight() + gap}
         };
         float bestDistance = Float.MAX_VALUE;
         float[] best = null;

         for (float[] option : options) {
            if (!(option[0] < 5.99F) && !(option[0] > ctx.width - 6.0F - w + 0.01F) && !(option[1] < 5.99F) && !(option[1] > ctx.height - 6.0F - h + 0.01F)) {
               float distance = Math.abs(option[0] - tx) + Math.abs(option[1] - ty);
               if (distance < bestDistance) {
                  bestDistance = distance;
                  best = option;
               }
            }
         }

         if (best == null) {
            return null;
         }

         tx = best[0];
         ty = best[1];
      }

      for (HudElement otherx : HudHUDAlreadyOwned.elements()) {
         if (blocks(element, otherx) && HudHUDAlreadyOwned.overlaps(element, tx, ty, otherx, gap)) {
            return null;
         }
      }

      return new float[]{tx, ty};
   }

   private static boolean blocks(HudElement element, HudElement other) {
      if (other != element && other.arranged() && !(other.presence.value() <= 0.5F)) {
         List<HudElement> elements = HudHUDAlreadyOwned.elements();
         return other.placed.enabled() || elements.indexOf(other) < elements.indexOf(element);
      } else {
         return false;
      }
   }

   private static void rescale(HudElement element, int direction) {
      HudHelper_W ctx = HudHUDAlreadyOwned.layout();
      double before = element.size.get();
      double next = (double)Math.round((before + 0.05 * (double)direction) * 20.0) / 20.0;
      next = Math.max(element.size.min(), Math.min(element.size.max(), next));
      if (next == before) {
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY, 1.0F, 0.6F);
      } else {
         float cx = element.x + element.screenWidth() / 2.0F;
         float cy = element.y + element.screenHeight() / 2.0F;
         element.size.set(Double.valueOf(next));
         float tx = clamp(cx - element.screenWidth() / 2.0F, 6.0F, ctx.width - 6.0F - element.screenWidth());
         float ty = clamp(cy - element.screenHeight() / 2.0F, 6.0F, ctx.height - 6.0F - element.screenHeight());
         if (settings().noOverlap.enabled()) {
            float[] resolved = resolve(element, tx, ty, ctx);
            if (resolved == null) {
               element.size.set(Double.valueOf(before));
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY, 1.0F, 0.6F);
               return;
            }

            tx = resolved[0];
            ty = resolved[1];
         }

         element.placed.set(Boolean.valueOf(true));
         element.moveTo(tx, ty, ctx.width, ctx.height);
         scaled = element;
         scaledAt = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
         SIZE_POP.snap(0.0F).impulse(12.0F);
         float t = (float)((next - element.size.min()) / (element.size.max() - element.size.min()));
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SLIDER_TICK, 0.8F + 0.5F * t);
      }
   }

   static void centre(HudElement element) {
      HudHelper_W ctx = HudHUDAlreadyOwned.layout();
      float tx = ctx.width / 2.0F - element.screenWidth() / 2.0F;
      float ty = element.y;
      if (settings().noOverlap.enabled()) {
         float[] resolved = resolve(element, tx, ty, ctx);
         if (resolved == null) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY, 1.0F, 0.6F);
            return;
         }

         tx = resolved[0];
         ty = resolved[1];
      }

      element.placed.set(Boolean.valueOf(true));
      element.moveTo(tx, ty, ctx.width, ctx.height);
      guides = new ArrayList<>(List.of(new HudColumn.b(true, ctx.width / 2.0F, 0.0F, ctx.height, true)));
      guideFade = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
      SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT, 1.0F, 0.7F);
   }

   static void openSettings(SettingGroup module, @Nullable HudElement element, float[] tile) {
      POPOVER.openAt(module, element, null, tile[0], tile[1], tile[2], tile[3]);
   }

   private static boolean canMerge(HudElement a, HudElement b) {
      return a != b && a.mergeable() && b.mergeable() ? a instanceof HudColumn2 || b instanceof HudColumn2 || HudHUDAlreadyOwned.freeGroup() != null : false;
   }

   private static void findMerge(HudElement element, float mx, float my) {
      mergeTarget = null;
      if (!altDown()) {
         HudElement target = elementAt(mx, my, element);
         if (target != null && canMerge(element, target)) {
            if (target instanceof HudColumn2 group) {
               boolean row = group.row();
               float along = row ? mx : my;
               int index = group.list.size();

               for (int i = 0; i < group.list.size(); i++) {
                  HudElement member = group.list.get(i);
                  if (member.laidOut && !(member.presence.value() < 0.3F)) {
                     float center = row ? member.renderX.value() + member.renderWidth() / 2.0F : member.renderY.value() + member.renderHeight() / 2.0F;
                     if (along < center) {
                        index = i;
                        break;
                     }
                  }
               }

               mergeRow = row;
               mergeIndex = index;
            } else {
               float cx = target.renderX.value() + target.renderWidth() / 2.0F;
               float cy = target.renderY.value() + target.renderHeight() / 2.0F;
               float dx = (mx - cx) / Math.max(1.0F, target.renderWidth() / 2.0F);
               float dy = (my - cy) / Math.max(1.0F, target.renderHeight() / 2.0F);
               mergeRow = Math.abs(dx) >= Math.abs(dy) * 0.75F;
               mergeIndex = (mergeRow ? dx : dy) < 0.0F ? 0 : 1;
            }

            mergeTarget = target;
         }
      }
   }

   static void merge(HudElement incoming, HudElement target, int index, boolean row) {
      if (!canMerge(incoming, target)) {
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY, 1.0F, 0.6F);
      } else {
         HudHelper_W ctx = HudHUDAlreadyOwned.layout();
         List<HudElement> moving = (List<HudElement>)(incoming instanceof HudColumn2 from ? new ArrayList<>(from.list) : List.of(incoming));
         List<HudElement> result;
         HudColumn2 into;
         if (target instanceof HudColumn2 group) {
            into = group;
            result = new ArrayList<>(group.list);
            result.addAll(Math.max(0, Math.min(index, result.size())), moving);
            if (incoming instanceof HudColumn2 fromx) {
               fromx.clear();
            }
         } else {
            into = incoming instanceof HudColumn2 fromx ? fromx : HudHUDAlreadyOwned.freeGroup();
            if (into == null) {
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY, 1.0F, 0.6F);
               return;
            }

            result = new ArrayList<>();
            if (index == 0) {
               result.addAll(moving);
               result.add(target);
            } else {
               result.add(target);
               result.addAll(moving);
            }

            into.axis.set(row ? "Row" : "Column");
            into.size.set(target.size.get());
            into.background.set(target.background.get());
            into.opacity.set(target.opacity.get());
            into.placed.set(Boolean.valueOf(true));
            float[] size = new float[2];
            HudColumn2.preferredSize(result, row, size);
            float s = into.size.floatValue();
            float x = target.x;
            float y = target.y;
            if (index == 0) {
               if (row) {
                  x -= (size[0] - target.width) * s;
               } else {
                  y -= (size[1] - target.height) * s;
               }
            }

            into.width = Math.max(1.0F, size[0]);
            into.height = Math.max(1.0F, size[1]);
            into.moveTo(clamp(x, 6.0F, ctx.width - 6.0F - into.screenWidth()), clamp(y, 6.0F, ctx.height - 6.0F - into.screenHeight()), ctx.width, ctx.height);
         }

         boolean fresh = !into.laidOut;
         into.setMembers(result);

         for (HudElement member : result) {
            member.group = into;
         }

         if (fresh) {
            into.appear();
         }

         settle = into;
         flash(into);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT, 1.12F, 0.8F);
      }
   }

   private static void swap(HudColumn2 group, HudElement a, HudElement b) {
      List<HudElement> list = new ArrayList<>(group.list);
      int i = list.indexOf(a);
      int j = list.indexOf(b);
      if (i >= 0 && j >= 0) {
         Collections.swap(list, i, j);
         group.setMembers(list);
         flash(group);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB, 1.1F);
      }
   }

   private static void split(HudColumn2 group, HudElement first) {
      int at = group.list.indexOf(first);
      if (at > 0) {
         HudHelper_W ctx = HudHUDAlreadyOwned.layout();
         List<HudElement> before = new ArrayList<>(group.list.subList(0, at));
         List<HudElement> after = new ArrayList<>(group.list.subList(at, group.list.size()));
         boolean row = group.row();
         float step = 10.0F * group.scale();
         float far = row ? group.x + group.screenWidth() : group.y + group.screenHeight();
         boolean room = far + step <= (row ? ctx.width : ctx.height) - 6.0F;
         float[] look = new float[]{group.size.floatValue(), group.opacity.floatValue()};
         boolean background = group.background.enabled();
         String axis = group.axis.get();
         HudColumn.a head = part(before, row, room ? 0.0F : -step);
         HudColumn.a tail = part(after, row, room ? step : 0.0F);
         group.clear();
         apply(head, ctx, axis, look, background, row);
         apply(tail, ctx, axis, look, background, row);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE, 1.15F, 0.8F);
      }
   }

   private static HudColumn.a part(List<HudElement> members, boolean row, float shift) {
      float x = Float.MAX_VALUE;
      float y = Float.MAX_VALUE;

      for (HudElement member : members) {
         if (member.laidOut) {
            x = Math.min(x, member.x);
            y = Math.min(y, member.y);
         }
      }

      if (x == Float.MAX_VALUE) {
         x = 0.0F;
         y = 0.0F;
      }

      return new HudColumn.a(members, row ? x + shift : x, row ? y : y + shift);
   }

   private static void apply(HudColumn.a part, HudHelper_W ctx, String axis, float[] look, boolean background, boolean row) {
      List<HudElement> members = part.members();
      if (members.size() >= 2) {
         HudColumn2 group = HudHUDAlreadyOwned.freeGroup();
         if (group != null) {
            group.axis.set(axis);
            group.size.set(Double.valueOf((double)look[0]));
            group.opacity.set(Double.valueOf((double)look[1]));
            group.background.set(Boolean.valueOf(background));
            group.placed.set(Boolean.valueOf(true));
            float[] size = new float[2];
            HudColumn2.preferredSize(members, row, size);
            group.width = Math.max(1.0F, size[0]);
            group.height = Math.max(1.0F, size[1]);
            boolean fresh = !group.laidOut;
            group.setMembers(members);

            for (HudElement member : members) {
               member.group = group;
            }

            if (fresh) {
               group.appear();
            }

            group.moveTo(
               clamp(part.x(), 6.0F, ctx.width - 6.0F - group.screenWidth()),
               clamp(part.y(), 6.0F, ctx.height - 6.0F - group.screenHeight()),
               ctx.width,
               ctx.height
            );
            flash(group);
            return;
         }
      }

      for (HudElement member : members) {
         float x = member.x + (row ? part.x() - firstX(members) : 0.0F);
         float y = member.y + (row ? 0.0F : part.y() - firstY(members));
         alone(member, look, background, x, y, ctx);
      }
   }

   private static float firstX(List<HudElement> members) {
      float x = Float.MAX_VALUE;

      for (HudElement member : members) {
         if (member.laidOut) {
            x = Math.min(x, member.x);
         }
      }

      return x == Float.MAX_VALUE ? 0.0F : x;
   }

   private static float firstY(List<HudElement> members) {
      float y = Float.MAX_VALUE;

      for (HudElement member : members) {
         if (member.laidOut) {
            y = Math.min(y, member.y);
         }
      }

      return y == Float.MAX_VALUE ? 0.0F : y;
   }

   private static void alone(HudElement member, float[] look, boolean background, float x, float y, HudHelper_W ctx) {
      member.group = null;
      member.size.set(Double.valueOf((double)look[0]));
      member.opacity.set(Double.valueOf((double)look[1]));
      member.background.set(Boolean.valueOf(background));
      member.placed.set(Boolean.valueOf(true));
      member.moveTo(clamp(x, 6.0F, ctx.width - 6.0F - member.screenWidth()), clamp(y, 6.0F, ctx.height - 6.0F - member.screenHeight()), ctx.width, ctx.height);
      flash(member);
   }

   static void detach(HudElement member) {
      HudColumn2 group = member.group;
      if (group != null) {
         HudHelper_W ctx = HudHUDAlreadyOwned.layout();
         List<HudElement> rest = new ArrayList<>(group.list);
         rest.remove(member);
         float[] look = new float[]{group.size.floatValue(), group.opacity.floatValue()};
         boolean background = group.background.enabled();
         float gap = 6.0F;
         float below = group.y + group.screenHeight() + gap;
         boolean down = below + member.height * look[0] <= ctx.height - 6.0F;
         float x = member.x;
         float y = down ? below : group.y - gap - member.height * look[0];
         if (rest.size() >= 2) {
            group.setMembers(rest);
            flash(group);
         } else {
            for (HudElement other : rest) {
               alone(other, look, background, other.x, other.y, ctx);
            }

            group.clear();
         }

         alone(member, look, background, x, y, ctx);
         if (settings().noOverlap.enabled()) {
            float[] resolved = resolve(member, member.x, member.y, ctx);
            if (resolved != null) {
               member.moveTo(resolved[0], resolved[1], ctx.width, ctx.height);
            }
         }

         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE, 1.15F, 0.8F);
      }
   }

   private static void flash(HudElement unit) {
      flashed = unit;
      flashedAt = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
   }

   @Nullable
   private static HudColumn.f findSeam(float mx, float my, HudHelper_W ctx) {
      if (elementAt(mx, my) instanceof HudColumn2 group) {
         boolean row = group.row();
         float along = row ? mx : my;
         HudElement previous = null;

         for (int i = 0; i < group.list.size(); i++) {
            HudElement member = group.list.get(i);
            if (member.laidOut && !(member.presence.value() < 0.5F)) {
               if (previous != null) {
                  float line = group.boundary(i);
                  if (Math.abs(along - line) <= 5.0F) {
                     HudColumn.f s = new HudColumn.f();
                     s.a = previous;
                     s.b = member;
                     s.group = group;
                     s.vertical = row;
                     s.x = row ? line : group.renderX.value();
                     s.y = row ? group.renderY.value() : line;
                     s.length = row ? group.renderHeight() : group.renderWidth();
                     return s;
                  }
               }

               previous = member;
            }
         }
      }

      List<HudElement> elements = HudHUDAlreadyOwned.elements();

      for (HudElement a : elements) {
         if (a.arranged() && a.mergeable() && !(a.presence.value() < 0.5F)) {
            for (HudElement b : elements) {
               if (b != a && b.arranged() && b.mergeable() && !(b.presence.value() < 0.5F)) {
                  float ax = a.renderX.value();
                  float ay = a.renderY.value();
                  float aw = a.renderWidth();
                  float ah = a.renderHeight();
                  float bx = b.renderX.value();
                  float by = b.renderY.value();
                  float bw = b.renderWidth();
                  float bh = b.renderHeight();
                  float gap = bx - (ax + aw);
                  float from = Math.max(ay, by);
                  float to = Math.min(ay + ah, by + bh);
                  if (gap >= -1.0F && gap <= 14.0F && to - from >= 0.5F * Math.min(ah, bh) && axisFits(a, b, true)) {
                     float line = ax + aw + gap / 2.0F;
                     if (Math.abs(mx - line) <= 5.0F + Math.max(0.0F, gap) / 2.0F && my >= from && my <= to) {
                        HudColumn.f s = new HudColumn.f();
                        s.a = a;
                        s.b = b;
                        s.vertical = true;
                        s.x = line;
                        s.y = from;
                        s.length = to - from;
                        return s;
                     }
                  }

                  gap = by - (ay + ah);
                  from = Math.max(ax, bx);
                  to = Math.min(ax + aw, bx + bw);
                  if (gap >= -1.0F && gap <= 14.0F && to - from >= 0.5F * Math.min(aw, bw) && axisFits(a, b, false)) {
                     float line = ay + ah + gap / 2.0F;
                     if (Math.abs(my - line) <= 5.0F + Math.max(0.0F, gap) / 2.0F && mx >= from && mx <= to) {
                        HudColumn.f s = new HudColumn.f();
                        s.a = a;
                        s.b = b;
                        s.vertical = false;
                        s.x = from;
                        s.y = line;
                        s.length = to - from;
                        return s;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private static boolean axisFits(HudElement a, HudElement b, boolean row) {
      return !canMerge(a, b) ? false : (!(a instanceof HudColumn2 ga) || ga.row() == row) && (!(b instanceof HudColumn2 gb) || gb.row() == row);
   }

   private static void layoutSeam(HudColumn.f s, HudHelper_W ctx) {
      dev.purxiy.gfx.GfxAlphaDepth c = dev.purxiy.gfx.GfxPurxiyHUD.get().canvas();
      int n = s.buttons();
      float bw = n == 2 ? 20.0F : 26.0F + c.textWidth(FontInterRegular.MEDIUM, "Merge", 8.0F) + 8.0F;
      float cw = (float)n * bw + (float)((n - 1) * 1) + 4.0F;
      float ch = 18.0F;
      float cx;
      float cy;
      if (s.vertical) {
         float top = s.group != null ? s.group.renderY.value() : Math.min(s.a.renderY.value(), s.b.renderY.value());
         float bottom = s.group != null
            ? s.group.renderY.value() + s.group.renderHeight()
            : Math.max(s.a.renderY.value() + s.a.renderHeight(), s.b.renderY.value() + s.b.renderHeight());
         cx = s.x - cw / 2.0F;
         float above = top - 5.0F - ch;
         float below = bottom + 5.0F;
         boolean up = above >= 4.0F && (free(s, cx, above, cw, ch) || !free(s, cx, below, cw, ch) || below + ch > ctx.height - 4.0F);
         cy = up ? above : below;
      } else {
         float left = s.group != null ? s.group.renderX.value() : Math.min(s.a.renderX.value(), s.b.renderX.value());
         float right = s.group != null
            ? s.group.renderX.value() + s.group.renderWidth()
            : Math.max(s.a.renderX.value() + s.a.renderWidth(), s.b.renderX.value() + s.b.renderWidth());
         boolean toRight = (left + right) / 2.0F < ctx.width / 2.0F ? right + 5.0F + cw <= ctx.width - 4.0F : left - 5.0F - cw < 4.0F;
         cx = toRight ? right + 5.0F : left - 5.0F - cw;
         cy = s.y - ch / 2.0F;
      }

      cx = clamp(cx, 4.0F, ctx.width - 4.0F - cw);
      cy = clamp(cy, 4.0F, ctx.height - 4.0F - ch);
      s.capsule[0] = cx;
      s.capsule[1] = cy;
      s.capsule[2] = cw;
      s.capsule[3] = ch;

      for (int i = 0; i < n; i++) {
         float[] b = s.buttons[i];
         b[0] = cx + 2.0F + (float)i * (bw + 1.0F);
         b[1] = cy + 2.0F;
         b[2] = bw;
         b[3] = ch - 4.0F;
      }

      float lx = s.vertical ? s.x - 5.0F - 3.0F : s.x;
      float ly = s.vertical ? s.y : s.y - 5.0F - 3.0F;
      float lw = s.vertical ? 16.0F : s.length;
      float lh = s.vertical ? s.length : 16.0F;
      float zx = Math.min(lx, cx - 3.0F);
      float zy = Math.min(ly, cy - 3.0F);
      s.zone[0] = zx;
      s.zone[1] = zy;
      s.zone[2] = Math.max(lx + lw, cx + cw + 3.0F) - zx;
      s.zone[3] = Math.max(ly + lh, cy + ch + 3.0F) - zy;
   }

   private static boolean free(HudColumn.f s, float x, float y, float w, float h) {
      for (HudElement element : HudHUDAlreadyOwned.elements()) {
         if (element.arranged()
            && !(element.presence.value() < 0.5F)
            && element != s.a
            && element != s.b
            && element != s.group
            && overlapsRect(element, x, y, w, h)) {
            return false;
         }
      }

      return true;
   }

   private static void updateSeam(float mx, float my, HudHelper_W ctx, float time, boolean blocked) {
      HudColumn.f current = seam;
      if (blocked) {
         seam = null;
      } else {
         if (current != null) {
            HudColumn.f fresh = refresh(current);
            if (fresh != null) {
               layoutSeam(fresh, ctx);
            }

            current = fresh != null && inside(fresh.zone, mx, my) ? fresh : null;
         }

         HudColumn.f found = current;
         if (current == null || !inside(current.capsule, mx, my)) {
            HudColumn.f near = findSeam(mx, my, ctx);
            if (near != null) {
               layoutSeam(near, ctx);
               found = near.same(current) ? current : near;
            }
         }

         if (found != null && !found.same(seam)) {
            seamSince = time;
         }

         seam = found;
      }

      if (seam != null) {
         shownSeam = seam;
      }

      boolean show = seam != null && time - seamSince > 0.08F;
      SEAM_ALPHA.target(show ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dev.purxiy.gfx.GfxPurxiyHUD.get().delta()));
      if (SEAM_ALPHA.value() <= 0.01F && seam == null) {
         shownSeam = null;
      }
   }

   @Nullable
   private static HudColumn.f refresh(HudColumn.f s) {
      HudColumn2 group = s.group;
      if (group != null) {
         if (group.laidOut && s.a.group == group && s.b.group == group) {
            int i = group.list.indexOf(s.b);
            if (i < 0) {
               return null;
            } else {
               float line = group.boundary(i);
               boolean row = group.row();
               s.vertical = row;
               s.x = row ? line : group.renderX.value();
               s.y = row ? group.renderY.value() : line;
               s.length = row ? group.renderHeight() : group.renderWidth();
               return s;
            }
         } else {
            return null;
         }
      } else {
         return s.a.arranged() && s.b.arranged() ? s : null;
      }
   }

   private static boolean seamClick(float mx, float my) {
      HudColumn.f s = seam;
      if (s != null && !(SEAM_ALPHA.value() < 0.5F) && inside(s.capsule, mx, my)) {
         HudColumn2 group = s.group;
         if (group != null) {
            if (inside(s.buttons[0], mx, my)) {
               swap(group, s.a, s.b);
               HudElement a = s.a;
               s.a = s.b;
               s.b = a;
            } else if (inside(s.buttons[1], mx, my)) {
               split(group, s.b);
               seam = null;
            }

            return true;
         } else {
            HudElement a = s.a;
            HudElement b = s.b;
            boolean row = s.vertical;
            if (a instanceof HudColumn2) {
               merge(b, a, Integer.MAX_VALUE, row);
            } else if (b instanceof HudColumn2) {
               merge(a, b, 0, row);
            } else {
               merge(b, a, 1, row);
            }

            seam = null;
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean labelClick(float mx, float my, int button) {
      HudElement unit = labelFor;
      if (unit != null && !(LABEL_ALPHA.value() < 0.5F) && !(GEAR[2] <= 0.0F) && inside(LABEL, mx, my) && button <= 1) {
         HudElement member = labelMember;
         POPOVER.open(member != null && member.group == unit ? member : unit);
         return true;
      } else {
         return false;
      }
   }

   private static boolean inLabelZone(float mx, float my) {
      HudElement unit = labelFor;
      if (unit != null && !(LABEL_ALPHA.value() < 0.3F) && !(LABEL[2] <= 0.0F)) {
         float lx0 = LABEL[0] - 2.0F;
         float ly0 = LABEL[1] - 2.0F;
         float lx1 = LABEL[0] + LABEL[2] + 2.0F;
         float ly1 = LABEL[1] + LABEL[3] + 2.0F;
         if (mx >= lx0 && mx <= lx1 && my >= ly0 && my <= ly1) {
            return true;
         } else {
            float ex0 = unit.renderX.value() - 3.0F;
            float ey0 = unit.renderY.value() - 3.0F;
            float ex1 = ex0 + unit.renderWidth() + 6.0F;
            float ey1 = ey0 + unit.renderHeight() + 6.0F;

            return switch (labelPlace) {
               case -1 -> mx >= lx1 - 2.0F && mx <= ex0 + 2.0F && my >= ly0 && my <= ly1;
               default -> my >= ly1 - 2.0F && my <= ey0 + 2.0F && mx >= lx0 && mx <= lx1;
               case 1 -> mx >= ex1 - 2.0F && mx <= lx0 + 2.0F && my >= ly0 && my <= ly1;
               case 2 -> my >= ey1 - 2.0F && my <= ly0 + 2.0F && mx >= lx0 && mx <= lx1;
            };
         }
      } else {
         return false;
      }
   }

   static void renderBackdrop(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx) {
      float a = APPEAR.value() * hudShown();
      if (inScreen && !(a <= 0.01F)) {
         c.pushAlpha(a);
         c.rect(0.0F, 0.0F, ctx.width, ctx.height, 1493172224);
         c.rect(ctx.width / 2.0F - 0.5F, 0.0F, 1.0F, ctx.height, 285212671);
         c.rect(0.0F, ctx.height / 2.0F - 0.5F, ctx.width, 1.0F, 285212671);
         c.popAlpha();
      }
   }

   public static void renderOverlay(class_332 graphics, class_437 screen) {
      dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth c = renderer.canvas();
      float dt = renderer.delta();
      float time = renderer.time();
      boolean fresh = APPEAR.value() <= 0.01F;
      float appear = APPEAR.target(active() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt));
      if (!(appear <= 0.01F)) {
         HudHelper_W ctx = HudHUDAlreadyOwned.layout();
         float k = renderer.hudCanvas().pixelScale() / c.pixelScale();
         float mx = pointerX();
         float my = pointerY();
         boolean overlay = POPOVER.visible() || OVERVIEW.visible();
         settleGroup(ctx);
         if (dragging != null) {
            hovered = dragging;
         } else if (overlay) {
            hovered = null;
         } else {
            HudElement under = elementAt(mx, my);
            if (under == null && inLabelZone(mx, my)) {
               under = labelFor;
            }

            hovered = under;
         }

         HudElement unit = hovered;
         if (!(unit instanceof HudColumn2) || dragging != null) {
            hoveredMember = null;
         } else if (mx >= unit.x - 3.0F && mx <= unit.x + unit.screenWidth() + 3.0F && my >= unit.y - 3.0F && my <= unit.y + unit.screenHeight() + 3.0F) {
            hoveredMember = memberAt(unit, mx, my);
         }

         if (hovered != null) {
            lastHoverAt = time;
         }

         updateSeam(mx, my, ctx, time, overlay || dragging != null || pressed != null);
         float merge = MERGE.target(mergeTarget != null && dragging != null ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         c.push();
         c.scale(k);
         c.pushAlpha(appear);
         float shown = hudShown();
         c.pushAlpha(shown);
         outlines(c, dt, time, merge);
         drawGuides(c, time);
         seamControls(c, dt);
         label(c, ctx, dt, time, mx, my);
         hint(c, screen, ctx, dt, time, fresh);
         c.popAlpha();
         OVERVIEW.render(c, ctx, mx, my, dt, time, POPOVER.visible());
         POPOVER.render(c, ctx, mx, my, dt, time);
         c.popAlpha();
         c.pop();
         if (dragging != null) {
            graphics.method_74037(class_11876.field_62458);
         } else if (POPOVER.hand() || OVERVIEW.hand()) {
            graphics.method_74037(class_11876.field_62455);
         } else if (!overlay && (hovered != null || seam != null && inside(seam.capsule, mx, my))) {
            graphics.method_74037(class_11876.field_62455);
         }
      }
   }

   private static void settleGroup(HudHelper_W ctx) {
      HudElement unit = settle;
      if (unit != null && unit.laidOut) {
         settle = null;
         if (settings().noOverlap.enabled()) {
            float[] resolved = resolve(unit, unit.x, unit.y, ctx);
            if (resolved != null) {
               unit.moveTo(resolved[0], resolved[1], ctx.width, ctx.height);
            }
         }
      }
   }

   private static void outlines(dev.purxiy.gfx.GfxAlphaDepth c, float dt, float time, float merge) {
      float flash = Math.max(0.0F, 1.0F - (time - scaledAt) / 0.6F);
      float changed = Math.max(0.0F, 1.0F - (time - flashedAt) / 0.7F);
      float[] slot = new float[4];

      for (HudElement element : HudHUDAlreadyOwned.elements()) {
         if (element.arranged() && !(element.presence.value() < 0.3F)) {
            dev.purxiy.core.asset.AssetHelper_O spring = HIGHLIGHT.computeIfAbsent(element, e -> dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F));
            boolean target = element == mergeTarget && dragging != null;
            float hl = spring.target(element != hovered && !target ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
            float boost = (element == scaled ? flash : 0.0F) + (element == flashed ? changed : 0.0F);
            float x = element.renderX.value() - 3.0F;
            float y = element.renderY.value() - 3.0F;
            float w = element.renderWidth() + 6.0F;
            float h = element.renderHeight() + 6.0F;
            float r = Math.min(element.cornerRadius() * element.renderScale.value() + 3.0F, Math.min(w, h) / 2.0F);
            if (element == dragging) {
               c.shadow(x, y, w, h, r, 26.0F, 0.0F, 0.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.33F * (1.0F - merge)));
            }

            float glow = Math.min(1.0F, 0.3F * hl + 0.45F * boost + (target ? 0.22F * merge : 0.0F));
            if (glow > 0.01F) {
               c.glow(x, y, w, h, r, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(target ? ThemePalette.MAGENTA : ThemePalette.VIOLET, glow));
               c.roundRect(x, y, w, h, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.07F * hl));
            }

            if (element instanceof HudColumn2) {
               HudColumn2 group = (HudColumn2)element;
               if (element == hovered && hoveredMember != null && dragging == null) {
                  int i = group.list.indexOf(hoveredMember);
                  if (i >= 0) {
                     group.slotRect(i, slot);
                     float inset = 1.5F;
                     float sr = Math.min(r - 3.0F, Math.min(slot[2], slot[3]) / 2.0F);
                     c.roundRect(
                        slot[0] + inset,
                        slot[1] + inset,
                        slot[2] - inset * 2.0F,
                        slot[3] - inset * 2.0F,
                        Math.max(2.0F, sr - inset),
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.06F * hl)
                     );
                  }
               }
            }

            int edge = dev.purxiy.gfx.GfxHelper_L.withAlpha(element == dragging ? ThemePalette.MAGENTA : ThemePalette.PURPLE, 0.95F);
            int rest = element instanceof HudColumn2 ? ThemeUniforms.tint(784967935) : 654311423;
            c.roundRectOutline(x, y, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(rest, edge, hl), ThemePalette.MAGENTA, Math.min(1.0F, 0.6F * boost)));
         }
      }

      caret(c, dt, merge);
   }

   private static void caret(dev.purxiy.gfx.GfxAlphaDepth c, float dt, float merge) {
      HudElement target = mergeTarget;
      if (target != null && !(merge <= 0.01F) && dragging != null) {
         float x0 = target.renderX.value();
         float y0 = target.renderY.value();
         float w = target.renderWidth();
         float h = target.renderHeight();
         boolean row = mergeRow;
         float at;
         if (target instanceof HudColumn2 group) {
            at = mergeIndex < group.list.size() && group.list.get(mergeIndex).laidOut ? group.boundary(mergeIndex) : (row ? x0 + w : y0 + h);
         } else {
            at = mergeIndex == 0 ? (row ? x0 : y0) : (row ? x0 + w : y0 + h);
         }

         float cx = row ? at : x0 + w / 2.0F;
         float cy = row ? y0 + h / 2.0F : at;
         if (caretFor != target) {
            CARET_X.snap(cx);
            CARET_Y.snap(cy);
            caretFor = target;
         }

         cx = CARET_X.target(cx).update(dt);
         cy = CARET_Y.target(cy).update(dt);
         float length = (row ? h : w) + 8.0F;
         float thick = 2.0F;
         float pulse = 0.85F + 0.15F * (float)Math.sin((double)(dev.purxiy.gfx.GfxPurxiyHUD.get().time() * 7.0F));
         c.pushAlpha(merge);
         if (row) {
            c.glow(cx - thick / 2.0F, cy - length / 2.0F, thick, length, thick / 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.7F * pulse));
            c.roundRect(cx - thick / 2.0F, cy - length / 2.0F, thick, length, thick / 2.0F, -1);
         } else {
            c.glow(cx - length / 2.0F, cy - thick / 2.0F, length, thick, thick / 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.7F * pulse));
            c.roundRect(cx - length / 2.0F, cy - thick / 2.0F, length, thick, thick / 2.0F, -1);
         }

         c.popAlpha();
      } else {
         caretFor = null;
      }
   }

   private static void seamControls(dev.purxiy.gfx.GfxAlphaDepth c, float dt) {
      HudColumn.f s = shownSeam;
      float a = SEAM_ALPHA.value();
      if (s != null && !(a <= 0.01F)) {
         float mx = pointerX();
         float my = pointerY();
         c.pushAlpha(a);
         float thick = 1.5F;
         if (s.vertical) {
            c.glow(s.x - thick / 2.0F, s.y + 2.0F, thick, s.length - 4.0F, thick / 2.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.55F));
            c.roundRect(s.x - thick / 2.0F, s.y + 2.0F, thick, s.length - 4.0F, thick / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F));
         } else {
            c.glow(s.x + 2.0F, s.y - thick / 2.0F, s.length - 4.0F, thick, thick / 2.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.55F));
            c.roundRect(s.x + 2.0F, s.y - thick / 2.0F, s.length - 4.0F, thick, thick / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F));
         }

         float[] cap = s.capsule;
         float rise = (1.0F - AssetListener_U.EMPHASIZED.apply(a)) * 4.0F;
         c.push();
         c.translate(0.0F, s.vertical ? (cap[1] < s.y ? rise : -rise) : 0.0F);
         c.shadow(cap[0], cap[1], cap[2], cap[3], cap[3] / 2.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
         c.roundRect(cap[0], cap[1], cap[2], cap[3], cap[3] / 2.0F, ThemeUniforms.tint(-183234522));
         c.roundRectOutline(cap[0], cap[1], cap[2], cap[3], cap[3] / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.55F));
         int n = s.buttons();

         for (int i = 0; i < n; i++) {
            float[] b = s.buttons[i];
            boolean over = inside(b, mx, my);
            float hv = s.hover[i].target(over ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
            if (hv > 0.01F) {
               c.roundRect(b[0], b[1], b[2], b[3], b[3] / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(i == 1 && s.group != null ? ThemePalette.PINK : ThemePalette.VIOLET, 0.35F * hv));
            }

            int color = dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv);
            float cy = b[1] + b[3] / 2.0F;
            if (s.group == null) {
               c.icon("link", b[0] + 6.0F + 5.0F, cy, 9.5F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.PURPLE, ThemePalette.TEXT, hv));
               c.text(FontInterRegular.MEDIUM, "Merge", b[0] + 6.0F + 10.0F + 4.0F, cy, 8.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            } else {
               String icon = i == 0 ? (s.vertical ? "arrow-left-right" : "arrow-up-down") : "unlink";
               c.icon(icon, b[0] + b[2] / 2.0F, cy, 9.5F, color);
            }

            if (i > 0) {
               c.rect(b[0] - 1.0F, cap[1] + 4.0F, 1.0F, cap[3] - 8.0F, 452984831);
            }
         }

         c.pop();
         c.popAlpha();
      }
   }

   private static void label(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx, float dt, float time, float mx, float my) {
      HudElement focus = mergeTarget != null && dragging != null ? mergeTarget : hovered;
      boolean wanted = focus != null && (seam == null || focus == mergeTarget);
      float alpha = LABEL_ALPHA.target(wanted ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
      if (wanted && focus != labelFor) {
         boolean glide = labelFor != null && alpha > 0.05F;
         labelFor = focus;
         labelChoice = 0;
         if (glide) {
            float[] base = labelBase(focus, LABEL_W.value(), ctx);
            LABEL_DX.snap(labelX - base[0]);
            LABEL_DY.snap(labelY - base[1]);
            labelSwitchedAt = time;
         } else {
            LABEL_DX.snap(0.0F);
            LABEL_DY.snap(0.0F);
            LABEL_W.snap(labelWidth(c, focus));
            labelSwitchedAt = -10.0F;
         }
      }

      HudElement element = labelFor;
      if (element == null) {
         LABEL[2] = 0.0F;
      } else if (alpha <= 0.01F && !wanted) {
         labelFor = null;
         LABEL[2] = 0.0F;
      } else {
         if (wanted && element == hovered && hoveredMember != null) {
            labelMember = hoveredMember;
         } else if (!(element instanceof HudColumn2)) {
            labelMember = null;
         }

         float lw = LABEL_W.target(labelWidth(c, element)).update(dt);
         float[] base = labelBase(element, lw, ctx);
         float x = base[0] + LABEL_DX.target(0.0F).update(dt);
         float y = base[1] + LABEL_DY.target(0.0F).update(dt);
         labelX = x;
         labelY = y;
         labelPlace = (int)base[2];
         LABEL[0] = x;
         LABEL[1] = y;
         LABEL[2] = lw;
         LABEL[3] = 18.0F;
         float slide = (1.0F - alpha) * 5.0F;
         switch ((int)base[2]) {
            case -1:
               x += slide;
               break;
            case 0:
            default:
               y += slide;
               break;
            case 1:
               x -= slide;
               break;
            case 2:
               y -= slide;
         }

         float pop = SIZE_POP.update(dt);
         float textAlpha = Math.min(1.0F, 0.2F + (time - labelSwitchedAt) / 0.18F);
         float flash = element == scaled ? Math.max(0.0F, 1.0F - (time - scaledAt) / 0.5F) : 0.0F;
         boolean merging = element == mergeTarget && dragging != null;
         String name = labelName(element);
         String size = Math.round(element.scale() * 100.0F) + "%";
         float nameW = c.textWidth(FontInterRegular.SEMIBOLD, name, 9.0F);
         float sizeW = c.textWidth(FontInterRegular.SEMIBOLD, size, 8.5F);
         float mid = y + 9.0F;
         c.pushAlpha(alpha);
         c.shadow(x, y, lw, 18.0F, 9.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
         c.roundRect(x, y, lw, 18.0F, 9.0F, ThemeUniforms.tint(-183234522));
         c.roundRectOutline(
            x, y, lw, 18.0F, 9.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(654311423, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.6F), Math.max(flash, merging ? 1.0F : 0.0F))
         );
         c.pushClip(x, y, lw, 18.0F, 9.0F);
         c.pushAlpha(textAlpha);
         float tx = x + 9.0F;
         if (merging) {
            c.icon("link", tx + 4.5F, mid, 9.0F, ThemePalette.MAGENTA);
            tx += 13.0F;
         } else if (element instanceof HudColumn2) {
            c.icon("link", tx + 4.0F, mid, 8.0F, ThemePalette.PURPLE);
            tx += 12.0F;
         }

         c.text(FontInterRegular.SEMIBOLD, name, tx, mid, 9.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (!merging) {
            c.push();
            c.translate(tx + nameW + 6.0F + sizeW / 2.0F, mid);
            c.scale(1.0F + 0.16F * pop);
            c.text(FontInterRegular.SEMIBOLD, size, 0.0F, 0.0F, 8.5F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.PURPLE, ThemePalette.TEXT, flash), dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
            c.pop();
            float gx = x + lw - 6.0F - 6.5F;
            GEAR[0] = gx - 7.5F;
            GEAR[1] = y;
            GEAR[2] = 15.0F;
            GEAR[3] = 18.0F;
            float gh = GEAR_HOVER.target(inside(LABEL, mx, my) ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
            c.rect(gx - 9.5F, y + 4.5F, 1.0F, 9.0F, 536870911);
            if (gh > 0.01F) {
               c.circle(gx, mid, 6.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.4F * gh));
            }

            c.icon("settings-2", gx, mid, 9.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, gh));
         } else {
            GEAR[2] = 0.0F;
         }

         c.popAlpha();
         c.popClip();
         c.popAlpha();
      }
   }

   private static String labelName(HudElement element) {
      if (element == mergeTarget && dragging != null) {
         return element instanceof HudColumn2 ? "Add to group" : dev.purxiy.core.i18n.I18n.tr("Merge with") + " " + dev.purxiy.core.i18n.I18n.tr(element.name());
      } else if (element instanceof HudColumn2 group) {
         HudElement member = labelMember;
         if (member != null && group.list.contains(member)) {
            return member.name();
         } else {
            return group.list.isEmpty() ? element.name() : group.list.getFirst().name();
         }
      } else {
         return element.name();
      }
   }

   private static float labelWidth(dev.purxiy.gfx.GfxAlphaDepth c, HudElement element) {
      String name = labelName(element);
      boolean merging = element == mergeTarget && dragging != null;
      float icon = merging ? 13.0F : (element instanceof HudColumn2 ? 12.0F : 0.0F);
      if (merging) {
         return 9.0F + icon + c.textWidth(FontInterRegular.SEMIBOLD, name, 9.0F) + 10.0F;
      } else {
         String size = Math.round(element.scale() * 100.0F) + "%";
         return 9.0F + icon + c.textWidth(FontInterRegular.SEMIBOLD, name, 9.0F) + 6.0F + c.textWidth(FontInterRegular.SEMIBOLD, size, 8.5F) + 8.0F + 1.0F + 6.0F + 13.0F + 6.0F;
      }
   }

   private static float[] labelBase(HudElement element, float width, HudHelper_W ctx) {
      float ex = element.renderX.value();
      float ey = element.renderY.value();
      float ew = element.renderWidth();
      float eh = element.renderHeight();
      float center = ex + ew / 2.0F;
      if (labelChoice == 0 || !labelFits(labelRect(labelChoice, ex, ey, ew, eh, width, ctx), ctx)) {
         boolean preferRight = Math.abs(center - ctx.width / 2.0F) < 24.0F ? labelSide > 0 : center < ctx.width / 2.0F;
         int[] order = preferRight ? new int[]{1, -1, 2, -2} : new int[]{-1, 1, 2, -2};
         int pick = 0;

         for (int side : order) {
            float[] r = labelRect(side, ex, ey, ew, eh, width, ctx);
            if (labelFits(r, ctx)) {
               if (pick == 0) {
                  pick = side;
               }

               if (labelClear(r, element)) {
                  pick = side;
                  break;
               }
            }
         }

         labelChoice = pick != 0 ? pick : (ey - 9.0F - 18.0F < 4.0F ? 2 : -2);
         if (Math.abs(labelChoice) == 1) {
            labelSide = labelChoice;
         }
      }

      float[] r = labelRect(labelChoice, ex, ey, ew, eh, width, ctx);
      return new float[]{r[0], r[1], (float)labelChoice};
   }

   private static float[] labelRect(int side, float ex, float ey, float ew, float eh, float width, HudHelper_W ctx) {
      float gap = 9.0F;
      float y = clamp(ey + eh / 2.0F - 9.0F, 4.0F, ctx.height - 18.0F - 4.0F);
      float x = clamp(ex + ew / 2.0F - width / 2.0F, 4.0F, ctx.width - width - 4.0F);

      return switch (side) {
         case -1 -> new float[]{ex - gap - width, y, width};
         default -> new float[]{x, ey - gap - 18.0F, width};
         case 1 -> new float[]{ex + ew + gap, y, width};
         case 2 -> new float[]{x, ey + eh + gap, width};
      };
   }

   private static boolean labelFits(float[] r, HudHelper_W ctx) {
      return r[0] >= 4.0F && r[0] + r[2] <= ctx.width - 4.0F && r[1] >= 4.0F && r[1] + 18.0F <= ctx.height - 4.0F;
   }

   private static boolean labelClear(float[] r, HudElement element) {
      for (HudElement other : HudHUDAlreadyOwned.elements()) {
         if (other != element
            && other.arranged()
            && !(other.presence.value() < 0.5F)
            && other.renderX.value() < r[0] + r[2] + 2.0F
            && other.renderX.value() + other.renderWidth() + 2.0F > r[0]
            && other.renderY.value() < r[1] + 18.0F + 2.0F
            && other.renderY.value() + other.renderHeight() + 2.0F > r[1]) {
            return false;
         }
      }

      return true;
   }

   private static void drawGuides(dev.purxiy.gfx.GfxAlphaDepth c, float time) {
      float fade = dragging != null ? 1.0F : 1.0F - Math.min(1.0F, Math.max(0.0F, (time - guideFade - 0.5F) / 0.35F));
      if (!(fade <= 0.01F)) {
         for (HudColumn.b guide : guides) {
            int color = dev.purxiy.gfx.GfxHelper_L.withAlpha(guide.screenCenter() ? ThemePalette.MAGENTA : ThemePalette.PURPLE, 0.9F * fade);
            if (guide.vertical()) {
               c.glow(guide.position() - 0.5F, guide.from(), 1.0F, guide.to() - guide.from(), 0.5F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F * fade));
               c.rect(guide.position() - 0.5F, guide.from(), 1.0F, guide.to() - guide.from(), color);
            } else {
               c.glow(guide.from(), guide.position() - 0.5F, guide.to() - guide.from(), 1.0F, 0.5F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F * fade));
               c.rect(guide.from(), guide.position() - 0.5F, guide.to() - guide.from(), 1.0F, color);
            }
         }
      }
   }

   private static void hint(dev.purxiy.gfx.GfxAlphaDepth c, class_437 screen, HudHelper_W ctx, float dt, float time, boolean fresh) {
      float bottom = inChat
         ? dev.purxiy.gfx.GfxPurxiyHUD.get().hudFromGui((double)(screen.field_22790 - 14)) - 8.0F
         : (ctx.level != null ? dev.purxiy.gfx.GfxPurxiyHUD.get().hudFromGui((double)(screen.field_22790 - 50)) - 6.0F : ctx.height - 14.0F);
      String next = hintText(time);
      if (!next.equals(hint)) {
         previousHint = fresh ? "" : hint;
         hint = next;
         hintChangedAt = fresh ? -10.0F : time;
      }

      float target = c.textWidth(FontInterRegular.MEDIUM, hint, 7.5F) + 20.0F;
      float hw = fresh ? HINT_W.snap(target).value() : HINT_W.target(target).update(dt);
      float hx = inChat ? ctx.width - 6.0F - hw : ctx.width / 2.0F - hw / 2.0F;
      if (dragging == null || fresh) {
         HINT_Y.target(avoid(hx, bottom - 16.0F, hw));
      }

      if (fresh) {
         HINT_Y.snap(HINT_Y.target());
      }

      float hy = HINT_Y.update(dt);
      boolean covered = dragging != null && overlapsRect(dragging, hx, hy, hw, 16.0F);
      float fade = HINT_FADE.target(covered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
      float t = AssetListener_U.STANDARD.apply(Math.max(0.0F, Math.min(1.0F, (time - hintChangedAt) / 0.22F)));
      float mid = hy + 8.0F;
      c.pushAlpha(1.0F - 0.8F * fade);
      c.roundRect(hx, hy, hw, 16.0F, 8.0F, ThemeUniforms.tint(-703525600));
      c.roundRectOutline(hx, hy, hw, 16.0F, 8.0F, 1.0F, 452984831);
      c.pushClip(hx, hy, hw, 16.0F, 8.0F);
      if (t < 1.0F && !previousHint.isEmpty()) {
         c.pushAlpha(1.0F - t);
         c.text(FontInterRegular.MEDIUM, previousHint, hx + hw / 2.0F, mid - 5.0F * t, 7.5F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.popAlpha();
      }

      c.pushAlpha(t);
      c.text(FontInterRegular.MEDIUM, hint, hx + hw / 2.0F, mid + 5.0F * (1.0F - t), 7.5F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      c.popAlpha();
      c.popClip();
      c.popAlpha();
   }

   private static float avoid(float x, float y, float w) {
      float start = y;

      for (int i = 0; i < 12; i++) {
         HudElement hit = null;

         for (HudElement element : HudHUDAlreadyOwned.elements()) {
            if (element.arranged() && element.presence.value() > 0.5F && overlapsRect(element, x, y, w, 16.0F)) {
               hit = element;
               break;
            }
         }

         if (hit == null) {
            return y;
         }

         y = hit.y - 6.0F - 16.0F;
         if (y < 6.0F) {
            return start;
         }
      }

      return start;
   }

   private static String hintText(float time) {
      float mx = pointerX();
      float my = pointerY();
      if (POPOVER.active()) {
         return "Changes show at once  ·  Esc or a click outside closes this";
      } else {
         if (OVERVIEW.active()) {
            String own = OVERVIEW.hint(mx, my);
            if (own != null) {
               return own;
            }
         }

         if (dragging == null || !moved) {
            HudColumn.f s = seam;
            if (s != null && SEAM_ALPHA.value() > 0.5F) {
               if (s.group == null) {
                  return "Merge these two into one panel";
               } else if (inside(s.buttons[1], mx, my)) {
                  return "Split them apart here";
               } else {
                  return s.vertical ? "Swap these two  ·  or split them apart here" : "Swap these two  ·  or split them apart here";
               }
            } else if (labelFor != null && GEAR[2] > 0.0F && inside(LABEL, mx, my)) {
               return "Its settings, right here";
            } else {
               HudElement over = hovered;
               if (dragging == null && over != null) {
                  HudElement member = hoveredMember;
                  HudElement touched = member != null ? member : over;
                  String own = touched.editorHint(touched.localX(mx), touched.localY(my));
                  if (own != null) {
                     return own;
                  } else if (over instanceof HudColumn2) {
                     return "Move along it to swap or split its parts  ·  Right-click a part for its settings";
                  } else {
                     return over.mergeable()
                        ? "Scroll to resize  ·  Drag onto another to merge  ·  Right-click for settings"
                        : "Scroll to resize  ·  Double-click to centre  ·  Right-click for settings";
                  }
               } else {
                  return dragging == null && !(time - lastHoverAt < 0.35F)
                     ? "Drag an element to move it  ·  Right-click an empty spot for every element"
                     : "Scroll to resize  ·  Double-click to centre  ·  Right-click for settings";
               }
            }
         } else if (mergeTarget != null) {
            return "Release to merge them into one  ·  Hold Alt to place it freely";
         } else {
            return dragging.mergeable()
               ? "Drop it onto another element to merge them"
               : (settings().snap.enabled() ? "Hold Alt to place it freely" : "Release to drop it here");
         }
      }
   }

   private static boolean inside(float[] r, float x, float y) {
      return r[2] > 0.0F && x >= r[0] && x <= r[0] + r[2] && y >= r[1] && y <= r[1] + r[3];
   }

   private static boolean overlapsRect(HudElement element, float x, float y, float w, float h) {
      float gap = 4.0F;
      return element.x < x + w + gap && element.x + element.screenWidth() + gap > x && element.y < y + h + gap && element.y + element.screenHeight() + gap > y;
   }

   private static boolean sameGuides(List<HudColumn.b> a, List<HudColumn.b> b) {
      if (a.size() != b.size()) {
         return false;
      } else {
         for (int i = 0; i < a.size(); i++) {
            if (a.get(i).vertical() != b.get(i).vertical() || Math.abs(a.get(i).position() - b.get(i).position()) > 0.01F) {
               return false;
            }
         }

         return true;
      }
   }

   private static float clamp(float v, float min, float max) {
      return max < min ? (min + max) / 2.0F : Math.max(min, Math.min(max, v));
   }

   public static float pointerX() {
      return Float.isNaN(devX) ? dev.purxiy.gfx.GfxPurxiyHUD.get().hudMouseX() : devX;
   }

   public static float pointerY() {
      return Float.isNaN(devY) ? dev.purxiy.gfx.GfxPurxiyHUD.get().hudMouseY() : devY;
   }

   public static void devPointer(float x, float y) {
      devX = x;
      devY = y;
   }

   public static void dev(String argument) {
      String[] a = argument.split(";");
      Map<String, HudElement> byId = new HashMap<>();

      for (HudElement element : HudHUDAlreadyOwned.elements()) {
         byId.put(element.id(), element);
      }

      HudElement first = a.length > 1 ? byId.get(a[1]) : null;
      String var12 = a[0];
      switch (var12) {
         case "merge":
            HudElement onto = a.length > 2 ? byId.get(a[2]) : null;
            if (first != null && onto != null) {
               HudElement incoming = (HudElement)(first.group != null ? first.group : first);
               HudElement target = (HudElement)(onto.group != null ? onto.group : onto);
               merge(incoming, target, a.length > 3 ? Integer.parseInt(a[3]) : Integer.MAX_VALUE, a.length <= 4 || !a[4].equals("column"));
            }
            break;
         case "split":
            if (first != null && first.group != null) {
               split(first.group, first);
            }
            break;
         case "swap":
            HudElement second = a.length > 2 ? byId.get(a[2]) : null;
            if (first != null && second != null && first.group != null && first.group == second.group) {
               swap(first.group, first, second);
            }
            break;
         case "detach":
            if (first != null) {
               detach(first);
            }
            break;
         case "settings":
            SettingGroup module = a.length > 1 ? dev.purxiy.core.module.ModuleRegistry.byId(a[1]) : null;
            if (first != null) {
               POPOVER.open(first);
            } else if (module != null) {
               HudHelper_W ctx = HudHUDAlreadyOwned.layout();
               POPOVER.openAt(module, null, null, ctx.width / 2.0F - 60.0F, ctx.height / 2.0F - 40.0F, 120.0F, 80.0F);
            }
            break;
         case "overview":
            if (a.length > 1 && a[1].equals("close")) {
               OVERVIEW.close();
            } else if (a.length > 2 && a[1].equals("hold")) {
               OVERVIEW.hold(Float.parseFloat(a[2]), -1.0F);
            } else if (a.length > 2 && a[1].equals("holdout")) {
               OVERVIEW.hold(-1.0F, Float.parseFloat(a[2]));
            } else if (a.length > 2 && a[1].equals("scroll")) {
               OVERVIEW.scrollBy(Double.parseDouble(a[2]));
            } else {
               HudHelper_W ctx = HudHUDAlreadyOwned.layout();
               OVERVIEW.open(a.length > 3 ? Float.parseFloat(a[2]) : ctx.width / 2.0F, a.length > 3 ? Float.parseFloat(a[3]) : ctx.height / 2.0F);
            }
            break;
         case "seam":
            HudColumn.f s = seam;
            int i = a.length > 1 ? Integer.parseInt(a[1]) : 0;
            if (s != null && i < s.buttons()) {
               float[] b = s.buttons[i];
               float x = b[0] + b[2] / 2.0F;
               float y = b[1] + b[3] / 2.0F;
               SEAM_ALPHA.snap(1.0F);
               devPointer(x, y);
               mouseClicked(x, y, 0);
               mouseReleased(x, y);
            }
            break;
         case "close":
            POPOVER.close();
            OVERVIEW.close();
            break;
         case "esc":
            keyPressed(256);
            break;
         default:
            for (HudColumn2 group : HudHUDAlreadyOwned.groups()) {
               if (!group.free()) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                     .info(
                        "HUD group {} {} [{}] at {},{} size {}",
                        new Object[]{group.id(), group.axis.get(), group.members.get(), group.x, group.y, group.scale()}
                     );
               }
            }
      }
   }

   public static String describe(HudElement element) {
      return String.format(
         Locale.ROOT,
         "%s at %.1f,%.1f size %.2f%s",
         element.id(),
         element.x,
         element.y,
         element.scale(),
         element.group != null ? " in " + element.group.id() : ""
      );
   }

   private static record a(List<HudElement> members, float x, float y) {
   }

   private static record b(boolean vertical, float position, float from, float to, boolean screenCenter) {
   }

   private static final class f {
      HudElement a;
      HudElement b;
      @Nullable
      HudColumn2 group;
      boolean vertical;
      float x;
      float y;
      float length;
      final float[] zone = new float[4];
      final float[] capsule = new float[4];
      final float[][] buttons = new float[2][4];
      final dev.purxiy.core.asset.AssetHelper_O[] hover = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};

      boolean same(HudColumn.f other) {
         return other != null && other.a == this.a && other.b == this.b && other.group == this.group;
      }

      int buttons() {
         return this.group != null ? 2 : 1;
      }
   }
}
