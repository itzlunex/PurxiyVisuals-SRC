package dev.purxiy.features.chroma;

import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class ChromaMirrorCapture {
   static final int m;
   private static final float x = 2.4F;
   private static final double j = 1.0;
   private static final double W = 1.25;
   private static final double K = 64.0;
   private static final double f = 1.2;
   static final ChromaListener_L v;
   static final List<ChromaMirrorCapture.r> C;
   static double k;
   private static long V;
   private static boolean n;
   static final Matrix4f b;
   static final Matrix4f A;
   static float t;
   static double z;
   static double P;
   static double O;
   static boolean s;
   static boolean X;
   static float S;
   static float p;
   static float g;
   @Nullable
   private static class_638 h;
   private static boolean N;
   private static double Z;
   private static double e;
   private static double G;
   private static double i;
   private static boolean c;
   private static double y;
   private static final Int2ObjectMap<ChromaMirrorCapture.u> U;
   private static boolean w;
   private static boolean B;
   private static boolean d;
   private static boolean J;
   static int R;
   @Nullable
   static int[] L;
   @Nullable
   private static String Q;
   static ChromaModule E;
   private static ModuleContext D;
   private static int F;
   private static int T;
   public static int Y;
   private static final String[] a;
   private static final String[] l;
   private static final long[] o;
   private static final Integer[] q;

   private ChromaMirrorCapture() {
   }

   static void onEnable() {
      if (!X) {
         X = true;
         S = p + 32.0F;
      }

      N = false;
   }

   public static void onBlast(class_243 var0, float var1) {
      long var2 = 34780632787155L;
      long var4 = var2 ^ 2817901239426L;
      class_310 var6 = class_310.method_1551();
      ChromaModule var7 = E;
      if (var7.enabled()
         && var7.L.enabled()
         && var6.field_1687 != null
         && var6.field_1724 != null
         && !(var6.field_1724.method_73189().method_1025(var0) > 4096.0)) {
         double var8 = D(var6.field_1687, var0.method_1031(0.0, 0.5, 0.0), var4, (double)var1 + 4.0);
         splash(var0.field_1352, Double.isNaN(var8) ? var0.field_1351 : var8, var0.field_1350, var7.s.floatValue(), Math.clamp(var1 / 2.0F, 1.2F, 2.6F));
      }
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      long var2 = 97925442016981L;
      long var4 = var2 ^ 74912491119236L;
      class_310 var6 = class_310.method_1551();
      ChromaModule var7 = E;
      if (var0 == var6.field_1724 && var7.enabled() && var7.L.enabled() && var1 instanceof class_1309 && var6.field_1687 != null) {
         double var8 = var1.method_24828() ? var1.method_23318() : D(var6.field_1687, var1.method_73189(), var4, 6.0);
         splash(var1.method_23317(), Double.isNaN(var8) ? var1.method_23318() : var8, var1.method_23321(), var7.s.floatValue() * 0.55F, 1.0F);
      }
   }

   static void splash(double var0, double var2, double var4, float var6, float var7) {
      long var8 = 76448136042840L;
      long var10 = var8 ^ 7865134706173L;
      ThreadLocalRandom var12 = ThreadLocalRandom.current();
      float var13 = var6 * var7;
      g(new ChromaMirrorCapture.r(var0, var2, var4, var13, 0.34F + 0.035F * var13, 1.0F, k), var10);
      int var14 = 4 + Math.round(3.0F * var7);

      for (int var15 = 0; var15 < var14; var15++) {
         double var16 = var12.nextDouble() * Math.PI * 2.0;
         float var18 = var13 * (0.95F + 0.6F * var12.nextFloat());
         float var19 = Math.max(var13 * (0.12F + 0.14F * var12.nextFloat()), 0.8F);
         g(
            new ChromaMirrorCapture.r(
               var0 + Math.cos(var16) * (double)var18,
               var2,
               var4 + Math.sin(var16) * (double)var18,
               var19,
               0.22F + 0.05F * var19,
               1.0F,
               k + 0.05 + 0.18 * var12.nextDouble()
            ),
            var10
         );
      }
   }

   private static void g(ChromaMirrorCapture.r var0, long var1) {
      boolean var3 = false;
      int var10000 = C.size();
      short var10001 = 5056;
      long var10002 = 4146132055185104399L ^ var1;
      if (var10000 >= 64) {
         Object var5 = C;
         if (var1 >= 1L) {
            var5 = C.removeFirst();
         }

         ChromaMirrorCapture.r var4 = (ChromaMirrorCapture.r)var5;
         if (!var4.R) {
            v.paint(var4.X, var4.q, var4.W, var4.radiusAt(k), tick(), memoryTicks());
         }
      }

      C.add(var0);
   }

   private static void V(long var0, class_310 var2, class_638 var3) {
      byte var35 = 0;
      byte var36 = 0;
      double var39 = 0.0;
      byte var41 = 0;
      long var4 = var0 ^ 9955605411016L;
      long var6 = var0 ^ 95229464032316L;
      class_746 var9 = var2.field_1724;
      byte var8 = 0;
      class_746 var10000 = var9;
      if (var8 == 0) {
         if (var9 == null) {
            return;
         }

         var10000 = var9;
      }

      boolean var34 = var10000.method_7325();
      if (var8 == 0) {
         if (var34) {
            return;
         }

         var34 = false;
      }

      if (!var34) {
         ChromaModule var10;
         float var11;
         double var12;
         label159: {
            byte var14;
            label158: {
               label157: {
                  label175: {
                     var10 = E;
                     var11 = var10.s.floatValue();
                     var12 = var9.method_23318();
                     var14 = ((var9.method_24828()) ? (byte)1 : (byte)0);
                     var35 = var14;
                     byte var10001 = var8;
                     if (var0 > 1L) {
                        if (var8 == 0) {
                           if (var14 == 0) {
                              y = c ? var12 : Math.max(y, var12);
                              if (var0 < 0L) {
                                 break label158;
                              }

                              if (var8 == 0) {
                                 break label175;
                              }
                           }

                           var35 = ((c) ? (byte)1 : (byte)0);
                        }

                        var10001 = var8;
                     }

                     if (var10001 != 0) {
                        break label159;
                     }

                     if (var35 == 0) {
                        var35 = ((N) ? (byte)1 : (byte)0);
                        if (var8 != 0) {
                           break label159;
                        }

                        if (N) {
                           double var15 = y - var12;
                           var36 = var8;
                           if (var0 > 1L) {
                              if (var8 != 0) {
                                 break label158;
                              }

                              double var43;
                              var36 = (byte)((var43 = var15 - 1.2) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1));
                           }

                           if (var0 <= 0L) {
                              break label157;
                           }

                           if (var36 >= 0) {
                              var35 = ((var10.L.enabled()) ? (byte)1 : (byte)0);
                              if (var8 != 0) {
                                 break label159;
                              }

                              if (var35 != 0) {
                                 var35 = ((var9.method_5799()) ? (byte)1 : (byte)0);
                                 if (var8 != 0) {
                                    break label159;
                                 }

                                 if (var35 == 0) {
                                    splash(var9.method_23317(), var12, var9.method_23321(), var11, (float)Math.clamp(1.05 + var15 / 8.0, 1.1, 1.8));
                                 }
                              }
                           }
                        }
                     }
                  }

                  var36 = var14;
               }

               c = ((var36) != 0);
            }

            var35 = var14;
         }

         double var33 = var35 != 0 ? var12 : D(var3, var9.method_73189(), var6, 20.0);
         if (!Double.isNaN(var33)) {
            class_243 var17 = var9.method_18798();
            double var18 = var9.method_23317() + var17.field_1352 * 3.0;
            double var20 = var9.method_23321() + var17.field_1350 * 3.0;
            double var22 = var18 - Z;
            double var24 = var33 - e;
            double var26 = var20 - G;
            double var44;
            int var37 = (var44 = var22 * var22 + var24 * var24 + var26 * var26 - 1.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            if (var8 == 0) {
               var37 = var37 >= 0 ? 1 : 0;
            }

            int var28;
            label119: {
               var28 = var37;
               int var29 = var10.memorySeconds();
               int var38 = var29;
               if (var8 == 0) {
                  if (var29 == 0) {
                     var39 = 60.0;
                     break label119;
                  }

                  var38 = var29;
               }

               var39 = Math.min((double)var38 * 0.25, 8.0);
            }

            label179: {
               double var30 = var39;
               int var40 = ((N) ? 1 : 0);
               byte var42 = var8;
               if (var0 > 1L) {
                  if (var8 == 0) {
                     if (!N) {
                        break label179;
                     }

                     var40 = var28;
                  }

                  var42 = var8;
               }

               if (var42 == 0) {
                  if (var40 != 0) {
                     break label179;
                  }

                  double var45;
                  var40 = (var45 = k - i - var30) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
               }

               if (var40 <= 0) {
                  return;
               }
            }

            label97: {
               label180: {
                  float var32;
                  label181: {
                     var32 = 0.45F + 0.06F * var11;
                     var41 = var8;
                     if (var0 > 1L) {
                        if (var8 == 0) {
                           if (N) {
                              break label181;
                           }

                           g(new ChromaMirrorCapture.r(var18, var33, var20, var11 * 1.3F, var32 * 1.3F, 1.0F, k), var4);
                        }

                        var41 = var8;
                     }

                     if (var0 < 0L) {
                        break label97;
                     }

                     if (var41 == 0) {
                        break label180;
                     }
                  }

                  g(new ChromaMirrorCapture.r(var18, var33, var20, var11, var32, var28 != 0 ? 0.35F : 0.0F, k), var4);
               }

               var41 = 1;
            }

            N = ((var41) != 0);
            Z = var18;
            e = var33;
            G = var20;
            i = k;
         }
      }
   }

   private static void C(char var0, class_310 var1, int var2, char var3, class_638 var4) {
      boolean var2x = false;
      label72: {
         long var7;
         long var9;
         boolean var11;
         ChromaModule var12;
         label71: {
            long var5 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
            var7 = var5 ^ 61303065804650L;
            var9 = var5 ^ 62026017250067L;
            var12 = E;
            var11 = false;
            boolean var10000 = var12.o.enabled();
            if (!var11) {
               if (var10000) {
                  break label71;
               }

               var10000 = false;
            }

            if (!var10000) {
               break label72;
            }
         }

         if (var1.field_1724 != null) {
            int var13 = 0;
            Iterator var14 = var4.method_18456().iterator();

            Int2ObjectMap var20;
            label61: {
               while (true) {
                  if (var14.hasNext()) {
                     class_742 var15 = (class_742)var14.next();
                     boolean var19 = var11;
                     if (var2 >= 0) {
                        if (var11) {
                           break;
                        }

                        var19 = var11;
                     }

                     label55: {
                        if (!var19) {
                           if (var15 == var1.field_1724) {
                              break label55;
                           }

                           r(var1.field_1724, var7, var15, var12);
                        }

                        var13++;
                     }

                     if (!var11) {
                        continue;
                     }
                  }

                  var20 = U;
                  if (var11) {
                     break label61;
                  }

                  if (var0 >= 0 && U.size() > var13) {
                     U.values().removeIf(_l_var2x -> {
                        boolean var3x = false;
                        return !_l_var2x.I;
                     });
                  }
                  break;
               }

               var20 = U;
            }

            ObjectIterator var17 = var20.values().iterator();

            while (var17.hasNext()) {
               ChromaMirrorCapture.u var18 = (ChromaMirrorCapture.u)var17.next();
               var18.I = false;
               if (var11) {
                  break;
               }
            }

            return;
         }
      }

      U.clear();
   }

   private static void r(class_746 var0, long var1, class_1309 var3, ChromaModule var4) {
      int var27 = 0;
      long var5;
      ChromaMirrorCapture.u var8;
      ChromaMirrorCapture.u var10000;
      int var10001;
      label104: {
         label107: {
            var5 = var1 ^ 7164313834262L;
            boolean var7 = false;
            var8 = (ChromaMirrorCapture.u)U.get(var3.method_5628());
            if (true) {
               var10000 = var8;
               if (var1 > 0L) {
                  if (var8 == null) {
                     var8 = new ChromaMirrorCapture.u();
                     var8.c = var3.method_23317();
                     var8.g = var3.method_23318();
                     var8.O = var3.method_23321();
                     U.put(var3.method_5628(), var8);
                  }

                  var10000 = var8;
               }

               var10001 = 0;
               if (var1 < 0L) {
                  break label104;
               }

               if (false) {
                  break label107;
               }

               var10000.I = true;
            }

            if (var3.field_6012 == var8.Y) {
               return;
            }

            var10000 = var8;
         }

         var10001 = var3.field_6012;
      }

      int var9;
      byte var10;
      double var11;
      double var13;
      double var15;
      float var17;
      label86: {
         label85: {
            var10000.Y = var10001;
            var9 = ((((((!var3.method_5756(var0) && !var3.method_7325() && !var3.method_5765() && !(var3.method_5858(var0) > 4096.0) ? 0 : 1))))));
            var10 = ((var3.method_24828()) ? (byte)1 : (byte)0);
            var11 = var3.method_23317();
            var13 = var3.method_23318();
            var15 = var3.method_23321();
            var17 = var4.s.floatValue() * 0.7F;
            if (var10 == 0) {
               var8.V = var8.d ? var13 : Math.max(var8.V, var13);
            } else {
               var10000 = var8;
               var27 = 0;
               if (var1 <= 1L) {
                  break label86;
               }

               if (false) {
                  break label85;
               }

               if (!var8.d && var9 == 0) {
                  double var25 = var8.V;
                  if (var1 > 0L) {
                     var25 = var8.V - var13;
                  }

                  if (var25 >= 1.2 && var4.L.enabled() && !var3.method_5799()) {
                     splash(var11, var13, var15, var17, 1.1F);
                  }
               }
            }

            var10000 = var8;
         }

         var27 = var10;
      }

      var10000.d = ((var27) != 0);
      double var18 = var11 - var8.c;
      double var20 = var13 - var8.g;
      double var22 = var15 - var8.O;
      int var26 = var10;
      boolean var28 = false;
      if (var1 >= 1L) {
         if (true) {
            if (var10 == 0) {
               return;
            }

            var26 = var9;
         }

         var28 = false;
      }

      if (!var28) {
         if (var26 != 0) {
            return;
         }

         double var29;
         var26 = (var29 = var18 * var18 + var20 * var20 + var22 * var22 - 1.5625) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
      }

      if (var26 >= 0) {
         g(new ChromaMirrorCapture.r(var11, var13, var15, var17, 0.4F + 0.06F * var17, 0.3F, k), var5);
         var8.c = var11;
         var8.g = var13;
         var8.O = var15;
      }
   }

   private static double D(class_638 var0, class_243 var1, long var2, double var4) {
      class_3965 var7 = var0.method_17742(
         new class_3959(var1, var1.method_1031(0.0, -var4, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      boolean var6 = false;
      class_3965 var10000 = var7;
      if (!var6) {
         if (var7.method_17783() != class_240.field_1332) {
            return Double.NaN;
         }

         var10000 = var7;
      }

      return var10000.method_17784().field_1351;
   }

   private static void U(char var0, int var1, int var2) {
      int var6 = tick();
      int var7 = memoryTicks();
      boolean var5 = false;
      Iterator var8 = C.iterator();

      while (var8.hasNext()) {
         double var10;
         int var12;
         boolean var10001;
         label49: {
            label48: {
               ChromaMirrorCapture.r var9 = (ChromaMirrorCapture.r)var8.next();
               var10 = k - var9.Z;
               ChromaMirrorCapture.r var10000 = var9;
               if (!var5) {
                  label57: {
                     var12 = ((var9.R) ? 1 : 0);
                     if (var1 >= 0) {
                        if (var9.R) {
                           break label57;
                        }

                        double var13;
                        var12 = (var13 = var10 - (double)var9.S) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                     }

                     var10001 = var5;
                     if (var0 < 0) {
                        break label49;
                     }

                     if (var5) {
                        break label48;
                     }

                     if (var12 >= 0) {
                        v.paint(var9.X, var9.q, var9.W, var9.Y, var6, var7);
                        var9.R = true;
                     }
                  }

                  var10000 = var9;
               }

               var12 = ((var10000.R) ? 1 : 0);
            }

            var10001 = var5;
         }

         label33: {
            if (!var10001) {
               if (var12 == 0) {
                  break label33;
               }

               double var14;
               var12 = (var14 = var10 - 2.4F) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            }

            if (var12 >= 0) {
               var8.remove();
            }
         }

         if (var5) {
            break;
         }
      }
   }

   static void forget() {
      C.clear();
      U.clear();
      v.clear();
      N = false;
      c = true;
      g = 0.0F;
   }

   static int tick() {
      return (int)Math.floor(k * 8.0);
   }

   static int memoryTicks() {
      return E.memorySeconds() * 8;
   }

   static int fadeTicks() {
      int var0 = E.memorySeconds();
      float var1 = var0 == 0 ? 1.0F : Math.clamp((float)var0 * 0.3F, 4.0F, 40.0F);
      return Math.round(var1 * 8.0F);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         class_310 var5 = class_310.method_1551();
         n = (X || E.enabled()) && !var5.field_1773.method_35765();
         if (n) {
            b.set(var2).mul(var1);
            b.invert(A);
            t = var2.m11();
            class_243 var6 = var0.method_71156();
            z = var6.field_1352;
            P = var6.field_1351;
            O = var6.field_1350;
            s = dev.purxiy.core.iris.IrisCompat.inUse();
            if (s) {
               MixinListener_Y1.wantHandMask();
            }
         }
      }
   }

   static void keepDepth(boolean var0) {
      long var1 = 56585814254545L;
      long var3 = var1 ^ 119332676337590L;
      if (n && X && E.p.enabled()) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            try {
               dev.purxiy.features.chroma.ChromaPipeline.keepDepth(var0);
            } catch (Throwable var6) {
               metric("draw_failures");
               g(var6, var3);
            }

            return;
         }
      }
   }

   public static void render() {
      long var0 = 132982925488255L;
      long var10001 = var0 ^ 12197177452710L;
      int var2 = (int)((var0 ^ 12197177452710L) >>> 48);
      int var3 = (int)((var0 ^ 12197177452710L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      long var5 = var0 ^ 112569641532952L;
      var10001 = var0 ^ 20621498622243L;
      int var7 = (int)((var0 ^ 20621498622243L) >>> 48);
      int var8 = (int)((var0 ^ 20621498622243L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var0 ^ 42933107239960L;
      long var12 = var0 ^ 56483939840018L;
      var10001 = var0 ^ 24523073868589L;
      int var14 = (int)((var0 ^ 24523073868589L) >>> 32);
      int var15 = (int)((var0 ^ 24523073868589L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      int var30 = -2146926600 - -13179;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         boolean var17 = n;
         n = false;
         class_310 var18 = class_310.method_1551();
         class_638 var19 = var18.field_1687;
         ChromaModule var20 = E;
         p = (float)var18.field_1690.method_38521() * 16.0F + 48.0F;
         if (var19 != h) {
            h = var19;
            forget();
            if (var20.enabled()) {
               X = true;
               S = p + 32.0F;
            }
         }

         long var21 = System.nanoTime();
         float var23 = V == 0L ? 0.0F : Math.min((float)(var21 - V) / 1.0E9F, 0.1F);
         V = var21;
         if (var17 && var19 != null) {
            boolean var24 = !var18.method_1493();
            if (var24) {
               k += (double)var23;
               n(var20.enabled(), var23, var5);
            }

            if (X) {
               v.setFade(fadeTicks());
               if (var24 && var20.enabled()) {
                  V(var12, var18, var19);
                  C((char)var2, var18, var3, (char)var4, var19);
               }

               U((char)var7, var8, var9);
               v.follow(z, O);
               v.sweep(tick(), memoryTicks(), 16, z, O);
               t(var14, (char)var15, var23, (short)var16);

               try {
                  dev.purxiy.features.chroma.ChromaPipeline.draw(var18);
               } catch (Throwable var26) {
                  int var31 = 2146926600 - 29871;
                  metric("draw_failures");
                  g(var26, var10);
               }
            }
         } else {
            if (!var20.enabled() && X) {
               X = false;
               forget();
            }

            V = 0L;
         }
      }
   }

   private static void n(boolean var0, float var1, long var2) {
      boolean var4 = false;
      int var10000 = 0;
      boolean var10001 = false;
      if (var2 >= 1L) {
         if (true) {
            if (false) {
               return;
            }

            var10000 = ((var0) ? 1 : 0);
         }

         var10001 = false;
      }

      if (var2 > 0L) {
         if (!var10001) {
            if (var10000 != 0) {
               if (!X) {
                  X = true;
                  S = p + 32.0F;
               }

               S = Math.max(0.0F, S - var1 * (10.0F + S * 1.7F));
               return;
            }

            var10000 = ((X) ? 1 : 0);
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 == 0) {
            return;
         }

         float var5 = S;
         float var6 = var1;
         float var10002 = 10.0F + S * 1.9F;
         if (var2 > 1L) {
            S += var1 * var10002;
            var5 = S;
            var6 = p;
            var10002 = 48.0F;
         }

         float var7;
         var10000 = (var7 = var5 - (var6 + var10002)) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var10000 > 0) {
         X = false;
         forget();
      }
   }

   private static void t(int var0, char var1, float var2, short var3) {
      long var4 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      int var7 = tick();
      byte var6 = 0;
      float var8 = 0.0F;
      int var9 = 0;
      double var10 = P - 1.6;
      int var12 = 1;

      label41:
      while (var12 <= 4) {
         double var10000 = (double)(var12 * var12);
         double var10001 = 2.5;

         label39:
         while (true) {
            double var13 = var10000 * var10001;

            label37:
            do {
               int var15 = 0;

               do {
                  int var19 = var15;

                  do {
                     if (var19 >= a(18547, 6245918690268811850L ^ var4)) {
                        continue label37;
                     }

                     var10000 = (double)var15;
                     var10001 = (double)var12 * 0.5;
                     if (var6 != 0) {
                        continue label39;
                     }

                     double var16 = (var10000 + var10001) * Math.PI / 6.0;
                     var19 = var6;
                     var8 += v.colour((int)Math.floor(z + Math.cos(var16) * var13), (int)Math.floor(O + Math.sin(var16) * var13), var10, var7);
                     var9++;
                  } while (var0 < 0);

                  var15++;
               } while (var6 == 0);
            } while (var0 <= 0);

            var12++;
            if (var6 != 0) {
               break label41;
            }
            break;
         }
      }

      float var18 = Math.max(var8 / (float)var9 * 0.8F, smoothstep(p * 0.55F, p, S));
      g = g + (var18 - g) * (1.0F - (float)Math.exp((double)(-var2 / 0.8F)));
   }

   private static void g(Throwable var0, long var1) {
      boolean var3 = false;
      String var4 = var0.toString();
      if (true) {
         if (var4.equals(Q)) {
            return;
         }

         Q = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy chroma failed", var0);
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void w(class_638 var0, class_746 var1, long var2, float var4, float var5) {
      long var6 = var2 ^ 65569349301350L;
      double var9 = Math.toRadians((double)var1.method_36454());
      boolean var8 = false;
      double var11 = -Math.sin(var9);
      double var13 = Math.cos(var9);
      float var15 = 0.0F;

      while (var15 <= var4) {
         double var16 = Math.sin((double)var15 / 7.0) * 3.5;
         boolean var10000 = var8;
         double var18 = var1.method_23317() + var11 * (double)var15 - var13 * var16;
         double var20 = var1.method_23321() + var13 * (double)var15 + var11 * var16;
         double var22 = D(var0, new class_243(var18, var1.method_23318() + 24.0, var20), var6, 60.0);
         if (var2 >= 1L) {
            if (!var8) {
               if (!Double.isNaN(var22)) {
                  v.paint(var18, var22, var20, var5, tick(), memoryTicks());
               }

               var15++;
            }

            var10000 = var8;
         }

         if (var10000) {
            break;
         }
      }
   }

   public static void install(ChromaModule var0, ModuleContext var1) {
      E = var0;
      D = var1;
   }

   public static void metric(String var0) {
      if (D != null) {
         D.metric(var0, var0.equals("drawn") ? (double)(++F) : (double)(++T));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      v.clear();
      C.clear();
      U.clear();
      h = null;
      X = false;
      n = false;
      E = null;
      D = null;
      V = 0L;
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "±\u0084\u001e*X\u0089EçX\u0019¾àÝC\r`Y\u001fì9à\u0013VZaTZG\u0014§^FäU\u0010/¾°0\u0090\u009fsòÌ\u0002Àíñº\u001f.4\u0090ä\u0082ß/?7L\u0016ö-\u0099XÐë\ný©Þ\u001bú*(\u0095Â\u0090ð*\u0001\u000eý0\u0097¼i[c½\u009cR&\u0089În";
      int var12 = "±\u0084\u001e*X\u0089EçX\u0019¾àÝC\r`Y\u001fì9à\u0013VZaTZG\u0014§^FäU\u0010/¾°0\u0090\u009fsòÌ\u0002Àíñº\u001f.4\u0090ä\u0082ß/?7L\u0016ö-\u0099XÐë\ný©Þ\u001bú*(\u0095Â\u0090ð*\u0001\u000eý0\u0097¼i[c½\u009cR&\u0089În"
         .length();
      char var9 = 14;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var14 = 0;
               var32 = var20;
               int _vf_len_1 = var10003;
               char[] var40;
               int var10004;
               if (var10003 <= 1) {
                  var40 = var20;
                  var10004 = var14;
               } else {
                  var32 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var40 = var20;
                  var10004 = var14;
               }

               while (true) {
                  var40[var10004] = (char)(var40[var10004] ^ switch (var14 % 7) {
                     case 0 -> 101;
                     case 1 -> 29;
                     case 2 -> 54;
                     case 3 -> 47;
                     case 4 -> 14;
                     case 5 -> 103;
                     default -> 32;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var40 = var32;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var40 = var32;
                     var10004 = var14;
                  }
               }
            }

            String var47 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var47;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     l = new String[7];
                     long var0 = 38180491603127L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Â¤¿krÂ\u001d£+\u009e¿\u0006ÊùÆ]W\u0080\u0080Oo\u009b}#";
                     int var5 = "Â¤¿krÂ\u001d£+\u009e¿\u0006ÊùÆ]W\u0080\u0080Oo\u009b}#".length();
                     int var2 = 0;

                     do {
                        int var27 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var27, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var27 = var3++;
                        long var49 = (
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
                        byte var48 = -1;
                        var6[var27] = var49;
                     } while (var2 < var5);

                     o = var6;
                     q = new Integer[3];
                     short var18 = 10429;
                     m = 64;
                     v = new ChromaListener_L();
                     C = new ArrayList<>();
                     b = new Matrix4f();
                     A = new Matrix4f();
                     p = 256.0F;
                     c = true;
                     U = new Int2ObjectOpenHashMap();
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var47;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "C\n{\u0086µ\u00ad\u0082ÿhT\u0012ü\u008f\u0005{L|Nd";
                  var12 = "C\n{\u0086µ\u00ad\u0082ÿhT\u0012ü\u008f\u0005{L|Nd".length();
                  var9 = '\r';
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 27631) & 65535;
      if (l[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 142;
            case 1 -> 54;
            case 2 -> 1;
            case 3 -> 222;
            case 4 -> 136;
            case 5 -> 197;
            case 6 -> 247;
            case 7 -> 90;
            case 8 -> 133;
            case 9 -> 99;
            case 10 -> 10;
            case 11 -> 211;
            case 12 -> 251;
            case 13 -> 61;
            case 14 -> 231;
            case 15 -> 0;
            case 16 -> 139;
            case 17 -> 180;
            case 18 -> 76;
            case 19 -> 105;
            case 20 -> 85;
            case 21 -> 41;
            case 22 -> 16;
            case 23 -> 150;
            case 24 -> 171;
            case 25 -> 152;
            case 26 -> 168;
            case 27 -> 106;
            case 28 -> 104;
            case 29 -> 198;
            case 30 -> 253;
            case 31 -> 245;
            case 32 -> 80;
            case 33 -> 24;
            case 34 -> 228;
            case 35 -> 34;
            case 36 -> 144;
            case 37 -> 154;
            case 38 -> 225;
            case 39 -> 121;
            case 40 -> 157;
            case 41 -> 43;
            case 42 -> 192;
            case 43 -> 230;
            case 44 -> 131;
            case 45 -> 227;
            case 46 -> 244;
            case 47 -> 22;
            case 48 -> 21;
            case 49 -> 38;
            case 50 -> 215;
            case 51 -> 118;
            case 52 -> 36;
            case 53 -> 91;
            case 54 -> 170;
            case 55 -> 134;
            case 56 -> 73;
            case 57 -> 167;
            case 58 -> 130;
            case 59 -> 148;
            case 60 -> 169;
            case 61 -> 108;
            case 62 -> 44;
            case 63 -> 164;
            case 64 -> 187;
            case 65 -> 3;
            case 66 -> 114;
            case 67 -> 190;
            case 68 -> 166;
            case 69 -> 77;
            case 70 -> 212;
            case 71 -> 162;
            case 72 -> 186;
            case 73 -> 159;
            case 74 -> 216;
            case 75 -> 48;
            case 76 -> 172;
            case 77 -> 49;
            case 78 -> 63;
            case 79 -> 204;
            case 80 -> 181;
            case 81 -> 81;
            case 82 -> 200;
            case 83 -> 237;
            case 84 -> 183;
            case 85 -> 242;
            case 86 -> 123;
            case 87 -> 100;
            case 88 -> 72;
            case 89 -> 141;
            case 90 -> 221;
            case 91 -> 238;
            case 92 -> 69;
            case 93 -> 8;
            case 94 -> 119;
            case 95 -> 47;
            case 96 -> 229;
            case 97 -> 75;
            case 98 -> 147;
            case 99 -> 98;
            case 100 -> 94;
            case 101 -> 89;
            case 102 -> 248;
            case 103 -> 84;
            case 104 -> 65;
            case 105 -> 132;
            case 106 -> 137;
            case 107 -> 59;
            case 108 -> 208;
            case 109 -> 86;
            case 110 -> 19;
            case 111 -> 129;
            case 112 -> 250;
            case 113 -> 88;
            case 114 -> 184;
            case 115 -> 126;
            case 116 -> 189;
            case 117 -> 101;
            case 118 -> 160;
            case 119 -> 241;
            case 120 -> 27;
            case 121 -> 5;
            case 122 -> 35;
            case 123 -> 199;
            case 124 -> 37;
            case 125 -> 151;
            case 126 -> 92;
            case 127 -> 254;
            case 128 -> 113;
            case 129 -> 185;
            case 130 -> 13;
            case 131 -> 220;
            case 132 -> 14;
            case 133 -> 82;
            case 134 -> 68;
            case 135 -> 179;
            case 136 -> 120;
            case 137 -> 95;
            case 138 -> 173;
            case 139 -> 50;
            case 140 -> 155;
            case 141 -> 243;
            case 142 -> 55;
            case 143 -> 116;
            case 144 -> 176;
            case 145 -> 146;
            case 146 -> 140;
            case 147 -> 23;
            case 148 -> 53;
            case 149 -> 9;
            case 150 -> 193;
            case 151 -> 7;
            case 152 -> 60;
            case 153 -> 206;
            case 154 -> 234;
            case 155 -> 15;
            case 156 -> 217;
            case 157 -> 158;
            case 158 -> 110;
            case 159 -> 125;
            case 160 -> 178;
            case 161 -> 51;
            case 162 -> 18;
            case 163 -> 4;
            case 164 -> 58;
            case 165 -> 12;
            case 166 -> 246;
            case 167 -> 149;
            case 168 -> 202;
            case 169 -> 240;
            case 170 -> 74;
            case 171 -> 226;
            case 172 -> 64;
            case 173 -> 97;
            case 174 -> 117;
            case 175 -> 156;
            case 176 -> 78;
            case 177 -> 145;
            case 178 -> 175;
            case 179 -> 30;
            case 180 -> 163;
            case 181 -> 224;
            case 182 -> 107;
            case 183 -> 87;
            case 184 -> 112;
            case 185 -> 32;
            case 186 -> 218;
            case 187 -> 210;
            case 188 -> 249;
            case 189 -> 111;
            case 190 -> 40;
            case 191 -> 127;
            case 192 -> 188;
            case 193 -> 2;
            case 194 -> 25;
            case 195 -> 70;
            case 196 -> 93;
            case 197 -> 33;
            case 198 -> 79;
            case 199 -> 102;
            case 200 -> 109;
            case 201 -> 236;
            case 202 -> 219;
            case 203 -> 29;
            case 204 -> 56;
            case 205 -> 207;
            case 206 -> 57;
            case 207 -> 143;
            case 208 -> 182;
            case 209 -> 52;
            case 210 -> 46;
            case 211 -> 115;
            case 212 -> 83;
            case 213 -> 205;
            case 214 -> 96;
            case 215 -> 122;
            case 216 -> 138;
            case 217 -> 255;
            case 218 -> 235;
            case 219 -> 128;
            case 220 -> 28;
            case 221 -> 203;
            case 222 -> 103;
            case 223 -> 209;
            case 224 -> 252;
            case 225 -> 66;
            case 226 -> 195;
            case 227 -> 174;
            case 228 -> 71;
            case 229 -> 67;
            case 230 -> 239;
            case 231 -> 165;
            case 232 -> 135;
            case 233 -> 42;
            case 234 -> 191;
            case 235 -> 213;
            case 236 -> 31;
            case 237 -> 223;
            case 238 -> 196;
            case 239 -> 39;
            case 240 -> 153;
            case 241 -> 201;
            case 242 -> 124;
            case 243 -> 233;
            case 244 -> 11;
            case 245 -> 6;
            case 246 -> 232;
            case 247 -> 62;
            case 248 -> 177;
            case 249 -> 161;
            case 250 -> 26;
            case 251 -> 194;
            case 252 -> 17;
            case 253 -> 20;
            case 254 -> 45;
            default -> 214;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         l[var3] = new String(var4).intern();
      }

      return l[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31083;
      if (q[var3] == null) {
         q[var3] = (int)(o[var3] ^ var1);
      }

      return q[var3];
   }

   static final class r {
      final double X;
      final double q;
      final double W;
      final float Y;
      final float S;
      final float T;
      final double Z;
      boolean R;

      r(double var1, double var3, double var5, float var7, float var8, float var9, double var10) {
         this.X = var1;
         this.q = var3;
         this.W = var5;
         this.Y = var7;
         this.S = var8;
         this.T = var9;
         this.Z = var10;
      }

      float radiusAt(double var1) {
         double var3 = var1 - this.Z;
         if (var3 <= 0.0) {
            return 0.0F;
         } else {
            float var5 = (float)Math.min(var3 / (double)this.S, 1.0);
            float var6 = 1.0F - var5;
            return this.Y * (1.0F - var6 * var6 * var6);
         }
      }

      float wetAt(double var1) {
         double var3 = var1 - this.Z;
         return var3 < 0.0 ? 0.0F : this.T * (1.0F - dev.purxiy.features.chroma.ChromaMirrorCapture.smoothstep(0.84000003F, 2.4F, (float)var3));
      }
   }

   private static final class u {
      double c;
      double g;
      double O;
      boolean d = true;
      boolean I;
      double V;
      int Y = -1;
   }
}
