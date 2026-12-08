package dev.purxiy.features.targethud;

import java.util.Arrays;

public final class TargethudHelper_Q {
   public static final float T = 1.428148F;
   public static final float V = 10.0F;
   public static final float U = 0.6F;
   public static final float d = 1.5F;
   public static final double y = 1.25;
   public static final float J = 0.46F;
   private static final String a;

   private TargethudHelper_Q() {
   }

   public static float scale(float var0, float var1, float var2) {
      float var3 = var1 / 1.428148F * 10.0F / Math.max(0.05F, var0);
      float var4 = 1.0F + (var3 - 1.0F) * clamp01(var2);
      return Math.max(0.6F, Math.min(1.5F, var4));
   }

   public static int readable(int var0, int var1) {
      int var2 = var0 | 0xFF000000;
      if (lightness(var2) < 0.46F) {
         float[] var3 = hsl(var2);
         float var4 = var3[1] * 0.9F;
         float var5 = var3[2];
         float var6 = 1.0F;

         for (int var7 = 0; var7 < 16; var7++) {
            float var8 = (var5 + var6) / 2.0F;
            if (lightness(fromHsl(var3[0], var4, var8)) < 0.46F) {
               var5 = var8;
            } else {
               var6 = var8;
            }
         }

         var2 = fromHsl(var3[0], var4, var6);
      }

      var2 = dev.purxiy.gfx.GfxHelper_L.lerp(var2, var1, 0.12F);
      return var0 & 0xFF000000 | var2 & 16777215;
   }

   static float[] hsl(int var0) {
      float var1 = (float)dev.purxiy.gfx.GfxHelper_L.red(var0) / 255.0F;
      float var2 = (float)dev.purxiy.gfx.GfxHelper_L.green(var0) / 255.0F;
      float var3 = (float)dev.purxiy.gfx.GfxHelper_L.blue(var0) / 255.0F;
      float var4 = Math.max(var1, Math.max(var2, var3));
      float var5 = Math.min(var1, Math.min(var2, var3));
      float var6 = (var4 + var5) / 2.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = var4 - var5;
      if (var9 > 1.0E-6F) {
         var8 = var6 > 0.5F ? var9 / (2.0F - var4 - var5) : var9 / (var4 + var5);
         if (var4 == var1) {
            var7 = (var2 - var3) / var9 + (float)(var2 < var3 ? 6 : 0);
         } else if (var4 == var2) {
            var7 = (var3 - var1) / var9 + 2.0F;
         } else {
            var7 = (var1 - var2) / var9 + 4.0F;
         }

         var7 /= 6.0F;
      }

      return new float[]{var7, var8, var6};
   }

