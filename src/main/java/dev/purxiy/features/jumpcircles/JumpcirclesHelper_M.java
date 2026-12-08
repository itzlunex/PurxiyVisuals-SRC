package dev.purxiy.features.jumpcircles;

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

public final class JumpcirclesHelper_M {
   private static final float V = 1.55F;
   private static final float W = 1.1F;
   static final float N = 46.0F;
   private static final float h = 0.47F;
   private static final float n = 27.0F;
   private static final float o = 6.0F;
   private static final float[] v;
   private static final float[] s;
   private static final double F = 0.9;
   private static final double k = 0.7;
   private static final double E = 0.2;
   private static final float P = 0.42F;
   private static final float H = 0.5F;
   private static final float u = 0.55F;
   private static final float A = 1.9F;
   private static final float g = -28.0F;
   private static final float t = 62.0F;
   private static final dev.purxiy.core.asset.AssetListener_U G;
   private static final dev.purxiy.core.asset.AssetListener_U a;
   private static boolean J;
   private static boolean L;
   @Nullable
   private static class_5498 l;
   private static float y;
   private static float I;
   private static float U;
   private static float w;
   private static float bT;
   private static long j;
   private static float Q;
   private static float Z;
   private static boolean p;
   private static boolean X;
   private static boolean i;
   private static class_243 D;
   private static float e;
   private static float b;
   private static float x;
   private static float bj;
   private static float S;
   private static float Y;
   private static float f;
   private static float b9;
   private static float bM;
   private static boolean z;
   private static float c;
   private static float R;
   private static float C;
   private static float O;
   private static float d;
   private static float b6;
   private static float bE;
   private static float r;
   private static float m;
   private static float T;
   private static final double[] K;
   private static float q;
   private static float M;
   private static boolean B;
   private static final String ab;
   private static final long bb;

   private JumpcirclesHelper_M() {
   }

   public static boolean active() {
      return L;
   }

   public static float progress() {
      return y;
   }

   public static boolean settled() {
      return L && J && y >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(K[0], K[1], K[2]);
   }

