package dev.purxiy.features.auras;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.core.asset.AssetListener_U;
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

public final class AurasHelper_H {
   private static final float e = 1.55F;
   private static final float I = 1.1F;
   static final float C = 46.0F;
   private static final float p = 0.47F;
   private static final float Z = 27.0F;
   private static final float H = 6.0F;
   private static final float[] N;
   private static final float[] v;
   private static final double F = 0.9;
   private static final double m = 0.7;
   private static final double g = 0.2;
   private static final float Q = 0.42F;
   private static final float y = 0.5F;
   private static final float R = 0.55F;
   private static final float rd = 1.9F;
   private static final float U = -28.0F;
   private static final float S = 62.0F;
   private static final AssetListener_U V;
   private static final AssetListener_U M;
   private static boolean J;
   private static boolean W;
   @Nullable
   private static class_5498 D;
   private static float A;
   private static float t;
   private static float d;
   private static float X;
   private static float P;
   private static long u;
   private static float rb;
   private static float G;
   private static boolean n;
   private static boolean l;
   private static boolean rV;
   private static class_243 E;
   private static float L;
   private static float K;
   private static float c;
   private static float T;
   private static float f;
   private static float k;
   private static float O;
   private static float w;
   private static float x;
   private static boolean a;
   private static float rQ;
   private static float j;
   private static float r;
   private static float i;
   private static float rE;
   private static float B;
   private static float h;
   private static float z;
   private static float o;
   private static float q;
   private static final double[] b;
   private static float Y;
   private static float rD;
   private static boolean s;
   private static final String ab;
   private static final long bb;

   private AurasHelper_H() {
   }

   public static boolean active() {
      return W;
   }

   public static float progress() {
      return A;
   }

   public static boolean settled() {
      return W && J && A >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(b[0], b[1], b[2]);
   }

