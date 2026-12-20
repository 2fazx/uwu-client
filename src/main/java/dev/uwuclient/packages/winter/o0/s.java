package dev.uwuclient.packages.winter.o0;

import dev.uwuclient.eb.v;
import dev.uwuclient.ee.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class s {
   private static final String FORCED = t.development()
      ? System.getProperty(
            NativeModuleVault.literal(s.class, "OLK9tQoVF3i/NX3iHMPLg7NuuFaKugVfmirRIz8yXy28rO47kJ3Msmg="),
            NativeModuleVault.literal(s.class, "zO2I7KaQTgMJvsji0jBztRrieR1OOTbeNhjzfg==")
         )
         .strip()
      : NativeModuleVault.literal(s.class, "/u5v82N6Ni8i74KD6h8rlxWw3RXknBKzRi/hpQ==");
   private static long checkedAt = Long.MIN_VALUE;
   private static LocalDate today = LocalDate.now();

   private s() {
   }

   public static LocalDate today() {
      long var0 = System.currentTimeMillis();
      if (var0 - checkedAt > 60000L || var0 < checkedAt) {
         checkedAt = var0;
         today = LocalDate.now();
      }

      return today;
   }

   public static boolean active() {
      if (FORCED.equalsIgnoreCase("christmas")) {
         return true;
      } else if (FORCED.equalsIgnoreCase("off")) {
         return false;
      } else {
         LocalDate var0 = today();
         return var0.getMonthValue() == 12 || var0.getMonthValue() == 1 && var0.getDayOfMonth() <= 7;
      }
   }

   public static boolean on(v var0) {
      return var0.enabled() && active();
   }

   public static String line() {
      LocalDate var0 = today();
      int var1 = var0.getMonthValue();
      int var2 = var0.getDayOfMonth();
      boolean var3 = B0.m30();
      if (var1 == 12) {
         if (!var3 && var2 < 24) {
            return ChronoUnit.DAYS.between(var0, LocalDate.of(var0.getYear(), 12, 25)) + " days until Christmas";
         } else if (!var3 && var2 == 24) {
            return "Christmas Eve";
         } else if (!var3 && var2 <= 26) {
            return "Merry Christmas";
         } else if (var2 == 31) {
            return "New Year's Eve";
         } else {
            long var4 = ChronoUnit.DAYS.between(var0, LocalDate.of(var0.getYear() + 1, 1, 1));
            return var4 + " days until the new year";
         }
      } else if (var1 == 1 && var2 == 7 && var3) {
         return "Merry Christmas";
      } else {
         return var1 == 1 && var2 <= 7 ? "Happy New Year" : ChronoUnit.DAYS.between(var0, LocalDate.of(var0.getYear(), 12, 25)) + " days until Christmas";
      }
   }

}
