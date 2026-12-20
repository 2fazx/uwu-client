package dev.uwuclient.packages.duels.o_.t;

import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.o.d;
import dev.uwuclient.o_.t.f;
import dev.uwuclient.packages.duels.oa.p;
import dev.uwuclient.packages.duels.oa.r;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10185;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public final class w {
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
   private static final int LEND = 40;
   private static final int FOE_CHARGE = 9;
   private static final n AIM = new n();
   private static class_746 player;
   private static class_638 level;
   private static int tick;
   private static w.a phase = w.a.IDLE;
   private static boolean driving;
   private static String status = NativeModuleVault.literal(w.class, "psPdLlqruKy+hN10o8krzmWroWpmVjDl80qwag==");
   private static String shown = NativeModuleVault.literal(w.class, "kLVxTo52An5zC8+WM06g3W20MlMzVkZxyParXg==");
   private static int shownAt;
   private static class_243 lastPosition;
   private static class_1309 target;
   private static class_243 toward = new class_243(0.0, 0.0, 1.0);
   private static double reach = 3.0;
   private static double away;
   private static double gap;
   private static boolean shieldTap;
   private static class_1309 swinger;
   private static int foeSwungAt = -1000;
   private static int hurtAt = -1000;
   private static boolean threat;
   private static int lastHit = -1000;
   private static int lastCombat = -1000;
   private static int clickedAt = -1;
   private static int selectedAt = -1000;
   private static int otherSlot = -1;
   private static int otherSince;
   private static boolean clickSprint;
   private static boolean clickCrit;
   private static int tapUntil = -1;
   private static int chaseUntil = -1;
   private static boolean critJump;
   private static boolean fallCrit;
   private static boolean critDue;
   private static boolean idle;
   private static boolean holdForCrit;
   private static String jumpKind = NativeModuleVault.literal(w.class, "NdhK47ISqOQt/pHGK5ReB5AhCzO+66pkV+IYwQ==");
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
   private static b.z room = b.z.OPEN;
   private static int roomSince = -1;
   private static int scannedAt = -1000;
   private static int gateHits;
   private static int nextGateAt;
   private static w.h move = w.h.NONE;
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

   private w() {
   }

   private static f module() {
      return (f)y.BOT_SWORD;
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
         stop();
         player = var0.field_1724;
         level = var0.field_1687;
      }

      f var1 = module();
      if (var1.enabled()) {
         for (v var5 : f.competitors()) {
            if (var5.enabled()) {
               var1.setEnabled(false);
               d.push(var1.name(), "Disabled", var1.icon(), false);
               return;
            }
         }

         if (ready(var0) && !manual(var0)) {
            plan(var0, var1);
            showStatus(var1);
            if (qo.DEV && trace && phase != w.a.IDLE) {
               qo.LOGGER
                  .info(
                     "[SWORD-TRACE] t={} {} {} away={} wait={} ground={} sprint={} vy={} hurt={} crit={} tap={} foeHurt={}",
                     new Object[]{
                        tick,
                        phase,
                        move,
                        String.format("%.2f", away),
                        target == null ? -1 : r.ticksToCount(player, target, true, true, false),
                        player.method_24828(),
                        player.method_5624(),
                        String.format("%.3f", player.method_18798().field_1351),
                        player.field_6235,
                        critJump,
                        tick <= tapUntil,
                        target == null ? -1 : target.field_6235
                     }
                  );
            }
         } else {
            suspend();
         }
      } else {
         if (driving || phase != w.a.IDLE) {
            stop();
         }
      }
   }

   private static boolean ready(class_310 var0) {
      return player != null
         && level != null
         && var0.field_1761 != null
         && p.playing(var0)
         && player.method_5805()
         && !player.method_7325()
         && !player.method_68878()
         && !player.method_6113()
         && !player.method_5765()
         && !player.method_6128()
         && var0.method_1560() == player
         && !y.FREECAM.blocksBots()
         && !B0.m40()
         && player.field_7512 == player.field_7498;
   }

   private static boolean manual(class_310 var0) {
      return var0.field_1690.field_1886.method_1434()
         || var0.field_1690.field_1904.method_1434()
         || ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0
         || ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() > 0;
   }

   private static void plan(class_310 var0, f var1) {
      driving = false;
      move = w.h.NONE;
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
         moved();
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
      int var3 = slot(class_3489.field_42611);
      if (var3 >= 0 && !lobbyItem(player.method_31548().method_5438(var3))) {
         if (tick - scannedAt >= 10) {
            scannedAt = tick;
            room = b.scan(level, player);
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
            if (var4 == null) {
               idle("Looking for an opponent");
            } else if (duds < 4 || tick >= quietUntil && !(player.method_5858(var4) > 36.0)) {
               fight(var0, var1, var3, var4);
            } else {
               idle("PvP is off here");
            }
         } else {
            target = null;
            startRoom(var0, var1);
         }
      } else {
         target = null;
         roomSince = -1;
         room = b.z.OPEN;
         idle("Waiting for a kit");
      }
   }

   private static int slot(class_6862<class_1792> var0) {
      class_1661 var1 = player.method_31548();
      int var2 = var1.method_67532();
      if (var1.method_5438(var2).method_31573(var0)) {
         return var2;
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var1.method_5438(var3).method_31573(var0)) {
               return var3;
            }
         }

         return -1;
      }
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

   private static void moved() {
      AIM.reset();
      critJump = false;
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
      room = b.z.OPEN;
      stuck = 0;
   }

   private static void idle(String var0) {
      phase = w.a.IDLE;
      status = var0;
      critJump = false;
      AIM.none();
   }

   private static void startRoom(class_310 var0, f var1) {
      phase = w.a.ROOM;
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
               move = w.h.WALK;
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

   private static class_1309 pick(class_310 var0, f var1) {
      double var2 = var1.range.get();
      class_243 var4 = player.method_33571();
      class_1309 var5 = null;
      double var6 = Double.MAX_VALUE;

      for (class_1309 var9 : level.method_8390(class_1309.class, player.method_5829().method_1014(var2), var0x -> var0x != player)) {
         if (p.fightable(player, var9, true, false) && !p.friendly(player, var9, var1.friends.enabled())) {
            double var10 = player.method_5739(var9);
            if (!(var10 > var2)) {
               double var12 = var10 - (var9 == target ? 4.0 : 0.0) + (p.visible(var0, player, var4, var9.method_5829()) ? 0.0 : 16.0);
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

   private static void fight(class_310 var0, f var1, int var2, class_1309 var3) {
      phase = w.a.FIGHT;
      driving = true;
      AIM.track(var3);
      class_243 var4 = player.method_33571();
      class_243 var5 = new class_243(var3.method_23317() - player.method_23317(), 0.0, var3.method_23321() - player.method_23321());
      gap = var5.method_1033();
      toward = gap < 1.0E-4 ? toward : var5.method_1021(1.0 / gap);
      reach = player.method_76693().method_76739(player);
      away = Math.sqrt(var3.method_5829().method_49271(var4));
      boolean var6 = var1.shields.enabled() && r.shielded(player, var3, 1);
      int var7 = var6 ? slot(class_3489.field_42612) : -1;
      shieldTap = var7 >= 0 && g.autonomousNeedsTap(var0, player, var3);
      int var8 = shieldTap ? var7 : var2;
      class_1661 var9 = player.method_31548();
      int var10 = var9.method_67532();
      boolean var11 = false;
      if (var10 == var8) {
         otherSlot = -1;
      } else {
         if (var10 != otherSlot) {
            otherSlot = var10;
            otherSince = tick;
         }

         var11 = player.method_6115() || !p.weapon(var9.method_5438(var10)) && tick - otherSince < 40;
         if (!var11) {
            var9.method_61496(var8);
            selectedAt = tick;
            otherSlot = -1;
         }
      }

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

      boolean var12 = tick - foeSwungAt >= 9;
      boolean var13 = tick - foeSwungAt > 30;
      class_243 var14 = new class_243(var3.method_23317() - var3.field_6014, 0.0, var3.method_23321() - var3.field_5969);
      idle = var13 && (var14.method_1027() < 0.010000000000000002 || tick - lastHit <= 20);
      threat = var12 && !idle && Math.sqrt(player.method_5829().method_49271(var3.method_33571())) < reach + 0.3;
      if (critJump && (tick - jumpedAt > 14 || player.method_24828() && tick - jumpedAt > 2)) {
         critJump = false;
      }

      if (tick >= strafeUntil) {
         strafe = -strafe;
         strafeUntil = tick + 10 + ThreadLocalRandom.current().nextInt(22);
      }

      int var15 = r.ticksToCount(player, var3, true, true, false);
      double var17 = Math.clamp(0.26 - var14.method_1026(toward), 0.04, 0.6);
      double var19 = away - (reach - 0.15);
      int var21 = var19 <= 0.0 ? 0 : (int)Math.ceil(var19 / var17);
      int var22 = var19 <= 0.0 ? 0 : arriveTick(var3, -var14.method_1026(toward));
      if (var11 || player.method_6115()) {
         move = away < reach + 2.0 ? w.h.BACK : w.h.NONE;
         status = "Keeping away";
      } else if (tick <= tapUntil) {
         move = away < reach - 0.4 ? w.h.BACK : w.h.NONE;
         status = "Fighting";
      } else if (critJump) {
         move = away > reach - 0.5 ? w.h.PUSH : (away < reach - 0.9 ? w.h.BACK : w.h.NONE);
         status = "Fighting";
      } else if (var15 > 3 && away < reach - 1.3 && tick > chaseUntil && !shieldTap) {
         move = w.h.BACK;
         status = "Fighting";
      } else {
         move = w.h.PUSH;
         status = away > reach + 2.5 ? "Closing in" : (shieldTap ? "Breaking the shield" : "Fighting");
      }

      wantStrafe = var1.strafe.enabled() && away < reach + 2.0 && var15 > 3;
      if (!critJump && !shieldTap && player.method_24828() && tick > tapUntil && !player.method_6115()) {
         int var23 = Math.max(var15, var21);
         boolean var24 = tick - foeSwungAt >= 2 && tick - foeSwungAt <= 4 && hurtAt < foeSwungAt - 1;
         boolean var25 = var1.crits.is("Always") && away < reach + 3.0;
         boolean var26 = !var1.crits.is("Off");
         boolean var27 = var26 && idle && var19 <= 0.4 && var15 <= 8;
         boolean var28 = var13 || tick + var22 - foeSwungAt <= 10;
         int var29 = -var14.method_1026(toward) > 0.1 ? 10 : 9;
         boolean var30 = var26
            && move == w.h.PUSH
            && player.method_5624()
            && var19 > 1.5
            && var22 >= var29 - 1
            && var22 <= var29
            && var15 <= var22 + 1
            && var28;
         if ((var25 || var27 || var30 || wantsCrit(var1, var3, var24) && var23 <= 8 && var23 >= (var24 ? 3 : 7)) && canCrit() && headroom()) {
            wantJump = true;
            critJump = true;
            jumpedAt = tick;
            devJumps++;
            jumpKind = var27 ? "chain" : (var30 ? "arrive" : (var25 ? "hop" : "free"));
         } else if (move == w.h.PUSH && gap > 10.0 && player.method_5624() && var19 >= 6.2 + 20.0 * Math.max(0.0, -var14.method_1026(toward))) {
            wantJump = true;
         }
      }

      holdForCrit = idle && !var1.crits.is("Off") && !shieldTap && canCrit() && headroom();
      fallCrit = !var1.crits.is("Off")
         && !player.method_24828()
         && var15 <= 4
         && var19 <= 0.6
         && player.method_18798().field_1351 < 0.12
         && canCrit()
         && airTicks() >= var15 + 2;
      critDue = var15 <= 6 && var19 <= 2.5;
      if (move == w.h.PUSH && player.field_5976 && player.method_24828()) {
         if (++stuck > 6) {
            wantJump = true;
            stuck = 0;
         }
      } else {
         stuck = 0;
      }
   }

   private static boolean wantsCrit(f var0, class_1309 var1, boolean var2) {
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

   public static void beforeKeys(class_310 var0) {
      if (driving() && player != null && var0.field_1724 == player && var0.field_1761 != null) {
         if (((M1384)var0.field_1690.field_1886).uwuclient$clickCount() <= 0 && !r.attackedThisTick(player)) {
            if (phase == w.a.ROOM) {
               gateClick(var0);
            } else {
               class_1309 var1 = target;
               if (phase == w.a.FIGHT
                  && var1 != null
                  && !player.method_6115()
                  && tick - selectedAt >= 2
                  && var0.field_1765 instanceof class_3966 var2
                  && var2.method_17782() == var1) {
                  f var7 = module();
                  if (shieldTap) {
                     if (g.autonomousTap(var0, player, var1, var7.friends.enabled())) {
                        devTaps++;
                        lastHit = lastCombat = tick;
                     }
                  } else if (p.weapon(player.method_6047()) && !r.shielded(player, var1, 1)) {
                     boolean var4 = !player.method_24828();
                     boolean var5 = var4 && player.field_6017 > 0.0;
                     if (!critJump || !var4 || var5 || threat || !idle && !(player.method_18798().field_1351 < 0.26)) {
                        if (!holdForCrit || var5) {
                           boolean var6 = var5 && !player.method_5624() && canCrit() && airTicks() >= 2;
                           if (r.ticksToCount(player, var1, true, true, var6) == 0) {
                              clickSprint = player.method_5624() && player.method_7261(0.5F) > 0.9F;
                              clickCrit = var6;
                              clickedAt = tick;
                              dev.uwuclient.packages.duels.oa.n.click(var0);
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

   private static void gateClick(class_310 var0) {
      if (move != w.h.WALK || !(player.method_33571().method_1022(room.gatePoint()) > 3.2)) {
         if (var0.field_1765 instanceof class_3965 var1
            && var1.method_17783() == class_240.field_1332
            && b.gate(level.method_8320(var1.method_17777()))
            && var1.method_17784().method_1025(player.method_33571()) <= 16.0) {
            dev.uwuclient.packages.duels.oa.n.click(var0);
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
            }

            if (clickSprint) {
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
                     "[SWORD-HIT] t={} away={} sprint={} crit={} ground={} fall={} jump={} since={}",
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

   public static class_10185 input(class_10185 var0) {
      if (driving() && player != null && level != null) {
         afterClick();
         f var1 = module();
         boolean var2 = wantJump;

         byte var3 = switch (move) {
            case NONE -> 0;
            case PUSH, WALK -> 1;
            case BACK -> -1;
         };
         boolean var4 = move == w.h.PUSH;
         if (phase == w.a.FIGHT && tick <= tapUntil && var3 > 0) {
            var3 = 0;
         }

         if (phase == w.a.FIGHT && (fallCrit || critJump && !player.method_24828() && player.method_18798().field_1351 < 0.12 && critDue)) {
            var3 = 0;
            var4 = false;
         }

         if (phase == w.a.FIGHT && jumpReset && var1.jumpReset.enabled() && player.method_24828() && !player.method_6115()) {
            var2 = true;
            var3 = 1;
            var4 = true;
         }

         if (player.method_5799() && phase == w.a.FIGHT) {
            var2 = true;
         }

         int var5 = phase == w.a.FIGHT && wantStrafe ? strafe : 0;
         double var6 = phase == w.a.FIGHT && target != null && target.method_23318() < player.method_23318() - 1.5 ? 3.2 : 1.25;
         dev.uwuclient.packages.duels.o_.t.h.c var8 = way(var3, var5, var4, var6);
         if (var8 == null && var5 != 0) {
            strafe = -strafe;
            strafeUntil = tick + 12;
            var8 = way(var3, -var5, var4, var6);
            if (var8 == null) {
               var8 = way(var3, 0, var4, var6);
            }
         }

         if (var8 == null) {
            return new class_10185(false, false, false, false, var2, false, false);
         } else {
            if (var8.hop() && player.method_24828()) {
               var2 = true;
            }

            return new class_10185(var8.forward() > 0, var8.forward() < 0, var8.left() > 0, var8.left() < 0, var2, false, var4 && var8.forward() > 0);
         }
      } else {
         return var0;
      }
   }

   private static dev.uwuclient.packages.duels.o_.t.h.c way(int var0, int var1, boolean var2, double var3) {
      if (var0 == 0 && var1 == 0) {
         return null;
      } else {
         class_243 var5 = new class_243(toward.field_1350, 0.0, -toward.field_1352);
         class_243 var6 = toward.method_1021(var0).method_1019(var5.method_1021(var1)).method_1029();
         dev.uwuclient.packages.duels.o_.t.h.c var7 = dev.uwuclient.packages.duels.o_.t.h.choose(level, player, var6, var2 && var0 > 0, var3);
         return var7 != null && !(var7.score() < 0.25) ? var7 : null;
      }
   }

   public static void frame(class_310 var0) {
      class_746 var1 = player;
      if (driving() && var1 != null && var0.field_1724 == var1 && ready(var0)) {
         AIM.frame(var0, var1, module().aimSpeed.get());
      } else {
         AIM.reset();
      }
   }

   private static void suspend() {
      if (driving || phase != w.a.IDLE) {
         AIM.reset();
      }

      driving = false;
      phase = w.a.IDLE;
      move = w.h.NONE;
      critJump = false;
      wantJump = false;
      status = "Paused";
   }

   public static void stop() {
      suspend();
      target = null;
      probed = null;
      lastPosition = null;
      shown = "";
      status = "";
      selectedAt = -1000;
      jumpedAt = -1000;
      lastCombat = -1000;
      lastHit = -1000;
      chaseUntil = -1;
      tapUntil = -1;
      clickedAt = -1;
      quietUntil = 0;
      duds = 0;
      room = b.z.OPEN;
      roomSince = -1;
      scannedAt = -1000;
      nextGateAt = 0;
      gateHits = 0;
      stuck = 0;
   }

   private static void showStatus(f var0) {
      if (var0.status.enabled() && !status.isEmpty()) {
         if (!status.equals(shown) || phase != w.a.IDLE && tick - shownAt >= 40) {
            player.method_7353(class_2561.method_43470(B0.m50("Sword Bot") + " · " + B0.m50(status)), true);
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
         } else {
            qo.LOGGER
               .info(
                  "[SWORD-QA] phase={} status={} driving={} target={} hits={} landed={} crits={} sprintHits={} taken={} jumps={} shieldTaps={} gateHits={} room={} places={} gate={} duds={} health={}",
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
                     devTaps,
                     devGateHits,
                     room.closed(),
                     room.places(),
                     room.gate(),
                     duds,
                     player == null ? -1.0F : player.method_6032()
                  }
               );
         }
      }
   }

private static enum a {
      IDLE,
      ROOM,
      FIGHT;

}

   private static enum h {
      NONE,
      PUSH,
      BACK,
      WALK;

}
}
