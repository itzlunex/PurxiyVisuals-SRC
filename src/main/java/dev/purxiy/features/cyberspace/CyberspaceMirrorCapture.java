package dev.purxiy.features.cyberspace;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.OutlineMiningAccess;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_12076;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;

public final class CyberspaceMirrorCapture {
   static final int t;
   private static final float h = 18.0F;
   private static final float A = 1.5F;
   private static final float T = 26.0F;
   static final float ES = 72.0F;
   private static final float V = 0.42F;
   static final Matrix4f e;
   static final Matrix4f y;
   static final Vector3f N;
   static final Vector3f O;
   static float C;
   private static final Vector4f En;
   static float EH;
   static double b;
   static double B;
   static double v;
   @Nullable
   static GpuBufferSlice W;
   private static boolean Y;
   static boolean w;
   static float P;
   static float l;
   static boolean r;
   static double X;
   private static long Q;
   private static boolean s;
   static boolean c;
   static double x;
   static double p;
   static double j;
   static float U;
   static float d;
   static float F;
   static final double[] M;
   private static double g;
   static float z;
   private static int L;
   static boolean i;
   static int f;
   static int H;
   static int EP;
   static float n;
   static float D;
   static float q;
   static float R;
   static float k;
   static float E;
   static float S;
   static float K;
   private static boolean a;
   @Nullable
   private static class_638 o;
   @Nullable
   private static String u;
   static CyberspaceModule I;
   private static ModuleContext J;
   private static int Z;
   private static int m;
   public static int G;
   private static final String[] ab;
   private static final String[] bb;

