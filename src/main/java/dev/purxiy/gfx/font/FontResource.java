package dev.purxiy.gfx.font;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.core.i18n.I18n;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.concurrent.Executor;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class FontResource implements AutoCloseable {
   public static final float DISTANCE_RANGE = 0.25F;
   public final String name;
   public final float ascent;
   public final float descent;
   public final float lineGap;
   public final float capHeight;
   public final float xHeight;
   private final ByteBuffer data;
   private final STBTTFontinfo info;
   private final float emScale;
   private final FontTexture atlas;
   private final Executor workers;
   private final Int2ObjectOpenHashMap<FontHelper_Q> glyphs = new Int2ObjectOpenHashMap();
   private final Long2FloatOpenHashMap kerning = new Long2FloatOpenHashMap();
   private static final int DIRECT = 256;
   private final FontHelper_Q[] direct = new FontHelper_Q[256];

   FontResource(String name, String resource, FontTexture atlas, Executor workers) throws IOException {
      this.name = name;
      this.atlas = atlas;
      this.workers = workers;
      this.data = dev.purxiy.core.iris.IrisHelper_A.direct(resource);
      this.info = STBTTFontinfo.malloc();
      if (!STBTruetype.stbtt_InitFont(this.info, this.data)) {
         this.close();
         throw new IOException("Not a valid TrueType font: " + resource);
      } else {
         this.emScale = STBTruetype.stbtt_ScaleForMappingEmToPixels(this.info, 1.0F);
         this.kerning.defaultReturnValue(Float.NaN);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            IntBuffer a = stack.mallocInt(1);
            IntBuffer d = stack.mallocInt(1);
            IntBuffer g = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(this.info, a, d, g);
            this.ascent = (float)a.get(0) * this.emScale;
            this.descent = (float)(-d.get(0)) * this.emScale;
            this.lineGap = (float)g.get(0) * this.emScale;
         } catch (Throwable var10) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (stack != null) {
            stack.close();
         }

         float cap = this.inkTop(72);
         float x = this.inkTop(120);
         this.capHeight = cap > 0.0F ? cap : this.ascent * 0.72F;
         this.xHeight = x > 0.0F ? x : this.capHeight * 0.75F;
      }
   }

   private float inkTop(int codepoint) {
      MemoryStack stack = MemoryStack.stackPush();

      float var10;
      label43: {
         try {
            IntBuffer x0 = stack.mallocInt(1);
            IntBuffer y0 = stack.mallocInt(1);
            IntBuffer x1 = stack.mallocInt(1);
            IntBuffer y1 = stack.mallocInt(1);
            if (!STBTruetype.stbtt_GetCodepointBox(this.info, codepoint, x0, y0, x1, y1)) {
               var10 = 0.0F;
               break label43;
            }

            var10 = (float)y1.get(0) * this.emScale;
         } catch (Throwable var9) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (stack != null) {
            stack.close();
         }

         return var10;
      }

      if (stack != null) {
         stack.close();
      }

      return var10;
   }

   public float[] inkExtent(CharSequence text) {
      float below = 0.0F;
      float above = 0.0F;
      MemoryStack stack = MemoryStack.stackPush();

      try {
         IntBuffer x0 = stack.mallocInt(1);
         IntBuffer y0 = stack.mallocInt(1);
         IntBuffer x1 = stack.mallocInt(1);
         IntBuffer y1 = stack.mallocInt(1);
         int i = 0;

         while (i < text.length()) {
            int cp = Character.codePointAt(text, i);
            i += Character.charCount(cp);
            if (STBTruetype.stbtt_GetCodepointBox(this.info, cp, x0, y0, x1, y1)) {
               below = Math.max(below, (float)(-y0.get(0)) * this.emScale);
               above = Math.max(above, (float)y1.get(0) * this.emScale);
            }
         }
      } catch (Throwable var12) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (stack != null) {
         stack.close();
      }

      return new float[]{below, above};
   }

   public float lineHeight() {
      return this.ascent + this.descent + this.lineGap;
   }

   public boolean hasGlyph(int codepoint) {
      return STBTruetype.stbtt_FindGlyphIndex(this.info, codepoint) != 0;
   }

   public FontHelper_Q glyph(int codepoint) {
      if (codepoint >= 0 && codepoint < 256) {
         FontHelper_Q glyph = this.direct[codepoint];
         if (glyph == null) {
            glyph = this.lookup(codepoint);
            this.direct[codepoint] = glyph;
         }

         return glyph;
      } else {
         return this.lookup(codepoint);
      }
   }

   private FontHelper_Q lookup(int codepoint) {
      FontHelper_Q glyph = (FontHelper_Q)this.glyphs.get(codepoint);
      if (glyph == null) {
         glyph = this.create(codepoint);
         this.glyphs.put(codepoint, glyph);
      }

      return glyph;
   }

   private FontHelper_Q create(int codepoint) {
      int index = STBTruetype.stbtt_FindGlyphIndex(this.info, codepoint);
      MemoryStack stack = MemoryStack.stackPush();

      float advance;
      try {
         IntBuffer adv = stack.mallocInt(1);
         IntBuffer lsb = stack.mallocInt(1);
         STBTruetype.stbtt_GetGlyphHMetrics(this.info, index, adv, lsb);
         advance = (float)adv.get(0) * this.emScale;
      } catch (Throwable var8) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (stack != null) {
         stack.close();
      }

      FontHelper_Q glyph = new FontHelper_Q(codepoint, index, advance);
      if (!Character.isWhitespace(codepoint) && !Character.isISOControl(codepoint)) {
         this.workers.execute(() -> {
            try {
               FontHelper_P.w field = FontHelper_P.rasterize(this.info, index);
               if (field == null) {
                  glyph.state = 2;
                  return;
               }

               float em = 64.0F;
               glyph.x0 = (float)field.originX() / em;
               glyph.y0 = (float)field.originY() / em;
               glyph.x1 = (float)(field.originX() + field.width()) / em;
               glyph.y1 = (float)(field.originY() + field.height()) / em;
               this.atlas.enqueue(glyph, field);
            } catch (Throwable var6x) {
               glyph.state = 2;
               RenderBridge.LOGGER.error("Failed to rasterize glyph U+{} of {}", new Object[]{Integer.toHexString(codepoint), this.name, var6x});
            }
         });
         return glyph;
      } else {
         glyph.state = 2;
         return glyph;
      }
   }

   public float kerning(FontHelper_Q left, FontHelper_Q right) {
      if (right.codepoint >= 0 && right.codepoint < 256) {
         float[] row = left.kerningAfter;
         if (row == null) {
            row = new float[256];
            Arrays.fill(row, Float.NaN);
            left.kerningAfter = row;
         }

         float k = row[right.codepoint];
         if (Float.isNaN(k)) {
            k = this.pairKerning(left, right);
            row[right.codepoint] = k;
         }

         return k;
      } else {
         return this.pairKerning(left, right);
      }
   }

   private float pairKerning(FontHelper_Q left, FontHelper_Q right) {
      long key = (long)left.index << 32 | (long)right.index & 4294967295L;
      float k = this.kerning.get(key);
      if (Float.isNaN(k)) {
         k = (float)STBTruetype.stbtt_GetGlyphKernAdvance(this.info, left.index, right.index) * this.emScale;
         this.kerning.put(key, k);
      }

      return k;
   }

   public float width(CharSequence text, float size, float tracking) {
      return this.measure(I18n.display(text), size, tracking);
   }

   public float measure(CharSequence text, float size, float tracking) {
      float pen = 0.0F;
      FontHelper_Q previous = null;
      int count = 0;
      int i = 0;

      while (i < text.length()) {
         int cp = Character.codePointAt(text, i);
         i += Character.charCount(cp);
         FontHelper_Q glyph = this.glyph(cp);
         if (previous != null) {
            pen += this.kerning(previous, glyph);
         }

         pen += glyph.advance;
         count++;
         previous = glyph;
      }

      if (count > 1) {
         pen += tracking * (float)(count - 1);
      }

      return pen * size;
   }

   public float width(CharSequence text, float size) {
      return this.width(text, size, 0.0F);
   }

   public void preload(CharSequence characters) {
      int i = 0;

      while (i < characters.length()) {
         int cp = Character.codePointAt(characters, i);
         i += Character.charCount(cp);
         this.glyph(cp);
      }
   }

   @Override
   public void close() {
      this.info.free();
      MemoryUtil.memFree(this.data);
   }
}
