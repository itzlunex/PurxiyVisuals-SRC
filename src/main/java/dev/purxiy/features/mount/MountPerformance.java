package dev.purxiy.features.mount;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

public final class MountPerformance {
   private static int Y;
   private static int A;
   private static int U;
   private static long y;
   private static final double j = 70.0;
   private static float[] b;
   private static GpuTexture[] O;
   private static GpuTextureView[] u;
   private static boolean[] X;
   private static ByteBuffer M;
   private static CompletableFuture<MountPerformance.Inner_f> I;
   private static class_638 L;
   private static long T;
   private static int f;
   private static boolean n;
   private static final String[] a;
   private static final String[] c;
   private static long[] d;
   private static Integer[] e;

   private MountPerformance() {
   }

   public static boolean capturing() {
      return false;
   }

   public static void devEnabled(boolean var0) {
      n = var0;
   }

   static void update(float var0, MountPipeline3.v var1) {
      long var2 = 3850668671397L;
      long var4 = var2 ^ 84237487800784L;
      long var6 = var2 ^ 127468650448327L;
      long var8 = var2 ^ 95198952975754L;
      int var10 = (int)((var2 ^ 119926370413899L) >>> 32);
      long var11 = (var2 ^ 119926370413899L) << 32 >>> 32;
      long var13 = var2 ^ 113336739957741L;
      class_310 var15 = class_310.method_1551();
      if (I != null && I.isDone()) {
         MountPerformance.Inner_f var16 = null;

         try {
            var16 = I.join();
         } catch (RuntimeException var34) {
         }

         I = null;
         if (var16 != null) {
            k(var13, var16);
         }
      }

      if (var15.field_1687 != L) {
         L = var15.field_1687;
         Arrays.fill(X, false);
      }

      long var35 = System.nanoTime();
      if (I == null && var35 >= T && var15.field_1687 != null && var15.field_1724 != null && n) {
         if (!dev.purxiy.features.mount.MountDrawn.K.B.is("Performance")) {
            List var18 = dev.purxiy.features.mount.MountSounds2.spec().mirrors();
            int var19 = Math.min(var18.size(), 3);
            int var20 = -1;

            for (int var21 = 0; var21 < var19 && var20 < 0; var21++) {
               int var22 = (f + var21) % var19;
               if (d(var4, (MountVehicles.g)var18.get(var22), var0)) {
                  var20 = var22;
               }
            }

            if (var20 < 0) {
               return;
            }

            f = (var20 + 1) % var19;
            T = var35 + 45000000L;
            MountVehicles.g var36 = (MountVehicles.g)var18.get(var20);
            Vector3f var37 = var36.center();
            class_243 var23 = MountPipeline.worldPoint(var37.x, var37.y, var37.z, var0);
            float var24 = dev.purxiy.features.mount.MountSounds2.yaw(var0) + var36.yaw();
            float var25 = var36.fov();
            float var26 = Math.clamp(var36.width() / var36.height(), 1.5F, 4.2F);
            int var27 = var20;
            int var28 = Math.round(48.0F * var26);
            float var29 = Math.clamp(var1.z, 0.0F, 1.0F);
            int var30 = w(var6, var1.b);
            int var31 = w(var6, var1.Y);
            List var32 = r(var15, var8, var23);
            class_638 var33 = var15.field_1687;
            I = dev.purxiy.features.mount.MountHelper_U.submit(
               () -> {
                  long var14 = (long)var10 << 32 | var11 << 32 >>> 32;
                  int var16x = (int)((var14 ^ 76452603665999L) >>> 48);
                  long var17 = (var14 ^ 76452603665999L) << 16 >>> 16;
                  return h(
                     var33, (short)var16x, var27, var28, a(31926, 1543407786167766834L ^ var14), var23, var24, var25, var26, var29, var30, var17, var31, var32
                  );
               }
            );
            return;
         }
      }
   }

   private static boolean d(long var0, MountVehicles.g var2, float var3) {
      class_4184 var5 = class_310.method_1551().field_1773.method_19418();
      Vector3f var6 = var2.center();
      boolean var4 = false;
      class_243 var7 = MountPipeline.worldPoint(var6.x, var6.y, var6.z, var3).method_1020(var5.method_71156()).method_1029();
      Vector3fc var8 = var5.method_19335();
      double var9;
      int var10000 = (var9 = var7.field_1352 * (double)var8.x() + var7.field_1351 * (double)var8.y() + var7.field_1350 * (double)var8.z() - 0.3) == 0.0
         ? 0
         : (var9 < 0.0 ? -1 : 1);
      if (!var4) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return var10000 != 0;
   }

