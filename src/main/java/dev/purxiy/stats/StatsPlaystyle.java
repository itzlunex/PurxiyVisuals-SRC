package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;

final class StatsPlaystyle {
   private static final StatsFighter.f[] STYLES = StatsFighter.f.values();
   private final AssetHelper_O[] values = new AssetHelper_O[STYLES.length];
   private final AssetHelper_O[] hover = new AssetHelper_O[STYLES.length];
   private final Object[] keys = new Object[STYLES.length];
   private final float[] px = new float[STYLES.length];
   private final float[] py = new float[STYLES.length];

   StatsPlaystyle() {
      for (int i = 0; i < STYLES.length; i++) {
         this.values[i] = new AssetHelper_O(0.0F, 90.0F, 13.0F);
         this.hover[i] = AssetHelper_O.smooth(0.0F);
         this.keys[i] = new Object();
      }
   }

   void enter() {
      for (AssetHelper_O value : this.values) {
         value.snap(0.0F);
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float h, float time, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      StatsHelper_T.card(c, x, y, w, h, 0.0F);
      StatsFighter.f lead = s.archetype;
      StatsHelper_T.title(c, "Playstyle", lead == null ? "Play a little and your shape appears" : "Measured per hour you play", x, y);
      if (lead != null) {
         String name = "The " + lead.label;
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, 12.0F);
         float bw = tw + 34.0F;
         float bh = 24.0F;
         float bx = x + w - 20.0F - bw;
         float by = y + 30.0F - bh / 2.0F;
         c.roundRect(bx, by, bw, bh, bh / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.14F));
         c.roundRectOutline(bx, by, bw, bh, bh / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.4F));
         c.icon(lead.icon, bx + 13.0F, by + bh / 2.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
         c.textGradient(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            name,
            bx + 24.0F,
            by + bh / 2.0F,
            12.0F,
            dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329),
            dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.0F
         );
      }

      float cx = x + w / 2.0F;
      float cy = y + 60.0F + (h - 60.0F) / 2.0F + 2.0F;
      float r = Math.min(w * 0.3F, (h - 60.0F) / 2.0F - 26.0F);
      boolean started = age > 0.3F;

      for (int i = 0; i < STYLES.length; i++) {
         double score = STYLES[i].score(s.lifetime);
         float target = started ? (float)(0.08 + 0.92 * score) : 0.0F;
         this.values[i].target(target).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt) * 0.8F);
      }

      for (int ring = 1; ring <= 3; ring++) {
         this.polygon(c, cx, cy, r * (float)ring / 3.0F, ring == 3 ? 486539263 : 234881023);
      }

      for (int i = 0; i < STYLES.length; i++) {
         double a = angle(i);
         c.line(cx, cy, cx + (float)Math.cos(a) * r, cy + (float)Math.sin(a) * r, 1.0F, 234881023);
      }

      for (int i = 0; i < STYLES.length; i++) {
         double a = angle(i);
         float v = Math.max(0.0F, this.values[i].value());
         this.px[i] = cx + (float)Math.cos(a) * r * v;
         this.py[i] = cy + (float)Math.sin(a) * r * v;
      }

      int core = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.1F);
      int edge = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.34F);

      for (int i = 0; i < STYLES.length; i++) {
         int j = (i + 1) % STYLES.length;
         c.triangle(cx, cy, this.px[i], this.py[i], this.px[j], this.py[j], core, edge, edge);
      }

      for (int i = 0; i < STYLES.length; i++) {
         int j = (i + 1) % STYLES.length;
         c.line(this.px[i], this.py[i], this.px[j], this.py[j], 1.8F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
      }

      for (int i = 0; i < STYLES.length; i++) {
         float hv = this.hover[i].value();
         float v = Math.max(0.0F, this.values[i].value());
         c.glowCircle(
            this.px[i], this.py[i], 2.0F, 8.0F + hv * 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, (0.45F + 0.3F * hv) * Math.min(1.0F, v * 3.0F))
         );
         c.circle(this.px[i], this.py[i], 1.2F + 2.0F * Math.min(1.0F, v * 2.5F) + hv, -1);
      }

      int shown = -1;

      for (int i = 0; i < STYLES.length; i++) {
         double a = angle(i);
         float lx = cx + (float)Math.cos(a) * (r + 22.0F);
         float ly = cy + (float)Math.sin(a) * (r + 16.0F);
         StatsFighter.f style = STYLES[i];
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, style.label, 10.5F);
         boolean hovered = interactive && f.hover(this.keys[i], lx - tw / 2.0F - 18.0F, ly - 11.0F, tw + 36.0F, 22.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
         float hv = this.hover[i].target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         int color = style == lead ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
         c.icon(
            style.icon,
            lx - tw / 2.0F - 8.0F,
            ly,
            11.0F,
            style == lead ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489) : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), hv)
         );
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, style.label, lx + 6.0F, ly, 10.5F, color, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (hv > 0.01F && (shown < 0 || hv > this.hover[shown].value())) {
            shown = i;
         }
      }

      if (shown >= 0) {
         StatsFighter.f style = STYLES[shown];
         double a = angle(shown);
         float lx = cx + (float)Math.cos(a) * (r + 22.0F);
         float ly = cy + (float)Math.sin(a) * (r + 16.0F);
         String rate = StatsHelper_N.count(Math.round(style.rate(s.lifetime))) + " " + style.unit + " an hour";
         StatsHelper_T.tooltip(c, lx, ly - 10.0F, style.label, rate, this.hover[shown].value());
      }
   }

   private void polygon(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float r, int color) {
      for (int i = 0; i < STYLES.length; i++) {
         double a = angle(i);
         double b = angle(i + 1);
         c.line(cx + (float)Math.cos(a) * r, cy + (float)Math.sin(a) * r, cx + (float)Math.cos(b) * r, cy + (float)Math.sin(b) * r, 1.0F, color);
      }
   }

   private static double angle(int i) {
      return (-Math.PI / 2) + (double)(i * 2) * Math.PI / (double)STYLES.length;
   }
}
