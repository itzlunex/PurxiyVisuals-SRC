package dev.purxiy.features.halo;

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

public final class HaloHelper_Y {
   private static final float Z = 1.55F;
   private static final float Q = 1.1F;
   static final float u = 46.0F;
   private static final float f = 0.47F;
   private static final float C = 27.0F;
   private static final float Y = 6.0F;
   private static final float[] K;
   private static final float[] D;
   private static final double A = 0.9;
   private static final double T = 0.7;
   private static final double i = 0.2;
   private static final float d = 0.42F;
   private static final float wD = 0.5F;
   private static final float M = 0.55F;
   private static final float l = 1.9F;
   private static final float n = -28.0F;
   private static final float B = 62.0F;
   private static final dev.purxiy.core.asset.AssetListener_U g;
   private static final dev.purxiy.core.asset.AssetListener_U e;
   private static boolean V;
   private static boolean wE;
   @Nullable
   private static class_5498 L;
   private static float q;
   private static float wQ;
   private static float E;
   private static float G;
   private static float v;
   private static long N;
   private static float S;
   private static float o;
   private static boolean wb;
   private static boolean t;
   private static boolean H;
   private static class_243 P;
   private static float J;
   private static float h;
   private static float wI;
   private static float O;
   private static float F;
   private static float W;
   private static float b;
   private static float wF;
   private static float R;
   private static boolean m;
   private static float X;
   private static float w;
   private static float a;
   private static float y;
   private static float I;
   private static float s;
   private static float x;
   private static float c;
   private static float z;
   private static float p;
   private static final double[] j;
   private static float r;
   private static float U;
   private static boolean k;
   private static final String ab;
   private static final long bb;

   private HaloHelper_Y() {
   }

   public static boolean active() {
      return wE;
   }

   public static float progress() {
      return q;
   }

   public static boolean settled() {
      return wE && V && q >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(j[0], j[1], j[2]);
   }

