package dev.purxiy.features.mount;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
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
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10055;
import net.minecraft.class_12137;
import net.minecraft.class_12206;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class MountPipeline {
   private static final float j = 0.08F;
   private static final float m = 0.32F;
   private static final float J = 0.3F;
   private static final float v = 0.6F;
   private static final RenderPipeline s;
   private static final RenderPipeline B;
   private static int c;
   private static boolean l;
   private static boolean I;
   private static final MountISO88591 D;
   private static final MountISO88591 H;
   private static final MountPipeline3.v P;
   private static final MountISO885914 d;
   private static final Vector3f r;
   private static class_6367 T;
   private static boolean S;
   private static String W;
   private static int z;
   private static int p;
   private static final Matrix4f C;
   private static final Matrix4f N;
   private static final String[] a;
   private static final String[] b;
   private static final long[] e;
   private static final Integer[] f;

   private static RenderPipeline n(String var0, boolean var1, long var2) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage_composite"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage_composite"));
      var10000 = var10000.withSampler("CarColor");
      Builder var4 = var10000.withSampler("CarDepth")
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var1) {
         var4.withShaderDefine("SMOOTH");
      }

      return var4.build();
   }

   private MountPipeline() {
   }

   public static void beginWorld() {
      S = true;
   }

   public static void endWorld() {
      S = false;
   }

   public static boolean isRider(class_10055 var0) {
      class_310 var1 = class_310.method_1551();
      return S
         && MountSounds2.visible()
         && (MountSounds2.mounted() || MountSounds2.boarding(partialTick()) > 0.0F)
         && var1.field_1724 != null
         && var0.field_53528 == var1.field_1724.method_5628();
   }

   public static float partialTick() {
      return class_310.method_1551().method_61966().method_60637(false);
   }

   private static MountISO88591 B(float var0) {
      MountSounds2.pose(H, var0);
      H.compute(new Matrix4f(), MountSounds2.spec());
      return H;
   }

   public static class_243 worldPoint(float var0, float var1, float var2, float var3) {
      B(var3).bodyPoint(var0, var1, var2, r);
      return MountSounds2.renderPosition(var3).method_1031((double)r.x, (double)r.y, (double)r.z);
   }

   public static class_243 riderOffset(float var0) {
      class_310 var1 = class_310.method_1551();
      float var2 = var1.field_1724 == null ? 1.0F : var1.field_1724.method_55693();
      Vector3f var3 = MountSounds2.spec().seat();
      class_243 var4 = worldPoint(var3.x, var3.y, var3.z, var0).method_1031(0.0, (double)(-0.70406246F * var2), 0.0);
      if (var1.field_1724 != null) {
         var4 = var4.method_1020(var1.field_1724.method_30950(var0));
      }

      return var4.method_1021((double)MountSounds2.boarding(var0));
   }

   public static class_243 cameraOffset(float var0) {
      return riderOffset(var0);
   }

   public static boolean cockpitActive() {
      class_310 var0 = class_310.method_1551();
      return MountSounds2.mounted() && var0.field_1690.method_31044().method_31034() && var0.method_1560() == var0.field_1724;
   }

   public static class_243 cockpitPosition(float var0) {
      if (MountSounds2.entering()) {
         Vector3f var1 = MountSounds2.entryEye(var0, new Vector3f());
         return worldPoint(var1.x, var1.y, var1.z, var0);
      } else {
         return seatEye(var0);
      }
   }

   public static class_243 seatEye(float var0) {
      Vector3f var1 = MountSounds2.spec().eye();
      return worldPoint(var1.x, var1.y, var1.z, var0);
   }

   public static boolean inClosedCabin(class_10055 var0) {
      return isRider(var0) && MountSounds2.spec().kind() == MountVehicles.k.M && MountSounds2.boarding(partialTick()) > 0.5F;
   }

   static void warmUp() {
      if (--p <= 0) {
         p = 12;
         ArrayList var0 = new ArrayList<>(MountPipeline3.pipelines());
         var0.add(s);
         var0.add(B);
         if (z < var0.size()) {
            RenderSystem.getDevice().precompilePipeline((RenderPipeline)var0.get(z++));
         }
      }
   }

   public static void devCamera(String var0) {
      if (var0.equals("off")) {
         MountSounds2.devCamera(null);
      } else {
         String[] var3 = var0.split(";");
         float[] var4 = new float[6];

         for (int var5 = 0; var5 < 6; var5++) {
            var4[var5] = Float.parseFloat(var3[var5]);
         }

         MountSounds2.devCamera(var4);
      }
   }

   public static void devPerf(String var0) {
      long var1 = 5522598313148L;
      String[] var3 = var0.split(";");
      String var4 = var3[0];
      switch (var4) {
         case "scale":
            c = Integer.parseInt(var3[1]);
            break;
         case "depthfirst":
            l = !Boolean.parseBoolean(var3[1]);
            break;
         case "screen":
            I = !Boolean.parseBoolean(var3[1]);
            break;
         case "mirrors":
            dev.purxiy.features.mount.MountPerformance.devEnabled(Boolean.parseBoolean(var3[1]));
            break;
         default:
            int var9 = 729666690 - (char)-28912;
            int var13 = -729666690 - -((char)-30640);
            int var17 = (int)var1;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Unknown mount perf setting {}", var0);
      }
   }

   public static float riderPitch(float var0) {
      MountISO88591 var1 = B(var0);
      return var1.s - var1.W + var1.r;
   }

   public static float riderBank(float var0) {
      MountISO88591 var1 = B(var0);
      return var1.u + var1.B - var1.E;
   }

   public static float riderForward() {
      return MountSounds2.spec().kind() == MountVehicles.k.b ? 0.42F : 0.0F;
   }

   static Matrix4fc modelView() {
      return dev.purxiy.core.iris.IrisCompat.inUse() ? C : RenderSystem.getModelViewMatrix();
   }

   public static void frameMatrices(Matrix4f var0, Matrix4f var1) {
      C.set(var0);
      N.set(var1);
      MountPipeline4.frame(var0, var1);
   }

   public static void renderSheets() {
      long var0 = 113765242791823L;
      long var2 = var0 ^ 110678609101982L;
      if (dev.purxiy.core.iris.IrisCompat.inUse() && !dev.purxiy.features.mount.MountPerformance.capturing()) {
         e(class_310.method_1551().field_1773.method_19418().method_71156(), var2, null);
      }

      if (MountSounds2.visible() && cockpitActive() && MountHelper_QN.framed() && !I) {
         try {
            dev.purxiy.features.mount.MountSpotify.render(C, N, MountHelper_QN.bodyMatrix());
         } catch (RuntimeException var5) {
            dev.purxiy.features.mount.MountDrawn.drawFailed();
            if (!var5.toString().equals(W)) {
               W = var5.toString();
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy Garage could not draw the screen", var5);
            }
         }
      }
   }

   public static void render(WorldRenderContext var0) {
      long var1 = 76657571951750L;
      long var3 = var1 ^ 77418607155095L;
      if (!dev.purxiy.features.mount.MountPerformance.capturing() && !dev.purxiy.core.iris.IrisCompat.inUse()) {
         e(var0.worldState().field_63082.field_63078, var3, var0);
      }
   }

   private static void e(class_243 var0, long var1, WorldRenderContext var3) {
      long var4 = var1 ^ 135944183615875L;
      class_310 var7 = class_310.method_1551();
      boolean var6 = false;
      if (MountSounds2.visible()) {
         class_310 var10000 = var7;
         if (!var6) {
            if (var7.field_1687 == null) {
               return;
            }

            var10000 = var7;
         }

         if (var10000.field_1724 != null) {
            try {
               n(var3, var7, var4, var0);
               W = null;
            } catch (RuntimeException var9) {
               dev.purxiy.features.mount.MountDrawn.drawFailed();
               if (!var6) {
                  if (var9.toString().equals(W)) {
                     return;
                  }

                  W = var9.toString();
               }

               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy Garage could not render", var9);
            }

            return;
         }
      }
   }

   private static void n(WorldRenderContext var0, class_310 var1, long var2, class_243 var4) {
      boolean var40 = false;
      long var5;
      long var7;
      long var9;
      int var11;
      int var12;
      int var13;
      boolean var14;
      float var15;
      MountVehicles.w var16;
      label176: {
         var5 = var2 ^ 140345938641446L;
         var7 = var2 ^ 122556627057850L;
         var9 = var2 ^ 55061830730486L;
         long var10001 = var2 ^ 96804365857488L;
         var11 = (int)((var2 ^ 96804365857488L) >>> 32);
         var12 = (int)((var2 ^ 96804365857488L) << 32 >>> 48);
         var13 = (int)(var10001 << 48 >>> 48);
         var15 = partialTick();
         var14 = false;
         var16 = MountSounds2.spec();
         boolean var10000 = var1.field_1690.method_31044().method_31034();
         if (!var14) {
            if (!var10000) {
               break label176;
            }

            var10000 = MountSounds2.mounted();
         }

         if (!var14) {
            if (!var10000) {
               break label176;
            }

            var10000 = cockpitActive();
         }

         if (!var10000) {
            return;
         }
      }

      MountPipeline3.Inner_k var17 = MountPipeline3.acquire(var16.id());
      if (var17 != null) {
         class_243 var18 = MountSounds2.renderPosition(var15);
         if (!(var18.method_1025(var4) > 16384.0)) {
            GpuDevice var19 = RenderSystem.getDevice();
            CompiledRenderPipeline var37 = var19.precompilePipeline(s);
            if (!var14) {
               if (!var37.isValid()) {
                  return;
               }

               var37 = var19.precompilePipeline(B);
            }

            if (var37.isValid()) {
               class_276 var20 = var1.method_1522();
               class_276 var38 = var20;
               if (!var14) {
                  if (var20.method_71639() == null) {
                     return;
                  }

                  var38 = var20;
               }

               if (var38.method_71640() != null) {
                  class_276 var42 = null;
                  boolean var22;
                  int var24;
                  int var25;
                  int var26;
                  label178: {
                     MountSounds2.pose(D, var15);
                     Matrix4f var21 = new Matrix4f()
                        .translation(
                           (float)(var18.field_1352 - var4.field_1352),
                           (float)(var18.field_1351 - var4.field_1351),
                           (float)(var18.field_1350 - var4.field_1350)
                        );
                     D.compute(var21, var16);
                     var22 = cockpitActive();
                     float var23 = var22 ? 0.0F : e(var18, var4, var9, var16);
                     v(var1, var15, var11, var18, var12, var16, (short)var13, var23, var22);
                     var24 = p(var20, var22, var5);
                     var25 = Math.min(var19.getMaxTextureSize(), var20.field_1482 * var24);
                     var26 = Math.min(var19.getMaxTextureSize(), var20.field_1481 * var24);
                     class_6367 var39 = T;
                     if (!var14) {
                        if (T == null) {
                           T = new class_6367("Purxiy garage supersampled ride", var25, var26, true);
                           if (!var14) {
                              break label178;
                           }
                        }

                        var39 = T;
                     }

                     label137:
                     if (!var14) {
                        if (var39.field_1482 == var25) {
                           var39 = T;
                           if (var14) {
                              break label137;
                           }

                           if (T.field_1481 == var26) {
                              break label178;
                           }
                        }

                        var39 = T;
                     }

                     var39.method_1234(var25, var26);
                  }

                  GpuBufferSlice var27;
                  Matrix4f[] var44;
                  MountPipeline3.v var47;
                  MountISO885914 var50;
                  GpuTextureView var53;
                  GpuTextureView var10005;
                  GpuTextureView var10006;
                  boolean var10009;
                  label128: {
                     label179: {
                        P.W = 1.0F / (float)var25;
                        P.c = 1.0F / (float)var26;
                        P.w = (float)var24;
                        var27 = RenderSystem.getDynamicUniforms().method_71106(modelView(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
                        var44 = D.A;
                        var47 = P;
                        var50 = d;
                        var53 = T.method_71639();
                        var10005 = T.method_71640();
                        var10006 = var20.method_71640();
                        var10009 = var22;
                        if (!var14) {
                           if (!var22) {
                              break label179;
                           }

                           var10009 = MountSounds2.entering();
                        }

                        if (!var14) {
                           if (var10009) {
                              break label179;
                           }

                           var10009 = l;
                        }

                        if (var14) {
                           break label128;
                        }

                        if (!var10009) {
                           var10009 = true;
                           break label128;
                        }
                     }

                     var10009 = false;
                  }

                  MountPipeline3.draw(var17, var44, var47, var50, var53, var10005, var10006, var27, null, var10009);
                  CommandEncoder var28 = var19.createCommandEncoder();
                  class_12137 var29 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
                  class_12137 var30 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                  MountPipeline4.render(var0, var1, var15, var16, var17, var18, var4, P);
                  RenderPass var31 = var28.createRenderPass(() -> {
                     int var10000x = -1597087950 + -26436;
                     int var10001x = 1597087950 + (char)-19972;
                     int var10002x = (int)var7;
                     return "Purxiy garage composite";
                  }, var20.method_71639(), OptionalInt.empty(), var20.method_71640(), OptionalDouble.empty());

                  label180: {
                     try {
                        var31.setPipeline(var24 == 1 ? B : s);
                        int var45 = 1358278410 - 9146;
                        int var48 = 1358278410 - 39;
                        int var51 = (int)var2;
                        var31.bindTexture("CarColor", T.method_71639(), var29);
                        int var46 = 1358278410 - 9141;
                        int var49 = 1358278410 - 5860;
                        int var52 = (int)var2;
                        var31.bindTexture("CarDepth", T.method_71640(), var30);
                        var31.draw(0, 3);
                        var40 = true;
                        if (var14) {
                           break label180;
                        }

                        dev.purxiy.features.mount.MountDrawn.drawn(true);
                     } catch (Throwable var35) {
                        if (!var14 && var31 != null) {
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

                     var40 = var22;
                  }

                  if (var40) {
                     dev.purxiy.features.mount.MountPerformance.update(var15, P);
                     MountISO885913.render(var0, var16, D, var15, D.J);
                     MountHelper_QN.render(var0, D.J);
                     dev.purxiy.features.mount.MountPerformance.render(var0, D.J);
                  }

                  label103: {
                     WorldRenderContext var41 = var0;
                     if (!var14) {
                        if (var0 == null) {
                           var42 = null;
                           var42 = null;
                           break label103;
                        }

                        var41 = var0;
                     }

                     var42 = var41.worldRenderer().method_29360();
                  }

                  class_276 var36 = var42;
                  class_276 var43 = var36;
                  if (!var14) {
                     if (var36 == null) {
                        return;
                     }

                     var43 = var36;
                  }

                  var43.method_29329(var20);
               }
            }
         }
      }
   }

   private static int p(class_276 var0, boolean var1, long var2) {
      boolean var4 = false;
      if (c > 0) {
         return c;
      } else {
         byte var10000 = ((var1) ? (byte)1 : (byte)0);
         if (true) {
            if (!var1) {
               if (!dev.purxiy.features.mount.MountDrawn.K.B.is("Performance")) {
                  short var5 = 4976;
                  long var6 = 5436412698836865180L ^ var2;
                  if (var0.field_1482 <= 2600) {
                     return 2;
                  }
               }
            }

            var10000 = 1;
         }

         return var10000;
      }
   }

   private static void v(class_310 var0, float var1, int var2, class_243 var3, int var4, MountVehicles.w var5, short var6, float var7, boolean var8) {
      byte var10000 = 0;
      long var9;
      byte var11;
      float var16;
      label95: {
         byte var14;
         Object var25;
         label96: {
            class_4184 var12;
            label97: {
               label87: {
                  Vector3f var17;
                  label98: {
                     var9 = (long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48;
                     var12 = var0.field_1773.method_19418();
                     class_2338 var13 = class_2338.method_49638(var3.method_1031(0.0, 1.0, 0.0));
                     var11 = 0;
                     P.N = (float)var0.field_1687.method_8314(class_1944.field_9284, var13) / 15.0F;
                     P.l = (float)var0.field_1687.method_8314(class_1944.field_9282, var13) / 15.0F;
                     P.y = var0.field_1687.method_8430(var1);
                     P.E = MountSounds2.time(var1);
                     var14 = ((var0.field_1687.method_8597().comp_642()) ? (byte)1 : (byte)0);
                     float var15 = (Float)var12.method_75756().method_75689(class_12206.field_64340, var1) * (float) (Math.PI / 180.0);
                     var16 = var14 != 0 ? class_3532.method_15363((Float)var12.method_75756().method_75689(class_12206.field_64346, var1), 0.0F, 1.0F) : 0.0F;
                     var17 = new Vector3f(-class_3532.method_15374((double)var15), class_3532.method_15362((double)var15), 0.22F).normalize();
                     float var18 = class_3532.method_15363(-var17.y * 4.0F - 0.1F, 0.0F, 1.0F);
                     float var19 = var14 != 0 ? class_3532.method_15363(var17.y * 5.0F + 0.1F, 0.0F, 1.0F) : 0.0F;
                     var10000 = var11;
                     if (var4 > 0) {
                        if (var11 != 0) {
                           break label98;
                        }

                        float var29;
                        var10000 = (byte)((var29 = var18 - 0.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1));
                     }

                     label99: {
                        if (var6 <= 0) {
                           if (var10000 <= 0) {
                              break label99;
                           }

                           var10000 = var14;
                        }

                        if (var4 > 0) {
                           if (var10000 == 0) {
                              break label99;
                           }

                           P.T.set(var17).negate();
                           var10000 = var11;
                           P.z = var18 * 0.12F;
                           if (var4 < 0) {
                              break label97;
                           }

                           P.V.set(0.6F, 0.7F, 1.0F);
                        }

                        if (var10000 == 0) {
                           break label87;
                        }
                     }

                     P.T.set(var17);
                     P.z = var19;
                  }

                  float var20 = 1.0F - class_3532.method_15363(var17.y * 2.2F, 0.0F, 1.0F);
                  P.V.set(1.0F, class_3532.method_16439(var20, 0.96F, 0.62F), class_3532.method_16439(var20, 0.9F, 0.3F));
               }

               var25 = var12.method_75756().method_75689(class_12206.field_63746, var1);
               if (var2 <= 0) {
                  break label96;
               }

               MountPipeline3.linear((Integer)var25, P.b);
               break label95;
            }
            if (var11 != 0) {
               break label95;
            }

            var25 = var12.method_75756().method_75689(class_12206.field_63742, var1);
         }

         var25 = MountPipeline3.linear((Integer)var25, P.Y);
         if (var6 <= 0) {
            if (var14 != 0) {
               break label95;
            }

            var25 = P.b;
         }

         ((Vector3f)(Object)var25).set(P.Y);
      }

      float var28;
      label53: {
         label52: {
            MountModule var23 = dev.purxiy.features.mount.MountDrawn.K;
            MountPipeline3.linear(var23.J.argb(), P.h);
            long var10001 = 3896354967376470908L ^ var9;
            MountPipeline3.linear(var23.r.argb(), P.e);
            int var21 = dev.purxiy.ui.theme.ThemeUniforms.tint(a(20576, var10001));
            P.B
               .set(
                  (float)(var21 >> a(19612, 2047512300993003395L ^ var9) & a(26990, 1873224082693397104L ^ var9)) / 255.0F,
                  (float)(var21 >> a(17469, 1312681022071093030L ^ var9) & a(19325, 757893110638852192L ^ var9)) / 255.0F,
                  (float)(var21 & a(19325, 757893110638852192L ^ var9)) / 255.0F
               );
            P.Q = 0.55F;
            float var22 = var8 ? class_3532.method_15363(MountSounds2.boarding(var1), 0.0F, 1.0F) : 0.0F;
            var22 = var22 * var22 * (3.0F - 2.0F * var22);
            P.v = var22;
            P.u = class_3532.method_16439(var22, 0.62F, 1.25F);
            dev.purxiy.features.mount.MountHelper_P.apply(P, var23, var5, var16, P.N, P.l, var1);
            P.D = class_3532.method_16439(var7, 0.08F, 0.3F);
            P.t = class_3532.method_16439(var7, 0.32F, 0.6F);
            boolean var27 = var8;
            if (var11 == 0) {
               if (!var8) {
                  break label52;
               }

               var27 = MountSounds2.entering();
            }

            if (!var27) {
               var28 = 0.0F;
               break label53;
            }
         }

         var28 = 1.0F;
      }

      P.I = var28;
      P.i = var7;
      d.update(var0.field_1687, var3, var16, var8);
   }

   private static float e(class_243 var0, class_243 var1, long var2, MountVehicles.w var4) {
      double var10;
      double var12;
      double var14;
      double var20;
      label14: {
         class_243 var6 = var1.method_1020(var0);
         float var7 = D.P * (float) (Math.PI / 180.0);
         float var8 = class_3532.method_15374((double)var7);
         float var9 = class_3532.method_15362((double)var7);
         boolean var5 = false;
         var10 = Math.abs((double)var9 * var6.field_1352 + (double)var8 * var6.field_1350);
         var12 = (double)(-var8) * var6.field_1352 + (double)var9 * var6.field_1350;
         var14 = var6.field_1351;
         MountVehicles.w var10000 = var4;
         if (!var5) {
            if (var4.bike()) {
               var20 = 0.32;
               break label14;
            }

            var10000 = var4;
         }

         var20 = (double)var10000.halfWidth() * 0.88;
      }

      double var16 = var20;
      double var18 = Math.max(
         var10 - var16,
         Math.max(Math.max(0.1 - var14, var14 - (double)var4.height() * 0.94), Math.max((double)var4.lo().z * 0.92 - var12, var12 - (double)var4.hi().z * 0.92))
      );
      return (float)Math.clamp(-var18 / 0.25, 0.0, 1.0);
   }

   public static void close() {
      MountPipeline3.close();
      d.close();
      MountPipeline4.close();
      dev.purxiy.features.mount.MountSpotify.close();
      dev.purxiy.features.mount.MountPerformance.close();
      dev.purxiy.features.mount.MountPipeline2.close();
      dev.purxiy.features.mount.MountPurxiyGarageShowroom.close();
      if (T != null) {
         T.method_1238();
      }

      T = null;
      S = false;
      W = null;
   }

   public static void releasePipelines() {
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(s);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(B);
   }
   static {
      long var13 = 130773762737523L;
      long var15 = var13 ^ 96367010642067L;
      String[] var11 = new String[21];
      int var9 = 0;
      String var8 = "ÌZhÆvA\u001fVpe\u008bp\b\u001b4áø6Í\u0099c\u008dú[Çî5ñÒÄq¥\"*¯\fj'\b\u001b]½\u0084g[ y\u0017\u0000\u008d¯4)ÿ0Ê\u0084'\u009a6\f\u001c/\u000f\u00005&Ü^ö-'Ë\u008bÖô\u0006çÕé8g\r>þ\u001dq/Ó-L\u0013~-ß\u0080CÏ\u0096Ã»R¼ó[³]\u001d\u0006}A\u0007ÈF,Ø_\"k\u0005\u001a®¸\u0090¶\bóh %Î\u0094E\u0005\u000b\u0011ï\u008dtk!ó}\u0017\u0006\u0002\b\u008c#OK9¢ëF\nB\u0099W¨uþÓ\u0003\u008a¯\u001d\u001d\u00ad°^öhC°aÚ¿>/5k æ\u008dI\u001f\u0019\u008eYÅ\u0099\u0012ÇÃ¥\tÓAó/å2Bc\u0003\u0015\u008dàKÝób¤±\u007fêá\u0000áªZ`c'\u000eú\u0091\u0015¾ç-=?~=2L\u009a\u0087\u000e-kÃXP h\u001a]\u0003`Ôo\bºÉ\u0089\u0011ë\u0012áÕ\u001e&Þk^±²#Cæ2Ö\u0094\u0085H\u001e\u0085>xñ¹Éx)*\u008b\u008dTmHð\u0006U6B\u008a\u0098\u0081";
      int var10 = "ÌZhÆvA\u001fVpe\u008bp\b\u001b4áø6Í\u0099c\u008dú[Çî5ñÒÄq¥\"*¯\fj'\b\u001b]½\u0084g[ y\u0017\u0000\u008d¯4)ÿ0Ê\u0084'\u009a6\f\u001c/\u000f\u00005&Ü^ö-'Ë\u008bÖô\u0006çÕé8g\r>þ\u001dq/Ó-L\u0013~-ß\u0080CÏ\u0096Ã»R¼ó[³]\u001d\u0006}A\u0007ÈF,Ø_\"k\u0005\u001a®¸\u0090¶\bóh %Î\u0094E\u0005\u000b\u0011ï\u008dtk!ó}\u0017\u0006\u0002\b\u008c#OK9¢ëF\nB\u0099W¨uþÓ\u0003\u008a¯\u001d\u001d\u00ad°^öhC°aÚ¿>/5k æ\u008dI\u001f\u0019\u008eYÅ\u0099\u0012ÇÃ¥\tÓAó/å2Bc\u0003\u0015\u008dàKÝób¤±\u007fêá\u0000áªZ`c'\u000eú\u0091\u0015¾ç-=?~=2L\u009a\u0087\u000e-kÃXP h\u001a]\u0003`Ôo\bºÉ\u0089\u0011ë\u0012áÕ\u001e&Þk^±²#Cæ2Ö\u0094\u0085H\u001e\u0085>xñ¹Éx)*\u008b\u008dTmHð\u0006U6B\u008a\u0098\u0081"
         .length();
      char var7 = 6;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var12 = 0;
               var39 = var25;
               int _vf_len_1 = var10003;
               char[] var51;
               int var10004;
               if (var10003 <= 1) {
                  var51 = var25;
                  var10004 = var12;
               } else {
                  var39 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var51 = var25;
                  var10004 = var12;
               }

               while (true) {
                  var51[var10004] = (char)(var51[var10004] ^ switch (var12 % 7) {
                     case 0 -> 70;
                     case 1 -> 104;
                     case 2 -> 79;
                     case 3 -> 43;
                     case 4 -> 96;
                     case 5 -> 18;
                     default -> 125;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var51 = var39;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var51 = var39;
                     var10004 = var12;
                  }
               }
            }

            String var58 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var58;
                  if ((var19 += var7) >= var10) {
                     a = var11;
                     b = new String[21];
                     long[] var4 = new long[6];
                     int var1 = 0;
                     String var2 = "¡\u009b\b®d\u009e:¢\u0014¨i\u008ehÕ\u009f¾»÷\u00076L(=®\u0080F»ô\u0083\u0082)º";
                     int var3 = "¡\u009b\b®d\u009e:¢\u0014¨i\u008ehÕ\u009f¾»÷\u00076L(=®\u0080F»ô\u0083\u0082)º".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var32 = var1++;
                        long var45 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var62 = var45 ^ var13;
                           switch (var59) {
                              case 0:
                                 var21[var32] = var62;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Integer[6];
                                    int var22 = -598465620 + -((char)-22774);
                                    var32 = 598465620 + (char)-13665;
                                    int var47 = (int)var13;
                                    s = n("garage_composite", false, var15);
                                    int var23 = -598465620 + -((char)-22777);
                                    var32 = 598465620 + (char)-20966;
                                    int var48 = (int)var13;
                                    B = n("garage_composite_smooth", true, var15);
                                    D = new MountISO88591();
                                    H = new MountISO88591();
                                    P = new MountPipeline3.v();
                                    d = new MountISO885914();
                                    r = new Vector3f();
                                    p = 100;
                                    C = new Matrix4f();
                                    N = new Matrix4f();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var32] = var62;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ú(3\u0018Î\u0081²\u001f÷\"g\\\u008fïos";
                                 var3 = "ú(3\u0018Î\u0081²\u001f÷\"g\\\u008fïos".length();
                                 var0 = 0;
                           }

                           int var34 = var0;
                           var0 += 8;
                           var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var32 = var1++;
                           var45 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var58;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "®\u0088«\u001b§<Q)6À\u0012>8]jMo5½£i\u0086\u0000\u0010\u009ek\u00adgg³IØ5þrù4¥ëR";
                  var10 = "®\u0088«\u001b§<Q)6À\u0012>8]jMo5½£i\u0086\u0000\u0010\u009ek\u00adgg³IØ5þrù4¥ëR".length();
                  var7 = 23;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -1595) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 77;
            case 1 -> 228;
            case 2 -> 102;
            case 3 -> 47;
            case 4 -> 195;
            case 5 -> 87;
            case 6 -> 117;
            case 7 -> 92;
            case 8 -> 59;
            case 9 -> 207;
            case 10 -> 140;
            case 11 -> 114;
            case 12 -> 151;
            case 13 -> 111;
            case 14 -> 216;
            case 15 -> 95;
            case 16 -> 94;
            case 17 -> 173;
            case 18 -> 120;
            case 19 -> 211;
            case 20 -> 245;
            case 21 -> 239;
            case 22 -> 149;
            case 23 -> 22;
            case 24 -> 226;
            case 25 -> 182;
            case 26 -> 89;
            case 27 -> 72;
            case 28 -> 233;
            case 29 -> 32;
            case 30 -> 62;
            case 31 -> 12;
            case 32 -> 28;
            case 33 -> 23;
            case 34 -> 188;
            case 35 -> 203;
            case 36 -> 168;
            case 37 -> 8;
            case 38 -> 53;
            case 39 -> 185;
            case 40 -> 109;
            case 41 -> 253;
            case 42 -> 71;
            case 43 -> 70;
            case 44 -> 30;
            case 45 -> 128;
            case 46 -> 45;
            case 47 -> 64;
            case 48 -> 44;
            case 49 -> 36;
            case 50 -> 133;
            case 51 -> 137;
            case 52 -> 16;
            case 53 -> 2;
            case 54 -> 11;
            case 55 -> 255;
            case 56 -> 162;
            case 57 -> 172;
            case 58 -> 131;
            case 59 -> 159;
            case 60 -> 21;
            case 61 -> 61;
            case 62 -> 201;
            case 63 -> 85;
            case 64 -> 26;
            case 65 -> 190;
            case 66 -> 20;
            case 67 -> 5;
            case 68 -> 3;
            case 69 -> 54;
            case 70 -> 204;
            case 71 -> 14;
            case 72 -> 60;
            case 73 -> 40;
            case 74 -> 246;
            case 75 -> 58;
            case 76 -> 242;
            case 77 -> 160;
            case 78 -> 250;
            case 79 -> 31;
            case 80 -> 144;
            case 81 -> 118;
            case 82 -> 198;
            case 83 -> 208;
            case 84 -> 209;
            case 85 -> 210;
            case 86 -> 176;
            case 87 -> 122;
            case 88 -> 135;
            case 89 -> 76;
            case 90 -> 248;
            case 91 -> 100;
            case 92 -> 180;
            case 93 -> 150;
            case 94 -> 110;
            case 95 -> 41;
            case 96 -> 1;
            case 97 -> 52;
            case 98 -> 79;
            case 99 -> 229;
            case 100 -> 243;
            case 101 -> 107;
            case 102 -> 166;
            case 103 -> 170;
            case 104 -> 134;
            case 105 -> 224;
            case 106 -> 154;
            case 107 -> 35;
            case 108 -> 236;
            case 109 -> 124;
            case 110 -> 153;
            case 111 -> 46;
            case 112 -> 48;
            case 113 -> 143;
            case 114 -> 196;
            case 115 -> 116;
            case 116 -> 232;
            case 117 -> 139;
            case 118 -> 101;
            case 119 -> 38;
            case 120 -> 238;
            case 121 -> 50;
            case 122 -> 81;
            case 123 -> 230;
            case 124 -> 63;
            case 125 -> 91;
            case 126 -> 136;
            case 127 -> 219;
            case 128 -> 181;
            case 129 -> 6;
            case 130 -> 206;
            case 131 -> 218;
            case 132 -> 67;
            case 133 -> 191;
            case 134 -> 119;
            case 135 -> 177;
            case 136 -> 130;
            case 137 -> 179;
            case 138 -> 194;
            case 139 -> 51;
            case 140 -> 66;
            case 141 -> 192;
            case 142 -> 215;
            case 143 -> 127;
            case 144 -> 39;
            case 145 -> 7;
            case 146 -> 197;
            case 147 -> 202;
            case 148 -> 146;
            case 149 -> 106;
            case 150 -> 73;
            case 151 -> 235;
            case 152 -> 37;
            case 153 -> 217;
            case 154 -> 121;
            case 155 -> 56;
            case 156 -> 145;
            case 157 -> 104;
            case 158 -> 75;
            case 159 -> 13;
            case 160 -> 80;
            case 161 -> 178;
            case 162 -> 112;
            case 163 -> 147;
            case 164 -> 42;
            case 165 -> 187;
            case 166 -> 88;
            case 167 -> 175;
            case 168 -> 249;
            case 169 -> 98;
            case 170 -> 200;
            case 171 -> 157;
            case 172 -> 19;
            case 173 -> 82;
            case 174 -> 33;
            case 175 -> 223;
            case 176 -> 83;
            case 177 -> 212;
            case 178 -> 205;
            case 179 -> 199;
            case 180 -> 156;
            case 181 -> 123;
            case 182 -> 231;
            case 183 -> 174;
            case 184 -> 90;
            case 185 -> 158;
            case 186 -> 141;
            case 187 -> 183;
            case 188 -> 164;
            case 189 -> 220;
            case 190 -> 161;
            case 191 -> 103;
            case 192 -> 65;
            case 193 -> 25;
            case 194 -> 247;
            case 195 -> 214;
            case 196 -> 169;
            case 197 -> 234;
            case 198 -> 240;
            case 199 -> 0;
            case 200 -> 43;
            case 201 -> 237;
            case 202 -> 171;
            case 203 -> 251;
            case 204 -> 125;
            case 205 -> 165;
            case 206 -> 4;
            case 207 -> 225;
            case 208 -> 18;
            case 209 -> 241;
            case 210 -> 254;
            case 211 -> 167;
            case 212 -> 74;
            case 213 -> 252;
            case 214 -> 184;
            case 215 -> 148;
            case 216 -> 193;
            case 217 -> 55;
            case 218 -> 152;
            case 219 -> 78;
            case 220 -> 99;
            case 221 -> 69;
            case 222 -> 97;
            case 223 -> 189;
            case 224 -> 10;
            case 225 -> 132;
            case 226 -> 138;
            case 227 -> 96;
            case 228 -> 227;
            case 229 -> 24;
            case 230 -> 29;
            case 231 -> 115;
            case 232 -> 142;
            case 233 -> 17;
            case 234 -> 27;
            case 235 -> 49;
            case 236 -> 222;
            case 237 -> 93;
            case 238 -> 68;
            case 239 -> 15;
            case 240 -> 163;
            case 241 -> 9;
            case 242 -> 213;
            case 243 -> 108;
            case 244 -> 84;
            case 245 -> 155;
            case 246 -> 244;
            case 247 -> 129;
            case 248 -> 126;
            case 249 -> 34;
            case 250 -> 113;
            case 251 -> 57;
            case 252 -> 186;
            case 253 -> 221;
            case 254 -> 105;
            default -> 86;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29533;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
