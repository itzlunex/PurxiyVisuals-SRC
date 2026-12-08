package dev.purxiy.features.shockwave;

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

public final class ShockwaveHelper_P {
   private static final float B = 1.55F;
   private static final float o = 1.1F;
   static final float G = 46.0F;
   private static final float Z = 0.47F;
   private static final float d = 27.0F;
   private static final float n = 6.0F;
   private static final float[] w;
   private static final float[] Y;
   private static final double l = 0.9;
   private static final double D = 0.7;
   private static final double u = 0.2;
   private static final float N = 0.42F;
   private static final float F = 0.5F;
   private static final float h = 0.55F;
   private static final float k = 1.9F;
   private static final float C = -28.0F;
   private static final float s = 62.0F;
   private static final AssetListener_U z;
   private static final AssetListener_U v;
   private static boolean y;
   private static boolean PY;
   @Nullable
   private static class_5498 Pr;
   private static float Q;
   private static float P2;
   private static float H;
   private static float i;
   private static float a;
   private static long P4;
   private static float A;
   private static float X;
   private static boolean q;
   private static boolean U;
   private static boolean R;
   private static class_243 P;
   private static float T;
   private static float I;
   private static float V;
   private static float t;
   private static float W;
   private static float PJ;
   private static float E;
   private static float J;
   private static float PO;
   private static boolean x;
   private static float m;
   private static float S;
   private static float O;
   private static float r;
   private static float e;
   private static float c;
   private static float K;
   private static float L;
   private static float M;
   private static float p;
   private static final double[] j;
   private static float f;
   private static float b;
   private static boolean g;
   private static final String ab;
   private static final long bb;

   private ShockwaveHelper_P() {
   }

   public static boolean active() {
      return PY;
   }

   public static float progress() {
      return Q;
   }

   public static boolean settled() {
      return PY && y && Q >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(j[0], j[1], j[2]);
   }

