package dev.purxiy.features.halo;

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
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.gfx.GfxHelper_L;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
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

public final class HaloPipeline2 {
   private static final int p;
   private static final int S;
   private static final int E;
   public static final float D = 32.5F;
   private static final RenderPipeline Q;
   @Nullable
   private static class_6367 X;
   @Nullable
   private static GpuBuffer G;
   @Nullable
   private static GpuBuffer l;
   @Nullable
   private static ByteBuffer A;
   @Nullable
   private static ByteBuffer B;
   @Nullable
   private static String a;
   private static final Matrix4f n;
   private static final Matrix4f g;
   private static final Matrix4f t;
   private static final Matrix4f M;
   private static final Matrix4f O;
   private static final Vector3f z;
   private static final Vector3f f;
   private static final float[] y;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long h;

   private HaloPipeline2() {
   }

   public static boolean draw(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      class_8685 var1,
      HaloPipeline2.r var2,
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
      long var12 = 11344715832281L;
      long var14 = var12 ^ 90377531270417L;
      long var16 = var12 ^ 132164272841602L;
      long var10001 = var12 ^ 94282627022761L;
      int var18 = (int)((var12 ^ 94282627022761L) >>> 32);
      int var19 = (int)((var12 ^ 94282627022761L) << 32 >>> 56);
      int var20 = (int)(var10001 << 40 >>> 40);
      long var21 = var12 ^ 42229108492183L;
      if (!(var5 <= 1.0F) && !(var6 <= 1.0F) && !(var7 <= 0.0F) && !(var0.alpha() <= 0.004F)) {
         GpuTextureView var27 = dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var1.comp_1626().comp_3627());
         if (var27 == null) {
            return false;
         } else {
            class_12081 var28 = var1.comp_1627();
            GpuTextureView var29 = var28 == null ? null : dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var28.comp_3627());

            try {
               GpuDevice var30 = RenderSystem.getDevice();
               if (!var30.precompilePipeline(Q).isValid()) {
                  return false;
               } else {
                  float var31 = (float)Math.hypot((double)var0.transform().m00(), (double)var0.transform().m01());
                  float var32 = (float)Math.hypot((double)var0.transform().m10(), (double)var0.transform().m11());
                  float var33 = (float)Math.min(4096, var30.getMaxTextureSize());
                  float var34 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var31, var32)), Math.min(var33 / var5, var33 / var6));
                  int var35 = Math.max(1, Math.round(var5 * var34));
                  int var36 = Math.max(1, Math.round(var6 * var34));
                  L(var21, var35, var36);
                  ByteBuffer var37 = A;
                  var37.clear();
                  int var60 = ((var1.comp_1629() == class_7920.field_41122) ? 1 : 0);
                  dev.purxiy.loader.fabric.bridge.MixinListener_P.e var23 = dev.purxiy.loader.fabric.bridge.MixinListener_P.layers(var1);
                  boolean var24 = ((var60) != 0);
                  int var38 = t(var18, (byte)var19, var37, var2, var20, var24, var23);
                  int var39 = var29 != null ? v(var37, var2, var14) : 0;
                  var37.flip();
                  CommandEncoder var40 = var30.createCommandEncoder();
                  var40.writeToBuffer(G.slice(0L, (long)var37.remaining()), var37);
                  t(var5, var6, var7, var8);
                  float var41 = var9 >= 0.999F ? 1000.0F : -3.0F + var9 * 38.5F;
                  int var42 = dev.purxiy.ui.theme.ThemeUniforms.tint(-4357889);
                  Std140Builder var43 = Std140Builder.intoBuffer(B.clear())
                     .putMat4f(t)
                     .putMat4f(g)
                     .putVec4(var41, 3.2F, var11, var10)
                     .putVec4(
                        0.74F * (float)dev.purxiy.gfx.GfxHelper_L.red(var42) / 189.0F,
                        0.5F * (float)dev.purxiy.gfx.GfxHelper_L.green(var42) / 128.0F,
                        1.0F * (float)dev.purxiy.gfx.GfxHelper_L.blue(var42) / 255.0F,
                        0.5F
                     );
                  var40.writeToBuffer(l.slice(), var43.get());
                  GpuBuffer var44 = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
                  class_12137 var45 = dev.purxiy.loader.fabric.bridge.MixinListener_P.pixels();
                  RenderPass var46 = var40.createRenderPass(() -> {
                     int var10000x = 2125955400 - (char)-16989;
                     int var10001x = -2125955400 - -((char)-24278);
                     int var10002x = (int)var16;
                     return "Purxiy profile avatar";
                  }, X.method_71639(), OptionalInt.of(0), X.method_71640(), OptionalDouble.of(1.0));

