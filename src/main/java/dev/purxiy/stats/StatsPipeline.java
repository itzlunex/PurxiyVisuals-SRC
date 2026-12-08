package dev.purxiy.stats;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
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

public final class StatsPipeline {
   private static final int STRIDE = class_290.field_1577.getVertexSize();
   private static final int UNIFORM_BYTES = 160;
   private static final int MAX_VERTICES = 480468;
   public static final float HEIGHT = 32.5F;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/profile_avatar"))
      .withVertexShader(RenderBridge.id("core/profile_avatar"))
      .withFragmentShader(RenderBridge.id("core/profile_avatar"))
      .withUniform("ProfileAvatar", class_10789.field_60031)
      .withUniform("PurxiyTheme", class_10789.field_60031)
      .withSampler("Sampler0")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   @Nullable
   private static class_6367 target;
   @Nullable
   private static GpuBuffer vertexBuffer;
   @Nullable
   private static GpuBuffer uniforms;
   @Nullable
   private static ByteBuffer vertices;
   @Nullable
   private static ByteBuffer staging;
   @Nullable
   private static String lastError;
   private static final Matrix4f PROJECTION = new Matrix4f();
   private static final Matrix4f VIEW = new Matrix4f();
   private static final Matrix4f VIEW_PROJECTION = new Matrix4f();
   private static final Matrix4f ROOT = new Matrix4f();
   private static final Matrix4f PART = new Matrix4f();
   private static final Vector3f P = new Vector3f();
   private static final Vector3f N = new Vector3f();
   private static final float[] CORNERS = new float[24];

   private StatsPipeline() {
   }