   private static List r(class_310 var0, long var1, class_243 var3) {
      ArrayList var5 = new ArrayList();
      boolean var4 = false;
      Iterator var6 = var0.field_1687.method_18112().iterator();

      label70:
      while (true) {
         int var10000 = ((var6.hasNext()) ? 1 : 0);

         while ((var10000) != 0) {
            class_1297 var7 = (class_1297)var6.next();
            class_1297 var8 = var7;
            short var10001 = ((var4) ? (short)1 : (short)0);
            if (var1 > 1L) {
               if (!var4) {
                  if (var7 == var0.field_1724) {
                     continue label70;
                  }

                  var8 = var7;
               }

               var10001 = ((var4) ? (short)1 : (short)0);
            }

            if (var1 > 1L) {
               if ((var10001 == 0)) {
                  var10000 = ((var8 instanceof class_1309) ? 1 : 0);
                  if (var1 < 1L) {
                     continue;
                  }

                  if ((var10000 == 0)) {
                     continue label70;
                  }

                  var8 = var7;
               }

               var10001 = ((var4) ? (short)1 : (short)0);
            }

            if ((var10001 == 0)) {
               var10000 = ((var8.method_5767()) ? 1 : 0);
               if (var1 < 1L) {
                  continue;
               }

               if ((var10000) != 0) {
                  continue label70;
               }

               var8 = var7;
            }

            if (var8.method_5707(var3) > 4900.0) {
               continue label70;
            }

            MountPerformance.r var10 = null;
            class_238 var10003 = var7.method_5829();
            int var12;
            if (var7 instanceof class_1657) {
               short var10004 = 21603;
               long var10005 = 1387055846991980348L ^ var1;
               var12 = 5009320;
            } else {
               short var13 = 20833;
               long var14 = 1668532259958088253L ^ var1;
               var12 = 8022616;
            }

            var10 = new MountPerformance.r(var10003, var12);
            var10000 = ((var5.add(var10)) ? 1 : 0);
            if (var1 > 1L) {
               var10000 = var5.size();
               var10001 = 5961;
               long var10002 = 5854191270630368280L ^ var1;
               if (var10000 >= 32) {
                  return var5;
               }

               var10000 = ((var4) ? 1 : 0);
            }

            if (var1 > 0L) {
               if ((var10000) != 0) {
                  return var5;
               }
               continue label70;
            }
         }

         return var5;
      }
   }

   private static int w(long var0, Vector3f var2) {
      long var3 = var0 ^ 15820317143371L;
      int var10000 = R(var3, var2.x);
      int var10001 = 28702;
      long var10002 = 622619333935491850L ^ var0;
      var10000 <<= 16;
      var10001 = R(var3, var2.y);
      short var7 = 1582;
      long var10003 = 4363554470602251559L ^ var0;
      return var10000 | var10001 << 8 | R(var3, var2.z);
   }

   private static int R(long var0, float var2) {
      long var10000 = (long)Math.round((float)Math.pow((double)Math.max(0.0F, var2), 0.45454545454545453) * 255.0F);
      short var10002 = 19463;
      long var10003 = 7532813182728824412L ^ var0;
      return Math.clamp(var10000, 0, 255);
   }

   private static MountPerformance.Inner_f h(
      class_638 var0,
      short var1,
      int var2,
      int var3,
      int var4,
      class_243 var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      long var11,
      int var13,
      List var14
   ) {
      byte var85 = 0;
      int var87 = 0;
      long var15 = (long)var1 << 48 | var11 << 16 >>> 16;
      long var17 = var15 ^ 94429325333911L;
      int var19 = (int)((var15 ^ 138136469936537L) >>> 56);
      long var20 = (var15 ^ 138136469936537L) << 8 >>> 8;
      long var22 = var15 ^ 20862627059302L;
      MountISO885914.l var25 = new MountISO885914.l();
      double var26 = Math.toRadians((double)var6);
      double var28 = Math.toRadians(4.0);
      double var30 = Math.sin(var26);
      double var32 = Math.cos(var26);
      double var34 = Math.sin(var28);
      double var36 = Math.cos(var28);
      double var38 = -var30 * var36;
      byte var24 = 0;
      double var40 = -var34;
      double var42 = var32 * var36;
      double var44 = -var32;
      double var46 = -var30;
      double var48 = -var30 * var34;
      double var50 = var36;
      double var52 = var32 * var34;
      double var54 = Math.tan(Math.toRadians((double)var7) / 2.0);
      double var56 = var54 * (double)var8;
      int[] var58 = new int[var3 * var4];
      int var59 = 0;

      while (var59 < var4) {
         double var10000 = (1.0 - 2.0 * ((double)var59 + 0.5) / (double)var4) * var54;

         label108:
         while (true) {
            double var60 = var10000;

            label106:
            do {
               int var62 = 0;

               label103:
               do {
                  int var84 = var62;

                  int var73;
                  double var74;
                  double var81;
                  double var82;
                  double var83;
                  do {
                     if (var84 >= var3) {
                        continue label106;
                     }

                     double var63 = (2.0 * ((double)var62 + 0.5) / (double)var3 - 1.0) * var56;
                     var81 = var38 + var44 * var63 + var48 * var60;
                     var82 = var40 + var50 * var60;
                     var83 = var42 + var46 * var63 + var52 * var60;
                     double var71 = Math.sqrt(var81 * var81 + var82 * var82 + var83 * var83);
                     var81 /= var71;
                     var10000 = var82 / var71;
                     if (var24 != 0) {
                        continue label108;
                     }

                     var82 = var10000;
                     var83 /= var71;
                     var73 = var25.trace(
                        var0, var5.field_1352, var5.field_1351, var5.field_1350, var81, var82, var83, var9, 70.0, a(6456, 7696632575010370804L ^ var15)
                     );
                     var74 = var25.distance();
                     var84 = -1;
                  } while (var1 < 0);

                  int var76 = -1;
                  Iterator var77 = var14.iterator();

                  while (true) {
                     if (var77.hasNext()) {
                        MountPerformance.r var78 = (MountPerformance.r)var77.next();
                        var85 = var24;
                        if (var11 <= 1L) {
                           continue label103;
                        }

                        double var79 = O(var78.B, var5.field_1352, var5.field_1351, var5.field_1350, var81, var17, var82, var83, var74);
                        if (var24 != 0) {
                           break;
                        }

                        label94: {
                           label93: {
                              label119: {
                                 var10000 = var79;
                                 double var10001 = 0.0;
                                 if (var24 == 0) {
                                    double var90;
                                    var87 = (((var90 = var79 - 0.0) == 0.0 ? 0 : (var90 < 0.0 ? -1 : 1)));
                                    if (var1 < 0) {
                                       break label94;
                                    }

                                    if (var87 < 0) {
                                       break label93;
                                    }

                                    var10000 = var79;
                                    if (var24 != 0) {
                                       break label119;
                                    }

                                    var10001 = var74;
                                 }

                                 double var91;
                                 var87 = (((var91 = var10000 - var10001) == 0.0 ? 0 : (var91 < 0.0 ? -1 : 1)));
                                 if (var1 < 0) {
                                    break label94;
                                 }

                                 if (var87 >= 0) {
                                    break label93;
                                 }

                                 var10000 = var79;
                              }

                              var74 = var10000;
                              var76 = var78.C;
                           }

                           var87 = ((var24));
                        }

                        if ((var87 == 0)) {
                           continue;
                        }
                     }

                     if (var1 >= 0) {
                        int var88;
                        int var89;
                        label71: {
                           var88 = var59 * var3;
                           var89 = var62;
                           int var10003 = var24;
                           if (var11 > 0L) {
                              if (var24 == 0) {
                                 var88 += var62;
                                 var89 = var76;
                                 if (var1 < 0) {
                                    break label71;
                                 }

                                 if (var76 >= 0) {
                                    var89 = var76;
                                    break label71;
                                 }

                                 var89 = var73;
                              }

                              var10003 = i(var22, var82, var10, var13);
                           }

                           var89 = c(var89, var10003, (byte)var19, var20);
                        }

                        var58[var88] = var89;
                        var62++;
                     }
                     break;
                  }

                  var85 = var24;
               } while (var85 == 0);
            } while (var11 < 0L);

            var59++;
            if (var24 != 0) {
               return new MountPerformance.Inner_f(var2, var3, var4, var58);
            }
            break;
         }
      }

      return new MountPerformance.Inner_f(var2, var3, var4, var58);
   }

