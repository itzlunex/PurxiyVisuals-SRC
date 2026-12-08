package dev.purxiy.core.image;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class ImageHelper_N {
   private ImageHelper_N() {
   }

   public static ImageHelper_N.v decode(byte[] data, int maxShort) throws IOException {
      ByteBuffer encoded = MemoryUtil.memAlloc(data.length);

      ImageHelper_N.v var11;
      try {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            encoded.put(data).flip();
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);
            IntBuffer channels = stack.mallocInt(1);
            ByteBuffer rgba = STBImage.stbi_load_from_memory(encoded, w, h, channels, 4);
            if (rgba == null) {
               throw new IOException(String.valueOf(STBImage.stbi_failure_reason()));
            }

            try {
               int width = w.get(0);
               int height = h.get(0);
               int factor = Math.max(1, Math.min(width, height) / Math.max(1, maxShort));
               var11 = orient(reduce(rgba, width, height, factor), exifOrientation(data));
            } finally {
               STBImage.stbi_image_free(rgba);
            }
         } catch (Throwable var24) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var22) {
                  var24.addSuppressed(var22);
               }
            }

            throw var24;
         }

         if (stack != null) {
            stack.close();
         }
      } finally {
         MemoryUtil.memFree(encoded);
      }

      return var11;
   }

   static ImageHelper_N.v reduce(ByteBuffer rgba, int width, int height, int factor) {
      int w = Math.max(1, width / factor);
      int h = Math.max(1, height / factor);
      int[] out = new int[w * h];

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            long r = 0L;
            long g = 0L;
            long b = 0L;
            long a = 0L;

            for (int dy = 0; dy < factor; dy++) {
               int row = (y * factor + dy) * width;

               for (int dx = 0; dx < factor; dx++) {
                  int i = (row + x * factor + dx) * 4;
                  int pa = rgba.get(i + 3) & 255;
                  r += (long)(rgba.get(i) & 255) * (long)pa;
                  g += (long)(rgba.get(i + 1) & 255) * (long)pa;
                  b += (long)(rgba.get(i + 2) & 255) * (long)pa;
                  a += (long)pa;
               }
            }

            int n = factor * factor;
            int alpha = (int)((a + (long)(n / 2)) / (long)n);
            out[y * w + x] = a == 0L ? 0 : alpha << 24 | (int)(r / a) << 16 | (int)(g / a) << 8 | (int)(b / a);
         }
      }

      return new ImageHelper_N.v(w, h, out);
   }

   static ImageHelper_N.v orient(ImageHelper_N.v p, int orientation) {
      if (orientation >= 2 && orientation <= 8) {
         int sw = p.width();
         int sh = p.height();
         boolean swap = orientation >= 5;
         int w = swap ? sh : sw;
         int h = swap ? sw : sh;
         int[] out = new int[w * h];

         for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
               int sx;
               int sy;
               switch (orientation) {
                  case 2:
                     sx = sw - 1 - x;
                     sy = y;
                     break;
                  case 3:
                     sx = sw - 1 - x;
                     sy = sh - 1 - y;
                     break;
                  case 4:
                     sx = x;
                     sy = sh - 1 - y;
                     break;
                  case 5:
                     sx = y;
                     sy = x;
                     break;
                  case 6:
                     sx = y;
                     sy = sh - 1 - x;
                     break;
                  case 7:
                     sx = sw - 1 - y;
                     sy = sh - 1 - x;
                     break;
                  default:
                     sx = sw - 1 - y;
                     sy = x;
               }

               out[y * w + x] = p.argb()[sy * sw + sx];
            }
         }

         return new ImageHelper_N.v(w, h, out);
      } else {
         return p;
      }
   }

   static int exifOrientation(byte[] d) {
      if (d.length >= 4 && (d[0] & 255) == 255 && (d[1] & 255) == 216) {
         int i = 2;

         while (i + 4 <= d.length) {
            if ((d[i] & 255) != 255) {
               return 1;
            }

            int marker = d[i + 1] & 255;
            if (marker != 216 && (marker < 208 || marker > 215) && marker != 1) {
               if (marker == 218 || marker == 217) {
                  return 1;
               }

               int length = (d[i + 2] & 255) << 8 | d[i + 3] & 255;
               int start = i + 4;
               if (marker == 225
                  && length >= 8
                  && start + 6 <= d.length
                  && d[start] == 69
                  && d[start + 1] == 120
                  && d[start + 2] == 105
                  && d[start + 3] == 102
                  && d[start + 4] == 0
                  && d[start + 5] == 0) {
                  return tiffOrientation(d, start + 6, Math.min(d.length, i + 2 + length));
               }

               i += 2 + length;
            } else {
               i += 2;
            }
         }

         return 1;
      } else {
         return 1;
      }
   }

   private static int tiffOrientation(byte[] d, int tiff, int end) {
      if (tiff + 8 > end) {
         return 1;
      } else {
         boolean little = d[tiff] == 73 && d[tiff + 1] == 73;
         if (little || d[tiff] == 77 && d[tiff + 1] == 77) {
            long ifd = (long)tiff + u32(d, tiff + 4, little);
            if (ifd + 2L > (long)end) {
               return 1;
            } else {
               int entries = u16(d, (int)ifd, little);

               for (int e = 0; e < entries; e++) {
                  int at = (int)ifd + 2 + e * 12;
                  if (at + 12 > end) {
                     return 1;
                  }

                  if (u16(d, at, little) == 274) {
                     int value = u16(d, at + 8, little);
                     return value >= 1 && value <= 8 ? value : 1;
                  }
               }

               return 1;
            }
         } else {
            return 1;
         }
      }
   }

   private static int u16(byte[] d, int at, boolean little) {
      int a = d[at] & 255;
      int b = d[at + 1] & 255;
      return little ? b << 8 | a : a << 8 | b;
   }

   private static long u32(byte[] d, int at, boolean little) {
      long v = 0L;

      for (int k = 0; k < 4; k++) {
         int shift = little ? k * 8 : (3 - k) * 8;
         v |= (long)(d[at + k] & 255) << shift;
      }

      return v;
   }

   public static record v(int width, int height, int[] argb) {
   }
}
