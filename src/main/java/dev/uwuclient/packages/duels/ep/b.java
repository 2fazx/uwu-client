package dev.uwuclient.packages.duels.ep;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.y;
import dev.uwuclient.ep.u;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.packages.duels.oa.j;
import dev.uwuclient.packages.duels.oa.n;
import dev.uwuclient.packages.duels.oa.p;
import dev.uwuclient.packages.duels.oa.r;
import dev.uwuclient.packages.duels.oa.x;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class b {
   private static long waitUntil;
   private static boolean letThrough;
   private static class_746 sessionPlayer;
   private static int devWaited;
   private static int devLetThrough;
   private static int devDropped;

   private b() {
   }

   public static void tick(class_310 var0) {
      letThrough = false;
      if (sessionPlayer != var0.field_1724) {
         forget();
         sessionPlayer = var0.field_1724;
      }

      if (waitUntil != 0L) {
         u var1 = y.HIT_SELECT;
         class_746 var2 = var0.field_1724;
         if (!var1.enabled() || var2 == null || System.nanoTime() > waitUntil) {
            waitUntil = 0L;
            devDropped++;
         } else if (p.playing(var0)
            && var0.method_1560() == var2
            && var2.method_5805()
            && !var2.method_7325()
            && !var2.method_5765()
            && !var2.method_3144()
            && var0.field_1761 != null
            && !var0.field_1761.method_2923()
            && !x.clickedThisTick(var2)
            && !r.attackedThisTick(var2)
            && !var0.field_1690.field_1904.method_1434()
            && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() <= 0) {
            class_1309 var3 = someone(var0);
            if (var3 != null
               && j.sentHits(var2, var3)
               && !var2.method_6115()
               && ((M1702)var0).uwuclient$missTime() <= 0
               && (ticksToCount(var2, var3, var1) == 0 || g.passes(var0))) {
               waitUntil = 0L;
               letThrough = true;
               n.click(var0);
               devLetThrough++;
            }
         }
      }
   }

   public static boolean click(class_310 var0, Operation<Boolean> var1) {
      if (letThrough) {
         letThrough = false;
         return (Boolean)var1.call(new Object[]{var0});
      } else if (g.passes(var0)) {
         return (Boolean)var1.call(new Object[]{var0});
      } else {
         u var2 = y.HIT_SELECT;
         class_746 var3 = var0.field_1724;
         class_1309 var4 = var2.enabled() && var3 != null ? someone(var0) : null;
         if (var4 == null) {
            return (Boolean)var1.call(new Object[]{var0});
         } else {
            int var5 = ticksToCount(var3, var4, var2);
            if (var5 == 0) {
               waitUntil = 0L;
               return (Boolean)var1.call(new Object[]{var0});
            } else {
               if (waitUntil == 0L) {
                  if (var5 * 50.0 <= var2.maxWait.get()) {
                     waitUntil = System.nanoTime() + (long)(var2.maxWait.get() * 1000000.0);
                     devWaited++;
                  } else {
                     devDropped++;
                  }
               }

               return false;
            }
         }
      }
   }

   private static class_1309 someone(class_310 var0) {
      return var0.field_1765 instanceof class_3966 var2 && var2.method_17782() instanceof class_1309 var1 && var1.method_5805() ? var1 : null;
   }

   private static int ticksToCount(class_746 var0, class_1309 var1, u var2) {
      return r.ticksToCount(var0, var1, var2.charge.enabled(), var2.hurtTime.enabled(), var2.crits.enabled());
   }

   public static boolean waiting() {
      return waitUntil != 0L;
   }

   public static void forget() {
      waitUntil = 0L;
      letThrough = false;
   }

   public static void dev(String var0) {
      qo.LOGGER.info("Hit Select: waiting {} waited {} let through {} dropped {}", new Object[]{waitUntil != 0L, devWaited, devLetThrough, devDropped});
   }

   public static int devWaited() {
      return devWaited;
   }

   public static int devLetThrough() {
      return devLetThrough;
   }

   public static int devDropped() {
      return devDropped;
   }

}
