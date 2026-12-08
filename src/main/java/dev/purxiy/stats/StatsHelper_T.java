package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import javax.annotation.Nullable;

final class StatsHelper_T {
   static final float RADIUS = 18.0F;
   static final float PAD = 20.0F;
   static final int DANGER = -29785;

   private StatsHelper_T() {
   }

   static void card(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float hover) {
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, h, 18.0F, 0.22F + hover * 0.3F, hover * 0.22F);
   }

   static void title(dev.purxiy.gfx.GfxAlphaDepth c, String title, String caption, float x, float y) {
      title(c, title, caption, x, y, Float.MAX_VALUE);
   }

   static void title(dev.purxiy.gfx.GfxAlphaDepth c, String title, String caption, float x, float y, float captionWidth) {
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, x + 20.0F, y + 18.0F, 14.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, caption, 11.5F, captionWidth, 0.0F),
         x + 20.0F,
         y + 39.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2
      );
   }

   static void label(dev.purxiy.gfx.GfxAlphaDepth c, String text, float x, float cy, int color, dev.purxiy.gfx.font.FontMode2 align) {
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, x, cy, 9.5F, color, align, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.12F);
   }

   static void tooltip(dev.purxiy.gfx.GfxAlphaDepth c, float anchorX, float anchorY, String title, String value, float alpha) {
      if (!(alpha <= 0.01F)) {
         float tw = Math.max(c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, title, 10.5F), c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, value, 13.0F));
         float w = tw + 24.0F;
         float h = 46.0F;
         float x = Math.max(8.0F, Math.min(c.width() - w - 8.0F, anchorX - w / 2.0F));
         float y = anchorY - h - 12.0F + (1.0F - alpha) * 4.0F;
         c.pushAlpha(alpha);
         c.shadow(x, y, w, h, 10.0F, 18.0F, 0.0F, 0.0F, 5.0F, 1996488704);
         c.roundRect(x, y, w, h, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-233434583));
         c.roundRectOutline(x, y, w, h, 10.0F, 1.0F, 620756991);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, title, x + 12.0F, y + 11.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, value, x + 12.0F, y + 25.0F, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
         c.popAlpha();
      }
   }

   static void tooltipBeside(dev.purxiy.gfx.GfxAlphaDepth c, float px, float py, String title, String value, float alpha, float maxX, float minY, float maxY) {
      if (!(alpha <= 0.01F)) {
         float tw = Math.max(c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, title, 10.5F), c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, value, 13.0F));
         float w = tw + 24.0F;
         float h = 46.0F;
         boolean left = px + 16.0F + w > maxX;
         float x = left ? px - 16.0F - w : px + 16.0F;
         float y = Math.max(minY, Math.min(maxY - h, py - h / 2.0F));
         c.pushAlpha(alpha);
         c.shadow(x, y, w, h, 10.0F, 18.0F, 0.0F, 0.0F, 5.0F, 1996488704);
         c.roundRect(x, y, w, h, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-233434583));
         c.roundRectOutline(x, y, w, h, 10.0F, 1.0F, 620756991);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, title, x + 12.0F, y + 11.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, value, x + 12.0F, y + 25.0F, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
         c.popAlpha();
      }
   }

   static final class b {
      final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
      private final AssetHelper_O bump = AssetHelper_O.snappy(0.0F);
      private float x;
      private float y;
      private float w;
      private float h;
      private boolean shown;

      static float width(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable String icon, String label, float h) {
         float size = textSize(h);
         float tw = label.isEmpty() ? 0.0F : c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, size);
         float iw = icon == null ? 0.0F : (label.isEmpty() ? 0.0F : size + 6.0F);
         return label.isEmpty() ? h : (float)Math.round(tw + iw + h * 0.9F);
      }

      private static float textSize(float h) {
         return h >= 34.0F ? 12.5F : (h >= 30.0F ? 12.0F : 11.5F);
      }

      float render(dev.purxiy.ui.canvas.UiCanvas f, float x, float cy, float h, @Nullable String icon, String label, StatsHelper_T.i style, boolean interactive) {
         return this.render(f, x, cy, width(f.canvas, icon, label, h), h, icon, label, style, interactive);
      }

      float render(dev.purxiy.ui.canvas.UiCanvas f, float x, float cy, float w, float h, @Nullable String icon, String label, StatsHelper_T.i style, boolean interactive) {
         label65: {
            dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
            this.x = x;
            this.y = cy - h / 2.0F;
            this.w = w;
            this.h = h;
            this.shown = interactive;
            boolean hovered = interactive && f.hover(this, x, this.y, w, h, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            float b = this.bump.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
            float r = h / 2.0F;
            c.push();
            c.scaleAround(1.0F - 0.06F * b, x + w / 2.0F, cy);
            int text;

            text = switch (style) {
               case PRIMARY -> {
                  if (hv > 0.01F) {
                     c.glow(x, this.y, w, h, r, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.36F * hv));
                  }

                  c.roundRectGradient(
                     x,
                     this.y,
                     w,
                     h,
                     r,
                     0.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.78F + 0.22F * hv),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.78F + 0.22F * hv)
                  );
                  c.roundRectCorners(x, this.y, w, h, r, 654311423, 654311423, 16777215, 16777215);
                  c.roundRectOutline(x, this.y, w, h, r, 1.0F, 872415231);
                  yield dev.purxiy.ui.theme.ThemePalette.TEXT;
               }
               case QUIET -> {
                  c.roundRect(x, this.y, w, h, r, dev.purxiy.gfx.GfxHelper_L.lerp(285212671, 520093695, hv));
                  c.roundRectOutline(x, this.y, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(419430399, 922746879, hv));
                  yield dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, Math.max(hv, 0.35F));
               }
               default -> dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
               case DANGER -> dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.8F), -29785, hv);
            };
         }
         return 0.0F;
      }

      boolean hit(float mx, float my) {
         return this.shown && mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
      }

      void hide() {
         this.shown = false;
      }

      void press() {
         this.bump.snap(1.0F).target(0.0F);
      }
   }

   static final class h {
      static final float HEIGHT = 28.0F;
      private static final float PAD = 3.0F;
      private static final float TEXT = 11.5F;
      private final String[] labels;
      private final String[] icons;
      private final AssetHelper_O highlightX = AssetHelper_O.snappy(0.0F);
      private final AssetHelper_O highlightW = AssetHelper_O.snappy(0.0F);
      private final AssetHelper_O[] hover;
      private final float[] optionX;
      private final float[] optionW;
      private int selected;
      private float x;
      private float y;
      private boolean first = true;

      h(String[] labels, String[] icons) {
         this.labels = labels;
         this.icons = icons;
         int n = labels.length;
         this.hover = new AssetHelper_O[n];
         this.optionX = new float[n];
         this.optionW = new float[n];

         for (int i = 0; i < n; i++) {
            this.hover[i] = AssetHelper_O.smooth(0.0F);
         }
      }

      int selected() {
         return this.selected;
      }

      void select(int index) {
         this.selected = Math.max(0, Math.min(this.labels.length - 1, index));
      }

      float width() {
         float w = 6.0F;

         for (int i = 0; i < this.labels.length; i++) {
            w += this.optionWidth(i);
         }

         return w;
      }

      private float optionWidth(int i) {
         float icon = this.icons != null && this.icons[i] != null ? 18.0F : 0.0F;
         return Math.max(38.0F, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(this.labels[i], 11.5F) + 22.0F + icon);
      }

      void render(dev.purxiy.ui.canvas.UiCanvas f, float right, float cy, boolean interactive) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float w = this.width();
         this.x = right - w;
         this.y = cy - 14.0F;
         c.roundRect(this.x, this.y, w, 28.0F, 14.0F, 285212671);
         c.roundRectOutline(this.x, this.y, w, 28.0F, 14.0F, 1.0F, 318767103);
         float ox = this.x + 3.0F;

         for (int i = 0; i < this.labels.length; i++) {
            this.optionX[i] = ox;
            this.optionW[i] = this.optionWidth(i);
            ox += this.optionW[i];
         }

         if (this.first) {
            this.highlightX.snap(this.optionX[this.selected] - this.x);
            this.highlightW.snap(this.optionW[this.selected]);
            this.first = false;
         }

         float hx = this.highlightX.target(this.optionX[this.selected] - this.x).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float hw = this.highlightW.target(this.optionW[this.selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float ih = 22.0F;
         c.glow(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.26F));
         c.roundRectGradient(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 0.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         c.roundRectCorners(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 721420287, 721420287, 16777215, 16777215);

         for (int i = 0; i < this.labels.length; i++) {
            boolean hovered = interactive && f.hover(this.hover[i], this.optionX[i], this.y, this.optionW[i], 28.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float hv = this.hover[i].target(hovered && i != this.selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            int color = i == this.selected ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
            float cx = this.optionX[i] + this.optionW[i] / 2.0F;
            String icon = this.icons != null ? this.icons[i] : null;
            if (icon != null) {
               float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], 11.5F);
               float start = cx - (tw + 18.0F) / 2.0F;
               c.icon(icon, start + 6.5F, cy, 12.5F, color);
               c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], start + 18.0F, cy, 11.5F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            } else {
               c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], cx, cy, 11.5F, color, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
            }
         }
      }

      boolean mouseDown(float mx, float my) {
         if (!(my < this.y) && !(my > this.y + 28.0F)) {
            for (int i = 0; i < this.labels.length; i++) {
               if (mx >= this.optionX[i] && mx < this.optionX[i] + this.optionW[i]) {
                  if (i != this.selected) {
                     this.selected = i;
                     dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
                  }

                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   static enum i {
      PRIMARY,
      QUIET,
      TEXT,
      DANGER;
   }
}