   static void open() {
      long var0 = 49243897049592L;
      int var2 = (int)((var0 ^ 10686103118787L) >>> 32);
      long var3 = (var0 ^ 10686103118787L) << 32 >>> 32;
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      if (var6 != null && var5.field_1687 != null) {
         if (!L) {
            l = var5.field_1690.method_31044();
            class_4184 var7 = var5.field_1773.method_19418();
            float var8 = var5.method_61966().method_60637(false);
            D = var7.method_71156().method_1020(var6.method_30950(var8));
            e = var7.method_19330();
            b = var7.method_19329();
            p = !l.method_31034() && D.method_37267() > 1.0;
            i = false;
            var5.field_1690.method_31043(class_5498.field_26665);
            L = true;
            y = 0.0F;
            x = var6.method_36454();
            var6.method_5636(x);
            var6.field_6220 = x;
            var6.method_5847(x);
            var6.field_6259 = x;
            B(var2, var5.field_1687, var6, var3);
            O = 0.0F;
            R = 0.0F;
            d = 0.0F;
            C = 0.0F;
            bE = 1.0F;
            b6 = 1.0F;
            r = -1.0F;
            T = 1.0F;
            z = false;
            j = 0L;
         }

         J = true;
         t(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (L) {
         if (J) {
            R = class_3532.method_15393(R);
            O = class_3532.method_15393(O);
            r = -1.0F;
         }

         J = false;
         t(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (L && !J && !(Z >= 0.0F)) {
         float var0 = bT - w;
         float var1 = 0.3F * Math.max(0.35F, y);
         if (var0 > var1) {
            I = y;
            U = 0.0F;
            w = 0.0F;
            bT = var1;
         }
      }
   }

   static void reset() {
      if (L) {
         class_310 var0 = class_310.method_1551();
         if (l != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(l);
         }

         l = null;
         L = false;
         J = false;
         y = 0.0F;
         Z = -1.0F;
      }
   }

   private static void t(float var0, float var1) {
      I = y;
      U = var0;
      w = 0.0F;
      float var2 = Math.abs(var0 - y);
      bT = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void S(long var0) {
      int var17 = 0;
      float var21 = 0.0F;
      long var2;
      byte var4;
      float var7;
      float var12;
      label144: {
         label148: {
            label142: {
               label149: {
                  var2 = var0 ^ 76066792164342L;
                  long var5 = System.nanoTime();
                  var4 = 0;
                  var7 = j == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - j) / 1.0E9F);
                  int var10000 = var4;
                  if (var0 > 1L) {
                     j = var5;
                     if (var4 == 0) {
                        var12 = var7;
                        if (var0 >= 1L) {
                           Q = var7;
                           if (Z >= 0.0F) {
                              var12 = Z;
                              if (var0 < 1L) {
                                 break label144;
                              }

                              y = Z;
                              if (var4 == 0) {
                                 break label148;
                              }
                           }

                           var12 = bT;
                        }

                        if (var0 >= 0L) {
                           if (var4 != 0) {
                              break label149;
                           }

                           var12 = Math.min(var12, w + var7);
                        }

                        w = var12;
                     }

                     var12 = bT;
                     if (var0 < 1L) {
                        break label142;
                     }

                     float var22;
                     var10000 = (var22 = bT - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                  }

                  if (var10000 <= 0) {
                     var12 = 1.0F;
                     break label142;
                  }

                  var12 = w;
               }

               var12 /= bT;
            }

            float var8 = var12;
            y = I + (U - I) * (U > I ? G : a).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var12;
      var12 = R + (O - R) * var10;
      label117:
      if (var0 > 1L) {
         R = var12;
         var12 = C;
         float var10001 = (d - C) * var10;
         if (var4 == 0) {
            C += var10001;
            var12 = b6;
            var10001 = bE;
            if (var0 >= 0L) {
               b6 = b6 + (bE - b6) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (!z) {
                  var12 = 1.0F;
                  break label117;
               }

               var12 = 1.0F;
               var10001 = -var7;
            }

            var10001 = (float)Math.exp((double)var10001 * 6.0);
         }

         var12 -= var10001;
      }

      byte var20;
      label108: {
         label152: {
            float var9 = var12;
            Y = Y + (b9 - Y) * var9;
            var12 = f;
            if (var0 > 0L) {
               f = f + (bM - f) * var9;
               var17 = 1;
               if (var4 != 0) {
                  break label152;
               }

               z = true;
               var12 = r;
            }

            label153: {
               if (var0 > 1L) {
                  if (!(var12 >= 0.0F)) {
                     break label153;
                  }

                  r += var7;
                  var12 = r;
               }

               float var23;
               var17 = (var23 = var12 - m) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               var20 = var4;
               if (var0 <= 0L) {
                  break label108;
               }

               if (var4 != 0) {
                  break label152;
               }

               if (var17 >= 0) {
                  r = -1.0F;
               }
            }

            var17 = ((J) ? 1 : 0);
         }

         var20 = var4;
      }

      byte var10002;
      label88: {
         label155: {
            if (var20 == 0) {
               if (var17 != 0) {
                  return;
               }

               var12 = y;
               var21 = 5.0E-4F;
               var10002 = var4;
               if (var0 < 1L) {
                  break label88;
               }

               if (var4 != 0) {
                  break label155;
               }

               float var24;
               var17 = (var24 = y - 5.0E-4F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            }

            if (var17 > 0) {
               return;
            }

            var12 = w;
            var21 = bT;
         }

         var10002 = var4;
      }

      if (var10002 == 0) {
         if (!(var12 >= var21)) {
            return;
         }

         var12 = Z;
         var21 = 0.0F;
      }

      if (var12 < var21) {
         Q(var2);
      }
   }

   private static void Q(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = l;
      label21:
      if (!var2) {
         if (l != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(l);
            }
         }

         var10000 = l;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      l = null;
      L = false;
   }

   static void frame(float var0, float var1) {
      b9 = var0;
      bM = var1;
   }

   static void drag(float var0, float var1) {
      O -= var0 * 0.32F;
      d = class_3532.method_15363(d + var1 * 0.24F, -28.0F - S, 62.0F - S);
      r = -1.0F;
   }

   static void zoom(double var0) {
      bE = class_3532.method_15363(bE * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      O = (float)Math.round(O / 360.0F) * 360.0F;
      d = 0.0F;
      bE = 1.0F;
      r = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(O)) > 0.5F || Math.abs(d) > 0.5F || Math.abs(bE - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      d = class_3532.method_15363(var0, -28.0F - S, 62.0F - S);
      bE = class_3532.method_15363(var1, 0.55F, 1.9F);
      r = -1.0F;
   }

   static void turntable(float var0) {
      O = R = class_3532.method_15393(R);
      r = 0.0F;
      m = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return r >= 0.0F;
   }

   static void hold(float var0) {
      Z = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (Z < 0.0F) {
         I = y;
         w = 0.0F;
         bT = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 115939035570300L;
      long var3 = (var1 ^ 83035880962847L) >>> 16;
      int var5 = (int)((var1 ^ 83035880962847L) << 48 >>> 48);
      if (!L) {
         return var0;
      } else {
         c = var0;
         return class_3532.method_16439(R(y, var3, (char)var5), var0, A());
      }
   }

   private static float A() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, T);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (L && var0 == var1.field_1724 && B) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = K[0] - var2.field_1352;
         double var5 = K[1] - var2.field_1351;
         double var7 = K[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 57542931714384L;
      long var8 = var6 ^ 115467583705904L;
      long var10 = var6 ^ 42235516796179L;
      long var12 = var6 ^ 52618478219811L;
      int var14 = (int)((var6 ^ 138594795543763L) >>> 48);
      long var15 = (var6 ^ 138594795543763L) << 16 >>> 16;
      class_310 var17 = class_310.method_1551();
      if (!L) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         S(var8);
         if (!L) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = y;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(n(var12, (var19 - 0.72F) / 0.28F));
            float var24 = r >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(r / m) : 0.0F;
            float var25 = x + bj + (R + var24) * var23;
            float var26 = S + C * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * b6;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * X(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(Y * var27) * var33))
               .method_1020(var30.method_1021((double)(f * var27) * var31));
            float var36 = u(var1, (char)var14, var18, var22, var35, var15);
            T = var36 < T ? var36 : T + (var36 - T) * (1.0F - (float)Math.exp((double)(-Q) * 4.0));
            float var37 = Math.max(0.42F, T);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(Y * var27) * var33))
               .method_1020(var30.method_1021((double)(f * var27) * var31));
            if (var37 > T + 0.001F || T < 0.999F) {
               float var39 = u(var1, (char)var14, var18, var22, var38, var15);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (R + var24) * var23;
            if (p) {
               class_243 var57 = var20.method_1019(D).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = u(var1, (char)var14, var18, var22, var64, var15);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return b(var64, e + (class_3532.method_15393(x + bj + 180.0F - e) + var56) * var19, class_3532.method_16439(var19, b, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!i && J) {
                  i = true;
                  X = g(var1, var18, var40, var10, var46, var48, var38);
               }

               if (X) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = N(var40, var46, var48, var38, var49);
               float var51 = u(var1, (char)var14, var18, var22, var50, var15);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(n(var12, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(x + bj + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return b(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean b(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      K[0] = var0.field_1352;
      K[1] = var0.field_1351;
      K[2] = var0.field_1350;
      q = var1;
      M = var2;
      B = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean g(class_1937 var0, class_1297 var1, class_243 var2, long var3, class_243 var5, class_243 var6, class_243 var7) {
      class_243 var9 = var2;
      boolean var8 = false;
      int var10 = 1;

      while (var10 <= (int)bb) {
         class_243 var11 = N(var2, var5, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var10 / 12.0F), 2.2));
         boolean var10000 = var8;
         if (var3 >= 0L) {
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

   private static float R(float var0, long var1, char var3) {
      long var4 = var1 << 16 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 63194379139088L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(n(var6, var0 * 1.15F));
   }

   private static void B(int var0, class_1937 var1, class_746 var2, long var3) {
      float[] var40 = null;
      float[] var42 = null;
      long var5 = (long)var0 << 32 | var3 << 32 >>> 32;
      int var7 = (int)((var5 ^ 122224804863928L) >>> 48);
      long var8 = (var5 ^ 122224804863928L) << 16 >>> 16;
      class_310 var11 = class_310.method_1551();
      float var12 = var2.method_17682() * MixinListener_Y1.bodyHeight(var2);
      class_243 var13 = var2.method_73189().method_1031(0.0, (double)var12 * 0.53, 0.0);
      float var14 = (float)((double)(var12 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var15 = Math.tan(Math.toRadians(23.0));
      byte var10 = 0;
      double var17 = var15 * X(var11);
      float[][] var19 = new float[s.length][v.length];
      int var20 = 0;

      byte var10000;
      while (true) {
         if (var20 < s.length) {
            var10000 = 0;
            if (var10 != 0) {
               break;
            }

            int var21 = 0;

            label175: {
               while (true) {
                  if (var21 < v.length) {
                     class_243 var22 = E(var13, var2.method_36454() + v[var21], s[var20], var14 * 1.1F, var17, var15);
                     var10000 = var10;
                     if (var0 < 0) {
                        break label175;
                     }

                     if (var10 != 0) {
                        break;
                     }

                     var19[var20][var21] = u(var1, (char)var7, var2, var13, var22, var8);
                     var21++;
                     if (var10 == 0) {
                        continue;
                     }
                  }

                  if (var0 >= 0) {
                     var20++;
                  }
                  break;
               }

               var10000 = var10;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var34 = new float[var10000];
      var34[0] = 0.92F;
      var34[1] = 0.5F;
      float[] var26 = var34;
      int var28 = var26.length;
      int var30 = 0;

      int var10001;
      label196: {
         while (true) {
            if (var30 < var28) {
               float var23 = var26[var30];
               var10000 = (byte)0;
               if (var10 != 0) {
                  break;
               }

               int var24 = 0;

               label152: {
                  while (true) {
                     if (var24 < s.length) {
                        var10000 = var10;
                        if (var3 <= 0L) {
                           break label152;
                        }

                        if (var10 != 0) {
                           break;
                        }

                        int var25 = 0;

                        label146: {
                           while (true) {
                              if (var25 < v.length) {
                                 var10000 = var10;
                                 if (var0 <= 0) {
                                    break label146;
                                 }

                                 if (var10 != 0) {
                                    break;
                                 }

                                 label140: {
                                    label190: {
                                       float var38 = Math.abs(v[var25]);
                                       if (var10 == 0) {
                                          float var45;
                                          var10000 = (byte)((var45 = var38 - 90.0F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
                                          if (var3 < 0L) {
                                             break label140;
                                          }

                                          if (var10000 > 0) {
                                             break label190;
                                          }

                                          var40 = var19[var24];
                                          var10001 = var25;
                                          if (var10 != 0) {
                                             break label196;
                                          }

                                          var38 = var40[var25];
                                       }

                                       float var46;
                                       var10000 = (byte)((var46 = var38 - var23) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1));
                                       if (var0 < 0) {
                                          break label140;
                                       }

                                       if (var10000 >= 0) {
                                          bj = v[var25];
                                          var40 = s;
                                          var10001 = var24;
                                          break label196;
                                       }
                                    }

                                    var25++;
                                    var10000 = var10;
                                 }

                                 if (var10000 == 0) {
                                    continue;
                                 }
                              }

                              if (var0 > 0) {
                                 var24++;
                              }
                              break;
                           }

                           var10000 = var10;
                        }

                        if (var10000 == 0) {
                           continue;
                        }
                     }

                     if (var3 >= 1L) {
                        var30++;
                     }
                     break;
                  }

                  var10000 = var10;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            var10000 = (byte)0;
            break;
         }

         var20 = var10000;
         var28 = 0;
         var30 = 0;

         label104: {
            label103:
            while (true) {
               if (var30 < s.length) {
                  int var41 = var10;
                  if (var0 > 0) {
                     if (var10 != 0) {
                        return;
                     }

                     var41 = 0;
                  }

                  int var32 = var41;

                  while (var32 < v.length) {
                     var42 = var19[var30];
                     var10001 = var10;
                     if (var0 <= 0) {
                        break label104;
                     }

                     if (var10 != 0) {
                        break label103;
                     }

                     label95: {
                        float var47;
                        var41 = (var47 = var42[var32] - (var19[var20][var28] + 0.05F)) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                        if (var10 == 0) {
                           if (var41 <= 0) {
                              break label95;
                           }

                           var20 = var30;
                           var41 = var32;
                        }

                        var28 = var41;
                     }

                     var32++;
                     if (var10 != 0) {
                        break;
                     }
                  }

                  if (var3 < 0L) {
                     return;
                  }

                  var30++;
                  if (var10 == 0) {
                     continue;
                  }
               }

               var42 = v;
               if (var0 >= 0) {
                  bj = v[var28];
                  var42 = s;
               }
               break;
            }

            var10001 = var20;
         }

         S = var42[var10001];
         return;
      }

      S = var40[var10001];
   }

   private static class_243 E(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(Y * var3) * var4))
         .method_1020(var10.method_1021((double)(f * var3) * var6));
   }
   private static float u(class_1937 var0, char var1, class_1297 var2, class_243 var3, class_243 var4, long var5) {
      class_243 var10 = var4.method_1020(var3);
      double var11 = var10.method_1033();
      byte var9 = 0;
      double var10000 = var11;
      if (var9 == 0) {
         if (var11 < 1.0E-4) {
            return 1.0F;
         }

         var10000 = var11;
      }

      double var13 = var10000;
      int var15 = 0;

      while (true) {
         label114:
         if (var15 < 5) {
            int var25 = var15;
            byte var10001 = var9;
            if (var1 >= 0) {
               if (var9 == 0) {
                  if (var15 == 1) {
                     var10000 = 0.1;
                     break label114;
                  }

                  var25 = var15;
               }

               var10001 = 2;
            }

            var10000 = var25 == var10001 ? -0.1 : 0.0;
         } else {
            if (var1 >= 0) {
               return (float)Math.clamp(var13 / var11, Math.min(1.0, 0.7 / var11), 1.0);
            }

            var10000 = 0.0;
         }

         while (true) {
            double var16;
            double var18;
            label122: {
               var16 = var10000;
               var18 = var5 >= 0L ? (var9 == 0 ? (var15 == 3 ? 0.1 : (var15 == 4 ? -0.1 : 0.0)) : (var15 == 4 ? -0.1 : 0.0)) : (var15 == var9 ? -0.1 : 0.0);
               int var27 = var15;
               byte var30 = var9;
               if (var1 >= 0) {
                  if (var9 == 0) {
                     if (var15 == 1) {
                        var10000 = 0.1;
                        break label122;
                     }

                     var27 = var15;
                     var30 = var9;
                  } else {
                     var30 = var9;
                  }
               }

               var10000 = var1 >= 0 ? (var30 == 0 ? (var27 == 2 ? 0.1 : (var15 == 3 ? -0.1 : 0.0)) : (var27 == 3 ? -0.1 : 0.0)) : (var27 == var30 ? -0.1 : 0.0);
            }

            double var20 = var10000;
            byte var29 = var9;
            class_243 var22 = var3.method_1031(var16, var18, var20);
            class_243 var23 = var4.method_1031(var16, var18, var20);
            class_3965 var24 = var0.method_17742(new class_3959(var22, var23, class_3960.field_23142, class_242.field_1348, var2));
            if (var1 >= 0) {
               if (var9 == 0) {
                  if (var24.method_17783() != class_240.field_1333) {
                     var13 = Math.min(var13, var24.method_17784().method_1022(var22) - 0.2);
                  }

                  var15++;
               }

               var29 = var9;
            }

            if (var29 == 0) {
               break;
            }

            if (var1 >= 0) {
               return (float)Math.clamp(var13 / var11, Math.min(1.0, 0.7 / var11), 1.0);
            }

            var10000 = 0.0;
         }
      }
   }

   private static double X(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 N(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static dev.purxiy.core.asset.AssetListener_U u(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float n(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, x, L, J, y, bj, R, C, b6, T, K[0], K[1], K[2], q, M, Y, f, c);
   }
   static {
      _vf_static: {
      char[] var10001 = "}vt{w\u0016d5&q23S/|vp{w\u0016dh;7irX5~s7;`\u001aakvcv3\u0013o(q;>`_%~720#Pm;xe|zBa>9&x<\u0013o*q;>iY.v720!Pm;exq~\u0016d5%q23W5;29,u\u0016d5%q>6\u0018s}7n\u007fd\u0016d5&q>c_5x\u007f7;=\u0007'77qlr[$;29,u\u0019d5%q23Q vr7x|@a>9&x"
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
               var10006 = 23;
               break;
            case 2:
               var10006 = 23;
               break;
            case 3:
               var10006 = 30;
               break;
            case 4:
               var10006 = 19;
               break;
            case 5:
               var10006 = 54;
               break;
            default:
               var10006 = 65;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 112766581053775L;
            long var20 = -505559691959363261L ^ var3;
            byte var13 = -1;
            bb = var20;
            v = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            s = new float[]{6.0F, 24.0F, 42.0F};
            G = u(0.42F, 0.0F, 0.12F, 1.0F);
            a = u(0.45F, 0.0F, 0.25F, 1.0F);
            bT = 1.0F;
            Z = -1.0F;
            D = class_243.field_1353;
            bj = 27.0F;
            S = 6.0F;
            Y = -0.3F;
            f = 0.08F;
            b9 = -0.3F;
            bM = 0.08F;
            c = 70.0F;
            b6 = 1.0F;
            bE = 1.0F;
            r = -1.0F;
            m = 1.0F;
            T = 1.0F;
            K = new double[3];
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
               var10006 = 23;
               break;
            case 2:
               var10006 = 23;
               break;
            case 3:
               var10006 = 30;
               break;
            case 4:
               var10006 = 19;
               break;
            case 5:
               var10006 = 54;
               break;
            default:
               var10006 = 65;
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
                  var10006 = 23;
                  break;
               case 2:
                  var10006 = 23;
                  break;
               case 3:
                  var10006 = 30;
                  break;
               case 4:
                  var10006 = 19;
                  break;
               case 5:
                  var10006 = 54;
                  break;
               default:
                  var10006 = 65;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 112766581053775L;
               long var19 = -505559691959363261L ^ var0;
               byte var11 = -1;
               bb = var19;
               v = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               s = new float[]{6.0F, 24.0F, 42.0F};
               G = u(0.42F, 0.0F, 0.12F, 1.0F);
               a = u(0.45F, 0.0F, 0.25F, 1.0F);
               bT = 1.0F;
               Z = -1.0F;
               D = class_243.field_1353;
               bj = 27.0F;
               S = 6.0F;
               Y = -0.3F;
               f = 0.08F;
               b9 = -0.3F;
               bM = 0.08F;
               c = 70.0F;
               b6 = 1.0F;
               bE = 1.0F;
               r = -1.0F;
               m = 1.0F;
               T = 1.0F;
               K = new double[3];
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
                  var10006 = 23;
                  break;
               case 2:
                  var10006 = 23;
                  break;
               case 3:
                  var10006 = 30;
                  break;
               case 4:
                  var10006 = 19;
                  break;
               case 5:
                  var10006 = 54;
                  break;
               default:
                  var10006 = 65;
            }
         }
      }
   
      }
   }
}
