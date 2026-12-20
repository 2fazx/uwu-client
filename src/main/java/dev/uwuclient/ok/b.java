package dev.uwuclient.ok;

import dev.uwuclient.loader.api.winter.B0;
import java.time.LocalDate;
import java.util.Map.Entry;

final class b {
   final d data;
   final LocalDate today;
   final p lifetime;
   final p week;
   final p lastWeek;
   final d.z live;
   final int streak;
   final int bestStreak;
   final int activeDays;
   final int level;
   final double levelProgress;
   final double toNextLevel;
   final h.l archetype;
   final d.z longest;
   final Entry<LocalDate, p> busiest;
   final d.p favourite;

   private b(d var1, LocalDate var2, d.z var3) {
      this.data = var1;
      this.today = var2;
      this.live = var3;
      this.lifetime = h.lifetime(var1);
      this.week = h.range(var1, var2, 7);
      this.lastWeek = h.range(var1, var2.minusDays(7L), 7);
      this.streak = h.streak(var1, var2);
      this.bestStreak = Math.max(this.streak, h.bestStreak(var1));
      this.activeDays = h.activeDays(var1);
      this.level = h.level(this.lifetime.play);
      this.levelProgress = h.levelProgress(this.lifetime.play);
      this.toNextLevel = h.levelStart(this.level + 1) - this.lifetime.play;
      this.archetype = h.archetype(this.lifetime);
      this.longest = h.longest(var1.sessions, var3);
      this.busiest = h.busiest(var1, s.PLAYTIME);
      this.favourite = h.favourite(var1);
   }

   static b take() {
      return new b(B0.m418(), B0.m419(), B0.m115());
   }

   double trend(s var1) {
      double var2 = var1.of(this.week);
      double var4 = var1.of(this.lastWeek);
      return var4 <= 0.0 ? Double.NaN : (var2 - var4) / var4;
   }
}
