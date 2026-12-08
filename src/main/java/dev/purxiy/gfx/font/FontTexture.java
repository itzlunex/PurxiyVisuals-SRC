package dev.purxiy.gfx.font;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_12137;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.system.MemoryUtil;

public final class FontTexture implements AutoCloseable {
   static final int SIZE = 2048;
   private static final int GUTTER = 1;
   private static final int SHELF_STEP = 8;
   private final List<FontTexture.u> pages = new ArrayList<>();
   private final ConcurrentLinkedQueue<FontTexture.p> pending = new ConcurrentLinkedQueue<>();
   private int uploadedGlyphs;

   void enqueue(FontHelper_Q glyph, dev.purxiy.gfx.font.FontHelper_P.w field) {
      this.pending.add(new FontTexture.p(glyph, field));
   }

   public void flushUploads() {
      if (!this.pending.isEmpty()) {
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         ByteBuffer staging = null;

         FontTexture.p p;
         try {
            while ((p = this.pending.poll()) != null) {
               dev.purxiy.gfx.font.FontHelper_P.w f = p.field();
               FontTexture.u page = this.allocate(f.width(), f.height());
               int[] slot = page.lastSlot;
               int size = f.width() * f.height();
               if (staging == null || staging.capacity() < size) {
                  if (staging != null) {
                     MemoryUtil.memFree(staging);
                  }

                  staging = MemoryUtil.memAlloc(Math.max(size, 16384));
               }

               staging.clear();
               staging.put(f.data(), 0, size).flip();
               encoder.writeToTexture(page.texture, staging, class_1012.field_4998, 0, 0, slot[0], slot[1], f.width(), f.height());
               FontHelper_Q g = p.glyph();
               g.page = page.view;
               g.u0 = (float)slot[0] / 2048.0F;
               g.v0 = (float)slot[1] / 2048.0F;
               g.u1 = (float)(slot[0] + f.width()) / 2048.0F;
               g.v1 = (float)(slot[1] + f.height()) / 2048.0F;
               g.state = 1;
               this.uploadedGlyphs++;
            }
         } finally {
            if (staging != null) {
               MemoryUtil.memFree(staging);
            }
         }
      }
   }

   public class_12137 sampler() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
   }

   public int glyphCount() {
      return this.uploadedGlyphs;
   }

   public int pageCount() {
      return this.pages.size();
   }

   private FontTexture.u allocate(int w, int h) {
      for (FontTexture.u page : this.pages) {
         if (page.tryPlace(w, h)) {
            return page;
         }
      }

      FontTexture.u pagex = new FontTexture.u(this.pages.size());
      this.pages.add(pagex);
      if (!pagex.tryPlace(w, h)) {
         throw new IllegalStateException("Glyph of " + w + "x" + h + " does not fit an empty atlas page");
      } else {
         return pagex;
      }
   }

   @Override
   public void close() {
      for (FontTexture.u page : this.pages) {
         page.view.close();
         page.texture.close();
      }

      this.pages.clear();
   }

   private static record p(FontHelper_Q glyph, dev.purxiy.gfx.font.FontHelper_P.w field) {
   }

   private static final class u {
      final GpuTexture texture;
      final GpuTextureView view;
      final List<int[]> shelves = new ArrayList<>();
      int bottom;
      final int[] lastSlot = new int[2];

      u(int index) {
         GpuDevice device = RenderSystem.getDevice();
         this.texture = device.createTexture(() -> "Purxiy glyph atlas " + index, 13, TextureFormat.RED8, 2048, 2048, 1, 1);
         this.view = device.createTextureView(this.texture);
         device.createCommandEncoder().clearColorTexture(this.texture, 0);
      }

      boolean tryPlace(int w, int h) {
         int gw = w + 1;
         int shelfHeight = (h + 1 + 8 - 1) / 8 * 8;

         for (int[] shelf : this.shelves) {
            if (shelf[1] == shelfHeight && shelf[2] + gw <= 2048) {
               this.lastSlot[0] = shelf[2];
               this.lastSlot[1] = shelf[0];
               shelf[2] += gw;
               return true;
            }
         }

         if (this.bottom + shelfHeight <= 2048 && gw <= 2048) {
            int[] shelfx = new int[]{this.bottom, shelfHeight, gw};
            this.shelves.add(shelfx);
            this.lastSlot[0] = 0;
            this.lastSlot[1] = this.bottom;
            this.bottom += shelfHeight;
            return true;
         } else {
            return false;
         }
      }
   }
}
