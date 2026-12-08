package dev.purxiy.gfx;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.gfx.shader.ShaderResource;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Consumer;
import net.minecraft.class_1011;
import net.minecraft.class_1041;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_318;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class GfxPurxiyHUD {
   private static final GfxPurxiyHUD INSTANCE = new GfxPurxiyHUD();
   private static final int FRAME_UBO_SIZE = 112;
   private static final int SHEET_UBO_SIZE = 112;
   private static final int WORLD_BLUR_ITERATIONS = 2;
   private static final float SHEET_FADE = 0.2F;
   private static final Matrix4fc IDENTITY = new Matrix4f();
   private final GfxHelper_T hud = new GfxHelper_T("Purxiy HUD");
   private final GfxHelper_T ui = new GfxHelper_T("Purxiy UI");
   private final GfxHelper_T world = new GfxHelper_T("Purxiy World");
   private final GfxHelper_T menu = new GfxHelper_T("Purxiy Menu");
   private final GfxHelper_T sheet = new GfxHelper_T("Purxiy Sheet");
   private final dev.purxiy.gfx.shader.ShaderTexture blur = new dev.purxiy.gfx.shader.ShaderTexture();
   private final List<Consumer<class_1011>> screenshotRequests = new ArrayList<>();
   private GpuTexture whiteTexture;
   private GpuTextureView whiteView;
   private boolean gpuReady;
   private GpuBuffer sheetUniforms;
   private ByteBuffer sheetStaging;
   @Nullable
   private GpuTextureView sheetDepth;
   private float sheetM22 = -1.0F;
   private float sheetM32 = -0.1F;
   private float sheetBehind = 1.0F;
   @Nullable
   private GfxPurxiyHUD.j sheetSky;
   @Nullable
   private GfxPurxiyHUD.w sheetStanding;
   private final long startNanos = System.nanoTime();
   private long lastNanos = this.startNanos;
   private long frame;
   private double time;
   private float delta;
   private int framebufferWidth = 1;
   private int framebufferHeight = 1;
   private float designHeight = 720.0F;
   private int blurIterations = 4;
   private String lastError;

   private GfxPurxiyHUD() {
   }

   public static GfxPurxiyHUD get() {
      return INSTANCE;
   }

   public GfxAlphaDepth canvas() {
      return this.ui.canvas;
   }

   public GfxAlphaDepth hudCanvas() {
      return this.hud.canvas;
   }

   public GfxAlphaDepth menuCanvas() {
      return this.menu.canvas;
   }

   public GfxAlphaDepth worldCanvas() {
      return this.world.canvas;
   }

   public float time() {
      return (float)this.time;
   }

   public float delta() {
      return this.delta;
   }

   public long frame() {
      return this.frame;
   }

   public GfxPurxiyHUD.m stats() {
      return this.ui.stats;
   }

   public GfxPurxiyHUD.m hudStats() {
      return this.hud.stats;
   }

   public GfxPurxiyHUD.m worldStats() {
      return this.world.stats;
   }

   public void setDesignHeight(float units) {
      this.designHeight = Math.max(240.0F, units);
   }

   public void setUserScale(float scale) {
      this.ui.userScale = clampScale(scale);
   }

   public void setHudScale(float scale) {
      this.hud.userScale = clampScale(scale);
   }

   public void setBlurIterations(int iterations) {
      this.blurIterations = Math.max(1, Math.min(5, iterations));
   }

   public float mouseX() {
      return this.mouse(true, this.ui);
   }

   public float mouseY() {
      return this.mouse(false, this.ui);
   }

   public float hudMouseX() {
      return this.mouse(true, this.hud);
   }

   public float hudMouseY() {
      return this.mouse(false, this.hud);
   }

   public float fromGui(double guiCoordinate) {
      return (float)(guiCoordinate * (double)class_310.method_1551().method_22683().method_4495() / (double)this.ui.pixelScale);
   }

   public float hudFromGui(double guiCoordinate) {
      return (float)(guiCoordinate * (double)class_310.method_1551().method_22683().method_4495() / (double)this.hud.pixelScale);
   }

   public float hudToGui() {
      return this.hud.pixelScale / (float)class_310.method_1551().method_22683().method_4495();
   }

   public void requestScreenshot(Consumer<class_1011> consumer) {
      this.screenshotRequests.add(consumer);
   }

   public void beginFrame() {
      long now = System.nanoTime();
      this.delta = Math.min(0.1F, (float)(now - this.lastNanos) / 1.0E9F);
      this.lastNanos = now;
      this.time = (double)(now - this.startNanos) / 1.0E9;
      this.frame++;
      I18n.frame();
      ThemeUniforms.frame(this.delta);
      class_276 main = class_310.method_1551().method_1522();
      this.framebufferWidth = Math.max(1, main.field_1482);
      this.framebufferHeight = Math.max(1, main.field_1481);
      this.begin(this.hud);
      this.begin(this.ui);
      this.beginMenu();
      if (!this.gpuReady) {
         this.initGpu();
      }

      FontInterRegular.ATLAS.flushUploads();
   }

   private void begin(GfxHelper_T layer) {
      layer.pixelScale = Math.max(0.5F, (float)this.framebufferHeight / this.designHeight) * layer.userScale;
      layer.quads.reset();
      layer.canvas.begin((float)this.framebufferWidth / layer.pixelScale, (float)this.framebufferHeight / layer.pixelScale, layer.pixelScale);
      layer.open = true;
   }

   private void beginMenu() {
      GfxHelper_T layer = this.menu;
      layer.pixelScale = (float)Math.max(0.5, (double)class_310.method_1551().method_22683().method_4495());
      layer.quads.reset();
      layer.canvas.begin((float)this.framebufferWidth / layer.pixelScale, (float)this.framebufferHeight / layer.pixelScale, layer.pixelScale);
      layer.open = true;
   }

   public void flushMenu() {
      this.flush(this.menu);
   }

   public void flushHud() {
      this.flush(this.hud);
   }

   public void beginWorld() {
      class_276 main = class_310.method_1551().method_1522();
      this.framebufferWidth = Math.max(1, main.field_1482);
      this.framebufferHeight = Math.max(1, main.field_1481);
      if (!this.gpuReady) {
         this.initGpu();
      }

      this.begin(this.world);
      FontInterRegular.ATLAS.flushUploads();
   }

   public void flushWorld() {
      this.flush(this.world);
   }

   public GfxAlphaDepth beginSheet(Matrix4fc clipFromSheet, float width, float height, float pixelScale, Matrix4fc projection, float behind) {
      return this.beginSheet(clipFromSheet, width, height, pixelScale, projection, behind, null);
   }

   public GfxAlphaDepth beginSheet(Matrix4fc clipFromSheet, float width, float height, float pixelScale, Matrix4fc projection, float behind, @Nullable GfxPurxiyHUD.j sky) {
      return this.beginSheet(clipFromSheet, width, height, pixelScale, projection, behind, sky, null);
   }

   public GfxAlphaDepth beginSheet(
      Matrix4fc clipFromSheet, float width, float height, float pixelScale, Matrix4fc projection, float behind, @Nullable GfxPurxiyHUD.j sky, @Nullable GfxPurxiyHUD.w standing
   ) {
      return this.beginSheet(clipFromSheet, width, height, pixelScale, projection, behind, sky, standing, null);
   }

   public GfxAlphaDepth beginSheet(
      Matrix4fc clipFromSheet,
      float width,
      float height,
      float pixelScale,
      Matrix4fc projection,
      float behind,
      @Nullable GfxPurxiyHUD.j sky,
      @Nullable GfxPurxiyHUD.w standing,
      @Nullable GpuTextureView scene
   ) {
      class_276 main = class_310.method_1551().method_1522();
      this.framebufferWidth = Math.max(1, main.field_1482);
      this.framebufferHeight = Math.max(1, main.field_1481);
      if (!this.gpuReady) {
         this.initGpu();
      }

      GfxHelper_T layer = this.sheet;
      layer.pixelScale = Math.max(0.001F, pixelScale);
      layer.projection.set(clipFromSheet);
      layer.quads.reset();
      layer.canvas.begin(width, height, layer.pixelScale);
      layer.open = true;
      this.sheetDepth = scene != null ? scene : main.method_71640();
      this.sheetM22 = projection.m22();
      this.sheetM32 = projection.m32();
      this.sheetBehind = Math.max(0.0F, Math.min(1.0F, behind));
      this.sheetSky = sky;
      this.sheetStanding = sky == null ? standing : null;
      FontInterRegular.ATLAS.flushUploads();
      return layer.canvas;
   }

   public void flushSheet() {
      this.flush(this.sheet);
   }

   public void endFrame() {
      this.flush(this.ui);
      if (!this.screenshotRequests.isEmpty()) {
         class_276 main = class_310.method_1551().method_1522();

         for (Consumer<class_1011> request : this.screenshotRequests) {
            class_318.method_1663(main, request);
         }

         this.screenshotRequests.clear();
      }
   }

   private void flush(GfxHelper_T layer) {
      if (layer.open) {
         layer.open = false;
         long start = System.nanoTime();
         String unbalanced = layer.canvas.unbalanced();
         if (unbalanced != null) {
            this.reportError(layer.label + ": unbalanced canvas state at end of frame: " + unbalanced, null);
         }

         layer.stats.quads = layer.quads.quadCount();
         layer.stats.batches = layer.quads.batchCount();
         layer.stats.passes = 0;
         layer.stats.captures = 0;
         if (layer.quads.quadCount() > 0) {
            try {
               this.submit(layer);
            } catch (Throwable var6) {
               this.reportError(layer.label + " submission failed", var6);
            }
         }

         layer.stats.cpuMillis = (float)(System.nanoTime() - start) / 1000000.0F;
      }
   }

   private void submit(GfxHelper_T layer) {
      class_276 main = class_310.method_1551().method_1522();
      GpuTextureView target = main.method_71639();
      if (target != null) {
         GpuDevice device = RenderSystem.getDevice();
         CommandEncoder encoder = device.createCommandEncoder();
         ShaderResource quads = layer.quads;
         ByteBuffer vertices = quads.data();
         this.ensureBuffers(layer, vertices.remaining());
         encoder.writeToBuffer(layer.vertexBuffer.slice(0L, (long)vertices.remaining()), vertices);
         this.writeFrameUniforms(encoder, layer);
         boolean sheet = layer == this.sheet;
         if (sheet) {
            this.writeSheetUniforms(encoder);
         }

         class_5590 indices = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer indexBuffer = indices.method_68274(quads.quadCount() * 6);
         class_5595 indexType = indices.method_31924();
         class_12137 linear = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         GpuTextureView backdrop = this.whiteView;
         int batch = 0;

         for (int count = quads.batchCount(); batch < count; layer.stats.passes++) {
            if (quads.batchCaptures(batch)) {
               float strength = quads.batchCaptureStrength(batch);
               int iterations = layer != this.world && !sheet ? this.blurIterations : Math.min(2, this.blurIterations);
               backdrop = this.blur.run(target, iterations, 0.6F + 2.4F * strength);
               layer.stats.captures++;
            }

            RenderPass pass = encoder.createRenderPass(() -> layer.label, target, OptionalInt.empty());

            try {
               pass.setPipeline(sheet ? dev.purxiy.gfx.shader.ShaderPipeline.UI_SHEET : dev.purxiy.gfx.shader.ShaderPipeline.UI);
               pass.setUniform("PurxiyFrame", layer.frameUniforms);
               if (sheet) {
                  pass.setUniform("PurxiySheet", this.sheetUniforms);
                  pass.bindTexture(
                     "DepthSampler",
                     this.sheetDepth != null ? this.sheetDepth : this.whiteView,
                     RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                  );
               }

               pass.setVertexBuffer(0, layer.vertexBuffer);
               pass.setIndexBuffer(indexBuffer, indexType);
               pass.bindTexture("Sampler1", backdrop, linear);

               do {
                  GpuTextureView view = quads.batchView(batch);
                  if (view != null) {
                     pass.bindTexture("Sampler0", view, quads.batchSampler(batch));
                  } else {
                     pass.bindTexture("Sampler0", this.whiteView, linear);
                  }

                  pass.drawIndexed(0, quads.batchFirst(batch) * 6, quads.batchQuads(batch) * 6, 1);
                  batch++;
               } while (batch < count && !quads.batchCaptures(batch));
            } catch (Throwable var20) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (pass != null) {
               pass.close();
            }
         }
      }
   }

   private void writeFrameUniforms(CommandEncoder encoder, GfxHelper_T layer) {
      if (layer != this.sheet) {
         layer.projection.setOrtho(0.0F, layer.canvas.width(), layer.canvas.height(), 0.0F, -1.0F, 1.0F);
      }

      ByteBuffer buffer = layer.frameStaging;
      buffer.clear();
      layer.projection.get(0, buffer);
      buffer.putFloat(64, (float)this.framebufferWidth);
      buffer.putFloat(68, (float)this.framebufferHeight);
      buffer.putFloat(72, layer.pixelScale);
      buffer.putFloat(76, (float)(this.time % 3600.0));
      ThemeUniforms.writeLogo(buffer, 80);
      buffer.position(0).limit(112);
      encoder.writeToBuffer(layer.frameUniforms.slice(), buffer);
   }

   private void writeSheetUniforms(CommandEncoder encoder) {
      if (this.sheetUniforms == null) {
         this.sheetUniforms = RenderSystem.getDevice().createBuffer(() -> "Purxiy sheet", 136, 112L);
         this.sheetStaging = MemoryUtil.memAlloc(112);
      }

      ByteBuffer buffer = this.sheetStaging;
      buffer.clear();
      buffer.putFloat(0, this.sheetM22);
      buffer.putFloat(4, this.sheetM32);
      buffer.putFloat(8, this.sheetBehind);
      buffer.putFloat(12, 0.2F);
      GfxPurxiyHUD.j sky = this.sheetSky;
      buffer.putFloat(16, sky != null ? 1.0F : 0.0F);
      buffer.putFloat(20, sky != null ? sky.cameraY() : 0.0F);
      buffer.putFloat(24, sky != null ? sky.cloudY() : 0.0F);
      buffer.putFloat(28, sky != null ? sky.fogStart() : 0.0F);
      buffer.putFloat(32, sky != null ? sky.fogEnd() : 1.0F);
      GfxPurxiyHUD.w standing = this.sheetStanding;
      buffer.putFloat(36, standing != null ? 1.0F : 0.0F);
      buffer.putFloat(40, standing != null ? standing.lowTop() : 0.0F);
      buffer.putFloat(44, 0.0F);
      (sky != null ? sky.world() : (standing != null ? standing.world() : IDENTITY)).get(48, buffer);
      buffer.position(0).limit(112);
      encoder.writeToBuffer(this.sheetUniforms.slice(), buffer);
   }

   private void ensureBuffers(GfxHelper_T layer, int bytes) {
      GpuDevice device = RenderSystem.getDevice();
      if (layer.frameUniforms == null) {
         layer.frameUniforms = device.createBuffer(() -> layer.label + " frame uniforms", 136, 112L);
         layer.frameStaging = MemoryUtil.memAlloc(112);
      }

      if (layer.vertexBuffer == null || layer.vertexBuffer.size() < (long)bytes) {
         long size = 1048576L;

         while (size < (long)bytes) {
            size <<= 1;
         }

         if (layer.vertexBuffer != null) {
            layer.vertexBuffer.close();
         }

         layer.vertexBuffer = device.createBuffer(() -> layer.label + " vertices", 40, size);
      }
   }

   private void initGpu() {
      GpuDevice device = RenderSystem.getDevice();
      this.whiteTexture = device.createTexture(() -> "Purxiy white", 5, TextureFormat.RGBA8, 1, 1, 1, 1);
      class_1011 white = new class_1011(1, 1, false);

      try {
         white.method_61941(0, 0, -1);
         device.createCommandEncoder().writeToTexture(this.whiteTexture, white);
      } catch (Throwable var6) {
         try {
            white.close();
         } catch (Throwable var5) {
            var6.addSuppressed(var5);
         }

         throw var6;
      }

      white.close();
      this.whiteView = device.createTextureView(this.whiteTexture);
      this.gpuReady = true;
      RenderBridge.LOGGER.info("Purxiy renderer ready ({} {}, {})", new Object[]{device.getBackendName(), device.getVersion(), device.getRenderer()});
   }

   private float mouse(boolean horizontal, GfxHelper_T layer) {
      class_310 mc = class_310.method_1551();
      class_1041 window = mc.method_22683();
      return horizontal
         ? (float)(mc.field_1729.method_1603() * (double)this.framebufferWidth / (double)Math.max(1, window.method_4480()) / (double)layer.pixelScale)
         : (float)(mc.field_1729.method_1604() * (double)this.framebufferHeight / (double)Math.max(1, window.method_4507()) / (double)layer.pixelScale);
   }

   private static float clampScale(float scale) {
      return Math.max(0.25F, Math.min(4.0F, scale));
   }

   private void reportError(String message, Throwable t) {
      String key = message + (t == null ? "" : t.toString());
      if (!key.equals(this.lastError)) {
         this.lastError = key;
         RenderBridge.LOGGER.error(message, t);
      }
   }

   public static record j(Matrix4fc world, float cameraY, float cloudY, float fogStart, float fogEnd) {
   }

   public static final class m {
      public int quads;
      public int batches;
      public int passes;
      public int captures;
      public float cpuMillis;
   }

   public static record w(Matrix4fc world, float lowTop) {
   }
}
