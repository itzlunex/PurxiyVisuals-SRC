package dev.purxiy.features.haze;

import com.mojang.blaze3d.buffers.GpuBuffer;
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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

final class HazePipeline2 {
   static final int h;
   private static final int e;
   private static final RenderPipeline y;
   private static final RenderPipeline[] a;
   @Nullable
   private static GpuBuffer Q;
   @Nullable
   private static ByteBuffer g;
   @Nullable
   private static GpuTexture A;
   @Nullable
   private static GpuTexture d;
   @Nullable
   private static GpuTexture i;
   @Nullable
   private static GpuTexture L;
   @Nullable
   private static GpuTexture f;
   @Nullable
   private static GpuTextureView w;
   @Nullable
   private static GpuTextureView D;
   @Nullable
   private static GpuTextureView o;
   @Nullable
   private static GpuTextureView F;
   @Nullable
   private static GpuTextureView I;
   private static int l;
   private static int b;
   private static int j;
   private static int G;
   private static boolean z;
   @Nullable
   private static GpuQuery M;
   private static double m;
   private static int E;
   private static final String[] c;
   private static final String[] k;
   private static final long[] n;
   private static final Integer[] p;
   private static final long q;

   private HazePipeline2() {
   }

   private static RenderPipeline R(boolean var0, boolean var1, long var2) {
      boolean var4 = false;
      int var5 = (var0 ? 1 : 0) | (var1 ? 2 : 0);
      RenderPipeline var6 = a[var5];
      if (var6 != null) {
         return var6;
      } else {
         Builder var10000 = RenderPipeline.builder(new Snippet[0]);
         String var10001 = var0 ? a(-682350420 + -((char)-27585), -682350420 + -((char)-25421), (int)var2) : "";
         String var8 = var1 ? a(-682350420 + -((char)-27542), 682350420 + (char)-23581, (int)var2) : "";
         String var9 = var10001;
         int var22 = -682350420 + -((char)-27578);
         var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/haze" + var9 + var8));
         int var23 = -682350420 + -((char)-27579);
         var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze"));
         int var24 = -682350420 + -((char)-27588);
         var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze"));
         int var25 = -682350420 + -((char)-27540);
         var10000 = var10000.withUniform("PurxiyHaze", class_10789.field_60031);
         int var26 = -682350420 + -((char)-27543);
         var10000 = var10000.withUniform("Fog", class_10789.field_60031);
         int var27 = -682350420 + -((char)-27577);
         var10000 = var10000.withSampler("SceneSampler");
         int var28 = -682350420 + -((char)-27598);
         var10000 = var10000.withSampler("DepthSampler");
         int var29 = -682350420 + -((char)-27595);
         var10000 = var10000.withSampler("HazeSampler");
         int var30 = -682350420 + -((char)-27596);
         Builder var7 = var10000.withSampler("NoiseSampler");
         if (var0) {
            int var31 = -682350420 + -((char)-27575);
            var10000 = var7.withShaderDefine("CREATURES");
            int var32 = -682350420 + -((char)-27601);
            var10000 = var10000.withSampler("TerrainDepthSampler");
            int var33 = -682350420 + -((char)-27546);
            var10000.withSampler("OpaqueDepthSampler");
         }

         if (var1) {
            int var34 = -682350420 + -((char)-27591);
            var10000 = var7.withShaderDefine("MASKED");
            int var35 = -682350420 + -((char)-27590);
            var10000.withSampler("HandMaskSampler");
         }

         var6 = var7.withoutBlend()
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379)
            .build();
         a[var5] = var6;
         return var6;
      }
   }

   static void setTiming(boolean var0) {
      z = var0;
      m = 0.0;
      E = 0;
   }

   static void keepDepth(boolean var0) {
      long var1 = 107849959669289L;
      long var3 = var1 ^ 87870270332375L;
      class_276 var5 = class_310.method_1551().method_1522();
      GpuTexture var6 = var5.method_30278();
      if (var6 != null) {
         GpuDevice var7 = RenderSystem.getDevice();
         G(var7, var5.field_1482, var3, var5.field_1481);
         var7.createCommandEncoder().copyTextureToTexture(var6, var0 ? f : L, 0, 0, 0, 0, 0, var5.field_1482, var5.field_1481);
      }
   }

   static void draw(class_310 var0) {
      int var0x = 0;
      int var2 = 0;
      long var1 = 103724423045932L;
      long var3 = var1 ^ 44852044650322L;
      long var5 = var1 ^ 45834069311762L;
      long var10001 = var1 ^ 41289690405571L;
      int var7 = (int)((var1 ^ 41289690405571L) >>> 48);
      int var8 = (int)((var1 ^ 41289690405571L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var1 ^ 9695988168542L;
      long var12 = var1 ^ 85373687088622L;
      long var14 = var1 ^ 137910274442476L;
      class_276 var16 = var0.method_1522();
      GpuTexture var17 = var16.method_30277();
      GpuTextureView var18 = var16.method_71639();
      GpuTextureView var19 = var16.method_71640();
      if (var17 != null && var18 != null && var19 != null && dev.purxiy.features.haze.HazeMirrorCapture.n != null) {
         GpuDevice var20 = RenderSystem.getDevice();
         GpuTextureView var21 = dev.purxiy.features.haze.HazeMirrorCapture.k ? MixinListener_Y1.handMask() : null;
         int var22 = var16.field_1482;
         int var23 = var16.field_1481;
         boolean var24 = dev.purxiy.features.haze.HazeMirrorCapture.D > 0.001F
            && dev.purxiy.features.haze.HazeMirrorCapture.P
            && dev.purxiy.features.haze.HazeMirrorCapture.q
            && L != null
            && j == var22
            && G == var23;
         RenderPipeline var25 = R(var24, var21 != null, var3);
         if (var20.precompilePipeline(y).isValid() && var20.precompilePipeline(var25).isValid()) {
            l(var20, var22, var23, var5);
            CommandEncoder var26 = var20.createCommandEncoder();
            var26.writeToBuffer(Q.slice(), L(var0, var10, var22, var23, var24));
            class_12137 var27 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            class_12137 var28 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
            GpuQuery var29 = z ? q(var26, var12) : null;
            RenderPass var30 = var26.createRenderPass(() -> {
               int var10000x = -2054653320 - -3431;
               int var10001x = -2054653320 - -29555;
               int var10002x = (int)var14;
               return "Purxiy haze march";
            }, o, OptionalInt.empty());

            try {
               var30.setPipeline(y);
               RenderSystem.bindDefaultUniforms(var30);
               int var46 = 962840220 - 881;
               var30.setUniform("PurxiyHaze", Q);
               int var47 = 962840220 - 866;
               var30.bindTexture("DepthSampler", var19, var27);
               int var48 = 962840220 - 880;
               var30.bindTexture("NoiseSampler", w, var28);
               var30.draw(0, 3);
               int var49 = -962840220 + -9293;
               dev.purxiy.features.haze.HazeMirrorCapture.metric("drawn");
            } catch (Throwable var41) {
               if (var30 != null) {
                  try {
                     var30.close();
                  } catch (Throwable var40) {
                     var41.addSuppressed(var40);
                  }
               }

               throw var41;
            }

            if (var30 != null) {
               var30.close();
            }

            var26.copyTextureToTexture(var17, d, 0, 0, 0, 0, 0, var22, var23);

            try {
               var30 = var26.createRenderPass(() -> {
                  long var3x = (long)var0x << 48 | (long)var8 << 32 >>> 16 | (long)var2 << 48 >>> 48;
                  return a(-1204271160 + -((char)-21045), -1204271160 + -30792, (int)var3x);
               }, var18, OptionalInt.empty());

               try {
                  var30.setPipeline(var25);
                  RenderSystem.bindDefaultUniforms(var30);
                  int var50 = 962840220 - 881;
                  int var63 = 962840220 - 4827;
                  int var75 = (int)var1;
                  var30.setUniform("PurxiyHaze", Q);
                  int var51 = 962840220 - 870;
                  var63 = -962840220 - -13437;
                  var75 = (int)var1;
                  var30.setUniform("Fog", dev.purxiy.features.haze.HazeMirrorCapture.n);
                  int var52 = 962840220 - 901;
                  var63 = 962840220 - 15588;
                  var75 = (int)var1;
                  var30.bindTexture("SceneSampler", D, var27);
                  int var53 = 962840220 - 866;
                  var63 = -962840220 + -9658;
                  var75 = (int)var1;
                  var30.bindTexture("DepthSampler", var19, var27);
                  int var54 = 962840220 - 878;
                  var63 = 962840220 - 13119;
                  var75 = (int)var1;
                  var30.bindTexture("HazeSampler", o, var27);
                  int var55 = 962840220 - 880;
                  var63 = 962840220 + 9576;
                  var75 = (int)var1;
                  var30.bindTexture("NoiseSampler", w, var28);
                  if (var24) {
                     int var56 = 962840220 - 902;
                     var63 = -962840220 + -2730;
                     var75 = (int)var1;
                     var30.bindTexture("TerrainDepthSampler", F, var27);
                     int var57 = 962840220 - 905;
                     var63 = -962840220 - -7314;
                     var75 = (int)var1;
                     var30.bindTexture("OpaqueDepthSampler", I, var27);
                  }

                  if (var21 != null) {
                     int var58 = 962840220 - 865;
                     var63 = -962840220 - -3895;
                     var75 = (int)var1;
                     var30.bindTexture("HandMaskSampler", var21, var27);
                  }

                  var30.draw(0, 3);
                  int var45 = 962840220 - 888;
                  int var59 = -962840220 + -12640;
                  var63 = (int)var1;
                  dev.purxiy.features.haze.HazeMirrorCapture.metric("drawn");
               } catch (Throwable var42) {
                  if (var30 != null) {
                     try {
                        var30.close();
                     } catch (Throwable var39) {
                        var42.addSuppressed(var39);
                     }
                  }

                  throw var42;
               }

               if (var30 != null) {
                  var30.close();
               }
            } finally {
               if (var29 != null) {
                  var26.timerQueryEnd(var29);
                  M = var29;
               }
            }
         }
      }
   }

   private static ByteBuffer L(class_310 var0, long var1, int var3, int var4, boolean var5) {
      double var7 = dev.purxiy.features.haze.HazeMirrorCapture.Q + dev.purxiy.features.haze.HazeMirrorCapture.v;
      double var9 = dev.purxiy.features.haze.HazeMirrorCapture.Z + dev.purxiy.features.haze.HazeMirrorCapture.s;
      float var11 = (float)(var7 - Math.floor(var7 / 32768.0) * 32768.0);
      float var12 = (float)(var9 - Math.floor(var9 / 32768.0) * 32768.0);
      float var13 = Math.max(dev.purxiy.features.haze.HazeMirrorCapture.F, 1.0F);
      float var14 = dev.purxiy.features.haze.HazeMirrorCapture.A * dev.purxiy.features.haze.HazeMirrorCapture.c[5];
      boolean var6 = false;
      float var15 = Math.clamp((float)var0.field_1690.method_38521() * 16.0F, 64.0F, 512.0F);
      Std140Builder var10000 = Std140Builder.intoBuffer(g.clear())
         .putMat4f(dev.purxiy.features.haze.HazeMirrorCapture.i)
         .putVec4((float)var3, (float)var4, (float)(dev.purxiy.features.haze.HazeMirrorCapture.U % 3600.0), (float)0);
      float var10001 = var11;
      float var10002 = (float)dev.purxiy.features.haze.HazeMirrorCapture.o;
      float var10003 = var12;
      if (var1 > 1L) {
         var10000 = var10000.putVec4(var11, var10002, var12, dev.purxiy.features.haze.HazeMirrorCapture.O)
            .putVec4(dev.purxiy.features.haze.HazeMirrorCapture.sigma(), 1.0F / var13, dev.purxiy.features.haze.HazeMirrorCapture.c[1], 1.0F / (var13 * dev.purxiy.features.haze.HazeMirrorCapture.c[2]));
         var10001 = dev.purxiy.features.haze.HazeMirrorCapture.clearRadius();
         var10002 = dev.purxiy.features.haze.HazeMirrorCapture.clearRadius() + 20.0F;
         if (var6) {
            return var10000.putVec4(var10001, var10002, 0.0F, 0.0F).get();
         }

         var10000 = var10000.putVec4(var10001, var10002, dev.purxiy.features.haze.HazeMirrorCapture.S, 180.0F)
            .putVec4(dev.purxiy.features.haze.HazeMirrorCapture.j, dev.purxiy.features.haze.HazeMirrorCapture.N, var15, dev.purxiy.features.haze.HazeMirrorCapture.l)
            .putVec4(dev.purxiy.features.haze.HazeMirrorCapture.R[0], dev.purxiy.features.haze.HazeMirrorCapture.R[1], dev.purxiy.features.haze.HazeMirrorCapture.R[2], 0.0F)
            .putVec4(dev.purxiy.features.haze.HazeMirrorCapture.m[0], dev.purxiy.features.haze.HazeMirrorCapture.m[1], dev.purxiy.features.haze.HazeMirrorCapture.m[2], 0.0F)
            .putVec4(dev.purxiy.features.haze.HazeMirrorCapture.J[0], dev.purxiy.features.haze.HazeMirrorCapture.J[1], dev.purxiy.features.haze.HazeMirrorCapture.J[2], dev.purxiy.features.haze.HazeMirrorCapture.b)
            .putVec4(
               dev.purxiy.features.haze.HazeMirrorCapture.z7[0] * var14,
               dev.purxiy.features.haze.HazeMirrorCapture.z7[1] * var14,
               dev.purxiy.features.haze.HazeMirrorCapture.z7[2] * var14,
               dev.purxiy.features.haze.HazeMirrorCapture.y
            );
         var10001 = dev.purxiy.features.haze.HazeMirrorCapture.I.x;
         var10002 = dev.purxiy.features.haze.HazeMirrorCapture.I.y;
         var10003 = dev.purxiy.features.haze.HazeMirrorCapture.I.z;
      }

      return var10000.putVec4(var10001, var10002, var10003, 0.0F).putVec4(dev.purxiy.features.haze.HazeMirrorCapture.D, var5 ? 1.0F : 0.0F, 0.0F, 0.0F).get();
   }

   private static void l(GpuDevice var0, int var1, int var2, long var3) {
      long var5 = var3 ^ 2004704426959L;
      long var7 = var3 ^ 53618124855906L;
      long var9 = var3 ^ 133368136266935L;
      long var11 = var3 ^ 56496695522828L;
      boolean var13 = false;
      if (Q == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 1807324230 + 9653;
            int var10001x = 1807324230 + 12350;
            int var10002x = (int)var5;
            return "Purxiy haze";
         });
         short var10002 = 14203;
         long var10003 = 6866409168469535177L ^ var3;
         Q = var0.createBuffer(var10001, 136, q);
         short var10000 = 8946;
         long var18 = 7057237822973852740L ^ var3;
         g = MemoryUtil.memAlloc(240);
         var10001 = () -> {
            int var10000x = 1531028670 - 19573;
            int var10001x = 1531028670 - 31222;
            int var10002x = (int)var7;
            return "Purxiy haze noise";
         };
         short var10004 = 21693;
         long var10005 = 5499325599676713486L ^ var3;
         short var25 = 21920;
         long var10006 = 1421808987641662229L ^ var3;
         A = var0.createTexture(var10001, 5, TextureFormat.RGBA8, 256, 256, 1, 1);
         w = var0.createTextureView(A);
         ByteBuffer var14 = noiseTexels();
         CommandEncoder var15 = var0.createCommandEncoder();
         short var10008 = 21920;
         long var10009 = 1421808987641662229L ^ var3;
         short var26 = 21920;
         long var10010 = 1421808987641662229L ^ var3;
         var15.writeToTexture(A, var14, class_1012.field_4997, 0, 0, 0, 0, 256, 256);
         MemoryUtil.memFree(var14);
      }

      GpuTexture var16 = d;
      int var20 = 0;
      if (var3 >= 0L) {
         if (true) {
            label38:
            if (d != null) {
               int var17 = l;
               var20 = 0;
               if (var3 >= 0L) {
                  if (true) {
                     if (l != var1) {
                        break label38;
                     }

                     var17 = b;
                  }

                  var20 = var2;
               }

               if (var17 == var20) {
                  return;
               }
            }

            var16 = d;
         }

         var20 = 0;
      }

      if ((var20 == 0)) {
         if (var16 != null) {
            D.close();
            d.close();
            o.close();
            i.close();
         }

         d = var0.createTexture(() -> {
            int var10000x = -2088731520 + -((char)-30626);
            int var10001x = 2088731520 + (char)-25984;
            int var10002x = (int)var11;
            return "Purxiy haze scene";
         }, 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         D = var0.createTextureView(d);
         Supplier var22 = () -> {
            int var10000x = -1704303210 - -20738;
            int var10001x = -1704303210 - -16970;
            int var10002x = (int)var9;
            return "Purxiy haze march";
         };
         short var23 = 16905;
         long var24 = 6137156088438250680L ^ var3;
         var16 = var0.createTexture(var22, 12, TextureFormat.RGBA8, (var1 + 1) / 2, (var2 + 1) / 2, 1, 1);
      }

      i = var16;
      o = var0.createTextureView(i);
      l = var1;
      b = var2;
   }

   private static void G(GpuDevice var0, int var1, long var2, int var4) {
      long var5;
      long var7;
      var5 = var2 ^ 65478871910468L;
      var7 = var2 ^ 56972568842487L;
      boolean var9 = false;
      label25:
      if (L != null) {
         int var10000 = j;
         int var10001 = 0;
         if (var2 >= 1L) {
            if (true) {
               if (j != var1) {
                  break label25;
               }

               var10000 = G;
            }

            var10001 = var4;
         }

         if (var10000 == var10001) {
            return;
         }
      }

      if (L != null) {
         F.close();
         L.close();
         I.close();
         f.close();
      }

      L = var0.createTexture(() -> {
         int var10000x = 1582408110 - 5642;
         int var10001x = -1582408110 + -8244;
         return "Purxiy haze terrain depth";
      }, 5, TextureFormat.DEPTH32, var1, var4, 1, 1);
      F = var0.createTextureView(L);
      f = var0.createTexture(() -> {
         int var10000x = -686937870 + -((char)-10795);
         int var10001x = 687068940 - (char)-1572;
         return "Purxiy haze opaque depth";
      }, 5, TextureFormat.DEPTH32, var1, var4, 1, 1);
      I = var0.createTextureView(f);
      j = var1;
      G = var4;
   }

   static ByteBuffer noiseTexels() {
      byte[] var0 = new byte[262144];
      new Random(1751218789L).nextBytes(var0);
      ByteBuffer var1 = MemoryUtil.memAlloc(var0.length);
      var1.put(var0).clear();
      return var1;
   }

   @Nullable
   private static GpuQuery q(CommandEncoder var0, long var1) {
      boolean var3 = false;
      if (M != null) {
         OptionalLong var4 = M.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         M.close();
         M = null;
         m = m + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++E;
         long var10002 = 3944131347199495350L ^ var1;
         if (var10000 == 240) {
            Logger var5 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var7 = -1524081960 - -((char)-21327);
            Object[] var8 = new Object[3];
            var8[0] = String.format(Locale.ROOT, "%.3f", m / (double)E);
            var8[1] = l;
            var8[2] = b;
            var5.info("Purxiy haze: {} ms GPU per frame at {}x{}", var8);
            m = 0.0;
            E = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (y != null) {
            MixinPipeline.release(y);
         }
      } catch (Exception var497) {
         var2++;
      } finally {
         ;
      }

      for (int var3 = 0; var3 < a.length; var3++) {
         try {
            if (a[var3] != null) {
               MixinPipeline.release(a[var3]);
            }
         } catch (Exception var495) {
            var2++;
         } finally {
            a[var3] = null;
         }
      }

      try {
         if (w != null) {
            w.close();
         }
      } catch (Exception var493) {
         var2++;
      } finally {
         w = null;
      }

      try {
         if (D != null) {
            D.close();
         }
      } catch (Exception var491) {
         var2++;
      } finally {
         D = null;
      }

      try {
         if (o != null) {
            o.close();
         }
      } catch (Exception var489) {
         var2++;
      } finally {
         o = null;
      }

      try {
         if (F != null) {
            F.close();
         }
      } catch (Exception var487) {
         var2++;
      } finally {
         F = null;
      }

      try {
         if (I != null) {
            I.close();
         }
      } catch (Exception var485) {
         var2++;
      } finally {
         I = null;
      }

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var483) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (Q != null) {
            Q.close();
         }
      } catch (Exception var481) {
         var2++;
      } finally {
         Q = null;
      }

      try {
         if (A != null) {
            A.close();
         }
      } catch (Exception var479) {
         var2++;
      } finally {
         A = null;
      }

      try {
         if (d != null) {
            d.close();
         }
      } catch (Exception var477) {
         var2++;
      } finally {
         d = null;
      }

      try {
         if (i != null) {
            i.close();
         }
      } catch (Exception var475) {
         var2++;
      } finally {
         i = null;
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var473) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (f != null) {
            f.close();
         }
      } catch (Exception var471) {
         var2++;
      } finally {
         f = null;
      }

      try {
         if (g != null) {
            MemoryUtil.memFree(g);
         }
      } catch (Exception var469) {
         var2++;
      } finally {
         g = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 100862198907389L;
      String[] var11 = new String[40];
      int var9 = 0;
      String var8 = "á²\u0091\u009cq¿\"/¤\u007fÕì%´Ê\u0088\u0081-\u0005ã\u000fÛÜCä\u0011Õô\u0017T¡¦8\fç\u001b½`1!r¯\u009f\u0004dU»N\t<wlÞ\"Å äú\u0003fç \f\u0007è9\u0015\u009dps¼ö¾¬R\r¦\u0012_\nïÃ\u001a¿jÓ\u008fsû\t'Ö\u001cT\u0086\t\u0013Øï\f\u0004ô¹J7Â\u008aêÉtK\u000b\u000f\"`îL%\"[\u0084\u0080r-e+ß\u0010\u0018#üÉUz\u0086C\b\u0088\u009bPp\u008e2Ôì'Î\tV\b´\u0019\u0005\u0011cçÁ6{êc\u0085\u008c*ÐF\u009fëß)_\u000b\u0090Û¿±´\u001a\u009a\u009b³é7\njé\u000e>\u008aX\u0001e;f\u0011\u009c¶>\u001c\u0084¯\u009c-s?/ä}³1²\u000f\u0011\ts\u008c¤Ò¸VÏ*c\u0004o\u0006À\u0094\u0093C\tuyV¡Ï·:\u000fÊ\u0005\u0017=î\u0085è\u000f@Ö¢\u009a¬øjß¦\u0019é\b³r\u0003\u0006ÏãË7\u0013¢\u000bµ\u009f\u001b9 \u000b\b¹á\u00ad}\u000fáØÄ\u0095\u009d1pß\u0083\u0014½A'nV\u0005Oýå\u009d\u0089\u000bºéé|M\u0005\u0095{»ñ\u008d\fD\u0097ãjK!©\u0096\u00adûÇú\n\u0091|\u009fE°\u0084rAÐ\u0085\fíú\u0084\u008b\u0090ú~íW\u0094\u0098\u0017)·£[¾(û\t§ÁnyÔäô#\u000f^ß=\u0083»l¨\u0087=êlo=\u0083s1\u0098¬+\u001eA\u001f-\\\u008d\u000bz5ñçNvõ\u0015·<\f\u0013°ê?\u008f¬\u0086Þ6¸ÿÃÿó\u0093Ìê°/\u0093\fÊ¥2,qéî\u008fEØÚ\u009e\u0013\u0097\u0084yØ+\u0099\u0082ôyºí^·É´I¡nv\n@®¥\u001f÷Ï\u009a(Í¨\u0012\u0099ýqÙ\u0000#÷.çý\u0083\u0000V<\u0011\u008e¼+\u0007a²|\u008c¿Ëý\u0003 ¦h\u0013\u0004\u008b©£~\u0003\u0084\u0086óéª=ÞËiá\u0004N\u0005\f¼½N¿s%®\u0016MëÛø";
      int var10 = "á²\u0091\u009cq¿\"/¤\u007fÕì%´Ê\u0088\u0081-\u0005ã\u000fÛÜCä\u0011Õô\u0017T¡¦8\fç\u001b½`1!r¯\u009f\u0004dU»N\t<wlÞ\"Å äú\u0003fç \f\u0007è9\u0015\u009dps¼ö¾¬R\r¦\u0012_\nïÃ\u001a¿jÓ\u008fsû\t'Ö\u001cT\u0086\t\u0013Øï\f\u0004ô¹J7Â\u008aêÉtK\u000b\u000f\"`îL%\"[\u0084\u0080r-e+ß\u0010\u0018#üÉUz\u0086C\b\u0088\u009bPp\u008e2Ôì'Î\tV\b´\u0019\u0005\u0011cçÁ6{êc\u0085\u008c*ÐF\u009fëß)_\u000b\u0090Û¿±´\u001a\u009a\u009b³é7\njé\u000e>\u008aX\u0001e;f\u0011\u009c¶>\u001c\u0084¯\u009c-s?/ä}³1²\u000f\u0011\ts\u008c¤Ò¸VÏ*c\u0004o\u0006À\u0094\u0093C\tuyV¡Ï·:\u000fÊ\u0005\u0017=î\u0085è\u000f@Ö¢\u009a¬øjß¦\u0019é\b³r\u0003\u0006ÏãË7\u0013¢\u000bµ\u009f\u001b9 \u000b\b¹á\u00ad}\u000fáØÄ\u0095\u009d1pß\u0083\u0014½A'nV\u0005Oýå\u009d\u0089\u000bºéé|M\u0005\u0095{»ñ\u008d\fD\u0097ãjK!©\u0096\u00adûÇú\n\u0091|\u009fE°\u0084rAÐ\u0085\fíú\u0084\u008b\u0090ú~íW\u0094\u0098\u0017)·£[¾(û\t§ÁnyÔäô#\u000f^ß=\u0083»l¨\u0087=êlo=\u0083s1\u0098¬+\u001eA\u001f-\\\u008d\u000bz5ñçNvõ\u0015·<\f\u0013°ê?\u008f¬\u0086Þ6¸ÿÃÿó\u0093Ìê°/\u0093\fÊ¥2,qéî\u008fEØÚ\u009e\u0013\u0097\u0084yØ+\u0099\u0082ôyºí^·É´I¡nv\n@®¥\u001f÷Ï\u009a(Í¨\u0012\u0099ýqÙ\u0000#÷.çý\u0083\u0000V<\u0011\u008e¼+\u0007a²|\u008c¿Ëý\u0003 ¦h\u0013\u0004\u008b©£~\u0003\u0084\u0086óéª=ÞËiá\u0004N\u0005\f¼½N¿s%®\u0016MëÛø"
         .length();
      char var7 = 25;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label65: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var12 = 0;
               var50 = var29;
               int _vf_len_1 = var10003;
               char[] var67;
               int var10004;
               if (var10003 <= 1) {
                  var67 = var29;
                  var10004 = var12;
               } else {
                  var50 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var67 = var29;
                  var10004 = var12;
               }

               while (true) {
                  var67[var10004] = (char)(var67[var10004] ^ switch (var12 % 7) {
                     case 0 -> 39;
                     case 1 -> 64;
                     case 2 -> 97;
                     case 3 -> 97;
                     case 4 -> 58;
                     case 5 -> 14;
                     default -> 47;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var67 = var50;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var67 = var50;
                     var10004 = var12;
                  }
               }
            }

            String var74 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var74;
                  if ((var17 += var7) >= var10) {
                     c = var11;
                     k = new String[40];
                     long[] var4 = new long[8];
                     int var1 = 0;
                     String var2 = "GÖ£\u0090mp¨Ívz\u0013\u001a,\u009dJ\u0082Ãî~7#ý?wú\u0084X&à;®põZð\u0084Sï«y\u0080`&LØO_w";
                     int var3 = "GÖ£\u0090mp¨Ívz\u0013\u001a,\u009dJ\u0082Ãî~7#ý?wú\u0084X&à;®põZð\u0084Sï«y\u0080`&LØO_w".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var36 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var36 = var1++;
                        long var56 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var75 = -1;

                        while (true) {
                           long var84 = var56 ^ var13;
                           switch (var75) {
                              case 0:
                                 var19[var36] = var84;
                                 if (var0 >= var3) {
                                    n = var4;
                                    p = new Integer[8];
                                    short var20 = 19102;
                                    e = 256;
                                    short var21 = 21491;
                                    h = 240;
                                    long var58 = 100862198907149L ^ var13;
                                    int var41 = -1;
                                    q = var58;
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = -813027210 + -((char)-29062);
                                    int var59 = -813027210 + -((char)-30795);
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/haze_march"));
                                    var41 = -813027210 + -((char)-29053);
                                    int var60 = -813027210 + -24991;
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze"));
                                    var41 = -813027210 + -((char)-29056);
                                    int var61 = -813027210 + -((char)-21464);
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze_march"));
                                    var41 = -813027210 + -((char)-29060);
                                    int var62 = -813027210 + -24422;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("PurxiyHaze", class_10789.field_60031);
                                    var41 = -813027210 + -((char)-29045);
                                    int var63 = 813027210 + (char)-24079;
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withSampler("DepthSampler");
                                    var41 = -813027210 + -((char)-29063);
                                    int var64 = -813027210 + -((char)-24159);
                                    int var82 = (int)var13;
                                    y = var27.withSampler("NoiseSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    a = new RenderPipeline[4];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "û\u0083\u0095OÛW)ÖQ\rd¶\u0002,¶é";
                                 var3 = "û\u0083\u0095OÛW)ÖQ\rd¶\u0002,¶é".length();
                                 var0 = 0;
                           }

                           int var38 = var0;
                           var0 += 8;
                           var5 = var2.substring(var38, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var36 = var1++;
                           var56 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var75 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var74;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u0093¢02(^ò\u0081G\b\u0097¾ÔëAt¶t\u001bsf\u0011ß¹\u0098\u0010SÏ\u001f(¬[\u0014ôj\u0097@baóhBÀA\u009cí";
                  var10 = "\u0093¢02(^ò\u0081G\b\u0097¾ÔëAt¶t\u001bsf\u0011ß¹\u0098\u0010SÏ\u001f(¬[\u0014ôj\u0097@baóhBÀA\u009cí".length();
                  var7 = 18;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8222) & 65535;
      if (k[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 100;
            case 1 -> 142;
            case 2 -> 65;
            case 3 -> 209;
            case 4 -> 229;
            case 5 -> 106;
            case 6 -> 82;
            case 7 -> 149;
            case 8 -> 183;
            case 9 -> 208;
            case 10 -> 101;
            case 11 -> 240;
            case 12 -> 250;
            case 13 -> 214;
            case 14 -> 255;
            case 15 -> 134;
            case 16 -> 203;
            case 17 -> 119;
            case 18 -> 253;
            case 19 -> 115;
            case 20 -> 216;
            case 21 -> 80;
            case 22 -> 236;
            case 23 -> 160;
            case 24 -> 242;
            case 25 -> 90;
            case 26 -> 197;
            case 27 -> 141;
            case 28 -> 185;
            case 29 -> 201;
            case 30 -> 130;
            case 31 -> 102;
            case 32 -> 37;
            case 33 -> 164;
            case 34 -> 196;
            case 35 -> 31;
            case 36 -> 176;
            case 37 -> 89;
            case 38 -> 202;
            case 39 -> 73;
            case 40 -> 211;
            case 41 -> 49;
            case 42 -> 51;
            case 43 -> 108;
            case 44 -> 12;
            case 45 -> 47;
            case 46 -> 235;
            case 47 -> 18;
            case 48 -> 231;
            case 49 -> 11;
            case 50 -> 225;
            case 51 -> 34;
            case 52 -> 69;
            case 53 -> 57;
            case 54 -> 87;
            case 55 -> 237;
            case 56 -> 109;
            case 57 -> 103;
            case 58 -> 155;
            case 59 -> 83;
            case 60 -> 230;
            case 61 -> 187;
            case 62 -> 170;
            case 63 -> 200;
            case 64 -> 180;
            case 65 -> 198;
            case 66 -> 40;
            case 67 -> 121;
            case 68 -> 128;
            case 69 -> 194;
            case 70 -> 48;
            case 71 -> 26;
            case 72 -> 173;
            case 73 -> 39;
            case 74 -> 38;
            case 75 -> 112;
            case 76 -> 43;
            case 77 -> 117;
            case 78 -> 213;
            case 79 -> 74;
            case 80 -> 67;
            case 81 -> 224;
            case 82 -> 249;
            case 83 -> 29;
            case 84 -> 227;
            case 85 -> 195;
            case 86 -> 46;
            case 87 -> 246;
            case 88 -> 111;
            case 89 -> 144;
            case 90 -> 44;
            case 91 -> 22;
            case 92 -> 120;
            case 93 -> 92;
            case 94 -> 68;
            case 95 -> 248;
            case 96 -> 228;
            case 97 -> 88;
            case 98 -> 86;
            case 99 -> 3;
            case 100 -> 98;
            case 101 -> 72;
            case 102 -> 94;
            case 103 -> 20;
            case 104 -> 28;
            case 105 -> 219;
            case 106 -> 123;
            case 107 -> 252;
            case 108 -> 6;
            case 109 -> 206;
            case 110 -> 210;
            case 111 -> 99;
            case 112 -> 193;
            case 113 -> 157;
            case 114 -> 66;
            case 115 -> 245;
            case 116 -> 56;
            case 117 -> 60;
            case 118 -> 234;
            case 119 -> 55;
            case 120 -> 95;
            case 121 -> 135;
            case 122 -> 62;
            case 123 -> 85;
            case 124 -> 145;
            case 125 -> 147;
            case 126 -> 218;
            case 127 -> 192;
            case 128 -> 8;
            case 129 -> 36;
            case 130 -> 0;
            case 131 -> 77;
            case 132 -> 166;
            case 133 -> 79;
            case 134 -> 70;
            case 135 -> 114;
            case 136 -> 238;
            case 137 -> 152;
            case 138 -> 15;
            case 139 -> 178;
            case 140 -> 162;
            case 141 -> 163;
            case 142 -> 156;
            case 143 -> 177;
            case 144 -> 139;
            case 145 -> 24;
            case 146 -> 179;
            case 147 -> 188;
            case 148 -> 127;
            case 149 -> 189;
            case 150 -> 23;
            case 151 -> 132;
            case 152 -> 205;
            case 153 -> 254;
            case 154 -> 2;
            case 155 -> 204;
            case 156 -> 184;
            case 157 -> 186;
            case 158 -> 221;
            case 159 -> 25;
            case 160 -> 146;
            case 161 -> 168;
            case 162 -> 148;
            case 163 -> 75;
            case 164 -> 59;
            case 165 -> 182;
            case 166 -> 171;
            case 167 -> 212;
            case 168 -> 174;
            case 169 -> 151;
            case 170 -> 45;
            case 171 -> 10;
            case 172 -> 110;
            case 173 -> 16;
            case 174 -> 251;
            case 175 -> 239;
            case 176 -> 124;
            case 177 -> 78;
            case 178 -> 84;
            case 179 -> 33;
            case 180 -> 244;
            case 181 -> 222;
            case 182 -> 7;
            case 183 -> 136;
            case 184 -> 118;
            case 185 -> 116;
            case 186 -> 93;
            case 187 -> 71;
            case 188 -> 140;
            case 189 -> 175;
            case 190 -> 233;
            case 191 -> 131;
            case 192 -> 104;
            case 193 -> 150;
            case 194 -> 122;
            case 195 -> 54;
            case 196 -> 113;
            case 197 -> 58;
            case 198 -> 14;
            case 199 -> 13;
            case 200 -> 232;
            case 201 -> 96;
            case 202 -> 76;
            case 203 -> 17;
            case 204 -> 41;
            case 205 -> 126;
            case 206 -> 158;
            case 207 -> 138;
            case 208 -> 19;
            case 209 -> 154;
            case 210 -> 169;
            case 211 -> 9;
            case 212 -> 220;
            case 213 -> 129;
            case 214 -> 226;
            case 215 -> 143;
            case 216 -> 190;
            case 217 -> 247;
            case 218 -> 215;
            case 219 -> 1;
            case 220 -> 61;
            case 221 -> 27;
            case 222 -> 53;
            case 223 -> 5;
            case 224 -> 191;
            case 225 -> 125;
            case 226 -> 159;
            case 227 -> 223;
            case 228 -> 199;
            case 229 -> 217;
            case 230 -> 30;
            case 231 -> 207;
            case 232 -> 161;
            case 233 -> 64;
            case 234 -> 32;
            case 235 -> 181;
            case 236 -> 153;
            case 237 -> 133;
            case 238 -> 50;
            case 239 -> 63;
            case 240 -> 91;
            case 241 -> 241;
            case 242 -> 137;
            case 243 -> 4;
            case 244 -> 35;
            case 245 -> 52;
            case 246 -> 107;
            case 247 -> 42;
            case 248 -> 21;
            case 249 -> 167;
            case 250 -> 105;
            case 251 -> 172;
            case 252 -> 81;
            case 253 -> 243;
            case 254 -> 97;
            default -> 165;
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

         k[var3] = new String(var4).intern();
      }

      return k[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31885;
      if (p[var3] == null) {
         p[var3] = (int)(n[var3] ^ var1);
      }

      return p[var3];
   }
}
