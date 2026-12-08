package dev.purxiy.features.wings;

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

public final class WingsHelper_H {
   private static final float y = 1.55F;
   private static final float c = 1.1F;
   static final float Y = 46.0F;
   private static final float J = 0.47F;
   private static final float GF = 27.0F;
   private static final float S = 6.0F;
   private static final float[] t;
   private static final float[] l;
   private static final double i = 0.9;
   private static final double G = 0.7;
   private static final double U = 0.2;
   private static final float D = 0.42F;
   private static final float f = 0.5F;
   private static final float b = 0.55F;
   private static final float X = 1.9F;
   private static final float Ga = -28.0F;
   private static final float F = 62.0F;
   private static final AssetListener_U h;
   private static final AssetListener_U A;
   private static boolean u;
   private static boolean k;
   @Nullable
   private static class_5498 q;
   private static float r;
   private static float p;
   private static float z;
   private static float O;
   private static float w;
   private static long Q;
   private static float I;
   private static float W;
   private static boolean V;
   private static boolean x;
   private static boolean G6;
   private static class_243 R;
   private static float H;
   private static float T;
   private static float m;
   private static float M;
   private static float s;
   private static float g;
   private static float o;
   private static float P;
   private static float d;
   private static boolean Gx;
   private static float v;
   private static float B;
   private static float E;
   private static float Gs;
   private static float K;
   private static float L;
   private static float j;
   private static float a;
   private static float GV;
   private static float n;
   private static final double[] C;
   private static float Z;
   private static float N;
   private static boolean e;
   private static final String ab;
   private static final long bb;

   private WingsHelper_H() {
   }

   public static boolean active() {
      return k;
   }

   public static float progress() {
      return r;
   }

   public static boolean settled() {
      return k && u && r >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(C[0], C[1], C[2]);
   }

