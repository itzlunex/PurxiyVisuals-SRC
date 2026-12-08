package dev.purxiy.features.hitsplash;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.util.Locale;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import javax.annotation.Nullable;

public final class HitsplashHelper_C {
   private static final float V = 1.55F;
   private static final float i = 1.1F;
   static final float U = 46.0F;
   private static final float Q = 0.47F;
   private static final float f = 27.0F;
   private static final float J = 6.0F;
   private static final float[] X;
   private static final float[] M;
   private static final double H = 0.9;
   private static final double d = 0.7;
   private static final double c = 0.2;
   private static final float C = 0.42F;
   private static final float B = 0.5F;
   private static final float t = 0.55F;
   private static final float e = 1.9F;
   private static final float m = -28.0F;
   private static final float K = 62.0F;
   private static final dev.purxiy.core.asset.AssetListener_U j;
   private static final dev.purxiy.core.asset.AssetListener_U v;
   private static boolean h;
   private static boolean I;
   @Nullable
   private static class_5498 G;
   private static float ny;
   private static float n;
   private static float o;
   private static float Z;
   private static float x;
   private static long nW;
   private static float O;
   private static float g;
   private static boolean Y;
   private static boolean r;
   private static boolean w;
   private static class_243 y;
   private static float L;
   private static float R;
   private static float q;
   private static float T;
   private static float N;
   private static float k;
   private static float nY;
   private static float p;
   private static float nU;
   private static boolean z;
   private static float A;
   private static float u;
   private static float W;
   private static float D;
   private static float P;
   private static float n5;
   private static float F;
   private static float b;
   private static float nA;
   private static float S;
   private static final double[] E;
   private static float s;
   private static float a;
   private static boolean l;
   private static final String ab;
   private static final long bb;

   private HitsplashHelper_C() {
   }

   public static boolean active() {
      return I;
   }

   public static float progress() {
      return ny;
   }

   public static boolean settled() {
      return I && h && ny >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(E[0], E[1], E[2]);
   }

