package dev.purxiy.hud;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class HudMergedGroup {
   static final float W = 206.0F;
   private static final float HEADER = 42.0F;
   private static final float FOOTER = 32.0F;
   private static final float ROW = 22.0F;
   private static final float SECTION = 19.0F;
   private static final float PAD = 11.0F;
   private static final float TEXT = 8.5F;
   private static final float RADIUS = 12.0F;
   private static final float GAP = 10.0F;
   private static final int[] SWATCHES = new int[]{-592897, -28744, -9444427, -10827521, -11654};
   @Nullable
   private dev.purxiy.hud.HudElement element;
   @Nullable
   private SettingGroup module;
   @Nullable
   private dev.purxiy.hud.HudElement anchorUnit;
   private final float[] anchor = new float[4];
   private int side;
   private boolean closing;
   private final List<HudMergedGroup.w> rows = new ArrayList<>();
   private final dev.purxiy.core.asset.AssetHelper_O appear = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 32.0F);
   private float scrollTarget;
   private float x;
   private float y;
   private float h;
   private float viewH;
   private float contentH;
   private final dev.purxiy.ui.canvas.UiCanvas frame = new dev.purxiy.ui.canvas.UiCanvas();
   private final dev.purxiy.ui.widget.WidgetHelper_X enabled = new dev.purxiy.ui.widget.WidgetHelper_X(false);
   private final dev.purxiy.core.asset.AssetHelper_O enabledHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O[] footerHover = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};
   private final float[][] footer = new float[2][4];
   private final float[] toggle = new float[4];
   @Nullable
   private HudMergedGroup.w pressed;
   private boolean pointerDown;

   boolean visible() {
      return this.module != null;
   }

   boolean active() {
      return this.module != null && !this.closing;
   }

   @Nullable
   dev.purxiy.hud.HudElement element() {
      return this.element;
   }

   float progress() {
      return this.module == null ? 0.0F : Math.max(0.0F, Math.min(1.0F, this.appear.value()));
   }

   boolean hand() {
      return this.visible() && this.frame.cursor() == dev.purxiy.ui.canvas.UiCanvas.e.HAND;
   }

   boolean contains(float mx, float my) {
      return this.active() && mx >= this.x && mx <= this.x + 206.0F && my >= this.y && my <= this.y + this.h;
   }

   void open(dev.purxiy.hud.HudElement element) {
      dev.purxiy.hud.HudElement unit = (dev.purxiy.hud.HudElement)(element.group != null ? element.group : element);
      this.openAt(element.settingsModule(), element, unit, unit.renderX.value(), unit.renderY.value(), unit.renderWidth(), unit.renderHeight());
   }

   void openAt(SettingGroup module, @Nullable dev.purxiy.hud.HudElement element, @Nullable dev.purxiy.hud.HudElement unit, float ax, float ay, float aw, float ah) {
      boolean switching = this.active();
      this.element = element;
      this.module = module;
      this.anchorUnit = unit;
      this.anchor[0] = ax;
      this.anchor[1] = ay;
      this.anchor[2] = aw;
      this.anchor[3] = ah;
      this.side = 0;
      this.closing = false;
      this.build(module, element);
      this.scroll.snap(0.0F);
      this.scrollTarget = 0.0F;
      this.enabled.snap(ModuleBridge.enabled(this.module.id()));
      if (!switching) {
         this.appear.snap(0.0F);
      }

      this.appear.target(1.0F);
      SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND, 1.05F, 0.8F);
   }

   void close() {
      if (this.active()) {
         this.closing = true;
         this.appear.target(0.0F);
         this.mouseUp();
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE, 1.05F, 0.6F);
      }
   }

   void reset() {
      this.element = null;
      this.module = null;
      this.closing = false;
      this.pressed = null;
      this.appear.snap(0.0F);
      this.rows.clear();
      this.anchorUnit = null;
   }

   private void build(SettingGroup module, @Nullable dev.purxiy.hud.HudElement element) {
      this.rows.clear();
      Set<dev.purxiy.core.setting.Setting<?>> layout = Collections.newSetFromMap(new IdentityHashMap<>());

      for (dev.purxiy.hud.HudElement part : HudHUDAlreadyOwned.elements()) {
         if (part.settingsModule() == module) {
            Collections.addAll(layout, part.size, part.background, part.opacity, part.posX, part.posY, part.placed);
         }
      }

      HudMergedGroup.Inner_x section = null;

      for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
         if (!layout.contains(setting)) {
            String title = module.sectionBefore(setting);
            if (title != null) {
               section = new HudMergedGroup.Inner_x(title);
               this.rows.add(section);
            }

            HudMergedGroup.w row = this.row(setting);
            if (row != null) {
               this.rows.add(row);
               if (section != null) {
                  section.members.add(row);
               }
            }
         }
      }

      if (element == null) {
         this.snapRows();
      } else {
         HudColumn2 group = element.group;
         dev.purxiy.hud.HudElement unit = (dev.purxiy.hud.HudElement)(group != null ? group : element);
         HudMergedGroup.Inner_x look = new HudMergedGroup.Inner_x(group != null ? "Merged group" : "Layout");
         this.rows.add(look);
         HudMergedGroup.w[] layoutRows = new HudMergedGroup.w[]{
            new HudMergedGroup.l(unit.size, () -> true, unit.size.name()),
            new HudMergedGroup.t(unit.background.name(), unit.background::enabled, unit.background::set, () -> true),
            new HudMergedGroup.l(unit.opacity, unit.background::enabled, "Opacity")
         };

         for (HudMergedGroup.w row : layoutRows) {
            this.rows.add(row);
            look.members.add(row);
         }

         if (group != null) {
            HudMergedGroup.w axis = new HudMergedGroup.z(group.axis, () -> true, "Direction");
            HudMergedGroup.w leave = new HudMergedGroup.d("Remove from group", "unlink", () -> {
               dev.purxiy.hud.HudColumn.detach(element);
               this.close();
            });
            this.rows.add(axis);
            this.rows.add(leave);
            look.members.add(axis);
            look.members.add(leave);
         }

         this.snapRows();
      }
   }

   private void snapRows() {
      for (HudMergedGroup.w row : this.rows) {
         row.presence.snap(row.visible() ? 1.0F : 0.0F);
      }
   }

   @Nullable
   private HudMergedGroup.w row(dev.purxiy.core.setting.Setting<?> setting) {
      if (setting instanceof dev.purxiy.core.setting.BooleanSetting b) {
         return new HudMergedGroup.t(b.name(), b::enabled, b::set, b::visible);
      } else if (setting instanceof dev.purxiy.core.setting.NumberSetting n) {
         return new HudMergedGroup.l(n, n::visible, n.name());
      } else if (setting instanceof dev.purxiy.core.setting.ModeSetting m) {
         return new HudMergedGroup.z(m, m::visible, m.name());
      } else {
         return (HudMergedGroup.w)(setting instanceof ColorSetting c ? new HudMergedGroup.c(c) : new HudMergedGroup.b(setting));
      }
   }

   void render(dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.hud.HudHelper_W ctx, float mx, float my, float dt, float time) {
      dev.purxiy.hud.HudElement element = this.element;
      SettingGroup module = this.module;
      if (module != null) {
         float e = this.appear.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(dt));
         if (this.closing && e < 0.02F) {
            this.reset();
         } else {
            this.frame.begin(c, time, dt, mx, my, this.pointerDown);
            this.frame.mask(this.closing);
            float content = 0.0F;

            for (HudMergedGroup.w row : this.rows) {
               row.presence.target(row.visible() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(dt));
               content += row.height() * row.amount();
            }

            this.contentH = content + 4.0F;
            float maxView = Math.max(80.0F, Math.min(ctx.height * 0.72F, ctx.height - 24.0F) - 42.0F - 32.0F);
            this.viewH = Math.min(this.contentH, maxView);
            this.h = 42.0F + this.viewH + 32.0F;
            this.place(ctx);
            float limit = Math.max(0.0F, this.contentH - this.viewH);
            this.scrollTarget = Math.max(0.0F, Math.min(limit, this.scrollTarget));
            float scrolled = this.scroll.target(this.scrollTarget).update(dt);
            float k = AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, e)));
            float px = this.side == 1 ? this.x : (this.side == -1 ? this.x + 206.0F : this.x + 103.0F);
            float py = this.side == 2 ? this.y : (this.side == -2 ? this.y + this.h : this.y + Math.min(this.h / 2.0F, 40.0F));
            float slide = (1.0F - k) * 8.0F;
            c.push();
            c.translate(this.side == 1 ? -slide : (this.side == -1 ? slide : 0.0F), this.side == 2 ? -slide : (this.side == -2 ? slide : 0.0F));
            c.scaleAround(0.94F + 0.06F * k, px, py);
            c.pushAlpha(Math.min(1.0F, e * 1.4F));
            dev.purxiy.ui.canvas.CanvasNone.surface(c, this.x, this.y, 206.0F, this.h, 12.0F, 0.7F, 0.35F);
            this.header(c, element, module, dt);
            float top = this.y + 42.0F;
            c.rect(this.x + 11.0F, top - 0.5F, 184.0F, 1.0F, 318767103);
            c.pushClip(this.x, top, 206.0F, this.viewH);
            float ry = top + 2.0F - scrolled;

            for (HudMergedGroup.w row : this.rows) {
               float a = row.amount();
               if (a <= 0.01F) {
                  row.y = Float.NaN;
               } else {
                  row.y = ry;
                  if (ry + row.height() > top - 2.0F && ry < top + this.viewH + 2.0F) {
                     c.pushAlpha(a);
                     row.render(c, this.x + 11.0F, ry, 184.0F, this.frame, dt);
                     c.popAlpha();
                  }

                  ry += row.height() * a;
               }
            }

            c.popClip();
            if (limit > 0.5F) {
               float track = this.viewH - 8.0F;
               float bar = Math.max(14.0F, track * this.viewH / this.contentH);
               float at = top + 4.0F + (track - bar) * (scrolled / limit);
               c.roundRect(this.x + 206.0F - 4.5F, at, 2.0F, bar, 1.0F, 872415231);
            }

            this.footer(c, element, dt);
            c.popAlpha();
            c.pop();
         }
      }
   }

   private void place(dev.purxiy.hud.HudHelper_W ctx) {
      dev.purxiy.hud.HudElement unit = this.anchorUnit;
      if (unit != null && unit.laidOut) {
         this.anchor[0] = unit.renderX.value();
         this.anchor[1] = unit.renderY.value();
         this.anchor[2] = unit.renderWidth();
         this.anchor[3] = unit.renderHeight();
      }

      float ax = this.anchor[0];
      float ay = this.anchor[1];
      float aw = this.anchor[2];
      float ah = this.anchor[3];
      boolean right = ax + aw + 10.0F + 206.0F <= ctx.width - 6.0F;
      boolean left = ax - 10.0F - 206.0F >= 6.0F;
      if (this.side == 0 || this.side == 1 && !right || this.side == -1 && !left) {
         boolean preferRight = ax + aw / 2.0F < ctx.width / 2.0F;
         this.side = !right || !preferRight && left ? (left ? -1 : (ay + ah / 2.0F < ctx.height / 2.0F ? 2 : -2)) : 1;
      }

      switch (this.side) {
         case -1:
            this.x = ax - 10.0F - 206.0F;
            break;
         case 1:
            this.x = ax + aw + 10.0F;
            break;
         default:
            this.x = clamp(ax + aw / 2.0F - 103.0F, 6.0F, ctx.width - 6.0F - 206.0F);
      }

      if (Math.abs(this.side) == 1) {
         this.y = clamp(ay - 4.0F, 6.0F, ctx.height - 6.0F - this.h);
      } else {
         this.y = this.side == 2 ? Math.min(ay + ah + 10.0F, ctx.height - 6.0F - this.h) : Math.max(6.0F, ay - 10.0F - this.h);
      }
   }

   private void header(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable dev.purxiy.hud.HudElement element, SettingGroup module, float dt) {
      float hx = this.x + 11.0F;
      float cy = this.y + 21.0F;
      boolean on = ModuleBridge.enabled(module.id()) || !module.toggleable();
      dev.purxiy.ui.canvas.CanvasNone.iconTile(c, hx, cy - 11.0F, 22.0F, 7.0F, element != null ? element.icon() : module.icon(), on ? 1.0F : 0.0F, 0.0F);
      float textX = hx + 22.0F + 9.0F;
      float room = 195.0F - (textX - this.x) - (float)(module.toggleable() ? 30 : 0);
      HudColumn2 group = element != null ? element.group : null;
      String sub = group != null ? merged(group, element) : module.description();
      String name = element != null ? element.name() : module.name();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, 10.0F, room, 0.0F),
         textX,
         cy - 5.5F,
         10.0F,
         ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, sub, 7.5F, room, 0.0F),
         textX,
         cy + 6.5F,
         7.5F,
         ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      if (module.toggleable()) {
         float sw = 24.0F;
         float sh = 13.0F;
         float sx = this.x + 206.0F - 11.0F - sw;
         float sy = cy - sh / 2.0F;
         this.toggle[0] = sx - 4.0F;
         this.toggle[1] = sy - 4.0F;
         this.toggle[2] = sw + 8.0F;
         this.toggle[3] = sh + 8.0F;
         boolean hover = this.frame.hover(this.toggle, sx - 4.0F, sy - 4.0F, sw + 8.0F, sh + 8.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         this.enabledHover.target(hover ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         this.enabled.render(this.frame, sx, sy, sw, sh, ModuleBridge.enabled(module.id()), hover, false);
      } else {
         this.toggle[2] = 0.0F;
      }
   }

   private static String merged(HudColumn2 group, dev.purxiy.hud.HudElement element) {
      StringBuilder others = new StringBuilder();

      for (dev.purxiy.hud.HudElement member : group.list) {
         if (member != element) {
            if (!others.isEmpty()) {
               others.append(", ");
            }

            others.append(dev.purxiy.core.i18n.I18n.tr(member.name()));
         }
      }

      return dev.purxiy.core.i18n.I18n.tr("Merged with") + " " + others;
   }

   private void footer(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable dev.purxiy.hud.HudElement element, float dt) {
      float fy = this.y + this.h - 32.0F;
      c.rect(this.x + 11.0F, fy, 184.0F, 1.0F, 318767103);
      float bh = 18.0F;
      float cy = fy + 16.0F;
      String[] labels = new String[]{"Centre", "All settings"};
      String[] icons = new String[]{"align-center-horizontal", "sliders-horizontal"};
      float right = this.x + 206.0F - 11.0F;
      boolean centre = element != null && (element.group != null ? element.group.arranged() : element.arranged());
      this.footer[0][2] = 0.0F;

      for (int i = 1; i >= (centre ? 0 : 1); i--) {
         float bw = 25.0F + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, labels[i], 8.0F) + 10.0F;
         float bx = i == 1 ? right - bw : this.x + 11.0F;
         float[] r = this.footer[i];
         r[0] = bx;
         r[1] = cy - bh / 2.0F;
         r[2] = bw;
         r[3] = bh;
         boolean hover = this.frame.hover(r, bx, r[1], bw, bh, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.footerHover[i].target(hover ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         if (i == 1) {
            c.roundRectGradient(
               bx,
               r[1],
               bw,
               bh,
               bh / 2.0F,
               0.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.55F + 0.35F * hv),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.55F + 0.35F * hv)
            );
         } else {
            c.roundRect(bx, r[1], bw, bh, bh / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 587202559, hv));
         }

         c.roundRectOutline(bx, r[1], bw, bh, bh / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 872415231, hv));
         int color = i == 1 ? ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv);
         c.icon(icons[i], bx + 10.0F + 5.0F, cy, 10.0F, color);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, labels[i], bx + 10.0F + 10.0F + 5.0F, cy, 8.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   boolean mouseDown(float mx, float my, int button) {
      dev.purxiy.hud.HudElement element = this.element;
      SettingGroup module = this.module;
      if (!this.contains(mx, my) || module == null) {
         return false;
      } else if (button != 0) {
         return true;
      } else {
         this.pointerDown = true;
         if (inside(this.toggle, mx, my)) {
            ModuleBridge.requestEnabled(module.id(), !ModuleBridge.enabled(module.id()));
            SoundHelper_V.play(ModuleBridge.enabled(module.id()) ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return true;
         } else if (element != null && inside(this.footer[0], mx, my)) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT, 1.0F, 0.7F);
            dev.purxiy.hud.HudColumn.centre((dev.purxiy.hud.HudElement)(element.group != null ? element.group : element));
            return true;
         } else if (inside(this.footer[1], mx, my)) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
            class_310 mc = class_310.method_1551();
            mc.method_1507(new dev.purxiy.ui.screen.ClickGuiScreen(mc.field_1755, module));
            return true;
         } else {
            float top = this.y + 42.0F;
            if (!(my < top) && !(my > top + this.viewH)) {
               for (HudMergedGroup.w row : this.rows) {
                  if (!Float.isNaN(row.y) && row.amount() > 0.5F && my >= row.y && my < row.y + row.height() && row.mouseDown(mx, my)) {
                     this.pressed = row;
                     return true;
                  }
               }

               return true;
            } else {
               return true;
            }
         }
      }
   }

   void mouseDrag(float mx, float my) {
      if (this.pressed != null) {
         this.pressed.mouseDrag(mx, my);
      }
   }

   void mouseUp() {
      this.pointerDown = false;
      if (this.pressed != null) {
         this.pressed.mouseUp();
         this.pressed = null;
      }
   }

   boolean dragging() {
      return this.pressed != null;
   }

   boolean scroll(float mx, float my, double amount) {
      if (!this.contains(mx, my)) {
         return false;
      } else {
         this.scrollTarget -= (float)amount * 22.0F * 1.5F;
         return true;
      }
   }

   private static boolean inside(float[] r, float x, float y) {
      return r[2] > 0.0F && x >= r[0] && x <= r[0] + r[2] && y >= r[1] && y <= r[1] + r[3];
   }

   private static float clamp(float v, float min, float max) {
      return max < min ? (min + max) / 2.0F : Math.max(min, Math.min(max, v));
   }

   private final class b extends HudMergedGroup.w {
      private final dev.purxiy.core.setting.Setting<?> setting;

      b(dev.purxiy.core.setting.Setting<?> setting) {
         this.setting = setting;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         float hv = this.highlight(c, f, x, y, w, dt);
         if (f.inside(x - 5.0F, y + 1.0F, w + 10.0F, 20.0F)) {
            f.claim(this, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float cy = y + 11.0F;
         String open = "In menu";
         float ow = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, open, 7.5F);
         label(c, this.setting.name(), x, cy, w - ow - 22.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));
         int color = dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.PURPLE, ThemePalette.MAGENTA, hv);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, open, x + w - 10.0F, cy, 7.5F, color, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.icon("chevron-right", x + w - 4.0F, cy, 8.0F, color);
      }

      @Override
      boolean mouseDown(float mx, float my) {
         SettingGroup module = HudMergedGroup.this.module;
         if (module != null) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
            class_310 mc = class_310.method_1551();
            mc.method_1507(new dev.purxiy.ui.screen.ClickGuiScreen(mc.field_1755, module));
         }

         return false;
      }
   }

   private static final class c extends HudMergedGroup.w {
      private static final float SPACING = 12.5F;
      private final ColorSetting setting;
      private float left;
      private int count;

      c(ColorSetting setting) {
         this.setting = setting;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      private int first() {
         return this.setting.themed() ? 1 : 0;
      }

      private boolean custom() {
         if (this.setting.following()) {
            return false;
         } else {
            for (int swatch : HudMergedGroup.SWATCHES) {
               if ((swatch | 0xFF000000) == (this.setting.argb() | 0xFF000000)) {
                  return false;
               }
            }

            return true;
         }
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         float hv = this.highlight(c, f, x, y, w, dt);
         float cy = y + 11.0F;
         boolean custom = this.custom();
         int first = this.first();
         this.count = first + HudMergedGroup.SWATCHES.length + (custom ? 1 : 0);
         this.left = x + w - (float)this.count * 12.5F + 1.5F;
         label(c, this.setting.name(), x, cy, w - (float)this.count * 12.5F - 8.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));

         for (int i = 0; i < this.count; i++) {
            boolean accent = i < first;
            int j = i - first;
            int color = accent
               ? ThemeUniforms.follow(this.setting.defaultValue()) | 0xFF000000
               : (j < HudMergedGroup.SWATCHES.length ? HudMergedGroup.SWATCHES[j] : this.setting.argb() | 0xFF000000);
            float sx = this.left + (float)i * 12.5F + 6.25F - 1.5F;
            boolean selected = accent ? this.setting.following() : !this.setting.following() && (color | 0xFF000000) == (this.setting.argb() | 0xFF000000);
            boolean over = f.inside(sx - 6.25F, y, 12.5F, 22.0F);
            if (over) {
               f.claim(this, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }

            float r = 3.8F + (over ? 0.6F : 0.0F);
            if (selected) {
               c.ring(sx, cy, r + 2.2F, 1.2F, -419430401);
            }

            if (accent) {
               c.arc(sx, cy, r, 1.4F, -90.0F, 360.0F, ThemePalette.INDIGO, ThemePalette.PINK, false);
               c.circle(sx, cy, r - 1.4F, color);
            } else {
               c.circle(sx, cy, r, color);
            }
         }
      }

      @Override
      boolean mouseDown(float mx, float my) {
         int i = (int)Math.floor((double)((mx - this.left + 1.5F) / 12.5F));
         int first = this.first();
         if (i >= 0 && i < this.count && i < first + HudMergedGroup.SWATCHES.length) {
            if (i < first) {
               this.setting.follow();
            } else {
               int color = HudMergedGroup.SWATCHES[i - first];
               this.setting.set(this.setting.allowsAlpha() ? this.setting.argb() & 0xFF000000 | color & 16777215 : color);
            }

            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
            return false;
         } else {
            return false;
         }
      }
   }

   private static final class d extends HudMergedGroup.w {
      private final String label;
      private final String icon;
      private final Runnable action;

      d(String label, String icon, Runnable action) {
         this.label = label;
         this.icon = icon;
         this.action = action;
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         float bh = 17.0F;
         float by = y + 11.0F - bh / 2.0F;
         boolean over = f.inside(x, by, w, bh);
         if (over) {
            f.claim(this, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float hv = this.hover.target(over ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         c.roundRect(x, by, w, bh, bh / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(268435455, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PINK, 0.16F), hv));
         c.roundRectOutline(x, by, w, bh, bh / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PINK, 0.5F), hv));
         int color = dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv);
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.label, 8.0F);
         float cx = x + w / 2.0F - (tw + 14.0F) / 2.0F;
         c.icon(this.icon, cx + 5.0F, by + bh / 2.0F, 9.0F, color);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.label, cx + 14.0F, by + bh / 2.0F, 8.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }

      @Override
      boolean mouseDown(float mx, float my) {
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         this.action.run();
         return false;
      }
   }

   private static final class l extends HudMergedGroup.w {
      private static final float TRACK = 74.0F;
      private final dev.purxiy.core.setting.NumberSetting setting;
      private final BooleanSupplier shown;
      private final String name;
      private final dev.purxiy.core.asset.AssetHelper_O knob;
      private final dev.purxiy.core.asset.AssetHelper_O active = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      private boolean dragging;
      private float trackX;

      l(dev.purxiy.core.setting.NumberSetting setting, BooleanSupplier shown, String name) {
         this.setting = setting;
         this.shown = shown;
         this.name = name;
         this.knob = dev.purxiy.core.asset.AssetHelper_O.snappy((float)setting.normalized());
      }

      @Override
      boolean visible() {
         return this.shown.getAsBoolean();
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         float hv = this.highlight(c, f, x, y, w, dt);
         float cy = y + 11.0F;
         float value = (float)this.setting.normalized();
         if (this.dragging) {
            this.knob.snap(value);
         } else {
            this.knob.target(value).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
         }

         float act = this.active.target(this.dragging ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
         this.trackX = x + w - 74.0F - 3.0F;
         String shown = this.setting.display();
         float valueW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, shown, 7.5F);
         label(c, this.name, x, cy, w - 74.0F - valueW - 18.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            shown,
            this.trackX - 7.0F,
            cy + dev.purxiy.gfx.font.FontInterRegular.MEDIUM.capHeight * 8.5F * 0.5F,
            7.5F,
            dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, Math.max(hv, act)),
            dev.purxiy.gfx.font.FontMode2.RIGHT,
            dev.purxiy.gfx.font.FontMode.BASELINE
         );
         if (f.inside(this.trackX - 6.0F, y, 86.0F, 22.0F)) {
            f.claim(this, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float th = 3.0F;
         float k = Math.max(0.0F, Math.min(1.0F, this.knob.value()));
         float kx = this.trackX + 74.0F * k;
         c.roundRect(this.trackX, cy - th / 2.0F, 74.0F, th, th / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(536870911, 738197503, hv));
         c.roundRectGradient(this.trackX, cy - th / 2.0F, Math.max(th, kx - this.trackX), th, th / 2.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         float r = 4.3F + 0.7F * hv + 0.8F * act;
         if (act > 0.01F) {
            c.glowCircle(kx, cy, r, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.4F * act));
         }

         c.shadow(kx - r, cy - r, r * 2.0F, r * 2.0F, r, 5.0F, 0.0F, 0.0F, 1.0F, 1711276032);
         c.circle(kx, cy, r, -1);
      }

      @Override
      boolean mouseDown(float mx, float my) {
         if (!(mx < this.trackX - 6.0F) && !(mx > this.trackX + 74.0F + 6.0F)) {
            this.dragging = true;
            this.apply(mx);
            return true;
         } else {
            return false;
         }
      }

      @Override
      void mouseDrag(float mx, float my) {
         if (this.dragging) {
            this.apply(mx);
         }
      }

      @Override
      void mouseUp() {
         this.dragging = false;
      }

      private void apply(float mx) {
         double before = this.setting.get();
         this.setting.setNormalized((double)((mx - this.trackX) / 74.0F));
         if (this.setting.get() != before) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SLIDER_TICK, 0.85F + 0.45F * (float)this.setting.normalized(), 0.8F);
         }
      }
   }

   private final class t extends HudMergedGroup.w {
      private final String name;
      private final BooleanSupplier value;
      private final Consumer<Boolean> setter;
      private final BooleanSupplier shown;
      private final dev.purxiy.ui.widget.WidgetHelper_X toggle;
      private float x;
      private float w;

      t(String name, BooleanSupplier value, Consumer<Boolean> setter, BooleanSupplier shown) {
         this.name = name;
         this.value = value;
         this.setter = setter;
         this.shown = shown;
         this.toggle = new dev.purxiy.ui.widget.WidgetHelper_X(value.getAsBoolean());
      }

      @Override
      boolean visible() {
         return this.shown.getAsBoolean();
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         this.x = x;
         this.w = w;
         float hv = this.highlight(c, f, x, y, w, dt);
         if (f.inside(x - 5.0F, y + 1.0F, w + 10.0F, 20.0F)) {
            f.claim(this, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float cy = y + 11.0F;
         label(c, this.name, x, cy, w - 34.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));
         this.toggle.render(f, x + w - 22.0F, cy - 6.0F, 22.0F, 12.0F, this.value.getAsBoolean(), hv > 0.5F, false);
      }

      @Override
      boolean mouseDown(float mx, float my) {
         if (!(mx < this.x - 5.0F) && !(mx > this.x + this.w + 5.0F)) {
            boolean next = !this.value.getAsBoolean();
            this.setter.accept(next);
            SoundHelper_V.play(next ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return false;
         } else {
            return false;
         }
      }
   }

   private abstract static class w {
      final dev.purxiy.core.asset.AssetHelper_O presence = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      float y = Float.NaN;

      float height() {
         return 22.0F;
      }

      float amount() {
         return Math.max(0.0F, Math.min(1.0F, this.presence.value()));
      }

      boolean visible() {
         return true;
      }

      abstract void render(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, dev.purxiy.ui.canvas.UiCanvas var5, float var6);

      boolean mouseDown(float mx, float my) {
         return false;
      }

      void mouseDrag(float mx, float my) {
      }

      void mouseUp() {
      }

      static void label(dev.purxiy.gfx.GfxAlphaDepth c, String text, float x, float cy, float room, int color) {
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, 8.5F, room, 0.0F),
            x,
            cy,
            8.5F,
            color,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      final float highlight(dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float dt) {
         boolean over = f.inside(x - 5.0F, y + 1.0F, w + 10.0F, this.height() - 2.0F);
         float hv = this.hover.target(over ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         if (hv > 0.01F) {
            c.roundRect(x - 5.0F, y + 1.0F, w + 10.0F, this.height() - 2.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.045F * hv));
         }

         return hv;
      }
   }

   private static final class Inner_x extends HudMergedGroup.w {
      final String title;
      final List<HudMergedGroup.w> members = new ArrayList<>();

      Inner_x(String title) {
         this.title = title;
      }

      @Override
      float height() {
         return 19.0F;
      }

      @Override
      boolean visible() {
         for (HudMergedGroup.w row : this.members) {
            if (row.visible()) {
               return true;
            }
         }

         return this.members.isEmpty();
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         String text = dev.purxiy.core.i18n.I18n.tr(this.title).toUpperCase(Locale.ROOT);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, x, y + 19.0F - 6.0F, 6.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.08F);
      }
   }

   private static final class z extends HudMergedGroup.w {
      private static final float H = 15.0F;
      private final dev.purxiy.core.setting.ModeSetting setting;
      private final BooleanSupplier shown;
      private final String name;
      private final dev.purxiy.core.asset.AssetHelper_O highlightX = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      private final dev.purxiy.core.asset.AssetHelper_O highlightW = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      private final float[] optionX;
      private final float[] optionW;
      private boolean first = true;
      private float left;
      private float right;
      private float boxW;

      z(dev.purxiy.core.setting.ModeSetting setting, BooleanSupplier shown, String name) {
         this.setting = setting;
         this.shown = shown;
         this.name = name;
         this.optionX = new float[setting.modes().size()];
         this.optionW = new float[setting.modes().size()];
      }

      @Override
      boolean visible() {
         return this.shown.getAsBoolean();
      }

      private boolean segmented() {
         if (this.setting.modes().size() > 3) {
            return false;
         } else {
            float w = 4.0F;

            for (String mode : this.setting.modes()) {
               w += dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(mode, 7.5F) + 12.0F;
            }

            return w <= 112.0F;
         }
      }

      @Override
      void render(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, dev.purxiy.ui.canvas.UiCanvas f, float dt) {
         float hv = this.highlight(c, f, x, y, w, dt);
         float cy = y + 11.0F;
         float by = cy - 7.5F;
         List<String> modes = this.setting.modes();
         int selected = this.setting.index();
         this.right = x + w;
         if (this.segmented()) {
            float total = 4.0F;

            for (int i = 0; i < modes.size(); i++) {
               this.optionW[i] = dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(modes.get(i), 7.5F) + 12.0F;
               total += this.optionW[i];
            }

            this.boxW = total;
            this.left = x + w - total;
            label(c, this.name, x, cy, w - total - 8.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));
            c.roundRect(this.left, by, total, 15.0F, 7.5F, 352321535);
            float ox = this.left + 2.0F;

            for (int i = 0; i < modes.size(); i++) {
               this.optionX[i] = ox;
               ox += this.optionW[i];
            }

            if (this.first) {
               this.highlightX.snap(this.optionX[selected] - this.left);
               this.highlightW.snap(this.optionW[selected]);
               this.first = false;
            }

            float hx = this.left + this.highlightX.target(this.optionX[selected] - this.left).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
            float hw = this.highlightW.target(this.optionW[selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
            c.roundRectGradient(hx, by + 2.0F, hw, 11.0F, 5.5F, 0.0F, ThemePalette.INDIGO, ThemePalette.PURPLE);

            for (int i = 0; i < modes.size(); i++) {
               boolean over = f.inside(this.optionX[i], by, this.optionW[i], 15.0F);
               if (over) {
                  f.claim(this.optionX, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               }

               int color = i == selected ? ThemePalette.TEXT : (over ? dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, 0.7F) : ThemePalette.TEXT_2);
               c.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  modes.get(i),
                  this.optionX[i] + this.optionW[i] / 2.0F,
                  cy,
                  7.5F,
                  color,
                  dev.purxiy.gfx.font.FontMode2.CENTER,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }
         } else {
            float widest = 0.0F;

            for (String mode : modes) {
               widest = Math.max(widest, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(mode, 7.5F));
            }

            float bw = Math.min(widest + 34.0F, w * 0.62F);
            this.boxW = bw;
            this.left = x + w - bw;
            label(c, this.name, x, cy, w - bw - 8.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT, -1, hv));
            c.roundRect(this.left, by, bw, 15.0F, 7.5F, 352321535);
            boolean over = f.inside(this.left, by, bw, 15.0F);
            if (over) {
               f.claim(this.optionX, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }

            boolean back = over && f.mouseX < this.left + 14.0F;
            boolean ahead = over && !back;
            c.icon("chevron-left", this.left + 8.0F, cy, 8.0F, back ? ThemePalette.TEXT : ThemePalette.TEXT_3);
            c.icon("chevron-right", this.left + bw - 8.0F, cy, 8.0F, ahead ? ThemePalette.TEXT : ThemePalette.TEXT_3);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, modes.get(selected), 7.5F, bw - 30.0F, 0.0F),
               this.left + bw / 2.0F,
               cy,
               7.5F,
               ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
      }

      @Override
      boolean mouseDown(float mx, float my) {
         if (!(mx < this.left) && !(mx > this.right)) {
            if (this.segmented()) {
               for (int i = 0; i < this.optionX.length; i++) {
                  if (mx >= this.optionX[i] && mx < this.optionX[i] + this.optionW[i] && i != this.setting.index()) {
                     this.setting.select(i);
                     SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
                  }
               }
            } else {
               this.setting.select(this.setting.index() + (mx < this.left + 14.0F ? -1 : 1));
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
            }

            return false;
         } else {
            return false;
         }
      }
   }
}
