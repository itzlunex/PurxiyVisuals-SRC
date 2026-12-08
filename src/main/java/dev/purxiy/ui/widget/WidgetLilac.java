package dev.purxiy.ui.widget;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import java.util.Locale;

public final class WidgetLilac {
   public static final float HEIGHT = 74.0F;
   private static final float FIELD_W = 216.0F;
   private static final float FIELD_H = 112.0F;
   private static final float STRIP_W = 16.0F;
   private static final float GAP = 14.0F;
   private static final WidgetLilac.s[] SWATCHES = new WidgetLilac.s[]{
      new WidgetLilac.s("Lilac", -4944641),
      new WidgetLilac.s("Rose", -28744),
      new WidgetLilac.s("Crimson", -50340),
      new WidgetLilac.s("Sunset", -24742),
      new WidgetLilac.s("Gold", -11930),
      new WidgetLilac.s("Mint", -9444427),
      new WidgetLilac.s("Aqua", -11544344),
      new WidgetLilac.s("Ocean", -11563521),
      new WidgetLilac.s("Ice", -2234625),
      new WidgetLilac.s("Mono", -1)
   };
   private static final int[] HUES = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
   private final ColorSetting setting;
   private final dev.purxiy.core.asset.AssetHelper_O[] hover = new dev.purxiy.core.asset.AssetHelper_O[SWATCHES.length + 1];
   private final dev.purxiy.core.asset.AssetHelper_O[] chosen = new dev.purxiy.core.asset.AssetHelper_O[SWATCHES.length + 1];
   private final dev.purxiy.core.asset.AssetHelper_O open = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private boolean expanded;
   private int dragging;
   private float hue;
   private float sat;
   private float val;
   private int lastColor;
   private float rowX;
   private float rowY;
   private float slot;
   private float fieldX;
   private float fieldY;
   private float hueX;

   public WidgetLilac(ColorSetting setting) {
      this.setting = setting;

      for (int i = 0; i < this.hover.length; i++) {
         this.hover[i] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.chosen[i] = dev.purxiy.core.asset.AssetHelper_O.snappy(i == this.selected() ? 1.0F : 0.0F);
      }

      this.syncFromSetting();
   }

   public float extraHeight() {
      return 138.0F * this.open.value();
   }

   public String label() {
      int i = this.selected();
      return i < SWATCHES.length ? SWATCHES[i].name : String.format(Locale.ROOT, "#%06X", this.setting.argb() & 16777215);
   }

   private int selected() {
      int now = this.setting.argb() | 0xFF000000;

      for (int i = 0; i < SWATCHES.length; i++) {
         if (SWATCHES[i].color == now) {
            return i;
         }
      }

      return SWATCHES.length;
   }

   private void syncFromSetting() {
      int c = this.setting.argb();
      float[] hsv = WidgetAccent.rgbToHsv(c);
      if (hsv[1] > 0.001F && hsv[2] > 0.001F) {
         this.hue = hsv[0];
      }

      this.sat = hsv[1];
      this.val = hsv[2];
      this.lastColor = c;
   }

