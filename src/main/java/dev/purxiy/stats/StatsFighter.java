package dev.purxiy.stats;

import java.time.LocalDate;
import java.util.List;
import java.util.Map.Entry;
import javax.annotation.Nullable;

public final class StatsFighter {
   public static final double ACTIVE_DAY = 60.0;
   private static final double LEVEL_MINUTES = 15.0;

   private StatsFighter() {
   }

   public static StatsPlay lifetime(StatsVersion data) {
      StatsPlay t = data.baseline.copy();

      for (StatsPlay day : data.days.values()) {
         t.add(day);
      }

      return t;
   }

   public static StatsPlay range(StatsVersion data, LocalDate last, int days) {
      StatsPlay t = new StatsPlay();

      for (StatsPlay day : data.days.subMap(last.minusDays((long)days - 1L), true, last, true).values()) {
         t.add(day);
      }

      return t;
   }

   public static double[] series(StatsVersion data, StatsMode metric, LocalDate last, int days) {
      double[] values = new double[days];
      LocalDate first = last.minusDays((long)days - 1L);

      for (Entry<LocalDate, StatsPlay> entry : data.days.subMap(first, true, last, true).entrySet()) {
         values[(int)(entry.getKey().toEpochDay() - first.toEpochDay())] = metric.of(entry.getValue());
      }

      return values;
   }

   public static int streak(StatsVersion data, LocalDate today) {
      LocalDate day = active(data, today) ? today : today.minusDays(1L);

      int n;
      for (n = 0; active(data, day); day = day.minusDays(1L)) {
         n++;
      }

      return n;
   }

   public static int bestStreak(StatsVersion data) {
      int best = 0;
      int run = 0;
      LocalDate previous = null;

      for (Entry<LocalDate, StatsPlay> entry : data.days.entrySet()) {
         if (!(entry.getValue().play < 60.0)) {
            run = previous != null && entry.getKey().equals(previous.plusDays(1L)) ? run + 1 : 1;
            best = Math.max(best, run);
            previous = entry.getKey();
         }
      }

      return best;
   }

   public static boolean active(StatsVersion data, LocalDate day) {
      StatsPlay t = data.days.get(day);
      return t != null && t.play >= 60.0;
   }

   public static int activeDays(StatsVersion data) {
      int n = 0;

      for (StatsPlay t : data.days.values()) {
         if (t.play >= 60.0) {
            n++;
         }
      }

      return n;
   }

   @Nullable
   public static Entry<LocalDate, StatsPlay> busiest(StatsVersion data, StatsMode metric) {
      Entry<LocalDate, StatsPlay> best = null;

      for (Entry<LocalDate, StatsPlay> entry : data.days.entrySet()) {
         if (metric.of(entry.getValue()) > 0.0 && (best == null || metric.of(entry.getValue()) > metric.of(best.getValue()))) {
            best = entry;
         }
      }

      return best != null && (metric != StatsMode.PLAYTIME || !(best.getValue().play < 60.0)) ? best : null;
   }

   @Nullable
   public static StatsVersion.w longest(List<StatsVersion.w> sessions, @Nullable StatsVersion.w live) {
      StatsVersion.w best = live != null && live.totals.play > 0.0 ? live : null;

      for (StatsVersion.w session : sessions) {
         if (best == null || session.totals.play > best.totals.play) {
            best = session;
         }
      }

      return best != null && best.totals.play >= 60.0 ? best : null;
   }

   @Nullable
   public static StatsVersion.d favourite(StatsVersion data) {
      StatsVersion.d best = null;

      for (StatsVersion.d place : data.places.values()) {
         if (best == null || place.play > best.play) {
            best = place;
         }
      }

      return best != null && best.play > 0.0 ? best : null;
   }

   public static int level(double seconds) {
      return (int)Math.floor(Math.sqrt(Math.max(0.0, seconds) / 60.0 / 15.0)) + 1;
   }

   public static double levelStart(int level) {
      double n = (double)(level - 1);
      return n * n * 15.0 * 60.0;
   }

   public static double levelProgress(double seconds) {
      int level = level(seconds);
      double start = levelStart(level);
      double end = levelStart(level + 1);
      return (seconds - start) / (end - start);
   }

   @Nullable
   public static StatsFighter.f archetype(StatsPlay t) {
      StatsFighter.f best = null;
      double bestScore = 0.12;

      for (StatsFighter.f style : StatsFighter.f.values()) {
         double score = style.score(t);
         if (score > bestScore) {
            bestScore = score;
            best = style;
         }
      }

      return t.play < 600.0 ? null : best;
   }

   public static enum f {
      FIGHTER("Fighter", "swords", "hits and takedowns"),
      MINER("Miner", "pickaxe", "blocks mined"),
      BUILDER("Builder", "hammer", "blocks placed"),
      EXPLORER("Explorer", "compass", "blocks travelled"),
      SOCIAL("Socialite", "message-circle", "messages sent");

      public final String label;
      public final String icon;
      public final String unit;

      private f(String label, String icon, String unit) {
         this.label = label;
         this.icon = icon;
         this.unit = unit;
      }

      public double rate(StatsPlay t) {
         double hours = Math.max(t.play / 3600.0, 0.25);

         return switch (this) {
            case FIGHTER -> ((double)t.hits + 6.0 * (double)t.allKills()) / hours;
            case MINER -> (double)t.broken / hours;
            case BUILDER -> (double)t.placed / hours;
            case EXPLORER -> t.distance() / hours;
            case SOCIAL -> (double)t.chat / hours;
         };
      }

      double reference() {
         return switch (this) {
            case FIGHTER -> 90.0;
            case MINER -> 260.0;
            case BUILDER -> 200.0;
            case EXPLORER -> 3200.0;
            case SOCIAL -> 12.0;
         };
      }

      public double score(StatsPlay t) {
         return 1.0 - Math.exp(-this.rate(t) / this.reference());
      }
   }
}
