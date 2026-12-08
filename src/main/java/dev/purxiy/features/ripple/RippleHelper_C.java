package dev.purxiy.features.ripple;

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

public final class RippleHelper_C {
   private static final float K = 1.55F;
   private static final float w = 1.1F;
   static final float fJ = 46.0F;
   private static final float P = 0.47F;
   private static final float N = 27.0F;
   private static final float k = 6.0F;
   private static final float[] J;
   private static final float[] H;
   private static final double d = 0.9;
   private static final double L = 0.7;
   private static final double X = 0.2;
   private static final float Q = 0.42F;
   private static final float z = 0.5F;
   private static final float F = 0.55F;
   private static final float A = 1.9F;
   private static final float Z = -28.0F;
   private static final float q = 62.0F;
   private static final AssetListener_U C;
   private static final AssetListener_U M;
   private static boolean l;
   private static boolean fn;
   @Nullable
   private static class_5498 W;
   private static float e;
   private static float m;
   private static float r;
   private static float h;
   private static float f5;
   private static long fX;
   private static float Y;
   private static float G;
   private static boolean I;
   private static boolean n;
   private static boolean B;
   private static class_243 c;
   private static float b;
   private static float V;
   private static float E;
   private static float p;
   private static float D;
   private static float O;
   private static float x;
   private static float S;
   private static float g;
   private static boolean R;
   private static float j;
   private static float f;
   private static float y;
   private static float U;
   private static float f_;
   private static float o;
   private static float i;
   private static float fC;
   private static float t;
   private static float a;
   private static final double[] v;
   private static float s;
   private static float T;
   private static boolean u;
   private static final String ab;
   private static final long bb;

   private RippleHelper_C() {
   }

   public static boolean active() {
      return fn;
   }

   public static float progress() {
      return e;
   }

   public static boolean settled() {
      return fn && l && e >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(v[0], v[1], v[2]);
   }