   static int fromHsl(float var0, float var1, float var2) {
      long var3 = 43256330100357L;
      long var5 = var3 ^ 11151056340048L;
      if (var1 <= 1.0E-6F) {
         return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, var2, var2, var2);
      } else {
         float var7 = var2 < 0.5F ? var2 * (1.0F + var1) : var2 + var1 - var2 * var1;
         float var8 = 2.0F * var2 - var7;
         return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, o(var8, var7, var0 + 0.33333334F, var5), o(var8, var7, var0, var5), o(var8, var7, var0 - 0.33333334F, var5));
      }
   }

   private static float o(float var0, float var1, float var2, long var3) {
      float var10000;
      label53: {
         float var8;
         label52: {
            boolean var5 = false;
            var10000 = var2;
            boolean var10001 = false;
            if (var3 >= 1L) {
               if (true) {
                  var8 = 0.0F;
                  if (var3 <= 1L) {
                     break label52;
                  }

                  if (var2 < 0.0F) {
                     var10000 = var2;
                     var8 = 1.0F;
                     break label52;
                  }

                  var10000 = var2;
               }

               var10001 = false;
            }

            if (!var10001) {
               var8 = 1.0F;
               if (var3 >= 0L) {
                  if (!(var10000 > 1.0F)) {
                     var10000 = var2;
                     break label53;
                  }

                  var10000 = var2;
                  var8 = 1.0F;
               }

               var10000 -= var8;
            }
            break label53;
         }

         var10000 += var8;
      }

      var2 = var10000;
      var10000 = var2;
      float var10 = 0.16666667F;
      if (var3 > 1L) {
         if (!(var2 < 0.16666667F)) {
            if (var2 < 0.5F) {
               return var1;
            }

            return var2 < 0.6666667F ? var0 + (var1 - var0) * (0.6666667F - var2) * 6.0F : var0;
         }

         var10000 = var0;
         var10 = (var1 - var0) * 6.0F * var2;
      }

      return var10000 + var10;
   }

   public static float lightness(int var0) {
      return (0.299F * (float)dev.purxiy.gfx.GfxHelper_L.red(var0) + 0.587F * (float)dev.purxiy.gfx.GfxHelper_L.green(var0) + 0.114F * (float)dev.purxiy.gfx.GfxHelper_L.blue(var0)) / 255.0F;
   }

   public static float contrast(int var0, int var1) {
      long var2 = 9342420843107L;
      long var4 = var2 ^ 12306219488548L;
      float var6 = X(var0, var4);
      float var7 = X(var1, var4);
      return (Math.max(var6, var7) + 0.05F) / (Math.min(var6, var7) + 0.05F);
   }

   private static float X(int var0, long var1) {
      long var3 = var1 ^ 75750964405292L;
      return 0.2126F * B(var3, dev.purxiy.gfx.GfxHelper_L.red(var0)) + 0.7152F * B(var3, dev.purxiy.gfx.GfxHelper_L.green(var0)) + 0.0722F * B(var3, dev.purxiy.gfx.GfxHelper_L.blue(var0));
   }

   private static float B(long var0, int var2) {
      float var4 = (float)var2 / 255.0F;
      boolean var3 = false;
      float var10000 = var4;
      if (!var3) {
         float var10001 = 0.04045F;
         if (var0 > 1L) {
            if (var4 <= 0.04045F) {
               return var4 / 12.92F;
            }

            var10000 = var4 + 0.055F;
            var10001 = 1.055F;
         }

         var10000 /= var10001;
      }

      return (float)Math.pow((double)var10000, 2.4F);
   }

   public static int cluster(double[] var0, double[] var1, double[] var2, int var3, double var4, int[] var6) {
      long var7 = 122966069644553L;
      long var9 = var7 ^ 66062584698265L;
      int[] var11 = new int[var3];
      int var12 = 0;

      while (var12 < var3) {
         var11[var12] = var12++;
      }

      double var22 = var4 * var4;

      for (int var14 = 0; var14 < var3; var14++) {
         for (int var15 = var14 + 1; var15 < var3; var15++) {
            double var16 = var0[var14] - var0[var15];
            double var18 = var2[var14] - var2[var15];
            if (var16 * var16 + var18 * var18 <= var22 && Math.abs(var1[var14] - var1[var15]) <= 1.0) {
               int var20 = l(var9, var11, var14);
               int var21 = l(var9, var11, var15);
               if (var20 != var21) {
                  var11[Math.max(var20, var21)] = Math.min(var20, var21);
               }
            }
         }
      }

      int var23 = 0;
      int[] var24 = new int[var3];
      Arrays.fill(var24, -1);

      for (int var25 = 0; var25 < var3; var25++) {
         int var17 = l(var9, var11, var25);
         if (var24[var17] < 0) {
            var24[var17] = var23++;
         }

         var6[var25] = var24[var17];
      }

      return var23;
   }

   private static int l(long var0, int[] var2, int var3) {
      boolean var4 = false;

      while (true) {
         do {
            if (var2[var3] == var3) {
               if (var0 >= 0L) {
                  return var3;
               }
               break;
            }

            var2[var3] = var2[var2[var3]];
         } while (var0 <= 0L);

         var3 = var2[var3];
      }
   }

   public static String count(int var0) {
      if (var0 < 1000) {
         return Integer.toString(var0);
      } else if (var0 < 10000) {
         int var1 = Math.round((float)var0 / 100.0F);
         return var1 % 10 == 0 ? var1 / 10 + "k" : var1 / 10 + "." + var1 % 10 + "k";
      } else {
         return Math.round((float)var0 / 1000.0F) + "k";
      }
   }

   public static String hearts(float var0) {
      int var3 = Math.max(0, Math.round(var0));
      return var3 % 2 == 0 ? Integer.toString(var3 / 2) : var3 / 2 + a;
   }

   public static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }
   static {
      _vf_static: {
      char[] var10001 = "8Z".toCharArray();
      int var10003 = var10001.length;
      int var0 = 0;
      char[] var10 = var10001;
      int var3 = var10003;
      char[] var16;
      int var10004;
      if (var10003 <= 1) {
         var16 = var10001;
         var10004 = var0;
      } else {
         var10 = var10001;
         var3 = var10003;
         if (var10003 <= var0) {
            String var24 = new String(var10001).intern();
            byte var8 = -1;
            a = var24;
            break _vf_static;
         }

         var16 = var10001;
         var10004 = var0;
      }

      while (true) {
         var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
            case 0 -> 22;
            case 1 -> 111;
            case 2 -> 106;
            case 3 -> 84;
            case 4 -> 41;
            case 5 -> 100;
            default -> 45;
         });
         var0++;
         if (var3 == 0) {
            var10004 = var3;
            var16 = var10;
         } else {
            if (var3 <= var0) {
               String var23 = new String(var10).intern();
               byte var7 = -1;
               a = var23;
               break _vf_static;
            }

            var16 = var10;
            var10004 = var0;
         }
      }
   
      }
   }
}
