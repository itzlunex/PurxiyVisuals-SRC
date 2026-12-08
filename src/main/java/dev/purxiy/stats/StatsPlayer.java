package dev.purxiy.stats;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Random;

final class StatsPlayer {
   static final boolean LIVE_JOURNEY = true;
   private static final LocalDate TODAY = LocalDate.of(2026, 9, 27);

   private StatsPlayer() {
   }

   static LocalDate today() {
      return TODAY;
   }

   static StatsVersion create() {
      Random random = new Random(1927L);
      StatsVersion d = new StatsVersion();
      d.name = "Player";
      d.since = TODAY.minusDays(73L);
      d.imported = true;
      d.importedWorlds = 4;
      StatsPlay base = d.baseline;
      base.play = 348060.0;
      base.foot = 88400.0;
      base.sprint = 61200.0;
      base.swim = 4100.0;
      base.glide = 38700.0;
      base.ride = 9300.0;
      base.fly = 12800.0;
      base.broken = 41870;
      base.placed = 29410;
      base.hits = 6120;
      base.kills = 43;
      base.mobKills = 1288;
      base.deaths = 97;
      base.chat = 540;

      for (int i = 73; i >= 0; i--) {
         LocalDate day = TODAY.minusDays((long)i);
         boolean weekend = day.getDayOfWeek() == DayOfWeek.SATURDAY || day.getDayOfWeek() == DayOfWeek.SUNDAY;
         if (i <= 9 || !(random.nextFloat() < (weekend ? 0.08F : 0.3F))) {
            double hours = weekend ? 2.2 + random.nextGaussian() * 1.0 : 1.05 + random.nextGaussian() * 0.55;
            hours *= 0.75 + 0.5 * (double)(73 - i) / 73.0;
            if (i >= 19 && i <= 23) {
               hours++;
            }

            if (i == 0) {
               hours = 1.4;
            }

            hours = Math.max(0.2, hours);
            StatsPlay t = d.day(day);
            t.play = hours * 3600.0;
            double pace = 1.1 + (double)random.nextFloat() * 1.4;
            double distance = t.play * pace;
            t.foot = distance * 0.34;
            t.sprint = distance * 0.3;
            t.glide = distance * (0.18 + (double)random.nextFloat() * 0.1);
            t.swim = distance * 0.04;
            t.ride = distance * 0.06;
            t.fly = distance * 0.03;
            t.broken = (int)(hours * (double)(170 + random.nextInt(160)));
            t.placed = (int)(hours * (double)(90 + random.nextInt(150)));
            t.hits = (int)(hours * (double)(35 + random.nextInt(70)));
            t.kills = random.nextFloat() < 0.4F ? random.nextInt(4) : 0;
            t.mobKills = (int)(hours * (double)(6 + random.nextInt(14)));
            t.deaths = random.nextFloat() < 0.5F ? 1 + random.nextInt(2) : 0;
            t.chat = (int)(hours * (double)(2 + random.nextInt(7)));
            long start = day.atTime(19, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            String place = random.nextFloat() < 0.55F ? "Hypixel" : (random.nextFloat() < 0.6F ? "Purxiy SMP" : "Aurora");
            d.addSession(new StatsVersion.w(start, place, t.copy()));
            StatsVersion.d var10000 = d.place(place.toLowerCase(), place);
            var10000.play = var10000.play + t.play;
         }
      }

      d.place("hypixel", "Hypixel").play += 72000.0;
      d.topSpeed = 31.4;
      d.journey = journey(random);
      return d;
   }

   static StatsVersion.w live(StatsVersion d) {
      StatsPlay t = d.days.get(TODAY).copy();
      double scale = d.journey == null ? 1.0 : d.journey.length() / Math.max(1.0, t.distance());
      t.foot *= scale;
      t.sprint *= scale;
      t.swim *= scale;
      t.glide *= scale;
      t.ride *= scale;
      t.fly *= scale;
      long start = TODAY.atTime(20, 12).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
      return new StatsVersion.w(start, "Purxiy SMP", t);
   }

   private static StatsStart journey(Random random) {
      long start = TODAY.atTime(20, 12).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
      StatsStart j = new StatsStart(start, "Purxiy SMP");
      String overworld = "minecraft:overworld";
      double x = 214.0;
      double z = -96.0;
      double heading = 0.6;
      int time = 0;

      for (int i = 0; i < 520; i++) {
         heading += Math.sin((double)i * 0.045) * 0.06 + random.nextGaussian() * 0.05;
         double step = i < 260 ? 2.3 : (i < 330 ? 6.5 : 2.1);
         if (i >= 260 && i < 330) {
            heading += (Math.atan2(-96.0 - z, 214.0 - x) - heading) * 0.04;
         }

         if (i >= 330) {
            heading += 0.028;
         }

         x += Math.cos(heading) * step;
         z += Math.sin(heading) * step;
         time += i >= 260 && i < 330 ? 1 : 2 + random.nextInt(2);
         j.add(overworld, (float)x, (float)z, time, false);
         if (i == 150) {
            j.mark("death", overworld, (float)x, (float)z, time);
         }

         if (i == 90 || i == 420) {
            j.mark("kill", overworld, (float)x, (float)z, time);
         }
      }

      return j;
   }
}
