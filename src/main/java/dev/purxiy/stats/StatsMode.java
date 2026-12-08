package dev.purxiy.stats;

public enum StatsMode {
   PLAYTIME("Playtime", "clock"),
   DISTANCE("Distance", "footprints"),
   BLOCKS("Blocks", "pickaxe"),
   COMBAT("Combat", "swords");

   public final String label;
   public final String icon;

   private StatsMode(String label, String icon) {
      this.label = label;
      this.icon = icon;
   }

   public double of(StatsPlay t) {
      return switch (this) {
         case PLAYTIME -> t.play;
         case DISTANCE -> t.distance();
         case BLOCKS -> (double)t.blocks();
         case COMBAT -> (double)t.allKills();
      };
   }

   public String format(double value) {
      return switch (this) {
         case PLAYTIME -> StatsHelper_N.duration(value);
         case DISTANCE -> StatsHelper_N.distance(value);
         case BLOCKS, COMBAT -> StatsHelper_N.count(Math.round(value));
      };
   }

   public String axis(double value) {
      return switch (this) {
         case PLAYTIME -> StatsHelper_N.durationShort(value);
         case DISTANCE -> StatsHelper_N.distanceShort(value);
         case BLOCKS, COMBAT -> StatsHelper_N.countShort(Math.round(value));
      };
   }

   public double step(double max, int ticks) {
      double raw = Math.max(max, this.minimum()) / (double)Math.max(1, ticks);
      if (this == PLAYTIME) {
         double[] steps = new double[]{60.0, 300.0, 600.0, 900.0, 1800.0, 3600.0, 7200.0, 10800.0, 14400.0, 21600.0, 28800.0, 43200.0};

         for (double step : steps) {
            if (step >= raw) {
               return step;
            }
         }

         return Math.ceil(raw / 43200.0) * 43200.0;
      } else {
         double magnitude = Math.pow(10.0, Math.floor(Math.log10(raw)));

         for (double f : new double[]{1.0, 2.0, 2.5, 5.0, 10.0}) {
            if (f * magnitude >= raw) {
               return Math.max(this != BLOCKS && this != COMBAT ? 0.0 : 1.0, f * magnitude);
            }
         }

         return 10.0 * magnitude;
      }
   }

   public double minimum() {
      return switch (this) {
         case PLAYTIME -> 1800.0;
         case DISTANCE -> 500.0;
         case BLOCKS -> 50.0;
         case COMBAT -> 5.0;
      };
   }
}
