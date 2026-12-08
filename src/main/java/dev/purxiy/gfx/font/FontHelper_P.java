package dev.purxiy.gfx.font;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

final class FontHelper_P {
   static final int EM = 64;
   static final int SPREAD = 8;
   static final int OVERSAMPLE = 4;
   private static final float INF = 1.0E20F;

   private FontHelper_P() {
   }

   @Nullable
   static FontHelper_P.w rasterize(STBTTFontinfo info, int glyphIndex) {
      float scale = STBTruetype.stbtt_ScaleForMappingEmToPixels(info, 256.0F);
      MemoryStack stack = MemoryStack.stackPush();

      int ix0;
      int iy0;
      int ix1;
      int iy1;
      try {
         IntBuffer x0 = stack.mallocInt(1);
         IntBuffer y0 = stack.mallocInt(1);
         IntBuffer x1 = stack.mallocInt(1);
         IntBuffer y1 = stack.mallocInt(1);
         STBTruetype.stbtt_GetGlyphBitmapBox(info, glyphIndex, scale, scale, x0, y0, x1, y1);
         ix0 = x0.get(0);
         iy0 = y0.get(0);
         ix1 = x1.get(0);
         iy1 = y1.get(0);
      } catch (Throwable var36) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var35) {
               var36.addSuppressed(var35);
            }
         }

         throw var36;
      }

      if (stack != null) {
         stack.close();
      }

      if (ix1 > ix0 && iy1 > iy0) {
         int lx0 = Math.floorDiv(ix0, 4) - 8;
         int ly0 = Math.floorDiv(iy0, 4) - 8;
         int lx1 = -Math.floorDiv(-ix1, 4) + 8;
         int ly1 = -Math.floorDiv(-iy1, 4) + 8;
         int lw = lx1 - lx0;
         int lh = ly1 - ly0;
         int hw = lw * 4;
         int hh = lh * 4;
         int len = hw * hh;
         ByteBuffer coverage = MemoryUtil.memCalloc(len);
         float[] outer = new float[len];
         float[] inner = new float[len];

         try {
            int offset = (iy0 - ly0 * 4) * hw + (ix0 - lx0 * 4);
            ByteBuffer target = MemoryUtil.memSlice(coverage, offset, len - offset);
            STBTruetype.stbtt_MakeGlyphBitmap(info, target, ix1 - ix0, iy1 - iy0, hw, scale, scale, glyphIndex);

            for (int i = 0; i < len; i++) {
               float a = (float)(coverage.get(i) & 255) / 255.0F;
               if (a <= 0.0F) {
                  outer[i] = 1.0E20F;
                  inner[i] = 0.0F;
               } else if (a >= 1.0F) {
                  outer[i] = 0.0F;
                  inner[i] = 1.0E20F;
               } else {
                  float d = 0.5F - a;
                  outer[i] = d > 0.0F ? d * d : 0.0F;
                  inner[i] = d < 0.0F ? d * d : 0.0F;
               }
            }
         } finally {
            MemoryUtil.memFree(coverage);
         }

         int max = Math.max(hw, hh);
         float[] var44 = new float[max];
         float[] var45 = new float[max + 1];
         int[] var46 = new int[max];
         edt(outer, hw, hh, var44, var46, var45);
         edt(inner, hw, hh, var44, var46, var45);
         byte[] var47 = new byte[lw * lh];
         byte h = 2;

         for (int j = 0; j < lh; j++) {
            int sy = j * 4 + h;

            for (int ix = 0; ix < lw; ix++) {
               int sx = ix * 4 + h;
               float d = signed(outer, inner, (sy - 1) * hw + sx - 1)
                  + signed(outer, inner, (sy - 1) * hw + sx)
                  + signed(outer, inner, sy * hw + sx - 1)
                  + signed(outer, inner, sy * hw + sx);
               d = d * 0.25F / 4.0F;
               float value = 0.5F - d / 16.0F;
               int b = Math.round(Math.max(0.0F, Math.min(1.0F, value)) * 255.0F);
               var47[j * lw + ix] = (byte)b;
            }
         }

         return new FontHelper_P.w(lw, lh, var47, lx0, ly0);
      } else {
         return null;
      }
   }

   private static float signed(float[] outer, float[] inner, int i) {
      return (float)(Math.sqrt((double)outer[i]) - Math.sqrt((double)inner[i]));
   }

   private static void edt(float[] grid, int w, int h, float[] f, int[] v, float[] z) {
      for (int x = 0; x < w; x++) {
         edt1d(grid, x, w, h, f, v, z);
      }

      for (int y = 0; y < h; y++) {
         edt1d(grid, y * w, 1, w, f, v, z);
      }
   }

   private static void edt1d(float[] grid, int offset, int stride, int length, float[] f, int[] v, float[] z) {
      v[0] = 0;
      z[0] = -1.0E20F;
      z[1] = 1.0E20F;
      f[0] = grid[offset];
      int k = 0;

      for (int q = 1; q < length; q++) {
         f[q] = grid[offset + q * stride];
         float q2 = (float)q * (float)q;

         float s;
         do {
            int r = v[k];
            s = (f[q] - f[r] + q2 - (float)r * (float)r) / (float)(q - r) / 2.0F;
         } while (s <= z[k] && --k > -1);

         k++;
         v[k] = q;
         z[k] = s;
         z[k + 1] = 1.0E20F;
      }

      k = 0;

      for (int q = 0; q < length; q++) {
         while (z[k + 1] < (float)q) {
            k++;
         }

         int r = v[k];
         float qr = (float)(q - r);
         grid[offset + q * stride] = f[r] + qr * qr;
      }
   }

   static record w(int width, int height, byte[] data, int originX, int originY) {
   }
}
