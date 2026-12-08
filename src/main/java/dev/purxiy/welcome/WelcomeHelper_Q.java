package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricProfile;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;

final class WelcomeHelper_Q {
   private static final int STARS = 170;
   private final float[] starX = new float[170];
   private final float[] starY = new float[170];
   private final float[] starDepth = new float[170];
   private final float[] starPhase = new float[170];

   WelcomeHelper_Q() {
      for (int i = 0; i < 170; i++) {
         this.starX[i] = WelcomeHelper_T.hash(i * 4 + 11);
         this.starY[i] = WelcomeHelper_T.hash(i * 4 + 12) * 0.9F;
         float d = WelcomeHelper_T.hash(i * 4 + 13);
         this.starDepth[i] = 0.2F + 0.8F * d * d;
         this.starPhase[i] = WelcomeHelper_T.hash(i * 4 + 14) * (float) (Math.PI * 2);
      }
   }

   void render(UiCanvas f, float open, float progress) {
      GfxAlphaDepth c = f.canvas;
      float w = c.width();
      float h = c.height();
      FabricProfile.g ui = dev.purxiy.core.module.ModuleRegistry.INTERFACE;
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float t = f.time;
      c.blurStrength(ui.blur.enabled() ? open : 0.0F);
      if (ui.blur.enabled()) {
         c.glass(0.0F, 0.0F, w, h, 0.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16448498), 0.62F), open, 1.1F, 0.012F);
      } else {
         c.rect(0.0F, 0.0F, w, h, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16448498), 0.8F * open));
      }

      c.roundRectGradient(
         0.0F, 0.0F, w, h, 0.0F, 90.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16580086), 0.55F * open), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16054504), 0.1F * open)
      );
      float px = calm ? 0.0F : f.mouseX / w - 0.5F;
      float py = calm ? 0.0F : f.mouseY / h - 0.5F;
      float drift = calm ? 0.0F : 1.0F;
      c.glowCircle(
         w * 0.2F + (float)Math.sin((double)t * 0.1) * 44.0F * drift - px * 20.0F,
         h * 0.26F + (float)Math.cos((double)t * 0.08) * 26.0F * drift - py * 12.0F,
         h * 0.26F,
         h * 0.46F,
         GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.3F * open)
      );
      c.glowCircle(
         w * 0.82F + (float)Math.cos((double)t * 0.07) * 50.0F * drift - px * 28.0F,
         h * 0.3F + (float)Math.sin((double)t * 0.09) * 30.0F * drift - py * 16.0F,
         h * 0.22F,
         h * 0.42F,
         GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.13F * open)
      );
      c.glowCircle(
         w * 0.5F + (float)Math.sin((double)t * 0.05) * 60.0F * drift - px * 10.0F,
         h * 0.55F - py * 8.0F,
         h * 0.3F,
         h * 0.5F,
         GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.08F * open)
      );

      for (int i = 0; i < 170; i++) {
         float d = this.starDepth[i];
         float twinkle = calm ? 0.7F : 0.5F + 0.5F * (float)Math.sin((double)(t * (0.5F + d * 1.6F) + this.starPhase[i]));
         float a = (0.07F + 0.5F * twinkle * d) * open;
         c.circle(this.starX[i] * w - px * d * 18.0F, this.starY[i] * h - py * d * 12.0F, 0.4F + d * 0.95F, GfxHelper_L.withAlpha(-1, a));
      }

      this.horizon(c, w, h, open, progress, t, calm, px);
      c.roundRectRadial(-w * 0.15F, -h * 0.15F, w * 1.3F, h * 1.3F, 0.0F, 0, GfxHelper_L.withAlpha(-16777216, 0.4F * open));
   }

   private void horizon(GfxAlphaDepth c, float w, float h, float open, float progress, float t, boolean calm, float px) {
      float radius = w * 1.25F;
      float top = h * (0.935F - 0.075F * progress);
      float cx = w * 0.5F - px * 14.0F;
      float cy = top + radius;
      float breathe = calm ? 1.0F : 0.92F + 0.08F * (float)Math.sin((double)(t * 0.7F));
      float sx = w * 0.79F - px * 22.0F;
      float sy = top - h * (0.09F + 0.05F * progress);
      float star = open * (0.55F + 0.45F * progress) * breathe;
      c.glowCircle(sx, sy, 3.0F, 26.0F, GfxHelper_L.withAlpha(ThemePalette.PINK, 0.35F * star));
      c.line(sx - 14.0F, sy, sx, sy, 1.1F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.0F), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.55F * star));
      c.line(sx, sy, sx + 14.0F, sy, 1.1F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.55F * star), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.0F));
      c.line(sx, sy - 10.0F, sx, sy, 1.1F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.0F), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.45F * star));
      c.line(sx, sy, sx, sy + 10.0F, 1.1F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.45F * star), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-5633), 0.0F));
      c.circle(sx, sy, 1.9F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-2817), 0.95F * star));
      float glow = (0.14F + 0.2F * progress) * open * breathe;
      c.glowCircle(cx, cy, radius, h * (0.16F + 0.06F * progress), GfxHelper_L.withAlpha(ThemePalette.VIOLET, glow));
      c.glowCircle(cx, cy, radius, h * 0.035F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, glow * 0.8F));
      c.pushAlpha(open);
      c.circleRadial(cx, cy, radius, dev.purxiy.ui.theme.ThemeUniforms.tint(-16382963), dev.purxiy.ui.theme.ThemeUniforms.tint(-15463127));
      float span = (float)Math.toDegrees(Math.asin((double)Math.min(1.0F, w * 0.62F / radius)));
      int rim = GfxHelper_L.withAlpha(GfxHelper_L.lerp(ThemePalette.PURPLE, ThemePalette.PINK, 0.25F), 0.5F + 0.4F * progress);
      c.arc(cx, cy, radius, 1.6F, -90.0F - span, span, dev.purxiy.ui.theme.ThemeUniforms.tint(11870196), rim, false);
      c.arc(cx, cy, radius, 1.6F, -90.0F, span, rim, dev.purxiy.ui.theme.ThemeUniforms.tint(11870196), false);
      c.popAlpha();
   }
}
