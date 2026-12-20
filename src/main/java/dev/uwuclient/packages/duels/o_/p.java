package dev.uwuclient.packages.duels.o_;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.o_.z;
import dev.uwuclient.oe.h;
import dev.uwuclient.qu.s;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;
import net.minecraft.class_10185;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_433;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8150;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class p {
   private static final int FRESH = 200;
   private static final double REACH = 4.0;
   private static final double HITBOX_REACH = 2.9;
   private static final int TRIES = 4;
   private static final int ADVANCE_TICKS = 300;
   private static final int REMEMBER = 3600;
   private static final int CALM = 600;
   private static final class_10185 STILL = new class_10185(false, false, false, false, false, false, false);
   private static final h MOTION = new h();
   private static final s.m HELD = new s.m();
   private static class_746 player;
   private static class_638 level;
   private static int tick;
   private static p.t phase = p.t.NONE;
   private static z owner;
   private static boolean driving;
   private static class_10185 keys = STILL;
   private static c.m target;
   private static class_243 origin;
   private static class_243 facing;
   private static class_243 lastPosition;
   private static class_243 look;
   private static int promptAt = -1000;
   private static int gatePromptAt = -1000;
   private static int since;
   private static int phaseSince;
   private static int scannedAt = -1000;
   private static int hitAt = -1000;
   private static int calmFrom = -1000;
   private static int calmUntil;
   private static int hits;
   private static int stuck;
   private static int onGate;
   private static int manualUntil;
   private static int placedAt = -1000;
   private static float placedYaw;
   private static int gaveUp;
   private static int flips;
   private static boolean prompted;
   private static boolean confirmed;
   private static boolean closedSeen;
   private static class_2338 readiedGate;
   private static int readiedHits;
   private static int readiedAt;
   private static boolean readiedConfirmed;
   private static class_243 advanceDir = class_243.field_1353;
   private static float lastYaw;
   private static float lastPitch;
   private static long lastFrame;
   private static String status = NativeModuleVault.literal(p.class, "+940okzu90kv7W96xdIJxk0xblLRgsYxNiGKXg==");
   private static String shown = NativeModuleVault.literal(p.class, "CWf7PlJ2Oizvblo5OKuwiG12FdRXeskasOZ7QQ==");
   private static int shownAt;

   private p() {
   }

   public static boolean holds() {
      z var0 = owner;
      return phase != p.t.NONE && var0 != null && var0.enabled();
   }

   public static boolean driving() {
      return driving && holds() && (phase == p.t.WALK || phase == p.t.HIT || phase == p.t.ADVANCE);
   }

   public static String status() {
      return phase == p.t.NONE ? "" : status;
   }

   private static z owner() {
      for (z var1 : List.of(y.BOT_SWORD, y.BOT_POT, y.BOT_CRYSTAL, y.BOT_SPEAR_MACE, y.MACE_BOT, y.UHC_BOT)) {
         if (var1.enabled() && !var1.blank() && flag(var1, "ready", "ready_up")) {
            return var1;
         }
      }

      return null;
   }

   private static boolean flag(z var0, String... var1) {
      return flag(var0, false, var1);
   }

   private static boolean flag(z var0, boolean var1, String... var2) {
      for (String var6 : var2) {
         if (var0.setting(var6) instanceof v var7) {
            return var7.enabled();
         }
      }

      return var1;
   }

   private static double number(z var0, String var1, double var2) {
      return var0.setting(var1) instanceof dev.uwuclient.eb.k.t var5 ? var5.get() : var2;
   }

   private static String label(z var0) {
      String var1 = var0.id();

      return switch (var1) {
         case "bot_sword" -> "Sword Bot";
         case "bot_pot" -> "Pot Bot";
         case "bot_crystal" -> "Crystal Bot";
         default -> var0.name();
      };
   }

   public static void tick(class_310 var0) {
      tick++;
      if (var0.field_1724 != player || var0.field_1687 != level) {
         moved(null);
         player = var0.field_1724;
         level = var0.field_1687;
         lastPosition = null;
      }

      driving = false;
      keys = STILL;
      z var1 = owner();
      if (var1 != owner && phase != p.t.NONE) {
         end(var1 == null ? "the bot is off" : "another bot");
      }

      owner = var1;
      if (player != null && level != null) {
         class_243 var2 = player.method_73189();
         boolean var3 = false;
         if (lastPosition == null || var2.method_1025(lastPosition) > 64.0) {
            if (lastPosition != null) {
               var3 = remembered() || phase == p.t.READY && hits > 0;
               moved("moved by the server");
            }

            placedAt = tick;
            placedYaw = player.method_36454();
         }

         lastPosition = var2;
         if (var1 != null && var0.field_1761 != null) {
            if (var3) {
               advance(var1, class_243.method_1030(0.0F, placedYaw), "put in the arena");
            }

            if (!player.method_5805() || player.method_7325() || player.method_68878()) {
               end("not playing");
            } else if (player.field_6235 > 0) {
               end("hurt");
               readiedGate = null;
               calm();
            } else {
               if (phase != p.t.ADVANCE && tick - scannedAt >= (phase == p.t.NONE ? 10 : 5) && player.method_24828()) {
                  scannedAt = tick;
                  scan();
               }

               if (phase != p.t.NONE) {
                  if (manual(var0)) {
                     manualUntil = tick + 10;
                  }

                  plan(var1, ready(var0) && tick >= manualUntil);
                  show(var1);
               }
            }
         }
      }
   }

   private static void scan() {
      boolean var0 = tick - gatePromptAt < 200;
      if (phase == p.t.NONE) {
         if (tick >= calmUntil || gatePromptAt > calmFrom) {
            k.n var7 = k.scan(level, player, !var0);
            if (var7 != null && (var0 || var7.closed())) {
               float var9 = tick - placedAt < 600 ? placedYaw : player.method_36454();
               class_243 var10 = class_243.method_1030(0.0F, var9);
               c.m var11 = c.find(level, player, var10, player.method_73189(), var7, null);
               if (var11 != null && !opponentOn(var7, var11)) {
                  target = var11;
                  origin = player.method_73189();
                  facing = var10;
                  since = tick;
                  flips = 0;
                  gaveUp = 0;
                  hits = 0;
                  hitAt = -1000;
                  prompted = var0 || tick - promptAt < 200;
                  confirmed = false;
                  closedSeen = var11.closes(player.method_23318());
                  log(
                     "room: closed={} asked={} gate={} at {} {} members={} closes={} hitbox={}",
                     var7.closed(),
                     var0,
                     var11.kind(),
                     text(var11.centre()),
                     size(var11),
                     var11.members(),
                     closedSeen,
                     var11.entity() != null
                  );
                  if (remembered() && readiedGate.method_19455(class_2338.method_49638(var11.centre())) <= 6) {
                     hits = readiedHits;
                     hitAt = readiedAt;
                     confirmed = readiedConfirmed;
                     enter(p.t.READY);
                  } else {
                     enter(p.t.WAIT);
                  }
               }
            }
         }
      } else {
         c.m var1 = target;
         if (var1 != null && facing != null && origin != null) {
            if (player.method_73189().method_1022(origin) > 12.0) {
               boolean var8 = hits > 0;
               end("left the room");
               readiedGate = null;
               if (var8) {
                  gatePromptAt = -1000;
                  promptAt = -1000;
                  calm();
               }
            } else {
               k.n var2 = k.scan(level, player, false);
               if (var2 != null || var1.kind() != c.u.BLOCK) {
                  c.m var3 = c.find(level, player, facing, origin, var2, var1);
                  boolean var4 = var3 == null || !var3.same(var1) || var1.kind() == c.u.BLOCK && var3.members() < Math.max(1, var1.members() / 2);
                  if (!var4 && var3.closes(origin.field_1351)) {
                     closedSeen = true;
                  }

                  if (var4 || closedSeen && !var3.closes(origin.field_1351)) {
                     boolean var5 = hits > 0;
                     end(var4 ? "the gate is gone" : "the gate opened");
                     readiedGate = null;
                     calm();
                     z var6 = owner;
                     if (var5 && var6 != null) {
                        advance(var6, new class_243(-var1.normal().field_1352, 0.0, -var1.normal().field_1350), "through the gate");
                     }
                  } else if (var2 != null && opponentOn(var2, var3)) {
                     end("someone to fight on this floor");
                     readiedGate = null;
                     calm();
                  } else {
                     if (var0) {
                        prompted = true;
                     }

                     target = var3;
                  }
               }
            }
         } else {
            end("lost the gate");
         }
      }
   }

   private static boolean opponentOn(k.n var0, c.m var1) {
      for (class_1297 var3 : level.method_8335(player, player.method_5829().method_1009(14.0, 6.0, 14.0))) {
         if (var3 instanceof class_1309 var4
            && var4.method_5805()
            && dev.uwuclient.packages.duels.oa.p.fightable(player, var4, true, false)
            && var0.below(var4.method_73189())
            && var1.before(var4.method_73189()) > -0.3) {
            return true;
         }
      }

      return false;
   }

   private static void plan(z var0, boolean var1) {
      look = null;
      if (phase == p.t.ADVANCE) {
         advanceStep(var0, var1);
      } else {
         if (phase == p.t.WAIT) {
            status = "Waiting room: readying up in a moment";
            if (tick - since < (int)Math.round(number(var0, "ready_delay", 2.5) * 20.0)) {
               return;
            }

            enter(p.t.WALK);
         }

         if (phase == p.t.READY) {
            status = hits > 0 ? "Ready: waiting for the match" : "Can't reach the start gate: hit it yourself";
            if (!again()) {
               return;
            }

            log("again: hits={} promptAt={} hitAt={} tick={}", hits, promptAt, hitAt, tick);
            enter(p.t.WALK);
         }

         c.m var2 = target;
         if (var1 && var2 != null) {
            class_243 var3 = player.method_33571();
            class_243 var4 = var2.aim(var3);
            class_243 var5 = var2.stand(var4, player.method_23318());
            class_243 var6 = phase == p.t.HIT && var2.kind() != c.u.BLOCK ? var2.square(var4, player.method_73189()) : var4;
            look = var6;
            driving = true;
            double var7 = Math.sqrt(sqr(var5.field_1352 - player.method_23317()) + sqr(var5.field_1350 - player.method_23321()));
            double var9 = reach(var2);
            double var11 = meet(var2, var3, var6);
            boolean var13 = clear(var2, var3, var6, var11);
            boolean var14 = Math.abs(var2.along(var5, player.method_73189())) < 0.2 && var2.before(player.method_73189()) > 0.6;
            if (phase == p.t.WALK) {
               status = "Walking to the start gate";
               boolean var15 = var7 < 0.25 || var14 && var13 && var11 <= 2.2;
               if (!var15 && (stuck <= 40 || !var13 || !(var11 <= var9 - 0.2))) {
                  if (stuck > 100) {
                     giveUp("no way to the gate: " + String.format(Locale.ROOT, "%.2f", var11) + " clear=" + var13);
                     return;
                  } else {
                     walk(var5);
                     return;
                  }
               }

               enter(p.t.HIT);
            }

            status = "Hitting the start gate";
            keys = STILL;
            if (var13 && !(var11 > var9)) {
               if (tick - phaseSince > 100) {
                  giveUp("the view never settled on the gate");
               }
            } else if (tick - phaseSince > 20) {
               if (++flips > 3) {
                  giveUp("the gate keeps going out of reach");
                  return;
               }

               enter(p.t.WALK);
               stuck = 41;
            }
         }
      }
   }

   private static double sqr(double var0) {
      return var0 * var0;
   }

   private static double reach(c.m var0) {
      return var0.kind() == c.u.INTERACTION ? 2.9 : 4.0;
   }

   private static double meet(c.m var0, class_243 var1, class_243 var2) {
      Optional<class_243> var3 = var0.meet(var1, var2);
      return var3.map(var1::method_1022).orElse(var1.method_1022(var2) + 10.0);
   }

   private static boolean clear(c.m var0, class_243 var1, class_243 var2, double var3) {
      class_3965 var5 = level.method_17742(new class_3959(var1, var2, class_3960.field_17559, class_242.field_1348, player));
      if (var5.method_17783() != class_240.field_1332) {
         return true;
      } else {
         return var0.kind() == c.u.BLOCK && k.gate(level.method_8320(var5.method_17777())) ? true : var5.method_17784().method_1022(var1) >= var3 - 0.05;
      }
   }

   private static void advance(z var0, class_243 var1, String var2) {
      if (flag(var0, true, "advance") && moves(var0) && !(var1.method_1027() < 1.0E-6)) {
         advanceDir = var1.method_1029();
         origin = player.method_73189();
         log(
            "into the arena ({}): heading {}",
            var2,
            String.format(Locale.ROOT, "%.0f", Math.toDegrees(Math.atan2(-advanceDir.field_1352, advanceDir.field_1350)))
         );
         enter(p.t.ADVANCE);
      }
   }

   private static boolean moves(z var0) {
      if ((var0.setting("move_mode") != null ? var0.setting("move_mode") : var0.setting("movement_mode")) instanceof dev.uwuclient.eb.k.y var3) {
         return var3.is("Automatic");
      } else {
         return var0.setting("movement") instanceof v var1 ? var1.enabled() : true;
      }
   }

   private static void advanceStep(z var0, boolean var1) {
      status = "Walking into the arena";
      double var2 = number(var0, "range", number(var0, "search_range", 64.0));
      if (opponentWithin(var2)) {
         end("an opponent within " + (int)var2 + " blocks");
      } else if (tick - phaseSince > 300) {
         end("nobody ahead");
      } else if (var1) {
         class_243 var4 = player.method_33571();
         look = var4.method_1019(advanceDir.method_1021(16.0));
         driving = true;
         class_243 var5 = player.method_73189();
         class_2338 var6 = class_2338.method_49637(
            var5.field_1352 + advanceDir.field_1352 * 0.9, var5.field_1351 + 0.2, var5.field_1350 + advanceDir.field_1350 * 0.9
         );
         if (k.passable(level, var6) && !k.groundBelow(level, var6)) {
            end("an edge ahead");
         } else {
            double var7 = player.method_36454() * (float) (Math.PI / 180.0);
            double var9 = advanceDir.field_1352 * -Math.sin(var7) + advanceDir.field_1350 * Math.cos(var7);
            double var11 = advanceDir.field_1352 * Math.cos(var7) + advanceDir.field_1350 * Math.sin(var7);
            boolean var13 = player.method_24828() && player.field_5976;
            s.m var14 = HELD.update(tick, var9, var11, 0.38);
            keys = new class_10185(var14.forward(), var14.back(), var14.left(), var14.right(), var13, false, var9 > 0.9);
            class_243 var15 = player.method_18798();
            if (tick - phaseSince > 10) {
               stuck = var15.field_1352 * var15.field_1352 + var15.field_1350 * var15.field_1350 < 4.0E-4 ? stuck + 1 : 0;
            }

            if (stuck > 30) {
               end("a wall ahead");
            }
         }
      }
   }

   private static boolean opponentWithin(double var0) {
      for (class_1297 var3 : level.method_8335(player, player.method_5829().method_1014(var0))) {
         if (var3 instanceof class_1309 var4
            && var4.method_5805()
            && dev.uwuclient.packages.duels.oa.p.fightable(player, var4, true, false)
            && !dev.uwuclient.packages.duels.oa.p.friendly(player, var4)
            && player.method_5739(var4) <= var0) {
            return true;
         }
      }

      return false;
   }

   private static void giveUp(String var0) {
      gaveUp++;
      log("gave up ({}): {}", gaveUp, var0);
      enter(p.t.READY);
   }

   private static boolean again() {
      if (hits == 0) {
         return gaveUp > 0 && gaveUp < 3 && tick - phaseSince >= 100;
      } else if (confirmed || hits >= 4 || tick - hitAt < 60) {
         return false;
      } else {
         return promptAt > hitAt + 20 ? true : !prompted && hits < 2 && tick - hitAt >= 100;
      }
   }

   private static void walk(class_243 var0) {
      class_243 var1 = player.method_73189();
      double var2 = var0.field_1352 - var1.field_1352;
      double var4 = var0.field_1350 - var1.field_1350;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (!(var6 < 0.001)) {
         double var8 = player.method_36454() * (float) (Math.PI / 180.0);
         double var10 = (var2 * -Math.sin(var8) + var4 * Math.cos(var8)) / var6;
         double var12 = (var2 * Math.cos(var8) + var4 * Math.sin(var8)) / var6;
         boolean var14 = player.method_24828() && (player.field_5976 || stuck > 10 && stuck % 10 == 0);
         s.m var15 = HELD.update(tick, var10, var12, 0.38);
         keys = new class_10185(var15.forward(), var15.back(), var15.left(), var15.right(), var14, false, false);
         class_243 var16 = player.method_18798();
         if (tick - phaseSince > 5) {
            stuck = var16.field_1352 * var16.field_1352 + var16.field_1350 * var16.field_1350 < 4.0E-4 ? stuck + 1 : 0;
         }
      }
   }

   private static void enter(p.t var0) {
      if (var0 != phase) {
         log("{} -> {}", phase, var0);
      }

      phase = var0;
      phaseSince = tick;
      onGate = 0;
      if (var0 == p.t.WALK) {
         stuck = 0;
      }
   }

   private static void calm() {
      calmFrom = tick;
      calmUntil = tick + 600;
   }

   private static void moved(String var0) {
      boolean var1 = remembered() || phase == p.t.READY && hits > 0;
      end(var0);
      readiedGate = null;
      scannedAt = -1000;
      if (var1) {
         gatePromptAt = -1000;
         promptAt = -1000;
         calm();
      } else {
         calmUntil = 0;
      }
   }

   private static boolean remembered() {
      if (readiedGate != null && tick - readiedAt > 3600) {
         readiedGate = null;
      }

      return readiedGate != null;
   }

   private static void readied(class_243 var0) {
      hits++;
      hitAt = tick;
      readiedGate = class_2338.method_49638(var0);
      readiedHits = hits;
      readiedAt = tick;
      readiedConfirmed = false;
      gaveUp = 0;
      enter(p.t.READY);
   }

   private static void end(String var0) {
      if (phase != p.t.NONE && var0 != null) {
         log("end: {} (hits={} confirmed={})", var0, hits, confirmed);
      }

      phase = p.t.NONE;
      target = null;
      origin = null;
      facing = null;
      look = null;
      driving = false;
      keys = STILL;
      flips = 0;
      gaveUp = 0;
      onGate = 0;
      stuck = 0;
      hits = 0;
      closedSeen = false;
      confirmed = false;
      prompted = false;
      MOTION.reset();
      lastFrame = 0L;
      shown = "";
      status = "";
   }

   private static boolean ready(class_310 var0) {
      boolean var1 = var0.field_1755 == null ? var0.field_1729.method_1613() || dev.uwuclient.packages.duels.oa.p.unattended() : n.behind(var0);
      return player != null
         && var0.field_1724 == player
         && player.method_5805()
         && !var0.method_1493()
         && var1
         && var0.method_18506() == null
         && var0.method_1560() == player
         && !y.FREECAM.blocksBots()
         && !player.method_5765()
         && !player.method_6128()
         && !player.method_6113()
         && player.field_7512 == player.field_7498
         && !dev.uwuclient.h.t.driving()
         && !dev.uwuclient.o5.z.driving();
   }

   private static boolean manual(class_310 var0) {
      return var0.field_1690.field_1886.method_1434()
         || var0.field_1690.field_1904.method_1434()
         || ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0
         || ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() > 0;
   }

   private static void show(z var0) {
      if (!status.isEmpty() && !(var0.setting("status") instanceof v var1 && !var1.enabled())) {
         if (!status.equals(shown) || driving && tick - shownAt >= 40) {
            player.method_7353(class_2561.method_43470(B0.m50(label(var0)) + " · " + B0.m50(status)), true);
            shown = status;
            shownAt = tick;
         }
      }
   }

   public static void beforeKeys(class_310 var0) {
      class_746 var1 = player;
      c.m var2 = target;
      if (holds() && var1 != null && var0.field_1724 == var1 && var0.field_1761 != null && var2 != null) {
         float var3 = var1.method_36454();
         float var4 = var1.method_36455();
         float var5 = Math.abs(class_3532.method_15393(var3 - lastYaw)) + Math.abs(var4 - lastPitch);
         lastYaw = var3;
         lastPitch = var4;
         class_243 var6 = var1.method_33571();
         class_243 var7 = var1.method_5828(1.0F);
         if (((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0) {
            if ((phase != p.t.READY || hits == 0) && onGate(var0, var2, var6, var7, 0.5)) {
               readied(var2.centre());
               log("the gate was hit by your own click");
            }

            onGate = 0;
         } else if (driving() && phase == p.t.HIT && !B0.m40() && !var1.method_6115()) {
            class_243 var8 = look;
            float[] var9 = var8 == null ? new float[]{var3, var4} : k.angles(var6, var8);
            double var10 = 0.25 + mouseStep(var0);
            boolean var12 = Math.abs(class_3532.method_15393(var9[0] - var3)) < var10 && Math.abs(var9[1] - var4) < var10;
            if (onGate(var0, var2, var6, var7, 0.0) && !(var5 > 0.3F) && var12) {
               if (++onGate >= 2 && sentOnGate(var1, var2)) {
                  dev.uwuclient.packages.duels.oa.n.click(var0);
                  B0.m74(0);
                  readied(var2.centre());
                  log(
                     "hit the {} gate from {} away, {} beside its middle, view {}/{}, {} off square (try {})",
                     var2.kind(),
                     String.format(Locale.ROOT, "%.2f", meet(var2, var6, var6.method_1019(var7))),
                     String.format(Locale.ROOT, "%.2f", var2.beside(var1.method_73189())),
                     String.format(Locale.ROOT, "%.2f", var3),
                     String.format(Locale.ROOT, "%.2f", var4),
                     String.format(Locale.ROOT, "%.2f", Math.max(Math.abs(class_3532.method_15393(var9[0] - var3)), Math.abs(var9[1] - var4))),
                     hits
                  );
               }
            } else {
               onGate = 0;
            }
         } else {
            onGate = 0;
         }
      }
   }

   private static double mouseStep(class_310 var0) {
      double var1 = (Double)var0.field_1690.method_42495().method_41753() * 0.6F + 0.2F;
      return var1 * var1 * var1 * 8.0 * 0.15F * y.ZOOM.mouseScale();
   }

   private static boolean onGate(class_310 var0, c.m var1, class_243 var2, class_243 var3, double var4) {
      class_239 var6 = var0.field_1765;

      return switch (var1.kind()) {
         case BLOCK -> {
            if (var6 instanceof class_3965 var11
               && var11.method_17783() == class_240.field_1332
               && k.gate(level.method_8320(var11.method_17777()))
               && var11.method_17784().method_1022(var2) <= 4.0 + var4) {
               yield true;
            }

            yield false;
         }
         case INTERACTION -> {
            if (var6 instanceof class_3966 var8
               && var8.method_17783() == class_240.field_1331
               && (
                  var8.method_17782() == var1.entity()
                     || var8.method_17782() instanceof class_8150 var10 && var10.method_5829().method_994(var1.shown().method_1014(0.5))
               )
               && var8.method_17784().method_1022(var2) <= 2.9 + var4) {
               yield true;
            }

            yield false;
         }
         case DISPLAY -> {
            double var7 = meet(var1, var2, var2.method_1019(var3));
            boolean var9 = var6 != null && var6.method_17783() != class_240.field_1333 && var6.method_17784().method_1022(var2) < var7 - 0.05;
            yield var7 <= 4.0 + var4 && !var9;
         }
      };
   }

   private static boolean sentOnGate(class_746 var0, c.m var1) {
      M1706 var2 = (M1706)var0;
      class_243 var3 = new class_243(var2.uwuclient$xLast(), var2.uwuclient$yLast() + var0.method_5751(), var2.uwuclient$zLast());
      class_243 var4 = class_243.method_1030(var2.uwuclient$xRotLast(), var2.uwuclient$yRotLast());
      if (var1.kind() == c.u.BLOCK) {
         class_3965 var7 = level.method_17742(new class_3959(var3, var3.method_1019(var4.method_1021(4.0)), class_3960.field_17559, class_242.field_1348, var0));
         return var7.method_17783() == class_240.field_1332 && k.gate(level.method_8320(var7.method_17777()));
      } else {
         double var5 = meet(var1, var3, var3.method_1019(var4));
         return var5 <= reach(var1) + 0.3 && clear(var1, var3, var3.method_1019(var4.method_1021(var5)), var5);
      }
   }

   public static class_10185 input(class_10185 var0) {
      return driving() ? keys : var0;
   }

   public static void frame(class_310 var0) {
      class_746 var1 = player;
      class_243 var2 = look;
      z var3 = owner;
      if (driving() && var1 != null && var0.field_1724 == var1 && var2 != null && var3 != null) {
         long var4 = System.nanoTime();
         double var6 = lastFrame == 0L ? 0.0 : (var4 - lastFrame) / 1.0E9;
         lastFrame = var4;
         if (var6 > 0.1) {
            MOTION.reset();
         }

         double var8 = Math.min(0.05, var6);
         if (!(var8 <= 0.0)) {
            class_243 var10 = var1.method_33571();
            if (!(var2.method_1025(var10) < 1.0E-4)) {
               float[] var11 = k.angles(var10, var2);
               h.w var12 = MOTION.step(
                  class_3532.method_15393(var11[0] - var1.method_36454()),
                  var11[1] - var1.method_36455(),
                  0.0,
                  0.0,
                  class_3532.method_15350(number(var3, "aim_speed", 360.0), 180.0, 720.0),
                  (Double)var0.field_1690.method_42495().method_41753(),
                  y.ZOOM.mouseScale(),
                  true,
                  var8
               );
               if (var12.yaw() != 0.0 || var12.pitch() != 0.0) {
                  var1.method_5872(var12.yaw() / 0.15F, var12.pitch() / 0.15F);
               }
            }
         }
      } else {
         MOTION.stop();
         lastFrame = 0L;
      }
   }

   public static void heard(class_2561 var0, boolean var1) {
      if (var0 != null) {
         String var2 = class_124.method_539(var0.getString());
         if (var2 != null) {
            var2 = var2.toLowerCase(Locale.ROOT);
            boolean var3 = word(var2, "gate|gates|fence|fences");
            boolean var4 = word(var2, "ready|readied|unready");
            if (var3 || var4) {
               class_746 var5 = player;
               String var6 = var5 == null ? "" : var5.method_7334().name().toLowerCase(Locale.ROOT);
               boolean var7 = word(var2, "you|you're|youre|you've") || !var6.isEmpty() && var2.contains(var6);
               boolean var8 = var7
                  && (
                     var2.contains("not ready")
                        || var2.contains("no longer ready")
                        || word(var2, "unreadied")
                        || var2.contains("are unready")
                        || var2.contains("now unready")
                  );
               boolean var9 = !var8 && (var7 && word(var2, "ready|readied") || var2.contains("unready") || var2.replaceAll("[^a-z]", "").equals("ready"));
               if (var9) {
                  if (phase != p.t.NONE && hits > 0) {
                     readiedConfirmed = true;
                     confirmed = true;
                     log("the server says you are ready: {}", var2);
                  }
               } else {
                  boolean var10 = var3 && word(var2, "hit|punch|click|smack|whack");
                  if (var10 || var8) {
                     if (var10) {
                        gatePromptAt = tick;
                     }

                     if (!var1) {
                        promptAt = tick;
                        if (phase != p.t.NONE) {
                           prompted = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean word(String var0, String var1) {
      return Pattern.compile("(?<![a-z'])(?:" + var1 + ")(?![a-z'])").matcher(var0).find();
   }

   private static void log(String var0, Object... var1) {
      qo.LOGGER.info("[GATE] t=" + tick + " " + var0, var1);
   }

   private static String text(class_243 var0) {
      return String.format(Locale.ROOT, "(%.2f %.2f %.2f)", var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static String size(c.m var0) {
      return String.format(Locale.ROOT, "%.1fx%.1fx%.1f", var0.shown().method_17939(), var0.shown().method_17940(), var0.shown().method_17941());
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.equals("pause")) {
            class_310.method_1551().method_1507(new class_433(true));
         } else if (var0.equals("menus")) {
            class_310 var4 = class_310.method_1551();
            class_239 var5 = var4.field_1765;
            qo.LOGGER
               .info(
                  "[GATE-MENUS] screen={} behind={} paused={} hit={} {}",
                  new Object[]{
                     var4.field_1755 == null ? "none" : var4.field_1755.getClass().getSimpleName(),
                     n.behind(var4),
                     var4.method_1493(),
                     var5 == null ? "null" : var5.method_17783(),
                     var5 instanceof class_3966 var3 ? var3.method_17782().method_5477().getString() : "-"
                  }
               );
         } else {
            c.m var1 = target;
            class_746 var2 = player;
            qo.LOGGER
               .info(
                  "[GATE-QA] phase={} status={} owner={} driving={} hits={} confirmed={} prompted={} promptAge={} gatePromptAge={} gate={} at={} size={} hitbox={} beside={} before={}",
                  new Object[]{
                     phase,
                     status,
                     owner == null ? "none" : owner.id(),
                     driving(),
                     hits,
                     confirmed,
                     prompted,
                     tick - promptAt,
                     tick - gatePromptAt,
                     var1 == null ? null : var1.kind(),
                     var1 == null ? null : text(var1.centre()),
                     var1 == null ? null : size(var1),
                     var1 != null && var1.entity() != null,
                     var1 != null && var2 != null ? var1.beside(var2.method_73189()) : -1.0,
                     var1 != null && var2 != null ? var1.before(var2.method_73189()) : -1.0
                  }
               );
         }
      }
   }

private static enum t {
      NONE,
      WAIT,
      WALK,
      HIT,
      READY,
      ADVANCE;

}
}
