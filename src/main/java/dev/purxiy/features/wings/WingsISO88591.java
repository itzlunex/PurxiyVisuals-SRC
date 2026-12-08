package dev.purxiy.features.wings;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.gfx.GfxHelper_L;
import net.minecraft.class_12137;
import org.joml.Vector3f;

final class WingsISO88591 {
   private static final int p;
   private final WingsISO885912.Inner_r t = new WingsISO885912.Inner_r();
   private final Vector3f P = new Vector3f();
   private final int[] i = new int[780];
   private final float[] E = new float[780];
   private final float[] M = new float[4];
   private final float[] j = new float[4];
   private final int[] W = new int[4];
   private float b = 1.0F;
   private float x;
   private float D = 1.0F;
   private float F;
   private static final long[] a;
   private static final Integer[] c;

   void draw(dev.purxiy.gfx.GfxAlphaDepth var1, WingDesign var2, int var3, float var4, float var5, WingsHelper_N var6, float var7, float var8, float var9, float var10, float var11) {
      long var12 = 26898191149235L;
      long var14 = var12 ^ 90529614716068L;
      long var16 = var12 ^ 25232700767810L;
      GpuTextureView var18 = WingsPurxiyWingFeathers.view();
      GpuTextureView var19 = var2.e ? WingsPurxiyWingFeathers.view() : WingsPurxiyWingFeathers.glowView();
      class_12137 var20 = WingsPurxiyWingFeathers.sampler();
      if (var18 != null && var19 != null && var20 != null && !(var1.alpha() <= 0.004F)) {
         this.t.clear();
         this.P.set(1.7F, 2.6F, 2.2F);
         WingsISO885912.build(this.t, var6, true, this.P, var2, var3, var4, var5);
         this.P.z += 0.15F;
         WingsISO885912.build(this.t, var6, false, this.P, var2, var3, var4, var5);
         WingsISO885912.Inner_r var21 = this.t;
         this.b = (float)Math.cos((double)var10);
         this.x = (float)Math.sin((double)var10);
         this.D = (float)Math.cos((double)var11);
         this.F = (float)Math.sin((double)var11);
         int var22 = var21.E / 4;
         float var23 = Float.MAX_VALUE;
         float var24 = -Float.MAX_VALUE;

         for (int var25 = 0; var25 < var22; var25++) {
            float var26 = 0.0F;

            for (int var27 = 0; var27 < 4; var27++) {
               int var28 = var25 * 4 + var27;
               var26 += this.d(var21.c[var28 * 3], var21.c[var28 * 3 + 2]);
            }

            this.E[var25] = var26 / 4.0F;
            this.i[var25] = var25;
            var23 = Math.min(var23, var26 / 4.0F);
            var24 = Math.max(var24, var26 / 4.0F);
         }

         b(this.i, this.E, var14, var22);
         float var30 = Math.max(0.5F, var24 - var23);

         for (int var31 = 0; var31 < var22; var31++) {
            int var32 = this.i[var31];
            float var33 = 0.84F + 0.16F * (this.E[var32] - var23) / var30;
            this.H(var1, var21, var32, var18, var20, false, var16, var33, var7, var8, var9);
            int var29 = var21.T[var32 * 4] | var21.T[var32 * 4 + 1] | var21.T[var32 * 4 + 2] | var21.T[var32 * 4 + 3];
            if (var29 >>> 24 > 2) {
               this.H(var1, var21, var32, var19, var20, true, var16, 1.0F, var7, var8, var9);
            }
         }
      } else {
         WingsPurxiyWingFeathers.prepare();
         WingsPurxiyWingFeathers.ready();
      }
   }