   public static boolean draw(
      dev.purxiy.gfx.GfxAlphaDepth c, class_8685 skin, StatsPipeline.x pose, float x, float y, float w, float h, float scale, float floor, float build, float hover, float time
   ) {
      if (!(w <= 1.0F) && !(h <= 1.0F) && !(scale <= 0.0F) && !(c.alpha() <= 0.004F)) {
         GpuTextureView body = StatsHelper_Y.view(skin.comp_1626().comp_3627());
         if (body == null) {
            return false;
         } else {
            class_12081 capeAsset = skin.comp_1627();
            GpuTextureView cape = capeAsset == null ? null : StatsHelper_Y.view(capeAsset.comp_3627());

            try {
               GpuDevice device = RenderSystem.getDevice();
               if (!device.precompilePipeline(PIPELINE).isValid()) {
                  return false;
               } else {
                  float sx = (float)Math.hypot((double)c.transform().m00(), (double)c.transform().m01());
                  float sy = (float)Math.hypot((double)c.transform().m10(), (double)c.transform().m11());
                  float limit = (float)Math.min(4096, device.getMaxTextureSize());
                  float density = Math.min(Math.max(0.5F, 2.0F * c.pixelScale() * Math.max(sx, sy)), Math.min(limit / w, limit / h));
                  int pixelsWide = Math.max(1, Math.round(w * density));
                  int pixelsHigh = Math.max(1, Math.round(h * density));
                  ensureResources(pixelsWide, pixelsHigh);
                  ByteBuffer out = vertices;
                  out.clear();
                  int bodyVertices = mesh(out, pose, skin.comp_1629() == class_7920.field_41122, dev.purxiy.loader.fabric.bridge.MixinListener_P.layers(skin));
                  int capeVertices = cape != null ? cape(out, pose) : 0;
                  out.flip();
                  CommandEncoder encoder = device.createCommandEncoder();
                  encoder.writeToBuffer(vertexBuffer.slice(0L, (long)out.remaining()), out);
                  camera(w, h, scale, floor);
                  float scan = build >= 0.999F ? 1000.0F : -3.0F + build * 38.5F;
                  int rim = dev.purxiy.ui.theme.ThemeUniforms.tint(-4357889);
                  Std140Builder params = Std140Builder.intoBuffer(staging.clear())
                     .putMat4f(VIEW_PROJECTION)
                     .putMat4f(VIEW)
                     .putVec4(scan, 3.2F, time, hover)
                     .putVec4(
                        0.74F * (float)dev.purxiy.gfx.GfxHelper_L.red(rim) / 189.0F,
                        0.5F * (float)dev.purxiy.gfx.GfxHelper_L.green(rim) / 128.0F,
                        1.0F * (float)dev.purxiy.gfx.GfxHelper_L.blue(rim) / 255.0F,
                        0.5F
                     );
                  encoder.writeToBuffer(uniforms.slice(), params.get());
                  GpuBuffer theme = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
                  class_12137 sampler = StatsHelper_Y.pixels();
                  RenderPass pass = encoder.createRenderPass(
                     () -> "Purxiy profile avatar", target.method_71639(), OptionalInt.of(0), target.method_71640(), OptionalDouble.of(1.0)
                  );

                  try {
                     pass.setPipeline(PIPELINE);
                     pass.setUniform("ProfileAvatar", uniforms);
                     pass.setUniform("PurxiyTheme", theme);
                     pass.setVertexBuffer(0, vertexBuffer);
                     pass.bindTexture("Sampler0", body, sampler);
                     pass.draw(0, bodyVertices);
                     if (capeVertices > 0) {
                        pass.bindTexture("Sampler0", cape, StatsHelper_Y.capeSampler(skin));
                        pass.draw(bodyVertices, capeVertices);
                     }
                  } catch (Throwable var35) {
                     if (pass != null) {
                        try {
                           pass.close();
                        } catch (Throwable var34) {
                           var35.addSuppressed(var34);
                        }
                     }

                     throw var35;
                  }

                  if (pass != null) {
                     pass.close();
                  }

                  c.image(
                     target.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, x, y, w, h, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -1
                  );
                  lastError = null;
                  return true;
               }
            } catch (RuntimeException var36) {
               if (!var36.toString().equals(lastError)) {
                  RenderBridge.LOGGER.error("Purxiy profile avatar could not render", var36);
               }

               lastError = var36.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static void camera(float w, float h, float scale, float floor) {
      float fov = (float)Math.toRadians(16.0);
      float visible = h / scale;
      float distance = visible / (2.0F * (float)Math.tan((double)(fov / 2.0F)));
      float target = (h / 2.0F - floor) / scale;
      float elevation = (float)Math.toRadians(7.0);
      PROJECTION.setPerspective(fov, w / h, Math.max(1.0F, distance - 60.0F), distance + 60.0F);
      VIEW.setLookAt(
         0.0F, target + distance * (float)Math.sin((double)elevation), distance * (float)Math.cos((double)elevation), 0.0F, target, 0.0F, 0.0F, 1.0F, 0.0F
      );
      PROJECTION.mul(VIEW, VIEW_PROJECTION);
   }

   private static int mesh(ByteBuffer out, StatsPipeline.x pose, boolean slim, @Nullable dev.purxiy.loader.fabric.bridge.MixinListener_P.e voxels) {
      float tall = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
      ROOT.identity().translate(0.0F, 24.0F * tall + pose.lift, 0.0F).rotateY(pose.yaw).scale(tall, -tall, -tall);
      float ticks = pose.time * 20.0F;
      float bob = (float)Math.cos((double)(ticks * 0.09F)) * 0.05F + 0.05F;
      float sway = (float)Math.sin((double)(ticks * 0.067F)) * 0.05F;
      float wave = smooth(pose.wave);
      float waveZ = 2.55F + 0.32F * (float)Math.sin((double)(pose.time * 9.5F));
      int n = 0;
      boolean base = voxels == null || !voxels.fullModel();
      float[][] joints = base ? dev.purxiy.loader.fabric.bridge.MixinListener_P.PIVOT : voxels.pivots();
      boolean rigidHead = voxels != null && voxels.rigidHead();
      part(joints[0][0], joints[0][1], joints[0][2], rigidHead ? 0.0F : pose.headPitch, rigidHead ? 0.0F : pose.headYaw, 0.0F);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(PART, 0);
      if (base) {
         n += box(out, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0, 0, 0.0F, 64.0F, 64.0F, 0);
      }

      n += outer(out, voxels, 0, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 32, 0, 0.5F);
      part(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(PART, 1);
      if (base) {
         n += box(out, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16, 16, 0.0F, 64.0F, 64.0F, 0);
      }

      n += outer(out, voxels, 1, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16, 32, 0.25F);
      float armW = slim ? 3.0F : 4.0F;
      part(joints[2][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), joints[2][1], joints[2][2], lerp(sway, -0.25F, wave), 0.0F, lerp(bob, waveZ, wave));
      if (base) {
         n += box(out, slim ? -2.0F : -3.0F, -2.0F, -2.0F, armW, 12.0F, 4.0F, 40, 16, 0.0F, 64.0F, 64.0F, 0);
      }

      n += outer(out, voxels, 2, slim ? -2.0F : -3.0F, -2.0F, -2.0F, armW, 12.0F, 4.0F, 40, 32, 0.25F);
      part(joints[3][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.armSpread(), joints[3][1], joints[3][2], -sway, 0.0F, -bob);
      if (base) {
         n += box(out, -1.0F, -2.0F, -2.0F, armW, 12.0F, 4.0F, 32, 48, 0.0F, 64.0F, 64.0F, 0);
      }

      n += outer(out, voxels, 3, -1.0F, -2.0F, -2.0F, armW, 12.0F, 4.0F, 48, 48, 0.25F);
      part(joints[4][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), joints[4][1], joints[4][2], 0.0F, 0.0F, 0.0F);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(PART, 4);
      if (base) {
         n += box(out, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0, 16, 0.0F, 64.0F, 64.0F, 0);
      }

      n += outer(out, voxels, 4, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0, 32, 0.25F);
      part(joints[5][0] * dev.purxiy.loader.fabric.bridge.MixinListener_P.bodyWidth(), joints[5][1], joints[5][2], 0.0F, 0.0F, 0.0F);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(PART, 5);
      if (base) {
         n += box(out, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 16, 48, 0.0F, 64.0F, 64.0F, 0);
      }

      return n + outer(out, voxels, 5, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0, 48, 0.25F);
   }

   private static int outer(
      ByteBuffer out,
      @Nullable dev.purxiy.loader.fabric.bridge.MixinListener_P.e voxels,
      int part,
      float x0,
      float y0,
      float z0,
      float w,
      float h,
      float d,
      int u,
      int v,
      float inflate
   ) {
      return voxels == null ? box(out, x0, y0, z0, w, h, d, u, v, inflate, 64.0F, 64.0F, 1) : dev.purxiy.loader.fabric.bridge.MixinListener_P.triangles(out, voxels, part, PART);
   }

   private static int cape(ByteBuffer out, StatsPipeline.x pose) {
      PART.set(ROOT);
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(PART, 1);
      PART.translate(0.0F, 0.0F, 2.0F).rotateX((float)Math.toRadians((double)pose.capeLean)).rotateY((float) Math.PI);
      return box(out, -5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0, 0, 0.0F, 64.0F, 32.0F, 0);
   }

   private static void part(float x, float y, float z, float xRot, float yRot, float zRot) {
      PART.set(ROOT).translate(x, y, z).rotateZYX(zRot, yRot, xRot);
   }

   private static int box(
      ByteBuffer out, float x0, float y0, float z0, float w, float h, float d, int u, int v, float inflate, float texW, float texH, int layer
   ) {
      float f = x0 - inflate;
      float g = y0 - inflate;
      float e = z0 - inflate;
      float s = x0 + w + inflate;
      float t = y0 + h + inflate;
      float q = z0 + d + inflate;
      float[] k = CORNERS;
      set(k, 0, f, g, e);
      set(k, 1, s, g, e);
      set(k, 2, s, t, e);
      set(k, 3, f, t, e);
      set(k, 4, f, g, q);
      set(k, 5, s, g, q);
      set(k, 6, s, t, q);
      set(k, 7, f, t, q);
      float c0 = (float)u;
      float c1 = (float)u + d;
      float c2 = (float)u + d + w;
      float c3 = (float)u + d + w + w;
      float c4 = (float)u + d + w + d;
      float c5 = (float)u + d + w + d + w;
      float r0 = (float)v;
      float r1 = (float)v + d;
      float r2 = (float)v + d + h;
      int n = 0;
      n += face(out, 5, 4, 0, 1, c1, r0, c2, r1, 0.0F, -1.0F, 0.0F, texW, texH, layer);
      n += face(out, 2, 3, 7, 6, c2, r1, c3, r0, 0.0F, 1.0F, 0.0F, texW, texH, layer);
      n += face(out, 0, 4, 7, 3, c0, r1, c1, r2, -1.0F, 0.0F, 0.0F, texW, texH, layer);
      n += face(out, 1, 0, 3, 2, c1, r1, c2, r2, 0.0F, 0.0F, -1.0F, texW, texH, layer);
      n += face(out, 5, 1, 2, 6, c2, r1, c4, r2, 1.0F, 0.0F, 0.0F, texW, texH, layer);
      return n + face(out, 4, 5, 6, 7, c4, r1, c5, r2, 0.0F, 0.0F, 1.0F, texW, texH, layer);
   }

   private static int face(
      ByteBuffer out, int a, int b, int c, int d, float u0, float v0, float u1, float v1, float nx, float ny, float nz, float texW, float texH, int layer
   ) {
      PART.transformDirection(N.set(nx, ny, nz)).normalize();
      vertex(out, a, u1 / texW, v0 / texH, layer);
      vertex(out, b, u0 / texW, v0 / texH, layer);
      vertex(out, c, u0 / texW, v1 / texH, layer);
      vertex(out, a, u1 / texW, v0 / texH, layer);
      vertex(out, c, u0 / texW, v1 / texH, layer);
      vertex(out, d, u1 / texW, v1 / texH, layer);
      return 6;
   }

   private static void vertex(ByteBuffer out, int corner, float u, float v, int layer) {
      PART.transformPosition(P.set(CORNERS[corner * 3], CORNERS[corner * 3 + 1], CORNERS[corner * 3 + 2]));
      out.putFloat(P.x).putFloat(P.y).putFloat(P.z);
      out.putFloat(u).putFloat(v);
      out.put((byte)-1).put((byte)-1).put((byte)-1).put((byte)(layer == 0 ? 0 : 255));
      out.put((byte)Math.round(N.x * 127.0F)).put((byte)Math.round(N.y * 127.0F)).put((byte)Math.round(N.z * 127.0F)).put((byte)0);
   }

   private static void set(float[] k, int i, float x, float y, float z) {
      k[i * 3] = x;
      k[i * 3 + 1] = y;
      k[i * 3 + 2] = z;
   }

   private static void ensureResources(int width, int height) {
      GpuDevice device = RenderSystem.getDevice();
      if (target == null) {
         target = new class_6367("Purxiy profile avatar", width, height, true);
      } else if (target.field_1482 != width || target.field_1481 != height) {
         target.method_1234(width, height);
      }

      if (uniforms == null) {
         uniforms = device.createBuffer(() -> "Purxiy profile avatar camera", 136, 160L);
         staging = MemoryUtil.memAlloc(160);
      }

      if (vertices == null) {
         vertices = MemoryUtil.memAlloc(480468 * STRIDE);
         vertexBuffer = device.createBuffer(() -> "Purxiy profile avatar mesh", 40, (long)(480468 * STRIDE));
      }
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   public static final class x {
      public float yaw;
      public float headYaw;
      public float headPitch;
      public float time;
      public float wave;
      public float lift;
      public float capeLean = 6.0F;
   }
}
