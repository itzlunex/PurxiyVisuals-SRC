package dev.purxiy.features.cape;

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
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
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

public final class CapePipeline {
   private static final int X;
   private static final int x;
   private static final int I;
   public static final float B = 32.5F;
   private static final RenderPipeline o;
   @Nullable
   private static class_6367 z;
   @Nullable
   private static GpuBuffer b;
   @Nullable
   private static GpuBuffer R;
   @Nullable
   private static ByteBuffer Q;
   @Nullable
   private static ByteBuffer Y;
   @Nullable
   private static String h;
   private static final Matrix4f M;
   private static final Matrix4f H;
   private static final Matrix4f q;
   private static final Matrix4f O;
   private static final Matrix4f k;
   private static final Vector3f t;
   private static final Vector3f K;
   private static final float[] w;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long f;

   private CapePipeline() {
   }

   public static boolean draw(
      GfxAlphaDepth var0, class_8685 var1, CapePipeline.Inner_k var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      long var12 = 120552164421599L;
      long var14 = var12 ^ 70318847228920L;
      long var10001 = var12 ^ 52616029848147L;
      int var16 = (int)((var12 ^ 52616029848147L) >>> 32);
      int var17 = (int)((var12 ^ 52616029848147L) << 32 >>> 56);
      int var18 = (int)(var10001 << 40 >>> 40);
      var10001 = var12 ^ 16312066975172L;
      int var19 = (int)((var12 ^ 16312066975172L) >>> 48);
      int var20 = (int)((var12 ^ 16312066975172L) << 16 >>> 32);
      int var21 = (int)(var10001 << 48 >>> 48);
      long var22 = (var12 ^ 138619288347783L) >>> 16;
      int var24 = (int)((var12 ^ 138619288347783L) << 48 >>> 48);
      if (!(var5 <= 1.0F) && !(var6 <= 1.0F) && !(var7 <= 0.0F) && !(var0.alpha() <= 0.004F)) {
         GpuTextureView var28 = dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var1.comp_1626().comp_3627());
         if (var28 == null) {
            return false;
         } else {
            class_12081 var29 = var1.comp_1627();
            GpuTextureView var30 = var29 == null ? null : dev.purxiy.loader.fabric.bridge.MixinListener_P.view(var29.comp_3627());

            try {
               GpuDevice var31 = RenderSystem.getDevice();
               if (!var31.precompilePipeline(o).isValid()) {
                  return false;
               } else {
                  float var32 = (float)Math.hypot((double)var0.transform().m00(), (double)var0.transform().m01());
                  float var33 = (float)Math.hypot((double)var0.transform().m10(), (double)var0.transform().m11());
                  float var34 = (float)Math.min(4096, var31.getMaxTextureSize());
                  float var35 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var32, var33)), Math.min(var34 / var5, var34 / var6));
                  int var36 = Math.max(1, Math.round(var5 * var35));
                  int var37 = Math.max(1, Math.round(var6 * var35));
                  w(var36, (short)var19, var20, (char)var21, var37);
                  ByteBuffer var38 = Q;
                  var38.clear();
                  int var62 = ((var1.comp_1629() == class_7920.field_41122) ? 1 : 0);
                  dev.purxiy.loader.fabric.bridge.MixinListener_P.e var25 = dev.purxiy.loader.fabric.bridge.MixinListener_P.layers(var1);
                  boolean var26 = ((var62) != 0);
                  int var39 = E(var38, var22, (short)var24, var2, var26, var25);
                  int var40 = var30 != null ? D(var38, var16, var2, (byte)var17, var18) : 0;
                  var38.flip();
                  CommandEncoder var41 = var31.createCommandEncoder();
                  var41.writeToBuffer(b.slice(0L, (long)var38.remaining()), var38);
                  W(var5, var6, var7, var8);
                  float var42 = var9 >= 0.999F ? 1000.0F : -3.0F + var9 * 38.5F;
                  int var43 = ThemeUniforms.tint(-4357889);
                  Std140Builder var44 = Std140Builder.intoBuffer(Y.clear())
                     .putMat4f(q)
                     .putMat4f(H)
                     .putVec4(var42, 3.2F, var11, var10)
                     .putVec4(0.74F * (float)GfxHelper_L.red(var43) / 189.0F, 0.5F * (float)GfxHelper_L.green(var43) / 128.0F, 1.0F * (float)GfxHelper_L.blue(var43) / 255.0F, 0.5F);
                  var41.writeToBuffer(R.slice(), var44.get());
                  GpuBuffer var45 = ThemeUniforms.uniforms();
                  class_12137 var46 = dev.purxiy.loader.fabric.bridge.MixinListener_P.pixels();
                  RenderPass var47 = var41.createRenderPass(() -> {
                     int var10000x = -1560781560 - -((char)-23934);
                     int var10001x = 1560781560 - 19388;
                     int var10002x = (int)var14;
                     return "Purxiy profile avatar";
                  }, z.method_71639(), OptionalInt.of(0), z.method_71640(), OptionalDouble.of(1.0));

                  try {
                     var47.setPipeline(o);
                     int var56 = -1022346000 + -14460;
                     var62 = 1022346000 - 14499;
                     int var69 = (int)var12;
                     var47.setUniform("ProfileAvatar", R);
                     int var57 = -1022346000 + -14464;
                     var62 = 1022346000 - 16551;
                     var69 = (int)var12;
                     var47.setUniform("PurxiyTheme", var45);
                     var47.setVertexBuffer(0, b);
                     int var58 = -1022346000 + -14461;
                     var62 = -1022346000 - -13759;
                     var69 = (int)var12;
                     var47.bindTexture("Sampler0", var28, var46);
                     var47.draw(0, var39);
                     int var59 = -1022346000 + -2046;
                     var62 = (int)var12;
                     dev.purxiy.features.cape.CapePipeline2.metric("drawn");
                     if (var40 > 0) {
                        int var60 = -1022346000 + -14461;
                        var62 = -1022346000 - -13759;
                        var69 = (int)var12;
                        var47.bindTexture("Sampler0", var30, dev.purxiy.loader.fabric.bridge.MixinListener_P.capeSampler(var1));
                        var47.draw(var39, var40);
                        int var61 = 1022346000 - 6159;
                        var62 = (int)var12;
                        dev.purxiy.features.cape.CapePipeline2.metric("drawn");
                     }
                  } catch (Throwable var51) {
                     if (var47 != null) {
                        try {
                           var47.close();
                        } catch (Throwable var50) {
                           var51.addSuppressed(var50);
                        }
                     }

                     throw var51;
                  }

                  if (var47 != null) {
                     var47.close();
                  }

                  var0.image(
                     z.method_71639(),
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
                  h = null;
                  return true;
               }
            } catch (RuntimeException var52) {
               if (!var52.toString().equals(h)) {
                  int var55 = -1022346000 + -14452;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy profile avatar could not render", var52);
               }

               h = var52.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static void W(float var0, float var1, float var2, float var3) {
      float var4 = (float)Math.toRadians(16.0);
      float var5 = var1 / var2;
      float var6 = var5 / (2.0F * (float)Math.tan((double)(var4 / 2.0F)));
      float var7 = (var1 / 2.0F - var3) / var2;
      float var8 = (float)Math.toRadians(7.0);
      M.setPerspective(var4, var0 / var1, Math.max(1.0F, var6 - 60.0F), var6 + 60.0F);
      H.setLookAt(0.0F, var7 + var6 * (float)Math.sin((double)var8), var6 * (float)Math.cos((double)var8), 0.0F, var7, 0.0F, 0.0F, 1.0F, 0.0F);
      M.mul(H, q);
   }

   private static int E(ByteBuffer var0, long var1, short var3, @Nullable CapePipeline.Inner_k var4, boolean var5, dev.purxiy.loader.fabric.bridge.MixinListener_P.e var6) {
      boolean var70 = false;
      long var7;
      long var9;
      int var11;
      int var12;
      int var13;
      byte var23;
      float var26;
      float var27;
      float var28;
      float var29;
      int var30;
      byte var68;
      label169: {
         label172: {
            var7 = var1 << 16 | (long)var3 << 48 >>> 48;
            var9 = var7 ^ 74232745840920L;
            long var10001 = var7 ^ 6303971354380L;
            var11 = (int)((var7 ^ 6303971354380L) >>> 32);
            var12 = (int)((var7 ^ 6303971354380L) << 32 >>> 48);
            var13 = (int)(var10001 << 48 >>> 48);
            long var14 = var7 ^ 96775785797543L;
            float var24 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
            O.identity().translate(0.0F, 24.0F * var24 + var4.c, 0.0F).rotateY(var4.d).scale(var24, -var24, -var24);
            float var25 = var4.q * 20.0F;
            var26 = (float)Math.cos((double)(var25 * 0.09F)) * 0.05F + 0.05F;
            var27 = (float)Math.sin((double)(var25 * 0.067F)) * 0.05F;
            var23 = 0;
            var28 = k(var4.w, var14);
            var29 = 2.55F + 0.32F * (float)Math.sin((double)(var4.q * 9.5F));
            var30 = 0;
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10000 = var6;
            if (var23 == 0) {
               if (var6 == null) {
                  break label172;
               }

               var10000 = var6;
            }

            var68 = ((var10000.fullModel()) ? (byte)1 : (byte)0);
            if (var23 != 0) {
               break label169;
            }

            if (var68 != 0) {
               var68 = 0;
               break label169;
            }
         }

         var68 = 1;
      }

      byte var31;
      float[][] var32;
      label157: {
         label173: {
            var31 = (byte)var68;
            var32 = var31 != 0 ? dev.purxiy.loader.fabric.bridge.MixinListener_P.PIVOT : var6.pivots();
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var69 = var6;
            if (var23 == 0) {
               if (var6 == null) {
                  break label173;
               }

               var69 = var6;
            }

            var70 = var69.rigidHead();
            if (var23 != 0) {
               break label157;
            }

            if (var70) {
               var70 = true;
               break label157;
            }
         }

         var70 = false;
      }

      ByteBuffer var74;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10002;
      byte var10003;
      float var10004;
      float var10005;
      float var10006;
      float var10007;
      float var10008;
      float var10009;
      int var10010;
      label145: {
         label174: {
            boolean var33 = var70;
            r(var32[0][0], var32[0][1], var32[0][2], var33 ? 0.0F : var4.y, var33 ? 0.0F : var4.Y, 0.0F);
            if (var3 > 0) {
               Matrix4f var71 = k;
               if (var23 == 0) {
                  dev.purxiy.loader.fabric.bridge.MixinListener_P.build(k, 0);
                  var68 = var31;
                  if (var1 > 0L) {
                     if (var31 != 0) {
                        var30 += T(var0, -4.0F, var9, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0, 0, 0.0F, 64.0F, 64.0F, 0);
                     }

                     var68 = (byte)(var30);
                  }

                  var74 = var0;
                  var10002 = var6;
                  var10003 = 0;
                  var10004 = -4.0F;
                  var10005 = -8.0F;
                  var10006 = -4.0F;
                  var10007 = 8.0F;
                  var10008 = 8.0F;
                  var10009 = 8.0F;
                  var10010 = var23;
                  if (var3 < 0) {
                     break label145;
                  }

                  if (var23 != 0) {
                     break label174;
                  }

                  var10010 = a(8617, 2105262696237083679L ^ var7);
                  float var16 = 0.5F;
                  byte var17 = 0;
                  int var18 = var10010;
                  float var19 = 8.0F;
                  float var20 = 8.0F;
                  float var21 = 8.0F;
                  float var22 = -4.0F;
                  var30 = var68 + s(var0, var6, 0, -4.0F, -8.0F, var11, var22, (char)var12, var21, var20, var19, (short)var13, var18, var17, var16);
                  r(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                  var71 = k;
               }

               dev.purxiy.loader.fabric.bridge.MixinListener_P.build(var71, 1);
            }

            var68 = var31;
            if (var3 > 0) {
               if (var31 != 0) {
                  var30 += T(
                     var0,
                     -4.0F,
                     var9,
                     0.0F,
                     -2.0F,
                     8.0F,
                     12.0F,
                     4.0F,
                     a(13799, 5139806950211926103L ^ var7),
                     a(19047, 8320802348733745106L ^ var7),
                     0.0F,
                     64.0F,
                     64.0F,
                     0
                  );
               }

               var68 = (byte)(var30);
            }

            var74 = var0;
            var10002 = var6;
            var10003 = 1;
            var10004 = -4.0F;
            var10005 = 0.0F;
            var10006 = -2.0F;
            var10007 = 8.0F;
            var10008 = 12.0F;
            var10009 = 4.0F;
         }

         var10010 = a(19047, 8320802348733745106L ^ var7);
      }

      int var10011 = a(5524, 7121632790487210026L ^ var7);
      float var35 = 0.25F;
      int var38 = var10011;
      int var42 = var10010;
      float var46 = var10009;
      float var50 = var10008;
      float var54 = var10007;
      float var58 = var10006;
      var30 = var68 + s(var74, var10002, var10003, var10004, var10005, var11, var58, (char)var12, var54, var50, var46, (short)var13, var42, var38, var35);
      float var34 = var5 ? 3.0F : 4.0F;
      r(var32[2][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var32[2][1], var32[2][2], J(var27, -0.25F, var28), 0.0F, J(var26, var29, var28));
      var68 = var31;
      if (var23 == 0) {
         if (var31 != 0) {
            var30 += T(
               var0,
               var5 ? -2.0F : -3.0F,
               var9,
               -2.0F,
               -2.0F,
               var34,
               12.0F,
               4.0F,
               a(21170, 3344007643247795981L ^ var7),
               a(19047, 8320802348733745106L ^ var7),
               0.0F,
               64.0F,
               64.0F,
               0
            );
         }

         var68 = (byte)(var30);
      }

      label176: {
         var74 = var0;
         var10002 = var6;
         var10003 = 2;
         var10004 = var5 ? -2.0F : -3.0F;
         var10005 = -2.0F;
         var10006 = -2.0F;
         if (var3 >= 0) {
            var10007 = var34;
            var10008 = 12.0F;
            if (var23 != 0) {
               break label176;
            }

            var10010 = a(21170, 3344007643247795981L ^ var7);
            var10011 = a(5524, 7121632790487210026L ^ var7);
            var35 = 0.25F;
            var38 = var10011;
            var42 = var10010;
            var46 = 4.0F;
            var50 = 12.0F;
            var54 = var34;
         }

         if (var3 > 0) {
            var58 = -2.0F;
            var30 = var68 + s(var0, var6, 2, var10004, -2.0F, var11, var58, (char)var12, var54, var50, var46, (short)var13, var42, var38, var35);
            r(var32[3][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), var32[3][1], var32[3][2], -var27, 0.0F, -var26);
            if (var31 != 0) {
               var30 += T(
                  var0,
                  -1.0F,
                  var9,
                  -2.0F,
                  -2.0F,
                  var34,
                  12.0F,
                  4.0F,
                  a(5524, 7121632790487210026L ^ var7),
                  a(1043, 8141691589953849767L ^ var7),
                  0.0F,
                  64.0F,
                  64.0F,
                  0
               );
            }

            var68 = (byte)(var30);
            var74 = var0;
            var10002 = var6;
            var10003 = 3;
            var10004 = -1.0F;
            var10005 = -2.0F;
            var10006 = -2.0F;
         }

         var10007 = var34;
         var10008 = 12.0F;
      }

      label177: {
         var10009 = 4.0F;
         var10010 = a(2554, 5126839701878047836L ^ var7);
         var10011 = 2554;
         if (var1 >= 0L) {
            var10011 = a(2554, 5126839701878047836L ^ var7);
            float var10012 = 0.25F;
            if (var23 == 0) {
               var35 = 0.25F;
               var38 = var10011;
               var42 = var10010;
               var46 = 4.0F;
               var50 = var10008;
               var54 = var10007;
               var58 = var10006;
               if (var3 > 0) {
                  var30 = var68
                     + s(var74, var10002, var10003, var10004, var10005, var11, var58, (char)var12, var54, var50, var46, (short)var13, var42, var38, var35);
                  r(var32[4][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), var32[4][1], var32[4][2], 0.0F, 0.0F, 0.0F);
                  dev.purxiy.loader.fabric.bridge.MixinListener_P.build(k, 4);
                  if (var31 != 0) {
                     var30 += T(var0, -2.0F, var9, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0, a(19047, 8320802348733745106L ^ var7), 0.0F, 64.0F, 64.0F, 0);
                  }

                  var68 = (byte)(var30);
                  if (var1 <= 0L) {
                     return var30;
                  }

                  var74 = var0;
                  var10002 = var6;
                  var10003 = 4;
                  var10004 = -2.0F;
                  var10005 = 0.0F;
               }

               var10006 = -2.0F;
               if (var23 != 0) {
                  break label177;
               }

               var10007 = 4.0F;
               var10008 = 12.0F;
               var10009 = 4.0F;
               var10010 = 0;
               var10011 = a(5524, 7121632790487210026L ^ var7);
               var10012 = 0.25F;
            }

            var35 = var10012;
         }

         var38 = var10011;
         var42 = var10010;
         var46 = var10009;
         var50 = var10008;
         var54 = var10007;
         var58 = var10006;
         var68 += s(var74, var10002, var10003, var10004, var10005, var11, var58, (char)var12, var54, var50, var46, (short)var13, var42, var38, var35);
         if (var3 >= 0) {
            var30 = var68;
            r(var32[5][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), var32[5][1], var32[5][2], 0.0F, 0.0F, 0.0F);
            dev.purxiy.loader.fabric.bridge.MixinListener_P.build(k, 5);
            if (var31 != 0) {
               var30 += T(
                  var0,
                  -2.0F,
                  var9,
                  0.0F,
                  -2.0F,
                  4.0F,
                  12.0F,
                  4.0F,
                  a(19047, 8320802348733745106L ^ var7),
                  a(2554, 5126839701878047836L ^ var7),
                  0.0F,
                  64.0F,
                  64.0F,
                  0
               );
            }

            var68 = (byte)(var30);
         }

         var74 = var0;
         var10002 = var6;
         var10003 = 5;
         var10004 = -2.0F;
         var10005 = 0.0F;
         var10006 = -2.0F;
      }

      var10011 = a(2554, 5126839701878047836L ^ var7);
      var35 = 0.25F;
      var38 = var10011;
      byte var45 = 0;
      var46 = 4.0F;
      var50 = 12.0F;
      var54 = 4.0F;
      var58 = var10006;
      return var68 + s(var74, var10002, var10003, var10004, var10005, var11, var58, (char)var12, var54, var50, var46, (short)var13, var45, var38, var35);
   }

   private static int s(
      ByteBuffer var0,
      @Nullable dev.purxiy.loader.fabric.bridge.MixinListener_P.e var1,
      int var2,
      float var3,
      float var4,
      int var5,
      float var6,
      char var7,
      float var8,
      float var9,
      float var10,
      short var11,
      int var12,
      int var13,
      float var14
   ) {
      long var15 = (long)var5 << 32 | (long)var7 << 48 >>> 32 | (long)var11 << 48 >>> 48;
      long var17 = var15 ^ 77208102860308L;
      return var1 == null
         ? T(var0, var3, var17, var4, var6, var8, var9, var10, var12, var13, var14, 64.0F, 64.0F, 1)
         : dev.purxiy.loader.fabric.bridge.MixinListener_P.triangles(var0, var1, var2, k);
   }

   private static int D(ByteBuffer var0, int var1, CapePipeline.Inner_k var2, byte var3, int var4) {
      long var5 = (long)var1 << 32 | (long)var3 << 56 >>> 32 | (long)var4 << 40 >>> 40;
      long var7 = var5 ^ 20117203613644L;
      k.set(O);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(k, 1);
      k.translate(0.0F, 0.0F, 2.0F).rotateX((float)Math.toRadians((double)var2.G)).rotateY((float) Math.PI);
      return T(var0, -5.0F, var7, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0, 0, 0.0F, 64.0F, 32.0F, 0);
   }

   private static void r(float var0, float var1, float var2, float var3, float var4, float var5) {
      k.set(O).translate(var0, var1, var2).rotateZYX(var5, var4, var3);
   }

   private static int T(
      ByteBuffer var0,
      float var1,
      long var2,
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
      long var15 = var2 ^ 136319213026927L;
      float var17 = var1 - var11;
      float var18 = var4 - var11;
      float var19 = var5 - var11;
      float var20 = var1 + var6 + var11;
      float var21 = var4 + var7 + var11;
      float var22 = var5 + var8 + var11;
      float[] var23 = w;
      b(var23, 0, var17, var18, var19);
      b(var23, 1, var20, var18, var19);
      b(var23, 2, var20, var21, var19);
      b(var23, 3, var17, var21, var19);
      b(var23, 4, var17, var18, var22);
      b(var23, 5, var20, var18, var22);
      b(var23, a(8981, 2620488567786405813L ^ var2), var20, var21, var22);
      b(var23, a(14597, 4078191419965564326L ^ var2), var17, var21, var22);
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
      var33 += S(var0, 5, 4, 0, 1, var25, var30, var26, var15, var31, 0.0F, -1.0F, 0.0F, var12, var13, var14);
      var33 += S(
         var0,
         2,
         3,
         a(27167, 3729474058386978484L ^ var2),
         a(8981, 2620488567786405813L ^ var2),
         var26,
         var31,
         var27,
         var15,
         var30,
         0.0F,
         1.0F,
         0.0F,
         var12,
         var13,
         var14
      );
      var33 += S(var0, 0, 4, a(27167, 3729474058386978484L ^ var2), 3, var24, var31, var25, var15, var32, -1.0F, 0.0F, 0.0F, var12, var13, var14);
      var33 += S(var0, 1, 0, 3, 2, var25, var31, var26, var15, var32, 0.0F, 0.0F, -1.0F, var12, var13, var14);
      var33 += S(var0, 5, 1, 2, a(8981, 2620488567786405813L ^ var2), var26, var31, var28, var15, var32, 1.0F, 0.0F, 0.0F, var12, var13, var14);
      return var33
         + S(
            var0,
            4,
            5,
            a(8981, 2620488567786405813L ^ var2),
            a(27167, 3729474058386978484L ^ var2),
            var28,
            var31,
            var29,
            var15,
            var32,
            0.0F,
            0.0F,
            1.0F,
            var12,
            var13,
            var14
         );
   }

   private static int S(
      ByteBuffer var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      long var8,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16
   ) {
      long var17 = var8 ^ 139414735849680L;
      k.transformDirection(K.set(var11, var12, var13)).normalize();
      A(var0, var1, var17, var7 / var14, var6 / var15, var16);
      A(var0, var2, var17, var5 / var14, var6 / var15, var16);
      A(var0, var3, var17, var5 / var14, var10 / var15, var16);
      A(var0, var1, var17, var7 / var14, var6 / var15, var16);
      A(var0, var3, var17, var5 / var14, var10 / var15, var16);
      A(var0, var4, var17, var7 / var14, var10 / var15, var16);
      return a(10967, 7455933836496979973L ^ var8);
   }

   private static void A(ByteBuffer var0, int var1, long var2, float var4, float var5, int var6) {
      ByteBuffer var10000;
      int var10001;
      label25: {
         k.transformPosition(t.set(w[var1 * 3], w[var1 * 3 + 1], w[var1 * 3 + 2]));
         boolean var7 = false;
         var0.putFloat(t.x).putFloat(t.y).putFloat(t.z);
         var0.putFloat(var4).putFloat(var5);
         var10000 = var0.put((byte)-1).put((byte)-1);
         if (var2 > 0L) {
            var10001 = -1;
            if (var7) {
               break label25;
            }

            var10000 = var10000.put((byte)-1);
         }

         var10001 = var6;
         if (var2 > 1L) {
            if (var6 == 0) {
               var10001 = 0;
               break label25;
            }

            var10001 = 23294;
         }

         var10001 = a(var10001, 8458801869362933992L ^ var2);
      }

      var10000.put((byte)var10001);
      var0.put((byte)Math.round(K.x * 127.0F)).put((byte)Math.round(K.y * 127.0F)).put((byte)Math.round(K.z * 127.0F)).put((byte)0);
   }

   private static void b(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1 * 3] = var2;
      var0[var1 * 3 + 1] = var3;
      var0[var1 * 3 + 2] = var4;
   }

   private static void w(int var0, short var1, int var2, char var3, int var4) {
      long var5;
      int var7;
      long var8;
      long var10;
      byte var12;
      GpuDevice var13;
      label58: {
         var5 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
         var7 = (int)((var5 ^ 126592540057421L) >>> 32);
         var8 = (var5 ^ 126592540057421L) << 32 >>> 32;
         var10 = var5 ^ 68475741150128L;
         var13 = RenderSystem.getDevice();
         var12 = 0;
         class_6367 var10000 = z;
         if (var12 == 0) {
            if (z == null) {
               z = new class_6367(a(837144090 - (char)-21413, -837144090 - -((char)-17064), (int)var5), var0, var4, true);
               if (var12 == 0) {
                  break label58;
               }
            }

            var10000 = z;
         }

         int var10001;
         label48: {
            label47:
            if (var12 == 0) {
               if (var10000.field_1482 == var0) {
                  var10000 = z;
                  var10001 = var12;
                  if (var3 < 0) {
                     break label48;
                  }

                  if (var12 != 0) {
                     break label47;
                  }

                  if (z.field_1481 == var4) {
                     break label58;
                  }
               }

               var10000 = z;
            }

            var10001 = var0;
         }

         var10000.method_1234(var10001, var4);
      }

      label35: {
         GpuBuffer var14 = R;
         if (var12 == 0) {
            if (R != null) {
               break label35;
            }

            var14 = var13.createBuffer(
               dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1910476320 - 21527, -1910476320 - -((char)-29395), (int)var10)),
               a(1219, 1259716014354319415L ^ var5),
               f
            );
         }

         R = var14;
         Y = MemoryUtil.memAlloc(a(16685, 5282673538496794076L ^ var5));
      }

      ByteBuffer var15 = Q;
      if (var12 == 0) {
         if (Q != null) {
            return;
         }

         var15 = MemoryUtil.memAlloc(a(3619, 7936771791252374233L ^ var5) * X);
      }

      Q = var15;
      b = var13.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
         long var3x = (long)var7 << 32 | var8 << 32 >>> 32;
         return a(-1367060100 - -28021, 1367060100 - 26833, (int)var3x);
      }), a(12645, 8298372403119259035L ^ var5), (long)(a(32691, 5472337760600077140L ^ var5) * X));
   }

   private static float k(float var0, long var1) {
      boolean var3 = false;
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float J(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static void close() {
      int var2 = 0;

      try {
         if (o != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(o);
         }
      } catch (Exception var67) {
         var2++;
      } finally {
         ;
      }

      try {
         if (b != null) {
            b.close();
         }
      } catch (Exception var65) {
         var2++;
      } finally {
         b = null;
      }

      try {
         if (R != null) {
            R.close();
         }
      } catch (Exception var63) {
         var2++;
      } finally {
         R = null;
      }

      try {
         if (Q != null) {
            MemoryUtil.memFree(Q);
         }
      } catch (Exception var61) {
         var2++;
      } finally {
         Q = null;
      }

      try {
         if (Y != null) {
            MemoryUtil.memFree(Y);
         }
      } catch (Exception var59) {
         var2++;
      } finally {
         Y = null;
      }

      if (z != null) {
         z.method_1238();
         z = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("Wardrobe avatar cleanup failed");
      }
   }
   static {
      long var13 = 114519190288509L;
      String[] var11 = new String[17];
      int var9 = 0;
      String var8 = "¥`\u009f#\u0010fT`n@\u0099\u0089z\u0015\u008c%*ê\u0082XÿxÆ\u0010Æê\u009et¹á\u001a\u0007\u0002,å}7Ã\u008bÄ\u0084ÄÖÛóñ<\u0088\u00adp\u001c\u008e¥j\u0011ø.\u0015®\u0086\u0019uÛ%\u0017É^Ì\u0097ß±Ò¼\u0018!)E\u008c(\u0005Î£´9\u0018\u001c«{¹ÊÏÒ\u00957\u000e\u0013\u009d$ð\u00ad\u0094÷$Ôå3<@2©\"°s¶&ðFÒm¢&8©»À+^&âN\u001e\u007fé\u008e\u0094Q´\u009f9\u008fdËE´\t¥\u0085\u0091thh!s\u0017wJ\u0004n?è`wj³óÊ¡º¹\u009cm=Â\u000e\u009c¦ñ\b@\u009a¸h\u0016\u0093YÀ\u0013;Bþ©a\t\u009c{#`¤\u0080¯°|Ð§0Ñ\u000bÖI\u0016\u008c:\u001a_6º*ý\b`\u0088¼*\u0096ÛIÉ\u0015.^\tnÙFW¥VA\u0096n\u0091ä¸Þ¡ñU\u0097*\u000bFw\u0004Kxâ\u0017)³ÉÜ\r\u008dw`²J\u0015`IYÅá91\rà\u0003Í<ÿÄÖs\u008f\u0082;Ñj";
      int var10 = "¥`\u009f#\u0010fT`n@\u0099\u0089z\u0015\u008c%*ê\u0082XÿxÆ\u0010Æê\u009et¹á\u001a\u0007\u0002,å}7Ã\u008bÄ\u0084ÄÖÛóñ<\u0088\u00adp\u001c\u008e¥j\u0011ø.\u0015®\u0086\u0019uÛ%\u0017É^Ì\u0097ß±Ò¼\u0018!)E\u008c(\u0005Î£´9\u0018\u001c«{¹ÊÏÒ\u00957\u000e\u0013\u009d$ð\u00ad\u0094÷$Ôå3<@2©\"°s¶&ðFÒm¢&8©»À+^&âN\u001e\u007fé\u008e\u0094Q´\u009f9\u008fdËE´\t¥\u0085\u0091thh!s\u0017wJ\u0004n?è`wj³óÊ¡º¹\u009cm=Â\u000e\u009c¦ñ\b@\u009a¸h\u0016\u0093YÀ\u0013;Bþ©a\t\u009c{#`¤\u0080¯°|Ð§0Ñ\u000bÖI\u0016\u008c:\u001a_6º*ý\b`\u0088¼*\u0096ÛIÉ\u0015.^\tnÙFW¥VA\u0096n\u0091ä¸Þ¡ñU\u0097*\u000bFw\u0004Kxâ\u0017)³ÉÜ\r\u008dw`²J\u0015`IYÅá91\rà\u0003Í<ÿÄÖs\u008f\u0082;Ñj"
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
                     case 0 -> 70;
                     case 1 -> 75;
                     case 2 -> 44;
                     case 3 -> 111;
                     case 4 -> 40;
                     case 5 -> 104;
                     default -> 13;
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
                     a = var11;
                     c = new String[17];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "Á;p6/Ë:²\u0094´9\u000bìµôç^Ò jÞ \u009f\u001a\u0091]7X,Ç:ÙsýHÀ\u0007@\u000bb|Ë\u0084:Q\u0006ä\u0095:7Õ¾sÇÿ\u001a\u008b¡/\u009aWuÔ\u008eh\u000b($[@òÝ½Ë>\u008a¸a\u000fÕ¥\u0096~\f\u0007ô«/¿¡ÏX\u008bÎì\u0000\u009b=¶á:¤\u001d\u008e\u008aùU\u008eíEäk\u008d\u0083®\u001eöeçÄjGD\u0080\u0097R\u0087\u009cÕìá\u001cJ3\u0095æ";
                     int var3 = "Á;p6/Ë:²\u0094´9\u000bìµôç^Ò jÞ \u009f\u001a\u0091]7X,Ç:ÙsýHÀ\u0007@\u000bb|Ë\u0084:Q\u0006ä\u0095:7Õ¾sÇÿ\u001a\u008b¡/\u009aWuÔ\u008eh\u000b($[@òÝ½Ë>\u008a¸a\u000fÕ¥\u0096~\f\u0007ô«/¿¡ÏX\u008bÎì\u0000\u009b=¶á:¤\u001d\u008e\u008aùU\u008eíEäk\u008d\u0083®\u001eöeçÄjGD\u0080\u0097R\u0087\u009cÕìá\u001cJ3\u0095æ"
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
                                    short var20 = 23035;
                                    x = 160;
                                    short var21 = 6288;
                                    I = 480468;
                                    long var58 = 114519190288605L ^ var13;
                                    int var41 = -1;
                                    f = var58;
                                    X = class_290.field_1577.getVertexSize();
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = 1817678760 + 16437;
                                    int var59 = 1817678760 + 23860;
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/profile_avatar"));
                                    var41 = 1817678760 + 16419;
                                    int var60 = 1817678760 + 20510;
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/profile_avatar"));
                                    var41 = 1817678760 + 16427;
                                    int var61 = -1817678760 - -280;
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/profile_avatar"));
                                    var41 = 1817678760 + 16429;
                                    int var62 = 1817678760 + 8847;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("ProfileAvatar", class_10789.field_60031);
                                    var41 = 1817678760 + 16431;
                                    int var63 = -1817678760 + -305;
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyTheme", class_10789.field_60031);
                                    var41 = 1817678760 + 16436;
                                    int var64 = -1817678760 + -21930;
                                    int var82 = (int)var13;
                                    o = var27.withSampler("Sampler0")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    M = new Matrix4f();
                                    H = new Matrix4f();
                                    q = new Matrix4f();
                                    O = new Matrix4f();
                                    k = new Matrix4f();
                                    t = new Vector3f();
                                    K = new Vector3f();
                                    w = new float[24];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0007~\u00932\u00ad6\u0014QP\u0010`^Ìø·I";
                                 var3 = "\u0007~\u00932\u00ad6\u0014QP\u0010`^Ìø·I".length();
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

                  var8 = "Úg6¡H\u0013ãÂå¹\u0002\u000bð;®h\u0015\u0081\u0099\u0090ºÔ\u007f°Ê";
                  var10 = "Úg6¡H\u0013ãÂå¹\u0002\u000bð;®h\u0015\u0081\u0099\u0090ºÔ\u007f°Ê".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -5210) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 10;
            case 1 -> 173;
            case 2 -> 32;
            case 3 -> 209;
            case 4 -> 187;
            case 5 -> 82;
            case 6 -> 126;
            case 7 -> 232;
            case 8 -> 144;
            case 9 -> 29;
            case 10 -> 73;
            case 11 -> 122;
            case 12 -> 110;
            case 13 -> 61;
            case 14 -> 36;
            case 15 -> 114;
            case 16 -> 9;
            case 17 -> 98;
            case 18 -> 100;
            case 19 -> 72;
            case 20 -> 90;
            case 21 -> 66;
            case 22 -> 112;
            case 23 -> 242;
            case 24 -> 167;
            case 25 -> 97;
            case 26 -> 85;
            case 27 -> 43;
            case 28 -> 67;
            case 29 -> 168;
            case 30 -> 51;
            case 31 -> 78;
            case 32 -> 33;
            case 33 -> 106;
            case 34 -> 132;
            case 35 -> 192;
            case 36 -> 92;
            case 37 -> 47;
            case 38 -> 251;
            case 39 -> 214;
            case 40 -> 137;
            case 41 -> 255;
            case 42 -> 134;
            case 43 -> 70;
            case 44 -> 113;
            case 45 -> 170;
            case 46 -> 69;
            case 47 -> 196;
            case 48 -> 219;
            case 49 -> 96;
            case 50 -> 57;
            case 51 -> 201;
            case 52 -> 21;
            case 53 -> 189;
            case 54 -> 64;
            case 55 -> 56;
            case 56 -> 3;
            case 57 -> 5;
            case 58 -> 166;
            case 59 -> 128;
            case 60 -> 39;
            case 61 -> 87;
            case 62 -> 22;
            case 63 -> 213;
            case 64 -> 159;
            case 65 -> 212;
            case 66 -> 145;
            case 67 -> 200;
            case 68 -> 4;
            case 69 -> 195;
            case 70 -> 31;
            case 71 -> 49;
            case 72 -> 218;
            case 73 -> 19;
            case 74 -> 37;
            case 75 -> 185;
            case 76 -> 182;
            case 77 -> 226;
            case 78 -> 146;
            case 79 -> 95;
            case 80 -> 133;
            case 81 -> 38;
            case 82 -> 247;
            case 83 -> 17;
            case 84 -> 52;
            case 85 -> 149;
            case 86 -> 152;
            case 87 -> 27;
            case 88 -> 42;
            case 89 -> 94;
            case 90 -> 0;
            case 91 -> 205;
            case 92 -> 143;
            case 93 -> 164;
            case 94 -> 130;
            case 95 -> 180;
            case 96 -> 45;
            case 97 -> 20;
            case 98 -> 77;
            case 99 -> 138;
            case 100 -> 194;
            case 101 -> 215;
            case 102 -> 199;
            case 103 -> 93;
            case 104 -> 227;
            case 105 -> 156;
            case 106 -> 111;
            case 107 -> 140;
            case 108 -> 175;
            case 109 -> 124;
            case 110 -> 169;
            case 111 -> 108;
            case 112 -> 105;
            case 113 -> 7;
            case 114 -> 1;
            case 115 -> 157;
            case 116 -> 184;
            case 117 -> 181;
            case 118 -> 14;
            case 119 -> 139;
            case 120 -> 240;
            case 121 -> 225;
            case 122 -> 165;
            case 123 -> 160;
            case 124 -> 217;
            case 125 -> 239;
            case 126 -> 190;
            case 127 -> 204;
            case 128 -> 248;
            case 129 -> 153;
            case 130 -> 86;
            case 131 -> 221;
            case 132 -> 8;
            case 133 -> 244;
            case 134 -> 117;
            case 135 -> 208;
            case 136 -> 65;
            case 137 -> 158;
            case 138 -> 241;
            case 139 -> 207;
            case 140 -> 148;
            case 141 -> 203;
            case 142 -> 35;
            case 143 -> 24;
            case 144 -> 246;
            case 145 -> 211;
            case 146 -> 123;
            case 147 -> 99;
            case 148 -> 125;
            case 149 -> 234;
            case 150 -> 74;
            case 151 -> 2;
            case 152 -> 60;
            case 153 -> 101;
            case 154 -> 55;
            case 155 -> 202;
            case 156 -> 230;
            case 157 -> 129;
            case 158 -> 197;
            case 159 -> 44;
            case 160 -> 163;
            case 161 -> 83;
            case 162 -> 252;
            case 163 -> 250;
            case 164 -> 231;
            case 165 -> 245;
            case 166 -> 84;
            case 167 -> 254;
            case 168 -> 150;
            case 169 -> 161;
            case 170 -> 75;
            case 171 -> 172;
            case 172 -> 191;
            case 173 -> 63;
            case 174 -> 253;
            case 175 -> 198;
            case 176 -> 80;
            case 177 -> 179;
            case 178 -> 15;
            case 179 -> 210;
            case 180 -> 151;
            case 181 -> 34;
            case 182 -> 186;
            case 183 -> 188;
            case 184 -> 193;
            case 185 -> 89;
            case 186 -> 28;
            case 187 -> 12;
            case 188 -> 183;
            case 189 -> 13;
            case 190 -> 53;
            case 191 -> 162;
            case 192 -> 224;
            case 193 -> 76;
            case 194 -> 154;
            case 195 -> 249;
            case 196 -> 68;
            case 197 -> 174;
            case 198 -> 228;
            case 199 -> 58;
            case 200 -> 223;
            case 201 -> 176;
            case 202 -> 177;
            case 203 -> 23;
            case 204 -> 62;
            case 205 -> 131;
            case 206 -> 229;
            case 207 -> 18;
            case 208 -> 147;
            case 209 -> 50;
            case 210 -> 238;
            case 211 -> 54;
            case 212 -> 136;
            case 213 -> 16;
            case 214 -> 88;
            case 215 -> 127;
            case 216 -> 40;
            case 217 -> 118;
            case 218 -> 102;
            case 219 -> 26;
            case 220 -> 237;
            case 221 -> 236;
            case 222 -> 41;
            case 223 -> 135;
            case 224 -> 103;
            case 225 -> 178;
            case 226 -> 91;
            case 227 -> 79;
            case 228 -> 222;
            case 229 -> 116;
            case 230 -> 11;
            case 231 -> 141;
            case 232 -> 109;
            case 233 -> 71;
            case 234 -> 107;
            case 235 -> 142;
            case 236 -> 119;
            case 237 -> 233;
            case 238 -> 46;
            case 239 -> 59;
            case 240 -> 115;
            case 241 -> 243;
            case 242 -> 121;
            case 243 -> 81;
            case 244 -> 6;
            case 245 -> 155;
            case 246 -> 25;
            case 247 -> 48;
            case 248 -> 120;
            case 249 -> 30;
            case 250 -> 171;
            case 251 -> 235;
            case 252 -> 220;
            case 253 -> 206;
            case 254 -> 216;
            default -> 104;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1772;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   public static final class Inner_k {
      public float d;
      public float Y;
      public float y;
      public float q;
      public float w;
      public float c;
      public float G = 6.0F;
   }
}
