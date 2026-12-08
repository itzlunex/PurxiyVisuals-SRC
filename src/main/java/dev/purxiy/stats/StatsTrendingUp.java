package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.util.Locale;

final class StatsTrendingUp {
   static final float HEIGHT = 124.0F;
   private static final float GAP = 14.0F;
   private static final StatsMode[] METRICS = StatsMode.values();
   private static final int DAYS = 14;
   private final AssetHelper_O[] hover = new AssetHelper_O[METRICS.length];
   private final Object[] keys = new Object[METRICS.length];
   private final float[] xs = new float[14];
   private final float[] ys = new float[14];
   private final float[] curveX = new float[53];
   private final float[] curveY = new float[53];

   StatsTrendingUp() {
      for (int i = 0; i < METRICS.length; i++) {
         this.hover[i] = AssetHelper_O.smooth(0.0F);
         this.keys[i] = new Object();
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float tileW = (w - 14.0F * (float)(METRICS.length - 1)) / (float)METRICS.length;

      for (int i = 0; i < METRICS.length; i++) {
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.08F - (float)i * 0.06F) / 0.55F));
         if (!(in <= 0.005F)) {
            float tx = x + (float)i * (tileW + 14.0F);
            boolean hovered = interactive && f.hover(this.keys[i], tx, y, tileW, 124.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
            float hv = this.hover[i].target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            c.push();
            c.translate(0.0F, (1.0F - in) * 14.0F - hv * 2.0F);
            c.pushAlpha(in);
            this.tile(c, s, METRICS[i], tx, y, tileW, hv, age - 0.1F - (float)i * 0.06F);
            c.popAlpha();
            c.pop();
         }
      }
   }

   private void tile(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, StatsMode metric, float x, float y, float w, float hv, float age) {
      StatsHelper_T.card(c, x, y, w, 124.0F, hv);
      float pad = 16.0F;
      float iconSize = 26.0F;
      c.roundRect(x + pad, y + pad, iconSize, iconSize, 8.0F, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 486539263, hv));
      c.roundRectOutline(x + pad, y + pad, iconSize, iconSize, 8.0F, 1.0F, 352321535);
      c.icon(metric.icon, x + pad + iconSize / 2.0F, y + pad + iconSize / 2.0F, 13.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329));
      StatsHelper_T.label(c, metric.label.toUpperCase(Locale.ROOT), x + pad + iconSize + 10.0F, y + pad + iconSize / 2.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT);
      this.trend(c, s, metric, x + w - pad, y + pad + iconSize / 2.0F);
      double value = StatsHelper_P.countUp(metric.of(s.lifetime), (age - 0.05F) / 0.9F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, metric.format(value), x + pad, y + 54.0F, 23.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, -0.01F);
      String week = metric.format(metric.of(s.week)) + " this week";
      if (metric == StatsMode.COMBAT) {
         int deaths = s.lifetime.deaths;
         week = "K/D "
            + (deaths == 0 ? StatsHelper_N.count((long)s.lifetime.kills) : String.format(Locale.ROOT, "%.2f", (double)s.lifetime.kills / (double)deaths))
            + "  ·  "
            + StatsHelper_N.count((long)s.week.allKills())
            + " this week";
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, week, x + pad, y + 84.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP);
      c.pushClip(x, y, w, 124.0F, 18.0F);
      this.sparkline(c, s, metric, x, y + 124.0F - 24.0F, w, 20.0F, age);
      c.popClip();
   }

   private void trend(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, StatsMode metric, float right, float cy) {
      double trend = s.trend(metric);
      if (!Double.isNaN(trend) && !(Math.abs(trend) < 0.005)) {
         boolean up = trend > 0.0;
         String text = StatsHelper_N.percent(Math.max(-9.99, Math.min(9.99, trend)));
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, 10.0F);
         float bw = tw + 26.0F;
         float bh = 18.0F;
         int color = up ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489) : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
         c.roundRect(right - bw, cy - bh / 2.0F, bw, bh, bh / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(up ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : -1, up ? 0.14F : 0.06F));
         c.icon(up ? "trending-up" : "trending-down", right - bw + 11.0F, cy, 11.0F, color);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, right - 7.0F, cy, 10.0F, color, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   private void sparkline(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, StatsMode metric, float x, float y, float w, float h, float age) {
      double[] values = StatsFighter.series(s.data, metric, s.today, 14);
      double max = 0.0;

      for (double v : values) {
         max = Math.max(max, v);
      }

      int days = 0;

      for (double v : values) {
         days += v > 0.0 ? 1 : 0;
      }

      if (days < 2) {
         c.rect(x, y + h - 1.0F, w, 1.0F, 352321535);
         if (values[13] > 0.0) {
            float px = x + w - 20.0F;
            float py = y + h - 0.5F;
            c.glowCircle(px, py, 2.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F));
            c.circle(px, py, 2.2F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
         }
      } else {
         float draw = dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(StatsHelper_P.clamp01((age - 0.2F) / 0.8F));

         for (int i = 0; i < 14; i++) {
            this.xs[i] = x + w * (float)i / 13.0F;
            this.ys[i] = y + h - (float)(values[i] / max) * h * draw;
         }

         int n = StatsHelper_P.smooth(this.xs, this.ys, 14, 4, this.curveX, this.curveY);
         StatsHelper_P.area(
            c,
            this.curveX,
            this.curveY,
            n,
            y,
            y + h + 4.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.22F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.0F)
         );
         StatsHelper_P.ribbon(
            c,
            this.curveX,
            this.curveY,
            n,
            1.4F,
            0.9F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), 0.8F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489), 0.95F),
            x,
            x + w
         );
      }
   }
}
