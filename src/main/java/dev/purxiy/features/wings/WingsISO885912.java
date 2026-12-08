package dev.purxiy.features.wings;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_4588;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class WingsISO885912 {
   public static final int y = 0;
   public static final int O = 1;
   public static final int P;
   public static final int s;
   public static final int H;
   public static final int r;
   public static final int t;
   private static final float[] o;
   private static final float[] K;
   private static final float[] p;
   private static final float D = 2.2F;
   private static final int R;
   static final List<WingsISO885912.Inner_o> i;
   static final List<WingsISO885912.Inner_o> X;
   private static final float[] M;
   private static final float[] c;
   private static final float[] f;
   private static final Matrix4f z;
   private static final Matrix3f C;
   private static final Vector3f n;
   private static final Vector3f G;
   private static final float[] l;
   private static final float[] u;
   private static final float[] g;
   private static final int[] W;
   private static final int[] a;
   private static final long[] b;
   private static final Integer[] d;

   private WingsISO885912() {
   }
   private static List C(long var0) {
      int var31 = 0;
      float var36 = 0.0F;
      float var43 = 0.0F;
      float var56 = 0.0F;
      long var2 = var0 ^ 139310447100431L;
      long var10001 = var0 ^ 106250891101043L;
      int var4 = (int)((var0 ^ 106250891101043L) >>> 32);
      int var5 = (int)((var0 ^ 106250891101043L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      ArrayList var7 = new ArrayList();
      int var8 = 0;

      int var10000;
      while (true) {
         if (var8 < 4) {
            var10000 = var8;
            if (var0 <= 1L) {
               break;
            }

            float var9 = (float)var8 / 3.0F;
            var7.add(
               new WingsISO885912.Inner_o(
                  3,
                  WingsPurxiyWingFeathers.Inner_f.i,
                  0.05F + 0.28F * var9,
                  6.6F - 1.2F * var9,
                  3.4F,
                  -98.0F - 4.0F * var9,
                  -120.0F + 10.0F * var9,
                  -0.62F,
                  0.02F + 0.06F * var9,
                  4.0F,
                  D(var2, var8, 1),
                  0.0F
               )
            );
            var8++;
            if (var0 > 1L) {
               continue;
            }
         }

         short var29 = 20227;
         var10001 = 4698839828104357245L ^ var0;
         var10000 = 10;
         break;
      }

      float[] var30 = new float[var10000];
      var30[0] = 9.9F;
      var30[1] = 10.7F;
      var30[2] = 11.5F;
      var30[3] = 12.3F;
      var30[4] = 13.0F;
      var30[5] = 13.5F;
      short var10002 = 2902;
      long var10003 = 2334338500435992867L ^ var0;
      var30[6] = 13.8F;
      var10002 = 12313;
      var10003 = 673081871855114869L ^ var0;
      var30[7] = 13.7F;
      var10002 = 27595;
      var10003 = 1277103168375095743L ^ var0;
      var30[8] = 13.1F;
      var10002 = 32458;
      var10003 = 773880839937529014L ^ var0;
      var30[9] = 11.7F;
      float[] var14 = var30;
      int var15 = 0;

      while (true) {
         short var41 = 8065;
         long var53 = 8364732420866864624L ^ var0;
         if (var15 < 10) {
            float var10 = (float)var15 / 9.0F;
            float var11 = D(var2, var15, 2);
            float var12 = -82.0F + 88.0F * (float)Math.pow((double)var10, 0.8F) + (var11 - 0.5F) * 2.0F;
            float var10005 = 2.0F + 0.98F * var10;
            float var10006 = var14[var15] * (0.97F + 0.06F * var11);
            float var10008 = -100.0F - 8.0F * var10;
            short var10012 = 5356;
            long var10013 = 5528550398936874652L ^ var0;
            var31 = var7.add(
               new WingsISO885912.Inner_o(
                  0,
                  WingsPurxiyWingFeathers.Inner_f.g,
                  var10005,
                  var10006,
                  3.4F,
                  var10008,
                  var12,
                  0.08F + 0.016F * (float)(9 - var15),
                  0.72F + 0.28F * var10,
                  7.0F + 5.0F * var10,
                  var11,
                  0.0F
               )
            ) ? 1 : 0;
            if (var0 <= 1L) {
               break;
            }

            var15++;
            if (var0 > 0L) {
               continue;
            }
         }

         var31 = 0;
         break;
      }

      var15 = var31;

      while (true) {
         short var42 = 30629;
         long var54 = 8209370757527576012L ^ var0;
         if (var15 < 11) {
            var10000 = var15;
            if (var0 <= 0L) {
               break;
            }

            float var18 = (float)var15 / 10.0F;
            float var20 = D(var2, var15, 3);
            var7.add(
               new WingsISO885912.Inner_o(
                  1,
                  WingsPurxiyWingFeathers.Inner_f.H,
                  2.0F - 0.95F * var18,
                  (9.7F + 0.6F * var18) * (0.97F + 0.06F * var20),
                  3.6F,
                  -100.0F + 8.0F * var18,
                  -88.0F - 9.0F * var18 + (var20 - 0.5F) * 2.5F,
                  0.02F * var18,
                  0.68F - 0.33F * var18,
                  4.0F,
                  var20,
                  0.0F
               )
            );
            long var76;
            var10000 = (var76 = var0 - 1L) == 0L ? 0 : (var76 < 0L ? -1 : 1);
            var15++;
            if (var10000 >= 0) {
               continue;
            }
         }

         var10000 = 4;
         break;
      }

      float[] var34 = new float[var10000];
      var34[0] = 9.8F;
      var34[1] = 9.1F;
      var34[2] = 8.1F;
      var34[3] = 6.9F;
      float[] var17 = var34;
      int var19 = 0;

      float var22;
      float var24;
      label111:
      while (true) {
         if (var19 < 4) {
            float var35 = (float)var19;
            if (var0 < 1L) {
               var22 = var35;
               var10002 = 10688;
               var10003 = 8054690656309527478L ^ var0;
               var24 = D(var2, var19, 8);
               var36 = 0.02F;
               var43 = 2.9F;
               var56 = var22;
               break;
            }

            var22 = var35 / 3.0F;
            var7.add(
               new WingsISO885912.Inner_o(
                  2,
                  WingsPurxiyWingFeathers.Inner_f.L,
                  0.95F - 0.6F * var22,
                  var17[var19],
                  3.8F,
                  -92.0F + 2.0F * var22,
                  -102.0F - 16.0F * var22,
                  -0.06F,
                  0.33F - 0.2F * var22,
                  3.0F,
                  D(var2, var19, 4),
                  0.0F
               )
            );
            var19++;
            if (var0 > 1L) {
               continue;
            }

            var19 = 0;
         } else {
            var19 = 0;
         }

         while (true) {
            short var44 = 20515;
            long var57 = 3457811651070736969L ^ var0;
            if (var19 < 11) {
               var22 = (float)var19 / 10.0F;
               float var37 = D(var2, var19, 5);
               if (var0 < 0L) {
                  var24 = var37;
                  var36 = 0.02F;
                  var43 = 2.9F;
                  var56 = var22;
                  break label111;
               }

               var24 = var37;
               var7.add(
                  new WingsISO885912.Inner_o(
                     3,
                     WingsPurxiyWingFeathers.Inner_f.i,
                     2.0F - 0.95F * var22,
                     (4.7F + 0.3F * var22) * (0.94F + 0.12F * var24),
                     3.5F,
                     -98.0F + 7.0F * var22,
                     -84.0F - 9.0F * var22 + (var24 - 0.5F) * 4.0F,
                     -0.24F,
                     0.68F - 0.33F * var22,
                     3.0F,
                     var24,
                     0.25F
                  )
               );
               var19++;
               if (var0 >= 1L) {
                  continue;
               }
            }

            var19 = 0;

            label62: {
               do {
                  short var45 = 10688;
                  long var58 = 8054690656309527478L ^ var0;
                  if (var19 >= 8) {
                     break;
                  }

                  var22 = (float)var19 / 7.0F;
                  short var71 = 23023;
                  long var10004 = 5950210021179175808L ^ var0;
                  var24 = D(var2, var19, 6);
                  float var13 = -80.0F + 76.0F * (float)Math.pow((double)var22, 0.8F) + (var24 - 0.5F) * 4.0F;
                  long var77;
                  var10000 = (var77 = var0 - 0L) == 0L ? 0 : (var77 < 0L ? -1 : 1);
                  var7.add(
                     new WingsISO885912.Inner_o(
                        3,
                        WingsPurxiyWingFeathers.Inner_f.i,
                        2.02F + 0.86F * var22,
                        (4.6F - 0.9F * var22) * (0.94F + 0.12F * var24),
                        3.1F,
                        -100.0F - 6.0F * var22,
                        var13,
                        -0.22F,
                        0.72F + 0.22F * var22,
                        3.0F,
                        var24,
                        0.25F
                     )
                  );
                  if (var10000 < 0) {
                     break label62;
                  }

                  var19++;
               } while (var0 > 0L);

               var19 = 0;
            }

            do {
               short var46 = 999;
               long var59 = 7937237328069716362L ^ var0;
               if (var19 >= 14) {
                  var19 = 0;
                  short var48 = 21788;
                  long var63 = 4993088509936844643L ^ var0;
                  if (var19 >= 20) {
                     return List.copyOf(var7);
                  }

                  var22 = (float)var19 / 19.0F;
                  var10002 = 10688;
                  var10003 = 8054690656309527478L ^ var0;
                  var24 = D(var2, var19, 8);
                  var36 = 0.02F;
                  var43 = 2.9F;
                  var56 = var22;
                  break label111;
               }

               var22 = (float)var19 / 13.0F;
               var10002 = 1957;
               var10003 = 9004294902268194270L ^ var0;
               var24 = D(var2, var19, 7);
               var36 = 0.3F;
               var43 = 2.5F;
               var56 = var22;
               if (var0 <= 1L) {
                  break label111;
               }

               float var27 = 0.3F + 2.5F * var22;
               var7.add(
                  new WingsISO885912.Inner_o(
                     4,
                     WingsPurxiyWingFeathers.Inner_f.i,
                     var27,
                     (3.9F - 0.9F * var22) * (0.92F + 0.16F * var24),
                     3.4F - 0.5F * var22,
                     -92.0F - 12.0F * var22,
                     A(var27, var4, (short)var5, (short)var6) + 10.0F + (var24 - 0.5F) * 6.0F,
                     -0.4F,
                     I(var27),
                     2.0F,
                     var24,
                     0.75F
                  )
               );
               var19++;
            } while (var0 >= 1L);

            var19 = 0;
            short var47 = 21788;
            long var61 = 4993088509936844643L ^ var0;
            if (var19 >= 20) {
               return List.copyOf(var7);
            }

            var22 = (float)var19 / 19.0F;
            var10002 = 10688;
            var10003 = 8054690656309527478L ^ var0;
            var24 = D(var2, var19, 8);
            var36 = 0.02F;
            var43 = 2.9F;
            var56 = var22;
            break label111;
         }
      }

      while (true) {
         float var28 = var36 + var43 * var56;
         if (var0 < 1L) {
            return var7;
         }

         var7.add(
            new WingsISO885912.Inner_o(
               5,
               WingsPurxiyWingFeathers.Inner_f.Y,
               var28,
               (3.0F - 0.8F * var22) * (0.9F + 0.2F * var24),
               3.1F - 0.6F * var22,
               -100.0F - 8.0F * var22,
               A(var28, var4, (short)var5, (short)var6) + 32.0F + (var24 - 0.5F) * 8.0F,
               -0.56F,
               I(var28),
               0.0F,
               var24,
               1.25F
            )
         );
         var19++;
         if (var0 <= 0L) {
            break;
         }

         short var49 = 21788;
         long var65 = 4993088509936844643L ^ var0;
         if (var19 >= 20) {
            break;
         }

         var22 = (float)var19 / 19.0F;
         var10002 = 10688;
         var10003 = 8054690656309527478L ^ var0;
         var24 = D(var2, var19, 8);
         var36 = 0.02F;
         var43 = 2.9F;
         var56 = var22;
      }

      return List.copyOf(var7);
   }

   private static float A(float var0, int var1, short var2, short var3) {
      if (var0 < 1.0F) {
         return -102.0F - 16.0F * (1.0F - var0) * 0.6F;
      } else {
         float var10000 = var0;
         if (var1 > 0) {
            if (var0 < 2.0F) {
               return -88.0F - 9.0F * (2.0F - var0);
            }

            var10000 = -82.0F + 88.0F * (float)Math.pow((double)Math.min(1.0F, (var0 - 2.0F) / 0.98F), 0.8F);
         }

         return var10000;
      }
   }

   private static float I(float var0) {
      return Math.min(1.0F, var0 / 3.0F) * 0.9F;
   }

   private static float D(long var0, int var2, int var3) {
      short var10001 = 24970;
      long var10002 = 7375518474872359416L ^ var0;
      int var10000 = var2 * 668265261;
      short var10 = 30034;
      long var10003 = 6366952799826877750L ^ var0;
      int var4 = var10000 + var3 * 374761393;
      short var11 = 8068;
      var10003 = 4992045157314754533L ^ var0;
      var4 ^= var4 >>> 15;
      var10001 = 15795;
      var10002 = 2669896363860940239L ^ var0;
      var4 *= 739982445;
      short var13 = 21568;
      var10003 = 7408401096492170301L ^ var0;
      var4 ^= var4 >>> 12;
      var10001 = 10292;
      var10002 = 8895511784475377756L ^ var0;
      return (float)(var4 & 65535) / 65535.0F;
   }

   static void build(WingsISO885912.Inner_r var0, WingsHelper_N var1, boolean var2, Vector3f var3, WingDesign var4, int var5, float var6, float var7) {
      long var8 = 102051715568459L;
      long var10 = var8 ^ 10932397058017L;
      long var10001 = var8 ^ 14136147724592L;
      int var12 = (int)((var8 ^ 14136147724592L) >>> 48);
      int var13 = (int)((var8 ^ 14136147724592L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = (var8 ^ 135992425234593L) >>> 16;
      int var17 = (int)((var8 ^ 135992425234593L) << 48 >>> 48);
      float var18 = var1.Q;
      float var19 = C(var10, var1.X);
      float var20 = 2.2F * (1.0F - X((short)var12, var13, var19, (char)var14)) * var18;
      z.identity()
         .translate(var2 ? var3.x : -var3.x, var3.y - var20, var3.z)
         .scale(var2 ? 1.0F : -1.0F, -1.0F, -1.0F)
         .rotateZ(var1.v)
         .rotateY(var1.b)
         .rotateX(var1.p)
         .scale(var18);
      z.normal(C);

      for (int var21 = 0; var21 < 3; var21++) {
         f[var21] = (float)Math.toRadians((double)T(K[var21], p[var21], var21 == 0 ? X((short)var12, var13, var19, (char)var14) : var19));
      }

      M[0] = 0.0F;
      c[0] = 0.0F;

      for (int var25 = 0; var25 < 3; var25++) {
         M[var25 + 1] = M[var25] + o[var25] * (float)Math.cos((double)f[var25]);
         c[var25 + 1] = c[var25] + o[var25] * (float)Math.sin((double)f[var25]);
      }

      float var26 = 26.0F;

      for (WingsISO885912.Inner_o var24 : var4.w ? X : i) {
         Q(var0, var1, var24, var2, var4, var5, var6, var7, var15, var19, var26, (char)var17);
      }
   }

   private static void Q(
      WingsISO885912.Inner_r var0, WingsHelper_N var1, WingsISO885912.Inner_o var2, boolean var3, WingDesign var4, int var5, float var6, float var7, long var8, float var10, float var11, char var12
   ) {
      WingsISO885912.Inner_o var51 = null;
      long var13;
      long var15;
      int var17;
      int var18;
      int var19;
      long var20;
      byte var22;
      float var41;
      float var42;
      float var50;
      label130: {
         var13 = var8 << 16 | (long)var12 << 48 >>> 48;
         var15 = var13 ^ 34712969958216L;
         long var10001 = var13 ^ 102361349168581L;
         var17 = (int)((var13 ^ 102361349168581L) >>> 32);
         var18 = (int)((var13 ^ 102361349168581L) << 32 >>> 48);
         var19 = (int)(var10001 << 48 >>> 48);
         var20 = var13 ^ 33072929527422L;
         float var23 = Math.max(0.0F, Math.min(2.999F, var2.i));
         int var24 = (int)var23;
         var22 = 0;
         float var25 = var23 - (float)var24;
         var41 = M[var24] + (M[var24 + 1] - M[var24]) * var25;
         var42 = c[var24] + (c[var24 + 1] - c[var24]) * var25;
         float var28 = f[var24];
         var41 += -((float)Math.sin((double)var28)) * var2.p;
         var42 += (float)Math.cos((double)var28) * var2.p;
         WingsISO885912.Inner_o var10000 = var2;
         if (var22 == 0) {
            if (var2.N == 0) {
               var50 = (float)Math.pow((double)var10, 1.35F);
               break label130;
            }

            var10000 = var2;
         }

         label121: {
            int var49 = var10000.N;
            byte var57 = var22;
            if (var12 >= 0) {
               if (var22 == 0) {
                  if (var10000.N == 1) {
                     break label121;
                  }

                  var49 = var2.N;
               }

               var57 = 2;
            }

            if (var49 != var57) {
               var50 = (float)Math.pow((double)var10, 0.8F);
               break label130;
            }
         }

         var50 = var10;
      }

      float var29;
      float var30;
      label111: {
         float var59;
         label110: {
            label131: {
               var29 = var50;
               var30 = T(var2.E, var2.W, var29);
               var51 = var2;
               byte var58 = var22;
               if (var8 >= 0L) {
                  if (var22 == 0) {
                     label104: {
                        int var52 = var2.N;
                        if (var12 >= 0) {
                           if (var2.N != 0) {
                              break label104;
                           }

                           var50 = var30;
                           var59 = var1.i * 14.0F * var2.Y;
                           if (var12 <= 0) {
                              break label110;
                           }

                           var30 += var59 * var29;
                           var52 = var22;
                        }

                        if (var52 == 0) {
                           break label131;
                        }
                     }

                     var51 = var2;
                  }

                  var58 = var22;
               }

               if (var58 != 0) {
                  break label111;
               }

               if (var51.N == 1) {
                  var30 += var1.i * 3.0F * var29;
               }
            }

            var30 += var1.y * 4.5F * (float)Math.sin((double)(var7 * 37.0F + var2.M * 50.0F)) * (0.4F + var2.Y);
            var50 = var30;
            var59 = var1.G * 2.2F * (float)Math.sin((double)(var7 * 23.0F + var2.M * 31.0F)) * var2.Y;
         }

         var30 = var50 + var59;
         var51 = var2;
      }

      float var31 = var51.a;
      float var32 = var2.D;
      WingsISO885912.Inner_o var54 = var2;
      if (var22 == 0) {
         if (var2.N == a(23023, 5950138134964908603L ^ var13)) {
            i(var0, var1, var2, var3, var4, var5, var6, var7, var10, var15, var41, var42, var30, var11);
            return;
         }

         var54 = var2;
      }

      float var33 = (float)Math.toRadians((double)(var54.H * (0.4F + 0.6F * var29) + var1.K * 6.0F * var2.Y));
      float var34 = (float)Math.toRadians((double)var30);
      l[0] = var41;
      u[0] = var42;
      g[0] = var34;
      int var35 = 1;

      while (var35 <= 3) {
         float var36 = ((float)var35 - 0.5F) / 3.0F;
         float var37 = var34 - var33 * var36;
         l[var35] = l[var35 - 1] + var31 / 3.0F * (float)Math.cos((double)var37);
         u[var35] = u[var35 - 1] + var31 / 3.0F * (float)Math.sin((double)var37);
         g[var35] = var34 - var33 * (float)var35 / 3.0F;
         var35++;
         if (var22 != 0) {
            break;
         }
      }

      int[] var44 = W;
      int[] var45 = a;
      int var46 = 0;

      while (var46 <= 3) {
         float var38 = (float)var46 / 3.0F;
         var44[var46] = var4.feather(var2.N, var2.Y, var38, var2.M, var7, var5);
         var45[var46] = var4.light(var2.N, var2.Y, var38, var2.M, var7, var5, var6);
         var46++;
         if (var22 != 0) {
            break;
         }
      }

      WingsPurxiyWingFeathers.Inner_f var47 = var2.F;
      float var48 = var32 / 2.0F;
      int var39 = 0;

      while (var39 < 3) {
         int var40 = var0.E;
         byte var55 = var22;
         R(
            var0,
            var1,
            var2,
            var39,
            var17,
            (short)var18,
            (char)var19,
            var48,
            true,
            var47.u(0.0F),
            var47.v((float)var39 / 3.0F),
            var44[var39],
            var45[var39],
            var11
         );
         if (var12 > 0) {
            R(
               var0,
               var1,
               var2,
               var39,
               var17,
               (short)var18,
               (char)var19,
               var48,
               false,
               var47.u(1.0F),
               var47.v((float)var39 / 3.0F),
               var44[var39],
               var45[var39],
               var11
            );
            R(
               var0,
               var1,
               var2,
               var39 + 1,
               var17,
               (short)var18,
               (char)var19,
               var48,
               false,
               var47.u(1.0F),
               var47.v((float)(var39 + 1) / 3.0F),
               var44[var39 + 1],
               var45[var39 + 1],
               var11
            );
            if (var22 == 0) {
               label66: {
                  WingsISO885912.Inner_r var56 = var0;
                  if (var8 >= 0L) {
                     R(
                        var0,
                        var1,
                        var2,
                        var39 + 1,
                        var17,
                        (short)var18,
                        (char)var19,
                        var48,
                        true,
                        var47.u(0.0F),
                        var47.v((float)(var39 + 1) / 3.0F),
                        var44[var39 + 1],
                        var45[var39 + 1],
                        var11
                     );
                     if (var3) {
                        break label66;
                     }

                     var56 = var0;
                  }

                  var56.d(var20, var40);
               }

               var39++;
            }

            var55 = var22;
         }

         if (var55 != 0) {
            break;
         }
      }
   }

   private static void R(
      WingsISO885912.Inner_r var0,
      WingsHelper_N var1,
      WingsISO885912.Inner_o var2,
      int var3,
      int var4,
      short var5,
      char var6,
      float var7,
      boolean var8,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13
   ) {
      long var14 = (long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var16 = var14 ^ 131561157866190L;
      float var18 = g[var3];
      float var19 = var8 ? var7 : -var7;
      float var20 = l[var3] - (float)Math.sin((double)var18) * var19;
      float var21 = u[var3] + (float)Math.cos((double)var18) * var19;
      float var22 = (float)var3 / 3.0F;
      float var23 = (var20 * var20 + var21 * var21) / (var13 * var13);
      float var24 = var2.L - 0.04F * var2.a * (float)Math.sin(Math.PI * (double)var22) + var1.V * var23;
      float var25 = 2.0F * var1.V / (var13 * var13);
      G.set(-var25 * var20, -var25 * var21, 1.0F).normalize();
      n.set(var20, var21, var24);
      z.transformPosition(n);
      C.transform(G).normalize();
      var0.n(n, G, var16, var9, var10, var11, var12);
   }

   private static void i(
      WingsISO885912.Inner_r var0,
      WingsHelper_N var1,
      WingsISO885912.Inner_o var2,
      boolean var3,
      WingDesign var4,
      int var5,
      float var6,
      float var7,
      float var8,
      long var9,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      long var15 = var9 ^ 120724814050312L;
      long var17 = var9 ^ 25617554942253L;
      long var19 = var9 ^ 1676547786038L;
      float var22 = (float)Math.toRadians((double)(var13 - 45.0F));
      float var23 = var2.a * (0.55F + 0.45F * (float)Math.sqrt((double)C(var15, var8)));
      float var24 = (float)Math.cos((double)var22) * var23;
      float var25 = (float)Math.sin((double)var22) * var23;
      boolean var21 = false;
      float var26 = -((float)Math.sin((double)var22)) * var23;
      float var27 = (float)Math.cos((double)var22) * var23;
      int var28 = var0.E;
      byte var29 = 4;
      int var30 = 0;

      while (var30 < var29) {
         int var31 = 0;

         boolean var10000;
         label52: {
            while (true) {
               if (var31 < var29) {
                  int var32 = var0.E;
                  var10000 = var21;
                  y(
                     var0,
                     var1,
                     var2,
                     var4,
                     var5,
                     var6,
                     var7,
                     var11,
                     var12,
                     var24,
                     var25,
                     var26,
                     var27,
                     (float)var31 / (float)var29,
                     (float)var30 / (float)var29,
                     var14,
                     var17
                  );
                  if (var9 < 0L) {
                     break label52;
                  }

                  y(
                     var0,
                     var1,
                     var2,
                     var4,
                     var5,
                     var6,
                     var7,
                     var11,
                     var12,
                     var24,
                     var25,
                     var26,
                     var27,
                     (float)(var31 + 1) / (float)var29,
                     (float)var30 / (float)var29,
                     var14,
                     var17
                  );
                  y(
                     var0,
                     var1,
                     var2,
                     var4,
                     var5,
                     var6,
                     var7,
                     var11,
                     var12,
                     var24,
                     var25,
                     var26,
                     var27,
                     (float)(var31 + 1) / (float)var29,
                     (float)(var30 + 1) / (float)var29,
                     var14,
                     var17
                  );
                  if (var21) {
                     break;
                  }

                  var10000 = var21;
                  if (var9 > 1L) {
                     if (!var21) {
                        label42: {
                           WingsISO885912.Inner_r var34 = var0;
                           if (var9 >= 0L) {
                              y(
                                 var0,
                                 var1,
                                 var2,
                                 var4,
                                 var5,
                                 var6,
                                 var7,
                                 var11,
                                 var12,
                                 var24,
                                 var25,
                                 var26,
                                 var27,
                                 (float)var31 / (float)var29,
                                 (float)(var30 + 1) / (float)var29,
                                 var14,
                                 var17
                              );
                              if (var3) {
                                 break label42;
                              }

                              var34 = var0;
                           }

                           var34.d(var19, var32);
                        }

                        var31++;
                     }

                     var10000 = var21;
                  }

                  if (!var10000) {
                     continue;
                  }
               }

               if (var9 > 1L) {
                  var30++;
               }
               break;
            }

            var10000 = var21;
         }

         if (var10000) {
            break;
         }
      }
   }

   private static void y(
      WingsISO885912.Inner_r var0,
      WingsHelper_N var1,
      WingsISO885912.Inner_o var2,
      WingDesign var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      long var16
   ) {
      long var18 = var16 ^ 37800287327598L;
      float var20 = var7 + var9 * var13 + var11 * var14;
      float var21 = var8 + var10 * var13 + var12 * var14;
      float var22 = (float)Math.hypot((double)var13, (double)var14) / 1.4142F;
      float var23 = (var20 * var20 + var21 * var21) / (var15 * var15);
      float var24 = var2.L
         + var1.V * var23 * 1.3F
         - 0.6F * (float)Math.sin(Math.PI * (double)Math.min(1.0F, var13)) * (float)Math.sin(Math.PI * (double)Math.min(1.0F, var14));
      float var25 = 2.0F * var1.V * 1.3F / (var15 * var15);
      G.set(-var25 * var20, -var25 * var21, 1.0F).normalize();
      n.set(var20, var21, var24);
      z.transformPosition(n);
      C.transform(G).normalize();
      WingsPurxiyWingFeathers.Inner_f var26 = var2.F;
      int var27 = var3.feather(var2.N, var2.Y * var22, var22, var2.M, var6, var4);
      int var28 = var3.light(var2.N, var2.Y * var22, var22, var2.M, var6, var4, var5);
      var0.n(n, G, var18, var26.u(var13), var26.v(var14), var27, var28);
   }

   private static float C(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   private static float X(short var0, int var1, float var2, char var3) {
      long var4 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 5678780706513L;
      var2 = C(var6, var2);
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   private static float T(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static {
      long var6 = 128449611419356L;
      long var8 = var6 ^ 22858374470797L;
      long[] var4 = new long[25];
      int var1 = 0;
      String var2 = "\u0019¶àÏ·\u0094ãú&M¦¹»Ôyú\u0005Î\u0007^r1<WíÕ÷[3¿H2H)X*\u009fÄ1T\u007fW£(=\u001a§âÒ\u0086t\u0087\u0083íwò¶õ4\u00ad\u0099y¨\u007fÊbÞ\u008f\n3VTÛ\u0096x-Ñ¶\u009f3Ö\u0093¡.±K=¨*åeß\u0095Ì]:Ìu\u009b\u0085Sî7 \u009b$o\u0082\"ûb³H[°´«¼)w\u009aÐ¼iú3¢\u0018l6µ\u0089:\u0010ï\u000b\u00906óY¼\u0088©hüÜ¥CÌÚµ\tÝÒW*Uç\u0086ÿìg´\u0007õö¤\u0005\u0083¾\\^{\rfÏÛòH\u001eV£AJ";
      int var3 = "\u0019¶àÏ·\u0094ãú&M¦¹»Ôyú\u0005Î\u0007^r1<WíÕ÷[3¿H2H)X*\u009fÄ1T\u007fW£(=\u001a§âÒ\u0086t\u0087\u0083íwò¶õ4\u00ad\u0099y¨\u007fÊbÞ\u008f\n3VTÛ\u0096x-Ñ¶\u009f3Ö\u0093¡.±K=¨*åeß\u0095Ì]:Ìu\u009b\u0085Sî7 \u009b$o\u0082\"ûb³H[°´«¼)w\u009aÐ¼iú3¢\u0018l6µ\u0089:\u0010ï\u000b\u00906óY¼\u0088©hüÜ¥CÌÚµ\tÝÒW*Uç\u0086ÿìg´\u0007õö¤\u0005\u0083¾\\^{\rfÏÛòH\u001eV£AJ"
         .length();
      int var0 = 0;

      label20:
      while (true) {
         int var10001 = var0;
         var0 += 8;
         byte[] var5 = var2.substring(var10001, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var4;
         var10001 = var1++;
         long var10002 = ((long)var5[0] & 255L) << 56
            | ((long)var5[1] & 255L) << 48
            | ((long)var5[2] & 255L) << 40
            | ((long)var5[3] & 255L) << 32
            | ((long)var5[4] & 255L) << 24
            | ((long)var5[5] & 255L) << 16
            | ((long)var5[6] & 255L) << 8
            | (long)var5[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var27 = var10002 ^ var6;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var27;
                  if (var0 >= var3) {
                     b = var4;
                     d = new Integer[25];
                     short var11 = 24428;
                     H = 4;
                     short var12 = 16645;
                     s = 3;
                     short var13 = 16645;
                     R = 3;
                     short var14 = 4368;
                     r = 5;
                     short var15 = 7816;
                     P = 2;
                     short var16 = 24744;
                     t = 6;
                     o = new float[]{6.8F, 6.4F, 5.2F};
                     K = new float[]{58.0F, -86.0F, -106.0F};
                     p = new float[]{50.0F, 24.0F, -6.0F};
                     i = C(var8);
                     X = List.of(
                        new WingsISO885912.Inner_o(6, WingsPurxiyWingFeathers.Inner_f.Z, 0.25F, 19.0F, 19.0F, 60.0F, 22.0F, 0.0F, 1.0F, 0.0F, 0.2F, 0.0F),
                        new WingsISO885912.Inner_o(6, WingsPurxiyWingFeathers.Inner_f.w, 0.3F, 13.5F, 13.5F, 18.0F, -28.0F, 0.15F, 0.6F, 0.0F, 0.7F, 0.0F)
                     );
                     M = new float[4];
                     c = new float[4];
                     f = new float[3];
                     z = new Matrix4f();
                     C = new Matrix3f();
                     n = new Vector3f();
                     G = new Vector3f();
                     l = new float[4];
                     u = new float[4];
                     g = new float[4];
                     W = new int[4];
                     a = new int[4];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var27;
                  if (var0 < var3) {
                     continue label20;
                  }

                  var2 = "\u000f\u008f»l¢|i\u008dÆ{\u008e\u009aô\bá!";
                  var3 = "\u000f\u008f»l¢|i\u008dÆ{\u008e\u009aô\bá!".length();
                  var0 = 0;
            }

            int var18 = var0;
            var0 += 8;
            var5 = var2.substring(var18, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var4;
            var10001 = var1++;
            var10002 = ((long)var5[0] & 255L) << 56
               | ((long)var5[1] & 255L) << 48
               | ((long)var5[2] & 255L) << 40
               | ((long)var5[3] & 255L) << 32
               | ((long)var5[4] & 255L) << 24
               | ((long)var5[5] & 255L) << 16
               | ((long)var5[6] & 255L) << 8
               | (long)var5[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30766;
      if (d[var3] == null) {
         d[var3] = (int)(b[var3] ^ var1);
      }

      return d[var3];
   }

   static record Inner_o(int N, WingsPurxiyWingFeathers.Inner_f F, float i, float a, float D, float E, float W, float L, float Y, float H, float M, float p) {
      public int row() {
         return this.N;
      }

      public WingsPurxiyWingFeathers.Inner_f cell() {
         return this.F;
      }

      public float anchor() {
         return this.i;
      }

      public float length() {
         return this.a;
      }

      public float width() {
         return this.D;
      }

      public float folded() {
         return this.E;
      }

      public float spread() {
         return this.W;
      }

      public float depth() {
         return this.L;
      }

      public float out() {
         return this.Y;
      }

      public float bend() {
         return this.H;
      }

      public float seed() {
         return this.M;
      }

      public float lead() {
         return this.p;
      }
   }

   public static final class Inner_r {
      private static final int w;
      final float[] c = new float[9360];
      final float[] I = new float[9360];
      final float[] G = new float[6240];
      final int[] g = new int[3120];
      final int[] T = new int[3120];
      int E;
      boolean D;
      private float f;
      private float H = -0.9F;
      private float u;
      private static final long[] a;
      private static final Integer[] b;

      void clear() {
         this.E = 0;
         this.D = false;
      }

      private void n(Vector3f var1, Vector3f var2, long var3, float var5, float var6, int var7, int var8) {
         if (this.E < 0 || this.E >= this.T.length) {
            return;
         }
         int var10 = this.E++;
         boolean var9 = false;
         this.c[var10 * 3] = var1.x;
         this.c[var10 * 3 + 1] = var1.y;
         this.c[var10 * 3 + 2] = var1.z;
         WingsISO885912.Inner_r var10000 = this;
         boolean var10001 = var9;
         if (var3 > 0L) {
            if (!var9) {
               this.I[var10 * 3] = var2.x;
               this.I[var10 * 3 + 1] = var2.y;
               this.I[var10 * 3 + 2] = var2.z;
               this.G[var10 * 2] = var5;
               this.G[var10 * 2 + 1] = var6;
               this.g[var10] = var7;
               this.T[var10] = var8;
               if (var8 >>> a(10915, 3350948181075968446L ^ var3) <= 3) {
                  return;
               }

               var10000 = this;
            }

            var10001 = true;
         }

         var10000.D = var10001;
      }

      private void d(long var1, int var3) {
         long var4 = var1 ^ 96549559273737L;
         this.Q(var3 + 1, var3 + 3, var4);
      }
      private void Q(int var1, int var2, long var3) {
         int var6 = 0;
         byte var5 = 0;

         int var10000;
         label74: {
            label73:
            while (true) {
               if (var6 < 3) {
                  float var7 = this.c[var1 * 3 + var6];
                  this.c[var1 * 3 + var6] = this.c[var2 * 3 + var6];
                  int var10001 = var2 * 3 + var6;
                  if (var3 >= 1L) {
                     this.c[var10001] = var7;
                     float var8 = this.I[var1 * 3 + var6];
                     this.I[var1 * 3 + var6] = this.I[var2 * 3 + var6];
                     if (var5 == 0) {
                        this.I[var2 * 3 + var6] = var8;
                        var6++;
                        if (var5 == 0) {
                           continue;
                        }

                        if (var3 <= 1L) {
                           break;
                        }

                        var6 = 0;
                     } else {
                        this.I[var2 * 2 + var6] = var7;
                        var10000 = var5;
                        if (var3 <= 0L) {
                           break label74;
                        }

                        if (var5 != 0) {
                           break;
                        }

                        var6++;
                        if (var5 != 0) {
                           if (var3 >= 1L) {
                              var6 = this.g[var1];
                              this.g[var1] = this.g[var2];
                              this.g[var2] = var6;
                           }
                           break;
                        }
                     }
                  } else {
                     this.c[var10001] = var7;
                     var10000 = var5;
                     if (var3 <= 0L) {
                        break label74;
                     }

                     if (var5 != 0) {
                        break;
                     }

                     var6++;
                     if (var5 != 0) {
                        if (var3 >= 1L) {
                           var6 = this.g[var1];
                           this.g[var1] = this.g[var2];
                           this.g[var2] = var6;
                        }
                        break;
                     }
                  }
               } else {
                  if (var3 <= 1L) {
                     break;
                  }

                  var6 = 0;
               }

               while (var6 < 2) {
                  float var14 = this.G[var1 * 2 + var6];
                  this.G[var1 * 2 + var6] = this.G[var2 * 2 + var6];
                  this.G[var2 * 2 + var6] = var14;
                  var10000 = var5;
                  if (var3 <= 0L) {
                     break label74;
                  }

                  if (var5 != 0) {
                     break label73;
                  }

                  var6++;
                  if (var5 != 0) {
                     if (var3 >= 1L) {
                        var6 = this.g[var1];
                        this.g[var1] = this.g[var2];
                        this.g[var2] = var6;
                     }
                     break label73;
                  }
               }

               if (var3 >= 1L) {
                  var6 = this.g[var1];
                  this.g[var1] = this.g[var2];
                  this.g[var2] = var6;
               }
               break;
            }

            var10000 = this.T[var1];
         }

         int var15 = var10000;
         this.T[var1] = this.T[var2];
         this.T[var2] = var15;
      }

      public void emit(class_4665 var1, class_4588 var2, int var3, int var4) {
         int limit = Math.min(this.E, this.g.length);
         for (int var5 = 0; var5 + 3 < limit; var5 += 4) {
            for (int var6 = 0; var6 < 4; var6++) {
               this.d(var1, var2, var5 + var6, 1.0F, var3, var4);
            }

            for (int var7 = 0; var7 < 4; var7++) {
               this.d(var1, var2, var5 + (4 - var7) % 4, -1.0F, var3, var4);
            }
         }
      }

      private void d(class_4665 var1, class_4588 var2, int var3, float var4, int var5, int var6) {
         float var7 = this.I[var3 * 3] * var4 * 0.55F + this.f;
         float var8 = this.I[var3 * 3 + 1] * var4 * 0.55F + this.H;
         float var9 = this.I[var3 * 3 + 2] * var4 * 0.55F + this.u;
         float var10 = (float)Math.sqrt((double)(var7 * var7 + var8 * var8 + var9 * var9));
         var2.method_56824(var1, this.c[var3 * 3] / 16.0F, this.c[var3 * 3 + 1] / 16.0F, this.c[var3 * 3 + 2] / 16.0F)
            .method_39415(this.g[var3])
            .method_22913(this.G[var3 * 2], this.G[var3 * 2 + 1])
            .method_22922(var6)
            .method_60803(var5)
            .method_60831(var1, var7 / var10, var8 / var10, var9 / var10);
      }

      void lightFrom(float var1, float var2, float var3) {
         this.f = var1;
         this.H = var2;
         this.u = var3;
      }

      public void emitLight(class_4665 var1, class_4588 var2, int var3) {
         int limit = Math.min(this.E, this.T.length);
         for (int var4 = 0; var4 + 3 < limit; var4 += 4) {
            int var5 = (this.T[var4] | this.T[var4 + 1] | this.T[var4 + 2] | this.T[var4 + 3]) >>> 24;
            if (var5 > 2) {
               for (int var6 = 0; var6 < 8; var6++) {
                  int var7 = var4 + (var6 < 4 ? var6 : (8 - var6) % 4);
                  var2.method_56824(var1, this.c[var7 * 3] / 16.0F, this.c[var7 * 3 + 1] / 16.0F, this.c[var7 * 3 + 2] / 16.0F)
                     .method_39415(this.T[var7])
                     .method_22913(this.G[var7 * 2], this.G[var7 * 2 + 1])
                     .method_22922(0)
                     .method_60803(var3)
                     .method_60831(var1, this.I[var7 * 3], this.I[var7 * 3 + 1], this.I[var7 * 3 + 2]);
               }
            }
         }
      }

      static {
         long var0 = 2139912674715L;
         long[] var6 = new long[2];
         int var3 = 0;
         String var4 = "Ë]\u001fô¶Æ`Üp\u000f«ÅUÿñÜ";
         int var5 = "Ë]\u001fô¶Æ`Üp\u000f«ÅUÿñÜ".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
            long var10004 = (
                  ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L
               )
               ^ var0;
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         b = new Integer[2];
         short var10000 = 14218;
         long var9 = var0 ^ 5410354747842493932L;
         w = 3120;
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 22524;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
