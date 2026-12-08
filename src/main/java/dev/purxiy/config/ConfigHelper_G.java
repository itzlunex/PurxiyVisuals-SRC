package dev.purxiy.config;

import java.util.List;
import javax.annotation.Nullable;

abstract class ConfigHelper_G {
   static final float PAD = 24.0F;
   static final float RADIUS = 22.0F;
   static final float FOOT = 70.0F;
   private static final float TITLE = 18.0F;
   private static final float LINE = 17.0F;
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 250.0F, 27.0F);
   private final dev.purxiy.core.asset.AssetHelper_O grow = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final float[] origin;
   private final ConfigLike.w close = new ConfigLike.w();
   private boolean closing;
   private boolean sized;
   float x;
   float y;
   float w;
   float h;

   ConfigHelper_G(float[] origin) {
      this.origin = origin;
      this.open.target(1.0F);
   }

   abstract float width();

   abstract String title();

   @Nullable
   abstract String subtitle();

   abstract float bodyHeight(dev.purxiy.gfx.GfxAlphaDepth var1, float var2);

   abstract void body(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, float var5, boolean var6);

   abstract void footer(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, float var5, boolean var6);

   abstract boolean press(float var1, float var2);

   void submit() {
   }

   boolean key(int key, boolean control) {
      return false;
   }

   void typed(int codepoint) {
   }

   void mouseDrag(float mx, float my) {
   }

   void mouseUp() {
   }

   void close() {
      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
         this.closed();
      }
   }

   void closed() {
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.02F;
   }

   float[] point(float fx, float fy) {
      return new float[]{this.x + this.w * fx, this.y + this.h * fy};
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float qc = Math.max(0.0F, Math.min(1.0F, q));
      float cw = c.width();
      float ch = c.height();
      float dw = Math.min(this.width(), cw - 48.0F);
      float inner = dw - 48.0F;
      List<String> lines = this.subtitleLines(c, inner);
      float head = 42.0F + (lines.isEmpty() ? 14.0F : 12.0F + (float)lines.size() * 17.0F + 16.0F);
      float target = head + this.bodyHeight(c, inner) + 70.0F;
      if (!this.sized) {
         this.grow.snap(target);
         this.sized = true;
      }

      float dh = this.grow.target(target).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      this.w = dw;
      this.h = dh;
      this.x = cw / 2.0F - dw / 2.0F;
      this.y = Math.max(56.0F, ch / 2.0F - dh / 2.0F - 12.0F);
      c.rect(0.0F, 0.0F, cw, ch, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16514294), 0.45F * qc));
      c.captureBackdrop();
      float[] o = this.origin;
      float rx = lerp(o[0], this.x, q);
      float ry = lerp(o[1], this.y, q);
      float rw = lerp(o[2], this.w, q);
      float rh = lerp(o[3], this.h, q);
      float r = lerp(Math.min(o[3], o[2]) / 2.0F, 22.0F, qc);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, rx, ry, rw, rh, r, lerp(0.4F, 1.0F, qc), 0.12F);
      float fade = smooth((q - 0.5F) / 0.5F);
      if (!(fade <= 0.01F)) {
         boolean interactive = !this.closing && qc > 0.9F;
         c.pushClip(rx, ry, rw, rh, r);
         c.pushAlpha(fade);
         c.push();
         c.translate(0.0F, (1.0F - fade) * 8.0F);
         float tx = this.x + 24.0F;
         float ty = this.y + 24.0F + 9.0F;
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.BOLD,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.BOLD, this.title(), 18.0F, inner - 40.0F, -0.01F),
            tx,
            ty,
            18.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            -0.01F
         );

         for (int i = 0; i < lines.size(); i++) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               lines.get(i),
               tx,
               ty + 9.0F + 12.0F + 8.5F + (float)i * 17.0F,
               12.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         this.close.render(f, this.x + this.w - 24.0F + 4.0F - 14.0F, ty, 28.0F, "x", false, 0, 1.0F, interactive);
         this.body(f, c, tx, this.y + head, inner, interactive);
         this.footer(f, c, tx, this.x + this.w - 24.0F, this.y + this.h - 24.0F - 17.0F, interactive);
         c.pop();
         c.popAlpha();
         c.popClip();
      }
   }

   private List<String> subtitleLines(dev.purxiy.gfx.GfxAlphaDepth c, float w) {
      String subtitle = this.subtitle();
      return subtitle == null ? List.of() : dev.purxiy.gfx.font.FontHelper_K.wrap(dev.purxiy.gfx.font.FontInterRegular.REGULAR, subtitle, 12.0F, w, 0.0F);
   }

   boolean contains(float mx, float my) {
      return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
   }

   void mouseDown(float mx, float my) {
      if (!this.closing) {
         if (!this.close.hit(mx, my) && this.contains(mx, my)) {
            this.press(mx, my);
         } else {
            this.close();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
         }
      }
   }

   void keyPressed(int key, boolean control) {
      if (!this.closing) {
         if (!this.key(key, control)) {
            if (key == 256) {
               this.close();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
            } else if (key == 257 || key == 335) {
               this.submit();
            }
         }
      }
   }

   static void iconTile(dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float size, String icon, int tint, float lit) {
      c.roundRect(x, cy - size / 2.0F, size, size, size * 0.3F, dev.purxiy.gfx.GfxHelper_L.lerp(268435455, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.2F), lit));
      c.roundRectOutline(x, cy - size / 2.0F, size, size, size * 0.3F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(385875967, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.45F), lit));
      c.icon(icon, x + size / 2.0F, cy, size * 0.46F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.GfxHelper_L.lerp(tint, -1, 0.55F), lit));
   }

   static float disabled(dev.purxiy.ui.canvas.UiCanvas f, ConfigLike.c button, float x, float cy, float h, @Nullable String icon, String label) {
      f.canvas.pushAlpha(0.42F);
      float w = button.render(f, x, cy, h, icon, label, ConfigLike.i.QUIET, false);
      f.canvas.popAlpha();
      return w;
   }

   static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }
}
