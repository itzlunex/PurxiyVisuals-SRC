package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map.Entry;

final class StatsRecords {
   private static final int ROWS = 5;
   private final AssetHelper_O[] hover = new AssetHelper_O[5];
   private final Object[] keys = new Object[5];

   StatsRecords() {
      for (int i = 0; i < 5; i++) {
         this.hover[i] = AssetHelper_O.smooth(0.0F);
         this.keys[i] = new Object();
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float h, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      StatsHelper_T.card(c, x, y, w, h, 0.0F);
      StatsHelper_T.title(c, "Records", "Your personal bests", x, y);
      String[] icons = new String[]{"hourglass", "calendar-days", "flame", "zap", "map-pin"};
      String[] labels = new String[]{"Longest session", "Busiest day", "Best streak", "Top speed", "Favourite place"};
      String[] values = new String[5];
      String[] details = new String[5];
      StatsVersion.w longest = s.longest;
      values[0] = longest == null ? "—" : StatsHelper_N.duration(longest.totals.play);
      details[0] = longest == null ? "" : StatsHelper_N.date(LocalDate.ofInstant(Instant.ofEpochMilli(longest.start), ZoneId.systemDefault()));
      Entry<LocalDate, StatsPlay> busiest = s.busiest;
      values[1] = busiest == null ? "—" : StatsHelper_N.duration(busiest.getValue().play);
      details[1] = busiest == null ? "" : StatsHelper_N.day(busiest.getKey());
      values[2] = s.bestStreak == 0 ? "—" : s.bestStreak + (s.bestStreak == 1 ? " day" : " days");
      details[2] = s.streak > 0 && s.streak == s.bestStreak ? "Going on now" : "";
      values[3] = s.data.topSpeed <= 0.0 ? "—" : StatsHelper_N.speed(s.data.topSpeed);
      details[3] = s.data.topSpeed <= 0.0 ? "" : StatsHelper_N.distance(s.data.topSpeed) + " a second";
      StatsVersion.d place = s.favourite;
      values[4] = place == null ? "—" : place.name;
      details[4] = place == null ? "" : StatsHelper_N.duration(place.play);
      float top = y + 60.0F;
      float rowH = Math.min(36.0F, (h - 70.0F) / 5.0F);

      for (int i = 0; i < 5; i++) {
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.15F - (float)i * 0.06F) / 0.5F));
         float ry = top + (float)i * rowH;
         boolean hovered = interactive && f.hover(this.keys[i], x + 10.0F, ry, w - 20.0F, rowH, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
         float hv = this.hover[i].target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         c.pushAlpha(in);
         if (hv > 0.01F) {
            c.roundRect(x + 10.0F, ry + 1.0F, w - 20.0F, rowH - 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.04F * hv));
         }

         float cy = ry + rowH / 2.0F + (1.0F - in) * 6.0F;
         float tile = 24.0F;
         c.roundRect(x + 20.0F, cy - tile / 2.0F, tile, tile, 7.0F, 318767103);
         c.icon(
            icons[i], x + 20.0F + tile / 2.0F, cy, 12.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489), (float)i / 4.0F)
         );
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, labels[i], x + 20.0F + tile + 10.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         float right = x + w - 20.0F;
         float detailW = details[i].isEmpty() ? 0.0F : c.textWidth(dev.purxiy.gfx.font.FontInterRegular.REGULAR, details[i], 10.0F) + 10.0F;
         float valueMax = w - 40.0F - tile - 10.0F - c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, labels[i], 11.5F) - 16.0F - detailW;
         String value = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, values[i], 12.5F, Math.max(30.0F, valueMax), 0.0F);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, value, right - detailW, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (!details[i].isEmpty()) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, details[i], right, cy, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         c.popAlpha();
      }
   }
}
