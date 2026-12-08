package dev.purxiy.gfx;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.font.FontHelper_J;
import dev.purxiy.gfx.font.FontHelper_K;
import dev.purxiy.gfx.font.FontHelper_Q;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.gfx.shader.ShaderResource;
import java.util.List;
import net.minecraft.class_12137;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import javax.annotation.Nullable;

public final class GfxAlphaDepth {
   private static final int STACK = 64;
   private static final float AA = 1.5F;
   private static final float OPEN = 1000000.0F;
   private final ShaderResource quads;
   private final Matrix3x2fStack transform = new Matrix3x2fStack(64);
   private final Matrix3x2f shear = new Matrix3x2f();
   private final float[] alphaStack = new float[64];
   private int alphaDepth;
   private float alpha = 1.0F;
   private final float[] clipStack = new float[320];
   private int clipDepth;
   private float clipX0 = -1000000.0F;
   private float clipY0 = -1000000.0F;
   private float clipX1 = 1000000.0F;
   private float clipY1 = 1000000.0F;
   private float clipR;
   private float width;
   private float height;
   private float pixelScale = 1.0F;
   private float blurStrength = 1.0F;

   GfxAlphaDepth(ShaderResource quads) {
      this.quads = quads;
   }

   void begin(float width, float height, float pixelScale) {
      this.width = width;
      this.height = height;
      this.pixelScale = pixelScale;
      this.transform.clear();
      this.alphaDepth = 0;
      this.alpha = 1.0F;
      this.clipDepth = 0;
      this.clipX0 = -1000000.0F;
      this.clipY0 = -1000000.0F;
      this.clipX1 = 1000000.0F;
      this.clipY1 = 1000000.0F;
      this.clipR = 0.0F;
      this.blurStrength = 1.0F;
   }

   @Nullable
   String unbalanced() {
      return this.alphaDepth == 0 && this.clipDepth == 0 ? null : "alpha depth " + this.alphaDepth + ", clip depth " + this.clipDepth;
   }

   public float width() {
      return this.width;
   }

   public float height() {
      return this.height;
   }

   public float pixelScale() {
      return this.pixelScale;
   }

   public void push() {
      this.transform.pushMatrix();
   }

   public void pop() {
      this.transform.popMatrix();
   }

   public void translate(float x, float y) {
      this.transform.translate(x, y);
   }

   public void scale(float s) {
      this.transform.scale(s);
   }

   public void scale(float sx, float sy) {
      this.transform.scale(sx, sy);
   }

   public void rotate(float radians) {
      this.transform.rotate(radians);
   }

   public void scaleAround(float s, float pivotX, float pivotY) {
      this.transform.translate(pivotX, pivotY).scale(s).translate(-pivotX, -pivotY);
   }

   public void rotateAround(float radians, float pivotX, float pivotY) {
      this.transform.translate(pivotX, pivotY).rotate(radians).translate(-pivotX, -pivotY);
   }

   public void shear(float kx) {
      this.transform.mul(this.shear.set(1.0F, 0.0F, kx, 1.0F, 0.0F, 0.0F));
   }

   public Matrix3x2f transform() {
      return this.transform;
   }

   public void pushAlpha(float factor) {
      this.alphaStack[this.alphaDepth++] = this.alpha;
      this.alpha = this.alpha * Math.max(0.0F, Math.min(1.0F, factor));
   }

   public void popAlpha() {
      this.alpha = this.alphaStack[--this.alphaDepth];
   }

   public float alpha() {
      return this.alpha;
   }

   public void pushClip(float x, float y, float w, float h, float radius) {
      int i = this.clipDepth++ * 5;
      this.clipStack[i] = this.clipX0;
      this.clipStack[i + 1] = this.clipY0;
      this.clipStack[i + 2] = this.clipX1;
      this.clipStack[i + 3] = this.clipY1;
      this.clipStack[i + 4] = this.clipR;
      float ax = this.tx(x, y);
      float ay = this.ty(x, y);
      float bx = this.tx(x + w, y);
      float by = this.ty(x + w, y);
      float cx = this.tx(x + w, y + h);
      float cy = this.ty(x + w, y + h);
      float dx = this.tx(x, y + h);
      float dy = this.ty(x, y + h);
      this.clipX0 = Math.max(this.clipX0, min4(ax, bx, cx, dx));
      this.clipY0 = Math.max(this.clipY0, min4(ay, by, cy, dy));
      this.clipX1 = Math.min(this.clipX1, max4(ax, bx, cx, dx));
      this.clipY1 = Math.min(this.clipY1, max4(ay, by, cy, dy));
      this.clipR = radius * this.transformScale();
   }

