package dev.uwuclient.packages.client.or;

import dev.uwuclient.eb.y;
import dev.uwuclient.eb.t.m;
import dev.uwuclient.or.h;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_310;

public final class x {
   private static final float REFERENCE_VOLUME = 0.6F;
   private static int sweep;

   private x() {
   }

   public static void play(h var0) {
      play(var0, 1.0F, 1.0F);
   }

   public static void play(h var0, float var1) {
      play(var0, var1, 1.0F);
   }

   public static void play(h var0, float var1, float var2) {
      m var3 = y.SOUND;
      if (var3.enabled.enabled() && groupEnabled(var3, var0.group)) {
         long var4 = System.nanoTime();
         long var6 = var4 - var0.lastPlayed;
         if (var6 >= var0.minIntervalNanos) {
            var0.lastPlayed = var4;
            if (var0 == h.HOVER) {
               sweep = var6 < 220000000L ? Math.min(sweep + 1, 6) : 0;
               var2 *= 1.0F / (1.0F + sweep * 0.35F);
            }

            float var8 = var0.volume * var2 * (float)(var3.volume.get() / 0.6F);
            if (!(var8 <= 0.001F)) {
               float var9 = var0.pitchJitter > 0.0F ? (float)ThreadLocalRandom.current().nextDouble(-var0.pitchJitter, var0.pitchJitter) : 0.0F;
               float var10 = Math.max(0.5F, Math.min(2.0F, var1 * (1.0F + var9)));
               class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var0.event, var10, Math.min(1.0F, var8)));
            }
         }
      }
   }

   private static boolean groupEnabled(m var0, h.u var1) {
      return switch (var1) {
         case HOVER -> var0.hover.enabled();
         case TICKS -> var0.ticks.enabled();
         case TRANSITIONS -> var0.transitions.enabled();
         case FEEDBACK -> true;
      };
   }

}