   private CyberspaceMirrorCapture() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         Y = c || I.enabled();
         if (Y) {
            e.set(var2).mul(var1);
            e.invert(y);
            var1.getRow(0, En);
            N.set(En.x, En.y, En.z).normalize();
            var1.getRow(1, En);
            O.set(En.x, En.y, En.z).normalize();
            var1.getRow(2, En);
            C = (float)Math.atan2((double)(-En.z), (double)(-En.x));
            EH = var2.m11();
            class_243 var6 = var0.method_71156();
            b = var6.field_1352;
            B = var6.field_1351;
            v = var6.field_1350;
            W = var3;
            w = dev.purxiy.core.iris.IrisCompat.inUse();
            if (w) {
               MixinListener_Y1.wantHandMask();
            }
         }
      }
   }

   public static boolean hidesClouds() {
      if (c) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && Math.min(U, F) > 0.6F * F && d < 0.6F * F) {
            return true;
         }
      }

      return false;
   }

   public static void sky(class_12076 var0) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         P = var0.field_63091;
         l = var0.field_64465;
         r = var0.field_64464 == class_12326.field_64386;
      }
   }

   public static void render() {
      long var0 = 120079520442452L;
      long var2 = var0 ^ 37062573480683L;
      long var4 = var0 ^ 120477983914942L;
      long var6 = var0 ^ 33329741386208L;
      long var8 = var0 ^ 112179897968310L;
      long var10 = var0 ^ 8526836037560L;
      long var12 = var0 ^ 133986659676187L;
      boolean var14 = Y;
      Y = false;
      class_310 var15 = class_310.method_1551();
      class_638 var16 = var15.field_1687;
      if (var16 != o) {
         o = var16;
         dev.purxiy.features.cyberspace.CyberspaceISO88591.clear();
         if (c && I.enabled()) {
            U = Float.MAX_VALUE;
            d = 0.0F;
         }

         y(var4);
      }

      long var17 = System.nanoTime();
      float var19 = Q == 0L ? 0.0F : Math.min((float)(var17 - Q) / 1.0E9F, 0.1F);
      Q = var17;
      if (var14 && var16 != null) {
         F = (float)var15.field_1690.method_38521() * 16.0F + 48.0F;
         if (!var15.method_1493()) {
            X += (double)var19;
            w(var19, var2);
            Z(var6, var19);
            CyberspaceModule var20 = I;
            boolean var21 = c && var20.enabled() && var20.R.get();
            dev.purxiy.features.cyberspace.CyberspaceISO88591.update(var16, b, B, v, C, var19, var21);
         }

         g(var8, var15.field_1724, var19);
         N(var10, var15);
         R(var12, var19);
         if (!c) {
            dev.purxiy.features.cyberspace.CyberspaceISO88591.clear();
         } else {
            try {
               dev.purxiy.features.cyberspace.CyberspacePipeline.draw(var15);
            } catch (Throwable var22) {
               metric("draw_failures");
               String var23 = var22.toString();
               if (!var23.equals(u)) {
                  u = var23;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy cyberspace failed", var22);
               }
            }
         }
      } else {
         if (!I.enabled()) {
            c = false;
         }

         Q = 0L;
      }
   }

   private static void w(float var0, long var1) {
      float var6 = 0.0F;
      float var12 = 0.0F;
      float var7 = 0.0F;
      float var13 = 0.0F;
      float var10 = 0.0F;
      byte var4 = ((I.enabled()) ? (byte)1 : (byte)0);
      boolean var3 = false;
      int var10000 = var4;
      boolean var10001 = var3;
      if (var1 >= 0L) {
         if (!var3) {
            if (var4 != 0) {
               boolean var10002;
               label123: {
                  label135: {
                     var10000 = ((c) ? 1 : 0);
                     if (!var3) {
                        if (!c) {
                           c = true;
                           U();
                           U = 0.0F;
                           d = 0.0F;
                           z = Math.max(z, 0.22F);
                           if (!var3) {
                              return;
                           }
                        }

                        var6 = d;
                        var12 = 0.0F;
                        var10002 = var3;
                        if (var1 < 1L) {
                           break label123;
                        }

                        if (var3) {
                           break label135;
                        }

                        float var14;
                        var10000 = (var14 = d - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                     }

                     label115: {
                        if (var10000 > 0) {
                           var6 = d;
                           if (var1 < 1L) {
                              break label115;
                           }

                           d = e(d, var0);
                           if (!var3) {
                              return;
                           }
                        }

                        var6 = U;
                     }

                     var12 = Float.MAX_VALUE;
                  }

                  var10002 = var3;
               }

               label137: {
                  if (!var10002) {
                     if (!(var6 < var12)) {
                        return;
                     }

                     var6 = U;
                     if (var1 > 0L) {
                        if (var3) {
                           break label137;
                        }

                        U = B(U, var0);
                        var6 = U;
                     }

                     var12 = F;
                  }

                  if (!(var6 >= var12)) {
                     return;
                  }

                  var6 = Float.MAX_VALUE;
               }

               U = var6;
               if (!var3) {
                  return;
               }
            }

            var10000 = ((c) ? 1 : 0);
         }

         var10001 = var3;
      }

      label139: {
         label140: {
            label141: {
               if (!var10001) {
                  if (var10000 == 0) {
                     return;
                  }

                  var7 = U;
                  var13 = F;
                  if (var3) {
                     break label141;
                  }

                  float var15;
                  var10000 = (var15 = U - F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
               }

               if (var10000 < 0) {
                  U = e(U, var0);
                  int var8 = ((var3) ? 1 : 0);
                  if (var1 > 0L) {
                     if (!var3) {
                        float var16;
                        var8 = (var16 = U - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                        if (var1 >= 1L) {
                           if (var8 > 0) {
                              return;
                           }

                           var8 = 0;
                        }

                        c = ((var8) != 0);
                     }

                     var8 = ((var3) ? 1 : 0);
                  }

                  if ((var8 == 0)) {
                     return;
                  }
               }

               var7 = d;
               if (var3) {
                  break label140;
               }

               var13 = 0.0F;
            }

            if (var7 <= var13) {
               U();
            }

            var10 = B(d, var0);
            if (var3) {
               break label139;
            }

            d = var10;
            var7 = d;
         }

         float var17;
         var10000 = (var17 = var7 - F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
         if (var1 > 0L) {
            if (var10000 < 0) {
               return;
            }

            var10000 = 0;
         }

         c = ((var10000) != 0);
         var10 = 0.0F;
      }

      d = var10;
   }

   private static float B(float var0, float var1) {
      return var0 + (18.0F + 1.5F * var0) * var1;
   }

   private static float e(float var0, float var1) {
      float var2 = Math.min(var0, F);
      return Math.max(0.0F, var2 - (18.0F + 1.5F * var2) * var1);
   }

   private static void U() {
      x = b;
      p = B;
      j = v;
   }

   private static void Z(long var0, float var2) {
      double[] var10000 = null;
      byte var7 = 0;
      CyberspaceModule var8 = null;
      float var10 = 0.0F;
      double var13 = 0.0;
      CyberspaceModule var4 = I;
      int var5 = 0;
      byte var3 = 0;

      label148: {
         int var12 = 0;
         label125: {
            label133: {
               label123: {
                  while (true) {
                     if (var5 < 4) {
                        if (var3 != 0) {
                           break;
                        }

                        label117: {
                           label116: {
                              label115: {
                                 int var10001;
                                 label136: {
                                    var10000 = M;
                                    var10001 = var5 * 4;
                                    if (var0 > 0L) {
                                       if (var3 != 0) {
                                          break label136;
                                       }

                                       var10001 += 3;
                                    }

                                    if (var0 > 0L) {
                                       if (!(M[var10001] >= 0.0)) {
                                          break label115;
                                       }

                                       var10000 = M;
                                       var10001 = var5 * 4 + 3;
                                    }

                                    var10000[var10001] += (double)(26.0F * var2);
                                    var7 = var3;
                                    if (var0 <= 1L) {
                                       break label117;
                                    }

                                    if (var3 != 0) {
                                       break label116;
                                    }

                                    var10000 = M;
                                    var10001 = var5 * 4 + 3;
                                 }

                                 if (var10000[var10001] > 72.0) {
                                    M[var5 * 4 + 3] = -1.0;
                                 }
                              }

                              var5++;
                           }

                           var7 = var3;
                        }

                        if (var7 == 0) {
                           continue;
                        }
                     }

                     var8 = var4;
                     if (var0 <= 1L) {
                        break label133;
                     }

                     float var14;
                     label137: {
                        var12 = ((var4.enabled()) ? 1 : 0);
                        if (var3 == 0) {
                           if (var12 == 0) {
                              break;
                           }

                           var10 = d;
                           var14 = 0.0F;
                           if (var3 != 0) {
                              break label137;
                           }

                           float var16;
                           var12 = (var16 = d - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                        }

                        if (var12 > 0) {
                           break;
                        }

                        var10 = U;
                        var14 = F;
                     }

                     float var17;
                     var12 = (var17 = var10 - var14) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                     if (var3 != 0) {
                        break label123;
                     }

                     if (var12 >= 0) {
                        var12 = 1;
                        break label123;
                     }
                     break;
                  }

                  var12 = 0;
               }

               var5 = var12;
               var12 = var3;
               if (var0 >= 1L) {
                  if (var3 != 0) {
                     return;
                  }

                  var12 = var5;
               }

               if (var0 < 0L) {
                  break label125;
               }

               if (var12 == 0) {
                  break label148;
               }

               var12 = (var4.X.get() ? 1 : 0);
            }
         }

         double var15;
         label139: {
            if (var3 == 0) {
               if (var12 == 0) {
                  break label148;
               }

               var13 = g;
               if (var0 >= 1L) {
                  var15 = (double)var2;
                  if (var3 != 0) {
                     break label139;
                  }

                  g += var15;
                  var13 = g;
               }

               double var18;
               var12 = (var18 = var13 - var4.P.get()) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
            }

            if (var12 < 0) {
               return;
            }

            g = 0.0;
            var13 = b;
            var15 = B - 1.2;
         }

         scan(var13, var15, v);
         return;
      }

      g = 0.0;
   }

   static void scan(double var0, double var2, double var4) {
      int var6 = 0;
      double var7 = -2.0;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = M[var9 * 4 + 3];
         if (var10 < 0.0) {
            var6 = var9;
            break;
         }

         if (var10 > var7) {
            var7 = var10;
            var6 = var9;
         }
      }

      M[var6 * 4] = var0;
      M[var6 * 4 + 1] = var2;
      M[var6 * 4 + 2] = var4;
      M[var6 * 4 + 3] = 0.0;
      class_638 var12 = class_310.method_1551().field_1687;
      if (var12 != null && I.R.get()) {
         dev.purxiy.features.cyberspace.CyberspaceISO88591.burst(var12, var0, var2 + 0.6, var4);
      }
   }

   private static void y(long var0) {
      int var2 = 0;

      while (true) {
         if (var2 < 4) {
            if (var0 <= 0L) {
               break;
            }

            M[var2 * 4 + 3] = -1.0;
            var2++;
            if (var0 >= 0L) {
               continue;
            }
         }

         g = 0.0;
         break;
      }
   }

   private static void g(@Nullable long var0, class_746 var2, float var3) {
      byte var4;
      int var6;
      label47: {
         z = Math.max(0.0F, z - var3 / 0.42F);
         var4 = 0;
         class_746 var10000 = var2;
         if (var4 == 0) {
            if (var2 == null) {
               var6 = 0;
               break label47;
            }

            var10000 = var2;
         }

         var6 = var10000.field_6235;
      }

      int var5 = var6;
      var6 = var4;
      if (var0 > 1L) {
         if (var4 != 0) {
            return;
         }

         var6 = var5;
      }

      label35: {
         label51: {
            if (var0 > 0L) {
               if (var6 <= L) {
                  break label51;
               }

               var6 = ((I.enabled()) ? 1 : 0);
            }

            if (var4 != 0) {
               break label35;
            }

            if (var6 != 0) {
               var6 = ((I.b.get()) ? 1 : 0);
               if (var4 != 0) {
                  break label35;
               }

               if (var6 != 0) {
                  z = 1.0F;
               }
            }
         }

         var6 = var5;
      }

      L = var6;
   }

   private static void N(long var0, class_310 var2) {
      class_2338 var12 = null;
      byte var3;
      class_239 var4;
      byte var5;
      boolean var9;
      label107: {
         label106: {
            var4 = var2.field_1765;
            var3 = 0;
            var5 = ((i) ? (byte)1 : (byte)0);
            class_239 var10000 = var4;
            if (var3 == 0) {
               if (!(var4 instanceof class_3965)) {
                  break label106;
               }

               var10000 = var4;
            }

            class_3965 var6 = (class_3965)var10000;
            if (var4.method_17783() == class_240.field_1332) {
               var9 = var2.field_1690.field_1842;
               if (var3 != 0) {
                  break label107;
               }

               if (!var2.field_1690.field_1842) {
                  var9 = ((1) != 0);
                  break label107;
               }
            }
         }

         var9 = ((0) != 0);
      }

      i = (var9);
      var9 = ((var3) != 0);
      if (var0 >= 1L) {
         if (var3 != 0) {
            return;
         }

         var9 = i;
      }

      if (var9) {
         class_2338 var8;
         label87: {
            label86: {
               label85: {
                  label112: {
                     int var15;
                     label83: {
                        label113: {
                           var8 = ((class_3965)var4).method_17777();
                           var9 = ((var5) != 0);
                           var15 = var3;
                           if (var0 > 1L) {
                              if (var3 == 0) {
                                 if (var5 == 0) {
                                    break label112;
                                 }

                                 var12 = var8;
                                 var15 = var3;
                                 if (var0 <= 0L) {
                                    break label83;
                                 }

                                 if (var3 != 0) {
                                    break label113;
                                 }

                                 var9 = ((var8.method_10263()) != 0);
                              }

                              var15 = f;
                           }

                           if (var9 != (var15 != 0)) {
                              break label112;
                           }

                           var12 = var8;
                        }

                        var15 = var3;
                     }

                     if (var0 >= 0L) {
                        if (var15 == 0) {
                           if (var12.method_10264() != H) {
                              break label112;
                           }

                           var12 = var8;
                        }

                        var15 = var3;
                     }

                     if (var15 != 0) {
                        break label87;
                     }

                     var9 = ((var12.method_10260()) != 0);
                     if (var0 <= 1L) {
                        break label86;
                     }

                     if (var9 == (EP != 0)) {
                        break label85;
                     }
                  }

                  D = 0.0F;
               }

               f = var8.method_10263();
               var9 = ((var8.method_10264()) != 0);
            }

            H = ((var9) ? 1 : 0);
            var12 = var8;
         }

         EP = var12.method_10260();
         n = 0.0F;
         class_310 var14 = var2;
         if (var3 == 0) {
            if (var2.field_1761 == null) {
               return;
            }

            var14 = var2;
         }

         OutlineMiningAccess var7 = (OutlineMiningAccess)var14.field_1761;
         if (var8.equals(var7.purxiy$destroyBlockPos())) {
            n = Math.max(0.0F, Math.min(var7.purxiy$destroyProgress(), 1.0F));
         }
      } else {
         n = 0.0F;
      }
   }

   private static void R(long var0, float var2) {
      CyberspaceModule var4 = I;
      boolean var3 = false;
      float var5 = a ? 1.0F - (float)Math.exp((double)(-var2) * 6.0) : 1.0F;
      a = true;
      q = q + (var4.j.floatValue() - q) * var5;
      float var10000 = R;
      float var10001 = var4.S.floatValue();
      if (!var3) {
         R = var10000 + (var10001 - R) * var5;
         var10000 = k;
         var10001 = var4.L.get() ? 1.0F : 0.0F;
      }

      var10001 -= k;
      if (!var3) {
         k = var10000 + var10001 * var5;
         var10000 = E;
         var10001 = var4.e.get() ? 1.0F : 0.0F;
      }

      var10001 -= E;
      if (!var3) {
         E = var10000 + var10001 * var5;
         var10000 = S;
         var10001 = var4.H.is("Porcelain") ? 1.0F : 0.0F;
      }

      var10001 -= S;
      if (!var3) {
         S = var10000 + var10001 * var5;
         var10000 = K;
         var10001 = var4.R.get() ? 1.0F : 0.0F;
      }

      K = var10000 + (var10001 - K) * var5;
      D += var2;
   }

   public static void install(CyberspaceModule var0, ModuleContext var1) {
      I = var0;
      J = var1;
   }

   public static void metric(String var0) {
      if (J != null) {
         J.metric(var0, var0.equals("drawn") ? (double)(++Z) : (double)(++m));
      }
   }

   public static void uninstall() {
      long var0 = 73610797078678L;
      long var2 = var0 ^ 72937657813884L;
      boolean var4 = false;
      dev.purxiy.features.cyberspace.CyberspaceISO88591.clear();
      y(var2);
      o = null;
      Y = false;
      c = false;
      I = null;
      J = null;
      Q = 0L;
      a = false;
   }
   static {
      long var9 = 78226375733880L;
      long var11 = var9 ^ 78622481211794L;
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "\u001böotÇä«\u009cuR\u000b8ÍE\u001f\u008e: 55CÄzºÀ·Ö¿\u0080Ü\u0003_`ÚB'°5{Á\u000eYþU\u0017\u0091\u000e\u0011å.\u0016ï¨®\u0015Õc\u001f\u001eO\u0081\tû<éú\u001d\u0018÷Ô4\r¾\u008fà&w\u001fÇ\u007f0`\tËJ";
      int var6 = "\u001böotÇä«\u009cuR\u000b8ÍE\u001f\u008e: 55CÄzºÀ·Ö¿\u0080Ü\u0003_`ÚB'°5{Á\u000eYþU\u0017\u0091\u000e\u0011å.\u0016ï¨®\u0015Õc\u001f\u001eO\u0081\tû<éú\u001d\u0018÷Ô4\r¾\u008fà&w\u001fÇ\u007f0`\tËJ"
         .length();
      char var3 = 14;
      int var14 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var14, var14 + var3);
         int var10001 = -1;

         while (true) {
            char[] var27;
            label47: {
               char[] var17 = var10000.toCharArray();
               int var10003 = var17.length;
               int var8 = 0;
               var27 = var17;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var17;
                  var10004 = var8;
               } else {
                  var27 = var17;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var36 = var17;
                  var10004 = var8;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var8 % 7) {
                     case 0 -> 62;
                     case 1 -> 47;
                     case 2 -> 121;
                     case 3 -> 121;
                     case 4 -> 86;
                     case 5 -> 11;
                     default -> 54;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var27;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var36 = var27;
                     var10004 = var8;
                  }
               }
            }

            String var43 = new String(var27).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var43;
                  if ((var14 += var3) >= var6) {
                     ab = var7;
                     bb = new String[7];
                     long var33 = -8877910987419258244L ^ var9;
                     byte var24 = -1;
                     long var0 = var33;
                     t = (int)var0;
                     e = new Matrix4f();
                     y = new Matrix4f();
                     N = new Vector3f();
                     O = new Vector3f();
                     En = new Vector4f();
                     r = true;
                     F = 256.0F;
                     M = new double[16];
                     q = 0.15F;
                     R = 0.7F;
                     k = 1.0F;
                     E = 1.0F;
                     S = 0.0F;
                     K = 1.0F;
                     y(var11);
                     break label52;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  if (var5 >= var7.length) {
                     ab = var7;
                     bb = new String[7];
                     t = (int)(-8877910987419258244L ^ var9);
                     e = new Matrix4f();
                     y = new Matrix4f();
                     N = new Vector3f();
                     O = new Vector3f();
                     En = new Vector4f();
                     r = true;
                     F = 256.0F;
                     M = new double[16];
                     q = 0.15F;
                     R = 0.7F;
                     k = 1.0F;
                     E = 1.0F;
                     S = 0.0F;
                     K = 1.0F;
                     y(var11);
                     break label52;
                  }
                  var7[var5++] = var43;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label52;
                  }

                  var4 = "\u0016yT\u0010¦(Lo=>\bâ\u009fìÐi\u008c\u009eG²×(2>\u0005¯vÂ\u0019\u0002";
                  var6 = "\u0016yT\u0010¦(Lo=>\bâ\u009fìÐi\u008c\u009eG²×(2>\u0005¯vÂ\u0019\u0002".length();
                  var3 = 24;
                  var14 = -1;
            }

            var10000 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
         }
      }
   }

}
