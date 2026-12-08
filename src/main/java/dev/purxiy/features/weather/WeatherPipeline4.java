package dev.purxiy.features.weather;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.shader.ShaderPosLocal;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_12206;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class WeatherPipeline4 {
   private static final int cM;
   private static final int cL;
   private static final int C;
   private static final int A = 0;
   private static final int cz = 1;
   private static final int t;
   private static final int cr;
   private static final int S;
   private static final int H;
   private static final int cU;
   private static final int I;
   private static final int cF;
   private static final float ci = (float) (Math.PI * 2);
   private static final Random G;
   private static final WeatherPipeline4.Inner_b[] cZ;
   private static final WeatherPipeline4.Inner_q[] O;
   private static final WeatherPipeline4.Inner_x M;
   private static final float[] cy;
   private static final float[] T;
   private static final int[] Y;
   private static final long[] f;
   private static final long[] n;
   private static final int[] B;
   private static final float[] X;
   private static class_638 q;
   private static long F;
   private static float i;
   private static float E;
   private static float U;
   private static float l;
   private static float cw;
   private static float cV;
   private static float cX;
   private static float R;
   private static float w;
   private static float N;
   private static float J;
   private static double x;
   private static double v;
   private static double c;
   private static double h;
   private static double a;
   private static double d;
   private static float p;
   private static float V;
   private static float r;
   private static int cc;
   private static int Q;
   private static int L;
   private static int cf;
   private static int b;
   private static boolean o;
   private static boolean e;
   private static ByteBuffer m;
   private static ByteBuffer g;
   private static GpuBuffer u;
   private static GpuBuffer s;
   private static String W;
   private static final Matrix4f P;
   private static boolean cC;
   private static int y;
   private static GpuBufferSlice D;
   private static GpuBuffer c3;
   private static ByteBuffer z;
   private static final Matrix4f j;
   static WeatherModule K;
   private static ModuleContext Z;
   private static int ca;
   private static int cP;
   public static int k;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private WeatherPipeline4() {
   }

   public static void capture(Matrix4fc var0, Matrix4fc var1) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         P.set(var0);
         j.set(var1);
         cC = dev.purxiy.core.iris.IrisCompat.inUse();
         y = 0;
         if (cC && K.enabled()) {
            MixinListener_Y1.wantHandMask();
         }
      }
   }

   public static void renderAfterLevel() {
      long var0 = 5978613373990L;
      long var2 = var0 ^ 15389940509781L;
      int var4 = y;
      y = 0;
      if (var4 != 0 && D != null) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            class_276 var5 = class_310.method_1551().method_1522();
            RenderSystem.setShaderFog(D);
            w(var5, var2, var5, var4, MixinListener_Y1.handMask());
            return;
         }
      }
   }

   public static float flash() {
      return J;
   }

   public static int precipitationCount() {
      int var0 = 0;

      for (int var1 = 0; var1 < cc; var1++) {
         if (cZ[var1].Z) {
            var0++;
         }
      }

      return var0;
   }

   public static int impactCount() {
      int var0 = 0;

      for (WeatherPipeline4.Inner_q var4 : O) {
         if (var4.l > 0.0F) {
            var0++;
         }
      }

      return var0;
   }

   public static int flashCount() {
      return b;
   }

   public static String lastError() {
      return W;
   }

   public static void devFlash() {
      if (Boolean.getBoolean("purxiy.dev")) {
         N = 0.0F;
         e = true;
      }
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      long var3 = 46145478850130L;
      long var10001 = var3 ^ 131583819029306L;
      int var5 = (int)((var3 ^ 131583819029306L) >>> 32);
      int var6 = (int)((var3 ^ 131583819029306L) << 32 >>> 56);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = var3 ^ 51466803430603L;
      long var10 = var3 ^ 15207070101373L;
      var10001 = var3 ^ 98682379879644L;
      int var12 = (int)((var3 ^ 98682379879644L) >>> 32);
      int var13 = (int)((var3 ^ 98682379879644L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var3 ^ 56967827404699L;
      long var17 = var3 ^ 21709588908001L;
      long var19 = var3 ^ 117810947643446L;
      long var21 = var3 ^ 20843620254201L;
      long var23 = var3 ^ 62483489927292L;
      long var25 = var3 ^ 119891459806722L;
      int var10000 = 350219040 - 18097;
      int var54 = -350219040 - -5538;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         class_310 var29 = class_310.method_1551();
         class_638 var30 = var29.field_1687;
         long var31 = System.nanoTime();
         float var33 = F == 0L ? 0.0F : Math.min(0.075F, (float)(var31 - F) / 1.0E9F);
         F = var31;
         if (var30 != q) {
            Z(var17);
            q = var30;
         }

         if (var30 != null) {
            if (var29.method_1493()) {
               var33 = 0.0F;
            }

            WeatherModule var34 = K;
            class_4184 var35 = var29.field_1773.method_19418();
            class_243 var36 = var35.method_71156();
            if (o && var36.method_1025(new class_243(x, v, c)) > (double)(cw * cw)) {
               Z(var17);
            }

            x = var36.field_1352;
            v = var36.field_1351;
            c = var36.field_1350;
            Vector3fc var37 = var35.method_19335();
            p = var37.x();
            V = var37.y();
            r = var37.z();
            i += var33;
            float var50 = E;
            float var55 = var34.enabled() ? 1.0F : 0.0F;
            float var27 = var33 / 1.2F;
            float var28 = var55;
            E = p(var50, var5, (byte)var6, var28, var7, var27);
            if (E == 0.0F && !var34.enabled()) {
               d(var21);
            } else {
               float var38 = o ? 1.0F - (float)Math.exp((double)(-var33 * 3.0F)) : 1.0F;
               l = l + (var34.J.floatValue() - l) * var38;
               cw = cw + (var34.o.floatValue() - cw) * var38;
               cV = cV + (var34.B.floatValue() - cV) * var38;
               cX = cX + (var34.O.floatValue() - cX) * var38;
               float var51 = U;
               float var56 = var35.method_19334() == class_5636.field_27888 ? 1.0F : 0.0F;
               var27 = var33 * 3.0F;
               var28 = var56;
               U = p(var51, var5, (byte)var6, var28, var7, var27);
               R = var30.method_8597().comp_642()
                  ? 0.3F + 0.7F * class_3532.method_15363((Float)var35.method_75756().method_75689(class_12206.field_64346, var35.method_55437()), 0.0F, 1.0F)
                  : 0.55F;
               int var57 = 350219040 - 18100;
               if (var34.t.is("Snow")) {
                  var10000 = 1;
               } else {
                  int var58 = 350219040 - 18099;
                  var10000 = var34.t.is("Fire") ? 2 : 0;
               }

               int var39 = var10000;

               for (int var40 = 0; var40 < 3; var40++) {
                  cy[var40] = cy[var40] + ((float)(var40 == var39 ? 1 : 0) - cy[var40]) * var38;
               }

               int var48 = Math.clamp((long)Math.round(cw * cX * (float)(var39 == 0 ? 34 : (var39 == 1 ? 29 : 17))), 40, 2600);

               for (int var41 = cc; var41 < var48; var41++) {
                  B(cZ[var41], var30, var39, true, var10);
               }

               cc = var48;
               h(var30, var39, var15, var33);
               H(var12, var30, var34, (short)var13, (char)var14, var39, var33);
               o = true;
               L = 0;
               if (U > 0.001F) {
                  s(var25);
               }

               if (L != 0) {
                  try {
                     if (!RenderSystem.getDevice().precompilePipeline(dev.purxiy.features.weather.WeatherPipeline3.c).isValid()) {
                        z(var23, new IllegalStateException("Weather particle shader compilation failed"));
                        return;
                     }

                     D(var8);
                     if (cC) {
                        y = L;
                        D = var2;
                        return;
                     }

                     int var59 = 350219040 - 18107;
                     class_9916 var49 = var0.method_61911("purxiy_weather_particles");
                     class_9925 var42;
                     if (var1.field_53094 != null) {
                        var1.field_53094 = var49.method_61933(var1.field_53094);
                        var49.method_61928(var1.field_53091);
                        var42 = var1.field_53094;
                     } else {
                        var1.field_53091 = var49.method_61933(var1.field_53091);
                        var42 = var1.field_53091;
                     }

                     class_9925 var43 = var1.field_53091;
                     int var44 = L;
                     var49.method_61929(() -> {
                        long var6x = var19 ^ 81719633845783L;
                        RenderSystem.setShaderFog(var2);
                        w((class_276)var42.get(), var6x, (class_276)var43.get(), var44, null);
                     });
                  } catch (Throwable var45) {
                     z(var23, var45);
                  }
               }
            }
         }
      }
   }

   private static void h(class_638 var0, int var1, long var2, float var4) {
      WeatherPipeline4.Inner_b var35 = null;
      WeatherPipeline4.Inner_b var38 = null;
      WeatherPipeline4.Inner_b var39 = null;
      WeatherPipeline4.Inner_b var41 = null;
      WeatherPipeline4.Inner_b var42 = null;
      WeatherPipeline4.Inner_b var44 = null;
      double var45 = 0.0;
      float var58 = 0.0F;
      float var46 = 0.0F;
      WeatherPipeline4.Inner_q var50 = null;
      long var5 = var2 ^ 68287683582182L;
      long var10001 = var2 ^ 41387050326866L;
      int var7 = (int)((var2 ^ 41387050326866L) >>> 32);
      int var8 = (int)((var2 ^ 41387050326866L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      var10001 = var2 ^ 5395357419075L;
      int var10 = (int)((var2 ^ 5395357419075L) >>> 32);
      int var11 = (int)((var2 ^ 5395357419075L) << 32 >>> 40);
      int var12 = (int)(var10001 << 56 >>> 56);
      float var16 = class_3532.method_15362((double)(i * 0.045F + 0.4F)) * cV;
      byte var15 = 0;
      float var17 = class_3532.method_15374((double)(i * 0.036F + 1.3F)) * cV;
      int var18 = 0;

      while (var18 < cc) {
         float var57 = 0.0F;
         int var31;
         label287: {
            label286: {
               label295: {
                  WeatherPipeline4.Inner_b var19 = cZ[var18];
                  WeatherPipeline4.Inner_b var10000 = var19;
                  byte var54 = var15;
                  if (var2 > 1L) {
                     if (var15 == 0) {
                        label297: {
                           var31 = ((var19.Z) ? 1 : 0);
                           if (var2 >= 0L) {
                              if (var19.Z) {
                                 break label297;
                              }

                              var19.q -= var4;
                              var31 = var15;
                           }

                           if (var2 < 1L) {
                              break label287;
                           }

                           if (var31 != 0) {
                              break label286;
                           }

                           float var32 = var19.q;
                           float var55 = 0.0F;
                           if (var2 > 1L) {
                              if (!(var19.q <= 0.0F)) {
                                 break label295;
                              }

                              var32 = var4;
                              var55 = 0.0F;
                           }

                           float var60;
                           var31 = (var60 = var32 - var55) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
                           if (var2 >= 0L) {
                              if (var31 <= 0) {
                                 break label295;
                              }

                              B(var19, var0, var1, true, var5);
                              var31 = var15;
                           }

                           if (var31 == 0) {
                              break label295;
                           }
                        }

                        var10000 = var19;
                     }

                     var54 = var15;
                  }

                  if (var54 == 0) {
                     label259: {
                        label298: {
                           var31 = var10000.W;
                           if (var2 >= 0L) {
                              if (var10000.W == var1) {
                                 break label298;
                              }

                              float var61;
                              var31 = (var61 = cy[var19.W] - 0.06F) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1);
                           }

                           if (var2 >= 0L) {
                              if (var31 >= 0) {
                                 break label298;
                              }

                              var35 = var19;
                              if (var2 <= 1L) {
                                 break label259;
                              }

                              B(var19, var0, var1, true, var5);
                              var31 = var15;
                           }

                           if (var31 == 0) {
                              break label295;
                           }
                        }

                        var35 = var19;
                     }

                     var35.q += var4;
                     var10000 = var19;
                  }

                  double var20;
                  label242: {
                     label300: {
                        var20 = var10000.R;
                        WeatherPipeline4.Inner_b var36 = var19;
                        if (var15 == 0) {
                           label238: {
                              var31 = var19.W;
                              if (var2 >= 1L) {
                                 if (var19.W != 1) {
                                    break label238;
                                 }

                                 var38 = var19;
                                 if (var2 < 1L) {
                                    break label242;
                                 }

                                 var19.n = var16 * 1.2F + class_3532.method_15374((double)(i * 1.6F + var19.C * 24.0F)) * 0.38F;
                                 var31 = var15;
                                 var19.E = var17 * 1.2F + class_3532.method_15362((double)(i * 1.2F + var19.C * 32.0F)) * 0.32F;
                                 var19.J = -(0.8F + var19.C * 0.85F);
                              }

                              if (var31 == 0) {
                                 break label300;
                              }
                           }

                           var36 = var19;
                        }

                        label229: {
                           var36.n = var16 * (var19.W == 0 ? 2.1F : 1.3F);
                           var39 = var19;
                           float var56 = var17 * (var19.W == 0 ? 2.1F : 1.3F);
                           if (var15 == 0) {
                              var19.E = var56;
                              var39 = var19;
                              if (var19.W == 0) {
                                 var57 = -(12.0F + var19.C * 7.0F);
                                 break label229;
                              }

                              var56 = 6.0F + var19.C * 6.0F;
                           }

                           var57 = -var56;
                        }

                        var39.J = var57;
                     }

                     var38 = var19;
                  }

                  label220: {
                     label219: {
                        var38.t = var38.t + (double)(var19.n * var4);
                        byte var40 = var15;
                        var19.R = var19.R + (double)(var19.J * var4);
                        var19.N = var19.N + (double)(var19.E * var4);
                        double var22 = var19.t - x;
                        double var24 = var19.N - c;
                        if (var2 >= 1L) {
                           if (var15 == 0) {
                              label214: {
                                 if (!(var22 * var22 + var24 * var24 > (double)(cw * cw))) {
                                    var41 = var19;
                                    if (var15 != 0) {
                                       break label214;
                                    }

                                    if (!(var19.R < v - 11.0)) {
                                       var42 = var19;
                                       if (var15 != 0) {
                                          break label220;
                                       }

                                       if (!(var19.R > v + 17.0)) {
                                          break label219;
                                       }
                                    }
                                 }

                                 var41 = var19;
                              }

                              B(var41, var0, var1, false, var5);
                           }

                           var40 = var15;
                        }

                        if (var40 == 0) {
                           break label295;
                        }
                     }

                     var42 = var19;
                  }

                  float var26;
                  label303: {
                     WeatherPipeline4.Inner_b var14 = var42;
                     var26 = h(var10, var11, var14, (byte)var12, var0);
                     var31 = ((Float.isFinite(var26)) ? 1 : 0);
                     if (var15 == 0) {
                        label195: {
                           if (var31 == 0) {
                              var44 = var19;
                              if (var2 < 1L) {
                                 break label195;
                              }

                              var19.Z = false;
                              var19.q = 0.4F;
                              if (var15 == 0) {
                                 break label295;
                              }
                           }

                           var44 = var19;
                        }

                        var45 = var44.R;
                        var58 = var26;
                        if (var15 != 0) {
                           break label303;
                        }

                        double var62;
                        var31 = (var62 = var44.R - (double)var26) == 0.0 ? 0 : (var62 < 0.0 ? -1 : 1);
                     }

                     if (var31 > 0) {
                        break label295;
                     }

                     var45 = var20;
                     var58 = var26 - 2.0F;
                  }

                  label305: {
                     label306: {
                        label307: {
                           double var59 = (double)var58;
                           if (var15 == 0) {
                              if (!(var45 >= var59)) {
                                 break label305;
                              }

                              var45 = (double)var26;
                              if (var15 != 0) {
                                 break label307;
                              }

                              var59 = v - 11.0;
                           }

                           if (!(var45 >= var59)) {
                              break label305;
                           }

                           var46 = var26;
                           if (var15 != 0) {
                              break label306;
                           }

                           var45 = (double)var26;
                        }

                        if (!(var45 <= v + 16.0)) {
                           break label305;
                        }

                        var46 = M.exact(var0, var19.t, var26, var19.N);
                     }

                     float var27 = var46;
                     double var47 = var19.R;
                     if (var15 == 0) {
                        if (var19.R > (double)var27) {
                           break label295;
                        }

                        var47 = var20;
                     }

                     double var63;
                     var31 = (var63 = var47 - (double)var27) == 0.0 ? 0 : (var63 < 0.0 ? -1 : 1);
                     if (var2 > 1L) {
                        if (var31 < 0) {
                           break label305;
                        }

                        var31 = var7;
                     }

                     l(var31, (short)var8, (short)var9, var19, var27);
                  }

                  B(var19, var0, var1, false, var5);
               }

               var18++;
            }

            var31 = var15;
         }

         if (var31 != 0) {
            break;
         }
      }

      WeatherPipeline4.Inner_q[] var28 = O;
      int var29 = var28.length;
      int var30 = 0;

      while (var30 < var29) {
         int var51;
         label142: {
            label141: {
               label310: {
                  WeatherPipeline4.Inner_q var21;
                  label311: {
                     var21 = var28[var30];
                     var51 = var15;
                     if (var2 >= 0L) {
                        if (var15 != 0) {
                           break label141;
                        }

                        var50 = var21;
                        if (var2 < 0L) {
                           break label311;
                        }

                        float var64;
                        var51 = (var64 = var21.l - 0.0F) == 0.0F ? 0 : (var64 < 0.0F ? -1 : 1);
                     }

                     if (var51 <= 0) {
                        break label310;
                     }

                     var50 = var21;
                  }

                  var50.P += var4;
                  var51 = var15;
                  if (var2 < 0L) {
                     break label142;
                  }

                  if (var15 != 0) {
                     break label141;
                  }

                  WeatherPipeline4.Inner_q var52 = var21;
                  if (var2 > 1L) {
                     if (!(var21.P >= var21.l)) {
                        break label310;
                     }

                     var52 = var21;
                  }

                  var52.l = 0.0F;
               }

               var30++;
            }

            var51 = var15;
         }

         if (var51 != 0) {
            break;
         }
      }
   }

   private static void B(WeatherPipeline4.Inner_b var0, class_638 var1, int var2, boolean var3, long var4) {
      int var15 = 0;
      float var17 = 0.0F;
      float var18 = 0.0F;
      float var20 = 0.0F;
      int var6;
      int var7;
      int var8;
      byte var9;
      double var14;
      float var21;
      WeatherPipeline4.Inner_b var10000;
      label101: {
         long var10001 = var4 ^ 64816479968933L;
         var6 = (int)((var4 ^ 64816479968933L) >>> 32);
         var7 = (int)((var4 ^ 64816479968933L) << 32 >>> 40);
         var8 = (int)(var10001 << 56 >>> 56);
         var0.W = var2;
         var0.C = G.nextFloat();
         float var10 = G.nextFloat() * (float) (Math.PI * 2);
         var9 = 0;
         float var11 = 1.3F + G.nextFloat() * Math.max(1.0F, cw - 1.3F);
         var10000 = var0;
         var14 = x;
         var21 = class_3532.method_15362((double)var10) * var11;
         if (var9 == 0) {
            var0.t = var14 + (double)var21;
            var10000 = var0;
            var14 = c;
            var21 = var10;
            if (var4 <= 1L) {
               break label101;
            }

            var0.N = c + (double)(class_3532.method_15374((double)var10) * var11);
            var10000 = var0;
            var14 = v;
            if (var3) {
               var21 = -10.0F + G.nextFloat() * 25.0F;
               break label101;
            }

            var21 = 12.0F;
         }

         var21 += G.nextFloat() * 3.0F;
      }

      label93: {
         label105: {
            var10000.R = var14 + (double)var21;
            float var12 = h(var6, var7, var0, (byte)var8, var1);
            var15 = ((Float.isFinite(var12)) ? 1 : 0);
            byte var22 = var9;
            if (var4 >= 1L) {
               if (var9 == 0) {
                  if ((var15 == 0)) {
                     break label105;
                  }

                  double var25;
                  var15 = (((var25 = var0.R - ((double)var12 + 0.04)) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1)));
               }

               var22 = var9;
            }

            if (var22 != 0) {
               break label93;
            }

            if (var15 > 0) {
               var15 = ((1));
               break label93;
            }
         }

         var15 = ((0));
      }

      label106: {
         var0.Z = ((var15) != 0);
         boolean var16 = var0.Z;
         byte var23 = var9;
         if (var4 >= 0L) {
            if (var9 == 0) {
               if (!var0.Z) {
                  var17 = 0.18F + G.nextFloat() * 0.4F;
                  break label106;
               }

               var16 = var3;
            }

            var23 = var9;
         }

         label72: {
            if (var23 == 0) {
               if (!var16) {
                  break label72;
               }

               var16 = o;
            }

            if (!var16) {
               var17 = 0.5F;
               break label106;
            }
         }

         var17 = 0.0F;
      }

      label64: {
         var0.q = var17;
         var10000 = var0;
         if (var4 > 1L) {
            var18 = 0.0F;
            if (var9 != 0) {
               break label64;
            }

            var0.n = 0.0F;
            var0.E = 0.0F;
            var10000 = var0;
         }

         var18 = var2 == 1 ? -1.2F : -14.0F;
      }

      label58: {
         var10000.J = var18;
         int var19 = var2;
         byte var24 = var9;
         if (var4 > 0L) {
            if (var9 == 0) {
               if (var2 == 0) {
                  var20 = 0.008F + var0.C * 0.008F;
                  break label58;
               }

               var19 = var2;
            }

            var24 = 1;
         }

         var20 = var19 == var24 ? 0.035F + var0.C * 0.05F : 0.018F + var0.C * 0.024F;
      }

      var0.b = var20;
   }

   private static void l(int var0, short var1, short var2, WeatherPipeline4.Inner_b var3, float var4) {
      long var5 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      double var8 = var3.t - x;
      boolean var7 = false;
      double var10 = var3.N - c;
      if (!(var8 * var8 + var10 * var10 > (double)Math.min(cw * cw, 529.0F))) {
         float var14;
         WeatherPipeline4.Inner_q var10000;
         label24: {
            WeatherPipeline4.Inner_q var12 = O[Q++ % a(7291, 4250293946755416597L ^ var5)];
            var12.s = var3.t;
            var12.I = (double)var4 + 0.018;
            var12.n = var3.N;
            var10000 = var12;
            int var10001 = var3.W;
            if (var0 > 0) {
               var12.O = var3.W;
               var12.t = var3.C;
               var12.P = 0.0F;
               var10000 = var12;
               WeatherPipeline4.Inner_q var13 = var12;
               if (!var7) {
                  if (var12.O == 1) {
                     var14 = 1.8F;
                     break label24;
                  }

                  var13 = var12;
               }

               var10001 = var13.O;
            }

            var14 = var10001 == 2 ? 0.95F : 0.65F;
         }

         var10000.l = var14;
      }
   }

   private static void s(long var0) {
      float var34 = 0.0F;
      byte var41 = 0;
      float var47 = 0.0F;
      long var2 = var0 ^ 78323256820222L;
      long var4 = var0 ^ 30670020767277L;
      float var7 = D(E) * U;
      byte var6 = 0;
      int var8 = 0;

      while (var8 < cc) {
         label193: {
            label201: {
               WeatherPipeline4.Inner_b var9 = cZ[var8];
               WeatherPipeline4.Inner_b var10000 = var9;
               if (var6 == 0) {
                  if (!var9.Z) {
                     break label201;
                  }

                  var10000 = var9;
               }

               float var10;
               float var11;
               float var12;
               float var10001;
               float var10002;
               label186: {
                  var10 = (float)(var10000.t - x);
                  var11 = (float)(var9.R - v);
                  var12 = (float)(var9.N - c);
                  float var13 = (float)Math.sqrt((double)(var10 * var10 + var11 * var11 + var12 * var12));
                  float var14 = 1.0F - M(cw * 0.76F, cw, (float)Math.sqrt((double)(var10 * var10 + var12 * var12)));
                  var34 = var7 * cy[var9.W] * var14;
                  if (var0 > 0L) {
                     var10001 = 0.65F;
                     var10002 = 1.6F;
                     if (var6 != 0) {
                        break label186;
                     }

                     var34 *= M(0.65F, 1.6F, var13);
                  }

                  var10001 = 0.0F;
                  var10002 = var9.W == 0 ? 0.12F : 0.35F;
               }

               float var15;
               label202: {
                  var15 = var34 * M(var10001, var10002, var9.q);
                  float var58;
                  int var35 = (var58 = var15 - 0.002F) == 0.0F ? 0 : (var58 < 0.0F ? -1 : 1);
                  if (var6 == 0) {
                     if (var35 < 0) {
                        break label201;
                     }

                     var10000 = var9;
                     if (var6 != 0) {
                        break label202;
                     }

                     var35 = var9.W;
                  }

                  if (var35 == 0) {
                     Z(
                        var10,
                        var11,
                        var12,
                        var9.b * l,
                        0,
                        (0.12F + var9.C * 0.17F) * l,
                        var9.C,
                        var4,
                        0.0F,
                        -var9.n,
                        -var9.J,
                        -var9.E,
                        0.0F,
                        0.64F,
                        0.79F,
                        0.91F,
                        var15 * 0.52F,
                        0.36F,
                        0.62F,
                        0.91F,
                        var15 * 0.07F
                     );
                     if (var0 < 1L) {
                        break label193;
                     }

                     if (var6 == 0) {
                        break label201;
                     }
                  }

                  var10000 = var9;
               }

               label167: {
                  int var37 = var10000.W;
                  if (var0 >= 1L) {
                     if (var10000.W != 1) {
                        break label167;
                     }

                     Z(
                        var10,
                        var11,
                        var12,
                        var9.b * l,
                        1,
                        i * (0.35F + var9.C * 0.6F) + var9.C * (float) (Math.PI * 2),
                        var9.C,
                        var4,
                        0.0F,
                        0.0F,
                        1.0F,
                        0.0F,
                        0.0F,
                        0.9F,
                        0.95F,
                        1.0F,
                        var15 * 0.87F,
                        0.5F,
                        0.69F,
                        1.0F,
                        var15 * 0.055F
                     );
                     if (var0 <= 0L) {
                        break label193;
                     }

                     var37 = var6;
                  }

                  if (var37 == 0) {
                     break label201;
                  }
               }

               Z(
                  var10,
                  var11,
                  var12,
                  var9.b * l,
                  2,
                  (0.18F + var9.C * 0.24F) * l,
                  var9.C,
                  var4,
                  0.0F,
                  -var9.n,
                  -var9.J,
                  -var9.E,
                  0.0F,
                  1.0F,
                  0.78F,
                  0.36F,
                  var15 * 0.85F,
                  1.0F,
                  0.22F,
                  0.035F,
                  var15 * 0.7F
               );
            }

            var8++;
         }

         if (var6 != 0) {
            break;
         }
      }

      WeatherPipeline4.Inner_q[] var17 = O;
      int var19 = var17.length;
      int var21 = 0;

      float var39;
      while (true) {
         if (var21 < var19) {
            label146: {
               label145: {
                  label207: {
                     WeatherPipeline4.Inner_q var23 = var17[var21];
                     WeatherPipeline4.Inner_q var38 = var23;
                     if (var6 == 0) {
                        var39 = var23.l;
                        if (var6 != 0) {
                           break;
                        }

                        if (var23.l <= 0.0F) {
                           break label207;
                        }

                        var38 = var23;
                     }

                     float var25 = (float)(var38.s - x);
                     float var27 = (float)(var23.I - v);
                     float var29 = (float)(var23.n - c);
                     float var31 = var23.P / var23.l;
                     float var16 = var7 * cy[var23.O] * (1.0F - M(cw * 0.72F, cw, (float)Math.sqrt((double)(var25 * var25 + var29 * var29))));
                     WeatherPipeline4.Inner_q var40 = var23;
                     byte var46 = var6;
                     if (var0 > 0L) {
                        if (var6 == 0) {
                           label210: {
                              var41 = (byte)(var23.O);
                              if (var0 > 0L) {
                                 if (var23.O != 0) {
                                    break label210;
                                 }

                                 Z(
                                    var25,
                                    var27,
                                    var29,
                                    (0.04F + var31 * 0.34F) * l,
                                    3,
                                    var31,
                                    var23.t,
                                    var4,
                                    0.0F,
                                    0.0F,
                                    1.0F,
                                    0.0F,
                                    0.0F,
                                    0.65F,
                                    0.83F,
                                    0.94F,
                                    var16 * (1.0F - var31) * 0.38F,
                                    0.5F,
                                    0.74F,
                                    1.0F,
                                    var16 * (1.0F - var31) * 0.045F
                                 );
                                 var41 = var6;
                              }

                              if (var0 < 0L) {
                                 break label146;
                              }

                              if (var41 != 0) {
                                 break label145;
                              }

                              WeatherPipeline4.Inner_q var42 = var23;
                              if (var0 > 0L) {
                                 if (!(var23.P < 0.35F)) {
                                    break label207;
                                 }

                                 var42 = var23;
                              }

                              z(var42, var2, var25, var27, var29, var16, false);
                              if (var6 == 0) {
                                 break label207;
                              }
                           }

                           var40 = var23;
                        }

                        var46 = var6;
                     }

                     if (var46 == 0) {
                        float var51;
                        float var10003;
                        float var10004;
                        float var10005;
                        label116: {
                           label115: {
                              int var43 = var40.O;
                              if (var0 > 0L) {
                                 if (var40.O != 1) {
                                    break label115;
                                 }

                                 var39 = var25;
                                 var47 = var27;
                                 var51 = var29;
                                 var10003 = (0.04F + var23.t * 0.04F) * l;
                                 var10004 = 1.0F;
                                 var10005 = var31 * 0.55F;
                                 if (var0 <= 1L) {
                                    break label116;
                                 }

                                 Z(
                                    var25,
                                    var27,
                                    var29,
                                    var10003 * (1.0F - var10005),
                                    4,
                                    var31,
                                    var23.t,
                                    var4,
                                    0.0F,
                                    0.0F,
                                    1.0F,
                                    0.0F,
                                    0.0F,
                                    0.93F,
                                    0.97F,
                                    1.0F,
                                    var16 * (1.0F - var31) * 0.78F,
                                    0.6F,
                                    0.78F,
                                    1.0F,
                                    0.0F
                                 );
                                 var43 = var6;
                              }

                              if (var43 == 0) {
                                 break label207;
                              }
                           }

                           var39 = var25;
                           var47 = var27;
                           var51 = var29;
                           var10003 = 0.1F;
                           var10004 = var31;
                           var10005 = 0.46F;
                        }

                        Z(
                           var39,
                           var47,
                           var51,
                           (var10003 + var10004 * var10005) * l,
                           3,
                           var31,
                           var23.t,
                           var4,
                           1.0F,
                           0.0F,
                           1.0F,
                           0.0F,
                           0.0F,
                           1.0F,
                           0.63F,
                           0.18F,
                           var16 * (1.0F - var31) * 0.3F,
                           1.0F,
                           0.19F,
                           0.018F,
                           var16 * (1.0F - var31) * 0.7F
                        );
                        var40 = var23;
                     }

                     z(var40, var2, var25, var27, var29, var16, true);
                  }

                  var21++;
               }

               var41 = var6;
            }

            if (var41 == 0) {
               continue;
            }
         }

         if (var0 < 0L) {
            return;
         }

         var39 = w;
         break;
      }

      float var48 = 0.6F;
      if (var6 == 0) {
         if (!(var39 < 0.6F)) {
            return;
         }

         var39 = J;
         var48 = 0.001F;
      }

      float var59;
      int var45 = (var59 = var39 - var48) == 0.0F ? 0 : (var59 < 0.0F ? -1 : 1);
      if (var6 == 0) {
         if (var45 <= 0) {
            return;
         }

         var45 = 0;
      }

      var8 = var45;

      while (var8 < cf) {
         short var49 = 18614;
         long var52 = 504904545799744534L ^ var0;
         var19 = var8 * 7;
         float var22 = X[var19];
         float var24 = X[var19 + 1];
         float var26 = X[var19 + 2];
         float var28 = X[var19 + 3] - var22;
         float var30 = X[var19 + 4] - var24;
         float var32 = X[var19 + 5] - var26;
         float var33 = (float)Math.sqrt((double)(var28 * var28 + var30 * var30 + var32 * var32));
         var48 = (float)(h - x) + var22 + var28 * 0.5F;
         float var53 = (float)(a - v) + var24 + var30 * 0.5F;
         float var54 = (float)(d - c) + var26 + var32 * 0.5F;
         short var10006 = 20815;
         long var10007 = 5571757503014680025L ^ var0;
         float var55 = X[var19 + 6];
         short var56 = 20815;
         long var57 = 5571757503014680025L ^ var0;
         Z(
            var48,
            var53,
            var54,
            var55,
            6,
            var33 * 0.53F,
            (float)var8 * 0.03F,
            var4,
            0.0F,
            var28,
            var30,
            var32,
            0.0F,
            0.88F,
            0.94F,
            1.0F,
            var7 * J,
            0.37F,
            0.58F,
            1.0F,
            var7 * J * 0.88F
         );
         var8++;
         if (var6 != 0) {
            break;
         }
      }
   }

   private static void z(WeatherPipeline4.Inner_q var0, long var1, float var3, float var4, float var5, float var6, boolean var7) {
      long var8 = var1 ^ 102086647214035L;
      boolean var23 = false;
      int var24 = var7 ? 5 : 3;

      for (int var25 = 0; var25 < var24; var25++) {
         float var26 = var0.P;
         float var27 = var0.t * 28.0F + (float)var25 * (float) (Math.PI * 2) / (float)var24;
         float var28 = (var7 ? 0.7F : 0.32F) + var0.t * 0.35F;
         float var29 = (var7 ? 2.1F : 1.2F) - (var7 ? 4.2F : 7.2F) * var26;
         float var30 = (var7 ? 2.1F : 1.2F) * var26 - (var7 ? 2.1F : 3.6F) * var26 * var26;
         if (!(var30 <= 0.0F)) {
            float var31 = var6 * (1.0F - var26 / (var7 ? 0.95F : 0.35F));
            float var10000 = var3 + class_3532.method_15362((double)var27) * var28 * var26;
            float var10001 = var4 + var30;
            float var10003 = class_3532.method_15374((double)var27);
            if (var1 >= 1L) {
               var10003 = var10003 * var28 * var26;
            }

            float var10002 = var5 + var10003;
            var10003 = (var7 ? 0.018F : 0.01F) * l;
            int var10004 = var7 ? 5 : 0;
            float var10005 = var7 ? 0.027F : 0.018F;
            float var10006 = var0.t;
            float var10008 = class_3532.method_15362((double)var27) * var28;
            float var10010 = class_3532.method_15374((double)var27) * var28;
            float var10012 = var7 ? 1.0F : 0.73F;
            float var10013 = var7 ? 0.8F : 0.87F;
            float var10014 = var7 ? 0.36F : 1.0F;
            float var10015 = var31;
            if (var1 > 1L) {
               var10015 = var31 * 0.7F;
            }

            float var10016 = var7 ? 1.0F : 0.5F;
            float var10017 = var7 ? 0.23F : 0.72F;
            float var10018 = var7 ? 0.035F : 1.0F;
            float var10 = var31 * (var7 ? 0.6F : 0.02F);
            float var11 = var10018;
            float var12 = var10017;
            float var13 = var10016;
            float var14 = var10015;
            float var15 = var10014;
            float var16 = var10013;
            float var17 = var10012;
            float var18 = 0.0F;
            float var19 = var10010;
            float var21 = var10008;
            float var22 = 0.0F;
            Z(
               var10000,
               var10001,
               var10002,
               var10003,
               var10004,
               var10005,
               var10006,
               var8,
               var22,
               var21,
               var29,
               var19,
               var18,
               var17,
               var16,
               var15,
               var14,
               var13,
               var12,
               var11,
               var10
            );
         }
      }
   }

   private static void H(int var0, class_638 var1, WeatherModule var2, short var3, char var4, int var5, float var6) {
      WeatherModule var17 = null;
      float var23 = 0.0F;
      int var9;
      int var10;
      int var11;
      byte var12;
      int var18;
      label128: {
         label131: {
            long var7 = (long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
            long var10001 = var7 ^ 32252689687790L;
            var9 = (int)((var7 ^ 32252689687790L) >>> 56);
            var10 = (int)((var7 ^ 32252689687790L) << 8 >>> 32);
            var11 = (int)(var10001 << 40 >>> 40);
            w += var6;
            var12 = 0;
            var18 = ((var2.enabled()) ? 1 : 0);
            if (var12 == 0) {
               if (var18 == 0) {
                  break label131;
               }

               var18 = var5;
            }

            label132: {
               if (var12 == 0) {
                  if (var18 != 0) {
                     break label131;
                  }

                  var17 = var2;
                  if (var12 != 0) {
                     break label132;
                  }

                  var18 = ((var2.j.enabled()) ? 1 : 0);
               }

               if (var18 == 0) {
                  break label131;
               }

               var17 = var2;
            }

            float var26;
            var18 = (var26 = var17.f.floatValue() - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            if (var12 != 0) {
               break label128;
            }

            if (var18 > 0) {
               var18 = 1;
               break label128;
            }
         }

         var18 = 0;
      }

      label147: {
         label135: {
            int var13 = var18;
            var18 = var12;
            if (var4 >= 0) {
               if (var12 != 0) {
                  break label135;
               }

               var18 = var13;
            }

            if (var0 <= 0) {
               break label147;
            }

            if (var18 == 0) {
               J = 0.0F;
               w = 10.0F;
               var18 = 0;
               break label147;
            }

            N -= var6;
         }

         label136: {
            float var20 = N;
            float var24 = 0.0F;
            if (var12 == 0) {
               label137: {
                  label88: {
                     if (N <= 0.0F) {
                        var20 = E;
                        if (var12 != 0) {
                           break label137;
                        }

                        var24 = 0.7F;
                        if (var3 <= 0) {
                           break label88;
                        }

                        if (E > 0.7F) {
                           var20 = U;
                           if (var12 != 0) {
                              break label137;
                           }

                           var24 = 0.5F;
                           if (var0 <= 0) {
                              break label88;
                           }

                           if (U > 0.5F) {
                              float var14 = (float)Math.atan2((double)r, (double)p) + (e ? 0.16F : (G.nextFloat() - 0.5F) * 1.6F);
                              float var15 = e ? 30.0F : 18.0F + G.nextFloat() * 25.0F;
                              e = false;
                              h = x + (double)(class_3532.method_15362((double)var14) * var15);
                              d = c + (double)(class_3532.method_15374((double)var14) * var15);
                              float var16 = M.height(var1, h, d, i);
                              float var21 = var16;
                              if (var12 == 0) {
                                 label78: {
                                    var18 = ((Float.isFinite(var16)) ? 1 : 0);
                                    if (var0 >= 0) {
                                       if (var18 == 0) {
                                          break label78;
                                       }

                                       a = (double)var16;
                                       H((byte)var9, var10, var11);
                                       w = 0.0F;
                                       var18 = b + 1;
                                    }

                                    b = var18;
                                    dev.purxiy.features.weather.WeatherSounds.thunder(Math.sqrt((h - x) * (h - x) + (a - v) * (a - v) + (d - c) * (d - c)));
                                 }

                                 var21 = (5.5F + G.nextFloat() * 9.5F) / (0.65F + cX * 0.35F);
                              }

                              N = var21;
                           }
                        }
                     }

                     var20 = (float)(
                           Math.exp((double)(-w * 13.0F))
                              + 0.6 * Math.exp(-Math.pow(((double)w - 0.13) / 0.03, 2.0))
                              + 0.28 * Math.exp(-Math.pow(((double)w - 0.255) / 0.035, 2.0))
                        )
                        * D(E);
                     var24 = var2.f.floatValue();
                  }

                  var23 = var20 * var24;
                  if (var12 != 0) {
                     break label136;
                  }

                  J = var23;
                  var20 = w;
               }

               var24 = 0.6F;
            }

            if (!(var20 >= var24)) {
               return;
            }

            var23 = 0.0F;
         }

         J = var23;
         return;
      }

      e = ((var18) != 0);
   }

   private static void H(byte var0, int var1, int var2) {
      float var39 = 0.0F;
      long var3 = (long)var0 << 56 | (long)var1 << 32 >>> 8 | (long)var2 << 40 >>> 40;
      int var5 = (int)((var3 ^ 67836491581375L) >>> 32);
      long var6 = (var3 ^ 67836491581375L) << 32 >>> 32;
      cf = 0;
      byte var15 = 0;
      float var16 = Math.max(32.0F, (float)(v - a) + 34.0F + G.nextFloat() * 16.0F);
      float var17 = 0.0F;
      float var18 = 0.0F;
      float var19 = 0.0F;
      int var20 = 0;

      while (var20 < a(1582, 7466063177416512672L ^ var3)) {
         float var21 = var16 * (float)(var20 + 1) / 22.0F;
         int var10000 = var15;
         float var22 = var17 + (G.nextFloat() - 0.5F) * 3.0F;
         float var23 = var19 + (G.nextFloat() - 0.5F) * 3.0F;
         float var24 = 0.073F + (1.0F - (float)var20 / 22.0F) * 0.047F;
         float var25 = (var17 + var22) * 0.5F + (G.nextFloat() - 0.5F) * 0.42F;
         float var26 = (var18 + var21) * 0.5F;
         float var27 = (var19 + var23) * 0.5F + (G.nextFloat() - 0.5F) * 0.42F;
         if (var1 > 0) {
            A(var5, var17, var18, var19, var25, var26, var27, var6, var24);
            if (var15 == 0) {
               float var37 = var25;
               float var10001 = var26;
               float var10002 = var27;

               label68:
               while (true) {
                  float var12 = var10002;
                  float var13 = var10001;
                  float var14 = var37;
                  A(var5, var14, var13, var12, var22, var21, var23, var6, var24);

                  label66:
                  do {
                     if (var20 > 4) {
                        var10000 = var20;

                        while (true) {
                           label83: {
                              int var40 = var15;
                              if (var0 >= 0) {
                                 if (var15 != 0) {
                                    break label83;
                                 }

                                 var40 = a(19425, 420630112271948128L ^ var3);
                              }

                              if (var10000 >= var40) {
                                 break;
                              }

                              var39 = G.nextFloat();
                              if (var15 != 0) {
                                 break label68;
                              }

                              float var41;
                              var10000 = (var41 = var39 - 0.34F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                           }

                           if (var10000 >= 0) {
                              break;
                           }

                           float var28 = var22;
                           float var29 = var21;
                           float var30 = var23;
                           float var31 = G.nextFloat() * (float) (Math.PI * 2);
                           int var32 = 3 + G.nextInt(4);
                           int var33 = 0;

                           while (true) {
                              if (var33 >= var32) {
                                 continue label66;
                              }

                              float var34 = var28 + class_3532.method_15362((double)var31) * (1.2F + G.nextFloat() * 1.3F);
                              float var35 = var29 - 1.2F - G.nextFloat() * 1.5F;
                              var37 = var30;
                              var10001 = class_3532.method_15374((double)var31);
                              var10002 = 1.2F + G.nextFloat() * 1.3F;
                              if (var15 != 0) {
                                 continue label68;
                              }

                              float var36 = var30 + var10001 * var10002;
                              var10000 = var15;
                              A(var5, var28, var29, var30, var34, var35, var36, var6, 0.045F * (1.0F - (float)var33 / (float)var32) + 0.014F);
                              if (var0 < 0) {
                                 break;
                              }

                              var28 = var34;
                              var29 = var35;
                              var30 = var36;
                              var31 += (G.nextFloat() - 0.5F) * 0.7F;
                              var33++;
                              if (var15 != 0) {
                                 continue label66;
                              }
                           }
                        }
                     }
                  } while (var2 < 0);

                  var17 = var22;
                  var18 = var21;
                  var39 = var23;
                  break;
               }

               var19 = var39;
               var20++;
            }

            var10000 = var15;
         }

         if (var10000 != 0) {
            break;
         }
      }
   }

   private static void A(int var0, float var1, float var2, float var3, float var4, float var5, float var6, long var7, float var9) {
      long var10 = (long)var0 << 32 | var7 << 32 >>> 32;
      boolean var12 = false;
      int var10000 = cf;
      int var10001 = X.length / a(18614, 504926728969624985L ^ var10);
      if (var0 > 0) {
         if (var10000 == var10001) {
            return;
         }

         var10000 = cf;
         var10001 = cf;
      }

      cf = var10001 + 1;
      int var13 = var10000 * a(18614, 504926728969624985L ^ var10);
      X[var13] = var1;
      X[var13 + 1] = var2;
      X[var13 + 2] = var3;
      X[var13 + 3] = var4;
      X[var13 + 4] = var5;
      X[var13 + 5] = var6;
      X[var13 + a(20815, 5571744115131188310L ^ var10)] = var9;
   }

   private static void Z(
      float var0,
      float var1,
      float var2,
      float var3,
      int var4,
      float var5,
      float var6,
      long var7,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21
   ) {
      int var28 = 0;
      long var22 = var7 ^ 91751191086914L;
      boolean var24 = false;
      int var10001 = 31648;
      long var10002 = 6465443397735117087L ^ var7;
      if (L != 6200) {
         int var10000;
         label83: {
            label82: {
               if (var17 < 0.002F) {
                  float var45;
                  var10000 = (var45 = var21 - 0.002F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
                  var28 = 0;
                  if (var7 < 1L) {
                     break label83;
                  }

                  if (false) {
                     break label82;
                  }

                  if (var10000 < 0) {
                     return;
                  }
               }

               var10000 = var4;
            }

            var28 = 0;
         }

         label70: {
            label89: {
               if (var7 > 1L) {
                  if (var28 == 0) {
                     if (var10000 == 0) {
                        break label89;
                     }

                     var10000 = var4;
                  }

                  var28 = 0;
               }

               if (var7 > 1L) {
                  if (var28 == 0) {
                     if (var10000 == 1) {
                        break label89;
                     }

                     var10000 = var4;
                  }

                  var28 = 0;
               }

               if (var7 > 1L) {
                  if (var28 == 0) {
                     if (var10000 == 4) {
                        break label89;
                     }

                     var10000 = var4;
                  }

                  var28 = 0;
               }

               label90: {
                  if (var7 > 1L) {
                     if (var28 != 0) {
                        break label90;
                     }

                     var28 = 3;
                  }

                  if (var10000 != var28) {
                     break label70;
                  }

                  float var46;
                  var10000 = (var46 = var9 - 0.5F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
               }

               if (var10000 >= 0) {
                  break label70;
               }
            }

            var14 *= R;
            var15 *= R;
            var16 *= R;
            var18 *= R;
            var19 *= R;
            var20 *= R;
         }

         float var25 = var0 * p + var1 * V + var2 * r;
         if (!(var25 < -Math.max(var5, var3) - 0.5F)) {
            var10001 = (short)24196;
            var10002 = 7203385823058908216L ^ var7;
            int var26 = L * 12;
            T[var26] = var0;
            T[var26 + 1] = var1;
            T[var26 + 2] = var2;
            T[var26 + 3] = var3;
            T[var26 + 4] = (float)var4;
            T[var26 + 5] = var5;
            short var32 = 20815;
            long var10003 = 5571726835483401204L ^ var7;
            T[var26 + 6] = var6;
            short var33 = 19818;
            var10003 = 7817073880209442813L ^ var7;
            T[var26 + 7] = var9;
            short var34 = 32368;
            var10003 = 8423155378006488316L ^ var7;
            T[var26 + 8] = var10;
            short var35 = 24252;
            var10003 = 237975930323227690L ^ var7;
            T[var26 + 9] = var11;
            short var36 = 23505;
            var10003 = 4408102512888369482L ^ var7;
            T[var26 + 10] = var12;
            short var37 = 18370;
            var10003 = 7434793135174176093L ^ var7;
            T[var26 + 11] = var13;
            Y[L * 2] = a(var22, var14, var15, var16, var17);
            Y[L * 2 + 1] = a(var22, var18, var19, var20, var21);
            long[] var27 = f;
            var10001 = L;
            var10002 = (long)Float.floatToRawIntBits(Math.max(0.0F, var25));
            short var44 = 1972;
            long var10004 = 1836452568961617201L ^ var7;
            var27[var10001] = var10002 << 32 | (long)L;
            L++;
         }
      }
   }

   private static int a(long var0, float var2, float var3, float var4, float var5) {
      int var10000 = v(var2);
      int var10001 = v(var3);
      short var10002 = 18338;
      long var10003 = 3900751863718038121L ^ var0;
      var10000 |= var10001 << 8;
      var10001 = v(var4);
      var10002 = 985;
      var10003 = 938452429486624267L ^ var0;
      var10000 |= var10001 << 16;
      var10001 = v(var5);
      var10002 = 13613;
      var10003 = 6522863132982622432L ^ var0;
      return var10000 | var10001 << 24;
   }

   private static int v(float var0) {
      return (int)(Math.min(1.0F, Math.max(0.0F, var0)) * 255.0F + 0.5F);
   }
   private static void D(long var0) {
      ByteBuffer var19 = null;
      long var21 = 0L;
      long var2;
      byte var4;
      int var5;
      int var16;
      label134: {
         label137: {
            int var10001;
            label132: {
               label138: {
                  var2 = var0 ^ 78159223742613L;
                  var5 = L * cF;
                  var4 = 0;
                  ByteBuffer var10000 = m;
                  if (var4 == 0) {
                     if (m == null) {
                        break label138;
                     }

                     var10000 = m;
                  }

                  var16 = var10000.capacity();
                  var10001 = var4;
                  if (var0 > 0L) {
                     if (var4 != 0) {
                        break label134;
                     }

                     var10001 = var5;
                  }

                  if (var0 < 1L) {
                     break label132;
                  }

                  if (var16 >= var10001) {
                     break label137;
                  }
               }

               short var17 = 32717;
               long var23 = 8348328427707615663L ^ var0;
               var16 = 6200 * cF;
               var10001 = var5;
            }

            int var28;
            label119: {
               ByteBuffer var10002 = m;
               if (var4 == 0) {
                  if (m == null) {
                     short var29 = 24583;
                     long var10003 = 5875666222745048695L ^ var0;
                     var28 = 1024 * cF;
                     break label119;
                  }

                  var10002 = m;
               }

               var28 = var10002.capacity() * 2;
            }

            label113: {
               int var6 = Math.min(var16, Math.max(var10001, var28));
               ByteBuffer var18 = m;
               var10001 = var4;
               if (var0 >= 1L) {
                  if (var4 == 0) {
                     if (m == null) {
                        var19 = MemoryUtil.memAlloc(var6);
                        break label113;
                     }

                     var18 = m;
                  }

                  var10001 = var6;
               }

               var19 = MemoryUtil.memRealloc(var18, var10001);
            }

            m = var19;
         }

         var16 = L;
      }

      long[] var14 = m(var16, var2);
      long var7 = MemoryUtil.memAddress(m);
      int var9 = 0;

      label100:
      while (true) {
         if (var9 < L) {
            int var10 = (int)var14[L - 1 - var9];
            long var20 = var7;
            long var25 = (long)var9;
            int var30 = cF;

            label95:
            while (true) {
               long var31 = (long)var30;

               label93:
               while (true) {
                  long var11 = var20 + var25 * var31;

                  do {
                     if (var4 != 0) {
                        return;
                     }

                     int var13 = 0;

                     label80: {
                        label79:
                        while (true) {
                           short var26 = 21400;
                           long var32 = 4341914572587492836L ^ var0;
                           if (var13 < 12) {
                              var21 = var11;
                           } else {
                              var21 = var11 + b(24433, 7647559873670609281L ^ var0);
                              if (var0 >= 1L) {
                                 MemoryUtil.memPutInt(var21, Y[var10 * 2]);
                                 var21 = var11;
                                 var25 = b(22053, 684440177124470992L ^ var0);
                                 break;
                              }
                           }

                           do {
                              if (var0 < 0L) {
                                 break label80;
                              }

                              var25 = (long)var13;
                              if (var4 != 0) {
                                 break label79;
                              }

                              long var22 = var21 + var25 * b(9909, 15274154747199555L ^ var0);
                              short var33 = 21400;
                              long var10004 = 4341914572587492836L ^ var0;
                              MemoryUtil.memPutFloat(var22, T[var10 * 12 + var13]);
                              var13++;
                              if (var4 == 0) {
                                 continue label79;
                              }

                              var21 = var11 + b(24433, 7647559873670609281L ^ var0);
                           } while (var0 < 1L);

                           MemoryUtil.memPutInt(var21, Y[var10 * 2]);
                           var21 = var11;
                           var25 = b(22053, 684440177124470992L ^ var0);
                           break;
                        }

                        var21 += var25;
                     }

                     MemoryUtil.memPutInt(var21, Y[var10 * 2 + 1]);
                     var13 = 1;

                     while (var13 < 4) {
                        var20 = var11;
                        var25 = var11;
                        var31 = (long)I * (long)var13;
                        if (var4 != 0) {
                           continue label93;
                        }

                        var25 = var11 + var31;
                        var30 = I;
                        if (var0 <= 0L) {
                           continue label95;
                        }

                        MemoryUtil.memCopy(var11, var25, (long)I);
                        var13++;
                        if (var4 != 0) {
                           break;
                        }
                     }
                  } while (var0 <= 0L);

                  var9++;
                  if (var4 == 0) {
                     continue label100;
                  }
                  break label95;
               }
            }
         }

         if (var0 > 0L) {
            m.clear().limit(var5);
         }
         break;
      }
   }
   private static long[] m(int var0, long var1) {
      long[] var4 = f;
      long[] var5 = n;
      int var10001 = 24346;
      long var10002 = 4762488092784167397L ^ var1;
      byte var6 = 40;
      byte var3 = 0;

      label109:
      while (true) {
         byte var10000 = var6;

         label107:
         while (true) {
            var10001 = (short)22650;
            var10002 = 8925864298671672977L ^ var1;
            if (var10000 < 64) {
               Arrays.fill(B, 0);
            } else {
               if (var1 > 1L) {
                  return var4;
               }

               Arrays.fill(B, 0);
            }

            label105:
            while (true) {
               int var7 = 0;

               label100:
               while (true) {
                  if (var7 < var0) {
                     int[] var15 = B;
                     var10001 = (int)(var4[var7] >>> var6);
                     int var20 = var3;

                     do {
                        if (var20 != 0) {
                           Arrays.fill(var15, var10001);
                           continue label105;
                        }

                        short var21 = 3464;
                        long var10003 = 533413261462592360L ^ var1;
                        var10001 &= 255;
                        var20 = var15[var10001] + 1;
                     } while (var1 <= 1L);

                     var15[var10001]++;
                     var7++;
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  var7 = 0;
                  if (var1 <= 0L) {
                     continue label105;
                  }

                  int var8 = 0;

                  while (true) {
                     short var18 = 26559;
                     var10002 = 282066800331632969L ^ var1;
                     if (var8 >= 256) {
                        break label100;
                     }

                     if (var3 != 0) {
                        Arrays.fill(B, 0);
                        continue label105;
                     }

                     int var9 = B[var8];
                     if (var1 < 0L) {
                        var7 = var3;
                        break;
                     }

                     B[var8] = var7;
                     var7 += var9;
                     var8++;
                     if (var3 != 0) {
                        break label100;
                     }
                  }
               }

               if (var1 >= 1L) {
                  int var12 = 0;

                  while (true) {
                     if (var12 < var0) {
                        long var14 = var4[var12];
                        int var23 = (int)(var14 >>> var6);
                        short var10004 = 5305;
                        long var10005 = 6633991510132507208L ^ var1;
                        var5[B[var23 & 0xFF]++] = var14;
                        if (var3 != 0) {
                           continue label109;
                        }

                        var12++;
                        if (var1 <= 0L) {
                           break;
                        }

                        if (var3 == 0) {
                           continue;
                        }
                     }

                     long[] var13 = var4;
                     var10000 = var3;
                     var4 = var5;
                     var5 = var13;
                     if (var1 <= 1L) {
                        continue label107;
                     }

                     var6 += 8;
                     if (var3 == 0) {
                        continue label109;
                     }

                     if (var1 > 1L) {
                        return var4;
                     }

                     Arrays.fill(B, 0);
                     break;
                  }
               }
            }
         }
      }
   }

   private static void w(class_276 var0, long var1, class_276 var3, int var4, GpuTextureView var5) {
      int var2 = 0;
      long var6 = var1 ^ 124176569951172L;
      long var8 = var1 ^ 82944872048328L;
      long var10001 = var1 ^ 92221723492364L;
      int var10 = (int)((var1 ^ 92221723492364L) >>> 32);
      int var11 = (int)((var1 ^ 92221723492364L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var1 ^ 28188812572253L;
      long var15 = var1 ^ 82957667833734L;
      boolean var17 = false;

      try {
         GpuTextureView var18 = var0.method_71639();
         GpuTextureView var19 = var3.method_71640();
         if (var18 == null || var19 == null) {
            return;
         }

         GpuDevice var20 = RenderSystem.getDevice();
         RenderPipeline var21 = var5 != null ? dev.purxiy.features.weather.WeatherPipeline3.r : dev.purxiy.features.weather.WeatherPipeline3.c;
         if (!var20.precompilePipeline(var21).isValid()) {
            return;
         }

         CommandEncoder var22;
         int var23;
         label120: {
            var22 = var20.createCommandEncoder();
            var23 = var4 * cF;
            if (true) {
               if (s != null && !s.isClosed()) {
                  break label120;
               }

               Supplier var37 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = 580377960 + (char)-23515;
                  int var10001x = -580377960 + -((char)-150);
                  int var10002x = (int)var6;
                  return "Purxiy weather uniforms";
               });
               short var10002 = 3986;
               long var10003 = 6648170962371296030L ^ var1;
               s = var20.createBuffer(var37, 136, b(11202, 6656572834477445081L ^ var1));
            }

            if (g == null) {
               short var10000 = 22031;
               var10001 = 8974371972622672517L ^ var1;
               g = MemoryUtil.memAlloc(48);
            }
         }

         label133: {
            GpuBuffer var34 = u;
            if (true) {
               if (u != null && !u.isClosed() && u.size() >= (long)var23) {
                  break label133;
               }

               var34 = u;
            }

            label111: {
               if (true) {
                  if (var34 == null) {
                     break label111;
                  }

                  var34 = u;
               }

               var34.close();
            }

            long var24 = b(22721, 74350881535229144L ^ var1);

            while (var24 < (long)var23) {
               var24 <<= 1;
               if (false) {
                  break;
               }
            }

            Supplier var39 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = 681432930 - 24970;
               int var10001x = -681432930 - -28532;
               int var10002x = (int)var15;
               return "Purxiy weather vertices";
            });
            short var48 = 26789;
            long var57 = 3874909335495072800L ^ var1;
            u = var20.createBuffer(var39, 40, Math.min(b(19330, 4780824604727635871L ^ var1) * (long)cF, var24));
         }

         var22.writeToBuffer(u.slice(0L, (long)var23), m);
         var22.writeToBuffer(
            s.slice(),
            Std140Builder.intoBuffer(g.clear())
               .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.14F, 0.0F)
               .putVec4((float)var18.getWidth(0), (float)var18.getHeight(0), i, J)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .get()
         );
         GpuBufferSlice var33 = RenderSystem.getDynamicUniforms()
            .method_71106(cC ? P : RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
         if (cC) {
            if (c3 == null || c3.isClosed()) {
               Supplier var40 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = 627956370 - 22021;
                  int var10001x = 627956370 - 10578;
                  int var10002x = (int)var8;
                  return "Purxiy weather projection";
               });
               short var49 = 14728;
               long var58 = 6982138298293619975L ^ var1;
               c3 = var20.createBuffer(var40, 136, b(498, 5172576035982878188L ^ var1));
               if (z == null) {
                  short var35 = 28665;
                  var10001 = 2655961344451402606L ^ var1;
                  z = MemoryUtil.memAlloc(64);
               }
            }

            var22.writeToBuffer(c3.slice(), Std140Builder.intoBuffer(z.clear()).putMat4f(j).get());
         }

         class_5590 var25 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         int var50 = 23633;
         long var59 = 6591404428444297445L ^ var1;
         GpuBuffer var26 = var25.method_68274(var4 * 6);
         RenderPass var27 = var22.createRenderPass(() -> {
            long var3x = (long)var10 << 32 | (long)var11 << 48 >>> 32 | (long)var2 << 48 >>> 48;
            return a(903727650 + 22570, -903727650 + -18160, (int)var3x);
         }, var18, OptionalInt.empty());

         try {
            var27.setPipeline(var21);
            RenderSystem.bindDefaultUniforms(var27);
            if (cC) {
               int var42 = 1053802800 + 8467;
               var50 = 1053802800 - 8454;
               int var60 = (int)var1;
               var27.setUniform("Projection", c3);
               var27.setUniform(a(1053802800 + 8488, 1053802800 - 15556, (int)var1), D);
            }

            if (var5 != null) {
               int var43 = 1053802800 + 8489;
               var50 = 1053802800 + 15064;
               int var61 = (int)var1;
               var27.bindTexture("HandMaskSampler", var5, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            }

            int var44 = 1053802800 + 8475;
            var50 = -1053802800 + -399;
            int var62 = (int)var1;
            var27.setUniform("DynamicTransforms", var33);
            int var45 = 1053802800 + 8490;
            var50 = -1053802800 + -9640;
            int var63 = (int)var1;
            var27.setUniform("PurxiyWeatherParticles", s);
            int var46 = 1053802800 + 8474;
            var50 = 1053802800 - 9923;
            int var64 = (int)var1;
            var27.bindTexture("DepthSampler", var19, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            var27.setVertexBuffer(0, u);
            var27.setIndexBuffer(var26, var25.method_31924());
            short var10004 = 20815;
            long var10005 = 5571682337902650874L ^ var1;
            var27.drawIndexed(0, 0, var4 * 6, 1);
            int var36 = 1053802800 + 8465;
            int var47 = -1053802800 - -15835;
            var50 = (int)var1;
            metric("drawn");
         } catch (Throwable var31) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var30) {
                  var31.addSuppressed(var30);
               }
            }

            throw var31;
         }

         if (var27 != null) {
            var27.close();
         }
      } catch (Throwable var32) {
         z(var13, var32);
      }
   }

   private static void z(long var0, Throwable var2) {
      boolean var3 = false;
      if (var0 > 1L) {
         if (var2.toString().equals(W)) {
            return;
         }

         W = var2.toString();
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Custom weather rendering failed", var2);
   }

   private static void d(long var0) {
      cc = 0;
      o = false;
      J = 0.0F;
      w = 10.0F;
      boolean var2 = false;

      for (WeatherPipeline4.Inner_q var6 : O) {
         var6.l = 0.0F;
         if (var2) {
            break;
         }
      }
   }

   private static void Z(long var0) {
      long var2 = var0 ^ 1424331179544L;
      d(var2);
      boolean var4 = false;
      M.clear();
      Arrays.fill(cy, 0.0F);
      WeatherPipeline4.Inner_b[] var5 = cZ;
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            WeatherPipeline4.Inner_b var8 = var5[var7];
            if (var0 > 0L) {
               var8.D = 0.0F;
               if (var4) {
                  break;
               }

               var7++;
            }

            if (!var4) {
               continue;
            }
         }

         E = 0.0F;
         U = 1.0F;
         if (var0 >= 1L) {
            i = 0.0F;
            N = 3.5F;
            cf = 0;
            b = 0;
            e = false;
         }
         break;
      }
   }

   public static void close() {
      long var0 = 91830052637710L;
      long var2 = var0 ^ 116283641232829L;
      Z(var2);
      q = null;
      F = 0L;
      if (u != null) {
         u.close();
         u = null;
      }

      if (s != null) {
         s.close();
         s = null;
      }

      if (m != null) {
         MemoryUtil.memFree(m);
         m = null;
      }

      if (g != null) {
         MemoryUtil.memFree(g);
         g = null;
      }

      if (c3 != null) {
         c3.close();
         c3 = null;
      }

      if (z != null) {
         MemoryUtil.memFree(z);
         z = null;
      }

      y = 0;
      W = null;
   }

   private static float p(float var0, int var1, byte var2, float var3, int var4, float var5) {
      boolean var8 = false;
      float var10000 = var0;
      float var10001 = var3;
      if (var2 < 0) {
         if (!(var0 < var3)) {
            return Math.max(var3, var0 - var5);
         }

         var10000 = var3;
         var10001 = var0 + var5;
      }

      return Math.min(var10000, var10001);
   }

   private static float D(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float M(float var0, float var1, float var2) {
      return D(Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F));
   }

   private static float h(int var0, int var1, WeatherPipeline4.Inner_b var2, byte var3, class_638 var4) {
      int var8 = class_3532.method_15357(var2.t);
      byte var7 = 0;
      int var9 = class_3532.method_15357(var2.N);
      if (var7 == 0) {
         label42: {
            int var10000 = var8;
            if (var3 <= 0) {
               if (var8 != var2.U) {
                  break label42;
               }

               var10000 = var9;
            }

            label43: {
               int var10001 = var7;
               if (var0 > 0) {
                  if (var7 != 0) {
                     break label43;
                  }

                  var10001 = var2.M;
               }

               if (var10000 != var10001) {
                  break label42;
               }

               if (var7 != 0) {
                  return i;
               }

               float var11;
               var10000 = (var11 = i - var2.D) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            }

            if (var10000 < 0) {
               return var2.e;
            }
         }

         var2.U = var8;
         var2.M = var9;
         var2.e = M.read(var4, var8, var9, i);
      }

      var2.D = i + 0.35F + var2.C * 0.23F;
      return var2.e;
   }

   public static void install(WeatherModule var0, ModuleContext var1) {
      K = var0;
      Z = var1;
   }

   public static void metric(String var0) {
      if (Z != null) {
         Z.metric(var0, var0.equals("drawn") ? (double)(++ca) : (double)(++cP));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         if (u != null) {
            u.close();
         }
      } catch (Exception var92) {
         var2++;
      } finally {
         u = null;
      }

      try {
         if (s != null) {
            s.close();
         }
      } catch (Exception var90) {
         var2++;
      } finally {
         s = null;
      }

      try {
         if (c3 != null) {
            c3.close();
         }
      } catch (Exception var88) {
         var2++;
      } finally {
         c3 = null;
      }

      try {
         if (m != null) {
            MemoryUtil.memFree(m);
         }
      } catch (Exception var86) {
         var2++;
      } finally {
         m = null;
      }

      try {
         if (g != null) {
            MemoryUtil.memFree(g);
         }
      } catch (Exception var84) {
         var2++;
      } finally {
         g = null;
      }

      try {
         if (z != null) {
            MemoryUtil.memFree(z);
         }
      } catch (Exception var82) {
         var2++;
      } finally {
         z = null;
      }

      close();
      dev.purxiy.features.weather.WeatherSounds.stop();
      K = null;
      Z = null;
      F = 0L;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var19 = 131919560702909L;
      long var21 = var19 ^ 13290287651769L;
      long var23 = var19 ^ 86390631610439L;
      String[] var17 = new String[21];
      int var15 = 0;
      String var14 = "ayà\u001d\u0017ß7\u0014à^\u0088E\u0011\u0005\u008eri\u009dÜÁ0~É\u0012\u001aRà)È\u001a\n0\u0003zL\u0007R[ÃÞ\u0096\u0017ë(%)ìþ(E\u007f Ý<ñAlZ·v.0ÌRí\u000eKv«w;u\u0019JñF\u0088ÞL´\u0005¶Ë/½Û\u0004K\u008eå\u007f\u0004Þ{ý4\u001f9¼\u0098öVÊ\u0085¯@´û<Çð7ßìèÈ¢HH\nª5P6\u0018\\\u0019~\n:\u001c\u0002ZºÚ;\u0086É\u008a\u0015J1\u0011\nj\u009aøÝu·\u008e\u0099\u0093@~rG|ÐÅÜ\u0005µ\u009aO\u0097×\u001fiÍ\u0005\u0099Ïq\u008a\"+ÌW¡ òF+ù¸\u008f\u0004º\u009b> Ëôé\u008c§\u008b\u0001*òÒòhfG\nº6bEh(E\u0096ùc\n=èw\u008eOH9_\u0090È\u00000U\u001c\u0093Ã\u0089aÏ\u0019µ\u001fB·\u0018\u0099ROf¡\u0017þx5\u0087\u0094ÈØß6\u008cc\u0012HÂAËy\u009b\u0019\u0098lK¡!ï\u0091gHd;´-P÷}Ø1P\u0014\u009f\u0084®up\u0016ÈþAó`¥Î<>JmËo1\u000b5(|\u0081r\u008bg\u000eu.l|Ã\u0014\u0006f\u0012ÃônÃ¢\u0003\u0019Pº";
      int var16 = "ayà\u001d\u0017ß7\u0014à^\u0088E\u0011\u0005\u008eri\u009dÜÁ0~É\u0012\u001aRà)È\u001a\n0\u0003zL\u0007R[ÃÞ\u0096\u0017ë(%)ìþ(E\u007f Ý<ñAlZ·v.0ÌRí\u000eKv«w;u\u0019JñF\u0088ÞL´\u0005¶Ë/½Û\u0004K\u008eå\u007f\u0004Þ{ý4\u001f9¼\u0098öVÊ\u0085¯@´û<Çð7ßìèÈ¢HH\nª5P6\u0018\\\u0019~\n:\u001c\u0002ZºÚ;\u0086É\u008a\u0015J1\u0011\nj\u009aøÝu·\u008e\u0099\u0093@~rG|ÐÅÜ\u0005µ\u009aO\u0097×\u001fiÍ\u0005\u0099Ïq\u008a\"+ÌW¡ òF+ù¸\u008f\u0004º\u009b> Ëôé\u008c§\u008b\u0001*òÒòhfG\nº6bEh(E\u0096ùc\n=èw\u008eOH9_\u0090È\u00000U\u001c\u0093Ã\u0089aÏ\u0019µ\u001fB·\u0018\u0099ROf¡\u0017þx5\u0087\u0094ÈØß6\u008cc\u0012HÂAËy\u009b\u0019\u0098lK¡!ï\u0091gHd;´-P÷}Ø1P\u0014\u009f\u0084®up\u0016ÈþAó`¥Î<>JmËo1\u000b5(|\u0081r\u008bg\u000eu.l|Ã\u0014\u0006f\u0012ÃônÃ¢\u0003\u0019Pº"
         .length();
      char var13 = '\f';
      int var29 = -1;

      label107:
      while (true) {
         String var10000 = var14.substring(++var29, var29 + var13);
         int var10001 = -1;

         while (true) {
            char[] var66;
            label102: {
               char[] var43 = var10000.toCharArray();
               int var10003 = var43.length;
               int var18 = 0;
               var66 = var43;
               int _vf_len_1 = var10003;
               char[] var78;
               int var10004;
               if (var10003 <= 1) {
                  var78 = var43;
                  var10004 = var18;
               } else {
                  var66 = var43;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label102;
                  }

                  var78 = var43;
                  var10004 = var18;
               }

               while (true) {
                  var78[var10004] = (char)(var78[var10004] ^ switch (var18 % 7) {
                     case 0 -> 17;
                     case 1 -> 92;
                     case 2 -> 82;
                     case 3 -> 4;
                     case 4 -> 87;
                     case 5 -> 85;
                     default -> 59;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var78 = var66;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var78 = var66;
                     var10004 = var18;
                  }
               }
            }

            String var85 = new String(var66).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var85;
                  if ((var29 += var13) >= var16) {
                     ab = var17;
                     bb = new String[21];
                     long[] var10 = new long[38];
                     int var7 = 0;
                     String var8 = "t\u0000³\u0085)\u00800ãþe\u0004\u0085j\u00ad8\u0096Qv\u0006'\u001b±4®Ñ\u0093RÉnÇíX#+c¨ýµ§`£\u008c\u007f\u0019,\u000b$\u0080\f\u0098Q½Rð,Ì7EïM\u008ds\u0090à$N\u0005Áz>¡ã\u008cÒ\u0097\u007fvâ²:\u0097¨Ï\u009c{¡\u009bS~h\n\u000f\u000e<@\u0087\u001e\u009b\u000by\u0095=Û(\u0013Ø\u0012Ûôõyk¾æÙ³=<ü\u0099\u001c-ÿzÑêò&\u0010Eö\r'r |¸´¹Ç¸ðJzF\u0099Ü\u000e3Ã\u00814½mySøR7üUË2\u0089u\u0093ô\u0019\u0099³²h{E\u0017ÆËvµ\u0085^xâ£{ä 9&À¸ãÒè\u0015B³\u0015\u0098³ä¹ÉÁ\u0082\u00ad\u0099ø¡®\u0097\u0093\u0012'){|\r\u009b\u009cÙóxÑ¯RÐ \u009ewpX\u0002DûÜ¿\u0086Vüÿ®Â\u008ebxë\u0006UØ½\u0010Æ3FAî\u0006Ûq\n\u0012<ñå2ñ{¿Y\u009cç2èË\u0015Ù¾!ô\u0083¨ð£R3j)";
                     int var9 = "t\u0000³\u0085)\u00800ãþe\u0004\u0085j\u00ad8\u0096Qv\u0006'\u001b±4®Ñ\u0093RÉnÇíX#+c¨ýµ§`£\u008c\u007f\u0019,\u000b$\u0080\f\u0098Q½Rð,Ì7EïM\u008ds\u0090à$N\u0005Áz>¡ã\u008cÒ\u0097\u007fvâ²:\u0097¨Ï\u009c{¡\u009bS~h\n\u000f\u000e<@\u0087\u001e\u009b\u000by\u0095=Û(\u0013Ø\u0012Ûôõyk¾æÙ³=<ü\u0099\u001c-ÿzÑêò&\u0010Eö\r'r |¸´¹Ç¸ðJzF\u0099Ü\u000e3Ã\u00814½mySøR7üUË2\u0089u\u0093ô\u0019\u0099³²h{E\u0017ÆËvµ\u0085^xâ£{ä 9&À¸ãÒè\u0015B³\u0015\u0098³ä¹ÉÁ\u0082\u00ad\u0099ø¡®\u0097\u0093\u0012'){|\r\u009b\u009cÙóxÑ¯RÐ \u009ewpX\u0002DûÜ¿\u0086Vüÿ®Â\u008ebxë\u0006UØ½\u0010Æ3FAî\u0006Ûq\n\u0012<ñå2ñ{¿Y\u009cç2èË\u0015Ù¾!ô\u0083¨ð£R3j)"
                        .length();
                     int var6 = 0;

                     label81:
                     while (true) {
                        int var50 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var50, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var32 = var10;
                        var50 = var7++;
                        long var72 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var86 = -1;

                        while (true) {
                           long var91 = var72 ^ var19;
                           switch (var86) {
                              case 0:
                                 var32[var50] = var91;
                                 if (var6 >= var9) {
                                    cb = var10;
                                    db = new Integer[38];
                                    short var33 = 20411;
                                    cU = 6;
                                    short var34 = 5463;
                                    cr = 3;
                                    short var35 = 6189;
                                    cM = 2600;
                                    short var36 = 2755;
                                    cL = 400;
                                    short var37 = 17293;
                                    t = 2;
                                    short var38 = 10218;
                                    C = 6200;
                                    short var39 = 10682;
                                    H = 5;
                                    short var40 = 9342;
                                    S = 4;
                                    long[] var4 = new long[7];
                                    int var1 = 0;
                                    String var2 = "\t\u007fî{\tY9ÀGÈÑ\n\u001a7nbBX\u0099Ð>~¼i\u000063\u000eµ(Éc\\`\u009aÌ@ÉD'";
                                    int var3 = "\t\u007fî{\tY9ÀGÈÑ\n\u001a7nbBX\u0099Ð>~¼i\u000063\u000eµ(Éc\\`\u009aÌ@ÉD'".length();
                                    int var0 = 0;

                                    label71:
                                    while (true) {
                                       int var61 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var61, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var41 = var4;
                                       var61 = var1++;
                                       long var74 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var88 = -1;

                                       while (true) {
                                          var91 = var74 ^ var19;
                                          switch (var88) {
                                             case 0:
                                                var41[var61] = var91;
                                                if (var0 >= var3) {
                                                   eb = var4;
                                                   fb = new Long[7];
                                                   I = dev.purxiy.gfx.shader.ShaderPosLocal.AMBIENCE_VERTEX_SIZE;
                                                   cF = I * 4;
                                                   G = new Random(1985171525L);
                                                   cZ = new WeatherPipeline4.Inner_b[2600];
                                                   O = new WeatherPipeline4.Inner_q[400];
                                                   M = new WeatherPipeline4.Inner_x(var23);
                                                   cy = new float[3];
                                                   T = new float[74400];
                                                   Y = new int[12400];
                                                   f = new long[6200];
                                                   n = new long[6200];
                                                   B = new int[256];
                                                   X = new float[1120];
                                                   U = 1.0F;
                                                   l = 1.0F;
                                                   cw = 24.0F;
                                                   cV = 0.5F;
                                                   cX = 1.0F;
                                                   R = 1.0F;
                                                   w = 10.0F;
                                                   N = 3.5F;
                                                   P = new Matrix4f();
                                                   j = new Matrix4f();

                                                   for (int var25 = 0; var25 < 2600; var25++) {
                                                      cZ[var25] = new WeatherPipeline4.Inner_b(var21);
                                                   }

                                                   for (int var30 = 0; var30 < 400; var30++) {
                                                      O[var30] = new WeatherPipeline4.Inner_q();
                                                   }

                                                   break label107;
                                                }
                                                break;
                                             default:
                                                var41[var61] = var91;
                                                if (var0 < var3) {
                                                   continue label71;
                                                }

                                                var2 = "j!çâ6q°\u0095\u0001\bZÎNç·\u0016";
                                                var3 = "j!çâ6q°\u0095\u0001\bZÎNç·\u0016".length();
                                                var0 = 0;
                                          }

                                          int var63 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var63, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var41 = var4;
                                          var61 = var1++;
                                          var74 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var88 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var32[var50] = var91;
                                 if (var6 < var9) {
                                    continue label81;
                                 }

                                 var8 = "òÎ8S|\u0019£-\u008c´*·,C.2";
                                 var9 = "òÎ8S|\u0019£-\u008c´*·,C.2".length();
                                 var6 = 0;
                           }

                           int var52 = var6;
                           var6 += 8;
                           var11 = var8.substring(var52, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var32 = var10;
                           var50 = var7++;
                           var72 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var86 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var29);
                  break;
               default:
                  var17[var15++] = var85;
                  if ((var29 += var13) < var16) {
                     var13 = var14.charAt(var29);
                     continue label107;
                  }

                  var14 = "ÎU\u0086\f#Ý\"&1ÓýZÆ\u0081ð\u0017LÌÑµrmû7\u0005n\u0092õ\u0018xQ~\u001b\u008aÃÑ0 A";
                  var16 = "ÎU\u0086\f#Ý\"&1ÓýZÆ\u0081ð\u0017LÌÑµrmû7\u0005n\u0092õ\u0018xQ~\u001b\u008aÃÑ0 A".length();
                  var13 = 15;
                  var29 = -1;
            }

            var10000 = var14.substring(++var29, var29 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 21049) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 138;
            case 1 -> 77;
            case 2 -> 60;
            case 3 -> 170;
            case 4 -> 59;
            case 5 -> 108;
            case 6 -> 112;
            case 7 -> 98;
            case 8 -> 209;
            case 9 -> 41;
            case 10 -> 94;
            case 11 -> 110;
            case 12 -> 16;
            case 13 -> 82;
            case 14 -> 145;
            case 15 -> 250;
            case 16 -> 118;
            case 17 -> 2;
            case 18 -> 51;
            case 19 -> 160;
            case 20 -> 226;
            case 21 -> 158;
            case 22 -> 148;
            case 23 -> 163;
            case 24 -> 137;
            case 25 -> 123;
            case 26 -> 58;
            case 27 -> 19;
            case 28 -> 151;
            case 29 -> 185;
            case 30 -> 117;
            case 31 -> 62;
            case 32 -> 115;
            case 33 -> 252;
            case 34 -> 242;
            case 35 -> 125;
            case 36 -> 212;
            case 37 -> 165;
            case 38 -> 84;
            case 39 -> 68;
            case 40 -> 72;
            case 41 -> 135;
            case 42 -> 39;
            case 43 -> 222;
            case 44 -> 194;
            case 45 -> 199;
            case 46 -> 229;
            case 47 -> 201;
            case 48 -> 251;
            case 49 -> 122;
            case 50 -> 129;
            case 51 -> 74;
            case 52 -> 157;
            case 53 -> 169;
            case 54 -> 111;
            case 55 -> 8;
            case 56 -> 254;
            case 57 -> 76;
            case 58 -> 238;
            case 59 -> 247;
            case 60 -> 246;
            case 61 -> 159;
            case 62 -> 223;
            case 63 -> 109;
            case 64 -> 95;
            case 65 -> 36;
            case 66 -> 121;
            case 67 -> 81;
            case 68 -> 191;
            case 69 -> 174;
            case 70 -> 144;
            case 71 -> 219;
            case 72 -> 141;
            case 73 -> 224;
            case 74 -> 245;
            case 75 -> 120;
            case 76 -> 176;
            case 77 -> 214;
            case 78 -> 208;
            case 79 -> 244;
            case 80 -> 50;
            case 81 -> 227;
            case 82 -> 66;
            case 83 -> 154;
            case 84 -> 180;
            case 85 -> 139;
            case 86 -> 248;
            case 87 -> 116;
            case 88 -> 21;
            case 89 -> 17;
            case 90 -> 153;
            case 91 -> 134;
            case 92 -> 183;
            case 93 -> 218;
            case 94 -> 181;
            case 95 -> 65;
            case 96 -> 143;
            case 97 -> 107;
            case 98 -> 105;
            case 99 -> 249;
            case 100 -> 31;
            case 101 -> 167;
            case 102 -> 6;
            case 103 -> 177;
            case 104 -> 75;
            case 105 -> 198;
            case 106 -> 69;
            case 107 -> 189;
            case 108 -> 253;
            case 109 -> 132;
            case 110 -> 195;
            case 111 -> 87;
            case 112 -> 234;
            case 113 -> 133;
            case 114 -> 103;
            case 115 -> 85;
            case 116 -> 187;
            case 117 -> 240;
            case 118 -> 203;
            case 119 -> 14;
            case 120 -> 156;
            case 121 -> 7;
            case 122 -> 49;
            case 123 -> 113;
            case 124 -> 164;
            case 125 -> 0;
            case 126 -> 114;
            case 127 -> 46;
            case 128 -> 93;
            case 129 -> 241;
            case 130 -> 55;
            case 131 -> 61;
            case 132 -> 28;
            case 133 -> 91;
            case 134 -> 172;
            case 135 -> 231;
            case 136 -> 205;
            case 137 -> 34;
            case 138 -> 211;
            case 139 -> 11;
            case 140 -> 67;
            case 141 -> 216;
            case 142 -> 71;
            case 143 -> 25;
            case 144 -> 190;
            case 145 -> 140;
            case 146 -> 171;
            case 147 -> 188;
            case 148 -> 30;
            case 149 -> 173;
            case 150 -> 200;
            case 151 -> 47;
            case 152 -> 166;
            case 153 -> 4;
            case 154 -> 146;
            case 155 -> 206;
            case 156 -> 150;
            case 157 -> 104;
            case 158 -> 217;
            case 159 -> 155;
            case 160 -> 100;
            case 161 -> 175;
            case 162 -> 161;
            case 163 -> 1;
            case 164 -> 24;
            case 165 -> 152;
            case 166 -> 215;
            case 167 -> 149;
            case 168 -> 63;
            case 169 -> 44;
            case 170 -> 196;
            case 171 -> 33;
            case 172 -> 230;
            case 173 -> 73;
            case 174 -> 147;
            case 175 -> 86;
            case 176 -> 124;
            case 177 -> 15;
            case 178 -> 179;
            case 179 -> 162;
            case 180 -> 57;
            case 181 -> 54;
            case 182 -> 131;
            case 183 -> 3;
            case 184 -> 35;
            case 185 -> 37;
            case 186 -> 136;
            case 187 -> 128;
            case 188 -> 43;
            case 189 -> 18;
            case 190 -> 10;
            case 191 -> 45;
            case 192 -> 119;
            case 193 -> 56;
            case 194 -> 255;
            case 195 -> 64;
            case 196 -> 106;
            case 197 -> 89;
            case 198 -> 221;
            case 199 -> 38;
            case 200 -> 83;
            case 201 -> 130;
            case 202 -> 53;
            case 203 -> 9;
            case 204 -> 92;
            case 205 -> 22;
            case 206 -> 52;
            case 207 -> 213;
            case 208 -> 70;
            case 209 -> 202;
            case 210 -> 48;
            case 211 -> 78;
            case 212 -> 26;
            case 213 -> 207;
            case 214 -> 204;
            case 215 -> 225;
            case 216 -> 12;
            case 217 -> 210;
            case 218 -> 101;
            case 219 -> 102;
            case 220 -> 96;
            case 221 -> 29;
            case 222 -> 99;
            case 223 -> 228;
            case 224 -> 80;
            case 225 -> 186;
            case 226 -> 220;
            case 227 -> 32;
            case 228 -> 243;
            case 229 -> 232;
            case 230 -> 192;
            case 231 -> 23;
            case 232 -> 142;
            case 233 -> 90;
            case 234 -> 182;
            case 235 -> 193;
            case 236 -> 13;
            case 237 -> 40;
            case 238 -> 20;
            case 239 -> 236;
            case 240 -> 197;
            case 241 -> 88;
            case 242 -> 184;
            case 243 -> 5;
            case 244 -> 127;
            case 245 -> 126;
            case 246 -> 42;
            case 247 -> 79;
            case 248 -> 237;
            case 249 -> 178;
            case 250 -> 239;
            case 251 -> 235;
            case 252 -> 233;
            case 253 -> 97;
            case 254 -> 168;
            default -> 27;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1251;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 5228) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }

   private static final class Inner_b {
      double t;
      double R;
      double N;
      float n;
      float J;
      float E;
      float b;
      float q;
      float C;
      int W;
      boolean Z;
      int U;
      int M;
      float e;
      float D;
      private static final long a;

      private Inner_b(long var1) {
         this.U = (int)a;
      }

      static {
         long var0 = 111236523916387L;
         long var10002 = 6737986809432538211L ^ var0;
         byte var10001 = -1;
         a = var10002;
      }
   }

   private static final class Inner_q {
      double s;
      double I;
      double n;
      float P;
      float l;
      float t;
      int O;
   }

   private static final class Inner_x {
      private static final int v;
      private final long[] r;
      private final float[] k;
      private final float[] K;
      private final class_2339 u;
      private static final long[] a;
      private static final Integer[] b;

      private Inner_x(long var1) {
         this.r = new long[a(13568, 5708760371748834470L ^ var1)];
         this.k = new float[a(6902, 4940572113409319762L ^ var1)];
         this.K = new float[a(6902, 4940572113409319762L ^ var1)];
         this.u = new class_2339();
      }

      void clear() {
         Arrays.fill(this.r, Long.MIN_VALUE);
         Arrays.fill(this.K, 0.0F);
      }

      float height(class_638 var1, double var2, double var4, float var6) {
         int var7 = class_3532.method_15357(var2);
         int var8 = class_3532.method_15357(var4);
         long var9 = (long)var7 << 32 ^ (long)var8 & 4294967295L;
         int var11 = (var7 * 73428767 ^ var8 * 912931) & 8191;
         return this.r[var11] == var9 && var6 < this.K[var11] ? this.k[var11] : this.read(var1, var7, var8, var6);
      }

      float read(class_638 var1, int var2, int var3, float var4) {
         long var5 = (long)var2 << 32 ^ (long)var3 & 4294967295L;
         int var7 = (var2 * 73428767 ^ var3 * 912931) & 8191;
         this.u.method_10103(var2, class_3532.method_15357(dev.purxiy.features.weather.WeatherPipeline4.v), var3);
         float var8 = var1.method_22340(this.u) ? (float)var1.method_8624(class_2903.field_13197, var2, var3) : Float.NaN;
         this.r[var7] = var5;
         this.k[var7] = var8;
         this.K[var7] = var4 + 0.35F + (float)(var7 % 13) * 0.019F;
         return var8;
      }

      float exact(class_638 var1, double var2, float var4, double var5) {
         int var7 = class_3532.method_15357(var2);
         int var8 = class_3532.method_15357(var5);
         int var9 = class_3532.method_15375(var4) - 1;

         for (int var10 = 0; var10 < 3; var9--) {
            this.u.method_10103(var7, var9, var8);
            class_2680 var11 = var1.method_8320(this.u);
            class_3610 var12 = var11.method_26227();
            float var13 = var12.method_15769() ? Float.NEGATIVE_INFINITY : (float)var9 + var12.method_15763(var1, this.u);
            class_265 var14 = var11.method_26218(var1, this.u);
            if (!var14.method_1110()) {
               double var15 = var2 - (double)var7;
               double var17 = var5 - (double)var8;

               for (class_238 var20 : var14.method_1090()) {
                  if (var15 >= var20.field_1323 && var15 <= var20.field_1320 && var17 >= var20.field_1321 && var17 <= var20.field_1324) {
                     var13 = Math.max(var13, (float)((double)var9 + var20.field_1325));
                  }
               }
            }

            if (Float.isFinite(var13)) {
               return var13;
            }

            var10++;
         }

         return var4 - 1.0F;
      }

      static {
         long var0 = 12796881638230L;
         long[] var6 = new long[3];
         int var3 = 0;
         String var4 = "aþ\u0014M'\u0006Sþ\u0082s\u0090\u007f0.Ç\u001fà×\u0016\u0012Ø\u001a|\n";
         int var5 = "aþ\u0014M'\u0006Sþ\u0082s\u0090\u007f0.Ç\u001fà×\u0016\u0012Ø\u001a|\n".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
            long var10004 = (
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
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         b = new Integer[3];
         short var10000 = 3606;
         long var9 = var0 ^ 7951142792614307615L;
         v = 8192;
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 31326;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
