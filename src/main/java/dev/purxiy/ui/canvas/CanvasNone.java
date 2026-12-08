package dev.purxiy.ui.canvas;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import net.minecraft.class_3675.class_307;

public final class CanvasNone {
   private CanvasNone() {
   }

   public static void surface(GfxAlphaDepth c, float x, float y, float w, float h, float r, float elevation, float accent) {
      c.shadow(x, y, w, h, r, 22.0F + elevation * 22.0F, 0.0F, 0.0F, 6.0F + elevation * 10.0F, GfxHelper_L.withAlpha(-16777216, 0.3F + elevation * 0.14F));
      if (accent > 0.005F) {
         c.glow(x, y, w, h, r, 28.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.16F * accent));
      }

      c.glass(x, y, w, h, r, ThemePalette.GLASS_TINT);
      c.roundRectCorners(x, y, w, h, r, 285212671, 167772159, 16777215, 50331647);
      c.roundRectOutlineGradient(
         x, y, w, h, r, 1.0F, 90.0F, GfxHelper_L.lerp(721420287, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.85F), accent), GfxHelper_L.lerp(150994943, GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.35F), accent)
      );
   }

   public static void iconTile(GfxAlphaDepth c, float x, float y, float size, float r, String icon, float active, float hover) {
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

   public static float keyCap(GfxAlphaDepth c, String label, float x, float cy, float size, int textColor) {
      float tw = c.textWidth(FontInterRegular.SEMIBOLD, label, size);
      float h = size + 10.0F;
      float w = Math.max(h, tw + 12.0F);
      c.roundRectBordered(x, cy - h / 2.0F, w, h, 6.0F, 318767103, 1.0F, 486539263);
      c.text(FontInterRegular.SEMIBOLD, label, x + w / 2.0F, cy, size, textColor, FontMode2.CENTER, FontMode.MIDDLE);
      return w;
   }

   public static String keyName(int key) {
      if (key == -1) {
         return "None";
      } else {
         String name = class_307.field_1668.method_1447(key).method_27445().getString();
         return name.isEmpty() ? "Key " + key : name;
      }
   }
}
