package dev.purxiy.gfx.shader;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.class_12137;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class ShaderResource implements AutoCloseable {
   private static final int INITIAL_QUADS = 4096;
   private long address;
   private int capacity;
   private int quads;
   private GpuTextureView[] views = new GpuTextureView[64];
   private class_12137[] samplers = new class_12137[64];
   private int[] firsts = new int[64];
   private int[] counts = new int[64];
   private boolean[] captures = new boolean[64];
   private float[] strengths = new float[64];
   private int batches;
   private boolean pendingCapture;
   private float pendingStrength;
   private boolean hasCapture;

   public ShaderResource() {
      this.capacity = 4096;
      this.address = MemoryUtil.nmemAlloc((long)this.capacity * (long)ShaderPosLocal.QUAD_SIZE);
      if (this.address == 0L) {
         throw new OutOfMemoryError("Purxiy: could not allocate the quad buffer");
      }
   }

   public void reset() {
      this.quads = 0;
      this.batches = 0;
      this.pendingCapture = false;
      this.hasCapture = false;

      for (int i = 0; i < this.views.length; i++) {
         this.views[i] = null;
         this.samplers[i] = null;
      }
   }

   public void requestCapture(float strength) {
      this.pendingCapture = true;
      this.pendingStrength = strength;
      this.hasCapture = true;
   }

   public void ensureBackdrop(float strength) {
      if (!this.hasCapture) {
         if (this.batches == 0) {
            this.requestCapture(strength);
         } else {
            this.captures[0] = true;
            this.strengths[0] = strength;
            this.hasCapture = true;
         }
      }
   }

   public long reserve(@Nullable GpuTextureView view, @Nullable class_12137 sampler) {
      int b = this.batches - 1;
      boolean newBatch = b < 0 || this.pendingCapture;
      if (!newBatch && view != null) {
         if (this.views[b] == null) {
            this.views[b] = view;
            this.samplers[b] = sampler;
         } else if (this.views[b] != view || this.samplers[b] != sampler) {
            newBatch = true;
         }
      }

      if (newBatch) {
         b = this.pushBatch(view, sampler);
      }

      this.counts[b]++;
      if (this.quads == this.capacity) {
         this.grow();
      }

      return this.address + (long)(this.quads++) * (long)ShaderPosLocal.QUAD_SIZE;
   }

   private int pushBatch(@Nullable GpuTextureView view, @Nullable class_12137 sampler) {
      if (this.batches == this.views.length) {
         int n = this.batches * 2;
         this.views = Arrays.copyOf(this.views, n);
         this.samplers = Arrays.copyOf(this.samplers, n);
         this.firsts = Arrays.copyOf(this.firsts, n);
         this.counts = Arrays.copyOf(this.counts, n);
         this.captures = Arrays.copyOf(this.captures, n);
         this.strengths = Arrays.copyOf(this.strengths, n);
      }

      int b = this.batches++;
      this.views[b] = view;
      this.samplers[b] = sampler;
      this.firsts[b] = this.quads;
      this.counts[b] = 0;
      this.captures[b] = this.pendingCapture;
      this.strengths[b] = this.pendingStrength;
      this.pendingCapture = false;
      return b;
   }

   private void grow() {
      int newCapacity = this.capacity * 2;
      long newAddress = MemoryUtil.nmemRealloc(this.address, (long)newCapacity * (long)ShaderPosLocal.QUAD_SIZE);
      if (newAddress == 0L) {
         throw new OutOfMemoryError("Purxiy: could not grow the quad buffer to " + newCapacity + " quads");
      } else {
         this.address = newAddress;
         this.capacity = newCapacity;
      }
   }

   public static void shared(
      long q,
      float halfW,
      float halfH,
      float r0,
      float r1,
      float r2,
      float r3,
      int mode,
      float p1,
      float p2,
      int flags,
      float clipX0,
      float clipY0,
      float clipX1,
      float clipY1,
      float clipRadius,
      float pxSize,
      float e2,
      float e3,
      int abgr2
   ) {
      MemoryUtil.memPutFloat(q + 16L + 8L, halfW);
      MemoryUtil.memPutFloat(q + 16L + 12L, halfH);
      MemoryUtil.memPutFloat(q + 32L, r0);
      MemoryUtil.memPutFloat(q + 32L + 4L, r1);
      MemoryUtil.memPutFloat(q + 32L + 8L, r2);
      MemoryUtil.memPutFloat(q + 32L + 12L, r3);
      MemoryUtil.memPutFloat(q + 48L, (float)mode);
      MemoryUtil.memPutFloat(q + 48L + 4L, p1);
      MemoryUtil.memPutFloat(q + 48L + 8L, p2);
      MemoryUtil.memPutFloat(q + 48L + 12L, (float)flags);
      MemoryUtil.memPutFloat(q + 64L, clipX0);
      MemoryUtil.memPutFloat(q + 64L + 4L, clipY0);
      MemoryUtil.memPutFloat(q + 64L + 8L, clipX1);
      MemoryUtil.memPutFloat(q + 64L + 12L, clipY1);
      MemoryUtil.memPutFloat(q + 80L, clipRadius);
      MemoryUtil.memPutFloat(q + 80L + 4L, pxSize);
      MemoryUtil.memPutFloat(q + 80L + 8L, e2);
      MemoryUtil.memPutFloat(q + 80L + 12L, e3);
      MemoryUtil.memPutInt(q + 100L, abgr2);
      MemoryUtil.memCopy(q, q + (long)ShaderPosLocal.VERTEX_SIZE, (long)ShaderPosLocal.VERTEX_SIZE);
      MemoryUtil.memCopy(q, q + (long)ShaderPosLocal.VERTEX_SIZE * 2L, (long)ShaderPosLocal.VERTEX_SIZE);
      MemoryUtil.memCopy(q, q + (long)ShaderPosLocal.VERTEX_SIZE * 3L, (long)ShaderPosLocal.VERTEX_SIZE);
   }

   public static void corner(long q, int i, float x, float y, float localX, float localY, float u, float v, int abgr) {
      long p = q + (long)i * (long)ShaderPosLocal.VERTEX_SIZE;
      MemoryUtil.memPutFloat(p + 0L, x);
      MemoryUtil.memPutFloat(p + 0L + 4L, y);
      MemoryUtil.memPutFloat(p + 0L + 8L, localX);
      MemoryUtil.memPutFloat(p + 0L + 12L, localY);
      MemoryUtil.memPutFloat(p + 16L, u);
      MemoryUtil.memPutFloat(p + 16L + 4L, v);
      MemoryUtil.memPutInt(p + 96L, abgr);
   }

   public int quadCount() {
      return this.quads;
   }

   public int batchCount() {
      return this.batches;
   }

   @Nullable
   public GpuTextureView batchView(int b) {
      return this.views[b];
   }

   @Nullable
   public class_12137 batchSampler(int b) {
      return this.samplers[b];
   }

   public int batchFirst(int b) {
      return this.firsts[b];
   }

   public int batchQuads(int b) {
      return this.counts[b];
   }

   public boolean batchCaptures(int b) {
      return this.captures[b];
   }

   public float batchCaptureStrength(int b) {
      return this.strengths[b];
   }

   public ByteBuffer data() {
      return MemoryUtil.memByteBuffer(this.address, this.quads * ShaderPosLocal.QUAD_SIZE);
   }

   @Override
   public void close() {
      if (this.address != 0L) {
         MemoryUtil.nmemFree(this.address);
         this.address = 0L;
      }
   }
}
