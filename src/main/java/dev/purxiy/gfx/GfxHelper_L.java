package dev.purxiy.gfx;

public final class GfxHelper_L {
   public static final int WHITE = -1;
   public static final int BLACK = -16777216;
   public static final int TRANSPARENT = 0;

   private GfxHelper_L() {
   }

   public static int argb(int a, int r, int g, int b) {
      return clamp8(a) << 24 | clamp8(r) << 16 | clamp8(g) << 8 | clamp8(b);
   }

   public static int argb(float a, float r, float g, float b) {
      return argb(Math.round(a * 255.0F), Math.round(r * 255.0F), Math.round(g * 255.0F), Math.round(b * 255.0F));
   }

   public static int rgb(int rgb) {
      return 0xFF000000 | rgb;
   }

   public static int alpha(int c) {
      return c >>> 24;
   }

   public static int red(int c) {
      return c >> 16 & 0xFF;
   }

   public static int green(int c) {
      return c >> 8 & 0xFF;
   }

   public static int blue(int c) {
      return c & 0xFF;
   }

   public static int withAlpha(int c, float alpha) {
      return clamp8(Math.round(alpha * 255.0F)) << 24 | c & 16777215;
   }

   public static int fade(int c, float factor) {
      if (factor >= 1.0F) {
         return c;
      } else {
         int a = Math.round((float)(c >>> 24) * Math.max(0.0F, factor));
         return a << 24 | c & 16777215;
      }
   }

   public static int lerp(int from, int to, float t) {
      if (t <= 0.0F) {
         return from;
      } else if (t >= 1.0F) {
         return to;
      } else {
         int a = Math.round((float)alpha(from) + (float)(alpha(to) - alpha(from)) * t);
         int r = Math.round((float)red(from) + (float)(red(to) - red(from)) * t);
         int g = Math.round((float)green(from) + (float)(green(to) - green(from)) * t);
         int b = Math.round((float)blue(from) + (float)(blue(to) - blue(from)) * t);
         return argb(a, r, g, b);
      }
   }

   public static int shade(int c, float amount) {
      return amount >= 0.0F ? lerp(c, c | 16777215, amount) : lerp(c, c & 0xFF000000, -amount);
   }

   static int toAbgr(int argb) {
      return argb & -16711936 | argb >> 16 & 0xFF | (argb & 0xFF) << 16;
   }

   private static int clamp8(int v) {
      return v < 0 ? 0 : Math.min(v, 255);
   }
}
