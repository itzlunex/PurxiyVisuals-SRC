package dev.purxiy.ui.widget;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;

public final class WidgetAccent {
   public static final float SWATCH = 30.0F;
   private static final float FIELD_W = 216.0F;
   private static final float FIELD_H = 118.0F;
   private static final float STRIP_W = 16.0F;
   private static final float GAP = 14.0F;
   private static final float PRESET = 22.0F;
   private static final int[] PRESETS = new int[]{-4944641, -28744, -50340, -11930, -9444427, -11563521, -2234625, -1};
   private static final float CHIP_H = 24.0F;
   private static final int[] HUES = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
   private final ColorSetting setting;
   private final dev.purxiy.core.asset.AssetHelper_O open = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O follow = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final Object chipKey = new Object();
   private boolean expanded;
   private int dragging;
   private float hue;
   private float sat;
   private float val;
   private int lastColor;
   private float swatchX;
   private float swatchY;
   private float fieldX;
   private float fieldY;
   private float hueX;
   private float alphaX;
   private float presetX;

   public WidgetAccent(ColorSetting setting) {
      this.setting = setting;
      this.syncFromSetting();
   }

   private void syncFromSetting() {
      int c = this.setting.argb();
      float[] hsv = rgbToHsv(c);
      if (hsv[1] > 0.001F && hsv[2] > 0.001F) {
         this.hue = hsv[0];
      }

      this.sat = hsv[1];
      this.val = hsv[2];
      this.lastColor = c;
   }

   public float extraHeight() {
      return 136.0F * this.open.value();
   }

   public boolean expanded() {
      return this.expanded;
   }

   public boolean animating() {
      return !this.open.settled();
   }

