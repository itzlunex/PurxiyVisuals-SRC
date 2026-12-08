package dev.purxiy.gfx.shader;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.class_12137;
import org.lwjgl.system.MemoryUtil;

public final class ShaderTexture implements AutoCloseable {
   public static final int MAX_ITERATIONS = 5;
   private static final int USAGE = 14;
   private final GpuTexture[] textures = new GpuTexture[5];
   private final GpuTextureView[] views = new GpuTextureView[5];
   private int sourceWidth = -1;
   private int sourceHeight = -1;
   private GpuBuffer uniforms;
   private int uniformStride;
   private ByteBuffer staging;

   public GpuTextureView run(GpuTextureView source, int iterations, float offset) {
      int w = source.getWidth(0);
      int h = source.getHeight(0);
      this.ensureResources(w, h);
      iterations = Math.max(1, Math.min(5, iterations));
      GpuDevice device = RenderSystem.getDevice();
      CommandEncoder encoder = device.createCommandEncoder();
      class_12137 sampler = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      this.staging.clear();
      int slot = 0;

      for (int i = 0; i < iterations; i++) {
         int sw = i == 0 ? w : this.textures[i - 1].getWidth(0);
         int sh = i == 0 ? h : this.textures[i - 1].getHeight(0);
         this.putParams(slot++, sw, sh, offset);
      }

      for (int i = iterations - 1; i > 0; i--) {
         this.putParams(slot++, this.textures[i].getWidth(0), this.textures[i].getHeight(0), offset);
      }

      this.staging.position(0).limit(slot * this.uniformStride);
      encoder.writeToBuffer(this.uniforms.slice(0L, (long)slot * (long)this.uniformStride), this.staging);
      slot = 0;
      GpuTextureView src = source;

      for (int i = 0; i < iterations; i++) {
         this.pass(encoder, ShaderPipeline.BLUR_DOWN, src, this.views[i], sampler, slot++);
         src = this.views[i];
      }

      for (int i = iterations - 1; i > 0; i--) {
         this.pass(encoder, ShaderPipeline.BLUR_UP, this.views[i], this.views[i - 1], sampler, slot++);
      }

      return this.views[0];
   }

   private void putParams(int slot, int srcW, int srcH, float offset) {
      int base = slot * this.uniformStride;
      this.staging.putFloat(base, 0.5F / (float)srcW);
      this.staging.putFloat(base + 4, 0.5F / (float)srcH);
      this.staging.putFloat(base + 8, offset);
      this.staging.putFloat(base + 12, 0.0F);
   }

   private void pass(CommandEncoder encoder, RenderPipeline pipeline, GpuTextureView src, GpuTextureView dst, class_12137 sampler, int slot) {
      RenderPass pass = encoder.createRenderPass(() -> "Purxiy backdrop blur", dst, OptionalInt.empty());

      try {
         pass.setPipeline(pipeline);
         pass.setUniform("BlurInfo", this.uniforms.slice((long)slot * (long)this.uniformStride, 16L));
         pass.bindTexture("InSampler", src, sampler);
         pass.draw(0, 3);
      } catch (Throwable var11) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private void ensureResources(int w, int h) {
      GpuDevice device = RenderSystem.getDevice();
      if (this.uniforms == null) {
         int align = Math.max(16, device.getUniformOffsetAlignment());
         this.uniformStride = (16 + align - 1) / align * align;
         int slots = 10;
         this.uniforms = device.createBuffer(() -> "Purxiy blur params", 136, (long)this.uniformStride * (long)slots);
         this.staging = MemoryUtil.memAlloc(this.uniformStride * slots);
      }

      if (w != this.sourceWidth || h != this.sourceHeight) {
         this.releaseTextures();
         this.sourceWidth = w;
         this.sourceHeight = h;

         for (int i = 0; i < 5; i++) {
            int lw = Math.max(1, w >> i + 1);
            int lh = Math.max(1, h >> i + 1);
            int level = i;
            this.textures[i] = device.createTexture(() -> "Purxiy blur level " + level, 14, TextureFormat.RGBA8, lw, lh, 1, 1);
            this.views[i] = device.createTextureView(this.textures[i]);
         }
      }
   }

   private void releaseTextures() {
      for (int i = 0; i < 5; i++) {
         if (this.views[i] != null) {
            this.views[i].close();
            this.views[i] = null;
         }

         if (this.textures[i] != null) {
            this.textures[i].close();
            this.textures[i] = null;
         }
      }
   }

   @Override
   public void close() {
      this.releaseTextures();
      if (this.uniforms != null) {
         this.uniforms.close();
         this.uniforms = null;
      }

      if (this.staging != null) {
         MemoryUtil.memFree(this.staging);
         this.staging = null;
      }

      this.sourceWidth = this.sourceHeight = -1;
   }
}