   static void open() {
      long var0 = 9508609096113L;
      long var2 = var0 ^ 127032661147902L;
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var5 != null && var4.field_1687 != null) {
         if (!k) {
            q = var4.field_1690.method_31044();
            class_4184 var6 = var4.field_1773.method_19418();
            float var7 = var4.method_61966().method_60637(false);
            R = var6.method_71156().method_1020(var5.method_30950(var7));
            H = var6.method_19330();
            T = var6.method_19329();
            V = !q.method_31034() && R.method_37267() > 1.0;
            G6 = false;
            var4.field_1690.method_31043(class_5498.field_26665);
            k = true;
            r = 0.0F;
            m = var5.method_36454();
            var5.method_5636(m);
            var5.field_6220 = m;
            var5.method_5847(m);
            var5.field_6259 = m;
            Q(var4.field_1687, var2, var5);
            Gs = 0.0F;
            B = 0.0F;
            K = 0.0F;
            E = 0.0F;
            j = 1.0F;
            L = 1.0F;
            a = -1.0F;
            n = 1.0F;
            Gx = false;
            Q = 0L;
         }

         u = true;
         P(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (k) {
         if (u) {
            B = class_3532.method_15393(B);
            Gs = class_3532.method_15393(Gs);
            a = -1.0F;
         }

         u = false;
         P(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (k && !u && !(W >= 0.0F)) {
         float var0 = w - O;
         float var1 = 0.3F * Math.max(0.35F, r);
         if (var0 > var1) {
            p = r;
            z = 0.0F;
            O = 0.0F;
            w = var1;
         }
      }
   }

   static void reset() {
      if (k) {
         class_310 var0 = class_310.method_1551();
         if (q != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(q);
         }

         q = null;
         k = false;
         u = false;
         r = 0.0F;
         W = -1.0F;
      }
   }

   private static void P(float var0, float var1) {
      p = r;
      z = var0;
      O = 0.0F;
      float var2 = Math.abs(var0 - r);
      w = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void H(long var0) {
      int var16 = 0;
      float var21 = 0.0F;
      long var2;
      byte var4;
      float var7;
      float var12;
      label139: {
         label143: {
            label137: {
               label144: {
                  var2 = var0 ^ 56596981243355L;
                  long var5 = System.nanoTime();
                  var4 = 0;
                  var7 = Q == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - Q) / 1.0E9F);
                  Q = var5;
                  I = var7;
                  var12 = W;
                  float var10001 = 0.0F;
                  if (var4 == 0) {
                     label133: {
                        float var22;
                        int var11 = (var22 = W - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                        if (var0 > 1L) {
                           if (var11 < 0) {
                              break label133;
                           }

                           var12 = W;
                           if (var0 < 1L) {
                              break label139;
                           }

                           r = W;
                           var11 = var4;
                        }

                        if (var11 == 0) {
                           break label143;
                        }
                     }

                     var12 = w;
                     if (var0 >= 0L) {
                        if (var4 != 0) {
                           break label144;
                        }

                        O = Math.min(w, O + var7);
                        var12 = w;
                     }

                     var10001 = 0.0F;
                  }

                  if (var12 <= var10001) {
                     var12 = 1.0F;
                     break label137;
                  }

                  var12 = O;
               }

               var12 /= w;
            }

            float var8 = var12;
            r = p + (z - p) * (z > p ? h : A).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      float var10 = var12;
      var12 = B;
      label114:
      if (var0 > 1L) {
         float var18 = Gs - B;
         if (var4 == 0) {
            B += var18 * var10;
            var12 = E + (K - E) * var10;
            if (var0 >= 1L) {
               E = var12;
               L = L + (j - L) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (!Gx) {
                  var12 = 1.0F;
                  break label114;
               }

               var12 = 1.0F;
            }

            var18 = (float)Math.exp((double)(-var7) * 6.0);
         }

         var12 -= var18;
      }

      byte var20;
      label105: {
         label104: {
            label147: {
               label148: {
                  float var9 = var12;
                  var12 = g;
                  float var19 = P;
                  if (var0 >= 0L) {
                     g = g + (P - g) * var9;
                     o = o + (d - o) * var9;
                     var16 = 1;
                     if (var4 != 0) {
                        break label104;
                     }

                     Gx = true;
                     if (var0 < 1L) {
                        break label148;
                     }

                     var12 = a;
                     var19 = 0.0F;
                  }

                  if (!(var12 >= var19)) {
                     break label147;
                  }

                  a += var7;
               }

               float var23;
               var16 = (var23 = a - GV) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               var20 = var4;
               if (var0 <= 1L) {
                  break label105;
               }

               if (var4 != 0) {
                  break label104;
               }

               if (var16 >= 0) {
                  a = -1.0F;
               }
            }

            var16 = ((u) ? 1 : 0);
         }

         var20 = var4;
      }

      byte var10002;
      label84: {
         label151: {
            if (var20 == 0) {
               if (var16 != 0) {
                  return;
               }

               var12 = r;
               var21 = 5.0E-4F;
               var10002 = var4;
               if (var0 <= 0L) {
                  break label84;
               }

               if (var4 != 0) {
                  break label151;
               }

               float var24;
               var16 = (var24 = r - 5.0E-4F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            }

            if (var16 > 0) {
               return;
            }

            var12 = O;
            var21 = w;
         }

         var10002 = var4;
      }

      if (var10002 == 0) {
         if (!(var12 >= var21)) {
            return;
         }

         var12 = W;
         var21 = 0.0F;
      }

      if (var12 < var21) {
         X(var2);
      }
   }

   private static void X(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = q;
      label21:
      if (!var2) {
         if (q != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(q);
            }
         }

         var10000 = q;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      q = null;
      k = false;
   }

   static void frame(float var0, float var1) {
      P = var0;
      d = var1;
   }

   static void drag(float var0, float var1) {
      Gs -= var0 * 0.32F;
      K = class_3532.method_15363(K + var1 * 0.24F, -28.0F - s, 62.0F - s);
      a = -1.0F;
   }

   static void zoom(double var0) {
      j = class_3532.method_15363(j * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      Gs = (float)Math.round(Gs / 360.0F) * 360.0F;
      K = 0.0F;
      j = 1.0F;
      a = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(Gs)) > 0.5F || Math.abs(K) > 0.5F || Math.abs(j - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      K = class_3532.method_15363(var0, -28.0F - s, 62.0F - s);
      j = class_3532.method_15363(var1, 0.55F, 1.9F);
      a = -1.0F;
   }

   static void turntable(float var0) {
      Gs = B = class_3532.method_15393(B);
      a = 0.0F;
      GV = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return a >= 0.0F;
   }

   static void hold(float var0) {
      W = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (W < 0.0F) {
         p = r;
         O = 0.0F;
         w = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 130386598147555L;
      long var3 = var1 ^ 60033478212085L;
      if (!k) {
         return var0;
      } else {
         v = var0;
         return class_3532.method_16439(x(var3, r), var0, L());
      }
   }

   private static float L() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, n);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (k && var0 == var1.field_1724 && e) {
         class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
         double var3 = C[0] - var2.field_1352;
         double var5 = C[1] - var2.field_1351;
         double var7 = C[2] - var2.field_1350;
         double var9 = 0.9 * Math.max(0.05, (double)var0.method_17682() / 1.8);
         return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
      } else {
         return false;
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      long var6 = 94957398933281L;
      long var8 = var6 ^ 77897365980545L;
      long var10 = (var6 ^ 77492079364512L) >>> 16;
      int var12 = (int)((var6 ^ 77492079364512L) << 48 >>> 48);
      long var13 = var6 ^ 71319138982420L;
      long var15 = var6 ^ 20115332698749L;
      class_310 var17 = class_310.method_1551();
      if (!k) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         H(var13);
         if (!k) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = r;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(k(var10, (short)var12, (var19 - 0.72F) / 0.28F));
            float var24 = a >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(a / GV) : 0.0F;
            float var25 = m + M + (B + var24) * var23;
            float var26 = s + E * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * L;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * V(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(g * var27) * var33))
               .method_1020(var30.method_1021((double)(o * var27) * var31));
            float var36 = w(var1, var18, var22, var35, var8);
            n = var36 < n ? var36 : n + (var36 - n) * (1.0F - (float)Math.exp((double)(-I) * 4.0));
            float var37 = Math.max(0.42F, n);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(g * var27) * var33))
               .method_1020(var30.method_1021((double)(o * var27) * var31));
            if (var37 > n + 0.001F || n < 0.999F) {
               float var39 = w(var1, var18, var22, var38, var8);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (B + var24) * var23;
            if (V) {
               class_243 var57 = var20.method_1019(R).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = w(var1, var18, var22, var64, var8);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return d(var64, H + (class_3532.method_15393(m + M + 180.0F - H) + var56) * var19, class_3532.method_16439(var19, T, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!G6 && u) {
                  G6 = true;
                  x = f(var1, var18, var40, var46, var15, var48, var38);
               }

               if (x) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = w(var40, var46, var48, var38, var49);
               float var51 = w(var1, var18, var22, var50, var8);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(k(var10, (short)var12, (var19 - 0.02F) / 0.86F));
               float var53 = class_3532.method_15393(m + M + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return d(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean d(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      C[0] = var0.field_1352;
      C[1] = var0.field_1351;
      C[2] = var0.field_1350;
      Z = var1;
      N = var2;
      e = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean f(class_1937 var0, class_1297 var1, class_243 var2, class_243 var3, long var4, class_243 var6, class_243 var7) {
      class_243 var9 = var2;
      boolean var8 = false;
      int var10 = 1;

      while (var10 <= (int)bb) {
         class_243 var11 = w(var2, var3, var6, var7, 1.0F - (float)Math.pow((double)(1.0F - (float)var10 / 12.0F), 2.2));
         boolean var10000 = var8;
         if (var4 > 1L) {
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

   private static float x(long var0, float var2) {
      long var3 = (var0 ^ 88141942504087L) >>> 16;
      int var5 = (int)((var0 ^ 88141942504087L) << 48 >>> 48);
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(k(var3, (short)var5, var2 * 1.15F));
   }

   private static void Q(class_1937 var0, long var1, class_746 var3) {
      float[] var34 = null;
      long var4 = var1 ^ 118373178196975L;
      class_310 var7 = class_310.method_1551();
      float var8 = var3.method_17682() * MixinListener_Y1.bodyHeight(var3);
      class_243 var9 = var3.method_73189().method_1031(0.0, (double)var8 * 0.53, 0.0);
      float var10 = (float)((double)(var8 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var11 = Math.tan(Math.toRadians(23.0));
      byte var6 = 0;
      double var13 = var11 * V(var7);
      float[][] var15 = new float[l.length][t.length];
      int var16 = 0;

      byte var10000;
      while (true) {
         if (var16 < l.length) {
            var10000 = 0;
            if (var6 != 0) {
               break;
            }

            int var17 = 0;

            label184: {
               while (true) {
                  if (var17 < t.length) {
                     class_243 var18 = g(var9, var3.method_36454() + t[var17], l[var16], var10 * 1.1F, var13, var11);
                     var10000 = var6;
                     if (var1 <= 1L) {
                        break label184;
                     }

                     var15[var16][var17] = w(var0, var3, var9, var18, var4);
                     if (var6 != 0) {
                        break;
                     }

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

      int var10001;
      label195: {
         label166: {
            int var20;
            label165: {
               while (var26 < var24) {
                  float var19 = var22[var26];
                  var10000 = (byte)0;
                  if (var6 != 0) {
                     break label166;
                  }

                  var20 = 0;

                  label161: {
                     while (true) {
                        if (var20 < l.length) {
                           var10000 = var6;
                           if (var1 <= 1L) {
                              break label161;
                           }

                           if (var6 != 0) {
                              break;
                           }

                           int var21 = 0;

                           label155: {
                              while (true) {
                                 if (var21 < t.length) {
                                    var10000 = var6;
                                    if (var1 < 0L) {
                                       break label155;
                                    }

                                    if (var6 != 0) {
                                       break;
                                    }

                                    label149: {
                                       label199: {
                                          var34 = t;
                                          var10001 = var6;
                                          if (var1 > 0L) {
                                             if (var6 == 0) {
                                                float var39;
                                                var10000 = (byte)((var39 = Math.abs(t[var21]) - 90.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1));
                                                if (var1 < 1L) {
                                                   break label149;
                                                }

                                                if (var10000 > 0) {
                                                   break label199;
                                                }

                                                var34 = var15[var20];
                                             }

                                             var10001 = var6;
                                          }

                                          if (var1 < 0L) {
                                             break label195;
                                          }

                                          if (var10001 != 0) {
                                             break label165;
                                          }

                                          float var40;
                                          var10000 = (byte)((var40 = var34[var21] - var19) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1));
                                          if (var1 < 1L) {
                                             break label149;
                                          }

                                          if (var10000 >= 0) {
                                             M = t[var21];
                                             var34 = l;
                                             break label165;
                                          }
                                       }

                                       var21++;
                                       var10000 = var6;
                                    }

                                    if (var10000 == 0) {
                                       continue;
                                    }
                                 }

                                 if (var1 >= 0L) {
                                    var20++;
                                 }
                                 break;
                              }

                              var10000 = var6;
                           }

                           if (var10000 == 0) {
                              continue;
                           }
                        }

                        if (var1 > 1L) {
                           var26++;
                        }
                        break;
                     }

                     var10000 = var6;
                  }

                  if (var10000 != 0) {
                     break;
                  }
               }

               var10000 = (byte)0;
               break label166;
            }

            var10001 = var20;
            break label195;
         }

         var16 = var10000;
         var24 = 0;
         var26 = 0;

         while (true) {
            if (var26 < l.length) {
               int var36 = var6;
               if (var1 > 0L) {
                  if (var6 != 0) {
                     break;
                  }

                  var36 = 0;
               }

               int var28 = var36;

               label100: {
                  while (true) {
                     if (var28 < t.length) {
                        var36 = var6;
                        if (var1 < 0L) {
                           break label100;
                        }

                        if (var6 != 0) {
                           break;
                        }

                        label94: {
                           float var41;
                           var36 = (var41 = var15[var26][var28] - (var15[var16][var24] + 0.05F)) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                           if (var6 == 0) {
                              if (var36 <= 0) {
                                 break label94;
                              }

                              var16 = var26;
                              var36 = var28;
                           }

                           var24 = var36;
                        }

                        var28++;
                        if (var6 == 0) {
                           continue;
                        }
                     }

                     if (var1 >= 0L) {
                        var26++;
                     }
                     break;
                  }

                  var36 = var6;
               }

               if (var36 == 0) {
                  continue;
               }
            }

            if (var1 > 1L) {
               M = t[var24];
               s = l[var16];
            }
            break;
         }

         return;
      }

      s = var34[var10001];
   }

   private static class_243 g(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(g * var3) * var4))
         .method_1020(var10.method_1021((double)(o * var3) * var6));
   }
   private static float w(class_1937 var0, class_1297 var1, class_243 var2, class_243 var3, long var4) {
      class_243 var7 = var3.method_1020(var2);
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
            if (var4 > 1L) {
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
            if (var4 > 1L) {
               return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var4 >= 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var4 > 1L) {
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

               var10000 = var4 >= 1L
                  ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0))
                  : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var2.method_1031(var13, var15, var17);
            class_243 var20 = var3.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var1));
            if (var4 >= 1L) {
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
         } while (var4 <= 1L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double V(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / (double)Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 w(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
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

   private static AssetListener_U a(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float k(long var0, short var2, float var3) {
      long var4 = var0 << 16 | (long)var2 << 48 >>> 48;
      boolean var6 = false;
      return var3 < 0.0F ? 0.0F : Math.min(var3, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, m, k, u, r, M, B, E, L, n, C[0], C[1], C[2], Z, N, g, o, v);
   }
   static {
      _vf_static: {
      char[] var10001 = "6`B}\nl\u0010~0G4N)[7`F}\nl\u0010#-\u0001o\u000f\"A5e\u0001=\u001d`\u0015 `UpNi\u001bcg\r8\u001d%Q5!\u00046^*\u0019pnSz\u00078\u0015u/\u0010~Ai\u001bag\r8\u0014#Z=!\u00046\\*\u0019psNw\u0003l\u0010~3G4N-Ap$\u000f*\bl\u0010~3G8Kb\u00076!Xy\u0019l\u0010~0G8\u001e%A3i\u0001=@}S|!Gj\u000f!Pp$\u000f*\bc\u0010~3G4N+T=d\u0001~\u0001:\u0015u/\u0010~"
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
               var10006 = 80;
               break;
            case 1:
               var10006 = 1;
               break;
            case 2:
               var10006 = 33;
               break;
            case 3:
               var10006 = 24;
               break;
            case 4:
               var10006 = 110;
               break;
            case 5:
               var10006 = 76;
               break;
            default:
               var10006 = 53;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 11041252379181L;
            long var20 = 2927042570715204129L ^ var3;
            byte var13 = -1;
            bb = var20;
            t = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            l = new float[]{6.0F, 24.0F, 42.0F};
            h = a(0.42F, 0.0F, 0.12F, 1.0F);
            A = a(0.45F, 0.0F, 0.25F, 1.0F);
            w = 1.0F;
            W = -1.0F;
            R = class_243.field_1353;
            M = 27.0F;
            s = 6.0F;
            g = -0.3F;
            o = 0.08F;
            P = -0.3F;
            d = 0.08F;
            v = 70.0F;
            L = 1.0F;
            j = 1.0F;
            a = -1.0F;
            GV = 1.0F;
            n = 1.0F;
            C = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 80;
               break;
            case 1:
               var10006 = 1;
               break;
            case 2:
               var10006 = 33;
               break;
            case 3:
               var10006 = 24;
               break;
            case 4:
               var10006 = 110;
               break;
            case 5:
               var10006 = 76;
               break;
            default:
               var10006 = 53;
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
                  var10006 = 80;
                  break;
               case 1:
                  var10006 = 1;
                  break;
               case 2:
                  var10006 = 33;
                  break;
               case 3:
                  var10006 = 24;
                  break;
               case 4:
                  var10006 = 110;
                  break;
               case 5:
                  var10006 = 76;
                  break;
               default:
                  var10006 = 53;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 11041252379181L;
               long var19 = 2927042570715204129L ^ var0;
               byte var11 = -1;
               bb = var19;
               t = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               l = new float[]{6.0F, 24.0F, 42.0F};
               h = a(0.42F, 0.0F, 0.12F, 1.0F);
               A = a(0.45F, 0.0F, 0.25F, 1.0F);
               w = 1.0F;
               W = -1.0F;
               R = class_243.field_1353;
               M = 27.0F;
               s = 6.0F;
               g = -0.3F;
               o = 0.08F;
               P = -0.3F;
               d = 0.08F;
               v = 70.0F;
               L = 1.0F;
               j = 1.0F;
               a = -1.0F;
               GV = 1.0F;
               n = 1.0F;
               C = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 80;
                  break;
               case 1:
                  var10006 = 1;
                  break;
               case 2:
                  var10006 = 33;
                  break;
               case 3:
                  var10006 = 24;
                  break;
               case 4:
                  var10006 = 110;
                  break;
               case 5:
                  var10006 = 76;
                  break;
               default:
                  var10006 = 53;
            }
         }
      }
   
      }
   }
}
