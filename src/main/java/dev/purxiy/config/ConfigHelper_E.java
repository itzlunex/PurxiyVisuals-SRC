package dev.purxiy.config;

import javax.annotation.Nullable;

final class ConfigHelper_E {
   static final float HEIGHT = 30.0F;
   private static final float PAD = 3.0F;
   private static final float CHIP_GAP = 6.0F;
   private static final float TEXT = 12.0F;
   private final String[] labels;
   @Nullable
   private final String[] icons;
   private final boolean track;
   private final dev.purxiy.core.asset.AssetHelper_O highlightX = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O highlightW = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O[] hover;
   private final dev.purxiy.core.asset.AssetHelper_O[] bump;
   private final float[] optionX;
   private final float[] optionW;
   private int selected;
   private float x;
   private float y;
   private boolean first = true;

   ConfigHelper_E(String[] labels, @Nullable String[] icons, boolean track) {
      this.labels = labels;
      this.icons = icons;
      this.track = track;
      int n = labels.length;
      this.hover = new dev.purxiy.core.asset.AssetHelper_O[n];
      this.bump = new dev.purxiy.core.asset.AssetHelper_O[n];
      this.optionX = new float[n];
      this.optionW = new float[n];

      for (int i = 0; i < n; i++) {
         this.hover[i] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.bump[i] = dev.purxiy.core.asset.AssetHelper_O.bouncy(0.0F);
      }
   }

   int selected() {
      return this.selected;
   }

   String label() {
      return this.labels[this.selected];
   }

   void select(int index) {
      this.selected = Math.max(0, Math.min(this.labels.length - 1, index));
   }

   void bump(int index) {
      this.bump[index].snap(0.0F).impulse(-38.0F);
   }

   float[] center(int index) {
      return new float[]{this.optionX[index] + this.optionW[index] / 2.0F, this.y + 15.0F};
   }

   float width(dev.purxiy.gfx.GfxAlphaDepth c) {
      float w = this.track ? 6.0F : -6.0F;

      for (int i = 0; i < this.labels.length; i++) {
         w += this.optionWidth(c, i) + (this.track ? 0.0F : 6.0F);
      }

      return w;
   }

   private float optionWidth(dev.purxiy.gfx.GfxAlphaDepth c, int i) {
      float icon = this.icons != null && this.icons[i] != null ? 19.0F : 0.0F;
      return Math.max(44.0F, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], 12.0F) + 26.0F + icon);
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float cy, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float w = this.width(c);
      this.x = x;
      this.y = cy - 15.0F;
      if (this.track) {
         c.roundRect(x, this.y, w, 30.0F, 15.0F, 318767103);
         c.roundRectOutline(x, this.y, w, 30.0F, 15.0F, 1.0F, 352321535);
      }

      float ox = x + (this.track ? 3.0F : 0.0F);

      for (int i = 0; i < this.labels.length; i++) {
         this.optionX[i] = ox;
         this.optionW[i] = this.optionWidth(c, i);
         ox += this.optionW[i] + (this.track ? 0.0F : 6.0F);
      }

      if (this.first) {
         this.highlightX.snap(this.optionX[this.selected] - x);
         this.highlightW.snap(this.optionW[this.selected]);
         this.first = false;
      }

      float hx = this.highlightX.target(this.optionX[this.selected] - x).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float hw = this.highlightW.target(this.optionW[this.selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float inset = this.track ? 3.0F : 0.0F;
      float ih = 30.0F - inset * 2.0F;
      if (!this.track) {
         for (int i = 0; i < this.labels.length; i++) {
            float hv = this.hover[i].value();
            c.roundRect(this.optionX[i], this.y, this.optionW[i], 30.0F, 15.0F, dev.purxiy.gfx.GfxHelper_L.lerp(201326591, 419430399, hv));
            c.roundRectOutline(this.optionX[i], this.y, this.optionW[i], 30.0F, 15.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 721420287, hv));
         }
      }

      c.glow(x + hx, this.y + inset, hw, ih, ih / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.28F));
      c.roundRectGradient(x + hx, this.y + inset, hw, ih, ih / 2.0F, 0.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.PURPLE);
      c.roundRectCorners(x + hx, this.y + inset, hw, ih, ih / 2.0F, 721420287, 721420287, 16777215, 16777215);

      for (int i = 0; i < this.labels.length; i++) {
         boolean hovered = interactive && f.hover(this.hover[i], this.optionX[i], this.y, this.optionW[i], 30.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.hover[i].target(hovered && i != this.selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         float b = this.bump[i].update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         int color = i == this.selected ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
         float cx = this.optionX[i] + this.optionW[i] / 2.0F;
         String icon = this.icons != null ? this.icons[i] : null;
         c.push();
         c.translate(0.0F, b);
         if (icon != null) {
            float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], 12.0F);
            float start = cx - (tw + 19.0F) / 2.0F;
            c.icon(icon, start + 7.0F, cy, 13.5F, color);
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], start + 19.0F, cy, 12.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         } else {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.labels[i], cx, cy, 12.0F, color, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         c.pop();
      }
   }

   int mouseDown(float mx, float my) {
      if (!(my < this.y) && !(my > this.y + 30.0F)) {
         for (int i = 0; i < this.labels.length; i++) {
            if (mx >= this.optionX[i] && mx < this.optionX[i] + this.optionW[i]) {
               if (i != this.selected) {
                  this.selected = i;
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
               }

               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }
}
