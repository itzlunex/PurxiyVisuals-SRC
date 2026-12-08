package dev.purxiy.stats;

import java.time.LocalDate;
import java.util.Map.Entry;
import javax.annotation.Nullable;

final class StatsHelper_Z {
   final StatsVersion data;
   final LocalDate today;
   final StatsPlay lifetime;
   final StatsPlay week;
   final StatsPlay lastWeek;
   @Nullable
   final StatsVersion.w live;
   final int streak;
   final int bestStreak;
   final int activeDays;
   final int level;
   final double levelProgress;
   final double toNextLevel;
   @Nullable
   final StatsFighter.f archetype;
   @Nullable
   final StatsVersion.w longest;
   @Nullable
   final Entry<LocalDate, StatsPlay> busiest;
   @Nullable
   final StatsVersion.d favourite;

   private StatsHelper_Z(StatsVersion data, LocalDate today, @Nullable StatsVersion.w live) {
      this.data = data;
      this.today = today;
      this.live = live;
      this.lifetime = StatsFighter.lifetime(data);
      this.week = StatsFighter.range(data, today, 7);
      this.lastWeek = StatsFighter.range(data, today.minusDays(7L), 7);
      this.streak = StatsFighter.streak(data, today);
      this.bestStreak = Math.max(this.streak, StatsFighter.bestStreak(data));
      this.activeDays = StatsFighter.activeDays(data);
      this.level = StatsFighter.level(this.lifetime.play);
      this.levelProgress = StatsFighter.levelProgress(this.lifetime.play);
      this.toNextLevel = StatsFighter.levelStart(this.level + 1) - this.lifetime.play;
      this.archetype = StatsFighter.archetype(this.lifetime);
      this.longest = StatsFighter.longest(data.sessions, live);
      this.busiest = StatsFighter.busiest(data, StatsMode.PLAYTIME);
      this.favourite = StatsFighter.favourite(data);
   }

   static StatsHelper_Z take() {
      return new StatsHelper_Z(StatsLive.data(), StatsLive.today(), StatsLive.live());
   }

   double trend(StatsMode metric) {
      double now = metric.of(this.week);
      double before = metric.of(this.lastWeek);
      return before <= 0.0 ? Double.NaN : (now - before) / before;
   }
}