   static void open() {
      long var0 = 74494182037609L;
      int var2 = (int)((var0 ^ 71380049649954L) >>> 48);
      long var3 = (var0 ^ 71380049649954L) << 16 >>> 16;
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      if (var6 != null && var5.field_1687 != null) {
         if (!fn) {
            W = var5.field_1690.method_31044();
            class_4184 var7 = var5.field_1773.method_19418();
            float var8 = var5.method_61966().method_60637(false);
            c = var7.method_71156().method_1020(var6.method_30950(var8));
            b = var7.method_19330();
            V = var7.method_19329();
            I = !W.method_31034() && c.method_37267() > 1.0;
            B = false;
            var5.field_1690.method_31043(class_5498.field_26665);
            fn = true;
            e = 0.0F;
            E = var6.method_36454();
            var6.method_5636(E);
            var6.field_6220 = E;
            var6.method_5847(E);
            var6.field_6259 = E;
            W((short)var2, var5.field_1687, var6, var3);
            U = 0.0F;
            f = 0.0F;
            f_ = 0.0F;
            y = 0.0F;
            i = 1.0F;
            o = 1.0F;
            fC = -1.0F;
            a = 1.0F;
            R = false;
            fX = 0L;
         }

         l = true;
         Q(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (fn) {
         if (l) {
            f = class_3532.method_15393(f);
            U = class_3532.method_15393(U);
            fC = -1.0F;
         }

         l = false;
         Q(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (fn && !l && !(G >= 0.0F)) {
         float var0 = f5 - h;
         float var1 = 0.3F * Math.max(0.35F, e);
         if (var0 > var1) {
            m = e;
            r = 0.0F;
            h = 0.0F;
            f5 = var1;
         }
      }
   }

   static void reset() {
      if (fn) {
         class_310 var0 = class_310.method_1551();
         if (W != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(W);
         }

         W = null;
         fn = false;
         l = false;
         e = 0.0F;
         G = -1.0F;
      }
   }

   private static void Q(float var0, float var1) {
      m = e;
      r = var0;
      h = 0.0F;
      float var2 = Math.abs(var0 - e);
      f5 = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void H(long var0) {
      int var17 = 0;
      float var21 = 0.0F;
      long var2;
      boolean var4;
      float var7;
      float var11;
      label132: {
         label136: {
            label137: {
               var2 = var0 ^ 24973752043104L;
               long var5 = System.nanoTime();
               var4 = false;
               var7 = fX == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - fX) / 1.0E9F);
               if (var0 >= 1L) {
                  fX = var5;
                  if (var4) {
                     break label137;
                  }

                  Y = var7;
               }

               var11 = G;
               if (var0 > 0L) {
                  if (G >= 0.0F) {
                     var11 = G;
                     if (var0 <= 1L) {
                        break label132;
                     }

                     e = G;
                     if (!var4) {
                        break label136;
                     }
                  }

                  var11 = Math.min(f5, h + var7);
               }

               h = var11;
            }

            label117: {
               var11 = f5;
               if (!var4) {
                  if (f5 <= 0.0F) {
                     var11 = 1.0F;
                     break label117;
                  }

                  var11 = h;
               }

               var11 /= f5;
            }

            float var8 = var11;
            e = m + (r - m) * (r > m ? C : M).apply(var8);
         }

         var11 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var11;
      var11 = f;
      label109:
      if (var0 >= 0L) {
         f = f + (U - f) * var10;
         y = y + (f_ - y) * var10;
         var11 = o;
         float var10001 = i - o;
         if (!var4) {
            var10001 *= 1.0F - (float)Math.exp((double)(-var7) * 7.0);
            if (var0 > 1L) {
               o = var11 + var10001;
               if (!R) {
                  var11 = 1.0F;
                  break label109;
               }

               var11 = 1.0F;
               var10001 = -var7;
            }

            var10001 = (float)Math.exp((double)var10001 * 6.0);
         }

         var11 -= var10001;
      }

      boolean var20;
      label100: {
         label99: {
            label138: {
               label139: {
                  float var9 = var11;
                  O = O + (S - O) * var9;
                  var11 = x;
                  if (var0 > 1L) {
                     x = x + (g - x) * var9;
                     var17 = 1;
                     if (var4) {
                        break label99;
                     }

                     R = true;
                     if (var0 < 1L) {
                        break label139;
                     }

                     var11 = fC;
                  }

                  if (!(var11 >= 0.0F)) {
                     break label138;
                  }

                  fC += var7;
               }

               float var22;
               var17 = (var22 = fC - t) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
               var20 = var4;
               if (var0 <= 1L) {
                  break label100;
               }

               if (var4) {
                  break label99;
               }

               if (var17 >= 0) {
                  fC = -1.0F;
               }
            }

            var17 = ((l) ? 1 : 0);
         }

         var20 = var4;
      }

      label141: {
         label142: {
            if (!var20) {
               if (var17 != 0) {
                  return;
               }

               var11 = e;
               var21 = 5.0E-4F;
               if (var4) {
                  break label142;
               }

               float var23;
               var17 = (var23 = e - 5.0E-4F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            }

            if (var17 > 0) {
               return;
            }

            var11 = h;
            if (var4) {
               break label141;
            }

            var21 = f5;
         }

         if (!(var11 >= var21)) {
            return;
         }

         var11 = G;
      }

      if (var11 < 0.0F) {
         a(var2);
      }
   }

   private static void a(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = W;
      label21:
      if (!var2) {
         if (W != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(W);
            }
         }

         var10000 = W;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      W = null;
      fn = false;
   }

   static void frame(float var0, float var1) {
      S = var0;
      g = var1;
   }

   static void drag(float var0, float var1) {
      U -= var0 * 0.32F;
      f_ = class_3532.method_15363(f_ + var1 * 0.24F, -28.0F - D, 62.0F - D);
      fC = -1.0F;
   }

   static void zoom(double var0) {
      i = class_3532.method_15363(i * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      U = (float)Math.round(U / 360.0F) * 360.0F;
      f_ = 0.0F;
      i = 1.0F;
      fC = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(U)) > 0.5F || Math.abs(f_) > 0.5F || Math.abs(i - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      f_ = class_3532.method_15363(var0, -28.0F - D, 62.0F - D);
      i = class_3532.method_15363(var1, 0.55F, 1.9F);
      fC = -1.0F;
   }

   static void turntable(float var0) {
      U = f = class_3532.method_15393(f);
      fC = 0.0F;
      t = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return fC >= 0.0F;
   }

   static void hold(float var0) {
      G = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (G < 0.0F) {
         m = e;
         h = 0.0F;
         f5 = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 63604979334242L;
      long var3 = var1 ^ 41121706014903L;
      if (!fn) {
         return var0;
      } else {
         j = var0;
         return class_3532.method_16439(B(var3, e), var0, U());
      }
   }

   private static float U() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, a);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (fn && var0 == var1.field_1724 && u) {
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
      long var6 = 45031246055979L;
      long var8 = var6 ^ 17409316505414L;
      long var10 = var6 ^ 87168847984399L;
      long var12 = var6 ^ 53060431095275L;
      long var14 = var6 ^ 46229816060340L;
      class_310 var16 = class_310.method_1551();
      if (!fn) {
         return false;
      } else if (var0 != var16.field_1773.method_19418()) {
         return false;
      } else if (var16.field_1724 != null && var2 == var16.field_1724 && var1 == var16.field_1687) {
         H(var8);
         if (!fn) {
            return false;
         } else {
            class_746 var17 = var16.field_1724;
            float var18 = e;
            class_243 var19 = var17.method_30950(var3);
            float var20 = var17.method_17682() * MixinListener_Y1.bodyHeight(var17);
            class_243 var21 = var19.method_1031(0.0, (double)var20 * 0.53, 0.0);
            float var22 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(N((var18 - 0.72F) / 0.28F, var12));
            float var23 = fC >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(fC / t) : 0.0F;
            float var24 = E + p + (f + var23) * var22;
            float var25 = D + y * var22;
            float var26 = (float)((double)(var20 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * o;
            class_243 var27 = class_243.method_1030(var25, var24 + 180.0F);
            class_243 var28 = var27.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var29 = var28.method_1036(var27);
            double var30 = Math.tan(Math.toRadians(23.0));
            double var32 = var30 * Q(var16);
            class_243 var34 = var21.method_1020(var27.method_1021((double)var26))
               .method_1020(var28.method_1021((double)(O * var26) * var32))
               .method_1020(var29.method_1021((double)(x * var26) * var30));
            float var35 = z(var1, var14, var17, var21, var34);
            a = var35 < a ? var35 : a + (var35 - a) * (1.0F - (float)Math.exp((double)(-Y) * 4.0));
            float var36 = Math.max(0.42F, a);
            class_243 var37 = var21.method_1020(var27.method_1021((double)(var26 * var36)))
               .method_1020(var28.method_1021((double)(O * var26) * var32))
               .method_1020(var29.method_1021((double)(x * var26) * var30));
            if (var36 > a + 0.001F || a < 0.999F) {
               float var38 = z(var1, var14, var17, var21, var37);
               if (var38 < 1.0F) {
                  var37 = var21.method_1019(var37.method_1020(var21).method_1021((double)var38));
               }
            }

            float var55 = (f + var23) * var22;
            if (I) {
               class_243 var56 = var19.method_1019(c).method_1020(var21);
               class_243 var57 = var37.method_1020(var21);
               double var58 = Math.atan2(var56.field_1350, var56.field_1352);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = class_3532.method_15338(Math.toDegrees(var59 - var58)) * (float) (Math.PI / 180.0);
               double var61 = var58 + var60 * (double)var18;
               double var62 = class_3532.method_16436((double)var18, var56.method_37267(), var57.method_37267());
               class_243 var63 = var21.method_1031(
                  Math.cos(var61) * var62, class_3532.method_16436((double)var18, var56.field_1351, var57.field_1351), Math.sin(var61) * var62
               );
               float var64 = z(var1, var14, var17, var21, var63);
               if (var64 < 1.0F) {
                  var63 = var21.method_1019(var63.method_1020(var21).method_1021((double)var64));
               }

               return L(var63, b + (class_3532.method_15393(E + p + 180.0F - b) + var55) * var18, class_3532.method_16439(var18, V, var25), var4, var5);
            } else {
               class_243 var39 = var17.method_5836(var3);
               float var40 = var17.method_5705(var3);
               float var41 = var17.method_5695(var3);
               class_243 var42 = class_243.method_1030(0.0F, var40);
               double var43 = var37.method_1022(var39);
               class_243 var45 = var39.method_1019(var42.method_1021(var43 * 0.42)).method_1031(0.0, var43 * 0.06, 0.0);
               class_243 var46 = var37.method_1020(var21);
               class_243 var47 = var37.method_1020(var46.method_1027() < 1.0E-6 ? class_243.field_1353 : var46.method_1029().method_1021(var43 * 0.15));
               if (!B && l) {
                  B = true;
                  n = q(var1, var17, var39, var45, var10, var47, var37);
               }

               if (n) {
                  var45 = var21.method_1019(var46.method_1021(0.35));
                  var47 = var21.method_1019(var46.method_1021(0.7));
               }

               float var48 = 1.0F - (float)Math.pow((double)(1.0F - var18), 2.2);
               class_243 var49 = I(var39, var45, var47, var37, var48);
               float var50 = z(var1, var14, var17, var21, var49);
               if (var50 < 1.0F) {
                  var49 = var21.method_1019(var49.method_1020(var21).method_1021((double)var50));
               }

               float var51 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(N((var18 - 0.02F) / 0.86F, var12));
               float var52 = class_3532.method_15393(E + p + 180.0F - var40);
               if (var52 > 0.0F) {
                  var52 -= 360.0F;
               }

               float var53 = var40 + (var52 + var55) * var51;
               float var54 = class_3532.method_16439(var51, var41, var25);
               return L(var49, var53, var54, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean L(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      v[0] = var0.field_1352;
      v[1] = var0.field_1351;
      v[2] = var0.field_1350;
      s = var1;
      T = var2;
      u = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean q(class_1937 var0, class_1297 var1, class_243 var2, class_243 var3, long var4, class_243 var6, class_243 var7) {
      class_243 var9 = var2;
      boolean var8 = false;
      int var10 = 1;

      while (var10 <= (int)bb) {
         class_243 var11 = I(var2, var3, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var10 / 12.0F), 2.2));
         boolean var10000 = var8;
         if (var4 > 0L) {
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

   private static float B(long var0, float var2) {
      long var3 = var0 ^ 4440657914645L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(N(var2 * 1.15F, var3));
   }
   private static void W(short var0, class_1937 var1, class_746 var2, long var3) {
      int var10000 = 0;
      int var34 = 0;
      byte var35 = 0;
      float var41 = 0.0F;
      int var37 = 0;
      long var5 = (long)var0 << 48 | var3 << 16 >>> 16;
      long var7 = var5 ^ 2013826751188L;
      class_310 var10 = class_310.method_1551();
      float var11 = var2.method_17682() * MixinListener_Y1.bodyHeight(var2);
      class_243 var12 = var2.method_73189().method_1031(0.0, (double)var11 * 0.53, 0.0);
      byte var9 = 0;
      float var13 = (float)((double)(var11 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var14 = Math.tan(Math.toRadians(23.0));
      double var16 = var14 * Q(var10);
      float[][] var18 = new float[H.length][J.length];
      int var19 = 0;

      float[] var32;
      label194: {
         while (true) {
            if (var19 < H.length) {
               var10000 = 0;
               if (var9 != 0) {
                  break;
               }

               int var20 = 0;

               while (var20 < J.length) {
                  class_243 var21 = W(var12, var2.method_36454() + J[var20], H[var19], var13 * 1.1F, var16, var14);
                  if (var3 >= 1L) {
                     var32 = var18[var19];
                     if (var9 != 0) {
                        break label194;
                     }

                     var32[var20] = z(var1, var7, var2, var12, var21);
                  }

                  var20++;
                  if (var9 != 0) {
                     break;
                  }
               }

               var19++;
               if (var9 == 0) {
                  continue;
               }
            }

            var10000 = 2;
            break;
         }

         var32 = new float[var10000];
         var32[0] = 0.92F;
         var32[1] = 0.5F;
      }

      float[] var25 = var32;
      int var27 = var25.length;
      int var29 = 0;

      int var42;
      label219: {
         label171:
         while (true) {
            if (var29 >= var27) {
               var34 = 0;
               break;
            }

            float var33 = var25[var29];

            label169:
            while (true) {
               float var22 = var33;
               var34 = 0;
               if (var9 != 0) {
                  break label171;
               }

               int var23 = 0;

               label203: {
                  label165:
                  while (true) {
                     if (var23 < H.length) {
                        var35 = var9;
                        if (var0 < 0) {
                           break;
                        }

                        if (var9 != 0) {
                           var35 = var9;
                           break;
                        }

                        int var24 = 0;

                        label160:
                        while (true) {
                           if (var24 < J.length) {
                              label206: {
                                 label207: {
                                    label150: {
                                       var32 = J;
                                       var42 = var24;
                                       if (var9 == 0) {
                                          var33 = Math.abs(J[var24]);
                                          if (var9 != 0) {
                                             continue label169;
                                          }

                                          var41 = 90.0F;
                                          if (var0 < 0) {
                                             break label150;
                                          }

                                          float var44;
                                          var37 = (((var44 = var33 - 90.0F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1)));
                                          if (var0 < 0) {
                                             break label206;
                                          }

                                          if (var37 > 0) {
                                             break label207;
                                          }

                                          var32 = var18[var23];
                                          var42 = var9;
                                          if (var0 < 0) {
                                             break label219;
                                          }

                                          if (var9 != 0) {
                                             break label203;
                                          }

                                          var42 = var24;
                                       }

                                       var33 = var32[var42];
                                       var41 = var22;
                                    }

                                    float var45;
                                    var37 = (((var45 = var33 - var41) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1)));
                                    if (var0 < 0) {
                                       break label206;
                                    }

                                    if (var37 >= 0) {
                                       p = J[var24];
                                       var32 = H;
                                       break label203;
                                    }
                                 }

                                 var24++;
                                 var37 = ((var9));
                              }

                              if ((var37 == 0)) {
                                 continue;
                              }
                           }

                           while (var0 < 0) {
                              if (var9 == 0) {
                                 continue label160;
                              }
                           }

                           var23++;
                           if (var9 == 0) {
                              continue label165;
                           }
                           break;
                        }
                     }

                     if (var3 > 1L) {
                        var29++;
                     }

                     var35 = var9;
                     break;
                  }

                  if (var35 == 0) {
                     break;
                  }

                  var34 = 0;
                  break label171;
               }

               var42 = var23;
               break label219;
            }
         }

         var19 = var34;
         var27 = 0;
         var29 = 0;

         label99:
         while (true) {
            if (var29 < H.length) {
               byte var38 = var9;
               if (var3 > 0L) {
                  if (var9 != 0) {
                     return;
                  }

                  var38 = 0;
               }

               int var31 = var38;

               while (var31 < J.length) {
                  var32 = var18[var29];
                  var42 = var31;
                  if (var9 != 0) {
                     break label99;
                  }

                  label91: {
                     float var46;
                     int var40 = (var46 = var32[var31] - (var18[var19][var27] + 0.05F)) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
                     if (var9 == 0) {
                        if (var40 <= 0) {
                           break label91;
                        }

                        var19 = var29;
                        var40 = var31;
                     }

                     var27 = var40;
                  }

                  var31++;
                  if (var9 != 0) {
                     break;
                  }
               }

               var29++;
               if (var3 <= 0L) {
                  return;
               }

               if (var9 == 0) {
                  continue;
               }
            }

            if (var0 < 0) {
               return;
            }

            p = J[var27];
            var32 = H;
            var42 = var19;
            break;
         }

         D = var32[var42];
         return;
      }

      D = var32[var42];
   }

   private static class_243 W(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(O * var3) * var4))
         .method_1020(var10.method_1021((double)(x * var3) * var6));
   }
   private static float z(class_1937 var0, long var1, class_1297 var3, class_243 var4, class_243 var5) {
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

      while (true) {
         label114:
         if (var12 < 5) {
            int var22 = var12;
            byte var10001 = var6;
            if (var1 >= 0L) {
               if (var6 == 0) {
                  if (var12 == 1) {
                     var10000 = 0.1;
                     break label114;
                  }

                  var22 = var12;
               }

               var10001 = 2;
            }

            var10000 = var22 == var10001 ? -0.1 : 0.0;
         } else {
            if (var1 >= 0L) {
               return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
            }

            var10000 = 0.0;
         }

         while (true) {
            double var13;
            double var15;
            label122: {
               var13 = var10000;
               var15 = var1 >= 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var1 >= 0L) {
                  if (var6 == 0) {
                     if (var12 == 1) {
                        var10000 = 0.1;
                        break label122;
                     }

                     var24 = var12;
                     var27 = var6;
                  } else {
                     var27 = var6;
                  }
               }

               var10000 = var1 >= 0L
                  ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0))
                  : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var4.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var3));
            if (var1 >= 1L) {
               if (var6 == 0) {
                  if (var21.method_17783() != class_240.field_1333) {
                     var10 = Math.min(var10, var21.method_17784().method_1022(var19) - 0.2);
                  }

                  var12++;
               }

               var26 = var6;
            }

            if (var26 == 0) {
               break;
            }

            if (var1 >= 0L) {
               return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
            }

            var10000 = 0.0;
         }
      }
   }

   private static double Q(class_310 var0) {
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

   private static AssetListener_U p(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float N(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, E, fn, l, e, p, f, y, o, a, v[0], v[1], v[2], s, T, O, x, j);
   }
   static {
      _vf_static: {
      char[] var10001 = ">\\F\u0015_2nv\fC\\\u001bw%?\\B\u0015_2n+\u0011\u0005\u0007Z|?=Y\u0005UH>k(\\Q\u0018\u001b7ek[\tPH{/=\u001d\u0000^\u000btgxRW\u0012Rfk}\u0013\u0014\u0016\u00147ei[\tPA}$5\u001d\u0000^\ttgxOJ\u001fV2nv\u000fC\\\u001bs?x\u0018\u000bB]2nv\u000fCP\u001e<y>\u001d\\\u0011L2nv\fCPK{?;U\u0005U\u0015#-t\u001dC\u0002Z\u007f.x\u0018\u000bB]=nv\u000fC\\\u001bu*5X\u0005\u0016Tdk}\u0013\u0014\u0016"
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
               var10006 = 88;
               break;
            case 1:
               var10006 = 61;
               break;
            case 2:
               var10006 = 37;
               break;
            case 3:
               var10006 = 112;
               break;
            case 4:
               var10006 = 59;
               break;
            case 5:
               var10006 = 18;
               break;
            default:
               var10006 = 75;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 5637998445805L;
            long var20 = 4449834448076473569L ^ var3;
            byte var13 = -1;
            bb = var20;
            J = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            H = new float[]{6.0F, 24.0F, 42.0F};
            C = p(0.42F, 0.0F, 0.12F, 1.0F);
            M = p(0.45F, 0.0F, 0.25F, 1.0F);
            f5 = 1.0F;
            G = -1.0F;
            c = class_243.field_1353;
            p = 27.0F;
            D = 6.0F;
            O = -0.3F;
            x = 0.08F;
            S = -0.3F;
            g = 0.08F;
            j = 70.0F;
            o = 1.0F;
            i = 1.0F;
            fC = -1.0F;
            t = 1.0F;
            a = 1.0F;
            v = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 88;
               break;
            case 1:
               var10006 = 61;
               break;
            case 2:
               var10006 = 37;
               break;
            case 3:
               var10006 = 112;
               break;
            case 4:
               var10006 = 59;
               break;
            case 5:
               var10006 = 18;
               break;
            default:
               var10006 = 75;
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
                  var10006 = 88;
                  break;
               case 1:
                  var10006 = 61;
                  break;
               case 2:
                  var10006 = 37;
                  break;
               case 3:
                  var10006 = 112;
                  break;
               case 4:
                  var10006 = 59;
                  break;
               case 5:
                  var10006 = 18;
                  break;
               default:
                  var10006 = 75;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 5637998445805L;
               long var19 = 4449834448076473569L ^ var0;
               byte var11 = -1;
               bb = var19;
               J = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               H = new float[]{6.0F, 24.0F, 42.0F};
               C = p(0.42F, 0.0F, 0.12F, 1.0F);
               M = p(0.45F, 0.0F, 0.25F, 1.0F);
               f5 = 1.0F;
               G = -1.0F;
               c = class_243.field_1353;
               p = 27.0F;
               D = 6.0F;
               O = -0.3F;
               x = 0.08F;
               S = -0.3F;
               g = 0.08F;
               j = 70.0F;
               o = 1.0F;
               i = 1.0F;
               fC = -1.0F;
               t = 1.0F;
               a = 1.0F;
               v = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 88;
                  break;
               case 1:
                  var10006 = 61;
                  break;
               case 2:
                  var10006 = 37;
                  break;
               case 3:
                  var10006 = 112;
                  break;
               case 4:
                  var10006 = 59;
                  break;
               case 5:
                  var10006 = 18;
                  break;
               default:
                  var10006 = 75;
            }
         }
      }
   
      }
   }
}
