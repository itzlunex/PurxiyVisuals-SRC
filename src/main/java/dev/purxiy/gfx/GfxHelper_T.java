package dev.purxiy.gfx;

import com.mojang.blaze3d.buffers.GpuBuffer;
import dev.purxiy.gfx.shader.ShaderResource;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;

final class GfxHelper_T {
   final String label;
   final ShaderResource quads = new ShaderResource();
   final GfxAlphaDepth canvas = new GfxAlphaDepth(this.quads);
   final Matrix4f projection = new Matrix4f();
   final GfxPurxiyHUD.m stats = new GfxPurxiyHUD.m();
   float userScale = 1.0F;
   float pixelScale = 1.0F;
   boolean open;
   GpuBuffer vertexBuffer;
   GpuBuffer frameUniforms;
   ByteBuffer frameStaging;

   GfxHelper_T(String label) {
      this.label = label;
   }
}