   public void pushClip(float x, float y, float w, float h) {
      this.pushClip(x, y, w, h, 0.0F);
   }

   public void popClip() {
      int i = --this.clipDepth * 5;
      this.clipX0 = this.clipStack[i];
      this.clipY0 = this.clipStack[i + 1];
      this.clipX1 = this.clipStack[i + 2];
      this.clipY1 = this.clipStack[i + 3];
      this.clipR = this.clipStack[i + 4];
   }

   public void captureBackdrop() {
      this.quads.requestCapture(this.blurStrength);
   }

   public void blurStrength(float strength) {
      this.blurStrength = Math.max(0.0F, Math.min(1.0F, strength));
   }

   public void rect(float x, float y, float w, float h, int color) {
      this.box(x, y, w, h, 0.0F, 0.0F, 0.0F, 0.0F, color, color, color, color, 0.0F, 0, 0);
   }

   public void roundRect(float x, float y, float w, float h, float radius, int color) {
      this.box(x, y, w, h, radius, radius, radius, radius, color, color, color, color, 0.0F, 0, 0);
   }

   public void roundRect(float x, float y, float w, float h, float topLeft, float topRight, float bottomRight, float bottomLeft, int color) {
      this.box(x, y, w, h, topLeft, topRight, bottomRight, bottomLeft, color, color, color, color, 0.0F, 0, 0);
   }

   public void roundRectCorners(float x, float y, float w, float h, float radius, int topLeft, int topRight, int bottomRight, int bottomLeft) {
      this.box(x, y, w, h, radius, radius, radius, radius, topLeft, topRight, bottomRight, bottomLeft, 0.0F, 0, 0);
   }