   static void open() {
      long var0 = 40574063358428L;
      long var2 = var0 ^ 133949540056905L;
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var5 != null && var4.field_1687 != null) {
         if (!I) {
            G = var4.field_1690.method_31044();
            class_4184 var6 = var4.field_1773.method_19418();
            float var7 = var4.method_61966().method_60637(false);
            y = var6.method_71156().method_1020(var5.method_30950(var7));
            L = var6.method_19330();
            R = var6.method_19329();
            Y = !G.method_31034() && y.method_37267() > 1.0;
            w = false;
            var4.field_1690.method_31043(class_5498.field_26665);
            I = true;
            ny = 0.0F;
            q = var5.method_36454();
            var5.method_5636(q);
            var5.field_6220 = q;
            var5.method_5847(q);
            var5.field_6259 = q;
            y(var4.field_1687, var2, var5);
            D = 0.0F;
            u = 0.0F;
            P = 0.0F;
            W = 0.0F;
            F = 1.0F;
            n5 = 1.0F;
            b = -1.0F;
            S = 1.0F;
            z = false;
            nW = 0L;
         }

         h = true;
         d(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (I) {
         if (h) {
            u = class_3532.method_15393(u);
            D = class_3532.method_15393(D);
            b = -1.0F;
         }

         h = false;
         d(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (I && !h && !(g >= 0.0F)) {
         float var0 = x - Z;
         float var1 = 0.3F * Math.max(0.35F, ny);
         if (var0 > var1) {
            n = ny;
            o = 0.0F;
            Z = 0.0F;
            x = var1;
         }
      }
   }

   static void reset() {
      if (I) {
         class_310 var0 = class_310.method_1551();
         if (G != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(G);
         }

         G = null;
         I = false;
         h = false;
         ny = 0.0F;
         g = -1.0F;
      }
   }

   private static void d(float var0, float var1) {
      n = ny;
      o = var0;
      Z = 0.0F;
      float var2 = Math.abs(var0 - ny);
      x = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void m(long var0) {
      int var17 = 0;
      float var22 = 0.0F;
      long var2;
      byte var4;
      float var7;
      float var12;
      label147: {
         label151: {
            label145: {
               float var10001;
               label144: {
                  label152: {
                     var2 = var0 ^ 53968758252749L;
                     long var5 = System.nanoTime();
                     var4 = 0;
                     var7 = nW == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - nW) / 1.0E9F);
                     int var10000 = var4;
                     nW = var5;
                     if (var0 > 0L) {
                        O = var7;
                        if (var4 == 0) {
                           var12 = g;
                           if (var0 >= 0L) {
                              if (g >= 0.0F) {
                                 var12 = g;
                                 if (var0 < 1L) {
                                    break label147;
                                 }

                                 ny = g;
                                 if (var4 == 0) {
                                    break label151;
                                 }
                              }

                              var12 = x;
                              var10001 = Z;
                              if (var0 <= 0L) {
                                 break label144;
                              }

                              var12 = Math.min(x, Z + var7);
                           }

                           if (var4 != 0) {
                              break label152;
                           }

                           Z = var12;
                        }

                        var12 = x;
                        if (var0 < 1L) {
                           break label145;
                        }

                        float var23;
                        var10000 = (var23 = x - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     }

                     if (var10000 <= 0) {
                        var12 = 1.0F;
                        break label145;
                     }

                     var12 = Z;
                  }

                  var10001 = x;
               }

               var12 /= var10001;
            }

            float var8 = var12;
            ny = n + (o - n) * (o > n ? j : v).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var12;
      var12 = u;
      label118:
      if (var0 > 1L) {
         u = u + (D - u) * var10;
         var12 = W;
         float var19 = (P - W) * var10;
         if (var4 == 0) {
            W += var19;
            var12 = n5;
            if (var0 >= 1L) {
               n5 = n5 + (F - n5) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (!z) {
                  var12 = 1.0F;
                  break label118;
               }

               var12 = 1.0F;
            }

            var19 = (float)Math.exp((double)(-var7) * 6.0);
         }

         var12 -= var19;
      }

      byte var21;
      label109: {
         label108: {
            label156: {
               label157: {
                  float var9 = var12;
                  k = k + (p - k) * var9;
                  var12 = nY;
                  float var20 = nU - nY;
                  if (var0 > 1L) {
                     nY += var20 * var9;
                     var17 = 1;
                     if (var4 != 0) {
                        break label108;
                     }

                     z = true;
                     if (var0 < 0L) {
                        break label157;
                     }

                     var12 = b;
                     var20 = 0.0F;
                  }

                  if (!(var12 >= var20)) {
                     break label156;
                  }

                  b += var7;
               }

               float var24;
               var17 = (var24 = b - nA) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               var21 = var4;
               if (var0 <= 1L) {
                  break label109;
               }

               if (var4 != 0) {
                  break label108;
               }

               if (var17 >= 0) {
                  b = -1.0F;
               }
            }

            var17 = ((h) ? 1 : 0);
         }

         var21 = var4;
      }

      byte var10002;
      label88: {
         label160: {
            if (var21 == 0) {
               if (var17 != 0) {
                  return;
               }

               var12 = ny;
               var22 = 5.0E-4F;
               var10002 = var4;
               if (var0 < 0L) {
                  break label88;
               }

               if (var4 != 0) {
                  break label160;
               }

               float var25;
               var17 = (var25 = ny - 5.0E-4F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            }

            if (var17 > 0) {
               return;
            }

            var12 = Z;
            var22 = x;
         }

         var10002 = var4;
      }

      if (var10002 == 0) {
         if (!(var12 >= var22)) {
            return;
         }

         var12 = g;
         var22 = 0.0F;
      }

      if (var12 < var22) {
         j(var2);
      }
   }

   private static void j(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = G;
      label21:
      if (!var2) {
         if (G != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(G);
            }
         }

         var10000 = G;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      G = null;
      I = false;
   }

   static void frame(float var0, float var1) {
      p = var0;
      nU = var1;
   }

   static void drag(float var0, float var1) {
      D -= var0 * 0.32F;
      P = class_3532.method_15363(P + var1 * 0.24F, -28.0F - N, 62.0F - N);
      b = -1.0F;
   }

   static void zoom(double var0) {
      F = class_3532.method_15363(F * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      D = (float)Math.round(D / 360.0F) * 360.0F;
      P = 0.0F;
      F = 1.0F;
      b = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(D)) > 0.5F || Math.abs(P) > 0.5F || Math.abs(F - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      P = class_3532.method_15363(var0, -28.0F - N, 62.0F - N);
      F = class_3532.method_15363(var1, 0.55F, 1.9F);
      b = -1.0F;
   }

   static void turntable(float var0) {
      D = u = class_3532.method_15393(u);
      b = 0.0F;
      nA = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return b >= 0.0F;
   }

   static void hold(float var0) {
      g = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (g < 0.0F) {
         n = ny;
         Z = 0.0F;
         x = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 69827760067994L;
      long var3 = var1 ^ 67329110759303L;
      if (!I) {
         return var0;
      } else {
         A = var0;
         return class_3532.method_16439(w(ny, var3), var0, R());
      }
   }

   private static float R() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, S);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (I && var0 == var1.field_1724 && l) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = E[0] - var2.field_1352;
         double var5 = E[1] - var2.field_1351;
         double var7 = E[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 33808197815072L;
      long var8 = var6 ^ 4037178249367L;
      long var10 = var6 ^ 114365011053255L;
      long var10001 = var6 ^ 51756349362264L;
      int var12 = (int)((var6 ^ 51756349362264L) >>> 32);
      int var13 = (int)((var6 ^ 51756349362264L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var6 ^ 5369897577622L;
      class_310 var17 = class_310.method_1551();
      if (!I) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         m(var8);
         if (!I) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = ny;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(L(var15, (var19 - 0.72F) / 0.28F));
            float var24 = b >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(b / nA) : 0.0F;
            float var25 = q + T + (u + var24) * var23;
            float var26 = N + W * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * n5;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * I(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(k * var27) * var33))
               .method_1020(var30.method_1021((double)(nY * var27) * var31));
            float var36 = n(var10, var1, var18, var22, var35);
            S = var36 < S ? var36 : S + (var36 - S) * (1.0F - (float)Math.exp((double)(-O) * 4.0));
            float var37 = Math.max(0.42F, S);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(k * var27) * var33))
               .method_1020(var30.method_1021((double)(nY * var27) * var31));
            if (var37 > S + 0.001F || S < 0.999F) {
               float var39 = n(var10, var1, var18, var22, var38);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (u + var24) * var23;
            if (Y) {
               class_243 var57 = var20.method_1019(y).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = n(var10, var1, var18, var22, var64);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return B(var64, L + (class_3532.method_15393(q + T + 180.0F - L) + var56) * var19, class_3532.method_16439(var19, R, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!w && h) {
                  w = true;
                  r = h(var1, var18, var40, var12, var46, (short)var13, var48, var38, (short)var14);
               }

               if (r) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = E(var40, var46, var48, var38, var49);
               float var51 = n(var10, var1, var18, var22, var50);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(L(var15, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(q + T + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return B(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean B(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      E[0] = var0.field_1352;
      E[1] = var0.field_1351;
      E[2] = var0.field_1350;
      s = var1;
      a = var2;
      l = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean h(class_1937 var0, class_1297 var1, class_243 var2, int var3, class_243 var4, short var5, class_243 var6, class_243 var7, short var8) {
      class_243 var12 = var2;
      int var13 = 1;
      boolean var11 = false;

      while (var13 <= (int)bb) {
         class_243 var14 = E(var2, var4, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var13 / 12.0F), 2.2));
         boolean var10000 = var11;
         if (var3 > 0) {
            if (!var11) {
               if (var0.method_17742(new class_3959(var12, var14, class_3960.field_23142, class_242.field_1348, var1)).method_17783() != class_240.field_1333) {
                  return true;
               }

               var12 = var14;
               var13++;
            }

            var10000 = var11;
         }

         if (var10000) {
            break;
         }
      }

      return false;
   }

   private static float w(float var0, long var1) {
      long var3 = var1 ^ 27365889942955L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(L(var3, var0 * 1.15F));
   }

   private static void y(class_1937 var0, long var1, class_746 var3) {
      float[] var31 = null;
      float[] var37 = null;
      long var4 = var1 ^ 47868822310770L;
      class_310 var7 = class_310.method_1551();
      float var8 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var9 = var3.method_73189().method_1031(0.0, (double)var8 * 0.53, 0.0);
      float var10 = (float)((double)(var8 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var11 = Math.tan(Math.toRadians(23.0));
      double var13 = var11 * I(var7);
      float[][] var15 = new float[M.length][X.length];
      int var16 = 0;
      byte var6 = 0;

      byte var10000;
      while (true) {
         if (var16 < M.length) {
            var10000 = 0;
            if (var6 != 0) {
               break;
            }

            int var17 = 0;

            label184: {
               while (true) {
                  if (var17 < X.length) {
                     class_243 var18 = L(var9, var3.method_36454() + X[var17], M[var16], var10 * 1.1F, var13, var11);
                     var10000 = var6;
                     if (var1 < 0L) {
                        break label184;
                     }

                     if (var6 != 0) {
                        break;
                     }

                     var15[var16][var17] = n(var4, var0, var3, var9, var18);
                     var17++;
                     if (var6 == 0) {
                        continue;
                     }
                  }

                  if (var1 >= 1L) {
                     var16++;
                  }
                  break;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var30 = new float[var10000];
      var30[0] = 0.92F;
      var30[1] = 0.5F;
      float[] var22 = var30;
      int var24 = var22.length;
      int var26 = 0;

      label213: {
         int var39;
         label165: {
            label164:
            while (var26 < var24) {
               var31 = var22;
               var39 = var26;

               label162:
               while (true) {
                  float var32 = var31[var39];

                  label159:
                  while (true) {
                     float var19 = var32;
                     var10000 = (byte)0;
                     if (var6 != 0) {
                        break label213;
                     }

                     int var20 = 0;

                     while (true) {
                        if (var20 < M.length) {
                           var10000 = var6;
                           if (var1 <= 1L) {
                              break label159;
                           }

                           if (var6 != 0) {
                              break;
                           }

                           int var21 = 0;

                           while (var21 < X.length) {
                              label148: {
                                 label201: {
                                    var31 = X;
                                    var39 = var6;
                                    if (var1 >= 0L) {
                                       if (var6 == 0) {
                                          var39 = var21;
                                          if (var6 != 0) {
                                             continue label162;
                                          }

                                          var32 = Math.abs(X[var21]);
                                          if (var1 <= 0L) {
                                             continue label159;
                                          }

                                          float var41;
                                          var10000 = (byte)((var41 = var32 - 90.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1));
                                          if (var1 <= 1L) {
                                             break label148;
                                          }

                                          if (var10000 > 0) {
                                             break label201;
                                          }

                                          var31 = var15[var20];
                                       }

                                       var39 = var21;
                                    }

                                    if (var6 != 0) {
                                       break label165;
                                    }

                                    float var42;
                                    var10000 = (byte)((var42 = var31[var39] - var19) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1));
                                    if (var1 < 1L) {
                                       break label148;
                                    }

                                    if (var10000 >= 0) {
                                       T = X[var21];
                                       var31 = M;
                                       var39 = var20;
                                       break label165;
                                    }
                                 }

                                 var21++;
                                 var10000 = var6;
                              }

                              if (var10000 != 0) {
                                 break;
                              }
                           }

                           var20++;
                           if (var1 < 1L) {
                              return;
                           }

                           if (var6 == 0) {
                              continue;
                           }
                        }

                        if (var1 > 0L) {
                           var26++;
                        }
                        break;
                     }

                     var10000 = var6;
                     break;
                  }

                  if (var10000 == 0) {
                     break;
                  }
                  break label164;
               }
            }

            var10000 = (byte)0;
            break label213;
         }

         N = var31[var39];
         return;
      }

      var16 = var10000;
      var24 = 0;
      var26 = 0;

      int var40;
      label101:
      while (true) {
         if (var26 < M.length) {
            int var36 = var6;
            if (var1 >= 0L) {
               if (var6 != 0) {
                  return;
               }

               var36 = 0;
            }

            int var28 = var36;

            while (var28 < X.length) {
               var37 = var15[var26];
               var40 = var28;
               if (var6 != 0) {
                  break label101;
               }

               label93: {
                  float var43;
                  var36 = (var43 = var37[var28] - (var15[var16][var24] + 0.05F)) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                  if (var6 == 0) {
                     if (var36 <= 0) {
                        break label93;
                     }

                     var16 = var26;
                     var36 = var28;
                  }

                  var24 = var36;
               }

               var28++;
               if (var6 != 0) {
                  break;
               }
            }

            if (var1 < 0L) {
               return;
            }

            var26++;
            if (var6 == 0) {
               continue;
            }
         }

         T = X[var24];
         if (var1 <= 0L) {
            return;
         }

         var37 = M;
         var40 = var16;
         break;
      }

      N = var37[var40];
   }

   private static class_243 L(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(k * var3) * var4))
         .method_1020(var10.method_1021((double)(nY * var3) * var6));
   }
   private static float n(long var0, class_1937 var2, class_1297 var3, class_243 var4, class_243 var5) {
      class_243 var7 = var5.method_1020(var4);
      byte var6 = 0;
      double var8 = var7.method_1033();
      double var10000 = var8;
      if (var6 == 0) {
         if (var8 < 1.0E-4) {
            return 1.0F;
         }

         var10000 = var8;
      }

      double var10 = var10000;
      int var12 = 0;

      label123:
      while (true) {
         label110:
         if (var12 < 5) {
            int var22 = var12;
            byte var10001 = var6;
            if (var0 >= 0L) {
               if (var6 == 0) {
                  if (var12 == 1) {
                     var10000 = 0.1;
                     break label110;
                  }

                  var22 = var12;
               }

               var10001 = 2;
            }

            var10000 = var22 == var10001 ? -0.1 : 0.0;
         } else {
            var10000 = var10;
            if (var0 > 0L) {
               return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var0 > 1L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var0 > 0L) {
                  if (var6 == 0) {
                     if (var12 == 1) {
                        var10000 = 0.1;
                        break label118;
                     }

                     var24 = var12;
                     var27 = var6;
                  } else {
                     var27 = var6;
                  }
               }

               var10000 = var0 > 0L ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0)) : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var4.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var2.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var3));
            if (var0 > 0L) {
               if (var6 == 0) {
                  if (var21.method_17783() != class_240.field_1333) {
                     var10 = Math.min(var10, var21.method_17784().method_1022(var19) - 0.2);
                  }

                  var12++;
               }

               var26 = var6;
            }

            if (var26 == 0) {
               continue label123;
            }

            var10000 = var10;
         } while (var0 <= 0L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double I(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 E(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
      float var5 = 1.0F - var4;
      double var6 = (double)(var5 * var5 * var5);
      double var8 = (double)(3.0F * var5 * var5 * var4);
      double var10 = (double)(3.0F * var5 * var4 * var4);
      double var12 = (double)(var4 * var4 * var4);
      return new class_243(
         var0.field_1352 * var6 + var1.field_1352 * var8 + var2.field_1352 * var10 + var3.field_1352 * var12,
         var0.field_1351 * var6 + var1.field_1351 * var8 + var2.field_1351 * var10 + var3.field_1351 * var12,
         var0.field_1350 * var6 + var1.field_1350 * var8 + var2.field_1350 * var10 + var3.field_1350 * var12
      );
   }

   private static dev.purxiy.core.asset.AssetListener_U P(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float L(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, q, I, h, ny, T, u, W, n5, S, E[0], E[1], E[2], s, a, k, nY, A);
   }
   static {
      _vf_static: {
      char[] var10001 = "GAS+/^;\u000f\u0011Vbk\u001bpFAW+/^;R\f\u00109*\u0010jDD\u0010k8R>QAD&k[0\u0012F\u001cn8\u0017zD\u0000\u0015`{\u00182\u0001OB,\"\n>\u0004\u000e\u0001(d[0\u0010F\u001cn1\u0011qL\u0000\u0015`y\u00182\u0001R_!&^;\u000f\u0012Vbk\u001fj\u0001\u0005\u001e|-^;\u000f\u0012VnnP,G\u0000I/<^;\u000f\u0011Vn;\u0017jBH\u0010keOx\r\u0000V<*\u0013{\u0001\u0005\u001e|-Q;\u000f\u0012Vbk\u0019\u007fLE\u0010($\b>\u0004\u000e\u0001("
         .toCharArray();
      int var10003 = var10001.length;
      int var2 = 0;
      char[] var15 = var10001;
      int var6 = var10003;
      char[] var23;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 33;
               break;
            case 1:
               var10006 = 32;
               break;
            case 2:
               var10006 = 48;
               break;
            case 3:
               var10006 = 78;
               break;
            case 4:
               var10006 = 75;
               break;
            case 5:
               var10006 = 126;
               break;
            default:
               var10006 = 30;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 132206684063769L;
            long var20 = 7496190142230611989L ^ var3;
            byte var13 = -1;
            bb = var20;
            X = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            M = new float[]{6.0F, 24.0F, 42.0F};
            j = P(0.42F, 0.0F, 0.12F, 1.0F);
            v = P(0.45F, 0.0F, 0.25F, 1.0F);
            x = 1.0F;
            g = -1.0F;
            y = class_243.field_1353;
            T = 27.0F;
            N = 6.0F;
            k = -0.3F;
            nY = 0.08F;
            p = -0.3F;
            nU = 0.08F;
            A = 70.0F;
            n5 = 1.0F;
            F = 1.0F;
            b = -1.0F;
            nA = 1.0F;
            S = 1.0F;
            E = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 33;
               break;
            case 1:
               var10006 = 32;
               break;
            case 2:
               var10006 = 48;
               break;
            case 3:
               var10006 = 78;
               break;
            case 4:
               var10006 = 75;
               break;
            case 5:
               var10006 = 126;
               break;
            default:
               var10006 = 30;
         }
      }

      while (true) {
         var23[var10004] = (char)(var10005 ^ var10006);
         var2++;
         if (var6 == 0) {
            var10004 = var6;
            var23 = var15;
            var10005 = var15[var6];
            switch (var2 % 7) {
               case 0:
                  var10006 = 33;
                  break;
               case 1:
                  var10006 = 32;
                  break;
               case 2:
                  var10006 = 48;
                  break;
               case 3:
                  var10006 = 78;
                  break;
               case 4:
                  var10006 = 75;
                  break;
               case 5:
                  var10006 = 126;
                  break;
               default:
                  var10006 = 30;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 132206684063769L;
               long var19 = 7496190142230611989L ^ var0;
               byte var11 = -1;
               bb = var19;
               X = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               M = new float[]{6.0F, 24.0F, 42.0F};
               j = P(0.42F, 0.0F, 0.12F, 1.0F);
               v = P(0.45F, 0.0F, 0.25F, 1.0F);
               x = 1.0F;
               g = -1.0F;
               y = class_243.field_1353;
               T = 27.0F;
               N = 6.0F;
               k = -0.3F;
               nY = 0.08F;
               p = -0.3F;
               nU = 0.08F;
               A = 70.0F;
               n5 = 1.0F;
               F = 1.0F;
               b = -1.0F;
               nA = 1.0F;
               S = 1.0F;
               E = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 33;
                  break;
               case 1:
                  var10006 = 32;
                  break;
               case 2:
                  var10006 = 48;
                  break;
               case 3:
                  var10006 = 78;
                  break;
               case 4:
                  var10006 = 75;
                  break;
               case 5:
                  var10006 = 126;
                  break;
               default:
                  var10006 = 30;
            }
         }
      }
   
      }
   }
}