   static void open() {
      long var0 = 62448567858517L;
      long var2 = var0 ^ 20682885922081L;
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var5 != null && var4.field_1687 != null) {
         if (!W) {
            D = var4.field_1690.method_31044();
            class_4184 var6 = var4.field_1773.method_19418();
            float var7 = var4.method_61966().method_60637(false);
            E = var6.method_71156().method_1020(var5.method_30950(var7));
            L = var6.method_19330();
            K = var6.method_19329();
            n = !D.method_31034() && E.method_37267() > 1.0;
            rV = false;
            var4.field_1690.method_31043(class_5498.field_26665);
            W = true;
            A = 0.0F;
            c = var5.method_36454();
            var5.method_5636(c);
            var5.field_6220 = c;
            var5.method_5847(c);
            var5.field_6259 = c;
            L(var2, var4.field_1687, var5);
            i = 0.0F;
            j = 0.0F;
            rE = 0.0F;
            r = 0.0F;
            h = 1.0F;
            B = 1.0F;
            z = -1.0F;
            q = 1.0F;
            a = false;
            u = 0L;
         }

         J = true;
         T(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (W) {
         if (J) {
            j = class_3532.method_15393(j);
            i = class_3532.method_15393(i);
            z = -1.0F;
         }

         J = false;
         T(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (W && !J && !(G >= 0.0F)) {
         float var0 = P - X;
         float var1 = 0.3F * Math.max(0.35F, A);
         if (var0 > var1) {
            t = A;
            d = 0.0F;
            X = 0.0F;
            P = var1;
         }
      }
   }

   static void reset() {
      if (W) {
         class_310 var0 = class_310.method_1551();
         if (D != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(D);
         }

         D = null;
         W = false;
         J = false;
         A = 0.0F;
         G = -1.0F;
      }
   }

   private static void T(float var0, float var1) {
      t = A;
      d = var0;
      X = 0.0F;
      float var2 = Math.abs(var0 - A);
      P = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void B(long var0) {
      int var18 = 0;
      long var2;
      byte var4;
      float var7;
      float var12;
      label140: {
         label144: {
            label138: {
               float var20;
               label137: {
                  label145: {
                     var2 = var0 ^ 704404860252L;
                     long var5 = System.nanoTime();
                     var4 = 0;
                     var7 = u == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - u) / 1.0E9F);
                     u = var5;
                     rb = var7;
                     var12 = G;
                     var20 = 0.0F;
                     if (var4 == 0) {
                        label133: {
                           float var24;
                           int var11 = (var24 = G - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
                           if (var0 > 1L) {
                              if (var11 < 0) {
                                 break label133;
                              }

                              var12 = G;
                              if (var0 <= 1L) {
                                 break label140;
                              }

                              A = G;
                              var11 = var4;
                           }

                           if (var11 == 0) {
                              break label144;
                           }
                        }

                        var12 = P;
                        var20 = X;
                        if (var0 <= 1L) {
                           break label137;
                        }

                        var12 = Math.min(P, X + var7);
                        if (var4 != 0) {
                           break label145;
                        }

                        X = var12;
                        var12 = P;
                        var20 = 0.0F;
                     }

                     if (var12 <= var20) {
                        var12 = 1.0F;
                        break label138;
                     }

                     var12 = X;
                  }

                  var20 = P;
               }

               var12 /= var20;
            }

            float var8 = var12;
            A = t + (d - t) * (d > t ? V : M).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var12;
      var12 = j;
      label113:
      if (var0 >= 1L) {
         j = j + (i - j) * var10;
         var12 = r;
         float var21 = rE - r;
         if (var4 == 0) {
            r += var21 * var10;
            var12 = B;
            if (var0 > 1L) {
               B = B + (h - B) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (!a) {
                  var12 = 1.0F;
                  break label113;
               }

               var12 = 1.0F;
            }

            var21 = (float)Math.exp((double)(-var7) * 6.0);
         }

         var12 -= var21;
      }

      byte var22;
      label104: {
         label148: {
            float var9 = var12;
            var12 = k;
            if (var0 >= 1L) {
               k = k + (w - k) * var9;
               O = O + (x - O) * var9;
               var18 = 1;
               if (var4 != 0) {
                  break label148;
               }

               a = true;
               var12 = z;
            }

            label149: {
               if (var0 > 1L) {
                  if (!(var12 >= 0.0F)) {
                     break label149;
                  }

                  z += var7;
                  var12 = z;
               }

               float var25;
               var18 = (var25 = var12 - o) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
               var22 = var4;
               if (var0 <= 0L) {
                  break label104;
               }

               if (var4 != 0) {
                  break label148;
               }

               if (var18 >= 0) {
                  z = -1.0F;
               }
            }

            var18 = ((J) ? 1 : 0);
         }

         var22 = var4;
      }

      label84: {
         label151: {
            if (var22 == 0) {
               if (var18 != 0) {
                  return;
               }

               var12 = A;
               var22 = var4;
               if (var0 <= 0L) {
                  break label84;
               }

               if (var4 != 0) {
                  break label151;
               }

               float var26;
               var18 = (var26 = A - 5.0E-4F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            }

            if (var18 > 0) {
               return;
            }

            var12 = X;
         }

         var22 = var4;
      }

      if (var22 == 0) {
         if (!(var12 >= P)) {
            return;
         }

         var12 = G;
      }

      if (var12 < 0.0F) {
         g(var2);
      }
   }

   private static void g(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = D;
      label21:
      if (!var2) {
         if (D != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(D);
            }
         }

         var10000 = D;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      D = null;
      W = false;
   }

   static void frame(float var0, float var1) {
      w = var0;
      x = var1;
   }

   static void drag(float var0, float var1) {
      i -= var0 * 0.32F;
      rE = class_3532.method_15363(rE + var1 * 0.24F, -28.0F - f, 62.0F - f);
      z = -1.0F;
   }

   static void zoom(double var0) {
      h = class_3532.method_15363(h * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      i = (float)Math.round(i / 360.0F) * 360.0F;
      rE = 0.0F;
      h = 1.0F;
      z = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(i)) > 0.5F || Math.abs(rE) > 0.5F || Math.abs(h - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      rE = class_3532.method_15363(var0, -28.0F - f, 62.0F - f);
      h = class_3532.method_15363(var1, 0.55F, 1.9F);
      z = -1.0F;
   }

   static void turntable(float var0) {
      i = j = class_3532.method_15393(j);
      z = 0.0F;
      o = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return z >= 0.0F;
   }

   static void hold(float var0) {
      G = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (G < 0.0F) {
         t = A;
         X = 0.0F;
         P = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 110842207047852L;
      long var3 = var1 ^ 121376634768844L;
      if (!W) {
         return var0;
      } else {
         rQ = var0;
         return class_3532.method_16439(t(var3, A), var0, B());
      }
   }

   private static float B() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, q);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (W && var0 == var1.field_1724 && s) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = b[0] - var2.field_1352;
         double var5 = b[1] - var2.field_1351;
         double var7 = b[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 20937958691387L;
      long var8 = var6 ^ 115542237991279L;
      long var10 = var6 ^ 53957137861335L;
      long var12 = var6 ^ 31139022007571L;
      long var10001 = var6 ^ 49073960562520L;
      int var14 = (int)((var6 ^ 49073960562520L) >>> 48);
      int var15 = (int)((var6 ^ 49073960562520L) << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      class_310 var17 = class_310.method_1551();
      if (!W) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         B(var8);
         if (!W) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = A;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(k(var10, (var19 - 0.72F) / 0.28F));
            float var24 = z >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(z / o) : 0.0F;
            float var25 = c + T + (j + var24) * var23;
            float var26 = f + r * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * B;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * A(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(k * var27) * var33))
               .method_1020(var30.method_1021((double)(O * var27) * var31));
            float var36 = X(var1, var18, var12, var22, var35);
            q = var36 < q ? var36 : q + (var36 - q) * (1.0F - (float)Math.exp((double)(-rb) * 4.0));
            float var37 = Math.max(0.42F, q);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(k * var27) * var33))
               .method_1020(var30.method_1021((double)(O * var27) * var31));
            if (var37 > q + 0.001F || q < 0.999F) {
               float var39 = X(var1, var18, var12, var22, var38);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (j + var24) * var23;
            if (n) {
               class_243 var57 = var20.method_1019(E).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = X(var1, var18, var12, var22, var64);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return p(var64, L + (class_3532.method_15393(c + T + 180.0F - L) + var56) * var19, class_3532.method_16439(var19, K, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!rV && J) {
                  rV = true;
                  l = L(var1, (short)var14, var18, var40, var15, var46, (short)var16, var48, var38);
               }

               if (l) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = n(var40, var46, var48, var38, var49);
               float var51 = X(var1, var18, var12, var22, var50);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(k(var10, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(c + T + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return p(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean p(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      b[0] = var0.field_1352;
      b[1] = var0.field_1351;
      b[2] = var0.field_1350;
      Y = var1;
      rD = var2;
      s = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean L(class_1937 var0, short var1, class_1297 var2, class_243 var3, int var4, class_243 var5, short var6, class_243 var7, class_243 var8) {
      class_243 var12 = var3;
      int var13 = 1;
      boolean var11 = false;

      while (var13 <= (int)bb) {
         class_243 var14 = n(var3, var5, var7, var8, 1.0F - (float)Math.pow((double)(1.0F - (float)var13 / 12.0F), 2.2));
         boolean var10000 = var11;
         if (var6 < 0) {
            if (!var11) {
               if (var0.method_17742(new class_3959(var12, var14, class_3960.field_23142, class_242.field_1348, var2)).method_17783() != class_240.field_1333) {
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

   private static float t(long var0, float var2) {
      long var3 = var0 ^ 44750787675532L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(k(var3, var2 * 1.15F));
   }
   private static void L(long var0, class_1937 var2, class_746 var3) {
      float var10001 = 0.0F;
      float[] var35 = null;
      float[] var37 = null;
      long var4 = var0 ^ 41079439767388L;
      class_310 var7 = class_310.method_1551();
      float var8 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var9 = var3.method_73189().method_1031(0.0, (double)var8 * 0.53, 0.0);
      float var10 = (float)((double)(var8 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      byte var6 = 0;
      double var11 = Math.tan(Math.toRadians(23.0));
      double var13 = var11 * A(var7);
      float[][] var15 = new float[v.length][N.length];
      int var16 = 0;

      byte var10000;
      while (true) {
         if (var16 < v.length) {
            var10000 = 0;
            if (var6 != 0) {
               break;
            }

            int var17 = 0;

            label203: {
               while (true) {
                  if (var17 < N.length) {
                     var10000 = var6;
                     if (var0 < 1L) {
                        break label203;
                     }

                     if (var6 != 0) {
                        break;
                     }

                     class_243 var18 = f(var9, var3.method_36454() + N[var17], v[var16], var10 * 1.1F, var13, var11);
                     var15[var16][var17] = X(var2, var3, var4, var9, var18);
                     var17++;
                     if (var6 == 0) {
                        continue;
                     }
                  }

                  if (var0 >= 0L) {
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

      int var39;
      label230: {
         label185:
         while (true) {
            if (var26 >= var24) {
               var10000 = (byte)0;
               break;
            }

            float var31 = var22[var26];

            label183:
            while (true) {
               float var19 = var31;
               var10000 = (byte)0;
               if (var6 != 0) {
                  break label185;
               }

               int var20 = 0;

               label217: {
                  label179:
                  while (true) {
                     if (var20 < v.length) {
                        var10000 = var6;
                        if (var0 < 0L) {
                           break;
                        }

                        if (var6 != 0) {
                           var10000 = var6;
                           break;
                        }

                        int var21 = 0;

                        label174:
                        while (true) {
                           if (var21 < N.length) {
                              label220: {
                                 label221: {
                                    label164: {
                                       label222: {
                                          var31 = N[var21];
                                          if (var0 >= 1L) {
                                             if (var6 != 0) {
                                                break label222;
                                             }

                                             var31 = Math.abs(var31);
                                          }

                                          if (var6 != 0) {
                                             continue label183;
                                          }

                                          var10001 = 90.0F;
                                          if (var0 < 1L) {
                                             break label164;
                                          }

                                          float var41;
                                          var10000 = (byte)((var41 = var31 - 90.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1));
                                          if (var0 < 0L) {
                                             break label220;
                                          }

                                          if (var10000 > 0) {
                                             break label221;
                                          }

                                          var35 = var15[var20];
                                          var39 = var6;
                                          if (var0 <= 0L) {
                                             break label230;
                                          }

                                          if (var6 != 0) {
                                             break label217;
                                          }

                                          var31 = var35[var21];
                                       }

                                       var10001 = var19;
                                    }

                                    float var42;
                                    var10000 = (byte)((var42 = var31 - var10001) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1));
                                    if (var0 < 1L) {
                                       break label220;
                                    }

                                    if (var10000 >= 0) {
                                       T = N[var21];
                                       var35 = v;
                                       break label217;
                                    }
                                 }

                                 var21++;
                                 var10000 = var6;
                              }

                              if (var10000 == 0) {
                                 continue;
                              }
                           }

                           do {
                              var20++;
                              if (var0 > 0L) {
                                 if (var6 == 0) {
                                    continue label179;
                                 }
                                 break label174;
                              }
                           } while (var6 == 0);
                        }
                     }

                     if (var0 >= 0L) {
                        var26++;
                     }

                     var10000 = var6;
                     break;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var10000 = (byte)0;
                  break label185;
               }

               var39 = var20;
               break label230;
            }
         }

         var16 = var10000;
         var24 = 0;
         var26 = 0;

         label109: {
            label108:
            while (true) {
               if (var26 < v.length) {
                  int var36 = var6;
                  if (var0 > 1L) {
                     if (var6 != 0) {
                        return;
                     }

                     var36 = 0;
                  }

                  int var28 = var36;

                  while (var28 < N.length) {
                     var37 = var15[var26];
                     var39 = var6;
                     if (var0 <= 1L) {
                        break label109;
                     }

                     if (var6 != 0) {
                        break label108;
                     }

                     label100: {
                        float var43;
                        var36 = (var43 = var37[var28] - (var15[var16][var24] + 0.05F)) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                        if (var6 == 0) {
                           if (var36 <= 0) {
                              break label100;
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

                  var26++;
                  if (var0 <= 1L) {
                     return;
                  }

                  if (var6 == 0) {
                     continue;
                  }
               }

               var37 = N;
               var39 = var24;
               if (var0 < 0L) {
                  break label109;
               }

               T = N[var24];
               var37 = v;
               break;
            }

            var39 = var16;
         }

         f = var37[var39];
         return;
      }

      f = var35[var39];
   }

   private static class_243 f(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(k * var3) * var4))
         .method_1020(var10.method_1021((double)(O * var3) * var6));
   }
   private static float X(class_1937 var0, class_1297 var1, long var2, class_243 var4, class_243 var5) {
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
            if (var2 > 1L) {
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
            var10000 = var10 / var8;
            if (var2 >= 1L) {
               return (float)Math.clamp(var10000, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var2 >= 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var2 > 0L) {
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

               var10000 = var2 > 1L ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0)) : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var4.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var1));
            if (var2 > 0L) {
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

            var10000 = var10 / var8;
         } while (var2 < 1L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double A(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 n(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static AssetListener_U p(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float k(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, c, W, J, A, T, j, r, B, q, b[0], b[1], b[2], Y, rD, k, O, rQ);
   }
   static {
      _vf_static: {
      char[] var10001 = "\u0006\u000b\u000bj\u0013>bN[\u000e#W{)\u0007\u000b\u000fj\u0013>b\u0013FHx\u0016p3\u0005\u000eH*\u00042g\u0010\u000b\u001cgW;iS\fD/\u0004w#\u0005JM!Gxk@\u0005\u001am\u001ejgEDYiX;iQ\fD/\rq(\rJM!Exk@\u0018\u0007`\u001a>bNX\u000e#W\u007f3@OF=\u0011>bNX\u000e/R0u\u0006J\u0011n\u0000>bN[\u000e/\u0007w3\u0003\u0002H*Y/!LJ\u000e}\u0016s\"@OF=\u00111bNX\u000e#Wy&\r\u000fHi\u0018hgEDYi"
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
               var10006 = 96;
               break;
            case 1:
               var10006 = 106;
               break;
            case 2:
               var10006 = 104;
               break;
            case 3:
               var10006 = 15;
               break;
            case 4:
               var10006 = 119;
               break;
            case 5:
               var10006 = 30;
               break;
            default:
               var10006 = 71;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 29294899458292L;
            long var20 = 1613785152391180536L ^ var3;
            byte var13 = -1;
            bb = var20;
            N = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            v = new float[]{6.0F, 24.0F, 42.0F};
            V = p(0.42F, 0.0F, 0.12F, 1.0F);
            M = p(0.45F, 0.0F, 0.25F, 1.0F);
            P = 1.0F;
            G = -1.0F;
            E = class_243.field_1353;
            T = 27.0F;
            f = 6.0F;
            k = -0.3F;
            O = 0.08F;
            w = -0.3F;
            x = 0.08F;
            rQ = 70.0F;
            B = 1.0F;
            h = 1.0F;
            z = -1.0F;
            o = 1.0F;
            q = 1.0F;
            b = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 96;
               break;
            case 1:
               var10006 = 106;
               break;
            case 2:
               var10006 = 104;
               break;
            case 3:
               var10006 = 15;
               break;
            case 4:
               var10006 = 119;
               break;
            case 5:
               var10006 = 30;
               break;
            default:
               var10006 = 71;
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
                  var10006 = 96;
                  break;
               case 1:
                  var10006 = 106;
                  break;
               case 2:
                  var10006 = 104;
                  break;
               case 3:
                  var10006 = 15;
                  break;
               case 4:
                  var10006 = 119;
                  break;
               case 5:
                  var10006 = 30;
                  break;
               default:
                  var10006 = 71;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 29294899458292L;
               long var19 = 1613785152391180536L ^ var0;
               byte var11 = -1;
               bb = var19;
               N = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               v = new float[]{6.0F, 24.0F, 42.0F};
               V = p(0.42F, 0.0F, 0.12F, 1.0F);
               M = p(0.45F, 0.0F, 0.25F, 1.0F);
               P = 1.0F;
               G = -1.0F;
               E = class_243.field_1353;
               T = 27.0F;
               f = 6.0F;
               k = -0.3F;
               O = 0.08F;
               w = -0.3F;
               x = 0.08F;
               rQ = 70.0F;
               B = 1.0F;
               h = 1.0F;
               z = -1.0F;
               o = 1.0F;
               q = 1.0F;
               b = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 96;
                  break;
               case 1:
                  var10006 = 106;
                  break;
               case 2:
                  var10006 = 104;
                  break;
               case 3:
                  var10006 = 15;
                  break;
               case 4:
                  var10006 = 119;
                  break;
               case 5:
                  var10006 = 30;
                  break;
               default:
                  var10006 = 71;
            }
         }
      }
   
      }
   }
}
