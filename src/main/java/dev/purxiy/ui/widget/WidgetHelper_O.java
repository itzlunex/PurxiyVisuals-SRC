package dev.purxiy.ui.widget;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;

public final class WidgetHelper_O {
   private static final float HEIGHT = 30.0F;
   private static final float PAD = 3.0F;
   private static final float TEXT = 12.0F;
   private final dev.purxiy.core.setting.ModeSetting setting;
   private final dev.purxiy.core.asset.AssetHelper_O highlightX;
   private final dev.purxiy.core.asset.AssetHelper_O highlightW;
   private final dev.purxiy.core.asset.AssetHelper_O[] hover;
   private final float[] optionX;
   private final float[] optionW;
   private float x;
   private float y;
   private boolean first = true;

   public WidgetHelper_O(dev.purxiy.core.setting.ModeSetting setting) {
      this.setting = setting;
      int n = setting.modes().size();
      this.optionX = new float[n];
      this.optionW = new float[n];
      this.hover = new dev.purxiy.core.asset.AssetHelper_O[n];

      for (int i = 0; i < n; i++) {
         this.hover[i] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      this.highlightX = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      this.highlightW = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   }

   public float width() {
      float w = 6.0F;

      for (String mode : this.setting.modes()) {
         w += optionWidth(mode);
      }

      return w;
   }

   private static float optionWidth(String mode) {
      return Math.max(52.0F, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(mode, 12.0F) + 26.0F);
   }

   public void render(UiCanvas f, float right, float cy) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float w = this.width();
      this.x = right - w;
      this.y = cy - 15.0F;
      c.roundRect(this.x, this.y, w, 30.0F, 15.0F, 318767103);
      c.roundRectOutline(this.x, this.y, w, 30.0F, 15.0F, 1.0F, 352321535);
      float ox = this.x + 3.0F;

      for (int i = 0; i < this.optionX.length; i++) {
         this.optionX[i] = ox;
         this.optionW[i] = optionWidth(this.setting.modes().get(i));
         ox += this.optionW[i];
      }

      int selected = this.setting.index();
      if (this.first) {
         this.highlightX.snap(this.optionX[selected] - this.x);
         this.highlightW.snap(this.optionW[selected]);
         this.first = false;
      }

      float hx = this.highlightX.target(this.optionX[selected] - this.x).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float hw = this.highlightW.target(this.optionW[selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float ih = 24.0F;
      c.glow(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
      c.roundRectGradient(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.PURPLE);
      c.roundRectCorners(this.x + hx, this.y + 3.0F, hw, ih, ih / 2.0F, 721420287, 721420287, 16777215, 16777215);

      for (int i = 0; i < this.optionX.length; i++) {
         boolean hovered = f.hover(this.hover[i], this.optionX[i], this.y, this.optionW[i], 30.0F, UiCanvas.e.HAND);
         float hv = this.hover[i].target(hovered && i != selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         int color = i == selected ? ThemePalette.TEXT : GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.setting.modes().get(i), this.optionX[i] + this.optionW[i] / 2.0F, cy, 12.0F, color, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   public boolean mouseDown(float mx, float my) {
      if (!(my < this.y) && !(my > this.y + 30.0F)) {
         for (int i = 0; i < this.optionX.length; i++) {
            if (mx >= this.optionX[i] && mx < this.optionX[i] + this.optionW[i]) {
               if (i != this.setting.index()) {
                  this.setting.select(i);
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
