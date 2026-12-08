package dev.purxiy.features.ripple;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_5819;
import org.joml.Matrix4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class RippleDrawFailures {
   static final int G;
   private static final int T;
   private static final int D = 0;
   private static final int W = 1;
   private static final int o;
   private static final int j;
   private static final int V;
   static final float B = 1.7F;
   static final float l = 44.0F;
   static final float a = 1.0F;
   static final float O = 3.4F;
   private static final double h = 64.0;
   private static final List<RippleDrawFailures.r> I;
   private static final List<RippleDrawFailures.Inner_f> x;
   private static final class_5819 R;
   private static final float[] Q;
   private static int C;
   private static float d;
   @Nullable
   private static GpuBuffer X;
   @Nullable
   private static ByteBuffer U;
   private static boolean g;
   @Nullable
   private static GpuQuery M;
   private static double i;
   private static int Z;
   private static int A;
   private static final String[] b;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;
   private static final long k;

   private RippleDrawFailures() {
   }

   static void burst(class_243 var0, class_243 var1, class_243 var2, boolean var3, int var4) {
      long var5 = 87385375339391L;
      long var7 = var5 ^ 109793117251644L;
      class_310 var9 = class_310.method_1551();
      if (var9.field_1724 != null && !(var0.method_1025(var9.field_1773.method_19418().method_71156()) > 4096.0)) {
         float var10 = dev.purxiy.features.ripple.RipplePipeline.R.u.floatValue();
         class_243 var11 = var1.method_1027() < 1.0E-6 ? var0.method_1020(var2) : var1.method_1021(-1.0);
         var11 = var11.method_1027() < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : var11.method_1029();
         class_243 var12 = var0.method_1020(var2).method_18805(1.0, 0.35, 1.0);
         var12 = var12.method_1027() < 1.0E-6 ? var11 : var12.method_1029();
         class_243 var13 = new class_243(0.0, 1.0, 0.0);
         class_243 var14 = var11.method_1036(var13);
         var14 = var14.method_1027() < 1.0E-6 ? new class_243(1.0, 0.0, 0.0) : var14.method_1029();
         if (var3) {
            int var15 = Math.max(3, Math.round((float)(9 + R.method_43048(4)) * var10));

            for (int var16 = 0; var16 < var15; var16++) {
               float var17 = ((float)var16 + R.method_43057()) / (float)var15 * 2.0F - 1.0F;
               if (var4 != 0) {
                  var17 = var17 * 0.8F + 0.35F * (float)var4;
               }

               float var18 = -0.1F + R.method_43057() * 0.75F;
               class_243 var19 = var11.method_1021(0.55)
                  .method_1019(var12.method_1021(0.45))
                  .method_1019(var14.method_1021((double)var17 * 1.1))
                  .method_1019(var13.method_1021((double)var18))
                  .method_1029();
               RippleDrawFailures.r var20 = new RippleDrawFailures.r();
               float var21 = 4.2F + R.method_43057() * 4.2F;
               var20.E = var0.field_1352;
               var20.g = var0.field_1351;
               var20.t = var0.field_1350;
               var20.u = (float)var19.field_1352 * var21;
               var20.L = (float)var19.field_1351 * var21;
               var20.K = (float)var19.field_1350 * var21;
               var20.w = 0.45F + R.method_43057() * 0.3F;
               var20.d = 0.014F + R.method_43057() * 0.012F;
               var20.H = R.method_43057() * 1.57F;
               var20.l = (R.method_43057() - 0.5F) * 5.0F;
               var20.n = R.method_43057();
               d(var7, var20);
            }
         } else {
            int var25 = Math.max(2, Math.round((float)(4 + R.method_43048(3)) * var10));

            for (int var26 = 0; var26 < var25; var26++) {
               RippleDrawFailures.r var27 = new RippleDrawFailures.r();
               var27.a = true;
               double var28 = (double)R.method_43057() * Math.PI * 2.0;
               float var29 = 0.12F + R.method_43057() * 0.22F;
               var27.E = var0.field_1352 + Math.cos(var28) * (double)var29 * 0.6;
               var27.g = var0.field_1351 + (double)((R.method_43057() - 0.4F) * 0.3F);
               var27.t = var0.field_1350 + Math.sin(var28) * (double)var29 * 0.6;
               var27.u = (float)(Math.cos(var28) * (double)var29 + var12.field_1352 * 0.5);
               var27.L = 0.45F + R.method_43057() * 0.5F;
               var27.K = (float)(Math.sin(var28) * (double)var29 + var12.field_1350 * 0.5);
               var27.w = 0.6F + R.method_43057() * 0.35F;
               var27.d = 0.008F + R.method_43057() * 0.006F;
               var27.H = R.method_43057() * 1.57F;
               var27.l = (R.method_43057() - 0.5F) * 2.0F;
               var27.n = R.method_43057();
               d(var7, var27);
            }
         }
      }
   }

   private static void d(long var0, RippleDrawFailures.r var2) {
      boolean var3 = false;
      if (var0 > 1L) {
         int var10000 = I.size();
         short var10001 = 12361;
         long var10002 = 3831003454977812902L ^ var0;
         if (var10000 >= 120) {
            I.removeFirst();
         }

         I.add(var2);
      }
   }

   static void kill(double var0, double var2, double var4, float var6, float var7, boolean var8) {
      RippleDrawFailures.Inner_f var9 = new RippleDrawFailures.Inner_f();
      var9.E = var0;
      var9.m = var2;
      var9.X = var4;
      var9.g = Math.max(0.4F, var6);
      var9.N = Math.max(0.3F, var7);
      var9.n = var8;
      var9.T = R.method_43057();
      if (x.size() >= 8) {
         x.removeFirst();
      }

      x.add(var9);
   }

   static void clear() {
      I.clear();
      x.clear();
   }

   static void freeze(float var0) {
      long var1 = 33454807823346L;
      long var5 = var1 ^ 14111456576369L;
      if (var0 >= 0.0F) {
         d = -1.0F;

         for (int var7 = 0; var7 < 600 && I.stream().anyMatch(var3x -> {
            boolean var4 = false;
            return var3x.Q < var0 && var3x.Q < var3x.w - 0.02F;
         }); var7++) {
            float var8 = 0.004166667F;

            for (RippleDrawFailures.r var10 : I) {
               if (var10.Q < var0 && var10.Q < var10.w - 0.02F) {
                  c(var5, var10, var8);
               }
            }
         }
      }

      d = var0;
   }

   static void setTiming(boolean var0) {
      g = var0;
      i = 0.0;
      A = 0;
      Z = 0;
   }

   static String describe() {
      int var10000 = I.size();
      int var10001 = x.size();
      return var10000 + " stars, " + var10001 + " pillars";
   }

   static void update(float var0) {
      long var1 = 54363663794537L;
      long var3 = var1 ^ 39347796210154L;
      if (!(d >= 0.0F)) {
         Iterator var5 = I.iterator();

         while (var5.hasNext()) {
            RippleDrawFailures.r var6 = (RippleDrawFailures.r)var5.next();
            if (var6.Q + var0 >= var6.w) {
               var5.remove();
            } else {
               c(var3, var6, var0);
            }
         }

         var5 = x.iterator();

         while (var5.hasNext()) {
            RippleDrawFailures.Inner_f var8 = (RippleDrawFailures.Inner_f)var5.next();
            var8.z += var0;
            if (var8.z >= Math.max(1.7F, var8.n ? 1.0F : 0.0F)) {
               var5.remove();
            }
         }
      }
   }

   private static void c(long var0, RippleDrawFailures.r var2, float var3) {
      var2.Q += var3;
      float var4 = (float)Math.exp((double)(-var3) * (var2.a ? 2.2 : 6.5));
      var2.u *= var4;
      var2.K *= var4;
      var2.L = var2.L * var4 - var3 * (var2.a ? -0.15F : 2.2F);
      var2.E = var2.E + (double)(var2.u * var3);
      var2.g = var2.g + (double)(var2.L * var3);
      var2.t = var2.t + (double)(var2.K * var3);
      var2.H = var2.H + var2.l * var3;
   }

   static boolean active() {
      return !I.isEmpty() || !x.isEmpty();
   }

   static void render(Matrix4f var0, Matrix4f var1, @Nullable GpuBufferSlice var2, @Nullable GpuTextureView var3) {
      long var4 = 84810028823019L;
      long var10001 = var4 ^ 84783681518799L;
      int var6 = (int)((var4 ^ 84783681518799L) >>> 32);
      int var7 = (int)((var4 ^ 84783681518799L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      if ((!I.isEmpty() || !x.isEmpty()) && var2 != null) {
         try {
            if (!RenderSystem.getDevice().precompilePipeline(var3 != null ? RipplePipeline2.S : RipplePipeline2.c).isValid()) {
               return;
            }

            l(var6, var0, (short)var7, var1, (char)var8, var2, var3);
         } catch (Throwable var10) {
            int var11 = 1604558940 + (char)-29845;
            dev.purxiy.features.ripple.RipplePipeline.metric("draw_failures");
            dev.purxiy.features.ripple.RipplePipeline.fail(var10);
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void l(int var0, Matrix4f var1, short var2, @Nullable Matrix4f var3, char var4, GpuBufferSlice var5, GpuTextureView var6) {
      byte var48 = 0;
      RenderPass var53 = null;
      byte var57 = 0;
      Throwable var52 = null;
      long var7 = (long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var9 = var7 ^ 24095116641449L;
      long var10001 = var7 ^ 30235284567789L;
      int var11 = (int)((var7 ^ 30235284567789L) >>> 32);
      int var12 = (int)((var7 ^ 30235284567789L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var7 ^ 4133340406013L;
      long var16 = var7 ^ 122448024773707L;
      class_310 var19 = class_310.method_1551();
      class_276 var20 = var19.method_1522();
      GpuTextureView var21 = var20.method_71639();
      GpuTextureView var22 = var20.method_71640();
      byte var18 = 0;
      GpuTextureView var10000 = var21;
      if (var18 == 0) {
         if (var21 == null) {
            return;
         }

         var10000 = var22;
      }

      if (var10000 != null) {
         class_243 var23 = var19.field_1773.method_19418().method_71156();
         u(var23, var11, (short)var12, (char)var13);
         if (C != 0) {
            CommandEncoder var42 = null;
            label284: {
               GpuBuffer var47 = X;
               if (var18 == 0) {
                  if (X != null) {
                     break label284;
                  }

                  var47 = RenderSystem.getDevice()
                     .createBuffer(
                        dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(-1984006590 + -31516, 1984006590 + (char)-10991, (int)var9)),
                        a(19780, 1920751828920959691L ^ var7),
                        k
                     );
               }

               X = var47;
               U = MemoryUtil.memAlloc(a(7503, 3456236527641055942L ^ var7));
            }

            float[] var24 = dev.purxiy.features.ripple.RipplePipeline.palette();
            float var25 = Math.max(0.75F, (float)var20.field_1481 / 1080.0F);
            Std140Builder var26 = Std140Builder.intoBuffer(U.clear())
               .putMat4f(var1)
               .putMat4f(var3)
               .putVec4((float)var20.field_1482, (float)var20.field_1481, (float)C, var25)
               .putVec4(
                  dev.purxiy.features.ripple.RipplePipeline.glow(),
                  1.0F,
                  (float)(dev.purxiy.features.ripple.RipplePipeline.clock() % 3600.0),
                  dev.purxiy.features.ripple.RipplePipeline.focal() * (float)var20.field_1481 * 0.5F
               )
               .putVec4(var24[0], var24[1], var24[2], 0.0F)
               .putVec4(var24[3], var24[4], var24[5], 0.0F)
               .putVec4(
                  var24[a(6972, 8029147172048327856L ^ var7)], var24[a(27797, 646999846037168927L ^ var7)], var24[a(3500, 5986702702273053218L ^ var7)], 0.0F
               );
            int var27 = 0;

            while (var27 < a(14126, 4236359861455321260L ^ var7)) {
               label274: {
                  label273: {
                     label296: {
                        int var28 = var27 * 4;
                        var48 = var18;
                        if (var2 > 0) {
                           if (var18 == 0) {
                              if (var27 >= C * 2) {
                                 break label296;
                              }

                              var26.putVec4(Q[var28], Q[var28 + 1], Q[var28 + 2], Q[var28 + 3]);
                           }

                           var48 = var18;
                        }

                        if (var4 <= 0) {
                           break label274;
                        }

                        if (var48 == 0) {
                           break label273;
                        }
                     }

                     var26.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                  }

                  var27++;
                  var48 = var18;
               }

               if (var48 != 0) {
                  break;
               }
            }

            CommandEncoder var49 = null;
            GpuQuery var50 = null;
            label256: {
               label297: {
                  var42 = RenderSystem.getDevice().createCommandEncoder();
                  if (var4 >= 0) {
                     var49 = var42;
                     if (var18 != 0) {
                        break label297;
                     }

                     var42.writeToBuffer(X.slice(), var26.get());
                  }

                  if (!g) {
                     var50 = null;
                     break label256;
                  }

                  var49 = var42;
               }

               var50 = K(var49, var14);
            }

            GpuQuery var43 = var50;
            boolean var37 = false /* VF: Semaphore variable */;

            try {
               label298: {
                  var37 = true;
                  RenderPass var29 = var42.createRenderPass(() -> a(979748250 + (char)-10708, 979748250 + (char)-2244, (int)var16), var21, OptionalInt.empty());

                  label299: {
                     try {
                        label300: {
                           label301: {
                              var29.setPipeline(var6 != null ? RipplePipeline2.S : RipplePipeline2.c);
                              if (var4 > 0) {
                                 if (var18 != 0) {
                                    break label300;
                                 }

                                 RenderSystem.bindDefaultUniforms(var29);
                                 var29.setUniform(a(-1654365540 + -((char)-23792), 1654365540 + (char)-15090, (int)var7), var5);
                                 var53 = var29;
                                 if (var4 < 0) {
                                    break label301;
                                 }

                                 var29.setUniform(a(-1654365540 + -((char)-23783), -1654365540 + -((char)-32360), (int)var7), X);
                                 var29.bindTexture(
                                    a(-1654365540 + -((char)-23787), 1654365540 + 31098, (int)var7),
                                    var22,
                                    RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                                 );
                              }

                              if (var6 != null) {
                                 var29.bindTexture(
                                    a(-1654365540 + -((char)-23789), 1654365540 + (char)-21352, (int)var7),
                                    var6,
                                    RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                                 );
                              }

                              var53 = var29;
                              var57 = var18;
                           }

                           if (var4 > 0) {
                              if (var57 != 0) {
                                 break label299;
                              }

                              var57 = 0;
                           }

                           var53.draw(var57, C * a(20776, 939507967866576564L ^ var7));
                           dev.purxiy.features.ripple.RipplePipeline.metric(a(-1654365540 + -((char)-23781), 1654365540 + (char)-29580, (int)var7));
                        }
                     } catch (Throwable var40) {
                        if (var18 == 0) {
                           label210: {
                              RenderPass var51 = var29;
                              if (var4 > 0) {
                                 if (var29 == null) {
                                    throw var40;
                                 }

                                 try {
                                    var51 = var29;
                                 } catch (Throwable var39) {
                                    var52 = var39;
                                    boolean var55 = false;
                                    break label210;
                                 }
                              }

                              try {
                                 var51.close();
                              } catch (Throwable var38) {
                                 var52 = var38;
                                 boolean var56 = false;
                              }
                           }

                           Throwable var31 = var52;
                           if (var31 != null && var31 != var40) {
                              var40.addSuppressed(var31);
                           }
                        }

                        throw var40;
                     }

                     if (var29 == null) {
                        var37 = false;
                        break label298;
                     }

                     var53 = var29;
                  }

                  var53.close();
                  var37 = false;
               }
            } finally {
               if (var37) {
                  label200: {
                     if (var18 == 0) {
                        if (var43 == null) {
                           break label200;
                        }

                        var42.timerQueryEnd(var43);
                     }

                     M = var43;
                  }
               }
            }

            GpuQuery var54 = var43;
            if (var18 == 0) {
               if (var43 == null) {
                  return;
               }

               var42.timerQueryEnd(var43);
               var54 = var43;
            }

            M = var54;
         }
      }
   }
   private static void u(class_243 var0, int var1, short var2, char var3) {
      Iterator var10000 = null;
      float var29 = 0.0F;
      float var10001 = 0.0F;
      byte var10002 = 0;
      int var31 = 0;
      float var36 = 0.0F;
      float var34 = 0.0F;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 14997703430612L;
      C = 0;
      byte var14 = 0;
      Iterator var15 = x.iterator();

      int var33;
      int var37;
      label174: {
         while (true) {
            label164:
            if (var15.hasNext()) {
               var10000 = var15;
               if (var1 <= 0) {
                  break;
               }

               RippleDrawFailures.Inner_f var16 = (RippleDrawFailures.Inner_f)var15.next();
               if (var14 != 0) {
                  var10000 = var15;
                  break;
               }

               float var27 = d;
               if (var14 == 0) {
                  var27 = var3 > 0 ? (d >= 0.0F ? Math.min(d, 1.69F) : var16.z) : Math.min(d, 0.0F);
               }

               label158: {
                  float var17;
                  float var20;
                  float var39;
                  label177: {
                     float var18;
                     float var19;
                     label178: {
                        var17 = var27;
                        var18 = (float)(var16.E - var0.field_1352);
                        var19 = (float)(var16.m - var0.field_1351);
                        var20 = (float)(var16.X - var0.field_1350);
                        var33 = ((var16.n) ? 1 : 0);
                        if (var14 == 0) {
                           label180: {
                              label152:
                              if (var16.n) {
                                 var29 = var17;
                                 var10001 = 1.0F;
                                 var10002 = var14;
                                 if (var3 <= 0) {
                                    break label180;
                                 }

                                 if (var14 != 0) {
                                    var10002 = var14;
                                    break label180;
                                 }

                                 float var40;
                                 var33 = (var40 = var17 - 1.0F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
                                 if (var1 > 0) {
                                    if (var33 >= 0) {
                                       break label152;
                                    }

                                    var33 = 3;
                                 }

                                 M(var33, var18, var6, var19 + 0.02F, var20, var16.N * 0.5F + 3.4F, var17 / 1.0F, var16.T, 0.0F);
                              }

                              var29 = var17;
                              var10001 = 1.7F;
                              var10002 = var14;
                           }

                           if (var10002 != 0) {
                              break label178;
                           }

                           float var41;
                           var33 = (var41 = var29 - var10001) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                        }

                        if (var33 >= 0) {
                           break label158;
                        }

                        var31 = 2;
                        var36 = var18;
                        var39 = var19;
                        if (var14 != 0) {
                           break label177;
                        }

                        float var10006 = var17 / 1.7F;
                        float var8 = var16.g;
                        float var9 = var10006;
                        float var10 = var16.N;
                        float var11 = 44.0F;
                        M(2, var18, var6, var19, var20, var11, var10, var9, var8);
                        var29 = var17;
                        var10001 = 0.55F;
                     }

                     float var42;
                     var33 = (var42 = var29 - var10001) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                     if (var2 > 0) {
                        if (var33 == 0) {
                           continue;
                        }
                        break label164;
                     }

                     if (var33 >= 0) {
                        break label158;
                     }

                     var31 = 4;
                     var36 = var18;
                     var39 = var19 + var16.g * 0.5F;
                  }

                  float var10004 = var16.g * 0.55F + 0.35F;
                  float var10005 = var17 / 0.55F;
                  float var21 = 0.0F;
                  float var22 = var16.T;
                  float var23 = var10005;
                  float var24 = var10004;
                  float var13 = var39;
                  M(var31, var36, var6, var13, var20, var24, var23, var22, var21);
               }

               if (var14 == 0) {
                  continue;
               }
            }

            if (var2 < 0) {
               var15 = I.iterator();
            }

            var10000 = var15;
            break;
         }

         while (true) {
            Object nextItem;
            if (var1 > 0) {
               if (!var10000.hasNext()) {
                  break;
               }

               nextItem = var15.next();
            } else {
               nextItem = var10000;
            }

            RippleDrawFailures.r var25 = (RippleDrawFailures.r)nextItem;
            var33 = C;
            var37 = var14;
            if (var1 <= 0) {
               break label174;
            }

            if (var14 != 0) {
               var37 = var14;
               break label174;
            }

            label122: {
               label184: {
                  var37 = var14;
                  if (var2 < 0) {
                     if (var14 != 0) {
                        break label184;
                     }

                     var37 = a(31831, 3801365417912288561L ^ var4);
                  }

                  if (C >= var37 && var14 == 0) {
                     break;
                  }

                  var34 = d;
                  if (var14 != 0) {
                     break label122;
                  }

                  float var43;
                  var33 = (var43 = d - 0.0F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
               }

               var34 = var33 >= 0 ? Math.min(d, var25.w - 0.01F) : var25.Q;
            }

            float var26 = var34;
            var33 = ((var25.a) ? 1 : 0);
            if (var14 == 0) {
               var33 = var25.a ? 1 : 0;
            }

            M(
               var33,
               (float)(var25.E - var0.field_1352),
               var6,
               (float)(var25.g - var0.field_1351),
               (float)(var25.t - var0.field_1350),
               var25.d,
               var26 / var25.w,
               var25.H,
               var25.n
            );
            if (var14 != 0) {
               break;
            }

            var10000 = var15;
         }

         if (var2 > 0) {
            return;
         }

         var33 = ((g) ? 1 : 0);
         var37 = var14;
      }

      if (var37 == 0) {
         if (var33 == 0) {
            return;
         }

         var33 = A + C;
      }

      A = var33;
   }

   private static void M(int var0, float var1, long var2, float var4, float var5, float var6, float var7, float var8, float var9) {
      int var10000;
      label23: {
         int var12;
         long var10002;
         label25: {
            boolean var10 = false;
            var10000 = C;
            var12 = 0;
            if (var2 >= 0L) {
               if (false) {
                  break label23;
               }

               var12 = 25142;
               var10002 = 5221085649094265484L;
               if (var2 < 0L) {
                  break label25;
               }

               var12 = a(25142, 5221085649094265484L ^ var2);
            }

            if (C >= var12) {
               return;
            }

            var10000 = C;
            var12 = 13616;
            var10002 = 1338248619900312973L ^ var2;
         }

         var10000 *= a(var12, var10002);
      }

      int var11 = var10000;
      Q[var11] = var1;
      Q[var11 + 1] = var4;
      Q[var11 + 2] = var5;
      Q[var11 + 3] = (float)var0;
      Q[var11 + 4] = var6;
      Q[var11 + 5] = var7;
      Q[var11 + a(20776, 939523171507927437L ^ var2)] = var8;
      Q[var11 + a(7167, 7440604468347810651L ^ var2)] = var9;
      C++;
   }

   @Nullable
   private static GpuQuery K(CommandEncoder var0, long var1) {
      boolean var3 = false;
      if (M != null) {
         OptionalLong var4 = M.getValue();
         int var10000 = 0;
         if (var1 > 0L) {
            if (true) {
               if (var4.isEmpty()) {
                  return null;
               }

               M.close();
               M = null;
               i = i + (double)var4.getAsLong() / 1000000.0;
            }

            var10000 = ++Z;
         }

         if (var1 > 1L) {
            if (var10000 != a(3619, 1648902619045470559L ^ var1)) {
               return var0.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(-1020642090 - -((char)-23907), -1020642090 - -((char)-24531), (int)var1),
                  String.format(Locale.ROOT, a(-1020642090 - -((char)-23904), 1020642090 - (char)-25781, (int)var1), i / (double)Z),
                  A / Z
               );
            i = 0.0;
            var10000 = A = 0;
         }

         Z = var10000;
      }

      return var0.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var29) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (X != null) {
            X.close();
         }
      } catch (Exception var27) {
         var2++;
      } finally {
         X = null;
      }

      try {
         if (U != null) {
            MemoryUtil.memFree(U);
         }
      } catch (Exception var25) {
         var2++;
      } finally {
         U = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      String[] var13 = new String[13];
      int var11 = 0;
      String var10 = "ûùué\b}\u0092Z\u001b\u0005ºkì\u000f\u001bëô\u000f\u00161\r\u0085NoÆ¶-\u0095³\b\u00ad£]SE\rà\u0019\u0013ÈÍ\u0089A\u0002\u007f|Nc=\u0003Ó\"ãd\u0090²eÏ?\u000f\u0091qÊ\u001d\u000e\u009f`\u001fø\u008ckÓôZru97!d§txj>ôÅoã/¨Â@é×Ê\u0089S\u007fÓV ;\u0098\u009e8\u0091x\u001bÒ2sj\u0095×esÞ\u009dæÂ&\u0013ä°\fî²\u008ajð¡ê[))¼\u0005{\u009e\u0018J\u0003\u000eC\u0090\u000eÖòJ¦z\u0083\u0001ÊéÕtÇp\u0011\u001bow¯Ï\u001eáÔ\u001fS«\u0089J\u0014ø~óûA\u009f:|`·üÍk\u0007\u0005\u001b\u0018R\u0013\u000f";
      int var12 = "ûùué\b}\u0092Z\u001b\u0005ºkì\u000f\u001bëô\u000f\u00161\r\u0085NoÆ¶-\u0095³\b\u00ad£]SE\rà\u0019\u0013ÈÍ\u0089A\u0002\u007f|Nc=\u0003Ó\"ãd\u0090²eÏ?\u000f\u0091qÊ\u001d\u000e\u009f`\u001fø\u008ckÓôZru97!d§txj>ôÅoã/¨Â@é×Ê\u0089S\u007fÓV ;\u0098\u009e8\u0091x\u001bÒ2sj\u0095×esÞ\u009dæÂ&\u0013ä°\fî²\u008ajð¡ê[))¼\u0005{\u009e\u0018J\u0003\u000eC\u0090\u000eÖòJ¦z\u0083\u0001ÊéÕtÇp\u0011\u001bow¯Ï\u001eáÔ\u001fS«\u0089J\u0014ø~óûA\u009f:|`·üÍk\u0007\u0005\u001b\u0018R\u0013\u000f"
         .length();
      char var9 = 4;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var44;
            label65: {
               char[] var26 = var10000.toCharArray();
               int var10003 = var26.length;
               int var14 = 0;
               var44 = var26;
               int _vf_len_1 = var10003;
               char[] var55;
               int var10004;
               if (var10003 <= 1) {
                  var55 = var26;
                  var10004 = var14;
               } else {
                  var44 = var26;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var55 = var26;
                  var10004 = var14;
               }

               while (true) {
                  var55[var10004] = (char)(var55[var10004] ^ switch (var14 % 7) {
                     case 0 -> 70;
                     case 1 -> 11;
                     case 2 -> 112;
                     case 3 -> 58;
                     case 4 -> 104;
                     case 5 -> 30;
                     default -> 85;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var55 = var44;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var55 = var44;
                     var10004 = var14;
                  }
               }
            }

            String var62 = new String(var44).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var62;
                  if ((var17 += var9) >= var12) {
                     b = var13;
                     c = new String[13];
                     long var0 = 74676585361934L;
                     long[] var6 = new long[18];
                     int var3 = 0;
                     String var4 = "«`s\u000böº\u0013¾\u00123àþ\u0092\u008e+\u009c\u001d^m\u00ad=Oýiq\u0016¯\u0002\u0015\u0010½\u0000ðG\u0091bÄ\r½<\u0005ê[1qé\u0000\u0093ú\u0019Ì\u0012*³Lv·\u001cHN\u0005\fÜ2\u0087m\u009c®Q<\u007f[¨MÊ@H7\u0005\u0096Ø0]g¬\u009a\u0018«Êzïý\u0093\u009eÚ&\u001bB®\fÞè>ð_ç2\u00063È\u001e\bT'ææ\u0082@Ò\u001f\u0093ÞM\\×\u000f\u0086\u0086";
                     int var5 = "«`s\u000böº\u0013¾\u00123àþ\u0092\u008e+\u009c\u001d^m\u00ad=Oýiq\u0016¯\u0002\u0015\u0010½\u0000ðG\u0091bÄ\r½<\u0005ê[1qé\u0000\u0093ú\u0019Ì\u0012*³Lv·\u001cHN\u0005\fÜ2\u0087m\u009c®Q<\u007f[¨MÊ@H7\u0005\u0096Ø0]g¬\u009a\u0018«Êzïý\u0093\u009eÚ&\u001bB®\fÞè>ð_ç2\u00063È\u001e\bT'ææ\u0082@Ò\u001f\u0093ÞM\\×\u000f\u0086\u0086"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var33 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var33, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var33 = var3++;
                        long var50 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var66 = var50 ^ var0;
                           switch (var63) {
                              case 0:
                                 var19[var33] = var66;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[18];
                                    short var20 = 20464;
                                    V = 4;
                                    short var21 = 15986;
                                    T = 4304;
                                    short var22 = 27146;
                                    G = 128;
                                    short var23 = 8986;
                                    j = 3;
                                    short var24 = 10244;
                                    o = 2;
                                    long var52 = 74676585358046L ^ var0;
                                    byte var41 = -1;
                                    k = var52;
                                    I = new ArrayList<>();
                                    x = new ArrayList<>();
                                    R = class_5819.method_43047();
                                    Q = new float[1024];
                                    d = -1.0F;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var33] = var66;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "P\u0097è\u001dHi«Oý\u0010Ç.}\u009dá\u0098";
                                 var5 = "P\u0097è\u001dHi«Oý\u0010Ç.}\u009dá\u0098".length();
                                 var2 = 0;
                           }

                           int var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var33 = var3++;
                           var50 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var62;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u0092çcì\u0018;\u008e!Q\u00adâmJ\fêgY\n[±7çzè\u000fè";
                  var12 = "\u0092çcì\u0018;\u008e!Q\u00adâmJ\fêgY\n[±7çzè\u000fè".length();
                  var9 = '\r';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -19793) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 91;
            case 1 -> 86;
            case 2 -> 214;
            case 3 -> 172;
            case 4 -> 223;
            case 5 -> 137;
            case 6 -> 171;
            case 7 -> 148;
            case 8 -> 142;
            case 9 -> 28;
            case 10 -> 203;
            case 11 -> 125;
            case 12 -> 191;
            case 13 -> 190;
            case 14 -> 102;
            case 15 -> 154;
            case 16 -> 221;
            case 17 -> 14;
            case 18 -> 140;
            case 19 -> 36;
            case 20 -> 226;
            case 21 -> 24;
            case 22 -> 194;
            case 23 -> 111;
            case 24 -> 66;
            case 25 -> 12;
            case 26 -> 108;
            case 27 -> 254;
            case 28 -> 67;
            case 29 -> 59;
            case 30 -> 227;
            case 31 -> 237;
            case 32 -> 3;
            case 33 -> 115;
            case 34 -> 35;
            case 35 -> 4;
            case 36 -> 181;
            case 37 -> 8;
            case 38 -> 56;
            case 39 -> 55;
            case 40 -> 1;
            case 41 -> 7;
            case 42 -> 150;
            case 43 -> 83;
            case 44 -> 153;
            case 45 -> 127;
            case 46 -> 34;
            case 47 -> 21;
            case 48 -> 135;
            case 49 -> 164;
            case 50 -> 112;
            case 51 -> 62;
            case 52 -> 224;
            case 53 -> 252;
            case 54 -> 236;
            case 55 -> 81;
            case 56 -> 241;
            case 57 -> 60;
            case 58 -> 68;
            case 59 -> 107;
            case 60 -> 136;
            case 61 -> 113;
            case 62 -> 109;
            case 63 -> 92;
            case 64 -> 126;
            case 65 -> 71;
            case 66 -> 69;
            case 67 -> 228;
            case 68 -> 47;
            case 69 -> 196;
            case 70 -> 38;
            case 71 -> 133;
            case 72 -> 72;
            case 73 -> 193;
            case 74 -> 129;
            case 75 -> 209;
            case 76 -> 168;
            case 77 -> 49;
            case 78 -> 27;
            case 79 -> 121;
            case 80 -> 175;
            case 81 -> 157;
            case 82 -> 118;
            case 83 -> 25;
            case 84 -> 2;
            case 85 -> 26;
            case 86 -> 64;
            case 87 -> 255;
            case 88 -> 103;
            case 89 -> 186;
            case 90 -> 234;
            case 91 -> 16;
            case 92 -> 149;
            case 93 -> 195;
            case 94 -> 5;
            case 95 -> 46;
            case 96 -> 15;
            case 97 -> 201;
            case 98 -> 207;
            case 99 -> 176;
            case 100 -> 248;
            case 101 -> 20;
            case 102 -> 65;
            case 103 -> 54;
            case 104 -> 200;
            case 105 -> 44;
            case 106 -> 151;
            case 107 -> 204;
            case 108 -> 239;
            case 109 -> 173;
            case 110 -> 141;
            case 111 -> 98;
            case 112 -> 163;
            case 113 -> 37;
            case 114 -> 63;
            case 115 -> 31;
            case 116 -> 22;
            case 117 -> 184;
            case 118 -> 0;
            case 119 -> 29;
            case 120 -> 165;
            case 121 -> 205;
            case 122 -> 247;
            case 123 -> 9;
            case 124 -> 219;
            case 125 -> 197;
            case 126 -> 244;
            case 127 -> 161;
            case 128 -> 48;
            case 129 -> 202;
            case 130 -> 97;
            case 131 -> 52;
            case 132 -> 152;
            case 133 -> 131;
            case 134 -> 192;
            case 135 -> 179;
            case 136 -> 253;
            case 137 -> 104;
            case 138 -> 145;
            case 139 -> 246;
            case 140 -> 106;
            case 141 -> 144;
            case 142 -> 100;
            case 143 -> 169;
            case 144 -> 96;
            case 145 -> 235;
            case 146 -> 210;
            case 147 -> 189;
            case 148 -> 88;
            case 149 -> 155;
            case 150 -> 215;
            case 151 -> 167;
            case 152 -> 212;
            case 153 -> 123;
            case 154 -> 147;
            case 155 -> 174;
            case 156 -> 240;
            case 157 -> 80;
            case 158 -> 178;
            case 159 -> 89;
            case 160 -> 208;
            case 161 -> 177;
            case 162 -> 199;
            case 163 -> 99;
            case 164 -> 120;
            case 165 -> 116;
            case 166 -> 243;
            case 167 -> 128;
            case 168 -> 70;
            case 169 -> 156;
            case 170 -> 53;
            case 171 -> 19;
            case 172 -> 18;
            case 173 -> 188;
            case 174 -> 95;
            case 175 -> 230;
            case 176 -> 132;
            case 177 -> 73;
            case 178 -> 242;
            case 179 -> 130;
            case 180 -> 159;
            case 181 -> 206;
            case 182 -> 233;
            case 183 -> 42;
            case 184 -> 180;
            case 185 -> 160;
            case 186 -> 220;
            case 187 -> 211;
            case 188 -> 41;
            case 189 -> 110;
            case 190 -> 146;
            case 191 -> 11;
            case 192 -> 114;
            case 193 -> 61;
            case 194 -> 84;
            case 195 -> 105;
            case 196 -> 198;
            case 197 -> 183;
            case 198 -> 33;
            case 199 -> 6;
            case 200 -> 23;
            case 201 -> 10;
            case 202 -> 76;
            case 203 -> 187;
            case 204 -> 185;
            case 205 -> 79;
            case 206 -> 51;
            case 207 -> 166;
            case 208 -> 43;
            case 209 -> 229;
            case 210 -> 117;
            case 211 -> 17;
            case 212 -> 124;
            case 213 -> 90;
            case 214 -> 217;
            case 215 -> 143;
            case 216 -> 216;
            case 217 -> 82;
            case 218 -> 77;
            case 219 -> 57;
            case 220 -> 170;
            case 221 -> 213;
            case 222 -> 231;
            case 223 -> 87;
            case 224 -> 222;
            case 225 -> 75;
            case 226 -> 85;
            case 227 -> 32;
            case 228 -> 101;
            case 229 -> 122;
            case 230 -> 94;
            case 231 -> 74;
            case 232 -> 232;
            case 233 -> 119;
            case 234 -> 13;
            case 235 -> 182;
            case 236 -> 245;
            case 237 -> 162;
            case 238 -> 139;
            case 239 -> 251;
            case 240 -> 58;
            case 241 -> 45;
            case 242 -> 78;
            case 243 -> 250;
            case 244 -> 158;
            case 245 -> 134;
            case 246 -> 218;
            case 247 -> 50;
            case 248 -> 225;
            case 249 -> 93;
            case 250 -> 40;
            case 251 -> 138;
            case 252 -> 39;
            case 253 -> 30;
            case 254 -> 238;
            default -> 249;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17065;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   private static final class Inner_f {
      double E;
      double m;
      double X;
      float g;
      float N;
      float z;
      boolean n;
      float T;
   }

   private static final class r {
      double E;
      double g;
      double t;
      float u;
      float L;
      float K;
      float Q;
      float w;
      float d;
      float H;
      float l;
      float n;
      boolean a;
   }
}