   private static double O(class_238 var0, double var1, double var3, double var5, double var7, long var9, double var11, double var13, double var15) {
      double var40 = 0.0;
      double var41 = 0.0;
      double var18;
      double var20;
      double var35;
      boolean var42;
      label163: {
         boolean var17;
         label175: {
            label176: {
               label160: {
                  label159: {
                     label158: {
                        label177: {
                           label178: {
                              label179: {
                                 label154: {
                                    label153: {
                                       label152: {
                                          label180: {
                                             label181: {
                                                var18 = 0.0;
                                                var20 = var15;
                                                var17 = false;
                                                var35 = var7;
                                                if (var9 >= 1L) {
                                                   if (var17) {
                                                      break label181;
                                                   }

                                                   var35 = Math.abs(var7);
                                                }

                                                if (var9 >= 1L) {
                                                   if (var35 < 1.0E-9) {
                                                      if (var17) {
                                                         return var1;
                                                      }

                                                      if (var1 < var0.field_1323) {
                                                         return -1.0;
                                                      }

                                                      var35 = var1;
                                                      var42 = var17;
                                                      if (var9 <= 0L) {
                                                         break label154;
                                                      }

                                                      if (var17) {
                                                         break label153;
                                                      }

                                                      if (var1 > var0.field_1320) {
                                                         return -1.0;
                                                      }
                                                      break label180;
                                                   }

                                                   var35 = var0.field_1323 - var1;
                                                }

                                                var35 /= var7;
                                             }

                                             double var22 = var35;
                                             var35 = var0.field_1320;
                                             if (var9 > 0L) {
                                                var35 = var0.field_1320 - var1;
                                                var40 = var7;
                                                if (var17) {
                                                   break label179;
                                                }

                                                var35 /= var7;
                                             }

                                             double var24 = var35;
                                             var35 = Math.max(var18, Math.min(var22, var24));
                                             if (var9 < 1L) {
                                                break label152;
                                             }

                                             var18 = var35;
                                             var20 = Math.min(var15, Math.max(var22, var24));
                                             if (var18 > var20) {
                                                return -1.0;
                                             }
                                          }

                                          var35 = var11;
                                       }

                                       var35 = Math.abs(var35);
                                    }

                                    var42 = var17;
                                 }

                                 if (var42) {
                                    break label178;
                                 }

                                 var40 = 1.0E-9;
                              }

                              if (var35 < var40) {
                                 if (var17) {
                                    return var3;
                                 }

                                 if (var3 < var0.field_1322) {
                                    return -1.0;
                                 }

                                 var35 = var3;
                                 var42 = var17;
                                 if (var9 <= 0L) {
                                    break label160;
                                 }

                                 if (var17) {
                                    break label159;
                                 }

                                 if (var3 > var0.field_1325) {
                                    return -1.0;
                                 }
                                 break label177;
                              }

                              var35 = var0.field_1322;
                              if (var9 > 1L) {
                                 var41 = var3;
                                 if (var17) {
                                    break label176;
                                 }

                                 var35 = var0.field_1322 - var3;
                              }

                              var35 /= var11;
                           }

                           double var27 = var35;
                           var35 = var0.field_1325 - var3;
                           if (var9 <= 1L) {
                              break label158;
                           }

                           double var29 = var35 / var11;
                           var18 = Math.max(var18, Math.min(var27, var29));
                           var20 = Math.min(var20, Math.max(var27, var29));
                           if (var18 > var20) {
                              return -1.0;
                           }
                        }

                        var35 = var13;
                     }

                     var35 = Math.abs(var35);
                  }

                  var42 = var17;
               }

               if (var9 <= 1L) {
                  break label163;
               }

               if (var42) {
                  break label175;
               }

               var41 = 1.0E-9;
            }

            if (var35 < var41) {
               if (var17) {
                  return var5;
               }

               if (var5 < var0.field_1321) {
                  return -1.0;
               }

               if (var17) {
                  return var5;
               }

               if (var5 > var0.field_1324) {
                  return -1.0;
               }

               return var18;
            }

            var35 = (var0.field_1321 - var5) / var13;
         }

         var42 = var17;
      }

      if (var42) {
         return var35;
      } else {
         double var28 = var35;
         double var30 = (var0.field_1324 - var5) / var13;
         if (var9 <= 1L) {
            return var18;
         } else {
            var18 = Math.max(var18, Math.min(var28, var30));
            var20 = Math.min(var20, Math.max(var28, var30));
            return var18 > var20 ? -1.0 : var18;
         }
      }
   }

