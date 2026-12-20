package dev.uwuclient.packages.duels.o_.x;

import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.o.d;
import dev.uwuclient.o_.x.e;
import dev.uwuclient.packages.duels.oa.n;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10185;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public final class r {
   private static final int DUDS = 4;
   private static final int ANSWER = 10;
   private static final int CALM = 200;
   private static final int QUIET = 30;
   private static final int ARRIVE = 9;
   private static final int ARRIVE_RACE = 10;
   private static final double[] JUMP_HEIGHT = new double[]{0.0, 0.42, 0.753, 1.001, 1.166, 1.249, 1.252, 1.177, 1.024, 0.794, 0.489, 0.111};
   private static final double HOP = 3.0;
   private static final double CLOSE = 1.3;
   private static final int RISE = 7;
   private static final int FOE_CHARGE = 9;
   private static final double SPLASH = 4.0;
   private static final int HEAL_WAIT = 30;
   private static final int FLIGHT = 4;
   private static final int CARRY = 3;
   private static final int THROW_LIMIT = 16;
   private static final int HOLD = 7;
   private static final int CONSUME_LIMIT = 48;
   private static final int REFILL_LIMIT = 24;
   private static final int LOW_HOTBAR = 2;
   private static final y AIM = new y();
   private static class_746 player;
   private static class_638 level;
   private static int tick;
   private static r.s phase = r.s.IDLE;
   private static boolean driving;
   private static String status = NativeModuleVault.literal(r.class, "c2qczHCI0MESSZJJ2K5gZDnIa717Iute6zGKBA==");
   private static String shown = NativeModuleVault.literal(r.class, "zG2uxn6eHBWbXPA+gDyyqLVxzymahSnXxCWRgQ==");
   private static int shownAt;
   private static class_243 lastPosition;
   private static p kit = p.none();
   private static class_1309 target;
   private static class_243 toward = new class_243(0.0, 0.0, 1.0);
   private static double reach = 3.0;
   private static double away = 100.0;
   private static double gap = 100.0;
   private static double parting;
   private static boolean shieldTap;
   private static class_1309 swinger;
   private static int foeSwungAt = -1000;
   private static int hurtAt = -1000;
   private static boolean threat;
   private static boolean foeBusy;
   private static int lastHit = -1000;
   private static int lastCombat = -1000;
   private static int clickedAt = -1;
   private static int selectedAt = -1000;
   private static boolean clickSprint;
   private static boolean clickCrit;
   private static boolean lastHitSprint;
   private static int tapUntil = -1;
   private static int chaseUntil = -1;
   private static boolean critJump;
   private static boolean fallCrit;
   private static boolean critDue;
   private static boolean idle;
   private static boolean holdForCrit;
   private static String jumpKind = NativeModuleVault.literal(r.class, "As0a/r1ZAwnbc6j279PMsnrTE7vQKNUOXPJt6w==");
   private static int jumpedAt = -1000;
   private static int strafe = 1;
   private static int strafeUntil;
   private static boolean jumpReset;
   private static int stuck;
   private static class_1309 probed;
   private static int probedAt;
   private static float probedHealth;
   private static int duds;
   private static int quietUntil;
   private static q.m room = q.m.OPEN;
   private static int roomSince = -1;
   private static int scannedAt = -1000;
   private static int gateHits;
   private static int nextGateAt;
   private static r.c act = r.c.NONE;
   private static p.h actKind = p.h.EMPTY;
   private static int actSlot = -1;
   private static int actSince;
   private static int actCount;
   private static boolean actUrgent;
   private static boolean consumeStarted;
   private static boolean holdingUse;
   private static int useClickedAt = -1;
   private static int carryUntil = -1;
   private static int refillAgainAt;
   private static int lastRefillClick = -1000;
   private static p.h thrownKind = p.h.EMPTY;
   private static int mealAgainAt;
   private static r.z carryMove = r.z.NONE;
   private static final ArrayDeque<Integer> PENDING = new ArrayDeque<>();
   private static final int[] BUFF_SENT = new int[p.KINDS.length];
   private static int needSince = -1;
   private static int buffNeedSince = -1;
   private static float lastHealth = -1.0F;
   private static r.z move = r.z.NONE;
   private static boolean wantJump;
   private static boolean wantStrafe;
   private static class_243 walkTo;
   private static boolean trace;
   private static int devHits;
   private static int devLanded;
   private static int devCrits;
   private static int devSprintHits;
   private static int devTaken;
   private static int devGateHits;
   private static int devJumps;
   private static int devTaps;
   private static int devHeals;
   private static int devBuffs;
   private static int devSwaps;
   private static int devMeals;
   private static int devAborts;
   private static float devHealed;
   private static float devGiven;
   private static int landsAt = -1;

   private r() {
   }

   private static e module() {
      return (e)dev.uwuclient.eb.y.BOT_POT;
   }

   public static boolean driving() {
      return driving && module().enabled();
   }

   public static String status() {
      return status;
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      if (var0.field_1724 != player || var0.field_1687 != level) {
         stop(var0);
         player = var0.field_1724;
         level = var0.field_1687;
      }

      e var1 = module();
      if (var1.enabled()) {
         for (v var5 : e.competitors()) {
            if (var5.enabled()) {
               var1.setEnabled(false);
               d.push(var1.name(), "Disabled", var1.icon(), false);
               return;
            }
         }

         if (ready(var0) && !manual(var0)) {
            plan(var0, var1);
            showStatus(var1);
            if (qo.DEV && trace && phase != r.s.IDLE) {
               qo.LOGGER
                  .info(
                     "[POT-TRACE] t={} {} {} act={}/{} hp={} pend={} away={} wait={} ground={} sprint={} pitch={} slot={} busy={}",
                     new Object[]{
                        tick,
                        phase,
                        move,
                        act,
                        actKind,
                        String.format("%.1f", player.method_6032()),
                        PENDING.size(),
                        String.format("%.2f", away),
                        target == null ? -1 : dev.uwuclient.packages.duels.oa.r.ticksToCount(player, target, true, true, false),
                        player.method_24828(),
                        player.method_5624(),
                        String.format("%.0f", player.method_36455()),
                        player.method_31548().method_67532(),
                        foeBusy
                     }
                  );
            }
         } else {
            suspend(var0);
         }
      } else {
         if (driving || phase != r.s.IDLE || holdingUse) {
            stop(var0);
         }
      }
   }

   private static boolean ready(class_310 var0) {
      return player != null
         && level != null
         && var0.field_1761 != null
         && dev.uwuclient.packages.duels.oa.p.playing(var0)
         && player.method_5805()
         && !player.method_7325()
         && !player.method_68878()
         && !player.method_6113()
         && !player.method_5765()
         && !player.method_6128()
         && var0.method_1560() == player
         && !dev.uwuclient.eb.y.FREECAM.blocksBots()
         && !B0.m40()
         && player.field_7512 == player.field_7498;
   }

   private static boolean manual(class_310 var0) {
      return var0.field_1690.field_1886.method_1434()
         || var0.field_1690.field_1904.method_1434() && !holdingUse
         || ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0
         || ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() > 0;
   }

   private static void plan(class_310 var0, e var1) {
      driving = false;
      move = r.z.NONE;
      foeBusy = false;
      holdForCrit = false;
      idle = false;
      critDue = false;
      fallCrit = false;
      shieldTap = false;
      wantStrafe = false;
      wantJump = false;
      walkTo = null;
      class_243 var2 = player.method_73189();
      if (lastPosition != null && var2.method_1025(lastPosition) > 64.0) {
         moved(var0);
      }

      lastPosition = var2;
      jumpReset = player.field_6254 > 0 && player.field_6235 == player.field_6254;
      if (jumpReset) {
         devTaken++;
         lastCombat = tick;
         duds = 0;
         quietUntil = 0;
      }

      judgeProbe();
      kit = p.read(player);
      health();
      int var3 = kit.hotbarSlot(p.h.SWORD, player.method_31548().method_67532());
      if (var3 >= 0 && !lobbyItem(player.method_31548().method_5438(var3))) {
         if (tick - scannedAt >= 10) {
            scannedAt = tick;
            room = q.scan(level, player);
            if (!room.closed()) {
               roomSince = -1;
               gateHits = 0;
               nextGateAt = 0;
            } else if (roomSince < 0) {
               roomSince = tick;
            }
         }

         class_1309 var4 = pick(var0, var1);
         if (!room.closed() || tick - lastCombat <= 200 || var4 != null && room.holds(var4.method_73189())) {
            if (var4 != target) {
               AIM.reset();
               critJump = false;
            }

            target = var4;
            if (var4 == null || duds >= 4 && (tick < quietUntil || player.method_5858(var4) > 36.0)) {
               gap = 100.0;
               away = 100.0;
               if (hands(var0, var1, null, var3)) {
                  phase = r.s.CARE;
                  driving = true;
               } else {
                  select(var3);
                  idle(var4 == null ? "Looking for an opponent" : "PvP is off here");
               }
            } else {
               fight(var0, var1, var3, var4);
            }
         } else {
            target = null;
            endAct(var0);
            startRoom(var0, var1);
         }
      } else {
         target = null;
         roomSince = -1;
         room = q.m.OPEN;
         endAct(var0);
         idle("Waiting for a kit");
      }
   }

   private static void health() {
      if (landsAt == tick) {
         class_1309 var0 = target;
         double var1 = var0 == null ? 99.0 : Math.sqrt(var0.method_5829().method_71490(player.method_5829()));
         devGiven = devGiven + (float)(Math.max(0.0, 1.0 - var1 / 4.0) * kit.healPower());
      }

      float var3 = player.method_6032();
      if (lastHealth >= 0.0F && var3 > lastHealth + 2.5F && !PENDING.isEmpty()) {
         devHealed = devHealed + (var3 - lastHealth);
         PENDING.poll();
      }

      while (!PENDING.isEmpty() && PENDING.peek() <= tick) {
         PENDING.poll();
      }

      lastHealth = var3;
   }

   private static boolean lobbyItem(class_1799 var0) {
      if (!var0.method_57826(class_9334.field_49631)) {
         return false;
      } else {
         for (class_1304 var4 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
            if (!player.method_6118(var4).method_7960()) {
               return false;
            }
         }

         return true;
      }
   }

   private static void moved(class_310 var0) {
      AIM.reset();
      endAct(var0);
      critJump = false;
      carryUntil = -1;
      chaseUntil = -1;
      tapUntil = -1;
      lastCombat = -1000;
      duds = 0;
      quietUntil = 0;
      probed = null;
      roomSince = -1;
      gateHits = 0;
      nextGateAt = 0;
      scannedAt = -1000;
      room = q.m.OPEN;
      stuck = 0;
      buffNeedSince = -1;
      needSince = -1;
      mealAgainAt = 0;
      refillAgainAt = 0;
      PENDING.clear();
      Arrays.fill(BUFF_SENT, -1000);
   }

   private static void idle(String var0) {
      phase = r.s.IDLE;
      status = var0;
      critJump = false;
      AIM.none();
   }

   private static void startRoom(class_310 var0, e var1) {
      phase = r.s.ROOM;
      critJump = false;
      if (var1.gate.enabled() && room.gate() != null) {
         if (!(tick - roomSince < var1.gateDelay.get() * 20.0) && tick >= nextGateAt) {
            driving = true;
            status = "Hitting the start gate";
            class_243 var2 = room.gatePoint();
            AIM.look(var2);
            class_243 var3 = class_243.method_24955(room.stand());
            class_243 var4 = new class_243(var3.field_1352 - player.method_23317(), 0.0, var3.field_1350 - player.method_23321());
            if (player.method_33571().method_1022(var2) > 2.6 && var4.method_1027() > 0.09) {
               move = r.z.WALK;
               walkTo = var3;
               status = "Walking to the start gate";
               toward = var4.method_1029();
            }
         } else {
            status = gateHits > 0 ? "Ready: waiting for the match" : "Waiting room: readying up in a moment";
            AIM.none();
         }
      } else {
         status = "Waiting for the match to start";
         AIM.none();
      }
   }

   private static class_1309 pick(class_310 var0, e var1) {
      double var2 = var1.range.get();
      class_243 var4 = player.method_33571();
      class_1309 var5 = null;
      double var6 = Double.MAX_VALUE;

      for (class_1309 var9 : level.method_8390(class_1309.class, player.method_5829().method_1014(var2), var0x -> var0x != player)) {
         if (dev.uwuclient.packages.duels.oa.p.fightable(player, var9, true, false)
            && !dev.uwuclient.packages.duels.oa.p.friendly(player, var9, var1.friends.enabled())) {
            double var10 = player.method_5739(var9);
            if (!(var10 > var2)) {
               double var12 = var10
                  - (var9 == target ? 4.0 : 0.0)
                  + (dev.uwuclient.packages.duels.oa.p.visible(var0, player, var4, var9.method_5829()) ? 0.0 : 16.0);
               if (var12 < var6) {
                  var6 = var12;
                  var5 = var9;
               }
            }
         }
      }

      return var5;
   }

   private static void judgeProbe() {
      class_1309 var0 = probed;
      if (var0 != null) {
         if (var0.field_6235 > 0 || var0.method_6032() < probedHealth - 0.01F || !var0.method_5805()) {
            devLanded++;
            duds = 0;
            quietUntil = 0;
            probed = null;
         } else if (tick - probedAt > 10) {
            probed = null;
            if (++duds >= 4) {
               quietUntil = tick + 60 * Math.min(5, duds - 4 + 1);
            }
         }
      }
   }

   private static boolean busy(class_1309 var0) {
      if (var0.method_6115() && !var0.method_6030().method_31574(class_1802.field_8255)) {
         return true;
      } else {
         p.h var1 = p.kind(var0.method_6047());
         return var1.splash() || var1.drink() || var1 == p.h.FOOD || var1 == p.h.GAPPLE || var1 == p.h.HARM;
      }
   }

   private static void fight(class_310 var0, e var1, int var2, class_1309 var3) {
      phase = r.s.FIGHT;
      driving = true;
      class_243 var4 = player.method_33571();
      class_243 var5 = new class_243(var3.method_23317() - player.method_23317(), 0.0, var3.method_23321() - player.method_23321());
      gap = var5.method_1033();
      toward = gap < 1.0E-4 ? toward : var5.method_1021(1.0 / gap);
      reach = player.method_76693().method_76739(player);
      double var6 = away;
      away = Math.sqrt(var3.method_5829().method_49271(var4));
      parting = var6 > 50.0 ? 0.0 : Math.clamp(away - var6, -1.0, 1.0);
      foeBusy = busy(var3);
      if (var3 != swinger) {
         swinger = var3;
         foeSwungAt = -1000;
      }

      if (var3.field_6252 && var3.field_6279 <= 0 || jumpReset) {
         foeSwungAt = tick;
      }

      if (jumpReset) {
         hurtAt = tick;
      }

      boolean var8 = tick - foeSwungAt >= 9;
      boolean var9 = tick - foeSwungAt > 30;
      class_243 var10 = new class_243(var3.method_23317() - var3.field_6014, 0.0, var3.method_23321() - var3.field_5969);
      idle = var9 && (var10.method_1027() < 0.010000000000000002 || tick - lastHit <= 20);
      threat = var8 && !idle && !foeBusy && Math.sqrt(player.method_5829().method_49271(var3.method_33571())) < reach + 0.3;
      if (critJump && (tick - jumpedAt > 14 || player.method_24828() && tick - jumpedAt > 2)) {
         critJump = false;
      }

      if (tick >= strafeUntil) {
         strafe = -strafe;
         strafeUntil = tick + 10 + ThreadLocalRandom.current().nextInt(22);
      }

      if (hands(var0, var1, var3, var2)) {
         critJump = false;
      } else {
         AIM.track(var3);
         boolean var11 = var1.shields.enabled() && dev.uwuclient.packages.duels.oa.r.shielded(player, var3, 1);
         int var12 = var11 ? kit.hotbarSlot(p.h.AXE, -1) : -1;
         shieldTap = var12 >= 0 && g.autonomousNeedsTap(var0, player, var3);
         select(shieldTap ? var12 : var2);
         int var13 = dev.uwuclient.packages.duels.oa.r.ticksToCount(player, var3, true, true, false);
         double var15 = Math.clamp(0.26 - var10.method_1026(toward), 0.04, 0.6);
         double var17 = away - (reach - 0.15);
         int var19 = var17 <= 0.0 ? 0 : (int)Math.ceil(var17 / var15);
         int var20 = var17 <= 0.0 ? 0 : arriveTick(var3, -var10.method_1026(toward));
         boolean var21 = foeBusy && var1.pressure.enabled();
         if (tick <= carryUntil) {
            move = carryMove;
            status = "Healing";
         } else if (tick <= tapUntil) {
            move = away < reach - 0.4 ? r.z.BACK : r.z.NONE;
            status = "Fighting";
         } else if (critJump) {
            move = away > reach - 0.5 ? r.z.PUSH : (away < reach - 0.9 ? r.z.BACK : r.z.NONE);
            status = "Fighting";
         } else if (var13 > 3 && away < reach - 1.3 && tick > chaseUntil && !shieldTap && !var21) {
            move = r.z.BACK;
            status = "Fighting";
         } else {
            move = r.z.PUSH;
            status = away > reach + 2.5 ? "Closing in" : (shieldTap ? "Breaking the shield" : (var21 ? "Pressuring" : "Fighting"));
         }

         wantStrafe = var1.strafe.enabled() && away < reach + 2.0 && var13 > 3 && !var21 && tick > carryUntil;
         if (!critJump && !shieldTap && player.method_24828() && tick > tapUntil && tick > carryUntil && !player.method_6115()) {
            int var22 = Math.max(var13, var19);
            boolean var23 = tick - foeSwungAt >= 2 && tick - foeSwungAt <= 4 && hurtAt < foeSwungAt - 1;
            boolean var24 = var1.crits.is("Always") && away < reach + 3.0;
            boolean var25 = !var1.crits.is("Off");
            boolean var26 = var25 && idle && var17 <= 0.4 && var13 <= 8;
            boolean var27 = var9 || foeBusy || tick + var20 - foeSwungAt <= 10;
            int var28 = -var10.method_1026(toward) > 0.1 ? 10 : 9;
            boolean var29 = var25
               && move == r.z.PUSH
               && player.method_5624()
               && var17 > 1.5
               && var20 >= var28 - 1
               && var20 <= var28
               && var13 <= var20 + 1
               && var27;
            if ((var24 || var26 || var29 || wantsCrit(var1, var3, var23) && var22 <= 8 && var22 >= (var23 ? 3 : 7))
               && canCrit()
               && headroom()
               && t.runway(level, player, toward, 3.5, 1.25)) {
               wantJump = true;
               critJump = true;
               jumpedAt = tick;
               devJumps++;
               jumpKind = var26 ? "chain" : (var29 ? "arrive" : (var24 ? "hop" : "free"));
            } else if (move == r.z.PUSH
               && gap > 10.0
               && player.method_5624()
               && var17 >= 6.2 + 20.0 * Math.max(0.0, -var10.method_1026(toward))
               && t.runway(level, player, toward, 6.0, 1.25)) {
               wantJump = true;
            }
         }

         holdForCrit = idle && !var1.crits.is("Off") && !shieldTap && canCrit() && headroom() && t.runway(level, player, toward, 3.5, 1.25);
         fallCrit = !var1.crits.is("Off")
            && !player.method_24828()
            && var13 <= 4
            && var17 <= 0.6
            && player.method_18798().field_1351 < 0.12
            && canCrit()
            && airTicks() >= var13 + 2;
         critDue = var13 <= 6 && var17 <= 2.5;
         if (move == r.z.PUSH && player.field_5976 && player.method_24828()) {
            if (++stuck > 6) {
               wantJump = true;
               stuck = 0;
            }
         } else {
            stuck = 0;
         }
      }
   }

   private static boolean wantsCrit(e var0, class_1309 var1, boolean var2) {
      if (var0.crits.is("Off")) {
         return false;
      } else {
         class_243 var3 = var1.method_5828(1.0F);
         boolean var4 = var3.field_1352 * toward.field_1352 + var3.field_1350 * toward.field_1350 > 0.3;
         return var2 || var4;
      }
   }

   private static boolean canCrit() {
      return !player.method_6101()
         && !player.method_5799()
         && !player.method_5771()
         && !player.method_6059(class_1294.field_5919)
         && !player.method_6059(class_1294.field_5902)
         && !player.method_6059(class_1294.field_5906)
         && !player.method_31549().field_7479;
   }

   private static int arriveTick(class_1309 var0, double var1) {
      class_243 var3 = player.method_33571();
      class_238 var4 = var0.method_5829();
      double var5 = Math.max(0.0, Math.max(var4.field_1323 - var3.field_1352, var3.field_1352 - var4.field_1320));
      double var7 = Math.max(0.0, Math.max(var4.field_1321 - var3.field_1350, var3.field_1350 - var4.field_1324));
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      class_243 var11 = player.method_18798();
      double var12 = Math.max(0.0, var11.field_1352 * toward.field_1352 + var11.field_1350 * toward.field_1350) + 0.2 + 0.127;
      double var14 = 0.0;

      for (int var16 = 1; var16 < JUMP_HEIGHT.length; var16++) {
         if (var16 > 1 && var16 <= 5) {
            var12 += 0.0255;
         }

         var14 += var12 + var1;
         var12 *= var16 == 1 ? 0.546 : 0.91;
         double var17 = var3.field_1351 + JUMP_HEIGHT[var16];
         double var19 = Math.max(0.0, Math.max(var17 - var4.field_1325, var4.field_1322 - var17));
         double var21 = reach - 0.05;
         double var23 = Math.sqrt(Math.max(0.0, var21 * var21 - var19 * var19));
         if (var9 - var14 <= var23) {
            return var16;
         }
      }

      return JUMP_HEIGHT.length;
   }

   private static int airTicks() {
      if (player.method_24828()) {
         return 0;
      } else {
         double var0 = player.method_18798().field_1351;
         double var2 = player.method_56989();
         double var4 = 0.0;

         for (int var6 = 0; var6 < 8; var6++) {
            var4 += var0;
            if (!level.method_8587(player, player.method_5829().method_989(0.0, var4, 0.0))) {
               return var6;
            }

            var0 = (var0 - var2) * 0.98;
         }

         return 8;
      }
   }

   private static boolean headroom() {
      return level.method_8587(player, player.method_5829().method_989(0.0, 1.25, 0.0));
   }

   private static void select(int var0) {
      class_1661 var1 = player.method_31548();
      if (var0 >= 0 && var1.method_67532() != var0) {
         var1.method_61496(var0);
         selectedAt = tick;
      }
   }

   private static boolean hands(class_310 var0, e var1, class_1309 var2, int var3) {
      if (act != r.c.NONE && !goesOn(var0, var1, var2)) {
         endAct(var0);
      }

      if (act == r.c.NONE) {
         choose(var0, var1, var2);
      }

      if (act == r.c.NONE) {
         if (holdingUse) {
            releaseUse(var0);
         }

         return false;
      } else {
         boolean var4 = var2 != null && away < reach + 3.0;
         switch (act) {
            case THROW:
               select(actSlot == 40 ? var3 : actSlot);
               AIM.down(null, null);
               move = var2 != null && away < reach + 4.0 ? r.z.BACK : r.z.NONE;
               wantStrafe = false;
               status = actKind == p.h.HEAL ? "Healing" : "Buffing up";
               break;
            case CONSUME:
               select(actSlot == 40 ? var3 : actSlot);
               if (var2 != null) {
                  AIM.track(var2);
               } else {
                  AIM.none();
               }

               move = var4 ? r.z.BACK : r.z.NONE;
               wantStrafe = var4 && var1.strafe.enabled();
               status = actKind.drink() ? "Drinking" : "Eating";
               break;
            case REFILL:
               select(var3);
               if (var2 != null) {
                  AIM.track(var2);
               } else {
                  AIM.none();
               }

               move = r.z.NONE;
               status = "Refilling the hotbar";
         }

         return true;
      }
   }

   private static boolean goesOn(class_310 var0, e var1, class_1309 var2) {
      int var3 = tick - actSince;
      switch (act) {
         case THROW:
            return kit.at(actSlot) == actKind && var3 <= 16;
         case CONSUME:
            if (kit.at(actSlot) == actKind && var3 <= 48) {
               if (player.method_6115()) {
                  consumeStarted = true;
               } else if (consumeStarted || var3 > 12) {
                  if (consumeStarted) {
                     devMeals++;
                  }

                  return false;
               }

               float var5 = player.method_6032() + PENDING.size() * kit.healPower();
               if (actKind != p.h.GAPPLE && actKind != p.h.DRINK_HEAL && var5 <= var1.panicAt.get() * 2.0 && kit.hotbar(p.h.HEAL) > 0) {
                  return false;
               }

               return actUrgent || var2 == null || foeBusy || away > reach + 0.6 || player.method_7344().method_7586() <= 6 && actKind == p.h.FOOD;
            }

            return false;
         case REFILL:
            if (var3 <= 24 && refillJob() != null) {
               boolean var4 = var2 != null && away <= reach + 1.0;
               if (actUrgent) {
                  return actCount < (var4 ? 1 : 2);
               }

               return !var4 || tick - lastHit <= 4 && lastHitSprint;
            }

            return false;
         default:
            return false;
      }
   }

   private static void begin(r.c var0, p.h var1, int var2, boolean var3) {
      act = var0;
      actKind = var1;
      actSlot = var2;
      actSince = tick;
      actCount = 0;
      actUrgent = var3;
      consumeStarted = false;
      useClickedAt = -1;
   }

   private static void endAct(class_310 var0) {
      if (act == r.c.REFILL) {
         refillAgainAt = tick + (actCount > 0 ? 10 : 30);
      }

      if (act == r.c.CONSUME && !consumeStarted || act == r.c.CONSUME && player != null && player.method_6115()) {
         mealAgainAt = tick + 40;
      }

      if (act != r.c.NONE && act != r.c.REFILL && actCount == 0) {
         devAborts++;
      }

      if (holdingUse) {
         releaseUse(var0);
      }

      act = r.c.NONE;
      actKind = p.h.EMPTY;
      actSlot = -1;
   }

   private static void releaseUse(class_310 var0) {
      holdingUse = false;
      var0.field_1690.field_1904.method_23481(false);
   }

   private static void choose(class_310 var0, e var1, class_1309 var2) {
      class_1661 var3 = player.method_31548();
      int var4 = var3.method_67532();
      float var5 = player.method_6063();
      float var6 = kit.healPower();
      float var7 = player.method_6032() + PENDING.size() * var6;
      float var8 = Math.min(var1.healAt.get().floatValue() * 2.0F, var5 - 2.0F);
      boolean var9 = panicking(var1);
      boolean var10 = tick <= carryUntil + 1 && thrownKind == p.h.HEAL && (var9 || var1.doublePot.enabled() && var7 <= var5 - var6 * 0.5F);
      boolean var11 = tick <= carryUntil;
      if (!var11 || var10 || thrownKind != p.h.HEAL && tick >= carryUntil - 3 + 1) {
         boolean var12 = var2 == null || away >= reach + 1.5;
         boolean var13 = var2 == null || away >= reach + 4.0;
         boolean var14 = var2 != null && lastHitSprint && tick - lastHit <= 3;
         boolean var15 = var12 || var14 || foeBusy;
         boolean var16 = var2 != null || tick - lastCombat < 600;
         boolean var17 = kit.offhand() == p.h.HEAL && var7 <= var5 - var6 && var14 && var16;
         boolean var18 = var7 <= var8 || var10 || var17;
         boolean var19 = var1.topUp.enabled() && var7 <= var5 - var6 && (var13 || foeBusy && var12) && kit.all(p.h.HEAL) > 2;
         if (!var18 && !var19) {
            needSince = -1;
         } else {
            if (needSince < 0) {
               needSince = tick;
            }

            boolean var20 = var9 || var10 || var15 || !var1.timing.enabled() || tick - needSince > 30;
            int var21 = kit.useSlot(p.h.HEAL, var4);
            if (var21 >= 0) {
               if (var20 && var16) {
                  begin(r.c.THROW, p.h.HEAL, var21, var9);
                  return;
               }
            } else if (kit.rows(p.h.HEAL) > 0 && var1.refill.enabled() && refillJob() != null) {
               if (var20 && tick >= refillAgainAt) {
                  begin(r.c.REFILL, p.h.HEAL, -1, true);
                  return;
               }
            } else if (var1.eat.enabled() && var18) {
               int var22 = kit.useSlot(p.h.GAPPLE, var4);
               int var23 = kit.hotbarSlot(p.h.DRINK_HEAL, var4);
               if (var22 >= 0 && !player.method_6059(class_1294.field_5924) && (var15 || var9)) {
                  begin(r.c.CONSUME, p.h.GAPPLE, var22, var9);
                  return;
               }

               if (var23 >= 0 && (var15 || var9)) {
                  begin(r.c.CONSUME, p.h.DRINK_HEAL, var23, var9);
                  return;
               }
            }
         }

         boolean var28 = kit.offhand() == p.h.EMPTY && kit.all(p.h.TOTEM) > 0;
         if (!var1.refill.enabled() || var11 || !var28 || tick < refillAgainAt || !var15 && !(var7 <= var8 + 4.0F)) {
            if (var1.buffs.enabled() && var2 != null) {
               boolean var29 = tick - lastCombat > 100;
               p.h var32 = null;

               for (p.h var26 : new p.h[]{
                  p.h.SPLASH_SPEED,
                  p.h.SPLASH_STRENGTH,
                  p.h.SPLASH_FIRE,
                  p.h.SPLASH_REGEN,
                  p.h.DRINK_SPEED,
                  p.h.DRINK_STRENGTH,
                  p.h.DRINK_FIRE,
                  p.h.DRINK_REGEN
               }) {
                  if (kit.hotbar(var26) != 0 && lacks(var26, var29, var7, var5)) {
                     var32 = var26;
                     if (buffNeedSince < 0) {
                        buffNeedSince = tick;
                     }

                     int var27 = kit.hotbarSlot(var26, var4);
                     if (var26.splash()) {
                        if (var13 || var14 || foeBusy && var12 || var11 && var12 || tick - buffNeedSince > 100) {
                           begin(r.c.THROW, var26, var27, false);
                           return;
                        }
                     } else if (!var11 && (away >= 10.0 || foeBusy && away >= reach + 2.0)) {
                        begin(r.c.CONSUME, var26, var27, false);
                        return;
                     }
                  }
               }

               if (var32 == null) {
                  buffNeedSince = -1;
               }
            }

            if (!var11) {
               if (var1.refill.enabled() && tick >= refillAgainAt && refillJob() != null) {
                  boolean var30 = kit.hotbar(p.h.HEAL) <= 2 && kit.rows(p.h.HEAL) > 0 || offhandWanted();
                  boolean var33 = var2 == null || away >= reach + 4.0 || foeBusy && var12;
                  if (var33 || var30 && var14 && tick - lastHit <= 1) {
                     begin(r.c.REFILL, p.h.HEAL, -1, false);
                     return;
                  }
               }

               if (var1.eat.enabled()) {
                  int var31 = player.method_7344().method_7586();
                  int var34 = kit.useSlot(p.h.FOOD, var4);
                  boolean var36 = var2 == null || away >= 9.0 || foeBusy && away >= reach + 2.0;
                  boolean var37 = var31 <= 14 || var31 < 20 && var7 <= var5 - 4.0F;
                  if (var34 >= 0 && tick >= mealAgainAt && (var37 && var36 || var31 <= 6 && var12)) {
                     begin(r.c.CONSUME, p.h.FOOD, var34, false);
                     return;
                  }

                  int var38 = kit.useSlot(p.h.GAPPLE, var4);
                  if (var38 >= 0
                     && var2 != null
                     && var36
                     && tick >= mealAgainAt
                     && player.method_6067() <= 0.0F
                     && !player.method_6059(class_1294.field_5924)
                     && var7 <= var5 - 4.0F) {
                     begin(r.c.CONSUME, p.h.GAPPLE, var38, false);
                  }
               }
            }
         } else {
            begin(r.c.REFILL, p.h.TOTEM, -1, var7 <= var8 + 4.0F);
         }
      }
   }

   private static boolean panicking(e var0) {
      return player.method_6032() + PENDING.size() * kit.healPower() <= var0.panicAt.get() * 2.0;
   }

   private static boolean lacks(p.h var0, boolean var1, float var2, float var3) {
      class_6880 var4 = var0.effect();
      if (var4 != null && tick - BUFF_SENT[var0.ordinal()] >= 30) {
         p.h var5 = switch (var0) {
            case SPLASH_SPEED -> p.h.DRINK_SPEED;
            case DRINK_SPEED -> p.h.SPLASH_SPEED;
            case SPLASH_STRENGTH -> p.h.DRINK_STRENGTH;
            case DRINK_STRENGTH -> p.h.SPLASH_STRENGTH;
            case SPLASH_FIRE -> p.h.DRINK_FIRE;
            case DRINK_FIRE -> p.h.SPLASH_FIRE;
            case SPLASH_REGEN -> p.h.DRINK_REGEN;
            default -> p.h.SPLASH_REGEN;
         };
         if (tick - BUFF_SENT[var5.ordinal()] < 30) {
            return false;
         } else {
            class_1293 var6 = player.method_6112(var4);
            if (var6 != null && !var6.method_48557(40)) {
               return false;
            } else {
               return var4 != class_1294.field_5918 ? true : var1 || player.method_5809();
            }
         }
      } else {
         return false;
      }
   }

   private static boolean fading(p.h var0) {
      class_6880 var1 = var0.effect();
      if (var1 != null && (var1 != class_1294.field_5918 || player.method_5809())) {
         class_1293 var2 = player.method_6112(var1);
         return var2 == null || var2.method_48557(400);
      } else {
         return false;
      }
   }

   private static boolean offhandWanted() {
      p.h var0 = kit.offhand();
      return module().offhand.enabled() && (var0 == p.h.EMPTY || var0 == p.h.FOOD || var0 == p.h.JUNK) && kit.all(p.h.HEAL) > 0;
   }

   private static r.x refillJob() {
      if (kit.offhand() == p.h.EMPTY && kit.all(p.h.TOTEM) > 0) {
         int var7 = kit.rowSlot(p.h.TOTEM);
         if (var7 < 0) {
            var7 = kit.hotbarSlot(p.h.TOTEM, -1);
         }

         return new r.x(var7, 40);
      } else if (!offhandWanted() || kit.hotbar(p.h.HEAL) <= 0 && kit.rows(p.h.HEAL) <= 1) {
         int var6 = kit.freeHotbarSlot();
         if (var6 >= 0) {
            int var9 = kit.rowSlot(p.h.HEAL);
            if (var9 >= 0 && kit.hotbar(p.h.HEAL) == 0) {
               return new r.x(var9, var6);
            } else {
               for (p.h var16 : new p.h[]{
                  p.h.SPLASH_SPEED,
                  p.h.SPLASH_STRENGTH,
                  p.h.SPLASH_REGEN,
                  p.h.SPLASH_FIRE,
                  p.h.DRINK_SPEED,
                  p.h.DRINK_STRENGTH,
                  p.h.DRINK_REGEN,
                  p.h.DRINK_FIRE
               }) {
                  if (kit.hotbar(var16) == 0 && kit.rows(var16) > 0 && fading(var16) && tick - BUFF_SENT[var16.ordinal()] > 60) {
                     return new r.x(kit.rowSlot(var16), var6);
                  }
               }

               if (kit.hotbar(p.h.FOOD) == 0 && kit.offhand() != p.h.FOOD && kit.rows(p.h.FOOD) > 0 && kit.hotbar(p.h.HEAL) >= 3) {
                  return new r.x(kit.rowSlot(p.h.FOOD), var6);
               } else if (var9 >= 0) {
                  return new r.x(var9, var6);
               } else {
                  for (p.h var17 : new p.h[]{p.h.FOOD, p.h.GAPPLE}) {
                     if (kit.hotbar(var17) == 0 && kit.offhand() != var17 && kit.rows(var17) > 0) {
                        return new r.x(kit.rowSlot(var17), var6);
                     }
                  }

                  return null;
               }
            }
         } else {
            if (kit.hotbar(p.h.HEAL) >= 4) {
               for (p.h var4 : new p.h[]{p.h.SPLASH_SPEED, p.h.SPLASH_STRENGTH, p.h.SPLASH_REGEN}) {
                  if (kit.hotbar(var4) == 0 && kit.rows(var4) > 0 && player.method_6112(var4.effect()) == null && tick - BUFF_SENT[var4.ordinal()] > 60) {
                     for (int var5 = 8; var5 >= 0; var5--) {
                        if (kit.at(var5) == p.h.HEAL) {
                           return new r.x(kit.rowSlot(var4), var5);
                        }
                     }
                  }
               }
            }

            return null;
         }
      } else {
         int var0 = kit.rowSlot(p.h.HEAL);
         if (var0 < 0) {
            for (int var1 = 8; var1 >= 0 && var0 < 0; var1--) {
               if (kit.at(var1) == p.h.HEAL) {
                  var0 = var1;
               }
            }
         }

         return new r.x(var0, 40);
      }
   }

   public static void beforeKeys(class_310 var0) {
      if (driving() && player != null && var0.field_1724 == player && var0.field_1761 != null) {
         if (phase == r.s.ROOM) {
            if (((M1384)var0.field_1690.field_1886).uwuclient$clickCount() == 0 && !dev.uwuclient.packages.duels.oa.r.attackedThisTick(player)) {
               gateClick(var0);
            }
         } else {
            switch (act) {
               case THROW:
                  throwClick(var0);
                  return;
               case CONSUME:
                  if (!holdingUse && inHand(actSlot, actKind) && tick - selectedAt >= 1) {
                     holdingUse = true;
                     var0.field_1690.field_1904.method_23481(true);
                  } else if (holdingUse && !var0.field_1690.field_1904.method_1434()) {
                     var0.field_1690.field_1904.method_23481(true);
                  }

                  return;
               case REFILL:
                  refillClick(var0);
                  return;
               default:
                  if (((M1384)var0.field_1690.field_1886).uwuclient$clickCount() <= 0 && !dev.uwuclient.packages.duels.oa.r.attackedThisTick(player)) {
                     class_1309 var1 = target;
                     if (phase == r.s.FIGHT
                        && var1 != null
                        && !player.method_6115()
                        && tick - selectedAt >= 2
                        && var0.field_1765 instanceof class_3966 var2
                        && var2.method_17782() == var1) {
                        e var7 = module();
                        if (shieldTap) {
                           if (g.autonomousTap(var0, player, var1, var7.friends.enabled())) {
                              devTaps++;
                              lastHit = lastCombat = tick;
                              lastHitSprint = false;
                           }
                        } else if (dev.uwuclient.packages.duels.oa.p.weapon(player.method_6047())
                           && !dev.uwuclient.packages.duels.oa.r.shielded(player, var1, 1)) {
                           boolean var4 = !player.method_24828();
                           boolean var5 = var4 && player.field_6017 > 0.0;
                           if (!critJump || !var4 || var5 || threat || !idle && !(player.method_18798().field_1351 < 0.26)) {
                              if (!holdForCrit || var5) {
                                 boolean var6 = var5 && !player.method_5624() && canCrit() && airTicks() >= 2;
                                 if (dev.uwuclient.packages.duels.oa.r.ticksToCount(player, var1, true, true, var6) == 0) {
                                    clickSprint = player.method_5624() && player.method_7261(0.5F) > 0.9F;
                                    clickCrit = var6;
                                    clickedAt = tick;
                                    n.click(var0);
                                    B0.m74(0);
                                 }
                              }
                           }
                        }
                     }
                  }
            }
         }
      }
   }

   private static void throwClick(class_310 var0) {
      if (inHand(actSlot, actKind) && tick - selectedAt >= 1 && !(player.method_36455() < 82.0F) && !player.method_6115()) {
         if (player.method_24828() || !(player.method_18798().field_1351 > 0.08)) {
            if (actKind != p.h.HEAL || actUrgent || phase != r.s.FIGHT || tick - actSince >= 7 || !(away + parting * 4.0 < 3.2)) {
               if (((M1384)var0.field_1690.field_1904).uwuclient$clickCount() <= 0) {
                  ((M1384)var0.field_1690.field_1904).uwuclient$setClickCount(1);
                  B0.m74(1);
                  useClickedAt = tick;
               }
            }
         }
      }
   }

   private static boolean inHand(int var0, p.h var1) {
      if (var0 == 40) {
         p.h var2 = p.kind(player.method_6047());
         return p.kind(player.method_6079()) == var1 && (var2 == p.h.SWORD || var2 == p.h.AXE || var2 == p.h.EMPTY);
      } else {
         return player.method_31548().method_67532() == var0 && p.kind(player.method_6047()) == var1;
      }
   }

   private static void refillClick(class_310 var0) {
      r.x var1 = refillJob();
      if (var1 != null && var1.from() >= 0 && dev.uwuclient.packages.duels.oa.x.ready(var0, player)) {
         int var2 = var1.from() < 9 ? 36 + var1.from() : var1.from();
         var0.field_1761.method_2906(player.field_7498.field_7763, var2, var1.button(), class_1713.field_7791, player);
         dev.uwuclient.packages.duels.oa.x.clicked(player);
         lastRefillClick = tick;
         actCount++;
         devSwaps++;
         kit = p.read(player);
      }
   }

   private static void gateClick(class_310 var0) {
      if (move != r.z.WALK || !(player.method_33571().method_1022(room.gatePoint()) > 3.2)) {
         if (var0.field_1765 instanceof class_3965 var1
            && var1.method_17783() == class_240.field_1332
            && q.gate(level.method_8320(var1.method_17777()))
            && var1.method_17784().method_1025(player.method_33571()) <= 16.0) {
            n.click(var0);
            B0.m74(0);
            gateHits++;
            devGateHits++;
            nextGateAt = tick + (gateHits < 4 ? 60 : 200);
         }
      }
   }

   private static void afterClick() {
      class_1309 var0 = target;
      if (clickedAt == tick) {
         clickedAt = -1;
         if (var0 != null && !(player.method_7261(0.0F) > 0.3F)) {
            lastHit = lastCombat = tick;
            lastHitSprint = clickSprint;
            boolean var1 = critJump;
            critJump = false;
            devHits++;
            if (clickCrit) {
               devCrits++;
            }

            if (clickSprint) {
               devSprintHits++;
               if (module().sprintReset.enabled()) {
                  tapUntil = tick + 1;
               }

               chaseUntil = tick + 4;
            }

            if (probed == null) {
               probed = var0;
               probedAt = tick;
               probedHealth = var0.method_6032();
            }

            if (qo.DEV && trace) {
               qo.LOGGER
                  .info(
                     "[POT-HIT] t={} away={} sprint={} crit={} ground={} fall={} jump={} since={}",
                     new Object[]{
                        tick,
                        String.format("%.2f", away),
                        clickSprint,
                        clickCrit,
                        player.method_24828(),
                        String.format("%.2f", player.field_6017),
                        var1 ? jumpKind : "-",
                        tick - jumpedAt
                     }
                  );
            }
         }
      }
   }

   private static void afterUse(class_310 var0) {
      if (useClickedAt == tick && act == r.c.THROW) {
         useClickedAt = -1;
         class_1799 var1 = actSlot == 40 ? player.method_6079() : player.method_31548().method_5438(actSlot);
         if (p.kind(var1) != actKind || var1.method_7947() < kit.count(actSlot)) {
            actCount++;
            int var2 = pingTicks();
            if (actKind == p.h.HEAL) {
               landsAt = tick + 4;
               devHeals++;
               PENDING.add(tick + 4 + 6 + 2 * var2);
            } else {
               devBuffs++;
               BUFF_SENT[actKind.ordinal()] = tick;
            }

            thrownKind = actKind;
            carryUntil = tick + 3;
            carryMove = move;
            if (qo.DEV && trace) {
               qo.LOGGER
                  .info(
                     "[POT-THROW] t={} kind={} hp={} away={} pitch={} ground={} vy={} waited={} urgent={} sinceHit={}",
                     new Object[]{
                        tick,
                        actKind,
                        String.format("%.1f", player.method_6032()),
                        String.format("%.2f", away),
                        String.format("%.1f", player.method_36455()),
                        player.method_24828(),
                        String.format("%.2f", player.method_18798().field_1351),
                        tick - actSince,
                        actUrgent,
                        tick - lastHit
                     }
                  );
            }

            act = r.c.NONE;
            actKind = p.h.EMPTY;
            actSlot = -1;
         }
      }
   }

   private static int pingTicks() {
      class_640 var0 = player.field_3944.method_2871(player.method_5667());
      return var0 == null ? 1 : Math.clamp((long)((var0.method_2959() + 49) / 50), 0, 10);
   }

   public static class_10185 input(class_10185 var0) {
      if (driving() && player != null && level != null) {
         afterClick();
         afterUse(class_310.method_1551());
         e var1 = module();
         if (act == r.c.REFILL) {
            return new class_10185(false, false, false, false, false, false, false);
         } else {
            boolean var2 = phase == r.s.FIGHT;
            boolean var3 = act != r.c.NONE || tick <= carryUntil;
            boolean var4 = wantJump && !var3;

            byte var5 = switch (move) {
               case NONE -> 0;
               case PUSH, WALK -> 1;
               case BACK -> -1;
            };
            boolean var6 = move == r.z.PUSH;
            if (var2 && !var3 && tick <= tapUntil && var5 > 0) {
               var5 = 0;
            }

            if (var2 && !var3 && (fallCrit || critJump && !player.method_24828() && player.method_18798().field_1351 < 0.12 && critDue)) {
               var5 = 0;
               var6 = false;
            }

            if (var2
               && !var3
               && jumpReset
               && var1.jumpReset.enabled()
               && player.method_24828()
               && !player.method_6115()
               && t.runway(level, player, toward.method_1021(-1.0), 4.5, 1.25)) {
               var4 = true;
               var5 = 1;
               var6 = true;
            }

            if (player.method_5799() && (var2 || phase == r.s.CARE)) {
               var4 = true;
            }

            int var7 = (var2 || phase == r.s.CARE) && wantStrafe ? strafe : 0;
            double var8 = var2 && target != null && target.method_23318() < player.method_23318() - 1.5 ? 3.2 : 1.25;
            t.y var10 = way(var5, var7, var6, var8);
            if (var10 == null && var7 != 0) {
               strafe = -strafe;
               strafeUntil = tick + 12;
               var10 = way(var5, -var7, var6, var8);
               if (var10 == null) {
                  var10 = way(var5, 0, var6, var8);
               }
            }

            if (var10 == null && var5 < 0) {
               var10 = way(0, strafe, false, var8);
               if (var10 == null) {
                  var10 = way(0, -strafe, false, var8);
               }
            }

            if (var10 == null) {
               return new class_10185(false, false, false, false, var4, false, false);
            } else {
               if (var10.hop() && player.method_24828() && !var3) {
                  var4 = true;
               }

               return new class_10185(var10.forward() > 0, var10.forward() < 0, var10.left() > 0, var10.left() < 0, var4, false, var6 && var10.forward() > 0);
            }
         }
      } else {
         return var0;
      }
   }

   private static t.y way(int var0, int var1, boolean var2, double var3) {
      if (var0 == 0 && var1 == 0) {
         return null;
      } else {
         class_243 var5 = new class_243(toward.field_1350, 0.0, -toward.field_1352);
         class_243 var6 = toward.method_1021(var0).method_1019(var5.method_1021(var1)).method_1029();
         t.y var7 = t.choose(level, player, var6, var2 && var0 > 0, var3);
         return var7 != null && !(var7.score() < 0.25) ? var7 : null;
      }
   }

   public static void frame(class_310 var0) {
      class_746 var1 = player;
      if (driving() && var1 != null && var0.field_1724 == var1 && ready(var0)) {
         double var2 = module().aimSpeed.get();
         boolean var4 = act == r.c.THROW || tick <= carryUntil + 3;
         AIM.frame(var0, var1, var4 ? Math.min(1080.0, var2 * 1.6) : var2);
      } else {
         AIM.reset();
      }
   }

   private static void suspend(class_310 var0) {
      if (driving || phase != r.s.IDLE) {
         AIM.reset();
      }

      if (holdingUse) {
         releaseUse(var0);
      }

      act = r.c.NONE;
      actKind = p.h.EMPTY;
      actSlot = -1;
      driving = false;
      phase = r.s.IDLE;
      move = r.z.NONE;
      critJump = false;
      wantJump = false;
      status = "Paused";
   }

   public static void stop() {
      stop(class_310.method_1551());
   }

   private static void stop(class_310 var0) {
      suspend(var0);
      target = null;
      probed = null;
      lastPosition = null;
      shown = "";
      status = "";
      lastRefillClick = -1000;
      selectedAt = -1000;
      jumpedAt = -1000;
      lastCombat = -1000;
      lastHit = -1000;
      useClickedAt = -1;
      carryUntil = -1;
      chaseUntil = -1;
      tapUntil = -1;
      clickedAt = -1;
      mealAgainAt = 0;
      refillAgainAt = 0;
      quietUntil = 0;
      duds = 0;
      room = q.m.OPEN;
      roomSince = -1;
      scannedAt = -1000;
      nextGateAt = 0;
      gateHits = 0;
      stuck = 0;
      buffNeedSince = -1;
      needSince = -1;
      lastHealth = -1.0F;
      PENDING.clear();
      Arrays.fill(BUFF_SENT, -1000);
   }

   private static void showStatus(e var0) {
      if (var0.status.enabled() && !status.isEmpty()) {
         if (!status.equals(shown) || phase != r.s.IDLE && tick - shownAt >= 40) {
            player.method_7353(class_2561.method_43470(B0.m50("Pot Bot") + " · " + B0.m50(status)), true);
            shown = status;
            shownAt = tick;
         }
      }
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.startsWith("trace;")) {
            trace = Boolean.parseBoolean(var0.substring(6));
         } else if (var0.equals("count")) {
            devTaps = 0;
            devJumps = 0;
            devGateHits = 0;
            devTaken = 0;
            devSprintHits = 0;
            devCrits = 0;
            devLanded = 0;
            devHits = 0;
            devAborts = 0;
            devMeals = 0;
            devSwaps = 0;
            devBuffs = 0;
            devHeals = 0;
            devGiven = 0.0F;
            devHealed = 0.0F;
         } else {
            qo.LOGGER
               .info(
                  "[POT-QA] phase={} status={} driving={} target={} hits={} landed={} crits={} sprintHits={} taken={} jumps={} heals={} healed={} given={} buffs={} swaps={} meals={} aborts={} hotbarHeals={} rowHeals={} pending={} shieldTaps={} gateHits={} room={} places={} gate={} duds={} health={} food={}",
                  new Object[]{
                     phase,
                     status,
                     driving,
                     target == null ? "none" : target.method_5477().getString(),
                     devHits,
                     devLanded,
                     devCrits,
                     devSprintHits,
                     devTaken,
                     devJumps,
                     devHeals,
                     String.format("%.1f", devHealed),
                     String.format("%.1f", devGiven),
                     devBuffs,
                     devSwaps,
                     devMeals,
                     devAborts,
                     kit.hotbar(p.h.HEAL),
                     kit.rows(p.h.HEAL),
                     PENDING.size(),
                     devTaps,
                     devGateHits,
                     room.closed(),
                     room.places(),
                     room.gate(),
                     duds,
                     player == null ? -1.0F : player.method_6032(),
                     player == null ? -1 : player.method_7344().method_7586()
                  }
               );
         }
      }
   }

private static enum c {
      NONE,
      THROW,
      CONSUME,
      REFILL;

}

   private static enum s {
      IDLE,
      ROOM,
      CARE,
      FIGHT;

}

   private record x(int from, int button) {
}

   private static enum z {
      NONE,
      PUSH,
      BACK,
      WALK;

}
}