   private void H(
      dev.purxiy.gfx.GfxAlphaDepth var1,
      WingsISO885912.Inner_r var2,
      int var3,
      GpuTextureView var4,
      class_12137 var5,
      boolean var6,
      long var7,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      int var55 = 0;
      long var13 = var7 ^ 110634050157277L;
      int var16 = var3 * 4;
      byte var15 = 0;
      float var17 = Float.MAX_VALUE;
      float var18 = -Float.MAX_VALUE;
      float var19 = Float.MAX_VALUE;
      float var20 = -Float.MAX_VALUE;
      int var21 = 0;

      label113: {
         int var10000;
         while (true) {
            if (var21 < 4) {
               var10000 = var16;
               if (var7 > 1L) {
                  if (var15 != 0) {
                     break;
                  }

                  var10000 = var16 + var21;
               }

               int var22 = var10000;
               var17 = Math.min(var17, var2.G[var22 * 2]);
               var18 = Math.max(var18, var2.G[var22 * 2]);
               var19 = Math.min(var19, var2.G[var22 * 2 + 1]);
               var20 = Math.max(var20, var2.G[var22 * 2 + 1]);
               var21++;
               if (var15 == 0) {
                  continue;
               }
            }

            if (var7 < 0L) {
               break label113;
            }

            var10000 = 0;
            break;
         }

         var21 = var10000;
      }

      float[] var52;
      byte var10001;
      label99: {
         while (true) {
            if (var21 < 4) {
               int var41 = var16 + var21;
               var52 = var2.G;
               var10001 = var15;
               if (var7 < 1L) {
                  break label99;
               }

               if (var15 != 0) {
                  break;
               }

               float var60;
               int var53 = (var60 = var2.G[var41 * 2] - var17 - (var18 - var17) * 0.5F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
               if (var15 == 0) {
                  var53 = var53 < 0 ? 1 : 0;
               }

               int var23 = var53;
               float var61;
               int var54 = (var61 = var20 - var2.G[var41 * 2 + 1] - (var20 - var19) * 0.5F) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1);
               if (var15 == 0) {
                  var54 = var54 < 0 ? 1 : 0;
               }

               label90: {
                  int var24 = var54;
                  var55 = var24;
                  var10001 = var15;
                  if (var7 > 1L) {
                     if (var15 == 0) {
                        if (var24 != 0) {
                           var55 = var23;
                           if (var15 == 0) {
                              var55 = var23 != 0 ? 0 : 1;
                           }
                           break label90;
                        }

                        var55 = var23;
                     }

                     var10001 = var15;
                  }

                  if (var10001 == 0) {
                     var55 = var55 != 0 ? 3 : 2;
                  }
               }

               int var25 = var55;
               this.W[var25] = var41;
               float var26 = var2.c[var41 * 3];
               float var27 = var2.c[var41 * 3 + 2];
               this.M[var25] = var10 + (-var26 * this.b + var27 * this.x) * var12;
               this.j[var25] = var11 + (var2.c[var41 * 3 + 1] * this.D + this.d(var26, var27) * this.F) * var12;
               var21++;
               if (var15 == 0) {
                  continue;
               }
            }

            var52 = this.M;
            break;
         }

         var10001 = 0;
      }

      float var40 = var52[var10001];
      float var42 = this.j[0];
      float var43 = this.M[1] - var40;
      float var44 = this.j[1] - var42;
      float var45 = this.M[3] - var40;
      float var46 = this.j[3] - var42;
      float var48 = var17;
      float var28 = var18;
      int var29 = this.v(var2, this.W[0], var6, var9, var13);
      int var30 = this.v(var2, this.W[1], var6, var9, var13);
      int var31 = this.v(var2, this.W[2], var6, var9, var13);
      int var32 = this.v(var2, this.W[3], var6, var9, var13);
      float var33 = (float)Math.hypot((double)var43, (double)var44);
      float var56 = var33;
      if (var15 == 0) {
         if (var33 < 0.001F) {
            return;
         }

         var56 = (float)Math.atan2((double)var44, (double)var43);
      }

      float var34 = var56;
      float var35 = (float)Math.cos((double)var34);
      float var36 = (float)Math.sin((double)var34);
      float var37 = var45 * var35 + var46 * var36;
      float var38 = -var45 * var36 + var46 * var35;
      float var57 = var38;
      if (var15 == 0) {
         label73: {
            float var59 = 0.0F;
            if (var7 >= 1L) {
               if (!(var38 < 0.0F)) {
                  break label73;
               }

               var40 = this.M[1];
               var42 = this.j[1];
               var43 = -var43;
               var44 = -var44;
               var45 = this.M[2] - var40;
               var57 = this.j[2];
               var59 = var42;
            }

            var46 = var57 - var59;
            var48 = var18;
            var28 = var17;
            int var39 = var29;
            var29 = var30;
            var30 = var39;
            var39 = var31;
            var31 = var32;
            var32 = var39;
            var34 = (float)Math.atan2((double)var44, (double)var43);
            var35 = (float)Math.cos((double)var34);
            var36 = (float)Math.sin((double)var34);
            var37 = var45 * var35 + var46 * var36;
            var38 = -var45 * var36 + var46 * var35;
         }

         var57 = var38;
      }

      if (!(var57 < 0.001F)) {
         var1.push();
         var1.translate(var40, var42);
         var1.rotate(var34);
         var1.shear(var37 / var38);
         var1.imageCorners(var4, var5, false, 0.0F, 0.0F, var33, var38, var48, var20, var28, var19, 0.0F, 0.0F, 0.0F, 0.0F, var29, var30, var31, var32);
         var1.pop();
      }
   }