                  try {
                     var46.setPipeline(Q);
                     int var54 = -1707186750 + -17799;
                     var60 = 1707186750 - 6141;
                     int var67 = (int)var12;
                     var46.setUniform("ProfileAvatar", l);
                     int var55 = -1707186750 + -17816;
                     var60 = 1707186750 + 23143;
                     var67 = (int)var12;
                     var46.setUniform("PurxiyTheme", var44);
                     var46.setVertexBuffer(0, G);
                     int var56 = -1707186750 + -17823;
                     var60 = 1707186750 - 3832;
                     var67 = (int)var12;
                     var46.bindTexture("Sampler0", var27, var45);
                     var46.draw(0, var38);
                     int var57 = 1707186750 + 17500;
                     var60 = (int)var12;
                     HaloDrawn.metric("drawn");
                     if (var39 > 0) {
                        int var58 = -1707186750 + -17824;
                        var60 = -1707186750 + -2455;
                        var67 = (int)var12;
                        var46.bindTexture("Sampler0", var29, dev.purxiy.loader.fabric.bridge.MixinListener_P.capeSampler(var1));
                        var46.draw(var38, var39);
                        int var59 = 1707186750 + 15845;
                        var60 = (int)var12;
                        HaloDrawn.metric("drawn");
                     }
                  } catch (Throwable var50) {
                     if (var46 != null) {
                        try {
                           var46.close();
                        } catch (Throwable var49) {
                           var50.addSuppressed(var49);
                        }
                     }

                     throw var50;
                  }

                  if (var46 != null) {
                     var46.close();
                  }

