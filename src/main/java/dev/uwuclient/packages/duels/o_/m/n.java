package dev.uwuclient.packages.duels.o_.m;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ef.j;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1454;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.duels.oa.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_8103;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2846.class_2847;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class n {
   private static final u AIM = new u();
   private static final dev.uwuclient.packages.duels.o_.m.l WINDOW = new dev.uwuclient.packages.duels.o_.m.l();
   private static final dev.uwuclient.qu.s.m HELD = new dev.uwuclient.qu.s.m();
   private static final Map<class_2338, Integer> REJECTED = new HashMap<>();
   private static final Map<class_2338, n.d> CRYSTAL_SENT = new HashMap<>();
   private static final Map<Integer, Integer> HIT = new HashMap<>();
   private static final Map<class_2338, Integer> CRYSTAL_FAILS = new HashMap<>();
   private static final List<n.s> PLACED = new ArrayList<>();
   private static final List<n.g> THREATS = new ArrayList<>();
   private static final List<class_2338> ANCHORS = new ArrayList<>();
   private static final int[] LAST_SLOT = new int[((r.i[])EnumValues.values(r.i.class)).length];
   private static class_746 player;
   private static class_638 level;
   private static r kit;
   private static class_1309 target;
   private static class_1309 lastSeenTarget;
   private static class_243 lastSeenPosition;
   private static List<class_1511> crystals = List.of();
   private static boolean allies;
   private static n.c action;
   private static class_2338 focus;
   private static class_1511 lastCrystal;
   private static class_2338 lastAnchor;
   private static boolean running;
   private static boolean equipping;
   private static boolean eating;
   private static boolean mending;
   private static boolean retreating;
   private static boolean targetVisible;
   private static boolean swapOffhand;
   private static r.i usePlan = r.i.NONE;
   private static class_1792 useItem;
   private static class_243 pearlAim;
   private static int invSource = -1;
   private static int invButton = -1;
   private static int tick;
   private static int pauseUntil;
   private static int lastExecuted = -1;
   private static int lastAction = -1000;
   private static int selectedAt = -1000;
   private static int lastSeenAt;
   private static int swapUntil;
   private static int useUntil;
   private static int eatUntil;
   private static int mendUntil;
   private static int pearlUntil;
   private static int headUntil;
   private static int lastBlastAt = -1000;
   private static int threatAge;
   private static int settledSince;
   private static int ownPopAt = -1000;
   private static int mendThrown;
   private static boolean safetyBlocked;
   private static boolean closing;
   private static boolean centre;
   private static float holeDanger;
   private static boolean ownsSilent;
   private static boolean blocking;
   private static boolean urgent;
   private static boolean pressed;
   private static int enemyHurtAt = -1000;
   private static int shieldUntil;
   private static int coverUntil;
   private static int denied;
   private static int peaceUntil;
   private static int ownPops;
   private static int idleTicks;
   private static int releasedTick = -1000;
   private static int launchedTick = -1000;
   private static int launchFromTick = -1000;
   private static int kbPearls;
   private static class_243 launchFrom;
   private static boolean pearlNow;
   private static float lifeBefore;
   private static n.c tapBlast;
   private static int windowHits;
   private static int taps;
   private static int tapSince = -1;
   private static int tapBlockedUntil;
   private static int rejWeak;
   private static int rejRatio;
   private static int rejSafe;
   private static int lastMissAt;
   private static boolean planning;
   private static String lastMiss = NativeModuleVault.literal(n.class, "OrYkIFiYu5JMBycxjqDtu1i/p2l2Rkvz/dPJzw==");
   private static float lastSelf;
   private static float lastDamage;
   private static n.o stallKind;
   private static class_2338 stallSpot;
   private static int stallSince;
   private static float mendWear;
   private static boolean mendUseless;
   private static b.f route;
   private static b.q routeFrom;
   private static class_243 waypoint;
   private static class_243 airborneWaypoint;
   private static class_243 lastPosition;
   private static int routeAt;
   private static int lastJump = -1000;
   private static int stuckTicks;
   private static class_2338 gateDone;
   private static class_2338 gateNear;
   private static int gateSince;
   private static int gateScanAt = -1000;
   private static int gateCount;
   private static String status = NativeModuleVault.literal(n.class, "yQzif7gvtGUq4jW/tCLZkCGAvm1DLMfimNxvwNAUpWw=");
   private static String shown = NativeModuleVault.literal(n.class, "/8LdEQKKuWijomFABm9QAhOQlwsrG80kdPTiig==");
   private static String traced = NativeModuleVault.literal(n.class, "O9dNRVjbP9qoClPK6c6ic729aZDt1sn1zNKuCA==");
   private static boolean trace;
   private static boolean devHuman;
   private static int placed;
   private static int broken;
   private static int bases;
   private static int anchorsFired;
   private static int covers;
   private static int heads;
   private static int swings;
   private static int totemSwaps;
   private static int swaps;
   private static int meals;
   private static int bottles;
   private static int pearls;
   private static int gateHits;
   private static int pops;
   private static int shields;
   private static int holes;

   private n() {
   }

   private static dev.uwuclient.o_.m.s module() {
      return (dev.uwuclient.o_.m.s)y.BOT_CRYSTAL;
   }

   private static boolean silent() {
      return module().aim.is("Silent");
   }

   private static boolean auto() {
      return module().movementMode.is("Automatic");
   }

   private static boolean fast() {
      return module().speed.is("Fast");
   }

   private static void turn(class_746 var0, float var1, float var2, float var3) {
      float var4 = B0.m76(var0);
      float var5 = B0.m77(var0);
      double var6 = class_3532.method_15393(var1 - var4);
      double var8 = class_3532.method_15363(var2, -90.0F, 90.0F) - var5;
      double var10 = Math.hypot(var6, var8);
      double var12 = var10 > var3 ? var3 / var10 : 1.0;
      double var14 = class_3532.method_15350((Double)class_310.method_1551().field_1690.method_42495().method_41753(), 0.0, 1.0) * 0.6F + 0.2F;
      double var16 = var14 * var14 * var14 * 8.0;
      double var18 = var16 * 0.15F;
      long var20 = Math.round(var6 * var12 / var18);
      long var22 = Math.round(var8 * var12 / var18);
      float var24 = var4 + (float)(var20 * var16) * 0.15F;
      float var25 = class_3532.method_15363(var5 + (float)(var22 * var16) * 0.15F, -90.0F, 90.0F);
      B0.m78(var0, var24, var25, 1000.0F);
   }

   private static boolean cameraAim() {
      return !silent() || usePlan == r.i.PEARL && !pearlNow || usePlan == r.i.XP || action != null && action.kind == n.o.GATE;
   }

   public static boolean controllingMovement() {
      return controlling() && auto();
   }

   public static boolean controlling() {
      return running
         && module().enabled()
         && (target != null || action != null || equipping || eating || mending || swapOffhand || usePlan != r.i.NONE || waypoint != null);
   }

   public static String status() {
      return status;
   }

   public static boolean holdingUse() {
      class_310 var0 = class_310.method_1551();
      return running
         && (eating || blocking)
         && module().enabled()
         && var0.field_1724 == player
         && player != null
         && player.method_6115()
         && useItem != null
         && player.method_6030().method_31574(useItem);
   }

   public static void frame(class_310 var0) {
      boolean var1 = running && module().enabled() && ready(var0) && !manual(var0) && tick >= pauseUntil;
      if (var1 && cameraAim()) {
         AIM.frame(var0, player, module().aimSpeed.get());
      } else if (var1) {
         AIM.rest();
      } else {
         AIM.reset();
      }
   }

   public static void beforeTick(class_310 var0) {
      planning = true;

      try {
         plan(var0);
      } finally {
         planning = false;
      }

      if (running) {
         updatePreview();
      }

      silentTick(var0);
      if (qo.DEV) {
         j.clientTick(var0);
      }
   }

   private static void silentTick(class_310 var0) {
      if (player != null && var0.field_1724 == player) {
         float var1 = (float)(module().aimSpeed.get() / 20.0);
         float[] var2 = running && module().enabled() && !cameraAim() && tick >= pauseUntil ? AIM.angles(player) : null;
         if (var2 != null) {
            B0.m79();
            turn(player, var2[0], var2[1], var1);
            ownsSilent = true;
         } else if (ownsSilent) {
            if (B0.m40()) {
               B0.m79();
               B0.m80(player, var1);
            }

            if (!B0.m40()) {
               ownsSilent = false;
            }
         }
      } else {
         ownsSilent = false;
      }
   }

   private static void plan(class_310 var0) {
      tick++;
      if (var0.field_1724 != player || var0.field_1687 != level) {
         stop();
         player = var0.field_1724;
         level = var0.field_1687;
         gateDone = null;
         gateSince = 0;
         mendUseless = false;
         Arrays.fill(LAST_SLOT, -1);
      }

      dev.uwuclient.o_.m.s var1 = module();
      if (!var1.enabled()) {
         if (running) {
            stop();
         }
      } else if (dev.uwuclient.o_.m.s.conflicts()) {
         var1.setEnabled(false);
         status = "Another module took control";
      } else {
         if (!PLACED.isEmpty()) {
            PLACED.removeIf(var0x -> tick >= var0x.until);
         }

         if (!var1.visualizer.enabled()) {
            dev.uwuclient.c.p.PLACEMENTS.clear();
         }

         if (ready(var0) && tick >= pauseUntil && !manual(var0)) {
            running = true;
            AIM.beginTick();
            if (lastPosition != null && player.method_73189().method_1025(lastPosition) > 64.0) {
               gateDone = null;
               gateSince = 0;
               route = null;
               resetPlacements();
               resetOpponent();
            }

            if (waypoint != null && lastPosition != null && player.method_24828() && player.method_73189().method_1025(lastPosition) < 4.0E-4) {
               stuckTicks++;
            } else {
               stuckTicks = 0;
            }

            if (lastPosition == null || player.method_73189().method_1025(lastPosition) > 9.0E-4) {
               settledSince = tick;
            }

            lastPosition = player.method_73189();
            if (player.method_24828() && tick - lastJump > 1) {
               airborneWaypoint = null;
            }

            if (action == null || action.kind != n.o.TAP) {
               tapSince = -1;
            }

            tapBlast = null;
            action = null;
            waypoint = null;
            urgent = false;
            swapOffhand = false;
            retreating = false;
            equipping = false;
            usePlan = r.i.NONE;
            invButton = -1;
            invSource = -1;
            pearlAim = null;
            pearlNow = false;
            kit = new r(player);

            for (r.i var5 : (r.i[])((r.i[])EnumValues.values(r.i.class))) {
               if (kit.hotbar(var5) >= 0 && var5 != r.i.DETONATOR) {
                  LAST_SLOT[var5.ordinal()] = kit.hotbar(var5);
               }
            }

            REJECTED.values().removeIf(var0x -> var0x <= tick);
            CRYSTAL_FAILS.values().removeIf(var0x -> var0x <= tick);
            HIT.entrySet().removeIf(var0x -> var0x.getValue() <= tick || level.method_8469(var0x.getKey()) == null);
            observe(var0);
            CRYSTAL_SENT.entrySet().removeIf(var0x -> {
               if (var0x.getValue().until > tick) {
                  return false;
               } else {
                  if (CRYSTAL_FAILS.put(var0x.getKey(), tick + 100) != null) {
                     CRYSTAL_FAILS.remove(var0x.getKey());
                     REJECTED.put(var0x.getKey(), tick + 60);
                     denied++;
                  }

                  return true;
               }
            });
            if (knockbackPearl(var0)) {
               if (eating || blocking) {
                  releaseUse(var0);
               }

               show();
            } else {
               if (eating) {
                  if (player.method_6115() && tick < useUntil && (dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player) || !kit.has(r.i.TOTEM))) {
                     status = "Eating a golden apple";
                     retreating = true;
                     if (target != null) {
                        if (targetVisible) {
                           AIM.track(target);
                        }

                        walk(var0, goalPosition(), 8.0, true);
                     }

                     show();
                     return;
                  }

                  releaseUse(var0);
                  eatUntil = tick + 30;
               }

               if (blocking) {
                  n.g var6 = null;
                  if (player.method_6115()
                     && tick < useUntil
                     && target != null
                     && (dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player) || !kit.has(r.i.TOTEM))) {
                     threats(var0);
                     var6 = standingThreat();
                  }

                  if (var6 != null) {
                     AIM.look(var6.center);
                     status = "Shield up";
                     show();
                     return;
                  }

                  releaseUse(var0);
                  shieldUntil = tick + 20;
               }

               if (player.method_6115()) {
                  status = "Paused";
                  show();
               } else if (totems()) {
                  if (target != null) {
                     if (targetVisible && !equipping) {
                        AIM.track(target);
                     }

                     if (!equipping) {
                        walk(var0, goalPosition(), 3.6, false);
                     }
                  }

                  show();
               } else {
                  boolean var7 = target != null && (gateDone != null || player.method_5858(target) < 144.0);
                  if (!var7 && gate(var0)) {
                     show();
                  } else if (!kit.fightKit() && !finishingPlacement()) {
                     status = "Waiting for a kit";
                     mending = false;
                     focus = null;
                     target = null;
                     show();
                  } else {
                     if (denied >= 3 && tick - lastBlastAt <= 200) {
                        denied = 2;
                     }

                     if (denied >= 3) {
                        denied = 2;
                        peaceUntil = tick + 300;
                     }

                     if (tick < peaceUntil) {
                        status = "Nothing can be placed here: waiting";
                        focus = null;
                        target = null;
                        show();
                     } else if (target == null) {
                        focus = null;
                        if (!upkeep(var0, true)) {
                           status = "Looking for an opponent";
                        }

                        show();
                     } else {
                        fight(var0);
                        show();
                     }
                  }
               }
            }
         } else {
            suspend();
         }
      }
   }

   private static boolean finishingPlacement() {
      return CRYSTAL_SENT.isEmpty() && lastCrystal == null
         ? lastAnchor != null
            && module().anchors.enabled()
            && (kit.has(r.i.GLOWSTONE) || (Integer)level.method_8320(lastAnchor).method_11654(class_4969.field_23153) > 0)
         : true;
   }

   private static void observe(class_310 var0) {
      crystals = level.method_8390(class_1511.class, player.method_5829().method_1014(12.0), class_1297::method_5805);
      if (lastCrystal != null && (hitCrystal(lastCrystal) || !crystals.contains(lastCrystal))) {
         lastCrystal = null;
      }

      for (class_1511 var2 : crystals) {
         if (!HIT.containsKey(var2.method_5628())) {
            class_2338 var3 = var2.method_24515().method_10074();
            if (CRYSTAL_SENT.remove(var3) != null) {
               denied = 0;
               lastCrystal = var2;
            }

            CRYSTAL_FAILS.remove(var3);
         }
      }

      target = selectTarget(var0);
      float var6 = dev.uwuclient.packages.duels.o_.m.g.life(player);
      if (var6 < lifeBefore - 0.5F && tick - lastBlastAt > 3) {
         enemyHurtAt = tick;
      }

      lifeBefore = var6;
      boolean var7 = module().friends.enabled();
      allies = !level.method_8390(
            class_1309.class,
            player.method_5829().method_1014(14.0),
            var1 -> var1 != player && var1 != target && dev.uwuclient.packages.duels.oa.p.friendly(player, var1, var7)
         )
         .isEmpty();
      ANCHORS.clear();
      if (p.anchorsExplode(level, player.method_24515())) {
         class_2338 var8 = class_2338.method_49638(player.method_33571());

         for (class_2338 var5 : class_2338.method_10097(var8.method_10069(-5, -4, -5), var8.method_10069(5, 3, 5))) {
            if (p.loaded(var0, var5) && level.method_8320(var5).method_27852(class_2246.field_23152)) {
               ANCHORS.add(var5.method_10062());
            }
         }
      }

      if (lastAnchor != null && !ANCHORS.contains(lastAnchor)) {
         lastAnchor = null;
      }
   }

   private static class_1309 selectTarget(class_310 var0) {
      double var1 = module().range.get();
      class_1309 var3 = level.method_8390(
            class_1309.class,
            player.method_5829().method_1014(var1),
            var1x -> eligible(var1x)
               && (player.method_5858(var1x) < 100.0 || dev.uwuclient.packages.duels.oa.p.visible(var0, player, player.method_33571(), var1x.method_5829()))
         )
         .stream()
         .min(Comparator.comparingDouble(var0x -> player.method_5858(var0x) - (var0x == target ? 9.0 : 0.0)))
         .orElse(null);
      targetVisible = var3 != null;
      if (var3 != null) {
         if (var3 != lastSeenTarget) {
            resetOpponent();
         }

         lastSeenTarget = var3;
         lastSeenPosition = var3.method_73189();
         lastSeenAt = tick;
         return var3;
      } else if (lastSeenTarget != null && lastSeenPosition != null && tick - lastSeenAt <= 100 && eligible(lastSeenTarget)) {
         return lastSeenTarget;
      } else {
         lastSeenTarget = null;
         lastSeenPosition = null;
         return null;
      }
   }

   private static boolean eligible(class_1309 var0) {
      return dev.uwuclient.packages.duels.oa.p.fightable(player, var0, true, false)
         && !dev.uwuclient.packages.duels.oa.p.friendly(player, var0, module().friends.enabled())
         && player.method_5858(var0) <= class_3532.method_33723(module().range.get());
   }

   private static class_243 goalPosition() {
      return !targetVisible && lastSeenPosition != null ? lastSeenPosition : target.method_73189();
   }

   private static void fight(class_310 var0) {
      dev.uwuclient.o_.m.s var1 = module();
      pressed = targetVisible && (target.method_23318() < player.method_23318() - 0.9 || tick - enemyHurtAt <= 40);
      rejSafe = 0;
      rejRatio = 0;
      rejWeak = 0;
      threats(var0);
      n.c var2 = targetVisible ? cover(var0) : null;
      safetyBlocked = false;
      n.c var3 = var2 == null && targetVisible ? offense(var0) : null;
      boolean var4 = var3 != null && var3.score >= 90.0;
      boolean var5 = var3 != null && var3.kind != n.o.SWORD;
      double var6 = player.method_5739(target);
      double var8 = !var5 && module().sword.enabled() && kit.has(r.i.WEAPON) && !(var6 > 8.0) ? 2.3 : 3.6;
      closing = idleTicks >= 20 && targetVisible;
      if (closing) {
         var8 = Math.min(var8, 2.2);
      }

      boolean var10 = var5 && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player) && kit.count(r.i.TOTEM) >= 2;
      if (var2 == null && !var4 && !var10 && wantEat(var1, !var5 && safetyBlocked)) {
         usePlan = r.i.GAPPLE;
         hold(r.i.GAPPLE);
         status = "Eating a golden apple";
         retreating = true;
         focus = null;
         if (targetVisible) {
            AIM.track(target);
         }

         walk(var0, goalPosition(), 8.0, true);
      } else if (var2 == null && !var4 && wantMend(var1, var6)) {
         mend();
         retreating = true;
         focus = null;
         walk(var0, goalPosition(), 12.0, true);
      } else {
         mending = false;
         if (var2 != null || var4 || !wantShield(var1)) {
            boolean var11 = pressed && target.method_23318() < player.method_23318() - 1.4 && tick - enemyHurtAt <= 40;
            boolean var12 = var3 == null && idleTicks >= 30 && var6 > 4.2;
            if (var2 == null && !var4 && (var11 || var3 == null) && wantPearl(var0, var6, var11, var12)) {
               usePlan = r.i.PEARL;
               hold(r.i.PEARL);
               AIM.look(pearlAim);
               status = var11 ? "Pearling down to them" : "Pearling in";
            } else {
               if (var2 == null) {
                  var2 = var3;
               }

               centre = false;
               if (!var4 && targetVisible && var2 != null && var2.kind == n.o.COVER) {
                  holeDanger = 0.0F;
               } else if (!var4 && targetVisible) {
                  n.c var13 = player.method_23318() > target.method_23318() + 0.6 ? highCover(var0) : hole(var0);
                  boolean var14 = var2 == null
                     || var2.kind == n.o.HOLD
                     || var2.kind == n.o.SWORD
                     || ticksToWindow() > 2 && (var2.kind == n.o.CRYSTAL || waits(var2));
                  if (var13 != null && (var14 || holeDanger >= 8.0F)) {
                     var2 = var13;
                  }
               }

               boolean var16 = var2 == null || var2.kind == n.o.HOLD || var2.kind == n.o.BREAK && ticksToWindow() >= 4 && waits(var2);
               if (var16 && var6 < 10.0) {
                  if (refill(false)) {
                     status = "Restocking the hotbar";
                     if (targetVisible) {
                        AIM.track(target);
                     }

                     return;
                  }

                  n.c var17 = headBlock(var0);
                  if (var17 != null) {
                     var2 = var17;
                  }
               }

               if (var2 != null
                  && var2.kind != n.o.HOLD
                  && var2.kind != n.o.SWORD
                  && var2.kind != n.o.TAP
                  && (var2.kind != n.o.CRYSTAL || ticksToWindow() <= 0)
                  && !waits(var2)) {
                  class_2338 var18 = var2.cell != null ? var2.cell : var2.spot;
                  if (var2.kind == stallKind && var18.equals(stallSpot) && lastAction < stallSince) {
                     if (tick - stallSince > 30) {
                        if (qo.DEV && trace) {
                           qo.LOGGER.info("[CBOT] tick={} gave up {} at {}", new Object[]{player.field_6012, var2.kind, var18});
                        }

                        REJECTED.put(var18.method_10062(), tick + 40);
                        stallKind = null;
                        var2 = null;
                     }
                  } else {
                     stallKind = var2.kind;
                     stallSpot = var18;
                     stallSince = tick;
                  }
               } else {
                  stallKind = null;
               }

               action = var2;
               idleTicks = var2 == null ? idleTicks + 1 : 0;
               if (var2 != null && var2.kind == n.o.TAP && tapBlast != null) {
                  focus = tapBlast.spot;
               } else if (var2 != null && var2.kind != n.o.COVER && var2.kind != n.o.HEAD && var2.kind != n.o.SWORD && var2.kind != n.o.TAP) {
                  focus = var2.spot;
               } else if (var2 == null) {
                  focus = null;
               }

               if (var2 != null) {
                  hold(var2.role);
                  if (var2.kind == n.o.SWORD) {
                     AIM.track(target);
                  } else {
                     AIM.look(var2.aim);
                  }
               } else if (targetVisible) {
                  AIM.track(target);
               }

               String var10000;
               if (var2 == null) {
                  var10000 = !targetVisible
                     ? (auto() ? "Going to where the opponent was" : "Opponent out of sight")
                     : (
                        var6 > 6.0
                           ? (auto() ? "Closing in" : "Out of reach")
                           : (!auto() && rejRatio + rejSafe > 0 ? "No blast worth it from here" : "Looking for an opening")
                     );
               } else {
                  switch (var2.kind) {
                     case BREAK:
                        var10000 = var2.score >= 90.0
                           ? (WINDOW.justPopped(tick) ? "D-tap: they just popped" : "Finishing: no totem in their hand")
                           : (
                              waits(var2)
                                 ? "Crystal ready: waiting for the hit to count"
                                 : (ticksToWindow() > 0 ? "D-tap: inside their recovery" : "Breaking the crystal")
                           );
                        break;
                     case HOLD:
                        var10000 = "Waiting for the crystal";
                        break;
                     case CRYSTAL:
                        var10000 = "Placing a crystal";
                        break;
                     case BASE:
                        var10000 = "Placing obsidian";
                        break;
                     case ANCHOR:
                        var10000 = "Placing an anchor";
                        break;
                     case CHARGE:
                        var10000 = "Charging the anchor";
                        break;
                     case SHIELD:
                        var10000 = "Shielding the anchor";
                        break;
                     case FIRE:
                        var10000 = var2.score >= 90.0 && WINDOW.justPopped(tick)
                           ? "D-tap: they just popped"
                           : (
                              waits(var2)
                                 ? "Anchor ready: waiting for the hit to count"
                                 : (ticksToWindow() > 0 ? "D-tap: inside their recovery" : "Setting off the anchor")
                           );
                        break;
                     case COVER:
                        var10000 = "Covering with obsidian";
                        break;
                     case HOLE:
                        var10000 = "Walling my feet in";
                        break;
                     case HEAD:
                        var10000 = "Blocking above my head";
                        break;
                     case SWORD:
                        var10000 = "Sword hit";
                        break;
                     case TAP:
                        var10000 = "D-tap: a tap first";
                        break;
                     case GATE:
                        var10000 = "Hitting the start gate";
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               }

               status = var10000;
               boolean var19 = var2 != null
                  && var2.kind != n.o.SWORD
                  && var2.kind != n.o.TAP
                  && var2.kind != n.o.HEAD
                  && player.method_24828()
                  && var6 > 2.2
                  && var6 < var8 + 0.8
                  && (!pressed || standingThreat() == null)
                  && player.method_23318() <= target.method_23318() + 0.6;
               if (module().hole.enabled()
                  && player.method_24828()
                  && player.method_23318() <= target.method_23318() + 0.6
                  && idleTicks < 40
                  && var6 < 6.0
                  && standingThreat() == null
                  && walls(b.cell(player.method_73189())) >= 3) {
                  var19 = true;
               }

               if (var2 != null && var2.kind == n.o.HOLE) {
                  var19 = true;
               }

               if (centre && auto() && player.method_24828()) {
                  class_243 var15 = new class_243(
                     class_3532.method_15357(player.method_23317()) + 0.5, player.method_23318(), class_3532.method_15357(player.method_23321()) + 0.5
                  );
                  waypoint = var15.method_1025(player.method_73189()) > 0.01 ? var15 : null;
                  var19 = true;
               }

               if (!var19) {
                  walk(var0, goalPosition(), !dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player) && kit.count(r.i.TOTEM) == 0 ? 4.4 : var8, false);
               }

               if (var2 == null && !targetVisible && waypoint != null) {
                  class_243 var20 = waypoint.method_1020(player.method_73189()).method_18805(1.0, 0.0, 1.0);
                  if (var20.method_37268() > 0.04) {
                     AIM.heading(var20);
                  }
               }
            }
         }
      }
   }

   private static void threats(class_310 var0) {
      THREATS.clear();

      for (class_1511 var2 : crystals) {
         if (!HIT.containsKey(var2.method_5628())) {
            float var3 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var2.method_73189(), 6.0F, null, null);
            if (var3 >= 6.0F && !Double.isFinite(blastScore(var2.method_73189(), 6.0F, null, null, true))) {
               THREATS.add(new n.g(var2.method_73189(), 6.0F, null, var3, true));
            }
         }
      }

      for (class_2338 var10 : ANCHORS) {
         float var12 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var10.method_46558(), 5.0F, var10, null);
         if (var12 >= 6.0F && !Double.isFinite(blastScore(var10.method_46558(), 5.0F, var10, null))) {
            THREATS.add(new n.g(var10.method_46558(), 5.0F, var10, var12, true));
         }
      }

      if (pressed && target != null) {
         ArrayList<n.g> var9 = new ArrayList<>();
         class_2338 var11 = player.method_24515();
         class_243 var13 = target.method_33571();

         for (class_2338 var5 : class_2338.method_10097(var11.method_10069(-3, -3, -3), var11.method_10069(3, 1, 3))) {
            if (p.loaded(var0, var5) && p.base(level.method_8320(var5)) && p.crystalSpace(var0, var5, null)) {
               class_243 var6 = p.crystalCenter(var5);
               if (!(var6.method_1025(var13) > 30.0)) {
                  float var7 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var6, 6.0F, null, null);
                  if (var7 >= 6.0F && !Double.isFinite(blastScore(var6, 6.0F, null, null))) {
                     var9.add(new n.g(var6, 6.0F, null, var7, false));
                  }
               }
            }
         }

         var9.sort(Comparator.comparingDouble(var0x -> -var0x.self()));
         THREATS.addAll(var9.subList(0, Math.min(3, var9.size())));
      }

      threatAge = THREATS.isEmpty() ? 0 : threatAge + 1;
   }

   private static boolean keepsSight(class_2338 var0) {
      if (target == null) {
         return true;
      } else {
         class_238 var1 = new class_238(var0);
         class_238 var2 = target.method_5829();
         class_243 var3 = player.method_33571();

         for (double var7 : new double[]{0.85, 0.5, 0.15}) {
            if (var1.method_992(var3, new class_243(target.method_23317(), var2.field_1322 + var2.method_17940() * var7, target.method_23321())).isEmpty()) {
               return true;
            }
         }

         return false;
      }
   }

   private static n.g standingThreat() {
      n.g var0 = null;

      for (n.g var2 : THREATS) {
         if (var2.standing && (var0 == null || var2.self > var0.self)) {
            var0 = var2;
         }
      }

      return var0;
   }

   private static boolean wantShield(dev.uwuclient.o_.m.s var0) {
      if (var0.shield.enabled() && kit.has(r.i.SHIELD) && tick >= shieldUntil) {
         n.g var1 = standingThreat();
         if (var1 != null && !player.method_7357().method_7904(player.method_31548().method_5438(kit.hotbar(r.i.SHIELD)))) {
            usePlan = r.i.SHIELD;
            hold(r.i.SHIELD);
            AIM.look(var1.center);
            focus = null;
            status = "Shield up";
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static n.c cover(class_310 var0) {
      if (module().cover.enabled() && !THREATS.isEmpty() && kit.has(r.i.OBSIDIAN)) {
         boolean var1 = false;
         float var2 = 0.0F;

         for (n.g var4 : THREATS) {
            var1 |= var4.gone != null || !var4.standing;
            var2 = Math.max(var2, var4.self);
         }

         if (tick >= coverUntil && !pending(n.o.COVER) && (var1 || threatAge >= 2)) {
            class_2338 var14 = player.method_24515();
            class_2338 var15 = null;
            class_3965 var5 = null;
            float var6 = var2 * 0.65F;

            for (int var7 = -1; var7 <= 0; var7++) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  for (int var9 = -1; var9 <= 1; var9++) {
                     if (var8 != 0 || var9 != 0) {
                        class_2338 var10 = var14.method_10069(var8, var7, var9);
                        if (!REJECTED.containsKey(var10) && p.clearBlock(var0, var10) && keepsSight(var10)) {
                           float var11 = 0.0F;

                           for (n.g var13 : THREATS) {
                              var11 = Math.max(var11, dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var13.center, var13.power, var13.gone, var10));
                           }

                           if (!(var11 >= var6)) {
                              class_3965 var16 = p.support(var0, var10, null);
                              if (var16 != null) {
                                 var6 = var11;
                                 var15 = var10;
                                 var5 = var16;
                              }
                           }
                        }
                     }
                  }
               }
            }

            return var15 == null
               ? null
               : new n.c(n.o.COVER, var15, var5.method_17777(), var5.method_17780(), var5.method_17784(), null, r.i.OBSIDIAN, 1000.0, var15);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static n.c offense(class_310 var0) {
      n.c var1 = null;
      class_243 var2 = null;
      boolean var3 = false;
      float var4 = 0.0F;
      float var5 = 0.0F;

      for (class_1511 var7 : crystals) {
         if (!HIT.containsKey(var7.method_5628()) && !REJECTED.containsKey(var7.method_24515().method_10074())) {
            double var8 = blastScore(var7.method_73189(), 6.0F, null, null, true);
            float var10 = lastSelf;
            float var11 = lastDamage;
            class_243 var12 = p.entityAim(var0, var7);
            if (var12 != null) {
               if (var10 >= 3.0F && var11 >= module().minDamage.get() * 2.0 && var11 - var10 > var4 - var5) {
                  var2 = var7.method_73189();
                  var3 = true;
                  var4 = var11;
                  var5 = var10;
               }

               if (Double.isFinite(var8)) {
                  var1 = better(var1, new n.c(n.o.BREAK, var7.method_24515().method_10074(), null, null, var12, var7, breakRole(), var8 + 1.0, null));
               }
            }
         }
      }

      if (kit.has(r.i.CRYSTAL)) {
         ArrayList<class_2338> var21 = new ArrayList();
         class_2338 var24 = target.method_24515();
         class_243 var27 = player.method_33571();
         double var9 = player.method_55754() + 0.9;

         for (int var28 = -3; var28 <= 3; var28++) {
            for (int var30 = -3; var30 <= 3; var30++) {
               for (int var13 = -3; var13 <= 1; var13++) {
                  class_2338 var14 = var24.method_10069(var28, var13, var30);
                  if (var14.method_19770(var27) <= var9 * var9 && p.loaded(var0, var14)) {
                     var21.add(var14);
                  }
               }
            }
         }

         class_243 var29 = target.method_73189();
         var21.sort(Comparator.comparingDouble(var1x -> var1x.method_19770(var29)));
         int var31 = 0;

         for (class_2338 var33 : var21) {
            if (!REJECTED.containsKey(var33)) {
               class_2680 var15 = level.method_8320(var33);
               boolean var16 = p.base(var15);
               if ((var16 || kit.has(r.i.OBSIDIAN) && p.clearBlock(var0, var33))
                  && p.crystalSpace(var0, var33, n::hitCrystal)
                  && p.crystalHittable(var0, var33)) {
                  class_3965 var17 = var16 ? p.faceAim(var0, var33, null, n::hitCrystal) : p.support(var0, var33, null);
                  if (var17 != null) {
                     if (++var31 > 36) {
                        break;
                     }

                     double var18 = blastScore(p.crystalCenter(var33), 6.0F, null, var16 ? null : var33);
                     if (var16 && lastSelf >= 3.0F && lastDamage >= module().minDamage.get() * 2.0 && lastDamage - lastSelf > var4 - var5) {
                        var2 = p.crystalCenter(var33);
                        var3 = false;
                        var4 = lastDamage;
                        var5 = lastSelf;
                     }

                     if (Double.isFinite(var18)) {
                        if (!var16) {
                           var1 = better(
                              var1,
                              new n.c(n.o.BASE, var33, var17.method_17777(), var17.method_17780(), var17.method_17784(), null, r.i.OBSIDIAN, var18 - 2.0, var33)
                           );
                        } else {
                           n.o var20 = CRYSTAL_SENT.containsKey(var33) ? n.o.HOLD : n.o.CRYSTAL;
                           var1 = better(var1, new n.c(var20, var33, var33, null, var17.method_17784(), null, r.i.CRYSTAL, var18, null));
                        }
                     }
                  }
               }
            }
         }
      }

      if (var2 != null) {
         n.c var22 = selfCover(var0, var2, var3, var4, var5);
         if (var22 != null) {
            var1 = better(var1, var22);
         }
      }

      if (!WINDOW.canStartTap(tick) && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target)) {
         return var1;
      } else {
         boolean var23 = module().dtap.enabled() && fireRisk();
         if (var23) {
            if (var1 != null && (var1.kind == n.o.COVER || var1.score >= 90.0 && !dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target))) {
               return var1;
            }

            n.c var25 = anchors(var0, null);
            if (var25 != null) {
               var1 = var25;
            }
         } else {
            var1 = anchors(var0, var1);
         }

         n.c var26 = var1 != null && !var23 ? tapFirst(var0, var1) : null;
         if (var26 != null) {
            return var26;
         } else {
            if (var1 == null
               && module().sword.enabled()
               && kit.has(r.i.WEAPON)
               && player.method_76729(target.method_5829(), 0.2)
               && p.entityAim(var0, target) != null) {
               var1 = new n.c(n.o.SWORD, target.method_24515(), null, null, u.body(player, target), target, r.i.WEAPON, 1.0, null);
            }

            return var1;
         }
      }
   }

   private static n.c selfCover(class_310 var0, class_243 var1, boolean var2, float var3, float var4) {
      dev.uwuclient.o_.m.s var5 = module();
      if (var5.cover.enabled() && kit.has(r.i.OBSIDIAN) && player.method_24828() && tick - settledSince >= 1) {
         class_243 var6 = player.method_33571();
         class_243 var7 = var1.method_1031(0.0, 1.7, 0.0);
         class_2338 var8 = player.method_24515();
         float var9 = dev.uwuclient.packages.duels.o_.m.g.life(player);
         class_2338 var10 = null;
         class_3965 var11 = null;
         float var12 = var4 * 0.5F;

         for (int var13 = -1; var13 <= 1; var13++) {
            for (int var14 = -1; var14 <= 1; var14++) {
               if (var13 != 0 || var14 != 0) {
                  class_2338 var15 = var8.method_10069(var13, 0, var14);
                  if (!REJECTED.containsKey(var15) && p.clearBlock(var0, var15) && keepsSight(var15)) {
                     class_238 var16 = new class_238(var15);
                     if (!var16.method_992(var6, var7).isPresent()) {
                        if (!var2) {
                           boolean var17 = false;

                           for (double[] var21 : new double[][]{{0.0, 0.0}, {0.28, 0.0}, {-0.28, 0.0}, {0.0, 0.28}, {0.0, -0.28}}) {
                              var17 |= var16.method_992(var6, var1.method_1031(var21[0], 0.0, var21[1])).isEmpty();
                           }

                           if (!var17) {
                              continue;
                           }
                        }

                        float var22 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var1, 6.0F, null, var15);
                        if (!(var22 >= var12) && !(var22 > var5.maxSelf.get() * 2.0) && !(var9 - var22 < var5.keep.get() * 2.0)) {
                           class_3965 var23 = p.support(var0, var15, null);
                           if (var23 != null) {
                              var12 = var22;
                              var10 = var15;
                              var11 = var23;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var10 == null
            ? null
            : new n.c(n.o.COVER, var10, var11.method_17777(), var11.method_17780(), var11.method_17784(), null, r.i.OBSIDIAN, var3 - var12 - 1.0, var10);
      } else {
         return null;
      }
   }

   private static r.i breakRole() {
      class_1293 var0 = player.method_6112(class_1294.field_5911);
      if (var0 != null && kit.has(r.i.WEAPON)) {
         class_1293 var1 = player.method_6112(class_1294.field_5910);
         int var2 = 4 * (var0.method_5578() + 1) - (var1 == null ? 0 : 3 * (var1.method_5578() + 1));
         return var2 > 0 ? r.i.WEAPON : r.i.NONE;
      } else {
         return r.i.NONE;
      }
   }

   private static boolean hitCrystal(class_1297 var0) {
      return var0 instanceof class_1511 && HIT.containsKey(var0.method_5628());
   }

   private static n.c anchors(class_310 var0, n.c var1) {
      dev.uwuclient.o_.m.s var2 = module();
      if (var2.anchors.enabled()
         && p.anchorsExplode(level, player.method_24515())
         && kit.has(r.i.DETONATOR)
         && !player.method_6079().method_31574(class_1802.field_8801)) {
         boolean var3 = false;

         for (class_2338 var5 : ANCHORS) {
            if (!REJECTED.containsKey(var5)) {
               int var6 = (Integer)level.method_8320(var5).method_11654(class_4969.field_23153);
               if (var6 != 0 || kit.has(r.i.GLOWSTONE)) {
                  double var7 = blastScore(var5.method_46558(), 5.0F, var5, null, var6 > 0);
                  n.l var9 = var2.safeAnchor.enabled() ? shield(var0, var5, var6 == 0) : null;
                  double var10 = var9 != null ? var9.score : var7;
                  if (Double.isFinite(var10)) {
                     class_3965 var12 = p.faceAim(var0, var5, null, null);
                     if (var12 != null) {
                        var3 = true;
                        if (var6 == 0) {
                           var1 = better(var1, new n.c(n.o.CHARGE, var5, var5, null, var12.method_17784(), null, r.i.GLOWSTONE, var10 - 1.0, null));
                        } else if (var9 != null) {
                           var1 = better(
                              var1,
                              new n.c(
                                 n.o.SHIELD,
                                 var5,
                                 var9.hit.method_17777(),
                                 var9.hit.method_17780(),
                                 var9.hit.method_17784(),
                                 null,
                                 var9.role,
                                 var10 - 0.5,
                                 var9.cell
                              )
                           );
                        } else {
                           var1 = better(var1, new n.c(n.o.FIRE, var5, var5, null, var12.method_17784(), null, r.i.DETONATOR, var10 + 0.5, null));
                        }
                     }
                  }
               }
            }
         }

         if (!var3 && kit.has(r.i.ANCHOR) && kit.has(r.i.GLOWSTONE)) {
            class_2338 var17 = target.method_24515();
            class_243 var18 = player.method_33571();
            double var19 = player.method_55754() + 0.9;
            ArrayList<class_2338> var8 = new ArrayList();

            for (int var20 = -2; var20 <= 2; var20++) {
               for (int var22 = -2; var22 <= 2; var22++) {
                  for (int var11 = -1; var11 <= 1; var11++) {
                     class_2338 var25 = var17.method_10069(var20, var11, var22);
                     if (var25.method_19770(var18) <= var19 * var19) {
                        var8.add(var25);
                     }
                  }
               }
            }

            class_243 var21 = target.method_73189().method_1031(0.0, 0.9, 0.0);
            var8.sort(Comparator.comparingDouble(var1x -> var1x.method_19770(var21)));
            int var23 = 0;

            for (class_2338 var26 : var8) {
               if (!REJECTED.containsKey(var26)) {
                  class_3965 var13 = p.support(var0, var26, null);
                  if (var13 != null) {
                     if (++var23 > 14) {
                        break;
                     }

                     double var14 = blastScore(var26.method_46558(), 5.0F, var26, null);
                     if (!Double.isFinite(var14) && var2.safeAnchor.enabled()) {
                        n.l var16 = shield(var0, var26, true);
                        if (var16 != null) {
                           var14 = var16.score - 0.5;
                        }
                     }

                     if (Double.isFinite(var14)) {
                        var1 = better(
                           var1,
                           new n.c(n.o.ANCHOR, var26, var13.method_17777(), var13.method_17780(), var13.method_17784(), null, r.i.ANCHOR, var14 - 3.0, var26)
                        );
                     }
                  }
               }
            }

            return var1;
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   private static n.l shield(class_310 var0, class_2338 var1, boolean var2) {
      r.i var3 = kit.shieldMaterial(var2);
      if (var3 == r.i.NONE) {
         return null;
      } else {
         boolean var4 = level.method_8320(var1).method_27852(class_2246.field_23152);
         class_243 var5 = var1.method_46558();
         float var6 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var5, 5.0F, var1, null);
         if (var6 < 1.5F) {
            return null;
         } else {
            n.l var7 = null;

            for (class_2350 var11 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
               class_2338 var12 = var1.method_10093(var11);
               if (!REJECTED.containsKey(var12)
                  && p.clearBlock(var0, var12)
                  && !(dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var5, 5.0F, var1, var12) > var6 * 0.5F)) {
                  double var13 = blastScore(var5, 5.0F, var1, var12);
                  if (Double.isFinite(var13) && (var7 == null || !(var13 <= var7.score))) {
                     class_3965 var15 = p.support(var0, var12, var1);
                     if (var15 != null
                        && (
                           var4
                              ? p.faceAim(var0, var1, null, null, new class_238(var12)) != null
                              : !new class_238(var1).method_992(player.method_33571(), var15.method_17784()).isPresent()
                        )) {
                        var7 = new n.l(var12, var15, var3, var13);
                     }
                  }
               }
            }

            return var7;
         }
      }
   }

   private static double blastScore(class_243 var0, float var1, class_2338 var2, class_2338 var3) {
      return blastScore(var0, var1, var2, var3, false);
   }

   private static double blastScore(class_243 var0, float var1, class_2338 var2, class_2338 var3, boolean var4) {
      if (target == null) {
         return Double.NEGATIVE_INFINITY;
      } else {
         dev.uwuclient.o_.m.s var5 = module();
         float var6 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var0, var1, var2, var3);
         float var7 = dev.uwuclient.packages.duels.o_.m.g.damage(level, target, targetBox(), var0, var1, var2, var3);
         float var8 = dev.uwuclient.packages.duels.o_.m.g.life(player);
         float var9 = dev.uwuclient.packages.duels.o_.m.g.life(target);
         lastSelf = var6;
         lastDamage = var7;
         if (Float.isFinite(var6) && Float.isFinite(var7) && !(var8 <= 0.0F) && !(var9 <= 0.0F)) {
            boolean var10 = dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target);
            boolean var11 = var7 >= var9;
            boolean var12 = var11 && !var10;
            boolean var13 = dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player);
            double var14 = var5.maxSelf.get() * 2.0;
            double var16 = var5.keep.get() * 2.0 + (var13 ? 0.0 : 4.0);
            boolean var18 = var6 <= var14 && var8 - var6 >= var16;
            if (!var11 && var7 < var5.minDamage.get() * 2.0) {
               rejWeak++;
               return Double.NEGATIVE_INFINITY;
            } else if (!var11 && !var4 && var7 <= 1.25F * var6) {
               rejRatio++;
               return Double.NEGATIVE_INFINITY;
            } else {
               if (!var18) {
                  boolean var19 = var12 && var5.trade.enabled() && var13 && kit.count(r.i.TOTEM) >= 2;
                  if (!var19) {
                     safetyBlocked = true;
                     rejSafe++;
                     return Double.NEGATIVE_INFINITY;
                  }
               }

               if (allies) {
                  boolean var22 = var5.friends.enabled();

                  for (class_1309 var21 : level.method_8390(
                     class_1309.class,
                     new class_238(var0, var0).method_1014(12.0),
                     var1x -> var1x != player && var1x != target && dev.uwuclient.packages.duels.oa.p.friendly(player, var1x, var22)
                  )) {
                     if (dev.uwuclient.packages.duels.o_.m.g.damage(level, var21, var0, var1, var2, var3) > 1.0F) {
                        return Double.NEGATIVE_INFINITY;
                     }
                  }
               }

               return var7 - var6 + (var12 ? 100.0 : (var11 ? 12.0 : 0.0));
            }
         } else {
            return Double.NEGATIVE_INFINITY;
         }
      }
   }

   private static class_238 targetBox() {
      double var0 = target.method_23317() - target.field_6014;
      double var2 = target.method_23318() - target.field_6036;
      double var4 = target.method_23321() - target.field_5969;
      if (!(var0 * var0 + var4 * var4 > 1.0) && !(Math.abs(var2) > 1.0)) {
         double var6 = Math.min(3.0, 1.0 + latency() / 50.0);
         return target.method_5829().method_989(var0 * var6, target.method_24828() ? 0.0 : var2 * var6, var4 * var6);
      } else {
         return target.method_5829();
      }
   }

   private static n.c better(n.c var0, n.c var1) {
      return var0 != null && !(value(var1) > value(var0)) ? var0 : var1;
   }

   private static double value(n.c var0) {
      class_2338 var1 = var0.cell != null ? var0.cell : var0.spot;
      return var0.score
         + (var0.spot.equals(focus) ? Math.max(1.0, Math.abs(var0.score) * 0.12) : 0.0)
         + (var0.kind == stallKind && var1.equals(stallSpot) ? 2.0 : 0.0);
   }

   private static int ticksToWindow() {
      return Math.max(0, windowLeft() + (fast() ? 0 : 1));
   }

   private static int windowLeft() {
      return target == null ? 0 : WINDOW.left(tick, target.field_6008, latency());
   }

   private static boolean fireRisk() {
      class_2680 var0 = level.method_8320(target.method_24515());
      boolean var1 = target.method_5809() || target.method_5771() || var0.method_27852(class_2246.field_10036) || var0.method_27852(class_2246.field_22089);
      return WINDOW.fireRisk(tick, var1, target.method_5753() || target.method_6059(class_1294.field_5918));
   }

   private static float inWindow(float var0) {
      float var1 = WINDOW.lastHurt(tick);
      return Float.isFinite(var1) && var0 > var1 ? dev.uwuclient.packages.duels.o_.m.g.reduce(target, var0 - var1) : 0.0F;
   }

   private static boolean worthInWindow(float var0) {
      int var1 = windowLeft();
      float var2 = var1 > 0 ? inWindow(var0) : 0.0F;
      if (var2 <= 0.0F) {
         return false;
      } else {
         return var2 >= dev.uwuclient.packages.duels.o_.m.g.life(target)
            ? !dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target) || var1 <= 2
            : var2 >= Math.max(3.0, module().minDamage.get() * 2.0) && var1 >= 5;
      }
   }

   private static float rawOf(n.c var0) {
      return target == null ? 0.0F : rawOf(var0, targetBox());
   }

   private static float rawOf(n.c var0, class_238 var1) {
      if (var0.kind == n.o.BREAK && var0.entity != null) {
         return dev.uwuclient.packages.duels.o_.m.g.raw(level, target, var1, var0.entity.method_73189(), 6.0F, null, null);
      } else {
         return var0.kind == n.o.FIRE ? dev.uwuclient.packages.duels.o_.m.g.raw(level, target, var1, var0.spot.method_46558(), 5.0F, var0.spot, null) : 0.0F;
      }
   }

   private static boolean waits(n.c var0) {
      return (var0.kind == n.o.BREAK || var0.kind == n.o.FIRE) && ticksToWindow() > 0 && !worthInWindow(rawOf(var0));
   }

   private static void sent(float var0, boolean var1, boolean var2) {
      if (!var2
         && module().dtap.enabled()
         && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target)
         && (var1 ? inWindow(var0) : dev.uwuclient.packages.duels.o_.m.g.reduce(target, var0)) >= dev.uwuclient.packages.duels.o_.m.g.life(target)) {
         WINDOW.expectPop(tick, answerTicks());
      }

      WINDOW.sent(tick, answerTicks(), var2 ? dev.uwuclient.packages.duels.o_.m.l.r.MELEE : dev.uwuclient.packages.duels.o_.m.l.r.BLAST, var0, var1);
      if (var1) {
         windowHits++;
      }
   }

   private static float tapRaw() {
      class_1799 var0 = player.method_6047();
      double var1 = ((class_9285)var0.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23721, player.method_45326(class_5134.field_23721), class_1304.field_6173);
      class_1293 var3 = player.method_6112(class_1294.field_5910);
      class_1293 var4 = player.method_6112(class_1294.field_5911);
      if (var3 != null) {
         var1 += 3.0 * (var3.method_5578() + 1);
      }

      if (var4 != null) {
         var1 -= 4.0 * (var4.method_5578() + 1);
      }

      int var5 = level.method_30349()
         .method_30530(class_7924.field_41265)
         .method_46746(class_1893.field_9118)
         .map(var1x -> class_1890.method_8225(var1x, var0))
         .orElse(0);
      float var6 = player.method_7261(0.5F);
      double var7 = var5 > 0 ? (0.5 * var5 + 0.5) * var6 : 0.0;
      return (float)(Math.max(0.0, var1) * (0.2 + 0.8 * var6 * var6) * 1.5 + var7);
   }

   private static n.c tapFirst(class_310 var0, n.c var1) {
      if ((var1.kind == n.o.BREAK || var1.kind == n.o.FIRE) && canTap()) {
         float var2 = tapRaw();
         if (!(var2 < 0.1F) && !(dev.uwuclient.packages.duels.o_.m.g.reduce(target, rawOf(var1) - var2) < dev.uwuclient.packages.duels.o_.m.g.life(target))) {
            class_243 var3 = tapAim(var0, var1, var2);
            if (var3 == null) {
               return null;
            } else {
               if (tapSince < 0) {
                  tapSince = tick;
               } else if (tick - tapSince > 4) {
                  tapBlockedUntil = tick + 40;
                  tapSince = -1;
                  return null;
               }

               tapBlast = var1;
               return new n.c(n.o.TAP, target.method_24515(), null, null, var3, target, r.i.NONE, var1.score + 1.0, null);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean canTap() {
      return module().dtap.enabled()
         && tick >= tapBlockedUntil
         && WINDOW.canStartTap(tick)
         && ticksToWindow() == 0
         && target.method_5805()
         && target.method_24828()
         && !target.method_5765()
         && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target)
         && !player.method_6115()
         && player.method_76729(target.method_5829(), 0.0)
         && !dev.uwuclient.packages.duels.oa.r.shielded(player, target)
         && !fireRisk();
   }

   private static class_243 tapAim(class_310 var0, n.c var1, float var2) {
      class_243 var3 = p.entityAim(var0, target);
      if (var3 == null) {
         return null;
      } else {
         dev.uwuclient.packages.duels.ed.n var4 = new dev.uwuclient.packages.duels.ed.n(player, target);
         class_243 var5 = player.method_33571();
         class_243 var6 = new class_243(var3.field_1350 - var5.field_1350, 0.0, var5.field_1352 - var3.field_1352)
            .method_1029()
            .method_1021(target.method_17681() * 0.4);
         double var7 = player.method_76693().method_76739(player);
         class_243 var9 = null;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < (var4.steerable() ? 3 : 1); var11++) {
            class_243 var12 = var11 == 0 ? var3 : (var11 == 1 ? var3.method_1019(var6) : var3.method_1020(var6));
            class_243 var13 = var12.method_1020(var5);
            float var14 = (float)Math.toDegrees(Math.atan2(-var13.field_1352, var13.field_1350));
            float var15 = (float)(-Math.toDegrees(Math.atan2(var13.field_1351, var13.method_37267())));
            if (dev.uwuclient.packages.duels.oa.j.pick(player, var14, var15, target, var7) != null) {
               float var16 = afterTap(var4, var14, var1, var2);
               if (var16 > var10 && var16 >= dev.uwuclient.packages.duels.o_.m.g.life(target)) {
                  var9 = var12;
                  var10 = var16;
               }
            }
         }

         return var9;
      }
   }

   private static float afterTap(dev.uwuclient.packages.duels.ed.n var0, float var1, n.c var2, float var3) {
      int var4 = fast() ? 8 : 9;
      class_238 var5 = var0.after(var1, var4, false);
      class_238 var6 = var0.after(var1, var4, true);
      return var5 != null && var6 != null ? dev.uwuclient.packages.duels.o_.m.g.reduce(target, Math.min(rawOf(var2, var5), rawOf(var2, var6)) - var3) : 0.0F;
   }

   private static boolean blastReady(class_310 var0, n.c var1) {
      if (var1.kind == n.o.BREAK) {
         return var1.entity instanceof class_1511 var4
            && var4.method_5805()
            && !hitCrystal(var4)
            && p.entityAim(var0, var4) != null
            && Double.isFinite(blastScore(var4.method_73189(), 6.0F, null, null, true));
      } else {
         class_2680 var2 = level.method_8320(var1.spot);
         return module().anchors.enabled()
            && var2.method_27852(class_2246.field_23152)
            && (Integer)var2.method_11654(class_4969.field_23153) > 0
            && !player.method_6079().method_31574(class_1802.field_8801)
            && p.faceAim(var0, var1.spot, null, null) != null
            && Double.isFinite(blastScore(var1.spot.method_46558(), 5.0F, var1.spot, null, true));
      }
   }

   private static boolean totems() {
      if (module().totem.enabled() && tick >= swapUntil) {
         int var0 = kit.hotbar(r.i.TOTEM);
         if (!player.method_6079().method_57826(class_9334.field_54274)) {
            if (var0 >= 0) {
               select(var0);
               swapOffhand = true;
               status = "Taking a new totem";
               return true;
            } else {
               int var2 = kit.stored(r.i.TOTEM);
               if (var2 < 0) {
                  return false;
               } else {
                  invSource = var2;
                  invButton = 40;
                  urgent = true;
                  equipping = true;
                  player.method_5728(false);
                  status = "Taking a totem from the inventory";
                  return true;
               }
            }
         } else {
            int var1 = var0 < 0 && module().refill.enabled() && kit.stored(r.i.TOTEM) >= 0 ? kit.spareSlot(LAST_SLOT[r.i.TOTEM.ordinal()]) : -1;
            if (var1 < 0) {
               return false;
            } else {
               invSource = kit.stored(r.i.TOTEM);
               invButton = var1;
               urgent = true;
               equipping = true;
               player.method_5728(false);
               status = "Taking a spare totem";
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean refill(boolean var0) {
      dev.uwuclient.o_.m.s var1 = module();
      if (var1.refill.enabled() && tick >= swapUntil) {
         r.i[] var2 = var0
            ? new r.i[]{r.i.TOTEM, r.i.CRYSTAL, r.i.OBSIDIAN, r.i.GAPPLE, r.i.GLOWSTONE, r.i.ANCHOR, r.i.WEAPON, r.i.PEARL, r.i.XP}
            : new r.i[]{r.i.TOTEM, r.i.CRYSTAL, r.i.OBSIDIAN, r.i.GAPPLE, r.i.GLOWSTONE, r.i.ANCHOR};

         for (r.i var6 : var2) {
            if (!kit.has(var6)
               && kit.stored(var6) >= 0
               && (var6 != r.i.TOTEM || var1.totem.enabled())
               && (var6 != r.i.GLOWSTONE && var6 != r.i.ANCHOR || var1.anchors.enabled())) {
               int var7 = kit.spareSlot(LAST_SLOT[var6.ordinal()]);
               if (var7 >= 0) {
                  invSource = kit.stored(var6);
                  invButton = var7;
                  equipping = true;
                  urgent = var6 == r.i.TOTEM || var6 == r.i.CRYSTAL || var6 == r.i.OBSIDIAN || !var0;
                  player.method_5728(false);
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean upkeep(class_310 var0, boolean var1) {
      if (refill(var1)) {
         status = "Restocking the hotbar";
         return true;
      } else if (wantEat(module(), true)) {
         usePlan = r.i.GAPPLE;
         hold(r.i.GAPPLE);
         status = "Eating a golden apple";
         return true;
      } else if (wantMend(module(), 100.0)) {
         mend();
         return true;
      } else {
         mending = false;
         return false;
      }
   }

   private static boolean wantEat(dev.uwuclient.o_.m.s var0, boolean var1) {
      float var2 = dev.uwuclient.packages.duels.o_.m.g.life(player);
      return var0.eat.enabled()
         && kit.has(r.i.GAPPLE)
         && tick >= eatUntil
         && standingThreat() == null
         && (var2 <= var0.eatAt.get() * 2.0 || var1 && var2 <= player.method_6063() - 6.0F)
         && (!player.method_6059(class_1294.field_5924) || player.method_6067() < 2.0F)
         && !player.method_7357().method_7904(player.method_31548().method_5438(kit.hotbar(r.i.GAPPLE)));
   }

   private static boolean wantMend(dev.uwuclient.o_.m.s var0, double var1) {
      if (var0.mend.enabled() && !mendUseless && kit.has(r.i.XP) && tick >= mendUntil && !(var1 < (mending ? 6.0 : 9.0)) && standingThreat() == null) {
         float var3 = kit.armourWear();
         if (mending) {
            if (var3 > 0.12F && mendThrown < 28) {
               return true;
            } else {
               endMend();
               return false;
            }
         } else if (var3 < 0.55F) {
            return false;
         } else {
            mending = true;
            mendThrown = 0;
            mendWear = var3;
            return true;
         }
      } else {
         if (mending) {
            endMend();
         }

         return false;
      }
   }

   private static void endMend() {
      if (mendThrown >= 8 && kit.armourWear() >= mendWear - 0.01F) {
         mendUseless = true;
      }

      mending = false;
      mendUntil = tick + 100;
   }

   private static void mend() {
      usePlan = r.i.XP;
      hold(r.i.XP);
      AIM.look(player.method_73189());
      status = "Mending armour";
   }

   private static boolean knockbackPearl(class_310 var0) {
      String var1 = module().knockbackPearl.get();
      if (!var1.equals("Off")
         && tick - launchedTick <= 3
         && !player.method_24828()
         && kit.has(r.i.PEARL)
         && tick >= pearlUntil
         && !player.method_5799()
         && !player.method_6128()
         && !player.method_7357().method_7904(player.method_31548().method_5438(kit.hotbar(r.i.PEARL)))) {
         boolean var2 = var1.equals("Away");
         class_243 var3 = target != null ? target.method_73189() : null;
         if (!var2 && launchFrom == null) {
            return false;
         } else {
            class_243 var4 = player.method_33571();
            class_243 var5 = player.method_18798();
            double var6 = var3 == null
               ? player.method_36454()
               : Math.toDegrees(Math.atan2(var4.field_1350 - var3.field_1350, var4.field_1352 - var3.field_1352)) - 90.0;
            double var8 = launchFrom == null
               ? var6
               : Math.toDegrees(Math.atan2(launchFrom.field_1350 - var4.field_1350, launchFrom.field_1352 - var4.field_1352)) - 90.0;
            double var10 = var2 ? var6 : var8;
            class_243 var12 = null;
            double var13 = Double.NEGATIVE_INFINITY;

            for (double var15 = -80.0; var15 <= 80.0; var15 += var2 ? 10.0 : 5.0) {
               for (double var17 = 60.0; var17 >= -40.0; var17 -= 4.0) {
                  class_243 var19 = class_243.method_1030((float)var17, (float)(var10 + var15));
                  class_243 var20 = pearlLanding(var0, var4, var19, var5);
                  if (var20 != null) {
                     double var21;
                     if (var2) {
                        double var23 = var3 == null
                           ? var20.method_1022(var4) + 8.0
                           : Math.hypot(var20.field_1352 - var3.field_1352, var20.field_1350 - var3.field_1350);
                        if (var23 < 8.0 || var23 > 16.0) {
                           continue;
                        }

                        var21 = -Math.abs(var23 - 10.0) - 0.15 * var20.method_1022(var4) - 0.3 * Math.max(0.0, var20.field_1351 - var4.field_1351);
                     } else {
                        double var25 = Math.hypot(var20.field_1352 - launchFrom.field_1352, var20.field_1350 - launchFrom.field_1350);
                        if (var25 > 3.0 || Math.abs(var20.field_1351 - launchFrom.field_1351) > 1.6) {
                           continue;
                        }

                        var21 = -var25 - Math.abs(Math.abs(var15) > 0.0 ? 0.01 * Math.abs(var15) : 0.0);
                     }

                     if (var21 > var13) {
                        var13 = var21;
                        var12 = var4.method_1019(var19.method_1021(16.0));
                     }
                  }
               }
            }

            if (qo.DEV && trace) {
               qo.LOGGER
                  .info(
                     "[CBOT] tick={} knockback pearl {}: ground={} motion={} aim={}",
                     new Object[]{player.field_6012, var1, player.method_24828(), player.method_18798(), var12}
                  );
            }

            if (var12 == null) {
               return false;
            } else {
               usePlan = r.i.PEARL;
               hold(r.i.PEARL);
               pearlAim = var12;
               pearlNow = true;
               focus = null;
               status = var2 ? "Knocked back: pearling away" : "Knocked back: pearling back";
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static class_243 pearlLanding(class_310 var0, class_243 var1, class_243 var2, class_243 var3) {
      class_243 var4 = var1.method_1031(0.0, -0.1, 0.0);
      class_243 var5 = var2.method_1021(1.5).method_1031(var3.field_1352, var3.field_1351, var3.field_1350);

      for (int var6 = 0; var6 < 120; var6++) {
         class_243 var7 = var4.method_1019(var5);
         class_3965 var8 = level.method_17742(new class_3959(var4, var7, class_3960.field_17558, class_242.field_1347, player));
         if (var8.method_17783() != class_240.field_1333) {
            if (var8.method_17780() == class_2350.field_11036 && level.method_8316(var8.method_17777()).method_15769()) {
               class_2338 var9 = var8.method_17777().method_10084();
               if (p.loaded(var0, var9)
                  && !p.hazard(var0, var9)
                  && !p.fire(var0, var9)
                  && level.method_8320(var9).method_26220(level, var9).method_1110()
                  && level.method_8320(var9.method_10084()).method_26220(level, var9.method_10084()).method_1110()) {
                  return var8.method_17784();
               }

               return null;
            }

            return null;
         }

         if (var7.field_1351 < level.method_31607()) {
            return null;
         }

         var4 = var7;
         var5 = var5.method_1021(0.99).method_1031(0.0, -0.03, 0.0);
      }

      return null;
   }

   private static boolean wantPearl(class_310 var0, double var1, boolean var3, boolean var4) {
      if (auto()
         && module().pearl.enabled()
         && kit.has(r.i.PEARL)
         && targetVisible
         && tick >= pearlUntil
         && !(var1 < (var3 ? 4.5 : (var4 ? 4.2 : 16.0)))
         && (!var3 || !(dev.uwuclient.packages.duels.o_.m.g.life(player) < 7.0F))
         && player.method_24828()
         && !player.method_7357().method_7904(player.method_31548().method_5438(kit.hotbar(r.i.PEARL)))) {
         class_243 var5 = player.method_33571();
         class_243 var6 = target.method_73189();
         double var7 = Math.toDegrees(Math.atan2(var6.field_1350 - var5.field_1350, var6.field_1352 - var5.field_1352)) - 90.0;

         for (double var9 = !var3 && !var4 ? 10.0 : 70.0; var9 >= (var3 ? -10 : -50); var9 -= 2.0) {
            class_243 var11 = class_243.method_1030((float)var9, (float)var7);
            class_243 var12 = var5.method_1031(0.0, -0.1, 0.0);
            class_243 var13 = var11.method_1021(1.5);

            for (int var14 = 0; var14 < 100; var14++) {
               class_243 var15 = var12.method_1019(var13);
               class_3965 var16 = level.method_17742(new class_3959(var12, var15, class_3960.field_17558, class_242.field_1347, player));
               if (var16.method_17783() != class_240.field_1333) {
                  class_243 var17 = var16.method_17784();
                  double var18 = Math.hypot(var17.field_1352 - var6.field_1352, var17.field_1350 - var6.field_1350);
                  class_2338 var20 = class_2338.method_49637(var17.field_1352, var17.field_1351 - 0.2, var17.field_1350);
                  if (var18 < 3.0
                     && var18 > 0.9
                     && Math.abs(var17.field_1351 - var6.field_1351) < 2.5
                     && (!var3 || var17.field_1351 < player.method_23318() - 0.9)
                     && var16.method_17780() == class_2350.field_11036
                     && level.method_8316(var16.method_17777()).method_15769()
                     && !p.hazard(var0, var20.method_10084())) {
                     pearlAim = var5.method_1019(var11.method_1021(16.0));
                     return true;
                  }
                  break;
               }

               var12 = var15;
               var13 = var13.method_1021(0.99).method_1031(0.0, -0.03, 0.0);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static n.c headBlock(class_310 var0) {
      if (module().headBlock.enabled()
         && !pressed
         && kit.has(r.i.OBSIDIAN)
         && player.method_24828()
         && tick >= headUntil
         && !pending(n.o.HEAD)
         && tick - settledSince >= 8) {
         class_2338 var1 = class_2338.method_49637(player.method_23317(), player.method_23318() + 2.05, player.method_23321());
         if (!REJECTED.containsKey(var1) && p.clearBlock(var0, var1)) {
            class_3965 var2 = p.support(var0, var1, null);
            return var2 == null ? null : new n.c(n.o.HEAD, var1, var2.method_17777(), var2.method_17780(), var2.method_17784(), null, r.i.OBSIDIAN, 0.0, var1);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean gate(class_310 var0) {
      dev.uwuclient.o_.m.s var1 = module();
      if (var1.ready.enabled() && (kit.fightKit() || kit.wearsArmour())) {
         if (tick - gateScanAt >= 10) {
            gateScanAt = tick;
            gateCount = 0;
            gateNear = null;
            double var2 = Double.POSITIVE_INFINITY;
            class_2338 var4 = class_2338.method_49638(player.method_33571());

            for (class_2338 var6 : class_2338.method_10097(var4.method_10069(-7, -2, -7), var4.method_10069(7, 3, 7))) {
               if (p.loaded(var0, var6) && p.gate(level.method_8320(var6))) {
                  gateCount++;
                  double var7 = var6.method_19770(player.method_33571());
                  if (var7 < var2) {
                     var2 = var7;
                     gateNear = var6.method_10062();
                  }
               }
            }
         }

         boolean var12 = !level.method_8311(class_2338.method_49638(player.method_33571()));
         if (gateNear != null && gateCount >= (var12 ? 6 : 14)) {
            if (gateSince == 0) {
               gateSince = tick;
            }

            focus = null;
            if (gateDone != null) {
               status = "Ready: waiting for the match";
               return true;
            } else if (tick - gateSince < (int)(var1.readyDelay.get() * 20.0)) {
               status = "Waiting room: readying up in a moment";
               return true;
            } else {
               class_3965 var3 = null;
               double var13 = Double.POSITIVE_INFINITY;
               class_2338 var14 = class_2338.method_49638(player.method_33571());

               for (class_2338 var8 : class_2338.method_10097(var14.method_10069(-4, -1, -4), var14.method_10069(4, 2, 4))) {
                  if (p.loaded(var0, var8) && p.gate(level.method_8320(var8))) {
                     double var9 = var8.method_19770(player.method_33571());
                     if (!(var9 >= var13)) {
                        class_3965 var11 = gateAim(var0, var8.method_10062());
                        if (var11 != null) {
                           var3 = var11;
                           var13 = var9;
                        }
                     }
                  }
               }

               if (var3 == null) {
                  status = "Walking to the start gate";
                  walk(var0, gateNear.method_46558(), 2.0, false);
                  if (waypoint != null) {
                     class_243 var16 = waypoint.method_1020(player.method_73189()).method_18805(1.0, 0.0, 1.0);
                     if (var16.method_37268() > 0.04) {
                        AIM.heading(var16);
                     }
                  }

                  return true;
               } else {
                  action = new n.c(n.o.GATE, var3.method_17777(), var3.method_17777(), null, var3.method_17784(), null, r.i.NONE, 0.0, null);
                  AIM.look(var3.method_17784());
                  status = "Hitting the start gate";
                  return true;
               }
            }
         } else {
            gateSince = 0;
            return false;
         }
      } else {
         gateSince = 0;
         return false;
      }
   }

   private static class_3965 gateAim(class_310 var0, class_2338 var1) {
      class_243 var2 = player.method_33571();
      class_243 var3 = var1.method_46558();
      if (var2.method_1022(var3) > player.method_55754() - 0.3) {
         return null;
      } else {
         class_3965 var4 = p.clip(var0, var2, var2.method_1019(var3.method_1020(var2).method_1021(1.05)));
         return var4.method_17783() == class_240.field_1332 && var4.method_17777().equals(var1) ? var4 : null;
      }
   }

   public static void beforeKeys(class_310 var0) {
      if (running && module().enabled() && var0.field_1724 == player && ready(var0) && !manual(var0) && tick >= pauseUntil && lastExecuted != player.field_6012
         )
       {
         lastExecuted = player.field_6012;
         if (!dev.uwuclient.packages.duels.oa.r.attackedThisTick(player)
            && !x.clickedThisTick(player)
            && !eating
            && !player.method_6115()
            && releasedTick != tick
            && !yourAttack(var0)) {
            if (swapOffhand) {
               if (player.method_6047().method_57826(class_9334.field_54274) && !player.method_6079().method_57826(class_9334.field_54274)) {
                  player.field_3944.method_52787(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
                  swapUntil = tick + answerTicks();
                  totemSwaps++;
               }
            } else if (invSource >= 0) {
               inventoryClick(var0);
            } else if (usePlan != r.i.NONE) {
               use(var0);
            } else {
               n.c var1 = action;
               if (var1 != null && var1.kind != n.o.HOLD) {
                  if (var1.role != r.i.NONE && !holding(var1.role)) {
                     miss(var1, "hand");
                  } else {
                     switch (var1.kind) {
                        case BREAK:
                           breakCrystal(var0, var1);
                           break;
                        case SWORD:
                           swordHit(var0, var1);
                           break;
                        case TAP:
                           tap(var0, var1);
                           break;
                        case GATE:
                           gateHit(var0);
                           break;
                        default:
                           useOn(var0, var1);
                     }
                  }
               }
            }
         }
      }
   }

   private static void breakCrystal(class_310 var0, n.c var1) {
      if (var1.entity instanceof class_1511 var2 && var2.method_5805() && target != null) {
         float var7 = dev.uwuclient.packages.duels.o_.m.g.raw(level, target, targetBox(), var2.method_73189(), 6.0F, null, null);
         boolean var4 = ticksToWindow() > 0;
         if (!var4 || worthInWindow(var7)) {
            if (var1.role != r.i.WEAPON || tick - selectedAt >= 2) {
               double var5 = player.method_76693().method_76739(player);
               if (dev.uwuclient.packages.duels.oa.j.pick(player, B0.m76(player), B0.m77(player), var2, var5) != null
                  && dev.uwuclient.packages.duels.oa.j.sentHits(player, var2)) {
                  if (Double.isFinite(blastScore(var2.method_73189(), 6.0F, null, null, true))) {
                     if (qo.DEV && trace) {
                        qo.LOGGER
                           .info(
                              "[CBOT] tick={} BREAK {} recovery={} inside={} raw={} last={} expect them={} me={} theirLife={} life={}",
                              new Object[]{
                                 player.field_6012,
                                 var2.method_24515(),
                                 target.field_6008,
                                 var4,
                                 var7,
                                 WINDOW.lastHurt(tick),
                                 var4 ? inWindow(var7) : lastDamage,
                                 lastSelf,
                                 dev.uwuclient.packages.duels.o_.m.g.life(target),
                                 dev.uwuclient.packages.duels.o_.m.g.life(player)
                              }
                           );
                     }

                     sent(var7, var4, false);
                     var0.field_1761.method_2918(player, var2);
                     player.method_6104(class_1268.field_5808);
                     HIT.put(var2.method_5628(), tick + answerTicks());
                     lastBlastAt = lastAction = tick;
                     broken++;
                  }
               }
            }
         }
      }
   }

   private static void swordHit(class_310 var0, n.c var1) {
      if (var1.entity instanceof class_1309 var2
         && var2 == target
         && tick - selectedAt >= 2
         && player.method_76729(var2.method_5829(), 0.0)
         && ticksToWindow() <= 0
         && dev.uwuclient.packages.duels.oa.r.ticksToCount(player, var2, true, true, false) == 0) {
         double var6 = player.method_76693().method_76739(player);
         if (dev.uwuclient.packages.duels.oa.j.pick(player, B0.m76(player), B0.m77(player), var2, var6) != null
            && dev.uwuclient.packages.duels.oa.j.sentHits(player, var2)) {
            float var5 = tapRaw();
            var0.field_1761.method_2918(player, var2);
            player.method_6104(class_1268.field_5808);
            sent(var5, false, true);
            lastAction = tick;
            swings++;
         }
      }
   }

   private static void tap(class_310 var0, n.c var1) {
      if (var1.entity instanceof class_1309 var2 && var2 == target && tapBlast != null && canTap()) {
         double var9 = player.method_76693().method_76739(player);
         if (dev.uwuclient.packages.duels.oa.j.pick(player, B0.m76(player), B0.m77(player), var2, var9) != null
            && dev.uwuclient.packages.duels.oa.j.sentHits(player, var2)) {
            float var5 = tapRaw();
            if (!(var5 < 0.1F) && blastReady(var0, tapBlast)) {
               float var6 = ((M1706)player).uwuclient$yRotLast();
               dev.uwuclient.packages.duels.ed.n var7 = new dev.uwuclient.packages.duels.ed.n(player, target);
               if (var7.steerable()) {
                  class_243 var8 = var1.aim.method_1020(player.method_33571());
                  if (Math.abs(class_3532.method_15393(var6 - (float)Math.toDegrees(Math.atan2(-var8.field_1352, var8.field_1350)))) > 2.0F) {
                     return;
                  }
               }

               float var10 = afterTap(var7, var6, tapBlast, var5);
               if (!(var10 < dev.uwuclient.packages.duels.o_.m.g.life(target))) {
                  var0.field_1761.method_2918(player, var2);
                  player.method_6104(class_1268.field_5808);
                  sent(var5, false, true);
                  lastAction = tick;
                  tapSince = -1;
                  taps++;
                  if (qo.DEV && trace) {
                     qo.LOGGER
                        .info(
                           "[CBOT] tick={} TAP raw={} theirLife={} steerable={} yaw={} follow={} damage={}",
                           new Object[]{
                              player.field_6012, var5, dev.uwuclient.packages.duels.o_.m.g.life(target), var7.steerable(), var6, tapBlast.kind, var10
                           }
                        );
                  }
               }
            }
         }
      }
   }

   private static void gateHit(class_310 var0) {
      var0.field_1773.method_3190(1.0F);
      if (var0.field_1765 instanceof class_3965 var1 && var1.method_17783() == class_240.field_1332 && p.gate(level.method_8320(var1.method_17777()))) {
         class_3965 var3 = p.sentBlock(var0, null);
         if (var3 != null && p.gate(level.method_8320(var3.method_17777()))) {
            dev.uwuclient.packages.duels.oa.n.click(var0);
            gateDone = var1.method_17777().method_10062();
            gateHits++;
            lastAction = tick;
         }
      }
   }

   private static void useOn(class_310 var0, n.c var1) {
      boolean var2 = var1.kind == n.o.CRYSTAL;
      class_3965 var3 = p.viewBlock(var0, var2 ? n::hitCrystal : null);
      class_3965 var4 = p.sentBlock(var0, var2 ? n::hitCrystal : null);
      if (var3 != null && var3.method_17777().equals(var1.click)) {
         if (var4 != null && var4.method_17777().equals(var1.click)) {
            if (var1.face == null || var3.method_17780() == var1.face && var4.method_17780() == var1.face) {
               class_2680 var5 = level.method_8320(var1.click);
               class_1799 var6 = player.method_6047();
               if (!player.method_7357().method_7904(var6) && level.method_8621().method_11952(var1.click)) {
                  boolean var7 = false;
                  float var8 = 0.0F;
                  switch (var1.kind) {
                     case CRYSTAL:
                        if (ticksToWindow() > (fast() ? 6 : 3) + Math.min(4, latency() / 50)) {
                           return;
                        }

                        if (!p.base(var5)
                           || CRYSTAL_SENT.containsKey(var1.spot)
                           || !p.crystalSpace(var0, var1.spot, n::hitCrystal)
                           || !Double.isFinite(blastScore(p.crystalCenter(var1.spot), 6.0F, null, null))) {
                           return;
                        }
                        break;
                     case BASE:
                     case ANCHOR:
                     case SHIELD:
                     case COVER:
                     case HOLE:
                     case HEAD:
                        if (var1.cell == null
                           || !var3.method_17777().method_10093(var3.method_17780()).equals(var1.cell)
                           || !p.clearBlock(var0, var1.cell)
                           || !p.inert(var0, var1.click)) {
                           return;
                        }
                        break;
                     case CHARGE:
                        if (!var5.method_27852(class_2246.field_23152) || (Integer)var5.method_11654(class_4969.field_23153) != 0) {
                           return;
                        }
                        break;
                     case FIRE:
                        var8 = rawOf(var1);
                        var7 = ticksToWindow() > 0;
                        if (!var5.method_27852(class_2246.field_23152)
                           || (Integer)var5.method_11654(class_4969.field_23153) == 0
                           || var6.method_31574(class_1802.field_8801)
                           || player.method_6079().method_31574(class_1802.field_8801)
                           || var7 && !worthInWindow(var8)
                           || !Double.isFinite(blastScore(var1.spot.method_46558(), 5.0F, var1.spot, null, true))) {
                           return;
                        }

                        if (qo.DEV && trace) {
                           qo.LOGGER
                              .info(
                                 "[CBOT] anchor inside={} expect them={} me={} theirLife={} life={}",
                                 new Object[]{
                                    var7,
                                    var7 ? inWindow(var8) : lastDamage,
                                    lastSelf,
                                    dev.uwuclient.packages.duels.o_.m.g.life(target),
                                    dev.uwuclient.packages.duels.o_.m.g.life(player)
                                 }
                              );
                        }
                        break;
                     default:
                        return;
                  }

                  class_1269 var9 = var0.field_1761.method_2896(player, class_1268.field_5808, var3);
                  int var10 = ((M1454)level).uwuclient$predictions().method_41942();
                  lastAction = tick;
                  boolean var11 = var9.method_23665();
                  if (var11) {
                     player.method_6104(class_1268.field_5808);
                  }

                  if (qo.DEV && trace) {
                     qo.LOGGER.info("[CBOT] tick={} {} spot={} cell={} done={}", new Object[]{player.field_6012, var1.kind, var1.spot, var1.cell, var11});
                  }

                  switch (var1.kind) {
                     case CRYSTAL:
                        CRYSTAL_SENT.put(var1.spot.method_10062(), n.d.sent(var10, tick, answerTicks()));
                        placed++;
                        break;
                     case CHARGE:
                        if (!var11) {
                           REJECTED.put(var1.spot.method_10062(), tick + 20);
                        } else {
                           lastAnchor = var1.spot.method_10062();
                        }
                        break;
                     case FIRE:
                        REJECTED.put(var1.spot.method_10062(), tick + (var11 ? answerTicks() : 20));
                        if (!var11) {
                           return;
                        }

                        sent(var8, var7, false);
                        if (var1.spot.equals(lastAnchor)) {
                           lastAnchor = null;
                        }

                        lastBlastAt = tick;
                        anchorsFired++;
                        break;
                     default:
                        dev.uwuclient.c.p.PLACEMENTS.preview(null, 0);
                        if (!var11) {
                           REJECTED.put(var1.cell.method_10062(), tick + 30);
                           denied++;
                           return;
                        }

                        if (var1.kind == n.o.ANCHOR) {
                           lastAnchor = var1.cell.method_10062();
                        }

                        PLACED.add(new n.s(var1.cell.method_10062(), blockFor(var1.role), var1.kind, var10, tick + Math.max(40, answerTicks() + 4), tick));
                  }
               }
            } else {
               miss(var1, "face:" + var3.method_17780() + "/" + var4.method_17780() + " want " + var1.face);
            }
         } else {
            miss(var1, var4 == null ? "sent:none" : "sent:" + var4.method_17777().method_10059(var1.click).method_23854());
         }
      } else {
         miss(var1, var3 == null ? "view:none" : "view:" + var3.method_17777().method_10059(var1.click).method_23854());
      }
   }

   private static void miss(n.c var0, String var1) {
      if (qo.DEV && trace) {
         String var2 = var0.kind + " " + var1;
         if (!var2.equals(lastMiss) || tick - lastMissAt >= 5) {
            lastMiss = var2;
            lastMissAt = tick;
            float[] var3 = AIM.angles(player);
            qo.LOGGER
               .info(
                  "[CBOT] tick={} miss {} gap={}/{} moving={}",
                  new Object[]{
                     player.field_6012,
                     var2,
                     var3 == null ? "-" : String.format("%.1f", class_3532.method_15393(var3[0] - B0.m76(player))),
                     var3 == null ? "-" : String.format("%.1f", var3[1] - B0.m77(player)),
                     Math.round(player.method_18798().method_37267() * 100.0) / 100.0
                  }
               );
         }
      }
   }

   private static class_2248 blockFor(r.i var0) {
      return switch (var0) {
         case OBSIDIAN -> class_2246.field_10540;
         case ANCHOR -> class_2246.field_23152;
         case GLOWSTONE -> class_2246.field_10171;
         default -> throw new IllegalArgumentException("No block for " + var0);
      };
   }

   private static int placementColor(class_2248 var0) {
      dev.uwuclient.o_.m.s var1 = module();
      if (var0 == class_2246.field_23152) {
         return var1.anchorColor.argb();
      } else {
         return var0 == class_2246.field_10171 ? var1.glowstoneColor.argb() : var1.obsidianColor.argb();
      }
   }

   private static void updatePreview() {
      dev.uwuclient.o_.m.s var0 = module();
      if (var0.visualizer.enabled()) {
         if (var0.preview.enabled() && action != null && action.cell != null) {
            dev.uwuclient.c.p.PLACEMENTS.preview(action.cell, placementColor(blockFor(action.role)));
         } else {
            dev.uwuclient.c.p.PLACEMENTS.preview(null, 0);
         }
      }
   }

   private static boolean pending(n.o var0) {
      for (n.s var2 : PLACED) {
         if (var2.kind == var0) {
            return true;
         }
      }

      return false;
   }

   private static void finishPlaced(n.s var0, class_2680 var1) {
      if (qo.DEV && trace) {
         qo.LOGGER
            .info(
               "[CBOT] tick={} replied {} at {} expected={} found={}",
               new Object[]{player.field_6012, var0.sequence, var0.cell, var0.block, var1.method_26204()}
            );
      }

      if (var1.method_27852(var0.block)) {
         denied = 0;
         if (module().visualizer.enabled()) {
            dev.uwuclient.c.p.PLACEMENTS.placed(var0.cell, placementColor(var0.block), System.nanoTime());
         }

         switch (var0.kind) {
            case BASE:
               bases++;
            case ANCHOR:
            case CHARGE:
            case SHIELD:
            case FIRE:
            default:
               break;
            case COVER:
               covers++;
               coverUntil = var0.at + 50;
               break;
            case HOLE:
               holes++;
               break;
            case HEAD:
               heads++;
               headUntil = var0.at + 40;
         }
      } else {
         REJECTED.put(var0.cell, tick + 40);
         if (var0.block == class_2246.field_10540 || var0.block == class_2246.field_23152 && tick - var0.at <= 3) {
            denied++;
         }
      }
   }

   private static void inventoryClick(class_310 var0) {
      if (tick >= swapUntil && x.ready(var0, player)) {
         class_1799 var1 = player.method_31548().method_5438(invSource);
         if (!var1.method_7960()) {
            var0.field_1761.method_2906(player.field_7498.field_7763, invSource < 9 ? 36 + invSource : invSource, invButton, class_1713.field_7791, player);
            x.clicked(player);
            swapUntil = tick + Math.max(3, answerTicks() / 2);
            swaps++;
         }
      }
   }

   private static void use(class_310 var0) {
      class_1799 var1 = player.method_6047();
      if (r.role(var1) == usePlan && !player.method_7357().method_7904(var1)) {
         switch (usePlan) {
            case GAPPLE:
               var0.field_1761.method_2919(player, class_1268.field_5808);
               if (player.method_6115()) {
                  eating = true;
                  useItem = var1.method_7909();
                  useUntil = tick + 45;
                  meals++;
               }

               lastAction = tick;
               break;
            case SHIELD:
               var0.field_1761.method_2919(player, class_1268.field_5808);
               if (player.method_6115()) {
                  blocking = true;
                  useItem = var1.method_7909();
                  useUntil = tick + 100;
                  shields++;
               }

               lastAction = tick;
               break;
            case XP:
               M1706 var10 = (M1706)player;
               if (player.method_36455() < 70.0F || var10.uwuclient$xRotLast() < 70.0F || tick - lastAction < 3) {
                  return;
               }

               if (var0.field_1761.method_2919(player, class_1268.field_5808).method_23665()) {
                  player.method_6104(class_1268.field_5808);
               }

               lastAction = tick;
               mendThrown++;
               bottles++;
               break;
            case PEARL:
               if (pearlAim == null) {
                  return;
               }

               class_243 var2 = pearlAim.method_1020(player.method_33571()).method_1029();
               if (pearlNow) {
                  float var11 = player.method_36454();
                  float var4 = player.method_36455();
                  float var5 = player.field_5982;
                  float var6 = player.field_6004;
                  player.method_36456((float)(Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0));
                  player.method_36457((float)(-Math.toDegrees(Math.asin(class_3532.method_15350(var2.field_1351, -1.0, 1.0)))));

                  try {
                     if (var0.field_1761.method_2919(player, class_1268.field_5808).method_23665()) {
                        player.method_6104(class_1268.field_5808);
                     }
                  } finally {
                     player.method_36456(var11);
                     player.method_36457(var4);
                     player.field_5982 = var5;
                     player.field_6004 = var6;
                  }

                  pearlNow = false;
                  launchedTick = -1000;
                  kbPearls++;
                  lastAction = tick;
                  pearlUntil = tick + 25;
                  pearls++;
                  return;
               }

               M1706 var3 = (M1706)player;
               if (player.method_5828(1.0F).method_1026(var2) < 0.9997
                  || class_243.method_1030(var3.uwuclient$xRotLast(), var3.uwuclient$yRotLast()).method_1026(var2) < 0.9997) {
                  return;
               }

               if (var0.field_1761.method_2919(player, class_1268.field_5808).method_23665()) {
                  player.method_6104(class_1268.field_5808);
               }

               lastAction = tick;
               pearlUntil = tick + 160;
               pearls++;
         }
      }
   }

   private static void releaseUse(class_310 var0) {
      if (planning
         && (eating || blocking)
         && var0.field_1724 == player
         && var0.field_1761 != null
         && player != null
         && player.method_6115()
         && useItem != null
         && player.method_6030().method_31574(useItem)) {
         var0.field_1761.method_2897(player);
         releasedTick = tick;
      }

      blocking = false;
      eating = false;
      useItem = null;
   }

   private static void hold(r.i var0) {
      if (var0 != r.i.NONE) {
         int var1 = kit.hotbar(var0);
         if (var1 >= 0) {
            select(var1);
         }
      }
   }

   private static void select(int var0) {
      if (releasedTick != tick) {
         if (player.method_31548().method_67532() != var0) {
            player.method_31548().method_61496(var0);
            selectedAt = tick;
         }
      }
   }

   private static boolean holding(r.i var0) {
      class_1799 var1 = player.method_6047();
      return var0 == r.i.DETONATOR ? !var1.method_31574(class_1802.field_8801) : r.role(var1) == var0;
   }

   private static void walk(final class_310 var0, final class_243 var1, final double var2, final boolean var4) {
      if (auto()) {
         if (!player.method_24828() && !player.method_5799()) {
            waypoint = airborneWaypoint;
         } else {
            b.q var5 = b.cell(player.method_73189());
            if (route == null || tick - routeAt >= 4 || !var5.equals(routeFrom) || stuckTicks == 12) {
               final b.e var6 = new b.e(var0);
               final boolean var7 = module().lowGround.enabled() && target != null;
               final b.q var8 = stuckTicks >= 12 && route != null ? route.next() : null;
               final boolean var9 = pressed && !var4;
               final boolean var10 = module().hole.enabled();
               route = b.find(var6, var5, new b.p() {
                  @Override
                  public double cheap(b.q var1x, double var2x) {
                     if (var1x.equals(var8)) {
                        return Double.NEGATIVE_INFINITY;
                     } else {
                        double var4x = Math.hypot(var1x.x() + 0.5 - var1.field_1352, var1x.z() + 0.5 - var1.field_1350);
                        double var6x = var4 ? 1.2 * Math.min(var4x, var2 + 4.0) - 0.1 * var2x : -1.3 * Math.abs(var4x - var2) - 0.12 * var2x;
                        if (var4x < 1.4 && var2 > 1.4) {
                           var6x -= 5.0;
                        }

                        if (var7) {
                           double var8x = var1x.y() - var1.field_1351;
                           var6x += var8x > 0.4 ? -3.0 * Math.min(var8x, 3.0) : (var8x < -0.4 ? (var9 ? 1.0 : 0.5) * Math.min(-var8x, 2.0) : 0.0);
                        }

                        if (!var4 && n.targetVisible && n.target != null && var4x < 10.0 && !n.sees(var1x)) {
                           var6x -= 4.0;
                        }

                        if (var10 && n.target != null && var1x.y() <= var1.field_1351 + 0.6) {
                           var6x += (var9 ? 1.0 : 0.6) * n.walls(var1x);
                        }

                        if (p.fire(var0, var1x.pos()) || p.fire(var0, var1x.pos().method_10084())) {
                           var6x -= 2.5;
                        }

                        return var6x;
                     }
                  }

                  @Override
                  public double costly(b.q var1x) {
                     return !var7 && !var10 ? 0.0 : (n.closing ? 0.15 : (var9 ? 0.9 : 0.4)) * n.exposure(var6, var1x);
                  }

}, route == null ? null : route.goal());
               routeAt = tick;
               routeFrom = var5;
            }

            if (route != null) {
               if (route.next() != null) {
                  waypoint = route.next().position();
               } else {
                  class_243 var11 = new class_243(route.goal().x() + 0.5, player.method_23318(), route.goal().z() + 0.5);
                  if (var11.method_1025(player.method_73189()) > 0.03) {
                     waypoint = var11;
                  }
               }
            }
         }
      }
   }

   private static boolean sees(b.q var0) {
      class_243 var1 = new class_243(var0.x() + 0.5, var0.y() + player.method_5751(), var0.z() + 0.5);
      class_238 var2 = target.method_5829();
      class_243 var3 = new class_243(target.method_23317(), var2.field_1322 + var2.method_17940() * 0.6, target.method_23321());
      return level.method_17742(new class_3959(var1, var3, class_3960.field_17558, class_242.field_1348, player)).method_17783() == class_240.field_1333;
   }

   private static double exposure(b.e var0, b.q var1) {
      class_238 var2 = var0.body(var1.position());
      float var3 = 0.0F;
      float var4 = 0.0F;
      float var5 = 0.0F;
      class_243 var6 = target == null ? null : target.method_33571();

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            if (var7 != 0 || var8 != 0) {
               int var9 = var1.x() + var7;
               int var10 = var1.z() + var8;
               float var11 = columnDamage(var2, var9, var10, var1.y(), null, var6);
               if (var11 > var3) {
                  var5 = var4;
                  var4 = var3;
                  var3 = var11;
               } else if (var11 > var4) {
                  var5 = var4;
                  var4 = var11;
               } else if (var11 > var5) {
                  var5 = var11;
               }
            }
         }
      }

      double var12 = (var3 + var4 + var5) / 3.0;

      for (n.g var14 : THREATS) {
         if (var14.standing) {
            var12 = Math.max(var12, (double)dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var2, var14.center, var14.power, var14.gone, null));
         }
      }

      return var12;
   }

   private static float columnDamage(class_238 var0, int var1, int var2, int var3, class_2338 var4, class_243 var5) {
      float var6 = 0.0F;

      for (int var7 = var3 - 3; var7 <= var3 + 1; var7++) {
         class_2338 var8 = new class_2338(var1, var7, var2);
         class_2338 var9 = var8.method_10084();
         if (!var9.equals(var4) && level.method_22347(var9)) {
            boolean var10;
            if (!var8.equals(var4) && !p.base(level.method_8320(var8))) {
               if (!level.method_8320(var8).method_45474() || !level.method_8316(var8).method_15769() || !placeable(var8, var4)) {
                  continue;
               }

               var10 = true;
            } else {
               var10 = false;
            }

            class_243 var11 = new class_243(var1 + 0.5, var7 + 1.0, var2 + 0.5);
            float var12 = dev.uwuclient.packages.duels.o_.m.g.damage(level, player, var0, var11, 6.0F, null, var4) * (var10 ? 0.85F : 1.0F);
            if (var5 != null && var11.method_1025(var5) > 30.0) {
               var12 *= 0.4F;
            }

            var6 = Math.max(var6, var12);
         }
      }

      return var6;
   }

   private static boolean placeable(class_2338 var0, class_2338 var1) {
      for (class_2350 var5 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         class_2338 var6 = var0.method_10093(var5);
         if (var6.equals(var1) || !level.method_8320(var6).method_26220(level, var6).method_1110()) {
            return true;
         }
      }

      return false;
   }

   private static int walls(b.q var0) {
      int var1 = 0;

      for (class_2350 var3 : class_2353.field_11062) {
         class_2338 var4 = new class_2338(var0.x() + var3.method_10148(), var0.y(), var0.z() + var3.method_10165());
         if (!level.method_8320(var4).method_26220(level, var4).method_1110()) {
            var1++;
         } else if (level.method_8320(var4.method_10074()).method_26220(level, var4.method_10074()).method_1110()) {
            var1--;
         }
      }

      return var1;
   }

   private static n.c highCover(class_310 var0) {
      holeDanger = 0.0F;
      if (module().highCover.enabled() && kit.has(r.i.OBSIDIAN) && player.method_24828() && target != null) {
         if (!(player.method_18798().method_37268() > 0.0025) && tick - settledSince >= 4) {
            class_2338 var1 = player.method_24515();
            int var2 = var1.method_10264();
            class_238 var3 = player.method_5829();
            class_243 var4 = target.method_33571();
            class_243 var5 = new class_243(target.method_23317() - player.method_23317(), 0.0, target.method_23321() - player.method_23321());
            if (!(var5.method_1027() < 1.0E-4) && !(var5.method_1027() > 64.0)) {
               var5 = var5.method_1029();
               float var6 = 1.5F;
               class_2338 var7 = null;
               class_3965 var8 = null;

               for (int var9 = -1; var9 <= 1; var9++) {
                  for (int var10 = -1; var10 <= 1; var10++) {
                     if ((var9 != 0 || var10 != 0) && !(var5.method_1026(new class_243(var9, 0.0, var10).method_1029()) < 0.3)) {
                        int var11 = var1.method_10263() + var9;
                        int var12 = var1.method_10260() + var10;
                        float var13 = columnDamage(var3, var11, var12, var2, null, var4);
                        holeDanger = Math.max(holeDanger, var13);
                        class_2338 var14 = new class_2338(var11, var2, var12);
                        if (!(var13 < 3.0F)
                           && level.method_8320(var14).method_45474()
                           && !REJECTED.containsKey(var14)
                           && !new class_238(var14).method_994(var3)) {
                           float var15 = var13 - columnDamage(var3, var11, var12, var2, var14, var4);
                           if (!(var15 <= var6)) {
                              class_2338 var16 = var14;
                              class_3965 var17 = p.support(var0, var14, null);
                              if (var17 == null && level.method_8320(var14.method_10074()).method_45474() && !REJECTED.containsKey(var14.method_10074())) {
                                 var16 = var14.method_10074();
                                 var17 = p.support(var0, var16, null);
                              }

                              if (var17 != null) {
                                 var6 = var15;
                                 var7 = var16;
                                 var8 = var17;
                              }
                           }
                        }
                     }
                  }
               }

               return var7 == null
                  ? null
                  : new n.c(n.o.HOLE, var7, var8.method_17777(), var8.method_17780(), var8.method_17784(), null, r.i.OBSIDIAN, 0.0, var7);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static n.c hole(class_310 var0) {
      holeDanger = 0.0F;
      if (module().hole.enabled() && kit.has(r.i.OBSIDIAN) && player.method_24828() && target != null && !(player.method_23318() > target.method_23318() + 0.6)
         )
       {
         if (!auto()) {
            class_10185 var1 = player.field_3913.field_54155;
            if (tick - settledSince < 10 || var1.comp_3159() || var1.comp_3160() || var1.comp_3161() || var1.comp_3162() || var1.comp_3163()) {
               return null;
            }
         }

         class_2338 var18 = player.method_24515();
         int var2 = var18.method_10264();
         class_238 var3 = player.method_5829();
         class_243 var4 = target.method_33571();
         float var5 = 2.0F;
         class_2338 var6 = null;
         class_3965 var7 = null;

         for (int var8 = -1; var8 <= 1; var8++) {
            for (int var9 = -1; var9 <= 1; var9++) {
               if (var8 != 0 || var9 != 0) {
                  int var10 = var18.method_10263() + var8;
                  int var11 = var18.method_10260() + var9;
                  float var12 = columnDamage(var3, var10, var11, var2, null, var4);
                  holeDanger = Math.max(holeDanger, var12);
                  if (!(var12 < 3.0F)) {
                     class_2338 var13 = new class_2338(var10, var2, var11);
                     if (!level.method_8320(var13).method_45474() && auto()) {
                        var13 = var13.method_10084();
                     }

                     if (var13.method_10264() <= var2 + 1 && level.method_8320(var13).method_45474() && !REJECTED.containsKey(var13)) {
                        float var14 = var12 - columnDamage(var3, var10, var11, var2, var13, var4);
                        if (!(var14 <= var5)) {
                           if (new class_238(var13).method_994(var3)) {
                              centre = true;
                           } else if (keepsSight(var13)) {
                              class_243 var15 = new class_243(target.method_23317() - player.method_23317(), 0.0, target.method_23321() - player.method_23321());
                              if (!kit.has(r.i.CRYSTAL)
                                 || !(var15.method_1027() > 1.0E-4)
                                 || !(var15.method_1029().method_1026(new class_243(var8, 0.0, var9).method_1029()) > 0.7)
                                 || !(var12 < 8.0F) && auto()) {
                                 class_2338 var16 = var13;
                                 class_3965 var17 = p.support(var0, var13, null);
                                 if (var17 == null && level.method_8320(var13.method_10074()).method_45474() && !REJECTED.containsKey(var13.method_10074())) {
                                    var16 = var13.method_10074();
                                    var17 = p.support(var0, var16, null);
                                 }

                                 if (var17 != null) {
                                    var5 = var14;
                                    var6 = var16;
                                    var7 = var17;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var6 != null && !(holeDanger < 4.0F)
            ? new n.c(n.o.HOLE, var6, var7.method_17777(), var7.method_17780(), var7.method_17784(), null, r.i.OBSIDIAN, 0.0, var6)
            : null;
      } else {
         return null;
      }
   }

   private static class_10185 humanKeys(class_10185 var0) {
      if (target != null && player != null) {
         class_243 var1 = target.method_73189().method_1020(player.method_73189());
         player.method_36456((float)(Math.toDegrees(Math.atan2(var1.field_1350, var1.field_1352)) - 90.0));
         player.method_36457(10.0F);
         double var2 = var1.method_37267();
         boolean var4 = var2 > 3.3;
         boolean var5 = var2 < 2.2;
         boolean var6 = tick / 40 % 3 == 1 && var2 < 4.5;
         boolean var7 = var4 && player.field_5976 && player.method_24828();
         return new class_10185(var4, var5, var6 && tick / 120 % 2 == 0, var6 && tick / 120 % 2 == 1, var7, false, false);
      } else {
         return var0;
      }
   }

   public static class_10185 input(class_10185 var0) {
      class_310 var1 = class_310.method_1551();
      if (controlling() && ready(var1) && !manual(var1) && tick >= pauseUntil) {
         if (!equipping || !auto() && !urgent) {
            if (!auto()) {
               return qo.DEV && devHuman ? humanKeys(var0) : var0;
            } else if (waypoint == null) {
               return player.method_5799() ? new class_10185(false, false, false, false, true, false, false) : class_10185.field_54098;
            } else {
               class_243 var2 = waypoint.method_1020(player.method_73189());
               double var3 = Math.toRadians(player.method_36454());
               double var5 = -Math.sin(var3) * var2.field_1352 + Math.cos(var3) * var2.field_1350;
               double var7 = Math.cos(var3) * var2.field_1352 + Math.sin(var3) * var2.field_1350;
               dev.uwuclient.qu.s.m var9 = HELD.update(tick, var5, var7, 0.16);
               boolean var10 = var9.forward();
               boolean var11 = var9.back();
               boolean var12 = var9.left();
               boolean var13 = var9.right();
               if (!var10 && !var11 && !var12 && !var13) {
                  return class_10185.field_54098;
               } else if (player.method_5799()) {
                  return new class_10185(var10, var11, var12, var13, true, false, false);
               } else {
                  class_243 var14 = new class_243(
                        -Math.sin(var3) * (var10 ? 1 : (var11 ? -1 : 0)) + Math.cos(var3) * (var12 ? 1 : (var13 ? -1 : 0)),
                        0.0,
                        Math.cos(var3) * (var10 ? 1 : (var11 ? -1 : 0)) + Math.sin(var3) * (var12 ? 1 : (var13 ? -1 : 0))
                     )
                     .method_1029()
                     .method_1021(0.5);
                  b.e var15 = new b.e(var1);
                  if (!player.method_24828()) {
                     return airborneWaypoint != null && var15.clear(player.method_73189().method_1019(var14.method_1021(0.5)), false)
                        ? new class_10185(var10, var11, var12, var13, false, false, false)
                        : class_10185.field_54098;
                  } else if (waypoint.field_1351 > player.method_23318() + 0.4) {
                     if (tick - lastJump >= 10 && var15.sweep(player.method_73189(), waypoint)) {
                        lastJump = tick;
                        airborneWaypoint = waypoint;
                        return new class_10185(var10, var11, var12, var13, true, false, false);
                     } else {
                        return class_10185.field_54098;
                     }
                  } else if (waypoint.field_1351 < player.method_23318() - 0.4) {
                     class_243 var18 = var2.method_18805(1.0, 0.0, 1.0).method_1029();
                     if (!(var18.method_1026(var14.method_1029()) < 0.9) && var15.sweep(player.method_73189(), waypoint)) {
                        airborneWaypoint = waypoint;
                        return new class_10185(var10, var11, var12, var13, false, false, false);
                     } else {
                        return class_10185.field_54098;
                     }
                  } else {
                     class_243 var16 = player.method_73189().method_1019(var14).method_1019(player.method_18798().method_18805(3.0, 0.0, 3.0));
                     if (stuckTicks >= 10 && tick - lastJump >= 10 && var15.clear(player.method_73189().method_1031(0.0, 1.0, 0.0), false)) {
                        lastJump = tick;
                        airborneWaypoint = waypoint;
                        return new class_10185(var10, var11, var12, var13, true, false, false);
                     } else if (!var15.sweep(player.method_73189(), var16)
                        && !var15.sweep(player.method_73189(), player.method_73189().method_1019(var14.method_1021(0.6)))) {
                        return class_10185.field_54098;
                     } else {
                        boolean var17 = var10
                           && !var12
                           && !var13
                           && !retreating
                           && action == null
                           && target != null
                           && player.method_5858(target) > 36.0
                           && player.method_7344().method_7586() > 6;
                        return new class_10185(var10, var11, var12, var13, false, false, var17);
                     }
                  }
               }
            }
         } else {
            return class_10185.field_54098;
         }
      } else {
         return var0;
      }
   }

   private static boolean ready(class_310 var0) {
      return player != null
         && var0.field_1724 == player
         && var0.field_1687 == level
         && level != null
         && var0.field_1761 != null
         && dev.uwuclient.packages.duels.oa.p.playing(var0)
         && !dev.uwuclient.o_.m.s.conflicts()
         && player.method_5805()
         && !player.method_7325()
         && !player.method_68878()
         && !player.method_5765()
         && !player.method_6128()
         && !player.method_3144()
         && var0.method_1560() == player
         && !y.FREECAM.blocksBots()
         && (ownsSilent || !B0.m40())
         && player.field_7512 == player.field_7498
         && player.field_7498.method_34255().method_7960();
   }

   private static boolean manual(class_310 var0) {
      return var0.field_1690.field_1904.method_1434() || ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() > 0;
   }

   private static boolean yourAttack(class_310 var0) {
      return var0.field_1690.field_1886.method_1434() || ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0;
   }

   private static int latency() {
      class_640 var0 = player.field_3944.method_2871(player.method_5667());
      return var0 == null ? 0 : Math.max(0, var0.method_2959());
   }

   private static int answerTicks() {
      return Math.max(6, Math.min(60, (int)Math.ceil(latency() / 50.0) + 6));
   }

   public static void onServerBlock(class_638 var0, class_2338 var1, class_2680 var2) {
      if (var0 == level && !PLACED.isEmpty()) {
         for (int var3 = 0; var3 < PLACED.size(); var3++) {
            n.s var4 = PLACED.get(var3);
            if (var4.cell.equals(var1) && var2.method_27852(var4.block)) {
               PLACED.remove(var3);
               finishPlaced(var4, var2);
               return;
            }
         }
      }
   }

   public static void onAnswer(class_638 var0, int var1) {
      if (var0 == level) {
         if (!CRYSTAL_SENT.isEmpty()) {
            CRYSTAL_SENT.replaceAll((var1x, var2) -> var2.answered(var1, tick));
         }

         if (!PLACED.isEmpty()) {
            PLACED.removeIf(var2 -> {
               if (var1 < var2.sequence) {
                  return false;
               } else {
                  finishPlaced(var2, var0.method_8320(var2.cell));
                  return true;
               }
            });
         }
      }
   }

   public static void corrected() {
      if (module().enabled() && running) {
         pauseUntil = tick + 10;
         suspend();
      }
   }

   public static void onKnockback(class_243 var0) {
      if (running && player != null && var0 != null) {
         double var1 = var0.method_37267();
         if (!(var1 < 0.45) || !(var0.field_1351 < 0.42)) {
            launchedTick = tick;
            if (launchFrom == null || tick - launchFromTick > 20) {
               launchFrom = player.method_73189();
            }

            launchFromTick = tick;
            if (qo.DEV && trace) {
               qo.LOGGER.info("[CBOT] tick={} launched {} from {}", new Object[]{player.field_6012, var0, launchFrom});
            }
         }
      }
   }

   public static void onEntityEvent(class_1297 var0, byte var1) {
      if (var1 == 35 && running && var0 != null) {
         if (var0 == lastSeenTarget) {
            WINDOW.popped(tick);
            pops++;
            if (qo.DEV && trace) {
               qo.LOGGER.info("[CBOT] tick={} target pop {}", player.field_6012, var0.method_5628());
            }
         } else if (var0 == player) {
            ownPopAt = tick;
            ownPops++;
         }
      }
   }

   public static void onDamage(class_1297 var0, class_6880<class_8110> var1, int var2) {
      if (running && var0 != null && var0 == target) {
         dev.uwuclient.packages.duels.o_.m.l.r var3 = var1.method_40225(class_8111.field_42320) && var2 == player.method_5628()
            ? dev.uwuclient.packages.duels.o_.m.l.r.MELEE
            : (
               !var1.method_40220(class_8103.field_42249) && !var1.method_40225(class_8111.field_42334)
                  ? dev.uwuclient.packages.duels.o_.m.l.r.OTHER
                  : dev.uwuclient.packages.duels.o_.m.l.r.BLAST
            );
         boolean var4 = var1.method_40225(class_8111.field_42337)
            || var1.method_40225(class_8111.field_42335)
            || var1.method_40225(class_8111.field_51566)
            || var1.method_40225(class_8111.field_42339)
            || var1.method_40225(class_8111.field_42344)
            || var1.method_40225(class_8111.field_42353)
            || var1.method_40225(class_8111.field_42343)
            || var1.method_40225(class_8111.field_42342)
            || var1.method_40225(class_8111.field_42350)
            || var1.method_40225(class_8111.field_42349)
            || var1.method_40225(class_8111.field_42354)
            || var1.method_40225(class_8111.field_42340)
            || var1.method_40225(class_8111.field_42341);
         WINDOW.hurt(tick, var3, var4, var1.method_40220(class_8103.field_42246));
      }
   }

   private static void resetOpponent() {
      WINDOW.reset();
      tapSince = -1;
      tapBlockedUntil = 0;
      tapBlast = null;
      focus = null;
      stallKind = null;
   }

   private static void suspend() {
      releaseUse(class_310.method_1551());
      dev.uwuclient.c.p.PLACEMENTS.preview(null, 0);
      swapOffhand = false;
      retreating = false;
      mending = false;
      equipping = false;
      running = false;
      tapBlast = null;
      action = null;
      airborneWaypoint = null;
      waypoint = null;
      route = null;
      target = null;
      usePlan = r.i.NONE;
      invButton = -1;
      invSource = -1;
      focus = null;
      lastPosition = null;
      stuckTicks = 0;
      status = "Paused";
      AIM.reset();
   }

   private static void resetPlacements() {
      dev.uwuclient.c.p.PLACEMENTS.clear();
      PLACED.clear();
      REJECTED.clear();
      CRYSTAL_SENT.clear();
      CRYSTAL_FAILS.clear();
      lastCrystal = null;
      lastAnchor = null;
      HIT.clear();
      peaceUntil = 0;
      denied = 0;
      headUntil = 0;
      coverUntil = 0;
      stallKind = null;
      focus = null;
      stallSpot = null;
   }

   public static void stop() {
      suspend();
      if (ownsSilent) {
         B0.m81();
         ownsSilent = false;
      }

      lastSeenTarget = null;
      lastSeenPosition = null;
      crystals = List.of();
      THREATS.clear();
      ANCHORS.clear();
      resetPlacements();
      resetOpponent();
      selectedAt = -1000;
      lastBlastAt = -1000;
      lastAction = -1000;
      lastExecuted = -1;
      shieldUntil = 0;
      pearlUntil = 0;
      mendUntil = 0;
      eatUntil = 0;
      swapUntil = 0;
      pauseUntil = 0;
      launchFromTick = -1000;
      launchedTick = -1000;
      ownPopAt = -1000;
      enemyHurtAt = -1000;
      launchFrom = null;
      lifeBefore = 0.0F;
      idleTicks = 0;
      gateSince = 0;
      gateScanAt = -1000;
      threatAge = 0;
      status = "Idle";
      shown = "";
   }

   private static void show() {
      if (qo.DEV && trace && !status.equals(traced)) {
         traced = status;
         qo.LOGGER
            .info(
               "[CBOT] tick={} status={} action={} dist={} life={} theirLife={} window={} rej={}/{}/{} danger={} held={} fireRisk={} totem={} grounded={}",
               new Object[]{
                  player.field_6012,
                  status,
                  action == null ? "none" : action.kind + "@" + action.spot + "/" + Math.round(action.score * 10.0) / 10.0,
                  target == null ? -1.0 : Math.round(player.method_5739(target) * 10.0F) / 10.0,
                  dev.uwuclient.packages.duels.o_.m.g.life(player),
                  target == null ? -1.0F : dev.uwuclient.packages.duels.o_.m.g.life(target),
                  ticksToWindow(),
                  rejWeak,
                  rejRatio,
                  rejSafe,
                  Math.round(holeDanger * 10.0F) / 10.0,
                  player.method_6047().method_7909(),
                  target != null && fireRisk(),
                  target != null && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target),
                  target != null && target.method_24828()
               }
            );
      }

      if (module().status.enabled() && (!shown.equals(status) || tick % 40 == 0 && controlling())) {
         player.method_7353(class_2561.method_43470(B0.m50("Crystal Bot") + " · " + B0.m50(status)), true);
         shown = status;
      }
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.startsWith("trace;")) {
            trace = Boolean.parseBoolean(var0.substring(6));
         } else if (var0.startsWith("human;")) {
            devHuman = Boolean.parseBoolean(var0.substring(6));
         } else if (var0.startsWith("foe;")) {
            j.set(var0.substring(4));
            ownPops = 0;
         } else if (var0.equals("gate")) {
            gateDone = null;
            gateSince = 0;
         } else {
            qo.LOGGER
               .info(
                  "[CBOT-QA] status={} controlling={} target={} theirTotem={} theirLife={} life={} totem={} placed={} broken={} bases={} anchors={} covers={} heads={} swings={} totemSwaps={} swaps={} meals={} bottles={} pearls={} gateHits={} pops={} action={} waypoint={} window={} shields={} pressed={} threats={} silent={} view={}/{} ownPops={} foeBlasts={} y={}/{} dist={} idle={} holes={} danger={} walls={} kbPearls={} windowHits={} taps={}",
                  new Object[]{
                     status,
                     controlling(),
                     target == null ? "none" : target.method_5477().getString(),
                     target != null && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(target),
                     target == null ? -1.0F : dev.uwuclient.packages.duels.o_.m.g.life(target),
                     player == null ? -1.0F : dev.uwuclient.packages.duels.o_.m.g.life(player),
                     player != null && dev.uwuclient.packages.duels.o_.m.g.holdsTotem(player),
                     placed,
                     broken,
                     bases,
                     anchorsFired,
                     covers,
                     heads,
                     swings,
                     totemSwaps,
                     swaps,
                     meals,
                     bottles,
                     pearls,
                     gateHits,
                     pops,
                     action == null ? "none" : action.kind + "@" + action.spot,
                     waypoint,
                     ticksToWindow(),
                     shields,
                     pressed,
                     THREATS.size(),
                     B0.m40(),
                     player == null ? 0 : Math.round(player.method_36454()),
                     player == null ? 0 : Math.round(player.method_36455()),
                     ownPops,
                     j.blasts(),
                     player == null ? 0.0 : Math.round(player.method_23318() * 10.0) / 10.0,
                     target == null ? 0.0 : Math.round(target.method_23318() * 10.0) / 10.0,
                     player != null && target != null ? Math.round(player.method_5739(target) * 10.0F) / 10.0 : -1.0,
                     idleTicks,
                     holes,
                     Math.round(holeDanger * 10.0F) / 10.0,
                     player == null ? 0 : walls(b.cell(player.method_73189())),
                     kbPearls,
                     windowHits,
                     taps
                  }
               );
         }
      }
   }

private record c(
      n.o kind,
      class_2338 spot,
      class_2338 click,
      class_2350 face,
      class_243 aim,
      class_1297 entity,
      r.i role,
      double score,
      class_2338 cell
   ) {
}

   record d(int sequence, int retryAt, int until) {
      static n.d sent(int var0, int var1, int var2) {
         return new n.d(var0, var1 + var2 + 2, var1 + Math.max(40, var2 + 4));
      }

      n.d answered(int var1, int var2) {
         return this.sequence >= 0 && var1 >= this.sequence ? new n.d(-1, this.retryAt, Math.max(this.retryAt, var2 + 4)) : this;
      }

}

   private record g(class_243 center, float power, class_2338 gone, float self, boolean standing) {
}

   private record l(class_2338 cell, class_3965 hit, r.i role, double score) {
}

   private static enum o {
      BREAK,
      HOLD,
      CRYSTAL,
      BASE,
      ANCHOR,
      CHARGE,
      SHIELD,
      FIRE,
      COVER,
      HOLE,
      HEAD,
      SWORD,
      TAP,
      GATE;

}

   private record s(class_2338 cell, class_2248 block, n.o kind, int sequence, int until, int at) {
}
}