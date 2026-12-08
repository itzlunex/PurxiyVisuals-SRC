package dev.purxiy.ui.screen;

import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.SettingColors;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.widget.WidgetHelper_R;
import dev.purxiy.loader.fabric.ModuleBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;

final class ScreenEnabled {
   private static final float MAX_WIDTH = 620.0F;
   private static final float HEADER = 108.0F;
   private static final float FOOTER = 52.0F;
   private static final float PAD = 28.0F;
   private static final float ROW = 58.0F;
   private static final float DOCK_WIDTH = 440.0F;
   private static final float DOCK_HEADER = 84.0F;
   private static final float DOCK_MARGIN = 22.0F;
   private static final float DOCK_WIDTH_RIGHT = 392.0F;
   final SettingGroup module;
   private final dev.purxiy.ui.screen.ScreenChevronRight origin;
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 250.0F, 29.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O closeHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O resetHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final List<ScreenEnabled.u> rows = new ArrayList<>();
   private final Object closeKey = new Object();
   private final Object resetKey = new Object();
   private boolean closing;
   private float scrollTarget;
   private float maxScroll;
   private float px;
   private float py;
   private float pw;
   private float ph;
   private float rowsTop;
   private float rowsBottom;
   @Nullable
   private dev.purxiy.ui.screen.ScreenCustomNames sheet;
   @Nullable
   private ScreenChosen picker;
   private final dev.purxiy.core.asset.AssetHelper_O dock = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 190.0F, 25.0F);
   private boolean studioOpen;
   private final dev.purxiy.core.asset.AssetHelper_O live = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);

   ScreenEnabled(SettingGroup module, dev.purxiy.ui.screen.ScreenChevronRight origin) {
      this.module = module;
      this.origin = origin;
      this.open.target(1.0F);
      if (module.toggleable()) {
         this.rows.add(new ScreenEnabled.f("Enabled", "Turn " + module.name() + " on or off", module::switchedOn, module::setEnabled, () -> true));
      }

      if (ModuleBridge.supportsEditor(module.id())) {
         this.rows.add(new ScreenEnabled.e(module));
      }

      if (dev.purxiy.loader.fabric.FabricListener_C.supports(module.id())) {
         this.rows.add(new ScreenEnabled.w(module.id()));
      }

      ScreenEnabled.b section = null;

      for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
         String title = module.sectionBefore(setting);
         if (title != null) {
            section = new ScreenEnabled.b(title);
            this.rows.add(section);
         }

         ScreenEnabled.u row = null;
         if (setting instanceof BooleanSetting b) {
            row = new ScreenEnabled.f(b.name(), b.description(), b::enabled, b::set, b::visible);
         } else if (setting instanceof dev.purxiy.core.setting.NumberSetting n) {
            row = (ScreenEnabled.u)(n.slots() != null ? new ScreenEnabled.d(n) : new ScreenEnabled.m(n));
         } else if (setting instanceof dev.purxiy.core.setting.ModeSetting m) {
            row = (ScreenEnabled.u)(module.id().equals("interface") && setting.id().equals("logo") ? new ScreenEnabled.l(m) : new ScreenEnabled.v(m));
         } else if (setting instanceof dev.purxiy.core.setting.ColorSetting c) {
            row = (ScreenEnabled.u)(module.id().equals("interface") && setting.id().equals("accent") ? new ScreenEnabled.j(c) : new ScreenEnabled.h(c));
         } else if (setting instanceof dev.purxiy.core.setting.StringSetting t) {
            row = new ScreenEnabled.i(t);
         } else if (setting instanceof dev.purxiy.core.setting.SettingFrom n) {
            row = new ScreenEnabled.c(n, () -> this.openSheet(() -> new dev.purxiy.ui.screen.ScreenCustomNames(n)), () -> n.get().size() + " names");
         } else if (setting instanceof dev.purxiy.core.setting.StringListSetting p) {
            row = new ScreenEnabled.c(p, () -> this.openSheet(() -> new dev.purxiy.ui.screen.ScreenCustomNames(p)), () -> p.names().size() + " players");
         } else if (setting instanceof SettingColors s) {
            row = new ScreenEnabled.o(s, this::openPicker, () -> this.picker);
         } else if (setting instanceof dev.purxiy.core.setting.IntSetting k) {
            row = new ScreenEnabled.y(k);
         }

         if (row != null) {
            this.rows.add(row);
            if (section != null) {
               section.members.add(row);
            }
         }
      }

      if (module.toggleable()) {
         this.rows.add(new ScreenEnabled.y(module));
      }
   }

   float progress() {
      return this.open.value();
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.015F;
   }

   void close() {
      this.closeStudio();
      if (this.sheet != null) {
         this.sheet.close();
      }

      if (this.picker != null) {
         this.picker.close();
      }

      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   @Nullable
   ScreenListener_T studio() {
      return this.studioOpen ? this.module.studio() : null;
   }

   float docked() {
      return Math.max(0.0F, Math.min(1.0F, this.dock.value()));
   }

   boolean contains(float mx, float my) {
      return mx >= this.px && mx <= this.px + this.pw && my >= this.py && my <= this.py + this.ph;
   }

   float right() {
      return this.px + this.pw;
   }

   float left() {
      return this.px;
   }

   void openStudio() {
      ScreenListener_T studio = this.module.studio();
      if (studio != null && !this.studioOpen && !this.closing) {
         this.studioOpen = true;
         this.dock.target(1.0F);
         this.scrollTarget = 0.0F;
         studio.setOpen(true);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   void closeStudio() {
      ScreenListener_T studio = this.module.studio();
      if (this.studioOpen && studio != null) {
         this.studioOpen = false;
         this.dock.target(0.0F);
         studio.setOpen(false);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   private void openSheet(Supplier<dev.purxiy.ui.screen.ScreenCustomNames> sheet) {
      if (this.sheet == null && !this.closing) {
         this.sheet = sheet.get();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void openPicker(SettingColors setting, float[] from) {
      if (this.picker == null && this.sheet == null && !this.closing) {
         this.picker = new ScreenChosen(setting, from[0], from[1], from[2], from[3]);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   @Nullable
   private ScreenChosen activePicker() {
      return this.picker != null && !this.picker.closing() ? this.picker : null;
   }

   @Nullable
   private dev.purxiy.ui.screen.ScreenCustomNames activeSheet() {
      return this.sheet != null && !this.sheet.closing() ? this.sheet : null;
   }

   boolean busy() {
      if (this.sheet == null && this.picker == null) {
         for (ScreenEnabled.u row : this.rows) {
            if (row.capturesKeys()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   boolean creamyPreviewAt(float mx, float my) {
      if (!this.closing && this.module.id().equals("creamy_keys") && !(my < this.rowsTop) && !(my >= this.rowsBottom)) {
         for (ScreenEnabled.u row : this.rows) {
            if (row instanceof ScreenEnabled.w && my >= row.y && my < row.y + row.height()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f) {
      boolean masked = f.masked();
      if (this.sheet != null || this.picker != null) {
         f.mask(true);
      }

      this.renderPanel(f);
      f.mask(masked);
      if (this.sheet != null) {
         this.sheet.render(f);
         if (this.sheet.finished()) {
            this.sheet = null;
         }
      }

      if (this.picker != null) {
         this.picker.render(f);
         if (this.picker.finished()) {
            this.picker = null;
         }
      }
   }

   private void renderPanel(dev.purxiy.ui.canvas.UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float qc = Math.max(0.0F, Math.min(1.0F, q));
      float w = c.width();
      float h = c.height();
      float rowsH = 0.0F;

      for (ScreenEnabled.u row : this.rows) {
         row.presence.target(row.visible() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
         rowsH += row.height();
      }

      float d = this.dock.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float dc = Math.max(0.0F, Math.min(1.0F, d));
      float header = lerp(108.0F, 84.0F, dc);
      float top = 76.0F;
      float bottom = h - 34.0F;
      float centredW = Math.min(620.0F, w - 96.0F);
      float centredH = Math.min(bottom - top, 108.0F + rowsH + 52.0F + 8.0F);
      ScreenListener_T docking = this.module.studio();
      ScreenListener_T.q place = docking != null ? docking.dock() : ScreenListener_T.q.TOP_LEFT;
      boolean upright = place == ScreenListener_T.q.RIGHT;
      float dockedW = upright ? Math.min(392.0F, w * 0.34F) : Math.min(440.0F, w * 0.42F);
      float dockedH = Math.min(h - 44.0F, 84.0F + rowsH + 52.0F + 8.0F);
      this.pw = lerp(centredW, dockedW, d);
      this.ph = lerp(centredH, dockedH, d);
      this.px = lerp(w / 2.0F - centredW / 2.0F, place.right() ? w - 22.0F - dockedW : 22.0F, d);
      this.py = lerp(Math.max(top, Math.min(h / 2.0F - centredH / 2.0F, bottom - centredH)), upright ? Math.max(22.0F, h / 2.0F - dockedH / 2.0F) : 22.0F, d);
      c.rect(0.0F, 0.0F, w, h, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16514294), 0.38F * qc * (1.0F - dc)));
      c.captureBackdrop();
      dev.purxiy.ui.screen.ScreenChevronRight o = this.origin;
      float x = lerp(o.x, this.px, q);
      float y = lerp(o.y, this.py, q);
      float sw = lerp(o.w, this.pw, q);
      float sh = lerp(112.0F, this.ph, q);
      float r = lerp(18.0F, 24.0F, qc);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, sw, sh, r, lerp(0.3F, 1.0F, qc), this.module.switchedOn() ? 0.35F : 0.12F);
      if (dc > 0.01F) {
         c.roundRect(x, y, sw, sh, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16119788), 0.5F * dc));
      }

      float pad = lerp(28.0F, 22.0F, dc);
      float iconSize = lerp(40.0F, lerp(52.0F, 42.0F, dc), q);
      dev.purxiy.ui.canvas.CanvasNone.iconTile(
         c,
         lerp(o.x + 18.0F, this.px + pad, q),
         lerp(o.y + 18.0F, this.py + pad, q),
         iconSize,
         lerp(12.0F, lerp(15.0F, 13.0F, dc), q),
         this.module.icon(),
         this.module.switchedOn() ? 1.0F : 0.0F,
         0.0F
      );
      float textX = this.px + pad + lerp(70.0F, 56.0F, dc);
      float nameSize = lerp(14.5F, lerp(22.0F, 18.0F, dc), q);
      float nameY = lerp(o.y + 66.0F, this.py + lerp(29.0F, 23.0F, dc), q);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, this.module.name(), lerp(o.x + 18.0F, textX, q), nameY, nameSize, dev.purxiy.ui.theme.ThemePalette.TEXT);
      float descSize = lerp(11.5F, lerp(12.5F, 11.5F, dc), q);
      float descW = lerp(o.w - 36.0F, this.pw - pad * 2.0F - lerp(70.0F, 56.0F, dc) - 48.0F, q);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.module.description(), descSize, descW, 0.0F),
         lerp(o.x + 18.0F, textX, q),
         lerp(o.y + 86.0F, this.py + lerp(61.0F, 49.0F, dc), q),
         descSize,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2
      );
      this.livePill(f, c, textX + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, this.module.name(), nameSize) + 10.0F, nameY + nameSize * 0.5F);
      float content = smooth((q - 0.45F) / 0.55F);
      if (!(content <= 0.01F)) {
         c.pushAlpha(content);
         this.closeButton(f, c);
         this.rowsTop = this.py + header;
         this.rowsBottom = this.py + this.ph - 52.0F;
         c.rect(this.px + 28.0F, this.rowsTop - 0.5F, this.pw - 56.0F, 1.0F, 318767103);
         float visibleH = this.rowsBottom - this.rowsTop;
         this.maxScroll = Math.max(0.0F, rowsH - visibleH);
         this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
         float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
         c.pushClip(this.px, this.rowsTop, this.pw, visibleH);
         float ry = this.rowsTop - offset;

         for (int i = 0; i < this.rows.size(); i++) {
            ScreenEnabled.u row = this.rows.get(i);
            float rh = row.height();
            if (rh > 0.5F && ry + rh > this.rowsTop - 4.0F && ry < this.rowsBottom + 4.0F) {
               float slide = (1.0F - content) * (float)(8 + i * 4);
               c.pushAlpha(row.presence.value());
               row.render(f, this.px + 28.0F, ry + slide, this.pw - 56.0F, this.closing ? 0.0F : 1.0F);
               c.popAlpha();
               if (i < this.rows.size() - 1 && rh > 1.0F && !(row instanceof ScreenEnabled.b)) {
                  c.rect(this.px + 28.0F, ry + rh - 0.5F, this.pw - 56.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.fade(268435455, row.presence.value()));
               }
            }

            row.y = ry;
            ry += rh;
         }

         c.popClip();
         this.footer(f, c);
         c.popAlpha();
      }
   }

   private void livePill(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy) {
      float a = this.live.target(this.studioOpen ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (!(a <= 0.01F)) {
         c.pushAlpha(a);
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "LIVE", 9.0F);
         float w = tw + 24.0F;
         float h = 18.0F;
         float y = cy - h / 2.0F;
         c.roundRect(x, y, w, h, h / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.16F));
         c.roundRectOutline(x, y, w, h, h / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F));
         float pulse = 0.55F + 0.45F * (float)Math.sin((double)(f.time * 3.2F));
         c.glowCircle(x + 9.0F, cy, 2.5F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.5F * pulse));
         c.circle(x + 9.0F, cy, 2.5F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, pulse));
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "LIVE", x + 16.0F, cy, 9.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.08F);
         c.popAlpha();
      }
   }

   private void closeButton(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c) {
      float size = 30.0F;
      float bx = this.px + this.pw - 20.0F - size;
      float by = this.py + 20.0F;
      boolean hovered = f.hover(this.closeKey, bx, by, size, size, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.closeHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      c.circle(bx + size / 2.0F, by + size / 2.0F, size / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.05F + 0.08F * hv));
      c.icon("x", bx + size / 2.0F, by + size / 2.0F, 15.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
   }

   private void footer(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c) {
      float fy = this.py + this.ph - 52.0F;
      c.rect(this.px + 28.0F, fy, this.pw - 56.0F, 1.0F, 318767103);
      float cy = fy + 26.0F;
      boolean resettable = false;

      for (dev.purxiy.core.setting.Setting<?> s : this.module.settings()) {
         resettable |= !s.isDefault();
      }

      String reset = "Reset to defaults";
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, reset, 12.0F);
      boolean hovered = resettable && f.hover(this.resetKey, this.px + 28.0F - 6.0F, cy - 14.0F, tw + 32.0F, 28.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.resetHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      int color = resettable ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv) : dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.6F);
      c.icon("rotate-ccw", this.px + 28.0F + 7.0F, cy, 13.0F, color);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, reset, this.px + 28.0F + 20.0F, cy, 12.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float right = this.px + this.pw - 28.0F;
      reset = this.studioOpen ? "to go back" : "to close";
      tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, reset, 11.0F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, reset, right, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      dev.purxiy.ui.canvas.CanvasNone.keyCap(c, "Esc", right - tw - 8.0F - 32.0F, cy, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   boolean mouseDown(float mx, float my, int button) {
      if (this.closing) {
         return true;
      } else {
         dev.purxiy.ui.screen.ScreenCustomNames sheet = this.activeSheet();
         if (sheet != null) {
            sheet.mouseDown(mx, my, button);
            return true;
         } else if (this.picker != null) {
            this.picker.mouseDown(mx, my, button);
            return true;
         } else {
            for (ScreenEnabled.u row : this.rows) {
               if (row instanceof ScreenEnabled.i) {
                  ScreenEnabled.i text = (ScreenEnabled.i)row;
                  if (!text.field.contains(mx, my)) {
                     text.field.blur();
                  }
               }
            }

            if (!(mx < this.px) && !(mx > this.px + this.pw) && !(my < this.py) && !(my > this.py + this.ph)) {
               float size = 30.0F;
               float bx = this.px + this.pw - 20.0F - size;
               float by = this.py + 20.0F;
               if (mx >= bx && mx <= bx + size && my >= by && my <= by + size) {
                  if (this.studioOpen) {
                     this.closeStudio();
                  } else {
                     this.close();
                  }

                  return true;
               } else {
                  float cy = this.py + this.ph - 26.0F;
                  if (my > cy - 14.0F && my < cy + 14.0F && mx < this.px + 28.0F + 150.0F) {
                     boolean changed = false;

                     for (dev.purxiy.core.setting.Setting<?> s : this.module.settings()) {
                        changed |= !s.isDefault();
                        s.reset();
                     }

                     if (changed) {
                        dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
                     }

                     return true;
                  } else {
                     if (my >= this.rowsTop && my <= this.rowsBottom) {
                        for (ScreenEnabled.u rowx : this.rows) {
                           if (rowx.presence.value() > 0.5F && rowx.mouseDown(mx, my, button)) {
                              return true;
                           }
                        }
                     }

                     for (ScreenEnabled.u rowxx : this.rows) {
                        rowxx.clickedElsewhere();
                     }

                     return true;
                  }
               }
            } else {
               if (!this.studioOpen) {
                  this.close();
               }

               return true;
            }
         }
      }
   }

   void mouseDrag(float mx, float my) {
      if (this.sheet != null) {
         this.sheet.mouseDrag(mx, my);
      }

      if (this.picker != null) {
         this.picker.mouseDrag(mx, my);
      }

      for (ScreenEnabled.u row : this.rows) {
         row.mouseDrag(mx, my);
      }
   }

   void mouseUp() {
      if (this.sheet != null) {
         this.sheet.mouseUp();
      }

      if (this.picker != null) {
         this.picker.mouseUp();
      }

      for (ScreenEnabled.u row : this.rows) {
         row.mouseUp();
      }
   }

   void scroll(double amount) {
      dev.purxiy.ui.screen.ScreenCustomNames sheet = this.activeSheet();
      if (sheet != null) {
         sheet.scroll(amount);
      } else if (this.picker != null) {
         this.picker.scroll(amount);
      } else {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 48.0));
      }
   }

   boolean keyPressed(int key) {
      dev.purxiy.ui.screen.ScreenCustomNames sheet = this.activeSheet();
      if (sheet != null) {
         sheet.keyPressed(key);
         return true;
      } else if (this.picker != null) {
         ScreenChosen picker = this.activePicker();
         if (picker != null) {
            picker.keyPressed(key);
         }

         return true;
      } else {
         for (ScreenEnabled.u row : this.rows) {
            if (row.keyPressed(key)) {
               return true;
            }
         }

         if (key == 256) {
            if (this.studioOpen) {
               this.closeStudio();
            } else {
               this.close();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   boolean charTyped(int codepoint) {
      dev.purxiy.ui.screen.ScreenCustomNames sheet = this.activeSheet();
      if (sheet != null) {
         sheet.charTyped(codepoint);
         return true;
      } else if (this.picker != null) {
         ScreenChosen picker = this.activePicker();
         if (picker != null) {
            picker.charTyped(codepoint);
         }

         return true;
      } else {
         for (ScreenEnabled.u row : this.rows) {
            if (row.charTyped(codepoint)) {
               return true;
            }
         }

         return false;
      }
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static final class b extends ScreenEnabled.u {
      private static final float HEIGHT = 40.0F;
      final List<ScreenEnabled.u> members = new ArrayList<>();

      b(String title) {
         super(title, null);
      }

      @Override
      float baseHeight() {
         return 40.0F;
      }

      @Override
      boolean visible() {
         for (ScreenEnabled.u row : this.members) {
            if (row.visible()) {
               return true;
            }
         }

         return false;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 40.0F - 13.0F;
         c.circle(x + 2.5F, cy, 2.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.9F));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            this.label.toUpperCase(Locale.ROOT),
            x + 12.0F,
            cy,
            10.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.14F
         );
      }
   }

   private static final class c extends ScreenEnabled.u {
      private final dev.purxiy.core.setting.Setting<?> setting;
      private final Runnable open;
      private final Supplier<String> label;
      private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      c(dev.purxiy.core.setting.Setting<?> setting, Runnable open, Supplier<String> label) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.open = open;
         this.label = label;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.x = x;
         this.w = w;
         super.render(f, x, y, w, interactive);
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         boolean hovered = interactive > 0.0F && f.hover(this.key, x, y, w, 58.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         String label = this.label.get();
         boolean empty = label.startsWith("Add ");
         float cy = y + 29.0F;
         float bh = 30.0F;
         float bw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, 12.0F) + 44.0F;
         float bx = x + w - bw;
         float by = cy - bh / 2.0F;
         c.roundRect(bx, by, bw, bh, 10.0F, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 486539263, hv));
         c.roundRectOutline(bx, by, bw, bh, 10.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(486539263, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.65F), hv));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            label,
            bx + 14.0F,
            cy,
            12.0F,
            empty ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         c.icon("chevron-right", bx + bw - 16.0F, cy, 13.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         if (my >= this.y && my <= this.y + 58.0F && mx >= this.x && mx <= this.x + this.w) {
            this.open.run();
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class d extends ScreenEnabled.u {
      private final dev.purxiy.core.setting.NumberSetting setting;
      private final dev.purxiy.ui.widget.WidgetAuto picker;
      private float cell = 22.0F;

      d(dev.purxiy.core.setting.NumberSetting setting) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.picker = new dev.purxiy.ui.widget.WidgetAuto(setting);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float baseHeight() {
         return Math.max(58.0F, this.picker.height(this.cell) + 24.0F);
      }

      @Override
      float reserve(float w) {
         return this.picker.width(this.picker.fit(w * 0.6F)) + 8.0F;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.cell = this.picker.fit(w * 0.6F);
         float h = this.baseHeight();
         super.render(f, x, y + (h - 58.0F) / 2.0F, w, interactive);
         this.picker.render(f, x + w, y + (h - this.picker.height(this.cell)) / 2.0F, this.cell, interactive > 0.0F);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my < this.y + this.baseHeight() && this.picker.mouseDown(mx, my);
      }
   }

   private static final class e extends ScreenEnabled.u {
      final SettingGroup module;

      e(SettingGroup module) {
         super("Live preview", "Try your changes in the game");
         this.module = module;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         f.canvas
            .text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               ModuleBridge.available(this.module.id()) ? "Open" : "Enable & open",
               x + w,
               y + 29.0F,
               12.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.RIGHT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         if (button == 0 && !(my < this.y) && !(my > this.y + 58.0F)) {
            ModuleBridge.open(this.module.id());
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class f extends ScreenEnabled.u {
      private final BooleanSupplier value;
      private final Consumer<Boolean> setter;
      private final BooleanSupplier visible;
      private final dev.purxiy.ui.widget.WidgetHelper_X toggle;
      private final Object key = new Object();
      private float x;
      private float w;

      f(String label, String description, BooleanSupplier value, Consumer<Boolean> setter, BooleanSupplier visible) {
         super(label, description);
         this.value = value;
         this.setter = setter;
         this.visible = visible;
         this.toggle = new dev.purxiy.ui.widget.WidgetHelper_X(value.getAsBoolean());
      }

      @Override
      float reserve(float w) {
         return 46.0F;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.x = x;
         this.w = w;
         super.render(f, x, y, w, interactive);
         boolean hovered = interactive > 0.0F && f.hover(this.key, x, y, w, 58.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         this.toggle.render(f, x + w - 46.0F, y + 29.0F - 13.0F, 46.0F, 26.0F, this.value.getAsBoolean(), hovered, false);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         if (my >= this.y && my <= this.y + 58.0F && mx >= this.x && mx <= this.x + this.w) {
            boolean next = !this.value.getAsBoolean();
            this.setter.accept(next);
            dev.purxiy.core.sound.SoundHelper_V.play(next ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class h extends ScreenEnabled.u {
      private final dev.purxiy.core.setting.ColorSetting setting;
      private final dev.purxiy.ui.widget.WidgetAccent picker;

      h(dev.purxiy.core.setting.ColorSetting setting) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.picker = new dev.purxiy.ui.widget.WidgetAccent(setting);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float baseHeight() {
         return 58.0F + this.picker.extraHeight();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         this.picker.renderSwatch(f, x + w, y + 29.0F);
         this.picker.renderPicker(f, x, y + 58.0F, w);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return !(my < this.y) && !(my > this.y + this.baseHeight()) ? this.picker.mouseDown(mx, my) : false;
      }

      @Override
      void mouseDrag(float mx, float my) {
         this.picker.mouseDrag(mx, my);
      }

      @Override
      void mouseUp() {
         this.picker.mouseUp();
      }
   }

   private static final class i extends ScreenEnabled.u {
      private final dev.purxiy.core.setting.StringSetting setting;
      final dev.purxiy.ui.widget.WidgetListener_T field;

      i(dev.purxiy.core.setting.StringSetting setting) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.field = new dev.purxiy.ui.widget.WidgetListener_T(setting);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         float fieldW = Math.min(250.0F, w * 0.46F);
         this.field.render(f, x + w - fieldW, y + 29.0F, fieldW, interactive > 0.0F);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my <= this.y + 58.0F && this.field.mouseDown(mx, my);
      }

      @Override
      void mouseDrag(float mx, float my) {
         this.field.mouseDrag(mx, my);
      }

      @Override
      void mouseUp() {
         this.field.mouseUp();
      }

      @Override
      boolean keyPressed(int key) {
         return this.editing() && this.field.keyPressed(key);
      }

      @Override
      boolean charTyped(int codepoint) {
         return this.editing() && this.field.charTyped(codepoint);
      }

      @Override
      boolean capturesKeys() {
         return this.editing();
      }

      @Override
      void clickedElsewhere() {
         this.field.blur();
      }

      private boolean editing() {
         if (this.field.focused() && !this.visible()) {
            this.field.blur();
         }

         return this.field.focused();
      }
   }

   private static final class j extends ScreenEnabled.u {
      private final dev.purxiy.ui.widget.WidgetLilac picker;

      j(dev.purxiy.core.setting.ColorSetting setting) {
         super(setting.name(), setting.description());
         this.picker = new dev.purxiy.ui.widget.WidgetLilac(setting);
      }

      @Override
      float baseHeight() {
         return 132.0F + this.picker.extraHeight();
      }

      @Override
      float reserve(float w) {
         return 130.0F;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 29.0F;
         String name = this.picker.label();
         float dot = x + w - c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, 12.0F) - 13.0F;
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, x + w, cy, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.glowCircle(dot, cy, 4.0F, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.accent(), 0.55F));
         c.circle(dot, cy, 4.0F, ThemeUniforms.accent());
         this.picker.render(f, x, y + 58.0F - 4.0F, w);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my <= this.y + this.baseHeight() && this.picker.mouseDown(mx, my);
      }

      @Override
      void mouseDrag(float mx, float my) {
         this.picker.mouseDrag(mx, my);
      }

      @Override
      void mouseUp() {
         this.picker.mouseUp();
      }
   }

   private static final class l extends ScreenEnabled.u {
      private static final float TILE = 40.0F;
      @Nullable
      private static dev.purxiy.gfx.texture.TextureTexture mark;
      private final dev.purxiy.ui.widget.WidgetHelper_O control;

      l(dev.purxiy.core.setting.ModeSetting setting) {
         super(setting.name(), setting.description());
         this.control = new dev.purxiy.ui.widget.WidgetHelper_O(setting);
      }

      @Override
      float reserve(float w) {
         return this.control.width();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         if (mark == null) {
            mark = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/mark.png");
         }

         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 29.0F;
         c.roundRect(x, cy - 20.0F, 40.0F, 40.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16119788), 0.55F));
         c.roundRectOutline(x, cy - 20.0F, 40.0F, 40.0F, 11.0F, 1.0F, 452984831);
         c.glowCircle(x + 20.0F, cy, 8.0F, 22.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.logoTint(-3069451), 0.3F));
         float mh = 29.6F;
         float mw = mh * mark.aspect();
         c.logo(mark, x + 20.0F - mw / 2.0F, cy - mh / 2.0F, mw, mh, -1);
         super.render(f, x + 40.0F + 14.0F, y, w - 40.0F - 14.0F, interactive);
         this.control.render(f, x + w, cy);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my <= this.y + 58.0F && this.control.mouseDown(mx, my);
      }
   }

   private static final class m extends ScreenEnabled.u {
      private static final float TRACK = 200.0F;
      private static final float VALUE_W = 72.0F;
      private static final float VALUE_GAP = 14.0F;
      private static final float VALUE_SIZE = 12.5F;
      private final dev.purxiy.core.setting.NumberSetting setting;
      private final dev.purxiy.ui.widget.WidgetHelper_P slider;
      private float valueW = 72.0F;

      m(dev.purxiy.core.setting.NumberSetting setting) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.slider = new dev.purxiy.ui.widget.WidgetHelper_P(setting);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      private static float track(float w) {
         return Math.min(200.0F, Math.max(120.0F, w * 0.36F));
      }

      @Override
      float reserve(float w) {
         return track(w) + 14.0F + this.valueW + 8.0F;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.valueW = this.valueWidth(f.canvas);
         super.render(f, x, y, w, interactive);
         float cy = y + 29.0F;
         float right = x + w;
         float track = track(w);
         this.slider.render(f, right - this.valueW - 14.0F - track, cy, track);
         f.canvas
            .text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               this.setting.display(),
               right - this.valueW / 2.0F,
               cy,
               12.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
      }

      private float valueWidth(dev.purxiy.gfx.GfxAlphaDepth c) {
         dev.purxiy.core.setting.NumberSetting s = this.setting;
         float widest = 0.0F;

         for (double v : new double[]{s.min(), s.max(), s.defaultValue()}) {
            widest = Math.max(widest, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.core.i18n.I18n.display(s.display(v)), 12.5F));
         }

         return Math.max(72.0F, widest + 4.0F);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return this.slider.mouseDown(mx, my);
      }

      @Override
      void mouseDrag(float mx, float my) {
         this.slider.mouseDrag(mx);
      }

      @Override
      void mouseUp() {
         this.slider.mouseUp();
      }
   }

   private static final class n extends ScreenEnabled.u {
      private static final float HEIGHT = 86.0F;
      private final ScreenListener_T studio;
      private final Runnable open;
      private final BooleanSupplier visible;
      private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      n(ScreenListener_T studio, Runnable open, BooleanSupplier visible) {
         super(studio.title(), studio.subtitle());
         this.studio = studio;
         this.open = open;
         this.visible = visible;
      }

      @Override
      float baseHeight() {
         return 86.0F;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean() && this.studio.available();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.x = x;
         this.w = w;
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 12.0F + 31.0F;
         float ch = 62.0F;
         float top = cy - ch / 2.0F;
         boolean hovered = interactive > 0.0F && f.hover(this.key, x, top, w, ch, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         if (hv > 0.01F) {
            c.glow(x, top, w, ch, 16.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F * hv));
         }

         c.roundRectGradient(
            x,
            top,
            w,
            ch,
            16.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(707468114), ThemeUniforms.tint(976494698), hv),
            dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(437915696), ThemeUniforms.tint(639767880), hv)
         );
         c.roundRectOutlineGradient(
            x,
            top,
            w,
            ch,
            16.0F,
            1.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.4F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.8F), hv),
            352321535
         );
         float bob = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : (float)Math.sin((double)(f.time * 2.1F)) * 1.6F;
         dev.purxiy.ui.canvas.CanvasNone.iconTile(c, x + 12.0F, cy - 19.0F + bob, 38.0F, 12.0F, this.studio.icon(), 1.0F, hv);
         float tx = x + 12.0F + 38.0F + 14.0F;
         String button = this.studio.action();
         float bw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, button, 11.5F) + 40.0F;
         float bh = 30.0F;
         float bx = x + w - 14.0F - bw;
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, this.label, tx, cy - 9.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.description, 11.5F, bx - tx - 12.0F, 0.0F),
            tx,
            cy + 10.0F,
            11.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         c.glow(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.2F + 0.25F * hv));
         c.roundRectGradient(
            bx,
            cy - bh / 2.0F,
            bw,
            bh,
            bh / 2.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.8F + 0.2F * hv),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.8F + 0.2F * hv)
         );
         c.roundRectOutline(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 1.0F, 872415231);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, button, bx + 14.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.icon("chevron-right", bx + bw - 15.0F + 2.0F * hv, cy, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         if (this.visible() && my >= this.y + 12.0F && my <= this.y + 12.0F + 62.0F && mx >= this.x && mx <= this.x + this.w) {
            this.open.run();
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class o extends ScreenEnabled.u {
      private static final float STACK = 20.0F;
      private final SettingColors setting;
      private final BiConsumer<SettingColors, float[]> open;
      private final Supplier<ScreenChosen> picker;
      private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;
      private float bx;
      private float by;
      private float bw;
      private float bh;

      o(SettingColors setting, BiConsumer<SettingColors, float[]> open, Supplier<ScreenChosen> picker) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.open = open;
         this.picker = picker;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float reserve(float w) {
         return this.bw > 0.0F ? this.bw : 150.0F;
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         this.x = x;
         this.w = w;
         super.render(f, x, y, w, interactive);
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 29.0F;
         int n = this.setting.count();
         String label = n == 0 ? dev.purxiy.core.i18n.I18n.tr("Choose") : n + " " + dev.purxiy.core.i18n.I18n.tr("chosen");
         float stackW = ScreenChosen.stackWidth(this.setting, 20.0F, 3);
         dev.purxiy.core.i18n.I18n.pause();
         float textW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, 12.0F);
         dev.purxiy.core.i18n.I18n.resume();
         this.bh = 32.0F;
         this.bw = 12.0F + stackW + 8.0F + textW + 10.0F + 14.0F + 10.0F;
         this.bx = x + w - this.bw;
         this.by = cy - this.bh / 2.0F;
         ScreenChosen open = this.picker.get();
         boolean mine = open != null && open.setting == this.setting;
         if (mine) {
            open.origin(this.bx, this.by, this.bw, this.bh);
         } else {
            boolean hovered = interactive > 0.0F && f.hover(this.key, x, y, w, 58.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            if (hv > 0.01F) {
               c.glow(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.18F * hv));
            }

            c.roundRect(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 486539263, hv));
            c.roundRectOutline(
               this.bx,
               this.by,
               this.bw,
               this.bh,
               this.bh / 2.0F,
               1.0F,
               dev.purxiy.gfx.GfxHelper_L.lerp(486539263, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.65F), hv)
            );
            ScreenChosen.stack(c, null, this.setting, this.bx + 12.0F, cy, 20.0F, 3);
            dev.purxiy.core.i18n.I18n.pause();
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               label,
               this.bx + 12.0F + stackW + 8.0F,
               cy,
               12.0F,
               n == 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            dev.purxiy.core.i18n.I18n.resume();
            c.icon("chevron-right", this.bx + this.bw - 16.0F + 2.0F * hv, cy, 13.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
         }
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         if (this.visible() && my >= this.y && my <= this.y + 58.0F && mx >= this.x && mx <= this.x + this.w) {
            this.open.accept(this.setting, new float[]{this.bx, this.by, this.bw, this.bh});
            return true;
         } else {
            return false;
         }
      }
   }

   private abstract static class u {
      final dev.purxiy.core.asset.AssetHelper_O presence = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      final String label;
      final String description;
      float y;

      u(String label, String description) {
         this.label = label;
         this.description = description;
      }

      float baseHeight() {
         return 58.0F;
      }

      final float height() {
         return this.baseHeight() * Math.max(0.0F, Math.min(1.0F, this.presence.value()));
      }

      boolean visible() {
         return true;
      }

      float reserve(float w) {
         return w * 0.5F - 16.0F;
      }

      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float cy = y + 29.0F;
         float room = Math.min(w * 0.5F, w - this.reserve(w) - 16.0F);
         if (this.description != null && !this.description.isEmpty() && room >= 90.0F) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.label, x, cy - 9.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.description, 11.5F, room, 0.0F),
               x,
               cy + 10.0F,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         } else {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.label, x, cy, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }
      }

      boolean mouseDown(float mx, float my, int button) {
         return false;
      }

      void mouseDrag(float mx, float my) {
      }

      void mouseUp() {
      }

      boolean keyPressed(int key) {
         return false;
      }

      boolean charTyped(int codepoint) {
         return false;
      }

      boolean capturesKeys() {
         return false;
      }

      void clickedElsewhere() {
      }
   }

   private static final class v extends ScreenEnabled.u {
      private final dev.purxiy.core.setting.ModeSetting setting;
      private final dev.purxiy.ui.widget.WidgetHelper_O control;
      private final dev.purxiy.ui.widget.WidgetChevronLeft stepper;
      private boolean compact;
      private float right;

      v(dev.purxiy.core.setting.ModeSetting setting) {
         super(setting.name(), setting.description());
         this.setting = setting;
         this.control = new dev.purxiy.ui.widget.WidgetHelper_O(setting);
         this.stepper = new dev.purxiy.ui.widget.WidgetChevronLeft(setting);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         this.right = x + w;
         this.compact = this.control.width() > w * 0.52F;
         if (this.compact) {
            this.stepper.render(f, this.right, y + 29.0F);
         } else {
            this.control.render(f, this.right, y + 29.0F);
         }
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my <= this.y + 58.0F && (this.compact ? this.stepper.mouseDown(mx, my) : this.control.mouseDown(mx, my));
      }
   }

   private static final class w extends ScreenEnabled.u {
      final String id;

      w(String id) {
         super("Preview", null);
         this.id = id;
      }

      @Override
      boolean visible() {
         return dev.purxiy.loader.fabric.FabricListener_C.available(this.id);
      }

      @Override
      float baseHeight() {
         return dev.purxiy.loader.fabric.FabricListener_C.height(this.id);
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         dev.purxiy.loader.fabric.FabricListener_C.render(this.id, f, x, y, w, interactive > 0.5F);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my < this.y + this.height() && dev.purxiy.loader.fabric.FabricListener_C.mouseDown(this.id, mx, my, button);
      }

      @Override
      void mouseDrag(float mx, float my) {
         dev.purxiy.loader.fabric.FabricListener_C.mouseDrag(this.id, mx, my);
      }

      @Override
      void mouseUp() {
         dev.purxiy.loader.fabric.FabricListener_C.mouseUp(this.id);
      }
   }

   private static final class y extends ScreenEnabled.u {
      private final WidgetHelper_R button;
      private BooleanSupplier visible = () -> true;

      y(SettingGroup module) {
         super(module.keybindToggles() ? "Keybind" : "Action key", "Choose a key for " + module.name());
         this.button = new WidgetHelper_R(module);
      }

      y(dev.purxiy.core.setting.IntSetting setting) {
         super(setting.name(), setting.description());
         this.button = new WidgetHelper_R(setting::key, setting::set);
         this.visible = setting::visible;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean();
      }

      @Override
      void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float interactive) {
         super.render(f, x, y, w, interactive);
         this.button.render(f, x + w, y + 29.0F);
      }

      @Override
      boolean mouseDown(float mx, float my, int button) {
         return my >= this.y && my <= this.y + 58.0F && this.button.mouseDown(mx, my);
      }

      @Override
      boolean keyPressed(int key) {
         return this.button.keyPressed(key);
      }

      @Override
      boolean capturesKeys() {
         return this.button.listening();
      }

      @Override
      void clickedElsewhere() {
         if (this.button.listening()) {
            this.button.mouseDown(Float.NaN, Float.NaN);
         }
      }
   }
}
