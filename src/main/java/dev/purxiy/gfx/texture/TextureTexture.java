package dev.purxiy.gfx.texture;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.purxiy.core.iris.IrisHelper_A;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1011;
import net.minecraft.class_12137;
import javax.annotation.Nullable;

public final class TextureTexture implements AutoCloseable {
   private final String name;
   private final int width;
   private final int height;
   @Nullable
   private GpuTexture texture;
   @Nullable
   private GpuTextureView view;
   @Nullable
   private class_1011 pending;

   private TextureTexture(String name, class_1011 image) {
      this.name = name;
      this.width = image.method_4307();
      this.height = image.method_4323();
      this.pending = image;
   }

   public static TextureTexture of(String name, class_1011 image) {
      return new TextureTexture(name, image);
   }

   public static TextureTexture load(String assetPath) {
      try {
         TextureTexture var2;
         try (InputStream in = IrisHelper_A.open("assets/purxiy/" + assetPath)) {
            var2 = new TextureTexture(assetPath, class_1011.method_4309(in));
         }

         return var2;
      } catch (IOException var6) {
         throw new IllegalStateException("Purxiy: failed to load texture " + assetPath, var6);
      }
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   public float aspect() {
      return (float)this.width / (float)this.height;
   }

   public GpuTextureView view() {
      if (this.view == null) {
         this.upload();
      }

      return this.view;
   }

   public class_12137 sampler() {
      return RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true);
   }

   private void upload() {
      class_1011 base = this.pending;
      if (base == null) {
         throw new IllegalStateException("Purxiy texture " + this.name + " was closed");
      } else {
         this.pending = null;
         premultiply(base);
         List<class_1011> mips = new ArrayList<>();
         mips.add(base);
         class_1011 level = base;

         while (level.method_4307() > 1 && level.method_4323() > 1 && mips.size() < 8) {
            level = downsample(level);
            mips.add(level);
         }

         GpuDevice device = RenderSystem.getDevice();
         this.texture = device.createTexture(() -> "Purxiy " + this.name, 5, TextureFormat.RGBA8, this.width, this.height, 1, mips.size());
         CommandEncoder encoder = device.createCommandEncoder();

         for (int mip = 0; mip < mips.size(); mip++) {
            class_1011 img = mips.get(mip);
            int w = this.texture.getWidth(mip);
            int h = this.texture.getHeight(mip);
            encoder.writeToTexture(this.texture, img, mip, 0, 0, 0, Math.min(w, img.method_4307()), Math.min(h, img.method_4323()), 0, 0);
            img.close();
         }

         this.view = device.createTextureView(this.texture);
      }
   }

   private static void premultiply(class_1011 image) {
      for (int y = 0; y < image.method_4323(); y++) {
         for (int x = 0; x < image.method_4307(); x++) {
            int c = image.method_61940(x, y);
            int a = c >>> 24;
            if (a != 255) {
               int r = (c >> 16 & 0xFF) * a / 255;
               int g = (c >> 8 & 0xFF) * a / 255;
               int b = (c & 0xFF) * a / 255;
               image.method_61941(x, y, a << 24 | r << 16 | g << 8 | b);
            }
         }
      }
   }

   private static class_1011 downsample(class_1011 src) {
      int w = Math.max(1, src.method_4307() >> 1);
      int h = Math.max(1, src.method_4323() >> 1);
      class_1011 dst = new class_1011(w, h, false);
      int sw = src.method_4307();
      int sh = src.method_4323();

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            int x0 = Math.min(x * 2, sw - 1);
            int x1 = Math.min(x * 2 + 1, sw - 1);
            int y0 = Math.min(y * 2, sh - 1);
            int y1 = Math.min(y * 2 + 1, sh - 1);
            int c0 = src.method_61940(x0, y0);
            int c1 = src.method_61940(x1, y0);
            int c2 = src.method_61940(x0, y1);
            int c3 = src.method_61940(x1, y1);
            int a = (c0 >>> 24) + (c1 >>> 24) + (c2 >>> 24) + (c3 >>> 24) + 2 >> 2;
            int r = (c0 >> 16 & 0xFF) + (c1 >> 16 & 0xFF) + (c2 >> 16 & 0xFF) + (c3 >> 16 & 0xFF) + 2 >> 2;
            int g = (c0 >> 8 & 0xFF) + (c1 >> 8 & 0xFF) + (c2 >> 8 & 0xFF) + (c3 >> 8 & 0xFF) + 2 >> 2;
            int b = (c0 & 0xFF) + (c1 & 0xFF) + (c2 & 0xFF) + (c3 & 0xFF) + 2 >> 2;
            dst.method_61941(x, y, a << 24 | r << 16 | g << 8 | b);
         }
      }

      return dst;
   }

   @Override
   public void close() {
      if (this.pending != null) {
         this.pending.close();
         this.pending = null;
      }

      if (this.view != null) {
         this.view.close();
         this.view = null;
      }

      if (this.texture != null) {
         this.texture.close();
         this.texture = null;
      }
   }
}
