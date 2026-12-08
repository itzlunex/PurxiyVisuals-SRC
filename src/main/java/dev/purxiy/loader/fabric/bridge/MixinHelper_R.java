package dev.purxiy.loader.fabric.bridge;

public final class MixinHelper_R {
   private MixinHelper_R() {
   }

   public static float[] rgbToHsv(int rgb) {
      float r = (float)(rgb >>> 16 & 0xFF) / 255.0F;
      float g = (float)(rgb >>> 8 & 0xFF) / 255.0F;
      float b = (float)(rgb & 0xFF) / 255.0F;
      float max = Math.max(r, Math.max(g, b));
      float min = Math.min(r, Math.min(g, b));
      float d = max - min;
      float h = 0.0F;
      if (d > 1.0E-6F) {
         if (max == r) {
            h = (g - b) / d % 6.0F;
         } else if (max == g) {
            h = (b - r) / d + 2.0F;
         } else {
            h = (r - g) / d + 4.0F;
         }

         h /= 6.0F;
         if (h < 0.0F) {
            h++;
         }
      }

      return new float[]{h, max <= 0.0F ? 0.0F : d / max, max};
   }

   public static int hsvToRgb(float h, float s, float v) {
      float hh = h % 1.0F * 6.0F;
      int sector = (int)Math.floor((double)hh);
      float f = hh - (float)sector;
      float p = v * (1.0F - s);
      float q = v * (1.0F - s * f);
      float t = v * (1.0F - s * (1.0F - f));
      float r;
      float g;
      float b;
      switch (sector % 6) {
         case 0:
            r = v;
            g = t;
            b = p;
            break;
         case 1:
            r = q;
            g = v;
            b = p;
            break;
         case 2:
            r = p;
            g = v;
            b = t;
            break;
         case 3:
            r = p;
            g = q;
            b = v;
            break;
         case 4:
            r = t;
            g = p;
            b = v;
            break;
         default:
            r = v;
            g = p;
            b = q;
      }

      return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, r, g, b);
   }
}