   public void renderSwatch(UiCanvas f, float right, float cy) {
      if (this.setting.argb() != this.lastColor) {
         this.syncFromSetting();
      }

      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      this.swatchX = right - 30.0F;
      this.swatchY = cy - 15.0F;
      boolean hovered = f.hover(this, this.swatchX, this.swatchY, 30.0F, 30.0F, UiCanvas.e.HAND);
      float hv = this.hover.target(!hovered && !this.expanded ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      this.checker(c, this.swatchX, this.swatchY, 30.0F, 30.0F, 9.0F);
      c.roundRect(this.swatchX, this.swatchY, 30.0F, 30.0F, 9.0F, this.setting.argb());
      c.roundRectOutline(this.swatchX, this.swatchY, 30.0F, 30.0F, 9.0F, 1.5F, GfxHelper_L.lerp(872415231, -855638017, hv));
      if (this.setting.following()) {
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Accent", 12.0F);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Accent", this.swatchX - 12.0F, cy, 12.0F, ThemePalette.TEXT_2, FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.icon("link", this.swatchX - 12.0F - tw - 10.0F, cy, 11.0F, ThemePalette.TEXT_3);
      } else {
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.setting.hex(), this.swatchX - 12.0F, cy, 12.0F, ThemePalette.TEXT_2, FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   public void renderPicker(UiCanvas f, float x, float y, float width) {
      float o = this.open.target(this.expanded ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      if (!(o <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         c.pushAlpha(Math.min(1.0F, o * 1.4F));
         this.fieldX = x;
         this.fieldY = y + 4.0F;
         this.hueX = this.fieldX + 216.0F + 14.0F;
         this.alphaX = this.hueX + 16.0F + 14.0F;
         this.presetX = (this.setting.allowsAlpha() ? this.alphaX + 16.0F : this.hueX + 16.0F) + 28.0F;
         int pure = hsvToRgb(this.hue, 1.0F, 1.0F);
         c.roundRectCorners(this.fieldX, this.fieldY, 216.0F, 118.0F, 12.0F, -1, pure, -16777216, -16777216);
         c.roundRectOutline(this.fieldX, this.fieldY, 216.0F, 118.0F, 12.0F, 1.0F, 536870911);
         float hx = this.fieldX + this.sat * 216.0F;
         float hy = this.fieldY + (1.0F - this.val) * 118.0F;
         this.handle(c, hx, hy, 8.0F, this.setting.argb() | 0xFF000000);
         c.pushClip(this.hueX, this.fieldY, 16.0F, 118.0F, 8.0F);
         float seg = 19.666666F;

         for (int i = 0; i < 6; i++) {
            c.roundRectCorners(this.hueX, this.fieldY + (float)i * seg, 16.0F, seg + 0.5F, 0.0F, HUES[i], HUES[i], HUES[i + 1], HUES[i + 1]);
         }

         c.popClip();
         this.handle(c, this.hueX + 8.0F, this.fieldY + this.hue * 118.0F, 7.0F, pure);
         if (this.setting.allowsAlpha()) {
            this.checker(c, this.alphaX, this.fieldY, 16.0F, 118.0F, 8.0F);
            int opaque = this.setting.argb() | 0xFF000000;
            c.roundRectCorners(this.alphaX, this.fieldY, 16.0F, 118.0F, 8.0F, opaque, opaque, opaque & 16777215, opaque & 16777215);
            float a = (float)GfxHelper_L.alpha(this.setting.argb()) / 255.0F;
            this.handle(c, this.alphaX + 8.0F, this.fieldY + (1.0F - a) * 118.0F, 7.0F, this.setting.argb());
         }

         for (int i = 0; i < PRESETS.length; i++) {
            float px = this.presetX + (float)(i % 4) * 32.0F;
            float py = this.fieldY + 8.0F + (float)(i / 4) * 32.0F;
            boolean hovered = f.hover(PRESETS[i], px, py, 22.0F, 22.0F, UiCanvas.e.HAND);
            c.circle(px + 11.0F, py + 11.0F, 11.0F + (hovered ? 1.5F : 0.0F), PRESETS[i]);
            if (!this.setting.following() && (this.setting.argb() | 0xFF000000) == PRESETS[i]) {
               c.ring(px + 11.0F, py + 11.0F, 14.5F, 1.5F, -419430401);
            }
         }

         if (this.setting.themed()) {
            this.accentChip(f, c);
         } else {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Presets", this.presetX, this.fieldY + 118.0F - 6.0F, 10.5F, ThemePalette.TEXT_3, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BOTTOM);
         }

         c.popAlpha();
      }
   }

   private void accentChip(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c) {
      float w = 118.0F;
      float x = this.presetX;
      float y = this.chipY();
      boolean hovered = f.hover(this.chipKey, x, y, w, 24.0F, UiCanvas.e.HAND);
      float on = this.follow.target(this.setting.following() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float r = 12.0F;
      c.roundRect(x, y, w, 24.0F, r, GfxHelper_L.lerp(318767103, 520093695, hovered ? 1.0F : 0.0F));
      if (on > 0.01F) {
         c.pushAlpha(on);
         c.glow(x, y, w, 24.0F, r, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
         c.roundRectGradient(x, y, w, 24.0F, r, 0.0F, ThemePalette.INDIGO, ThemePalette.PURPLE);
         c.roundRectCorners(x, y, w, 24.0F, r, 721420287, 721420287, 16777215, 16777215);
         c.popAlpha();
      }

      c.roundRectOutline(x, y, w, 24.0F, r, 1.0F, GfxHelper_L.lerp(486539263, 16777215, on));
      int text = GfxHelper_L.lerp(hovered ? ThemePalette.TEXT : ThemePalette.TEXT_2, ThemePalette.TEXT, on);
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Accent", 11.5F);
      float left = x + w / 2.0F - (tw + 16.0F) / 2.0F;
      c.circle(left + 5.0F, y + r, 5.0F, ThemeUniforms.follow(this.setting.defaultValue()) | 0xFF000000);
      c.ring(left + 5.0F, y + r, 5.0F, 1.0F, 1090519039);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Accent", left + 16.0F, y + r, 11.5F, text, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private float chipY() {
      return this.fieldY + 8.0F + 64.0F + 6.0F;
   }

   private void handle(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float r, int fill) {
      c.shadow(x - r, y - r, r * 2.0F, r * 2.0F, r, 6.0F, 0.0F, 0.0F, 1.0F, Integer.MIN_VALUE);
      c.circle(x, y, r, -1);
      c.circle(x, y, r - 2.5F, fill | 0xFF000000);
   }

   private void checker(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float r) {
      c.pushClip(x, y, w, h, r);
      c.rect(x, y, w, h, -1644818);
      float s = 5.0F;

      for (int iy = 0; (float)iy * s < h; iy++) {
         for (int ix = 0; (float)ix * s < w; ix++) {
            if ((ix + iy & 1) == 0) {
               c.rect(x + (float)ix * s, y + (float)iy * s, s, s, -4671292);
            }
         }
      }

      c.popClip();
   }

   public boolean mouseDown(float mx, float my) {
      if (mx >= this.swatchX && mx <= this.swatchX + 30.0F && my >= this.swatchY && my <= this.swatchY + 30.0F) {
         this.expanded = !this.expanded;
         dev.purxiy.core.sound.SoundHelper_V.play(this.expanded ? dev.purxiy.core.sound.SoundMode.EXPAND : dev.purxiy.core.sound.SoundMode.COLLAPSE);
         return true;
      } else if (this.expanded && !(this.open.value() < 0.5F)) {
         if (inside(mx, my, this.fieldX, this.fieldY, 216.0F, 118.0F)) {
            this.dragging = 1;
         } else if (inside(mx, my, this.hueX - 4.0F, this.fieldY, 24.0F, 118.0F)) {
            this.dragging = 2;
         } else {
            if (!this.setting.allowsAlpha() || !inside(mx, my, this.alphaX - 4.0F, this.fieldY, 24.0F, 118.0F)) {
               if (this.setting.themed() && inside(mx, my, this.presetX, this.chipY(), 118.0F, 24.0F)) {
                  if (!this.setting.following()) {
                     this.setting.follow();
                     this.syncFromSetting();
                     dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
                  }

                  return true;
               }

               for (int i = 0; i < PRESETS.length; i++) {
                  float px = this.presetX + (float)(i % 4) * 32.0F;
                  float py = this.fieldY + 8.0F + (float)(i / 4) * 32.0F;
                  if (inside(mx, my, px, py, 22.0F, 22.0F)) {
                     int alpha = this.setting.allowsAlpha() ? this.setting.argb() & 0xFF000000 : -16777216;
                     this.setting.set(alpha | PRESETS[i] & 16777215);
                     this.syncFromSetting();
                     dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
                     return true;
                  }
               }

               return false;
            }

            this.dragging = 3;
         }

         this.mouseDrag(mx, my);
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float mx, float my) {
      switch (this.dragging) {
         case 1:
            this.sat = clamp01((mx - this.fieldX) / 216.0F);
            this.val = 1.0F - clamp01((my - this.fieldY) / 118.0F);
            this.apply();
            break;
         case 2:
            this.hue = clamp01((my - this.fieldY) / 118.0F);
            this.apply();
            break;
         case 3:
            int a = Math.round((1.0F - clamp01((my - this.fieldY) / 118.0F)) * 255.0F);
            this.setting.set(a << 24 | this.setting.argb() & 16777215);
            this.lastColor = this.setting.argb();
      }
   }

   public void mouseUp() {
      this.dragging = 0;
   }

   public void collapse() {
      this.expanded = false;
   }

   private void apply() {
      int alpha = this.setting.argb() & 0xFF000000;
      this.setting.set(alpha | hsvToRgb(this.hue, this.sat, this.val) & 16777215);
      this.lastColor = this.setting.argb();
   }

   private static boolean inside(float mx, float my, float x, float y, float w, float h) {
      return mx >= x && my >= y && mx <= x + w && my <= y + h;
   }

   private static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }

   public static int hsvToRgb(float h, float s, float v) {
      float hh = h % 1.0F * 6.0F;
      int sector = (int)Math.floor((double)hh);
      float f = hh - (float)sector;
      float p = v * (1.0F - s);
      float q = v * (1.0F - s * f);
      float t = v * (1.0F - s * (1.0F - f));
      float r;
      float g;
      float b;
      switch (sector % 6) {
         case 0:
            r = v;
            g = t;
            b = p;
            break;
         case 1:
            r = q;
            g = v;
            b = p;
            break;
         case 2:
            r = p;
            g = v;
            b = t;
            break;
         case 3:
            r = p;
            g = q;
            b = v;
            break;
         case 4:
            r = t;
            g = p;
            b = v;
            break;
         default:
            r = v;
            g = p;
            b = q;
      }

      return GfxHelper_L.argb(1.0F, r, g, b);
   }

   public static float[] rgbToHsv(int argb) {
      float r = (float)GfxHelper_L.red(argb) / 255.0F;
      float g = (float)GfxHelper_L.green(argb) / 255.0F;
      float b = (float)GfxHelper_L.blue(argb) / 255.0F;
      float max = Math.max(r, Math.max(g, b));
      float min = Math.min(r, Math.min(g, b));
      float d = max - min;
      float h = 0.0F;
      if (d > 1.0E-6F) {
         if (max == r) {
            h = (g - b) / d % 6.0F;
         } else if (max == g) {
            h = (b - r) / d + 2.0F;
         } else {
            h = (r - g) / d + 4.0F;
         }

         h /= 6.0F;
         if (h < 0.0F) {
            h++;
         }
      }

      return new float[]{h, max <= 0.0F ? 0.0F : d / max, max};
   }
}