                  var0.image(
                     X.method_71639(),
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
                  a = null;
                  return true;
               }
            } catch (RuntimeException var51) {
               if (!var51.toString().equals(a)) {
                  int var53 = -1707186750 + -17811;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy profile avatar could not render", var51);
               }

               a = var51.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static void t(float var0, float var1, float var2, float var3) {
      float var4 = (float)Math.toRadians(16.0);
      float var5 = var1 / var2;
      float var6 = var5 / (2.0F * (float)Math.tan((double)(var4 / 2.0F)));
      float var7 = (var1 / 2.0F - var3) / var2;
      float var8 = (float)Math.toRadians(7.0);
      n.setPerspective(var4, var0 / var1, Math.max(1.0F, var6 - 60.0F), var6 + 60.0F);
      g.setLookAt(0.0F, var7 + var6 * (float)Math.sin((double)var8), var6 * (float)Math.cos((double)var8), 0.0F, var7, 0.0F, 0.0F, 1.0F, 0.0F);
      n.mul(g, t);
   }

   private static int t(int var0, byte var1, ByteBuffer var2, @Nullable HaloPipeline2.r var3, int var4, boolean var5, dev.purxiy.loader.fabric.bridge.MixinListener_P.e var6) {
      float var72 = 0.0F;
      float var71 = 0.0F;
      boolean var66 = false;
      float[][] var74 = null;
      long var7;
      long var11;
      long var13;
      byte var28;
      float var31;
      float var32;
      float var33;
      float var34;
      int var35;
      byte var64;
      label168: {
         label171: {
            var7 = (long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var4 << 40 >>> 40;
            long var9 = var7 ^ 64498898810172L;
            var11 = var7 ^ 130884079207979L;
            var13 = var7 ^ 71674671154712L;
            float var29 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
            M.identity().translate(0.0F, 24.0F * var29 + var3.x, 0.0F).rotateY(var3.F).scale(var29, -var29, -var29);
            var28 = 0;
            float var30 = var3.P * 20.0F;
            var31 = (float)Math.cos((double)(var30 * 0.09F)) * 0.05F + 0.05F;
            var32 = (float)Math.sin((double)(var30 * 0.067F)) * 0.05F;
            var33 = R(var3.K, var9);
            var34 = 2.55F + 0.32F * (float)Math.sin((double)(var3.P * 9.5F));
            var35 = 0;
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10000 = var6;
            if (var28 == 0) {
               if (var6 == null) {
                  break label171;
               }

               var10000 = var6;
            }

            var64 = ((var10000.fullModel()) ? (byte)1 : (byte)0);
            if (var28 != 0) {
               break label168;
            }

            if (var64 != 0) {
               var64 = 0;
               break label168;
            }
         }

         var64 = 1;
      }

      byte var36;
      float[][] var37;
      label156: {
         label172: {
            var36 = (byte)var64;
            var37 = var36 != 0 ? dev.purxiy.loader.fabric.bridge.MixinListener_P.PIVOT : var6.pivots();
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var65 = var6;
            if (var28 == 0) {
               if (var6 == null) {
                  break label172;
               }

               var65 = var6;
            }

            var66 = var65.rigidHead();
            if (var28 != 0) {
               break label156;
            }

            if (var66) {
               var66 = true;
               break label156;
            }
         }

         var66 = false;
      }

      label144: {
         label173: {
            boolean var38 = var66;
            P(var37[0][0], var37[0][1], var37[0][2], var38 ? 0.0F : var3.B, var38 ? 0.0F : var3.C, 0.0F);
            if (var0 > 0) {
               Matrix4f var67 = O;
               byte var10001 = 0;
               if (var28 == 0) {
                  dev.purxiy.loader.fabric.bridge.MixinListener_P.build(O, 0);
                  if (var1 < 0) {
                     if (var36 != 0) {
                        var35 += N(var11, var2, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0, 0, 0.0F, 64.0F, 64.0F, 0);
                     }

                     var35 += R(var13, var2, var6, 0, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, a(24552, 7533826923063137796L ^ var7), 0, 0.5F);
                  }

                  var64 = var28;
                  if (var0 < 0) {
                     break label144;
                  }

                  P(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                  if (var28 != 0) {
                     break label173;
                  }

                  var67 = O;
                  var10001 = 1;
               }

               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(var67, var10001);
               if (var1 > 0) {
                  break label173;
               }
            }

            if (var36 != 0) {
               var35 += N(
                  var11,
                  var2,
                  -4.0F,
                  0.0F,
                  -2.0F,
                  8.0F,
                  12.0F,
                  4.0F,
                  a(10718, 6533339104923099169L ^ var7),
                  a(9469, 2604420290147396883L ^ var7),
                  0.0F,
                  64.0F,
                  64.0F,
                  0
               );
            }

            var35 += R(
               var13, var2, var6, 1, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, a(9469, 2604420290147396883L ^ var7), a(15135, 2643474279426470636L ^ var7), 0.25F
            );
         }

         var64 = ((var5) ? (byte)1 : (byte)0);
      }

      float var39 = var64 != 0 ? 3.0F : 4.0F;
      P(var37[2][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var37[2][1], var37[2][2], R(var32, -0.25F, var33), 0.0F, R(var31, var34, var33));
      var64 = var36;
      if (var28 == 0) {
         if (var36 != 0) {
            float var10002 = var5 ? -2.0F : -3.0F;
            int var10008 = a(19784, 2148071843965584562L ^ var7);
            int var10009 = a(9469, 2604420290147396883L ^ var7);
            boolean var15 = false;
            float var16 = 64.0F;
            float var17 = 64.0F;
            float var18 = 0.0F;
            int var19 = var10009;
            int var20 = var10008;
            float var21 = 4.0F;
            float var22 = 12.0F;
            float var24 = -2.0F;
            float var25 = -2.0F;
            float var26 = var10002;
            var35 += N(var11, var2, var26, var25, var24, var39, var22, var21, var20, var19, var18, var17, var16, 0);
         }

         var64 = (byte)(var35);
      }

      float var40;
      int var42;
      int var44;
      float var46;
      float var48;
      float var50;
      float var52;
      float var54;
      ByteBuffer var73;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var75;
      byte var76;
      float var77;
      label126: {
         float var10005;
         float var10006;
         label175: {
            label124: {
               label176: {
                  var77 = var5 ? -2.0F : -3.0F;
                  int var10010 = a(30223, 3109844183639293937L ^ var7);
                  int var10011 = a(15135, 2643474279426470636L ^ var7);
                  var40 = 0.25F;
                  var42 = var10011;
                  var44 = var10010;
                  var46 = 4.0F;
                  var48 = 12.0F;
                  var50 = var39;
                  var52 = -2.0F;
                  var54 = -2.0F;
                  float var23 = var77;
                  byte var58 = 2;
                  var35 = var64 + R(var13, var2, var6, var58, var23, var54, var52, var39, var48, var46, var44, var42, var40);
                  var64 = var28;
                  if (var1 < 0) {
                     P(var37[3][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var37[3][1], var37[3][2], -var32, 0.0F, -var31);
                     if (var28 == 0) {
                        var64 = var36;
                        if (var4 > 0) {
                           if (var36 != 0) {
                              var35 += N(
                                 var11,
                                 var2,
                                 -1.0F,
                                 -2.0F,
                                 -2.0F,
                                 var39,
                                 12.0F,
                                 4.0F,
                                 a(15135, 2643474279426470636L ^ var7),
                                 a(14083, 1269426047102467830L ^ var7),
                                 0.0F,
                                 64.0F,
                                 64.0F,
                                 0
                              );
                           }

                           var64 = (byte)(var35
                              + R(
                                 var13,
                                 var2,
                                 var6,
                                 3,
                                 -1.0F,
                                 -2.0F,
                                 -2.0F,
                                 var39,
                                 12.0F,
                                 4.0F,
                                 a(1188, 3343857105891954005L ^ var7),
                                 a(1188, 3343857105891954005L ^ var7),
                                 0.25F
                              ));
                        }

                        if (var1 > 0) {
                           break label124;
                        }

                        var35 = var64;
                        var71 = var37[4][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth();
                        var72 = var37[4][1];
                        var74 = var37;
                        var76 = 4;
                        if (var28 != 0) {
                           break label176;
                        }

                        P(var71, var72, var37[4][2], 0.0F, 0.0F, 0.0F);
                        dev.purxiy.loader.fabric.bridge.MixinListener_P.build(O, 4);
                     }

                     var64 = var36;
                  }

                  if (var1 < 0) {
                     if (var64 != 0) {
                        var35 += N(var11, var2, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0, a(9469, 2604420290147396883L ^ var7), 0.0F, 64.0F, 64.0F, 0);
                     }

                     var64 = (byte)(var35);
                  }

                  var73 = var2;
                  var75 = var6;
                  var76 = 4;
                  var77 = -2.0F;
                  if (var0 <= 0) {
                     break label126;
                  }

                  var10005 = 0.0F;
                  var10006 = -2.0F;
                  if (var28 != 0) {
                     break label175;
                  }

                  var10011 = a(15135, 2643474279426470636L ^ var7);
                  var40 = 0.25F;
                  var42 = var10011;
                  byte var45 = 0;
                  var46 = 4.0F;
                  var48 = 12.0F;
                  var50 = 4.0F;
                  var52 = -2.0F;
                  var54 = 0.0F;
                  var23 = -2.0F;
                  var58 = 4;
                  var35 = var64 + R(var13, var2, var6, var58, var23, var54, var52, var50, var48, var46, var45, var42, var40);
                  var71 = var37[5][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth();
                  var72 = var37[5][1];
                  var74 = var37;
                  var76 = 5;
               }

               P(var71, var72, var74[var76][2], 0.0F, 0.0F, 0.0F);
               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(O, 5);
               var64 = var36;
            }

            if (var1 <= 0) {
               if (var64 != 0) {
                  var35 += N(
                     var11,
                     var2,
                     -2.0F,
                     0.0F,
                     -2.0F,
                     4.0F,
                     12.0F,
                     4.0F,
                     a(9469, 2604420290147396883L ^ var7),
                     a(1188, 3343857105891954005L ^ var7),
                     0.0F,
                     64.0F,
                     64.0F,
                     0
                  );
               }

               var64 = (byte)(var35);
            }

            var73 = var2;
            var75 = var6;
            var76 = 5;
            var77 = -2.0F;
            var10005 = 0.0F;
            var10006 = -2.0F;
         }

         int var79 = a(1188, 3343857105891954005L ^ var7);
         var40 = 0.25F;
         var42 = var79;
         var44 = 0;
         var46 = 4.0F;
         var48 = 12.0F;
         var50 = 4.0F;
         var52 = var10006;
         var54 = var10005;
      }

      float var57 = var77;
      byte var60 = var76;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var61 = var75;
      ByteBuffer var62 = var73;
      return var64 + R(var13, var62, var61, var60, var57, var54, var52, var50, var48, var46, var44, var42, var40);
   }

   private static int R(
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
      long var14 = var0 ^ 59622138052659L;
      return var3 == null
         ? N(var14, var2, var5, var6, var7, var8, var9, var10, var11, var12, var13, 64.0F, 64.0F, 1)
         : dev.purxiy.loader.fabric.bridge.MixinListener_P.triangles(var2, var3, var4, O);
   }

   private static int v(ByteBuffer var0, HaloPipeline2.r var1, long var2) {
      long var4 = var2 ^ 123714818808979L;
      O.set(M);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(O, 1);
      O.translate(0.0F, 0.0F, 2.0F).rotateX((float)Math.toRadians((double)var1.w)).rotateY((float) Math.PI);
      return N(var4, var0, -5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0, 0, 0.0F, 64.0F, 32.0F, 0);
   }

   private static void P(float var0, float var1, float var2, float var3, float var4, float var5) {
      O.set(M).translate(var0, var1, var2).rotateZYX(var5, var4, var3);
   }

   private static int N(
      long var0,
      ByteBuffer var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      int var14
   ) {
      long var15 = var0 ^ 132260458342344L;
      float var17 = var3 - var11;
      float var18 = var4 - var11;
      float var19 = var5 - var11;
      float var20 = var3 + var6 + var11;
      float var21 = var4 + var7 + var11;
      float var22 = var5 + var8 + var11;
      float[] var23 = y;
      t(var23, 0, var17, var18, var19);
      t(var23, 1, var20, var18, var19);
      t(var23, 2, var20, var21, var19);
      t(var23, 3, var17, var21, var19);
      t(var23, 4, var17, var18, var22);
      t(var23, 5, var20, var18, var22);
      short var10001 = 20541;
      long var10002 = 2125196054732840953L ^ var0;
      t(var23, 6, var20, var21, var22);
      var10001 = 14958;
      var10002 = 387587523966727603L ^ var0;
      t(var23, 7, var17, var21, var22);
      float var24 = (float)var9;
      float var25 = (float)var9 + var8;
      float var26 = (float)var9 + var8 + var6;
      float var27 = (float)var9 + var8 + var6 + var6;
      float var28 = (float)var9 + var8 + var6 + var8;
      float var29 = (float)var9 + var8 + var6 + var8 + var6;
      float var30 = (float)var10;
      float var31 = (float)var10 + var8;
      float var32 = (float)var10 + var8 + var7;
      int var33 = 0;
      var33 += q(var2, 5, 4, 0, 1, var15, var25, var30, var26, var31, 0.0F, -1.0F, 0.0F, var12, var13, var14);
      short var10004 = 29803;
      long var10005 = 4262226954391698361L ^ var0;
      short var43 = 23541;
      long var10006 = 7639431617951536165L ^ var0;
      var33 += q(var2, 2, 3, 7, 6, var15, var26, var31, var27, var30, 0.0F, 1.0F, 0.0F, var12, var13, var14);
      var10004 = 29803;
      var10005 = 4262226954391698361L ^ var0;
      var33 += q(var2, 0, 4, 7, 3, var15, var24, var31, var25, var32, -1.0F, 0.0F, 0.0F, var12, var13, var14);
      var33 += q(var2, 1, 0, 3, 2, var15, var25, var31, var26, var32, 0.0F, 0.0F, -1.0F, var12, var13, var14);
      short var45 = 23541;
      var10006 = 7639431617951536165L ^ var0;
      var33 += q(var2, 5, 1, 2, 6, var15, var26, var31, var28, var32, 1.0F, 0.0F, 0.0F, var12, var13, var14);
      var10004 = 23541;
      var10005 = 7639431617951536165L ^ var0;
      short var47 = 29803;
      var10006 = 4262226954391698361L ^ var0;
      return var33 + q(var2, 4, 5, 6, 7, var15, var28, var31, var29, var32, 0.0F, 0.0F, 1.0F, var12, var13, var14);
   }

   private static int q(
      ByteBuffer var0,
      int var1,
      int var2,
      int var3,
      int var4,
      long var5,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16
   ) {
      long var17 = var5 ^ 57678931965294L;
      O.transformDirection(f.set(var11, var12, var13)).normalize();
      g(var0, var1, var9 / var14, var17, var8 / var15, var16);
      g(var0, var2, var7 / var14, var17, var8 / var15, var16);
      g(var0, var3, var7 / var14, var17, var10 / var15, var16);
      g(var0, var1, var9 / var14, var17, var8 / var15, var16);
      g(var0, var3, var7 / var14, var17, var10 / var15, var16);
      g(var0, var4, var9 / var14, var17, var10 / var15, var16);
      short var10000 = 23541;
      long var10001 = 7639458323091207149L ^ var5;
      return 6;
   }

   private static void g(ByteBuffer var0, int var1, float var2, long var3, float var5, int var6) {
      int var9 = 0;
      int var8;
      ByteBuffer var10000;
      label24: {
         label26: {
            O.transformPosition(z.set(y[var1 * 3], y[var1 * 3 + 1], y[var1 * 3 + 2]));
            var0.putFloat(z.x).putFloat(z.y).putFloat(z.z);
            boolean var7 = false;
            var0.putFloat(var2).putFloat(var5);
            var10000 = var0;
            var8 = -1;
            if (var3 > 0L) {
               var10000 = var0.put((byte)-1);
               var8 = -1;
               if (var7) {
                  break label24;
               }

               var10000 = var10000.put((byte)-1);
               var9 = -1;
               if (var3 < 1L) {
                  break label26;
               }

               var10000 = var10000.put((byte)-1);
               var8 = var6;
            }

            if (var8 == 0) {
               var8 = 0;
               break label24;
            }

            var9 = 7812;
         }

         var8 = a(var9, 4497527004953396212L ^ var3);
      }

      var10000.put((byte)var8);
      var0.put((byte)Math.round(f.x * 127.0F)).put((byte)Math.round(f.y * 127.0F)).put((byte)Math.round(f.z * 127.0F)).put((byte)0);
   }

   private static void t(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1 * 3] = var2;
      var0[var1 * 3 + 1] = var3;
      var0[var1 * 3 + 2] = var4;
   }

   private static void L(long var0, int var2, int var3) {
      long var4;
      long var6;
      boolean var8;
      GpuDevice var9;
      label52: {
         var4 = var0 ^ 59784575227033L;
         var6 = var0 ^ 1388827370773L;
         var9 = RenderSystem.getDevice();
         var8 = false;
         class_6367 var10000 = X;
         if (!var8) {
            if (X == null) {
               X = new class_6367("Purxiy profile avatar", var2, var3, true);
               if (!var8) {
                  break label52;
               }
            }

            var10000 = X;
         }

         label42:
         if (!var8) {
            if (var10000.field_1482 == var2) {
               var10000 = X;
               if (var8) {
                  break label42;
               }

               if (X.field_1481 == var3) {
                  break label52;
               }
            }

            var10000 = X;
         }

         var10000.method_1234(var2, var3);
      }

      label33: {
         GpuBuffer var10 = l;
         if (!var8) {
            if (l != null) {
               break label33;
            }

            Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = -38534580 + -((char)-95);
               int var10001x = -38534580 + -((char)-17992);
               int var10002x = (int)var6;
               return "Purxiy profile avatar camera";
            });
            short var17 = 4516;
            long var19 = 2676663214847467624L ^ var0;
            var10 = var9.createBuffer(var10001, 136, h);
         }

         l = var10;
         short var11 = 25787;
         long var14 = 8130238853603841394L ^ var0;
         B = MemoryUtil.memAlloc(160);
      }

      ByteBuffer var12 = A;
      if (!var8) {
         if (A != null) {
            return;
         }

         short var13 = 24935;
         long var15 = 3938571140528361637L ^ var0;
         var12 = MemoryUtil.memAlloc(480468 * p);
      }

      A = var12;
      Supplier var16 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
         int var10000x = 258076830 + (char)-32124;
         int var10001x = 258076830 + (char)-30381;
         int var10002x = (int)var4;
         return "Purxiy profile avatar mesh";
      });
      short var18 = 30223;
      long var20 = 3109754342473549775L ^ var0;
      short var21 = 10644;
      long var22 = 5478580275275929682L ^ var0;
      G = var9.createBuffer(var16, 40, (long)(480468 * p));
   }

   private static float R(float var0, long var1) {
      boolean var3 = false;
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float R(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static void close() {
      int var2 = 0;

      try {
         if (Q != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Q);
         }
      } catch (Exception var67) {
         var2++;
      } finally {
         ;
      }

      try {
         if (G != null) {
            G.close();
         }
      } catch (Exception var65) {
         var2++;
      } finally {
         G = null;
      }

      try {
         if (l != null) {
            l.close();
         }
      } catch (Exception var63) {
         var2++;
      } finally {
         l = null;
      }

      try {
         if (A != null) {
            MemoryUtil.memFree(A);
         }
      } catch (Exception var61) {
         var2++;
      } finally {
         A = null;
      }

      try {
         if (B != null) {
            MemoryUtil.memFree(B);
         }
      } catch (Exception var59) {
         var2++;
      } finally {
         B = null;
      }

      if (X != null) {
         X.method_1238();
         X = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("Wardrobe avatar cleanup failed");
      }
   }
   static {
      long var13 = 134634218488678L;
      String[] var11 = new String[17];
      int var9 = 0;
      String var8 = "q\u0082zu=Á\u000b=ë\u0094#\u0082@\u008eb8\u0088CG\u0000½Úà;\b\u001e*\u0010\u0086\u0003\u000bµ(\u0005ªÉ³ÛªDÆ(\u001cÝÓ\bÕh\\\u009bO¡cb»b¤o¸$7t\"ôËE§Æà\u0082F\u0005D\u0006\u009a\u0087L&¤@'§\u008d\u0012'\u00866Z\u0090\u009c<@¤$]¤[P\u0011\u0085ù`IÞ~è«Ò9ô\u00937Ò©\u00184\u000bzÉü\u0096ö4<Z¸Ø·\rHE§þ#ñ·|Í\u001cy\u0093O\u001awB]çÂ\u001aÎ\u0087\u000bz7\u0098ÈÀ:4\u008e¦!\u0010^\u008d\u001ek|ð\bª\n\u009apÃý\u0019¤\b\rÇnÉ]ÊÊB\u0013Z¸\u00adü\u009aÎ\u0019*ý5u»ø-?\r°\u0081¢\u0017rwÛÃU0×Åò\u009aê~ïÖÙ\u007f\u001eK=\u00ad\u0099{?\u00157áU\u0093Ã\u0094îV\u000f@·ßØ(8)Î\u0005)d_\u0015VryáFÚ^\u009f\u0019yuø\u0080Ì3µ¯\u0096\u0005\u0016Ú\u0005[By\u000f0";
      int var10 = "q\u0082zu=Á\u000b=ë\u0094#\u0082@\u008eb8\u0088CG\u0000½Úà;\b\u001e*\u0010\u0086\u0003\u000bµ(\u0005ªÉ³ÛªDÆ(\u001cÝÓ\bÕh\\\u009bO¡cb»b¤o¸$7t\"ôËE§Æà\u0082F\u0005D\u0006\u009a\u0087L&¤@'§\u008d\u0012'\u00866Z\u0090\u009c<@¤$]¤[P\u0011\u0085ù`IÞ~è«Ò9ô\u00937Ò©\u00184\u000bzÉü\u0096ö4<Z¸Ø·\rHE§þ#ñ·|Í\u001cy\u0093O\u001awB]çÂ\u001aÎ\u0087\u000bz7\u0098ÈÀ:4\u008e¦!\u0010^\u008d\u001ek|ð\bª\n\u009apÃý\u0019¤\b\rÇnÉ]ÊÊB\u0013Z¸\u00adü\u009aÎ\u0019*ý5u»ø-?\r°\u0081¢\u0017rwÛÃU0×Åò\u009aê~ïÖÙ\u007f\u001eK=\u00ad\u0099{?\u00157áU\u0093Ã\u0094îV\u000f@·ßØ(8)Î\u0005)d_\u0015VryáFÚ^\u009f\u0019yuø\u0080Ì3µ¯\u0096\u0005\u0016Ú\u0005[By\u000f0"
         .length();
      char var7 = 30;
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
                     case 0 -> 78;
                     case 1 -> 3;
                     case 2 -> 82;
                     case 3 -> 108;
                     case 4 -> 118;
                     case 5 -> 101;
                     default -> 60;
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
                     c = new String[17];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "²\u0001\u0093°\u008fÚØÏË\u000b\fö}d\u0087'\u0005§\u0084\u0019\u001fÌ\u009bY\rS\u0006\"àn°\u0090¢9W/tîã\u008cHÍâlm\u0097u\u001e\u001f±> kHS®Ï°ÛF\u009cèZ\u0083Ö\u000b\t\u0004\u0001\u001c\u0014\u00897Ï\u009fÌþ%JúôÝõ@¡\u0087çLuÓ\u0007éáS\u0019Ð\u0085ïF¤\u008eQ?È\u008dsÊ½\u0089`\u0015Ú¼Øºn\u0082+&\u0004uÀvK?#ªsaº]Øÿv\u008a\u0015";
                     int var3 = "²\u0001\u0093°\u008fÚØÏË\u000b\fö}d\u0087'\u0005§\u0084\u0019\u001fÌ\u009bY\rS\u0006\"àn°\u0090¢9W/tîã\u008cHÍâlm\u0097u\u001e\u001f±> kHS®Ï°ÛF\u009cèZ\u0083Ö\u000b\t\u0004\u0001\u001c\u0014\u00897Ï\u009fÌþ%JúôÝõ@¡\u0087çLuÓ\u0007éáS\u0019Ð\u0085ïF¤\u008eQ?È\u008dsÊ½\u0089`\u0015Ú¼Øºn\u0082+&\u0004uÀvK?#ªsaº]Øÿv\u008a\u0015"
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
                                    d = var4;
                                    e = new Integer[19];
                                    short var20 = 23606;
                                    E = 480468;
                                    short var21 = 18702;
                                    S = 160;
                                    long var58 = 134634218488774L ^ var13;
                                    int var41 = -1;
                                    h = var58;
                                    p = class_290.field_1577.getVertexSize();
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = 121370820 - (char)-32731;
                                    int var59 = -121370820 - -((char)-25862);
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/profile_avatar"));
                                    var41 = 121370820 - (char)-32727;
                                    int var60 = 121370820 - (char)-13281;
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/profile_avatar"));
                                    var41 = 121370820 - (char)-32730;
                                    int var61 = -121370820 - -((char)-6342);
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/profile_avatar"));
                                    var41 = 121370820 - (char)-32718;
                                    int var62 = 121370820 - (char)-3836;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("ProfileAvatar", class_10789.field_60031);
                                    var41 = 121370820 - (char)-32717;
                                    int var63 = 121370820 - (char)-12903;
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyTheme", class_10789.field_60031);
                                    var41 = 121370820 - (char)-32729;
                                    int var64 = 121370820 - (char)-3024;
                                    int var82 = (int)var13;
                                    Q = var27.withSampler("Sampler0")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    n = new Matrix4f();
                                    g = new Matrix4f();
                                    t = new Matrix4f();
                                    M = new Matrix4f();
                                    O = new Matrix4f();
                                    z = new Vector3f();
                                    f = new Vector3f();
                                    y = new float[24];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = ",à\u0016\u0017ü\u001d~Â\r\u008cGðÓ\u000bq2";
                                 var3 = ",à\u0016\u0017ü\u001d~Â\r\u008cGðÓ\u000bq2".length();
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

                  var8 = "Ö\u008b<\u009a¨\u0002_³5\u0006lÝÛá[\u0094<²3\r#\u008fÊ§\u008eÚ\u0002\u0019{°¯\u0006\u0095";
                  var10 = "Ö\u008b<\u009a¨\u0002_³5\u0006lÝÛá[\u0094<²3\r#\u008fÊ§\u008eÚ\u0002\u0019{°¯\u0006\u0095".length();
                  var7 = 19;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -1038) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 118;
            case 1 -> 111;
            case 2 -> 49;
            case 3 -> 131;
            case 4 -> 231;
            case 5 -> 150;
            case 6 -> 80;
            case 7 -> 41;
            case 8 -> 45;
            case 9 -> 20;
            case 10 -> 140;
            case 11 -> 8;
            case 12 -> 92;
            case 13 -> 227;
            case 14 -> 82;
            case 15 -> 171;
            case 16 -> 108;
            case 17 -> 39;
            case 18 -> 254;
            case 19 -> 16;
            case 20 -> 153;
            case 21 -> 210;
            case 22 -> 154;
            case 23 -> 79;
            case 24 -> 7;
            case 25 -> 51;
            case 26 -> 38;
            case 27 -> 230;
            case 28 -> 136;
            case 29 -> 152;
            case 30 -> 34;
            case 31 -> 89;
            case 32 -> 221;
            case 33 -> 109;
            case 34 -> 100;
            case 35 -> 190;
            case 36 -> 27;
            case 37 -> 249;
            case 38 -> 146;
            case 39 -> 24;
            case 40 -> 215;
            case 41 -> 52;
            case 42 -> 36;
            case 43 -> 107;
            case 44 -> 5;
            case 45 -> 236;
            case 46 -> 76;
            case 47 -> 229;
            case 48 -> 103;
            case 49 -> 97;
            case 50 -> 95;
            case 51 -> 123;
            case 52 -> 233;
            case 53 -> 28;
            case 54 -> 187;
            case 55 -> 235;
            case 56 -> 96;
            case 57 -> 189;
            case 58 -> 255;
            case 59 -> 253;
            case 60 -> 4;
            case 61 -> 30;
            case 62 -> 57;
            case 63 -> 43;
            case 64 -> 162;
            case 65 -> 70;
            case 66 -> 14;
            case 67 -> 226;
            case 68 -> 121;
            case 69 -> 147;
            case 70 -> 130;
            case 71 -> 9;
            case 72 -> 72;
            case 73 -> 222;
            case 74 -> 177;
            case 75 -> 17;
            case 76 -> 61;
            case 77 -> 129;
            case 78 -> 85;
            case 79 -> 151;
            case 80 -> 63;
            case 81 -> 198;
            case 82 -> 105;
            case 83 -> 46;
            case 84 -> 87;
            case 85 -> 169;
            case 86 -> 50;
            case 87 -> 47;
            case 88 -> 216;
            case 89 -> 219;
            case 90 -> 165;
            case 91 -> 1;
            case 92 -> 213;
            case 93 -> 56;
            case 94 -> 202;
            case 95 -> 113;
            case 96 -> 69;
            case 97 -> 238;
            case 98 -> 206;
            case 99 -> 120;
            case 100 -> 64;
            case 101 -> 193;
            case 102 -> 191;
            case 103 -> 220;
            case 104 -> 135;
            case 105 -> 170;
            case 106 -> 73;
            case 107 -> 192;
            case 108 -> 156;
            case 109 -> 91;
            case 110 -> 25;
            case 111 -> 11;
            case 112 -> 237;
            case 113 -> 90;
            case 114 -> 42;
            case 115 -> 214;
            case 116 -> 141;
            case 117 -> 13;
            case 118 -> 184;
            case 119 -> 185;
            case 120 -> 201;
            case 121 -> 144;
            case 122 -> 65;
            case 123 -> 205;
            case 124 -> 223;
            case 125 -> 142;
            case 126 -> 84;
            case 127 -> 48;
            case 128 -> 125;
            case 129 -> 66;
            case 130 -> 252;
            case 131 -> 180;
            case 132 -> 251;
            case 133 -> 71;
            case 134 -> 127;
            case 135 -> 114;
            case 136 -> 218;
            case 137 -> 182;
            case 138 -> 134;
            case 139 -> 93;
            case 140 -> 181;
            case 141 -> 155;
            case 142 -> 83;
            case 143 -> 102;
            case 144 -> 159;
            case 145 -> 88;
            case 146 -> 208;
            case 147 -> 12;
            case 148 -> 228;
            case 149 -> 173;
            case 150 -> 207;
            case 151 -> 158;
            case 152 -> 200;
            case 153 -> 58;
            case 154 -> 44;
            case 155 -> 116;
            case 156 -> 101;
            case 157 -> 248;
            case 158 -> 149;
            case 159 -> 186;
            case 160 -> 2;
            case 161 -> 175;
            case 162 -> 86;
            case 163 -> 18;
            case 164 -> 217;
            case 165 -> 62;
            case 166 -> 160;
            case 167 -> 199;
            case 168 -> 225;
            case 169 -> 234;
            case 170 -> 161;
            case 171 -> 3;
            case 172 -> 59;
            case 173 -> 239;
            case 174 -> 119;
            case 175 -> 174;
            case 176 -> 68;
            case 177 -> 74;
            case 178 -> 167;
            case 179 -> 195;
            case 180 -> 37;
            case 181 -> 137;
            case 182 -> 132;
            case 183 -> 164;
            case 184 -> 245;
            case 185 -> 6;
            case 186 -> 81;
            case 187 -> 40;
            case 188 -> 78;
            case 189 -> 133;
            case 190 -> 203;
            case 191 -> 55;
            case 192 -> 250;
            case 193 -> 77;
            case 194 -> 122;
            case 195 -> 22;
            case 196 -> 212;
            case 197 -> 179;
            case 198 -> 99;
            case 199 -> 194;
            case 200 -> 21;
            case 201 -> 197;
            case 202 -> 53;
            case 203 -> 168;
            case 204 -> 224;
            case 205 -> 139;
            case 206 -> 211;
            case 207 -> 176;
            case 208 -> 166;
            case 209 -> 188;
            case 210 -> 145;
            case 211 -> 112;
            case 212 -> 26;
            case 213 -> 157;
            case 214 -> 60;
            case 215 -> 128;
            case 216 -> 126;
            case 217 -> 110;
            case 218 -> 0;
            case 219 -> 54;
            case 220 -> 32;
            case 221 -> 138;
            case 222 -> 178;
            case 223 -> 117;
            case 224 -> 247;
            case 225 -> 10;
            case 226 -> 163;
            case 227 -> 67;
            case 228 -> 232;
            case 229 -> 31;
            case 230 -> 240;
            case 231 -> 33;
            case 232 -> 143;
            case 233 -> 75;
            case 234 -> 23;
            case 235 -> 15;
            case 236 -> 243;
            case 237 -> 35;
            case 238 -> 244;
            case 239 -> 183;
            case 240 -> 204;
            case 241 -> 246;
            case 242 -> 98;
            case 243 -> 115;
            case 244 -> 241;
            case 245 -> 124;
            case 246 -> 104;
            case 247 -> 94;
            case 248 -> 19;
            case 249 -> 29;
            case 250 -> 172;
            case 251 -> 209;
            case 252 -> 148;
            case 253 -> 242;
            case 254 -> 196;
            default -> 106;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11662;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   public static final class r {
      public float F;
      public float C;
      public float B;
      public float P;
      public float K;
      public float x;
      public float w = 6.0F;
   }
}
