package dev.purxiy.features.wings;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.gfx.GfxHelper_L;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_12081;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class WingsPipeline {
   private static final int a;
   private static final int f;
   private static final int D;
   public static final float H = 32.5F;
   private static final RenderPipeline U;
   @Nullable
   private static class_6367 k;
   @Nullable
   private static GpuBuffer F;
   @Nullable
   private static GpuBuffer C;
   @Nullable
   private static ByteBuffer v;
   @Nullable
   private static ByteBuffer q;
   @Nullable
   private static String s;
   private static final Matrix4f B;
   private static final Matrix4f x;
   private static final Matrix4f N;
   private static final Matrix4f l;
   private static final Matrix4f A;
   private static final Vector3f Z;
   private static final Vector3f c;
   private static final float[] y;
   private static final String[] b;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] g;
   private static final long h;

   private WingsPipeline() {
   }

   public static boolean draw(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      class_8685 var1,
      WingsPipeline.u var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      long var12 = 83148062834007L;
      long var10001 = var12 ^ 41743396478983L;
      int var14 = (int)((var12 ^ 41743396478983L) >>> 32);
      int var15 = (int)((var12 ^ 41743396478983L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var12 ^ 80463520934631L;
      int var19 = (int)((var12 ^ 51384872449472L) >>> 32);
      long var20 = (var12 ^ 51384872449472L) << 32 >>> 32;
      var10001 = var12 ^ 63395934246237L;
      int var22 = (int)((var12 ^ 63395934246237L) >>> 32);
      int var23 = (int)((var12 ^ 63395934246237L) << 32 >>> 48);
      int var24 = (int)(var10001 << 48 >>> 48);
      if (!(var5 <= 1.0F) && !(var6 <= 1.0F) && !(var7 <= 0.0F) && !(var0.alpha() <= 0.004F)) {
         GpuTextureView var25 = dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var1.comp_1626().comp_3627());
         if (var25 == null) {
            return false;
         } else {
            class_12081 var26 = var1.comp_1627();
            GpuTextureView var27 = var26 == null ? null : dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var26.comp_3627());

            try {
               GpuDevice var28 = RenderSystem.getDevice();
               if (!var28.precompilePipeline(U).isValid()) {
                  return false;
               } else {
                  float var29 = (float)Math.hypot((double)var0.transform().m00(), (double)var0.transform().m01());
                  float var30 = (float)Math.hypot((double)var0.transform().m10(), (double)var0.transform().m11());
                  float var31 = (float)Math.min(4096, var28.getMaxTextureSize());
                  float var32 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var29, var30)), Math.min(var31 / var5, var31 / var6));
                  int var33 = Math.max(1, Math.round(var5 * var32));
                  int var34 = Math.max(1, Math.round(var6 * var32));
                  b(var33, var34, var22, var23, var24);
                  ByteBuffer var35 = v;
                  var35.clear();
                  int var36 = m(
                     var35, var2, var1.comp_1629() == class_7920.field_41122, var14, dev.purxiy.loader.fabric.bridge.MixinListener_P.layers(var1), (short)var15, (short)var16
                  );
                  int var37 = var27 != null ? S(var17, var35, var2) : 0;
                  var35.flip();
                  CommandEncoder var38 = var28.createCommandEncoder();
                  var38.writeToBuffer(F.slice(0L, (long)var35.remaining()), var35);
                  k(var5, var6, var7, var8);
                  float var39 = var9 >= 0.999F ? 1000.0F : -3.0F + var9 * 38.5F;
                  int var40 = dev.purxiy.ui.theme.ThemeUniforms.tint(-4357889);
                  Std140Builder var41 = Std140Builder.intoBuffer(q.clear())
                     .putMat4f(N)
                     .putMat4f(x)
                     .putVec4(var39, 3.2F, var11, var10)
                     .putVec4(
                        0.74F * (float)dev.purxiy.gfx.GfxHelper_L.red(var40) / 189.0F,
                        0.5F * (float)dev.purxiy.gfx.GfxHelper_L.green(var40) / 128.0F,
                        1.0F * (float)dev.purxiy.gfx.GfxHelper_L.blue(var40) / 255.0F,
                        0.5F
                     );
                  var38.writeToBuffer(C.slice(), var41.get());
                  GpuBuffer var42 = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
                  class_12137 var43 = dev.purxiy.loader.fabric.bridge.MixinListener_P.pixels();
                  RenderPass var44 = var38.createRenderPass(() -> {
                     long var3x = (long)var19 << 32 | var20 << 32 >>> 32;
                     return a(-1817285550 + -24691, -1817285550 + -20780, (int)var3x);
                  }, k.method_71639(), OptionalInt.of(0), k.method_71640(), OptionalDouble.of(1.0));

                  try {
                     var44.setPipeline(U);
                     int var53 = 1790940480 + 10460;
                     int var59 = -1790940480 + -9613;
                     int var65 = (int)var12;
                     var44.setUniform("ProfileAvatar", C);
                     int var54 = 1790940480 + 10450;
                     var59 = -1790940480 + -7935;
                     var65 = (int)var12;
                     var44.setUniform("PurxiyTheme", var42);
                     var44.setVertexBuffer(0, F);
                     int var55 = 1790940480 + 10449;
                     var59 = 1790940480 + 11043;
                     var65 = (int)var12;
                     var44.bindTexture("Sampler0", var25, var43);
                     var44.draw(0, var36);
                     int var56 = 1790940480 + 9958;
                     var59 = (int)var12;
                     WingsDrawn.metric("drawn");
                     if (var37 > 0) {
                        int var57 = 1790940480 + 10455;
                        var59 = -1790940480 + -3194;
                        var65 = (int)var12;
                        var44.bindTexture("Sampler0", var27, dev.purxiy.loader.fabric.bridge.MixinListener_P.capeSampler(var1));
                        var44.draw(var36, var37);
                        int var58 = -1790940480 + -20171;
                        var59 = (int)var12;
                        WingsDrawn.metric("drawn");
                     }
                  } catch (Throwable var48) {
                     if (var44 != null) {
                        try {
                           var44.close();
                        } catch (Throwable var47) {
                           var48.addSuppressed(var47);
                        }
                     }

                     throw var48;
                  }

                  if (var44 != null) {
                     var44.close();
                  }

                  var0.image(
                     k.method_71639(),
                     RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                     true,
                     var3,
                     var4,
                     var5,
                     var6,
                     0.0F,
                     1.0F,
                     1.0F,
                     0.0F,
                     0.0F,
                     -1
                  );
                  s = null;
                  return true;
               }
            } catch (RuntimeException var49) {
               if (!var49.toString().equals(s)) {
                  int var52 = 1790940480 + 10454;
                  RenderBridge.LOGGER.error("Purxiy profile avatar could not render", var49);
               }

               s = var49.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static void k(float var0, float var1, float var2, float var3) {
      float var4 = (float)Math.toRadians(16.0);
      float var5 = var1 / var2;
      float var6 = var5 / (2.0F * (float)Math.tan((double)(var4 / 2.0F)));
      float var7 = (var1 / 2.0F - var3) / var2;
      float var8 = (float)Math.toRadians(7.0);
      B.setPerspective(var4, var0 / var1, Math.max(1.0F, var6 - 60.0F), var6 + 60.0F);
      x.setLookAt(0.0F, var7 + var6 * (float)Math.sin((double)var8), var6 * (float)Math.cos((double)var8), 0.0F, var7, 0.0F, 0.0F, 1.0F, 0.0F);
      B.mul(x, N);
   }

   private static int m(ByteBuffer var0, WingsPipeline.u var1, boolean var2, @Nullable int var3, dev.purxiy.loader.fabric.bridge.MixinListener_P.e var4, short var5, short var6) {
      boolean var80 = false;
      long var7;
      long var11;
      long var13;
      byte var27;
      float var30;
      float var31;
      float var32;
      float var33;
      int var34;
      byte var78;
      label161: {
         label164: {
            var7 = (long)var3 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
            long var9 = var7 ^ 25827732830078L;
            var11 = var7 ^ 51532467507184L;
            var13 = var7 ^ 137629239768502L;
            float var28 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
            l.identity().translate(0.0F, 24.0F * var28 + var1.H, 0.0F).rotateY(var1.a).scale(var28, -var28, -var28);
            float var29 = var1.L * 20.0F;
            var30 = (float)Math.cos((double)(var29 * 0.09F)) * 0.05F + 0.05F;
            var31 = (float)Math.sin((double)(var29 * 0.067F)) * 0.05F;
            var27 = 0;
            var32 = A(var1.S, var9);
            var33 = 2.55F + 0.32F * (float)Math.sin((double)(var1.L * 9.5F));
            var34 = 0;
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10000 = var4;
            if (var27 == 0) {
               if (var4 == null) {
                  break label164;
               }

               var10000 = var4;
            }

            var78 = ((var10000.fullModel()) ? (byte)1 : (byte)0);
            if (var27 != 0) {
               break label161;
            }

            if (var78 != 0) {
               var78 = 0;
               break label161;
            }
         }

         var78 = 1;
      }

      byte var35;
      float[][] var36;
      label149: {
         label165: {
            var35 = (byte)var78;
            var36 = var35 != 0 ? dev.purxiy.loader.fabric.bridge.MixinListener_P.PIVOT : var4.pivots();
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var79 = var4;
            if (var27 == 0) {
               if (var4 == null) {
                  break label165;
               }

               var79 = var4;
            }

            var80 = var79.rigidHead();
            if (var27 != 0) {
               break label149;
            }

            if (var80) {
               var80 = true;
               break label149;
            }
         }

         var80 = false;
      }

      ByteBuffer var10001;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10002;
      byte var10003;
      label166: {
         boolean var37 = var80;
         l(var36[0][0], var36[0][1], var36[0][2], var37 ? 0.0F : var1.d, var37 ? 0.0F : var1.R, 0.0F);
         var78 = var27;
         if (var6 >= 0) {
            if (var27 == 0) {
               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(A, 0);
               var78 = var35;
               if (var3 >= 0) {
                  if (var35 != 0) {
                     var34 += s(var0, -4.0F, -8.0F, -4.0F, 8.0F, var13, 8.0F, 8.0F, 0, 0, 0.0F, 64.0F, 64.0F, 0);
                  }

                  var78 = (byte)(var34);
               }

               var10001 = var0;
               var10002 = var4;
               var10003 = 0;
               if (var27 != 0) {
                  break label166;
               }

               int var10010 = a(5867, 5879387997323187098L ^ var7);
               float var15 = 0.5F;
               byte var16 = 0;
               int var17 = var10010;
               float var18 = 8.0F;
               float var19 = 8.0F;
               float var20 = 8.0F;
               float var21 = -4.0F;
               float var22 = -8.0F;
               float var23 = -4.0F;
               byte var24 = 0;
               var34 = var78 + c(var11, var0, var4, var24, var23, var22, var21, var20, var19, var18, var17, var16, var15);
               l(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(A, 1);
            }

            var78 = var35;
         }

         if (var6 > 0) {
            if (var78 != 0) {
               var34 += s(
                  var0,
                  -4.0F,
                  0.0F,
                  -2.0F,
                  8.0F,
                  var13,
                  12.0F,
                  4.0F,
                  a(10267, 9023047735314541932L ^ var7),
                  a(31642, 4466687795419201251L ^ var7),
                  0.0F,
                  64.0F,
                  64.0F,
                  0
               );
            }

            var78 = (byte)(var34);
         }

         var10001 = var0;
         var10002 = var4;
         var10003 = 1;
      }

      int var91 = a(31642, 4466687795419201251L ^ var7);
      int var10011 = a(4829, 321171673668900776L ^ var7);
      float var39 = 0.25F;
      int var41 = var10011;
      int var43 = var91;
      float var45 = 4.0F;
      float var47 = 12.0F;
      float var49 = 8.0F;
      float var52 = -2.0F;
      float var55 = 0.0F;
      float var58 = -4.0F;
      byte var63 = var10003;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var25 = var10002;
      ByteBuffer var26 = var10001;
      var34 = var78 + c(var11, var26, var25, var63, var58, var55, var52, var49, var47, var45, var43, var41, var39);
      float var38 = var2 ? 3.0F : 4.0F;
      l(var36[2][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var36[2][1], var36[2][2], i(var31, -0.25F, var32), 0.0F, i(var30, var33, var32));
      var78 = var35;
      if (var27 == 0) {
         if (var35 != 0) {
            var34 += s(
               var0,
               var2 ? -2.0F : -3.0F,
               -2.0F,
               -2.0F,
               var38,
               var13,
               12.0F,
               4.0F,
               a(13822, 1753353826068983952L ^ var7),
               a(31642, 4466687795419201251L ^ var7),
               0.0F,
               64.0F,
               64.0F,
               0
            );
         }

         var78 = (byte)(var34);
      }

      label124: {
         label168: {
            var10001 = var0;
            var10002 = var4;
            var10003 = 2;
            float var10004 = var2 ? -2.0F : -3.0F;
            float var10005 = -2.0F;
            float var10006 = -2.0F;
            float var10007 = var38;
            if (var3 > 0) {
               float var10008 = 12.0F;
               float var10009 = 4.0F;
               if (var27 == 0) {
                  var91 = a(13822, 1753353826068983952L ^ var7);
                  var10011 = a(4829, 321171673668900776L ^ var7);
                  var39 = 0.25F;
                  var41 = var10011;
                  var43 = var91;
                  var45 = 4.0F;
                  var47 = 12.0F;
                  var49 = var38;
                  var52 = -2.0F;
                  var55 = -2.0F;
                  var58 = var10004;
                  var63 = 2;
                  if (var3 >= 0) {
                     var34 = var78 + c(var11, var0, var4, var63, var58, var55, var52, var38, var47, var45, var43, var41, var39);
                     l(var36[3][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var36[3][1], var36[3][2], -var31, 0.0F, -var30);
                     if (var35 != 0) {
                        var34 += s(
                           var0,
                           -1.0F,
                           -2.0F,
                           -2.0F,
                           var38,
                           var13,
                           12.0F,
                           4.0F,
                           a(4829, 321171673668900776L ^ var7),
                           a(15000, 5237710003918209003L ^ var7),
                           0.0F,
                           64.0F,
                           64.0F,
                           0
                        );
                     }

                     var78 = (byte)(var34);
                     var10001 = var0;
                     var10002 = var4;
                  }

                  var10003 = var27;
                  if (var3 < 0) {
                     break label124;
                  }

                  if (var27 != 0) {
                     break label168;
                  }

                  var10003 = 3;
                  var10004 = -1.0F;
                  var10005 = -2.0F;
                  var10006 = -2.0F;
                  var10007 = var38;
                  var10008 = 12.0F;
                  var10009 = 4.0F;
               }

               var91 = a(22156, 2656015141931422716L ^ var7);
               var10011 = a(22156, 2656015141931422716L ^ var7);
               var39 = 0.25F;
               var41 = var10011;
               var43 = var91;
               var45 = var10009;
               var47 = var10008;
            }

            var49 = var10007;
            var52 = var10006;
            var55 = var10005;
            var58 = var10004;
            var63 = var10003;
            var25 = var10002;
            var26 = var10001;
            var78 += c(var11, var26, var25, var63, var58, var55, var52, var49, var47, var45, var43, var41, var39);
            if (var3 >= 0) {
               var34 = var78;
               l(var36[4][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), var36[4][1], var36[4][2], 0.0F, 0.0F, 0.0F);
               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(A, 4);
               if (var35 != 0) {
                  var34 += s(var0, -2.0F, 0.0F, -2.0F, 4.0F, var13, 12.0F, 4.0F, 0, a(31642, 4466687795419201251L ^ var7), 0.0F, 64.0F, 64.0F, 0);
               }

               var78 = (byte)(var34);
            }

            var10001 = var0;
            var10002 = var4;
         }

         var10003 = 4;
      }

      float var87 = -2.0F;
      if (var3 > 0) {
         float var88 = 0.0F;
         float var89 = -2.0F;
         float var90 = 4.0F;
         if (var27 == 0) {
            var10011 = a(4829, 321171673668900776L ^ var7);
            var39 = 0.25F;
            var41 = var10011;
            byte var44 = 0;
            var45 = 4.0F;
            var47 = 12.0F;
            var49 = 4.0F;
            var52 = -2.0F;
            var55 = 0.0F;
            var58 = -2.0F;
            if (var3 >= 0) {
               var63 = var10003;
               var25 = var10002;
               var26 = var10001;
               var34 = var78 + c(var11, var26, var25, var63, var58, var55, var52, var49, var47, var45, var44, var41, var39);
               l(var36[5][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), var36[5][1], var36[5][2], 0.0F, 0.0F, 0.0F);
               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(A, 5);
               if (var35 != 0) {
                  var34 += s(
                     var0,
                     -2.0F,
                     0.0F,
                     -2.0F,
                     4.0F,
                     var13,
                     12.0F,
                     4.0F,
                     a(31642, 4466687795419201251L ^ var7),
                     a(22156, 2656015141931422716L ^ var7),
                     0.0F,
                     64.0F,
                     64.0F,
                     0
                  );
               }

               var78 = (byte)(var34);
               var10001 = var0;
               var10002 = var4;
               var10003 = 5;
            }

            var87 = -2.0F;
            var88 = 0.0F;
            var89 = -2.0F;
            var90 = 4.0F;
         }

         var10011 = a(22156, 2656015141931422716L ^ var7);
         var39 = 0.25F;
         var41 = var10011;
         var43 = 0;
         var45 = 4.0F;
         var47 = 12.0F;
         var49 = var90;
         var52 = var89;
         var55 = var88;
      }

      var58 = var87;
      var63 = var10003;
      var25 = var10002;
      var26 = var10001;
      return var78 + c(var11, var26, var25, var63, var58, var55, var52, var49, var47, var45, var43, var41, var39);
   }

   private static int c(
      long var0,
      @Nullable ByteBuffer var2,
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13
   ) {
      long var14 = var0 ^ 92299310266950L;
      return var3 == null
         ? s(var2, var5, var6, var7, var8, var14, var9, var10, var11, var12, var13, 64.0F, 64.0F, 1)
         : dev.purxiy.loader.fabric.bridge.MixinListener_P.triangles(var2, var3, var4, A);
   }

   private static int S(long var0, ByteBuffer var2, WingsPipeline.u var3) {
      long var4 = var0 ^ 19744874233686L;
      A.set(l);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(A, 1);
      A.translate(0.0F, 0.0F, 2.0F).rotateX((float)Math.toRadians((double)var3.N)).rotateY((float) Math.PI);
      return s(var2, -5.0F, 0.0F, -1.0F, 10.0F, var4, 16.0F, 1.0F, 0, 0, 0.0F, 64.0F, 32.0F, 0);
   }

   private static void l(float var0, float var1, float var2, float var3, float var4, float var5) {
      A.set(l).translate(var0, var1, var2).rotateZYX(var5, var4, var3);
   }

   private static int s(
      ByteBuffer var0,
      float var1,
      float var2,
      float var3,
      float var4,
      long var5,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      int var14
   ) {
      long var15 = var5 ^ 84936891094956L;
      float var17 = var1 - var11;
      float var18 = var2 - var11;
      float var19 = var3 - var11;
      float var20 = var1 + var4 + var11;
      float var21 = var2 + var7 + var11;
      float var22 = var3 + var8 + var11;
      float[] var23 = y;
      O(var23, 0, var17, var18, var19);
      O(var23, 1, var20, var18, var19);
      O(var23, 2, var20, var21, var19);
      O(var23, 3, var17, var21, var19);
      O(var23, 4, var17, var18, var22);
      O(var23, 5, var20, var18, var22);
      short var10001 = 26534;
      long var10002 = 7759909355946301308L ^ var5;
      O(var23, 6, var20, var21, var22);
      var10001 = 3080;
      var10002 = 9084833046018243784L ^ var5;
      O(var23, 7, var17, var21, var22);
      float var24 = (float)var9;
      float var25 = (float)var9 + var8;
      float var26 = (float)var9 + var8 + var4;
      float var27 = (float)var9 + var8 + var4 + var4;
      float var28 = (float)var9 + var8 + var4 + var8;
      float var29 = (float)var9 + var8 + var4 + var8 + var4;
      float var30 = (float)var10;
      float var31 = (float)var10 + var8;
      float var32 = (float)var10 + var8 + var7;
      int var33 = 0;
      var33 += I(var0, 5, 4, 0, 1, var25, var30, var26, var31, 0.0F, var15, -1.0F, 0.0F, var12, var13, var14);
      short var10004 = 21840;
      long var10005 = 7432617527146374556L ^ var5;
      short var43 = 26534;
      long var10006 = 7759909355946301308L ^ var5;
      var33 += I(var0, 2, 3, 7, 6, var26, var31, var27, var30, 0.0F, var15, 1.0F, 0.0F, var12, var13, var14);
      var10004 = 21840;
      var10005 = 7432617527146374556L ^ var5;
      var33 += I(var0, 0, 4, 7, 3, var24, var31, var25, var32, -1.0F, var15, 0.0F, 0.0F, var12, var13, var14);
      var33 += I(var0, 1, 0, 3, 2, var25, var31, var26, var32, 0.0F, var15, 0.0F, -1.0F, var12, var13, var14);
      short var45 = 26534;
      var10006 = 7759909355946301308L ^ var5;
      var33 += I(var0, 5, 1, 2, 6, var26, var31, var28, var32, 1.0F, var15, 0.0F, 0.0F, var12, var13, var14);
      var10004 = 26534;
      var10005 = 7759909355946301308L ^ var5;
      short var47 = 21840;
      var10006 = 7432617527146374556L ^ var5;
      return var33 + I(var0, 4, 5, 6, 7, var28, var31, var29, var32, 0.0F, var15, 0.0F, 1.0F, var12, var13, var14);
   }

   private static int I(
      ByteBuffer var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      long var10,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16
   ) {
      long var10001 = var10 ^ 79876305398522L;
      int var17 = (int)((var10 ^ 79876305398522L) >>> 32);
      int var18 = (int)((var10 ^ 79876305398522L) << 32 >>> 48);
      int var19 = (int)(var10001 << 48 >>> 48);
      A.transformDirection(c.set(var9, var12, var13)).normalize();
      Y(var17, var0, var1, (short)var18, var7 / var14, var6 / var15, var16, var19);
      Y(var17, var0, var2, (short)var18, var5 / var14, var6 / var15, var16, var19);
      Y(var17, var0, var3, (short)var18, var5 / var14, var8 / var15, var16, var19);
      Y(var17, var0, var1, (short)var18, var7 / var14, var6 / var15, var16, var19);
      Y(var17, var0, var3, (short)var18, var5 / var14, var8 / var15, var16, var19);
      Y(var17, var0, var4, (short)var18, var7 / var14, var8 / var15, var16, var19);
      short var10000 = 6158;
      var10001 = 232024224673103724L ^ var10;
      return 6;
   }

   private static void Y(int var0, ByteBuffer var1, int var2, short var3, float var4, float var5, int var6, int var7) {
      ByteBuffer var10000;
      int var10001;
      long var8 = (long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var7 << 48 >>> 48;
      A.transformPosition(Z.set(y[var2 * 3], y[var2 * 3 + 1], y[var2 * 3 + 2]));
      boolean var10 = false;
      var1.putFloat(Z.x).putFloat(Z.y).putFloat(Z.z);
      var1.putFloat(var4).putFloat(var5);
      var10000 = var1;
      var10001 = -1;
      label17:
      if (!var10) {
         var10000 = var1.put((byte)-1).put((byte)-1);
         short var11 = -1;
         if (var3 >= 0) {
            var10000 = var10000.put((byte)-1);
            if (var6 == 0) {
               var10001 = 0;
               break label17;
            }

            var11 = 5660;
         }

         var10001 = a(var11, 5182221518008015751L ^ var8);
      }

      var10000.put((byte)var10001);
      var1.put((byte)Math.round(c.x * 127.0F)).put((byte)Math.round(c.y * 127.0F)).put((byte)Math.round(c.z * 127.0F)).put((byte)0);
   }

   private static void O(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1 * 3] = var2;
      var0[var1 * 3 + 1] = var3;
      var0[var1 * 3 + 2] = var4;
   }

   private static void b(int var0, int var1, int var2, int var3, int var4) {
      byte var16 = 0;
      int var0x = 0;
      int var1x = 0;
      long var5;
      int var7;
      int var8;
      int var9;
      long var10;
      byte var12;
      GpuDevice var13;
      label58: {
         var5 = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
         long var10001 = var5 ^ 75067234091199L;
         var7 = (int)((var5 ^ 75067234091199L) >>> 48);
         var8 = (int)((var5 ^ 75067234091199L) << 16 >>> 48);
         var9 = (int)(var10001 << 32 >>> 32);
         var10 = var5 ^ 127894924002190L;
         var13 = RenderSystem.getDevice();
         var12 = 0;
         class_6367 var10000 = k;
         if (var12 == 0) {
            if (k == null) {
               k = new class_6367(a(-291761820 + -26139, 291761820 + 10396, (int)var5), var0, var1, true);
               if (var12 == 0) {
                  break label58;
               }
            }

            var10000 = k;
         }

         label48: {
            label47:
            if (var12 == 0) {
               if (var10000.field_1482 == var0) {
                  var10000 = k;
                  var16 = var12;
                  if (var4 <= 0) {
                     break label48;
                  }

                  if (var12 != 0) {
                     break label47;
                  }

                  if (k.field_1481 == var1) {
                     break label58;
                  }
               }

               var10000 = k;
            }

            var16 = (byte)(var0);
         }

         var10000.method_1234(var16, var1);
      }

      label35: {
         GpuBuffer var14 = C;
         if (var12 == 0) {
            if (C != null) {
               break label35;
            }

            var14 = var13.createBuffer(RenderBridge.label(() -> {
               long var3x = (long)var0x << 48 | (long)var1x << 48 >>> 16 | (long)var9 << 32 >>> 32;
               return a(491381430 - (char)-18747, 491381430 - (char)-15803, (int)var3x);
            }), a(32748, 8408817873650552770L ^ var5), h);
         }

         C = var14;
         q = MemoryUtil.memAlloc(a(31829, 6185050108958903409L ^ var5));
      }

      ByteBuffer var15 = v;
      if (var12 == 0) {
         if (v != null) {
            return;
         }

         var15 = MemoryUtil.memAlloc(a(26019, 6048960632936306059L ^ var5) * a);
      }

      v = var15;
      F = var13.createBuffer(
         RenderBridge.label(() -> a(890751720 + 24033, 890751720 + 17406, (int)var10)),
         a(8128, 5781719617742827495L ^ var5),
         (long)(a(21064, 4659321358849024621L ^ var5) * a)
      );
   }

   private static float A(float var0, long var1) {
      boolean var3 = false;
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float i(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static void close() {
      int var2 = 0;

      try {
         if (U != null) {
            MixinPipeline.release(U);
         }
      } catch (Exception var67) {
         var2++;
      } finally {
         ;
      }

      try {
         if (F != null) {
            F.close();
         }
      } catch (Exception var65) {
         var2++;
      } finally {
         F = null;
      }

      try {
         if (C != null) {
            C.close();
         }
      } catch (Exception var63) {
         var2++;
      } finally {
         C = null;
      }

      try {
         if (v != null) {
            MemoryUtil.memFree(v);
         }
      } catch (Exception var61) {
         var2++;
      } finally {
         v = null;
      }

      try {
         if (q != null) {
            MemoryUtil.memFree(q);
         }
      } catch (Exception var59) {
         var2++;
      } finally {
         q = null;
      }

      if (k != null) {
         k.method_1238();
         k = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("Wardrobe avatar cleanup failed");
      }
   }
   static {
      long var13 = 139383603710840L;
      String[] var11 = new String[17];
      int var9 = 0;
      String var8 = "\u0095\u0015fÇm68=& M¼RÏ\u0091\u009b\u0016lS\u008f\u008câ¶\u009f7!\u0092å«2\u001aP\u0088(òo\u0099i1zÜÊ\u000f\rN.Ó\u0017ËØ÷bá9µ\u0004s¹\u008e+^\u0088\u000fyßß4\u0002LnH\u0015`V¤1Ìýû\u009b`â\u000eºÒp\u0099ïá\u0089ýÈ1\u001cBÿà\u0004D[êOBxJéZ\u001a\u0088¢Ã ¹ý¹Ð!ß\u001eÞ¤u\u000b·V^1\u0093ýd\u0083~ø;\b OÀ\u008c¹_¢\u0010\u00130pû±aZ\u0092XA`¶ ½ªw0¢rÑ\u0015v\u0091fÉ\u0094âðx\u0001\u009e\"5W\u0081)Ñ÷N?0i\u000b1×\u008e\u0001\u0089û'C\u0016à6\u0005\u0000â\tO\u000f\r¼n\"Ï¢êsÿ\u0098w\u0087Ï\u00ad\r¤d!\u008eÂÂ\u007fú\u0019×·Û«\u001a©+\u009d\u009eë\b\u001f%ü5\u009d@ /×\u0004(ôÄg\u0016\u0083Ú±°\u009a\u0013\u0099ÜÎ$ÇèF\u000eÛªåy×\u0081:U\u000bÞä";
      int var10 = "\u0095\u0015fÇm68=& M¼RÏ\u0091\u009b\u0016lS\u008f\u008câ¶\u009f7!\u0092å«2\u001aP\u0088(òo\u0099i1zÜÊ\u000f\rN.Ó\u0017ËØ÷bá9µ\u0004s¹\u008e+^\u0088\u000fyßß4\u0002LnH\u0015`V¤1Ìýû\u009b`â\u000eºÒp\u0099ïá\u0089ýÈ1\u001cBÿà\u0004D[êOBxJéZ\u001a\u0088¢Ã ¹ý¹Ð!ß\u001eÞ¤u\u000b·V^1\u0093ýd\u0083~ø;\b OÀ\u008c¹_¢\u0010\u00130pû±aZ\u0092XA`¶ ½ªw0¢rÑ\u0015v\u0091fÉ\u0094âðx\u0001\u009e\"5W\u0081)Ñ÷N?0i\u000b1×\u008e\u0001\u0089û'C\u0016à6\u0005\u0000â\tO\u000f\r¼n\"Ï¢êsÿ\u0098w\u0087Ï\u00ad\r¤d!\u008eÂÂ\u007fú\u0019×·Û«\u001a©+\u009d\u009eë\b\u001f%ü5\u009d@ /×\u0004(ôÄg\u0016\u0083Ú±°\u009a\u0013\u0099ÜÎ$ÇèF\u000eÛªåy×\u0081:U\u000bÞä"
         .length();
      char var7 = '\b';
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
                     case 0 -> 77;
                     case 1 -> 41;
                     case 2 -> 41;
                     case 3 -> 125;
                     case 4 -> 40;
                     case 5 -> 122;
                     default -> 3;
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
                     b = var11;
                     d = new String[17];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "\u00ad:\u0087;VÞº³íãÞ7.Ã\u008c½Nä:+ÎÈï£\u0083äÖ\u0084Ð%\u0015Ë\u0006ë Ç¾ç\u008bX\u0084\u0087\u009c\u0012àIhÛ»<ºÎ%ÕF\u0005¾ó5H\u0012\u0084\u0085°/Ã\u0091\u009fËQì8úQÄ\u0001\b2\u0001 0$ÑkR\u0096\u001fQO;\u0000:f\u0011;T¼Z\u0016è\u0084 Eäqº6u=å\u0005\u0092m®?\u00ad²Î¢-pºÜÁôÌ)ó¼\u001344Ï[tä";
                     int var3 = "\u00ad:\u0087;VÞº³íãÞ7.Ã\u008c½Nä:+ÎÈï£\u0083äÖ\u0084Ð%\u0015Ë\u0006ë Ç¾ç\u008bX\u0084\u0087\u009c\u0012àIhÛ»<ºÎ%ÕF\u0005¾ó5H\u0012\u0084\u0085°/Ã\u0091\u009fËQì8úQÄ\u0001\b2\u0001 0$ÑkR\u0096\u001fQO;\u0000:f\u0011;T¼Z\u0016è\u0084 Eäqº6u=å\u0005\u0092m®?\u00ad²Î¢-pºÜÁôÌ)ó¼\u001344Ï[tä"
                        .length();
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
                                    e = var4;
                                    g = new Integer[19];
                                    short var20 = 10567;
                                    f = 160;
                                    short var21 = 16252;
                                    D = 480468;
                                    long var58 = 139383603710936L ^ var13;
                                    int var41 = -1;
                                    h = var58;
                                    a = class_290.field_1577.getVertexSize();
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = -969918000 + -29078;
                                    int var59 = -969918000 + -19667;
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(RenderBridge.id("pipeline/profile_avatar"));
                                    var41 = -969918000 + -29073;
                                    int var60 = 969918000 + (char)-21335;
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(RenderBridge.id("core/profile_avatar"));
                                    var41 = -969918000 + -29082;
                                    int var61 = -969918000 + -20617;
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(RenderBridge.id("core/profile_avatar"));
                                    var41 = -969918000 + -29084;
                                    int var62 = -969918000 + -26341;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("ProfileAvatar", class_10789.field_60031);
                                    var41 = -969918000 + -29087;
                                    int var63 = -969918000 + -((char)-18626);
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyTheme", class_10789.field_60031);
                                    var41 = -969918000 + -29080;
                                    int var64 = 969918000 + 25145;
                                    int var82 = (int)var13;
                                    U = var27.withSampler("Sampler0")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    B = new Matrix4f();
                                    x = new Matrix4f();
                                    N = new Matrix4f();
                                    l = new Matrix4f();
                                    A = new Matrix4f();
                                    Z = new Vector3f();
                                    c = new Vector3f();
                                    y = new float[24];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "îûz>?Føí\u0000L\u000efh¨&\u0090";
                                 var3 = "îûz>?Føí\u0000L\u000efh¨&\u0090".length();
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

                  var8 = "\u0080ö\u0019Í\r\u001e\u008e\u0013\u009e\u0013\u00900Jã\u000eTË«`_\u0086Ï\u000fé\u0086hq7´\u009dÖûÌXºÇ";
                  var10 = "\u0080ö\u0019Í\r\u001e\u008e\u0013\u009e\u0013\u00900Jã\u000eTË«`_\u0086Ï\u000fé\u0086hq7´\u009dÖûÌXºÇ".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 832) & 65535;
      if (d[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 41;
            case 1 -> 152;
            case 2 -> 187;
            case 3 -> 244;
            case 4 -> 165;
            case 5 -> 223;
            case 6 -> 161;
            case 7 -> 10;
            case 8 -> 99;
            case 9 -> 56;
            case 10 -> 13;
            case 11 -> 119;
            case 12 -> 179;
            case 13 -> 51;
            case 14 -> 235;
            case 15 -> 101;
            case 16 -> 159;
            case 17 -> 146;
            case 18 -> 120;
            case 19 -> 241;
            case 20 -> 0;
            case 21 -> 86;
            case 22 -> 198;
            case 23 -> 71;
            case 24 -> 129;
            case 25 -> 231;
            case 26 -> 97;
            case 27 -> 106;
            case 28 -> 73;
            case 29 -> 33;
            case 30 -> 49;
            case 31 -> 247;
            case 32 -> 157;
            case 33 -> 75;
            case 34 -> 42;
            case 35 -> 226;
            case 36 -> 180;
            case 37 -> 140;
            case 38 -> 40;
            case 39 -> 142;
            case 40 -> 62;
            case 41 -> 239;
            case 42 -> 15;
            case 43 -> 133;
            case 44 -> 84;
            case 45 -> 181;
            case 46 -> 234;
            case 47 -> 46;
            case 48 -> 228;
            case 49 -> 105;
            case 50 -> 240;
            case 51 -> 220;
            case 52 -> 111;
            case 53 -> 113;
            case 54 -> 222;
            case 55 -> 214;
            case 56 -> 167;
            case 57 -> 251;
            case 58 -> 16;
            case 59 -> 70;
            case 60 -> 132;
            case 61 -> 141;
            case 62 -> 58;
            case 63 -> 22;
            case 64 -> 229;
            case 65 -> 32;
            case 66 -> 225;
            case 67 -> 66;
            case 68 -> 39;
            case 69 -> 65;
            case 70 -> 168;
            case 71 -> 117;
            case 72 -> 14;
            case 73 -> 158;
            case 74 -> 61;
            case 75 -> 169;
            case 76 -> 2;
            case 77 -> 72;
            case 78 -> 50;
            case 79 -> 193;
            case 80 -> 11;
            case 81 -> 216;
            case 82 -> 104;
            case 83 -> 44;
            case 84 -> 38;
            case 85 -> 233;
            case 86 -> 154;
            case 87 -> 77;
            case 88 -> 200;
            case 89 -> 80;
            case 90 -> 177;
            case 91 -> 28;
            case 92 -> 57;
            case 93 -> 253;
            case 94 -> 219;
            case 95 -> 92;
            case 96 -> 114;
            case 97 -> 199;
            case 98 -> 147;
            case 99 -> 67;
            case 100 -> 203;
            case 101 -> 95;
            case 102 -> 103;
            case 103 -> 25;
            case 104 -> 54;
            case 105 -> 209;
            case 106 -> 230;
            case 107 -> 5;
            case 108 -> 83;
            case 109 -> 172;
            case 110 -> 4;
            case 111 -> 145;
            case 112 -> 7;
            case 113 -> 139;
            case 114 -> 188;
            case 115 -> 9;
            case 116 -> 107;
            case 117 -> 123;
            case 118 -> 1;
            case 119 -> 202;
            case 120 -> 19;
            case 121 -> 36;
            case 122 -> 205;
            case 123 -> 88;
            case 124 -> 190;
            case 125 -> 131;
            case 126 -> 254;
            case 127 -> 34;
            case 128 -> 243;
            case 129 -> 201;
            case 130 -> 221;
            case 131 -> 91;
            case 132 -> 217;
            case 133 -> 207;
            case 134 -> 143;
            case 135 -> 125;
            case 136 -> 110;
            case 137 -> 35;
            case 138 -> 173;
            case 139 -> 255;
            case 140 -> 184;
            case 141 -> 20;
            case 142 -> 194;
            case 143 -> 242;
            case 144 -> 155;
            case 145 -> 121;
            case 146 -> 186;
            case 147 -> 212;
            case 148 -> 127;
            case 149 -> 81;
            case 150 -> 48;
            case 151 -> 148;
            case 152 -> 183;
            case 153 -> 69;
            case 154 -> 163;
            case 155 -> 166;
            case 156 -> 63;
            case 157 -> 55;
            case 158 -> 30;
            case 159 -> 191;
            case 160 -> 89;
            case 161 -> 109;
            case 162 -> 27;
            case 163 -> 98;
            case 164 -> 128;
            case 165 -> 122;
            case 166 -> 162;
            case 167 -> 248;
            case 168 -> 151;
            case 169 -> 210;
            case 170 -> 85;
            case 171 -> 100;
            case 172 -> 64;
            case 173 -> 208;
            case 174 -> 224;
            case 175 -> 94;
            case 176 -> 250;
            case 177 -> 204;
            case 178 -> 175;
            case 179 -> 93;
            case 180 -> 87;
            case 181 -> 182;
            case 182 -> 185;
            case 183 -> 124;
            case 184 -> 170;
            case 185 -> 47;
            case 186 -> 43;
            case 187 -> 29;
            case 188 -> 96;
            case 189 -> 176;
            case 190 -> 215;
            case 191 -> 237;
            case 192 -> 21;
            case 193 -> 192;
            case 194 -> 156;
            case 195 -> 115;
            case 196 -> 245;
            case 197 -> 24;
            case 198 -> 45;
            case 199 -> 238;
            case 200 -> 108;
            case 201 -> 150;
            case 202 -> 102;
            case 203 -> 52;
            case 204 -> 232;
            case 205 -> 249;
            case 206 -> 197;
            case 207 -> 23;
            case 208 -> 60;
            case 209 -> 68;
            case 210 -> 211;
            case 211 -> 206;
            case 212 -> 136;
            case 213 -> 227;
            case 214 -> 153;
            case 215 -> 126;
            case 216 -> 134;
            case 217 -> 74;
            case 218 -> 53;
            case 219 -> 160;
            case 220 -> 82;
            case 221 -> 144;
            case 222 -> 6;
            case 223 -> 135;
            case 224 -> 90;
            case 225 -> 18;
            case 226 -> 79;
            case 227 -> 37;
            case 228 -> 174;
            case 229 -> 196;
            case 230 -> 26;
            case 231 -> 189;
            case 232 -> 3;
            case 233 -> 218;
            case 234 -> 137;
            case 235 -> 178;
            case 236 -> 116;
            case 237 -> 118;
            case 238 -> 164;
            case 239 -> 138;
            case 240 -> 171;
            case 241 -> 195;
            case 242 -> 59;
            case 243 -> 31;
            case 244 -> 12;
            case 245 -> 252;
            case 246 -> 8;
            case 247 -> 213;
            case 248 -> 130;
            case 249 -> 76;
            case 250 -> 236;
            case 251 -> 246;
            case 252 -> 78;
            case 253 -> 149;
            case 254 -> 112;
            default -> 17;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22572;
      if (g[var3] == null) {
         g[var3] = (int)(e[var3] ^ var1);
      }

      return g[var3];
   }

   public static final class u {
      public float a;
      public float R;
      public float d;
      public float L;
      public float S;
      public float H;
      public float N = 6.0F;
   }
}