   private static int i(long var0, double var2, int var4, int var5) {
      float var8;
      label14: {
         boolean var6 = false;
         double var10000 = var2;
         double var10001 = 0.0;
         if (var0 >= 0L) {
            if (var2 <= 0.0) {
               var8 = 0.0F;
               break label14;
            }

            var10000 = Math.min(1.0, var2 * 1.15);
            var10001 = 0.58;
         }

         var8 = (float)Math.pow(var10000, var10001);
      }

      float var7 = var8;
      return K(
               var5 >> a(28702, 622540673155238831L ^ var0) & a(21037, 1966472691196176774L ^ var0),
               var4 >> a(28702, 622540673155238831L ^ var0) & a(19463, 7532739057762777010L ^ var0),
               var7
            )
            << a(28702, 622540673155238831L ^ var0)
         | K(
               var5 >> a(1582, 4363491205266668930L ^ var0) & a(19463, 7532739057762777010L ^ var0),
               var4 >> a(1582, 4363491205266668930L ^ var0) & a(19463, 7532739057762777010L ^ var0),
               var7
            )
            << a(1582, 4363491205266668930L ^ var0)
         | K(var5 & a(19463, 7532739057762777010L ^ var0), var4 & a(19463, 7532739057762777010L ^ var0), var7);
   }

   private static int K(int var0, int var1, float var2) {
      return Math.round((float)var0 + (float)(var1 - var0) * var2);
   }

   private static int c(int var0, int var1, byte var2, long var3) {
      long var5 = (long)var2 << 56 | var3 << 8 >>> 8;
      int var7 = var0 >>> a(22768, 5507534795730037929L ^ var5);
      return Math.min(
               a(19463, 7532768560132143181L ^ var5),
               (var0 >> a(28702, 622581050449036368L ^ var5) & a(19463, 7532768560132143181L ^ var5))
                  + (var1 >> a(28702, 622581050449036368L ^ var5) & a(19463, 7532768560132143181L ^ var5)) * var7 / a(19463, 7532768560132143181L ^ var5)
            )
            << a(28702, 622581050449036368L ^ var5)
         | Math.min(
               a(19463, 7532768560132143181L ^ var5),
               (var0 >> a(1582, 4363516876516815485L ^ var5) & a(19463, 7532768560132143181L ^ var5))
                  + (var1 >> a(1582, 4363516876516815485L ^ var5) & a(19463, 7532768560132143181L ^ var5)) * var7 / a(19463, 7532768560132143181L ^ var5)
            )
            << a(1582, 4363516876516815485L ^ var5)
         | Math.min(
            a(19463, 7532768560132143181L ^ var5),
            (var0 & a(19463, 7532768560132143181L ^ var5)) + (var1 & a(19463, 7532768560132143181L ^ var5)) * var7 / a(19463, 7532768560132143181L ^ var5)
         );
   }

