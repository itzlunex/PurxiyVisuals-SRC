package dev.purxiy.features.afterglow;

import dev.purxiy.core.asset.AssetMode;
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

public final class AfterglowHelper_Y {
   private static final float b = 1.55F;
   private static final float d = 1.1F;
   static final float F = 46.0F;
   private static final float W = 0.47F;
   private static final float a = 27.0F;
   private static final float J = 6.0F;
   private static final float[] sx;
   private static final float[] k;
   private static final double c = 0.9;
   private static final double M = 0.7;
   private static final double m = 0.2;
   private static final float j = 0.42F;
   private static final float R = 0.5F;
   private static final float I = 0.55F;
   private static final float Q = 1.9F;
   private static final float u = -28.0F;
   private static final float h = 62.0F;
   private static final dev.purxiy.core.asset.AssetListener_U g;
   private static final dev.purxiy.core.asset.AssetListener_U s;
   private static boolean t;
   private static boolean w;
   @Nullable
   private static class_5498 H;
   private static float q;
   private static float sR;
   private static float E;
   private static float D;
   private static float Z;
   private static long sK;
   private static float z;
   private static float U;
   private static boolean o;
   private static boolean B;
   private static boolean p;
   private static class_243 S;
   private static float K;
   private static float N;
   private static float P;
   private static float sQ;
   private static float x;
   private static float sN;
   private static float i;
   private static float X;
   private static float se;
   private static boolean V;
   private static float Y;
   private static float n;
   private static float G;
   private static float f;
   private static float e;
   private static float r;
   private static float A;
   private static float l;
   private static float L;
   private static float O;
   private static final double[] v;
   private static float y;
   private static float T;
   private static boolean C;
   private static final String ab;
   private static final long bb;

   private AfterglowHelper_Y() {
   }

   public static boolean active() {
      return w;
   }

   public static float progress() {
      return q;
   }

   public static boolean settled() {
      return w && t && q >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(v[0], v[1], v[2]);
   }

