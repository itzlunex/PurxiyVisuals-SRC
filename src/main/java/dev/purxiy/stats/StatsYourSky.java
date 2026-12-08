package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.time.LocalDate;
import javax.annotation.Nullable;

final class StatsYourSky {
   private final AssetHelper_O hoverAlpha = AssetHelper_O.smooth(0.0F);
   private final Object gridKey = new Object();
   @Nullable
   private LocalDate hoverDay;
   private float hoverX;
   private float hoverY;

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float h, float time, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      StatsHelper_T.card(c, x, y, w, h, 0.0F);
      String caption = s.activeDays == 0
         ? "Every star is a day you played"
         : StatsHelper_N.count((long)s.activeDays) + (s.activeDays == 1 ? " day" : " days") + " under the stars  ·  best streak " + s.bestStreak;
      StatsHelper_T.title(c, "Your sky", caption, x, y);
      this.streakPill(c, s.streak, x + w - 20.0F, y + 30.0F, time);
      float left = x + 20.0F + 30.0F;
      float top = y + 76.0F;
      float bottom = y + h - 20.0F;
      float cell = Math.min(22.0F, (bottom - top) / 7.0F);
      int weeks = Math.max(4, (int)((x + w - 20.0F - left) / cell));
      float gridW = (float)weeks * cell;
      left = x + w - 20.0F - gridW;
      LocalDate today = s.today;
      int todayRow = today.getDayOfWeek().getValue() - 1;
      LocalDate firstMonday = today.minusDays((long)todayRow).minusWeeks((long)weeks - 1L);
      double max = 60.0;

      for (int wk = 0; wk < weeks; wk++) {
         for (int d = 0; d < 7; d++) {
            StatsPlay t = s.data.days.get(firstMonday.plusDays((long)wk * 7L + (long)d));
            if (t != null) {
               max = Math.max(max, t.play);
            }
         }
      }

      String[] names = new String[]{"Mon", "", "Wed", "", "Fri", "", ""};

      for (int dx = 0; dx < 7; dx++) {
         if (!names[dx].isEmpty()) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               names[dx],
               left - 10.0F,
               top + (float)dx * cell + cell / 2.0F,
               9.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.RIGHT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
      }

      float lastLabel = -1000.0F;