   private static void k(long var0, MountPerformance.Inner_f var2) {
      int var0x = 0;
      int var1 = 0;
      byte var6;
      int var7;
      GpuDevice var8;
      int var15;
      label124: {
         MountPerformance.Inner_f var22;
         label123: {
            label135: {
               int var3;
               int var4;
               int var5;
               label128: {
                  long var10001 = var0 ^ 113109816439454L;
                  var3 = (int)((var0 ^ 113109816439454L) >>> 48);
                  var4 = (int)((var0 ^ 113109816439454L) << 16 >>> 48);
                  var5 = (int)(var10001 << 32 >>> 32);
                  var7 = var2.K;
                  var6 = 0;
                  var8 = RenderSystem.getDevice();
                  GpuTexture[] var10000 = O;
                  if (var6 == 0) {
                     if (O[var7] == null) {
                        break label128;
                     }

                     var10000 = O;
                  }

                  GpuTexture var14 = var10000[var7];
                  byte var20 = 0;
                  if (var6 == 0) {
                     if (var14.getWidth(0) != var2.p) {
                        break label128;
                     }

                     var14 = O[var7];
                     var20 = 0;
                  }

                  var15 = var14.getHeight(var20);
                  int var21 = var6;
                  if (var0 > 1L) {
                     if (var6 != 0) {
                        break label124;
                     }

                     var22 = var2;
                     if (var0 <= 1L) {
                        break label123;
                     }

                     var21 = var2.s;
                  }

                  if (var15 == var21) {
                     break label135;
                  }
               }

               label107: {
                  GpuTextureView[] var16 = u;
                  int var23 = var7;
                  if (var6 == 0) {
                     if (u[var7] == null) {
                        break label107;
                     }

                     var16 = u;
                     var23 = var7;
                  }

                  var16[var23].close();
               }

               GpuTexture[] var17 = O;
               int var24 = var6;
               if (var0 > 1L) {
                  if (var6 == 0) {
                     label97: {
                        int var25 = var7;
                        if (var0 > 0L) {
                           if (O[var7] == null) {
                              break label97;
                           }

                           var17 = O;
                           var25 = var7;
                        }

                        var17[var25].close();
                     }

                     var17 = O;
                  }

                  var24 = var7;
               }

               var17[var24] = var8.createTexture(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  long var3x = (long)var0x << 48 | (long)var1 << 48 >>> 16 | (long)var5 << 32 >>> 32;
                  return a(1477421040 - (char)-26145, -1477421040 - -((char)-23895), (int)var3x);
               }), 5, TextureFormat.RGBA8, var2.p, var2.s, 1, 1);
               u[var7] = var8.createTextureView(O[var7]);
            }

            var15 = var2.p;
            var22 = var2;
         }