   private float d(float var1, float var2) {
      return var1 * this.x + var2 * this.b;
   }

   private int v(WingsISO885912.Inner_r var1, int var2, boolean var3, float var4, long var5) {
      boolean var7 = false;
      if (var3) {
         return var1.T[var2];
      } else {
         int var8 = var1.g[var2];
         int var10000 = 14309;
         long var10001 = 2155701975166757482L ^ var5;
         short var10002 = 29922;
         long var10003 = 3065184042635979119L ^ var5;
         var10000 = GfxHelper_L.lerp(-16777216, var8 | 0xFF000000, var4);
         var10002 = 28300;
         var10003 = 8575966716874027778L ^ var5;
         return GfxHelper_L.withAlpha(var10000, (float)(var8 >>> 24) / 255.0F);
      }
   }

   private static void b(int[] var0, float[] var1, long var2, int var4) {
      int var10 = 0;
      int var6 = 1;
      byte var5 = 0;

      while (var6 < var4) {
         int var7 = var0[var6];
         float var10000 = var1[var7];

         label47:
         while (true) {
            float var8 = var10000;

            label44:
            while (true) {
               int var9 = var6 - 1;

               label41:
               do {
                  var10 = var9;

                  do {
                     if (var10 < 0) {
                        break label41;
                     }

                     var10000 = var1[var0[var9]];
                     if (var5 != 0) {
                        continue label47;
                     }

                     float var11;
                     var10 = (var11 = var10000 - var8) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                  } while (var2 <= 1L);

                  if (var2 < 0L) {
                     break label44;
                  }

                  if (var10 <= 0) {
                     break;
                  }

                  var0[var9 + 1] = var0[var9];
                  var9--;
               } while (var5 == 0);

               if (var2 > 0L) {
                  var0[var9 + 1] = var7;
                  var10 = var5;
                  var6++;
                  break;
               }
            }

            if (var10 != 0) {
               return;
            }
            break;
         }
      }
   }

   static {
      long var0 = 140375258853230L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "²\u008e5f\u0085T©(vÀ<õ¹áðX";
      int var5 = "²\u008e5f\u0085T©(vÀ<õ¹áðX".length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var15 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var15;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[4];
                     short var9 = 27790;
                     p = 780;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var15;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = ".\u009d-õr»ê-<X\u0094\u0012uåqL";
                  var5 = ".\u009d-õr»ê-<X\u0094\u0012uåqL".length();
                  var2 = 0;
            }

            int var11 = var2;
            var2 += 8;
            var7 = var4.substring(var11, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

}
