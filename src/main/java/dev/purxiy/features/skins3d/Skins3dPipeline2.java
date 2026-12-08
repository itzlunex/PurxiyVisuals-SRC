package dev.purxiy.features.skins3d;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1011;
import net.minecraft.class_10789;
import net.minecraft.class_12206;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_3532;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class Skins3dPipeline2 {
   private static final int x;
   static final RenderPipeline q;
   static final RenderPipeline D;
   @Nullable
   private static GpuBuffer w;
   @Nullable
   private static GpuBuffer N;
   @Nullable
   private static GpuBuffer L;
   @Nullable
   private static ByteBuffer i;
   @Nullable
   private static ByteBuffer F;
   @Nullable
   private static ByteBuffer k;
   private static final int R;
   private static final float e = 0.022F;
   @Nullable
   private static Skins3dPipeline2.Inner_a S;
   @Nullable
   private static Skins3dPipeline2.Inner_a E;
   @Nullable
   private static int[] f;
   @Nullable
   private static String h;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long g;

   private Skins3dPipeline2() {
   }

   private static RenderPipeline b(long var0, boolean var2) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      String var10001 = var2 ? a(-493216410 - -((char)-15709), 493216410 - (char)-18170, (int)var0) : "";
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/spider_mask" + var10001));
      int var10 = -493216410 - -((char)-15714);
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mount"));
      int var11 = -493216410 - -((char)-15695);
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mount"));
      int var12 = -493216410 - -((char)-15710);
      var10000 = var10000.withUniform("DynamicTransforms", class_10789.field_60031);
      int var13 = -493216410 - -((char)-15697);
      var10000 = var10000.withUniform("Projection", class_10789.field_60031);
      int var14 = -493216410 - -((char)-15713);
      var10000 = var10000.withUniform("Fog", class_10789.field_60031);
      int var15 = -493216410 - -((char)-15711);
      Builder var3 = var10000.withUniform("PurxiyMount", class_10789.field_60031)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(!var2)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27379);
      if (var2) {
         int var16 = -493216410 - -((char)-15703);
         var3.withShaderDefine("CONTACT_SHADOW").withBlend(BlendFunction.TRANSLUCENT);
      } else {
         var3.withoutBlend();
      }

      return var3.build();
   }

   public static void render(WorldRenderContext var0) {
      long var1 = 77552805182487L;
      long var3 = var1 ^ 77845903399591L;
      long var5 = var1 ^ 40229652183241L;
      long var7 = var1 ^ 140308861961228L;
      long var10001 = var1 ^ 63037201069075L;
      int var9 = (int)((var1 ^ 63037201069075L) >>> 48);
      int var10 = (int)((var1 ^ 63037201069075L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      class_310 var12 = class_310.method_1551();
      if (var12.field_1687 != null && var12.field_1724 != null) {
         float var13 = var12.method_61966().method_60637(false);
         Skins3dSounds.q var14 = dev.purxiy.features.skins3d.Skins3dSounds.visual(var13);
         if (var14 != null) {
            class_243 var15 = var0.worldState().field_63082.field_63078;
            Skins3dSounds.y var16 = dev.purxiy.features.skins3d.Skins3dSounds.web(var13);
            if (!(var14.position().method_1025(var15) > 4096.0) && var12.field_1687.method_22340(class_2338.method_49638(var14.position()))) {
               try {
                  GpuDevice var17 = RenderSystem.getDevice();
                  if (!var17.precompilePipeline(q).isValid()) {
                     return;
                  }

                  Skins3dPipeline2.Inner_a var18 = v(var3, var14.shell());
                  if (var18 == null) {
                     return;
                  }

                  if (w == null) {
                     w = var17.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                        int var10001x = 424142520 - 23821;
                        int var10002x = (int)var5;
                        return "Spider mask world material";
                     }), 136, 112L);
                     i = MemoryUtil.memAlloc(112);
                  }

                  class_243 var19 = var14.position().method_1020(var15);
                  float var20 = SkinPreset.B.t * 0.9375F;
                  Matrix4f var21 = new Matrix4f()
                     .translation((float)var19.field_1352, (float)var19.field_1351 + 0.004F, (float)var19.field_1350)
                     .rotateY(var14.yaw())
                     .rotateX(var14.pitch())
                     .rotateZ(var14.roll())
                     .scale(var20, var20 * var14.squash(), var20);
                  class_2338 var22 = class_2338.method_49638(var14.position().method_1031(0.0, 0.15, 0.0));
                  float var23 = (float)var12.field_1687.method_8314(class_1944.field_9284, var22) / 15.0F;
                  float var24 = (float)var12.field_1687.method_8314(class_1944.field_9282, var22) / 15.0F;
                  float var25 = (Float)var12.field_1773.method_19418().method_75756().method_75689(class_12206.field_64340, var13) * (float) (Math.PI / 180.0);
                  float var26 = var12.field_1687.method_8597().comp_642()
                     ? Math.clamp(class_3532.method_15362((double)var25) * 3.0F + 0.25F, 0.0F, 1.0F)
                     : 0.0F;
                  Vector3f var27 = new Vector3f(
                        -class_3532.method_15374((double)var25), Math.max(0.28F, Math.abs(class_3532.method_15362((double)var25))), 0.35F
                     )
                     .normalize();
                  CommandEncoder var28 = var17.createCommandEncoder();
                  var28.writeToBuffer(
                     w.slice(),
                     Std140Builder.intoBuffer(i.clear())
                        .putMat4f(var21)
                        .putVec4(var27.x, var27.y, var27.z, var26)
                        .putVec4(var23, var24, var12.field_1687.method_8430(var13), 0.0F)
                        .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
                        .get()
                  );
                  GpuBufferSlice var29 = RenderSystem.getDynamicUniforms()
                     .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
                  class_276 var30 = var12.method_1522();
                  if (var30.method_71639() == null || var30.method_71640() == null) {
                     return;
                  }

                  RenderPass var31 = var28.createRenderPass(() -> {
                     int var10001x = 1736022150 - (char)-19384;
                     int var10002x = (int)var7;
                     return "Spider-Man cloth mask";
                  }, var30.method_71639(), OptionalInt.empty(), var30.method_71640(), OptionalDouble.empty());

                  try {
                     var31.setVertexBuffer(0, var18.W);
                     if (var18.Y > 0 && dev.purxiy.features.skins3d.Skins3dSounds.resting()) {
                        var31.setPipeline(D);
                        RenderSystem.bindDefaultUniforms(var31);
                        int var39 = 1419357030 - (char)-123;
                        int var43 = -1419357030 - -((char)-13342);
                        int var47 = (int)var1;
                        var31.setUniform("DynamicTransforms", var29);
                        int var40 = 1419357030 - (char)-129;
                        var43 = 1419357030 - (char)-18650;
                        var47 = (int)var1;
                        var31.setUniform("PurxiyMount", w);
                        var31.draw(0, var18.Y);
                     }

                     var31.setPipeline(q);
                     RenderSystem.bindDefaultUniforms(var31);
                     int var41 = 1419357030 - (char)-137;
                     int var45 = -1419225960 + -((char)-5572);
                     int var49 = (int)var1;
                     var31.setUniform("DynamicTransforms", var29);
                     int var42 = 1419357030 - (char)-122;
                     var45 = -1419357030 - -((char)-20703);
                     var49 = (int)var1;
                     var31.setUniform("PurxiyMount", w);
                     var31.draw(var18.Y, var18.f - var18.Y);
                  } catch (Throwable var35) {
                     if (var31 != null) {
                        try {
                           var31.close();
                        } catch (Throwable var34) {
                           var35.addSuppressed(var34);
                        }
                     }

                     throw var35;
                  }

                  if (var31 != null) {
                     var31.close();
                  }

                  if (var16 != null && var16.strength() > 0.0F) {
                     q(var28, var17, var16, var15, (char)var9, var27, var10, var26, var23, (char)var11, var24, var12, var13, var30);
                  }

                  class_276 var37 = var0.worldRenderer().method_29360();
                  if (var37 != null) {
                     var37.method_29329(var30);
                  }

                  h = null;
               } catch (RuntimeException var36) {
                  if (!var36.toString().equals(h)) {
                     h = var36.toString();
                     int var38 = 1419357030 - (char)-131;
                     dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not draw Spider-Man's cloth mask", var36);
                  }
               }
            }
         }
      }
   }

   @Nullable
   private static Skins3dPipeline2.Inner_a v(long var0, boolean var2) {
      int var18 = 0;
      int var2x = 0;
      int var3x = 0;
      long var3 = var0 ^ 106815228183831L;
      long var10001 = var0 ^ 102412469663310L;
      int var5 = (int)((var0 ^ 102412469663310L) >>> 32);
      int var6 = (int)((var0 ^ 102412469663310L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      boolean var8 = false;
      Skins3dPipeline2.Inner_a var9 = var2 ? S : E;
      if (var9 != null) {
         return var9;
      } else {
         Skins3dISO885912.Inner_r var10 = Skins3dNotA64x64Skin.model(var2 ? SkinPreset.H : SkinPreset.q);
         if (var10 == null) {
            return null;
         } else {
            if (f == null) {
               try {
                  class_3300 var10000 = class_310.method_1551().method_1478();
                  int var54 = -1108065780 + -20673;

                  try (InputStream var11 = var10000.getResourceOrThrow(dev.purxiy.loader.fabric.bridge.RenderBridge.id("textures/skins3d/spiderman.png")).method_14482()) {
                     class_1011 var12 = class_1011.method_4309(var11);

                     try {
                        f = var12.method_61942();
                     } catch (Throwable var34) {
                        if (var12 != null) {
                           try {
                              var12.close();
                           } catch (Throwable var33) {
                              var34.addSuppressed(var33);
                           }
                        }

                        throw var34;
                     }

                     if (var12 != null) {
                        var12.close();
                     }
                  }
               } catch (IOException var37) {
                  throw new UncheckedIOException(var37);
               }
            }

            Skins3dISO885912.Inner_o var39 = var10.R[0];
            byte var49;
            if (var2) {
               var49 = (byte)(0);
            } else {
               var49 = (byte)(4664);
               var10001 = 4602087038601563175L ^ var0;
               var49 = 6;
            }

            byte var40 = (byte)var49;
            short var56 = 30226;
            long var61 = 1908951306039191560L ^ var0;
            int var13 = var39.p * 6 + var40;
            ByteBuffer var14 = MemoryUtil.memAlloc(var13 * x);

            Skins3dPipeline2.Inner_a var44;
            try {
               if (var40 > 0) {
                  var49 = (byte)(30226);
                  var10001 = 1908951306039191560L ^ var0;

                  for (int _f_var18 : new int[]{0, 1, 2, 0, 2, 3}) {
                     float var19 = var18 != 0 && var18 != 3 ? 0.24F : -0.24F;
                     float var20 = var18 < 2 ? -0.32F : 0.32F;
                     float var10006 = var19 / 0.24F;
                     float var10007 = var20 / 0.32F;
                     short var10008 = 28169;
                     long var10009 = 1591985837019066386L ^ var0;
                     m(var3, var14, var19, 0.001F, var20, var10006, var10007, 1694498816, 0, 1, 0);
                     if (false) {
                        break;
                     }
                  }
               }

               int var41 = 0;

               while (true) {
                  if (var41 < var39.p) {
                     int[] var52 = f;
                     int var58 = var39.texelV(var41);
                     short var62 = 2707;
                     long var65 = 1366023871836394630L ^ var0;
                     int var43 = var52[var58 * 64 + var39.texelU(var41)];
                     int[] var45 = Skins3dISO885912.C[var39.normal(var41)];
                     short var59 = 30226;
                     var61 = 1908951306039191560L ^ var0;
                     int[] var46 = new int[]{0, 1, 2, 0, 2, 3};
                     if (false) {
                        break;
                     }

                     for (int var21 : var46) {
                        float var22 = var39.coordinate(var41, var21, 0, 0.0F) / 16.0F;
                        float var23 = -(var39.coordinate(var41, var21, 1, 0.0F) + (var2 ? 3.8F : 0.0F)) / 16.0F;
                        float var24 = var39.coordinate(var41, var21, 2, 0.0F) / 16.0F;
                        m(var3, var14, var22, var23, var24, 0.0F, 0.015F, var43, var45[0], -var45[1], var45[2]);
                        if (false) {
                           break;
                        }
                     }

                     var41++;
                     if (true) {
                        continue;
                     }
                  }

                  var14.flip();
                  break;
               }

               GpuDevice var53 = RenderSystem.getDevice();
               Supplier var60 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  long var4 = (long)var5 << 32 | (long)var2x << 48 >>> 32 | (long)var3x << 48 >>> 48;
                  return a(2133557460 + (char)-31176, 2133557460 + (char)-12623, (int)var4) + var2;
               });
               short var64 = 23064;
               long var66 = 8329491179998331919L ^ var0;
               GpuBuffer var42 = var53.createBuffer(var60, 32, var14);
               var9 = new Skins3dPipeline2.Inner_a(var42, var13, var40);
               if (var2) {
                  S = var9;
               } else {
                  E = var9;
               }

               var44 = var9;
            } finally {
               MemoryUtil.memFree(var14);
            }

            return var44;
         }
      }
   }

   private static void m(long var0, ByteBuffer var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11) {
      var2.putFloat(var3).putFloat(var4).putFloat(var5).putFloat(var6).putFloat(var7);
      short var10002 = 4145;
      long var10003 = 8030846755511929655L ^ var0;
      ByteBuffer var10000 = var2.put((byte)(var8 >> 16));
      var10002 = 12338;
      var10003 = 5866821325059926835L ^ var0;
      var10000 = var10000.put((byte)(var8 >> 8)).put((byte)var8);
      var10002 = 9822;
      var10003 = 933666442022600013L ^ var0;
      var10000.put((byte)(var8 >>> 24));
      var10002 = 3370;
      var10003 = 712898872951936558L ^ var0;
      var10000 = var2.put((byte)(var9 * 127));
      var10002 = 25465;
      var10003 = 1470370548867463280L ^ var0;
      var10000 = var10000.put((byte)(var10 * 127));
      var10002 = 25465;
      var10003 = 1470370548867463280L ^ var0;
      var10000.put((byte)(var11 * 127)).put((byte)0);
   }
   private static void q(
      CommandEncoder var0,
      GpuDevice var1,
      Skins3dSounds.y var2,
      class_243 var3,
      char var4,
      Vector3f var5,
      int var6,
      float var7,
      float var8,
      char var9,
      float var10,
      class_310 var11,
      float var12,
      class_276 var13
   ) {
      Throwable var48 = null;
      long var14;
      long var20;
      int var23;
      label116: {
         var14 = (long)var4 << 48 | (long)var6 << 32 >>> 16 | (long)var9 << 48 >>> 48;
         long var16 = var14 ^ 37935201136139L;
         long var18 = var14 ^ 131381633820160L;
         var20 = var14 ^ 32985770246366L;
         boolean var22 = false;
         var23 = a(28415, 4949742149432843859L ^ var14);
         if (true) {
            GpuBuffer var10000 = N;
            if (var4 >= 0) {
               if (N != null) {
                  break label116;
               }

               N = var1.createBuffer(
                  dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(-749589330 - -((char)-31427), -749589330 - -((char)-23572), (int)var16)),
                  a(4862, 3413733040253166159L ^ var14),
                  (long)(var23 * x)
               );
               F = MemoryUtil.memAlloc(var23 * x);
               var10000 = var1.createBuffer(
                  dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(50330880 - 17163, 50330880 - 14358, (int)var18)), a(4071, 5268235845953453903L ^ var14), g
               );
            }

            L = var10000;
         }

         k = MemoryUtil.memAlloc(a(27869, 4092638840285994100L ^ var14));
      }

      class_243 var24 = var2.from().method_1020(var3);
      class_243 var25 = var2.to().method_1020(var3);
      class_243 var26 = var25.method_1020(var24);
      double var27 = var26.method_1033();
      if (!(var27 < 0.001)) {
         ByteBuffer var29 = F.clear();
         float var30 = 0.022F * (0.5F + 0.5F * var2.strength());
         int var31 = 0;

         label107:
         while (true) {
            if (var31 >= a(24603, 4793704946729193640L ^ var14)) {
               if (var9 > 0) {
                  var29.flip();
                  var0.writeToBuffer(N.slice(), var29);
                  var0.writeToBuffer(
                     L.slice(),
                     Std140Builder.intoBuffer(k.clear())
                        .putMat4f(new Matrix4f())
                        .putVec4(var5.x, var5.y, var5.z, var7)
                        .putVec4(var8, var10, var11.field_1687.method_8430(var12), 0.0F)
                        .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
                        .get()
                  );
               }
               break;
            }

            class_243 var32 = a(var24, var26, var27, (float)var31 / 12.0F);
            class_243 var33 = a(var24, var26, var27, (float)(var31 + 1) / 12.0F);
            if (false) {
               break;
            }

            class_243 var34;
            label102: {
               label101: {
                  var34 = var33.method_1020(var32).method_1036(var32).method_1029().method_1021((double)var30);
                  double var45 = var34.field_1352;
                  if (var4 >= 0) {
                     if (!Double.isFinite(var34.field_1352)) {
                        break label101;
                     }

                     var45 = var34.method_1027();
                  }

                  if (!(var45 < 1.0E-12)) {
                     break label102;
                  }
               }

               var34 = new class_243((double)var30, 0.0, 0.0);
            }

            class_243[] var35 = new class_243[]{var32.method_1020(var34), var32.method_1019(var34), var33.method_1019(var34), var33.method_1020(var34)};
            int[] var46 = new int[a(30226, 1908834105297635004L ^ var14)];
            var46[0] = 0;
            var46[1] = 1;
            var46[2] = 2;
            var46[3] = 0;
            var46[4] = 2;
            var46[5] = 3;
            int[] var36 = var46;
            int var37 = var36.length;
            int var38 = 0;

            while (var38 < var37) {
               int var39 = var36[var38];
               if (var9 < 0) {
                  break label107;
               }

               var29.putFloat((float)var35[var39].field_1352)
                  .putFloat((float)var35[var39].field_1351)
                  .putFloat((float)var35[var39].field_1350)
                  .putFloat(0.0F)
                  .putFloat(0.015F);
               var29.put((byte)a(14542, 5533922115426371683L ^ var14))
                  .put((byte)a(12880, 2286314098961007350L ^ var14))
                  .put((byte)a(16835, 7010461043525857635L ^ var14))
                  .put((byte)-1);
               var29.put((byte)0).put((byte)a(25465, 1470373070900958163L ^ var14)).put((byte)0).put((byte)0);
               var38++;
               if (false) {
                  break;
               }
            }

            if (var6 < 0) {
               break;
            }

            var31++;
         }

         RenderPass var43 = var0.createRenderPass(
            () -> a(-1334030460 - -((char)-28772), 1334030460 - 32161, (int)var20),
            var13.method_71639(),
            OptionalInt.empty(),
            var13.method_71640(),
            OptionalDouble.empty()
         );

         RenderPass var50;
         label121: {
            label77: {
               try {
                  var50 = var43;
                  if (var6 <= 0) {
                     break label77;
                  }

                  var43.setVertexBuffer(0, N);
                  var43.setPipeline(q);
                  if (false) {
                     return;
                  }

                  var50 = var43;
                  if (var6 <= 0) {
                     break label121;
                  }

                  RenderSystem.bindDefaultUniforms(var43);
                  var43.setUniform(
                     a(-1453173090 - -18782, 1453173090 - 19219, (int)var14),
                     RenderSystem.getDynamicUniforms().method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f())
                  );
                  var43.setUniform(a(-1453173090 - -18773, 1453173090 - 29114, (int)var14), L);
                  var43.draw(0, var23);
               } catch (Throwable var42) {
                  label62: {
                     var50 = var43;
                     if (var6 > 0) {
                        if (var43 == null) {
                           throw var42;
                        }

                        try {
                           var50 = var43;
                        } catch (Throwable var41) {
                           var48 = var41;
                           boolean var10001 = false;
                           break label62;
                        }
                     }

                     try {
                        var50.close();
                        throw var42;
                     } catch (Throwable var40) {
                        var48 = var40;
                        boolean var51 = false;
                     }
                  }

                  Throwable var44 = var48;
                  var42.addSuppressed(var44);
                  throw var42;
               }

               var50 = var43;
            }

            if (var50 == null) {
               return;
            }

            var50 = var43;
         }

         var50.close();
      }
   }

   private static class_243 a(class_243 var0, class_243 var1, double var2, float var4) {
      double var5 = Math.sin(Math.PI * (double)var4) * Math.min(0.18, var2 * 0.04);
      return var0.method_1019(var1.method_1021((double)var4)).method_1031(0.0, -var5, 0.0);
   }

   public static void close() {
      if (N != null) {
         N.close();
      }

      if (L != null) {
         L.close();
      }

      if (F != null) {
         MemoryUtil.memFree(F);
      }

      if (k != null) {
         MemoryUtil.memFree(k);
      }

      L = null;
      N = null;
      k = null;
      F = null;
      if (S != null) {
         S.W.close();
      }

      if (E != null) {
         E.W.close();
      }

      if (w != null) {
         w.close();
      }

      if (i != null) {
         MemoryUtil.memFree(i);
      }

      E = null;
      S = null;
      w = null;
      i = null;
      f = null;
      h = null;
   }
   static {
      long var13 = 85150742853420L;
      long var15 = var13 ^ 73893547245788L;
      String[] var11 = new String[19];
      int var9 = 0;
      String var8 = "Á,S\n\\µtËñ}9^Ãæ\u000ba\t\u0086\u0018é\u00ad\u0096ÈKw\\\u0011R\u001ejnïIü}ê\u0092\u0095\u0000×Ðfý\u0001\u001725\u0094&ßþ½êVU=\u0012F\u001be(k+)M'°Ä\u000b\u007fME\u0090\u0091¼\u0099êª3`\u001a]ÆyXb1\u00073\u00adW\t»ð\u009e±5ìýtZ\u0098'\u0093Æµ\u009c\u0011\u0087óïP\u0096pP\u0001ÂEÙ-\u0017B\u0015f\u001d\u0014\u0012\u009cÎ(§\u0005ÙÅ¿\u0080×\b@\u0082ÖÎ\t\u0096þT\u0015EÍz9\u0002\u001d\u0006\u0096!ÚÓ÷\u0092<\u0083e(>,Ô\u0001\u000e\t\u0080Æxr2Ñv¿°\u0015\u007f$Ö&\u0016¼\u001eã\u0010\u001d&¬\u001bµg\u008cÅx\u0091Íäsêïe]ÕÀª\u001e%\u0082\u009e\u00101\r Û¾zlë\u0007\u0002\u0014\u001ed®\u000eè\u0011jøm²\u000fÒà\u000eiüåÍÙi§Ê9\u001e\u0012\u0091B\u0015&\u008aØZõ§\u0085ìx\bÛp\u0083\u000f¦5lÃ\u001f^$\tGP)\u001b\u000e}G}hâ7\u001aÓ¢r£ö\u0095\u0087\n4[1§\u00ad\u0010ª È¬";
      int var10 = "Á,S\n\\µtËñ}9^Ãæ\u000ba\t\u0086\u0018é\u00ad\u0096ÈKw\\\u0011R\u001ejnïIü}ê\u0092\u0095\u0000×Ðfý\u0001\u001725\u0094&ßþ½êVU=\u0012F\u001be(k+)M'°Ä\u000b\u007fME\u0090\u0091¼\u0099êª3`\u001a]ÆyXb1\u00073\u00adW\t»ð\u009e±5ìýtZ\u0098'\u0093Æµ\u009c\u0011\u0087óïP\u0096pP\u0001ÂEÙ-\u0017B\u0015f\u001d\u0014\u0012\u009cÎ(§\u0005ÙÅ¿\u0080×\b@\u0082ÖÎ\t\u0096þT\u0015EÍz9\u0002\u001d\u0006\u0096!ÚÓ÷\u0092<\u0083e(>,Ô\u0001\u000e\t\u0080Æxr2Ñv¿°\u0015\u007f$Ö&\u0016¼\u001eã\u0010\u001d&¬\u001bµg\u008cÅx\u0091Íäsêïe]ÕÀª\u001e%\u0082\u009e\u00101\r Û¾zlë\u0007\u0002\u0014\u001ed®\u000eè\u0011jøm²\u000fÒà\u000eiüåÍÙi§Ê9\u001e\u0012\u0091B\u0015&\u008aØZõ§\u0085ìx\bÛp\u0083\u000f¦5lÃ\u001f^$\tGP)\u001b\u000e}G}hâ7\u001aÓ¢r£ö\u0095\u0087\n4[1§\u00ad\u0010ª È¬"
         .length();
      char var7 = 3;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var38;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var38 = var24;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var24;
                  var10004 = var12;
               } else {
                  var38 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var49 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var12 % 7) {
                     case 0 -> 12;
                     case 1 -> 108;
                     case 2 -> 3;
                     case 3 -> 23;
                     case 4 -> 12;
                     case 5 -> 66;
                     default -> 35;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var38;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var49 = var38;
                     var10004 = var12;
                  }
               }
            }

            String var56 = new String(var38).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var56;
                  if ((var19 += var7) >= var10) {
                     a = var11;
                     b = new String[19];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "Iâ¬ø¢H\u0085ZÆ\u0092¸\u0012\t·±±æ4×\u0018NGU³\u0088Ä\u009daz\u0092?°\u001b\u001f#°\u0001\u0093\u001f¬\u0080j\u0095Í\\\u0001ï«äd\u0098\u0097Yc\u0082Úi ¶Ð[,Â(Ù\u007fúø\u0088lc,_èeN\nR\u0000ïo\b`¶¨\u008d\u001d½\u0016]\u008f\u008dg\u0000ì\u0084Õ\u001b±¸\n\u000fÈ¿!\u0007y|wãá3\"\u0089×»\u008a2á\u008eÐÝ\u0084\u0019¸0y\u0092íS\u0089\u0011ã\u0017\u001dO";
                     int var3 = "Iâ¬ø¢H\u0085ZÆ\u0092¸\u0012\t·±±æ4×\u0018NGU³\u0088Ä\u009daz\u0092?°\u001b\u001f#°\u0001\u0093\u001f¬\u0080j\u0095Í\\\u0001ï«äd\u0098\u0097Yc\u0082Úi ¶Ð[,Â(Ù\u007fúø\u0088lc,_èeN\nR\u0000ïo\b`¶¨\u008d\u001d½\u0016]\u008f\u008dg\u0000ì\u0084Õ\u001b±¸\n\u000fÈ¿!\u0007y|wãá3\"\u0089×»\u008a2á\u008eÐÝ\u0084\u0019¸0y\u0092íS\u0089\u0011ã\u0017\u001dO"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var31 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var31 = var1++;
                        long var44 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var44 ^ var13;
                           switch (var57) {
                              case 0:
                                 var21[var31] = var60;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[19];
                                    short var22 = 24619;
                                    R = 12;
                                    long var46 = 85150742853468L ^ var13;
                                    byte var35 = -1;
                                    g = var46;
                                    x = class_290.field_1577.getVertexSize();
                                    q = b(var15, false);
                                    D = b(var15, true);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var31] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "»0\u0003\u009c\u008d\u0005©Þ#_¢0Þ\u0089o\u008c";
                                 var3 = "»0\u0003\u009c\u008d\u0005©Þ#_¢0Þ\u0089o\u008c".length();
                                 var0 = 0;
                           }

                           int var33 = var0;
                           var0 += 8;
                           var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var31 = var1++;
                           var44 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var56;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "N.\u001bE.\u0092\u0083g\u0091äÅ$YÝ\u0086î\u0002(·÷}\n\u0080÷ï\u0083\u0082tW\u007f\u000eÂ";
                  var10 = "N.\u001bE.\u0092\u0083g\u0091äÅ$YÝ\u0086î\u0002(·÷}\n\u0080÷ï\u0083\u0082tW\u007f\u000eÂ".length();
                  var7 = 21;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -10251) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 98;
            case 1 -> 161;
            case 2 -> 147;
            case 3 -> 191;
            case 4 -> 146;
            case 5 -> 102;
            case 6 -> 201;
            case 7 -> 29;
            case 8 -> 89;
            case 9 -> 230;
            case 10 -> 51;
            case 11 -> 44;
            case 12 -> 87;
            case 13 -> 124;
            case 14 -> 19;
            case 15 -> 10;
            case 16 -> 40;
            case 17 -> 145;
            case 18 -> 83;
            case 19 -> 20;
            case 20 -> 94;
            case 21 -> 99;
            case 22 -> 110;
            case 23 -> 22;
            case 24 -> 184;
            case 25 -> 238;
            case 26 -> 45;
            case 27 -> 169;
            case 28 -> 152;
            case 29 -> 61;
            case 30 -> 69;
            case 31 -> 97;
            case 32 -> 72;
            case 33 -> 221;
            case 34 -> 107;
            case 35 -> 47;
            case 36 -> 133;
            case 37 -> 163;
            case 38 -> 138;
            case 39 -> 175;
            case 40 -> 226;
            case 41 -> 188;
            case 42 -> 216;
            case 43 -> 181;
            case 44 -> 211;
            case 45 -> 104;
            case 46 -> 167;
            case 47 -> 31;
            case 48 -> 189;
            case 49 -> 166;
            case 50 -> 70;
            case 51 -> 137;
            case 52 -> 155;
            case 53 -> 76;
            case 54 -> 234;
            case 55 -> 55;
            case 56 -> 186;
            case 57 -> 252;
            case 58 -> 63;
            case 59 -> 150;
            case 60 -> 26;
            case 61 -> 95;
            case 62 -> 129;
            case 63 -> 3;
            case 64 -> 156;
            case 65 -> 227;
            case 66 -> 132;
            case 67 -> 195;
            case 68 -> 165;
            case 69 -> 84;
            case 70 -> 255;
            case 71 -> 178;
            case 72 -> 60;
            case 73 -> 11;
            case 74 -> 193;
            case 75 -> 148;
            case 76 -> 254;
            case 77 -> 149;
            case 78 -> 1;
            case 79 -> 171;
            case 80 -> 92;
            case 81 -> 115;
            case 82 -> 244;
            case 83 -> 210;
            case 84 -> 207;
            case 85 -> 249;
            case 86 -> 220;
            case 87 -> 143;
            case 88 -> 176;
            case 89 -> 67;
            case 90 -> 42;
            case 91 -> 219;
            case 92 -> 57;
            case 93 -> 228;
            case 94 -> 81;
            case 95 -> 24;
            case 96 -> 208;
            case 97 -> 182;
            case 98 -> 246;
            case 99 -> 200;
            case 100 -> 48;
            case 101 -> 212;
            case 102 -> 41;
            case 103 -> 253;
            case 104 -> 130;
            case 105 -> 14;
            case 106 -> 172;
            case 107 -> 119;
            case 108 -> 25;
            case 109 -> 111;
            case 110 -> 120;
            case 111 -> 139;
            case 112 -> 251;
            case 113 -> 223;
            case 114 -> 177;
            case 115 -> 52;
            case 116 -> 117;
            case 117 -> 127;
            case 118 -> 142;
            case 119 -> 5;
            case 120 -> 0;
            case 121 -> 218;
            case 122 -> 18;
            case 123 -> 73;
            case 124 -> 250;
            case 125 -> 86;
            case 126 -> 245;
            case 127 -> 12;
            case 128 -> 229;
            case 129 -> 141;
            case 130 -> 140;
            case 131 -> 50;
            case 132 -> 34;
            case 133 -> 6;
            case 134 -> 77;
            case 135 -> 49;
            case 136 -> 217;
            case 137 -> 118;
            case 138 -> 243;
            case 139 -> 173;
            case 140 -> 71;
            case 141 -> 168;
            case 142 -> 222;
            case 143 -> 35;
            case 144 -> 64;
            case 145 -> 17;
            case 146 -> 53;
            case 147 -> 190;
            case 148 -> 27;
            case 149 -> 224;
            case 150 -> 240;
            case 151 -> 157;
            case 152 -> 59;
            case 153 -> 242;
            case 154 -> 28;
            case 155 -> 38;
            case 156 -> 247;
            case 157 -> 197;
            case 158 -> 43;
            case 159 -> 174;
            case 160 -> 123;
            case 161 -> 203;
            case 162 -> 134;
            case 163 -> 151;
            case 164 -> 194;
            case 165 -> 202;
            case 166 -> 122;
            case 167 -> 126;
            case 168 -> 23;
            case 169 -> 233;
            case 170 -> 85;
            case 171 -> 2;
            case 172 -> 37;
            case 173 -> 112;
            case 174 -> 192;
            case 175 -> 39;
            case 176 -> 4;
            case 177 -> 56;
            case 178 -> 96;
            case 179 -> 162;
            case 180 -> 187;
            case 181 -> 215;
            case 182 -> 30;
            case 183 -> 58;
            case 184 -> 100;
            case 185 -> 153;
            case 186 -> 68;
            case 187 -> 114;
            case 188 -> 170;
            case 189 -> 164;
            case 190 -> 105;
            case 191 -> 209;
            case 192 -> 185;
            case 193 -> 108;
            case 194 -> 144;
            case 195 -> 66;
            case 196 -> 179;
            case 197 -> 121;
            case 198 -> 248;
            case 199 -> 78;
            case 200 -> 62;
            case 201 -> 36;
            case 202 -> 204;
            case 203 -> 8;
            case 204 -> 237;
            case 205 -> 198;
            case 206 -> 82;
            case 207 -> 80;
            case 208 -> 33;
            case 209 -> 235;
            case 210 -> 196;
            case 211 -> 93;
            case 212 -> 183;
            case 213 -> 113;
            case 214 -> 206;
            case 215 -> 21;
            case 216 -> 106;
            case 217 -> 154;
            case 218 -> 103;
            case 219 -> 131;
            case 220 -> 239;
            case 221 -> 74;
            case 222 -> 214;
            case 223 -> 136;
            case 224 -> 213;
            case 225 -> 159;
            case 226 -> 236;
            case 227 -> 88;
            case 228 -> 158;
            case 229 -> 232;
            case 230 -> 13;
            case 231 -> 54;
            case 232 -> 32;
            case 233 -> 135;
            case 234 -> 90;
            case 235 -> 205;
            case 236 -> 225;
            case 237 -> 91;
            case 238 -> 128;
            case 239 -> 65;
            case 240 -> 46;
            case 241 -> 16;
            case 242 -> 199;
            case 243 -> 7;
            case 244 -> 125;
            case 245 -> 231;
            case 246 -> 180;
            case 247 -> 15;
            case 248 -> 75;
            case 249 -> 116;
            case 250 -> 79;
            case 251 -> 101;
            case 252 -> 160;
            case 253 -> 241;
            case 254 -> 9;
            default -> 109;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14501;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static record Inner_a(GpuBuffer W, int f, int Y) {
      public GpuBuffer vertices() {
         return this.W;
      }

      public int count() {
         return this.f;
      }

      public int shadow() {
         return this.Y;
      }
   }
}
