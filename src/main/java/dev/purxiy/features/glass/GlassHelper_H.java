package dev.purxiy.features.glass;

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

public final class GlassHelper_H {
   private static final float U = 1.55F;
   private static final float K = 1.1F;
   static final float E = 46.0F;
   private static final float k = 0.47F;
   private static final float W = 27.0F;
   private static final float S = 6.0F;
   private static final float[] I;
   private static final float[] X;
   private static final double O = 0.9;
   private static final double V = 0.7;
   private static final double l = 0.2;
   private static final float r = 0.42F;
   private static final float x = 0.5F;
   private static final float m = 0.55F;
   private static final float q = 1.9F;
   private static final float J = -28.0F;
   private static final float a = 62.0F;
   private static final AssetListener_U Q;
   private static final AssetListener_U v;
   private static boolean e;
   private static boolean H;
   @Nullable
   private static class_5498 t;
   private static float F;
   private static float Y;
   private static float u;
   private static float mu;
   private static float n;
   private static long g;
   private static float M;
   private static float R;
   private static boolean p;
   private static boolean Z;
   private static boolean h;
   private static class_243 c;
   private static float o;
   private static float d;
   private static float j;
   private static float mM;
   private static float D;
   private static float P;
   private static float mC;
   private static float mG;
   private static float f;
   private static boolean N;
   private static float w;
   private static float T;
   private static float s;
   private static float mj;
   private static float b;
   private static float z;
   private static float C;
   private static float y;
   private static float B;
   private static float i;
   private static final double[] L;
   private static float mD;
   private static float A;
   private static boolean G;
   private static final String ab;
   private static final long bb;

   private GlassHelper_H() {
   }

   public static boolean active() {
      return H;
   }

   public static float progress() {
      return F;
   }

   public static boolean settled() {
      return H && e && F >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(L[0], L[1], L[2]);
   }