   static void open() {
      long var0 = 102064858343440L;
      long var2 = var0 ^ 105158458399188L;
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var5 != null && var4.field_1687 != null) {
         if (!PY) {
            Pr = var4.field_1690.method_31044();
            class_4184 var6 = var4.field_1773.method_19418();
            float var7 = var4.method_61966().method_60637(false);
            P = var6.method_71156().method_1020(var5.method_30950(var7));
            T = var6.method_19330();
            I = var6.method_19329();
            q = !Pr.method_31034() && P.method_37267() > 1.0;
            R = false;
            var4.field_1690.method_31043(class_5498.field_26665);
            PY = true;
            Q = 0.0F;
            V = var5.method_36454();
            var5.method_5636(V);
            var5.field_6220 = V;
            var5.method_5847(V);
            var5.field_6259 = V;
            b(var2, var4.field_1687, var5);
            r = 0.0F;
            S = 0.0F;
            e = 0.0F;
            O = 0.0F;
            K = 1.0F;
            c = 1.0F;
            L = -1.0F;
            p = 1.0F;
            x = false;
            P4 = 0L;
         }

         y = true;
         U(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (PY) {
         if (y) {
            S = class_3532.method_15393(S);
            r = class_3532.method_15393(r);
            L = -1.0F;
         }

         y = false;
         U(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (PY && !y && !(X >= 0.0F)) {
         float var0 = a - i;
         float var1 = 0.3F * Math.max(0.35F, Q);
         if (var0 > var1) {
            P2 = Q;
            H = 0.0F;
            i = 0.0F;
            a = var1;
         }
      }
   }

   static void reset() {
      if (PY) {
         class_310 var0 = class_310.method_1551();
         if (Pr != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(Pr);
         }

         Pr = null;
         PY = false;
         y = false;
         Q = 0.0F;
         X = -1.0F;
      }
   }

   private static void U(float var0, float var1) {
      P2 = Q;
      H = var0;
      i = 0.0F;
      float var2 = Math.abs(var0 - Q);
      a = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void S(long var0) {
      int var18 = 0;
      long var2;
      byte var4;
      float var7;
      float var12;
      label142: {
         label146: {
            label140: {
               float var20;
               label147: {
                  var2 = var0 ^ 69053532158996L;
                  long var5 = System.nanoTime();
                  var4 = 0;
                  var7 = P4 == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - P4) / 1.0E9F);
                  P4 = var5;
                  A = var7;
                  var12 = X;
                  var20 = 0.0F;
                  if (var4 == 0) {
                     label136: {
                        float var26;
                        int var11 = (var26 = X - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
                        if (var0 > 0L) {
                           if (var11 < 0) {
                              break label136;
                           }

                           var12 = X;
                           if (var0 < 1L) {
                              break label142;
                           }

                           Q = X;
                           var11 = var4;
                        }

                        if (var11 == 0) {
                           break label146;
                        }
                     }

                     var12 = a;
                     if (var0 > 0L) {
                        var20 = i;
                        if (var4 != 0) {
                           break label147;
                        }

                        i = Math.min(a, i + var7);
                        var12 = a;
                     }

                     var20 = 0.0F;
                  }

                  if (var12 <= var20) {
                     var12 = 1.0F;
                     break label140;
                  }

                  var12 = i;
                  var20 = a;
               }

               var12 /= var20;
            }

            float var8 = var12;
            Q = P2 + (H - P2) * (H > P2 ? z : v).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      label117: {
         float var22;
         label150: {
            float var10 = var12;
            var12 = S;
            var22 = r - S;
            if (var0 >= 0L) {
               var12 = S + var22 * var10;
               if (var4 != 0) {
                  break label117;
               }

               S = var12;
               var12 = O;
               var22 = (e - O) * var10;
               if (var0 < 1L) {
                  break label150;
               }

               O += var22;
               var12 = c;
               var22 = (K - c) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
            }

            c = var12 + var22;
            if (!x) {
               var12 = 1.0F;
               break label117;
            }

            var12 = 1.0F;
            var22 = (float)Math.exp((double)(-var7) * 6.0);
         }

         var12 -= var22;
      }

      byte var24;
      label105: {
         label104: {
            label152: {
               label153: {
                  float var9 = var12;
                  var12 = PJ;
                  float var23 = (J - PJ) * var9;
                  if (var0 >= 0L) {
                     PJ += var23;
                     E = E + (PO - E) * var9;
                     var18 = 1;
                     if (var4 != 0) {
                        break label104;
                     }

                     x = true;
                     var12 = L;
                     if (var0 <= 1L) {
                        break label153;
                     }

                     var23 = 0.0F;
                  }

                  if (!(var12 >= var23)) {
                     break label152;
                  }

                  L += var7;
                  var12 = L;
               }

               float var27;
               var18 = (var27 = var12 - M) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
               var24 = var4;
               if (var0 < 1L) {
                  break label105;
               }

               if (var4 != 0) {
                  break label104;
               }

               if (var18 >= 0) {
                  L = -1.0F;
               }
            }

            var18 = ((y) ? 1 : 0);
         }

         var24 = var4;
      }

      label84: {
         label156: {
            if (var24 == 0) {
               if (var18 != 0) {
                  return;
               }

               var12 = Q;
               var24 = var4;
               if (var0 < 0L) {
                  break label84;
               }

               if (var4 != 0) {
                  break label156;
               }

               float var28;
               var18 = (var28 = Q - 5.0E-4F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
            }

            if (var18 > 0) {
               return;
            }

            var12 = i;
         }

         var24 = var4;
      }

      if (var24 == 0) {
         if (!(var12 >= a)) {
            return;
         }

         var12 = X;
      }

      if (var12 < 0.0F) {
         w(var2);
      }
   }

   private static void w(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = Pr;
      label21:
      if (!var2) {
         if (Pr != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(Pr);
            }
         }

         var10000 = Pr;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      Pr = null;
      PY = false;
   }

   static void frame(float var0, float var1) {
      J = var0;
      PO = var1;
   }

   static void drag(float var0, float var1) {
      r -= var0 * 0.32F;
      e = class_3532.method_15363(e + var1 * 0.24F, -28.0F - W, 62.0F - W);
      L = -1.0F;
   }

   static void zoom(double var0) {
      K = class_3532.method_15363(K * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      r = (float)Math.round(r / 360.0F) * 360.0F;
      e = 0.0F;
      K = 1.0F;
      L = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(r)) > 0.5F || Math.abs(e) > 0.5F || Math.abs(K - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      e = class_3532.method_15363(var0, -28.0F - W, 62.0F - W);
      K = class_3532.method_15363(var1, 0.55F, 1.9F);
      L = -1.0F;
   }

   static void turntable(float var0) {
      r = S = class_3532.method_15393(S);
      L = 0.0F;
      M = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return L >= 0.0F;
   }

   static void hold(float var0) {
      X = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (X < 0.0F) {
         P2 = Q;
         i = 0.0F;
         a = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 72640323947198L;
      int var3 = (int)((var1 ^ 117297718299561L) >>> 32);
      long var4 = (var1 ^ 117297718299561L) << 32 >>> 32;
      if (!PY) {
         return var0;
      } else {
         m = var0;
         return class_3532.method_16439(R(var3, Q, var4), var0, I());
      }
   }

   private static float I() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, p);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (PY && var0 == var1.field_1724 && g) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = j[0] - var2.field_1352;
         double var5 = j[1] - var2.field_1351;
         double var7 = j[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 54706012798401L;
      long var8 = var6 ^ 94584346173744L;
      long var10 = var6 ^ 1028049394088L;
      long var12 = var6 ^ 20501095659558L;
      long var14 = var6 ^ 138616928723919L;
      class_310 var16 = class_310.method_1551();
      if (!PY) {
         return false;
      } else if (var0 != var16.field_1773.method_19418()) {
         return false;
      } else if (var16.field_1724 != null && var2 == var16.field_1724 && var1 == var16.field_1687) {
         S(var14);
         if (!PY) {
            return false;
         } else {
            class_746 var17 = var16.field_1724;
            float var18 = Q;
            class_243 var19 = var17.method_30950(var3);
            float var20 = var17.method_17682() * MixinListener_Y1.bodyHeight(var17);
            class_243 var21 = var19.method_1031(0.0, (double)var20 * 0.53, 0.0);
            float var22 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(i((var18 - 0.72F) / 0.28F, var8));
            float var23 = L >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(L / M) : 0.0F;
            float var24 = V + t + (S + var23) * var22;
            float var25 = W + O * var22;
            float var26 = (float)((double)(var20 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * c;
            class_243 var27 = class_243.method_1030(var25, var24 + 180.0F);
            class_243 var28 = var27.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var29 = var28.method_1036(var27);
            double var30 = Math.tan(Math.toRadians(23.0));
            double var32 = var30 * r(var16);
            class_243 var34 = var21.method_1020(var27.method_1021((double)var26))
               .method_1020(var28.method_1021((double)(PJ * var26) * var32))
               .method_1020(var29.method_1021((double)(E * var26) * var30));
            float var35 = b(var1, var10, var17, var21, var34);
            p = var35 < p ? var35 : p + (var35 - p) * (1.0F - (float)Math.exp((double)(-A) * 4.0));
            float var36 = Math.max(0.42F, p);
            class_243 var37 = var21.method_1020(var27.method_1021((double)(var26 * var36)))
               .method_1020(var28.method_1021((double)(PJ * var26) * var32))
               .method_1020(var29.method_1021((double)(E * var26) * var30));
            if (var36 > p + 0.001F || p < 0.999F) {
               float var38 = b(var1, var10, var17, var21, var37);
               if (var38 < 1.0F) {
                  var37 = var21.method_1019(var37.method_1020(var21).method_1021((double)var38));
               }
            }

            float var55 = (S + var23) * var22;
            if (q) {
               class_243 var56 = var19.method_1019(P).method_1020(var21);
               class_243 var57 = var37.method_1020(var21);
               double var58 = Math.atan2(var56.field_1350, var56.field_1352);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = class_3532.method_15338(Math.toDegrees(var59 - var58)) * (float) (Math.PI / 180.0);
               double var61 = var58 + var60 * (double)var18;
               double var62 = class_3532.method_16436((double)var18, var56.method_37267(), var57.method_37267());
               class_243 var63 = var21.method_1031(
                  Math.cos(var61) * var62, class_3532.method_16436((double)var18, var56.field_1351, var57.field_1351), Math.sin(var61) * var62
               );
               float var64 = b(var1, var10, var17, var21, var63);
               if (var64 < 1.0F) {
                  var63 = var21.method_1019(var63.method_1020(var21).method_1021((double)var64));
               }

               return n(var63, T + (class_3532.method_15393(V + t + 180.0F - T) + var55) * var18, class_3532.method_16439(var18, I, var25), var4, var5);
            } else {
               class_243 var39 = var17.method_5836(var3);
               float var40 = var17.method_5705(var3);
               float var41 = var17.method_5695(var3);
               class_243 var42 = class_243.method_1030(0.0F, var40);
               double var43 = var37.method_1022(var39);
               class_243 var45 = var39.method_1019(var42.method_1021(var43 * 0.42)).method_1031(0.0, var43 * 0.06, 0.0);
               class_243 var46 = var37.method_1020(var21);
               class_243 var47 = var37.method_1020(var46.method_1027() < 1.0E-6 ? class_243.field_1353 : var46.method_1029().method_1021(var43 * 0.15));
               if (!R && y) {
                  R = true;
                  U = V(var1, var17, var12, var39, var45, var47, var37);
               }

               if (U) {
                  var45 = var21.method_1019(var46.method_1021(0.35));
                  var47 = var21.method_1019(var46.method_1021(0.7));
               }

               float var48 = 1.0F - (float)Math.pow((double)(1.0F - var18), 2.2);
               class_243 var49 = Y(var39, var45, var47, var37, var48);
               float var50 = b(var1, var10, var17, var21, var49);
               if (var50 < 1.0F) {
                  var49 = var21.method_1019(var49.method_1020(var21).method_1021((double)var50));
               }

               float var51 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(i((var18 - 0.02F) / 0.86F, var8));
               float var52 = class_3532.method_15393(V + t + 180.0F - var40);
               if (var52 > 0.0F) {
                  var52 -= 360.0F;
               }

               float var53 = var40 + (var52 + var55) * var51;
               float var54 = class_3532.method_16439(var51, var41, var25);
               return n(var49, var53, var54, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean n(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      j[0] = var0.field_1352;
      j[1] = var0.field_1351;
      j[2] = var0.field_1350;
      f = var1;
      b = var2;
      g = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean V(class_1937 var0, class_1297 var1, long var2, class_243 var4, class_243 var5, class_243 var6, class_243 var7) {
      class_243 var9 = var4;
      boolean var8 = false;
      int var10 = 1;

      while (var10 <= (int)bb) {
         class_243 var11 = Y(var4, var5, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var10 / 12.0F), 2.2));
         boolean var10000 = var8;
         if (var2 > 1L) {
            if (!var8) {
               if (var0.method_17742(new class_3959(var9, var11, class_3960.field_23142, class_242.field_1348, var1)).method_17783() != class_240.field_1333) {
                  return true;
               }

               var9 = var11;
               var10++;
            }

            var10000 = var8;
         }

         if (var10000) {
            break;
         }
      }

      return false;
   }

   private static float R(int var0, float var1, long var2) {
      long var4 = (long)var0 << 32 | var2 << 32 >>> 32;
      long var6 = var4 ^ 87383161626086L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(i(var1 * 1.15F, var6));
   }

   private static void b(long var0, class_1937 var2, class_746 var3) {
      float[] var35 = null;
      float var37 = 0.0F;
      long var4 = var0 ^ 55360784143789L;
      class_310 var7 = class_310.method_1551();
      float var8 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var9 = var3.method_73189().method_1031(0.0, (double)var8 * 0.53, 0.0);
      float var10 = (float)((double)(var8 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var11 = Math.tan(Math.toRadians(23.0));
      double var13 = var11 * r(var7);
      float[][] var15 = new float[Y.length][w.length];
      byte var6 = 0;
      int var16 = 0;

      byte var10000;
      while (true) {
         if (var16 < Y.length) {
            var10000 = 0;
            if (var6 != 0) {
               break;
            }

            int var17 = 0;

            label182: {
               while (true) {
                  if (var17 < w.length) {
                     var10000 = var6;
                     if (var0 < 0L) {
                        break label182;
                     }

                     if (var6 != 0) {
                        break;
                     }

                     class_243 var18 = l(var9, var3.method_36454() + w[var17], Y[var16], var10 * 1.1F, var13, var11);
                     var15[var16][var17] = b(var2, var4, var3, var9, var18);
                     var17++;
                     if (var6 == 0) {
                        continue;
                     }
                  }

                  if (var0 >= 1L) {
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

      int var10001;
      label205: {
         label164: {
            int var20;
            label163: {
               label162:
               while (var26 < var24) {
                  float var31 = var22[var26];

                  label160:
                  while (true) {
                     float var19 = var31;

                     label157:
                     while (true) {
                        var10000 = (byte)0;
                        if (var6 != 0) {
                           break label164;
                        }

                        var20 = 0;

                        while (true) {
                           if (var20 < Y.length) {
                              var10000 = var6;
                              if (var0 < 0L) {
                                 break label157;
                              }

                              if (var6 != 0) {
                                 break;
                              }

                              int var21 = 0;

                              while (var21 < w.length) {
                                 var31 = w[var21];
                                 if (var6 != 0) {
                                    continue label160;
                                 }

                                 var31 = Math.abs(var31);
                                 if (var0 <= 1L) {
                                    continue label160;
                                 }

                                 label146: {
                                    label199: {
                                       if (var6 == 0) {
                                          float var39;
                                          var10000 = (byte)((var39 = var31 - 90.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1));
                                          if (var0 < 1L) {
                                             break label146;
                                          }

                                          if (var10000 > 0) {
                                             break label199;
                                          }

                                          var35 = var15[var20];
                                          var10001 = var6;
                                          if (var0 < 0L) {
                                             break label205;
                                          }

                                          if (var6 != 0) {
                                             break label163;
                                          }

                                          var31 = var35[var21];
                                       }

                                       float var40;
                                       var10000 = (byte)((var40 = var31 - var19) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1));
                                       if (var0 <= 0L) {
                                          break label146;
                                       }

                                       if (var10000 >= 0) {
                                          t = w[var21];
                                          var35 = Y;
                                          break label163;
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
                              if (var0 <= 1L) {
                                 continue label157;
                              }

                              if (var6 == 0) {
                                 continue;
                              }
                           }

                           if (var0 > 0L) {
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
                     break label162;
                  }
               }

               var10000 = (byte)0;
               break label164;
            }

            var10001 = var20;
            break label205;
         }

         var16 = var10000;
         var24 = 0;
         var26 = 0;

         label99:
         while (true) {
            if (var26 < Y.length) {
               int var36 = var6;
               if (var0 >= 1L) {
                  if (var6 != 0) {
                     return;
                  }

                  var36 = 0;
               }

               int var28 = var36;

               while (var28 < w.length) {
                  var37 = var15[var26][var28];
                  if (var6 != 0) {
                     break label99;
                  }

                  label91: {
                     float var41;
                     var36 = (var41 = var37 - (var15[var16][var24] + 0.05F)) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                     if (var6 == 0) {
                        if (var36 <= 0) {
                           break label91;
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
               if (var0 <= 0L) {
                  return;
               }

               if (var6 == 0) {
                  continue;
               }
            }

            var37 = w[var24];
            if (var0 > 1L) {
               t = var37;
               var37 = Y[var16];
            }
            break;
         }

         W = var37;
         return;
      }

      W = var35[var10001];
   }

   private static class_243 l(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(PJ * var3) * var4))
         .method_1020(var10.method_1021((double)(E * var3) * var6));
   }
   private static float b(class_1937 var0, long var1, class_1297 var3, class_243 var4, class_243 var5) {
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
            if (var1 > 1L) {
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
            if (var1 > 0L) {
               return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var1 > 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var1 >= 0L) {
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

               var10000 = var1 > 1L ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0)) : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var4.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var3));
            if (var1 >= 0L) {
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
         } while (var1 <= 0L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double r(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 Y(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static AssetListener_U F(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float i(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, V, PY, y, Q, t, S, O, c, p, j[0], j[1], j[2], f, b, PJ, E, m);
   }
   static {
      _vf_static: {
      char[] var10001 = "lUk0\u00006x$\u0005nyDs3mUo0\u00006xy\u0018(\"\u0005x)oP(p\u0017:}zU|=D3s9R$u\u0017\u007f9o\u0014-{Tpq*[z7\rb}/\u001a93K3s;R$u\u001ey2g\u0014-{Vpq*Fg:\t6x$\u0006nyDw)*\u0011&g\u00026x$\u0006nuA8ol\u0014q4\u00136x$\u0005nu\u0014\u007f)i\\(pJ';&\u0014n'\u0005{8*\u0011&g\u00029x$\u0006nyDq<gQ(3\u000b`}/\u001a93"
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
               var10006 = 10;
               break;
            case 1:
               var10006 = 52;
               break;
            case 2:
               var10006 = 8;
               break;
            case 3:
               var10006 = 85;
               break;
            case 4:
               var10006 = 100;
               break;
            case 5:
               var10006 = 22;
               break;
            default:
               var10006 = 93;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 92814911672615L;
            long var20 = 1604296025186963755L ^ var3;
            byte var13 = -1;
            bb = var20;
            w = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            Y = new float[]{6.0F, 24.0F, 42.0F};
            z = F(0.42F, 0.0F, 0.12F, 1.0F);
            v = F(0.45F, 0.0F, 0.25F, 1.0F);
            a = 1.0F;
            X = -1.0F;
            P = class_243.field_1353;
            t = 27.0F;
            W = 6.0F;
            PJ = -0.3F;
            E = 0.08F;
            J = -0.3F;
            PO = 0.08F;
            m = 70.0F;
            c = 1.0F;
            K = 1.0F;
            L = -1.0F;
            M = 1.0F;
            p = 1.0F;
            j = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 10;
               break;
            case 1:
               var10006 = 52;
               break;
            case 2:
               var10006 = 8;
               break;
            case 3:
               var10006 = 85;
               break;
            case 4:
               var10006 = 100;
               break;
            case 5:
               var10006 = 22;
               break;
            default:
               var10006 = 93;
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
                  var10006 = 10;
                  break;
               case 1:
                  var10006 = 52;
                  break;
               case 2:
                  var10006 = 8;
                  break;
               case 3:
                  var10006 = 85;
                  break;
               case 4:
                  var10006 = 100;
                  break;
               case 5:
                  var10006 = 22;
                  break;
               default:
                  var10006 = 93;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 92814911672615L;
               long var19 = 1604296025186963755L ^ var0;
               byte var11 = -1;
               bb = var19;
               w = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               Y = new float[]{6.0F, 24.0F, 42.0F};
               z = F(0.42F, 0.0F, 0.12F, 1.0F);
               v = F(0.45F, 0.0F, 0.25F, 1.0F);
               a = 1.0F;
               X = -1.0F;
               P = class_243.field_1353;
               t = 27.0F;
               W = 6.0F;
               PJ = -0.3F;
               E = 0.08F;
               J = -0.3F;
               PO = 0.08F;
               m = 70.0F;
               c = 1.0F;
               K = 1.0F;
               L = -1.0F;
               M = 1.0F;
               p = 1.0F;
               j = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 10;
                  break;
               case 1:
                  var10006 = 52;
                  break;
               case 2:
                  var10006 = 8;
                  break;
               case 3:
                  var10006 = 85;
                  break;
               case 4:
                  var10006 = 100;
                  break;
               case 5:
                  var10006 = 22;
                  break;
               default:
                  var10006 = 93;
            }
         }
      }
   
      }
   }
}