      for (int wk = 0; wk < weeks; wk++) {
         LocalDate sunday = firstMonday.plusWeeks((long)wk).plusDays(6L);
         boolean starts = wk == 0 || sunday.getMonth() != sunday.minusWeeks(1L).getMonth();
         float lx = left + (float)wk * cell + 2.0F;
         if (starts && lx - lastLabel >= cell * 3.0F) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, StatsHelper_N.month(sunday), lx, top - 12.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            lastLabel = lx;
         }
      }

      float reveal = StatsHelper_P.clamp01((age - 0.2F) / 1.2F);
      if (s.streak > 1 && reveal > 0.6F) {
         float line = StatsHelper_P.clamp01((reveal - 0.6F) / 0.4F);
         LocalDate day = today;
         if (!StatsFighter.active(s.data, today)) {
            day = today.minusDays(1L);
         }

         for (int k = 0; k < s.streak - 1; k++) {
            LocalDate before = day.minusDays(1L);
            float[] a = this.center(firstMonday, day, left, top, cell);
            float[] b = this.center(firstMonday, before, left, top, cell);
            if (b[0] < left) {
               break;
            }

            c.line(a[0], a[1], b[0], b[1], 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), 0.26F * line));
            day = before;
         }
      }

      LocalDate hovered = null;
      boolean inside = interactive && f.hover(this.gridKey, left, top, gridW, cell * 7.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);

      for (int wkx = 0; wkx < weeks; wkx++) {
         for (int dxx = 0; dxx < 7; dxx++) {
            LocalDate day = firstMonday.plusDays((long)wkx * 7L + (long)dxx);
            if (!day.isAfter(today)) {
               float[] at = this.center(firstMonday, day, left, top, cell);
               float sx = at[0];
               float sy = at[1];
               float light = StatsHelper_P.clamp01(reveal * 1.4F - (float)wkx / (float)weeks);
               StatsPlay t = s.data.days.get(day);
               double play = t == null ? 0.0 : t.play;
               this.star(c, sx, sy, play, max, day.equals(today), time, wkx * 7 + dxx, light);
               float cx = left + (float)wkx * cell + cell / 2.0F;
               float cy = top + (float)dxx * cell + cell / 2.0F;
               if (inside && Math.abs(f.mouseX - cx) <= cell / 2.0F && Math.abs(f.mouseY - cy) <= cell / 2.0F) {
                  hovered = day;
                  this.hoverX = sx;
                  this.hoverY = sy;
               }
            }
         }
      }

      if (hovered != null) {
         this.hoverDay = hovered;
      }

      float a = this.hoverAlpha.target(hovered != null ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (a > 0.01F && this.hoverDay != null) {
         c.ring(this.hoverX, this.hoverY, cell * 0.42F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.5F * a));
         StatsPlay t = s.data.days.get(this.hoverDay);
         String value = t != null && !(t.play < 60.0) ? StatsHelper_N.duration(t.play) + " played" : "Not played";
         StatsHelper_T.tooltip(c, this.hoverX, this.hoverY - cell * 0.35F, this.hoverDay.equals(today) ? "Today" : StatsHelper_N.day(this.hoverDay), value, a);
      }
   }

   private float[] center(LocalDate firstMonday, LocalDate day, float left, float top, float cell) {
      long index = day.toEpochDay() - firstMonday.toEpochDay();
      long wk = Math.floorDiv(index, 7);
      long d = (long)Math.floorMod(index, 7);
      int seed = (int)day.toEpochDay();
      float jx = (hash(seed * 2) - 0.5F) * cell * 0.44F;
      float jy = (hash(seed * 2 + 1) - 0.5F) * cell * 0.44F;
      return new float[]{left + (float)wk * cell + cell / 2.0F + jx, top + (float)d * cell + cell / 2.0F + jy};
   }

   private void star(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, double play, double max, boolean today, float time, int seed, float light) {
      if (!(light <= 0.01F)) {
         float twinkle = dev.purxiy.core.asset.AssetMode.reduced() ? 1.0F : 0.82F + 0.18F * (float)Math.sin((double)(time * (1.1F + hash(seed) * 1.3F) + (float)seed));
         if (play < 60.0) {
            c.circle(x, y, today ? 1.8F : 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, (today ? 0.35F : 0.09F) * light));
         } else {
            float v = (float)Math.sqrt(play / max);
            float r = 1.3F + 3.3F * v;
            int color = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), dev.purxiy.ui.theme.ThemePalette.PINK, v * 0.8F);
            c.glowCircle(
               x,
               y,
               r * 0.8F,
               r * 3.2F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.VIOLET, dev.purxiy.ui.theme.ThemePalette.MAGENTA, v), (0.12F + 0.3F * v) * light * twinkle)
            );
            if (v > 0.9F) {
               float len = r * 2.2F * twinkle;
               int spark = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.3F * light);
               c.line(x - len, y, x + len, y, 0.8F, spark & 16777215, spark);
               c.line(x + len, y, x - len, y, 0.8F, spark & 16777215, spark);
               c.line(x, y - len, x, y + len, 0.8F, spark & 16777215, spark);
               c.line(x, y + len, x, y - len, 0.8F, spark & 16777215, spark);
            }

            c.circle(x, y, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(color, -1, 0.25F * twinkle), light));
         }

         if (today) {
            float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : time * 0.6F % 1.0F;
            c.ring(x, y, 4.0F + pulse * 7.0F, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.6F * (1.0F - pulse) * light));
         }
      }
   }

   private void streakPill(dev.purxiy.gfx.GfxAlphaDepth c, int streak, float right, float cy, float time) {
      String text = streak == 0 ? "No streak yet" : streak + "-day streak";
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, 11.0F);
      float bw = tw + 34.0F;
      float bh = 24.0F;
      float bx = right - bw;
      boolean on = streak > 0;
      c.roundRect(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, on ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.14F) : 285212671);
      c.roundRectOutline(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 1.0F, on ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.4F) : 352321535);
      float flicker = !dev.purxiy.core.asset.AssetMode.reduced() && on ? 0.85F + 0.15F * (float)Math.sin((double)(time * 7.3F)) * (float)Math.sin((double)(time * 3.1F)) : 1.0F;
      if (on) {
         c.glowCircle(bx + 14.0F, cy, 3.0F, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.4F * flicker));
      }

      c.icon(
         "flame",
         bx + 14.0F,
         cy,
         13.0F,
         on ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489), dev.purxiy.ui.theme.ThemeUniforms.tint(-11788), 1.0F - flicker) : dev.purxiy.ui.theme.ThemePalette.TEXT_3
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         text,
         bx + 25.0F,
         cy,
         11.0F,
         on ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private static float hash(int n) {
      double s = Math.sin((double)n * 12.9898 + 78.233) * 43758.5453;
      return (float)(s - Math.floor(s));
   }
}
