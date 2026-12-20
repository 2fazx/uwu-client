package dev.uwuclient.packages.duels.eg;

import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.y;
import dev.uwuclient.eg.c;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1454;
import dev.uwuclient.qu.s;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10185;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1764;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public final class t {
   private static class_746 player;
   private static class_638 level;
   private static class_1309 target;
   private static class_1309 lastSeenTarget;
   private static r inventory;
   private static t.i action;
   private static t.i utilityIntent;
   private static int utilityUntil;
   private static int nextWaterScan;
   private static dev.uwuclient.packages.duels.eg.p track;
   private static class_1309 drawingAt;
   private static int rangedUntil;
   private static int elevatedSince;
   private static int pillarUntil;
   private static int pillarStart;
   private static int pillarCount;
   private static class_2338 pillarBase;
   private static class_2338 pillarTop;
   private static boolean jumpForHit;
   private static boolean jumpForBlock;
   private static boolean steppingOut;
   private static t.h pending;
   private static class_243 waypoint;
   private static final l AIM = new l();
   private static final s.m HELD = new s.m();
   private static final Object ROUTE_AIM = new Object();
   private static final Object UTILITY_AIM = new Object();
   private static k.u route;
   private static int routeAt;
   private static int cornerUntil;
   private static int stuckTicks;
   private static int lastJump = -1000;
   private static int lastCritJump = -1000;
   private static class_243 lastPosition;
   private static class_243 routeTarget;
   private static class_243 routeHeading;
   private static int headingAt;
   private static int strafeUntil;
   private static int strafeSide = 1;
   private static class_243 airborneWaypoint;
   private static boolean routeRetreat;
   private static class_2338 miningPos;
   private static a.p exit;
   private static int miningSince;
   private static int miningBudget;
   private static int rescueSince;
   private static int consecutiveCrits;
   private static class_2338 rescueAttempt;
   private static class_243 lastSeenPosition;
   private static int lastSeenAt;
   private static boolean targetVisible;
   private static class_243 waterEscapeGoal;
   private static class_243 plannedWaterGoal;
   private static boolean cornered;
   private static boolean swimming;
   private static t.x headAttempt;
   private static int headRetryUntil;
   private static int headUses;
   private static int shieldTaps;
   private static int escapeDigs;
   private static final Map<class_2338, Integer> REJECTED = new HashMap<>();
   private static boolean running;
   private static boolean equipping;
   private static boolean retreating;
   private static boolean wasMining;
   private static int tick;
   private static int pauseUntil;
   private static int lastExecuted = -1;
   private static int lastAction = -1000;
   private static int answered = -1;
   private static int swapUntil;
   private static int selectedAt;
   private static int home = -1;
   private static int chosen = -1;
   private static r.m useRole;
   private static class_1268 useHand;
   private static class_1792 useItem;
   private static int useUntil;
   private static int healUntil;
   private static int waterUntil;
   private static int webUntil;
   private static class_2338 rescueSource;
   private static int rescueAt;
   private static int attacks;
   private static int placements;
   private static int rescues;
   private static int drains;
   private static int swaps;
   private static int meals;
   private static int mined;
   private static String status = NativeModuleVault.literal(t.class, "6Qi+WlvV5mmV6Ujr3H95JpEmA/vaRg27Ufjg4ELAKpw=");
   private static String shown = NativeModuleVault.literal(t.class, "iuJlBWu9KA3spQrjTooH/ZPNEMV4EkgqvxjS+A==");
   private static boolean trace;

   private t() {
   }

   private static c module() {
      return y.UHC_BOT;
   }

   public static boolean controlling() {
      return running
         && module().enabled()
         && (action != null || target != null || pending != null || useRole != null || equipping || cornered || waypoint != null);
   }

   public static boolean holdingUse() {
      class_310 var0 = class_310.method_1551();
      return controlling()
         && ready(var0)
         && useRole != null
         && var0.field_1724.method_6115()
         && var0.field_1724.method_6058() == useHand
         && var0.field_1724.method_6030().method_31574(useItem);
   }

   public static String status() {
      return status;
   }

   public static boolean mining() {
      class_310 var0 = class_310.method_1551();
      return controlling() && ready(var0) && !manual(var0) && action != null && digging(action.kind);
   }

   private static boolean digging(t.p var0) {
      return var0 == t.p.MINE || var0 == t.p.DIG_ESCAPE || var0 == t.p.DIG_SUPPORT || var0 == t.p.DESCEND;
   }

   public static void frame(class_310 var0) {
      if (controlling() && ready(var0) && !manual(var0) && tick >= pauseUntil) {
         AIM.frame(var0, player, module().aimSpeed.get());
      } else {
         AIM.reset();
      }
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      if (player != var0.field_1724 || level != var0.field_1687) {
         stop();
         player = var0.field_1724;
         level = var0.field_1687;
         pending = null;
         rescueSource = null;
         REJECTED.clear();
         answered = -1;
         pauseUntil = 0;
         swapUntil = 0;
         webUntil = 0;
         waterUntil = 0;
         healUntil = 0;
         headAttempt = null;
         headRetryUntil = 0;
         plannedWaterGoal = null;
         waterEscapeGoal = null;
      }

      if (!module().enabled()) {
         if (running) {
            stop();
         }
      } else if (c.conflicts()) {
         module().setEnabled(false);
         status = "Another module took control";
      } else if (ready(var0) && tick >= pauseUntil && !manual(var0)) {
         running = true;
         AIM.beginTick();
         if (home < 0 || player.method_31548().method_67532() != chosen) {
            home = chosen = player.method_31548().method_67532();
         }

         inventory = new r(player, module().inventory.enabled());
         finishHead();
         REJECTED.values().removeIf(var0x -> var0x <= tick);
         finishPending(var0);
         class_1309 var1 = target;
         target = selectTarget(var0);
         if (var1 != target || !targetVisible && track != null) {
            track = null;
            consecutiveCrits = 0;
            lastCritJump = -1000;
            pillarBase = null;
            route = null;
         }

         if (targetVisible) {
            if (track == null) {
               track = new dev.uwuclient.packages.duels.eg.p();
               elevatedSince = tick;
            }

            track.update(target.method_66233().method_66265(), tick, target.field_6235);
            if (track.position().field_1351 - player.method_23318() < 1.65 && pillarBase == null) {
               elevatedSince = tick;
            }
         }

         if (pillarTop != null && player.method_24828() && !player.method_24515().method_10074().equals(pillarTop)) {
            pillarTop = null;
            pillarCount = 0;
         }

         if (module().escape.enabled() && (player.method_24828() || player.method_5799())) {
            if (!a.corner(var0) || target == null && a.blockedSides(var0) < 3) {
               if (exit == null && !player.method_5799()) {
                  cornerUntil = 0;
               }
            } else {
               cornerUntil = tick + 8;
            }
         }

         if (!module().escape.enabled() || !module().dig.enabled() || !module().movement.enabled()) {
            exit = null;
         }

         cornered = module().escape.enabled() && (tick < cornerUntil || exit != null);
         if (player.method_24828() && tick - lastJump > 1) {
            airborneWaypoint = null;
         }

         if (waypoint != null && lastPosition != null && player.method_24828() && player.method_73189().method_1025(lastPosition) < 4.0E-4) {
            stuckTicks++;
         } else {
            stuckTicks = 0;
         }

         lastPosition = player.method_73189();
         action = null;
         waypoint = null;
         equipping = false;
         retreating = false;
         swimming = false;
         plannedWaterGoal = null;
         steppingOut = false;
         jumpForBlock = false;
         jumpForHit = false;
         if (waterEscapeGoal != null
            && player.method_73189().method_1025(waterEscapeGoal) < 2.25
            && a.standingRoom(var0, player.method_73189())
            && a.blockedSides(var0) <= 1) {
            waterEscapeGoal = null;
         }

         List var2 = a.webs(var0, player.method_5829());
         boolean var3 = player.field_6017 > 3.0 && player.method_18798().field_1351 < -0.3 && !player.method_5799() && !player.method_5771();
         boolean var4 = player.method_5809() && !player.method_6059(class_1294.field_5918);
         class_2338 var5 = null;
         if (module().escape.enabled() && module().dig.enabled() && module().movement.enabled() && inventory.has(r.m.PICKAXE)) {
            for (class_2338 var7 : List.of(player.method_24515().method_10084(), player.method_24515())) {
               if (level.method_8320(var7).method_27852(class_2246.field_10540) && !REJECTED.containsKey(var7) && a.diggable(var0, var7, true)) {
                  var5 = var7;
                  break;
               }
            }
         }

         boolean var10 = module().water.enabled()
            && inventory.has(r.m.WATER)
            && tick >= waterUntil
            && !(Boolean)level.method_75728().method_75697(class_12206.field_63755, player.method_24515())
            && (inventory.slot(r.m.WATER) < 9 || inventory.slot(r.m.WATER) == 40 || player.method_24828());
         a.b var11 = !var10 || !var4 && !player.method_5771() && !var3 && var2.isEmpty() ? null : a.rescue(var0, var2, var3, REJECTED.keySet());
         if (var11 == null) {
            rescueAttempt = null;
         } else if (!var11.destination().equals(rescueAttempt)) {
            rescueAttempt = var11.destination();
            rescueSince = tick;
         } else if (tick - rescueSince >= 32) {
            REJECTED.put(rescueAttempt, tick + 40);
            var11 = null;
            rescueAttempt = null;
         }

         f.n var8 = f.decide(
            new f.b(
               var4,
               player.method_5771(),
               var3,
               var2.size(),
               player.method_5869() && player.method_5669() < 80,
               var11 != null,
               var10,
               player.method_6032(),
               player.method_6067(),
               player.method_6059(class_1294.field_5924),
               player.method_7344().method_7586(),
               module().heal.enabled() && (inventory.has(r.m.HEAL) || headAvailable()) && tick >= healUntil,
               module().food.enabled() && inventory.has(r.m.FOOD),
               target != null,
               module().healAt.get() * 2.0
            )
         );
         if (var5 != null || var8 != f.n.FIGHT && var8 != f.n.IDLE) {
            cancelUtility();
            pillarBase = null;
         }

         if (var5 != null && useRole != null) {
            if (useRole == r.m.BOW) {
               cancelDraw(var0);
            } else {
               releaseUse(var0);
            }
         }

         if (useRole == r.m.BOW) {
            if (var8 == f.n.FIGHT && maintainDraw(var0)) {
               showStatus();
               return;
            }

            cancelDraw(var0);
         }

         if (var8 == f.n.WATER || var8 == f.n.WEB || var8 == f.n.AIR) {
            releaseUse(var0);
         }

         if (useRole != null) {
            if (player.method_6115() && tick < useUntil && (useRole != r.m.SHIELD || target != null && !(player.method_7261(0.0F) >= 0.95F))) {
               status = useRole == r.m.SHIELD ? "Blocking" : "Eating";
               if (target != null) {
                  turn(target.method_33571());
                  retreating = useRole != r.m.SHIELD;
                  chooseMovement(var0, retreating);
               }

               showStatus();
               return;
            }

            releaseUse(var0);
         }

         if (player.method_6115()) {
            suspend();
         } else {
            if (wasMining && (miningPos == null || cleared(miningPos) || tick - miningSince >= miningBudget)) {
               if (miningPos != null && !cleared(miningPos)) {
                  REJECTED.put(miningPos, tick + 60);
               }

               var0.field_1761.method_2925();
               wasMining = false;
            }

            if (pending != null) {
               turn(pending.action.aim);
               status = "Waiting for server";
               showStatus();
            } else if (tick < swapUntil) {
               equipping = true;
               player.method_5728(false);
               status = "Waiting after inventory swap";
               showStatus();
            } else if (var5 == null
               && var8 != f.n.WATER
               && var8 != f.n.WEB
               && var8 != f.n.AIR
               && module().inventory.enabled()
               && module().totem.enabled()
               && player.method_6032() <= 8.0F
               && inventory.has(r.m.TOTEM)
               && !player.method_6079().method_57826(class_9334.field_54274)) {
               equipping = true;
               player.method_5728(false);
               status = "Equipping emergency totem";
               showStatus();
            } else {
               if (var5 != null && digAction(var0, var5, t.p.DIG_ESCAPE)) {
                  exit = null;
                  status = "Breaking out of obsidian";
               } else if (var8 == f.n.WATER) {
                  action = place(t.p.WATER, r.m.WATER, var11);
                  status = var2.size() > 1 ? "Escaping double web with water" : (var3 ? "Water clutch" : "Water rescue");
               } else if (var8 == f.n.WEB) {
                  action = mine(var0, var2);
                  status = "Cutting cobwebs";
               } else if (var8 == f.n.AIR) {
                  status = "Swimming for air";
               } else if (var8 == f.n.HEAL || var8 == f.n.FOOD) {
                  r.m var9 = var8 == f.n.HEAL ? healingRole() : r.m.FOOD;
                  action = new t.i(var8 == f.n.HEAL ? t.p.HEAL : t.p.FOOD, var9, null, null, null, null);
                  status = var8 == f.n.HEAL ? (var9 == r.m.HEAD ? "Using Golden Head" : "Healing") : "Eating food";
                  retreating = true;
               } else if (continueUtility(var0)) {
                  status = action.kind != t.p.DRAIN ? "Lava pressure" : (action.opponent == null ? "Recovering water" : "Draining opponent's water");
               } else if (waterEscapeGoal == null
                  && exit == null
                  && module().drain.enabled()
                  && inventory.has(r.m.EMPTY_BUCKET)
                  && tick >= waterUntil
                  && tick >= nextWaterScan
                  && f.mayRecoverWater(var2.size(), var4, player.method_5771(), var3, tick - rescueAt)) {
                  planDrain(var0);
               }

               if (action == null && (var8 == f.n.FIGHT || var8 == f.n.IDLE) && !descend(var0)) {
                  fight(var0);
               }

               if (action != null && elective(action.kind) && utilityIntent == null) {
                  utilityIntent = action;
                  utilityUntil = tick + (action.kind == t.p.DRAIN ? 22 : 40);
               }

               if (action != null) {
                  int var12 = inventory.slot(action.role);
                  equipping = var12 >= 9 && var12 != 40;
                  if (equipping) {
                     player.method_5728(false);
                  }

                  if (action.aim != null) {
                     turn(action.aim);
                  }
               }

               if (module().movement.enabled()
                  && (target != null || cornered)
                  && !equipping
                  && (action == null || action.kind == t.p.ATTACK || action.kind == t.p.BREAK_SHIELD || retreating)) {
                  chooseMovement(var0, retreating);
                  if (waypoint != null && !swimming && (cornered || action == null || target != null && player.method_5858(target) > 16.0)) {
                     lookAlongRoute();
                  }
               }

               if (wasMining && (action == null || !digging(action.kind) || !action.pos.equals(miningPos))) {
                  var0.field_1761.method_2925();
                  wasMining = false;
               }

               if (action != null && action.kind == t.p.ATTACK && !equipping && !steppingOut) {
                  planCrit(var0);
               }

               if (action == null || action.kind != t.p.PILLAR) {
                  pillarBase = null;
               }

               if (equipping || action != null && action.kind != t.p.ATTACK) {
                  player.method_5728(false);
               }

               showStatus();
            }
         }
      } else {
         if (qo.DEV && trace && running) {
            qo.LOGGER
               .info(
                  "[UHC-PAUSE] tick={} cooldown={} manual={} screen={} overlay={}",
                  new Object[]{
                     player == null ? -1 : player.field_6012,
                     Math.max(0, pauseUntil - tick),
                     manual(var0),
                     var0.field_1755 != null,
                     var0.method_18506() != null
                  }
               );
         }

         suspend();
      }
   }

   private static boolean readyMelee() {
      return targetVisible
         && player.method_76729(target.method_5829(), 0.0)
         && (inventory.has(r.m.SWORD) || inventory.has(r.m.AXE))
         && dev.uwuclient.packages.duels.oa.r.ticksToCount(player, target, true, true, false) == 0;
   }

   private static void planDrain(class_310 var0) {
      int var1 = inventory.slot(r.m.EMPTY_BUCKET);
      if (var1 < 9 || var1 == 40 || player.method_24828() && !player.method_5799()) {
         if (!readyMelee() || player.method_5799() || target.method_5799()) {
            nextWaterScan = tick + 2;
            boolean var2 = targetVisible && player.method_5858(target) < 42.0;
            class_3965 var3 = var2 ? a.waterSource(var0, track.position(), true, module().friends.enabled(), REJECTED.keySet()) : null;
            boolean var4 = var3 != null && !var3.method_17777().equals(rescueSource);
            if (var3 == null && rescueSource != null && !REJECTED.containsKey(rescueSource) && a.source(var0, rescueSource)) {
               var3 = a.blockAim(var0, rescueSource, true);
            }

            if (var3 == null && player.method_5799()) {
               var3 = a.waterSource(var0, player.method_73189(), false, module().friends.enabled(), REJECTED.keySet());
            }

            if (var3 != null) {
               action = new t.i(t.p.DRAIN, r.m.EMPTY_BUCKET, var3.method_17777(), var3, var3.method_17784(), var4 ? target : null);
               status = var4 ? "Draining opponent's water" : "Recovering water";
            }
         }
      }
   }

   private static void fight(class_310 var0) {
      if (target == null) {
         status = "Looking for a target";
         if (!cornered && !wasMining) {
            restoreSlot();
         }
      } else if (!targetVisible) {
         status = "Following last seen position";
      } else if (module().breakShields.enabled() && inventory.has(r.m.AXE) && g.autonomousNeedsTap(var0, player, target)) {
         action = new t.i(t.p.BREAK_SHIELD, r.m.AXE, null, null, meleeAim(var0, target), target);
         status = "Breaking shield immediately";
      } else if (module().inventory.enabled()
         && module().totem.enabled()
         && player.method_6032() <= 8.0F
         && inventory.has(r.m.TOTEM)
         && !player.method_6079().method_57826(class_9334.field_54274)) {
         equipping = true;
         player.method_5728(false);
         status = "Equipping emergency totem";
      } else if (module().inventory.enabled()
         && module().shield.enabled()
         && inventory.has(r.m.SHIELD)
         && inventory.slot(r.m.SHIELD) != 40
         && player.method_6079().method_7960()) {
         equipping = true;
         player.method_5728(false);
         status = "Equipping shield";
      } else if (cornered || !counterHeight(var0)) {
         r.m var1 = inventory.has(r.m.SWORD) ? r.m.SWORD : r.m.AXE;
         if (inventory.has(var1)) {
            class_243 var2 = meleeAim(var0, target);
            action = new t.i(t.p.ATTACK, var1, null, null, var2, target);
            status = var1 == r.m.AXE ? "Breaking shield / axe attack" : "Sword combat";
            boolean var5 = player.method_76729(target.method_5829(), 0.15);
            if (!readyMelee() && webOpportunity(var0)) {
               int var3 = Math.max(0, module().delay.intValue() - (tick - lastAction));
               if (!target.method_24828() && track.velocity().field_1351 > 0.0) {
                  var3 = Math.max(3, var3);
               }

               a.b var4 = trap(var0, var3);
               if (var4 != null) {
                  action = place(t.p.WEB, r.m.WEB, var4);
                  status = "Catching opponent after hit";
               }
            }

            if (var5 && action.kind == t.p.ATTACK && module().lava.enabled() && inventory.has(r.m.LAVA) && !a.webs(var0, target.method_5829()).isEmpty()) {
               class_2338 var6 = target.method_24515().method_10084();
               a.b var8 = a.placement(var0, var6, true);
               if (var8 != null
                  && var6.method_19770(player.method_73189()) > 9.0
                  && !a.alliesIn(var0, new class_238(var6).method_1014(4.0), module().friends.enabled())
                  && !REJECTED.containsKey(var6)) {
                  action = place(t.p.LAVA, r.m.LAVA, var8);
                  status = "Lava pressure";
               }
            }

            if (var5
               && !cornered
               && action.kind == t.p.ATTACK
               && module().shield.enabled()
               && inventory.slot(r.m.SHIELD) == 40
               && player.method_7261(0.0F) < 0.4F
               && player.method_6032() <= 10.0F
               && !(target instanceof class_1657 var7 && !(var7.method_7261(0.0F) >= 0.8F))
               && !dev.uwuclient.packages.duels.oa.r.shielded(player, target)) {
               action = new t.i(t.p.SHIELD, r.m.SHIELD, null, null, target.method_33571(), target);
               status = "Blocking during recharge";
            }
         } else {
            status = "No melee weapon available";
         }
      }
   }

   private static boolean webOpportunity(class_310 var0) {
      return !cornered
         && tick >= webUntil
         && module().webs.enabled()
         && inventory.has(r.m.WEB)
         && player.method_5858(target) < 30.0
         && track.canTrap(tick, latency())
         && !target.method_5799()
         && a.webs(var0, target.method_5829()).isEmpty();
   }

   private static a.b trap(class_310 var0, int var1) {
      int var2 = Math.clamp((long)((latency() + 49) / 50), 1, 4) + var1;
      return var2 > 4 ? null : a.trap(var0, target, track, tick, var2, module().friends.enabled(), REJECTED.keySet());
   }

   private static boolean descend(class_310 var0) {
      return pillarTop != null
            && player.method_24828()
            && module().movement.enabled()
            && module().counterTower.enabled()
            && !cornered
            && !REJECTED.containsKey(pillarTop)
            && a.diggable(var0, pillarTop)
            && a.inert(var0, pillarTop.method_10074())
            && !a.hazard(var0, pillarTop.method_10074())
            && (
               !targetVisible
                  || !player.method_76729(target.method_5829(), 0.0)
                     && (
                        !(track.position().field_1351 > player.method_23318() + 0.5)
                           || !(track.position().method_1020(player.method_73189()).method_37268() < 13.0)
                     )
            )
         ? digAction(var0, pillarTop, t.p.DESCEND)
         : false;
   }

   private static boolean counterHeight(class_310 var0) {
      class_243 var1 = track.position();
      double var2 = var1.method_1020(player.method_73189()).method_37267();
      if (pillarBase == null) {
         if (tick - elevatedSince < 3
            || var1.field_1351 - player.method_23318() < 1.65
            || !player.method_24828()
            || player.method_76729(target.method_5829(), 0.0)) {
            return false;
         }

         if (module().ranged.enabled() && tick >= rangedUntil && inventory.has(r.m.BOW) && player.method_5858(target) <= 1024.0) {
            class_243 var4 = w.aim(var0, target, track, inventory.stack(r.m.BOW));
            if (var4 != null) {
               action = new t.i(t.p.SHOOT, r.m.BOW, null, null, var4, target);
               status = "Aiming above the tower";
               return true;
            }
         }

         if (!module().counterTower.enabled() || var2 > 4.0) {
            return false;
         }

         class_2338 var7 = a.towerSupport(var0, var1);
         boolean var5 = module().movement.enabled()
            && inventory.has(r.m.BLOCK)
            && tick >= pillarUntil
            && pillarCount < 3
            && var2 >= 0.9
            && var2 <= 3.2
            && var1.field_1351 - player.method_23318() >= 2.5
            && player.method_18798().method_37268() < 0.005
            && a.pillar(var0, player.method_24515()) != null;
         if (var7 != null && !REJECTED.containsKey(var7)) {
            class_2680 var6 = level.method_8320(var7);
            inventory.chooseDigTool(var6);
            if ((!var5 || inventory.stack(r.m.DIG).method_7924(var6) > 1.0F) && digAction(var0, var7, t.p.DIG_SUPPORT)) {
               return true;
            }
         }

         if (!var5) {
            return false;
         }

         pillarBase = player.method_24515();
         pillarStart = tick;
      }

      if (tick - pillarStart <= 35
         && module().movement.enabled()
         && module().counterTower.enabled()
         && inventory.has(r.m.BLOCK)
         && !(var1.field_1351 - pillarBase.method_10264() < 2.0)
         && !(var2 > 3.6)
         && !REJECTED.containsKey(pillarBase)) {
         a.b var8 = a.pillar(var0, pillarBase);
         if (var8 == null) {
            return false;
         } else {
            action = place(t.p.PILLAR, r.m.BLOCK, var8);
            status = "Building up beside opponent";
            return true;
         }
      } else {
         pillarUntil = tick + 25;
         return false;
      }
   }

   private static boolean maintainDraw(class_310 var0) {
      if (module().ranged.enabled()
         && holdingUse()
         && targetVisible
         && target == drawingAt
         && !cornered
         && tick < useUntil
         && player.method_24828()
         && !player.method_76729(target.method_5829(), 0.0)
         && !(track.position().field_1351 - player.method_23318() < 1.4)
         && !(player.method_5858(target) > 1024.0)) {
         class_243 var1 = w.aim(var0, target, track, player.method_6030());
         if (var1 == null) {
            return false;
         } else {
            action = new t.i(t.p.SHOOT, r.m.BOW, null, null, var1, target);
            turn(var1);
            status = "Drawing on elevated opponent";
            return true;
         }
      } else {
         return false;
      }
   }

   private static void shoot(class_310 var0) {
      class_1799 var1 = player.method_6047();
      if (useRole != r.m.BOW) {
         if (!player.method_7357().method_7904(var1)) {
            boolean var2 = class_1764.method_7781(var1);
            if (!var2 || w.aligned(var0, target, track, var1)) {
               var0.field_1761.method_2919(player, class_1268.field_5808);
               lastAction = tick;
               if (player.method_6115()) {
                  useRole = r.m.BOW;
                  useHand = class_1268.field_5808;
                  useItem = var1.method_7909();
                  drawingAt = target;
                  useUntil = tick + 45;
               } else {
                  rangedUntil = tick + (var2 ? 10 : 30);
               }
            }
         }
      } else if (holdingUse() && validTarget(var0, drawingAt)) {
         if (var1.method_31574(class_1802.field_8399)) {
            if (!class_1764.method_7781(var1)) {
               return;
            }
         } else {
            if (player.method_6048() < 20 || !w.aligned(var0, target, track, var1)) {
               return;
            }

            rangedUntil = tick + 10;
         }

         releaseUse(var0);
         drawingAt = null;
         lastAction = tick;
      } else {
         cancelDraw(var0);
      }
   }

   private static void cancelDraw(class_310 var0) {
      if (var0.field_1724 == player && player != null && player.method_6115() && player.method_6030().method_31574(useItem)) {
         int var1 = player.method_31548().method_67532();
         chosen = home >= 0 && home != var1 ? home : (var1 + 1) % 9;
         player.method_31548().method_61496(chosen);
         player.method_6021();
      }

      useRole = null;
      useHand = null;
      useItem = null;
      drawingAt = null;
      rangedUntil = tick + 12;
   }

   private static void planCrit(class_310 var0) {
      if (module().crits.enabled()
         && module().movement.enabled()
         && !cornered
         && !swimming
         && targetVisible
         && !player.method_5799()
         && !player.method_5771()
         && !player.method_6101()
         && !player.method_6059(class_1294.field_5919)
         && !player.method_6059(class_1294.field_5902)
         && !player.method_6059(class_1294.field_5906)
         && !player.method_6059(class_1294.field_5913)
         && !dev.uwuclient.packages.duels.oa.r.shielded(player, target)) {
         class_243 var1 = track.position().method_1020(player.method_73189());
         double var2 = player.method_76693().method_76739(player);
         if (!(var1.method_37267() > var2 + 0.55)) {
            player.method_5728(false);
            double var4 = track.velocity().method_1020(player.method_18798()).method_1026(var1.method_18805(1.0, 0.0, 1.0).method_1029());
            if (player.method_24828()
               && inventory.slot(action.role) == player.method_31548().method_67532()
               && (!track.waitingForLanding(tick) || !webOpportunity(var0))
               && (waypoint == null || !(Math.abs(waypoint.field_1351 - player.method_23318()) > 0.4))
               && f.jumpForHit(
                  dev.uwuclient.packages.duels.oa.r.ticksToCount(player, target, true, true, false),
                  tick - lastJump,
                  var1.method_37267(),
                  var1.field_1351,
                  var2,
                  player.method_76729(target.method_5829(), 0.0),
                  var4,
                  player.field_6235,
                  consecutiveCrits
               )) {
               class_243 var6 = player.method_73189().method_1019(player.method_18798().method_18805(7.0, 0.0, 7.0));
               if (new j(var0).jumpClear(player.method_73189(), var6)) {
                  jumpForHit = true;
                  status = "Timing a critical hit";
               }
            }
         }
      }
   }

   private static boolean cleared(class_2338 var0) {
      class_2680 var1 = level.method_8320(var0);
      return var1.method_26215() || var1.method_27852(class_2246.field_10382);
   }

   private static t.i mine(class_310 var0, List<class_2338> var1) {
      for (class_2338 var3 : var1) {
         if (!REJECTED.containsKey(var3)) {
            class_3965 var4 = a.blockAim(var0, var3, false);
            if (var4 != null) {
               inventory.chooseDigTool(level.method_8320(var3));
               return new t.i(t.p.MINE, inventory.has(r.m.CUTTER) ? r.m.CUTTER : r.m.DIG, var3, var4, var4.method_17784(), null);
            }
         }
      }

      return null;
   }

   static class_243 meleeAim(class_310 var0, class_1309 var1) {
      class_238 var2 = var1.method_5829();
      class_243 var3 = player.method_33571();
      if (var2.method_1011(0.02).method_1006(var3)) {
         return null;
      } else {
         double var4 = var3.field_1351 - f.critAimDrop(tick - lastCritJump, var1.method_73189().method_1020(var3).method_37267());

         for (double var9 : new double[]{0.88, 0.65, 0.4, 0.15}) {
            double var11 = var9 == 0.88
               ? class_3532.method_15350(var4, var2.field_1322 + 0.08, var2.field_1325 - 0.08)
               : var2.field_1322 + var2.method_17940() * var9;
            class_243 var13 = new class_243(var1.method_23317(), var11, var1.method_23321());
            class_243 var14 = var2.method_992(var3, var13).orElse(var13);
            if (a.clip(var0, var3, var14, false).method_17783() == class_240.field_1333) {
               return var13;
            }
         }

         return var2.method_1005();
      }
   }

   private static t.i place(t.p var0, r.m var1, a.b var2) {
      return new t.i(var0, var1, var2.destination(), var2.hit(), var2.hit().method_17784(), var0 != t.p.WEB && var0 != t.p.LAVA ? null : target);
   }

   private static boolean elective(t.p var0) {
      return var0 == t.p.LAVA || var0 == t.p.DRAIN;
   }

   private static void cancelUtility() {
      utilityIntent = null;
   }

   private static boolean continueUtility(class_310 var0) {
      if (utilityIntent == null) {
         return false;
      } else {
         t.i var1 = utilityIntent;

         boolean var2 = switch (var1.kind) {
            case DRAIN -> module().drain.enabled();
            case LAVA -> module().lava.enabled();
            default -> false;
         };
         boolean var3 = var1.opponent == null
            || var1.opponent == target
               && targetVisible
               && (
                  var1.kind == t.p.DRAIN
                     ? var1.pos.method_19770(track.position().method_1031(0.0, 0.5, 0.0)) <= 5.0
                     : new class_238(var1.pos).method_1014(1.2).method_994(target.method_5829())
               );
         boolean var4 = target != null && module().breakShields.enabled() && inventory.has(r.m.AXE) && g.autonomousNeedsTap(var0, player, target);
         boolean var5 = var1.kind == t.p.DRAIN ? a.source(var0, var1.pos) : a.replaceable(var0, var1.pos, var1.kind == t.p.LAVA);
         class_243 var6 = player.method_33571();
         class_3965 var7 = a.clip(var0, var6, var1.aim.method_1019(var1.aim.method_1020(var6).method_1029().method_1021(0.02)), var1.kind == t.p.DRAIN);
         if (var2
            && tick < utilityUntil
            && var3
            && !var4
            && var5
            && inventory.has(var1.role)
            && !REJECTED.containsKey(var1.pos)
            && a.reach(var0, player.method_33571(), var1.aim)
            && var7.method_17783() == class_240.field_1332
            && var7.method_17777().equals(var1.hit.method_17777())
            && var7.method_17780() == var1.hit.method_17780()) {
            action = var1;
            return true;
         } else {
            if (var1.kind == t.p.DRAIN && tick >= utilityUntil) {
               REJECTED.put(var1.pos, tick + 24);
            }

            cancelUtility();
            return false;
         }
      }
   }

   private static class_1309 selectTarget(class_310 var0) {
      double var1 = module().range.get();
      class_1309 var3 = level.method_8390(class_1309.class, player.method_5829().method_1014(var1), var1x -> validTarget(var0, var1x))
         .stream()
         .min(Comparator.comparingDouble(var0x -> f.targetScore(player.method_5858(var0x), var0x == target)))
         .orElse(null);
      targetVisible = var3 != null;
      if (var3 != null) {
         lastSeenTarget = var3;
         lastSeenPosition = var3.method_73189();
         lastSeenAt = tick;
         return var3;
      } else if (lastSeenTarget != null && lastSeenPosition != null && tick - lastSeenAt <= 80 && eligibleTarget(lastSeenTarget)) {
         return lastSeenTarget;
      } else {
         lastSeenTarget = null;
         lastSeenPosition = null;
         return null;
      }
   }

   private static boolean validTarget(class_310 var0, class_1309 var1) {
      return eligibleTarget(var1) && dev.uwuclient.packages.duels.oa.p.visible(var0, player, player.method_33571(), var1.method_5829());
   }

   private static boolean eligibleTarget(class_1309 var0) {
      return dev.uwuclient.packages.duels.oa.p.fightable(player, var0, true, false)
         && !dev.uwuclient.packages.duels.oa.p.friendly(player, var0, module().friends.enabled())
         && player.method_5858(var0) <= class_3532.method_33723(module().range.get());
   }

   public static void beforeKeys(class_310 var0) {
      if (qo.DEV && trace && player != null && running) {
         qo.LOGGER
            .info(
               "[UHC-TRACE] tick={} pitch={} yaw={} kind={} slot={} charge={} aim={} waypoint={} pending={}",
               new Object[]{
                  player.field_6012,
                  player.method_36455(),
                  player.method_36454(),
                  action == null ? "NONE" : action.kind,
                  player.method_31548().method_67532(),
                  player.method_7261(0.0F),
                  action == null ? null : action.aim,
                  waypoint,
                  pending != null
               }
            );
      }

      if (running
         && module().enabled()
         && var0.field_1724 == player
         && ready(var0)
         && !manual(var0)
         && tick >= pauseUntil
         && lastExecuted != player.field_6012
         && !dev.uwuclient.packages.duels.oa.r.attackedThisTick(player)
         && !dev.uwuclient.packages.duels.oa.x.clickedThisTick(player)) {
         lastExecuted = player.field_6012;
         if (useRole == r.m.BOW && action != null && action.kind == t.p.SHOOT) {
            shoot(var0);
         } else if (pending == null && tick >= swapUntil && useRole == null && !player.method_6115()) {
            inventory = new r(player, module().inventory.enabled());
            if (equipping && action == null) {
               r.m var8 = player.method_6032() <= 8.0F && module().totem.enabled() && inventory.has(r.m.TOTEM) ? r.m.TOTEM : r.m.SHIELD;
               swap(var0, inventory.slot(var8), 40);
            } else {
               t.i var1 = action;
               if (var1 != null && var1.role == r.m.DIG) {
                  inventory.chooseDigTool(level.method_8320(var1.pos));
               }

               if (var1 != null) {
                  if (var1.kind != t.p.WEB
                     || tick - lastAction >= module().delay.intValue() - 1
                        && !(player.method_5828(1.0F).method_1026(var1.aim.method_1020(player.method_33571()).method_1029()) < 0.97)) {
                     if (prepare(var0, var1.role)) {
                        if (var1.opponent == null || validTarget(var0, var1.opponent)) {
                           if (var1.kind == t.p.BREAK_SHIELD) {
                              float var11 = player.method_7261(0.0F);
                              if (g.autonomousTap(var0, player, var1.opponent, module().friends.enabled())) {
                                 shieldTaps++;
                                 attacks++;
                                 lastAction = tick;
                                 if (qo.DEV) {
                                    qo.LOGGER
                                       .info(
                                          "[UHC-TAP] target={} charge={} tick={}",
                                          new Object[]{var1.opponent.method_5477().getString(), var11, player.field_6012}
                                       );
                                 }
                              }
                           } else if (var1.kind == t.p.ATTACK) {
                              if (!jumpForHit
                                 && var1.opponent != null
                                 && tick - selectedAt >= 2
                                 && player.method_76729(var1.opponent.method_5829(), 0.0)
                                 && dev.uwuclient.packages.duels.oa.r.ticksToCount(
                                       player, var1.opponent, true, true, module().crits.enabled() && player.field_6235 < 6
                                    )
                                    == 0
                                 && dev.uwuclient.packages.duels.oa.j.pick(
                                       player, player.method_36454(), player.method_36455(), var1.opponent, player.method_76693().method_76739(player)
                                    )
                                    != null
                                 && dev.uwuclient.packages.duels.oa.j.sentHits(player, var1.opponent)) {
                                 float var10 = player.method_7261(0.5F);
                                 boolean var14 = !player.method_24828() && player.field_6017 > 0.0 && !player.method_5624() && !player.method_5799();
                                 var0.field_1761.method_2918(player, var1.opponent);
                                 player.method_6104(class_1268.field_5808);
                                 attacks++;
                                 lastAction = tick;
                                 consecutiveCrits = var14 ? consecutiveCrits + 1 : 0;
                                 track.attacked(tick);
                                 if (qo.DEV && trace) {
                                    qo.LOGGER
                                       .info(
                                          "[UHC-HIT] tick={} charge={} slot={} ground={} falling={}",
                                          new Object[]{player.field_6012, var10, player.method_31548().method_67532(), player.method_24828(), var14}
                                       );
                                 }
                              }
                           } else if (digging(var1.kind) || tick - lastAction >= module().delay.intValue()) {
                              if (var1.kind == t.p.SHOOT) {
                                 shoot(var0);
                              } else if (var1.kind == t.p.HEAL || var1.kind == t.p.FOOD || var1.kind == t.p.SHIELD) {
                                 class_1268 var9 = hand(var1.role);
                                 if (!player.method_7357().method_7904(player.method_5998(var9))) {
                                    class_1792 var13 = player.method_5998(var9).method_7909();
                                    int var15 = inventory.heads();
                                    float var5 = player.method_6032();
                                    float var6 = player.method_6067();
                                    boolean var7 = player.method_6059(class_1294.field_5924);
                                    var0.field_1761.method_2919(player, var9);
                                    if (player.method_6115()) {
                                       useRole = var1.role;
                                       useHand = var9;
                                       useItem = var13;
                                       useUntil = tick + (var1.kind == t.p.SHIELD ? 8 : 80);
                                       if (var1.kind == t.p.HEAL) {
                                          healUntil = tick + 60;
                                       }

                                       if (var1.role == r.m.HEAD) {
                                          headUses++;
                                       }

                                       if (var1.kind != t.p.SHIELD) {
                                          meals++;
                                       }
                                    } else if (var1.role == r.m.HEAD) {
                                       headAttempt = new t.x(var15, var5, var6, var7, tick + Math.max(12, answerTicks()));
                                       healUntil = headAttempt.until;
                                    }

                                    lastAction = tick;
                                 }
                              } else if (var1.hit != null && var1.pos != null) {
                                 class_3965 var2 = a.aligned(var0, var1.hit, var1.kind == t.p.DRAIN);
                                 if (var2 != null) {
                                    if (digging(var1.kind)) {
                                       if ((var1.kind != t.p.MINE || level.method_8320(var1.pos).method_27852(class_2246.field_10343))
                                          && (var1.kind == t.p.MINE || !cleared(var1.pos) && a.diggable(var0, var1.pos, var1.role == r.m.PICKAXE))) {
                                          if (!wasMining || !var1.pos.equals(miningPos)) {
                                             miningSince = tick;
                                             miningBudget = f.miningBudget(level.method_8320(var1.pos).method_26165(player, level, var1.pos));
                                          }

                                          wasMining = true;
                                          miningPos = var1.pos;
                                          if (var0.field_1761.method_2902(var1.pos, var2.method_17780())) {
                                             player.method_6104(class_1268.field_5808);
                                             if (cleared(var1.pos)) {
                                                await(var0, var1);
                                             }
                                          }
                                       }
                                    } else if (!REJECTED.containsKey(var1.pos)) {
                                       if (var1.kind != t.p.DRAIN
                                          || a.source(var0, var1.pos)
                                             && (
                                                var1.opponent == null
                                                   || !a.alliesIn(var0, new class_238(var1.pos).method_1014(0.2), module().friends.enabled())
                                             )) {
                                          if (var1.kind == t.p.DRAIN
                                             || var2.method_17777().method_10093(var2.method_17780()).equals(var1.pos)
                                                && a.replaceable(var0, var1.pos, var1.kind == t.p.WATER || var1.kind == t.p.LAVA)) {
                                             if (var1.kind == t.p.WEB) {
                                                a.b var3 = trap(var0, 0);
                                                if (var3 == null
                                                   || !var3.destination().equals(var1.pos)
                                                   || a.entityInRay(var0, player.method_33571(), var2.method_17784())) {
                                                   return;
                                                }
                                             }

                                             if (var1.kind == t.p.PILLAR) {
                                                if (a.pillar(var0, var1.pos) == null || a.entityInRay(var0, player.method_33571(), var2.method_17784())) {
                                                   return;
                                                }

                                                if (player.method_24828()) {
                                                   jumpForBlock = tick - lastJump >= 10;
                                                   return;
                                                }

                                                if (player.method_23318() < var1.pos.method_10264() + 1.01 || tick - lastJump > 9) {
                                                   return;
                                                }
                                             }

                                             if (var1.kind != t.p.LAVA
                                                || level.method_8316(var1.pos).method_15769()
                                                   && !(var1.pos.method_19770(player.method_73189()) <= 9.0)
                                                   && !a.alliesIn(var0, new class_238(var1.pos).method_1014(4.0), module().friends.enabled())) {
                                                class_1268 var12 = hand(var1.role);
                                                if (!player.method_7357().method_7904(player.method_5998(var12))) {
                                                   class_1269 var4 = var1.kind != t.p.WEB && var1.kind != t.p.PILLAR
                                                      ? var0.field_1761.method_2919(player, var12)
                                                      : var0.field_1761.method_2896(player, var12, var2);
                                                   lastAction = tick;
                                                   if (var4.method_23665()) {
                                                      player.method_6104(var12);
                                                      await(var0, var1);
                                                      if (var1.kind == t.p.WATER && plannedWaterGoal != null) {
                                                         waterEscapeGoal = plannedWaterGoal;
                                                      }

                                                      if (var1.kind == t.p.WEB) {
                                                         webUntil = tick + 12;
                                                      }

                                                      if (var1.kind == t.p.PILLAR) {
                                                         pillarBase = null;
                                                      }
                                                   } else {
                                                      REJECTED.put(var1.pos, tick + 30);
                                                      cancelUtility();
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
                     }
                  }
               }
            }
         }
      }
   }

   private static void await(class_310 var0, t.i var1) {
      if (utilityIntent == var1) {
         utilityIntent = null;
      }

      pending = new t.h(var1, ((M1454)level).uwuclient$predictions().method_41942(), tick + answerTicks());
   }

   private static void finishPending(class_310 var0) {
      if (pending != null) {
         if (answered >= pending.sequence || tick >= pending.until) {
            t.i var1;
            boolean var10000;
            label91: {
               label90: {
                  var1 = pending.action;
                  if (answered >= pending.sequence) {
                     switch (var1.kind) {
                        case PILLAR:
                           if (a.inert(var0, var1.pos)) {
                              break label90;
                           }
                           break;
                        case WATER:
                           if (a.source(var0, var1.pos)) {
                              break label90;
                           }
                           break;
                        case DRAIN:
                           if (!a.source(var0, var1.pos) && inventory.has(r.m.WATER)) {
                              break label90;
                           }
                           break;
                        case WEB:
                           if (level.method_8320(var1.pos).method_27852(class_2246.field_10343)) {
                              break label90;
                           }
                           break;
                        case LAVA:
                           if (level.method_8316(var1.pos).method_15767(class_3486.field_15518)) {
                              break label90;
                           }
                           break;
                        case MINE:
                           if (!level.method_8320(var1.pos).method_27852(class_2246.field_10343)) {
                              break label90;
                           }
                           break;
                        case DIG_ESCAPE:
                        case DIG_SUPPORT:
                        case DESCEND:
                           if (cleared(var1.pos)) {
                              break label90;
                           }
                     }
                  }

                  var10000 = false;
                  break label91;
               }

               var10000 = true;
            }

            boolean var2 = var10000;
            if (var2) {
               if (var1.kind == t.p.WATER) {
                  rescues++;
                  rescueSource = var1.pos;
                  rescueAt = tick;
                  waterUntil = tick + 12;
               } else if (var1.kind == t.p.DRAIN) {
                  drains++;
                  if (var1.pos.equals(rescueSource)) {
                     rescueSource = null;
                  }

                  waterUntil = tick + 6;
               } else if (var1.kind == t.p.WEB || var1.kind == t.p.LAVA) {
                  placements++;
                  if (var1.kind == t.p.WEB) {
                     webUntil = tick + 40;
                  }
               } else if (var1.kind == t.p.MINE) {
                  mined++;
               } else if (var1.kind == t.p.DIG_ESCAPE) {
                  escapeDigs++;
                  route = null;
               } else if (var1.kind == t.p.PILLAR) {
                  pillarTop = var1.pos;
                  pillarCount++;
                  route = null;
                  pillarUntil = tick + 4;
               } else if (var1.kind == t.p.DESCEND) {
                  pillarTop = --pillarCount > 0 ? var1.pos.method_10074() : null;
                  route = null;
                  pillarUntil = tick + 20;
               } else if (var1.kind == t.p.DIG_SUPPORT) {
                  route = null;
               }
            } else {
               REJECTED.put(var1.pos, tick + 40);
               if (var1.kind == t.p.WATER) {
                  waterUntil = tick + 40;
               }
            }

            pending = null;
         }
      }
   }

   private static boolean prepare(class_310 var0, r.m var1) {
      int var2 = inventory.slot(var1);
      if (var2 < 0) {
         return false;
      } else if (var2 != 40) {
         if (var2 >= 9) {
            swap(var0, var2, inventory.stagingSlot());
            return false;
         } else if (player.method_31548().method_67532() != var2) {
            player.method_31548().method_61496(var2);
            chosen = var2;
            selectedAt = tick;
            return false;
         } else {
            return true;
         }
      } else {
         return var1 != r.m.SWORD && var1 != r.m.AXE && var1 != r.m.CUTTER;
      }
   }

   private static class_1268 hand(r.m var0) {
      return inventory.slot(var0) == 40 ? class_1268.field_5810 : class_1268.field_5808;
   }

   private static void swap(class_310 var0, int var1, int var2) {
      if (module().inventory.enabled() && var1 >= 0 && var1 != var2 && tick >= swapUntil && dev.uwuclient.packages.duels.oa.x.ready(var0, player)) {
         class_243 var3 = player.method_18798();
         if (f.stationary(player.method_24828(), var3.field_1352, var3.field_1351, var3.field_1350)) {
            var0.field_1761.method_2906(player.field_7498.field_7763, var1 < 9 ? 36 + var1 : var1, var2, class_1713.field_7791, player);
            dev.uwuclient.packages.duels.oa.x.clicked(player);
            swapUntil = tick + answerTicks();
            swaps++;
         }
      }
   }

   private static void chooseMovement(class_310 var0, boolean var1) {
      if (module().movement.enabled() && (target != null || cornered)) {
         j var2 = new j(var0);
         if (player.method_24828() && !player.method_5799() && module().escape.enabled()) {
            waypoint = var2.stepOut();
            if (waypoint != null) {
               steppingOut = true;
               exit = null;
               route = null;
               cornerUntil = 0;
               status = "Stepping clear of a new block";
               return;
            }
         }

         boolean var3 = module().dig.enabled() && useRole == null && !var1 && (action == null || action.kind == t.p.ATTACK || action.kind == t.p.BREAK_SHIELD);
         if (exit == null || !var3 || !followExit(var0)) {
            if (player.method_5799()) {
               waypoint = a.swimExit(var0, targetVisible ? target : null, waterEscapeGoal);
               swimming = waypoint != null;
               if (swimming) {
                  status = "Swimming out of danger";
                  AIM.look(waypoint.method_1031(0.0, player.method_5751(), 0.0), ROUTE_AIM);
               } else if (cornered && var3) {
                  openExit(var0);
               }
            } else if (!player.method_24828()) {
               waypoint = airborneWaypoint;
               if (waypoint != null) {
                  lookAlongRoute();
               }
            } else if (pillarTop == null
               || var1
               || !targetVisible
               || cornered
               || !(track.position().field_1351 > player.method_23318() + 0.5)
               || !(track.position().method_1020(player.method_73189()).method_37268() < 13.0)) {
               class_243 var4 = target == null
                  ? player.method_73189().method_1019(player.method_5828(1.0F).method_18805(8.0, 0.0, 8.0))
                  : (targetVisible ? track.position() : lastSeenPosition);
               k.g var5 = j.cell(player.method_73189());
               boolean var6 = k.corridor(var2, var5);
               if (var6 || cornered && stuckTicks == 0 && k.exits(var2, var5) >= 6 && a.blockedSides(var0) < 2) {
                  cornerUntil = 0;
                  cornered = false;
                  route = null;
               }

               if (!cornered && !var1 && (var6 || stuckTicks < 5) && targetVisible && Math.abs(var4.field_1351 - player.method_23318()) < 2.0) {
                  class_243 var7 = var4.method_1020(player.method_73189()).method_18805(1.0, 0.0, 1.0);
                  if (var6) {
                     var7 = var2.standable(var5.offset(1, 0, 0)) ? var7.method_18805(1.0, 0.0, 0.0) : var7.method_18805(0.0, 0.0, 1.0);
                  }

                  double var8 = var7.method_1033();
                  double var10 = var8 - k.spacing(module().aggression.get());
                  if (Math.abs(var10) < 0.38 && var8 > 0.0) {
                     route = null;
                     if (!var6 && action != null && action.kind == t.p.ATTACK) {
                        strafe(var0, var2, var7.method_1029());
                     }

                     return;
                  }

                  class_243 var12 = player.method_73189().method_1019(var7.method_1029().method_1021(Math.clamp(var10, -1.6, 4.5)));
                  if (var8 > 0.01 && var2.sweep(player.method_73189(), var12)) {
                     waypoint = var12;
                     route = null;
                     return;
                  }

                  if (var6 && var10 <= 0.0) {
                     return;
                  }
               }

               if (route == null
                  || routeRetreat != var1
                  || tick - routeAt >= 10
                  || routeTarget == null
                  || routeTarget.method_1025(var4) > 3.0
                  || route.next() != null && route.next().equals(var5)) {
                  int var13 = k.exits(var2, var5);
                  if (module().escape.enabled() && !var6 && (var13 <= 3 && k.corner(var2, var5) || stuckTicks >= 12)) {
                     cornerUntil = tick + 8;
                  }

                  cornered = module().escape.enabled() && tick < cornerUntil;
                  route = k.find(var2, var5, var4.field_1352, var4.field_1350, var1, cornered, module().aggression.get());
                  routeAt = tick;
                  routeTarget = var4;
                  routeRetreat = var1;
               }

               k.g var14 = k.lookAhead(route, var5, var1x -> var2.sweep(player.method_73189(), j.position(var1x)));
               if (var14 != null) {
                  waypoint = j.position(var14);
               } else if (route.next() != null) {
                  route = null;
               }

               if (cornered && waypoint != null) {
                  status = "Escaping corner";
                  lookAlongRoute();
               }

               if (cornered
                  && waypoint == null
                  && module().water.enabled()
                  && module().waterTunnel.enabled()
                  && inventory.has(r.m.WATER)
                  && useRole == null
                  && (action == null || action.kind == t.p.ATTACK || action.kind == t.p.BREAK_SHIELD)) {
                  a.x var15 = a.lowWaterPassage(var0);
                  if (var15 != null && !REJECTED.containsKey(var15.water().destination())) {
                     action = place(t.p.WATER, r.m.WATER, var15.water());
                     plannedWaterGoal = var15.exit();
                     equipping = inventory.slot(r.m.WATER) >= 9 && inventory.slot(r.m.WATER) != 40;
                     player.method_5728(false);
                     turn(action.aim);
                     status = "Flooding a low escape passage";
                     return;
                  }
               }

               if (cornered && waypoint == null && var3) {
                  openExit(var0);
               }
            }
         }
      }
   }

   private static void strafe(class_310 var0, j var1, class_243 var2) {
      int var3 = dev.uwuclient.packages.duels.oa.r.ticksToCount(player, target, true, true, false);
      if (var3 >= 4 && player.field_6235 <= 5 && a.blockedSides(var0) <= 0) {
         if (tick >= strafeUntil) {
            strafeSide = -strafeSide;
            strafeUntil = tick + Math.clamp((long)var3, 7, 14);
         }

         class_243 var4 = new class_243(-var2.field_1350, 0.0, var2.field_1352).method_1021(strafeSide);
         class_243 var5 = player.method_73189().method_1019(var4.method_1021(0.85));
         if (var1.sweep(player.method_73189(), var5)) {
            waypoint = var5;
         }
      }
   }

   private static void openExit(class_310 var0) {
      exit = a.digEscape(var0, targetVisible ? target : null, REJECTED.keySet(), inventory.has(r.m.PICKAXE));
      if (exit != null) {
         followExit(var0);
      }
   }

   private static boolean followExit(class_310 var0) {
      if (exit.safe(var0, REJECTED.keySet(), inventory.has(r.m.PICKAXE))
         && !(player.method_73189().method_1025(exit.goal()) < 0.25)
         && !(player.method_73189().method_1025(exit.start().method_61082()) > 14.0)
         && stuckTicks < 18) {
         class_2338 var1 = exit.next(var0);
         if (var1 != null) {
            if (digAction(var0, var1, t.p.DIG_ESCAPE)) {
               return true;
            } else {
               exit = null;
               return false;
            }
         } else {
            if (player.method_5799()) {
               waypoint = a.swimExit(var0, null, exit.goal());
               swimming = waypoint != null;
            } else if (new j(var0).sweep(player.method_73189(), exit.goal())) {
               waypoint = exit.goal();
            }

            if (waypoint == null) {
               exit = null;
               return false;
            } else {
               status = "Leaving the box";
               lookAlongRoute();
               return true;
            }
         }
      } else {
         exit = null;
         route = null;
         return false;
      }
   }

   private static boolean digAction(class_310 var0, class_2338 var1, t.p var2) {
      class_3965 var3 = a.blockAim(var0, var1, false);
      if (var3 == null) {
         return false;
      } else {
         r.m var4 = level.method_8320(var1).method_27852(class_2246.field_10540) ? r.m.PICKAXE : r.m.DIG;
         if (var4 == r.m.DIG) {
            inventory.chooseDigTool(level.method_8320(var1));
         }

         if (!inventory.has(var4)) {
            return false;
         } else {
            action = new t.i(var2, var4, var1, var3, var3.method_17784(), null);
            equipping = inventory.slot(var4) >= 9;
            player.method_5728(false);
            turn(action.aim);
            status = var2 == t.p.DIG_ESCAPE ? "Mining a corner exit" : (var2 == t.p.DESCEND ? "Stepping down" : "Mining the top of the tower");
            return true;
         }
      }
   }

   public static class_10185 input(class_10185 var0) {
      class_310 var1 = class_310.method_1551();
      if (!controlling() || !ready(var1) || manual(var1)) {
         return var0;
      } else if (equipping || tick < swapUntil || pending != null) {
         return class_10185.field_54098;
      } else if (!module().movement.enabled()) {
         return var0;
      } else if (!player.method_5869() || player.method_5669() >= 80 || swimming || action != null && digging(action.kind)) {
         if ((jumpForHit || jumpForBlock) && player.method_24828()) {
            if (jumpForHit) {
               lastCritJump = tick;
            }

            lastJump = tick;
            airborneWaypoint = null;
            return new class_10185(false, false, false, false, true, false, false);
         } else if (waypoint == null) {
            return class_10185.field_54098;
         } else {
            class_243 var2 = waypoint.method_1020(player.method_73189());
            double var3 = Math.toRadians(player.method_36454());
            double var5 = -Math.sin(var3) * var2.field_1352 + Math.cos(var3) * var2.field_1350;
            double var7 = Math.cos(var3) * var2.field_1352 + Math.sin(var3) * var2.field_1350;
            s.m var9 = HELD.update(tick, var5, var7, Math.max(0.13, var2.method_37267() * 0.38));
            boolean var10 = var9.forward();
            boolean var11 = var9.back();
            boolean var12 = var9.left();
            boolean var13 = var9.right();
            class_243 var14 = new class_243(
                  -Math.sin(var3) * (var10 ? 1 : (var11 ? -1 : 0)) + Math.cos(var3) * (var12 ? 1 : (var13 ? -1 : 0)),
                  0.0,
                  Math.cos(var3) * (var10 ? 1 : (var11 ? -1 : 0)) + Math.sin(var3) * (var12 ? 1 : (var13 ? -1 : 0))
               )
               .method_1029()
               .method_1021(0.5);
            if (swimming) {
               if (waterEscapeGoal != null && player.method_5869() && !player.method_5681() && player.field_5976) {
                  class_243 var19 = player.method_5828(1.0F).method_18805(-0.2, 0.0, -0.2);
                  if (level.method_8587(player, player.method_5829().method_997(var19))) {
                     return new class_10185(false, true, false, false, false, false, false);
                  }
               }

               return new class_10185(var10, var11, var12, var13, player.method_5669() < 120, false, var10 && player.method_5869());
            } else {
               j var15 = new j(var1);
               if (steppingOut) {
                  return var15.safeStepOut(var14) ? new class_10185(var10, var11, var12, var13, false, false, false) : class_10185.field_54098;
               } else if (!player.method_24828() && airborneWaypoint != null) {
                  return var15.clear(player.method_73189().method_1019(var14.method_1021(0.5)), false)
                     ? new class_10185(var10, var11, var12, var13, false, false, false)
                     : class_10185.field_54098;
               } else {
                  boolean var16 = waypoint.field_1351 > player.method_23318() + 0.4;
                  if (var16) {
                     if (player.method_24828() && tick - lastJump >= 10 && var15.sweep(player.method_73189(), waypoint)) {
                        lastJump = tick;
                        airborneWaypoint = waypoint;
                        return new class_10185(var10, var11, var12, var13, true, false, false);
                     } else {
                        return class_10185.field_54098;
                     }
                  } else if (waypoint.field_1351 < player.method_23318() - 0.4) {
                     class_243 var20 = waypoint.method_1020(player.method_73189()).method_18805(1.0, 0.0, 1.0).method_1029();
                     if (!(var20.method_1026(var14.method_1029()) < 0.9)
                        && var15.sweep(player.method_73189(), waypoint)
                        && var15.clear(player.method_73189().method_1019(var14.method_1021(0.5)), false)) {
                        airborneWaypoint = waypoint;
                        return new class_10185(var10, var11, var12, var13, false, false, false);
                     } else {
                        return class_10185.field_54098;
                     }
                  } else {
                     class_243 var17 = player.method_73189().method_1019(var14).method_1019(player.method_18798().method_18805(3.0, 0.0, 3.0));
                     if (!var15.sweep(player.method_73189(), var17)) {
                        route = null;
                        return class_10185.field_54098;
                     } else {
                        boolean var18 = module().aggression.get() >= 0.7
                           && var10
                           && !var12
                           && !var13
                           && !cornered
                           && !retreating
                           && target != null
                           && player.method_5858(target) > 30.0
                           && player.method_7344().method_7586() > 6;
                        return new class_10185(var10, var11, var12, var13, false, false, var18);
                     }
                  }
               }
            }
         }
      } else {
         return new class_10185(false, false, false, false, true, false, false);
      }
   }

   private static void turn(class_243 var0) {
      if (var0 != null) {
         AIM.look(var0, action == null || action.kind != t.p.ATTACK && action.kind != t.p.BREAK_SHIELD && action.kind != t.p.SHIELD ? UTILITY_AIM : target);
      }
   }

   private static void lookAlongRoute() {
      if (waypoint != null) {
         if (!targetVisible
            || target == null
            || action == null
            || action.kind != t.p.ATTACK && action.kind != t.p.BREAK_SHIELD
            || !(player.method_5858(target) < 25.0) && (route != null || cornered)) {
            class_243 var0 = waypoint.method_1020(player.method_73189()).method_18805(1.0, 0.0, 1.0);
            if (!(var0.method_37268() < 0.12)) {
               var0 = var0.method_1029();
               if (headingAt != tick) {
                  routeHeading = routeHeading != null && tick - headingAt <= 2 && routeHeading.method_1026(var0) > 0.25
                     ? routeHeading.method_35590(var0, 0.35).method_1029()
                     : var0;
                  headingAt = tick;
               }

               AIM.heading(routeHeading, ROUTE_AIM);
            }
         }
      }
   }

   private static boolean headAvailable() {
      return module().heads.enabled() && inventory.has(r.m.HEAD) && headAttempt == null && tick >= headRetryUntil;
   }

   private static r.m healingRole() {
      return dev.uwuclient.packages.duels.eg.x.preferHead(
            headAvailable(), inventory.has(r.m.HEAL), player.method_6032(), target == null ? 100.0 : player.method_5739(target)
         )
         ? r.m.HEAD
         : r.m.HEAL;
   }

   private static void finishHead() {
      if (headAttempt != null) {
         boolean var0 = inventory.heads() < headAttempt.count
            || player.method_6032() > headAttempt.health
            || player.method_6067() > headAttempt.absorption
            || !headAttempt.regeneration && player.method_6059(class_1294.field_5924);
         if (var0) {
            headUses++;
            meals++;
            healUntil = tick + 60;
            headAttempt = null;
         } else if (tick >= headAttempt.until) {
            headRetryUntil = tick + 100;
            headAttempt = null;
         }
      }
   }

   private static boolean ready(class_310 var0) {
      return player != null
         && var0.field_1724 == player
         && var0.field_1687 == level
         && level != null
         && var0.field_1761 != null
         && dev.uwuclient.packages.duels.oa.p.playing(var0)
         && !c.conflicts()
         && player.method_5805()
         && !player.method_7325()
         && !player.method_68878()
         && !player.method_5765()
         && !player.method_6128()
         && !player.method_3144()
         && var0.method_1560() == player
         && !y.FREECAM.blocksBots()
         && !B0.m40()
         && player.field_7512 == player.field_7498
         && player.field_7498.method_34255().method_7960();
   }

   private static boolean manual(class_310 var0) {
      return var0.field_1690.field_1886.method_1434()
         || var0.field_1690.field_1904.method_1434()
         || ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0
         || ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() > 0;
   }

   private static int latency() {
      class_640 var0 = player.field_3944.method_2871(player.method_5667());
      return var0 == null ? 0 : var0.method_2959();
   }

   private static int answerTicks() {
      return f.answerTicks(latency());
   }

   public static void onAnswer(class_638 var0, int var1) {
      if (var0 == level) {
         answered = Math.max(answered, var1);
      }
   }

   public static void corrected() {
      if (module().enabled()) {
         if (qo.DEV && trace) {
            qo.LOGGER.info("[UHC-CORRECTION] tick={}", player == null ? -1 : player.field_6012);
         }

         pauseUntil = tick + 10;
         suspend();
      }
   }

   private static void releaseUse(class_310 var0) {
      if (useRole != null
         && var0.field_1724 == player
         && var0.field_1761 != null
         && player.method_6115()
         && player.method_6058() == useHand
         && player.method_6030().method_31574(useItem)) {
         var0.field_1761.method_2897(player);
      }

      useRole = null;
      useHand = null;
      useItem = null;
   }

   private static void restoreSlot() {
      if (player != null && class_310.method_1551().field_1724 == player && home >= 0 && chosen >= 0 && player.method_31548().method_67532() == chosen) {
         player.method_31548().method_61496(home);
      }

      chosen = -1;
      home = -1;
   }

   private static void suspend() {
      if (useRole == r.m.BOW) {
         cancelDraw(class_310.method_1551());
      } else {
         releaseUse(class_310.method_1551());
      }

      if (wasMining && class_310.method_1551().field_1761 != null) {
         class_310.method_1551().field_1761.method_2925();
      }

      wasMining = false;
      utilityIntent = null;
      track = null;
      rescueAttempt = null;
      pillarTop = null;
      pillarBase = null;
      consecutiveCrits = 0;
      pillarUntil = 0;
      rangedUntil = 0;
      cornerUntil = 0;
      pillarCount = 0;
      steppingOut = false;
      jumpForBlock = false;
      jumpForHit = false;
      equipping = false;
      running = false;
      action = null;
      waypoint = null;
      target = null;
      status = "Paused";
      restoreSlot();
      AIM.reset();
      route = null;
      waypoint = null;
      swimming = false;
      cornered = false;
      lastPosition = null;
      stuckTicks = 0;
      routeHeading = null;
      airborneWaypoint = null;
      exit = null;
      headingAt = 0;
      strafeUntil = 0;
   }

   public static void stop() {
      suspend();
      lastSeenTarget = null;
      lastSeenPosition = null;
      shown = "";
   }

   private static void showStatus() {
      if (module().status.enabled() && (!shown.equals(status) || tick % 40 == 0)) {
         player.method_7353(class_2561.method_43470("UHC Bot · " + status), true);
         shown = status;
      }
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.startsWith("trace;")) {
            trace = Boolean.parseBoolean(var0.substring(6));
         } else {
            if (player != null && var0.equals("route")) {
               qo.LOGGER
                  .info(
                     "[UHC-ROUTE] pos={} waypoint={} input={} sent={} velocity={} ground={} jumpTick={} next={}",
                     new Object[]{
                        player.method_73189(),
                        waypoint,
                        player.field_3913.field_54155,
                        player.method_71091(),
                        player.method_18798(),
                        player.method_24828(),
                        lastJump,
                        route == null ? null : route.next()
                     }
                  );
            }

            qo.LOGGER
               .info(
                  "[UHC-QA] status={} controlling={} target={} attacks={} placed={} rescues={} drains={} swaps={} meals={} mined={} pending={} shieldTaps={} heads={} escapeDigs={} corner={} stuck={} route={}",
                  new Object[]{
                     status,
                     controlling(),
                     target == null ? "none" : target.method_5477().getString(),
                     attacks,
                     placements,
                     rescues,
                     drains,
                     swaps,
                     meals,
                     mined,
                     pending != null,
                     shieldTaps,
                     headUses,
                     escapeDigs,
                     cornered,
                     stuckTicks,
                     route == null ? 0 : route.route().size()
                  }
               );
         }
      }
   }

private record h(t.i action, int sequence, int until) {
}

   private record i(t.p kind, r.m role, class_2338 pos, class_3965 hit, class_243 aim, class_1309 opponent) {
}

   private static enum p {
      ATTACK,
      BREAK_SHIELD,
      SHOOT,
      PILLAR,
      WATER,
      DRAIN,
      WEB,
      LAVA,
      MINE,
      DIG_ESCAPE,
      DIG_SUPPORT,
      DESCEND,
      HEAL,
      FOOD,
      SHIELD;

}

   private record x(int count, float health, float absorption, boolean regeneration, int until) {
}
}
