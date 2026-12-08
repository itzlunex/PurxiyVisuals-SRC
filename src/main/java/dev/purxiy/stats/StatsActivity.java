package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.time.LocalDate;

final class StatsActivity {
   static final float HEIGHT = 292.0F;
   private static final int[] RANGES = new int[]{7, 30, 90};
   private static final int SAMPLES = 6;
   private final StatsHelper_T.h metrics;
   private final StatsHelper_T.h ranges = new StatsHelper_T.h(new String[]{"7D", "30D", "90D"}, null);
   private final double[] shown = new double[90];
   private final float[] xs = new float[90];
   private final float[] ys = new float[90];
   private final float[] curveX = new float[535];
   private final float[] curveY = new float[535];
   private final AssetHelper_O guide = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O guideAlpha = AssetHelper_O.smooth(0.0F);
   private final Object plotKey = new Object();
   private double axisMax = -1.0;
   private int lastRange = -1;
   private float drawnAt = -100.0F;
   private int hoverIndex = -1;
   private float x;
   private float y;
   private float w;

   StatsActivity() {
      StatsMode[] all = StatsMode.values();
      String[] labels = new String[all.length];
      String[] icons = new String[all.length];

      for (int i = 0; i < all.length; i++) {
         labels[i] = all[i].label;
         icons[i] = all[i].icon;
      }

      this.metrics = new StatsHelper_T.h(labels, icons);
   }