   public void render(UiCanvas f, float x, float y, float width) {
      if (this.setting.argb() != this.lastColor) {
         this.syncFromSetting();
      }

      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      int count = SWATCHES.length + 1;
      int selected = this.selected();
      this.rowX = x;
      this.rowY = y;
      this.slot = width / (float)count;
      float r = Math.min(15.0F, this.slot * 0.3F);
      float cy = y + 6.0F + r;

      for (int i = 0; i < count; i++) {
         float cx = x + this.slot * ((float)i + 0.5F);
         boolean over = f.hover(this.hover[i], cx - this.slot / 2.0F, y, this.slot, 66.0F, UiCanvas.e.HAND);
         float hv = this.hover[i].target(over ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         float on = this.chosen[i].target(i == selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float lift = 1.6F * hv;
         float size = r * (1.0F + 0.07F * hv);
         if (i < SWATCHES.length) {
            orb(c, cx, cy - lift, size, SWATCHES[i].color, hv, on);
         } else {
            this.own(c, cx, cy - lift, size, hv, on, selected == SWATCHES.length);
         }

         String name = i < SWATCHES.length ? SWATCHES[i].name : "Custom";
         int text = GfxHelper_L.lerp(GfxHelper_L.lerp(ThemePalette.TEXT_3, ThemePalette.TEXT_2, hv), ThemePalette.TEXT, on);
         c.text(on > 0.5F ? dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD : dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, cx, cy + r + 15.0F, 10.5F, text, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }

      this.renderField(f, x, y + 74.0F, width);
   }

   static void orb(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float r, int color, float hover, float on) {
      c.softCircle(cx, cy + r * 0.45F, r * 0.75F, r * 0.9F, GfxHelper_L.withAlpha(-16777216, 0.35F));
      if (on > 0.01F || hover > 0.01F) {
         c.glowCircle(cx, cy, r * 0.8F, r * 1.5F, GfxHelper_L.withAlpha(color, 0.42F * Math.max(on, hover * 0.5F)));
      }

      c.circleRadial(cx, cy, r, GfxHelper_L.shade(color, 0.16F), GfxHelper_L.shade(color, -0.22F));
      c.softCircle(cx - r * 0.3F, cy - r * 0.36F, r * 0.22F, r * 0.42F, GfxHelper_L.withAlpha(-1, 0.42F));
      c.ring(cx, cy, r - 0.5F, 1.0F, 620756991);
      selection(c, cx, cy, r, on);
   }

   private void own(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float r, float hover, float on, boolean picked) {
      c.softCircle(cx, cy + r * 0.45F, r * 0.75F, r * 0.9F, GfxHelper_L.withAlpha(-16777216, 0.35F));
      float band = Math.max(3.0F, r * 0.28F);
      float ringR = r - band / 2.0F;

      for (int i = 0; i < 12; i++) {
         int from = WidgetAccent.hsvToRgb((float)i / 12.0F, 0.72F, 1.0F);
         int to = WidgetAccent.hsvToRgb((float)(i + 1) / 12.0F, 0.72F, 1.0F);
         c.arc(cx, cy, ringR, band, (float)(-90 + i * 30) - 0.6F, 31.2F, from, to, false);
      }

      float inner = r - band - 1.5F;
      if (picked) {
         int color = this.setting.argb() | 0xFF000000;
         c.circleRadial(cx, cy, inner, GfxHelper_L.shade(color, 0.16F), GfxHelper_L.shade(color, -0.22F));
      } else {
         c.circle(cx, cy, inner, ThemeUniforms.tint(-15593950));
         c.icon(this.expanded ? "chevron-up" : "plus", cx, cy, inner * 1.15F, GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hover));
      }

      selection(c, cx, cy, r, on);
   }

   static void selection(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float r, float on) {
      if (on > 0.01F) {
         c.ring(cx, cy, r + 2.5F + 1.5F * on, 1.5F, GfxHelper_L.withAlpha(-1, 0.9F * on));
      }
   }

   private void renderField(UiCanvas f, float x, float y, float width) {
      float o = this.open.target(this.expanded ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      if (!(o <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         c.pushAlpha(Math.min(1.0F, o * 1.4F));
         this.fieldX = x;
         this.fieldY = y + 6.0F;
         this.hueX = this.fieldX + 216.0F + 14.0F;
         int pure = WidgetAccent.hsvToRgb(this.hue, 1.0F, 1.0F);
         c.roundRectCorners(this.fieldX, this.fieldY, 216.0F, 112.0F, 12.0F, -1, pure, -16777216, -16777216);
         c.roundRectOutline(this.fieldX, this.fieldY, 216.0F, 112.0F, 12.0F, 1.0F, 536870911);
         handle(c, this.fieldX + this.sat * 216.0F, this.fieldY + (1.0F - this.val) * 112.0F, 8.0F, this.setting.argb());
         c.pushClip(this.hueX, this.fieldY, 16.0F, 112.0F, 8.0F);
         float seg = 18.666666F;

         for (int i = 0; i < 6; i++) {
            c.roundRectCorners(this.hueX, this.fieldY + (float)i * seg, 16.0F, seg + 0.5F, 0.0F, HUES[i], HUES[i], HUES[i + 1], HUES[i + 1]);
         }

         c.popClip();
         handle(c, this.hueX + 8.0F, this.fieldY + this.hue * 112.0F, 7.0F, pure);
         float px = this.hueX + 16.0F + 28.0F;
         float pw = Math.max(0.0F, x + width - px);
         if (pw > 60.0F) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "YOUR PALETTE", px, this.fieldY + 6.0F, 9.5F, ThemePalette.TEXT_3, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.12F);
            int[] ramp = new int[]{ThemePalette.INDIGO, ThemePalette.VIOLET, ThemePalette.PURPLE, ThemePalette.MAGENTA, ThemePalette.PINK};
            float bw = pw / (float)ramp.length;

            for (int i = 0; i < ramp.length; i++) {
               float bx = px + (float)i * bw;
               float left = i == 0 ? 9.0F : 0.0F;
               float right = i == ramp.length - 1 ? 9.0F : 0.0F;
               c.roundRect(bx, this.fieldY + 18.0F, bw + (i < ramp.length - 1 ? 0.5F : 0.0F), 30.0F, left, right, right, left, ramp[i]);
            }

            c.roundRectGradient(px, this.fieldY + 56.0F, pw, 10.0F, 5.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
            c.glow(px, this.fieldY + 56.0F, pw, 10.0F, 5.0F, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
            int accent = ThemeUniforms.accent();
            c.circle(px + 6.0F, this.fieldY + 112.0F - 18.0F, 6.0F, accent);
            c.ring(px + 6.0F, this.fieldY + 112.0F - 18.0F, 6.0F, 1.0F, 822083583);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               String.format(Locale.ROOT, "#%06X", this.setting.argb() & 16777215),
               px + 18.0F,
               this.fieldY + 112.0F - 18.0F,
               12.5F,
               ThemePalette.TEXT,
               FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.02F
            );
         }

         c.popAlpha();
      }
   }

   static void handle(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float r, int fill) {
      c.shadow(x - r, y - r, r * 2.0F, r * 2.0F, r, 6.0F, 0.0F, 0.0F, 1.0F, Integer.MIN_VALUE);
      c.circle(x, y, r, -1);
      c.circle(x, y, r - 2.5F, fill | 0xFF000000);
   }

   public boolean mouseDown(float mx, float my) {
      if (my >= this.rowY && my < this.rowY + 74.0F - 8.0F && mx >= this.rowX && mx < this.rowX + this.slot * (float)(SWATCHES.length + 1)) {
         int i = (int)((mx - this.rowX) / this.slot);
         if (i < SWATCHES.length) {
            if ((this.setting.argb() | 0xFF000000) != SWATCHES[i].color) {
               this.setting.set(SWATCHES[i].color);
               this.syncFromSetting();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
            }
         } else {
            this.expanded = !this.expanded;
            dev.purxiy.core.sound.SoundHelper_V.play(this.expanded ? dev.purxiy.core.sound.SoundMode.EXPAND : dev.purxiy.core.sound.SoundMode.COLLAPSE);
         }

         return true;
      } else if (this.expanded && !(this.open.value() < 0.5F)) {
         if (inside(mx, my, this.fieldX, this.fieldY, 216.0F, 112.0F)) {
            this.dragging = 1;
         } else {
            if (!inside(mx, my, this.hueX - 4.0F, this.fieldY, 24.0F, 112.0F)) {
               return false;
            }

            this.dragging = 2;
         }

         this.mouseDrag(mx, my);
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float mx, float my) {
      if (this.dragging == 1) {
         this.sat = clamp01((mx - this.fieldX) / 216.0F);
         this.val = 1.0F - clamp01((my - this.fieldY) / 112.0F);
      } else {
         if (this.dragging != 2) {
            return;
         }

         this.hue = clamp01((my - this.fieldY) / 112.0F);
      }

      this.setting.set(WidgetAccent.hsvToRgb(this.hue, this.sat, this.val));
      this.lastColor = this.setting.argb();
   }

   public void mouseUp() {
      this.dragging = 0;
   }

   private static boolean inside(float mx, float my, float x, float y, float w, float h) {
      return mx >= x && my >= y && mx <= x + w && my <= y + h;
   }

   private static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }

   private static record s(String name, int color) {
   }
}
