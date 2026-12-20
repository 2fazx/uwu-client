package dev.uwuclient.packages.duels.o_.u;

import dev.uwuclient.qo;
import dev.uwuclient.h.o;
import dev.uwuclient.h.p;
import dev.uwuclient.h.u;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.duels.oa.j;
import dev.uwuclient.packages.duels.oa.r;
import dev.uwuclient.packages.duels.oa.x;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1684;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4050;
import net.minecraft.class_5134;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_8956;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class h {
   private static final class_10185 NO_KEYS = class_10185.field_54098;
   private static final double FLICK = 2.2;
   private static final int WIND_FLIGHT = 24;
   private static final double SMASH_FALL = 1.7;
   private static final double REACH_MARGIN = 0.12;
   private static final double LAUNCH_NEAR = 3.2;
   private static final double HIGH_FROM = 4.7;
   private static final double GLIDE_FROM = 28.0;
   private static final double FLEE_LEAD = 1.12;
   private static final int RAISED = 10;
   private static final double DIVE_FROM = 8.0;
   private static final double AWAY_FROM = 4.5;
   private static class_746 player;
   private static class_638 level;
   private static d kit;
   private static final z AIM = new z();
   private static boolean running;
   private static int tick;
   private static h.t state = h.t.IDLE;
   private static int stateTicks;
   private static String status = NativeModuleVault.literal(h.class, "NTRXjF3kHMcIcB+sPqC0NBQCiZoVwd7mb8PU6zw0grM=");
   private static String shown = NativeModuleVault.literal(h.class, "2Q6s5b6eR9LLNkdX4YQO4mvcYtoVixSGMlgjSg==");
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
   private static h.y act = h.y.NONE;
   private static int actSlot = -1;
   private static int actButton;
   private static boolean actAxe;
   private static int slamAxes;
   private static boolean slamSure;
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
   private static class_1792 lastHeld;
   private static int sinceSwing;
   private static double fall;
   private static double lastY;
   private static boolean lastYKnown;
   private static double impulseY = Double.NaN;
   private static double smashFell = -1.0;
   private static double smashFromY;
   private static h.g launch;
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
   private static double pearlScale = 1.0;
   private static double chargeScale = 1.0;
   private static boolean pearlMeasured;
   private static double pearlThrowScale = 1.0;
   private static int chargesMeasured;
   private static boolean chargeSeen;
   private static class_634 connection;
   private static int chargeThrows;
   private static int chargeThrownAt = -1000;
   private static class_243 pearlInherited = class_243.field_1353;
   private static class_243 chargeInherited = class_243.field_1353;
   private static boolean pearlTeleported;
   private static boolean pearlPending;
   private static boolean pearlAir;
   private static int smashAt = -1000;
   private static int bounceAt = -1000;
   private static int axeAt = -1000;
   private static int clutchAt = -1000;
   private static int smashFailedAt = -1000;
   private static int deflectAt = -1000;
   private static boolean deflecting;
   private static int awayAt = -1000;
   private static h.c awayPlan;
   private static int awayPlannedAt = -1000;
   private static int awayNotedAt = -1000;
   private static int lineAt = -1;
   private static class_243 lineEnd = class_243.field_1353;
   private static double lineSpeed;
   private static class_243 fleeGoal;
   private static int fleeAt = -1;
   private static int fleeTicks;
   private static boolean holdSword;
   private static int wornAt = -1000;
   private static int chestAt = -1000;
   private static boolean glideSave;
   private static class_243 glideOrigin = class_243.field_1353;
   private static int landedAt = -1;
   private static boolean diveSpent;
   private static int glides;
   private static boolean lastJump;
   private static boolean eatStarted;
   private static int eatUntil;
   private static d.j eatRole = d.j.GAPPLE;
   private static int buffAt = -1000;
   private static int swapUntil;
   private static boolean trace;
   private static boolean devBlind;
   private static int devFallUntil;
   private static boolean devShieldOnly;
   private static boolean devCrit;
   private static boolean devEarly;
   private static int devSmashes;
   private static int devLaunches;
   private static int devCatches;
   private static int devClutches;
   private static int devBlocks;
   private static int devAxes;
   private static int devEats;
   private static int devSwaps;
   private static int devCrits;
   private static int devGlides;
   private static int devDeflects;
   private static int devHits;
   private static int devWears;
   private static int devAways;
   private static String devLast = NativeModuleVault.literal(h.class, "CqELpvjoa2wMuHNeDk9odweDGjchTJahxoMDVQ==");
   private static String devAir = NativeModuleVault.literal(h.class, "fT/9Gs4K2pVMFk6sKIjYQURKEnsn02nG/5jvLg==");
   private static final ArrayDeque<String> TRACE = new ArrayDeque<>();
   private static final int SEEN_LATE = 3;
   private static int threatSeenAt = -1000;
   private static int shieldAt = -1000;
   private static final double[] TURNS = new double[]{0.0, 35.0, -35.0, 70.0, -70.0, 110.0, -110.0, 180.0};

   private static void note(String var0) {
      if (trace) {
         TRACE.addLast(var0);

         while (TRACE.size() > 6000) {
            TRACE.removeFirst();
         }
      }
   }

   private h() {
   }

   private static dev.uwuclient.h.g module() {
      return dev.uwuclient.eb.y.MACE_BOT;
   }

   private static boolean playing() {
      dev.uwuclient.h.g var0 = module();
      return var0.enabled() && var0.wind();
   }

   public static boolean controlling() {
      return running
         && playing()
         && (state == h.t.GROUND || state == h.t.WIND || state == h.t.PEARL || state == h.t.AIR || state == h.t.GLIDE || state == h.t.EAT);
   }

   public static class_1309 target() {
      return controlling() ? target : null;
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
      class_10185 var1 = controlling() ? keys : var0;
      lastJump = var1.comp_3163();
      return var1;
   }

   public static void movedByServer() {
      if (running && player != null) {
         boolean var0 = tick - pearlThrownAt < 220 && pearlPending;
         if (var0 && player.method_23318() > pearlOriginY + 3.0) {
            pearlTeleported = true;
            pearlPending = false;
            smashFell = -1.0;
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
            act = h.y.NONE;
            keys = NO_KEYS;
            awayPlan = null;
            slamAxes = 0;
            smashFell = -1.0;
            lastYKnown = false;
            fall = 0.0;
            impulseY = Double.NaN;
            if (state == h.t.WIND || state == h.t.PEARL) {
               enter(h.t.GROUND);
            }
         }
      }
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      if (var0.method_1562() != connection) {
         connection = var0.method_1562();
         chargeScale = 1.0;
         pearlScale = 1.0;
         chargeSeen = false;
      }

      if (player != var0.field_1724 || level != var0.field_1687) {
         stop();
         player = var0.field_1724;
         level = var0.field_1687;
         live = false;
      }

      dev.uwuclient.h.g var1 = module();
      if (!playing()) {
         if (running) {
            stop();
         }

         var1.released();
      } else if (!var1.claim()) {
         stop();
      } else if (!ready(var0)) {
         suspend(var0);
      } else {
         running = true;
         keys = NO_KEYS;
         act = h.y.NONE;
         actAxe = false;
         deflecting = false;
         holdUse = false;
         AIM.clear();
         stateTicks++;
         if (!player.method_24828() && !player.method_5799()) {
            landedAt = -1;
         }

         if (trace) {
            devAir = "";
         }

         kit = new d(player, var1.inventory.enabled());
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
                     "t=%d %s/%d pos=(%.2f %.2f %.2f) v=(%.2f %.2f %.2f) g=%s fall=%.1f rot=(%.0f %.0f) err=%.1f held=%s since=%d act=%s keys=%s%s%s%s%s%s status=%s",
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
                     sinceSwing,
                     act,
                     keys.comp_3159() ? "W" : "",
                     keys.comp_3160() ? "S" : "",
                     keys.comp_3161() ? "A" : "",
                     keys.comp_3162() ? "D" : "",
                     keys.comp_3163() ? "^" : "",
                     keys.comp_3165() ? "!" : "",
                     status
                  )
                  + (state != h.t.AIR && state != h.t.GLIDE ? "" : devAir)
                  + (player.method_6128() ? " gliding" : "")
                  + (u.wearingElytra(player) ? " elytra" : "")
            );
         }

         if (var1.status.enabled() && player != null && (!shown.equals(status) || tick % 40 == 0) && (controlling() || !shown.equals(status))) {
            player.method_7353(class_2561.method_43470(B0.m50("Mace Bot") + " · " + B0.m50(status)), true);
            shown = status;
         }
      }
   }

   public static void beforeKeys(class_310 var0) {
      if (running && act != h.y.NONE && player != null && var0.field_1724 == player && playing() && ready(var0)) {
         h.y var1 = act;
         act = h.y.NONE;
         if (!r.attackedThisTick(player) && !x.clickedThisTick(player)) {
            switch (var1) {
               case USE:
                  use(var0);
                  break;
               case SMASH:
                  smash(var0);
                  break;
               case HIT:
                  hit(var0);
                  break;
               case SWAP:
                  swap(var0);
            }
         }
      }
   }

   private static void observe(class_310 var0, dev.uwuclient.h.g var1) {
      class_1792 var2 = player.method_6047().method_7909();
      if (var2 != lastHeld) {
         sinceSwing = 0;
         lastHeld = var2;
      } else {
         sinceSwing++;
      }

      learn(var1);
      double var3 = player.method_23318();
      if (player.method_24828() || player.method_5799() || player.method_6101()) {
         fall = 0.0;
         diveSpent = false;
         if (player.method_24828() && tick - windUsedAt > 12 && tick - smashAt > 12 && tick - clutchAt > 12) {
            impulseY = Double.NaN;
         }
      } else if (lastYKnown && var3 < lastY) {
         fall = fall + (lastY - var3);
      }

      if (player.method_6128() && player.method_18798().field_1351 > -0.5) {
         fall = Math.min(fall, 1.0);
      }

      lastY = var3;
      lastYKnown = true;
      if (smashFell >= 0.0) {
         double var5 = player.method_18798().field_1351;
         if (!player.method_24828() && !player.method_5799() && !(var5 > -0.3)) {
            if (tick - smashAt >= 4 + 2 * latency() && var5 < -0.6) {
               fall = smashFell + Math.max(0.0, smashFromY - var3);
               impulseY = Double.NaN;
               smashFell = -1.0;
               note(String.format(Locale.ROOT, "the smash did not land: falling %.1f, %.1f up", fall, var3 - p.floor(level, player.method_73189(), player)));
            }
         } else {
            smashFell = -1.0;
         }
      }

      if (pearlPending && (pearl == null || pearl.method_31481())) {
         pearl = null;

         for (class_1297 var6 : level.method_18112()) {
            if (var6 instanceof class_1684 var7 && !var7.method_31481() && var7.method_24921() == player) {
               pearl = var7;
               break;
            }
         }

         if (pearl == null && tick - pearlThrownAt > 20 + 2 * latency()) {
            pearlPending = false;
         }
      }

      measureThrows();
      class_1309 var16 = null;
      double var17 = Double.MAX_VALUE;
      double var8 = var1.range.get();
      if (kit.armed()) {
         for (class_1297 var11 : level.method_18112()) {
            if (var11 instanceof class_1309 var12
               && dev.uwuclient.packages.duels.oa.p.fightable(player, var12, true, false)
               && !dev.uwuclient.packages.duels.oa.p.friendly(player, var12, var1.friends.enabled())) {
               double var13 = player.method_5858(var12);
               if (var13 <= var8 * var8 && var13 - (var12 == target ? 16.0 : 0.0) < var17) {
                  var17 = var13 - (var12 == target ? 16.0 : 0.0);
                  var16 = var12;
               }
            }
         }
      }

      if (var16 != target) {
         target = var16;
         track = var16 == null ? null : new p(var16);
         targetLastY = var16 == null ? 0.0 : var16.method_23318();
         targetFall = 0.0;
         lastBlockAt = -1000;
         shieldDownUntil = 0;
         shieldAt = -1000;
         shieldBrokeAt = -1000;
         diveFirstAt = -1000;
         diveSeenAt = -1000;
         threatSeenAt = -1000;
         slamAxes = 0;
         evadeUntil = 0;
         evadeHeading = null;
         awayPlan = null;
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
            if (acquiredAt == null) {
               acquiredAt = player.method_73189();
            }

            boolean var18 = tick - correctedAt > 10 && player.method_73189().method_1022(acquiredAt) > 2.0;
            if (var18 || player.field_6235 > 0 || target.field_6235 > 0) {
               live = true;
            }
         }
      } else if (live && (!kit.armed() || tick - targetSeenAt > 60)) {
         live = false;
         launches = 0;
      }
   }

   private static void measureThrows() {
      if (pearlPending && pearl != null && !pearlMeasured && pearl.field_6012 >= 1 && pearl.field_6012 <= 5) {
         pearlMeasured = true;
         class_243 var0 = pearl.method_18798();

         for (int var1 = 0; var1 < pearl.field_6012; var1++) {
            var0 = var0.method_1021(1.0101010003706326).method_1031(0.0, 0.03, 0.0);
         }

         double var8 = var0.method_1020(pearlInherited).method_1033() / 1.5;
         if (var8 > 0.4 && var8 < 2.5) {
            double var3 = Math.abs(var8 - 1.0) <= 0.05 ? 1.0 : var8;
            if (Math.abs(var3 - pearlThrowScale) > 0.03) {
               pearlMotion = pearlInherited.method_1019(pearlMotion.method_1020(pearlInherited).method_1021(var3 / pearlThrowScale));
            }

            pearlScale = class_3532.method_15350(pearlScale * 0.5 + var3 * 0.5, 0.5, 2.0);
            if (!chargeSeen) {
               chargeScale = class_3532.method_15350(var3, 0.5, 2.0);
            }

            note(String.format(Locale.ROOT, "pearl speed x%.2f (learned x%.2f)", var8, pearlScale));
         }
      }

      if (tick - chargeThrownAt <= 4 && chargesMeasured < chargeThrows) {
         for (class_1297 var9 : level.method_18112()) {
            if (var9 instanceof class_8956 var2 && !var2.method_31481() && var2.method_24921() == player && var2.field_6012 <= 3) {
               chargesMeasured = chargeThrows;
               double var10 = var2.method_18798().method_1020(chargeInherited).method_1033() / 1.5;
               if (var10 > 0.4 && var10 < 2.5) {
                  double var5 = Math.abs(var10 - 1.0) <= 0.05 ? 1.0 : var10;
                  chargeScale = chargeSeen ? class_3532.method_15350(chargeScale * 0.5 + var5 * 0.5, 0.5, 2.0) : class_3532.method_15350(var5, 0.5, 2.0);
                  chargeSeen = true;
                  note(String.format(Locale.ROOT, "wind charge speed x%.2f (learned x%.2f)", var10, chargeScale));
               }
               break;
            }
         }
      }
   }

   private static void learn(dev.uwuclient.h.g var0) {
      boolean var1 = kit.has(d.j.SHIELD) && !kit.usable(d.j.SHIELD);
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

   private static boolean slammer(dev.uwuclient.h.g var0) {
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
         if (escapeRoute(var3, var9, var1)) {
            return var9;
         }
      }

      return null;
   }

   private static boolean guardAir(dev.uwuclient.h.g var0, boolean var1) {
      int var2 = var0.block.enabled() && !var1 ? threat() : -1;
      double var3 = target.method_23318() - player.method_23318();
      boolean var5 = var0.block.enabled()
         && !var1
         && !target.method_24828()
         && var3 > 2.5
         && var3 <= 16.0
         && player.method_18798().field_1351 < 0.0
         && horizontal(target.method_73189(), player.method_73189()) <= 8.0
         && player.method_23318() - p.floor(level, player.method_73189(), player) <= 9.0;
      if ((var2 < 0 || var2 > 14) && !var5) {
         return false;
      } else if (landingDue(var0)) {
         return false;
      } else if (deflect(var0, Math.max(0, diveEta()))) {
         return true;
      } else if (raiseShield(var0)) {
         status = "Blocking";
         return true;
      } else {
         return false;
      }
   }

   private static boolean defensible(dev.uwuclient.h.g var0, int var1) {
      if (var1 < 0) {
         return false;
      } else {
         boolean var2 = kit.ready(d.j.SHIELD)
            && kit.usable(d.j.SHIELD)
            && (kit.slot(d.j.SHIELD) != 40 || kit.inHotbar(d.j.SWORD) || kit.inHotbar(d.j.MACE) || kit.inHotbar(d.j.AXE));
         return var2 || canDeflect(var0) || var1 >= 1 && var1 <= 16;
      }
   }

   private static class_243 turned(class_243 var0, double var1) {
      double var3 = Math.toRadians(var1);
      return new class_243(
         var0.field_1352 * Math.cos(var3) - var0.field_1350 * Math.sin(var3), 0.0, var0.field_1352 * Math.sin(var3) + var0.field_1350 * Math.cos(var3)
      );
   }

   private static boolean escapeRoute(class_243 var0, class_243 var1, double var2) {
      if (!groundAlong(var0, var1, var2)) {
         return false;
      } else {
         class_238 var4 = player.method_5829().method_1011(1.0E-5);

         for (double var5 = 0.5; var5 <= var2; var5 += 0.5) {
            if (!level.method_8587(player, var4.method_997(var1.method_1021(var5)))) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean dodges(dev.uwuclient.h.g var0) {
      if (devShieldOnly && kit.ready(d.j.SHIELD) && kit.usable(d.j.SHIELD)) {
         return false;
      } else {
         boolean var1 = kit.has(d.j.SHIELD) || tick - shieldAt < 1200;
         return slammer(var0) || var0.adapt.enabled() && var1 && (!kit.ready(d.j.SHIELD) || !kit.usable(d.j.SHIELD));
      }
   }

   private static int shieldLeft() {
      class_1799 var0 = kit.stack(d.j.SHIELD);
      return !var0.method_7960() && var0.method_7963() ? var0.method_7936() - var0.method_7919() : (var0.method_7960() ? 0 : Integer.MAX_VALUE);
   }

   private static double blowCost() {
      class_1799 var0 = target.method_6047();
      double var1 = targetVy > 0.0 && targetVy < 2.0 ? dev.uwuclient.h.h.rise(targetVy) : 0.0;
      double var3 = targetFall + Math.max(0.0, target.method_23318() + var1 - player.method_23320());
      double var5 = var0.method_31574(class_1802.field_49814) && var3 > 1.5
         ? (6.0 + o.smashBonus(player, var0, var3)) * 1.5
         : Math.max(1.0, d.attackDamage(var0)) * 1.5;
      return 1.0 + Math.floor(var5);
   }

   private static boolean dodgeBetter(dev.uwuclient.h.g var0, int var1) {
      if (!devShieldOnly && var1 >= 0 && target != null && kit.ready(d.j.SHIELD) && kit.usable(d.j.SHIELD)) {
         double var2 = blowCost();
         return var0.adapt.enabled() && shieldLeft() - var2 < 2.0 * var2;
      } else {
         return false;
      }
   }

   private static boolean dodgeDive(dev.uwuclient.h.g var0, int var1) {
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
                  kit.has(d.j.SHIELD) ? shieldLeft() : 0,
                  target == null ? 0.0 : blowCost(),
                  target == null ? "-" : target.method_6047().method_7909().toString(),
                  targetFall,
                  target == null ? 0.0 : target.method_23318() - player.method_23318()
               )
            );
         }
      }

      diveSeenAt = tick;
      if (!canDeflect(var0) && !player.method_24828()) {
         diveDodge = false;
      }

      return diveDodge || dodges(var0) && (canDeflect(var0) || player.method_24828());
   }

   private static class_243 dodgeHeading(class_243 var0) {
      class_243 var1 = player.method_73189();
      class_243 var2 = new class_243(var1.field_1352 - var0.field_1352, 0.0, var1.field_1350 - var0.field_1350);
      boolean var3 = var2.method_1027() < 0.36;
      var2 = var3 ? class_243.field_1353 : var2.method_1029();
      float var4 = player.method_36454();
      class_243 var5 = null;
      double var6 = Double.MAX_VALUE;

      for (int var8 = 0; var8 < 16; var8++) {
         float var9 = var4 + var8 * 22.5F;
         class_243 var10 = new class_243(
            -class_3532.method_15374(var9 * (float) (Math.PI / 180.0)), 0.0, class_3532.method_15362(var9 * (float) (Math.PI / 180.0))
         );
         if (var3 || !(var10.method_1026(var2) < -0.05)) {
            double var11 = Math.abs(class_3532.method_15393(var8 * 22.5F));
            double var13 = var11 - (var3 ? 0.0 : var10.method_1026(var2) * 20.0);
            if (var13 < var6 && escapeRoute(var1, var10, 6.0)) {
               var5 = var10;
               var6 = var13;
            }
         }
      }

      return var5;
   }

   private static boolean pearlAway(dev.uwuclient.h.g var0, int var1) {
      boolean var2 = player.method_24828() || player.method_23318() - p.floor(level, player.method_73189(), player) < 1.3;
      if (live
         && var0.pearlAway.enabled()
         && target != null
         && var1 >= 0
         && var2
         && kit.ready(d.j.PEARL)
         && kit.usable(d.j.PEARL)
         && !(player.method_6032() + player.method_6067() <= 5.0F)
         && !pearlPending
         && tick - awayAt >= 30) {
         class_243 var3 = blowLanding(var1);
         h.c var4 = awayPlan != null && tick - awayPlannedAt <= 1 && awayStill(awayPlan, var3) ? awayPlan : planAway(var0, var3);
         if (var4 == null) {
            if (trace && tick - awayNotedAt > 10) {
               awayNotedAt = tick;
               note(String.format(Locale.ROOT, "pearl away: no way out (their blow in %d at %.1f %.1f)", var1, var3.field_1352, var3.field_1350));
            }

            awayPlan = null;
            return false;
         } else {
            awayPlan = var4;
            awayPlannedAt = tick;
            int var5 = turnTicks(var4.yaw(), var4.pitch(), var0);
            int var6 = var5 + var4.ticks() + latency() + 2;
            if (var6 > var1) {
               if (trace && tick - awayNotedAt > 10) {
                  awayNotedAt = tick;
                  note(String.format(Locale.ROOT, "pearl away: no time (their blow in %d, it needs %d: turn %d, flight %d)", var1, var6, var5, var4.ticks()));
               }

               awayPlan = null;
               return false;
            } else {
               AIM.look(var4.yaw(), var4.pitch(), var0.aimSpeed() * 2.2);
               keys = NO_KEYS;
               status = "Pearling out of their dive";
               if (AIM.error(player) < 1.2F && var1 <= var6 + 4) {
                  act = h.y.USE;
                  actSlot = kit.slot(d.j.PEARL);
               }

               return true;
            }
         }
      } else {
         if (trace && tick - awayNotedAt > 10 && target != null) {
            awayNotedAt = tick;
            note(
               String.format(
                  Locale.ROOT,
                  "pearl away: not now (eta %d ground %s ready %s usable %s pending %s since %d)",
                  var1,
                  player.method_24828(),
                  kit.ready(d.j.PEARL),
                  kit.usable(d.j.PEARL),
                  pearlPending,
                  tick - awayAt
               )
            );
         }

         return false;
      }
   }

   private static class_243 blowLanding(int var0) {
      return var0 > 0 ? track.feet(class_3532.method_15340(var0 + 3, 0, 40)) : target.method_73189();
   }

   private static boolean awayStill(h.c var0, class_243 var1) {
      return horizontal(var0.lands(), var1) >= 4.5
         && player.method_73189().method_1025(var0.origin()) < 0.04
         && inherited().method_1020(var0.inherited()).method_1033() * var0.ticks() < 0.25
         && clearEscape(var0.lands());
   }

   private static boolean clearEscape(class_243 var0) {
      return level.method_8587(player, player.method_5829().method_997(var0.method_1020(player.method_73189())).method_1011(1.0E-5))
         && !level.method_8316(class_2338.method_49638(var0)).method_15767(class_3486.field_15518);
   }

   private static h.c planAway(dev.uwuclient.h.g var0, class_243 var1) {
      class_243 var2 = new class_243(player.method_23317(), player.method_23320() - 0.1, player.method_23321());
      class_243 var3 = inherited();
      h.c var4 = null;
      double var5 = Double.MAX_VALUE;

      for (int var7 = 0; var7 < 16; var7++) {
         float var8 = player.method_36454() + var7 * 22.5F;

         for (float var12 : new float[]{4.0F, 8.0F, 12.0F, 17.0F, 24.0F, 33.0F}) {
            class_243 var13 = dev.uwuclient.h.h.direction(var8, var12).method_1021(1.5 * pearlScale).method_1019(var3);
            class_243 var14 = var2;
            class_243 var15 = null;
            int var16 = 0;

            for (int var17 = 1; var17 <= 30; var17++) {
               var13 = var13.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
               class_243 var18 = var14.method_1019(var13);
               class_3965 var19 = level.method_17742(new class_3959(var14, var18, class_3960.field_17558, class_242.field_1348, player));
               if (var19.method_17783() != class_240.field_1333) {
                  if (var19.method_17780() == class_2350.field_11036) {
                     var15 = var19.method_17784();
                     var16 = var17;
                  }
                  break;
               }

               var14 = var18;
            }

            if (var15 != null && !(horizontal(var15, var1) < 4.5) && !(Math.abs(var15.field_1351 - player.method_23318()) > 3.0)) {
               class_243 var20 = new class_243(var15.field_1352 - var1.field_1352, 0.0, var15.field_1350 - var1.field_1350);
               if (clearEscape(var15) && groundAlong(var15, var20.method_1029(), 3.0)) {
                  double var21 = var16 + turnTicks(var8, var12, var0) - horizontal(var15, var1) * 0.15;
                  if (var21 < var5) {
                     var5 = var21;
                     var4 = new h.c(class_3532.method_15393(var8), var12, var16, var15, player.method_73189(), var3);
                  }
               }
            }
         }
      }

      return var4;
   }

   private static int turnTicks(float var0, float var1, dev.uwuclient.h.g var2) {
      float var3 = Math.abs(class_3532.method_15393(var0 - player.method_36454()));
      float var4 = Math.abs(var1 - player.method_36455());
      double var5 = var2.aimSpeed() * 2.2 / 20.0;
      return class_3532.method_15384(Math.max(var3, var4) / var5);
   }

   private static boolean canDeflect(dev.uwuclient.h.g var0) {
      return live && target != null && !target.method_24828() && kit.ready(d.j.WIND) && kit.usable(d.j.WIND) && tick - deflectAt > 20;
   }

   private static boolean deflect(dev.uwuclient.h.g var0, int var1) {
      if (canDeflect(var0) && var1 <= 20) {
         float[] var2 = deflectShot();
         if (var2 == null) {
            return false;
         } else {
            AIM.look(var2[0], var2[1], var0.aimSpeed() * 2.2);
            status = "Blowing them off their dive";
            keys = NO_KEYS;
            if (AIM.error(player) < 1.5F) {
               act = h.y.USE;
               actSlot = kit.slot(d.j.WIND);
               deflecting = true;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static float[] deflectShot() {
      class_243 var0 = player.method_33571();
      class_243 var1 = inherited();
      int var2 = 3 + latency();

      for (int var3 = 1; var3 <= 10; var3++) {
         class_243 var4 = track.box(var3 + var2).method_1005();
         class_243 var5 = var4.method_1020(var0).method_1020(var1.method_1021(var3));
         double var6 = var5.method_1033();
         if (!(1.5 * chargeScale * var3 + 0.4 < var6)) {
            double var8 = Math.hypot(var5.field_1352, var5.field_1350);
            if (!(var6 < 4.0)
               && !(var8 < 1.2)
               && !(Math.toDegrees(Math.atan2(var5.field_1351, var8)) > 72.0)
               && level.method_17742(new class_3959(var0, var4, class_3960.field_17558, class_242.field_1348, player)).method_17783() == class_240.field_1333) {
               float var10 = (float)(Math.toDegrees(Math.atan2(var5.field_1350, var5.field_1352)) - 90.0);
               float var11 = (float)(-Math.toDegrees(Math.atan2(var5.field_1351, var8)));
               return new float[]{var10, var11};
            }

            return null;
         }
      }

      return null;
   }

   private static void plan(class_310 var0, dev.uwuclient.h.g var1) {
      if (!kit.armed()) {
         idle("Waiting for a fight");
      } else if (target == null) {
         if (!finishFlight(var0, var1)) {
            idle("Looking for an opponent");
         }
      } else {
         if (state == h.t.IDLE) {
            enter(h.t.GROUND);
         }

         if (pearlTeleported && state != h.t.PEARL) {
            pearlTeleported = false;
            if (!player.method_24828()) {
               enter(h.t.AIR);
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
            case GLIDE:
               glide(var0, var1);
               break;
            case EAT:
               eat(var0, var1);
               break;
            default:
               ground(var0, var1);
         }
      }
   }

   private static boolean finishFlight(class_310 var0, dev.uwuclient.h.g var1) {
      boolean var2 = state == h.t.AIR
         || state == h.t.GLIDE
         || state == h.t.WIND && windThrown
         || state == h.t.PEARL && pearlAir
         || pearlTeleported
         || tick < devFallUntil;
      if (!var2) {
         return false;
      } else {
         launch = null;
         if (!player.method_24828() && !player.method_5799()) {
            pearlTeleported = false;
            if (!var1.clutch.enabled()) {
               return false;
            } else {
               if (state != h.t.GLIDE || !u.wearingElytra(player) && wornAt < 0) {
                  if (state != h.t.AIR) {
                     enter(h.t.AIR);
                  }

                  status = "Saving the landing";
                  saveLanding(var0, var1, "Nobody left");
               } else {
                  glideSave = true;
                  glide(var0, var1);
               }

               return true;
            }
         } else if (!player.method_24828()
            || (state != h.t.WIND || !windThrown || tick - windUsedAt > 4 + latency())
               && (!pearlTeleported || tick - pearlThrownAt >= 40 || !(player.method_18798().field_1351 > 0.0))) {
            pearlTeleported = false;
            if (wornAt >= 0 && u.wearingElytra(player) && kit.inHotbar(d.j.CHEST)) {
               if (landedAt < 0) {
                  landedAt = tick;
               }

               if (tick - landedAt > 12 + 2 * latency()) {
                  return false;
               } else {
                  status = "Chestplate back on";
                  chestBack();
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   private static void idle(String var0) {
      if (state != h.t.IDLE) {
         enter(h.t.IDLE);
      }

      status = var0;
      launch = null;
   }

   private static void enter(h.t var0) {
      state = var0;
      stateTicks = 0;
      if (var0 == h.t.WIND) {
         windThrown = false;
      }

      if (var0 == h.t.EAT) {
         eatStarted = false;
      }
   }

   private static void ground(class_310 var0, dev.uwuclient.h.g var1) {
      double var2 = p.floor(level, player.method_73189(), player);
      double var4 = player.method_23318() - var2;
      if (player.method_24828() || player.method_5799() || !(var4 > 3.0) && !(player.method_18798().field_1351 > 0.55)) {
         if (!chestBack()) {
            int var6 = threat();
            if (var6 < 0 && tick < evadeUntil && !target.method_24828() && player.method_5858(target) < 144.0 && dodges(var1)) {
               var6 = 0;
            }

            if (var6 < 0 || !var1.block.enabled() || !defend(var0, var1, var6)) {
               if (!upkeep(var0, var1)) {
                  if (live && shouldEat(var1)) {
                     enter(h.t.EAT);
                     eat(var0, var1);
                  } else if (var6 >= 0 || !buff(var0, var1)) {
                     class_243 var7 = player.method_73189();
                     class_243 var8 = target.method_73189();
                     double var9 = horizontal(var7, var8);
                     class_243 var11 = new class_243(var8.field_1352 - var7.field_1352, 0.0, var8.field_1350 - var7.field_1350);
                     var11 = var11.method_1027() < 1.0E-6 ? class_243.field_1353 : var11.method_1029();
                     class_243 var12 = player.method_18798();
                     double var13 = var12.field_1352 * var11.field_1352 + var12.field_1350 * var11.field_1350;
                     double var15 = var1.aimSpeed();
                     AIM.look(body(target), var15);
                     boolean var17 = AIM.error(player) < 25.0F;
                     boolean var18 = !target.method_24828() && target.method_23318() - player.method_23318() > 4.0;
                     launch = live ? chooseLaunch(var1) : null;
                     double var19 = Math.sqrt(target.method_5829().method_49271(player.method_33571()));
                     boolean var21 = live
                        && var1.stunSlam.enabled()
                        && kit.inHotbar(d.j.AXE)
                        && target.method_24828()
                        && tick >= shieldDownUntil
                        && r.shielded(player, target, blockLead())
                        && (
                           var19 <= attackReach() + 1.5
                              || var1.duelLaunch.is("Smart")
                                 && var19 <= 10.0
                                 && groundAlong(var7, var11, var9)
                                 && clearTo(player.method_33571(), target.method_5829())
                        );
                     if (var21) {
                        launch = null;
                     }

                     boolean var22 = launch != null && tick - windUsedAt >= 11 && kit.usable(d.j.WIND) && var4 < 1.2;
                     if (launch != null) {
                        double var23 = Math.max(0.0, var13) * coastFactor(24);
                        double var25 = var9 - var23;
                        boolean var27 = canGlide(var1);
                        double var28 = var27 ? (var18 ? 34.0 : 28.0) : (var18 ? 8.7 : 4.7);
                        boolean var30 = launch == h.g.WIND ? !var18 && var25 >= -1.2 && var25 <= 3.2 : var9 <= var28;
                        boolean var31 = var1.block.enabled() && var6 >= 0 && var6 <= 12 && defensible(var1, var6);
                        if (var30 && !var31 && var22) {
                           if (launch == h.g.PEARL) {
                              startPearl(false);
                              pearl(var0, var1);
                           } else {
                              enter(h.t.WIND);
                              wind(var0, var1);
                           }

                           return;
                        }
                     }

                     if (var18) {
                        status = "Watching them come down";
                        holdGround(var1);
                        if (var9 < 5.0 && canBackUp(var7)) {
                           keys = new class_10185(false, true, false, false, false, false, false);
                        }
                     } else {
                        boolean var33 = live && (launch == null || !var22 && var1.sword.enabled());
                        int var24 = !var33
                           ? -1
                           : (
                              var1.sword.enabled() && kit.inHotbar(d.j.SWORD)
                                 ? kit.slot(d.j.SWORD)
                                 : (kit.inHotbar(d.j.AXE) ? kit.slot(d.j.AXE) : (kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : -1))
                           );
                        boolean var34 = var24 != -1 && kit.inHotbar(d.j.AXE) && var1.stunSlam.enabled() && r.shielded(player, target, blockLead());
                        if (var34) {
                           var24 = kit.slot(d.j.AXE);
                        }

                        if (var24 == -1 || launch != null && !(var19 <= attackReach() + 1.0)) {
                           holdGround(var1);
                        } else {
                           select(var24);
                        }

                        if (launch == null && !live) {
                           status = "Walking up (waiting for the start)";
                        } else if (var21) {
                           status = "Axe into their shield";
                        } else if (launch == null) {
                           status = "Fighting on the ground";
                        } else if (var24 != -1 && var19 <= attackReach() + 1.0) {
                           status = "Sword until the next launch";
                        } else {
                           status = "Closing in";
                        }

                        class_243 var26 = dev.uwuclient.h.h.direction(player.method_36454(), 0.0F);
                        boolean var35 = groundAlong(var7, var26, 1.5);
                        if (var24 != -1
                           && player.method_31548().method_67532() == var24
                           && var19 <= attackReach() - 0.05
                           && AIM.error(player) < 8.0F
                           && tick - axeAt > 2 + latency()
                           && (var34 || r.ticksToCount(player, target, true, true, false) == 0)
                           && clearTo(player.method_33571(), target.method_5829())) {
                           act = h.y.HIT;
                        }

                        double var36 = launch != null ? 1.0 : 2.2;
                        if (live || !player.method_24828() || !(var9 <= var36 + 0.5) && var35 && !player.field_5976) {
                           if (var9 > var36 + 0.5 && var17 && var35) {
                              boolean var37 = player.method_24828() && var9 > 6.5 && player.method_5624() && groundAlong(var7, var26, 6.0);
                              keys = new class_10185(true, false, false, false, var37 || player.field_5976 && player.method_24828(), false, true);
                           } else if (var9 < var36 - 0.6 && launch == null && var17 && canBackUp(var7)) {
                              keys = new class_10185(false, true, false, false, false, false, false);
                           }
                        } else {
                           keys = a.openingStep(player.method_36454(), var7.method_1020(acquiredAt), var1x -> safeStep(var7, var1x));
                        }
                     }
                  }
               }
            }
         }
      } else {
         enter(h.t.AIR);
         beginFall(var1);
         air(var0, var1);
      }
   }

   private static void holdGround(dev.uwuclient.h.g var0) {
      int var1 = var0.swap.enabled() ? kit.swapSlot() : -1;
      int var2 = var1 != -1
         ? var1
         : (kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : (kit.inHotbar(d.j.SWORD) ? kit.slot(d.j.SWORD) : (kit.inHotbar(d.j.AXE) ? kit.slot(d.j.AXE) : -1)));
      select(var2);
   }

   private static boolean swapReady() {
      return sinceSwing >= class_3532.method_15386(player.method_7279()) + 2;
   }

   private static double smashReach(dev.uwuclient.h.g var0) {
      return attackReach();
   }

   private static h.g chooseLaunch(dev.uwuclient.h.g var0) {
      if (kit.ready(d.j.WIND) && kit.inHotbar(d.j.MACE)) {
         boolean var1 = kit.ready(d.j.PEARL)
            && kit.usable(d.j.PEARL)
            && tick >= pearlRetryAt
            && !pearlPending
            && player.method_6032() + player.method_6067() > 8.0F;
         class_243 var2 = player.method_33571();
         class_3965 var3 = level.method_17742(new class_3959(var2, var2.method_1031(0.0, 26.0, 0.0), class_3960.field_17558, class_242.field_1348, player));
         double var4 = var3.method_17784().field_1351 - var2.field_1351;
         if (var1 && !var0.duelLaunch.is("Wind charge") && var4 > 14.0) {
            boolean var6 = !var0.duelLaunch.is("Pearl catch") && kit.stack(d.j.WIND).method_7947() >= 2 && var4 > 25.0;
            return var6 ? h.g.BOTH : h.g.PEARL;
         } else {
            return var4 > 10.0 && target.method_23318() - player.method_23318() < 5.0 ? h.g.WIND : null;
         }
      } else {
         return null;
      }
   }

   private static double smashRaw(class_1799 var0, double var1, boolean var3) {
      double var4 = (var3 ? 6.0 : 2.4000000000000004) + o.smashBonus(player, var0, var1);
      return var3 ? var4 * 1.5 : var4;
   }

   private static void wind(class_310 var0, dev.uwuclient.h.g var1) {
      class_243 var2 = player.method_73189();
      class_243 var3 = target.method_73189();
      double var4 = horizontal(var2, var3);
      double var6 = var1.aimSpeed() * 2.2;
      float var8 = var4 > 0.7 ? yawTo(var2, var3) : player.method_36454();
      double var9 = p.floor(level, var2, player);
      double var11 = var2.field_1351 - var9;
      status = "Wind launch";
      if (!windThrown && var1.block.enabled()) {
         int var13 = threat();
         if (var13 <= 12 && defensible(var1, var13) && player.method_24828()) {
            enter(h.t.GROUND);
            return;
         }
      }

      if (!windThrown) {
         AIM.look(var8, 89.5F, var6);
         boolean var16 = launch != h.g.BOTH && var4 > 1.5 && Math.abs(class_3532.method_15393(var8 - player.method_36454())) < 35.0F;
         keys = new class_10185(var16, false, false, false, false, false, var16 && player.method_5624());
         if (kit.ready(d.j.WIND) && stateTicks <= 16 && !(var11 > 1.6)) {
            boolean var14 = launch != h.g.BOTH || player.method_18798().method_37267() < 0.15 || stateTicks > 8;
            if (player.method_36455() > 86.0F && var14 && kit.usable(d.j.WIND) && (player.method_24828() || var11 < 1.2)) {
               act = h.y.USE;
               actSlot = kit.slot(d.j.WIND);
               keys = new class_10185(var16, false, false, false, player.method_24828(), false, var16 && player.method_5624());
            }
         } else {
            enter(h.t.GROUND);
         }
      } else {
         AIM.look(var8, 60.0F, var1.aimSpeed());
         keys = new class_10185(launch != h.g.BOTH && var4 > 1.5, false, false, false, false, false, false);
         double var15 = player.method_18798().field_1351;
         if (!player.method_24828() && var15 > 0.5) {
            launches++;
            devLaunches++;
            impulseY = var9;
            devLast = String.format(Locale.ROOT, "wind launch vy %.2f", var15);
            if (launch == h.g.BOTH && kit.ready(d.j.PEARL) && kit.usable(d.j.PEARL) && kit.ready(d.j.WIND) && clearAbove(16.0)) {
               startPearl(true);
               pearl(var0, var1);
            } else {
               enter(h.t.AIR);
               beginFall(var1);
            }
         } else {
            if (tick - windUsedAt > 12 + latency()) {
               enter(h.t.GROUND);
            }
         }
      }
   }

   private static void startPearl(boolean var0) {
      pearlAir = var0;
      diveSpent = false;
      enter(h.t.PEARL);
      pearlThrownAt = -1000;
      pearlChargeAt = -1000;
      pearlTeleported = false;
      pearl = null;
   }

   private static void pearl(class_310 var0, dev.uwuclient.h.g var1) {
      double var2 = var1.aimSpeed() * 2.2;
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
               enter(h.t.GROUND);
               return;
            }
         }

         if (pearlThrownAt < 0) {
            AIM.pitch(-90.0F, var2);
            if (kit.ready(d.j.PEARL) && kit.ready(d.j.WIND) && stateTicks <= 24 && (!pearlAir || !var5 && !(var4.field_1351 < -0.25))) {
               boolean var26 = player.method_36455() < -86.5F;
               boolean var28 = pearlAir ? !var5 && var4.field_1351 < 0.4 && var4.method_37267() < 0.25 : var5 && var4.method_37267() < 0.12;
               if (var26 && var28 && kit.usable(d.j.PEARL) && tick - windUsedAt >= 9) {
                  if (!clearAbove(14.0)) {
                     pearlFallback("low ceiling");
                     return;
                  }

                  act = h.y.USE;
                  actSlot = kit.slot(d.j.PEARL);
               }
            } else {
               pearlFallback("no throw");
            }
         } else if (pearlChargeAt < 0) {
            AIM.pitch(-90.0F, var2);
            int var25 = tick - pearlThrownAt;
            if (pearl == null || pearl.method_31481() || var25 <= 6 || devBlind && var25 <= 8) {
               if (var25 >= 1 && var25 <= 8 + 2 * latency() && kit.ready(d.j.WIND) && kit.usable(d.j.WIND)) {
                  class_243 var27 = player.method_33571();
                  class_243 var29 = player.method_18798();
                  o.l var30 = null;
                  int var32 = 0;
                  double var34 = Double.NEGATIVE_INFINITY;

                  for (int var35 = 0; var35 <= Math.max(0, 6 - var25); var35++) {
                     class_243 var14 = pearlFrom;
                     class_243 var15 = pearlMotion;

                     for (int var16 = 0; var16 < var25 + var35; var16++) {
                        var15 = var15.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
                        var14 = var14.method_1019(var15);
                     }

                     double var37 = var5 ? 0.0 : var29.field_1351;
                     double var18 = 0.0;

                     for (int var20 = 0; var20 < var35; var20++) {
                        var18 += var37;
                        var37 = (var37 - 0.08) * 0.98F;
                     }

                     class_243 var38 = var27.method_1031(var29.field_1352 * var35, var5 ? 0.0 : var18, var29.field_1350 * var35);
                     class_243 var21 = new class_243(var29.field_1352, var5 ? 0.0 : var37, var29.field_1350);
                     o.l var22 = pursuit(var14, var15, var38, var35 == 0 ? inherited() : var21, 0);
                     if (var22 != null && var22.ticks() <= 18 && clearCatch(var38, var22.position())) {
                        double var23 = var22.position().field_1351;
                        if (var35 == 0) {
                           var30 = var22;
                        }

                        if (var23 > var34 + 0.75) {
                           var34 = var23;
                           var32 = var35;
                        }
                     }
                  }

                  if (var30 == null && var32 == 0) {
                     note("no meeting found, age " + var25);
                  }

                  if (var30 != null) {
                     AIM.look(var27.method_1019(var30.direction().method_1021(12.0)), var2);
                     class_243 var36 = player.method_5828(1.0F);
                     if (var32 == 0 && Math.toDegrees(Math.acos(class_3532.method_15350(var36.method_1026(var30.direction()), -1.0, 1.0))) < 0.8) {
                        act = h.y.USE;
                        actSlot = kit.slot(d.j.WIND);
                        pearlDueAt = tick + var30.ticks() + 2 * latency() + 10;
                        note(
                           String.format(
                              Locale.ROOT,
                              "charge after the pearl, age %d, meets in %d, %.1f over the throw",
                              var25,
                              var30.ticks(),
                              var30.position().field_1351 - pearlOriginY
                           )
                        );
                     }
                  }
               } else if (var25 > 14 + 2 * latency()) {
                  pearlFallback("pearl not seen");
               }
            } else if (kit.ready(d.j.WIND) && var25 <= 34 && (!pearlAir || !var5 && !(var4.field_1351 < -0.4))) {
               if (kit.usable(d.j.WIND)) {
                  class_243 var7 = player.method_33571();
                  int var8 = Math.min(8, Math.max(2, latency() + 1));
                  o.l var9 = null;

                  for (int var13 : new int[]{var8, var8 + 1, Math.max(0, var8 - 1)}) {
                     var9 = o.pearlCatch(pearl.method_73189(), pearl.method_18798(), pearl.field_6012, var7, inherited(), var13);
                     if (var9 != null) {
                        break;
                     }
                  }

                  if (var9 == null) {
                     var9 = pursuit(pearl.method_73189(), pearl.method_18798(), var7, inherited(), var8);
                  }

                  if (var9 != null && clearCatch(var7, var9.position())) {
                     AIM.look(var7.method_1019(var9.direction().method_1021(12.0)), var2);
                     class_243 var31 = player.method_5828(1.0F);
                     double var33 = Math.toDegrees(Math.acos(class_3532.method_15350(var31.method_1026(var9.direction()), -1.0, 1.0)));
                     if (var33 < 0.8) {
                        act = h.y.USE;
                        actSlot = kit.slot(d.j.WIND);
                        pearlDueAt = tick + var9.ticks() + var8 + 2 * latency() + 8;
                     }
                  } else {
                     if (trace) {
                        note(
                           String.format(
                              Locale.ROOT,
                              "no catch: shot=%s pearl=(%.2f %.2f %.2f) v=(%.3f %.3f %.3f) age=%d eye=(%.2f %.2f %.2f) inh=(%.3f %.3f %.3f) lead=%d",
                              var9 == null ? "none" : String.valueOf(var9.position()),
                              pearl.method_23317(),
                              pearl.method_23318(),
                              pearl.method_23321(),
                              pearl.method_18798().field_1352,
                              pearl.method_18798().field_1351,
                              pearl.method_18798().field_1350,
                              pearl.field_6012,
                              var7.field_1352,
                              var7.field_1351,
                              var7.field_1350,
                              inherited().field_1352,
                              inherited().field_1351,
                              inherited().field_1350,
                              var8
                           )
                        );
                     }
                  }
               }
            } else {
               pearlFallback("no charge for the catch");
               if (state == h.t.AIR) {
                  beginFall(var1);
                  air(var0, var1);
               }
            }
         } else {
            AIM.look(body(target), var1.aimSpeed());
            if (!var5) {
               steer(Math.max(1, dev.uwuclient.h.h.ticksToFloor(player.method_23318(), var4.field_1351, target.method_23318() + 3.0)), true);
            }

            if (pearlTeleported) {
               pearlTeleported = false;
               pearlRetryAt = tick + 12;
               launches++;
               enter(h.t.AIR);
               beginFall(var1);
            } else {
               if (!pearlPending || tick > pearlDueAt || pearlAir && var5 && tick - pearlChargeAt > 4) {
                  pearlFallback("catch missed");
                  if (state == h.t.AIR) {
                     beginFall(var1);
                     air(var0, var1);
                  }
               }
            }
         }
      }
   }

   private static o.l pursuit(class_243 var0, class_243 var1, class_243 var2, class_243 var3, int var4) {
      class_243 var5 = var0;
      class_243 var6 = var1;

      for (int var7 = 0; var7 < var4; var7++) {
         var6 = var6.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
         var5 = var5.method_1019(var6);
      }

      double var18 = Double.MAX_VALUE;
      class_243 var9 = null;
      class_243 var10 = null;
      int var11 = 0;

      for (int var12 = 1; var12 <= 26; var12++) {
         class_243 var13 = var5;
         var6 = var6.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
         if (var6.field_1351 <= 0.05) {
            break;
         }

         var5 = var5.method_1019(var6);
         if (var12 >= 2 && !(var13.field_1351 < var2.field_1351 + 1.0)) {
            class_243 var14 = var13.method_1019(var5).method_1021(0.5);
            class_243 var15 = var14.method_1020(var2).method_1020(var3.method_1021(var12 - 1));
            double var16 = Math.abs(var15.method_1033() - 1.5 * chargeScale * (var12 - 1));
            if (var16 < var18) {
               var18 = var16;
               var9 = var15;
               var10 = var13;
               var11 = var12;
            }
         }
      }

      return var9 != null && !(var18 > 0.6) ? new o.l(var9.method_1029(), var10, var11) : null;
   }

   private static boolean clearCatch(class_243 var0, class_243 var1) {
      return var1.field_1351 >= var0.field_1351 - player.method_5751() + 4.0
         && level.method_8587(player, player.method_5829().method_997(var1.method_1020(player.method_73189())))
         && level.method_17742(new class_3959(var0, var1, class_3960.field_17558, class_242.field_1348, player)).method_17783() == class_240.field_1333;
   }

   private static void pearlFallback(String var0) {
      pearlRetryAt = tick + 30;
      devLast = "pearl: " + var0;
      if (trace) {
         note("pearl fallback: " + var0);
      }

      enter(player.method_24828() ? h.t.GROUND : h.t.AIR);
   }

   private static class_243 inherited() {
      class_243 var0 = player.method_73189().method_1020(player.method_61411());
      if (var0.method_1027() > 16.0) {
         var0 = player.method_18798();
      }

      return new class_243(var0.field_1352, player.method_24828() ? 0.0 : var0.field_1351, var0.field_1350);
   }

   private static void air(class_310 var0, dev.uwuclient.h.g var1) {
      if (!player.method_24828() && !player.method_5799()) {
         if (player.method_6128() && tick - chestAt > 8 + 2 * latency() && u.wearingElytra(player)) {
            enter(h.t.GLIDE);
            glide(var0, var1);
         } else {
            class_243 var2 = player.method_73189();
            class_243 var3 = player.method_18798();
            class_243 var4 = player.method_33571();
            class_238 var5 = target.method_5829();
            double var6 = p.floor(level, var2, player);
            double var8 = smashReach(var1) - 0.12;
            double var10 = horizontal(var2, target.method_73189());
            if (var3.field_1351 > 0.5 && tick - smashAt >= 1 && tick - smashAt <= 14 && bounceAt < smashAt) {
               bounceAt = tick;
               diveSpent = false;
               String var12 = var1.duelLaunch.get();
               boolean var13 = (var12.equals("Smart") || var12.equals("Wind + pearl catch"))
                  && kit.ready(d.j.PEARL)
                  && kit.usable(d.j.PEARL)
                  && kit.ready(d.j.WIND)
                  && tick >= pearlRetryAt
                  && !pearlPending
                  && player.method_6032() + player.method_6067() > 8.0F
                  && clearAbove(22.0);
               if (var13 && (var10 > 5.0 || target.method_23318() - player.method_23318() > 2.0)) {
                  launches++;
                  startPearl(true);
                  pearl(var0, var1);
                  return;
               }

               beginFall(var1);
            }

            dev.uwuclient.h.h.m var29 = dev.uwuclient.h.h.drop(
               dev.uwuclient.h.h.state(var2, var3), player.method_5751(), var5.field_1325 + 1.4, 0, 0.0F, 0.0F, false
            );
            int var30 = Math.max(1, var29.ticks());
            boolean var14 = var4.field_1351 > var5.field_1325 - 0.2;
            holdFlight(var1, var30, var10);
            if (landingDue(var1)) {
               saveLanding(var0, var1, "Due");
            } else if (!guardAir(var1, var14 && var3.field_1351 < 0.0 && var30 <= 5)) {
               if (var14 && diveWorth(var1)) {
                  startGlide(false);
                  glide(var0, var1);
               } else {
                  double[] var15 = dev.uwuclient.h.h.state(var2, var3);
                  dev.uwuclient.h.h.fall(var15, 0.0, 0.0);
                  class_243 var16 = new class_243(var15[0], var15[1] + player.method_5751(), var15[2]);
                  boolean var17 = var30 <= 7;
                  if (var17 && tick - smashFailedAt <= 2 && var5.method_49271(var4) <= var8 * var8) {
                     AIM.look(smashPoint(var4, var5), var1.aimSpeed() * 2.2);
                  } else if (var17) {
                     double[] var18 = (double[])var15.clone();
                     dev.uwuclient.h.h.fall(var18, 0.0, 0.0);
                     class_243 var19 = new class_243(var18[0], var18[1] + player.method_5751(), var18[2]);
                     class_243 var20 = smashPoint(var16, track.box(1));
                     class_243 var21 = smashPoint(var19, track.box(2));
                     AIM.follow(var30 <= 2 ? var20 : var20.method_35590(var21, 0.5), var1.aimSpeed() * 2.2);
                  } else {
                     AIM.look(smashPoint(var16, track.box(1)), var1.aimSpeed());
                  }

                  status = var17 ? "Smash" : "Falling on them";
                  double var31 = Math.sqrt(var5.method_49271(var4));
                  boolean var32 = var3.field_1351 < 0.0;
                  boolean var33 = !player.method_6128() || chestAt >= 0 && tick - chestAt >= releaseLag();
                  if (var32 && fall >= 1.7 && var31 <= var8 && tick - smashAt >= 11 && clearTo(var4, var5) && var33) {
                     boolean var34 = laterSmash(var8, var6);
                     int var35 = reachTicks(var8, var6);
                     boolean var24 = var1.stunSlam.enabled() && kit.inHotbar(d.j.AXE);
                     boolean var36 = target.method_6115() && target.method_6030().method_57826(class_9334.field_56396);
                     boolean var26 = var3.field_1351 < -1.15 || track.speed() > 0.12;
                     if (var24 && slamAxes > 0 && tick - axeAt <= 5) {
                        boolean var37 = var36 && target.field_6235 > 0 && target.field_6235 >= 10 - (tick - axeAt) - 1;
                        boolean var28 = var36 && slamAxes < 3 && (var37 || !slamSure && slamAxes < 2 && var35 >= 2);
                        act = h.y.SMASH;
                        actAxe = var28;
                        keys = NO_KEYS;
                     } else if (var24 && tick >= shieldDownUntil && r.shielded(player, target, 10)) {
                        int var27 = target.method_6048() + 2 * latency();
                        slamAxes = 0;
                        slamSure = var27 >= 4;
                        act = h.y.SMASH;
                        actAxe = var27 >= 2;
                        keys = NO_KEYS;
                     } else if (!(var31 <= 2.4) && !var26 && !shieldExpected() && var34) {
                        status = "Smash";
                        steer(1, false);
                     } else {
                        act = h.y.SMASH;
                        actAxe = false;
                        keys = NO_KEYS;
                     }
                  } else {
                     class_243 var22 = arrival(var30);
                     double var23 = steer(var22, var30, var30 > 4);
                     if (trace) {
                        devAir = String.format(
                           Locale.ROOT,
                           " tgt=(%.1f %.1f %.1f) goal=(%.1f %.1f) gap=%.1f ticks=%d miss=%.1f sword=%s",
                           target.method_23317(),
                           target.method_23318(),
                           target.method_23321(),
                           var22.field_1352,
                           var22.field_1350,
                           var31,
                           var30,
                           var23,
                           holdSword
                        );
                     }

                     boolean var25 = !canStillSmash(var8, var6);
                     if (!var25 && (var14 || !var32)) {
                        if (var1.block.enabled() && var14 && var30 >= 9 && var23 <= 1.2 && act == h.y.NONE && raiseShield(var1)) {
                           status = "Falling with the shield up";
                        }
                     } else {
                        saveLanding(var0, var1, "Missed");
                     }
                  }
               }
            }
         }
      } else {
         enter(h.t.GROUND);
         ground(var0, var1);
      }
   }

   private static void holdFlight(dev.uwuclient.h.g var0, int var1, double var2) {
      int var4 = player.method_31548().method_67532();
      int var5 = kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : -1;
      if (tick - axeAt <= 3 + latency()) {
         select(var5);
      } else if (!var0.swap.enabled()) {
         select(var5);
      } else {
         int var6 = kit.swapSlot();
         int var7 = kit.inHotbar(d.j.SWORD) ? kit.slot(d.j.SWORD) : -1;
         if (!kit.inHotbar(d.j.SHIELD) || var4 != kit.slot(d.j.SHIELD) || !heldUse && var1 >= 12) {
            if (var7 == -1) {
               holdSword = false;
            }

            select(holdSword ? var7 : (var6 != -1 ? var6 : (var7 != -1 ? var7 : var5)));
         }
      }
   }

   private static void beginFall(dev.uwuclient.h.g var0) {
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
      holdSword = var0.swap.enabled() && kit.inHotbar(d.j.SWORD) && var1 >= 18;
   }

   private static boolean canGlide(dev.uwuclient.h.g var0) {
      class_1799 var1 = u.chest(player);
      return var0.glide.enabled() && kit.inHotbar(d.j.ELYTRA) && u.chestplate(var1) && tick - chestAt > 10;
   }

   private static boolean diveWorth(dev.uwuclient.h.g var0) {
      if (canGlide(var0) && !diveSpent && target != null && !(player.method_18798().field_1351 > 0.15) && threat() < 0 && !player.method_5799()) {
         double var1 = player.method_23318() - target.method_5829().field_1325;
         class_243 var3 = arrival(
            Math.max(1, dev.uwuclient.h.h.ticksToFloor(player.method_23318(), player.method_18798().field_1351, target.method_23318() + 3.0))
         );
         return var1 >= 8.0 && horizontal(player.method_73189(), var3) >= 3.0;
      } else {
         return false;
      }
   }

   private static void startGlide(boolean var0) {
      glideSave = var0;
      glideOrigin = player.method_73189();
      wornAt = -1000;
      enter(h.t.GLIDE);
      glides++;
      devGlides++;
      if (trace) {
         note(
            String.format(
               Locale.ROOT,
               "elytra (%s) from %.1f over them, %.1f off",
               var0 ? "a landing" : "a dive",
               target == null ? 0.0 : player.method_23318() - target.method_23318(),
               target == null ? 0.0 : horizontal(player.method_73189(), target.method_73189())
            )
         );
      }
   }

   private static void glide(class_310 var0, dev.uwuclient.h.g var1) {
      boolean var2 = player.method_6128();
      boolean var3 = u.wearingElytra(player);
      class_243 var4 = player.method_73189();
      class_243 var5 = player.method_18798();
      double var6 = p.floor(level, var4, player);
      double var8 = var4.field_1351 - var6;
      keys = NO_KEYS;
      if (player.method_24828() || player.method_5799()) {
         enter(h.t.GROUND);
      } else if (!var3) {
         if (wornAt >= 0 && tick - wornAt > 3 + latency()) {
            note("the elytra did not go on");
            enter(h.t.AIR);
         } else {
            if (wornAt < 0 && kit.inHotbar(d.j.ELYTRA)) {
               act = h.y.USE;
               actSlot = kit.slot(d.j.ELYTRA);
               keys = new class_10185(false, false, false, false, !lastJump, false, false);
               status = glideSave ? "Elytra on to land" : "Elytra on";
            } else if (wornAt < 0) {
               enter(h.t.AIR);
            }
         }
      } else if (!var2) {
         if (tick - wornAt > 8 + latency()) {
            note("the elytra did not open");
            chestOn(var1, "no glide");
         } else {
            keys = new class_10185(false, false, false, false, !lastJump, false, false);
            status = "Opening the elytra";
         }
      } else if (!glideSave && target != null) {
         int var23 = threat();
         if (var23 >= 0 && var23 <= 10) {
            chestOn(var1, "a dive at us");
         } else {
            double var24 = smashReach(var1) - 0.12;
            class_243 var13 = player.method_33571();
            class_243 var14 = diveAim(var13);
            float[] var15 = diveAngles(var13, var14, player.method_36454());
            AIM.look(var15[0], var15[1], var1.aimSpeed() * 2.2);
            boolean var16 = AIM.error(player) < 25.0F;
            status = "Elytra dive";
            h.n var17 = diveHit(0, var24, var6);
            h.n var18 = diveHit(1, var24, var6);
            if (trace) {
               devAir = String.format(
                  Locale.ROOT,
                  " dive aim=(%.1f %.1f %.1f) now=%s/%d/%.1f%s later=%s/%d over=%.1f flat=%.1f",
                  var14.field_1352,
                  var14.field_1351,
                  var14.field_1350,
                  var17.hits(),
                  var17.ticks(),
                  var17.fall(),
                  var17.crit() ? "c" : "",
                  var18.hits(),
                  var18.ticks(),
                  var4.field_1351 - target.method_5829().field_1325,
                  horizontal(var13, var14)
               );
            }

            if (var17.hits() && var16) {
               boolean var25 = var1.duelLaunch.is("Smart") && fleePearl() == null;
               boolean var26 = var25 && target.method_24828() && track.speed() < 0.06 && !shieldExpected();
               boolean var27 = var26 && var1.swap.enabled() && kit.swapSlot() != -1 && var17.ticks() >= 8 && (!var18.hits() || var18.ticks() - 1 < 8);
               boolean var22 = var25 && a.brakeForPass(target.method_73189().method_1020(var4), var5, track.vx(), track.vz(), var17.ticks(), releaseLag());
               if (devEarly || var27 || var22 || devCrit && var17.crit() && !var18.crit() || !var18.hits()) {
                  note(
                     String.format(
                        Locale.ROOT,
                        "chestplate on: smash in %d, fall %.1f%s, %s",
                        var17.ticks(),
                        var17.fall(),
                        var17.crit() ? " crit" : "",
                        var22
                           ? "brake before passing"
                           : (var27 ? "charge against a steady target" : (devCrit && var17.crit() ? "the last critical moment" : "the last moment"))
                     )
                  );
                  chestOn(var1, "the dive lands");
               }
            } else if (!var18.hits()
               && var16
               && var5.field_1351 < -0.3
               && var4.field_1351 - target.method_5829().field_1325 < 9.0
               && horizontal(var13, var14) < 5.0) {
               note(
                  String.format(
                     Locale.ROOT, "chestplate on: a try, %.1f over them, %.1f off", var4.field_1351 - target.method_5829().field_1325, horizontal(var13, var14)
                  )
               );
               chestOn(var1, "a try");
            } else {
               class_243 var19 = var14.method_1020(var13);
               boolean var20 = var5.field_1352 * var19.field_1352 + var5.field_1350 * var19.field_1350 < 0.0
                  && horizontal(var4, target.method_73189()) > 3.0
                  && var13.field_1351 < var14.field_1351 + 4.0;
               double var21 = var4.field_1351 - target.method_5829().field_1325;
               if (var21 < 4.0 || stateTicks > 160 || player.field_5976 || var20 && var21 < 8.0) {
                  chestOn(var1, var21 < 4.0 ? "too low" : (var20 ? "past them" : (player.field_5976 ? "a wall" : "too long")));
               } else {
                  if (var20) {
                     AIM.look(yawTo(var4, target.method_73189()), -5.0F, var1.aimSpeed() * 2.2);
                     status = "Coming round";
                  }
               }
            }
         }
      } else {
         status = "Gliding down";
         float var10 = a.landingPitch(var8, var5.field_1351);
         class_243 var11 = target != null ? target.method_73189() : glideOrigin;
         float var12 = horizontal(var4, var11) > 3.0 ? yawTo(var4, var11) : player.method_36454();
         AIM.look(var12, var10, var1.aimSpeed());
      }
   }

   private static int releaseLag() {
      return 2 + latency();
   }

   private static class_238 diveBox(int var0) {
      class_243 var1 = target.method_73189();
      return target.method_5829().method_997(arrival(var0).method_1020(var1));
   }

   private static class_243 diveAim(class_243 var0) {
      double var1 = Math.max(1.0, player.method_18798().method_1033());
      class_238 var3 = target.method_5829();
      class_243 var4 = new class_243(target.method_23317(), var3.field_1322 + var3.method_17940() * 0.7, target.method_23321());

      for (int var5 = 0; var5 < 2; var5++) {
         int var6 = (int)Math.min(40.0, var0.method_1022(var4) / var1);
         class_243 var7 = arrival(Math.max(1, var6));
         var4 = new class_243(var7.field_1352, var7.field_1351 + var3.method_17940() * 0.7, var7.field_1350);
      }

      return var4;
   }

   private static float[] diveAngles(class_243 var0, class_243 var1, float var2) {
      double var3 = var1.field_1352 - var0.field_1352;
      double var5 = var1.field_1350 - var0.field_1350;
      double var7 = var0.field_1351 - var1.field_1351;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var7 > 0.0 && var9 < Math.min(1.5, var7 * 0.25)) {
         double var11 = var2 * (float) (Math.PI / 180.0);
         double var13 = -Math.sin(var11) * var3 + Math.cos(var11) * var5;
         return new float[]{var2, (float)Math.min(90.0, Math.toDegrees(Math.atan2(var7, var13)))};
      } else {
         return new float[]{
            yawTo(var0, var1),
            (float)class_3532.method_15350(-Math.toDegrees(Math.atan2(var1.field_1351 - var0.field_1351, Math.max(0.001, var9))), -30.0, 90.0)
         };
      }
   }

   private static h.n diveHit(int var0, double var1, double var3) {
      double[] var5 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());
      double var6 = fall;
      float var8 = player.method_36454();
      int var9 = releaseLag();
      double var10 = player.method_5751();
      double var12 = player.method_18381(class_4050.field_18076);

      for (int var14 = 1; var14 <= 160; var14++) {
         double var15 = var5[1];
         if (var14 <= var0 + var9) {
            class_238 var17 = diveBox(var14);
            class_243 var18 = new class_243(var5[0], var5[1] + var10, var5[2]);
            class_243 var19 = new class_243(
               (var17.field_1323 + var17.field_1320) / 2.0, var17.field_1322 + var17.method_17940() * 0.7, (var17.field_1321 + var17.field_1324) / 2.0
            );
            float[] var20 = diveAngles(var18, var19, var8);
            var8 = var20[0];
            dev.uwuclient.h.h.glide(var5, var20[0], var20[1], false);
         } else {
            dev.uwuclient.h.h.fall(var5, 0.0, 0.0);
         }

         if (var5[1] < var15) {
            var6 += var15 - var5[1];
         }

         if (var14 <= var0 + var9 && var5[4] > -0.5) {
            var6 = Math.min(var6, 1.0);
         }

         if (var5[1] <= var3) {
            return new h.n(false, var14, 0.0, false);
         }

         if (var14 > var0 + var9) {
            class_238 var39 = diveBox(var14);
            double var40 = dev.uwuclient.h.h.reach(var14 - var0 - var9, false) * 0.6;
            double var41 = var5[1] + var12;
            double var22 = Math.max(0.0, Math.max(var39.field_1323 - var5[0], var5[0] - var39.field_1320) - var40);
            double var24 = Math.max(0.0, Math.max(var39.field_1321 - var5[2], var5[2] - var39.field_1324) - var40);
            double var26 = var41 > var39.field_1325 ? var41 - var39.field_1325 : (var41 < var39.field_1322 ? var39.field_1322 - var41 : 0.0);
            double var28 = var1 - 0.3;
            if (var5[4] < 0.0 && var6 >= 1.7 && var22 * var22 + var26 * var26 + var24 * var24 <= var28 * var28) {
               double var30 = (var39.field_1323 + var39.field_1320) / 2.0 - var5[0];
               double var32 = (var39.field_1321 + var39.field_1324) / 2.0 - var5[2];
               double var34 = Math.hypot(var5[3], var5[5]);
               boolean var36 = var34 < 0.25 || Math.hypot(var30, var32) < 0.6 || (var30 * var5[3] + var32 * var5[5]) / var34 > 0.35;
               if (!var36) {
                  return new h.n(false, var14, 0.0, false);
               }

               double[] var37 = (double[])var5.clone();
               dev.uwuclient.h.h.fall(var37, 0.0, 0.0);
               boolean var38 = var37[1] > var3 + 0.05 && var14 - var0 >= 6;
               return new h.n(true, var14, var6, var38);
            }

            if (var41 < var39.field_1322 - 1.0) {
               return new h.n(false, var14, 0.0, false);
            }
         }
      }

      return new h.n(false, 160, 0.0, false);
   }

   private static void chestOn(dev.uwuclient.h.g var0, String var1) {
      diveSpent = true;
      int var2 = kit.inHotbar(d.j.CHEST) ? kit.slot(d.j.CHEST) : -1;
      note("chestplate back on: " + var1);
      if (var2 != -1) {
         act = h.y.USE;
         actSlot = var2;
      }

      enter(h.t.AIR);
      beginFall(var0);
   }

   private static boolean chestBack() {
      if (u.wearingElytra(player) && !player.method_6128() && kit.inHotbar(d.j.CHEST) && tick - chestAt >= 6) {
         status = "Chestplate back on";
         keys = NO_KEYS;
         act = h.y.USE;
         actSlot = kit.slot(d.j.CHEST);
         return true;
      } else {
         return false;
      }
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

   private static int reachTicks(double var0, double var2) {
      double[] var4 = dev.uwuclient.h.h.state(player.method_73189(), player.method_18798());
      double var5 = player.method_5751();
      int var7 = 0;

      for (int var8 = 0; var8 < 6; var8++) {
         if (var8 > 0) {
            dev.uwuclient.h.h.fall(var4, 0.0, 0.0);
         }

         double[] var9 = (double[])var4.clone();
         dev.uwuclient.h.h.fall(var9, 0.0, 0.0);
         class_243 var10 = new class_243(var4[0], var4[1] + var5, var4[2]);
         class_238 var11 = track.box(var8);
         boolean var12 = var8 == 0 || var4[1] > var2 + 1.0 && var9[1] > var2 + 0.05;
         if (!var12 || Math.sqrt(var11.method_49271(var10)) > var0 - (var8 == 0 ? 0.0 : 0.3) || var10.field_1351 <= var11.field_1322 + 0.4) {
            break;
         }

         var7++;
      }

      return var7;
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

   private static class_243 arrival(int var0) {
      class_243 var1 = fleePearl();
      if (var1 != null && var0 >= fleeTicks) {
         return var1;
      } else {
         class_243 var2 = target.method_73189();
         if (!(track.speed() < 0.06) && var0 > 1) {
            if (lineAt != tick) {
               lineAt = tick;
               lineEnd = runLimit(var2);
            }

            return a.intercept(var2, lineEnd, lineSpeed, var0, track.feet(var0).field_1351);
         } else {
            return track.feet(var0);
         }
      }
   }

   private static class_243 runLimit(class_243 var0) {
      double var1 = track.vx();
      double var3 = track.vz();
      class_243 var5 = player.method_73189();
      double var6 = (var1 * (var0.field_1352 - var5.field_1352) + var3 * (var0.field_1350 - var5.field_1350)) / Math.max(0.5, horizontal(var5, var0));
      double var8 = var6 > 0.05 ? 1.12 : 1.0;
      lineSpeed = track.speed() * var8;
      class_243 var10 = var0.method_1031(var1 * var8 * 45.0, 0.0, var3 * var8 * 45.0);
      class_243 var11 = var0.method_1031(0.0, 0.6, 0.0);
      class_3965 var12 = level.method_17742(new class_3959(var11, var10.method_1031(0.0, 0.6, 0.0), class_3960.field_17558, class_242.field_1348, player));
      if (var12.method_17783() != class_240.field_1333) {
         class_243 var13 = var12.method_17784().method_1020(var11);
         double var14 = var13.method_37267();
         var10 = var14 < 0.6 ? var0 : var0.method_1031(var13.field_1352 * (var14 - 0.5) / var14, 0.0, var13.field_1350 * (var14 - 0.5) / var14);
      }

      if (!target.method_24828()) {
         return var10;
      } else {
         int var16 = class_3532.method_15340(class_3532.method_15384(horizontal(var0, var10)), 1, 45);

         for (int var17 = 1; var17 <= var16; var17++) {
            class_243 var15 = var0.method_35590(var10, (double)var17 / var16).method_1031(0.0, 1.0, 0.0);
            if (level.method_17742(new class_3959(var15, var15.method_1031(0.0, -7.0, 0.0), class_3960.field_17558, class_242.field_1347, player))
                  .method_17783()
               == class_240.field_1333) {
               return var0.method_35590(var10, (double)(var17 - 1) / var16);
            }
         }

         return var10;
      }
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
                     fleeTicks = Math.max(1, var5 + 1 - 3);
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

   private static void saveLanding(class_310 var0, dev.uwuclient.h.g var1, String var2) {
      double var3 = p.floor(level, player.method_73189(), player);
      double var5 = player.method_18798().field_1351;
      if (target != null) {
         steer(Math.max(1, dev.uwuclient.h.h.ticksToFloor(player.method_23318(), var5, var3)), true);
      }

      if (var1.clutch.enabled() && danger(var3) && !(var5 >= 0.0)) {
         if (!windInTime(var3) && canGlide(var1) && player.method_23318() - var3 > elytraNeed(var5)) {
            startGlide(true);
            glide(var0, var1);
         } else {
            status = "Saving the landing";
            AIM.pitch(89.5F, var1.aimSpeed() * 2.2);
            if (kit.ready(d.j.WIND)
               && kit.usable(d.j.WIND)
               && player.method_36455() > 78.0F
               && tick - clutchAt > 10
               && windClutchNow(player.method_23318(), var5, player.method_5751(), var3)) {
               act = h.y.USE;
               actSlot = kit.slot(d.j.WIND);
               devLast = "clutch: " + var2;
            }
         }
      }
   }

   private static int windCooldown() {
      return Math.max(0, 10 - (tick - windUsedAt));
   }

   private static boolean windInTime(double var0) {
      if (!kit.ready(d.j.WIND)) {
         return false;
      } else {
         int[] var2 = clutchWindow(var0);
         return var2 != null && windCooldown() <= var2[1];
      }
   }

   private static double elytraNeed(double var0) {
      double[] var2 = new double[]{0.0, 0.0, 0.0, 0.0, var0, 0.0};

      for (int var3 = 0; var3 < 2 + latency(); var3++) {
         dev.uwuclient.h.h.fall(var2, 0.0, 0.0);
      }

      for (int var4 = 0; var4 < 60 && var2[4] < -0.45; var4++) {
         dev.uwuclient.h.h.glide(var2, 0.0F, -5.0F, false);
      }

      return -var2[1] + 3.0;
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
      double var10 = -1.5 * chargeScale + var2;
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

   private static int turnTicks() {
      return class_3532.method_15384(Math.max(0.0, 78.0 - player.method_36455()) * 20.0 / (module().aimSpeed() * 2.2));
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

   private static boolean landingDue(dev.uwuclient.h.g var0) {
      if (var0.clutch.enabled() && !player.method_24828() && !player.method_5799() && !(player.method_18798().field_1351 >= -0.08)) {
         double var1 = p.floor(level, player.method_73189(), player);
         if (!danger(var1)) {
            return false;
         } else {
            int[] var3 = kit.ready(d.j.WIND) ? clutchWindow(var1) : null;
            if (var3 != null && windCooldown() <= var3[1]) {
               int var7 = smashIn(smashReach(var0) - 0.12, var1);
               boolean var5 = var7 >= 0 && dev.uwuclient.h.h.motionAfter(player.method_18798().field_1351, var7) > -1.45;
               boolean var8 = r.shielded(player, target, 10) && (!var0.stunSlam.enabled() || !kit.inHotbar(d.j.AXE) || !var5);
               return var7 >= 0 && !var8 && tick - smashFailedAt > 2 ? false : var3[0] - turnTicks() <= 1;
            } else {
               double var4 = player.method_23318() - var1;
               if (canGlide(var0) && !(var4 > elytraNeed(player.method_18798().field_1351) + 4.0)) {
                  int var6 = smashIn(smashReach(var0) - 0.12, var1);
                  return var6 < 0 || r.shielded(player, target, 10) && (!var0.stunSlam.enabled() || !kit.inHotbar(d.j.AXE));
               } else {
                  return false;
               }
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
      if (var0 >= 0 && target != null && !target.method_24828() && !(target.method_23318() - player.method_23318() < 1.5)) {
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

   private static boolean raiseShield(dev.uwuclient.h.g var0) {
      if (kit.ready(d.j.SHIELD) && kit.usable(d.j.SHIELD)) {
         int var1 = kit.slot(d.j.SHIELD);
         if (var1 == 40) {
            int var2 = kit.inHotbar(d.j.SWORD)
               ? kit.slot(d.j.SWORD)
               : (kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : (kit.inHotbar(d.j.AXE) ? kit.slot(d.j.AXE) : -1));
            if (var2 == -1) {
               return false;
            }

            select(var2);
            holdSword = var2 == kit.slot(d.j.SWORD);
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
         AIM.look(var10, var11, var0.aimSpeed() * 2.2);
         keys = NO_KEYS;
         if (player.method_24828() && var8 < 2.6 && Math.abs(class_3532.method_15393(var10 - player.method_36454())) < 60.0F) {
            class_243 var12 = new class_243(
               class_3532.method_15374(player.method_36454() * (float) (Math.PI / 180.0)),
               0.0,
               -class_3532.method_15362(player.method_36454() * (float) (Math.PI / 180.0))
            );
            if (groundAlong(var13, var12, 3.5)) {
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

   private static boolean defend(class_310 var0, dev.uwuclient.h.g var1, int var2) {
      double var3 = var1.aimSpeed() * 2.2;
      class_243 var5 = player.method_73189();
      int var6 = diveEta();
      if (var6 > 30 && var2 > 0 && tick >= evadeUntil) {
         return false;
      } else if (pearlAway(var1, var6)) {
         return true;
      } else {
         boolean var7 = dodgeDive(var1, var2);
         int var8 = 8 + 2 * latency();
         boolean var9 = !var7 && kit.ready(d.j.SHIELD) && kit.usable(d.j.SHIELD);
         if (!var9 && deflect(var1, var6)) {
            return true;
         } else {
            if (!var7 && var2 > var8 && tick - shieldAt > 14 && player.method_24828() && kit.ready(d.j.SHIELD) && kit.usable(d.j.SHIELD)) {
               class_243 var10 = blowFrom();
               double var11 = var10.field_1352 - var5.field_1352;
               double var13 = var10.field_1350 - var5.field_1350;
               double var15 = Math.hypot(var11, var13);
               if (var15 >= 3.0 && var2 > 24) {
                  return false;
               }

               if (var15 < 3.0) {
                  float var17 = var15 < 0.35 ? player.method_36454() : (float)(Math.toDegrees(Math.atan2(var13, var11)) - 90.0);
                  AIM.look(var17, -20.0F, var3);
                  class_243 var18 = new class_243(
                     class_3532.method_15374(player.method_36454() * (float) (Math.PI / 180.0)),
                     0.0,
                     -class_3532.method_15362(player.method_36454() * (float) (Math.PI / 180.0))
                  );
                  boolean var19 = Math.abs(class_3532.method_15393(var17 - player.method_36454())) < 60.0F;
                  keys = var19 && groundAlong(var5, var18, 3.5) ? new class_10185(false, true, false, false, false, false, false) : NO_KEYS;
                  if (kit.inHotbar(d.j.SHIELD)) {
                     select(kit.slot(d.j.SHIELD));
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
               class_243 var20 = var2 > 0 ? track.feet(var2) : target.method_73189();
               class_243 var21 = new class_243(var5.field_1352 - var20.field_1352, 0.0, var5.field_1350 - var20.field_1350);
               if (var21.method_1027() < 0.09) {
                  float var12 = player.method_36454() * (float) (Math.PI / 180.0);
                  var21 = new class_243(-class_3532.method_15374(var12), 0.0, class_3532.method_15362(var12));
               }

               var21 = var21.method_1029();
               if (track.speed() > 0.35) {
                  class_243 var23 = new class_243(-track.vz(), 0.0, track.vx()).method_1029();
                  if (var23.method_1026(var21) < 0.0) {
                     var23 = var23.method_1021(-1.0);
                  }

                  var21 = var21.method_1021(0.4).method_1019(var23).method_1029();
                  var20 = var5.method_1020(var21);
               }

               boolean var24 = var7 && tick < evadeUntil && evadeHeading != null;
               class_243 var25 = var24 && escapeRoute(var5, evadeHeading, 6.0) ? evadeHeading : dodgeHeading(var20);
               class_243 var14 = var25 != null ? var25 : escape(var21, 3.0);
               if (var7 && var14 != null) {
                  evadeHeading = var14;
                  if (!var24) {
                     evadeUntil = tick + 12;
                  }
               }

               if (var14 != null) {
                  float var26 = (float)(Math.toDegrees(Math.atan2(var14.field_1350, var14.field_1352)) - 90.0);
                  AIM.look(var26, 5.0F, var3);
                  status = "Getting out from under them";
                  holdGround(var1);
                  boolean var16 = AIM.error(player) < 40.0F
                     && groundAlong(var5, dev.uwuclient.h.h.direction(player.method_36454(), 0.0F), var25 != null ? 6.0 : 1.5);
                  keys = new class_10185(var16, false, false, false, var16 && player.method_24828() && var25 != null, false, var16 && var25 != null);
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
   }

   private static boolean shouldEat(dev.uwuclient.h.g var0) {
      if (tick >= eatUntil && player.method_24828()) {
         float var1 = player.method_6032();
         double var2 = horizontal(player.method_73189(), target.method_73189());
         if (var0.eat.enabled() && kit.ready(d.j.GAPPLE) && Float.isFinite(var1)) {
            boolean var4 = var1 <= var0.eatAt.get() * 2.0 && !player.method_6059(class_1294.field_5924);
            if (var4 && (var2 > 3.5 || var1 <= 6.0F)) {
               eatRole = d.j.GAPPLE;
               return true;
            }
         }

         int var8 = player.method_7344().method_7586();
         d.j var5 = kit.ready(d.j.FOOD) ? d.j.FOOD : (kit.ready(d.j.GAPPLE) && kit.count(d.j.GAPPLE) > 8 ? d.j.GAPPLE : null);
         int var6 = diveEta();
         boolean var7 = var6 < 0 || var6 > 36;
         if (!var0.eat.enabled() || var5 == null || !var7 || var8 > 12 && (var8 > 15 || !(var2 > 6.0))) {
            return false;
         } else {
            eatRole = var5;
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean buff(class_310 var0, dev.uwuclient.h.g var1) {
      if (var1.potions.enabled() && live && player.method_24828() && tick - buffAt >= 30) {
         d.j var2 = !player.method_6059(class_1294.field_5910) && kit.ready(d.j.STRENGTH)
            ? d.j.STRENGTH
            : (!player.method_6059(class_1294.field_5904) && kit.ready(d.j.SPEED) ? d.j.SPEED : null);
         if (var2 != null && !(horizontal(player.method_73189(), target.method_73189()) < 9.0) && target.method_24828()) {
            status = "Throwing a potion";
            AIM.pitch(89.5F, var1.aimSpeed() * 2.2);
            if (player.method_36455() > 80.0F) {
               act = h.y.USE;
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

   private static void eat(class_310 var0, dev.uwuclient.h.g var1) {
      int var2 = var1.block.enabled() ? diveEta() : -1;
      int var3 = player.method_6115() ? player.method_6014() : 32;
      if (kit.ready(eatRole)
         && stateTicks <= 60
         && (player.method_24828() || stateTicks <= 3 || player.method_6115())
         && (eatRole == d.j.GAPPLE || var2 < 0 || var2 > var3 + 4)
         && (var2 < 0 || var2 > 10 || !slammer(var1) && (!kit.ready(d.j.SHIELD) || !kit.usable(d.j.SHIELD)))) {
         if (eatStarted && !player.method_6115()) {
            devEats++;
            eatUntil = tick + 60;
            enter(h.t.GROUND);
         } else {
            int var4 = kit.slot(eatRole);
            if (var4 == 40) {
               select(kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : -1);
            } else {
               select(var4);
            }

            holdUse = true;
            if (player.method_6115()) {
               eatStarted = true;
            }

            status = eatRole == d.j.GAPPLE ? "Eating a golden apple" : "Eating";
            AIM.look(body(target), var1.aimSpeed());
            class_243 var5 = player.method_73189();
            class_243 var6 = new class_243(var5.field_1352 - target.method_23317(), 0.0, var5.field_1350 - target.method_23321());
            boolean var7 = var6.method_1027() > 1.0E-4 && canBackUp(var5);
            boolean var8 = AIM.error(player) < 45.0F;
            keys = new class_10185(false, var7 && var8, false, false, false, false, false);
         }
      } else {
         eatUntil = tick + 40;
         enter(h.t.GROUND);
      }
   }

   private static boolean upkeep(class_310 var0, dev.uwuclient.h.g var1) {
      if (player.method_24828() && tick >= swapUntil) {
         int var2 = -1;
         int var3 = 0;
         class_1799 var4 = player.method_6079();
         boolean var5 = var4.method_57826(class_9334.field_54274);
         boolean var6 = var4.method_57826(class_9334.field_56396);
         boolean var7 = false;
         if (!var1.totem.enabled() || var5 || !kit.has(d.j.TOTEM) || kit.slot(d.j.TOTEM) == 40 || var6 && !(player.method_6032() <= 10.0F)) {
            if (var1.block.enabled() && var4.method_7960() && kit.has(d.j.SHIELD) && kit.slot(d.j.SHIELD) != 40) {
               var2 = kit.slot(d.j.SHIELD);
               var3 = 40;
               status = "Shield into the off hand";
            } else if (var1.inventory.enabled()) {
               boolean var8 = var1.potions.enabled()
                  && live
                  && tick - buffAt >= 30
                  && target != null
                  && target.method_24828()
                  && horizontal(player.method_73189(), target.method_73189()) >= 9.0;

               for (d.j var12 : new d.j[]{
                  d.j.MACE, d.j.WIND, d.j.PEARL, d.j.AXE, d.j.GAPPLE, d.j.SHIELD, d.j.ELYTRA, d.j.FOOD, d.j.SWORD, d.j.STRENGTH, d.j.SPEED
               }) {
                  int var13 = kit.slot(var12);
                  if ((var12 != d.j.ELYTRA || var1.glide.enabled() && !u.wearingElytra(player))
                     && (var12 != d.j.STRENGTH || var8 && !player.method_6059(class_1294.field_5910))
                     && (
                        var12 != d.j.SPEED
                           || var8 && !player.method_6059(class_1294.field_5904) && (!kit.ready(d.j.STRENGTH) || player.method_6059(class_1294.field_5910))
                     )
                     && var13 >= 9
                     && var13 != 40) {
                     boolean var14 = var12 != d.j.SHIELD && var12 != d.j.FOOD && var12 != d.j.SWORD;
                     int var15 = freeHotbar(var14, var12 != d.j.ELYTRA);
                     if (var15 != -1) {
                        var2 = var13;
                        var3 = var15;
                        var7 = var12 == d.j.MACE || var12 == d.j.WIND;
                        status = "Refilling the hotbar";
                        break;
                     }
                  }
               }
            }
         } else {
            var2 = kit.slot(d.j.TOTEM);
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
               AIM.look(body(target), var1.aimSpeed());
            }

            act = h.y.SWAP;
            actSlot = var2;
            actButton = var3;
            return true;
         }
      } else {
         return false;
      }
   }

   private static int freeHotbar(boolean var0, boolean var1) {
      class_1661 var2 = player.method_31548();

      for (int var3 = 0; var3 < 9; var3++) {
         if (var2.method_5438(var3).method_7960()) {
            return var3;
         }
      }

      if (!var0) {
         return -1;
      } else {
         for (int var9 = 8; var9 >= 0; var9--) {
            boolean var4 = u.mace(var2.method_5438(var9));

            for (d.j var8 : (d.j[])((d.j[])EnumValues.values(d.j.class))) {
               var4 |= kit.slot(var8) == var9;
            }

            if (!var4 && var9 != var2.method_67532()) {
               return var9;
            }
         }

         if (!var1) {
            return -1;
         } else {
            for (d.j var13 : new d.j[]{d.j.FOOD, d.j.SWORD, d.j.SHIELD, d.j.ELYTRA}) {
               if (kit.inHotbar(var13) && kit.slot(var13) != var2.method_67532()) {
                  return kit.slot(var13);
               }
            }

            return -1;
         }
      }
   }

   private static void select(int var0) {
      if (var0 >= 0 && var0 < 9 && player.method_31548().method_67532() != var0) {
         player.method_31548().method_61496(var0);
      }
   }

   private static void use(class_310 var0) {
      int var1 = actSlot;
      if (var1 != -1 && var0.field_1761 != null && !player.method_6115()) {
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
               select(kit.inHotbar(d.j.MACE) ? kit.slot(d.j.MACE) : -1);
            }
         }

         class_1799 var8 = player.method_5998(var2).method_7972();
         if (!var8.method_7960() && !player.method_7357().method_7904(var8)) {
            class_243 var4 = inherited();
            if (var0.field_1761.method_2919(player, var2) instanceof class_9860 var6) {
               if (var6.comp_2909() == class_9861.field_52427) {
                  player.method_6104(var2);
                  player.method_7350();
               }

               var0.field_1773.field_4012.method_3215(var2);
               sinceSwing = 0;
               boolean var7 = deflecting;
               deflecting = false;
               if (u.windCharge(var8)) {
                  chargeThrows++;
                  chargeThrownAt = tick;
                  chargeInherited = var4;
                  if (var7) {
                     deflectAt = tick;
                     devDeflects++;
                     devLast = "wind charge into their dive";
                  } else if (state == h.t.WIND && !windThrown) {
                     windThrown = true;
                  } else if (state == h.t.PEARL && pearlThrownAt >= 0 && pearlChargeAt < 0) {
                     pearlChargeAt = tick;
                  } else {
                     clutchAt = tick;
                     devClutches++;
                     impulseY = p.floor(level, player.method_73189(), player);
                  }

                  windUsedAt = tick;
               } else if (u.elytra(var8)) {
                  wornAt = tick;
                  devWears++;
               } else if (u.chestplate(var8)) {
                  chestAt = tick;
                  if (state == h.t.GLIDE && landedAt >= 0) {
                     enter(h.t.AIR);
                  }
               } else if (var8.method_31574(class_1802.field_8436)) {
                  buffAt = tick;
               } else if (u.pearl(var8)) {
                  if (state != h.t.PEARL) {
                     awayAt = tick;
                     devAways++;
                     note("pearl away");
                  }

                  pearlThrownAt = tick;
                  pearlOriginY = player.method_23318();
                  pearlFrom = new class_243(player.method_23317(), player.method_23320() - 0.1, player.method_23321());
                  pearlMotion = player.method_5828(1.0F).method_1021(1.5 * pearlScale).method_1019(var4);
                  pearlInherited = var4;
                  pearlThrowScale = pearlScale;
                  pearlMeasured = false;
                  pearlPending = true;
                  pearl = null;
               }

               if (trace) {
                  note("use " + var8.method_7909() + " pitch " + player.method_36455() + " state " + state);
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
      class_3966 var3 = j.pick(player, player.method_36454(), player.method_36455(), target, var1);
      boolean var4 = target.method_5829().method_1006(player.method_33571());
      if (var3 == null && var4) {
         var3 = new class_3966(target, player.method_33571());
      }

      return var3 != null && (!var0 || var4 || j.sentHits(player, target)) ? var3 : null;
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
      if (target != null && kit != null) {
         dev.uwuclient.h.g var1 = module();
         int var2 = player.method_31548().method_67532();
         double var3 = player.method_7279();
         float var5 = (float)class_3532.method_15350((sinceSwing - 0.5) / var3, 0.0, 1.0);
         class_3966 var6 = pick(false);
         double var7 = Math.sqrt(target.method_5829().method_49271(player.method_33571()));
         if (var6 == null) {
            select(var2);
            smashFailedAt = tick;
            note(String.format(Locale.ROOT, "smash: crosshair not on them, gap %.1f err %.1f", var7, AIM.error(player)));
         } else {
            boolean var9 = actAxe;
            actAxe = false;
            if (var9 && var1.stunSlam.enabled() && kit.inHotbar(d.j.AXE)) {
               select(kit.slot(d.j.AXE));
               if (attack(var0, var6)) {
                  axeAt = tick;
                  sinceSwing = 0;
                  slamAxes++;
                  devAxes++;
                  shieldDownUntil = tick + 90;
                  r.shieldBroken(player, target, 4 + 2 * latency());
                  devLast = "axe into the shield";
                  note(
                     String.format(
                        Locale.ROOT, "axe %d into the shield, gap %.1f, their shield up for %d ticks, sure %s", slamAxes, var7, target.method_6048(), slamSure
                     )
                  );
               } else {
                  select(var2);
               }
            } else if (!kit.inHotbar(d.j.MACE)) {
               select(var2);
            } else {
               class_1799 var10 = player.method_31548().method_5438(var2);
               double var11 = fall;
               int var13 = var1.bestMace.enabled() ? kit.bestMace(target, var11) : kit.slot(d.j.MACE);
               select(var13 == -1 ? kit.slot(d.j.MACE) : var13);
               class_1799 var14 = player.method_6047();
               if (!attack(var0, var6)) {
                  select(var2);
               } else {
                  boolean var15 = var5 > 0.9F && !player.method_5624();
                  smashAt = tick;
                  sinceSwing = 0;
                  smashFell = var11;
                  smashFromY = player.method_23318();
                  fall = 0.0;
                  impulseY = player.method_23318();
                  devSmashes++;
                  if (var15) {
                     devCrits++;
                  }

                  slamAxes = 0;
                  devLast = String.format(
                     Locale.ROOT,
                     "smash fall %.1f gap %.1f charge %.2f (%s) crit %s with density %d breach %d",
                     var11,
                     var7,
                     var5,
                     var10.method_7909(),
                     var15,
                     d.level(player, class_1893.field_50157, var14),
                     d.level(player, class_1893.field_50158, var14)
                  );
                  if (trace) {
                     note(devLast);
                  }

                  if (var1.swap.enabled() && player.method_31548().method_67532() != var2 && !u.mace(var10)) {
                     select(var2);
                  }
               }
            }
         }
      }
   }

   private static void hit(class_310 var0) {
      if (target != null) {
         class_3966 var1 = pick();
         boolean var2 = r.breaksShields(player.method_6047()) && target.method_6039();
         if (var1 != null && attack(var0, var1)) {
            sinceSwing = 0;
            devHits++;
            if (var2) {
               axeAt = tick;
               shieldDownUntil = tick + 90;
               r.shieldBroken(player, target, 4 + 2 * latency());
               devAxes++;
               devLast = "axe into the shield on the ground";
               note("axe into their shield on the ground");
            }
         }
      }
   }

   private static void swap(class_310 var0) {
      if (actSlot != -1 && x.ready(var0, player) && !player.method_56992()) {
         var0.field_1761.method_2906(player.field_7498.field_7763, u.menuSlot(actSlot), actButton, class_1713.field_7791, player);
         x.clicked(player);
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
         && (!player.method_6128() || running)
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
      class_640 var0 = player.field_3944.method_2871(player.method_5667());
      return var0 == null ? 1 : class_3532.method_15340(class_3532.method_15384(var0.method_2959() / 50.0), 0, 8);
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

   private static class_243 smashPoint(class_243 var0, class_238 var1) {
      double var2 = class_3532.method_15350(var0.field_1351, var1.field_1322 + var1.method_17940() * 0.45, var1.field_1325 - 0.3);
      return new class_243((var1.field_1323 + var1.field_1320) / 2.0, var2, (var1.field_1321 + var1.field_1324) / 2.0);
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
         class_3965 var5 = level.method_17742(new class_3959(var4, var4.method_1031(0.0, -3.6, 0.0), class_3960.field_17558, class_242.field_1347, player));
         return var5.method_17783() != class_240.field_1333 && !level.method_8316(var5.method_17777()).method_15767(class_3486.field_15518);
      }
   }

   private static boolean safeStep(class_243 var0, class_243 var1) {
      return groundAlong(var0, var1, 1.3) && level.method_8587(player, player.method_5829().method_997(var1.method_1021(0.65)));
   }

   private static boolean canBackUp(class_243 var0) {
      return safeStep(var0, dev.uwuclient.h.h.direction(player.method_36454(), 0.0F).method_1021(-1.0));
   }

   private static boolean groundAlong(class_243 var0, class_243 var1, double var2) {
      int var4 = class_3532.method_15384(var2 / 0.75);

      for (int var5 = 1; var5 <= var4; var5++) {
         if (!groundAhead(var0, var1, var2 * var5 / var4)) {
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
      act = h.y.NONE;
      AIM.reset();
      if (running) {
         if (dev.uwuclient.packages.duels.o_.p.holds()) {
            live = false;
            acquiredAt = null;
         }

         state = h.t.IDLE;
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
      pearlPending = false;
      evadeUntil = 0;
      swapUntil = 0;
      eatUntil = 0;
      pearlRetryAt = 0;
      buffAt = -1000;
      awayAt = -1000;
      deflectAt = -1000;
      smashFailedAt = -1000;
      clutchAt = -1000;
      axeAt = -1000;
      smashAt = -1000;
      windUsedAt = -1000;
      shieldBrokeAt = -1000;
      shieldUsedAt = -1000;
      correctedAt = -1000;
      smashFell = -1.0;
      sinceSwing = 0;
      lastHeld = null;
      lastJump = false;
      glideSave = false;
      diveSpent = false;
      awayPlan = null;
      evadeHeading = null;
      chestAt = -1000;
      wornAt = -1000;
      landedAt = -1;
      deflecting = false;
      pearl = null;
      pearlTeleported = false;
      fall = 0.0;
      impulseY = Double.NaN;
      lastHealth = -1.0F;
      slamAxes = 0;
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
               Files.write(Path.of("mk-" + var4 + ".txt"), TRACE);
            } catch (IOException var3) {
               qo.LOGGER.warn("[MK-QA] trace not written", var3);
            }

            TRACE.clear();
         } else if (var0.equals("air")) {
            devFallUntil = tick + 40;
         } else if (var0.startsWith("crit;")) {
            devCrit = Boolean.parseBoolean(var0.substring("crit;".length()));
         } else if (var0.startsWith("early;")) {
            devEarly = Boolean.parseBoolean(var0.substring("early;".length()));
         } else if (var0.startsWith("shieldonly;")) {
            devShieldOnly = Boolean.parseBoolean(var0.substring("shieldonly;".length()));
         } else if (var0.equals("forget")) {
            KNOWN.clear();
         } else if (var0.equals("reset")) {
            devAir = "";
            devLast = "";
            devGlides = 0;
            devCrits = 0;
            devSwaps = 0;
            devEats = 0;
            devAxes = 0;
            devBlocks = 0;
            devClutches = 0;
            devCatches = 0;
            devLaunches = 0;
            devSmashes = 0;
            devAways = 0;
            devWears = 0;
            devHits = 0;
            devDeflects = 0;
         } else {
            qo.LOGGER.info("[MK-QA] fps={}", class_310.method_1551().method_47599());

            for (Entry var2 : KNOWN.entrySet()) {
               qo.LOGGER
                  .info(
                     "[MK-QA] known {}: slams {} breaks {} blocked {}",
                     new Object[]{var2.getKey(), ((int[])var2.getValue())[0], ((int[])var2.getValue())[1], ((int[])var2.getValue())[2]}
                  );
            }

            qo.LOGGER
               .info(
                  "[MK-QA] state={} status={} controlling={} live={} target={} launch={} smashes={} crits={} launches={} catches={} dives={} wears={} aways={} clutches={} deflects={} blocks={} axes={} hits={} eats={} swaps={} last={}",
                  new Object[]{
                     state,
                     status,
                     controlling(),
                     live,
                     target == null ? "none" : target.method_5477().getString(),
                     launch,
                     devSmashes,
                     devCrits,
                     devLaunches,
                     devCatches,
                     devGlides,
                     devWears,
                     devAways,
                     devClutches,
                     devDeflects,
                     devBlocks,
                     devAxes,
                     devHits,
                     devEats,
                     devSwaps,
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

   public static String devLast() {
      return devLast;
   }

private record c(float yaw, float pitch, int ticks, class_243 lands, class_243 origin, class_243 inherited) {
}

   private static enum g {
      WIND,
      PEARL,
      BOTH;

}

   private record n(boolean hits, int ticks, double fall, boolean crit) {
}

   private static enum t {
      IDLE,
      GROUND,
      WIND,
      PEARL,
      AIR,
      GLIDE,
      EAT;

}

   private static enum y {
      NONE,
      USE,
      SMASH,
      HIT,
      SWAP;

}
}