   public void roundRectGradient(float x, float y, float w, float h, float radius, float degrees, int from, int to) {
      double a = Math.toRadians((double)degrees);
      float dx = (float)Math.cos(a);
      float dy = (float)Math.sin(a);
      float hw = w * 0.5F;
      float hh = h * 0.5F;
      float half = Math.abs(hw * dx) + Math.abs(hh * dy);
      this.box(
         x,
         y,
         w,
         h,
         radius,
         radius,
         radius,
         radius,
         GfxHelper_L.lerp(from, to, 0.5F + (-hw * dx - hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (hw * dx - hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (hw * dx + hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (-hw * dx + hh * dy) / (2.0F * half)),
         0.0F,
         0,
         0
      );
   }

   public void roundRectRadial(float x, float y, float w, float h, float radius, int center, int edge) {
      this.box(x, y, w, h, radius, radius, radius, radius, center, center, center, center, 0.0F, edge, 8);
   }

   public void roundRectBordered(float x, float y, float w, float h, float radius, int fill, float borderWidth, int borderColor) {
      this.box(x, y, w, h, radius, radius, radius, radius, fill, fill, fill, fill, borderWidth, borderColor, 0);
   }

   public void roundRectOutline(float x, float y, float w, float h, float radius, float thickness, int color) {
      this.box(x, y, w, h, radius, radius, radius, radius, 0, 0, 0, 0, thickness, color, 0);
   }

   public void roundRectOutlineGradient(float x, float y, float w, float h, float radius, float thickness, float degrees, int from, int to) {
      double a = Math.toRadians((double)degrees);
      float dx = (float)Math.cos(a);
      float dy = (float)Math.sin(a);
      float hw = w * 0.5F;
      float hh = h * 0.5F;
      float half = Math.abs(hw * dx) + Math.abs(hh * dy);
      this.box(
         x,
         y,
         w,
         h,
         radius,
         radius,
         radius,
         radius,
         GfxHelper_L.lerp(from, to, 0.5F + (-hw * dx - hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (hw * dx - hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (hw * dx + hh * dy) / (2.0F * half)),
         GfxHelper_L.lerp(from, to, 0.5F + (-hw * dx + hh * dy) / (2.0F * half)),
         thickness,
         0,
         32
      );
   }

   public void circle(float cx, float cy, float radius, int color) {
      this.box(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, radius, radius, radius, color, color, color, color, 0.0F, 0, 0);
   }

   public void circleRadial(float cx, float cy, float radius, int center, int edge) {
      this.roundRectRadial(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, center, edge);
   }

   public void shadow(float x, float y, float w, float h, float radius, float blur, int color) {
      this.shadow(x, y, w, h, radius, blur, 0.0F, 0.0F, 0.0F, color);
   }

   public void shadow(float x, float y, float w, float h, float radius, float blur, float spread, float offsetX, float offsetY, int color) {
      this.softBox(x - spread + offsetX, y - spread + offsetY, w + spread * 2.0F, h + spread * 2.0F, Math.max(0.0F, radius + spread), blur, color, 0);
   }

   public void glow(float x, float y, float w, float h, float radius, float blur, int color) {
      this.softBox(x, y, w, h, radius, blur, color, 16);
   }

   public void glowCircle(float cx, float cy, float radius, float blur, int color) {
      this.softBox(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, blur, color, 16);
   }

   public void softCircle(float cx, float cy, float radius, float blur, int color) {
      this.softBox(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, blur, color, 0);
   }

   private void softBox(float x, float y, float w, float h, float radius, float blur, int color, int flags) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         float sigma = Math.max(0.01F, blur * 0.5F);
         float hw = w * 0.5F;
         float hh = h * 0.5F;
         float extent = sigma * 3.0F + this.pixelSize();
         float r = Math.min(radius, Math.min(hw, hh));
         int c = GfxHelper_L.fade(color, this.alpha);
         if (c >>> 24 != 0) {
            this.quad(
               null,
               null,
               x + hw,
               y + hh,
               hw + extent,
               hh + extent,
               hw,
               hh,
               r,
               r,
               r,
               r,
               1,
               0.0F,
               sigma,
               flags,
               0.0F,
               0.0F,
               c,
               c,
               c,
               c,
               0,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );
         }
      }
   }

   public void ring(float cx, float cy, float radius, float thickness, int color) {
      this.arc(cx, cy, radius, thickness, 0.0F, 360.0F, color, color, true);
   }

   public void arc(float cx, float cy, float radius, float thickness, float startDeg, float sweepDeg, int color) {
      this.arc(cx, cy, radius, thickness, startDeg, sweepDeg, color, color, true);
   }

   public void arc(float cx, float cy, float radius, float thickness, float startDeg, float sweepDeg, int from, int to, boolean roundCaps) {
      if (sweepDeg != 0.0F && !(thickness <= 0.0F)) {
         if (sweepDeg < 0.0F) {
            startDeg += sweepDeg;
            sweepDeg = -sweepDeg;
            int t = from;
            from = to;
            to = t;
         }

         float sweep = (float)Math.toRadians((double)Math.min(sweepDeg, 360.0F));
         float start = (float)Math.toRadians((double)startDeg);
         float ht = thickness * 0.5F;
         float extent = radius + ht + this.pixelSize() * 1.5F;
         int flags = (roundCaps ? 2 : 0) | (from != to ? 4 : 0);
         int c = GfxHelper_L.fade(from, this.alpha);
         int c2 = GfxHelper_L.fade(to, this.alpha);
         this.quad(
            null,
            null,
            cx,
            cy,
            extent,
            extent,
            radius,
            radius,
            start,
            sweep,
            ht,
            0.0F,
            2,
            0.0F,
            0.0F,
            flags,
            0.0F,
            0.0F,
            c,
            c,
            c,
            c,
            c2,
            0.0F,
            0.0F,
            0.0F,
            0.0F
         );
      }
   }

   public void line(float x1, float y1, float x2, float y2, float width, int color) {
      this.line(x1, y1, x2, y2, width, color, color);
   }

   public void line(float x1, float y1, float x2, float y2, float width, int from, int to) {
      float dx = x2 - x1;
      float dy = y2 - y1;
      float len = (float)Math.sqrt((double)(dx * dx + dy * dy));
      float r = width * 0.5F;
      this.push();
      this.translate((x1 + x2) * 0.5F, (y1 + y2) * 0.5F);
      this.rotate((float)Math.atan2((double)dy, (double)dx));
      this.box(-len * 0.5F - r, -r, len + width, width, r, r, r, r, from, to, to, from, 0.0F, 0, 0);
      this.pop();
   }

   public void triangle(float ax, float ay, float bx, float by, float cx, float cy, int color) {
      this.triangle(ax, ay, bx, by, cx, cy, color, color, color);
   }

   public void triangle(float ax, float ay, float bx, float by, float cx, float cy, int ca, int cb, int cc) {
      float x0 = this.tx(ax, ay);
      float y0 = this.ty(ax, ay);
      float x1 = this.tx(bx, by);
      float y1 = this.ty(bx, by);
      float x2 = this.tx(cx, cy);
      float y2 = this.ty(cx, cy);
      if (!(Math.max(x0, Math.max(x1, x2)) < this.clipX0)
         && !(Math.min(x0, Math.min(x1, x2)) > this.clipX1)
         && !(Math.max(y0, Math.max(y1, y2)) < this.clipY0)
         && !(Math.min(y0, Math.min(y1, y2)) > this.clipY1)) {
         ca = GfxHelper_L.fade(ca, this.alpha);
         cb = GfxHelper_L.fade(cb, this.alpha);
         cc = GfxHelper_L.fade(cc, this.alpha);
         if ((ca | cb | cc) >>> 24 != 0) {
            long q = this.quads.reserve(null, null);
            ShaderResource.shared(
               q,
               1000000.0F,
               1000000.0F,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               0,
               0.0F,
               0.0F,
               0,
               this.clipX0,
               this.clipY0,
               this.clipX1,
               this.clipY1,
               this.clipR,
               this.pixelSize(),
               0.0F,
               0.0F,
               0
            );
            ShaderResource.corner(q, 0, x0, y0, 0.0F, 0.0F, 0.0F, 0.0F, GfxHelper_L.toAbgr(ca));
            ShaderResource.corner(q, 1, x1, y1, 0.0F, 0.0F, 0.0F, 0.0F, GfxHelper_L.toAbgr(cb));
            ShaderResource.corner(q, 2, x2, y2, 0.0F, 0.0F, 0.0F, 0.0F, GfxHelper_L.toAbgr(cc));
            ShaderResource.corner(q, 3, x2, y2, 0.0F, 0.0F, 0.0F, 0.0F, GfxHelper_L.toAbgr(cc));
         }
      }
   }

   public void image(dev.purxiy.gfx.texture.TextureTexture texture, float x, float y, float w, float h) {
      this.image(texture, x, y, w, h, 0.0F, -1);
   }

   public void image(dev.purxiy.gfx.texture.TextureTexture texture, float x, float y, float w, float h, float radius, int tint) {
      this.image(texture.view(), texture.sampler(), true, x, y, w, h, 0.0F, 0.0F, 1.0F, 1.0F, radius, tint);
   }

   public void logo(dev.purxiy.gfx.texture.TextureTexture texture, float x, float y, float w, float h, int tint) {
      this.picture(texture.view(), texture.sampler(), x, y, w, h, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, tint, 128);
   }

   public void imageSheen(dev.purxiy.gfx.texture.TextureTexture texture, float x, float y, float w, float h, int tint, float angle, float at, float width) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         int c = GfxHelper_L.fade(tint, this.alpha);
         if (c >>> 24 != 0) {
            float hw = w * 0.5F;
            float hh = h * 0.5F;
            float pad = this.pixelSize() * 1.5F;
            float du = pad / w;
            float dv = pad / h;
            this.quad(
               texture.view(),
               texture.sampler(),
               x + hw,
               y + hh,
               hw + pad,
               hh + pad,
               hw,
               hh,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               3,
               angle,
               0.0F,
               80,
               at,
               width,
               c,
               c,
               c,
               c,
               0,
               -du,
               -dv,
               1.0F + du,
               1.0F + dv
            );
         }
      }
   }

   public void image(
      GpuTextureView view,
      class_12137 sampler,
      boolean premultiplied,
      float x,
      float y,
      float w,
      float h,
      float u0,
      float v0,
      float u1,
      float v1,
      float radius,
      int tint
   ) {
      this.picture(view, sampler, x, y, w, h, u0, v0, u1, v1, radius, tint, premultiplied ? 0 : 1);
   }

   private void picture(
      GpuTextureView view, class_12137 sampler, float x, float y, float w, float h, float u0, float v0, float u1, float v1, float radius, int tint, int flags
   ) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         int c = GfxHelper_L.fade(tint, this.alpha);
         if (c >>> 24 != 0) {
            float hw = w * 0.5F;
            float hh = h * 0.5F;
            float pad = this.pixelSize() * 1.5F;
            float r = Math.min(radius, Math.min(hw, hh));
            float du = (u1 - u0) * pad / w;
            float dv = (v1 - v0) * pad / h;
            this.quad(
               view,
               sampler,
               x + hw,
               y + hh,
               hw + pad,
               hh + pad,
               hw,
               hh,
               r,
               r,
               r,
               r,
               3,
               0.0F,
               0.0F,
               flags,
               0.0F,
               0.0F,
               c,
               c,
               c,
               c,
               0,
               u0 - du,
               v0 - dv,
               u1 + du,
               v1 + dv
            );
         }
      }
   }

   public void imageCorners(
      GpuTextureView view,
      class_12137 sampler,
      boolean premultiplied,
      float x,
      float y,
      float w,
      float h,
      float u0,
      float v0,
      float u1,
      float v1,
      float topLeft,
      float topRight,
      float bottomRight,
      float bottomLeft,
      int tintTopLeft,
      int tintTopRight,
      int tintBottomRight,
      int tintBottomLeft
   ) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         int c0 = GfxHelper_L.fade(tintTopLeft, this.alpha);
         int c1 = GfxHelper_L.fade(tintTopRight, this.alpha);
         int c2 = GfxHelper_L.fade(tintBottomRight, this.alpha);
         int c3 = GfxHelper_L.fade(tintBottomLeft, this.alpha);
         if ((c0 | c1 | c2 | c3) >>> 24 != 0) {
            float hw = w * 0.5F;
            float hh = h * 0.5F;
            float pad = this.pixelSize() * 1.5F;
            float max = Math.min(hw, hh);
            float du = (u1 - u0) * pad / w;
            float dv = (v1 - v0) * pad / h;
            this.quad(
               view,
               sampler,
               x + hw,
               y + hh,
               hw + pad,
               hh + pad,
               hw,
               hh,
               Math.min(Math.max(topLeft, 0.0F), max),
               Math.min(Math.max(topRight, 0.0F), max),
               Math.min(Math.max(bottomRight, 0.0F), max),
               Math.min(Math.max(bottomLeft, 0.0F), max),
               3,
               0.0F,
               0.0F,
               premultiplied ? 0 : 1,
               0.0F,
               0.0F,
               c0,
               c1,
               c2,
               c3,
               0,
               u0 - du,
               v0 - dv,
               u1 + du,
               v1 + dv
            );
         }
      }
   }

   public void glass(float x, float y, float w, float h, float radius, int tint) {
      this.glass(x, y, w, h, radius, tint, 1.0F, 1.25F, 0.018F);
   }

   public void glass(float x, float y, float w, float h, float radius, int tint, float opacity, float saturation, float grain) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         float o = opacity * this.alpha;
         if (!(o <= 0.0F)) {
            float hw = w * 0.5F;
            float hh = h * 0.5F;
            float pad = this.pixelSize() * 1.5F;
            float r = Math.min(radius, Math.min(hw, hh));
            this.quads.ensureBackdrop(this.blurStrength);
            this.quad(
               null,
               null,
               x + hw,
               y + hh,
               hw + pad,
               hh + pad,
               hw,
               hh,
               r,
               r,
               r,
               r,
               5,
               0.0F,
               o,
               0,
               saturation,
               grain,
               tint,
               tint,
               tint,
               tint,
               0,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );
         }
      }
   }

   public float text(dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int color) {
      return this.text(font, text, x, y, size, color, FontMode2.LEFT, FontMode.TOP, 0.0F);
   }

   public float text(dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int color, FontMode2 align, FontMode anchor) {
      return this.text(font, text, x, y, size, color, align, anchor, 0.0F);
   }

   public float text(dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int color, FontMode2 align, FontMode anchor, float tracking) {
      return this.drawText(font, text, x, y, size, color, color, align, anchor, tracking, 0.0F, 0.0F, 0.0F, 0, Float.NaN, 0.0F);
   }

   public float textGradient(dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int from, int to, FontMode2 align, FontMode anchor, float tracking) {
      return this.drawText(font, text, x, y, size, from, to, align, anchor, tracking, 0.0F, 0.0F, 0.0F, 0, Float.NaN, 0.0F);
   }

   public float textSweep(
      dev.purxiy.gfx.font.FontResource font,
      CharSequence text,
      float x,
      float y,
      float size,
      int done,
      int todo,
      float sweepX,
      float feather,
      FontMode2 align,
      FontMode anchor,
      float tracking
   ) {
      return this.drawText(font, text, x, y, size, done, todo, align, anchor, tracking, 0.0F, 0.0F, 0.0F, 0, sweepX, Math.max(0.01F, feather));
   }

   public float paragraph(dev.purxiy.gfx.font.FontResource font, String text, float x, float y, float size, float maxWidth, float lineHeight, int color, FontMode2 align) {
      List<String> lines = FontHelper_K.wrap(font, text, size, maxWidth, 0.0F);
      float advance = size * lineHeight;
      float anchorX = x + maxWidth * align.factor;

      for (int i = 0; i < lines.size(); i++) {
         this.text(font, lines.get(i), anchorX, y + (float)i * advance, size, color, align, FontMode.TOP, 0.0F);
      }

      return (float)lines.size() * advance;
   }

   public float textEllipsized(dev.purxiy.gfx.font.FontResource font, String text, float x, float y, float size, float maxWidth, int color, FontMode2 align, FontMode anchor) {
      return this.text(font, FontHelper_K.ellipsize(font, text, size, maxWidth, 0.0F), x, y, size, color, align, anchor, 0.0F);
   }

   public void textGlow(
      dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int color, FontMode2 align, FontMode anchor, float tracking, float spread, float softness
   ) {
      this.drawText(font, text, x, y, size, color, color, align, anchor, tracking, spread, Math.max(0.01F, softness), 0.0F, 0, Float.NaN, 0.0F);
   }

   public void textOutlined(
      dev.purxiy.gfx.font.FontResource font, CharSequence text, float x, float y, float size, int color, int outlineColor, float outline, FontMode2 align, FontMode anchor, float tracking
   ) {
      this.drawText(font, text, x, y, size, color, color, align, anchor, tracking, 0.0F, 0.0F, outline, outlineColor, Float.NaN, 0.0F);
   }

   public float textWidth(dev.purxiy.gfx.font.FontResource font, CharSequence text, float size) {
      return font.width(text, size, 0.0F);
   }

   public float textWidth(dev.purxiy.gfx.font.FontResource font, CharSequence text, float size, float tracking) {
      return font.width(text, size, tracking);
   }

   private float drawText(
      dev.purxiy.gfx.font.FontResource font,
      CharSequence text,
      float x,
      float y,
      float size,
      int color,
      int colorTo,
      FontMode2 align,
      FontMode anchor,
      float tracking,
      float spread,
      float softness,
      float outline,
      int outlineColor,
      float sweepX,
      float feather
   ) {
      text = I18n.display(text);
      int c = GfxHelper_L.fade(color, this.alpha);
      int cTo = GfxHelper_L.fade(colorTo, this.alpha);
      boolean sweep = !Float.isNaN(sweepX);
      boolean gradient = c != cTo && !sweep;
      float advance = font.measure(text, size, tracking);
      if ((c | cTo) >>> 24 != 0 && !text.isEmpty()) {
         float pen = x - advance * align.factor;
         float start = pen;
         float span = Math.max(advance, 0.001F);

         float baseline = switch (anchor) {
            case TOP -> y + font.ascent * size;
            case MIDDLE -> y + font.capHeight * size * 0.5F;
            case BASELINE -> y;
            case BOTTOM -> y - font.descent * size;
         };
         float devicePx = size * this.pixelScale * this.transformScale();
         float pxRange = 0.25F * devicePx;
         float weight = spread + (devicePx < 24.0F ? (24.0F - devicePx) * 0.012F : 0.0F);
         int c2 = GfxHelper_L.fade(outlineColor, this.alpha);
         class_12137 sampler = FontInterRegular.ATLAS.sampler();
         FontHelper_Q previous = null;
         int i = 0;

         while (i < text.length()) {
            int cp = Character.codePointAt(text, i);
            i += Character.charCount(cp);
            FontHelper_Q glyph = font.glyph(cp);
            if (previous != null) {
               pen += font.kerning(previous, glyph) * size;
            }

            if (glyph.ready()) {
               int left = c;
               int right = c;
               if (sweep) {
                  float x0 = pen + glyph.left() * size;
                  float x1 = pen + glyph.right() * size;
                  left = GfxHelper_L.lerp(cTo, c, Math.max(0.0F, Math.min(1.0F, (sweepX - x0) / feather + 0.5F)));
                  right = GfxHelper_L.lerp(cTo, c, Math.max(0.0F, Math.min(1.0F, (sweepX - x1) / feather + 0.5F)));
               } else if (gradient) {
                  left = GfxHelper_L.lerp(c, cTo, (pen + glyph.left() * size - start) / span);
                  right = GfxHelper_L.lerp(c, cTo, (pen + glyph.right() * size - start) / span);
               }

               this.glyph(glyph, pen, baseline, size, sampler, left, right, c2, pxRange, weight, softness, outline);
            }

            pen += (glyph.advance + tracking) * size;
            previous = glyph;
         }

         return advance;
      } else {
         return advance;
      }
   }

   private void glyph(
      FontHelper_Q g,
      float penX,
      float baseline,
      float size,
      class_12137 sampler,
      int left,
      int right,
      int color2,
      float pxRange,
      float weight,
      float softness,
      float outline
   ) {
      float x0 = penX + g.left() * size;
      float y0 = baseline + g.top() * size;
      float hw = (g.right() - g.left()) * size * 0.5F;
      float hh = (g.bottom() - g.top()) * size * 0.5F;
      this.quad(
         g.pageView(),
         sampler,
         x0 + hw,
         y0 + hh,
         hw,
         hh,
         hw,
         hh,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         4,
         weight,
         pxRange,
         0,
         softness,
         outline,
         left,
         right,
         right,
         left,
         color2,
         g.u0(),
         g.v0(),
         g.u1(),
         g.v1()
      );
   }

   public void icon(String name, float cx, float cy, float size, int color) {
      int cp = FontHelper_J.codepoint(name);
      if (cp >= 0) {
         this.icon(cp, cx, cy, size, color);
      }
   }

   public void icon(int codepoint, float cx, float cy, float size, int color) {
      dev.purxiy.gfx.font.FontResource font = FontInterRegular.ICONS;
      FontHelper_Q g = font.glyph(codepoint);
      if (g.ready()) {
         int c = GfxHelper_L.fade(color, this.alpha);
         if (c >>> 24 != 0) {
            float emTop = -font.ascent;
            float emBottom = font.descent;
            float penX = cx - g.advance * size * 0.5F;
            float baseline = cy - (emTop + emBottom) * 0.5F * size;
            float devicePx = size * this.pixelScale * this.transformScale();
            float pxRange = 0.25F * devicePx;
            float weight = devicePx < 24.0F ? (24.0F - devicePx) * 0.01F : 0.0F;
            this.glyph(g, penX, baseline, size, FontInterRegular.ATLAS.sampler(), c, c, 0, pxRange, weight, 0.0F, 0.0F);
         }
      }
   }

   private void box(
      float x, float y, float w, float h, float tl, float tr, float br, float bl, int c0, int c1, int c2, int c3, float border, int borderColor, int flags
   ) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         float hw = w * 0.5F;
         float hh = h * 0.5F;
         float max = Math.min(hw, hh);
         float pad = this.pixelSize() * 1.5F;
         float a = this.alpha;
         c0 = GfxHelper_L.fade(c0, a);
         c1 = GfxHelper_L.fade(c1, a);
         c2 = GfxHelper_L.fade(c2, a);
         c3 = GfxHelper_L.fade(c3, a);
         int cb = GfxHelper_L.fade(borderColor, a);
         if ((c0 | c1 | c2 | c3) >>> 24 != 0 || !(border <= 0.0F) && cb >>> 24 != 0 || (flags & 8) != 0) {
            this.quad(
               null,
               null,
               x + hw,
               y + hh,
               hw + pad,
               hh + pad,
               hw,
               hh,
               Math.min(Math.max(tl, 0.0F), max),
               Math.min(Math.max(tr, 0.0F), max),
               Math.min(Math.max(br, 0.0F), max),
               Math.min(Math.max(bl, 0.0F), max),
               0,
               border,
               0.0F,
               flags,
               0.0F,
               0.0F,
               c0,
               c1,
               c2,
               c3,
               cb,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );
         }
      }
   }

   private void quad(
      @Nullable GpuTextureView view,
      @Nullable class_12137 sampler,
      float cx,
      float cy,
      float ex,
      float ey,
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
      float e2,
      float e3,
      int cTL,
      int cTR,
      int cBR,
      int cBL,
      int color2,
      float u0,
      float v0,
      float u1,
      float v1
   ) {
      float x0 = cx - ex;
      float y0 = cy - ey;
      float x1 = cx + ex;
      float y1 = cy + ey;
      Matrix3x2f m = this.transform;
      float m00 = m.m00();
      float m01 = m.m01();
      float m10 = m.m10();
      float m11 = m.m11();
      float m20 = m.m20();
      float m21 = m.m21();
      float ax = m00 * x0 + m10 * y0 + m20;
      float ay = m01 * x0 + m11 * y0 + m21;
      float bx = m00 * x1 + m10 * y0 + m20;
      float by = m01 * x1 + m11 * y0 + m21;
      float gx = m00 * x1 + m10 * y1 + m20;
      float gy = m01 * x1 + m11 * y1 + m21;
      float dx = m00 * x0 + m10 * y1 + m20;
      float dy = m01 * x0 + m11 * y1 + m21;
      if (!(max4(ax, bx, gx, dx) < this.clipX0)
         && !(min4(ax, bx, gx, dx) > this.clipX1)
         && !(max4(ay, by, gy, dy) < this.clipY0)
         && !(min4(ay, by, gy, dy) > this.clipY1)) {
         float scale = (float)Math.sqrt((double)Math.abs(m00 * m11 - m01 * m10));
         float pxSize = 1.0F / (this.pixelScale * Math.max(scale, 1.0E-4F));
         long q = this.quads.reserve(view, sampler);
         ShaderResource.shared(
            q,
            halfW,
            halfH,
            r0,
            r1,
            r2,
            r3,
            mode,
            p1,
            p2,
            flags,
            this.clipX0,
            this.clipY0,
            this.clipX1,
            this.clipY1,
            this.clipR,
            pxSize,
            e2,
            e3,
            GfxHelper_L.toAbgr(color2)
         );
         ShaderResource.corner(q, 0, ax, ay, -ex, -ey, u0, v0, GfxHelper_L.toAbgr(cTL));
         ShaderResource.corner(q, 1, dx, dy, -ex, ey, u0, v1, GfxHelper_L.toAbgr(cBL));
         ShaderResource.corner(q, 2, gx, gy, ex, ey, u1, v1, GfxHelper_L.toAbgr(cBR));
         ShaderResource.corner(q, 3, bx, by, ex, -ey, u1, v0, GfxHelper_L.toAbgr(cTR));
      }
   }

   private float pixelSize() {
      return 1.0F / (this.pixelScale * Math.max(this.transformScale(), 1.0E-4F));
   }

   private float transformScale() {
      Matrix3x2f m = this.transform;
      return (float)Math.sqrt((double)Math.abs(m.m00() * m.m11() - m.m01() * m.m10()));
   }

   private float tx(float x, float y) {
      Matrix3x2f m = this.transform;
      return m.m00() * x + m.m10() * y + m.m20();
   }

   private float ty(float x, float y) {
      Matrix3x2f m = this.transform;
      return m.m01() * x + m.m11() * y + m.m21();
   }

   private static float min4(float a, float b, float c, float d) {
      return Math.min(Math.min(a, b), Math.min(c, d));
   }

   private static float max4(float a, float b, float c, float d) {
      return Math.max(Math.max(a, b), Math.max(c, d));
   }
}
