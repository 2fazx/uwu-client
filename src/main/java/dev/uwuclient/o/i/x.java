package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class x extends q {
   private static final DateTimeFormatter H24 = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
   private static final DateTimeFormatter H24S = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);
   private static final DateTimeFormatter H12 = DateTimeFormatter.ofPattern("h:mm", Locale.ROOT);
   private static final DateTimeFormatter H12S = DateTimeFormatter.ofPattern("h:mm:ss", Locale.ROOT);
   private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH);
   private static final DateTimeFormatter DATE_RU = DateTimeFormatter.ofPattern("d MMM", Locale.forLanguageTag("ru"));
   private final dev.uwuclient.eb.k.y format = this.mode("format", "Format", null, "24h", new String[]{"24h", "12h"});
   private final dev.uwuclient.eb.k.v seconds = this.bool("seconds", "Seconds", null, false);
   private final dev.uwuclient.eb.k.v date = this.bool("date", "Date", "Today's date next to the time", false);

   public x() {
      super("clock", "Clock", "Real-world time", "clock", 0.0, 0.0);
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      LocalDateTime var2 = LocalDateTime.now();
      boolean var3 = this.format.is("12h");
      DateTimeFormatter var4 = var3 ? (this.seconds.enabled() ? H12S : H12) : (this.seconds.enabled() ? H24S : H24);
      return var2.format(var4);
   }

   @Override
   protected String sample() {
      return this.value(null);
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      LocalDateTime var2 = LocalDateTime.now();
      String var3 = this.format.is("12h") ? (var2.getHour() < 12 ? "AM" : "PM") : null;
      if (this.date.enabled()) {
         String var4 = var2.format(B0.m30() ? DATE_RU : DATE);
         return var3 == null ? var4 : var3 + "  " + var4;
      } else {
         return var3;
      }
   }
}
