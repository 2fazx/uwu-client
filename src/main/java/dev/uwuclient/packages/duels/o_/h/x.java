package dev.uwuclient.packages.duels.o_.h;

import dev.uwuclient.qo;
import dev.uwuclient.h.o;
import dev.uwuclient.h.p;
import dev.uwuclient.h.u;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.o_.h.b;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.duels.oa.n;
import dev.uwuclient.packages.duels.oa.r;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1661;
import net.minecraft.class_1684;
import net.minecraft.class_1702;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2604;
import net.minecraft.class_2680;
import net.minecraft.class_2739;
import net.minecraft.class_2935;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4050;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class x {
   private static final class_10185 NO_KEYS = class_10185.field_54098;
   private static final double FLICK = 2.2;
   private static final int WIND_FLIGHT = 24;
   private static final double SMASH_FALL = 1.7;
   private static final double REACH_MARGIN = 0.12;
   private static final double LAUNCH_NEAR = 3.2;
   private static final double HIGH_FROM = 8.0;
   private static final double LUNGE_FROM = 10.5;
   private static final double FLEE_LEAD = 1.12;
   private static final double LUNGE_IMPULSE = 0.458;
   private static final int RAISED = 10;
   private static final double SPEAR_REACH = 4.5;
   private static final double SPEAR_NEAR = 2.0;
   private static class_746 player;
   private static class_638 level;
   private static g kit;
   private static final s AIM = new s();
   private static boolean running;
   private static int tick;
   private static x.c state = x.c.IDLE;
   private static int stateTicks;
   private static String status = NativeModuleVault.literal(x.class, "yYNO9IPFgeNpGK6gVE/+T+/oA19Ejm+E5JFrcotl/wk=");
   private static String shown = NativeModuleVault.literal(x.class, "YPIaegtBBxCgqjCfpzhonahzoEq86KqOErC2bQ==");
   private static class_1309 target;
   private static p track;
   private static double targetLastY;
   private static double targetVy;
   private static double targetFall;
   private static int lastBlockAt = -1000;
   private static int shieldDownUntil;
   private static int targetSeenAt;
   private static boolean live;
   private static class_243 acquiredAt;
   private static int correctedAt = -1000;
   private static class_10185 keys = NO_KEYS;
   private static x.l act = x.l.NONE;
   private static int actSlot = -1;
   private static int actButton;
   private static boolean actAxe;
   private static int slamAxes;
   private static boolean slamSure;
   private static boolean resting;
   private static int restSince;
   private static int restPearlAt = -1;
   private static int restLandedAt = -1000;
   private static int restPearls;
   private static int restAimAt = -1000;
   private static class_243 restAim;
   private static final double REST_FAR = 16.0;
   private static long slamAxeNanos;
   private static boolean slamHeld;
   private static final double BLOCK_MS = 200.0;
   private static final double K_PRIOR_LO = -35.0;
   private static final double K_PRIOR_HI = 25.0;
   private static final double K_MIN_WIDTH = 16.0;
   private static final double K_SLACK = 4.0;
   private static double kLo = -35.0;
   private static double kHi = 25.0;
   private static int kRelaxAt;
   private static class_638 kLevel;
   private static long probeSentAt;
   private static double probeSum;
   private static boolean probeAxe;
   private static double probeAngle;
   private static int probeId = -1;
   private static final double HOLD_RISK = 0.25;
   private static final Map<UUID, int[]> KNOWN = new HashMap<>();
   private static boolean shieldCooling;
   private static int shieldUsedAt = -1000;
   private static int shieldBrokeAt = -1000;
   private static float lastHealth = -1.0F;
   private static boolean lastTotem;
   private static int evadeUntil;
   private static class_243 evadeHeading;
   private static boolean diveDodge;
   private static int diveSeenAt = -1000;
   private static int diveFirstAt = -1000;
   private static boolean holdUse;
   private static boolean heldUse;
   private static double fall;
   private static double lastY;
   private static boolean lastYKnown;
   private static double impulseY = Double.NaN;
   private static double smashFell = -1.0;
   private static double smashFromY;
   private static x.z launch;
   private static int windUsedAt = -1000;
   private static boolean windThrown;
   private static int launches;
   private static int pearlThrownAt = -1000;
   private static int pearlChargeAt = -1000;
   private static int pearlDueAt;
   private static int pearlRetryAt;
   private static class_1684 pearl;
   private static double pearlOriginY;
   private static class_243 pearlFrom = class_243.field_1353;
   private static class_243 pearlMotion = class_243.field_1353;
   private static boolean pearlTeleported;
   private static boolean pearlPending;
   private static boolean pearlAir;
   private static int lungeJumpAt = -1000;
   private static int smashAt = -1000;
   private static int bounceAt = -1000;
   private static int axeAt = -1000;
   private static int clutchAt = -1000;
   private static boolean needLunge;
   private static class_243 fleeGoal;
   private static int fleeAt = -1;
   private static int chained;
   private static boolean holdSword;
   private static boolean eatStarted;
   private static int eatUntil;
   private static g.a eatRole = g.a.GAPPLE;
   private static int buffAt = -1000;
   private static boolean readyHeard;
   private static int lastPunchAt = -1000;
   private static int swapUntil;
   private static j.p gate;
   private static int gateCheckedAt = -1000;
   private static int cagedSince = -1;
   private static class_243 cageOrigin;
   private static int punches;
   private static int nextPunchAt;
   private static boolean trace;
   private static boolean devBlind;
   private static int devFallUntil;
   private static boolean devShieldOnly;
   private static int devSmashes;
   private static int devJabs;
   private static int devLaunches;
   private static int devCatches;
   private static int devClutches;
   private static int devBlocks;
   private static int devAxes;
   private static int devEats;
   private static int devSwaps;
   private static int devPunches;
   private static int devCrits;
   private static int devBounces;
   private static String devLast = NativeModuleVault.literal(x.class, "DBUoZOAS05Dc4nygoeqrJwWhsZiiQ6L35TN77g==");
   private static String devAir = NativeModuleVault.literal(x.class, "BBtNp61MZ8bGbbGA3s8HI4CnI+SD/lcaPWGrzg==");
   private static final ArrayDeque<String> TRACE = new ArrayDeque<>();
   private static volatile double rttMs = -1.0;
   private static volatile double rttWorstMs = -1.0;
   private static int pingAt = -1000;
   private static long shieldSeenAt;
   private static int shieldSeenId = -1;
   private static final Map<Object, Long> ARRIVED = Collections.synchronizedMap(new IdentityHashMap<>());
   private static volatile long timeLastAt;
   private static volatile long timeLastGt = -1L;
   private static volatile long unsteadyUntil;
   private static final int SEEN_LATE = 3;
   private static int threatSeenAt = -1000;
   private static int shieldAt = -1000;
   private static final double[] TURNS = new double[]{0.0, 35.0, -35.0, 70.0, -70.0, 110.0, -110.0, 180.0};
   private static class_243 pearlChargeDir;
   private static int pearlChargeAge = 1;
   private static long pearlSentNanos;
   private static x.y chargeAim;
   private static boolean pearlExact;
   private static int planAt = -1;
   private static x.q plan;
   private static String why = NativeModuleVault.literal(x.class, "ztNEhK20YBPXlKVQz7Cpaj3Pcs/48ATu9El6Tg==");
   private static final int SLAM_NONE = 0;
   private static final int SLAM_MACE = 1;
   private static final int SLAM_AXE = 2;
   private static final int SLAM_HOLD = 3;

   private static void note(String var0) {
      if (trace) {
         TRACE.addLast(var0);

         while (TRACE.size() > 6000) {
            TRACE.removeFirst();
         }
      }
   }

   private x() {
   }

   private static b module() {
      return (b)dev.uwuclient.eb.y.BOT_SPEAR_MACE;
   }

   public static boolean controlling() {
      return running
         && module().enabled()
         && (
            state == x.c.GROUND
               || state == x.c.WIND
               || state == x.c.PEARL
               || state == x.c.AIR
               || state == x.c.EAT
               || state == x.c.PREGAME
                  && gate != null
                  && tick >= cagedSince + readyTicks()
                  && punches < 3
                  && (punches <= 0 || !readyHeard)
                  && tick >= nextPunchAt
         );
   }

   public static String status() {
      return status;
   }

   public static void frame(class_310 var0) {
      if (controlling() && var0.field_1724 == player && player != null && ready(var0)) {
         AIM.frame(var0, player);
      } else {
         AIM.reset();
      }
   }

   public static class_10185 input(class_10185 var0) {
      return controlling() ? keys : var0;
   }

   public static void damageEvent(int var0) {
      if (probeId >= 0 && probeId == var0 && probeFresh()) {
         settle(false);
      }
   }

   public static void sound(class_6880<class_3414> var0, double var1, double var3, double var5) {
      class_1309 var7 = target;
      if (var7 != null && !(var7.method_5649(var1, var3, var5) > 9.0)) {
         class_3414 var8 = (class_3414)var0.comp_349();
         boolean var9 = var8 == class_3417.field_15150.comp_349() || var8.comp_3319().method_12832().equals("item.shield.block");
         boolean var10 = var8 == class_3417.field_15239.comp_349() || var8.comp_3319().method_12832().equals("item.shield.break");
         if (var9 || var10) {
            if (var10 && player != null && tick - axeAt <= latency() + 6) {
               shieldDownUntil = Math.max(shieldDownUntil, tick + 96 - latency());
               r.shieldBroken(player, var7, 96 - latency());
            }

            if (probeId >= 0 && probeId == var7.method_5628() && probeFresh()) {
               settle(true);
            }
         }
      }
   }

   private static void probe(boolean var0) {
      if (target != null && target.method_6115() && target.method_6030().method_57826(class_9334.field_56396)) {
         if ((probeId < 0 || System.nanoTime() - probeSentAt >= 450000000L) && target.field_6235 <= 0) {
            probeId = target.method_5628();
            probeSentAt = System.nanoTime();
            probeSum = shieldSeenMs() + roundTrip();
            probeAxe = var0;
            probeAngle = facingAngle();
         }
      }
   }

   private static double facingAngle() {
      double var0 = player.method_23317() - target.method_23317();
      double var2 = player.method_23321() - target.method_23321();
      double var4 = Math.hypot(var0, var2);
      if (var4 < 0.7) {
         return -1.0;
      } else {
         class_243 var6 = target.method_5631(0.0F, target.method_5791());
         return Math.toDegrees(Math.acos(class_3532.method_15350((var0 * var6.field_1352 + var2 * var6.field_1350) / var4, -1.0, 1.0)));
      }
   }

   private static boolean probeFresh() {
      double var0 = (System.nanoTime() - probeSentAt) / 1000000.0;
      double var2 = roundTrip();
      return var0 >= var2 * 0.5 && var0 <= var2 + 250.0;
   }

   private static void settle(boolean var0) {
      double var1 = 200.0 - probeSum;
      boolean var3 = var0 ? probeSum <= 420.0 : probeSum <= 320.0 && probeAngle >= 0.0 && probeAngle <= 60.0;
      if (!var3) {
         note(
            String.format(
               Locale.ROOT,
               "shield clock: the %s %s at seen + rtt %.0f ms (%.0f deg), not counted",
               probeAxe ? "axe" : "mace",
               var0 ? "met it blocking" : "went through",
               probeSum,
               probeAngle
            )
         );
         probeId = -1;
      } else {
         if (var0) {
            kLo = Math.max(kLo, var1 - 4.0);
            if (kLo > kHi - 16.0) {
               kHi = Math.max(kHi, kLo + 16.0);
            }
         } else {
            kHi = Math.min(kHi, var1 + 4.0);
            if (kHi < kLo + 16.0) {
               kLo = Math.min(kLo, kHi - 16.0);
            }
         }

         kLo = class_3532.method_15350(kLo, -120.0, 64.0);
         kHi = class_3532.method_15350(kHi, kLo + 16.0, 80.0);
         note(
            String.format(
               Locale.ROOT,
               "shield clock: the %s %s at seen + rtt %.0f ms (%.0f deg), K now %.0f..%.0f",
               probeAxe ? "axe" : "mace",
               var0 ? "met it blocking" : "went through",
               probeSum,
               probeAngle,
               kLo,
               kHi
            )
         );
         probeId = -1;
      }
   }

   private static void clockUpkeep() {
      if (kLevel != level) {
         kLevel = level;
         kLo = -35.0;
         kHi = 25.0;
         kRelaxAt = tick;
         probeId = -1;
      }

      if (tick - kRelaxAt >= 100) {
         kRelaxAt = tick;
         kLo = Math.min(kLo, Math.max(-35.0, kLo - 2.0));
         kHi = Math.max(kHi, Math.min(25.0, kHi + 2.0));
      }
   }

   private static double roundTrip() {
      return rttMs >= 0.0 ? rttMs : latency() * 50.0;
   }

   private static double blockingChance(double var0) {
      clockUpkeep();
      double[] var2 = kSpan();
      return e.chance(var2[0], var2[1], 200.0 - shieldSeenMs() - roundTrip() - var0, Double.POSITIVE_INFINITY);
   }

   private static double[] kSpan() {
      double var0 = rttMs >= 0.0 && rttWorstMs >= 0.0 ? Math.min(40.0, Math.max(0.0, rttWorstMs - rttMs) / 2.0) : 25.0;
      boolean var2 = target != null && shieldSeenId == target.method_5628();
      boolean var3 = System.nanoTime() - unsteadyUntil < 0L;
      double var4 = var0 + (var2 ? 0.0 : 25.0) + (var3 ? 50.0 : 0.0);
      return new double[]{kLo - var4, kHi + var4};
   }

   public static void entityDataArrived(class_2739 var0) {
      if (!class_310.method_1551().method_18854()) {
         class_1309 var1 = target;
         if (var1 != null && var1.method_5628() == var0.comp_1127()) {
            if (ARRIVED.size() > 64) {
               ARRIVED.clear();
            }

            ARRIVED.put(var0, System.nanoTime());
         }
      }
   }

   public static void entityData(class_2739 var0) {
      Long var1 = ARRIVED.remove(var0);
      class_1309 var2 = target;
      int var3 = var0.comp_1127();
      if (var2 != null && var2.method_5628() == var3) {
         boolean var4 = var2.method_6115() && var2.method_6030().method_57826(class_9334.field_56396);
         if (var4 && shieldSeenId != var3) {
            shieldSeenId = var3;
            long var5 = System.nanoTime();
            shieldSeenAt = var1 != null && var5 - var1 < 500000000L ? var1 : var5;
         } else if (!var4) {
            shieldSeenId = -1;
         }
      }
   }

   public static void timeArrived(long var0) {
      if (!class_310.method_1551().method_18854()) {
         long var2 = System.nanoTime();
         long var4 = timeLastGt;
         if (var4 >= 0L && var0 > var4 && var0 - var4 <= 200L) {
            double var6 = Math.abs((var2 - timeLastAt) / 1000000.0 - (var0 - var4) * 50.0);
            if (var6 > 120.0) {
               unsteadyUntil = var2 + 4000000000L;
            }
         }

         timeLastGt = var0;
         timeLastAt = var2;
      }
   }

   private static double shieldSeenMs() {
      if (target != null && shieldSeenId == target.method_5628()) {
         return (System.nanoTime() - shieldSeenAt) / 1000000.0;
      } else {
         return target == null ? 0.0 : target.method_6048() * 50.0 + 25.0;
      }
   }

   public static void pong(long var0) {
      double var2 = Math.max(0.0, (double)(class_156.method_658() - var0));
      double var4 = rttMs < 0.0 ? var2 : rttMs * 0.7 + var2 * 0.3;
      rttMs = var4;
      rttWorstMs = rttWorstMs < 0.0 ? var2 : Math.max(var2, rttWorstMs * 0.9 + var4 * 0.1);
   }

   public static void movedByServer() {
      if (running && player != null) {
         boolean var0 = tick - pearlThrownAt < 220 && pearlPending;
         if (var0 && restPearlAt >= 0 && pearlThrownAt == restPearlAt) {
            pearlPending = false;
            restLandedAt = tick;
            fall = 0.0;
            lastY = player.method_23318();
            lastYKnown = false;
            if (trace) {
               note(
                  String.format(
                     Locale.ROOT,
                     "getaway pearl landed at %s, %.1f from them",
                     player.method_73189(),
                     target == null ? -1.0 : horizontal(player.method_73189(), target.method_73189())
                  )
               );
            }
         } else if (var0 && player.method_23318() > pearlOriginY + 3.0) {
            pearlTeleported = true;
            pearlPending = false;
            fall = 0.0;
            lastY = player.method_23318();
            impulseY = Double.NaN;
            devCatches++;
            devLast = String.format(Locale.ROOT, "pearl caught +%.1f", player.method_23318() - pearlOriginY);
            if (trace) {
               note("pearl teleport to " + player.method_73189() + " (+" + (player.method_23318() - pearlOriginY) + ")");
            }
         } else {
            if (var0) {
               pearlPending = false;
            }

            correctedAt = tick;
            acquiredAt = null;
            lastYKnown = false;
            fall = 0.0;
            impulseY = Double.NaN;
            if (state == x.c.WIND || state == x.c.PEARL) {
               enter(x.c.GROUND);
            }
         }
      }
   }

   public static void heard(class_2561 var0) {
      if (running && var0 != null && gate != null && punches != 0 && tick - lastPunchAt <= 80) {
         String var1 = var0.getString().toLowerCase(Locale.ROOT);
         if (var1.contains("ready") && !var1.contains("not ready") && !var1.contains("to ready")) {
            readyHeard = true;
         }
      }
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      if (player != var0.field_1724 || level != var0.field_1687) {
         stop();
         rttWorstMs = -1.0;
         rttMs = -1.0;
         pingAt = -1000;
         timeLastGt = -1L;
         unsteadyUntil = 0L;
         player = var0.field_1724;
         level = var0.field_1687;
         live = false;
         gate = null;
         cagedSince = -1;
      }

      b var1 = module();
      if (!var1.enabled()) {
         if (running) {
            stop();
         }
      } else if (b.conflicts()) {
         var1.setEnabled(false);
      } else if (!ready(var0)) {
         suspend(var0);
      } else {
         running = true;
         if (tick - pingAt >= 20 && player.field_3944 != null) {
            pingAt = tick;
            player.field_3944.method_52787(new class_2935(class_156.method_658()));
         }

         keys = NO_KEYS;
         act = x.l.NONE;
         actAxe = false;
         chargeAim = null;
         holdUse = false;
         AIM.clear();
         stateTicks++;
         kit = new g(player, true);
         observe(var0, var1);
         plan(var0, var1);
         if (controlling()) {
            AIM.tick(var0, player);
         }

         if (holdUse != heldUse || holdUse && !var0.field_1690.field_1904.method_1434()) {
            var0.field_1690.field_1904.method_23481(holdUse);
            heldUse = holdUse;
         }

         if (trace && controlling()) {
            note(
               String.format(
                     Locale.ROOT,
                     "t=%d %s/%d pos=(%.2f %.2f %.2f) v=(%.2f %.2f %.2f) g=%s fall=%.1f rot=(%.0f %.0f) err=%.1f held=%s charge=%.2f act=%s keys=%s%s%s%s%s%s status=%s",
                     tick,
                     state,
                     stateTicks,
                     player.method_23317(),
                     player.method_23318(),
                     player.method_23321(),
                     player.method_18798().field_1352,
                     player.method_18798().field_1351,
                     player.method_18798().field_1350,
                     player.method_24828(),
                     fall,
                     player.method_36454(),
                     player.method_36455(),
                     AIM.error(player),
                     player.method_6047().method_7909(),
                     player.method_7261(0.0F),
                     act,
                     keys.comp_3159() ? "W" : "",
                     keys.comp_3160() ? "S" : "",
                     keys.comp_3161() ? "A" : "",
                     keys.comp_3162() ? "D" : "",
                     keys.comp_3163() ? "^" : "",
                     keys.comp_3165() ? "!" : "",
                     status
                  )
                  + (state == x.c.AIR ? devAir : "")
                  + (target != null && target.method_6115() ? " their-use=" + target.method_6030().method_7909() + "/" + target.method_6048() : "")
                  + " gt="
                  + player.method_73183().method_75260()
                  + " ms="
                  + System.nanoTime() / 1000000L % 1000000L
            );
         }

         if (var1.status.enabled() && player != null && (!shown.equals(status) || tick % 40 == 0) && (controlling() || !shown.equals(status))) {
            player.method_7353(class_2561.method_43470(B0.m50("Spear Mace") + " · " + B0.m50(status)), true);
            shown = status;
         }
      }
   }

   public static void beforeKeys(class_310 var0) {
      if (running && act != x.l.NONE && player != null && var0.field_1724 == player && module().enabled() && ready(var0)) {
         x.l var1 = act;
         act = x.l.NONE;
         if (!r.attackedThisTick(player) && !dev.uwuclient.packages.duels.oa.x.clickedThisTick(player)) {
            switch (var1) {
               case USE:
                  use(var0);
                  break;
               case SMASH:
                  smash(var0);
                  break;
               case JAB:
                  jab(var0);
                  break;
               case HIT:
                  hit(var0);
                  break;
               case PUNCH:
                  punch(var0);
                  break;
               case SWAP:
                  swap(var0);
            }
         }
      }
   }

   private static void observe(class_310 var0, b var1) {
      learn(var1);
      double var2 = player.method_23318();
      if (player.method_24828() || player.method_5799() || player.method_6101()) {
         fall = 0.0;
         resetSlam();
         if (player.method_24828() && tick - windUsedAt > 12 && tick - smashAt > 12 && tick - clutchAt > 12) {
            impulseY = Double.NaN;
         }
      } else if (lastYKnown && var2 < lastY) {
         fall = fall + (lastY - var2);
      }

      lastY = var2;
      lastYKnown = true;
      if (smashFell >= 0.0) {
         double var4 = player.method_18798().field_1351;
         if (!player.method_24828() && !player.method_5799() && !(var4 > -0.3)) {
            if (tick - smashAt >= 4 + 2 * latency() && var4 < -0.6) {
               fall = smashFell + Math.max(0.0, smashFromY - var2);
               impulseY = Double.NaN;
               smashFell = -1.0;
               note(String.format(Locale.ROOT, "the smash did not land: falling %.1f, %.1f up", fall, var2 - p.floor(level, player.method_73189(), player)));
            }
         } else {
            smashFell = -1.0;
         }
      }

      if (pearlPending && (pearl == null || pearl.method_31481())) {
         pearl = null;

         for (class_1297 var5 : level.method_18112()) {
            if (var5 instanceof class_1684 var6 && !var6.method_31481() && var6.method_24921() == player) {
               pearl = var6;
               break;
            }
         }

         if (pearl == null && tick - pearlThrownAt > 20 + 2 * latency()) {
            pearlPending = false;
         }
      }

      class_1309 var15 = null;
      double var16 = Double.MAX_VALUE;
      double var7 = var1.range.get();
      if (kit.armed()) {
         for (class_1297 var10 : level.method_18112()) {
            if (var10 instanceof class_1309 var11
               && dev.uwuclient.packages.duels.oa.p.fightable(player, var11, true, false)
               && !dev.uwuclient.packages.duels.oa.p.friendly(player, var11, var1.friends.enabled())) {
               double var12 = player.method_5858(var11);
               if (var12 <= var7 * var7 && var12 - (var11 == target ? 16.0 : 0.0) < var16) {
                  var16 = var12 - (var11 == target ? 16.0 : 0.0);
                  var15 = var11;
               }
            }
         }
      }

      if (var15 != target) {
         target = var15;
         track = var15 == null ? null : new p(var15);
         targetLastY = var15 == null ? 0.0 : var15.method_23318();
         targetFall = 0.0;
         lastBlockAt = -1000;
         shieldDownUntil = 0;
         axeAt = -1000;
         shieldSeenId = -1;
         probeId = -1;
         resetSlam();
         shieldAt = -1000;
         acquiredAt = null;
      }

      if (target != null) {
         track.update(level);
         targetVy = target.method_23318() - targetLastY;
         targetLastY = target.method_23318();
         targetFall = !target.method_24828() && !(targetVy > 0.0) ? targetFall - targetVy : 0.0;
         if (target.method_6039() || r.shielded(player, target, 10)) {
            lastBlockAt = tick;
            if (tick < shieldDownUntil && tick - axeAt > 4 + 2 * latency()) {
               shieldDownUntil = 0;
            }
         }

         targetSeenAt = tick;
         if (!live) {
            if (acquiredAt == null || gate != null) {
               acquiredAt = player.method_73189();
            }

            boolean var17 = tick - correctedAt > 10 && player.method_73189().method_1022(acquiredAt) > 2.0;
            if (gate == null && (var17 || player.field_6235 > 0 || target.field_6235 > 0)) {
               live = true;
            }
         }
      } else if (live && tick - targetSeenAt > 60) {
         live = false;
         launches = 0;
      }
   }

   private static void learn(b var0) {
      boolean var1 = kit.has(g.a.SHIELD) && !kit.usable(g.a.SHIELD);
      if (player.method_6115() && player.method_6030().method_57826(class_9334.field_56396)) {
         shieldUsedAt = tick;
      }

      if (var1 && !shieldCooling && tick - shieldUsedAt <= 3 && target != null) {
         shieldBrokeAt = tick;
         known()[1]++;
         note("your shield was knocked down by " + target.method_5477().getString());
      }

      shieldCooling = var1;
      float var2 = player.method_6032() + player.method_6067();
      boolean var3 = player.method_6079().method_57826(class_9334.field_54274);
      if (lastHealth >= 0.0F
         && target != null
         && (lastHealth - var2 >= 2.5F || lastTotem && !var3 && player.method_6032() <= 2.0F)
         && tick - shieldBrokeAt <= 12) {
         known()[0]++;
         shieldBrokeAt = -1000;
         note("stun slammed by " + target.method_5477().getString() + " (" + known()[0] + ")");
      }

      if (trace && lastHealth >= 0.0F && lastHealth - var2 >= 2.0F) {
         class_1282 var4 = player.method_6081();
         note(
            String.format(
               Locale.ROOT,
               "took %.1f in %s (%s), ground %s, threat %d, they are %.1f up and %.1f off, from %s",
               lastHealth - var2,
               state,
               status,
               player.method_24828(),
               target == null ? -9 : threat(),
               target == null ? 0.0 : target.method_23318() - player.method_23318(),
               target == null ? 0.0 : horizontal(player.method_73189(), target.method_73189()),
               var4 == null ? "?" : var4.method_5525() + (var4.method_5526() == null ? "" : " by " + var4.method_5526().method_5864().method_35050())
            )
         );
      }

      lastHealth = Float.isFinite(var2) ? var2 : -1.0F;
      lastTotem = var3;
   }

   private static int[] known() {
      return KNOWN.computeIfAbsent(target.method_5667(), var0 -> new int[3]);
   }

   private static boolean slammer(b var0) {
      if (var0.adapt.enabled() && target != null) {
         int[] var1 = KNOWN.get(target.method_5667());
         return var1 != null && (var1[0] >= 1 || var1[1] >= 2) || !target.method_24828() && r.breaksShields(target.method_6047());
      } else {
         return false;
      }
   }

   private static class_243 escape(class_243 var0, double var1) {
      class_243 var3 = player.method_73189();

      for (double var7 : TURNS) {
         class_243 var9 = turned(var0, var7);
         if (floorAlong(var3, var9, var1)) {
            return var9;
         }
      }

      return null;
   }

   private static boolean guardAir(b var0, boolean var1) {
      int var2 = var0.block.enabled() && !var1 ? threat() : -1;
      boolean var3 = dodges(var0);
      boolean var4 = var3 && tick < evadeUntil && !target.method_24828() && player.method_5858(target) < 144.0;
      double var5 = target.method_23318() - player.method_23318();
      boolean var7 = var0.block.enabled()
         && !var1
         && !target.method_24828()
         && var5 > 2.5
         && var5 <= 16.0
         && player.method_18798().field_1351 < 0.0
         && horizontal(target.method_73189(), player.method_73189()) <= 8.0
         && player.method_23318() - p.floor(level, player.method_73189(), player) <= 9.0;
      if ((var2 < 0 || var2 > 14) && !var4 && !var7) {
         return false;
      } else if (landingDue(var0)) {
         return false;
      } else {
         var3 = dodgeDive(var0, Math.max(0, var2)) || var3;
         if (!player.method_24828() && tick - clutchAt <= 4) {
            var3 = false;
         }

         if (var3) {
            class_243 var8 = var4 && evadeHeading != null ? dashWay(evadeHeading) : dodgeHeading(target.method_73189(), true);
            if (var8 != null) {
               evadeHeading = var8;
               if (!var4) {
                  evadeUntil = tick + 12;
               }

               AIM.look((float)(Math.toDegrees(Math.atan2(var8.field_1350, var8.field_1352)) - 90.0), 0.0F, var0.aimSpeed.get() * 2.2);
               keys = new class_10185(true, false, false, false, false, false, false);
               status = "Lunging away from them";
               if (canLunge(var0, 0) && AIM.error(player) < 12.0F) {
                  act = x.l.JAB;
                  note("lunge away in the air");
               }

               return true;
            }
         }

         if (raiseShield(var0)) {
            status = "Blocking";
            return true;
         } else {
            return false;
         }
      }
   }

   private static boolean defensible(b var0, int var1) {
      if (var1 < 0) {
         return false;
      } else {
         boolean var2 = kit.ready(g.a.SHIELD)
            && kit.usable(g.a.SHIELD)
            && (kit.slot(g.a.SHIELD) != 40 || kit.inHotbar(g.a.SWORD) || kit.inHotbar(g.a.MACE) || kit.inHotbar(g.a.AXE));
         return var2 || dodges(var0) || var1 >= 1 && var1 <= 16;
      }
   }

   private static class_243 dashWay(class_243 var0) {
      for (double var4 : TURNS) {
         class_243 var6 = turned(var0, var4);
         if (dashFloor(var6)) {
            return var6;
         }
      }

      return null;
   }

   private static boolean dashFloor(class_243 var0) {
      class_243 var1 = player.method_73189();
      class_243 var2 = player.method_18798();
      int var3 = player.method_24828()
         ? 12
         : class_3532.method_15340(dev.uwuclient.h.h.ticksToFloor(player.method_23318(), var2.field_1351, p.floor(level, var1, player)), 12, 80);
      double var4 = 0.458 * Math.max(1, kit.lunge);
      double var6 = var2.field_1352 + var0.field_1352 * var4;
      double var8 = var2.field_1350 + var0.field_1350 * var4;
      double var10 = Math.hypot(var6, var8);
      return var10 < 0.05 || floorAlong(var1, new class_243(var6 / var10, 0.0, var8 / var10), var10 * carried(var3) + 2.5);
   }

   private static class_243 turned(class_243 var0, double var1) {
      double var3 = Math.toRadians(var1);
      return new class_243(
         var0.field_1352 * Math.cos(var3) - var0.field_1350 * Math.sin(var3), 0.0, var0.field_1352 * Math.sin(var3) + var0.field_1350 * Math.cos(var3)
      );
   }

   private static boolean floorAlong(class_243 var0, class_243 var1, double var2) {
      for (double var4 = 1.5; var4 <= var2 + 0.01; var4++) {
         class_243 var6 = new class_243(var0.field_1352 + var1.field_1352 * var4, var0.field_1351 + 0.6, var0.field_1350 + var1.field_1350 * var4);
         if (level.method_17742(new class_3959(var6, var6.method_1031(0.0, -48.0, 0.0), class_3960.field_17558, class_242.field_1347, player)).method_17783()
            == class_240.field_1333) {
            return false;
         }
      }

      return true;
   }

   private static boolean dodges(b var0) {
      if (canDash(var0) && (!devShieldOnly || !kit.ready(g.a.SHIELD) || !kit.usable(g.a.SHIELD))) {
         boolean var1 = kit.has(g.a.SHIELD) || tick - shieldAt < 1200;
         return slammer(var0) || var0.adapt.enabled() && var1 && (!kit.ready(g.a.SHIELD) || !kit.usable(g.a.SHIELD));
      } else {
         return false;
      }
   }

   private static void holdCharged(b var0) {
      class_1799 var1 = player.method_6047();
      boolean var2 = var1.method_31573(class_3489.field_42611)
         || var1.method_31573(class_3489.field_42612)
         || var1.method_31574(class_1802.field_49814)
         || var1.method_31573(class_3489.field_63257);
      if (var2 && !(player.method_7261(0.0F) >= 1.0F) || !var0.swap.enabled()) {
         holdGround(var0);
      }
   }

   private static int shieldLeft() {
      class_1799 var0 = kit.stack(g.a.SHIELD);
      return !var0.method_7960() && var0.method_7963() ? var0.method_7936() - var0.method_7919() : (var0.method_7960() ? 0 : Integer.MAX_VALUE);
   }

   private static double blowCost() {
      class_1799 var0 = target.method_6047();
      double var1 = targetVy > 0.0 && targetVy < 2.0 ? dev.uwuclient.h.h.rise(targetVy) : 0.0;
      double var3 = targetFall + Math.max(0.0, target.method_23318() + var1 - player.method_23320());
      double var5 = var0.method_31574(class_1802.field_49814) && var3 > 1.5
         ? (6.0 + o.smashBonus(player, var0, var3)) * 1.5
         : Math.max(1.0, g.attackDamage(var0)) * 1.5;
      return 1.0 + Math.floor(var5);
   }

   private static boolean dodgeBetter(b var0, int var1) {
      if (!devShieldOnly && var0.adapt.enabled() && var1 >= 0 && target != null && canDash(var0) && kit.ready(g.a.SHIELD) && kit.usable(g.a.SHIELD)) {
         double var2 = blowCost();
         if (shieldLeft() - var2 < 2.0 * var2) {
            return true;
         } else if (!player.method_24828()
            && !target.method_24828()
            && target.method_23318() - player.method_23318() > 3.0
            && horizontal(target.method_73189(), player.method_73189()) < 1.2) {
            return true;
         } else {
            int var4 = dev.uwuclient.h.h.ticksToFloor(target.method_23318(), targetVy, player.method_23318() + 3.0) + 3;
            return !target.method_24828() && track.speed() > 0.1 && horizontal(track.feet(class_3532.method_15340(var4, 0, 12)), player.method_73189()) < 1.5;
         }
      } else {
         return false;
      }
   }

   private static boolean dodgeDive(b var0, int var1) {
      boolean var2 = tick - diveSeenAt > 8;
      if (var2) {
         diveFirstAt = tick;
      }

      if (var2 || !diveDodge && (tick - diveFirstAt <= 5 || diveEta() >= 9) && (dodges(var0) || dodgeBetter(var0, var1))) {
         diveDodge = dodges(var0) || dodgeBetter(var0, var1);
         if (trace) {
            note(
               String.format(
                  Locale.ROOT,
                  "a dive coming in %d: %s (shield %d left, the blow %.0f: %s, fell %.1f, %.1f up)",
                  var1,
                  diveDodge ? "dodge" : "block",
                  kit.has(g.a.SHIELD) ? shieldLeft() : 0,
                  target == null ? 0.0 : blowCost(),
                  target == null ? "-" : target.method_6047().method_7909().toString(),
                  targetFall,
                  target == null ? 0.0 : target.method_23318() - player.method_23318()
               )
            );
         }
      }

      diveSeenAt = tick;
      if (!canDash(var0)) {
         diveDodge = false;
      }

      return diveDodge || dodges(var0);
   }

   private static class_243 dodgeHeading(class_243 var0, boolean var1) {
      class_243 var2 = player.method_73189();
      class_243 var3 = new class_243(var2.field_1352 - var0.field_1352, 0.0, var2.field_1350 - var0.field_1350);
      boolean var4 = var3.method_1027() < 0.36;
      var3 = var4 ? class_243.field_1353 : var3.method_1029();
      float var5 = player.method_36454();
      class_243 var6 = null;
      double var7 = Double.MAX_VALUE;

      for (int var9 = 0; var9 < 16; var9++) {
         float var10 = var5 + var9 * 22.5F;
         class_243 var11 = new class_243(
            -class_3532.method_15374(var10 * (float) (Math.PI / 180.0)), 0.0, class_3532.method_15362(var10 * (float) (Math.PI / 180.0))
         );
         if (var4 || !(var11.method_1026(var3) < -0.05)) {
            double var12 = Math.abs(class_3532.method_15393(var9 * 22.5F));
            double var14 = var12 - (var4 ? 0.0 : var11.method_1026(var3) * 20.0);
            if (!(var14 >= var7)) {
               boolean var16 = var1 ? dashFloor(var11) : floorAlong(var2, var11, 3.0);
               if (var16) {
                  var6 = var11;
                  var7 = var14;
               }
            }
         }
      }

      return var6;
   }

   private static boolean canDash(b var0) {
      return var0.lunge.enabled() && kit.lunge > 0 && kit.inHotbar(g.a.SPEAR) && player.method_7344().method_7586() > 6;
   }

   private static void plan(class_310 var0, b var1) {
      if (!pregame(var0, var1)) {
         if (!kit.armed()) {
            idle("Waiting for a fight");
         } else if (target == null) {
            if (!player.method_24828() && (state == x.c.AIR || tick < devFallUntil)) {
               if (state != x.c.AIR) {
                  enter(x.c.AIR);
               }

               saveLanding(var0, var1, "Nobody left");
            } else {
               idle("Looking for an opponent");
            }
         } else {
            if (state == x.c.IDLE || state == x.c.PREGAME) {
               enter(x.c.GROUND);
            }

            if (pearlTeleported && state != x.c.PEARL) {
               pearlTeleported = false;
               if (!player.method_24828()) {
                  enter(x.c.AIR);
               }
            }

            switch (state) {
               case WIND:
                  wind(var0, var1);
                  break;
               case PEARL:
                  pearl(var0, var1);
                  break;
               case AIR:
                  air(var0, var1);
                  break;
               case EAT:
                  eat(var0, var1);
                  break;
               default:
                  ground(var0, var1);
            }
         }
      }
   }

   private static void idle(String var0) {
      if (state != x.c.IDLE) {
         enter(x.c.IDLE);
      }

      status = var0;
      launch = null;
   }

   private static void enter(x.c var0) {
      state = var0;
      stateTicks = 0;
      if (var0 == x.c.WIND) {
         windThrown = false;
      }

      if (var0 == x.c.EAT) {
         eatStarted = false;
      }
   }

   private static int readyTicks() {
      return (int)Math.round(module().readyDelay.get() * 20.0);
   }

   private static boolean pregame(class_310 var0, b var1) {
      if (var1.readyUp.enabled() && !live) {
         if (tick - gateCheckedAt >= (gate == null ? 10 : 5)) {
            gateCheckedAt = tick;
            ArrayList var2 = new ArrayList();

            for (class_1297 var4 : level.method_18112()) {
               if (var4 instanceof class_1309 var5
                  && dev.uwuclient.packages.duels.oa.p.fightable(player, var5, true, false)
                  && !dev.uwuclient.packages.duels.oa.p.friendly(player, var5, var1.friends.enabled())) {
                  var2.add(var4);
               }
            }

            j.p var8 = player.method_24828() ? j.find(level, player, var2) : gate;
            if (var8 == null) {
               gate = null;
               cagedSince = -1;
            } else {
               if (cagedSince < 0 || cageOrigin == null || cageOrigin.method_1022(player.method_73189()) > 12.0) {
                  cagedSince = tick;
                  cageOrigin = player.method_73189();
                  punches = 0;
                  nextPunchAt = 0;
                  readyHeard = false;
               }

               gate = var8;
            }
         }

         if (gate == null) {
            return false;
         } else {
            if (state != x.c.PREGAME) {
               enter(x.c.PREGAME);
            }

            if (tick < cagedSince + readyTicks()) {
               status = "Waiting room: getting ready";
               return true;
            } else if (punches < 3 && (punches <= 0 || !readyHeard && tick >= nextPunchAt)) {
               status = "Hitting the fence to start";
               class_243 var7 = player.method_33571();
               AIM.look(gate.aim(), var1.aimSpeed.get());
               double var9 = var7.method_1022(gate.aim());
               if (var9 > 3.0 && AIM.error(player) < 30.0F) {
                  keys = new class_10185(true, false, false, false, false, false, false);
               } else if (var9 <= 4.2
                  && AIM.error(player) < 2.5F
                  && var0.field_1765 instanceof class_3965 var10
                  && var10.method_17783() == class_240.field_1332
                  && j.fence(level.method_8320(var10.method_17777()))) {
                  act = x.l.PUNCH;
               }

               return true;
            } else {
               status = "Ready, waiting for the fight";
               return true;
            }
         }
      } else {
         gate = null;
         cagedSince = -1;
         return false;
      }
   }

   private static void punch(class_310 var0) {
      n.click(var0);
      punches++;
      devPunches++;
      nextPunchAt = tick + 160;
      lastPunchAt = tick;
      devLast = "punched the fence";
   }

   private static void ground(class_310 var0, b var1) {
      double var2 = p.floor(level, player.method_73189(), player);
      double var4 = player.method_23318() - var2;
      if (player.method_24828() || player.method_5799() || !(var4 > 3.0) && !(player.method_18798().field_1351 > 0.55)) {
         int var6 = threat();
         if (var6 < 0 && tick < evadeUntil && !target.method_24828() && player.method_5858(target) < 144.0 && dodges(var1)) {
            var6 = 0;
         }

         if (var6 >= 0 || !buff(var0, var1)) {
            if (!upkeep(var0, var1)) {
               if (var6 < 0 || !var1.block.enabled() || !defend(var0, var1, var6)) {
                  if (shouldEat(var1)) {
                     enter(x.c.EAT);
                     eat(var0, var1);
                  } else if (!rest(var0, var1)) {
                     class_243 var7 = player.method_73189();
                     class_243 var8 = target.method_73189();
                     double var9 = horizontal(var7, var8);
                     class_243 var11 = new class_243(var8.field_1352 - var7.field_1352, 0.0, var8.field_1350 - var7.field_1350);
                     var11 = var11.method_1027() < 1.0E-6 ? class_243.field_1353 : var11.method_1029();
                     class_243 var12 = player.method_18798();
                     double var13 = var12.field_1352 * var11.field_1352 + var12.field_1350 * var11.field_1350;
                     double var15 = var1.aimSpeed.get();
                     AIM.look(body(target), var15);
                     boolean var17 = AIM.error(player) < 25.0F;
                     boolean var18 = !target.method_24828() && target.method_23318() - player.method_23318() > 4.0;
                     launch = live ? chooseLaunch(var0, var1) : null;
                     if (launch != null) {
                        double var19 = Math.max(0.0, var13) * coastFactor(24);
                        double var21 = var9 - var19;
                        boolean var23 = var1.lunge.enabled() && kit.lunge > 0 && kit.inHotbar(g.a.SPEAR) && player.method_7344().method_7586() > 9;
                        boolean var24 = launch == x.z.WIND ? !var18 && var21 >= -1.2 && var21 <= 3.2 : var9 <= (!var23 ? 4.7 : (var18 ? 16.0 : 8.0));
                        boolean var25 = var1.block.enabled() && var6 <= 12 && defensible(var1, var6);
                        boolean var26 = player.method_18798().field_1351 > 0.5 || kit.windBurst > 0 && tick - smashAt <= 4 + 2 * latency();
                        if (var24 && !var25 && var4 < 1.2 && tick - windUsedAt >= 11 && !var26) {
                           if (groundStun(var1)) {
                              return;
                           }

                           if (launch == x.z.PEARL) {
                              startPearl(false);
                              pearl(var0, var1);
                           } else {
                              enter(x.c.WIND);
                              wind(var0, var1);
                           }

                           return;
                        }
                     }

                     if (var18) {
                        status = "Watching them come down";
                        holdGround(var1);
                        if (var9 < 5.0) {
                           keys = new class_10185(false, true, false, false, false, false, false);
                        }
                     } else {
                        int var29 = launch == null && live
                           ? (
                              kit.inHotbar(g.a.SWORD)
                                 ? kit.slot(g.a.SWORD)
                                 : (kit.inHotbar(g.a.AXE) ? kit.slot(g.a.AXE) : (kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : -1))
                           )
                           : -1;
                        boolean var20 = var29 != -1 && kit.inHotbar(g.a.AXE) && var1.stunSlam.enabled() && r.shielded(player, target, blockLead());
                        if (var20) {
                           var29 = kit.slot(g.a.AXE);
                        }

                        if (var29 != -1) {
                           select(var29);
                        } else {
                           holdGround(var1);
                        }

                        double var30 = Math.sqrt(target.method_5829().method_49271(player.method_33571()));
                        if (launch == null && !live) {
                           status = "Walking up (waiting for the start)";
                        } else if (launch == null) {
                           status = "Fighting on the ground";
                        } else {
                           status = "Closing in";
                        }

                        boolean var31 = groundAhead(var7, var11, 1.3);
                        if (lungeJumpAt == tick - 1 && canLunge(var1, 0) && !player.method_24828()) {
                           act = x.l.JAB;
                           keys = new class_10185(true, false, false, false, false, false, true);
                           status = "Lunging in";
                        } else if (live
                           && canLunge(var1, 1)
                           && var9 >= 10.5
                           && AIM.error(player) < 8.0F
                           && player.method_24828()
                           && Math.abs(var8.field_1351 - var7.field_1351) < 3.0
                           && groundAlong(var7, var11, Math.min(var9, 12.0))) {
                           lungeJumpAt = tick;
                           keys = new class_10185(true, false, false, false, true, false, true);
                           status = "Lunging in";
                        } else {
                           if (var29 != -1
                              && player.method_31548().method_67532() == var29
                              && var30 <= attackReach() - 0.05
                              && AIM.error(player) < 8.0F
                              && tick - axeAt > 2 + latency()
                              && (var20 || r.ticksToCount(player, target, true, true, false) == 0)
                              && clearTo(player.method_33571(), target.method_5829())) {
                              act = x.l.HIT;
                              actAxe = var20;
                           }

                           double var32 = live && launch == null ? 2.2 : 1.0;
                           if (var9 > var32 + 0.5 && var17 && var31) {
                              boolean var34 = player.method_24828() && var9 > 6.5 && player.method_5624();
                              keys = new class_10185(true, false, false, false, var34 || player.field_5976 && player.method_24828(), false, true);
                           } else if (!live && var17 && var9 <= var32 + 0.5 && player.method_24828()) {
                              class_243 var33 = new class_243(var11.field_1350, 0.0, -var11.field_1352);
                              boolean var27 = groundAhead(var7, var33, 1.3);
                              if (var27 || groundAhead(var7, var33.method_1021(-1.0), 1.3)) {
                                 keys = new class_10185(false, false, var27, !var27, false, false, false);
                              }
                           } else if (var9 < var32 - 0.6 && launch == null) {
                              keys = new class_10185(false, true, false, false, false, false, false);
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         enter(x.c.AIR);
         needLunge = false;
         beginFall(var1);
         air(var0, var1);
      }
   }

   private static boolean groundStun(b var0) {
      if (var0.stunSlam.enabled() && kit.inHotbar(g.a.AXE) && tick >= shieldDownUntil && tick - axeAt > 2 + latency()) {
         boolean var1 = target.method_6115() && target.method_6030().method_57826(class_9334.field_56396);
         if (var1 && r.shielded(player, target, 10)) {
            double var2 = Math.sqrt(target.method_5829().method_49271(player.method_33571()));
            if (!(var2 > attackReach() - 0.1) && !(blockingChance(0.0) < 0.97) && clearTo(player.method_33571(), target.method_5829())) {
               AIM.look(body(target), var0.aimSpeed.get());
               if (AIM.error(player) > 8.0F) {
                  status = "Axe into their shield";
                  keys = NO_KEYS;
                  return true;
               } else {
                  select(kit.slot(g.a.AXE));
                  act = x.l.HIT;
                  actAxe = true;
                  status = "Axe into their shield";
                  keys = NO_KEYS;
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void holdGround(b var0) {
      int var1 = var0.swap.enabled() ? kit.swapSlot() : -1;
      int var2 = var1 != -1
         ? var1
         : (
            kit.inHotbar(g.a.SPEAR)
               ? kit.slot(g.a.SPEAR)
               : (
                  kit.inHotbar(g.a.SWORD)
                     ? kit.slot(g.a.SWORD)
                     : (kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : (kit.inHotbar(g.a.AXE) ? kit.slot(g.a.AXE) : -1))
               )
         );
      select(var2);
   }

   private static boolean canLunge(b var0, int var1) {
      return canDash(var0)
         && (var0.swap.enabled() || player.method_31548().method_67532() == kit.slot(g.a.SPEAR))
         && !player.method_6115()
         && !player.method_75202(kit.stack(g.a.SPEAR), var1);
   }

   private static double smashReach(b var0) {
      return var0.reach.enabled() && kit.inHotbar(g.a.SPEAR) ? 4.5 : attackReach();
   }

   private static x.z chooseLaunch(class_310 var0, b var1) {
      boolean var2 = kit.ready(g.a.WIND) && kit.inHotbar(g.a.MACE) && clearAbove(10.0);
      if (!var2) {
         return null;
      } else {
         boolean var3 = kit.ready(g.a.PEARL)
            && kit.usable(g.a.PEARL)
            && tick >= pearlRetryAt
            && !pearlPending
            && player.method_6032() + player.method_6067() > 8.0F;
         boolean var4 = var3 && clearAbove(18.0);
         boolean var5 = var3 && kit.count(g.a.WIND) >= 2 && clearAbove(26.0);
         String var6 = var1.launch.get();
         x.z var7;
         if (var6.equals("Wind charge")) {
            var7 = x.z.WIND;
         } else if (var6.equals("Pearl catch")
            || var6.equals("Smart") && var4 && target.method_24828() && (roundTrip() > 180.0 || System.nanoTime() - unsteadyUntil < 0L)) {
            var7 = var4 ? x.z.PEARL : x.z.WIND;
         } else {
            var7 = var5 ? x.z.BOTH : (var4 ? x.z.PEARL : x.z.WIND);
         }

         return var7 == x.z.WIND && target.method_23318() - player.method_23318() >= 5.0 ? null : var7;
      }
   }

   private static double smashRaw(class_1799 var0, double var1, boolean var3) {
      double var4 = (var3 ? 6.0 : 2.4000000000000004) + o.smashBonus(player, var0, var1);
      return var3 ? var4 * 1.5 : var4;
   }

   private static void wind(class_310 var0, b var1) {
      class_243 var2 = player.method_73189();
      class_243 var3 = target.method_73189();
      double var4 = horizontal(var2, var3);
      double var6 = var1.aimSpeed.get() * 2.2;
      float var8 = var4 > 0.7 ? yawTo(var2, var3) : player.method_36454();
      double var9 = p.floor(level, var2, player);
      double var11 = var2.field_1351 - var9;
      status = "Wind launch";
      if (!windThrown && var1.block.enabled()) {
         int var13 = threat();
         if (var13 <= 12 && defensible(var1, var13) && player.method_24828()) {
            enter(x.c.GROUND);
            return;
         }
      }

      if (!windThrown) {
         AIM.look(var8, 89.5F, var6);
         boolean var16 = launch != x.z.BOTH && var4 > 1.5 && Math.abs(class_3532.method_15393(var8 - player.method_36454())) < 35.0F;
         keys = new class_10185(var16, false, false, false, false, false, var16 && player.method_5624());
         if (kit.ready(g.a.WIND) && stateTicks <= 16 && !(var11 > 1.6)) {
            boolean var14 = launch != x.z.BOTH || player.method_18798().method_37267() < 0.15 || stateTicks > 8;
            if (player.method_36455() > 86.0F && var14 && kit.usable(g.a.WIND) && (player.method_24828() || var11 < 1.2)) {
               act = x.l.USE;
               actSlot = kit.slot(g.a.WIND);
               keys = new class_10185(var16, false, false, false, player.method_24828(), false, var16 && player.method_5624());
            }
         } else {
            enter(x.c.GROUND);
         }
      } else {
         AIM.look(var8, 60.0F, var1.aimSpeed.get());
         keys = new class_10185(launch != x.z.BOTH && var4 > 1.5, false, false, false, false, false, false);
         double var15 = player.method_18798().field_1351;
         if (!player.method_24828() && var15 > 0.5) {
            launches++;
            devLaunches++;
            impulseY = var9;
            devLast = String.format(Locale.ROOT, "wind launch vy %.2f", var15);
            if (launch == x.z.BOTH
               && kit.ready(g.a.PEARL)
               && kit.usable(g.a.PEARL)
               && kit.ready(g.a.WIND)
               && clearAbove(16.0)
               && player.method_23318() - target.method_23318() < 12.0) {
               startPearl(true);
               pearl(var0, var1);
            } else {
               enter(x.c.AIR);
               needLunge = false;
               beginFall(var1);
            }
         } else {
            if (tick - windUsedAt > 12 + latency()) {
               enter(x.c.GROUND);
            }
         }
      }
   }

   private static void startPearl(boolean var0) {
      pearlAir = var0;
      pearlChargeDir = null;
      enter(x.c.PEARL);
      pearlThrownAt = -1000;
      pearlChargeAt = -1000;
      pearlTeleported = false;
      pearl = null;
   }

   private static void pearl(class_310 var0, b var1) {
      double var2 = var1.aimSpeed.get() * 2.2;
      class_243 var4 = player.method_18798();
      boolean var5 = player.method_24828();
      status = "Pearl catch";
      if (!var5 && (pearlThrownAt < 0 || pearlChargeAt >= 0) && guardAir(var1, false)) {
         if (pearlThrownAt < 0) {
            pearlFallback("under them");
         }
      } else {
         if (pearlThrownAt < 0 && !pearlAir && var1.block.enabled()) {
            int var6 = threat();
            if (var6 <= 12 && defensible(var1, var6) && var5) {
               enter(x.c.GROUND);
               return;
            }
         }

         if (pearlThrownAt < 0) {
            if (kit.ready(g.a.PEARL) && kit.ready(g.a.WIND) && stateTicks <= 24 && (!pearlAir || !var5 && !(var4.field_1351 < -0.25))) {
               x.q var22 = pearlPlan();
               if (var22 == null) {
                  AIM.pitch(-90.0F, var2);
                  if (stateTicks > 12) {
                     pearlFallback("no safe throw");
                  }
               } else {
                  AIM.direction(var22.dir(), var2);
                  boolean var23 = pearlAir ? !var5 && var4.field_1351 < 0.24 && var4.method_37267() < 0.25 : var5 && var4.method_37267() < 0.05;
                  class_243 var24 = player.method_5828(1.0F);
                  boolean var9 = Math.toDegrees(Math.acos(class_3532.method_15350(var24.method_1026(var22.dir()), -1.0, 1.0))) < 1.0;
                  if (var9 && var23 && kit.usable(g.a.PEARL) && kit.usable(g.a.WIND) && tick - windUsedAt >= 9) {
                     int var25 = chargeAge();
                     x.q var26 = pearlThrow(var24, var25);
                     if (var26 != null) {
                        act = x.l.USE;
                        actSlot = kit.slot(g.a.PEARL);
                        pearlChargeDir = var26.charge();
                        pearlChargeAge = var25;
                        note(
                           String.format(
                              Locale.ROOT,
                              "pearl at pitch %.0f, catch in %d at +%.1f, %.1f off where they will be (%.1f from them now)",
                              player.method_36455(),
                              var26.meets(),
                              var26.up(),
                              var26.off(),
                              horizontal(player.method_73189(), target.method_73189())
                           )
                        );
                        if (trace) {
                           StringBuilder var27 = new StringBuilder("  pitches:");
                           class_243 var28 = player.method_73189();
                           class_243 var29 = arrival(24);
                           float var30 = horizontal(var28, var29) > 0.7 ? yawTo(var28, var29) : player.method_36454();

                           for (float var32 = -90.0F; var32 <= -49.0F; var32 += 5.0F) {
                              x.q var33 = pearlThrowWhy(class_243.method_1030(var32, var30), var25);
                              var27.append(
                                 String.format(
                                    Locale.ROOT, " %.0f=%s", var32, var33 == null ? why : String.format(Locale.ROOT, "%.1f/+%.1f", var33.off(), var33.up())
                                 )
                              );
                           }

                           note(var27.toString());
                        }
                     }
                  }
               }
            } else {
               pearlFallback("no throw");
            }
         } else if (pearlChargeAt < 0) {
            int var21 = tick - pearlThrownAt;
            boolean var7 = pearl != null && !pearl.method_31481() && var21 > 3 && (!devBlind || var21 > 8);
            if (kit.ready(g.a.WIND) && var21 <= 34 && (var7 || var21 <= 8 + 2 * latency()) && (!pearlAir || !var5 && (!(var4.field_1351 < -0.4) || var21 <= 3))
               )
             {
               long var8 = System.nanoTime() - pearlSentNanos;
               boolean var10 = var5 && !pearlExact && !devBlind && var21 < Math.min(7, latency() + 4);
               boolean var11 = !var10 && var21 >= pearlChargeAge && var8 >= 50000000L && kit.usable(g.a.WIND);
               int var12 = var11 ? 0 : Math.max(1, pearlChargeAge - var21);
               class_243 var13 = player.method_33571();
               class_243 var14 = inherited();
               class_243 var15 = var4;

               for (int var16 = 0; var16 < var12; var16++) {
                  var14 = var5 ? new class_243(var15.field_1352, 0.0, var15.field_1350) : var15;
                  var13 = var13.method_1019(var14);
                  var15 = nextThrowMotion(var15, var5);
               }

               class_243 var31 = var7 ? pearl.method_73189() : pearlFrom;
               class_243 var17 = var7 ? pearl.method_18798() : pearlMotion;
               int var18 = var7 ? pearl.field_6012 : 0;
               int var19 = var7 ? Math.min(8, latency() + 1) : var21;
               var19 += var12;
               o.l var20 = player.method_36455() < -89.0F ? o.followPearl(var31, var17, var18, var13, var14, var19, new class_243(0.0, 1.0, 0.0)) : null;
               if (var20 == null) {
                  var20 = o.pearlCatch(var31, var17, var18, var13, var14, var19);
               }

               if (var20 == null) {
                  var20 = o.followPearl(var31, var17, var18, var13, var14, var19, null);
               }

               if (var20 == null) {
                  if (pearlChargeDir != null) {
                     AIM.direction(pearlChargeDir, var2);
                  }
               } else {
                  pearlChargeDir = var20.direction();
                  AIM.direction(pearlChargeDir, var2);
                  if (var11) {
                     chargeAim = new x.y(var31, var17, var18, var19);
                     act = x.l.USE;
                     actSlot = kit.slot(g.a.WIND);
                  }
               }
            } else {
               pearlFallback("no charge for the catch");
               if (state == x.c.AIR) {
                  needLunge = false;
                  beginFall(var1);
                  air(var0, var1);
               }
            }
         } else {
            AIM.look(body(target), var1.aimSpeed.get());
            if (!var5) {
               steer(Math.max(1, dev.uwuclient.h.h.ticksToFloor(player.method_23318(), var4.field_1351, target.method_23318() + 3.0)), true);
            }

            if (pearlTeleported) {
               pearlTeleported = false;
               pearlRetryAt = tick + 12;
               launches++;
               enter(x.c.AIR);
               needLunge = horizontal(player.method_73189(), target.method_73189()) > 4.5;
               beginFall(var1);
            } else {
               if (!pearlPending || tick > pearlDueAt) {
                  pearlFallback("catch missed");
                  if (state == x.c.AIR) {
                     needLunge = false;
                     beginFall(var1);
                     air(var0, var1);
                  }
               }
            }
         }
      }
   }

   private static int chargeAge() {
      double var0 = roundTrip();
      double var2 = rttMs >= 0.0 && rttWorstMs >= 0.0 ? Math.max(0.0, rttWorstMs - rttMs) / 2.0 : 25.0;
      if (var0 + 10.0 + var2 < 50.0) {
         return 1;
      } else if (var0 + 10.0 + var2 < 100.0) {
         return 2;
      } else {
         return var2 > 6.0 ? 2 : 1;
      }
   }

   private static boolean chargeOnTarget(x.y var0) {
      class_243 var1 = player.method_33571();
      o.l var2 = o.followPearl(var0.position(), var0.velocity(), var0.age(), var1, inherited(), var0.lead(), player.method_5828(1.0F));
      if (var2 != null && safeCatch(var1, var2.position())) {
         pearlDueAt = tick + var2.ticks() + 2 * latency() + 10;
         note(
            String.format(
               Locale.ROOT,
               "charge after the pearl, age %d (planned %d%s), meets in %d",
               tick - pearlThrownAt,
               pearlChargeAge,
               pearlExact ? ", exact" : "",
               var2.ticks()
            )
         );
         return true;
      } else {
         class_243 var3 = player.method_18798();
         class_243 var4 = player.method_24828() ? new class_243(var3.field_1352, 0.0, var3.field_1350) : var3;
         o.l var5 = o.followPearl(var0.position(), var0.velocity(), var0.age(), var1.method_1019(var4), var4, var0.lead() + 1, null);
         if (var5 != null) {
            AIM.direction(var5.direction(), module().aimSpeed.get() * 2.2);
         }

         return false;
      }
   }

   public static void entityAdded(class_2604 var0) {
      if (running
         && player != null
         && var0.method_11169() == class_1299.field_6082
         && var0.method_11166() == player.method_5628()
         && pearlPending
         && !pearlExact
         && tick - pearlThrownAt <= 20) {
         if (pearlChargeAt >= 0) {
            if (trace) {
               class_243 var5 = var0.method_73084();
               note(
                  String.format(
                     Locale.ROOT,
                     "pearl as the server threw it, age %d (after the charge): %.2f deg and %.3f off the reckoning, start %.3f off",
                     tick - pearlThrownAt,
                     Math.toDegrees(Math.acos(class_3532.method_15350(var5.method_1029().method_1026(pearlMotion.method_1029()), -1.0, 1.0))),
                     var5.method_1020(pearlMotion).method_1033(),
                     new class_243(var0.method_11175(), var0.method_11174(), var0.method_11176()).method_1022(pearlFrom)
                  )
               );
            }
         } else {
            class_243 var1 = new class_243(var0.method_11175(), var0.method_11174(), var0.method_11176());
            if (!(var1.method_1022(pearlFrom) > 1.5)) {
               class_243 var2 = var0.method_73084();
               if (trace) {
                  double var3 = Math.toDegrees(Math.acos(class_3532.method_15350(var2.method_1029().method_1026(pearlMotion.method_1029()), -1.0, 1.0)));
                  note(
                     String.format(
                        Locale.ROOT,
                        "pearl as the server threw it, age %d: %.2f deg and %.3f off the reckoning, start %.3f off",
                        tick - pearlThrownAt,
                        var3,
                        var2.method_1020(pearlMotion).method_1033(),
                        var1.method_1022(pearlFrom)
                     )
                  );
               }

               pearlFrom = var1;
               pearlMotion = var2;
               pearlExact = true;
            }
         }
      }
   }

   private static x.q pearlPlan() {
      if (planAt == tick) {
         return plan;
      } else {
         planAt = tick;
         plan = null;
         class_243 var0 = player.method_73189();
         class_243 var1 = arrival(24);
         float var2 = horizontal(var0, var1) > 0.7 ? yawTo(var0, var1) : player.method_36454();
         double var3 = Double.MAX_VALUE;
         int var5 = chargeAge();

         for (float var6 = -90.0F; var6 <= -49.0F; var6 += 5.0F) {
            class_243 var7 = class_243.method_1030(var6, var2);
            x.q var8 = pearlThrow(var7, var5);
            if (var8 != null && (var5 != 1 || pearlThrow(var7, 2) != null)) {
               if (var6 == -90.0F && var8.off() <= 2.5 && var8.up() >= 12.0 && var8.up() <= 30.0) {
                  plan = var8;
                  break;
               }

               double var9 = var8.off()
                  + 0.4 * Math.max(0.0, 12.0 - var8.up())
                  + 0.02 * (var6 + 90.0F)
                  + 0.25 * Math.max(0, var8.meets() - 11)
                  + 0.5 * Math.max(0.0, var8.up() - 28.0);
               if (var9 < var3) {
                  var3 = var9;
                  plan = var8;
               }
            }
         }

         return plan;
      }
   }

   private static x.q pearlThrow(class_243 var0, int var1) {
      boolean var2 = player.method_24828();
      class_243 var3 = player.method_18798();
      class_243 var4 = inherited();
      class_243 var5 = new class_243(player.method_23317(), player.method_23320() - 0.1, player.method_23321());
      class_243 var6 = var0.method_1021(1.5).method_1019(var4);
      class_243 var7 = player.method_33571();
      class_243 var8 = var4;
      class_243 var9 = var3;

      for (int var10 = 0; var10 < var1; var10++) {
         var6 = var6.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
         class_243 var11 = var5.method_1019(var6);
         if (level.method_17742(new class_3959(var5, var11, class_3960.field_17558, class_242.field_1348, player)).method_17783() != class_240.field_1333) {
            why = "blocked";
            return null;
         }

         var5 = var11;
         var8 = var2 ? new class_243(var9.field_1352, 0.0, var9.field_1350) : var9;
         var7 = var7.method_1019(var8);
         var9 = nextThrowMotion(var9, var2);
      }

      o.l var19 = o.pearlCatch(var5, var6, var1, var7, var8, 0);
      why = var19 == null ? "nomeet" : "low/fit/clip";
      if (var19 != null && safeCatch(var7, var19.position())) {
         double var20 = var2 ? player.method_23318() : p.floor(level, player.method_73189(), player);
         class_243 var13 = var5;
         class_243 var14 = var6;
         class_243 var15 = null;

         for (int var16 = 0; var16 < 320 && var15 == null; var16++) {
            var14 = var14.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
            class_243 var17 = var13.method_1019(var14);
            class_3965 var18 = level.method_17742(new class_3959(var13, var17, class_3960.field_17558, class_242.field_1347, player));
            if (var18.method_17783() != class_240.field_1333) {
               if (var16 < var19.ticks()) {
                  why = "path";
                  return null;
               }

               var15 = var18.method_17784();
            }

            var13 = var17;
         }

         if (var15 != null && landsSafe(var15, var20)) {
            int var21 = dev.uwuclient.h.h.ticksToFloor(var19.position().field_1351, 0.0, target.method_23318());
            class_243 var22 = arrival(var1 + var19.ticks() + var21);
            return new x.q(
               var0,
               var19.direction(),
               var19.position(),
               var19.ticks() + var1 - 1,
               horizontal(var19.position(), var22),
               var19.position().field_1351 - var22.field_1351
            );
         } else {
            why = var15 == null
               ? "noland"
               : String.format(
                  Locale.ROOT,
                  "unsafe(%.0f %.0f %.0f base %.0f floor %.0f)",
                  var15.field_1352,
                  var15.field_1351,
                  var15.field_1350,
                  var20,
                  p.floor(level, var15.method_1031(0.0, 0.3, 0.0), player)
               );
            return null;
         }
      } else {
         return null;
      }
   }

   private static x.q pearlThrowWhy(class_243 var0, int var1) {
      why = "?";
      return pearlThrow(var0, var1);
   }

   private static boolean landsSafe(class_243 var0, double var1) {
      double var3 = p.floor(level, var0.method_1031(0.0, 0.3, 0.0), player);
      if (!(var3 < var1 - 6.0) && !(var3 > var1 + 24.0)) {
         class_2680 var5 = level.method_8320(class_2338.method_49637(var0.field_1352, var3 - 0.05, var0.field_1350));
         class_2680 var6 = level.method_8320(class_2338.method_49637(var0.field_1352, var3 + 0.2, var0.field_1350));
         return !var5.method_27852(class_2246.field_10092)
            && !var5.method_27852(class_2246.field_10029)
            && !var6.method_27852(class_2246.field_10164)
            && !var5.method_27852(class_2246.field_10164)
            && !var6.method_27852(class_2246.field_10036)
            && !var6.method_27852(class_2246.field_22089)
            && !var5.method_27852(class_2246.field_17350)
            && !var5.method_27852(class_2246.field_23860)
            && !var6.method_27852(class_2246.field_27879);
      } else {
         return false;
      }
   }

   private static class_243 nextThrowMotion(class_243 var0, boolean var1) {
      return var1
         ? new class_243(var0.field_1352 * 0.546, 0.0, var0.field_1350 * 0.546)
         : new class_243(var0.field_1352 * 0.91F, (var0.field_1351 - 0.08) * 0.98F, var0.field_1350 * 0.91F);
   }

   private static boolean safeCatch(class_243 var0, class_243 var1) {
      return var1.field_1351 >= player.method_23318() + 4.0
         && level.method_8587(player, player.method_5829().method_997(var1.method_1020(player.method_73189())))
         && level.method_17742(new class_3959(var0, var1, class_3960.field_17558, class_242.field_1348, player)).method_17783() == class_240.field_1333;
   }

   private static void pearlFallback(String var0) {
      pearlRetryAt = tick + 30;
      devLast = "pearl: " + var0;
      if (trace) {
         note("pearl fallback: " + var0);
      }

      enter(player.method_24828() ? x.c.GROUND : x.c.AIR);
   }

   private static class_243 inherited() {
      class_243 var0 = player.method_73189().method_1020(player.method_61411());
      if (var0.method_1027() > 16.0) {
         var0 = player.method_18798();
      }

      return new class_243(var0.field_1352, player.method_24828() ? 0.0 : var0.field_1351, var0.field_1350);
   }

   private static void air(class_310 var0, b var1) {
      if (!player.method_24828() && !player.method_5799()) {
         class_243 var2 = player.method_73189();
         class_243 var3 = player.method_18798();
         class_243 var4 = player.method_33571();
         class_238 var5 = target.method_5829();
         double var6 = p.floor(level, var2, player);
         double var8 = smashReach(var1) - 0.12;
         boolean var10 = slamShield(var1);
         double var11 = var10 && blockingChance(0.0) > 0.030000000000000027 ? axeReach() : var8;
         double var13 = horizontal(var2, target.method_73189());
         if (var3.field_1351 > 0.5
            && tick - smashAt >= 1
            && tick - smashAt <= 4 + 2 * latency()
            && bounceAt < smashAt
            && windUsedAt < smashAt
            && pearlThrownAt < smashAt) {
            bounceAt = tick;
            needLunge = false;
            devBounces++;
            note(
               String.format(Locale.ROOT, "Wind Burst bounce (level %d), %.1f from them, hunger %d", kit.windBurst, var13, player.method_7344().method_7586())
            );
            String var15 = var1.launch.get();
            boolean var16 = (var15.equals("Smart") || var15.equals("Wind + pearl catch"))
               && kit.ready(g.a.PEARL)
               && kit.usable(g.a.PEARL)
               && kit.ready(g.a.WIND)
               && tick >= pearlRetryAt
               && !pearlPending
               && player.method_6032() + player.method_6067() > 8.0F
               && clearAbove(22.0);
            if (var16
               && (var13 > 5.0 || target.method_23318() - player.method_23318() > 2.0)
               && (!var1.food.enabled() || player.method_7344().method_7586() > 10)) {
               launches++;
               startPearl(true);
               pearl(var0, var1);
               return;
            }

            beginFall(var1);
         }

         dev.uwuclient.h.h.m var35 = dev.uwuclient.h.h.drop(
            dev.uwuclient.h.h.state(var2, var3), player.method_5751(), var5.field_1325 + 1.4, 0, 0.0F, 0.0F, false
         );
         int var36 = Math.max(1, var35.ticks());
         boolean var17 = var4.field_1351 > var5.field_1325 - 0.2;
         holdFlight(var1, var36, var13);
         if (landingDue(var1)) {
            saveLanding(var0, var1, "Due");
         } else if (!guardAir(var1, var17 && var3.field_1351 < 0.0 && var36 <= 5)) {
            if (!airRest(var1)) {
               double[] var18 = dev.uwuclient.h.h.state(var2, var3);
               dev.uwuclient.h.h.fall(var18, 0.0, 0.0);
               class_243 var19 = new class_243(var18[0], var18[1] + player.method_5751(), var18[2]);
               double var20 = player.method_5751() - player.method_18381(class_4050.field_18081);
               boolean var22 = var10 && var3.field_1351 < 0.0 && var18[1] + var18[4] > var6 + 0.05 && e.crouchForAxe(track.box(1), var19, var20, axeReach());
               if (var22) {
                  var19 = var19.method_1031(0.0, -var20, 0.0);
               }

               boolean var23 = var36 <= 7;
               class_238 var24 = track.box(1);
               boolean var25 = Math.sqrt(var24.method_49271(var19)) <= var11 + 0.5;
               if (var23 && var25) {
                  class_243 var26 = e.straightDown(var19, var24) ? new class_243(0.0, -1.0, 0.0) : aimPoint(var19, var24).method_1020(var19).method_1029();
                  if (var26.method_1027() > 0.0) {
                     AIM.direction(var26, var1.aimSpeed.get() * 2.2);
                  }
               } else if (var23) {
                  AIM.follow(aimPoint(var19, var24), var1.aimSpeed.get() * 2.2);
               } else {
                  AIM.look(aimPoint(var19, var24), var1.aimSpeed.get());
               }

               status = var23 ? "Smash" : "Falling on them";
               double var37 = Math.sqrt(var5.method_49271(var4));
               boolean var28 = var3.field_1351 < 0.0;
               if (var28 && fall >= 1.7 && var37 <= var11 && tick - smashAt >= 11 && clearTo(var4, var5)) {
                  boolean var38 = var3.field_1351 < -1.15 || track.speed() > 0.12;
                  int var39 = var10 && var37 <= axeReach() ? slamNext(reachTicks(var8, var6)) : (!var10 && !followingAxe() ? 0 : 1);
                  if (var39 == 3) {
                     status = "Holding off: their shield";
                     keys = NO_KEYS;
                  } else if (var39 != 0) {
                     act = x.l.SMASH;
                     actAxe = var39 == 2;
                     keys = NO_KEYS;
                  } else if (!(var37 <= 2.4) && !var38 && !shieldExpected() && laterSmash(var11, var6)) {
                     status = "Smash";
                     steer(1, false);
                  } else {
                     act = x.l.SMASH;
                     actAxe = false;
                     keys = NO_KEYS;
                  }
               } else {
                  class_243 var29 = arrival(var36);
                  double var30 = steer(var29, var36, var36 > 4);
                  if (var22) {
                     keys = new class_10185(keys.comp_3159(), keys.comp_3160(), keys.comp_3161(), keys.comp_3162(), false, true, false);
                  }

                  if (trace) {
                     devAir = String.format(
                        Locale.ROOT,
                        " tgt=(%.1f %.1f %.1f) goal=(%.1f %.1f) gap=%.1f ticks=%d miss=%.1f sword=%s",
                        target.method_23317(),
                        target.method_23318(),
                        target.method_23321(),
                        var29.field_1352,
                        var29.field_1350,
                        var37,
                        var36,
                        var30,
                        holdSword
                     );
                  }

                  boolean var32 = kit.inHotbar(g.a.SPEAR) && (var1.swap.enabled() || player.method_31548().method_67532() == kit.slot(g.a.SPEAR));
                  x.h var33 = null;
                  if (var1.lunge.enabled() && kit.lunge > 0 && var32 && var17 && var30 > 1.4 && var36 >= 7 && player.method_7344().method_7586() > 6) {
                     needLunge = true;
                     var33 = planChain(var36, var29);
                     if (var33 != null) {
                        AIM.look(var33.yaw(), var33.pitch(), var1.aimSpeed.get() * 2.2);
                        status = "Lunging at them";
                        if (canLunge(var1, 0) && AIM.error(player) < 6.0F) {
                           act = x.l.JAB;
                           note(
                              String.format(
                                 Locale.ROOT,
                                 "lunge %d of %d needed, pitch %.0f, %.1f short after them, ticks %d",
                                 chained + 1,
                                 chained + var33.needed(),
                                 var33.pitch(),
                                 var33.left(),
                                 var36
                              )
                           );
                        }

                        return;
                     }
                  }

                  boolean var34 = !canStillSmash(var11, var6) && var33 == null;
                  if (!var34 && (var17 || !var28)) {
                     if (var1.block.enabled() && var17 && var36 >= 9 && var30 <= 1.2 && act == x.l.NONE && raiseShield(var1)) {
                        status = "Falling with the shield up";
                     }
                  } else {
                     saveLanding(var0, var1, "Missed");
                  }
               }
            }
         }
      } else {
         enter(x.c.GROUND);
         ground(var0, var1);
      }
   }

   private static void holdFlight(b var0, int var1, double var2) {
      int var4 = player.method_31548().method_67532();
      int var5 = kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : -1;
      if (followingAxe()) {
         select(var5);
      } else {
         int var6 = kit.inHotbar(g.a.SPEAR) ? kit.slot(g.a.SPEAR) : -1;
         boolean var7 = var0.lunge.enabled() && kit.lunge > 0 && var6 != -1 && (needLunge || var2 > dev.uwuclient.h.h.reach(var1, false) + 1.5);
         if (!var0.swap.enabled()) {
            select(!var7 || var4 != var6 && !(var1 >= g.attackDelay(kit.stack(g.a.SPEAR)) + 3.0) ? var5 : var6);
         } else {
            int var8 = kit.swapSlot();
            int var9 = kit.inHotbar(g.a.SWORD) ? kit.slot(g.a.SWORD) : -1;
            if (!kit.inHotbar(g.a.SHIELD) || var4 != kit.slot(g.a.SHIELD) || !heldUse && var1 >= 12) {
               if (var7 || var9 == -1) {
                  holdSword = false;
               }

               select(holdSword ? var9 : (var8 != -1 ? var8 : (var9 != -1 ? var9 : var5)));
            }
         }
      }
   }

   private static void beginFall(b var0) {
      chained = 0;
      resetSlam();
      int var1 = target == null
         ? 0
         : dev.uwuclient.h.h.drop(
               dev.uwuclient.h.h.state(player.method_73189(), player.method_18798()),
               player.method_5751(),
               target.method_5829().field_1325 + 1.4,
               0,
               0.0F,
               0.0F,
               false
            )
            .ticks();
      holdSword = var0.swap.enabled() && kit.inHotbar(g.a.SWORD) && var1 >= 18 && !needLunge;
   }

   private static boolean laterSmash(double var0, double var2) {
      double[] var4 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());
      double var5 = player.method_5751();
      int var7 = 1;

      while (var7 <= 2) {
         dev.uwuclient.h.h.fall(var4, 0.0, 0.0);
         double[] var8 = (double[])var4.clone();
         dev.uwuclient.h.h.fall(var8, 0.0, 0.0);
         if (!(var4[1] <= var2 + 1.0) && !(var8[1] <= var2 + 0.05)) {
            class_243 var9 = new class_243(var4[0], var4[1] + var5, var4[2]);
            class_238 var10 = track.box(var7);
            if (!(Math.sqrt(var10.method_49271(var9)) > var0 - (var7 == 1 ? 0.6 : 0.3)) && !(var9.field_1351 <= var10.field_1322 + 0.4)) {
               var7++;
               continue;
            }

            return false;
         }

         return false;
      }

      return true;
   }

   private static void resetSlam() {
      slamAxes = 0;
      slamHeld = false;
      slamSure = false;
   }

   private static boolean followingAxe() {
      return slamAxes > 0 && tick - axeAt <= 3;
   }

   private static double axeReach() {
      return attackReach() - 0.05;
   }

   private static boolean slamShield(b var0) {
      return var0.stunSlam.enabled()
         && kit.inHotbar(g.a.AXE)
         && tick >= shieldDownUntil
         && target.method_6115()
         && target.method_6030().method_57826(class_9334.field_56396);
   }

   private static int slamNext(int var0) {
      clockUpkeep();
      double var1 = shieldSeenMs();
      double[] var3 = kSpan();
      double var4 = followingAxe() ? -(System.nanoTime() - slamAxeNanos) / 1000000.0 : Double.NEGATIVE_INFINITY;
      e var6 = e.plan(var0, 200.0 - var1 - roundTrip(), var3[0], var3[1], var4);
      slamSure = var6.sureAxe();
      slamHeld = var6.risk() > 0.25 && var0 <= 1 && (var6.risk() >= 0.75 || clutchLeft());
      if (trace) {
         note(
            String.format(
               Locale.ROOT,
               "slam plan: seen %.0f ms rtt %.0f room %d axes %d remaining %d risk %.2f hold %s",
               var1,
               roundTrip(),
               var0,
               slamAxes,
               var6.axes(),
               var6.risk(),
               slamHeld
            )
         );
      }

      if (!slamHeld) {
         return var6.axes() > 0 ? 2 : 1;
      } else {
         return slamSure && !followingAxe() ? 2 : 3;
      }
   }

   private static int reachTicks(double var0, double var2) {
      double[] var4 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());

      for (int var5 = 1; var5 < 6; var5++) {
         dev.uwuclient.h.h.fall(var4, 0.0, 0.0);
         class_243 var6 = new class_243(var4[0], var4[1] + player.method_5751(), var4[2]);
         class_238 var7 = track.box(var5);
         double var8 = Math.sqrt(var7.method_49271(var6));
         if (var4[1] <= var2 + 0.05 || var8 > var0 || var6.field_1351 <= var7.field_1322 + 0.4) {
            return var5;
         }

         if (var8 > axeReach()) {
            return var5 + 1;
         }
      }

      return 6;
   }

   private static double steer(int var0, boolean var1) {
      return steer(track.feet(var0), var0, var1);
   }

   private static double steer(class_243 var0, int var1, boolean var2) {
      float var3 = player.method_36454() * (float) (Math.PI / 180.0);
      double var4 = class_3532.method_15374(var3);
      double var6 = class_3532.method_15362(var3);
      boolean var8 = player.method_5624() && var2;
      int var9 = 0;
      int var10 = 0;
      double var11 = Double.MAX_VALUE;
      class_243 var13 = player.method_18798();

      for (int var14 = -1; var14 <= 1; var14++) {
         for (int var15 = -1; var15 <= 1; var15++) {
            if (var2 || var14 <= 0) {
               double var16 = Math.sqrt(var14 * var14 + var15 * var15);
               double var18 = (var14 > 0 && var8 ? 0.026F : 0.02F) * 0.98;
               double var20 = 0.0;
               double var22 = 0.0;
               if (var16 > 0.0) {
                  double var24 = var15 / var16 * var18;
                  double var26 = var14 / var16 * var18;
                  var20 = var24 * var6 - var26 * var4;
                  var22 = var26 * var6 + var24 * var4;
               }

               double[] var29 = dev.uwuclient.h.h.state(player.method_73189(), var13);

               for (int var25 = 0; var25 < var1; var25++) {
                  dev.uwuclient.h.h.fall(var29, var20, var22);
               }

               double var30 = Math.hypot(var29[0] - var0.field_1352, var29[2] - var0.field_1350) + (var16 > 0.0 ? 0.02 : 0.0);
               if (var30 < var11) {
                  var11 = var30;
                  var9 = var14;
                  var10 = var15;
               }
            }
         }
      }

      boolean var28 = var9 > 0 && var2;
      keys = new class_10185(var28, var9 < 0, var10 > 0, var10 < 0, false, false, var28 && player.method_5624());
      return var11;
   }

   private static boolean canStillSmash(double var0, double var2) {
      if (Math.sqrt(target.method_5829().method_49271(player.method_33571())) <= var0) {
         return true;
      } else {
         double[] var4 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());
         double var5 = player.method_5751();

         for (int var7 = 1; var7 <= 160; var7++) {
            dev.uwuclient.h.h.fall(var4, 0.0, 0.0);
            if (var4[1] <= var2) {
               return false;
            }

            class_238 var8 = track.box(var7);
            double var9 = dev.uwuclient.h.h.reach(var7, false);
            double var11 = Math.max(0.0, Math.max(var8.field_1323 - var4[0], var4[0] - var8.field_1320) - var9);
            double var13 = Math.max(0.0, Math.max(var8.field_1321 - var4[2], var4[2] - var8.field_1324) - var9);
            double var15 = var4[1] + var5;
            double var17 = var15 > var8.field_1325 ? var15 - var8.field_1325 : (var15 < var8.field_1322 ? var8.field_1322 - var15 : 0.0);
            if (var4[4] < 0.0 && var11 * var11 + var17 * var17 + var13 * var13 <= var0 * var0) {
               return true;
            }

            if (var15 < var8.field_1322 - 1.0 && var4[4] < 0.0) {
               return false;
            }
         }

         return false;
      }
   }

   private static double carried(int var0) {
      return var0 <= 0 ? 0.0 : (1.0 - Math.pow(0.91F, var0)) / 0.089999974F;
   }

   private static int lungesAfforded() {
      class_1702 var0 = player.method_7344();
      return class_3532.method_15340((int)Math.floor((var0.method_7586() - 6 + var0.method_7589()) / 3.0), 0, 8);
   }

   private static x.h planChain(int var0, class_243 var1) {
      class_243 var2 = player.method_73189();
      class_243 var3 = player.method_18798();
      int var4 = 1 + Math.min(3, latency());
      float var5 = player.method_7279();
      int var6 = Math.max(1, class_3532.method_15386(var5));
      int var7 = Math.max(0, var6 - Math.round(player.method_7261(0.0F) * var5));
      int var8 = var0 - var4 - var7;
      if (var8 < 2) {
         return null;
      } else {
         double var9 = var2.field_1352 + var3.field_1352 * carried(var0);
         double var11 = var2.field_1350 + var3.field_1350 * carried(var0);
         double var13 = var1.field_1352 - var9;
         double var15 = var1.field_1350 - var11;
         double var17 = Math.hypot(var13, var15);
         if (var17 < 1.0) {
            return null;
         } else {
            int var19 = lungesAfforded();
            if (var19 <= 0) {
               return null;
            } else {
               float var20 = (float)(class_3532.method_15349(var15, var13) * 180.0F / (float)Math.PI) - 90.0F;
               double var21 = 0.458 * kit.lunge;
               double var23 = var21 * carried(var8);
               if (var17 <= var23) {
                  boolean var29 = player.method_23318() - target.method_23318() > 12.0 || shieldExpected() || r.shielded(player, target, 10);
                  if (!(var17 < 2.5) || var29 && player.method_7344().method_7586() > 9) {
                     float var31 = (float)Math.min(84.0, Math.toDegrees(Math.acos(class_3532.method_15350(var17 / var23, 0.0, 1.0))));
                     return new x.h(var20, var31, 1, 0.0);
                  } else {
                     return null;
                  }
               } else {
                  int var25 = 1;
                  double var26 = var17 - var23;

                  for (int var28 = var8 - var6; var26 > 0.0 && var28 >= 2 && var25 < var19; var28 -= var6) {
                     var26 -= var21 * carried(var28);
                     var25++;
                  }

                  var26 = Math.max(0.0, var26);
                  return var26 > 4.0 && var0 < 10 ? null : new x.h(var20, 0.0F, var25, var26);
               }
            }
         }
      }
   }

   private static class_243 arrival(int var0) {
      class_243 var1 = fleePearl();
      if (var1 != null) {
         return var1;
      } else {
         class_243 var2 = target.method_73189();
         double var3 = track.vx();
         double var5 = track.vz();
         if (!(Math.hypot(var3, var5) < 0.06) && var0 > 1) {
            class_243 var7 = player.method_73189();
            double var8 = (var3 * (var2.field_1352 - var7.field_1352) + var5 * (var2.field_1350 - var7.field_1350)) / Math.max(0.5, horizontal(var7, var2));
            double var10 = Math.min(var0, 45) * (var8 > 0.05 ? 1.12 : 1.0);
            if (target.field_6235 > 0) {
               var10 = slide(var0);
            }

            class_243 var12 = new class_243(var2.field_1352 + var3 * var10, var2.field_1351, var2.field_1350 + var5 * var10);
            class_243 var13 = var2.method_1031(0.0, 0.6, 0.0);
            class_3965 var14 = level.method_17742(new class_3959(var13, var12.method_1031(0.0, 0.6, 0.0), class_3960.field_17558, class_242.field_1348, player));
            if (var14.method_17783() != class_240.field_1333) {
               class_243 var15 = var14.method_17784().method_1020(var13);
               double var16 = var15.method_37267();
               var12 = var16 < 0.6 ? var2 : var2.method_1031(var15.field_1352 * (var16 - 0.5) / var16, 0.0, var15.field_1350 * (var16 - 0.5) / var16);
            }

            for (double var19 = 1.0; var19 > 0.05; var19 -= 0.15) {
               class_243 var17 = var2.method_35590(var12, var19);
               class_243 var18 = var17.method_1031(0.0, 1.0, 0.0);
               if (level.method_17742(new class_3959(var18, var18.method_1031(0.0, -7.0, 0.0), class_3960.field_17558, class_242.field_1347, player))
                     .method_17783()
                  != class_240.field_1333) {
                  return var17;
               }
            }

            return var2;
         } else {
            return track.feet(var0);
         }
      }
   }

   private static double slide(int var0) {
      int var1 = target.method_24828()
         ? 0
         : dev.uwuclient.h.h.ticksToFloor(target.method_23318(), track.feet(1).field_1351 - target.method_23318(), track.groundY());
      double var2 = 0.0;
      double var4 = 1.0;

      for (int var6 = 0; var6 < Math.min(var0, 60); var6++) {
         var4 *= var6 < var1 ? 0.91 : 0.546;
         var2 += var4;
      }

      return var2;
   }

   private static class_243 fleePearl() {
      if (fleeAt == tick) {
         return fleeGoal;
      } else {
         fleeAt = tick;
         fleeGoal = null;

         for (class_1297 var1 : level.method_18112()) {
            if (var1 instanceof class_1684 var2 && !var2.method_31481() && var2.method_24921() == target) {
               class_243 var3 = var2.method_73189();
               class_243 var4 = var2.method_18798();

               for (int var5 = 0; var5 < 120; var5++) {
                  var4 = var4.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
                  class_243 var6 = var3.method_1019(var4);
                  class_3965 var7 = level.method_17742(new class_3959(var3, var6, class_3960.field_17558, class_242.field_1348, player));
                  if (var7.method_17783() != class_240.field_1333) {
                     fleeGoal = var7.method_17784();
                     return fleeGoal;
                  }

                  var3 = var6;
               }
               break;
            }
         }

         return fleeGoal;
      }
   }

   private static void saveLanding(class_310 var0, b var1, String var2) {
      double var3 = p.floor(level, player.method_73189(), player);
      double var5 = player.method_18798().field_1351;
      if (target != null) {
         steer(Math.max(1, dev.uwuclient.h.h.ticksToFloor(player.method_23318(), var5, var3)), true);
      }

      if (var1.clutch.enabled() && danger(var3) && !(var5 >= 0.0)) {
         status = "Saving the landing";
         AIM.pitch(89.5F, var1.aimSpeed.get() * 2.2);
         if (kit.ready(g.a.WIND)
            && kit.usable(g.a.WIND)
            && player.method_36455() > 78.0F
            && tick - clutchAt > 10
            && windClutchNow(player.method_23318(), var5, player.method_5751(), var3)) {
            act = x.l.USE;
            actSlot = kit.slot(g.a.WIND);
            devLast = "clutch: " + var2;
         }
      }
   }

   private static boolean danger(double var0) {
      if (player.method_6059(class_1294.field_5906)) {
         return false;
      } else {
         class_2338 var2 = class_2338.method_49637(player.method_23317(), var0 - 0.01, player.method_23321());
         if (!level.method_8316(var2.method_10084()).method_15767(class_3486.field_15517) && !level.method_8316(var2).method_15767(class_3486.field_15517)) {
            double var3 = fall + Math.max(0.0, player.method_23318() - var0);
            if (!Double.isNaN(impulseY)) {
               var3 = Math.min(var3, Math.max(0.0, impulseY - var0));
            }

            double var5 = player.method_45325(class_5134.field_49079);
            double var7 = player.method_45325(class_5134.field_49077);
            return Math.floor((var3 - var5) * var7) > 1.0;
         } else {
            return false;
         }
      }
   }

   private static boolean windClutchNow(double var0, double var2, double var4, double var6) {
      return clutchCode(var0, var2, var4, var6) != 0;
   }

   private static int clutchCode(double var0, double var2, double var4, double var6) {
      double var8 = var0 + var4;
      double var10 = -1.5 + var2;
      int var12 = Math.max(0, Math.round(latency() / 2.0F));
      double[] var13 = new double[21];
      var13[0] = var0;
      double var14 = var0;
      double var16 = var2;

      for (int var18 = 1; var18 <= 20; var18++) {
         var8 += var10;
         var14 += var16;
         var13[var18] = var14;
         var16 = (var16 - 0.08) * 0.98F;
         if (var14 <= var6) {
            return -1;
         }

         if (var8 <= var6) {
            double var19 = var13[Math.max(0, var18 - var12)] - var6;
            return !(var19 <= 2.0) && !(var14 + var16 - var6 <= 0.8) ? 0 : 1;
         }
      }

      return 0;
   }

   private static int[] clutchWindow(double var0) {
      double var2 = player.method_23318();
      double var4 = player.method_18798().field_1351;
      double var6 = player.method_5751();
      int var8 = -1;
      int var9 = -1;

      for (int var10 = 0; var10 <= 30 && var2 > var0; var10++) {
         int var11 = clutchCode(var2, var4, var6, var0);
         if (var11 == 1) {
            if (var8 < 0) {
               var8 = var10;
            }

            var9 = var10;
         } else if (var11 < 0) {
            break;
         }

         var2 += var4;
         var4 = (var4 - 0.08) * 0.98F;
      }

      return var8 < 0 ? null : new int[]{var8, var9};
   }

   private static boolean clutchLeft() {
      double var0 = p.floor(level, player.method_73189(), player);
      if (!danger(var0)) {
         return true;
      } else if (module().clutch.enabled() && kit.ready(g.a.WIND)) {
         int[] var2 = clutchWindow(var0);
         return var2 != null && var2[1] - turnTicks() >= 0;
      } else {
         return false;
      }
   }

   private static int turnTicks() {
      float var0 = player.method_36455();
      return var0 >= 78.0F ? 0 : (var0 >= 45.0F ? 1 : (var0 >= 0.0F ? 2 : 3));
   }

   private static int smashIn(double var0, double var2) {
      if (target != null && tick - smashAt >= 11) {
         double[] var4 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());
         double var5 = player.method_5751();
         double var7 = fall;

         for (int var9 = 0; var9 <= 30; var9++) {
            if (var9 > 0) {
               double var10 = var4[1];
               dev.uwuclient.h.h.fall(var4, 0.0, 0.0);
               var7 += Math.max(0.0, var10 - var4[1]);
            }

            if (var4[1] <= var2 + 0.05) {
               return -1;
            }

            class_238 var21 = track.box(var9);
            double var11 = var9 == 0 ? 0.0 : dev.uwuclient.h.h.reach(var9, false);
            double var13 = Math.max(0.0, Math.max(var21.field_1323 - var4[0], var4[0] - var21.field_1320) - var11);
            double var15 = Math.max(0.0, Math.max(var21.field_1321 - var4[2], var4[2] - var21.field_1324) - var11);
            double var17 = var4[1] + var5;
            double var19 = var17 > var21.field_1325 ? var17 - var21.field_1325 : (var17 < var21.field_1322 ? var21.field_1322 - var17 : 0.0);
            if (var4[4] < 0.0 && var7 >= 1.7 && var13 * var13 + var19 * var19 + var15 * var15 <= var0 * var0 && var17 > var21.field_1322 + 0.4) {
               return var9;
            }

            if (var17 < var21.field_1322 - 1.0 && var4[4] < 0.0) {
               return -1;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private static boolean landingDue(b var0) {
      if (var0.clutch.enabled() && !player.method_24828() && !player.method_5799() && !(player.method_18798().field_1351 >= -0.08) && kit.ready(g.a.WIND)) {
         double var1 = p.floor(level, player.method_73189(), player);
         if (!danger(var1)) {
            return false;
         } else {
            int[] var3 = clutchWindow(var1);
            if (var3 == null) {
               return false;
            } else {
               int var4 = slamHeld && slamShield(var0) && !followingAxe() ? -1 : smashIn(smashReach(var0) - 0.12, var1);
               boolean var5 = r.shielded(player, target, 10) && (!var0.stunSlam.enabled() || !kit.inHotbar(g.a.AXE));
               return var4 >= 0 && !var5 ? false : var3[0] - turnTicks() <= 1;
            }
         }
      } else {
         return false;
      }
   }

   private static int threat() {
      int var0 = threatNow();
      if (var0 >= 0) {
         threatSeenAt = tick;
         return var0;
      } else {
         return target != null
               && !target.method_24828()
               && tick - threatSeenAt <= 6
               && target.method_23318() - player.method_23318() >= 1.5
               && horizontal(target.method_73189(), player.method_73189()) <= 8.0
            ? 0
            : -1;
      }
   }

   private static int threatNow() {
      if (target != null && !target.method_24828()) {
         double var0 = target.method_23318() - player.method_23318();
         double var2 = Math.sqrt(player.method_5829().method_49271(target.method_33571()));
         double var4 = player.method_24828() ? 1.5 : 0.4;
         if (!(var2 <= 6.5) || !(var0 >= var4) && (!(targetFall >= 1.3) || !(var0 >= -1.0))) {
            if (var0 < 1.5) {
               return -1;
            } else {
               int var6 = dev.uwuclient.h.h.ticksToFloor(target.method_23318(), targetVy, player.method_23318() + 3.0);
               if (var6 > 27) {
                  return -1;
               } else {
                  var6 = Math.max(1, var6 - 3);
                  class_243 var7 = track.feet(var6);
                  return horizontal(var7, player.method_73189()) <= 6.0 ? var6 : -1;
               }
            }
         } else {
            return 0;
         }
      } else {
         return -1;
      }
   }

   private static int diveEta() {
      int var0 = threat();
      if (var0 >= 0 && target != null && !target.method_24828() && !(targetVy <= 0.05)) {
         int var1 = dev.uwuclient.h.h.ticksToFloor(target.method_23318(), targetVy, player.method_23318() + 3.0) - 3;
         return var1 > var0 && var1 <= 60 ? var1 : var0;
      } else {
         return var0;
      }
   }

   private static class_243 blowFrom() {
      class_243 var0 = player.method_73189();
      class_243 var1 = target.method_73189();
      return var1.field_1351 - var0.field_1351 <= 2.0
         ? var1
         : track.feet(class_3532.method_15340(dev.uwuclient.h.h.ticksToFloor(var1.field_1351, targetVy, var0.field_1351 + 2.0), 0, 3));
   }

   private static boolean raiseShield(b var0) {
      if (kit.ready(g.a.SHIELD) && kit.usable(g.a.SHIELD)) {
         int var1 = kit.slot(g.a.SHIELD);
         if (var1 == 40) {
            int var2 = kit.inHotbar(g.a.SWORD)
               ? kit.slot(g.a.SWORD)
               : (kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : (kit.inHotbar(g.a.AXE) ? kit.slot(g.a.AXE) : -1));
            if (var2 == -1) {
               return false;
            }

            select(var2);
            holdSword = var2 == kit.slot(g.a.SWORD);
         } else {
            select(var1);
         }

         class_243 var13 = player.method_73189();
         class_243 var3 = blowFrom();
         double var4 = var3.field_1352 - var13.field_1352;
         double var6 = var3.field_1350 - var13.field_1350;
         double var8 = Math.hypot(var4, var6);
         float var10 = var8 < 0.35 ? player.method_36454() : (float)(Math.toDegrees(Math.atan2(var6, var4)) - 90.0);
         float var11 = (float)class_3532.method_15350(
            -Math.toDegrees(Math.atan2(target.method_23320() - player.method_23320(), Math.max(var8, 0.5))), -50.0, 40.0
         );
         AIM.look(var10, var11, var0.aimSpeed.get() * 2.2);
         keys = NO_KEYS;
         if (player.method_24828() && var8 < 2.6 && Math.abs(class_3532.method_15393(var10 - player.method_36454())) < 60.0F) {
            class_243 var12 = new class_243(
               class_3532.method_15374(player.method_36454() * (float) (Math.PI / 180.0)),
               0.0,
               -class_3532.method_15362(player.method_36454() * (float) (Math.PI / 180.0))
            );
            if (groundAhead(var13, var12, 1.2) && groundAhead(var13, var12, 3.5)) {
               keys = new class_10185(false, true, false, false, false, false, false);
            }
         }

         if (!heldUse) {
            devBlocks++;
         }

         shieldAt = tick;
         holdUse = true;
         return true;
      } else {
         return false;
      }
   }

   private static int blockLead() {
      return 1 + 2 * latency();
   }

   private static boolean shieldExpected() {
      if (tick < shieldDownUntil) {
         return false;
      } else {
         boolean var0 = target.method_6079().method_57826(class_9334.field_56396)
            || target.method_6047().method_57826(class_9334.field_56396) && !target.method_6047().method_31573(class_3489.field_42611);
         return var0 && (target.method_6115() || tick - lastBlockAt <= 240);
      }
   }

   private static boolean defend(class_310 var0, b var1, int var2) {
      double var3 = var1.aimSpeed.get() * 2.2;
      class_243 var5 = player.method_73189();
      int var6 = diveEta();
      if (var6 > 30 && var2 > 0 && tick >= evadeUntil) {
         return false;
      } else {
         boolean var7 = dodgeDive(var1, var2);
         int var8 = 8 + 2 * latency();
         if (!var7 && var2 > var8 && tick - shieldAt > 14 && player.method_24828() && kit.ready(g.a.SHIELD) && kit.usable(g.a.SHIELD)) {
            class_243 var9 = blowFrom();
            double var10 = var9.field_1352 - var5.field_1352;
            double var12 = var9.field_1350 - var5.field_1350;
            double var14 = Math.hypot(var10, var12);
            if (var14 >= 3.0 && var2 > 24) {
               return false;
            }

            if (var14 < 3.0) {
               float var16 = var14 < 0.35 ? player.method_36454() : (float)(Math.toDegrees(Math.atan2(var12, var10)) - 90.0);
               AIM.look(var16, -20.0F, var3);
               class_243 var17 = new class_243(
                  class_3532.method_15374(player.method_36454() * (float) (Math.PI / 180.0)),
                  0.0,
                  -class_3532.method_15362(player.method_36454() * (float) (Math.PI / 180.0))
               );
               boolean var18 = Math.abs(class_3532.method_15393(var16 - player.method_36454())) < 60.0F;
               keys = var18 && groundAhead(var5, var17, 1.2) && groundAhead(var5, var17, 3.5)
                  ? new class_10185(false, true, false, false, false, false, false)
                  : NO_KEYS;
               if (kit.inHotbar(g.a.SHIELD)) {
                  select(kit.slot(g.a.SHIELD));
               } else {
                  holdGround(var1);
               }

               status = "Stepping back from under them";
               return true;
            }
         }

         if (!var7 && raiseShield(var1)) {
            status = player.method_6039() ? "Blocking" : "Raising the shield";
            return true;
         } else if (var7 || var2 != 0 && var2 <= 16) {
            class_243 var19 = var2 > 0 ? track.feet(var2) : target.method_73189();
            class_243 var20 = new class_243(var5.field_1352 - var19.field_1352, 0.0, var5.field_1350 - var19.field_1350);
            if (var20.method_1027() < 0.09) {
               float var11 = player.method_36454() * (float) (Math.PI / 180.0);
               var20 = new class_243(-class_3532.method_15374(var11), 0.0, class_3532.method_15362(var11));
            }

            var20 = var20.method_1029();
            if (track.speed() > 0.35) {
               class_243 var22 = new class_243(-track.vz(), 0.0, track.vx()).method_1029();
               if (var22.method_1026(var20) < 0.0) {
                  var22 = var22.method_1021(-1.0);
               }

               var20 = var20.method_1021(0.4).method_1019(var22).method_1029();
               var19 = var5.method_1020(var20);
            }

            boolean var23 = var7 && tick < evadeUntil && evadeHeading != null;
            class_243 var24 = var23 ? dashWay(evadeHeading) : dodgeHeading(var19, true);
            class_243 var13 = var24 != null ? var24 : escape(var20, 3.0);
            if (var7 && var13 != null) {
               evadeHeading = var13;
               if (!var23) {
                  evadeUntil = tick + 12;
               }
            }

            if (var13 != null) {
               float var25 = (float)(Math.toDegrees(Math.atan2(var13.field_1350, var13.field_1352)) - 90.0);
               AIM.look(var25, 5.0F, var3);
               status = var7 ? "Lunging away from them" : "Getting out from under them";
               holdCharged(var1);
               boolean var15 = AIM.error(player) < 40.0F;
               keys = new class_10185(var15, false, false, false, var15 && player.method_24828() && var24 != null, false, var15 && var24 != null);
               if (canLunge(var1, 0) && AIM.error(player) < 15.0F && var6 <= 8 && (!player.method_24828() || var6 <= 3) && var24 != null) {
                  act = x.l.JAB;
                  note("lunge away, their dive in " + var6);
               }

               return true;
            } else if (raiseShield(var1)) {
               status = "Blocking";
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private static boolean shouldEat(b var0) {
      if (tick >= eatUntil && player.method_24828()) {
         float var1 = player.method_6032();
         double var2 = horizontal(player.method_73189(), target.method_73189());
         if (var0.eat.enabled() && kit.ready(g.a.GAPPLE) && Float.isFinite(var1)) {
            boolean var4 = var1 <= var0.eatAt.get() * 2.0 && !player.method_6059(class_1294.field_5924);
            if (var4 && (var2 > 3.5 || var1 <= 6.0F)) {
               eatRole = g.a.GAPPLE;
               return true;
            }
         }

         int var8 = player.method_7344().method_7586();
         g.a var5 = meal();
         int var6 = diveEta();
         boolean var7 = (var6 < 0 || var6 > 36) && reachIn() > (var8 <= 6 ? 24 : 34);
         if (!var0.food.enabled() || var5 == null || !var7 || var8 > 12 && (var8 > 15 || !(var2 > 6.0))) {
            return false;
         } else {
            eatRole = var5;
            return true;
         }
      } else {
         return false;
      }
   }

   private static int reachIn() {
      double var0 = horizontal(player.method_73189(), target.method_73189()) - 3.2;
      if (var0 <= 0.0) {
         return 0;
      } else {
         class_243 var2 = new class_243(player.method_23317() - target.method_23317(), 0.0, player.method_23321() - target.method_23321());
         double var3 = var2.method_1033();
         double var5 = var3 < 1.0E-4 ? 0.0 : (track.vx() * var2.field_1352 + track.vz() * var2.field_1350) / var3;
         return (int)Math.ceil(var0 / Math.max(0.3, var5));
      }
   }

   private static g.a meal() {
      int var0 = player.method_7344().method_7586();
      return kit.ready(g.a.FOOD)
         ? g.a.FOOD
         : (!kit.ready(g.a.GAPPLE) || kit.count(g.a.GAPPLE) <= 8 && (var0 > 6 || kit.count(g.a.GAPPLE) < 2) ? null : g.a.GAPPLE);
   }

   private static boolean rest(class_310 var0, b var1) {
      int var2 = player.method_7344().method_7586();
      g.a var3 = meal();
      if (var1.food.enabled() && live && var3 != null) {
         if (!resting) {
            if (var2 > 10) {
               return false;
            }

            resting = true;
            restSince = tick;
            restPearlAt = -1;
            restPearls = 0;
            restAim = null;
            restAimAt = -1000;
            note(String.format(Locale.ROOT, "breather: hunger %d, %.1f from them", var2, horizontal(player.method_73189(), target.method_73189())));
         }

         float var4 = player.method_7344().method_7589();
         if (var2 < 17 && (var2 < 14 || !(var4 >= 6.0F)) && tick - restSince <= 400) {
            double var5 = horizontal(player.method_73189(), target.method_73189());
            boolean var7 = var5 >= 16.0 || tick - restLandedAt < 40 && var5 >= 10.0 || reachIn() > 34;
            int var8 = diveEta();
            if (var7 && (var8 < 0 || var8 > 20) && player.method_24828()) {
               eatRole = var3;
               eatUntil = 0;
               enter(x.c.EAT);
               eat(var0, var1);
               return true;
            } else if (restPearlAt >= 0 && pearlThrownAt == restPearlAt && pearlPending && tick - pearlThrownAt < 120) {
               status = "Pearling away to eat";
               AIM.look(body(target), var1.aimSpeed.get());
               keys = new class_10185(false, var5 < 6.0, false, false, false, false, false);
               return true;
            } else if (getawayThrow(var1)) {
               return true;
            } else {
               if (var2 > 6 && (var5 > 6.0 || !target.method_24828())) {
                  class_243 var9 = new class_243(player.method_23317() - target.method_23317(), 0.0, player.method_23321() - target.method_23321());
                  var9 = var9.method_1027() < 1.0E-4 ? new class_243(1.0, 0.0, 0.0) : var9.method_1029();
                  class_243 var10 = escape(var9, 4.0);
                  if (var10 != null) {
                     status = "Getting away to eat";
                     AIM.look(player.method_33571().method_1019(var10.method_1021(10.0)), var1.aimSpeed.get());
                     boolean var11 = AIM.error(player) < 25.0F;
                     keys = new class_10185(var11, false, false, false, var11 && player.method_24828() && player.field_5976, false, var11);
                     return true;
                  }
               }

               return false;
            }
         } else {
            resting = false;
            note(String.format(Locale.ROOT, "breather over: hunger %d, saturation %.1f, %d ticks", var2, var4, tick - restSince));
            return false;
         }
      } else {
         resting = false;
         return false;
      }
   }

   private static boolean getawayThrow(b var0) {
      if ((restPearlAt < 0 || restPearls < 2 && tick - restPearlAt > 80)
         && kit.ready(g.a.PEARL)
         && tick >= pearlRetryAt
         && !(player.method_6032() + player.method_6067() <= 8.0F)
         && !player.method_5799()
         && !player.method_6101()) {
         if (restAim != null && Double.isNaN(getawayLanding(restAim))) {
            restAim = null;
            restAimAt = -1000;
         }

         if (restAim == null && tick - restAimAt >= 5) {
            restAimAt = tick;
            restAim = getawayPearl();
         }

         if (restAim == null) {
            return false;
         } else {
            status = "Pearling away to eat";
            class_243 var1 = player.method_33571();
            AIM.look(var1.method_1019(restAim.method_1021(12.0)), var0.aimSpeed.get() * 2.2);
            keys = NO_KEYS;
            class_243 var2 = player.method_5828(1.0F);
            if (kit.usable(g.a.PEARL)
               && Math.toDegrees(Math.acos(class_3532.method_15350(var2.method_1026(restAim), -1.0, 1.0))) < 1.0
               && !Double.isNaN(getawayLanding(var2))) {
               act = x.l.USE;
               actSlot = kit.slot(g.a.PEARL);
               restPearlAt = tick;
               restPearls++;
               note(
                  String.format(
                     Locale.ROOT, "getaway pearl thrown (%s), lands %.1f from them", player.method_24828() ? "standing" : "in the air", getawayLanding(var2)
                  )
               );
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean airRest(b var0) {
      if (var0.food.enabled() && live && meal() != null && !player.method_24828() && !player.method_5799()) {
         boolean var1 = tick - bounceAt <= 30;
         int var2 = player.method_7344().method_7586();
         if (!resting || var2 < 17 && (var2 < 14 || !(player.method_7344().method_7589() >= 6.0F)) && tick - restSince <= 400) {
            if (!resting || var1 || kit.windBurst > 0 || restPearlAt >= 0 && pearlThrownAt == restPearlAt && pearlPending) {
               if (!resting) {
                  if (var2 > 10 || !var1) {
                     return false;
                  }

                  resting = true;
                  restSince = tick;
                  restPearlAt = -1;
                  restPearls = 0;
                  restAim = null;
                  restAimAt = -1000;
                  note(
                     String.format(
                        Locale.ROOT,
                        "breather from a Wind Burst bounce (level %d on the mace): hunger %d, %.1f from them",
                        kit.windBurst,
                        var2,
                        horizontal(player.method_73189(), target.method_73189())
                     )
                  );
               }

               if (restPearlAt >= 0 && pearlThrownAt == restPearlAt && pearlPending && tick - pearlThrownAt < 120) {
                  status = "Pearling away to eat";
                  AIM.look(body(target), var0.aimSpeed.get());
                  keys = NO_KEYS;
                  return true;
               } else if (getawayThrow(var0)) {
                  return true;
               } else {
                  status = "Coming down to eat";
                  class_243 var3 = new class_243(player.method_23317() - target.method_23317(), 0.0, player.method_23321() - target.method_23321());
                  var3 = var3.method_1027() < 1.0E-4 ? new class_243(1.0, 0.0, 0.0) : var3.method_1029();
                  AIM.look(player.method_33571().method_1019(var3.method_1021(10.0)).method_1031(0.0, -3.0, 0.0), var0.aimSpeed.get());
                  keys = new class_10185(AIM.error(player) < 30.0F, false, false, false, false, false, true);
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static class_243 getawayPearl() {
      class_243 var0 = target.method_73189();
      double var1 = Math.toDegrees(Math.atan2(-(player.method_23317() - var0.field_1352), player.method_23321() - var0.field_1350));
      class_243 var3 = null;
      double var4 = -Double.MAX_VALUE;

      for (double var9 : new double[]{0.0, 20.0, -20.0, 40.0, -40.0, 65.0, -65.0, 90.0, -90.0}) {
         for (double var11 = -40.0; var11 <= 5.0; var11 += 5.0) {
            class_243 var13 = class_243.method_1030((float)var11, (float)(var1 + var9));
            double var14 = getawayLanding(var13);
            if (!Double.isNaN(var14)) {
               double var16 = Math.min(var14, 32.0) - 0.04 * Math.abs(var9) - 0.02 * Math.abs(var11 + 20.0);
               if (var16 > var4) {
                  var4 = var16;
                  var3 = var13;
               }
            }
         }
      }

      return var3;
   }

   private static double getawayLanding(class_243 var0) {
      class_243 var1 = new class_243(player.method_23317(), player.method_23320() - 0.1, player.method_23321());
      class_243 var2 = var0.method_1021(1.5).method_1019(inherited());
      double var3 = player.method_24828() ? player.method_23318() : p.floor(level, player.method_73189(), player);
      class_3965 var5 = null;

      for (int var6 = 0; var6 < 120 && var5 == null && var1.field_1351 > var3 - 8.0; var6++) {
         class_243 var7 = var1.method_1019(var2);
         class_3965 var8 = level.method_17742(new class_3959(var1, var7, class_3960.field_17558, class_242.field_1347, player));
         if (var8.method_17783() != class_240.field_1333) {
            var5 = var8;
         }

         var1 = var7;
         var2 = var2.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
      }

      if (var5 != null && var5.method_17780() == class_2350.field_11036) {
         class_2680 var16 = level.method_8320(var5.method_17777());
         if (var16.method_26227().method_15769()
            && !var16.method_27852(class_2246.field_10092)
            && !var16.method_27852(class_2246.field_10029)
            && !var16.method_27852(class_2246.field_17350)
            && !var16.method_27852(class_2246.field_23860)
            && !var16.method_27852(class_2246.field_27879)) {
            class_243 var17 = var5.method_17784();
            class_238 var18 = player.method_5829().method_997(var17.method_1020(player.method_73189()));
            if (level.method_8587(player, var18) && level.method_8316(class_2338.method_49638(var17.method_1031(0.0, 0.2, 0.0))).method_15769()) {
               double var9 = horizontal(var17, target.method_73189());
               if (!(var9 < 18.0) && !(var9 > 45.0) && !(var3 - var17.field_1351 > 6.0) && !(var17.field_1351 - var3 > 12.0)) {
                  for (double[] var14 : new double[][]{{1.5, 0.0}, {-1.5, 0.0}, {0.0, 1.5}, {0.0, -1.5}}) {
                     class_243 var15 = var17.method_1031(var14[0], 0.6, var14[1]);
                     if (level.method_17742(new class_3959(var15, var15.method_1031(0.0, -2.5, 0.0), class_3960.field_17558, class_242.field_1348, player))
                           .method_17783()
                        == class_240.field_1333) {
                        return Double.NaN;
                     }
                  }

                  return var9;
               } else {
                  return Double.NaN;
               }
            } else {
               return Double.NaN;
            }
         } else {
            return Double.NaN;
         }
      } else {
         return Double.NaN;
      }
   }

   private static boolean buff(class_310 var0, b var1) {
      if (var1.potions.enabled() && live && player.method_24828() && tick - buffAt >= 30) {
         g.a var2 = !player.method_6059(class_1294.field_5910) && kit.ready(g.a.STRENGTH)
            ? g.a.STRENGTH
            : (!player.method_6059(class_1294.field_5904) && kit.ready(g.a.SPEED) ? g.a.SPEED : null);
         if (var2 != null && !(horizontal(player.method_73189(), target.method_73189()) < 9.0) && target.method_24828()) {
            status = "Throwing a potion";
            AIM.pitch(89.5F, var1.aimSpeed.get() * 2.2);
            if (player.method_36455() > 80.0F) {
               act = x.l.USE;
               actSlot = kit.slot(var2);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void eat(class_310 var0, b var1) {
      int var2 = var1.block.enabled() ? diveEta() : -1;
      int var3 = player.method_6115() ? player.method_6014() : 32;
      if (kit.ready(eatRole)
         && stateTicks <= 60
         && (player.method_24828() || stateTicks <= 3 || player.method_6115())
         && (eatRole == g.a.GAPPLE || var2 < 0 || var2 > var3 + 4)
         && (var2 < 0 || var2 > 10 || !slammer(var1) && (!kit.ready(g.a.SHIELD) || !kit.usable(g.a.SHIELD)))) {
         if (eatStarted && !player.method_6115()) {
            devEats++;
            eatUntil = tick + 60;
            enter(x.c.GROUND);
         } else {
            int var4 = kit.slot(eatRole);
            if (var4 == 40) {
               select(kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : -1);
            } else {
               select(var4);
            }

            holdUse = true;
            if (player.method_6115()) {
               eatStarted = true;
            }

            status = eatRole == g.a.GAPPLE ? "Eating a golden apple" : "Eating";
            AIM.look(body(target), var1.aimSpeed.get());
            class_243 var5 = player.method_73189();
            class_243 var6 = new class_243(var5.field_1352 - target.method_23317(), 0.0, var5.field_1350 - target.method_23321());
            boolean var7 = var6.method_1027() > 1.0E-4 && groundAhead(var5, var6.method_1029(), 1.3);
            boolean var8 = AIM.error(player) < 45.0F;
            keys = new class_10185(false, var7 && var8, false, false, false, false, false);
         }
      } else {
         eatUntil = tick + 40;
         enter(x.c.GROUND);
      }
   }

   private static boolean upkeep(class_310 var0, b var1) {
      if (player.method_24828() && tick >= swapUntil) {
         int var2 = -1;
         int var3 = 0;
         class_1799 var4 = player.method_6079();
         boolean var5 = var4.method_57826(class_9334.field_54274);
         boolean var6 = var4.method_57826(class_9334.field_56396);
         boolean var7 = false;
         if (!var1.totem.enabled() || var5 || !kit.has(g.a.TOTEM) || kit.slot(g.a.TOTEM) == 40 || var6 && !(player.method_6032() <= 10.0F)) {
            if (var1.block.enabled() && var4.method_7960() && kit.has(g.a.SHIELD) && kit.slot(g.a.SHIELD) != 40) {
               var2 = kit.slot(g.a.SHIELD);
               var3 = 40;
               status = "Shield into the off hand";
            } else if (var1.inventory.enabled()) {
               boolean var8 = target == null || horizontal(player.method_73189(), target.method_73189()) > 9.0;

               for (g.a var12 : new g.a[]{
                  g.a.MACE, g.a.SPEAR, g.a.WIND, g.a.PEARL, g.a.AXE, g.a.GAPPLE, g.a.SHIELD, g.a.FOOD, g.a.SWORD, g.a.STRENGTH, g.a.SPEED
               }) {
                  int var13 = kit.slot(var12);
                  if ((var12 != g.a.STRENGTH || var1.potions.enabled() && !player.method_6059(class_1294.field_5910) && var8 && live)
                     && (var12 != g.a.SPEED || var1.potions.enabled() && !player.method_6059(class_1294.field_5904) && var8 && live)
                     && var13 >= 9
                     && var13 != 40) {
                     boolean var14 = var12 != g.a.SHIELD && var12 != g.a.FOOD && var12 != g.a.SWORD;
                     int var15 = freeHotbar(var14);
                     if (var15 != -1) {
                        var2 = var13;
                        var3 = var15;
                        var7 = var12 == g.a.MACE || var12 == g.a.WIND;
                        status = "Refilling the hotbar";
                        break;
                     }
                  }
               }
            }
         } else {
            var2 = kit.slot(g.a.TOTEM);
            var3 = 40;
            var7 = true;
            status = "Totem into the off hand";
         }

         if (var2 == -1) {
            return false;
         } else if (!var7 && target != null && horizontal(player.method_73189(), target.method_73189()) < 4.0) {
            return false;
         } else {
            keys = NO_KEYS;
            if (target != null) {
               AIM.look(body(target), var1.aimSpeed.get());
            }

            act = x.l.SWAP;
            actSlot = var2;
            actButton = var3;
            return true;
         }
      } else {
         return false;
      }
   }

   private static int freeHotbar(boolean var0) {
      class_1661 var1 = player.method_31548();

      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.method_5438(var2).method_7960()) {
            return var2;
         }
      }

      if (!var0) {
         return -1;
      } else {
         for (int var8 = 8; var8 >= 0; var8--) {
            boolean var3 = false;

            for (g.a var7 : (g.a[])((g.a[])EnumValues.values(g.a.class))) {
               var3 |= kit.slot(var7) == var8;
            }

            if (!var3 && var8 != var1.method_67532()) {
               return var8;
            }
         }

         for (g.a var12 : new g.a[]{g.a.FOOD, g.a.SWORD, g.a.SHIELD}) {
            if (kit.inHotbar(var12) && kit.slot(var12) != var1.method_67532()) {
               return kit.slot(var12);
            }
         }

         return -1;
      }
   }

   private static void select(int var0) {
      if (var0 >= 0 && var0 < 9 && player.method_31548().method_67532() != var0) {
         player.method_31548().method_61496(var0);
      }
   }

   private static void use(class_310 var0) {
      int var1 = actSlot;
      if (var1 != -1 && var0.field_1761 != null && !player.method_6115() && (chargeAim == null || chargeOnTarget(chargeAim))) {
         class_1268 var2 = var1 == 40 ? class_1268.field_5810 : class_1268.field_5808;
         if (var2 == class_1268.field_5808) {
            if (var1 >= 9) {
               return;
            }

            select(var1);
         } else {
            class_1799 var3 = player.method_6047();
            if (var3.method_57826(class_9334.field_53964)
               || var3.method_57826(class_9334.field_63632)
               || var3.method_31574(class_1802.field_49098)
               || var3.method_31574(class_1802.field_8634)) {
               select(kit.inHotbar(g.a.MACE) ? kit.slot(g.a.MACE) : -1);
            }
         }

         class_1799 var6 = player.method_5998(var2).method_7972();
         if (!var6.method_7960() && !player.method_7357().method_7904(var6)) {
            if (var0.field_1761.method_2919(player, var2) instanceof class_9860 var5) {
               if (var5.comp_2909() == class_9861.field_52427) {
                  player.method_6104(var2);
                  player.method_7350();
               }

               var0.field_1773.field_4012.method_3215(var2);
               if (u.windCharge(var6)) {
                  if (state == x.c.WIND && !windThrown) {
                     windThrown = true;
                  } else if (state == x.c.PEARL && pearlThrownAt >= 0 && pearlChargeAt < 0) {
                     pearlChargeAt = tick;
                  } else {
                     clutchAt = tick;
                     devClutches++;
                     impulseY = p.floor(level, player.method_73189(), player);
                  }

                  windUsedAt = tick;
               } else if (var6.method_31574(class_1802.field_8436)) {
                  buffAt = tick;
               } else if (u.pearl(var6)) {
                  pearlThrownAt = tick;
                  pearlOriginY = player.method_23318();
                  pearlFrom = new class_243(player.method_23317(), player.method_23320() - 0.1, player.method_23321());
                  pearlMotion = player.method_5828(1.0F).method_1021(1.5).method_1019(inherited());
                  pearlPending = true;
                  pearl = null;
                  pearlSentNanos = System.nanoTime();
                  pearlExact = false;
                  if (state == x.c.PEARL && pearlChargeDir != null) {
                     AIM.direction(pearlChargeDir, module().aimSpeed.get() * 2.2);
                  }
               }

               if (trace) {
                  note("use " + var6.method_7909() + " pitch " + player.method_36455() + " state " + state);
               }
            }
         }
      }
   }

   private static class_3966 pick() {
      return pick(true);
   }

   private static class_3966 pick(boolean var0) {
      double var1 = player.method_76693().method_76739(player);
      class_3966 var3 = dev.uwuclient.packages.duels.oa.j.pick(player, player.method_36454(), player.method_36455(), target, var1);
      boolean var4 = target.method_5829().method_1006(player.method_33571());
      if (var3 == null && var4) {
         var3 = new class_3966(target, player.method_33571());
      }

      return var3 != null && (!var0 || var4 || dev.uwuclient.packages.duels.oa.j.sentHits(player, target)) ? var3 : null;
   }

   private static boolean attack(class_310 var0, class_3966 var1) {
      M1702 var2 = (M1702)var0;
      if (var2.uwuclient$missTime() <= 0 && !player.method_3144() && !player.method_6115() && !var0.field_1761.method_2923()) {
         class_239 var3 = var0.field_1765;

         try {
            var0.field_1765 = var1;
            var2.uwuclient$startAttack();
         } finally {
            var0.field_1765 = var3;
         }

         return r.attackedThisTick(player);
      } else {
         return false;
      }
   }

   private static void smash(class_310 var0) {
      if (target != null && kit != null && kit.inHotbar(g.a.MACE)) {
         b var1 = module();
         int var2 = player.method_31548().method_67532();
         float var3 = player.method_7261(0.5F);
         boolean var4 = actAxe && slamShield(var1);
         select(kit.slot(var4 ? g.a.AXE : g.a.MACE));
         class_3966 var5 = pick(false);
         double var6 = Math.sqrt(target.method_5829().method_49271(player.method_33571()));
         if (var5 == null && !var4 && var1.reach.enabled() && kit.inHotbar(g.a.SPEAR) && var6 >= 2.0) {
            select(kit.slot(g.a.SPEAR));
            var5 = pick(false);
         }

         if (var5 == null) {
            select(var2);
            note(String.format(Locale.ROOT, "smash: crosshair not on them, gap %.1f err %.1f", var6, AIM.error(player)));
         } else if (!var4) {
            class_1799 var8 = player.method_31548().method_5438(var2);
            double var9 = fall;
            select(kit.slot(g.a.MACE));
            if (!attack(var0, var5)) {
               select(var2);
            } else {
               if (tick >= shieldDownUntil) {
                  probe(false);
               }

               boolean var11 = var3 > 0.9F && !player.method_5624();
               smashAt = tick;
               smashFell = var9;
               smashFromY = player.method_23318();
               fall = 0.0;
               impulseY = player.method_23318();
               devSmashes++;
               if (var11) {
                  devCrits++;
               }

               resetSlam();
               devLast = String.format(
                     Locale.ROOT,
                     "smash fall %.1f gap %.1f charge %.2f (%s) crit %s, their shield up %d (rtt %d ms, using %s %s, gt %d)",
                     var9,
                     var6,
                     var3,
                     var8.method_7909(),
                     var11,
                     target.method_6115() && target.method_6030().method_57826(class_9334.field_56396) ? target.method_6048() : -1,
                     Math.round(rttMs),
                     target.method_6115(),
                     target.method_6030().method_7909(),
                     player.method_73183().method_75260()
                  )
                  + String.format(Locale.ROOT, " seen %.0f ms", shieldSeenMs());
               if (trace) {
                  note(devLast);
               }

               if (var1.swap.enabled() && var2 != kit.slot(g.a.MACE)) {
                  select(var2);
               }
            }
         } else if (var6 > axeReach()) {
            select(var2);
            note(String.format(Locale.ROOT, "axe held back: gap %.1f beyond its reach", var6));
         } else {
            if (attack(var0, var5)) {
               probe(true);
               axeAt = tick;
               slamAxeNanos = System.nanoTime();
               slamAxes++;
               devAxes++;
               if (slamSure) {
                  shieldDownUntil = tick + latency() + 3;
                  r.shieldBroken(player, target, latency() + 3);
               }

               select(kit.slot(g.a.MACE));
               devLast = "axe into the shield";
               note(
                  String.format(
                     Locale.ROOT,
                     "axe %d into the shield, gap %.1f, their shield up for %d ticks, sure %s (gt %d, seen %.0f ms, rtt %.0f ms)",
                     slamAxes,
                     var6,
                     target.method_6048(),
                     slamSure,
                     player.method_73183().method_75260(),
                     shieldSeenMs(),
                     rttMs
                  )
               );
            } else {
               select(var2);
            }
         }
      }
   }

   private static void jab(class_310 var0) {
      if (kit != null && canLunge(module(), 0)) {
         int var1 = player.method_31548().method_67532();
         int var2 = kit.slot(g.a.SPEAR);
         M1702 var3 = (M1702)var0;
         if (var3.uwuclient$missTime() <= 0 && !player.method_3144() && !player.method_6115()) {
            select(var2);

            try {
               if (!var3.uwuclient$startAttack()) {
                  return;
               }
            } finally {
               select(var1);
            }

            if (state == x.c.AIR) {
               chained++;
            }

            devJabs++;
            devLast = "jab";
            if (trace) {
               note("jab pitch " + player.method_36455() + " food " + player.method_7344().method_7586());
            }
         }
      }
   }

   private static void hit(class_310 var0) {
      if (target != null) {
         class_3966 var1 = pick();
         if (var1 != null && attack(var0, var1) && actAxe) {
            axeAt = tick;
            devAxes++;
            probe(true);
            note("ground axe into the shield");
         }
      }
   }

   private static void swap(class_310 var0) {
      if (actSlot != -1 && dev.uwuclient.packages.duels.oa.x.ready(var0, player) && !player.method_56992()) {
         var0.field_1761.method_2906(player.field_7498.field_7763, u.menuSlot(actSlot), actButton, class_1713.field_7791, player);
         dev.uwuclient.packages.duels.oa.x.clicked(player);
         swapUntil = tick + 3;
         devSwaps++;
      }
   }

   private static boolean ready(class_310 var0) {
      return player != null
         && var0.field_1724 == player
         && var0.field_1687 == level
         && level != null
         && var0.field_1761 != null
         && dev.uwuclient.packages.duels.oa.p.playing(var0)
         && player.method_5805()
         && !player.method_7325()
         && !player.method_68878()
         && !player.method_5765()
         && !player.method_6128()
         && !player.method_6113()
         && var0.method_1560() == player
         && !dev.uwuclient.eb.y.FREECAM.blocksBots()
         && !B0.m40()
         && player.field_7512 == player.field_7498
         && player.field_7498.method_34255().method_7960();
   }

   private static double attackReach() {
      return player.method_55755();
   }

   private static int latency() {
      if (rttMs >= 0.0) {
         return class_3532.method_15340(class_3532.method_15384(rttMs / 50.0), 0, 8);
      } else {
         class_640 var0 = player.field_3944.method_2871(player.method_5667());
         return var0 == null ? 1 : class_3532.method_15340(class_3532.method_15384(var0.method_2959() / 50.0), 0, 8);
      }
   }

   private static double coastFactor(int var0) {
      return (1.0 - Math.pow(0.91F, var0)) / 0.089999974F;
   }

   private static double horizontal(class_243 var0, class_243 var1) {
      return Math.hypot(var0.field_1352 - var1.field_1352, var0.field_1350 - var1.field_1350);
   }

   private static float yawTo(class_243 var0, class_243 var1) {
      return (float)(class_3532.method_15349(var1.field_1350 - var0.field_1350, var1.field_1352 - var0.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static class_243 body(class_1309 var0) {
      class_238 var1 = var0.method_5829();
      double var2 = class_3532.method_15350(player.method_23320(), var1.field_1322 + var1.method_17940() * 0.35, var1.field_1325 - var1.method_17940() * 0.15);
      return new class_243(var0.method_23317(), var2, var0.method_23321());
   }

   private static class_243 aimPoint(class_243 var0, class_238 var1) {
      class_238 var2 = var1.method_35580(
         Math.min(0.15, var1.method_17939() * 0.25), Math.min(0.2, var1.method_17940() * 0.2), Math.min(0.15, var1.method_17941() * 0.25)
      );
      return new class_243(
         class_3532.method_15350(var0.field_1352, var2.field_1323, var2.field_1320),
         class_3532.method_15350(var0.field_1351, var2.field_1322, var2.field_1325),
         class_3532.method_15350(var0.field_1350, var2.field_1321, var2.field_1324)
      );
   }

   private static boolean clearTo(class_243 var0, class_238 var1) {
      if (var1.method_1006(var0)) {
         return true;
      } else {
         class_243 var2 = aimPoint(var0, var1);
         return level.method_17742(new class_3959(var0, var2, class_3960.field_17558, class_242.field_1348, player)).method_17783() == class_240.field_1333;
      }
   }

   private static boolean clearAbove(double var0) {
      class_243 var2 = player.method_33571();
      return level.method_17742(new class_3959(var2, var2.method_1031(0.0, var0, 0.0), class_3960.field_17558, class_242.field_1348, player)).method_17783()
         == class_240.field_1333;
   }

   private static boolean groundAhead(class_243 var0, class_243 var1, double var2) {
      if (var1.method_1027() < 1.0E-6) {
         return true;
      } else {
         class_243 var4 = var0.method_1031(var1.field_1352 * var2, 0.6, var1.field_1350 * var2);
         return level.method_17742(new class_3959(var4, var4.method_1031(0.0, -4.6, 0.0), class_3960.field_17558, class_242.field_1347, player)).method_17783()
            != class_240.field_1333;
      }
   }

   private static boolean groundAlong(class_243 var0, class_243 var1, double var2) {
      for (double var4 = 1.5; var4 <= var2 + 0.01; var4++) {
         if (!groundAhead(var0, var1, var4)) {
            return false;
         }
      }

      return true;
   }

   private static void suspend(class_310 var0) {
      if (heldUse) {
         var0.field_1690.field_1904.method_23481(false);
         heldUse = false;
      }

      holdUse = false;
      keys = NO_KEYS;
      act = x.l.NONE;
      AIM.reset();
      if (running) {
         state = x.c.IDLE;
         stateTicks = 0;
         status = "Paused";
      }

      running = false;
      lastYKnown = false;
      launch = null;
   }

   public static void stop() {
      suspend(class_310.method_1551());
      target = null;
      track = null;
      live = false;
      acquiredAt = null;
      gate = null;
      cagedSince = -1;
      pearlPending = false;
      pearl = null;
      pearlTeleported = false;
      fall = 0.0;
      impulseY = Double.NaN;
      needLunge = false;
      lastHealth = -1.0F;
      resetSlam();
      shown = "";
      status = "Idle";
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.startsWith("trace;")) {
            trace = Boolean.parseBoolean(var0.substring(6));
         } else if (var0.startsWith("blind;")) {
            devBlind = Boolean.parseBoolean(var0.substring(6));
         } else if (var0.startsWith("dump")) {
            String var4 = var0.contains(";") ? var0.substring(var0.indexOf(59) + 1) : "trace";

            try {
               Files.write(Path.of("sm-" + var4 + ".txt"), TRACE);
            } catch (IOException var3) {
               qo.LOGGER.warn("[SM-QA] trace not written", var3);
            }

            TRACE.clear();
         } else if (var0.equals("air")) {
            devFallUntil = tick + 40;
         } else if (var0.startsWith("shieldonly;")) {
            devShieldOnly = Boolean.parseBoolean(var0.substring("shieldonly;".length()));
         } else if (var0.equals("forget")) {
            KNOWN.clear();
         } else if (var0.equals("reset")) {
            devCrits = 0;
            devPunches = 0;
            devSwaps = 0;
            devEats = 0;
            devAxes = 0;
            devBlocks = 0;
            devClutches = 0;
            devCatches = 0;
            devLaunches = 0;
            devJabs = 0;
            devSmashes = 0;
            devBounces = 0;
         } else {
            qo.LOGGER.info("[SM-QA] fps={}", class_310.method_1551().method_47599());

            for (Entry var2 : KNOWN.entrySet()) {
               qo.LOGGER
                  .info(
                     "[SM-QA] known {}: slams {} breaks {} blocked {}",
                     new Object[]{var2.getKey(), ((int[])var2.getValue())[0], ((int[])var2.getValue())[1], ((int[])var2.getValue())[2]}
                  );
            }

            qo.LOGGER
               .info(
                  "[SM-QA] state={} status={} controlling={} live={} target={} launch={} smashes={} crits={} jabs={} launches={} catches={} clutches={} blocks={} axes={} eats={} swaps={} punches={} bounces={} burst={} last={}",
                  new Object[]{
                     state,
                     status,
                     controlling(),
                     live,
                     target == null ? "none" : target.method_5477().getString(),
                     launch,
                     devSmashes,
                     devCrits,
                     devJabs,
                     devLaunches,
                     devCatches,
                     devClutches,
                     devBlocks,
                     devAxes,
                     devEats,
                     devSwaps,
                     devPunches,
                     devBounces,
                     kit == null ? -1 : kit.windBurst,
                     devLast
                  }
               );
         }
      }
   }

   public static int devSmashes() {
      return devSmashes;
   }

   public static int devCatches() {
      return devCatches;
   }

   public static int devLaunches() {
      return devLaunches;
   }

   public static int devPunches() {
      return devPunches;
   }

   public static String devLast() {
      return devLast;
   }

private static enum c {
      IDLE,
      PREGAME,
      GROUND,
      WIND,
      PEARL,
      AIR,
      EAT;

}

   private record h(float yaw, float pitch, int needed, double left) {
}

   private static enum l {
      NONE,
      USE,
      SMASH,
      JAB,
      HIT,
      PUNCH,
      SWAP;

}

   private record q(class_243 dir, class_243 charge, class_243 at, int meets, double off, double up) {
}

   private record y(class_243 position, class_243 velocity, int age, int lead) {
}

   private static enum z {
      WIND,
      PEARL,
      BOTH;

}
}