         var15 = var15 * var22.s * 4;
      }

      label82: {
         label131: {
            int var9 = var15;
            ByteBuffer var18 = M;
            byte var26 = var6;
            if (var0 >= 0L) {
               if (var6 == 0) {
                  if (M != null) {
                     if (var6 != 0) {
                        break label82;
                     }

                     if (M.capacity() >= var9) {
                        break label131;
                     }
                  }

                  var18 = M;
               }

               var26 = var6;
            }

            if (var26 == 0) {
               if (var18 != null) {
                  MemoryUtil.memFree(M);
               }

               var18 = MemoryUtil.memAlloc(var9);
            }

            M = var18;
         }

         M.clear();
      }

      int[] var10 = var2.U;
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         if (var12 < var11) {
            int var13 = var10[var12];
            if (var0 < 0L) {
               return;
            }

            short var10002 = 31854;
            long var10003 = 9172055818911033683L ^ var0;
            ByteBuffer var19 = M.put((byte)(var13 >> 16));
            var10002 = 1582;
            var10003 = 4363532114685186829L ^ var0;
            var19.put((byte)(var13 >> 8)).put((byte)var13).put((byte)-1);
            if (var6 != 0) {
               break;
            }

            var12++;
            if (var6 == 0) {
               continue;
            }
         }

         if (var0 <= 1L) {
            return;
         }

         M.flip();
         break;
      }

      var8.createCommandEncoder().writeToTexture(O[var7], M, class_1012.field_4997, 0, 0, 0, 0, var2.p, var2.s);
      X[var7] = true;
   }

   public static void render(WorldRenderContext var0, Matrix4f var1) {
      long var2 = 64567042143260L;
      long var4 = var2 ^ 114439856154285L;
      if (MountPipeline.cockpitActive()) {
         List var6 = dev.purxiy.features.mount.MountSounds2.spec().mirrors();

         for (int var7 = 0; var7 < Math.min(3, var6.size()); var7++) {
            if (X[var7] && u[var7] != null) {
               MountVehicles.g var8 = (MountVehicles.g)var6.get(var7);
               dev.purxiy.features.mount.MountPipeline2.draw(
                  var0,
                  u[var7],
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  var1,
                  l(var4, var8),
                  b,
                  0.1F,
                  0.9F,
                  var8.inner() ? 0.1F : 0.22F
               );
            }
         }
      }
   }

   public static void close() {
      for (int var0 = 0; var0 < 3; var0++) {
         if (u[var0] != null) {
            u[var0].close();
         }

         if (O[var0] != null) {
            O[var0].close();
         }

         u[var0] = null;
         O[var0] = null;
         X[var0] = false;
      }

      if (M != null) {
         MemoryUtil.memFree(M);
      }

      M = null;
      if (I != null) {
         I.cancel(false);
      }

      I = null;
      L = null;
      T = 0L;
      f = 0;
   }

   private static float[] l(long var0, MountVehicles.g var2) {
      long var3 = var0 ^ 107583997338040L;
      boolean var5 = false;
      Vector3f var10000 = var2.tl();
      if (var0 > 1L) {
         if (var10000 != null) {
            Vector3f var6 = var2.tl();
            short var9 = 6026;
            Vector3f var7 = var2.tr();
            long var10001 = 7829218746560272962L ^ var0;
            Vector3f var8 = var2.bl();
            float[] var10 = new float[]{var6.x, var6.y, var6.z, var7.x, var7.y, var7.z, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
            short var10002 = 19142;
            long var10003 = 7544172604854535948L ^ var0;
            var10[6] = var7.x + var8.x - var6.x;
            var10002 = 2815;
            var10003 = 8435091624411907898L ^ var0;
            var10[7] = var7.y + var8.y - var6.y;
            var10002 = 20274;
            var10003 = 7479402109068182240L ^ var0;
            var10[8] = var7.z + var8.z - var6.z;
            var10002 = 9377;
            var10003 = 635887096556317032L ^ var0;
            var10[9] = var8.x;
            var10002 = 13309;
            var10003 = 2089849166677999155L ^ var0;
            var10[10] = var8.y;
            var10002 = 2074;
            var10003 = 6097554890619995601L ^ var0;
            var10[11] = var8.z;
            return var10;
         }

         var10000 = var2.center();
      }

      return j(var10000.x, var2.center().y, var3, var2.center().z, var2.width(), var2.height());
   }

   private static float[] j(float var0, float var1, long var2, float var4, float var5, float var6) {
      short var10000 = 10525;
      long var10001 = 1538396154822624611L ^ var2;
      float[] var7 = new float[]{
         var0 + var5 / 2.0F, var1 + var6 / 2.0F, var4, var0 - var5 / 2.0F, var1 + var6 / 2.0F, var4, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F
      };
      short var10002 = 829;
      long var10003 = 8111772228556697436L ^ var2;
      var7[6] = var0 - var5 / 2.0F;
      var10002 = 12855;
      var10003 = 6650319053122182723L ^ var2;
      var7[7] = var1 - var6 / 2.0F;
      var10002 = 1582;
      var10003 = 4363485248455453260L ^ var2;
      var7[8] = var4;
      var10002 = 733;
      var10003 = 8600922911491010234L ^ var2;
      var7[9] = var0 + var5 / 2.0F;
      var10002 = 18948;
      var10003 = 5578080745716901474L ^ var2;
      var7[10] = var1 - var6 / 2.0F;
      var10002 = 15899;
      var10003 = 5125167864196600443L ^ var2;
      var7[11] = var4;
      return var7;
   }
   static {
      _vf_static: {
      String[] var15 = new String[2];
      int var13 = 0;
      String var12 = "¨|¥B@\\\u00adÐ\u000308ôS\u000bh;½¦E\u0016\u0086ÿ\u0085I\u0018";
      int var14 = "¨|¥B@\\\u00adÐ\u000308ôS\u000bh;½¦E\u0016\u0086ÿ\u0085I\u0018".length();
      char var11 = '\r';
      int var10 = -1;

      while (true) {
         char[] var37;
         label56: {
            char[] var10001 = var12.substring(++var10, var10 + var11).toCharArray();
            int var10003 = var10001.length;
            int var16 = 0;
            var37 = var10001;
            int var24 = var10003;
            char[] var47;
            int var10004;
            if (var10003 <= 1) {
               var47 = var10001;
               var10004 = var16;
            } else {
               var37 = var10001;
               var24 = var10003;
               if (var10003 <= var16) {
                  break label56;
               }

               var47 = var10001;
               var10004 = var16;
            }

            while (true) {
               var47[var10004] = (char)(var47[var10004] ^ switch (var16 % 7) {
                  case 0 -> 39;
                  case 1 -> 123;
                  case 2 -> 124;
                  case 3 -> 1;
                  case 4 -> 46;
                  case 5 -> 58;
                  default -> 4;
               });
               var16++;
               if (var24 == 0) {
                  var10004 = var24;
                  var47 = var37;
               } else {
                  if (var24 <= var16) {
                     break;
                  }

                  var47 = var37;
                  var10004 = var16;
               }
            }
         }

         String var54 = new String(var37).intern();
         int var28 = -1;
         var15[var13++] = var54;
         if ((var10 += var11) >= var14) {
            a = var15;
            c = new String[2];
            long var2 = 70882717959276L;
            long[] var8 = new long[27];
            int var5 = 0;
            String var6 = "\róæcòÊ\u0011×q\u0089¬X{\u0085S\u0007U\u008cô\u0014\u008fÑL\u0093\u008c¡À\\e\"ÿ¼GCf\u0005\u0003 häC«\f\u001a\u0080_L{\u0095¥Ä\u0017ãñi!c¤«G;ðQ\u008a\u0092:Ò*\u0016,`&ÉWË\u008c\u0012©\u0097æ\u0000W»{Ä|Z³K®\u00ad\u0013¾\u009b`×p\u008erm«ªò\nÍ\r>]ø¦+\u0014ï\u0091\u00031\u0090\u009b§g¥4gO®\u00adQà¶ÒÐ\t¿u]!\u0094t\u001e\u001aè+§\u0080W\u009c\"ªà\u0002å\u0015]qÅWa\u00adX?p\u00837é'K\u0091\rgH¤\n8]ÙÖ\u001a(M DHB»:\u009cÐY2A\u0089Ò\u000b¬'\u0010\u00ad\r\u00945";
            int var7 = "\róæcòÊ\u0011×q\u0089¬X{\u0085S\u0007U\u008cô\u0014\u008fÑL\u0093\u008c¡À\\e\"ÿ¼GCf\u0005\u0003 häC«\f\u001a\u0080_L{\u0095¥Ä\u0017ãñi!c¤«G;ðQ\u008a\u0092:Ò*\u0016,`&ÉWË\u008c\u0012©\u0097æ\u0000W»{Ä|Z³K®\u00ad\u0013¾\u009b`×p\u008erm«ªò\nÍ\r>]ø¦+\u0014ï\u0091\u00031\u0090\u009b§g¥4gO®\u00adQà¶ÒÐ\t¿u]!\u0094t\u001e\u001aè+§\u0080W\u009c\"ªà\u0002å\u0015]qÅWa\u00adX?p\u00837é'K\u0091\rgH¤\n8]ÙÖ\u001a(M DHB»:\u009cÐY2A\u0089Ò\u000b¬'\u0010\u00ad\r\u00945"
               .length();
            int var4 = 0;

            label40:
            while (true) {
               var28 = var4;
               var4 += 8;
               byte[] var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var8;
               var28 = var5++;
               long var42 = ((long)var9[0] & 255L) << 56
                  | ((long)var9[1] & 255L) << 48
                  | ((long)var9[2] & 255L) << 40
                  | ((long)var9[3] & 255L) << 32
                  | ((long)var9[4] & 255L) << 24
                  | ((long)var9[5] & 255L) << 16
                  | ((long)var9[6] & 255L) << 8
                  | (long)var9[7] & 255L;
               byte var55 = -1;

               while (true) {
                  long var58 = var42 ^ var2;
                  switch (var55) {
                     case 0:
                        var10000[var28] = var58;
                        if (var4 >= var7) {
                           d = var8;
                           e = new Integer[27];
                           short var19 = 414;
                           A = 48;
                           short var20 = 2746;
                           U = 32;
                           short var21 = 26770;
                           Y = 3;
                           long var44 = 70882690539820L ^ var2;
                           byte var35 = -1;
                           long var0 = var44;
                           y = var0;
                           b = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
                           O = new GpuTexture[3];
                           u = new GpuTextureView[3];
                           X = new boolean[3];
                           n = true;
                           break _vf_static;
                        }
                        break;
                     default:
                        var10000[var28] = var58;
                        if (var4 < var7) {
                           continue label40;
                        }

                        var6 = "\u001d<ù7¸ý3\u009fî<#\u009a$Ö\u0003å";
                        var7 = "\u001d<ù7¸ý3\u009fî<#\u009a$Ö\u0003å".length();
                        var4 = 0;
                  }

                  int var31 = var4;
                  var4 += 8;
                  var9 = var6.substring(var31, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var8;
                  var28 = var5++;
                  var42 = ((long)var9[0] & 255L) << 56
                     | ((long)var9[1] & 255L) << 48
                     | ((long)var9[2] & 255L) << 40
                     | ((long)var9[3] & 255L) << 32
                     | ((long)var9[4] & 255L) << 24
                     | ((long)var9[5] & 255L) << 16
                     | ((long)var9[6] & 255L) << 8
                     | (long)var9[7] & 255L;
                  var55 = 0;
               }
            }
         }

         var11 = var12.charAt(var10);
      }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -2361) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 75;
            case 1 -> 116;
            case 2 -> 43;
            case 3 -> 38;
            case 4 -> 139;
            case 5 -> 29;
            case 6 -> 207;
            case 7 -> 147;
            case 8 -> 127;
            case 9 -> 190;
            case 10 -> 30;
            case 11 -> 32;
            case 12 -> 47;
            case 13 -> 79;
            case 14 -> 90;
            case 15 -> 231;
            case 16 -> 18;
            case 17 -> 92;
            case 18 -> 247;
            case 19 -> 229;
            case 20 -> 74;
            case 21 -> 251;
            case 22 -> 83;
            case 23 -> 181;
            case 24 -> 191;
            case 25 -> 182;
            case 26 -> 167;
            case 27 -> 48;
            case 28 -> 102;
            case 29 -> 152;
            case 30 -> 170;
            case 31 -> 114;
            case 32 -> 151;
            case 33 -> 156;
            case 34 -> 98;
            case 35 -> 195;
            case 36 -> 216;
            case 37 -> 34;
            case 38 -> 148;
            case 39 -> 137;
            case 40 -> 124;
            case 41 -> 215;
            case 42 -> 117;
            case 43 -> 165;
            case 44 -> 208;
            case 45 -> 6;
            case 46 -> 222;
            case 47 -> 136;
            case 48 -> 112;
            case 49 -> 158;
            case 50 -> 178;
            case 51 -> 135;
            case 52 -> 194;
            case 53 -> 113;
            case 54 -> 55;
            case 55 -> 63;
            case 56 -> 210;
            case 57 -> 235;
            case 58 -> 134;
            case 59 -> 3;
            case 60 -> 133;
            case 61 -> 214;
            case 62 -> 4;
            case 63 -> 143;
            case 64 -> 199;
            case 65 -> 234;
            case 66 -> 96;
            case 67 -> 192;
            case 68 -> 237;
            case 69 -> 198;
            case 70 -> 228;
            case 71 -> 138;
            case 72 -> 99;
            case 73 -> 51;
            case 74 -> 2;
            case 75 -> 239;
            case 76 -> 95;
            case 77 -> 236;
            case 78 -> 149;
            case 79 -> 78;
            case 80 -> 126;
            case 81 -> 37;
            case 82 -> 196;
            case 83 -> 212;
            case 84 -> 87;
            case 85 -> 173;
            case 86 -> 84;
            case 87 -> 49;
            case 88 -> 67;
            case 89 -> 185;
            case 90 -> 24;
            case 91 -> 85;
            case 92 -> 103;
            case 93 -> 157;
            case 94 -> 238;
            case 95 -> 121;
            case 96 -> 230;
            case 97 -> 244;
            case 98 -> 35;
            case 99 -> 8;
            case 100 -> 205;
            case 101 -> 200;
            case 102 -> 211;
            case 103 -> 71;
            case 104 -> 88;
            case 105 -> 132;
            case 106 -> 97;
            case 107 -> 22;
            case 108 -> 140;
            case 109 -> 65;
            case 110 -> 246;
            case 111 -> 177;
            case 112 -> 217;
            case 113 -> 36;
            case 114 -> 218;
            case 115 -> 123;
            case 116 -> 171;
            case 117 -> 145;
            case 118 -> 125;
            case 119 -> 31;
            case 120 -> 245;
            case 121 -> 26;
            case 122 -> 206;
            case 123 -> 130;
            case 124 -> 115;
            case 125 -> 168;
            case 126 -> 9;
            case 127 -> 45;
            case 128 -> 42;
            case 129 -> 209;
            case 130 -> 169;
            case 131 -> 104;
            case 132 -> 242;
            case 133 -> 142;
            case 134 -> 66;
            case 135 -> 81;
            case 136 -> 62;
            case 137 -> 39;
            case 138 -> 204;
            case 139 -> 175;
            case 140 -> 166;
            case 141 -> 250;
            case 142 -> 57;
            case 143 -> 144;
            case 144 -> 12;
            case 145 -> 19;
            case 146 -> 201;
            case 147 -> 203;
            case 148 -> 13;
            case 149 -> 220;
            case 150 -> 7;
            case 151 -> 27;
            case 152 -> 69;
            case 153 -> 77;
            case 154 -> 100;
            case 155 -> 72;
            case 156 -> 68;
            case 157 -> 122;
            case 158 -> 189;
            case 159 -> 162;
            case 160 -> 60;
            case 161 -> 255;
            case 162 -> 129;
            case 163 -> 227;
            case 164 -> 225;
            case 165 -> 141;
            case 166 -> 163;
            case 167 -> 91;
            case 168 -> 44;
            case 169 -> 61;
            case 170 -> 226;
            case 171 -> 221;
            case 172 -> 107;
            case 173 -> 52;
            case 174 -> 56;
            case 175 -> 86;
            case 176 -> 94;
            case 177 -> 93;
            case 178 -> 105;
            case 179 -> 160;
            case 180 -> 159;
            case 181 -> 187;
            case 182 -> 153;
            case 183 -> 180;
            case 184 -> 28;
            case 185 -> 33;
            case 186 -> 172;
            case 187 -> 252;
            case 188 -> 164;
            case 189 -> 248;
            case 190 -> 111;
            case 191 -> 53;
            case 192 -> 254;
            case 193 -> 241;
            case 194 -> 119;
            case 195 -> 70;
            case 196 -> 23;
            case 197 -> 243;
            case 198 -> 54;
            case 199 -> 25;
            case 200 -> 80;
            case 201 -> 179;
            case 202 -> 202;
            case 203 -> 64;
            case 204 -> 155;
            case 205 -> 224;
            case 206 -> 106;
            case 207 -> 186;
            case 208 -> 21;
            case 209 -> 183;
            case 210 -> 249;
            case 211 -> 197;
            case 212 -> 233;
            case 213 -> 128;
            case 214 -> 219;
            case 215 -> 20;
            case 216 -> 150;
            case 217 -> 161;
            case 218 -> 50;
            case 219 -> 184;
            case 220 -> 40;
            case 221 -> 46;
            case 222 -> 17;
            case 223 -> 82;
            case 224 -> 16;
            case 225 -> 188;
            case 226 -> 101;
            case 227 -> 213;
            case 228 -> 120;
            case 229 -> 1;
            case 230 -> 15;
            case 231 -> 109;
            case 232 -> 73;
            case 233 -> 131;
            case 234 -> 223;
            case 235 -> 11;
            case 236 -> 240;
            case 237 -> 41;
            case 238 -> 146;
            case 239 -> 10;
            case 240 -> 176;
            case 241 -> 0;
            case 242 -> 5;
            case 243 -> 232;
            case 244 -> 89;
            case 245 -> 76;
            case 246 -> 14;
            case 247 -> 174;
            case 248 -> 108;
            case 249 -> 193;
            case 250 -> 253;
            case 251 -> 118;
            case 252 -> 154;
            case 253 -> 110;
            case 254 -> 59;
            default -> 58;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24443;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static record Inner_f(int K, int p, int s, int[] U) {
      public int mirror() {
         return this.K;
      }

      public int width() {
         return this.p;
      }

      public int height() {
         return this.s;
      }

      public int[] pixels() {
         return this.U;
      }
   }

   private static record r(class_238 B, int C) {
      public class_238 box() {
         return this.B;
      }

      public int color() {
         return this.C;
      }
   }
}
