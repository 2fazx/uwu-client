package dev.uwuclient.packages.duels.es;

import dev.uwuclient.eb.y;
import dev.uwuclient.es.j;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.oa.l;
import dev.uwuclient.packages.duels.oa.n;
import dev.uwuclient.packages.duels.oa.p;
import dev.uwuclient.packages.duels.oa.r;
import dev.uwuclient.packages.duels.oa.x;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class w {
   private static final int MIN_COOLDOWN_TICKS = 3;
   private static int tick;
   private static boolean holding;
   private static boolean breakingHold;
   private static int lastClickTick;
   private static final l cadence = new l();
   private static class_746 sessionPlayer;
   private static int devClicks;

   private w() {
   }

   public static void tick(class_310 var0) {
      tick++;
      if (sessionPlayer != var0.field_1724) {
         sessionPlayer = var0.field_1724;
         holding = false;
         cadence.reset();
      }

      if (var0.field_1690.field_1886.method_1434() && p.playing(var0)) {
         j var1 = y.AUTO_CLICKER;
         long var2 = System.nanoTime();
         if (!holding) {
            holding = true;
            breakingHold = var0.field_1765 instanceof class_3965 var7 && var7.method_17783() == class_240.field_1332;
            lastClickTick = tick;
            cadence.due(tick, var2, cps(var1));
         } else {
            class_746 var4 = var0.field_1724;
            if (var1.enabled() && var4 != null && var0.field_1761 != null && !breakingHold && ready(var0, var4, var1) && onSomeone(var0, var4, var1)) {
               int var5 = var1.timing.is("CPS") ? cpsClicks(var1, var2) : (cooldownClick(var4) ? 1 : 0);

               for (int var6 = 0; var6 < var5; var6++) {
                  n.click(var0);
                  B0.m74(0);
                  devClicks++;
               }

               if (var5 > 0) {
                  lastClickTick = tick;
               }
            }
         }
      } else {
         holding = false;
      }
   }

   private static boolean ready(class_310 var0, class_746 var1, j var2) {
      return !y.TARGET_STRAFE.ownsAttacks()
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1690.field_1904.method_1434()
         && !var1.method_6113()
         && !var1.method_5765()
         && var0.method_1560() == var1
         && !var0.field_1761.method_2923()
         && !x.clickedThisTick(var1)
         && !r.attackedThisTick(var1)
         && B0.m68() == null
         && ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() == 0
         && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() == 0
         && !B0.m41()
         && (!var2.weaponOnly.enabled() || p.weapon(var1.method_6047()));
   }

   private static boolean onSomeone(class_310 var0, class_746 var1, j var2) {
      return var0.field_1765 instanceof class_3966 var4
         && var4.method_17782() instanceof class_1309 var3
         && var3.method_5805()
         && var3.method_5732()
         && !p.friendly(var1, var3, var2.friends.enabled())
         && dev.uwuclient.packages.duels.oa.j.sentHits(var1, var3);
   }

   private static boolean cooldownClick(class_746 var0) {
      return var0.method_7261(0.5F) >= 1.0F && tick - lastClickTick >= 3;
   }

   private static int cpsClicks(j var0, long var1) {
      return cadence.due(tick, var1, cps(var0)) ? 1 : 0;
   }

   private static double cps(j var0) {
      double var1 = var0.slowestCps();
      double var3 = var0.fastestCps();
      return var1 + (var3 - var1) * ThreadLocalRandom.current().nextDouble();
   }

   public static int devClicks() {
      return devClicks;
   }

}
