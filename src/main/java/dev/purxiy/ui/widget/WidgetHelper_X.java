package dev.purxiy.ui.widget;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;

public final class WidgetHelper_X {
   private final dev.purxiy.core.asset.AssetHelper_O value;
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O press = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

   public WidgetHelper_X(boolean on) {
      this.value = dev.purxiy.core.asset.AssetHelper_O.snappy(on ? 1.0F : 0.0F);
   }

   public void snap(boolean on) {
      this.value.snap(on ? 1.0F : 0.0F);
   }

   public void render(UiCanvas f, float x, float y, float w, float h, boolean on, boolean hovered, boolean pressed) {
      float v = this.value.target(on ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float p = this.press.target(pressed ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float r = h / 2.0F;
      c.roundRect(x, y, w, h, r, GfxHelper_L.lerp(486539263, 738197503, hv));
      float fill = Math.max(0.0F, Math.min(1.0F, v));
      if (fill > 0.005F) {
         c.glow(x, y, w, h, r, 14.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.34F * fill));
         c.pushAlpha(fill);
         c.roundRectGradient(x, y, w, h, r, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         c.popAlpha();
      }

      float pad = Math.max(2.5F, h * 0.14F);
      float d = h - pad * 2.0F;
      float stretch = p * d * 0.3F;
      float kx = x + pad + (w - pad * 2.0F - d - stretch) * v;
      c.shadow(kx, y + pad, d + stretch, d, d / 2.0F, 6.0F, 0.0F, 0.0F, 1.5F, 1711276032);
      c.roundRect(kx, y + pad, d + stretch, d, d / 2.0F, -1);
   }
}