   void enter(float time) {
      this.drawnAt = time + 0.25F;
      this.lastRange = -1;
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float time, boolean interactive) {
      this.x = x;
      this.y = y;
      this.w = w;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      StatsMode metric = StatsMode.values()[this.metrics.selected()];
      int days = RANGES[this.ranges.selected()];
      double[] target = StatsFighter.series(s.data, metric, s.today, days);
      double total = 0.0;
      double max = 0.0;

      for (double v : target) {
         total += v;
         max = Math.max(max, v);
      }

      StatsHelper_T.card(c, x, y, w, 292.0F, 0.0F);
      float controls = x + w - 20.0F - this.ranges.width() - 10.0F - this.metrics.width();
      StatsHelper_T.title(
         c,
         "Activity",
         metric.format(total) + " in " + days + " days  ·  avg " + metric.format(total / (double)days) + " a day",
         x,
         y,
         controls - x - 20.0F - 14.0F
      );
      this.ranges.render(f, x + w - 20.0F, y + 30.0F, interactive);
      this.metrics.render(f, x + w - 20.0F - this.ranges.width() - 10.0F, y + 30.0F, interactive);
      if (days != this.lastRange) {
         if (this.lastRange != -1) {
            this.drawnAt = time;
         }

         System.arraycopy(target, 0, this.shown, 0, days);
         this.axisMax = -1.0;
      }

      this.lastRange = days;
      float k = 1.0F - (float)Math.exp((double)(-Math.min(f.dt, 0.1F) * 9.0F * dev.purxiy.core.asset.AssetMode.MENU.speed()));

      for (int i = 0; i < days; i++) {
         this.shown[i] = this.shown[i] + (target[i] - this.shown[i]) * (double)k;
      }

      double step = metric.step(max, 4);
      double top = Math.max(step, Math.ceil(Math.max(max, metric.minimum()) / step) * step);
      this.axisMax = this.axisMax < 0.0 ? top : this.axisMax + (top - this.axisMax) * (double)k;
      float left = x + 58.0F;
      float right = x + w - 24.0F;
      float plotTop = y + 80.0F;
      float plotBottom = y + 292.0F - 40.0F;
      float plotH = plotBottom - plotTop;
      double average = total / (double)days;
      float averageY = max > 0.0 ? plotBottom - (float)(average / this.axisMax) * plotH : Float.NaN;
      this.grid(c, metric, step, left, right, plotTop, plotBottom, averageY);
      this.labels(c, s.today, days, left, right, plotBottom);

      for (int i = 0; i < days; i++) {
         this.xs[i] = days == 1 ? left : left + (right - left) * (float)i / (float)(days - 1);
         this.ys[i] = plotBottom - (float)(this.shown[i] / this.axisMax) * plotH;
      }

      int n = StatsHelper_P.smooth(this.xs, this.ys, days, days > 40 ? 3 : 6, this.curveX, this.curveY);
      float reveal = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((time - this.drawnAt) / 1.1F));
      if (!(reveal <= 0.001F)) {
         float revealX = left - 6.0F + (right - left + 30.0F) * reveal;
         c.pushClip(x, y + 54.0F, revealX - x, 238.0F, 0.0F);
         if (max <= 0.0) {
            this.empty(c, left, right, plotTop, plotBottom);
         } else {
            StatsHelper_P.area(
               c,
               this.curveX,
               this.curveY,
               n,
               plotTop,
               plotBottom,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.3F),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.0F)
            );
            StatsHelper_P.ribbon(
               c,
               this.curveX,
               this.curveY,
               n,
               2.0F,
               7.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4907020), 0.16F),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.2F),
               left,
               right
            );
            StatsHelper_P.ribbon(c, this.curveX, this.curveY, n, 2.2F, 1.1F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489), left, right);
            this.average(c, averageY, left, right);
         }

         c.popClip();
         if (max > 0.0) {
            this.today(c, time, days, reveal);
            this.hover(f, c, s, metric, days, left, right, plotTop, plotBottom, reveal, interactive);
         }

         if (reveal < 0.999F && max > 0.0) {
            float px = Math.min(revealX - 12.0F, right);
            float py = this.curveAt(px, n);
            c.glowCircle(px, py, 3.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.6F * (1.0F - reveal)));
            c.circle(px, py, 2.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 1.0F - reveal));
         }
      }
   }

   private void grid(dev.purxiy.gfx.GfxAlphaDepth c, StatsMode metric, double step, float left, float right, float top, float bottom, float averageY) {
      int i = 0;

      while (true) {
         double value = (double)i * step;
         if (value > this.axisMax + step * 0.01) {
            return;
         }

         float gy = bottom - (float)(value / this.axisMax) * (bottom - top);
         c.rect(left, gy - 0.5F, right - left, 1.0F, i == 0 ? 452984831 : 201326591);
         if (Float.isNaN(averageY) || Math.abs(gy - averageY) > 11.0F) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, metric.axis(value), left - 12.0F, gy, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         i++;
      }
   }

   private void labels(dev.purxiy.gfx.GfxAlphaDepth c, LocalDate today, int days, float left, float right, float bottom) {
      int every = days <= 7 ? 1 : (days <= 30 ? 5 : 15);

      for (int i = days - 1; i >= 0; i -= every) {
         LocalDate day = today.minusDays((long)days - 1L - (long)i);
         float lx = days == 1 ? left : left + (right - left) * (float)i / (float)(days - 1);
         String text = i == days - 1 ? "Today" : (days <= 7 ? StatsHelper_N.weekday(day) : StatsHelper_N.date(day));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            text,
            lx,
            bottom + 18.0F,
            10.0F,
            i == days - 1 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   private void average(dev.purxiy.gfx.GfxAlphaDepth c, float ay, float left, float right) {
      if (!Float.isNaN(ay)) {
         for (float dx = left; dx < right; dx += 7.0F) {
            c.rect(dx, ay - 0.5F, 3.5F, 1.0F, 822083583);
         }

         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "avg", left - 12.0F, ay, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489), dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   private void today(dev.purxiy.gfx.GfxAlphaDepth c, float time, int days, float reveal) {
      if (!(reveal < 0.98F) && !(this.shown[days - 1] <= 0.0)) {
         float px = this.xs[days - 1];
         float py = this.ys[days - 1];
         float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : time * 0.8F % 1.0F;
         c.ring(px, py, 4.0F + pulse * 10.0F, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * (1.0F - pulse)));
         c.glowCircle(px, py, 3.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F));
         c.circle(px, py, 3.6F, -1);
         c.circle(px, py, 2.1F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
      }
   }

   private void hover(
      dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, StatsMode metric, int days, float left, float right, float top, float bottom, float reveal, boolean interactive
   ) {
      boolean inside = interactive
         && reveal > 0.95F
         && f.hover(this.plotKey, left - 16.0F, top - 12.0F, right - left + 32.0F, bottom - top + 34.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
      if (inside) {
         float t = (f.mouseX - left) / (right - left);
         this.hoverIndex = Math.max(0, Math.min(days - 1, Math.round(t * (float)(days - 1))));
      }

      float a = this.guideAlpha.target(inside ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (this.hoverIndex >= 0 && this.hoverIndex < days && !(a <= 0.01F)) {
         float g = this.guide.target((float)this.hoverIndex).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt) * 1.4F);
         float gx = days == 1 ? left : left + (right - left) * g / (float)(days - 1);
         int i = this.hoverIndex;
         float px = this.xs[i];
         float py = this.ys[i];
         c.pushAlpha(a);
         c.rect(gx - 0.5F, top - 6.0F, 1.0F, bottom - top + 6.0F, 654311423);
         c.glowCircle(px, py, 4.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.55F));
         c.circle(px, py, 5.0F, -1);
         c.circle(px, py, 3.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
         c.popAlpha();
         LocalDate day = s.today.minusDays((long)days - 1L - (long)i);
         double value = StatsFighter.series(s.data, metric, day, 1)[0];
         StatsHelper_T.tooltipBeside(c, px, py, i == days - 1 ? "Today" : StatsHelper_N.day(day), metric.format(value), a, right + 20.0F, top - 10.0F, bottom + 8.0F);
      } else {
         if (a <= 0.01F) {
            this.guide.snap((float)this.hoverIndex);
         }
      }
   }

   private void empty(dev.purxiy.gfx.GfxAlphaDepth c, float left, float right, float top, float bottom) {
      float cx = (left + right) / 2.0F;
      float cy = (top + bottom) / 2.0F;
      c.icon("sparkles", cx, cy - 18.0F, 20.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), 0.8F));
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Nothing here yet", cx, cy + 6.0F, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "Your line grows with every day you play",
         cx,
         cy + 24.0F,
         11.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private float curveAt(float px, int n) {
      for (int i = 1; i < n; i++) {
         if (this.curveX[i] >= px) {
            float t = (px - this.curveX[i - 1]) / Math.max(0.001F, this.curveX[i] - this.curveX[i - 1]);
            return StatsHelper_P.lerp(this.curveY[i - 1], this.curveY[i], StatsHelper_P.clamp01(t));
         }
      }

      return n > 0 ? this.curveY[n - 1] : 0.0F;
   }

   boolean mouseDown(float mx, float my) {
      return !(my < this.y) && !(my > this.y + 56.0F) && !(mx < this.x) && !(mx > this.x + this.w)
         ? this.ranges.mouseDown(mx, my) || this.metrics.mouseDown(mx, my)
         : false;
   }

   void select(int metric, int range) {
      if (metric >= 0) {
         this.metrics.select(metric);
      }

      if (range >= 0) {
         this.ranges.select(range);
      }
   }
}
