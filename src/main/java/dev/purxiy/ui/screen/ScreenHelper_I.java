package dev.purxiy.ui.screen;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.GfxHelper_L;

final class ScreenHelper_I {
   private static final int STARS = 150;
   private final float[] starX = new float[150];
   private final float[] starY = new float[150];
   private final float[] starDepth = new float[150];
   private final float[] starPhase = new float[150];

   ScreenHelper_I() {
      for (int i = 0; i < 150; i++) {
         this.starX[i] = hash(i * 4);
         this.starY[i] = hash(i * 4 + 1);
         this.starDepth[i] = 0.2F + 0.8F * hash(i * 4 + 2) * hash(i * 4 + 2);
         this.starPhase[i] = hash(i * 4 + 3) * (float) (Math.PI * 2);
      }
   }

   void render(UiCanvas f, float open) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float w = c.width();
      float h = c.height();
      RenderBridge.h ui = RenderBridge.interfaceLook();
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float dim = ui.dim();
      c.blurStrength(ui.blur() ? open : 0.0F);
      if (ui.blur()) {
         c.glass(0.0F, 0.0F, w, h, 0.0F, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16448498), dim), open, 1.15F, 0.012F);
      } else {
         c.rect(0.0F, 0.0F, w, h, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16448498), dim * open));
      }

      float t = f.time;
      float px = calm ? 0.0F : f.mouseX / w - 0.5F;
      float py = calm ? 0.0F : f.mouseY / h - 0.5F;
      float drift = calm ? 0.0F : 1.0F;
      c.glowCircle(
         w * 0.16F + (float)Math.sin((double)t * 0.11) * 40.0F * drift - px * 20.0F,
         h * 0.24F + (float)Math.cos((double)t * 0.09) * 26.0F * drift - py * 12.0F,
         h * 0.26F,
         h * 0.42F,
         GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.34F * open)
      );
      c.glowCircle(
         w * 0.86F + (float)Math.cos((double)t * 0.08) * 46.0F * drift - px * 28.0F,
         h * 0.84F + (float)Math.sin((double)t * 0.1) * 30.0F * drift - py * 16.0F,
         h * 0.28F,
         h * 0.45F,
         GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.18F * open)
      );
      c.glowCircle(
         w * 0.55F + (float)Math.sin((double)t * 0.06) * 60.0F * drift - px * 10.0F,
         h * 0.5F - py * 8.0F,
         h * 0.3F,
         h * 0.5F,
         GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.1F * open)
      );
      if (ui.stars()) {
         for (int i = 0; i < 150; i++) {
            float d = this.starDepth[i];
            float twinkle = calm ? 0.7F : 0.5F + 0.5F * (float)Math.sin((double)(t * (0.5F + d * 1.6F) + this.starPhase[i]));
            float a = (0.08F + 0.55F * twinkle * d) * open;
            c.circle(this.starX[i] * w - px * d * 18.0F, this.starY[i] * h - py * d * 12.0F, 0.4F + d * 0.95F, GfxHelper_L.withAlpha(-1, a));
         }
      }

      c.roundRectRadial(-w * 0.15F, -h * 0.15F, w * 1.3F, h * 1.3F, 0.0F, 0, GfxHelper_L.withAlpha(-16777216, 0.42F * open));
   }

   private static float hash(int n) {
      double s = Math.sin((double)n * 12.9898 + 78.233) * 43758.5453;
      return (float)(s - Math.floor(s));
   }
}
