package dev.purxiy.features.hand;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.HandSwingAccessor;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.class_11902;
import net.minecraft.class_1268;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5134;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import org.joml.Matrix4f;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class HandSmooth {
   static final float H = 0.56F;
   static final float m = -0.52F;
   static final float R = -0.72F;
   private static final float o = -0.55F;
   private static final float v = -0.72F;
   private static final float p = 0.35F;
   private static final float O = 1.05F;
   private static long P;
   private static float b;
   private static double T;
   private static float g;
   private static float h;
   private static boolean M;
   private static final float[] q;
   private static final float[] f;
   private static final float[] D;
   private static final float[] Y;
   private static String z;
   private static final HandHelper_F d;
   private static final HandHelper_F a;
   private static final SwingStyle.j E;
   private static boolean K;
   private static float S;
   private static float I;
   private static float V;
   private static float n;
   private static float x;
   private static float u;
   private static final AssetHelper_O F;
   private static final AssetHelper_O w;
   private static final AssetHelper_O Q;
   private static final AssetHelper_O c;
   private static final AssetHelper_O N;
   private static boolean i;
   private static float X;
   private static boolean U;
   private static boolean C;
   private static float B;
   private static float t;
   private static final AssetHelper_O Z;
   @Nullable
   private static class_1799 r;
   private static boolean L;
   private static float A;
   private static double k;
   private static float e;
   private static double G;
   private static double l;
   static HandMovementModule y;
   private static ModuleContext j;
   private static int s;
   private static int J;
   private static final String[] W;
   private static final String[] ab;
   private static final long[] bb;
   private static final Integer[] cb;

   private HandSmooth() {
   }

   private static HandMovementModule S() {
      return y;
   }

   public static boolean active() {
      return h > 0.0F;
   }

   public static boolean swingsOwned() {
      return S().enabled();
   }

   public static double clock() {
      return T;
   }

   public static void frame() {
      long var0 = 9752237704562L;
      long var2 = var0 ^ 78956898982604L;
      long var4 = var0 ^ 113545740387678L;
      long var6 = var0 ^ 46557582818193L;
      long var8 = var0 ^ 120944204378531L;
      long var10 = var0 ^ 2455821040474L;
      long var10001 = var0 ^ 113564894053134L;
      int var12 = (int)((var0 ^ 113564894053134L) >>> 32);
      int var13 = (int)((var0 ^ 113564894053134L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = System.nanoTime();
      boolean var17 = P != 0L && var15 - P < 500000000L;
      b = var17 ? Math.min((float)(var15 - P) / 1.0E9F, 0.1F) : 0.0F;
      P = var15;
      T = T + (double)b;
      HandMovementModule var18 = S();
      boolean var19 = var18.enabled();
      g = var17 ? x(g, var19 ? 1.0F : 0.0F, var8, b / 0.35F) : (var19 ? 1.0F : 0.0F);
      h = g * g * (3.0F - 2.0F * g);
      L(var10, var18);
      P(var2, var18.p, q, D);
      P(var2, var18.offPlacement(), f, Y);
      M = true;
      class_310 var20 = class_310.method_1551();
      class_746 var21 = var20.field_1724;
      if (var21 == null) {
         K = false;
      } else {
         v(var4, var21);
         t(var12, var21, var13, var14);
         z(var6);
      }
   }
   private static void L(long var0, HandMovementModule var2) {
      boolean var3;
      String var10000 = null;
      String var4 = var2.F.get();
      var3 = false;
      var10000 = var4;
      label59:
      if (!var3) {
         var var8 = var4.equals(z);
         label57:
         if (var0 > 0L) {
            if (!var8) {
               var10000 = z;
               if (var3) {
                  break label59;
               }

               var8 = z.isEmpty();
               if (var0 < 0L) {
                  break label57;
               }

               if (!var8) {
                  var2.choosePreset(var4);
               }
            }

            var8 = ((1425910530 - 15499) != 0);
         }

         var10000 = "Custom";
      }

      String var5 = var10000;
      Iterator var6 = dev.purxiy.features.hand.HandCustom.P.iterator();

      label46:
      while (true) {
         HandCustom.Inner_b var7;
         if (var6.hasNext()) {
            var7 = (HandCustom.Inner_b)var6.next();
         } else {
            var7 = null;
            if (var0 > 0L) {
               var2.F.set(var5);
               z = var5;
               break;
            }
         }

         do {
            if (var7 == null) {
               break;
            }
            boolean var10 = var3;
            if (var0 > 1L) {
               if (var3) {
                  return;
               }

               var10 = var2.edited().matches(var7.values());
            }

            if (var0 >= 1L) {
               if (var10) {
                  var5 = var7.name();
               }

               var10 = var3;
            }

            if (!var10) {
               continue label46;
            }

            var10000 = null;
         } while (var0 <= 0L);

         var2.F.set(var5);
         z = var5;
         break;
      }
   }
   private static void P(long var0, HandMovementModule.HandPlacement var2, float[] var3, float[] var4) {
      boolean var13 = false;
      NumberSetting[] var6 = var2.all();
      boolean var5 = false;
      byte var10000 = ((M) ? (byte)1 : (byte)0);
      if (!var5) {
         if (M) {
            float var12 = b;

            while (var12 > 0.0F) {
               float var8 = Math.min(var12, 0.004166667F);
               int var9 = 0;

               label42: {
                  while (true) {
                     short var14 = 6119;
                     long var15 = 5096725376583549025L ^ var0;
                     if (var9 < 7) {
                        float var10 = var6[var9].floatValue();
                        var13 = var5;
                        if (var0 <= 1L) {
                           break label42;
                        }

                        float var11 = 260.0F * (var10 - var3[var9]) - 30.0F * var4[var9];
                        if (var5) {
                           break;
                        }

                        var4[var9] += var11 * var8;
                        var3[var9] += var4[var9] * var8;
                        var9++;
                        if (!var5) {
                           continue;
                        }
                     }

                     if (var0 > 1L) {
                        var12 -= var8;
                     }
                     break;
                  }

                  var13 = var5;
               }

               if (var13) {
                  break;
               }
            }

            return;
         }

         var10000 = 0;
      }

      int var7 = var10000;

      label61:
      while (true) {
         short var10001 = 23413;
         long var10002 = 3100641301200342258L ^ var0;
         if (var7 < 7) {
            var3[var7] = var6[var7].floatValue();
         } else if (var0 >= 0L) {
            return;
         }

         do {
            var4[var7] = 0.0F;
            var7++;
            if (!var5) {
               continue label61;
            }
         } while (var0 < 0L);

         return;
      }
   }

   private static void v(long var0, class_746 var2) {
      boolean var3;
      float var4;
      float var5;
      float var11;
      label77: {
         label76: {
            var4 = var2.method_5695(1.0F);
            var3 = false;
            var5 = var2.method_5705(1.0F);
            boolean var10000 = var3;
            if (var0 > 1L) {
               if (!var3) {
                  label71: {
                     float var10001;
                     label70: {
                        label69: {
                           if (K) {
                              var11 = var4 - S;
                              if (var0 <= 1L) {
                                 break label71;
                              }

                              var11 = Math.abs(var11);
                              var10001 = 120.0F;
                              if (var3) {
                                 break label70;
                              }

                              if (!(var11 > 120.0F)) {
                                 var11 = var5;
                                 if (var0 > 0L) {
                                    if (var3) {
                                       break label77;
                                    }

                                    var11 = var5 - I;
                                    if (var0 < 0L) {
                                       break label69;
                                    }

                                    var11 = Math.abs(var11);
                                 }

                                 if (!(var11 > 240.0F)) {
                                    break label76;
                                 }
                              }
                           }

                           S = var4;
                           I = var5;
                           var11 = 0.0F;
                        }

                        var10001 = var11;
                     }

                     n = var10001;
                  }

                  V = var11;
               }

               var10000 = true;
            }

            K = var10000;
         }

         var11 = 380.0F;
      }

      float var6 = var11;
      float var7 = 27.0F;
      float var8 = b;

      float var13;
      float var10002;
      label45: {
         while (true) {
            if (var8 > 0.0F) {
               float var9 = Math.min(var8, 0.004166667F);
               var11 = V;
               var13 = var6;
               var10002 = var4;
               if (var0 <= 1L) {
                  break label45;
               }

               V = V + (var6 * (var4 - S) - var7 * V) * var9;
               var11 = n;
               var13 = (var6 * (var5 - I) - var7 * n) * var9;
               if (var3) {
                  break;
               }

               n += var13;
               S = S + V * var9;
               I = I + n * var9;
               var8 -= var9;
               if (!var3) {
                  continue;
               }
            }

            if (var0 < 0L) {
               return;
            }

            x = Math.clamp(var4 - S, -45.0F, 45.0F);
            var11 = var5 - I;
            var13 = -45.0F;
            break;
         }

         var10002 = 45.0F;
      }

      u = Math.clamp(var11, var13, var10002);
   }

   private static void t(int var0, class_746 var1, int var2, int var3) {
      int var20 = 0;
      int var23 = 0;
      byte var6;
      class_243 var7;
      float var9;
      float var10;
      float var17;
      label127: {
         label126: {
            var7 = var1.method_18798();
            var6 = 0;
            float var8 = var1.method_36454() * (float) (Math.PI / 180.0);
            var9 = (float)(-var7.field_1352 * Math.cos((double)var8) - var7.field_1350 * Math.sin((double)var8));
            var10 = (float)(-var7.field_1352 * Math.sin((double)var8) + var7.field_1350 * Math.cos((double)var8));
            boolean var11 = var1.method_31549().field_7479;
            boolean var10000 = var11;
            if (var6 == 0) {
               if (var11) {
                  break label126;
               }

               var10000 = var1.method_24828();
            }

            if (!var10000) {
               var17 = (float)var7.field_1351;
               break label127;
            }
         }

         var17 = 0.0F;
      }

      float var12;
      label118: {
         label117: {
            var12 = var17;
            class_746 var18 = var1;
            if (var6 == 0) {
               if (var1.method_5765()) {
                  break label117;
               }

               var18 = var1;
            }

            if (!var18.method_7325()) {
               break label118;
            }
         }

         var12 = 0.0F;
         var10 = 0.0F;
         var9 = 0.0F;
      }

      float var13;
      label109: {
         label130: {
            label131: {
               label106: {
                  float var10001;
                  label132: {
                     label138: {
                        var13 = Z.value();
                        int var19 = var6;
                        var10 += var13 * 0.21F;
                        F.target(Math.clamp(var9, -0.4F, 0.4F)).update(b);
                        w.target(Math.clamp(var10, -0.4F, 0.4F)).update(b);
                        Q.target(Math.clamp(var12, -1.2F, 0.6F)).update(b);
                        byte var14 = ((var1.method_24828()) ? (byte)1 : (byte)0);
                        if (var3 > 0) {
                           if (var6 != 0) {
                              break label138;
                           }

                           var19 = var14;
                        }

                        label97:
                        if (var2 > 0) {
                           if (var19 != 0) {
                              var20 = ((i) ? 1 : 0);
                              if (var6 != 0) {
                                 break label106;
                              }

                              if (!i) {
                                 var17 = X;
                                 var10001 = -0.25F;
                                 if (var6 != 0) {
                                    break label132;
                                 }

                                 float var27;
                                 var19 = (var27 = X - -0.25F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                                 if (var2 <= 0) {
                                    break label97;
                                 }

                                 if (var19 < 0) {
                                    c.impulse(-Math.min(1.6F, -X * 1.3F));
                                 }
                              }
                           }

                           var19 = var14;
                        }

                        i = ((var19) != 0);
                        X = (float)var7.field_1351;
                        c.target(0.0F).update(b);
                     }

                     var17 = var9;
                     if (var2 >= 0) {
                        var17 = Math.abs(var9);
                        if (var6 != 0) {
                           break label131;
                        }

                        var17 += Math.abs(var10);
                     }

                     var10001 = 0.02F;
                  }

                  float var28;
                  var20 = (((var28 = var17 - var10001) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1)));
               }

               if (var20 >= 0) {
                  break label130;
               }

               var17 = var12;
            }

            float var29;
            var23 = (((var29 = var17 - 0.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1)));
            byte var24 = var6;
            if (var2 > 0) {
               if (var6 == 0) {
                  if ((var23) != 0) {
                     break label130;
                  }

                  var23 = ((var1.method_6115()) ? 1 : 0);
               }

               var24 = var6;
            }

            if (var24 != 0) {
               break label109;
            }

            if ((var23 == 0)) {
               var23 = ((1));
               break label109;
            }
         }

         var23 = ((0));
      }

      float var26;
      label64: {
         label63: {
            int var15 = var23;
            int var25 = var15;
            if (var6 == 0) {
               if (var15 == 0) {
                  break label63;
               }

               var26 = var13;
               if (var6 != 0) {
                  break label64;
               }

               float var30;
               var25 = (var30 = var13 - 0.05F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
            }

            if (var25 < 0) {
               var26 = 1.0F;
               break label64;
            }
         }

         var26 = 0.0F;
      }

      N.target(var26).update(b * 0.6F);
   }

   private static void z(long var0) {
      boolean var2 = false;
      Z.target(C ? 1.0F : 0.0F).update(b);
      float var5;
      int var10000 = (var5 = Z.value() - 0.001F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      boolean var10001 = false;
      if (var0 >= 1L) {
         if (true) {
            if (var10000 > 0) {
               t = t + b * 2.6F * Z.value();
            }

            var10000 = ((U) ? 1 : 0);
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 == 0) {
            return;
         }

         float var3 = B;
         float var4 = b;
         if (var0 >= 0L) {
            B = B - b;
            var3 = B;
            var4 = 0.0F;
         }

         float var6;
         var10000 = (var6 = var3 - var4) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      }

      if (var10000 <= 0) {
         hitOnce();
         B = Math.max(1.05F, e / 20.0F + 0.45F);
      }
   }

   public static void onSwing(class_1268 var0, int var1) {
      long var2 = 17082835425229L;
      long var4 = var2 ^ 22367978729603L;
      if (A < 0.0F) {
         j(var0, var1, var4);
      }
   }

   private static void j(class_1268 var0, int var1, long var2) {
      long var4 = var2 ^ 99616908072611L;
      HandMovementModule var6 = S();
      float var7 = (float)Math.max(1, var1) * 0.05F / var6.q.floatValue();
      X(var0, var4).push(T, var7, SwingStyle.valueOf(dev.purxiy.loader.fabric.bridge.MixinListener_B.select(var0, var6.swingStyle().name())), var6.k.floatValue());
   }

   private static HandHelper_F X(class_1268 var0, long var1) {
      return var0 == class_1268.field_5808 ? d : a;
   }

   public static void swingAt(class_1268 var0, boolean var1, double var2, SwingStyle.j var4) {
      long var5 = 36774387319335L;
      long var7 = var5 ^ 105782647141322L;
      if (A >= 0.0F) {
         HandMovementModule var9 = S();
         float var10 = Math.max(0.0F, A - (float)(T - var2) / 0.3F);
         if (var0 == class_1268.field_5808) {
            if (var1) {
               var9.swingStyle().arm(var10, var9.k.floatValue(), var4);
            } else {
               var9.swingStyle().item(var10, var9.k.floatValue(), var4);
            }
         } else {
            var4.rest(45.0F);
         }
      } else {
         X(var0, var7).evaluate(var2, var1, var4);
      }
   }

   public static boolean swingingWithin(class_1268 var0, float var1) {
      long var2 = 117593454398034L;
      long var4 = var2 ^ 48052517993407L;
      return A >= 0.0F ? var0 == class_1268.field_5808 : X(var0, var4).within(T, var1);
   }

   public static class_1268 lastSwung() {
      return a.lastStart() > d.lastStart() ? class_1268.field_5810 : class_1268.field_5808;
   }

   public static float swingSeconds(class_1268 var0) {
      long var1 = 25738622514840L;
      long var3 = var1 ^ 94764026529653L;
      float var5 = X(var0, var3).lastDuration();
      return var5 > 0.0F ? var5 : 0.3F / S().q.floatValue();
   }

   public static void beginHands(class_4587 var0, float var1, class_746 var2) {
      if (active()) {
         HandMovementModule var3 = S();
         class_310 var4 = class_310.method_1551();
         class_1297 var5 = var4.method_1560();
         boolean var6 = (Boolean)var4.field_1690.method_42448().method_41753() && var5 instanceof class_742;
         if (var6) {
            class_11902 var7 = ((class_742)var5).method_74192();
            float var8 = var7.method_74205(var1);
            float var9 = var7.method_74204(var1);
            float var10 = 1.0F + (var3.C.floatValue() - 1.0F) * h;
            if (Math.abs(var10 - 1.0F) > 0.001F && var9 > 0.0F) {
               Matrix4f var11 = d(new Matrix4f(), var8, var9, 1.0F).invert();
               var0.method_34425(d(var11, var8, var9, var10));
            }

            float var23 = Z.value();
            if (var23 > 0.001F) {
               var0.method_34425(d(new Matrix4f(), t, 0.1F * var23, var10));
            }
         }

         float var19 = var3.n.floatValue() * h;
         float var20 = var3.G.floatValue() * h * N.value();
         float var21 = (float)T;
         float var22 = F.value();
         float var24 = w.value();
         float var12 = Q.value();
         float var13 = c.value();
         float var14 = -var22 * 0.16F * var19;
         float var15 = (-var12 * 0.05F + var13 * 0.05F - var24 * 0.05F) * var19 + var20 * 0.01F * (float)Math.sin((double)(var21 * 1.75F));
         float var16 = var24 * 0.14F * var19;
         float var17 = var22 * 18.0F * var19;
         float var18 = (var13 * 5.0F + var12 * 3.0F) * var19 + var20 * 1.1F * (float)Math.sin((double)(var21 * 1.75F - 0.9F));
         if (Math.abs(var14) + Math.abs(var15) + Math.abs(var16) + Math.abs(var17) + Math.abs(var18) > 1.0E-5F) {
            var0.method_46416(var14, var15, var16);
            var0.method_46416(0.0F, -0.55F, -0.72F);
            var0.method_22907(class_7833.field_40718.rotationDegrees(var17));
            var0.method_22907(class_7833.field_40714.rotationDegrees(var18));
            var0.method_46416(0.0F, 0.55F, 0.72F);
         }
      }
   }

   private static Matrix4f d(Matrix4f var0, float var1, float var2, float var3) {
      float var4 = var2 * var3;
      float var5 = var1 * (float) Math.PI;
      var0.translate(class_3532.method_15374((double)var5) * var4 * 0.5F, -Math.abs(class_3532.method_15362((double)var5) * var4), 0.0F);
      var0.rotate(class_7833.field_40718.rotationDegrees(class_3532.method_15374((double)var5) * var4 * 3.0F));
      var0.rotate(class_7833.field_40714.rotationDegrees(Math.abs(class_3532.method_15362((double)(var5 - 0.2F)) * var4) * 5.0F));
      return var0;
   }

   public static float swayPitch(float var0) {
      return active() ? class_3532.method_16439(h, var0, x * 0.1F * S().t.floatValue()) : var0;
   }

   public static float swayYaw(float var0) {
      return active() ? class_3532.method_16439(h, var0, u * 0.1F * S().t.floatValue()) : var0;
   }

   public static void place(class_4587 var0, class_1268 var1, int var2) {
      if (active()) {
         float[] var3 = var1 == class_1268.field_5808 ? q : f;
         float var4 = var3[0] * h;
         float var5 = var3[1] * h;
         float var6 = var3[2] * h;
         float var7 = var3[3] * h;
         float var8 = var3[4] * h;
         float var9 = var3[5] * h;
         float var10 = 1.0F + (var3[6] - 1.0F) * h;
         if (!(Math.abs(var4) + Math.abs(var5) + Math.abs(var6) + Math.abs(var7) + Math.abs(var8) + Math.abs(var9) + Math.abs(var10 - 1.0F) < 1.0E-5F)) {
            var0.method_46416((float)var2 * var4, var5, -var6);
            float var11 = (float)var2 * 0.56F;
            var0.method_46416(var11, -0.52F, -0.72F);
            var0.method_22907(class_7833.field_40716.rotationDegrees((float)(-var2) * var8));
            var0.method_22907(class_7833.field_40714.rotationDegrees(-var7));
            var0.method_22907(class_7833.field_40718.rotationDegrees((float)(-var2) * var9));
            var0.method_22905(var10, var10, var10);
            var0.method_46416(-var11, 0.52F, 0.72F);
         }
      }
   }

   public static Matrix4f placement(class_1268 var0, int var1, float var2, Matrix4f var3) {
      var3.identity();
      if (!active()) {
         return var3;
      } else {
         float[] var4 = var0 == class_1268.field_5808 ? q : f;
         float var5 = h * var2;
         float var6 = 1.0F + (var4[6] - 1.0F) * var5;
         float var7 = (float)var1 * 0.56F;
         return var3.translate((float)var1 * var4[0] * var5, var4[1] * var5, -var4[2] * var5)
            .translate(var7, -0.52F, -0.72F)
            .rotateY((float)Math.toRadians((double)((float)(-var1) * var4[4] * var5)))
            .rotateX((float)Math.toRadians((double)(-var4[3] * var5)))
            .rotateZ((float)Math.toRadians((double)((float)(-var1) * var4[5] * var5)))
            .scale(var6)
            .translate(-var7, 0.52F, 0.72F);
      }
   }

   public static float equip(class_1268 var0, float var1) {
      if (active() && !(var1 <= 0.0F)) {
         HandMovementModule var4 = S();
         String var6 = var4.r.get();

         float var5 = switch (var6) {
            case "Smooth" -> var1 * var1 * (3.0F - 2.0F * var1);
            case "Instant" -> 0.0F;
            default -> var1;
         };
         float[] var8 = var0 == class_1268.field_5808 ? q : f;
         float var9 = (1.0F + Math.max(0.0F, var8[1]) * 1.6F) / Math.max(0.4F, var8[6]);
         return class_3532.method_16439(h, var1, var5 * var9);
      } else {
         return var1;
      }
   }

   public static boolean instantSwitch() {
      if (S().enabled()) {
         if (S().r.is("Instant")) {
            return true;
         }
      }

      return false;
   }

   public static boolean cooldownDip() {
      return !S().enabled() || S().l.enabled();
   }

   public static boolean emptyHandShown() {
      return !S().enabled() || S().O.enabled();
   }

   public static boolean swingItem(class_4587 var0, class_1268 var1, int var2) {
      if (!swingsOwned()) {
         return false;
      } else {
         dev.purxiy.features.hand.HandPipeline.swingFrom(var0, var1, var2, false);
         swingAt(var1, false, T, E);
         E.applyItem(var0, var2);
         return true;
      }
   }

   public static void armPose(class_4587 var0, class_1268 var1, int var2, float var3) {
      var0.method_46416((float)var2 * 0.64000005F, -0.6F + var3 * -0.6F, -0.71999997F);
      dev.purxiy.features.hand.HandPipeline.swingFrom(var0, var1, var2, true);
      swingAt(var1, true, T, E);
      E.applyArm(var0, var2);
      var0.method_46416((float)var2 * -1.0F, 3.6F, 3.5F);
      var0.method_22907(class_7833.field_40718.rotationDegrees((float)var2 * 120.0F));
      var0.method_22907(class_7833.field_40714.rotationDegrees(200.0F));
      var0.method_22907(class_7833.field_40716.rotationDegrees((float)var2 * -135.0F));
      var0.method_46416((float)var2 * 5.6F, 0.0F, 0.0F);
   }

   @Nullable
   public static class_1799 preview(class_1268 var0) {
      if (var0 != class_1268.field_5808) {
         return null;
      } else {
         return L ? class_1799.field_8037 : r;
      }
   }

   public static void setPreview(@Nullable class_1799 var0) {
      r = var0 != null && !var0.method_7960() ? var0 : null;
      L = var0 != null && var0.method_7960();
   }

   public static void setDemoSwing(boolean var0) {
      if (var0 && !U) {
         B = 0.25F;
      }

      U = var0;
   }

   public static boolean demoSwing() {
      return U;
   }

   public static void setDemoWalk(boolean var0) {
      C = var0;
   }

   public static boolean demoWalk() {
      return C;
   }

   public static void hitOnce() {
      long var0 = 116092066376341L;
      long var2 = var0 ^ 83050956381555L;
      long var4 = var0 ^ 125667813084635L;
      class_746 var6 = class_310.method_1551().field_1724;
      if (var6 != null) {
         class_1799 var7 = preview(class_1268.field_5808);
         if (var7 == null) {
            j(class_1268.field_5808, ((HandSwingAccessor)(Object)var6).purxiy$swingDuration(), var4);
            e = var6.method_7279();
         } else {
            j(class_1268.field_5808, p(var6, var2, var7), var4);
            e = S(var6, var7);
         }

         k = T;
      }
   }

   private static int p(class_746 var0, long var1, class_1799 var3) {
      int var5 = var3.method_75218().comp_4976();
      boolean var4 = false;
      class_746 var10000 = var0;
      if (!var4) {
         byte var7 = ((class_1292.method_5576(var0)) ? (byte)1 : (byte)0);
         if (var1 <= 0L) {
            return var7;
         }

         if (var7 != 0) {
            return var5 - (1 + class_1292.method_5575(var0));
         }

         var10000 = var0;
      }

      class_1293 var6 = var10000.method_6112(class_1294.field_5901);
      return var6 != null ? var5 + (1 + var6.method_5578()) * 2 : var5;
   }

   private static float S(class_746 var0, class_1799 var1) {
      double var2 = ((class_9285)var1.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23723, var0.method_45326(class_5134.field_23723), class_1304.field_6173);
      return (float)(20.0 / Math.max(0.05, var2));
   }

   public static float studioLowered(class_1799 var0) {
      double var1 = (T - k) / 0.05;
      if (var1 >= 0.0 && !(var1 > (double)e + 12.0)) {
         int var3 = (int)var1;
         boolean var4 = cooldownDip();
         float var5 = 1.0F;
         float var6 = 1.0F;

         for (int var7 = 0; var7 <= var3; var7++) {
            float var8 = Math.min(1.0F, (float)(var7 + 1) / e);
            var5 = var6;
            var6 += class_3532.method_15363((var4 ? var8 * var8 * var8 : 1.0F) - var6, -0.4F, 0.4F);
            if (var6 >= 1.0F && (float)(var7 + 1) >= e) {
               if (var7 < var3) {
                  var5 = 1.0F;
               }
               break;
            }
         }

         float var9 = class_3532.method_16439((float)(var1 - (double)var3), var5, var6);
         return class_310.method_1551().method_65386().method_75483(var0) * (1.0F - var9);
      } else {
         return 0.0F;
      }
   }

   public static void trace(float var0) {
      l = T;
      G = T + (double)var0;
   }

   public static void traceLowered(float var0) {
      if (T <= G) {
         Logger var10000 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
         Long var3 = Math.round((T - l) * 1000.0);
         var10000.info("Hand trace {} ms: lowered {}", var3, String.format(Locale.ROOT, "%.4f", var0));
      }
   }

   public static void freeze(float var0) {
      A = var0;
   }

   public static float[] shown(class_1268 var0) {
      return var0 == class_1268.field_5808 ? q : f;
   }

   private static float x(float var0, float var1, long var2, float var4) {
      boolean var5 = false;
      float var10000 = var0;
      float var10001 = var1;
      if (var2 >= 1L) {
         if (!(var0 < var1)) {
            return Math.max(var1, var0 - var4);
         }

         var10000 = var1;
         var10001 = var0 + var4;
      }

      return Math.min(var10000, var10001);
   }

   public static void install(HandMovementModule var0, ModuleContext var1) {
      y = var0;
      j = var1;
   }

   public static void metric(String var0) {
      if (j != null) {
         j.metric(var0, var0.equals("drawn") ? (double)(++s) : (double)(++J));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      setPreview(null);
      setDemoSwing(false);
      setDemoWalk(false);
      y = null;
      j = null;
      P = 0L;
   }
   static {
      String[] var13 = new String[8];
      int var11 = 0;
      String var10 = "'°ZiàÝ\u0005\u0000KaòR\u001c\u0006\u0007\u0007\u0019>¥ëï\u0005=_H¨Gj\u0098_þ§\u008e\u0018öÏ\u009aqç§ß\u001ft.©û0¤â\u0019°úºµ j°\u0090\u0084^\u0085»J\u0010V9ábcõ\u008d¸Ü\u0004\u00adýèâ\u0007ñÝÅ¼\u0099\u0019p";
      int var12 = "'°ZiàÝ\u0005\u0000KaòR\u001c\u0006\u0007\u0007\u0019>¥ëï\u0005=_H¨Gj\u0098_þ§\u008e\u0018öÏ\u009aqç§ß\u001ft.©û0¤â\u0019°úºµ j°\u0090\u0084^\u0085»J\u0010V9ábcõ\u008d¸Ü\u0004\u00adýèâ\u0007ñÝÅ¼\u0099\u0019p"
         .length();
      char var9 = 6;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 70;
                     case 1 -> 13;
                     case 2 -> 32;
                     case 3 -> 113;
                     case 4 -> 89;
                     case 5 -> 52;
                     default -> 81;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     W = var13;
                     ab = new String[8];
                     long var0 = 28061282279844L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Ïä!ôhp2ï\u0007X)>yxþ|";
                     int var5 = "Ïä!ôhp2ï\u0007X)>yxþ|".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var47 = (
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
                        byte var46 = -1;
                        var6[var26] = var47;
                     } while (var2 < var5);

                     bb = var6;
                     cb = new Integer[2];
                     q = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
                     f = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
                     D = new float[7];
                     Y = new float[7];
                     z = "";
                     d = new HandHelper_F();
                     a = new HandHelper_F();
                     E = new SwingStyle.j();
                     F = new AssetHelper_O(0.0F, 90.0F, 14.0F);
                     w = new AssetHelper_O(0.0F, 80.0F, 15.0F);
                     Q = new AssetHelper_O(0.0F, 70.0F, 13.0F);
                     c = new AssetHelper_O(0.0F, 170.0F, 12.0F);
                     N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                     i = true;
                     Z = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                     A = -1.0F;
                     k = Double.NEGATIVE_INFINITY;
                     e = 12.5F;
                     G = Double.NEGATIVE_INFINITY;
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "\u0091Æ\u0082§\u007fy\u0007\u0016\u00139e\u0006\"\u0083";
                  var12 = "\u0091Æ\u0082§\u007fy\u0007\u0016\u00139e\u0006\"\u0083".length();
                  var9 = 6;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

}
