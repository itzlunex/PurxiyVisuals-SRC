package dev.purxiy.features.weather;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_12197;
import net.minecraft.class_12206;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class WeatherPipeline2 {
   private static final int z;
   private static final int P;
   private static final int B;
   private static final RenderPipeline V;
   private static final RenderPipeline s;
   private static final RenderPipeline A;
   private static final RenderPipeline k;
   private static final WeatherISO88591 S;
   private static final Matrix4f F;
   private static final Matrix4f i;
   private static float U;
   private static boolean L;
   @Nullable
   private static GpuBufferSlice C;
   @Nullable
   private static class_243 c;
   @Nullable
   private static class_638 j;
   private static long w;
   private static float l;
   private static float Q;
   private static float O;
   private static float d;
   private static float p;
   private static int q;
   private static final float[] Z;
   private static final float[] G;
   private static final float[] u;
   private static float D;
   private static float M;
   private static float K;
   private static float t;
   private static float T;
   @Nullable
   private static GpuBuffer H;
   @Nullable
   private static ByteBuffer E;
   @Nullable
   private static GpuTexture e;
   @Nullable
   private static GpuTextureView W;
   private static final GpuTexture[] m;
   private static final GpuTextureView[] f;
   private static int x;
   private static boolean r;
   @Nullable
   private static String N;
   private static boolean a;
   private static int Y;
   private static boolean g;
   @Nullable
   private static GpuQuery b;
   private static double o;
   private static int v;
   private static final String[] h;
   private static final String[] n;
   private static final long[] y;
   private static final Integer[] I;
   private static final long J;

   private WeatherPipeline2() {
   }

   public static void capture(Matrix4fc var0, Matrix4fc var1) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         F.set(var1).mul(var0);
         F.invert(i);
         U = var1.m11();
         L = dev.purxiy.core.iris.IrisCompat.inUse();
         c = null;
         WeatherModule var4 = dev.purxiy.features.weather.WeatherPipeline4.K;
         if (L && var4.enabled() && var4.N.enabled()) {
            MixinListener_Y1.wantHandMask();
         }
      }
   }

   public static void renderAfterLevel() {
      long var0 = 56386813849792L;
      long var2 = var0 ^ 113383397764001L;
      class_243 var4 = c;
      GpuBufferSlice var5 = C;
      c = null;
      if (var4 != null && var5 != null) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            x(class_310.method_1551().method_1522(), var2, var5, var4, MixinListener_Y1.handMask());
            return;
         }
      }
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      float var22 = 0.0F;
      float var23 = 0.0F;
      float var24 = 0.0F;
      long var3 = 97448874822290L;
      long var5 = var3 ^ 37544555357151L;
      long var7 = var3 ^ 126254601838615L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         class_310 var9 = class_310.method_1551();
         long var10 = System.nanoTime();
         float var12 = w != 0L && var10 - w <= 500000000L ? Math.min(0.1F, (float)(var10 - w) * 1.0E-9F) : 0.0F;
         w = var10;
         if (var9.method_1493()) {
            var12 = 0.0F;
         }

         if (var12 > 0.0F) {
            Q = var12;
         }

         class_638 var13 = var9.field_1687;
         if (j != var13) {
            S.clear();
            p = 0.0F;
            d = 0.0F;
            O = 0.0F;
            r = true;
            j = var13;
         }

         WeatherModule var14;
         boolean var15;
         float var16;
         float var17;
         label87: {
            l += var12;
            var14 = dev.purxiy.features.weather.WeatherPipeline4.K;
            var15 = var13 != null && var14.enabled() && var14.N.enabled();
            var16 = var14.Z.floatValue();
            var17 = Math.max(0.15F, var14.O.floatValue());
            if (var15) {
               if (var14.t.is("Rain")) {
                  var22 = 1.0F;
                  break label87;
               }
            }

            var22 = 0.0F;
         }

         label81: {
            O = x(O, var22, var12, var15 ? 0.45F * var17 : 1.6F);
            if (var15) {
               int var30 = -361884270 - -((char)-28466);
               int var34 = (int)var3;
               if (var14.t.is("Snow")) {
                  var23 = var16;
                  break label81;
               }
            }

            var23 = 0.0F;
         }

         float var31;
         label76: {
            if (var15) {
               int var35 = -361884270 - -((char)-19464);
               if (var14.t.is("Snow")) {
                  var31 = 0.15F * var17;
                  break label76;
               }
            }

            var31 = 1.8F;
         }

         label71: {
            d = x(d, var23, var12, var31);
            if (var15) {
               int var32 = -361884270 - -((char)-13930);
               int var36 = (int)var3;
               if (var14.t.is("Fire")) {
                  var24 = var16;
                  break label71;
               }
            }

            var24 = 0.0F;
         }

         p = x(p, var24, var12, var15 ? 0.6F * var17 : 3.0F);
         q = 0;
         if (var13 != null && !(O + d + p < 0.002F)) {
            class_4184 var18 = var9.field_1773.method_19418();
            class_243 var19 = var18.method_71156();
            S.scan(var13, class_3532.method_15357(var19.field_1352) >> 4, class_3532.method_15357(var19.field_1350) >> 4, var9.field_1690.method_38521(), var12);
            if (var18.method_19334() == class_5636.field_27888) {
               Z(var13, var5, var18);
               if (L) {
                  c = var19;
                  C = var2;
               } else {
                  int var33 = (int)var3;
                  class_9916 var20 = var0.method_61911("purxiy_weather_surfaces");
                  var1.field_53091 = var20.method_61933(var1.field_53091);
                  class_9925 var21 = var1.field_53091;
                  var20.method_61929(() -> {
                     long var5x = var7 ^ 138698721538532L;
                     x((class_276)var21.get(), var5x, var2, var19, null);
                  });
               }
            }
         } else {
            if (S.knownColumns() > 0) {
               S.clear();
            }
         }
      }
   }
   private static void Z(class_638 var0, long var1, class_4184 var3) {
      float[] var18 = null;
      float var19 = 0.0F;
      float var25 = 0.0F;
      float var21 = 0.0F;
      float var22 = 0.0F;
      float var26 = 0.0F;
      long var4 = var1 ^ 67138125995155L;
      float var7 = var3.method_55437();
      float var8 = dev.purxiy.features.weather.WeatherPipeline.storminess();
      byte var6 = 0;
      float var9 = Z[0] * 0.2126F + Z[1] * 0.7152F + Z[2] * 0.0722F;
      var var10000_cam = var3.method_75756();
      Object var10000 = null;
      if (var6 == 0) {
         class_12197 var10001 = class_12206.field_63742;
         if (var1 > 0L) {
            N((Integer)var10000_cam.method_75689(class_12206.field_63742, var7), var4, G);
            if (!var0.method_8597().comp_642()) {
               System.arraycopy(G, 0, Z, 0, 3);
               T = 0.0F;
               t = 0.0F;
               return;
            }

            var10000_cam = var3.method_75756();
            var10001 = class_12206.field_63746;
         }

         var10000 = var10000_cam.method_75689(var10001, var7);
      }

      N((Integer)var10000, var4, Z);
      float var10 = 0.3F * (Z[0] + Z[1] + Z[2]) / 3.0F + 0.04F;
      float var11 = 0.45F * (G[0] + G[1] + G[2]) / 3.0F + 0.04F;
      int var12 = 0;

      int var23;
      label92: {
         label91:
         while (true) {
            if (var12 < 3) {
               var18 = Z;
               var23 = var12;
               if (var1 <= 1L) {
                  break label92;
               }

               Z[var12] = class_3532.method_16439(var8, Z[var12], var10);
            } else if (var1 > 1L) {
               var18 = Z;
               break;
            }

            do {
               var18 = G;
               if (var6 != 0) {
                  break label91;
               }

               G[var12] = class_3532.method_16439(var8, G[var12], var11);
               var12++;
               if (var6 == 0) {
                  continue label91;
               }
            } while (var1 <= 1L);

            var18 = Z;
            break;
         }

         var23 = 0;
      }

      label74: {
         label97: {
            float var17 = var18[var23] * 0.2126F + Z[1] * 0.7152F + Z[2] * 0.0722F;
            var19 = var17;
            float var24 = var9;
            if (var1 > 1L) {
               var19 = Math.abs(var17 - var9);
               if (var6 != 0) {
                  break label74;
               }

               var25 = 0.3F * Math.max(var17, var9);
               if (var1 <= 0L) {
                  break label97;
               }

               var24 = var25 + 0.01F;
            }

            if (var19 > var24) {
               r = true;
            }

            var19 = (Float)var3.method_75756().method_75689(class_12206.field_64340, var7);
            var25 = (float) (Math.PI / 180.0);
         }

         var19 *= var25;
      }

      label63: {
         label99: {
            float var13 = var19;
            int var20 = var6;
            T = class_3532.method_15363((Float)var3.method_75756().method_75689(class_12206.field_64346, var7), 0.0F, 1.0F);
            float var14 = class_3532.method_15362((double)var13);
            float var15 = (1.0F - var8 * 0.9F) * (1.0F - var0.method_8430(var7) * 0.85F);
            D = -class_3532.method_15374((double)var13);
            M = var14;
            if (var1 >= 1L) {
               K = 0.0F;
               if (var6 != 0) {
                  break label63;
               }

               var21 = var14;
               if (var1 < 1L) {
                  break label99;
               }

               float var27;
               var20 = (var27 = var14 - -0.08F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
            }

            float var10002;
            label55: {
               if (var20 > 0) {
                  var22 = 1.0F;
                  var26 = var14;
                  var10002 = 0.35F;
                  if (var1 <= 0L) {
                     break label55;
                  }

                  float var16 = 1.0F - class_3532.method_15363(var14 / 0.35F, 0.0F, 1.0F);
                  t = class_3532.method_15363((var14 + 0.08F) / 0.2F, 0.0F, 1.0F) * var15;
                  u[0] = 1.0F;
                  u[1] = 0.94F - 0.22F * var16;
                  u[2] = 0.86F - 0.4F * var16;
                  if (var6 == 0) {
                     return;
                  }
               }

               D = -D;
               M = -M;
               var22 = 0.35F;
               var26 = (-var14 - 0.08F) / 0.2F;
               var10002 = 0.0F;
            }

            var21 = var22 * class_3532.method_15363(var26, var10002, 1.0F) * var15;
         }

         t = var21;
         u[0] = 0.72F;
         u[1] = 0.8F;
      }

      u[2] = 1.0F;
   }

   private static void x(class_276 var0, long var1, GpuBufferSlice var3, @Nullable class_243 var4, GpuTextureView var5) {
      long var8 = var1 ^ 123628126458208L;
      long var10 = var1 ^ 44883625703081L;
      long var10001 = var1 ^ 138914163310158L;
      int var12 = (int)((var1 ^ 138914163310158L) >>> 48);
      int var13 = (int)((var1 ^ 138914163310158L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var1 ^ 89279780238974L;
      boolean var17 = false;

      try {
         GpuTextureView var18 = var0.method_71639();
         GpuTextureView var19 = var0.method_71640();
         if (var18 == null || var19 == null) {
            return;
         }

         GpuDevice var20 = RenderSystem.getDevice();
         RenderPipeline var21 = var5 != null ? A : V;
         RenderPipeline var22 = var5 != null ? k : s;
         if (!var20.precompilePipeline(var21).isValid() || !var20.precompilePipeline(var22).isValid()) {
            N = a(1255650600 + (char)-23730, 1255650600 + 32665, (int)var1);
            return;
         }

         int var23 = var18.getWidth(0);
         int var24 = var18.getHeight(0);
         z(var20, var15, var23, var24, var18.texture().getFormat());
         CommandEncoder var25 = var20.createCommandEncoder();
         S.upload(var20, var25);
         GpuTextureView var26 = S.view();
         if (true) {
            if (var26 == null) {
               return;
            }

            var25.copyTextureToTexture(var18.texture(), e, 0, 0, 0, 0, 0, var23, var24);
            var25.writeToBuffer(H.slice(), r(var23, var24, (short)var12, var13, var4, (short)var14));
         }

         class_12137 var27 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var28 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         Object var29 = null;

         try {
            label204: {
               RenderPass var30 = var25.createRenderPass(() -> {
                  int var10000x = 38272440 + (char)-20190;
                  int var10001x = -38272440 + -((char)-3394);
                  int var10002x = (int)var10;
                  return "Purxiy weather sky";
               }, f[x ^ 1], OptionalInt.empty());

               try {
                  var30.setPipeline(var22);
                  int var60 = 1255650600 + (char)-23743;
                  int var74 = -1255650600 + -((char)-21157);
                  var30.setUniform("WeatherSurface", H);
                  if (true) {
                     int var47 = 1255650600 + (char)-23735;
                     var60 = 1255650600 + (char)-26048;
                     var74 = (int)var1;
                     var30.bindTexture("SceneSampler", W, var28);
                     int var48 = 1255650600 + (char)-23734;
                     var60 = 1255650600 + 30300;
                     var74 = (int)var1;
                     var30.bindTexture("DepthSampler", var19, var27);
                     int var49 = 1255650600 + (char)-23721;
                     var60 = 1255650600 + (char)-29770;
                     var74 = (int)var1;
                     var30.bindTexture("PreviousSampler", f[x], var27);
                     if (var5 != null) {
                        int var50 = 1255650600 + (char)-23751;
                        var60 = 1255650600 + (char)-15512;
                        var74 = (int)var1;
                        var30.bindTexture("HandMaskSampler", var5, var27);
                     }

                     var30.draw(0, 3);
                     int var51 = 1255650600 + (char)-16000;
                     var60 = (int)var1;
                     dev.purxiy.features.weather.WeatherPipeline4.metric("drawn");
                  }
               } catch (Throwable var43) {
                  if (var30 != null) {
                     try {
                        var30.close();
                     } catch (Throwable var41) {
                        var43.addSuppressed(var41);
                     }
                  }

                  throw var43;
               }

               if (var30 != null) {
                  var30.close();
               }

               x ^= 1;
               r = false;
               if (true) {
                  var30 = var25.createRenderPass(() -> {
                     int var10000x = 542629800 - 22181;
                     int var10001x = -542629800 - -12909;
                     int var10002x = (int)var8;
                     return "Purxiy weather surfaces";
                  }, var18, OptionalInt.empty());

                  try {
                     var30.setPipeline(var21);
                     int var52 = 1255650600 + (char)-23732;
                     int var66 = 1255650600 + (char)-20758;
                     int var79 = (int)var1;
                     var30.setUniform("Fog", var3);
                     int var53 = 1255650600 + (char)-23741;
                     var66 = 1255650600 + 31867;
                     var79 = (int)var1;
                     var30.setUniform("WeatherSurface", H);
                     int var54 = 1255650600 + (char)-23722;
                     var66 = 1255650600 + 24467;
                     var79 = (int)var1;
                     var30.bindTexture("SceneSampler", W, var28);
                     int var55 = 1255650600 + (char)-23777;
                     var66 = -1255650600 + -((char)-24185);
                     var79 = (int)var1;
                     var30.bindTexture("DepthSampler", var19, var27);
                     int var56 = 1255650600 + (char)-23742;
                     var66 = -1255650600 + -((char)-28869);
                     var79 = (int)var1;
                     var30.bindTexture("RainSampler", var26, var27);
                     int var57 = 1255650600 + (char)-23740;
                     var66 = -1255650600 + -((char)-21266);
                     var79 = (int)var1;
                     var30.bindTexture(
                        "SkySampler",
                        f[x],
                        RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false)
                     );
                     if (var5 != null) {
                        int var58 = 1255650600 + (char)-23731;
                        var66 = -1255650600 + -22836;
                        var79 = (int)var1;
                        var30.bindTexture("HandMaskSampler", var5, var27);
                     }

                     var30.draw(0, 3);
                     int var59 = 1255650600 + (char)-23750;
                     var66 = -1255650600 + -((char)-28024);
                     var79 = (int)var1;
                     dev.purxiy.features.weather.WeatherPipeline4.metric("drawn");
                     if (false) {
                        break label204;
                     }
                  } catch (Throwable var42) {
                     if (var30 != null) {
                        try {
                           var30.close();
                        } catch (Throwable var40) {
                           var42.addSuppressed(var40);
                        }
                     }

                     throw var42;
                  }
               }

               if (var30 != null) {
                  var30.close();
               }
            }
         } finally {
            if (var29 != null) {
               var25.timerQueryEnd((GpuQuery)var29);
               b = (GpuQuery)var29;
            }
         }

         q = Math.max(1, S.knownColumns());
      } catch (Exception var45) {
         if (!var45.toString().equals(N)) {
            int var46 = 1255650600 + (char)-23723;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Weather surface rendering failed", var45);
         }

         N = var45.toString();
      }
   }

   private static ByteBuffer r(int var0, int var1, short var2, int var3, class_243 var4, short var5) {
      WeatherModule var9 = dev.purxiy.features.weather.WeatherPipeline4.K;
      int var10 = class_3532.method_15357(var4.field_1352);
      int var11 = class_3532.method_15357(var4.field_1351);
      int var12 = class_3532.method_15357(var4.field_1350);
      boolean var8 = false;
      float var13 = Q;
      Std140Builder var10000 = Std140Builder.intoBuffer(E.clear())
         .putMat4f(i)
         .putMat4f(F)
         .putVec4((float)var0, (float)var1, 2.0F / (U * (float)var1), l % 3600.0F);
      float var10001 = (float)(var4.field_1352 - (double)var10);
      if (!var8) {
         var10000 = var10000.putVec4(var10001, (float)(var4.field_1351 - (double)var11), (float)(var4.field_1350 - (double)var12), (float)var4.field_1351)
            .putIVec4(var10, var11, var12, 0)
            .putVec4(O, d, p, var9.Z.floatValue());
         var10001 = var9.H.enabled() ? 1.0F : 0.0F;
      }

      float var10002 = dev.purxiy.features.weather.WeatherPipeline4.flash();
      if (var2 >= 0) {
         float var10003 = var9.B.floatValue();
         if (var8) {
            return var10000.putVec4(var10001, var10002, var10003, 0.0F).get();
         }

         var10000 = var10000.putVec4(var10001, var10002, var10003, var9.O.floatValue())
            .putVec4(D, M, K, t)
            .putVec4(u[0], u[1], u[2], T)
            .putVec4(Z[0], Z[1], Z[2], 0.05F)
            .putVec4(G[0], G[1], G[2], class_310.method_1551().field_1773.method_32796());
         var10001 = 1.0F - (float)Math.exp((double)(-var13 * 6.0F));
         var10002 = 1.0F - (float)Math.exp((double)(-var13) * 0.8);
      }

      return var10000.putVec4(var10001, var10002, r ? 1.0F : 0.0F, 0.0F).get();
   }
   private static void z(GpuDevice var0, long var1, int var3, int var4, TextureFormat var5) {
      long var6 = var1 ^ 92014215818887L;
      long var8 = var1 ^ 9997388207822L;
      long var10001 = var1 ^ 103242608262084L;
      int var10 = (int)((var1 ^ 103242608262084L) >>> 32);
      int var11 = (int)((var1 ^ 103242608262084L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var1 ^ 4813245194798L;
      boolean var15 = false;
      if (H == null) {
         Supplier var19 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3x = (long)var10 << 32 | (long)var11 << 48 >>> 32 | (long)var12 << 48 >>> 48;
            return a(1370730060 + 10121, 1370730060 - 8378, (int)var3x);
         });
         short var10002 = 14317;
         long var10003 = 4719472991941359129L ^ var1;
         H = var0.createBuffer(var19, 136, J);
         short var10000 = 30700;
         var10001 = 2406098402196076054L ^ var1;
         E = MemoryUtil.memAlloc(288);
      }

      GpuTexture var17 = m[0];
      boolean var21 = false;
      if (var1 >= 1L) {
         if (true) {
            if (var17 == null) {
               int var16 = 0;

               label81:
               while (true) {
                  if (var16 < 2) {
                     GpuTexture[] var18 = m;
                     Supplier var23 = () -> {
                        int var10000x = -376695180 + -23929;
                        int var10001x = 376695180 + 32209;
                        int var10002x = (int)var8;
                        return "Purxiy weather sky dome";
                     };
                     short var10004 = 10895;
                     long var10005 = 3366742815108819830L ^ var1;
                     short var10006 = 2157;
                     long var10007 = 7743546508008835472L ^ var1;
                     short var24 = 15753;
                     long var10008 = 5753825867199642737L ^ var1;
                     var18[var16] = var0.createTexture(var23, 12, TextureFormat.RGBA8, 32, 8, 1, 1);
                  } else if (var1 > 1L) {
                     break;
                  }

                  while (true) {
                     if (var1 >= 1L) {
                        f[var16] = var0.createTextureView(m[var16]);
                     }

                     var16++;
                     if (true) {
                        break;
                     }

                     if (var1 > 1L) {
                        break label81;
                     }
                  }
               }

               r = true;
            }

            var17 = e;
         }

         var21 = false;
      }

      label65:
      if (!var21) {
         label63:
         if (var17 != null) {
            var17 = e;
            byte var22 = 0;
            if (var1 > 1L) {
               if (false) {
                  break label65;
               }

               var22 = 0;
            }

            if (var1 >= 1L) {
               if (e.getWidth(var22) != var3) {
                  break label63;
               }

               var17 = e;
               var22 = 0;
            }

            if (var1 >= 0L) {
               if (var22 != 0) {
                  break label65;
               }

               var22 = 0;
            }

            if (var1 >= 1L) {
               if (var17.getHeight(var22) != var4) {
                  break label63;
               }

               var17 = e;
               var22 = 0;
            }

            if (var22 != 0) {
               break label65;
            }

            if (var17.getFormat() == var5) {
               return;
            }
         }

         s(var6);
         var17 = var0.createTexture(() -> {
            int var10000x = -259256460 + -((char)-15540);
            int var10001x = 259256460 + (char)-22376;
            int var10002x = (int)var13;
            return "Purxiy weather ground scene";
         }, 5, var5, var3, var4, 1, 1);
      }

      e = var17;
      W = var0.createTextureView(e);
   }

   private static float x(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp((double)(-var2 * var3)));
   }

   private static void N(int var0, long var1, float[] var3) {
      short var10003 = 6304;
      long var10004 = 8420230303684411792L ^ var1;
      int var10002 = var0 >> 16;
      var10003 = 27405;
      var10004 = 333302535284077113L ^ var1;
      var3[0] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 11543;
      var10004 = 6475306323339015201L ^ var1;
      var10002 = var0 >> 8;
      var10003 = 22502;
      var10004 = 7254513950497443548L ^ var1;
      var3[1] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 22502;
      var10004 = 7254513950497443548L ^ var1;
      var3[2] = (float)(var0 & 0xFF) / 255.0F;
   }

   public static int surfaceCount() {
      return q;
   }

   public static float wetness() {
      return O;
   }

   public static float snowCover() {
      return d;
   }

   public static String lastError() {
      return N;
   }

   @Nullable
   private static GpuQuery w(long var0, CommandEncoder var2) {
      boolean var3 = false;
      if (b != null) {
         OptionalLong var4 = b.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         b.close();
         b = null;
         o = o + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++v;
         long var10002 = 8017789734445305533L ^ var0;
         if (var10000 == 240) {
            int var6 = -1250669940 + -1930;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info("Purxiy weather ground: {} ms GPU per frame ({} columns)", String.format(Locale.ROOT, "%.3f", o / (double)v), S.knownColumns());
            o = 0.0;
            v = 0;
         }
      }

      return var2.timerQueryBegin();
   }

   private static void s(long var0) {
      label17: {
         boolean var2 = false;
         if (var0 > 0L) {
            if (W == null) {
               break label17;
            }

            W.close();
         }

         W = null;
      }

      if (e != null) {
         e.close();
         e = null;
      }
   }

   public static void close() {
      long var0 = 43076735528686L;
      long var2 = var0 ^ 125234997947766L;
      s(var2);

      for (int var4 = 0; var4 < 2; var4++) {
         if (f[var4] != null) {
            f[var4].close();
            f[var4] = null;
         }

         if (m[var4] != null) {
            m[var4].close();
            m[var4] = null;
         }
      }

      if (H != null) {
         H.close();
         H = null;
      }

      if (E != null) {
         MemoryUtil.memFree(E);
         E = null;
      }

      if (b != null) {
         b.close();
         b = null;
      }

      S.close();
      j = null;
      q = 0;
      p = 0.0F;
      d = 0.0F;
      O = 0.0F;
      w = 0L;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (V != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(V);
         }
      } catch (Exception var277) {
         var2++;
      } finally {
         ;
      }

      try {
         if (s != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(s);
         }
      } catch (Exception var275) {
         var2++;
      } finally {
         ;
      }

      try {
         if (A != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(A);
         }
      } catch (Exception var273) {
         var2++;
      } finally {
         ;
      }

      try {
         if (k != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(k);
         }
      } catch (Exception var271) {
         var2++;
      } finally {
         ;
      }

      try {
         if (W != null) {
            W.close();
         }
      } catch (Exception var269) {
         var2++;
      } finally {
         W = null;
      }

      for (int var3 = 0; var3 < f.length; var3++) {
         try {
            if (f[var3] != null) {
               f[var3].close();
            }
         } catch (Exception var267) {
            var2++;
         } finally {
            f[var3] = null;
         }
      }

      try {
         if (b != null) {
            b.close();
         }
      } catch (Exception var265) {
         var2++;
      } finally {
         b = null;
      }

      try {
         if (H != null) {
            H.close();
         }
      } catch (Exception var263) {
         var2++;
      } finally {
         H = null;
      }

      try {
         if (e != null) {
            e.close();
         }
      } catch (Exception var261) {
         var2++;
      } finally {
         e = null;
      }

      for (int var279 = 0; var279 < m.length; var279++) {
         try {
            if (m[var279] != null) {
               m[var279].close();
            }
         } catch (Exception var259) {
            var2++;
         } finally {
            m[var279] = null;
         }
      }

      try {
         if (E != null) {
            MemoryUtil.memFree(E);
         }
      } catch (Exception var257) {
         var2++;
      } finally {
         E = null;
      }

      close();
      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 89648098946189L;
      String[] var11 = new String[45];
      int var9 = 0;
      String var8 = "\u008d;\u0083)ì4t\u0011¼H¡\u0091\r;\u0011\u008c\u000f»¥\u00174\u0083 ¡]õ\u0083CÂk\u0005\u0091\u0005\u0001¼æup\u0017\u001cÀä\u0012Fãê2\u0093ñf\u0094üÃ\u0019¸=Ñ\u0095È=^T\u0014£-FëTlc\u001a^)ý½\u0086¾~7=\u0012áÅ\u0004g9õZ\u0006ã\u0097\u0084ycæ\u000eWÚ\u0017Ä>y.\u001f£Óäþ»'7+3\u0002l\u009a,qËàÎ\bs1? 3\r+g&\u00152å\u000fLZ\u0099Z¼\u009e¬\u0080`0\u000be\u0007¹\u001fs\u001d\u0000,n\u00954\t\u0098,\u001fý £8Q\u000e£\"çPV:\u009b²µR¢\u00982}\u000b\u009b)M¯1\u00984A¥|\u008e\u000e\u008có\u0002jê}\fZGOü;ù\t\n×Oõ\u0015\u0006Y»èãÁ\u0004\u0080Øí?\u001b\r\u0093\u0014¡\u0080Ú\u0019\u0092Äí\u0089kâÂJ\u009a\u008a\u009eX7\u009a+EbaQd\u0015êX:\u0001\u009d\u0081\u0091~üx\u008b¥Aå®hÌ@_K\u0012\u000fÜ\u000bë\u0082R(=\u009b @éº>\n;\fÍ-ªmvò e¶Odõ\fT-y±¶0\u0094= D¶\u0094\u00129Y@!Ò\u0085xþÁh,§µ¥0t\u0006C\u0003ïï[\u000fM|É\u000fXÇÚ±\u009a\u001e®qÖs&!?\u00adã¡®R»\nBB\u009dÆ4\u0004\u0000P\u0004Áý>ë\u008dgÚÐþ\u0017\\ÈÇwpä\u0014\u0001Ô\u0012ÔÞ\u008b2æt¶¸N.Àkø\u009fëµú\u001bd\u009bëy§\u008eÖ\u009f\u0014D\u0096\"â\u0015ÚvB\u0083\u008e3(\u008a\u0011YóÅ}\u0004\u007f\\öö\u0017½¡ô>DfÕ\u0082äç\u0088V!\u009bÝ³5°\u0094ä\u001dÛP\ns8aû\u0094\u0084éS©¶\u0003'³B ¯pf\u001afs\u009dès\u0003¨RçÅ»\u0018\u0083ë\u00ad\u007f5\u001a\u0089^»Ç5û\nÑ/\u0016\f÷©íý\u009eà='\u0015\u0007\u0010ü\u000f\u001e=³DYð\\\u0080\u008c#lÖ\u008e\u0087-\u0010_ÍÙ÷§ï\u001dj\u0091'\u0004|¹\u0086\u0087;\u000e\u0096À/\u00879\u0011Î\u0012¿rgÊË¡\u00148)F\u00adUºc\u0019oÒë-oÆ\u001d@zî\u001f\u0016\u000brþpU\u0096ÇÀª;\u0001]\u0004}\f\u001c\t\u0005Þ\u0089\u001dÓ\u000f\u0004hñ3´\fnh>\u0019^%\u0089\u009f\u0083\u0010Â\u001e\u001f´W×bgC%&§5òÑLYy³ö\u0090\u0090Òéh{j\u0096f¨9\\Ð¦\u0018\u008c\u0085Ð8\u0087\b9O$\u0018\u0082tBí¸%ÎB\u0097\u0088\t#g\u0003\u0006È5á-Ïl";
      int var10 = "\u008d;\u0083)ì4t\u0011¼H¡\u0091\r;\u0011\u008c\u000f»¥\u00174\u0083 ¡]õ\u0083CÂk\u0005\u0091\u0005\u0001¼æup\u0017\u001cÀä\u0012Fãê2\u0093ñf\u0094üÃ\u0019¸=Ñ\u0095È=^T\u0014£-FëTlc\u001a^)ý½\u0086¾~7=\u0012áÅ\u0004g9õZ\u0006ã\u0097\u0084ycæ\u000eWÚ\u0017Ä>y.\u001f£Óäþ»'7+3\u0002l\u009a,qËàÎ\bs1? 3\r+g&\u00152å\u000fLZ\u0099Z¼\u009e¬\u0080`0\u000be\u0007¹\u001fs\u001d\u0000,n\u00954\t\u0098,\u001fý £8Q\u000e£\"çPV:\u009b²µR¢\u00982}\u000b\u009b)M¯1\u00984A¥|\u008e\u000e\u008có\u0002jê}\fZGOü;ù\t\n×Oõ\u0015\u0006Y»èãÁ\u0004\u0080Øí?\u001b\r\u0093\u0014¡\u0080Ú\u0019\u0092Äí\u0089kâÂJ\u009a\u008a\u009eX7\u009a+EbaQd\u0015êX:\u0001\u009d\u0081\u0091~üx\u008b¥Aå®hÌ@_K\u0012\u000fÜ\u000bë\u0082R(=\u009b @éº>\n;\fÍ-ªmvò e¶Odõ\fT-y±¶0\u0094= D¶\u0094\u00129Y@!Ò\u0085xþÁh,§µ¥0t\u0006C\u0003ïï[\u000fM|É\u000fXÇÚ±\u009a\u001e®qÖs&!?\u00adã¡®R»\nBB\u009dÆ4\u0004\u0000P\u0004Áý>ë\u008dgÚÐþ\u0017\\ÈÇwpä\u0014\u0001Ô\u0012ÔÞ\u008b2æt¶¸N.Àkø\u009fëµú\u001bd\u009bëy§\u008eÖ\u009f\u0014D\u0096\"â\u0015ÚvB\u0083\u008e3(\u008a\u0011YóÅ}\u0004\u007f\\öö\u0017½¡ô>DfÕ\u0082äç\u0088V!\u009bÝ³5°\u0094ä\u001dÛP\ns8aû\u0094\u0084éS©¶\u0003'³B ¯pf\u001afs\u009dès\u0003¨RçÅ»\u0018\u0083ë\u00ad\u007f5\u001a\u0089^»Ç5û\nÑ/\u0016\f÷©íý\u009eà='\u0015\u0007\u0010ü\u000f\u001e=³DYð\\\u0080\u008c#lÖ\u008e\u0087-\u0010_ÍÙ÷§ï\u001dj\u0091'\u0004|¹\u0086\u0087;\u000e\u0096À/\u00879\u0011Î\u0012¿rgÊË¡\u00148)F\u00adUºc\u0019oÒë-oÆ\u001d@zî\u001f\u0016\u000brþpU\u0096ÇÀª;\u0001]\u0004}\f\u001c\t\u0005Þ\u0089\u001dÓ\u000f\u0004hñ3´\fnh>\u0019^%\u0089\u009f\u0083\u0010Â\u001e\u001f´W×bgC%&§5òÑLYy³ö\u0090\u0090Òéh{j\u0096f¨9\\Ð¦\u0018\u008c\u0085Ð8\u0087\b9O$\u0018\u0082tBí¸%ÎB\u0097\u0088\t#g\u0003\u0006È5á-Ïl"
         .length();
      char var7 = 16;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var112;
            label65: {
               char[] var60 = var10000.toCharArray();
               int var10003 = var60.length;
               int var12 = 0;
               var112 = var60;
               int _vf_len_1 = var10003;
               char[] var159;
               int var10004;
               if (var10003 <= 1) {
                  var159 = var60;
                  var10004 = var12;
               } else {
                  var112 = var60;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var159 = var60;
                  var10004 = var12;
               }

               while (true) {
                  var159[var10004] = (char)(var159[var10004] ^ switch (var12 % 7) {
                     case 0 -> 11;
                     case 1 -> 110;
                     case 2 -> 46;
                     case 3 -> 100;
                     case 4 -> 74;
                     case 5 -> 35;
                     default -> 15;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var159 = var112;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var159 = var112;
                     var10004 = var12;
                  }
               }
            }

            String var166 = new String(var112).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var166;
                  if ((var17 += var7) >= var10) {
                     h = var11;
                     n = new String[45];
                     long[] var4 = new long[13];
                     int var1 = 0;
                     String var2 = " \u008b\u0006ûÁT\u0018ÓÅ\u0084Ì\u009cë\u0001Ajtt²n(\u0086å\u009c\u00168ã¥\u0018í\u001b\\N^(GA\u001aë\u0095\u0087·\u0090Ç\u001c\u0010·\u0003òz}ñ\u008d4\u00adz®¢îë\u0016µzQ/0\u0095Äß\u000eªè4\u0092q\u001fVE=ë¯\u0007aeîÆ×p";
                     int var3 = " \u008b\u0006ûÁT\u0018ÓÅ\u0084Ì\u009cë\u0001Ajtt²n(\u0086å\u009c\u00168ã¥\u0018í\u001b\\N^(GA\u001aë\u0095\u0087·\u0090Ç\u001c\u0010·\u0003òz}ñ\u008d4\u00adz®¢îë\u0016µzQ/0\u0095Äß\u000eªè4\u0092q\u001fVE=ë¯\u0007aeîÆ×p"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var67 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var67, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var67 = var1++;
                        long var118 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var167 = -1;

                        while (true) {
                           long var206 = var118 ^ var13;
                           switch (var167) {
                              case 0:
                                 var19[var67] = var206;
                                 if (var0 >= var3) {
                                    y = var4;
                                    I = new Integer[13];
                                    short var20 = 25821;
                                    z = 288;
                                    short var21 = 6940;
                                    P = 32;
                                    short var22 = 31293;
                                    B = 8;
                                    long var120 = 89648098946477L ^ var13;
                                    int var73 = -1;
                                    J = var120;
                                    Builder var23 = RenderPipeline.builder(new Snippet[0]);
                                    var73 = 753390360 + 23693;
                                    int var121 = -753390360 + -21636;
                                    int var169 = (int)var13;
                                    Builder var24 = var23.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/weather_surface"));
                                    var73 = 753390360 + 23664;
                                    int var122 = -753390360 + -18307;
                                    int var170 = (int)var13;
                                    Builder var25 = var24.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23683;
                                    int var123 = 753390360 + 24969;
                                    int var171 = (int)var13;
                                    Builder var26 = var25.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23672;
                                    int var124 = 753390360 + 25029;
                                    int var172 = (int)var13;
                                    Builder var27 = var26.withUniform("Fog", class_10789.field_60031);
                                    var73 = 753390360 + 23663;
                                    int var125 = 753390360 + 29495;
                                    int var173 = (int)var13;
                                    Builder var28 = var27.withUniform("WeatherSurface", class_10789.field_60031);
                                    var73 = 753390360 + 23674;
                                    int var126 = 753390360 + (char)-28609;
                                    int var174 = (int)var13;
                                    Builder var29 = var28.withSampler("SceneSampler");
                                    var73 = 753390360 + 23699;
                                    int var127 = -753390360 + -20011;
                                    int var175 = (int)var13;
                                    Builder var30 = var29.withSampler("DepthSampler");
                                    var73 = 753390360 + 23703;
                                    int var128 = -753390360 + -22697;
                                    int var176 = (int)var13;
                                    Builder var31 = var30.withSampler("RainSampler");
                                    var73 = 753390360 + 23679;
                                    int var129 = 753390360 + 29756;
                                    int var177 = (int)var13;
                                    V = var31.withSampler("SkySampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    Builder var32 = RenderPipeline.builder(new Snippet[0]);
                                    var73 = 753390360 + 23702;
                                    int var130 = -753390360 + -12551;
                                    int var178 = (int)var13;
                                    Builder var33 = var32.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/weather_sky"));
                                    var73 = 753390360 + 23683;
                                    int var131 = 753390360 + 24969;
                                    int var179 = (int)var13;
                                    Builder var34 = var33.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23700;
                                    int var132 = -753390360 + -13725;
                                    int var180 = (int)var13;
                                    Builder var35 = var34.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_sky"));
                                    var73 = 753390360 + 23663;
                                    int var133 = 753390360 + 29495;
                                    int var181 = (int)var13;
                                    Builder var36 = var35.withUniform("WeatherSurface", class_10789.field_60031);
                                    var73 = 753390360 + 23674;
                                    int var134 = 753390360 + (char)-28609;
                                    int var182 = (int)var13;
                                    Builder var37 = var36.withSampler("SceneSampler");
                                    var73 = 753390360 + 23699;
                                    int var135 = -753390360 + -20011;
                                    int var183 = (int)var13;
                                    Builder var38 = var37.withSampler("DepthSampler");
                                    var73 = 753390360 + 23684;
                                    int var136 = 753390360 + (char)-23892;
                                    int var184 = (int)var13;
                                    s = var38.withSampler("PreviousSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    Builder var39 = RenderPipeline.builder(new Snippet[0]);
                                    var73 = 753390360 + 23692;
                                    int var137 = -753390360 + -((char)-21561);
                                    int var185 = (int)var13;
                                    Builder var40 = var39.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/weather_surface_masked"));
                                    var73 = 753390360 + 23683;
                                    int var138 = 753390360 + 24969;
                                    int var186 = (int)var13;
                                    Builder var41 = var40.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23683;
                                    int var139 = 753390360 + 24969;
                                    int var187 = (int)var13;
                                    Builder var42 = var41.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23666;
                                    int var140 = 753390360 + (char)-25846;
                                    int var188 = (int)var13;
                                    Builder var43 = var42.withShaderDefine("MASKED");
                                    var73 = 753390360 + 23672;
                                    int var141 = 753390360 + 25029;
                                    int var189 = (int)var13;
                                    Builder var44 = var43.withUniform("Fog", class_10789.field_60031);
                                    var73 = 753390360 + 23663;
                                    int var142 = 753390360 + 29495;
                                    int var190 = (int)var13;
                                    Builder var45 = var44.withUniform("WeatherSurface", class_10789.field_60031);
                                    var73 = 753390360 + 23674;
                                    int var143 = 753390360 + (char)-28609;
                                    int var191 = (int)var13;
                                    Builder var46 = var45.withSampler("SceneSampler");
                                    var73 = 753390360 + 23699;
                                    int var144 = -753390360 + -20011;
                                    int var192 = (int)var13;
                                    Builder var47 = var46.withSampler("DepthSampler");
                                    var73 = 753390360 + 23703;
                                    int var145 = -753390360 + -22697;
                                    int var193 = (int)var13;
                                    Builder var48 = var47.withSampler("RainSampler");
                                    var73 = 753390360 + 23679;
                                    int var146 = 753390360 + 29756;
                                    int var194 = (int)var13;
                                    Builder var49 = var48.withSampler("SkySampler");
                                    var73 = 753390360 + 23681;
                                    int var147 = -753390360 + -((char)-22880);
                                    int var195 = (int)var13;
                                    A = var49.withSampler("HandMaskSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    Builder var50 = RenderPipeline.builder(new Snippet[0]);
                                    var73 = 753390360 + 23688;
                                    int var148 = -753390360 + -14803;
                                    int var196 = (int)var13;
                                    Builder var51 = var50.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/weather_sky_masked"));
                                    var73 = 753390360 + 23683;
                                    int var149 = 753390360 + 24969;
                                    int var197 = (int)var13;
                                    Builder var52 = var51.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_surface"));
                                    var73 = 753390360 + 23668;
                                    int var150 = 753390360 + 30213;
                                    int var198 = (int)var13;
                                    Builder var53 = var52.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_sky"));
                                    var73 = 753390360 + 23694;
                                    int var151 = -753390360 + -24978;
                                    int var199 = (int)var13;
                                    Builder var54 = var53.withShaderDefine("MASKED");
                                    var73 = 753390360 + 23663;
                                    int var152 = 753390360 + 29495;
                                    int var200 = (int)var13;
                                    Builder var55 = var54.withUniform("WeatherSurface", class_10789.field_60031);
                                    var73 = 753390360 + 23674;
                                    int var153 = 753390360 + (char)-28609;
                                    int var201 = (int)var13;
                                    Builder var56 = var55.withSampler("SceneSampler");
                                    var73 = 753390360 + 23699;
                                    int var154 = -753390360 + -20011;
                                    int var202 = (int)var13;
                                    Builder var57 = var56.withSampler("DepthSampler");
                                    var73 = 753390360 + 23684;
                                    int var155 = 753390360 + (char)-23892;
                                    int var203 = (int)var13;
                                    Builder var58 = var57.withSampler("PreviousSampler");
                                    var73 = 753390360 + 23681;
                                    int var156 = -753390360 + -((char)-22880);
                                    int var204 = (int)var13;
                                    k = var58.withSampler("HandMaskSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    S = new WeatherISO88591();
                                    F = new Matrix4f();
                                    i = new Matrix4f();
                                    U = 1.0F;
                                    Q = 0.016666668F;
                                    Z = new float[3];
                                    G = new float[3];
                                    u = new float[3];
                                    M = 1.0F;
                                    m = new GpuTexture[2];
                                    f = new GpuTextureView[2];
                                    r = true;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var67] = var206;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "µÛ³\u008dÚ.v¤m9âÆè3\b\"";
                                 var3 = "µÛ³\u008dÚ.v¤m9âÆè3\b\"".length();
                                 var0 = 0;
                           }

                           int var69 = var0;
                           var0 += 8;
                           var5 = var2.substring(var69, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var67 = var1++;
                           var118 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var167 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var166;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "8(`\u000fÖ@øFÑ\u007f.Eõù8ÿ\u00072IÛ$\u0091ì\u001búO\u001ea^#\u0002*C´náß_\u000bs¸\u0088GÚ÷\u000f¤\u001d\u001bT®";
                  var10 = "8(`\u000fÖ@øFÑ\u007f.Eõù8ÿ\u00072IÛ$\u0091ì\u001búO\u001ea^#\u0002*C´náß_\u000bs¸\u0088GÚ÷\u000f¤\u001d\u001bT®".length();
                  var7 = 23;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31999) & 65535;
      if (var3 < 0 || var3 >= n.length) {
         return "";
      }
      if (n[var3] == null) {
         char[] var4 = h[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 115;
            case 1 -> 166;
            case 2 -> 28;
            case 3 -> 25;
            case 4 -> 117;
            case 5 -> 170;
            case 6 -> 144;
            case 7 -> 237;
            case 8 -> 247;
            case 9 -> 83;
            case 10 -> 195;
            case 11 -> 158;
            case 12 -> 53;
            case 13 -> 255;
            case 14 -> 175;
            case 15 -> 219;
            case 16 -> 97;
            case 17 -> 111;
            case 18 -> 181;
            case 19 -> 13;
            case 20 -> 147;
            case 21 -> 122;
            case 22 -> 45;
            case 23 -> 125;
            case 24 -> 150;
            case 25 -> 197;
            case 26 -> 123;
            case 27 -> 119;
            case 28 -> 139;
            case 29 -> 169;
            case 30 -> 240;
            case 31 -> 74;
            case 32 -> 56;
            case 33 -> 92;
            case 34 -> 46;
            case 35 -> 85;
            case 36 -> 61;
            case 37 -> 84;
            case 38 -> 72;
            case 39 -> 33;
            case 40 -> 241;
            case 41 -> 184;
            case 42 -> 132;
            case 43 -> 9;
            case 44 -> 230;
            case 45 -> 35;
            case 46 -> 124;
            case 47 -> 107;
            case 48 -> 120;
            case 49 -> 73;
            case 50 -> 224;
            case 51 -> 41;
            case 52 -> 57;
            case 53 -> 86;
            case 54 -> 141;
            case 55 -> 231;
            case 56 -> 16;
            case 57 -> 63;
            case 58 -> 95;
            case 59 -> 225;
            case 60 -> 145;
            case 61 -> 12;
            case 62 -> 30;
            case 63 -> 232;
            case 64 -> 80;
            case 65 -> 81;
            case 66 -> 211;
            case 67 -> 239;
            case 68 -> 187;
            case 69 -> 159;
            case 70 -> 183;
            case 71 -> 90;
            case 72 -> 69;
            case 73 -> 254;
            case 74 -> 189;
            case 75 -> 19;
            case 76 -> 47;
            case 77 -> 98;
            case 78 -> 8;
            case 79 -> 198;
            case 80 -> 213;
            case 81 -> 27;
            case 82 -> 193;
            case 83 -> 220;
            case 84 -> 143;
            case 85 -> 36;
            case 86 -> 246;
            case 87 -> 21;
            case 88 -> 126;
            case 89 -> 32;
            case 90 -> 172;
            case 91 -> 60;
            case 92 -> 245;
            case 93 -> 3;
            case 94 -> 54;
            case 95 -> 202;
            case 96 -> 226;
            case 97 -> 134;
            case 98 -> 165;
            case 99 -> 87;
            case 100 -> 218;
            case 101 -> 15;
            case 102 -> 96;
            case 103 -> 101;
            case 104 -> 110;
            case 105 -> 244;
            case 106 -> 48;
            case 107 -> 177;
            case 108 -> 179;
            case 109 -> 31;
            case 110 -> 7;
            case 111 -> 214;
            case 112 -> 208;
            case 113 -> 104;
            case 114 -> 78;
            case 115 -> 6;
            case 116 -> 215;
            case 117 -> 164;
            case 118 -> 138;
            case 119 -> 155;
            case 120 -> 174;
            case 121 -> 135;
            case 122 -> 118;
            case 123 -> 67;
            case 124 -> 14;
            case 125 -> 105;
            case 126 -> 79;
            case 127 -> 180;
            case 128 -> 235;
            case 129 -> 5;
            case 130 -> 191;
            case 131 -> 34;
            case 132 -> 88;
            case 133 -> 216;
            case 134 -> 171;
            case 135 -> 242;
            case 136 -> 129;
            case 137 -> 68;
            case 138 -> 148;
            case 139 -> 188;
            case 140 -> 228;
            case 141 -> 66;
            case 142 -> 137;
            case 143 -> 136;
            case 144 -> 58;
            case 145 -> 234;
            case 146 -> 176;
            case 147 -> 149;
            case 148 -> 253;
            case 149 -> 151;
            case 150 -> 20;
            case 151 -> 106;
            case 152 -> 236;
            case 153 -> 173;
            case 154 -> 40;
            case 155 -> 229;
            case 156 -> 185;
            case 157 -> 62;
            case 158 -> 163;
            case 159 -> 131;
            case 160 -> 248;
            case 161 -> 128;
            case 162 -> 162;
            case 163 -> 157;
            case 164 -> 192;
            case 165 -> 133;
            case 166 -> 76;
            case 167 -> 94;
            case 168 -> 29;
            case 169 -> 206;
            case 170 -> 178;
            case 171 -> 38;
            case 172 -> 18;
            case 173 -> 44;
            case 174 -> 52;
            case 175 -> 100;
            case 176 -> 249;
            case 177 -> 196;
            case 178 -> 243;
            case 179 -> 93;
            case 180 -> 103;
            case 181 -> 75;
            case 182 -> 22;
            case 183 -> 200;
            case 184 -> 2;
            case 185 -> 205;
            case 186 -> 210;
            case 187 -> 190;
            case 188 -> 71;
            case 189 -> 70;
            case 190 -> 227;
            case 191 -> 221;
            case 192 -> 102;
            case 193 -> 130;
            case 194 -> 42;
            case 195 -> 77;
            case 196 -> 238;
            case 197 -> 26;
            case 198 -> 116;
            case 199 -> 108;
            case 200 -> 37;
            case 201 -> 0;
            case 202 -> 65;
            case 203 -> 146;
            case 204 -> 11;
            case 205 -> 233;
            case 206 -> 161;
            case 207 -> 17;
            case 208 -> 1;
            case 209 -> 140;
            case 210 -> 64;
            case 211 -> 99;
            case 212 -> 223;
            case 213 -> 24;
            case 214 -> 207;
            case 215 -> 194;
            case 216 -> 156;
            case 217 -> 203;
            case 218 -> 199;
            case 219 -> 212;
            case 220 -> 252;
            case 221 -> 112;
            case 222 -> 50;
            case 223 -> 186;
            case 224 -> 114;
            case 225 -> 152;
            case 226 -> 153;
            case 227 -> 251;
            case 228 -> 209;
            case 229 -> 82;
            case 230 -> 160;
            case 231 -> 39;
            case 232 -> 10;
            case 233 -> 51;
            case 234 -> 4;
            case 235 -> 154;
            case 236 -> 113;
            case 237 -> 142;
            case 238 -> 222;
            case 239 -> 49;
            case 240 -> 201;
            case 241 -> 23;
            case 242 -> 89;
            case 243 -> 217;
            case 244 -> 59;
            case 245 -> 109;
            case 246 -> 55;
            case 247 -> 168;
            case 248 -> 91;
            case 249 -> 121;
            case 250 -> 250;
            case 251 -> 204;
            case 252 -> 43;
            case 253 -> 182;
            case 254 -> 167;
            default -> 127;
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

         n[var3] = new String(var4).intern();
      }

      return n[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11502;
      if (I[var3] == null) {
         I[var3] = (int)(y[var3] ^ var1);
      }

      return I[var3];
   }
}