   static void open() {
      long var0 = 62548131145271L;
      long var10001 = var0 ^ 39165909524594L;
      int var2 = (int)((var0 ^ 39165909524594L) >>> 48);
      int var3 = (int)((var0 ^ 39165909524594L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      if (var6 != null && var5.field_1687 != null) {
         if (!H) {
            t = var5.field_1690.method_31044();
            class_4184 var7 = var5.field_1773.method_19418();
            float var8 = var5.method_61966().method_60637(false);
            c = var7.method_71156().method_1020(var6.method_30950(var8));
            o = var7.method_19330();
            d = var7.method_19329();
            p = !t.method_31034() && c.method_37267() > 1.0;
            h = false;
            var5.field_1690.method_31043(class_5498.field_26665);
            H = true;
            F = 0.0F;
            j = var6.method_36454();
            var6.method_5636(j);
            var6.field_6220 = j;
            var6.method_5847(j);
            var6.field_6259 = j;
            i((char)var2, var3, var5.field_1687, var6, (char)var4);
            mj = 0.0F;
            T = 0.0F;
            b = 0.0F;
            s = 0.0F;
            C = 1.0F;
            z = 1.0F;
            y = -1.0F;
            i = 1.0F;
            N = false;
            g = 0L;
         }

         e = true;
         M(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (H) {
         if (e) {
            T = class_3532.method_15393(T);
            mj = class_3532.method_15393(mj);
            y = -1.0F;
         }

         e = false;
         M(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (H && !e && !(R >= 0.0F)) {
         float var0 = n - mu;
         float var1 = 0.3F * Math.max(0.35F, F);
         if (var0 > var1) {
            Y = F;
            u = 0.0F;
            mu = 0.0F;
            n = var1;
         }
      }
   }

   static void reset() {
      if (H) {
         class_310 var0 = class_310.method_1551();
         if (t != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(t);
         }

         t = null;
         H = false;
         e = false;
         F = 0.0F;
         R = -1.0F;
      }
   }

   private static void M(float var0, float var1) {
      Y = F;
      u = var0;
      mu = 0.0F;
      float var2 = Math.abs(var0 - F);
      n = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void G(long var0) {
      int var18 = 0;
      int var2;
      int var3;
      int var4;
      byte var5;
      float var8;
      float var13;
      label153: {
         label157: {
            label151: {
               float var21;
               label150: {
                  label158: {
                     long var10001 = var0 ^ 94973550448453L;
                     var2 = (int)((var0 ^ 94973550448453L) >>> 32);
                     var3 = (int)((var0 ^ 94973550448453L) << 32 >>> 48);
                     var4 = (int)(var10001 << 48 >>> 48);
                     long var6 = System.nanoTime();
                     var5 = 0;
                     var8 = g == 0L ? 0.0F : Math.min(0.1F, (float)(var6 - g) / 1.0E9F);
                     int var10000 = var5;
                     if (var0 > 1L) {
                        if (var5 == 0) {
                           g = var6;
                           var13 = var8;
                           if (var0 > 0L) {
                              M = var8;
                              if (R >= 0.0F) {
                                 var13 = R;
                                 if (var0 < 0L) {
                                    break label153;
                                 }

                                 F = R;
                                 if (var5 == 0) {
                                    break label157;
                                 }
                              }

                              var13 = n;
                           }

                           if (var0 >= 1L) {
                              var21 = mu + var8;
                              if (var5 != 0) {
                                 break label150;
                              }

                              var13 = Math.min(var13, var21);
                           }

                           mu = var13;
                        }

                        var13 = n;
                        if (var0 < 0L) {
                           break label158;
                        }

                        float var27;
                        var10000 = (var27 = n - 0.0F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                     }

                     if (var10000 <= 0) {
                        var13 = 1.0F;
                        break label151;
                     }

                     var13 = mu;
                  }

                  var21 = n;
               }

               var13 /= var21;
            }

            float var9 = var13;
            F = Y + (u - Y) * (u > Y ? Q : v).apply(var9);
         }

         var13 = 1.0F - (float)Math.exp((double)(-var8) * 9.0);
      }

      float var11 = var13;
      var13 = T;
      label124:
      if (var0 > 0L) {
         T = T + (mj - T) * var11;
         var13 = s;
         float var22 = b - s;
         if (var5 == 0) {
            s += var22 * var11;
            var13 = z;
            var22 = C;
            if (var0 > 1L) {
               z = z + (C - z) * (1.0F - (float)Math.exp((double)(-var8) * 7.0));
               if (!N) {
                  var13 = 1.0F;
                  break label124;
               }

               var13 = 1.0F;
               var22 = -var8;
            }

            var22 = (float)Math.exp((double)var22 * 6.0);
         }

         var13 -= var22;
      }

      byte var25;
      label115: {
         label114: {
            label161: {
               label162: {
                  float var10 = var13;
                  var13 = P;
                  float var24 = mG;
                  if (var0 > 1L) {
                     P = P + (mG - P) * var10;
                     mC = mC + (f - mC) * var10;
                     var18 = 1;
                     if (var5 != 0) {
                        break label114;
                     }

                     N = true;
                     var13 = y;
                     if (var0 < 0L) {
                        break label162;
                     }

                     var24 = 0.0F;
                  }

                  if (!(var13 >= var24)) {
                     break label161;
                  }

                  y += var8;
                  var13 = y;
               }

               float var28;
               var18 = (var28 = var13 - B) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
               var25 = var5;
               if (var0 <= 1L) {
                  break label115;
               }

               if (var5 != 0) {
                  break label114;
               }

               if (var18 >= 0) {
                  y = -1.0F;
               }
            }

            var18 = ((e) ? 1 : 0);
         }

         var25 = var5;
      }

      label94: {
         label165: {
            if (var25 == 0) {
               if (var18 != 0) {
                  return;
               }

               var13 = F;
               var25 = var5;
               if (var0 <= 1L) {
                  break label94;
               }

               if (var5 != 0) {
                  break label165;
               }

               float var29;
               var18 = (var29 = F - 5.0E-4F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
            }

            if (var18 > 0) {
               return;
            }

            var13 = mu;
         }

         var25 = var5;
      }

      if (var25 == 0) {
         if (!(var13 >= n)) {
            return;
         }

         var13 = R;
      }

      float var30;
      int var20 = (var30 = var13 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
      if (var0 > 1L) {
         if (var20 >= 0) {
            return;
         }

         var20 = var2;
      }

      t(var20, var3, var4);
   }

   private static void t(int var0, int var1, int var2) {
      class_310 var6;
      class_5498 var10000;
      var6 = class_310.method_1551();
      boolean var5 = false;
      var10000 = t;
      label21:
      if (!var5) {
         if (t != null) {
            var10000 = var6.field_1690.method_31044();
            if (var5) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var6.field_1690.method_31043(t);
            }
         }

         var10000 = t;
      }

      if (var10000 == class_5498.field_26664) {
         var6.field_1773.field_4012.method_3215(class_1268.field_5808);
         var6.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      t = null;
      H = false;
   }

   static void frame(float var0, float var1) {
      mG = var0;
      f = var1;
   }

   static void drag(float var0, float var1) {
      mj -= var0 * 0.32F;
      b = class_3532.method_15363(b + var1 * 0.24F, -28.0F - D, 62.0F - D);
      y = -1.0F;
   }

   static void zoom(double var0) {
      C = class_3532.method_15363(C * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      mj = (float)Math.round(mj / 360.0F) * 360.0F;
      b = 0.0F;
      C = 1.0F;
      y = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(mj)) > 0.5F || Math.abs(b) > 0.5F || Math.abs(C - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      b = class_3532.method_15363(var0, -28.0F - D, 62.0F - D);
      C = class_3532.method_15363(var1, 0.55F, 1.9F);
      y = -1.0F;
   }

   static void turntable(float var0) {
      mj = T = class_3532.method_15393(T);
      y = 0.0F;
      B = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return y >= 0.0F;
   }

   static void hold(float var0) {
      R = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (R < 0.0F) {
         Y = F;
         mu = 0.0F;
         n = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 99481080807363L;
      long var3 = var1 ^ 63064515391732L;
      if (!H) {
         return var0;
      } else {
         w = var0;
         return class_3532.method_16439(e(F, var3), var0, z());
      }
   }

   private static float z() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, i);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (H && var0 == var1.field_1724 && G) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = L[0] - var2.field_1352;
         double var5 = L[1] - var2.field_1351;
         double var7 = L[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 115349011930633L;
      long var8 = var6 ^ 121738201066408L;
      long var10 = var6 ^ 108415083864041L;
      long var12 = var6 ^ 13049644225111L;
      long var10001 = var6 ^ 116114018130170L;
      int var14 = (int)((var6 ^ 116114018130170L) >>> 48);
      int var15 = (int)((var6 ^ 116114018130170L) << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      class_310 var17 = class_310.method_1551();
      if (!H) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         G(var8);
         if (!H) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = F;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(N(var12, (var19 - 0.72F) / 0.28F));
            float var24 = y >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(y / B) : 0.0F;
            float var25 = j + mM + (T + var24) * var23;
            float var26 = D + s * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * z;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * X(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(P * var27) * var33))
               .method_1020(var30.method_1021((double)(mC * var27) * var31));
            float var36 = v(var1, var18, (char)var14, var15, var22, var16, var35);
            i = var36 < i ? var36 : i + (var36 - i) * (1.0F - (float)Math.exp((double)(-M) * 4.0));
            float var37 = Math.max(0.42F, i);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(P * var27) * var33))
               .method_1020(var30.method_1021((double)(mC * var27) * var31));
            if (var37 > i + 0.001F || i < 0.999F) {
               float var39 = v(var1, var18, (char)var14, var15, var22, var16, var38);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (T + var24) * var23;
            if (p) {
               class_243 var57 = var20.method_1019(c).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = v(var1, var18, (char)var14, var15, var22, var16, var64);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return x(var64, o + (class_3532.method_15393(j + mM + 180.0F - o) + var56) * var19, class_3532.method_16439(var19, d, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!h && e) {
                  h = true;
                  Z = K(var10, var1, var18, var40, var46, var48, var38);
               }

               if (Z) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = I(var40, var46, var48, var38, var49);
               float var51 = v(var1, var18, (char)var14, var15, var22, var16, var50);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(N(var12, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(j + mM + 180.0F - var41);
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
      L[0] = var0.field_1352;
      L[1] = var0.field_1351;
      L[2] = var0.field_1350;
      mD = var1;
      A = var2;
      G = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean K(long var0, class_1937 var2, class_1297 var3, class_243 var4, class_243 var5, class_243 var6, class_243 var7) {
      class_243 var9 = var4;
      int var10 = 1;
      boolean var8 = false;

      while (var10 <= (int)bb) {
         class_243 var11 = I(var4, var5, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var10 / 12.0F), 2.2));
         boolean var10000 = var8;
         if (var0 >= 1L) {
            if (!var8) {
               if (var2.method_17742(new class_3959(var9, var11, class_3960.field_23142, class_242.field_1348, var3)).method_17783() != class_240.field_1333) {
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

   private static float e(float var0, long var1) {
      long var3 = var1 ^ 102944670569L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(N(var3, var0 * 1.15F));
   }

   private static void i(char var0, int var1, class_1937 var2, class_746 var3, char var4) {
      float[] var38 = null;
      byte var43 = 0;
      long var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var10001 = var5 ^ 28648355709110L;
      int var7 = (int)((var5 ^ 28648355709110L) >>> 48);
      int var8 = (int)((var5 ^ 28648355709110L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      class_310 var11 = class_310.method_1551();
      float var12 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var13 = var3.method_73189().method_1031(0.0, (double)var12 * 0.53, 0.0);
      byte var10 = 0;
      float var14 = (float)((double)(var12 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var15 = Math.tan(Math.toRadians(23.0));
      double var17 = var15 * X(var11);
      float[][] var19 = new float[X.length][I.length];
      int var20 = 0;

      byte var10000;
      while (true) {
         if (var20 < X.length) {
            var10000 = 0;
            if (var10 != 0) {
               break;
            }

            int var21 = 0;

            label182: {
               while (true) {
                  if (var21 < I.length) {
                     var10000 = var10;
                     if (var1 < 0) {
                        break label182;
                     }

                     if (var10 != 0) {
                        break;
                     }

                     class_243 var22 = z(var13, var3.method_36454() + I[var21], X[var20], var14 * 1.1F, var17, var15);
                     var19[var20][var21] = v(var2, var3, (char)var7, var8, var13, var9, var22);
                     var21++;
                     if (var10 == 0) {
                        continue;
                     }
                  }

                  if (var1 >= 0) {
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

      label206: {
         label163: {
            label162:
            while (var30 < var28) {
               float var35 = var26[var30];

               label160:
               while (true) {
                  float var23 = var35;
                  var10000 = (byte)0;
                  if (var10 != 0) {
                     break label206;
                  }

                  int var24 = 0;

                  label157: {
                     while (true) {
                        if (var24 < X.length) {
                           var10000 = var10;
                           if (var1 <= 0) {
                              break label157;
                           }

                           if (var10 != 0) {
                              break;
                           }

                           int var25 = 0;

                           while (var25 < I.length) {
                              label148: {
                                 label198: {
                                    var38 = I;
                                    var43 = var10;
                                    if (var4 >= 0) {
                                       if (var10 == 0) {
                                          var35 = I[var25];
                                          if (var10 != 0) {
                                             continue label160;
                                          }

                                          var35 = Math.abs(var35);
                                          if (var1 <= 0) {
                                             continue label160;
                                          }

                                          float var44;
                                          var10000 = (byte)((var44 = var35 - 90.0F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1));
                                          if (var0 < 0) {
                                             break label148;
                                          }

                                          if (var10000 > 0) {
                                             break label198;
                                          }

                                          var38 = var19[var24];
                                       }

                                       var43 = (byte)(var25);
                                    }

                                    if (var10 != 0) {
                                       break label163;
                                    }

                                    float var45;
                                    var10000 = (byte)((var45 = var38[var43] - var23) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
                                    if (var4 <= 0) {
                                       break label148;
                                    }

                                    if (var10000 >= 0) {
                                       mM = I[var25];
                                       var38 = X;
                                       var43 = (byte)(var24);
                                       break label163;
                                    }
                                 }

                                 var25++;
                                 var10000 = var10;
                              }

                              if (var10000 != 0) {
                                 break;
                              }
                           }

                           var24++;
                           if (var0 < 0) {
                              return;
                           }

                           if (var10 == 0) {
                              continue;
                           }
                        }

                        if (var0 >= 0) {
                           var30++;
                        }
                        break;
                     }

                     var10000 = var10;
                  }

                  if (var10000 == 0) {
                     break;
                  }
                  break label162;
               }
            }

            var10000 = (byte)0;
            break label206;
         }

         D = var38[var43];
         return;
      }

      var20 = var10000;
      var28 = 0;
      var30 = 0;

      while (true) {
         if (var30 < X.length) {
            int var40 = var10;
            if (var0 >= 0) {
               if (var10 != 0) {
                  break;
               }

               var40 = 0;
            }

            int var32 = var40;

            label97: {
               while (true) {
                  if (var32 < I.length) {
                     var40 = var10;
                     if (var0 < 0) {
                        break label97;
                     }

                     if (var10 != 0) {
                        break;
                     }

                     label91: {
                        float var46;
                        var40 = (var46 = var19[var30][var32] - (var19[var20][var28] + 0.05F)) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
                        if (var10 == 0) {
                           if (var40 <= 0) {
                              break label91;
                           }

                           var20 = var30;
                           var40 = var32;
                        }

                        var28 = var40;
                     }

                     var32++;
                     if (var10 == 0) {
                        continue;
                     }
                  }

                  if (var4 >= 0) {
                     var30++;
                  }
                  break;
               }

               var40 = var10;
            }

            if (var40 == 0) {
               continue;
            }
         }

         if (var4 >= 0) {
            mM = I[var28];
            D = X[var20];
         }
         break;
      }
   }

   private static class_243 z(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(P * var3) * var4))
         .method_1020(var10.method_1021((double)(mC * var3) * var6));
   }
   private static float v(class_1937 var0, class_1297 var1, char var2, int var3, class_243 var4, int var5, class_243 var6) {
      class_243 var10 = var6.method_1020(var4);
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
            if (var5 > 0) {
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
            if (var5 > 0) {
               return (float)Math.clamp(var13 / var11, Math.min(1.0, 0.7 / var11), 1.0);
            }

            var10000 = 0.0;
         }

         while (true) {
            double var16;
            double var18;
            label122: {
               var16 = var10000;
               var18 = var3 >= 0 ? (var9 == 0 ? (var15 == 3 ? 0.1 : (var15 == 4 ? -0.1 : 0.0)) : (var15 == 4 ? -0.1 : 0.0)) : (var15 == var9 ? -0.1 : 0.0);
               int var27 = var15;
               byte var30 = var9;
               if (var2 >= 0) {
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

               var10000 = var3 >= 0 ? (var30 == 0 ? (var27 == 2 ? 0.1 : (var15 == 3 ? -0.1 : 0.0)) : (var27 == 3 ? -0.1 : 0.0)) : (var27 == var30 ? -0.1 : 0.0);
            }

            double var20 = var10000;
            byte var29 = var9;
            class_243 var22 = var4.method_1031(var16, var18, var20);
            class_243 var23 = var6.method_1031(var16, var18, var20);
            class_3965 var24 = var0.method_17742(new class_3959(var22, var23, class_3960.field_23142, class_242.field_1348, var1));
            if (var2 >= 0) {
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

            if (var5 > 0) {
               return (float)Math.clamp(var13 / var11, Math.min(1.0, 0.7 / var11), 1.0);
            }

            var10000 = 0.0;
         }
      }
   }

   private static double X(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 I(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static AssetListener_U y(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float N(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, j, H, e, F, mM, T, s, z, i, L[0], L[1], L[2], mD, A, P, mC, w);
   }
   static {
      _vf_static: {
      char[] var10001 = "DKr[7\u000e&\f\u001bw\u0012sKmEKv[7\u000e&Q\u00061I2@wGN1\u001b \u0002#RKeVs\u000b-\u0011L=\u001e GgG\n4\u0010cH/\u0002Ec\\:Z#\u0007\u0004 X|\u000b-\u0013L=\u001e)AlO\n4\u0010aH/\u0002X~Q>\u000e&\f\u0018w\u0012sOw\u0002\u000f?\f5\u000e&\f\u0018w\u001ev\u00001D\nh_$\u000e&\f\u001bw\u001e#GwAB1\u001b}\u001fe\u000e\nwL2Cf\u0002\u000f?\f5\u0001&\f\u0018w\u0012sIbOO1X<X#\u0007\u0004 X"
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
               var10006 = 34;
               break;
            case 1:
               var10006 = 42;
               break;
            case 2:
               var10006 = 17;
               break;
            case 3:
               var10006 = 62;
               break;
            case 4:
               var10006 = 83;
               break;
            case 5:
               var10006 = 46;
               break;
            default:
               var10006 = 3;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 84436960769336L;
            long var20 = -291522045478603468L ^ var3;
            byte var13 = -1;
            bb = var20;
            I = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            X = new float[]{6.0F, 24.0F, 42.0F};
            Q = y(0.42F, 0.0F, 0.12F, 1.0F);
            v = y(0.45F, 0.0F, 0.25F, 1.0F);
            n = 1.0F;
            R = -1.0F;
            c = class_243.field_1353;
            mM = 27.0F;
            D = 6.0F;
            P = -0.3F;
            mC = 0.08F;
            mG = -0.3F;
            f = 0.08F;
            w = 70.0F;
            z = 1.0F;
            C = 1.0F;
            y = -1.0F;
            B = 1.0F;
            i = 1.0F;
            L = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 34;
               break;
            case 1:
               var10006 = 42;
               break;
            case 2:
               var10006 = 17;
               break;
            case 3:
               var10006 = 62;
               break;
            case 4:
               var10006 = 83;
               break;
            case 5:
               var10006 = 46;
               break;
            default:
               var10006 = 3;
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
                  var10006 = 34;
                  break;
               case 1:
                  var10006 = 42;
                  break;
               case 2:
                  var10006 = 17;
                  break;
               case 3:
                  var10006 = 62;
                  break;
               case 4:
                  var10006 = 83;
                  break;
               case 5:
                  var10006 = 46;
                  break;
               default:
                  var10006 = 3;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 84436960769336L;
               long var19 = -291522045478603468L ^ var0;
               byte var11 = -1;
               bb = var19;
               I = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               X = new float[]{6.0F, 24.0F, 42.0F};
               Q = y(0.42F, 0.0F, 0.12F, 1.0F);
               v = y(0.45F, 0.0F, 0.25F, 1.0F);
               n = 1.0F;
               R = -1.0F;
               c = class_243.field_1353;
               mM = 27.0F;
               D = 6.0F;
               P = -0.3F;
               mC = 0.08F;
               mG = -0.3F;
               f = 0.08F;
               w = 70.0F;
               z = 1.0F;
               C = 1.0F;
               y = -1.0F;
               B = 1.0F;
               i = 1.0F;
               L = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 34;
                  break;
               case 1:
                  var10006 = 42;
                  break;
               case 2:
                  var10006 = 17;
                  break;
               case 3:
                  var10006 = 62;
                  break;
               case 4:
                  var10006 = 83;
                  break;
               case 5:
                  var10006 = 46;
                  break;
               default:
                  var10006 = 3;
            }
         }
      }
   
      }
   }
}
