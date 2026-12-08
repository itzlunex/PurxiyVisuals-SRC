package dev.purxiy.stats;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public final class StatsHelper_N {
   private StatsHelper_N() {
   }

   public static String duration(double seconds) {
      long minutes = Math.round(Math.max(0.0, seconds) / 60.0);
      if (minutes < 60L) {
         return minutes + "m";
      } else {
         long hours = minutes / 60L;
         if (hours >= 100L) {
            return count(hours) + "h";
         } else {
            long rest = minutes % 60L;
            return rest == 0L ? hours + "h" : hours + "h " + rest + "m";
         }
      }
   }

   public static String durationShort(double seconds) {
      if (seconds < 3600.0) {
         return Math.round(seconds / 60.0) + "m";
      } else {
         double hours = seconds / 3600.0;
         return (hours == Math.rint(hours) ? Long.toString(Math.round(hours)) : String.format(Locale.ROOT, "%.1f", hours)) + "h";
      }
   }

   public static String distance(double blocks) {
      if (blocks < 1000.0) {
         return Math.round(blocks) + " m";
      } else {
         double km = blocks / 1000.0;
         return (km < 100.0 ? String.format(Locale.ROOT, "%.1f", km) : count(Math.round(km))) + " km";
      }
   }

   public static String distanceShort(double blocks) {
      if (blocks < 1000.0) {
         return Math.round(blocks) + (dev.purxiy.core.i18n.I18n.russian() ? " м" : "m");
      } else {
         double km = blocks / 1000.0;
         return (km == Math.rint(km) ? Long.toString(Math.round(km)) : String.format(Locale.ROOT, "%.1f", km)) + "km";
      }
   }

   public static String count(long n) {
      if (n < 10000L) {
         return String.format(Locale.ROOT, "%,d", n);
      } else {
         return n < 1000000L ? trim((double)n / 1000.0) + "k" : trim((double)n / 1000000.0) + "M";
      }
   }

   public static String countShort(long n) {
      return n < 1000L ? Long.toString(n) : trim((double)n / 1000.0) + "k";
   }

   public static String speed(double blocksPerSecond) {
      return Math.round(blocksPerSecond * 3.6) + " km/h";
   }

   public static String day(LocalDate date) {
      return weekday(date) + " " + date.getDayOfMonth() + " " + month(date);
   }

   public static String date(LocalDate date) {
      return date.getDayOfMonth() + " " + month(date);
   }

   public static String longDate(LocalDate date) {
      return date.getDayOfMonth() + " " + month(date) + " " + date.getYear();
   }

   public static String weekday(LocalDate date) {
      return date.getDayOfWeek().getDisplayName(TextStyle.SHORT, dev.purxiy.core.i18n.I18n.locale());
   }

   public static String month(LocalDate date) {
      return date.getMonth().getDisplayName(TextStyle.SHORT, dev.purxiy.core.i18n.I18n.locale());
   }

   public static String percent(double fraction) {
      long p = Math.round(fraction * 100.0);
      return (p > 0L ? "+" : (p < 0L ? "−" : "")) + Math.abs(p) + "%";
   }

   private static String trim(double v) {
      String s = String.format(Locale.ROOT, v < 100.0 ? "%.1f" : "%.0f", v);
      return s.endsWith(".0") ? s.substring(0, s.length() - 2) : s;
   }
}