   static void open() {
      long var0 = 85038248982398L;
      long var10001 = var0 ^ 100186264590781L;
      int var2 = (int)((var0 ^ 100186264590781L) >>> 32);
      int var3 = (int)((var0 ^ 100186264590781L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      if (var6 != null && var5.field_1687 != null) {
         if (!wE) {
            L = var5.field_1690.method_31044();
            class_4184 var7 = var5.field_1773.method_19418();
            float var8 = var5.method_61966().method_60637(false);
            P = var7.method_71156().method_1020(var6.method_30950(var8));
            J = var7.method_19330();
            h = var7.method_19329();
            wb = !L.method_31034() && P.method_37267() > 1.0;
            H = false;
            var5.field_1690.method_31043(class_5498.field_26665);
            wE = true;
            q = 0.0F;
            wI = var6.method_36454();
            var6.method_5636(wI);
            var6.field_6220 = wI;
            var6.method_5847(wI);
            var6.field_6259 = wI;
            u(var2, var5.field_1687, var6, (short)var3, (char)var4);
            y = 0.0F;
            w = 0.0F;
            I = 0.0F;
            a = 0.0F;
            x = 1.0F;
            s = 1.0F;
            c = -1.0F;
            p = 1.0F;
            m = false;
            N = 0L;
         }

         V = true;
         z(1.0F, 1.55F);
      }
   }

   static void close(boolean var0) {
      if (wE) {
         if (V) {
            w = class_3532.method_15393(w);
            y = class_3532.method_15393(y);
            c = -1.0F;
         }

         V = false;
         z(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (wE && !V && !(o >= 0.0F)) {
         float var0 = v - G;
         float var1 = 0.3F * Math.max(0.35F, q);
         if (var0 > var1) {
            wQ = q;
            E = 0.0F;
            G = 0.0F;
            v = var1;
         }
      }
   }

   static void reset() {
      if (wE) {
         class_310 var0 = class_310.method_1551();
         if (L != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(L);
         }

         L = null;
         wE = false;
         V = false;
         q = 0.0F;
         o = -1.0F;
      }
   }

   private static void z(float var0, float var1) {
      wQ = q;
      E = var0;
      G = 0.0F;
      float var2 = Math.abs(var0 - q);
      v = var1 * Math.max(0.35F, var2) / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   private static void X(long var0) {
      int var18 = 0;
      long var2;
      byte var4;
      float var7;
      float var12;
      label149: {
         label153: {
            label147: {
               float var10001;
               label146: {
                  label154: {
                     var2 = var0 ^ 84746121366583L;
                     long var5 = System.nanoTime();
                     var4 = 0;
                     var7 = N == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - N) / 1.0E9F);
                     int var10000 = var4;
                     if (var0 >= 1L) {
                        N = var5;
                        S = var7;
                        if (var4 == 0) {
                           var12 = o;
                           if (var0 > 0L) {
                              if (o >= 0.0F) {
                                 var12 = o;
                                 if (var0 <= 1L) {
                                    break label149;
                                 }

                                 q = o;
                                 if (var4 == 0) {
                                    break label153;
                                 }
                              }

                              var12 = v;
                           }

                           if (var0 >= 0L) {
                              var10001 = G;
                              if (var4 != 0) {
                                 break label146;
                              }

                              var12 = Math.min(var12, G + var7);
                           }

                           G = var12;
                        }

                        var12 = v;
                        if (var0 <= 1L) {
                           break label154;
                        }

                        float var23;
                        var10000 = (var23 = v - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     }

                     if (var10000 <= 0) {
                        var12 = 1.0F;
                        break label147;
                     }

                     var12 = G;
                  }

                  var10001 = v;
               }

               var12 /= var10001;
            }

            float var8 = var12;
            q = wQ + (E - wQ) * (E > wQ ? g : e).apply(var8);
         }

         var12 = 1.0F - (float)Math.exp((double)(-var7) * 9.0);
      }

      label120: {
         float var20;
         label157: {
            float var10 = var12;
            var12 = w;
            if (var0 >= 1L) {
               w = w + (y - w) * var10;
               var12 = a + (I - a) * var10;
               if (var4 != 0) {
                  break label120;
               }

               a = var12;
               var12 = s;
               var20 = (x - s) * (1.0F - (float)Math.exp((double)(-var7) * 7.0));
               if (var0 <= 1L) {
                  break label157;
               }

               var12 += var20;
            }

            s = var12;
            if (!m) {
               var12 = 1.0F;
               break label120;
            }

            var12 = 1.0F;
            var20 = (float)Math.exp((double)(-var7) * 6.0);
         }

         var12 -= var20;
      }

      byte var21;
      label108: {
         label159: {
            float var9 = var12;
            W = W + (wF - W) * var9;
            var12 = b + (R - b) * var9;
            if (var0 >= 0L) {
               b = var12;
               var18 = 1;
               if (var4 != 0) {
                  break label159;
               }

               m = true;
               var12 = c;
            }

            label160: {
               if (var0 >= 0L) {
                  if (!(var12 >= 0.0F)) {
                     break label160;
                  }

                  c += var7;
                  var12 = c;
               }

               float var24;
               var18 = (var24 = var12 - z) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               var21 = var4;
               if (var0 <= 0L) {
                  break label108;
               }

               if (var4 != 0) {
                  break label159;
               }

               if (var18 >= 0) {
                  c = -1.0F;
               }
            }

            var18 = ((V) ? 1 : 0);
         }

         var21 = var4;
      }

      label88: {
         label162: {
            if (var21 == 0) {
               if (var18 != 0) {
                  return;
               }

               var12 = q;
               var21 = var4;
               if (var0 <= 1L) {
                  break label88;
               }

               if (var4 != 0) {
                  break label162;
               }

               float var25;
               var18 = (var25 = q - 5.0E-4F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            }

            if (var18 > 0) {
               return;
            }

            var12 = G;
         }

         var21 = var4;
      }

      if (var21 == 0) {
         if (!(var12 >= v)) {
            return;
         }

         var12 = o;
      }

      if (var12 < 0.0F) {
         M(var2);
      }
   }

   private static void M(long var0) {
      class_310 var3;
      class_5498 var10000;
      var3 = class_310.method_1551();
      boolean var2 = false;
      var10000 = L;
      label21:
      if (!var2) {
         if (L != null) {
            var10000 = var3.field_1690.method_31044();
            if (var2) {
               break label21;
            }

            if (var10000 == class_5498.field_26665) {
               var3.field_1690.method_31043(L);
            }
         }

         var10000 = L;
      }

      if (var10000 == class_5498.field_26664) {
         var3.field_1773.field_4012.method_3215(class_1268.field_5808);
         var3.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      L = null;
      wE = false;
   }

   static void frame(float var0, float var1) {
      wF = var0;
      R = var1;
   }

   static void drag(float var0, float var1) {
      y -= var0 * 0.32F;
      I = class_3532.method_15363(I + var1 * 0.24F, -28.0F - F, 62.0F - F);
      c = -1.0F;
   }

   static void zoom(double var0) {
      x = class_3532.method_15363(x * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      y = (float)Math.round(y / 360.0F) * 360.0F;
      I = 0.0F;
      x = 1.0F;
      c = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(y)) > 0.5F || Math.abs(I) > 0.5F || Math.abs(x - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      I = class_3532.method_15363(var0, -28.0F - F, 62.0F - F);
      x = class_3532.method_15363(var1, 0.55F, 1.9F);
      c = -1.0F;
   }

   static void turntable(float var0) {
      y = w = class_3532.method_15393(w);
      c = 0.0F;
      z = var0 / Math.max(0.1F, dev.purxiy.core.asset.AssetMode.MENU.speed());
   }

   static boolean turning() {
      return c >= 0.0F;
   }

   static void hold(float var0) {
      o = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (o < 0.0F) {
         wQ = q;
         G = 0.0F;
         v = 0.4F;
      }
   }

   public static float fov(float var0) {
      long var1 = 21428610032983L;
      long var3 = var1 ^ 38821246430289L;
      if (!wE) {
         return var0;
      } else {
         X = var0;
         return class_3532.method_16439(C(q, var3), var0, Z());
      }
   }

   private static float Z() {
      double var0 = Math.tan(Math.toRadians(23.0)) / (double)Math.max(0.42F, p);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (wE && var0 == var1.field_1724 && k) {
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
      long var6 = 127296945714717L;
      long var8 = var6 ^ 109149664716648L;
      long var10 = (var6 ^ 126767633829296L) >>> 16;
      int var12 = (int)((var6 ^ 126767633829296L) << 48 >>> 48);
      long var13 = var6 ^ 17515297926952L;
      long var15 = var6 ^ 92983858381450L;
      class_310 var17 = class_310.method_1551();
      if (!wE) {
         return false;
      } else if (var0 != var17.field_1773.method_19418()) {
         return false;
      } else if (var17.field_1724 != null && var2 == var17.field_1724 && var1 == var17.field_1687) {
         X(var13);
         if (!wE) {
            return false;
         } else {
            class_746 var18 = var17.field_1724;
            float var19 = q;
            class_243 var20 = var18.method_30950(var3);
            float var21 = var18.method_17682() * MixinListener_Y1.bodyHeight(var18);
            class_243 var22 = var20.method_1031(0.0, (double)var21 * 0.53, 0.0);
            float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(d((var19 - 0.72F) / 0.28F, var15));
            float var24 = c >= 0.0F ? 360.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(c / z) : 0.0F;
            float var25 = wI + O + (w + var24) * var23;
            float var26 = F + a * var23;
            float var27 = (float)((double)(var21 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0)))) * s;
            class_243 var28 = class_243.method_1030(var26, var25 + 180.0F);
            class_243 var29 = var28.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var30 = var29.method_1036(var28);
            double var31 = Math.tan(Math.toRadians(23.0));
            double var33 = var31 * v(var17);
            class_243 var35 = var22.method_1020(var28.method_1021((double)var27))
               .method_1020(var29.method_1021((double)(W * var27) * var33))
               .method_1020(var30.method_1021((double)(b * var27) * var31));
            float var36 = I(var1, var18, var22, var8, var35);
            p = var36 < p ? var36 : p + (var36 - p) * (1.0F - (float)Math.exp((double)(-S) * 4.0));
            float var37 = Math.max(0.42F, p);
            class_243 var38 = var22.method_1020(var28.method_1021((double)(var27 * var37)))
               .method_1020(var29.method_1021((double)(W * var27) * var33))
               .method_1020(var30.method_1021((double)(b * var27) * var31));
            if (var37 > p + 0.001F || p < 0.999F) {
               float var39 = I(var1, var18, var22, var8, var38);
               if (var39 < 1.0F) {
                  var38 = var22.method_1019(var38.method_1020(var22).method_1021((double)var39));
               }
            }

            float var56 = (w + var24) * var23;
            if (wb) {
               class_243 var57 = var20.method_1019(P).method_1020(var22);
               class_243 var58 = var38.method_1020(var22);
               double var59 = Math.atan2(var57.field_1350, var57.field_1352);
               double var60 = Math.atan2(var58.field_1350, var58.field_1352);
               double var61 = class_3532.method_15338(Math.toDegrees(var60 - var59)) * (float) (Math.PI / 180.0);
               double var62 = var59 + var61 * (double)var19;
               double var63 = class_3532.method_16436((double)var19, var57.method_37267(), var58.method_37267());
               class_243 var64 = var22.method_1031(
                  Math.cos(var62) * var63, class_3532.method_16436((double)var19, var57.field_1351, var58.field_1351), Math.sin(var62) * var63
               );
               float var65 = I(var1, var18, var22, var8, var64);
               if (var65 < 1.0F) {
                  var64 = var22.method_1019(var64.method_1020(var22).method_1021((double)var65));
               }

               return Z(var64, J + (class_3532.method_15393(wI + O + 180.0F - J) + var56) * var19, class_3532.method_16439(var19, h, var26), var4, var5);
            } else {
               class_243 var40 = var18.method_5836(var3);
               float var41 = var18.method_5705(var3);
               float var42 = var18.method_5695(var3);
               class_243 var43 = class_243.method_1030(0.0F, var41);
               double var44 = var38.method_1022(var40);
               class_243 var46 = var40.method_1019(var43.method_1021(var44 * 0.42)).method_1031(0.0, var44 * 0.06, 0.0);
               class_243 var47 = var38.method_1020(var22);
               class_243 var48 = var38.method_1020(var47.method_1027() < 1.0E-6 ? class_243.field_1353 : var47.method_1029().method_1021(var44 * 0.15));
               if (!H && V) {
                  H = true;
                  t = O(var1, var18, var40, var10, var46, (short)var12, var48, var38);
               }

               if (t) {
                  var46 = var22.method_1019(var47.method_1021(0.35));
                  var48 = var22.method_1019(var47.method_1021(0.7));
               }

               float var49 = 1.0F - (float)Math.pow((double)(1.0F - var19), 2.2);
               class_243 var50 = w(var40, var46, var48, var38, var49);
               float var51 = I(var1, var18, var22, var8, var50);
               if (var51 < 1.0F) {
                  var50 = var22.method_1019(var50.method_1020(var22).method_1021((double)var51));
               }

               float var52 = dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(d((var19 - 0.02F) / 0.86F, var15));
               float var53 = class_3532.method_15393(wI + O + 180.0F - var41);
               if (var53 > 0.0F) {
                  var53 -= 360.0F;
               }

               float var54 = var41 + (var53 + var56) * var52;
               float var55 = class_3532.method_16439(var52, var42, var26);
               return Z(var50, var54, var55, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static boolean Z(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      j[0] = var0.field_1352;
      j[1] = var0.field_1351;
      j[2] = var0.field_1350;
      r = var1;
      U = var2;
      k = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean O(class_1937 var0, class_1297 var1, class_243 var2, long var3, class_243 var5, short var6, class_243 var7, class_243 var8) {
      long var9 = var3 << 16 | (long)var6 << 48 >>> 48;
      class_243 var12 = var2;
      int var13 = 1;
      boolean var11 = false;

      while (var13 <= (int)bb) {
         class_243 var14 = w(var2, var5, var7, var8, 1.0F - (float)Math.pow((double)(1.0F - (float)var13 / 12.0F), 2.2));
         boolean var10000 = var11;
         if (var3 > 0L) {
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

   private static float C(float var0, long var1) {
      long var3 = var1 ^ 25718914923921L;
      return dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(d(var0 * 1.15F, var3));
   }

   private static void u(int var0, class_1937 var1, class_746 var2, short var3, char var4) {
      float[] var38 = null;
      float[] var40 = null;
      float var42 = 0.0F;
      long var5 = (long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var7 = var5 ^ 7465457287094L;
      class_310 var10 = class_310.method_1551();
      float var11 = var2.method_17682() * MixinListener_Y1.bodyHeight(var2);
      class_243 var12 = var2.method_73189().method_1031(0.0, (double)var11 * 0.53, 0.0);
      float var13 = (float)((double)(var11 * 1.12F / 0.47F) / (2.0 * Math.tan(Math.toRadians(23.0))));
      byte var9 = 0;
      double var14 = Math.tan(Math.toRadians(23.0));
      double var16 = var14 * v(var10);
      float[][] var18 = new float[D.length][K.length];
      int var19 = 0;

      byte var10000;
      while (true) {
         if (var19 < D.length) {
            var10000 = 0;
            if (var9 != 0) {
               break;
            }

            int var20 = 0;

            label189: {
               while (true) {
                  if (var20 < K.length) {
                     class_243 var21 = L(var12, var2.method_36454() + K[var20], D[var19], var13 * 1.1F, var16, var14);
                     var10000 = var9;
                     if (var0 < 0) {
                        break label189;
                     }

                     var18[var19][var20] = I(var1, var2, var12, var7, var21);
                     if (var9 != 0) {
                        break;
                     }

                     var20++;
                     if (var9 == 0) {
                        continue;
                     }
                  }

                  if (var3 <= 0) {
                     var19++;
                  }
                  break;
               }

               var10000 = var9;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var33 = new float[var10000];
      var33[0] = 0.92F;
      var33[1] = 0.5F;
      float[] var25 = var33;
      int var27 = var25.length;
      int var29 = 0;

      int var43;
      label217: {
         label171:
         while (true) {
            if (var29 < var27) {
               float var34 = var25[var29];

               label166: {
                  label165:
                  while (true) {
                     float var22 = var34;

                     label162:
                     while (true) {
                        var10000 = (byte)0;
                        if (var9 != 0) {
                           break label171;
                        }

                        int var23 = 0;

                        while (true) {
                           if (var23 >= D.length) {
                              break label162;
                           }

                           var10000 = var9;
                           if (var4 <= 0) {
                              break label166;
                           }

                           if (var9 != 0) {
                              break label165;
                           }

                           int var24 = 0;

                           while (var24 < K.length) {
                              var34 = K[var24];
                              byte var10001 = var9;

                              do {
                                 if (var10001 != 0) {
                                    continue label165;
                                 }

                                 var10001 = var9;
                              } while (var4 < 0);

                              label154: {
                                 label206: {
                                    if (var9 == 0) {
                                       float var45;
                                       var10000 = (byte)((var45 = Math.abs(var34) - 90.0F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
                                       if (var0 <= 0) {
                                          break label154;
                                       }

                                       if (var10000 > 0) {
                                          break label206;
                                       }

                                       var38 = var18[var23];
                                       var43 = var24;
                                       if (var9 != 0) {
                                          break label217;
                                       }

                                       var34 = var38[var24];
                                    }

                                    float var46;
                                    var10000 = (byte)((var46 = var34 - var22) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1));
                                    if (var3 > 0) {
                                       break label154;
                                    }

                                    if (var10000 >= 0) {
                                       O = K[var24];
                                       var38 = D;
                                       var43 = var23;
                                       break label217;
                                    }
                                 }

                                 var24++;
                                 var10000 = var9;
                              }

                              if (var10000 != 0) {
                                 break;
                              }
                           }

                           if (var3 >= 0) {
                              break;
                           }

                           var23++;
                           if (var9 != 0) {
                              break label162;
                           }
                        }
                     }

                     if (var0 >= 0) {
                        var29++;
                     }
                     break;
                  }

                  var10000 = var9;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            var10000 = (byte)0;
            break;
         }

         var19 = var10000;
         var27 = 0;
         var29 = 0;

         label108: {
            label107: {
               label106:
               while (true) {
                  if (var29 < D.length) {
                     int var39 = var9;
                     if (var4 > 0) {
                        if (var9 != 0) {
                           return;
                        }

                        var39 = 0;
                     }

                     int var31 = var39;

                     while (var31 < K.length) {
                        var40 = var18[var29];
                        var43 = var9;
                        if (var4 < 0) {
                           break label107;
                        }

                        if (var9 != 0) {
                           break label106;
                        }

                        label98: {
                           float var47;
                           var39 = (var47 = var40[var31] - (var18[var19][var27] + 0.05F)) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                           if (var9 == 0) {
                              if (var39 <= 0) {
                                 break label98;
                              }

                              var19 = var29;
                              var39 = var31;
                           }

                           var27 = var39;
                        }

                        var31++;
                        if (var9 != 0) {
                           break;
                        }
                     }

                     var29++;
                     if (var0 <= 0) {
                        return;
                     }

                     if (var9 == 0) {
                        continue;
                     }
                  }

                  var42 = K[var27];
                  if (var0 <= 0) {
                     break label108;
                  }

                  O = var42;
                  var40 = D;
                  break;
               }

               var43 = var19;
            }

            var42 = var40[var43];
         }

         F = var42;
         return;
      }

      F = var38[var43];
   }

   private static class_243 L(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      class_243 var8 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var9 = var8.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var10 = var9.method_1036(var8);
      return var0.method_1020(var8.method_1021((double)var3))
         .method_1020(var9.method_1021((double)(W * var3) * var4))
         .method_1020(var10.method_1021((double)(b * var3) * var6));
   }
   private static float I(class_1937 var0, class_1297 var1, class_243 var2, long var3, class_243 var5) {
      class_243 var7 = var5.method_1020(var2);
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
            if (var3 >= 0L) {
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
            if (var3 >= 0L) {
               return (float)Math.clamp(var10000, Math.min(1.0, 0.7 / var8), 1.0);
            }
         }

         do {
            double var13;
            double var15;
            label118: {
               var13 = var10000;
               var15 = var3 >= 0L ? (var6 == 0 ? (var12 == 3 ? 0.1 : (var12 == 4 ? -0.1 : 0.0)) : (var12 == 4 ? -0.1 : 0.0)) : (var12 == var6 ? -0.1 : 0.0);
               int var24 = var12;
               byte var27 = var6;
               if (var3 > 1L) {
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

               var10000 = var3 >= 1L
                  ? (var27 == 0 ? (var24 == 2 ? 0.1 : (var12 == 3 ? -0.1 : 0.0)) : (var24 == 3 ? -0.1 : 0.0))
                  : (var24 == var27 ? -0.1 : 0.0);
            }

            double var17 = var10000;
            byte var26 = var6;
            class_243 var19 = var2.method_1031(var13, var15, var17);
            class_243 var20 = var5.method_1031(var13, var15, var17);
            class_3965 var21 = var0.method_17742(new class_3959(var19, var20, class_3960.field_23142, class_242.field_1348, var1));
            if (var3 > 0L) {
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
         } while (var3 < 0L);

         return (float)Math.clamp(var10 / var8, Math.min(1.0, 0.7 / var8), 1.0);
      }
   }

   private static double v(class_310 var0) {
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

   private static dev.purxiy.core.asset.AssetListener_U U(float var0, float var1, float var2, float var3) {
      return dev.purxiy.core.asset.AssetListener_U.bezier(var0, var1, var2, var3);
   }

   private static float d(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static String describe() {
      return String.format(Locale.ROOT, ab, wI, wE, V, q, O, w, a, s, p, j[0], j[1], j[2], r, U, W, b, X);
   }
   static {
      _vf_static: {
      char[] var10001 = "\b^\tCrY\u0013@\u000e\f\n6\u001cX\t^\rCrY\u0013\u001d\u0013JQw\u0017B\u000b[J\u0003eU\u0016\u001e^\u001eN6\\\u0018]YF\u0006e\u0010R\u000b\u001fO\b&\u001f\u001aNP\u0018D\u007f\r\u0016K\u0011[@9\\\u0018_YF\u0006l\u0016Y\u0003\u001fO\b$\u001f\u001aNM\u0005I{Y\u0013@\r\f\n6\u0018BN\u001aD\u0014pY\u0013@\r\f\u00063W\u0004\b\u001f\u0013GaY\u0013@\u000e\f\u0006f\u0010B\rWJ\u00038HPB\u001f\fTw\u0014SN\u001aD\u0014pV\u0013@\r\f\n6\u001eW\u0003ZJ@y\u000f\u0016K\u0011[@"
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
               var10006 = 110;
               break;
            case 1:
               var10006 = 63;
               break;
            case 2:
               var10006 = 106;
               break;
            case 3:
               var10006 = 38;
               break;
            case 4:
               var10006 = 22;
               break;
            case 5:
               var10006 = 121;
               break;
            default:
               var10006 = 54;
         }
      } else {
         var15 = var10001;
         var6 = var10003;
         if (var10003 <= var2) {
            String var31 = new String(var10001).intern();
            byte var12 = -1;
            ab = var31;
            long var3 = 110714961138931L;
            long var20 = -3844960753942653697L ^ var3;
            byte var13 = -1;
            bb = var20;
            K = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
            D = new float[]{6.0F, 24.0F, 42.0F};
            g = U(0.42F, 0.0F, 0.12F, 1.0F);
            e = U(0.45F, 0.0F, 0.25F, 1.0F);
            v = 1.0F;
            o = -1.0F;
            P = class_243.field_1353;
            O = 27.0F;
            F = 6.0F;
            W = -0.3F;
            b = 0.08F;
            wF = -0.3F;
            R = 0.08F;
            X = 70.0F;
            s = 1.0F;
            x = 1.0F;
            c = -1.0F;
            z = 1.0F;
            p = 1.0F;
            j = new double[3];
            break _vf_static;
         }

         var23 = var10001;
         var10004 = var2;
         var10005 = var10001[var2];
         switch (var2 % 7) {
            case 0:
               var10006 = 110;
               break;
            case 1:
               var10006 = 63;
               break;
            case 2:
               var10006 = 106;
               break;
            case 3:
               var10006 = 38;
               break;
            case 4:
               var10006 = 22;
               break;
            case 5:
               var10006 = 121;
               break;
            default:
               var10006 = 54;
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
                  var10006 = 110;
                  break;
               case 1:
                  var10006 = 63;
                  break;
               case 2:
                  var10006 = 106;
                  break;
               case 3:
                  var10006 = 38;
                  break;
               case 4:
                  var10006 = 22;
                  break;
               case 5:
                  var10006 = 121;
                  break;
               default:
                  var10006 = 54;
            }
         } else {
            if (var6 <= var2) {
               String var30 = new String(var15).intern();
               byte var10 = -1;
               ab = var30;
               long var0 = 110714961138931L;
               long var19 = -3844960753942653697L ^ var0;
               byte var11 = -1;
               bb = var19;
               K = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
               D = new float[]{6.0F, 24.0F, 42.0F};
               g = U(0.42F, 0.0F, 0.12F, 1.0F);
               e = U(0.45F, 0.0F, 0.25F, 1.0F);
               v = 1.0F;
               o = -1.0F;
               P = class_243.field_1353;
               O = 27.0F;
               F = 6.0F;
               W = -0.3F;
               b = 0.08F;
               wF = -0.3F;
               R = 0.08F;
               X = 70.0F;
               s = 1.0F;
               x = 1.0F;
               c = -1.0F;
               z = 1.0F;
               p = 1.0F;
               j = new double[3];
               break _vf_static;
            }

            var23 = var15;
            var10004 = var2;
            var10005 = var15[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 110;
                  break;
               case 1:
                  var10006 = 63;
                  break;
               case 2:
                  var10006 = 106;
                  break;
               case 3:
                  var10006 = 38;
                  break;
               case 4:
                  var10006 = 22;
                  break;
               case 5:
                  var10006 = 121;
                  break;
               default:
                  var10006 = 54;
            }
         }
      }
   
      }
   }
}
