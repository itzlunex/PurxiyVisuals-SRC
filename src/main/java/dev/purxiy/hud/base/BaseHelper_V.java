package dev.purxiy.hud.base;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;

public final class BaseHelper_V {
   private BaseHelper_V() {
   }

   public static float facing(float yaw, boolean north) {
      if (!north) {
         return 0.0F;
      } else {
         double rad = Math.toRadians((double)yaw);
         return (float)Math.atan2(-Math.sin(rad), -Math.cos(rad));
      }
   }

   public static void arrow(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float angle, float scale, int color) {
      c.push();
      c.translate(x, y);
      c.rotate(angle);
      c.scale(scale);
      float tipY = -5.2F;
      float baseY = 4.0F;
      float side = 3.9F;
      float notchY = 1.7F;
      c.triangle(0.0F, tipY, -side, baseY, 0.0F, notchY, color);
      c.triangle(0.0F, tipY, 0.0F, notchY, side, baseY, color);
      float w = 1.1F;
      c.line(0.0F, tipY, -side, baseY, w, color);
      c.line(-side, baseY, 0.0F, notchY, w, color);
      c.line(0.0F, notchY, side, baseY, w, color);
      c.line(side, baseY, 0.0F, tipY, w, color);
      c.pop();
   }

   public static void iconTile(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float size, float r, String icon, float active, float hover) {
      c.roundRect(x, y, size, size, r, GfxHelper_L.lerp(268435455, 402653183, hover));
      if (active > 0.005F) {
         c.glow(x, y, size, size, r, 18.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.3F * active));
         c.pushAlpha(active);
         c.roundRectGradient(x, y, size, size, r, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         c.roundRectCorners(x, y, size, size, r, 872415231, 352321535, 16777215, 16777215);
         c.popAlpha();
      }

      c.roundRectOutline(x, y, size, size, r, 1.0F, GfxHelper_L.lerp(318767103, 654311423, Math.max(hover, active)));
      c.icon(icon, x + size / 2.0F, y + size / 2.0F, size * 0.46F, GfxHelper_L.lerp(GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hover), ThemePalette.TEXT, active));
   }
}
