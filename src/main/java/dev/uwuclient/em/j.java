package dev.uwuclient.em;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;

public final class j extends v {
   public final y preset = this.mode(
      "preset", "Time of day", "Choose the daylight you want to see", "Custom", new String[]{"Morning", "Day", "Sunset", "Night", "Custom"}
   );
   public final t time = this.number("time", "Custom time", "06:00 sunrise, 12:00 noon, 00:00 midnight", 6000.0, 0.0, 24000.0, 250.0, j::clockTime);
   private class_638 previousLevel;
   private int previousTime = -1;

   public j() {
      super("time_changer", "Time", "Set your own time and daylight, only for your view", "clock", b.RENDER);
      this.time.visibleWhen(() -> this.preset.is("Custom"));
   }

   public int selectedTime() {
      return B0.m437(this.preset.get(), this.time.intValue());
   }

   public boolean appliesTo(class_638 var1) {
      return this.enabled() && var1.method_8597().comp_642() && !var1.method_8597().comp_5219();
   }

   public long visualTime(long var1) {
      return B0.m438(var1, this.selectedTime());
   }

   private static String clockTime(double var0) {
      long var2 = Math.floorMod(Math.round(var0) + 6000L, 24000) * 60 / 1000;
      return String.format(Locale.ROOT, "%02d:%02d", var2 / 60L, var2 % 60L);
   }

   public void frame() {
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      int var3 = var2 != null && this.appliesTo(var2) ? this.selectedTime() : -1;
      if (var2 != this.previousLevel || var3 != this.previousTime) {
         this.previousLevel = var2;
         this.previousTime = var3;
         if (var2 != null) {
            var2.method_75728().method_76405();
            var2.method_8533();
            class_4184 var4 = var1.field_1773.method_19418();
            if (var4.method_19332()) {
               var4.method_75756().method_75686();
               var4.method_75756().method_75690(var2, var4.method_71156());
            }

            var1.field_1773.method_22974().method_3314();
         }
      }
   }
}
