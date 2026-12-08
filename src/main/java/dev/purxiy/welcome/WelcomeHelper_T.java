package dev.purxiy.welcome;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import java.util.Locale;

final class WelcomeHelper_T {
   static final float ROW = 62.0F;

   private WelcomeHelper_T() {
   }

   static void ring(GfxAlphaDepth c, float cx, float cy, float rx, float ry, float tilt, float alpha, boolean front, float draw) {
      if (!(alpha <= 0.01F) && !(draw <= 0.001F)) {
         c.push();
         c.translate(cx, cy);
         c.rotate(tilt);
         c.scale(1.0F, ry / rx);
         int bright = GfxHelper_L.withAlpha(ThemePalette.PURPLE, (front ? 0.85F : 0.32F) * alpha);
         int dim = GfxHelper_L.withAlpha(ThemePalette.INDIGO, (front ? 0.5F : 0.16F) * alpha);
         if (front) {
            c.arc(0.0F, 0.0F, rx, 2.4F, 0.0F, 180.0F * draw, bright, dim, false);
            c.arc(0.0F, 0.0F, rx, 10.0F, 25.0F, 130.0F * draw, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.08F * alpha), GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.0F), false);
         } else {
            c.arc(0.0F, 0.0F, rx, 2.0F, 180.0F, 180.0F * draw, dim, bright, false);
         }

         c.pop();
      }
   }

   static void moons(GfxAlphaDepth c, float cx, float cy, float rx, float ry, float tilt, float time, float alpha, boolean front, int count) {
      if (!(alpha <= 0.01F)) {
         float cos = (float)Math.cos((double)tilt);
         float sin = (float)Math.sin((double)tilt);

         for (int k = 0; k < count; k++) {
            double theta = (AssetMode.reduced() ? 0.6 : (double)time * 0.42) + (double)k * Math.PI * 2.0 / (double)count;
            float lx = (float)Math.cos(theta) * rx;
            float ly = (float)Math.sin(theta) * ry;
            if (Math.sin(theta) > 0.0 == front) {
               float px = cx + lx * cos - ly * sin;
               float py = cy + lx * sin + ly * cos;
               float depth = (float)(Math.sin(theta) + 1.0) / 2.0F;
               float r = (k == 0 ? 3.4F : 2.3F) * (0.7F + 0.3F * depth);
               float a = alpha * (0.35F + 0.65F * depth);
               c.glowCircle(px, py, r, r * 4.0F, GfxHelper_L.withAlpha(k == 0 ? ThemePalette.MAGENTA : ThemePalette.VIOLET, 0.45F * a));
               c.circle(px, py, r, GfxHelper_L.withAlpha(GfxHelper_L.lerp(-1, ThemePalette.PINK, k == 0 ? 0.35F : 0.1F), a));
            }
         }
      }
   }

   static void eyebrow(GfxAlphaDepth c, String text, float cx, float cy, float alpha) {
      String caps = text.toUpperCase(Locale.ROOT);
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, caps, 10.5F, 0.16F);
      float x = cx - (tw + 14.0F) / 2.0F;
      c.glowCircle(x + 3.0F, cy, 2.6F, 8.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.5F * alpha));
      c.circle(x + 3.0F, cy, 2.6F, GfxHelper_L.withAlpha(ThemePalette.PINK, alpha));
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, caps, x + 14.0F, cy, 10.5F, GfxHelper_L.withAlpha(ThemePalette.TEXT_2, alpha), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.16F);
   }

   static void option(GfxAlphaDepth c, float x, float y, float w, String icon, String label, String description, float reserve, float hover) {
      float cy = y + 31.0F;
      if (hover > 0.01F) {
         c.roundRect(x + 6.0F, y + 4.0F, w - 12.0F, 54.0F, 14.0F, GfxHelper_L.withAlpha(-1, 0.035F * hover));
      }

      dev.purxiy.ui.canvas.CanvasNone.iconTile(c, x + 16.0F, cy - 18.0F, 36.0F, 11.0F, icon, 0.0F, hover);
      float tx = x + 16.0F + 36.0F + 14.0F;
      float room = w - (tx - x) - reserve - 28.0F;
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, tx, cy - 9.0F, 13.5F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, description, 11.5F, Math.max(40.0F, room), 0.0F),
         tx,
         cy + 10.0F,
         11.5F,
         ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
   }

   static void divider(GfxAlphaDepth c, float x, float y, float w) {
      c.rect(x + 18.0F, y, w - 36.0F, 1.0F, 234881023);
   }

   static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }

   static float hash(int n) {
      double s = Math.sin((double)n * 12.9898 + 78.233) * 43758.5453;
      return (float)(s - Math.floor(s));
   }
}