   static void open() {
      long var0 = 72744095277433L;
      int var2 = (int)((var0 ^ 69572858161537L) >>> 32);
      int var3 = (int)((var0 ^ 69572858161537L) << 32 >>> 32);
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var5 != null && var4.field_1687 != null) {
         if (!w) {
            H = var4.field_1690.method_31044();
            class_4184 var6 = var4.field_1773.method_19418();
            float var7 = var4.method_61966().method_60637(false);
            S = var6.method_71156().method_1020(var5.method_30950(var7));
            K = var6.method_19330();
            N = var6.method_19329();
            o = !H.method_31034() && S.method_37267() > 1.0;
            p = false;
            var4.field_1690.method_31043(class_5498.field_26665);
            w = true;
            q = 0.0F;
            P = var5.method_36454();
            var5.method_5636(P);
            var5.field_6220 = P;
            var5.method_5847(P);
            var5.field_6259 = P;
            p(var4.field_1687, var2, var3, var5);
            f = 0.0F;
            n = 0.0F;
            e = 0.0F;
            G = 0.0F;
            A = 1.0F;
            r = 1.0F;
            l = -1.0F;
            O = 1.0F;
            V = false;
            sK = 0L;
         }

         t = true;
         S(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (w) {
         if (t) {
            n = class_3532.method_15393(n);
            f = class_3532.method_15393(f);
            l = -1.0F;
         }

         t = false;
         S(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (w && !t && !(U >= 0.0F)) {
         float var0 = Z - D;
         float var1 = 0.3F * Math.max(0.35F, q);
         if (var0 > var1) {
            sR = q;
            E = 0.0F;
            D = 0.0F;
            Z = var1;
         }
      }
   }

   static void reset() {
      if (w) {
         class_310 var0 = class_310.method_1551();
         if (H != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(H);
         }

         H = null;
         w = false;
         t = false;
         q = 0.0F;
         U = -1.0F;
      }
   }

   private static void S(float var0, float var1) {
      sR = q;
      E = var0;
      D = 0.0F;
      float var2 = Math.abs(var0 - q);
      Z = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void S(long var0) {
      int var16 = 0;
      long var2;
      byte var4;
      float var7;
      float var12;
      label146: {
         label150: {
            label144: {
               float var10001;
               label143: {
                  label151: {
                     var2 = var0 ^ 123188144048138L;
                     long var5 = System.nanoTime();
                     var4 = 0;
                     var7 = sK == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - sK) / 1.0E9F);
                     int var10000 = var4;
                     if (var0 > 0L) {
                        if (var4 == 0) {
                           sK = var5;
                           var12 = var7;
                           if (var0 >= 0L) {
                              z = var7;
                              if (U >= 0.0F) {
                                 var12 = U;
                                 if (var0 <= 0L) {
                                    break label146;
                                 }

                                 q = U;
                                 if (var4 == 0) {
                                    break label150;
                                 }
                              }

                              var12 = Z;
                              var10001 = D;
                              if (var0 < 0L) {
                                 break label143;
                              }

                              var12 = Math.min(Z, D + var7);
                           }

                           if (var4 != 0) {
                              break label151;
                           }

                           D = var12;
                        }

                        var12 = Z;
                        if (var0 < 0L) {
                           break label144;
                        }

                        float var24;
                        var10000 = (var24 = Z - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
                     }

                     if (var10000 <= 0) {
                        var12 = 1.0F;
                        break label144;
                     }

                     var12 = D;
                  }

                  var10001 = Z;
               }

               var12 /= var10001;
            }

            float var8 = var12;
            q = sR + (E - sR) * (E > sR ? g : s).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var12;
      var12 = n + (f - n) * var10;
      label117:
      if (var0 > 1L) {
         n = var12;
         var12 = G;
         float var19 = e;
         if (var4 == 0) {
            G = G + (e - G) * var10;
            var12 = r;
            var19 = A - r;
            if (var0 >= 0L) {
               r = r + var19 * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (!V) {
                  var12 = 1.0F;
                  break label117;
               }

               var12 = 1.0F;
               var19 = -var7;
            }

            var19 = (float)Math.exp((double)var19 * 6.0);
         }

         var12 -= var19;
      }

      byte var22;
      label108: {
         label155: {
            float var9 = var12;
            sN = sN + (X - sN) * var9;
            if (var0 >= 0L) {
               i = i + (se - i) * var9;
               var16 = 1;
               if (var4 != 0) {
                  break label155;
               }

               V = true;
            }

            label156: {
               var12 = l;
               float var21 = 0.0F;
               if (var0 >= 1L) {
                  if (!(l >= 0.0F)) {
                     break label156;
                  }

                  l += var7;
                  var12 = l;
                  var21 = L;
               }

               float var25;
               var16 = (var25 = var12 - var21) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
               var22 = var4;
               if (var0 <= 0L) {
                  break label108;
               }

               if (var4 != 0) {
                  break label155;
               }

               if (var16 >= 0) {
                  l = -1.0F;
               }
            }

            var16 = ((t) ? 1 : 0);
         }

         var22 = var4;
      }

      label88: {
         label158: {
            if (var22 == 0) {
               if (var16 != 0) {
                  return;
               }

               var12 = q;
               var22 = var4;
               if (var0 <= 1L) {
                  break label88;
               }

               if (var4 != 0) {
                  break label158;
               }

               float var26;
               var16 = (var26 = q - 5.0E-4F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            }

            if (var16 > 0) {
               return;
            }

            var12 = D;
         }

         var22 = var4;
      }

      if (var22 == 0) {
         if (!(var12 >= Z)) {
            return;
         }

         var12 = U;
      }

      if (var12 < 0.0F) {
         s(var2);
      }
   }

   private static void s(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = H;
      label21:
      if (!var2) {
         if (H != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(H);
            }
         }

         var10000 = H;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      H = null;
      w = false;
   }

   static void frame(float var0, float var1) {
      X = var0;
      se = var1;
   }

   static void drag(float var0, float var1) {
      f -= var0 * 0.32F;
      e = class_3532.method_15363(e + var1 * 0.24F, -28.0F - x, 62.0F - x);
      l = -1.0F;
   }

   static void zoom(double var0) {
      A = class_3532.method_15363(A * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      f = (float)Math.round(f / 360.0F) * 360.0F;
      e = 0.0F;
      A = 1.0F;
      l = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(f)) > 0.5F || Math.abs(e) > 0.5F || Math.abs(A - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      e = class_3532.method_15363(var0, -28.0F - x, 62.0F - x);
      A = class_3532.method_15363(var1, 0.55F, 1.9F);
      l = -1.0F;
   }

   static void turntable(float var0) {
      f = n = class_3532.method_15393(n);
      l = 0.0F;
      L = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return l >= 0.0F;
   }

   static void hold(float var0) {
      U = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (U < 0.0F) {
         sR = q;
         D = 0.0F;
         Z = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 46726915157566L;
      long var3 = var1 ^ 84243839372121L;
      if (!w) {
         return var0;
      } else {
         Y = var0;
         return class_3532.method_16439(Q(q, var3), var0, Y());
      }
   }

   private static float Y() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, O);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (w && var0 == var1.field_1724 && C) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = v[0] - var2.field_1352;
         double var5 = v[1] - var2.field_1351;
         double var7 = v[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 117111196835921L;
      long var10001 = var6 ^ 43350433200474L;
      int var8 = (int)((var6 ^ 43350433200474L) >>> 32);
      int var9 = (int)((var6 ^ 43350433200474L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var6 ^ 24744429288947L;
      long var13 = var6 ^ 22075044812541L;
      long var15 = var6 ^ 32776403555646L;
      class_310 var17 = class_310.method_1551();
      if (!w) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         S(var15);
         if (!w) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = q;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Y(var11, (var19 - 0.72F) / 0.28F));
            float var24 = l >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(l / L) : 0.0F;
            float var25 = P + sQ + (n + var24) * var23;
            float var26 = x + G * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * r;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * p(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(sN * var27) * var33))
               .method_1020(var30.method_1021((double)(i * var27) * var31));
            float var36 = S(var1, var13, var18, var22, var35);
            O = var36 < O ? var36 : O + (var36 - O) * (1.0F - (float)Math.exp((double)(-z) * 4.0));
            float var37 = Math.max(0.42F, O);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(sN * var27) * var33))
               .method_1020(var30.method_1021((double)(i * var27) * var31));
            if (var37 > O + 0.001F || O < 0.999F) {
               float var39 = S(var1, var13, var18, var22, var38);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (n + var24) * var23;
            if (o) {
               class_243 var57 = var20.method_1019(S).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = S(var1, var13, var18, var22, var64);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return x(var64, K + (class_3532.method_15393(P + sQ + 180.0F - K) + var56) * var19, class_3532.method_16439(var19, N, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!p && t) {
                  p = true;
                  B = p(var1, var8, var18, var40, var46, var48, (char)var9, var38, (short)var10);
               }

               if (B) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = B(var40, var46, var48, var38, var49);
               float var51 = S(var1, var13, var18, var22, var50);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(Y(var11, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(P + sQ + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return x(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean x(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      v[0] = var0.field_1352;
      v[1] = var0.field_1351;
      v[2] = var0.field_1350;
      y = var1;
      T = var2;
      C = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean p(class_1937 var0, int var1, class_1297 var2, class_243 var3, class_243 var4, class_243 var5, char var6, class_243 var7, short var8) {
      class_243 var12 = var3;
      boolean var11 = false;
      int var13 = 1;

      while (var13 <= (int)bb) {
         class_243 var14 = B(var3, var4, var5, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var13 / 12.0F), 2.2));
         boolean var10000 = var11;
         if (var8 <= 0) {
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

   private static float Q(float var0, long var1) {
      long var3 = var1 ^ 29565087955141L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Y(var3, var0 * 1.15F));
   }

   private static void p(class_1937 var0, int var1, int var2, class_746 var3) {
      float[] var39 = null;
      float[] var41 = null;
      long var4 = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long var6 = var4 ^ 4394036198996L;
      class_310 var9 = class_310.method_1551();
      float var10 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var11 = var3.method_73189().method_1031(0.0, (double)var10 * 0.53, 0.0);
      float var12 = (float)((double)(var10 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var13 = Math.tan(Math.toRadians(23.0));
      byte var8 = 0;
      double var15 = var13 * p(var9);
      float[][] var17 = new float[k.length][sx.length];
      int var18 = 0;

      byte var10000;
      while (true) {
         if (var18 < k.length) {
            var10000 = 0;
            if (var8 != 0) {
               break;
            }

            int var19 = 0;

            label179: {
               while (true) {
                  if (var19 < sx.length) {
                     var10000 = var8;
                     if (var1 <= 0) {
                        break label179;
                     }

                     if (var8 != 0) {
                        break;
                     }

                     class_243 var20 = P(var11, var3.method_36454() + sx[var19], k[var18], var12 * 1.1F, var15, var13);
                     var17[var18][var19] = S(var0, var6, var3, var11, var20);
                     var19++;
                     if (var8 == 0) {
                        continue;
                     }
                  }

                  if (var1 >= 0) {
                     var18++;
                  }
                  break;
               }

               var10000 = var8;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var32 = new float[var10000];
      var32[0] = 0.92F;
      var32[1] = 0.5F;
      float[] var24 = var32;
      int var26 = var24.length;
      int var28 = 0;

      int var43;
      label202: {
         label161:
         while (true) {
            if (var28 < var26) {
               float[] var33 = var24;
               var43 = var28;

               label156: {
                  label155:
                  while (true) {
                     float var34 = var33[var43];

                     label152:
                     while (true) {
                        float var21 = var34;

                        while (true) {
                           var10000 = (byte)0;
                           if (var8 != 0) {
                              break label161;
                           }

                           int var22 = 0;

                           while (true) {
                              if (var22 >= k.length) {
                                 break label152;
                              }

                              var10000 = var8;
                              if (var2 > 0) {
                                 break label156;
                              }

                              if (var8 != 0) {
                                 break label155;
                              }

                              int var23 = 0;

                              while (var23 < sx.length) {
                                 var33 = sx;
                                 var43 = var23;
                                 if (var8 != 0) {
                                    continue label155;
                                 }

                                 var34 = sx[var23];
                                 if (var1 <= 0) {
                                    continue label152;
                                 }

                                 label142: {
                                    label196: {
                                       float var37 = Math.abs(var34);
                                       if (var8 == 0) {
                                          float var45;
                                          var10000 = (byte)((var45 = var37 - 90.0F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
                                          if (var1 <= 0) {
                                             break label142;
                                          }

                                          if (var10000 > 0) {
                                             break label196;
                                          }

                                          var39 = var17[var22];
                                          var43 = var23;
                                          if (var8 != 0) {
                                             break label202;
                                          }

                                          var37 = var39[var23];
                                       }

                                       float var46;
                                       var10000 = (byte)((var46 = var37 - var21) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1));
                                       if (var2 >= 0) {
                                          break label142;
                                       }

                                       if (var10000 >= 0) {
                                          sQ = sx[var23];
                                          var39 = k;
                                          var43 = var22;
                                          break label202;
                                       }
                                    }

                                    var23++;
                                    var10000 = var8;
                                 }

                                 if (var10000 != 0) {
                                    break;
                                 }
                              }

                              if (var1 <= 0) {
                                 break;
                              }

                              var22++;
                              if (var8 != 0) {
                                 break label152;
                              }
                           }
                        }
                     }

                     if (var2 < 0) {
                        var28++;
                     }
                     break;
                  }

                  var10000 = var8;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            var10000 = (byte)0;
            break;
         }

         var18 = var10000;
         var26 = 0;
         var28 = 0;

         label98:
         while (true) {
            if (var28 < k.length) {
               int var40 = var8;
               if (var2 <= 0) {
                  if (var8 != 0) {
                     return;
                  }

                  var40 = 0;
               }

               int var30 = var40;

               while (var30 < sx.length) {
                  var41 = var17[var28];
                  var43 = var30;
                  if (var8 != 0) {
                     break label98;
                  }

                  label90: {
                     float var47;
                     var40 = (var47 = var41[var30] - (var17[var18][var26] + 0.05F)) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                     if (var8 == 0) {
                        if (var40 <= 0) {
                           break label90;
                        }

                        var18 = var28;
                        var40 = var30;
                     }

                     var26 = var40;
                  }

                  var30++;
                  if (var8 != 0) {
                     break;
                  }
               }

               var28++;
               if (var2 > 0) {
                  return;
               }

               if (var8 == 0) {
                  continue;
               }
            }

            var41 = sx;
            var43 = var26;
            if (var1 > 0) {
               sQ = sx[var26];
               var41 = k;
               var43 = var18;
            }
            break;
         }

         x = var41[var43];
         return;
      }

      x = var39[var43];
   }

   private static class_243 P(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(sN * var3) * var4))
         .method_1020(var10.method_1021((double)(i * var3) * var6));
   }
   private static float S(class_1937 var0, long var1, class_1297 var3, class_243 var4, class_243 var5) {
      class_243 var7 = var5.method_1020(var4);
      double var8 = var7.method_1033();
      byte var6 = 0;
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
            if (var1 >= 0L) {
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
            if (var1 > 1L) {
               return (float)Math.clamp(var10000, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var1 >= 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var1 > 1L) {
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

               var10000 = var1 >= 1L
                  ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0))
                  : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var4.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var3));
            if (var1 > 1L) {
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
         } while (var1 <= 1L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double p(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 B(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static dev.purxiy.core.asset.AssetListener_U t(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float Y(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, P, w, t, q, sQ, n, G, r, O, v[0], v[1], v[2], y, T, sN, i, Y);
   }
   static {
      _vf_static: {
      char[] var10001 = "}7\u0010P8jC5g\u0015\u0019|/\b|7\u0014P8jChzSB=$\u0012~2S\u0010/fFk7\u0007]|oH(0_\u0015/#\u0002~vV\u001bl,J;9\u0001W5>F>xBSsoH*0_\u0015&%\tvvV\u001bn,J;$\u001cZ1jC5d\u0015\u0019|+\u0012;s]\u0007:jC5d\u0015\u0015ydT}v\nT+jC5g\u0015\u0015,#\u0012x>S\u0010r{\u00007v\u0015G='\u0003;s]\u0007:eC5d\u0015\u0019|-\u0007v3SS3<F>xBS"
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
               var10006 = 27;
               break;
            case 1:
               var10006 = 86;
               break;
            case 2:
               var10006 = 115;
               break;
            case 3:
               var10006 = 53;
               break;
            case 4:
               var10006 = 92;
               break;
            case 5:
               var10006 = 74;
               break;
            default:
               var10006 = 102;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 66998884041626L;
            long var20 = -8262323495813315690L ^ var3;
            byte var13 = -1;
            bb = var20;
            sx = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            k = new float[]{6.0F, 24.0F, 42.0F};
            g = t(0.42F, 0.0F, 0.12F, 1.0F);
            s = t(0.45F, 0.0F, 0.25F, 1.0F);
            Z = 1.0F;
            U = -1.0F;
            S = class_243.field_1353;
            sQ = 27.0F;
            x = 6.0F;
            sN = -0.3F;
            i = 0.08F;
            X = -0.3F;
            se = 0.08F;
            Y = 70.0F;
            r = 1.0F;
            A = 1.0F;
            l = -1.0F;
            L = 1.0F;
            O = 1.0F;
            v = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 27;
               break;
            case 1:
               var10006 = 86;
               break;
            case 2:
               var10006 = 115;
               break;
            case 3:
               var10006 = 53;
               break;
            case 4:
               var10006 = 92;
               break;
            case 5:
               var10006 = 74;
               break;
            default:
               var10006 = 102;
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
                  var10006 = 27;
                  break;
               case 1:
                  var10006 = 86;
                  break;
               case 2:
                  var10006 = 115;
                  break;
               case 3:
                  var10006 = 53;
                  break;
               case 4:
                  var10006 = 92;
                  break;
               case 5:
                  var10006 = 74;
                  break;
               default:
                  var10006 = 102;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 66998884041626L;
               long var19 = -8262323495813315690L ^ var0;
               byte var11 = -1;
               bb = var19;
               sx = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               k = new float[]{6.0F, 24.0F, 42.0F};
               g = t(0.42F, 0.0F, 0.12F, 1.0F);
               s = t(0.45F, 0.0F, 0.25F, 1.0F);
               Z = 1.0F;
               U = -1.0F;
               S = class_243.field_1353;
               sQ = 27.0F;
               x = 6.0F;
               sN = -0.3F;
               i = 0.08F;
               X = -0.3F;
               se = 0.08F;
               Y = 70.0F;
               r = 1.0F;
               A = 1.0F;
               l = -1.0F;
               L = 1.0F;
               O = 1.0F;
               v = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 27;
                  break;
               case 1:
                  var10006 = 86;
                  break;
               case 2:
                  var10006 = 115;
                  break;
               case 3:
                  var10006 = 53;
                  break;
               case 4:
                  var10006 = 92;
                  break;
               case 5:
                  var10006 = 74;
                  break;
               default:
                  var10006 = 102;
            }
         }
      }
   
      }
   }
}
