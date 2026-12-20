package dev.uwuclient.packages.client.op;

import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.oa.l;
import dev.uwuclient.op.j;
import dev.uwuclient.packages.client.qr.e;
import dev.uwuclient.packages.client.qs.xk;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class k {
   private static final int MIN_GAP_TICKS = 3;
   private static int tick;
   private static int lastClickTick = -1073741824;
   private static final l cadence = new l();
   private static class_746 sessionPlayer;
   private static class_1309 locked;
   private static int waitTicks;
   private static int waitFrom;
   private static boolean shieldHeld;
   private static long firedAt;
   private static int devClicks;

   private k() {
   }

   public static void tick(class_310 var0) {
      tick++;
      j var1 = y.TRIGGERBOT;
      class_746 var2 = var0.field_1724;
      if (var2 != sessionPlayer) {
         reset();
         sessionPlayer = var2;
      }

      class_1309 var3 = var1.enabled() && var2 != null && var0.field_1761 != null && ready(var0, var2, var1) ? target(var0, var2, var1) : null;
      if (var3 == null) {
         locked = null;
         shieldHeld = false;
      } else {
         long var4 = System.nanoTime();
         boolean var6 = var1.timing.is("CPS");
         if (var3 != locked) {
            locked = var3;
            waitFrom = 0;
         }

         shieldHeld = var1.shields.enabled() && B2.m128(var2, var3) && !B2.m129(var2.method_6047()) && !g.breaks(var0, var2);
         waitTicks = var6 ? 0 : B2.m132(var2, var3, true, var1.hurtTime.enabled(), var1.crits.enabled());
         waitFrom = Math.max(waitFrom, waitTicks);
         if (!shieldHeld && !othersClick(var0) && assistedAimSent(var2, var3)) {
            int var7 = var6 ? (cadence.due(tick, var4, var1.cps.get()) ? 1 : 0) : (waitTicks == 0 && tick - lastClickTick >= 3 ? 1 : 0);

            for (int var8 = 0; var8 < var7; var8++) {
               B2.m27(var0);
               dev.uwuclient.packages.client.o.y.onClick(0);
               devClicks++;
            }

            if (var7 > 0) {
               lastClickTick = tick;
               firedAt = var4;
               waitFrom = 0;
            }
         }
      }
   }

   private static boolean ready(class_310 var0, class_746 var1, j var2) {
      return !y.TARGET_STRAFE.ownsAttacks()
         && B2.m1(var0)
         && var0.method_1560() == var1
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6113()
         && !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1690.field_1904.method_1434()
         && !xk.mounted()
         && !var1.method_5765()
         && !var0.field_1761.method_2923()
         && !B2.m2(var1)
         && !B2.m5(var1)
         && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() == 0
         && e.target() == null
         && ((M1702)var0).uwuclient$missTime() <= 0
         && (!var2.weaponOnly.enabled() || B2.m28(var1.method_6047()));
   }

   private static class_1309 target(class_310 var0, class_746 var1, j var2) {
      return var0.field_1765 instanceof class_3966 var4
            && var4.method_17782() instanceof class_1309 var3
            && var3.method_5732()
            && B2.m8(var1, var3, var2.players.enabled(), var2.mobs.enabled())
            && !B2.m4(var3, var2.friends.enabled())
         ? var3
         : null;
   }

   private static boolean assistedAimSent(class_746 var0, class_1309 var1) {
      return B2.m6(var0, var1);
   }

   private static boolean othersClick(class_310 var0) {
      return ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0
         || y.HIT_SELECT.enabled() && B2.m133()
         || y.AUTO_CLICKER.enabled() && var0.field_1690.field_1886.method_1434();
   }

   public static void reset() {
      locked = null;
      shieldHeld = false;
      waitFrom = 0;
      waitTicks = 0;
      firedAt = 0L;
      lastClickTick = -1073741824;
      cadence.reset();
   }

   static class_1309 locked() {
      return locked;
   }

   static float progress() {
      return waitFrom <= 0 ? 1.0F : 1.0F - (float)waitTicks / waitFrom;
   }

   static boolean shieldHeld() {
      return shieldHeld;
   }

   static long firedAt() {
      return firedAt;
   }

   public static void dev(String var0) {
      if (!var0.startsWith("freeze") && !var0.equals("unfreeze")) {
         qo.LOGGER.info("Triggerbot: locked {} wait {}/{} shield {} clicks {}", new Object[]{locked, waitTicks, waitFrom, shieldHeld, devClicks});
      } else {
         n.dev(var0);
      }
   }

   public static int devClicks() {
      return devClicks;
   }

}
