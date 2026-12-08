package dev.purxiy.features.cyberspace;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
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
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class CyberspacePipeline {
   private static final int j;
   private static final RenderPipeline J;
   private static final RenderPipeline l;
   private static final RenderPipeline H;
   private static final RenderPipeline A;
   private static final int D;
   private static final int R;
   private static final int I;
   @Nullable
   private static GpuBuffer z;
   @Nullable
   private static ByteBuffer P;
   @Nullable
   private static GpuBuffer M;
   @Nullable
   private static ByteBuffer f;
   private static final double[] B;
   @Nullable
   private static GpuTexture Y;
   @Nullable
   private static GpuTextureView v;
   private static int q;
   private static int T;
   private static float[] U;
   private static final float[] a;
   private static boolean h;
   private static boolean S;
   @Nullable
   private static GpuQuery W;
   private static double V;
   private static int e;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] g;
   private static final long[] i;
   private static final Long[] k;

   private CyberspacePipeline() {
   }

   private static RenderPipeline E(long var0, boolean var2) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      String var11;
      if (var2) {
         var11 = "pipeline/cyberspace_masked";
      } else {
         var11 = a(-396879960 + -((char)-14517), 396879960 + (char)-8716, (int)var0);
      }

      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var11));
      int var12 = -396879960 + -((char)-14506);
      int var20 = -397011030 - -((char)-2909);
      int var28 = (int)var0;
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cyberspace"));
      int var13 = -396879960 + -((char)-14495);
      var20 = -396879960 + -((char)-5922);
      var28 = (int)var0;
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cyberspace"));
      int var14 = -396879960 + -((char)-14512);
      var20 = -396879960 + -((char)-15561);
      var28 = (int)var0;
      var10000 = var10000.withUniform("Fog", class_10789.field_60031);
      int var15 = -396879960 + -((char)-14514);
      var20 = -396879960 + -((char)-22040);
      var28 = (int)var0;
      var10000 = var10000.withUniform("PurxiyCyberspace", class_10789.field_60031);
      int var16 = -396879960 + -((char)-14501);
      var20 = -396879960 + -((char)-24149);
      var28 = (int)var0;
      var10000 = var10000.withSampler("SceneSampler");
      int var17 = -396879960 + -((char)-14494);
      var20 = -396879960 + -((char)-5553);
      var28 = (int)var0;
      Builder var3 = var10000.withSampler("DepthSampler")
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var2) {
         int var18 = -396879960 + -((char)-14488);
         var20 = 396879960 + (char)-13143;
         var28 = (int)var0;
         var10000 = var3.withShaderDefine("MASKED");
         int var19 = -396879960 + -((char)-14519);
         var20 = 396879960 + (char)-17713;
         var28 = (int)var0;
         var10000.withSampler("HandMaskSampler");
      }

      return var3.build();
   }

   private static RenderPipeline K(long var0, boolean var2) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      String var10;
      if (var2) {
         var10 = "pipeline/cyberspace_flight_masked";
      } else {
         var10 = a(-1386720600 - -20034, 1386720600 - 13835, (int)var0);
      }

      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var10));
      int var11 = -1386720600 - -20047;
      int var18 = 1386720600 - 18313;
      int var25 = (int)var0;
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cyberspace_flight"));
      int var12 = -1386720600 - -20035;
      var18 = -1386720600 - -((char)-21210);
      var25 = (int)var0;
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cyberspace_flight"));
      int var13 = -1386720600 - -20048;
      var18 = -1386720600 - -30468;
      var25 = (int)var0;
      var10000 = var10000.withUniform("PurxiyCyberspace", class_10789.field_60031);
      int var14 = -1386720600 - -20037;
      var18 = 1386720600 - (char)-25159;
      var25 = (int)var0;
      var10000 = var10000.withUniform("PurxiyCyberspaceFlight", class_10789.field_60031);
      int var15 = -1386720600 - -20044;
      var18 = -1386720600 - -((char)-27647);
      var25 = (int)var0;
      Builder var3 = var10000.withSampler("DepthSampler")
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var2) {
         int var16 = -1386720600 - -20036;
         var18 = -1386720600 - -((char)-21722);
         var25 = (int)var0;
         var10000 = var3.withShaderDefine("MASKED");
         int var17 = -1386720600 - -20032;
         var18 = 1386720600 - 17734;
         var25 = (int)var0;
         var10000.withSampler("HandMaskSampler");
      }

      return var3.build();
   }

   static void setTiming(boolean var0) {
      S = var0;
      V = 0.0;
      e = 0;
   }

   static void draw(class_310 var0) {
      int var0x = 0;
      int var2 = 0;
      long var1 = 132514408913544L;
      long var10001 = var1 ^ 30087086898789L;
      int var3 = (int)((var1 ^ 30087086898789L) >>> 48);
      int var4 = (int)((var1 ^ 30087086898789L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 126958961516715L;
      int var6 = (int)((var1 ^ 126958961516715L) >>> 48);
      int var7 = (int)((var1 ^ 126958961516715L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var1 ^ 109380640070622L;
      long var11 = var1 ^ 49947772096634L;
      long var13 = var1 ^ 6305262508139L;
      class_276 var15 = var0.method_1522();
      GpuTexture var16 = var15.method_30277();
      GpuTextureView var17 = var15.method_71639();
      GpuTextureView var18 = var15.method_71640();
      if (var16 != null && var17 != null && var18 != null && dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.W != null) {
         GpuDevice var19 = RenderSystem.getDevice();
         GpuTextureView var20 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.w ? MixinListener_Y1.handMask() : null;
         RenderPipeline var21 = var20 != null ? l : J;
         if (var19.precompilePipeline(var21).isValid()) {
            int var22 = var15.field_1482;
            int var23 = var15.field_1481;
            o(var19, var11, var22, var23);
            CommandEncoder var24 = var19.createCommandEncoder();
            var24.copyTextureToTexture(var16, Y, 0, 0, 0, 0, 0, var22, var23);
            var24.writeToBuffer(z.slice(), Q(var22, var23, var13, var20 != null));
            GpuQuery var25 = S ? l(var24, (char)var3, var4, var5) : null;
            class_12137 var26 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            RenderPass var27 = var24.createRenderPass(() -> {
               long var3x = (long)var0x << 48 | (long)var7 << 32 >>> 16 | (long)var2 << 48 >>> 48;
               return a(-2054653320 + -21041, 2054653320 - 640, (int)var3x);
            }, var17, OptionalInt.empty());

            try {
               var27.setPipeline(var21);
               RenderSystem.bindDefaultUniforms(var27);
               int var38 = 1782945210 - 19655;
               var27.setUniform("Fog", dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.W);
               int var39 = 1782945210 - 19670;
               var27.setUniform("PurxiyCyberspace", z);
               int var40 = 1782945210 - 19672;
               var27.bindTexture("SceneSampler", v, var26);
               int var41 = 1782945210 - 19666;
               var27.bindTexture("DepthSampler", var18, var26);
               if (var20 != null) {
                  int var42 = 1782945210 - 19654;
                  var27.bindTexture("HandMaskSampler", var20, var26);
               }

               var27.draw(0, 3);
               int var43 = 1782945210 - 30207;
               dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.metric("drawn");
            } catch (Throwable var36) {
               if (var27 != null) {
                  try {
                     var27.close();
                  } catch (Throwable var34) {
                     var36.addSuppressed(var34);
                  }
               }

               throw var36;
            }

            if (var27 != null) {
               var27.close();
            }

            try {
               l(var19, var24, var17, var18, var20, var9, var26);
            } finally {
               if (var25 != null) {
                  var24.timerQueryEnd(var25);
                  W = var25;
               }
            }
         }
      }
   }

   private static void l(
      GpuDevice var0, CommandEncoder var1, GpuTextureView var2, GpuTextureView var3, @Nullable GpuTextureView var4, long var5, class_12137 var7
   ) {
      long var10001 = var5 ^ 120843256288854L;
      int var8 = (int)((var5 ^ 120843256288854L) >>> 48);
      int var9 = (int)((var5 ^ 120843256288854L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      long var11 = var5 ^ 64890705124734L;
      long var13 = var5 ^ 61098583612996L;
      boolean var15 = false;
      if (!(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.K <= 0.001F) && (!dev.purxiy.features.cyberspace.CyberspaceISO88591.m.isEmpty() || !dev.purxiy.features.cyberspace.CyberspaceISO88591.b.isEmpty())) {
         RenderPipeline var16 = var4 != null ? A : H;
         if (var0.precompilePipeline(var16).isValid()) {
            if (M == null) {
               Supplier var34 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = -887474970 - -22892;
                  int var10001x = 887474970 - 26532;
                  int var10002x = (int)var11;
                  return "Purxiy cyberspace flight";
               });
               short var10002 = 4117;
               long var10003 = 6117454557556329514L ^ var5;
               M = var0.createBuffer(var34, 136, b(6382, 329577593933711079L ^ var5));
               short var10000 = 11280;
               var10001 = 5236890977699917856L ^ var5;
               f = MemoryUtil.memCalloc(8288);
            }

            Std140Builder var17 = Std140Builder.intoBuffer(f.clear())
               .putMat4f(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.e)
               .putVec4(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.N.x, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.N.y, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.N.z, 0.0F)
               .putVec4(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.O.x, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.O.y, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.O.z, 0.0F);
            int var18 = 0;

            for (CyberspaceISO88591.q var20 : dev.purxiy.features.cyberspace.CyberspaceISO88591.m) {
               short var36 = 32646;
               long var44 = 830951439910085564L ^ var5;
               if (var18 >= 124 && true) {
                  break;
               }

               float var21 = m((char)var8, (char)var9, var10, var20.m, var20.T, var20.j) * dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.K * k(0.0F, 0.25F, var20.w);
               if (!(var21 <= 0.001F) || false) {
                  dev.purxiy.features.cyberspace.CyberspaceISO88591.trail(var20, B);
                  float var22 = var20.s >= 0.0F ? 1.0F - k(0.0F, 0.15F, var20.s) : 1.0F;
                  Std140Builder var37 = var17.putVec4(g(B[0]), S(B[1]), M(B[2]), var20.l).putVec4(g(B[3]), S(B[4]), M(B[5]), var21);
                  short var52 = 21805;
                  long var10004 = 6760850337349765401L ^ var5;
                  float var45 = g(B[6]);
                  short var60 = 26078;
                  long var10005 = 8966447780418238953L ^ var5;
                  float var53 = S(B[7]);
                  short var62 = 21234;
                  long var10006 = 231983184135917252L ^ var5;
                  var37.putVec4(var45, var53, M(B[8]), 1.0F).putVec4(var20.N, 0.0F, 0.0F, var22);
                  var18++;
                  if (false) {
                     break;
                  }
               }
            }

            for (CyberspaceISO88591.s var30 : dev.purxiy.features.cyberspace.CyberspaceISO88591.b) {
               short var38 = 12228;
               long var46 = 8951666750688424952L ^ var5;
               if (var18 >= 124 && true) {
                  break;
               }

               float var32 = m((char)var8, (char)var9, var10, var30.g, var30.W, var30.U) * dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.K;
               float var33 = k(0.0F, 0.4F, var30.H) * (1.0F - k(var30.q - 0.9F, var30.q, var30.H));
               if (!(var32 * var33 <= 0.001F) || false) {
                  float var23 = g(var30.g);
                  float var24 = S(var30.W);
                  float var25 = M(var30.U);
                  var17.putVec4(var23, var24, var25, var30.t * (0.4F + 0.6F * var33))
                     .putVec4(var23, var24, var25, var32)
                     .putVec4(var23, var24, var25, 0.0F)
                     .putVec4(var30.K, 1.0F, var30.r, var33);
                  var18++;
                  if (false) {
                     break;
                  }
               }
            }

            if (var18 != 0) {
               ByteBuffer var29 = var17.get();
               var1.writeToBuffer(M.slice(0L, (long)var29.remaining()), var29);
               RenderPass var31 = var1.createRenderPass(() -> {
                  int var10000x = -551018280 - -11421;
                  int var10001x = 551018280 + 3939;
                  int var10002x = (int)var13;
                  return "Purxiy cyberspace flight";
               }, var2, OptionalInt.empty());
               if (true) {
                  try {
                     var31.setPipeline(var16);
                     RenderSystem.bindDefaultUniforms(var31);
                     int var39 = 1081589640 - (char)-21426;
                     int var47 = 1081589640 - 17690;
                     int var54 = (int)var5;
                     var31.setUniform("PurxiyCyberspace", z);
                     int var40 = 1081589640 - (char)-21416;
                     var47 = -1081589640 - -17777;
                     var54 = (int)var5;
                     var31.setUniform("PurxiyCyberspaceFlight", M);
                     int var41 = 1081589640 - (char)-21422;
                     var47 = 1081589640 - 27165;
                     var54 = (int)var5;
                     var31.bindTexture("DepthSampler", var3, var7);
                     if (var4 != null) {
                        int var42 = 1081589640 - (char)-21410;
                        var47 = -1081589640 - -((char)-25768);
                        var54 = (int)var5;
                        var31.bindTexture("HandMaskSampler", var4, var7);
                     }

                     int var58 = 15887;
                     long var61 = 6527701305478865460L ^ var5;
                     var31.draw(0, var18 * 18);
                     int var43 = 1081589640 - (char)-21405;
                     var47 = -1081589640 - -((char)-30094);
                     var58 = (int)var5;
                     dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.metric("drawn");
                     if (false) {
                        return;
                     }
                  } catch (Throwable var27) {
                     if (var31 != null) {
                        try {
                           var31.close();
                        } catch (Throwable var26) {
                           var27.addSuppressed(var26);
                        }
                     }

                     throw var27;
                  }
               }

               if (var31 != null) {
                  var31.close();
               }
            }
         }
      }
   }

   private static float m(char var0, char var1, int var2, double var3, double var5, double var7) {
      boolean var11;
      float var18;
      float var21;
      label29: {
         double var12 = var3 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.x;
         double var14 = var5 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.p;
         double var16 = var7 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.j;
         var18 = (float)Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
         var11 = false;
         var21 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U;
         if (!var11) {
            if (dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U >= dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.F) {
               var21 = 1.0F;
               break label29;
            }

            var21 = 1.0F;
         }

         var21 -= k(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U - 0.6F, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U + 0.6F, var18);
      }

      float var19;
      label23: {
         var19 = var21;
         var21 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d;
         if (!var11) {
            float var10001 = 0.0F;
            if (var0 >= 0) {
               if (dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d <= 0.0F) {
                  var21 = 1.0F;
                  break label23;
               }

               var21 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d;
               var10001 = 0.6F;
            }

            var21 -= var10001;
         }

         var21 = k(var21, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d + 0.6F, var18);
      }

      float var20 = var21;
      return var19 * var20;
   }

   private static float g(double var0) {
      return (float)(var0 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.b);
   }

   private static float S(double var0) {
      return (float)(var0 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.B);
   }

   private static float M(double var0) {
      return (float)(var0 - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.v);
   }

   private static ByteBuffer Q(int var0, int var1, long var2, boolean var4) {
      Object var40 = null;
      Object var26 = null;
      Std140Builder var29 = null;
      long var5 = var2 ^ 135724695006999L;
      CyberspaceModule var8 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.I;
      V(dev.purxiy.features.cyberspace.CyberspaceCustom.resolve(var8.I.get(), var8.O.argb()), var5);
      int var9 = (int)Math.floor(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.b);
      int var10 = (int)Math.floor(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.B);
      int var11 = (int)Math.floor(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.v);
      boolean var7 = false;
      float var12 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.F;
      float var10000 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U;
      if (!var7) {
         var10000 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U >= var12 ? 1.0E9F : dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U;
      }

      float var13 = var10000;
      var10000 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d;
      if (!var7) {
         var10000 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d <= 0.0F ? -100.0F : dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d;
      }

      float var14 = var10000;
      var10000 = 0.55F * var12;
      float var10002 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U;
      if (!var7) {
         var10002 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U >= var12 ? var12 : dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.U;
      }

      float var15 = k(var10000, var12, var10002) * (1.0F - k(0.55F * var12, var12, Math.max(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.d, 0.0F)));
      float var16 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.P;
      float var17 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.l;
      Std140Builder var24 = Std140Builder.intoBuffer(P.clear()).putMat4f(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.y);
      int var10004 = ((var4) ? 1 : 0);
      if (!var7) {
         var10004 = var4 ? 1 : 0;
      }

      float var30;
      float var36;
      Std140Builder var26_b = null;
      label74: {
         Std140Builder var25 = var24.putIVec4(var9, var10, var11, var10004);
         var30 = (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.b - (double)var9);
         var10002 = (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.B - (double)var10);
         var36 = (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.v - (double)var11);
         double var39 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.X;
         if (var2 > 1L) {
            var26_b = var25.putVec4(var30, var10002, var36, (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.X % 3600.0));
            var30 = (float)var0;
            var10002 = (float)var1;
            var36 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.EH;
            var40 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.R;
            if (var7) {
               break label74;
            }

            Std140Builder var27 = var26_b.putVec4(var30, var10002, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.EH, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.R)
               .putVec4(U[0], U[1], U[2], dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.q)
               .putVec4(U[3], U[4], U[5], dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.k);
            short var34 = 29680;
            long var37 = 2382777665557032055L ^ var2;
            var30 = U[6];
            short var38 = 961;
            long var41 = 3635530037058968653L ^ var2;
            var10002 = U[7];
            short var42 = 4091;
            long var10005 = 7401908678676385899L ^ var2;
            var25 = var27.putVec4(var30, var10002, U[8], dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.E);
            var30 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.S;
            var10002 = 0.0F;
            var36 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.z;
            var39 = Math.floor(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.X * 18.0);
         }

         var26_b = var25.putVec4(var30, var10002, var36, (float)var39 % 997.0F);
         var30 = -((float)Math.sin((double)var16));
         var10002 = (float)Math.cos((double)var16);
         var36 = 0.0F;
         var40 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.r ? 1.0F : 0.0F;
      }

      Std140Builder var28 = var26_b.putVec4(var30, var10002, var36, ((Number)var40).floatValue())
         .putVec4(-((float)Math.sin((double)var17)), (float)Math.cos((double)var17), 0.0F, 0.0F)
         .putVec4(
            (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.x - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.b),
            (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.p - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.B),
            (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.j - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.v),
            var13
         )
         .putVec4(var14, var15, var12, 0.0F);
      var10004 = ((dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.i) ? 1 : 0);
      if (!var7) {
         var10004 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.i ? 1 : 0;
      }

      Std140Builder var18 = var28.putIVec4(
            dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.f, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.H, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.EP, var10004
         )
         .putVec4(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.n, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.D, dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.w ? 1.0F : 0.0F, 0.0F);
      int var19 = 0;

      while (true) {
         if (var19 < 4) {
            double var20 = dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.M[var19 * 4 + 3];
            if (var2 >= 1L) {
               var29 = var18;
               if (var7) {
                  break;
               }

               var18.putVec4(
                  (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.M[var19 * 4] - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.b),
                  (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.M[var19 * 4 + 1] - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.B),
                  (float)(dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.M[var19 * 4 + 2] - dev.purxiy.features.cyberspace.CyberspaceMirrorCapture.v),
                  (float)var20
               );
            }

            var19++;
            if (!var7) {
               continue;
            }
         }

         var29 = var18;
         break;
      }

      return var29.get();
   }

   private static void V(CyberspaceCustom param0, long param1) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:21 from source 18_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: lload 1
      // 01: dup2
      // 02: ldc2_w 115927841831949
      // 05: lxor
      // 06: lstore 3
      // 07: pop2
      // 08: bipush 0
      // 09: bipush 0
      // 0a: aload 0
      // 0b: getfield dev/purxiy/features/cyberspace/g.l I
      // 0e: lload 3
      // 0f: invokestatic dev/purxiy/features/cyberspace/o.D (IIJ)V
      // 12: bipush 3
      // 13: aload 0
      // 14: getfield dev/purxiy/features/cyberspace/g.M I
      // 17: lload 3
      // 18: invokestatic dev/purxiy/features/cyberspace/o.D (IIJ)V
      // 1b: istore 5
      // 1d: sipush 29680
      // 20: ldc2_w 2382730591678841696
      // 23: lload 1
      // 24: lxor
      // 25: pop2
      // 26: pop
      // 27: ldc_w 6
      // 2a: aload 0
      // 2b: getfield dev/purxiy/features/cyberspace/g.Q I
      // 2e: lload 3
      // 2f: invokestatic dev/purxiy/features/cyberspace/o.D (IIJ)V
      // 32: getstatic dev/purxiy/features/cyberspace/o.h Z
      // 35: ifeq 3e
      // 38: ldc_w 0.12
      // 3b: goto 3f
      // 3e: fconst_1
      // 3f: fstore 6
      // 41: bipush 1
      // 42: putstatic dev/purxiy/features/cyberspace/o.h Z
      // 45: bipush 0
      // 46: istore 7
      // 48: iload 7
      // 4a: getstatic dev/purxiy/features/cyberspace/o.U [F
      // 4d: arraylength
      // 4e: if_icmpge 72
      // 51: getstatic dev/purxiy/features/cyberspace/o.U [F
      // 54: iload 7
      // 56: dup2
      // 57: faload
      // 58: getstatic dev/purxiy/features/cyberspace/o.a [F
      // 5b: iload 7
      // 5d: faload
      // 5e: getstatic dev/purxiy/features/cyberspace/o.U [F
      // 61: iload 7
      // 63: faload
      // 64: fsub
      // 65: fload 6
      // 67: fmul
      // 68: fadd
      // 69: fastore
      // 6a: iload 5
      // 6c: iinc 7 1
      // 6f: ifeq 48
      // 72: lload 1
      // 73: lconst_1
      // 74: lcmp
      // 75: ifle 6a
      // 78: return
   }

   private static void D(int var0, int var1, long var2) {
      short var10003 = 18767;
      long var10004 = 25827880998012376L ^ var2;
      int var10002 = var1 >>> 16;
      var10003 = 28858;
      var10004 = 761365320759786547L ^ var2;
      a[var0] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var0 + 1;
      var10003 = 4091;
      var10004 = 7401893203156943729L ^ var2;
      var10002 = var1 >>> 8;
      var10003 = 30635;
      var10004 = 4821637729030191907L ^ var2;
      a[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var0 + 2;
      var10003 = 30635;
      var10004 = 4821637729030191907L ^ var2;
      a[var10001] = (float)(var1 & 0xFF) / 255.0F;
   }

   private static float k(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min((var2 - var0) / (var1 - var0), 1.0F));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void o(GpuDevice var0, long var1, int var3, int var4) {
      long var5 = var1 ^ 10582147440364L;
      long var7 = var1 ^ 107901555952163L;
      boolean var9 = false;
      if (z == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = -330296400 - -12984;
            int var10001x = 330296400 - 17293;
            int var10002x = (int)var5;
            return "Purxiy cyberspace";
         });
         short var10002 = 13361;
         long var10003 = 2898139485230736294L ^ var1;
         z = var0.createBuffer(var10001, 136, b(11842, 311434567107558382L ^ var1));
         short var10000 = 30599;
         long var12 = 3338253690963615766L ^ var1;
         P = MemoryUtil.memAlloc(336);
      }

      GpuTexture var10 = Y;
      int var13 = 0;
      if (var1 > 0L) {
         if (true) {
            label38:
            if (Y != null) {
               int var11 = q;
               var13 = 0;
               if (var1 > 0L) {
                  if (true) {
                     if (q != var3) {
                        break label38;
                     }

                     var11 = T;
                  }

                  var13 = var4;
               }

               if (var11 == var13) {
                  return;
               }
            }

            var10 = Y;
         }

         var13 = 0;
      }

      if ((var13 == 0)) {
         if (var10 != null) {
            v.close();
            Y.close();
         }

         var10 = var0.createTexture(() -> {
            int var10000x = -57015450 - -3898;
            int var10001x = -57015450 - -13604;
            int var10002x = (int)var7;
            return "Purxiy cyberspace scene";
         }, 5, TextureFormat.RGBA8, var3, var4, 1, 1);
      }

      Y = var10;
      v = var0.createTextureView(Y);
      q = var3;
      T = var4;
   }

   @Nullable
   private static GpuQuery l(CommandEncoder var0, char var1, int var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      if (W != null) {
         int var8;
         label31: {
            OptionalLong var7 = W.getValue();
            var8 = 0;
            if (var1 >= 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  W.close();
                  W = null;
                  V = V + (double)var7.getAsLong() / 1000000.0;
               }

               var8 = e;
               if (var2 < 0) {
                  break label31;
               }

               var8 = ++e;
            }

            if (var8 != a(26819, 6889576785582690652L ^ var4)) {
               return var0.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(1483057050 - 28954, 1483057050 - 27664, (int)var4),
                  new Object[]{String.format(Locale.ROOT, a(1483057050 - 28948, 1483057050 - 22985, (int)var4), V / (double)e), q, T}
               );
            V = 0.0;
            var8 = 0;
         }

         e = var8;
      }

      return var0.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (J != null) {
            MixinPipeline.release(J);
         }
      } catch (Exception var277) {
         var2++;
      } finally {
         ;
      }

      try {
         if (l != null) {
            MixinPipeline.release(l);
         }
      } catch (Exception var275) {
         var2++;
      } finally {
         ;
      }

      try {
         if (H != null) {
            MixinPipeline.release(H);
         }
      } catch (Exception var273) {
         var2++;
      } finally {
         ;
      }

      try {
         if (A != null) {
            MixinPipeline.release(A);
         }
      } catch (Exception var271) {
         var2++;
      } finally {
         ;
      }

      try {
         if (v != null) {
            v.close();
         }
      } catch (Exception var269) {
         var2++;
      } finally {
         v = null;
      }

      try {
         if (W != null) {
            W.close();
         }
      } catch (Exception var267) {
         var2++;
      } finally {
         W = null;
      }

      try {
         if (z != null) {
            z.close();
         }
      } catch (Exception var265) {
         var2++;
      } finally {
         z = null;
      }

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var263) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (Y != null) {
            Y.close();
         }
      } catch (Exception var261) {
         var2++;
      } finally {
         Y = null;
      }

      try {
         if (P != null) {
            MemoryUtil.memFree(P);
         }
      } catch (Exception var259) {
         var2++;
      } finally {
         P = null;
      }

      try {
         if (f != null) {
            MemoryUtil.memFree(f);
         }
      } catch (Exception var257) {
         var2++;
      } finally {
         f = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var19 = 76107225146628L;
      long var21 = var19 ^ 101764691519275L;
      long var23 = var19 ^ 41144532998032L;
      String[] var17 = new String[32];
      int var15 = 0;
      String var14 = "áç\u0014\u0010\u0093\u0013h]¢-tþ)\u0016HÉ\u001dfk¸?º:í]\u0017\u0082ÃÙ|\\zÇ\u0092D\u009e\u001c½ÂÓÌ\u0086\u0010X\u008a·\u0001\u007fm\u000f\u0000M\u008e'\r\u0096\u001e\u001clE~§\u0098Çh\u0003\u009bé;\u0011¦a](ÌðÕÃ\u0006´TøË{í\u00934\u0010¸^\u009eÏ´\f¹F\u009fZ\bÃ¶,#L!s¾ÁQ\u0018q¤çù÷+¡\u00ad@ç¥!\u000e>j@}*\u0088ÎÜ\u0018$>Ö@\u0005X\u0003\u001aw\u000b\u0018\u000b\u008cè\u0095zG\u00035Üj\u000f# \u0000\u0080ü\u0099\u0017®Q>D\nÖ\u0016&RMNÎ<ö@v\u009a5Û\u0011/×,\u0012\u0087\u0097\u008dö¦\u00063+pà@\u0081\u0016\u0095\u008fn±ìg\u0006i\u0012Ð_dl¹M\u0086§¯\u0005\u0088¤\u0006\u001a²Üù\u001d\u001føDÖåÑ¨eÝØé¶àl\u0006&GôÊ¹Òú\u000f\u007f\u009c3ÓG+sà¼á\u008aBÖ}\u001a\u000f_\u0001e®p§±:\u0099\u0081À?OÔ\u0092\u0016\u001f\u008c?ÑÆkCèºàJbÎy\u0019\u009e-¬Tè\u008e\n\fÒ\u009c§Uj¡Í\u0088e\u001c\u0010\"\u0005\u0099z\u001b£r\fP[\u0017qÆ|ô3BkôÌ\u0018Üâ\u0012X%þè\u0002¡\u008c ÿU\u009b>\u008fNyT\u009caýáá\u0016\u0003Xé\u000fZ\u0014dE$:\u007fÏX\u00adþ|7\u008d3Ìb\u008e\u001a%\u008c\u000b\u0017A¹\u008fþ\u009cÔ\u0087Å8ÌU4w<ô,\u0012¸\u0010\u0090ÝB\u0011\u0095!; \u0000ñLã5°2x\u0007kt\u0091\u0007\u0004Ò\u0007IÊ\f©îÈ\u001b\u0087hp±Ò;æÆ\f\u0087¬í\u008f\u0099£\u001fÈ?\u0014[#\u000f\u008b\r\u00adá\u0094m\t(óøcaë\u0019½\u0006\u0006@Ö\u008d\u0094,\u001bU\u0001ñý\u0081\u0005Wîc\u008csúé\u009e¬\u007f¸,£5\u008bì\ttæ.À";
      int var16 = "áç\u0014\u0010\u0093\u0013h]¢-tþ)\u0016HÉ\u001dfk¸?º:í]\u0017\u0082ÃÙ|\\zÇ\u0092D\u009e\u001c½ÂÓÌ\u0086\u0010X\u008a·\u0001\u007fm\u000f\u0000M\u008e'\r\u0096\u001e\u001clE~§\u0098Çh\u0003\u009bé;\u0011¦a](ÌðÕÃ\u0006´TøË{í\u00934\u0010¸^\u009eÏ´\f¹F\u009fZ\bÃ¶,#L!s¾ÁQ\u0018q¤çù÷+¡\u00ad@ç¥!\u000e>j@}*\u0088ÎÜ\u0018$>Ö@\u0005X\u0003\u001aw\u000b\u0018\u000b\u008cè\u0095zG\u00035Üj\u000f# \u0000\u0080ü\u0099\u0017®Q>D\nÖ\u0016&RMNÎ<ö@v\u009a5Û\u0011/×,\u0012\u0087\u0097\u008dö¦\u00063+pà@\u0081\u0016\u0095\u008fn±ìg\u0006i\u0012Ð_dl¹M\u0086§¯\u0005\u0088¤\u0006\u001a²Üù\u001d\u001føDÖåÑ¨eÝØé¶àl\u0006&GôÊ¹Òú\u000f\u007f\u009c3ÓG+sà¼á\u008aBÖ}\u001a\u000f_\u0001e®p§±:\u0099\u0081À?OÔ\u0092\u0016\u001f\u008c?ÑÆkCèºàJbÎy\u0019\u009e-¬Tè\u008e\n\fÒ\u009c§Uj¡Í\u0088e\u001c\u0010\"\u0005\u0099z\u001b£r\fP[\u0017qÆ|ô3BkôÌ\u0018Üâ\u0012X%þè\u0002¡\u008c ÿU\u009b>\u008fNyT\u009caýáá\u0016\u0003Xé\u000fZ\u0014dE$:\u007fÏX\u00adþ|7\u008d3Ìb\u008e\u001a%\u008c\u000b\u0017A¹\u008fþ\u009cÔ\u0087Å8ÌU4w<ô,\u0012¸\u0010\u0090ÝB\u0011\u0095!; \u0000ñLã5°2x\u0007kt\u0091\u0007\u0004Ò\u0007IÊ\f©îÈ\u001b\u0087hp±Ò;æÆ\f\u0087¬í\u008f\u0099£\u001fÈ?\u0014[#\u000f\u008b\r\u00adá\u0094m\t(óøcaë\u0019½\u0006\u0006@Ö\u008d\u0094,\u001bU\u0001ñý\u0081\u0005Wîc\u008csúé\u009e¬\u007f¸,£5\u008bì\ttæ.À"
         .length();
      char var13 = 5;
      int var27 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var27, var27 + var13);
         int var10001 = -1;

         while (true) {
            char[] var53;
            label74: {
               char[] var35 = var10000.toCharArray();
               int var10003 = var35.length;
               int var18 = 0;
               var53 = var35;
               int _vf_len_1 = var10003;
               char[] var63;
               int var10004;
               if (var10003 <= 1) {
                  var63 = var35;
                  var10004 = var18;
               } else {
                  var53 = var35;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var63 = var35;
                  var10004 = var18;
               }

               while (true) {
                  var63[var10004] = (char)(var63[var10004] ^ switch (var18 % 7) {
                     case 0 -> 15;
                     case 1 -> 12;
                     case 2 -> 64;
                     case 3 -> 38;
                     case 4 -> 58;
                     case 5 -> 63;
                     default -> 111;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var63 = var53;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var63 = var53;
                     var10004 = var18;
                  }
               }
            }

            String var70 = new String(var53).intern();
            switch (var10001) {
               case 0:
                  if (var15 < var17.length) {
                     var17[var15++] = var70;
                  }
                  if ((var27 += var13) >= var16) {
                     break label79;
                  }

                  var13 = var14.charAt(var27);
                  break;
               default:
                  if (var15 >= var17.length) {
                     break label79;
                  } else {
                     var17[var15++] = var70;
                     if ((var27 += var13) < var16) {
                        var13 = var14.charAt(var27);
                        continue label79;
                     }

                     var14 = "»åþ¸¸â[\u0081×ünñ\u008cZ\u0005·)dþq®ò\u008b¨6}I}»Á\u0097\u0093)Ó[YÛ¢<Î,\u009cì+Pk2\u0010\u001añÊ:>²è\u0091µ M\u009c\u001eÇ61";
                     var16 = "»åþ¸¸â[\u0081×ünñ\u008cZ\u0005·)dþq®ò\u008b¨6}I}»Á\u0097\u0093)Ó[YÛ¢<Î,\u009cì+Pk2\u0010\u001añÊ:>²è\u0091µ M\u009c\u001eÇ61"
                        .length();
                     var13 = '/';
                     var27 = -1;
                  }
            }

            var10000 = var14.substring(++var27, var27 + var13);
            var10001 = 0;
         }
      }

                     b = var17;
                     c = new String[32];
                     long[] var10 = new long[21];
                     int var7 = 0;
                     String var8 = "Æø!\u0085L ª\u009e¨À\u008d\u0019X\u0082\u009d¼Ëk\u009c\u0090é9\u00adMToî'¡h\u008e°Q\u0099Ò±ò÷\u008b\u0096\u000eÃj\u009d\u0093ÛLØ¦ªADM)ô\u0012n³Øº\u008fä\u0099\u0095ó3Ì\u0088\u009e\u0004?q\u009dà\u0087\u0015pÔèð$èaZ\u000e\u001c×Öo9Ä3d,\u008a\u0097¬Þ\u0090÷Á\u0019\u0007\u0092\u0098vÉâÐ\u0082Ft\u008d«\u0099D\u0007j15£dy½ñ\u009cû\u00ad¯\b5å\u009fj\b1:I\u000fãÅ-\u000f!v¥\u001b×=\u0014\u0090E";
                     int var9 = "Æø!\u0085L ª\u009e¨À\u008d\u0019X\u0082\u009d¼Ëk\u009c\u0090é9\u00adMToî'¡h\u008e°Q\u0099Ò±ò÷\u008b\u0096\u000eÃj\u009d\u0093ÛLØ¦ªADM)ô\u0012n³Øº\u008fä\u0099\u0095ó3Ì\u0088\u009e\u0004?q\u009dà\u0087\u0015pÔèð$èaZ\u000e\u001c×Öo9Ä3d,\u008a\u0097¬Þ\u0090÷Á\u0019\u0007\u0092\u0098vÉâÐ\u0082Ft\u008d«\u0099D\u0007j15£dy½ñ\u009cû\u00ad¯\b5å\u009fj\b1:I\u000fãÅ-\u000f!v¥\u001b×=\u0014\u0090E"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var42 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var29 = var10;
                        var42 = var7++;
                        long var59 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var71 = -1;

                        while (true) {
                           long var75 = var59 ^ var19;
                           switch (var71) {
                              case 0:
                                 var29[var42] = var75;
                                 if (var6 >= var9) {
                                    d = var10;
                                    g = new Integer[21];
                                    short var30 = 24742;
                                    j = 336;
                                    short var31 = 16797;
                                    R = 124;
                                    short var32 = 18201;
                                    D = 4;
                                    short var33 = 21144;
                                    I = 8288;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "\u0004\u0092»Õ\f1BÕ\u0004R`Æ\u009aTUH";
                                    int var3 = "\u0004\u0092»Õ\f1BÕ\u0004R`Æ\u009aTUH".length();
                                    int var0 = 0;

                                    do {
                                       int var49 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var49, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var49 = var1++;
                                       var75 = (
                                             ((long)var5[0] & 255L) << 56
                                                | ((long)var5[1] & 255L) << 48
                                                | ((long)var5[2] & 255L) << 40
                                                | ((long)var5[3] & 255L) << 32
                                                | ((long)var5[4] & 255L) << 24
                                                | ((long)var5[5] & 255L) << 16
                                                | ((long)var5[6] & 255L) << 8
                                                | (long)var5[7] & 255L
                                          )
                                          ^ var19;
                                       byte var73 = -1;
                                       var4[var49] = var75;
                                    } while (var0 < var3);

                                    i = var4;
                                    k = new Long[2];
                                    J = E(var21, false);
                                    l = E(var21, true);
                                    H = K(var23, false);
                                    A = K(var23, true);
                                    B = new double[9];
                                    U = new float[9];
                                    a = new float[9];
                                    break label53;
                                    
                                 }
                                 break;
                              default:
                                 var29[var42] = var75;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "\u0099\u0014H\u0095\u0090Öw\u0084\u000fh\u009cÈÇr¹\u0091";
                                 var9 = "\u0099\u0014H\u0095\u0090Öw\u0084\u000fh\u009cÈÇr¹\u0091".length();
                                 var6 = 0;
                           }

                           int var44 = var6;
                           var6 += 8;
                           var11 = var8.substring(var44, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var29 = var10;
                           var42 = var7++;
                           var59 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var71 = 0;
                        }
                     }
                  
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 4723) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 30;
            case 1 -> 64;
            case 2 -> 43;
            case 3 -> 74;
            case 4 -> 10;
            case 5 -> 247;
            case 6 -> 215;
            case 7 -> 26;
            case 8 -> 63;
            case 9 -> 234;
            case 10 -> 155;
            case 11 -> 240;
            case 12 -> 99;
            case 13 -> 221;
            case 14 -> 78;
            case 15 -> 193;
            case 16 -> 232;
            case 17 -> 52;
            case 18 -> 32;
            case 19 -> 157;
            case 20 -> 106;
            case 21 -> 243;
            case 22 -> 67;
            case 23 -> 239;
            case 24 -> 16;
            case 25 -> 250;
            case 26 -> 142;
            case 27 -> 113;
            case 28 -> 109;
            case 29 -> 87;
            case 30 -> 207;
            case 31 -> 190;
            case 32 -> 19;
            case 33 -> 71;
            case 34 -> 226;
            case 35 -> 252;
            case 36 -> 105;
            case 37 -> 124;
            case 38 -> 154;
            case 39 -> 197;
            case 40 -> 172;
            case 41 -> 146;
            case 42 -> 152;
            case 43 -> 31;
            case 44 -> 77;
            case 45 -> 104;
            case 46 -> 108;
            case 47 -> 245;
            case 48 -> 141;
            case 49 -> 212;
            case 50 -> 103;
            case 51 -> 195;
            case 52 -> 176;
            case 53 -> 85;
            case 54 -> 49;
            case 55 -> 174;
            case 56 -> 40;
            case 57 -> 88;
            case 58 -> 112;
            case 59 -> 130;
            case 60 -> 233;
            case 61 -> 125;
            case 62 -> 123;
            case 63 -> 117;
            case 64 -> 38;
            case 65 -> 235;
            case 66 -> 253;
            case 67 -> 218;
            case 68 -> 127;
            case 69 -> 158;
            case 70 -> 129;
            case 71 -> 84;
            case 72 -> 219;
            case 73 -> 51;
            case 74 -> 102;
            case 75 -> 227;
            case 76 -> 118;
            case 77 -> 136;
            case 78 -> 44;
            case 79 -> 25;
            case 80 -> 110;
            case 81 -> 209;
            case 82 -> 14;
            case 83 -> 114;
            case 84 -> 9;
            case 85 -> 60;
            case 86 -> 185;
            case 87 -> 107;
            case 88 -> 194;
            case 89 -> 148;
            case 90 -> 35;
            case 91 -> 69;
            case 92 -> 23;
            case 93 -> 0;
            case 94 -> 54;
            case 95 -> 34;
            case 96 -> 70;
            case 97 -> 143;
            case 98 -> 17;
            case 99 -> 213;
            case 100 -> 92;
            case 101 -> 163;
            case 102 -> 156;
            case 103 -> 76;
            case 104 -> 167;
            case 105 -> 47;
            case 106 -> 56;
            case 107 -> 162;
            case 108 -> 73;
            case 109 -> 150;
            case 110 -> 244;
            case 111 -> 100;
            case 112 -> 79;
            case 113 -> 178;
            case 114 -> 139;
            case 115 -> 171;
            case 116 -> 133;
            case 117 -> 11;
            case 118 -> 248;
            case 119 -> 62;
            case 120 -> 115;
            case 121 -> 128;
            case 122 -> 181;
            case 123 -> 202;
            case 124 -> 182;
            case 125 -> 236;
            case 126 -> 95;
            case 127 -> 57;
            case 128 -> 94;
            case 129 -> 66;
            case 130 -> 6;
            case 131 -> 222;
            case 132 -> 254;
            case 133 -> 198;
            case 134 -> 24;
            case 135 -> 196;
            case 136 -> 170;
            case 137 -> 96;
            case 138 -> 189;
            case 139 -> 192;
            case 140 -> 210;
            case 141 -> 126;
            case 142 -> 205;
            case 143 -> 159;
            case 144 -> 238;
            case 145 -> 179;
            case 146 -> 173;
            case 147 -> 81;
            case 148 -> 140;
            case 149 -> 175;
            case 150 -> 65;
            case 151 -> 3;
            case 152 -> 116;
            case 153 -> 80;
            case 154 -> 97;
            case 155 -> 83;
            case 156 -> 89;
            case 157 -> 55;
            case 158 -> 246;
            case 159 -> 37;
            case 160 -> 61;
            case 161 -> 134;
            case 162 -> 82;
            case 163 -> 217;
            case 164 -> 28;
            case 165 -> 75;
            case 166 -> 224;
            case 167 -> 214;
            case 168 -> 151;
            case 169 -> 228;
            case 170 -> 186;
            case 171 -> 7;
            case 172 -> 21;
            case 173 -> 13;
            case 174 -> 183;
            case 175 -> 242;
            case 176 -> 208;
            case 177 -> 29;
            case 178 -> 147;
            case 179 -> 241;
            case 180 -> 131;
            case 181 -> 161;
            case 182 -> 48;
            case 183 -> 8;
            case 184 -> 93;
            case 185 -> 229;
            case 186 -> 249;
            case 187 -> 1;
            case 188 -> 144;
            case 189 -> 12;
            case 190 -> 225;
            case 191 -> 138;
            case 192 -> 160;
            case 193 -> 180;
            case 194 -> 18;
            case 195 -> 121;
            case 196 -> 220;
            case 197 -> 2;
            case 198 -> 111;
            case 199 -> 137;
            case 200 -> 203;
            case 201 -> 36;
            case 202 -> 122;
            case 203 -> 27;
            case 204 -> 90;
            case 205 -> 4;
            case 206 -> 46;
            case 207 -> 168;
            case 208 -> 42;
            case 209 -> 251;
            case 210 -> 184;
            case 211 -> 22;
            case 212 -> 223;
            case 213 -> 135;
            case 214 -> 20;
            case 215 -> 166;
            case 216 -> 86;
            case 217 -> 188;
            case 218 -> 211;
            case 219 -> 58;
            case 220 -> 169;
            case 221 -> 68;
            case 222 -> 230;
            case 223 -> 149;
            case 224 -> 164;
            case 225 -> 187;
            case 226 -> 145;
            case 227 -> 119;
            case 228 -> 98;
            case 229 -> 200;
            case 230 -> 101;
            case 231 -> 132;
            case 232 -> 72;
            case 233 -> 120;
            case 234 -> 153;
            case 235 -> 199;
            case 236 -> 91;
            case 237 -> 53;
            case 238 -> 50;
            case 239 -> 59;
            case 240 -> 5;
            case 241 -> 33;
            case 242 -> 237;
            case 243 -> 231;
            case 244 -> 216;
            case 245 -> 201;
            case 246 -> 39;
            case 247 -> 45;
            case 248 -> 191;
            case 249 -> 165;
            case 250 -> 177;
            case 251 -> 41;
            case 252 -> 255;
            case 253 -> 204;
            case 254 -> 15;
            default -> 206;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23904;
      if (g[var3] == null) {
         g[var3] = (int)(d[var3] ^ var1);
      }

      return g[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24415) & 32767;
      if (k[var3] == null) {
         k[var3] = i[var3] ^ var1;
      }

      return k[var3];
   }
}
