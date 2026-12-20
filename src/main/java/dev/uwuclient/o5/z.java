package dev.uwuclient.o5;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.h.h;
import dev.uwuclient.h.u;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1600;
import dev.uwuclient.o.d;
import java.util.Locale;
import net.minecraft.class_12392;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1496;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9284;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class z {
   private static final double AIM_HIGH = 0.8;
   private static final double AIM_MIDDLE = 0.5;
   private static final double PASS_HEIGHT = 6.0;
   private static final double TURN_ROOM = 7.0;
   private static final double ROCKET_SPEED = 1.65;
   private static final int CHARGE_MARGIN = 3;
   private static final int PULL_UP_COVER = 5;
   private static final float RUN_STEEP = 16.0F;
   private static final double STAB_SPEED = 18.0;
   private static final double RUNNING = 0.12;
   private static final int PASS_TICKS = 160;
   private static final int ROCKET_GAP = 8;
   private static final int MAX_ROCKETS = 5;
   private static final double RIDE_ROOM = 9.0;
   private static final float SPIRAL = 7.0F;
   private static final int PHASE_TICKS = 400;
   private static z.r phase = z.r.IDLE;
   private static z.w ride;
   private static int phaseTicks;
   private static int strikeTicks;
   private static int clock;
   private static l track;
   private static class_638 level;
   private static boolean requested;
   private static int cooldown;
   private static int returnSlot = -1;
   private static int startChest;
   private static boolean session;
   private static boolean aborted;
   private static int passStart;
   private static int takeoffTries;
   private static int approach;
   private static double extraRoom;
   private static class_243 outward;
   private static j.c route;
   private static class_243 routeAt;
   private static class_1309 hidden;
   private static int hiddenUntil;
   private static float escapePitch = j.STRAIGHT.pitch();
   private static float escapeTurn;
   private static float escapeYaw;
   private static boolean escapeSteered;
   private static boolean escapeRocket;
   private static int firstContact = -1;
   private static j.g passEscape;
   private static class_243 home;
   private static int standTicks;
   private static double fall;
   private static double lastY;
   private static boolean lastYKnown;
   private static int rocketsUsed;
   private static int rocketTick = -100;
   private static boolean rocketSeen;
   private static int rocketFlight = 1;
   private static boolean chargeWanted;
   private static int chargeTick = -1;
   private static int releasedAt = -100;
   private static int contactAt = -1;
   private static int stabTick = -100;
   private static int stabs;
   private static p.j plan;
   private static double mountSpeed;
   private static double mountTop = 0.5;
   private static class_243 mountLast;
   private static int stuck;
   private static double speed;
   private static double expected;
   private static boolean lethal;
   private static float dealt;
   private static long dealtAt;
   private static double stabHealth = Double.NaN;
   private static int stabWatch = -100;
   private static boolean inReach;
   private static long stabbedAt;
   private static double rtt = 1.0;
   private static int pendingWear = -1;
   private static boolean pendingTakeOff;
   private static int pendingUse = -1;
   private static boolean pendingCharge;
   private static int pendingTicks;
   private static boolean devMannequins;
   private static boolean devTrace;
   private static boolean devLoop = true;
   private static int devStabs;
   private static int devStrikes;
   private static int devPasses;
   private static String devLast = "";

   private z() {
   }

   public static boolean driving() {
      return phase != z.r.IDLE;
   }

   public static class_1309 target() {
      l var0 = track;
      return phase != z.r.IDLE && var0 != null && y.SPEAR_LANCE.enabled() ? var0.entity() : null;
   }

   static z.b card() {
      float var0 = System.nanoTime() - dealtAt < 2200000000L ? dealt : 0.0F;
      return new z.b(phase.label, ride, speed, expected, lethal, stabs, var0);
   }

   static boolean active() {
      return phase != z.r.IDLE || System.nanoTime() - dealtAt < 2200000000L;
   }

   static z.o sight(class_746 var0) {
      boolean var1 = phase == z.r.RUN || phase == z.r.RIDE_RUN || phase == z.r.TURN || phase == z.r.RIDE_TURN;
      float var2 = 0.0F;
      if (var0.method_6115() && n.spear(var0.method_6030())) {
         int var3 = Math.max(1, n.delay(var0.method_6030()));
         var2 = Math.min(1.0F, (float)var0.method_6048() / var3);
      }

      return new z.o(var1, var2, inReach && var2 >= 1.0F, stabbedAt);
   }

   public static void onKey(int var0) {
      e var1 = y.SPEAR_LANCE;
      if (var1.enabled() && var1.strikeKey.matches(var0)) {
         requested = true;
      }
   }

   public static void stabbed() {
      if (phase != z.r.IDLE) {
         stabTick = clock;
         stabs++;
         devStabs++;
         stabbedAt = System.nanoTime();
         l var0 = track;
         if (var0 != null) {
            stabHealth = n.left(var0.entity());
            stabWatch = clock;
         }

         devLast = String.format(Locale.ROOT, "stab %d expected %.1f at %.1f m/s", stabs, expected, speed);
      }
   }

   public static void tick(class_310 var0) {
      u.beginTick();
      class_746 var1 = var0.field_1724;
      B2.m38(var1);
      e var2 = y.SPEAR_LANCE;
      if (var1 != null && var0.field_1687 != null) {
         clock = var1.field_6012;
         if (var0.field_1687 != level) {
            hardStop();
            level = var0.field_1687;
            lastYKnown = false;
            rtt = 1.0;
         }

         if (!var2.enabled()) {
            requested = false;
            if (phase != z.r.IDLE || B2.m39() && !y.MACE_BOT.enabled()) {
               hardStop();
            }
         } else if ((var0.field_1755 == null && !B2.m39() || B2.m40(var0, var1))
            && var0.method_18506() == null
            && !var0.method_1493()
            && var1.field_7512 == var1.field_7498
            && var1.field_7498.method_34255().method_7960()) {
            if (var1.method_5805() && !var1.method_7325() && !B0.m41() && !var1.method_31549().field_7479) {
               l var3 = track;
               if (var3 != null) {
                  var3.update(var0.field_1687, clock);
               }

               if (B2.m39()) {
                  swallowHands(var0);
                  B2.m13(false, false, false, false, false, false);
                  if (!B2.m41(var0, var1)) {
                     B2.m42(var0);
                     if (phase != z.r.IDLE) {
                        abort(var0, var1, "Inventory action unavailable");
                     }
                  }
               } else {
                  if (phase != z.r.IDLE) {
                     swallowHands(var0);
                  }

                  watchMount(var1);
                  if (requested) {
                     requested = false;
                     if (phase == z.r.IDLE) {
                        begin(var0, var1, var2, false);
                     } else if (phase != z.r.LAND && phase != z.r.FINISH) {
                        abort(var0, var1, "Broken off");
                     } else {
                        aborted = true;
                     }
                  }

                  if (cooldown > 0) {
                     cooldown--;
                  }

                  if (phase == z.r.IDLE
                     && var2.automatic()
                     && cooldown == 0
                     && B2.m1(var0)
                     && !var1.method_6115()
                     && (var1.method_24828() || var1.method_6128() || riding(var1))) {
                     begin(var0, var1, var2, true);
                  }

                  if (phase != z.r.IDLE) {
                     if (pendingWear == -1 && !pendingTakeOff && pendingUse == -1 && !pendingCharge) {
                        pendingTicks = 0;
                        phaseTicks++;
                        strikeTicks++;
                        reach(var1);
                        run(var0, var1, var2);
                        if (u.waitingForInventory() || B2.m43() || pendingWear != -1 || pendingTakeOff) {
                           B2.m13(false, false, false, false, false, false);
                        }

                        holdCharge(var0, var1);
                        if (phase != z.r.IDLE && !B2.m43()) {
                           B2.m30(var0);
                           if (phaseTicks > 400 && phase != z.r.LAND) {
                              abort(var0, var1, "Took too long");
                           }
                        }
                     } else {
                        B2.m13(false, false, false, false, false, false);
                        if (++pendingTicks > 10) {
                           clearPending();
                           abort(var0, var1, "Inventory action unavailable");
                        }

                        holdCharge(var0, var1);
                        B2.m30(var0);
                     }
                  }
               }
            } else {
               requested = false;
               if (phase != z.r.IDLE || B2.m39()) {
                  hardStop();
               }
            }
         } else {
            hardStop();
         }
      } else {
         hardStop();
         level = null;
      }
   }

   public static void attackTick(class_310 var0) {
      if (!B2.m43()) {
         class_746 var1 = var0.field_1724;
         if (var1 == null || var0.field_1761 == null) {
            clearPending();
         } else if (phase == z.r.IDLE) {
            clearPending();
            keepTotem(var0, var1);
         } else if (var0.field_1755 != null
            || var0.method_18506() != null
            || var1.field_7512 != var1.field_7498
            || !var1.field_7498.method_34255().method_7960()) {
            hardStop();
         } else if (pendingWear != -1) {
            if (u.wear(var0, var1, pendingWear)) {
               pendingWear = -1;
            }
         } else if (!pendingTakeOff) {
            if (!B2.m2(var1) && releasedAt != clock) {
               if (pendingCharge) {
                  if (charge(var0, var1)) {
                     pendingCharge = false;
                  }
               } else if (pendingUse != -1) {
                  if (use(var0, var1, pendingUse)) {
                     clearPending();
                  }
               } else {
                  clearPending();
                  keepTotem(var0, var1);
               }
            }
         } else {
            if (!u.wearingElytra(var1) || u.takeOffChest(var0, var1)) {
               pendingTakeOff = false;
            }
         }
      }
   }

   public static void endTick(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 == null) {
         lastYKnown = false;
      } else {
         double var2 = var1.method_23318();
         double var4 = lastYKnown ? var2 - lastY : 0.0;
         lastY = var2;
         lastYKnown = true;
         if (!var1.method_24828()
            && !var1.method_5799()
            && !var1.method_5771()
            && !var1.method_6101()
            && !var1.method_6059(class_1294.field_5906)
            && !var1.method_6059(class_1294.field_5902)
            && !var1.method_31549().field_7479
            && !var1.method_5765()) {
            if (var4 < 0.0) {
               fall -= var4;
            }

            if (var1.method_18798().field_1351 > -0.5) {
               fall = Math.min(fall, 1.0);
            }
         } else {
            fall = 0.0;
         }

         watchDamage();
         trace(var1);
      }
   }

   private static void keepTotem(class_310 var0, class_746 var1) {
      e var2 = y.SPEAR_LANCE;
      if (var2.enabled() && var2.totem.enabled() && !var1.method_6115() && !B2.m2(var1)) {
         u.totemToOffhand(var0, var1);
      }
   }

   private static void clearPending() {
      pendingWear = -1;
      pendingTakeOff = false;
      pendingUse = -1;
      pendingCharge = false;
      pendingTicks = 0;
   }

   private static void swallowHands(class_310 var0) {
      class_304[] var1 = new class_304[]{
         var0.field_1690.field_1886, var0.field_1690.field_1904, var0.field_1690.field_1831, var0.field_1690.field_1869, var0.field_1690.field_1871
      };

      for (class_304 var5 : var1) {
         while (var5.method_1436()) {
         }
      }

      for (class_304 var9 : var0.field_1690.field_1852) {
         while (var9.method_1436()) {
         }
      }

      var0.field_1690.field_1886.method_23481(false);
      var0.field_1690.field_1904.method_23481(false);
   }

   private static void holdCharge(class_310 var0, class_746 var1) {
      boolean var2 = var1.method_6115() && n.spear(var1.method_6030());
      if (chargeWanted && !var2 && chargeTick >= 0 && clock - chargeTick > 1) {
         chargeWanted = false;
         chargeTick = -1;
      }

      boolean var3 = chargeWanted && var2;
      if (!var3 && var2 && phase != z.r.IDLE) {
         releasedAt = clock;
         chargeTick = -1;
      }

      var0.field_1690.field_1904.method_23481(var3);
   }

   private static void letGo() {
      chargeWanted = false;
      pendingCharge = false;
   }

   private static boolean charge(class_310 var0, class_746 var1) {
      if (var1.method_6115()) {
         return n.spear(var1.method_6030());
      } else {
         int var2 = spearSlot(var1);
         if (var2 == -1) {
            abort(var0, var1, "No spear with you");
            return true;
         } else {
            var2 = u.toHand(var0, var1, var2, returnSlot);
            if (var2 == -1) {
               return false;
            } else {
               if (var2 == 40) {
                  int var3 = freeHand(var1);
                  if (var3 == -1) {
                     abort(var0, var1, "No hand free for the spear");
                     return true;
                  }

                  u.select(var1, var3);
               } else {
                  u.select(var1, var2);
               }

               boolean var5 = u.use(var0, var1, u.hand(var1, var2));
               if (var5 && var1.method_6115()) {
                  chargeWanted = true;
                  chargeTick = clock;
                  if (devTrace) {
                     qo.LOGGER
                        .info(
                           "LANCE CHARGE {} delay {} plan {}",
                           new Object[]{var1.method_6030().method_7909(), n.delay(var1.method_6030()), plan == null ? "-" : plan.contact()}
                        );
                  }
               }

               return true;
            }
         }
      }
   }

   private static int spearSlot(class_746 var0) {
      e var1 = y.SPEAR_LANCE;
      l var2 = track;
      boolean var3 = var1.inventory.enabled();
      if (var1.bestSpear.enabled() && var2 != null) {
         double var4 = ride == z.w.MOUNT ? Math.max(4.0, mountTop * 20.0) : 33.0;
         class_1661 var6 = var0.method_31548();
         int var7 = -1;
         double var8 = Double.NEGATIVE_INFINITY;
         int var10 = var3 ? 36 : 9;

         for (int var11 = 0; var11 < var10; var11++) {
            class_1799 var12 = var6.method_5438(var11);
            if (n.spear(var12) && !var0.method_7357().method_7904(var12)) {
               double var13 = n.score(var0, var12, var2.entity(), var4) + (var11 == var6.method_67532() ? 0.25 : 0.0);
               if (var13 > var8) {
                  var8 = var13;
                  var7 = var11;
               }
            }
         }

         return var7 == -1 && n.spear(var0.method_6079()) ? 40 : var7;
      } else {
         return u.find(var0, n::spear, var3);
      }
   }

   private static class_1799 spear(class_746 var0) {
      return var0.method_6115() && n.spear(var0.method_6030()) ? var0.method_6030() : u.item(var0, spearSlot(var0));
   }

   private static int freeHand(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      int var2 = var1.method_67532();
      if (passive(var1.method_5438(var2))) {
         return var2;
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            if (passive(var1.method_5438(var3))) {
               return var3;
            }
         }

         return -1;
      }
   }

   private static boolean passive(class_1799 var0) {
      return var0.method_7960() || B2.m28(var0) && !n.spear(var0) && !var0.method_57826(class_9334.field_53964) && !var0.method_31574(class_1802.field_8547);
   }

   private static void begin(class_310 var0, class_746 var1, e var2, boolean var3) {
      if (!var1.method_6115() && !var1.method_3144() && var0.field_1761 != null && !var0.field_1761.method_2923()) {
         boolean var4 = var2.mounts.enabled() && riding(var1);
         class_1309 var5 = pick(var0, var1, var2, var4);
         if (var5 == null) {
            if (!var3) {
               notify("No target in range");
            }
         } else if (u.find(var1, n::spear, var2.inventory.enabled()) == -1) {
            if (!var3) {
               notify("No spear with you");
            }
         } else {
            z.w var6 = choose(var0, var1, var2, var4, !var3);
            if (var6 != null) {
               returnSlot = var1.method_31548().method_67532();
               home = var1.method_24828() ? var1.method_73189() : var5.method_73189();
               standTicks = 0;
               class_1799 var7 = u.chest(var1);
               startChest = var7.method_7960() ? 0 : (u.elytra(var7) ? 1 : 2);
               session = true;
               aborted = false;
               stabs = 0;
               approach = 0;
               extraRoom = 0.0;
               devStrikes++;
               B2.m31(var1, var2.camera);
               attack(var0, var1, var5, var6);
            }
         }
      }
   }

   private static void attack(class_310 var0, class_746 var1, class_1309 var2, z.w var3) {
      ride = var3;
      track = new l(var2);
      track.update(var0.field_1687, clock);
      passStart = clock;
      rocketsUsed = 0;
      takeoffTries = 0;
      outward = null;
      route = null;
      routeAt = null;
      plan = null;
      firstContact = -1;
      contactAt = -1;
      expected = 0.0;
      lethal = false;
      devPasses++;
      if (var3 == z.w.MOUNT) {
         enter(z.r.RIDE_TURN);
      } else {
         if (var1.method_6128()) {
            enter(z.r.CLIMB);
         } else if (u.wearingElytra(var1) && !var1.method_24828() && var1.method_18798().field_1351 < 0.0) {
            enter(z.r.TAKEOFF);
         } else {
            enter(z.r.EQUIP);
            equip(var0, var1, y.SPEAR_LANCE, track);
         }
      }
   }

   private static boolean riding(class_746 var0) {
      class_1297 var1 = var0.method_5854();
      return var1 instanceof class_1496 && var1.method_5642() == var0;
   }

   private static class_1309 pick(class_310 var0, class_746 var1, e var2, boolean var3) {
      double var4 = var2.range.get();
      class_243 var6 = var1.method_33571();
      class_1309 var7 = null;
      double var8 = Double.MAX_VALUE;

      for (class_1297 var11 : var0.field_1687.method_8333(var1, var1.method_5829().method_1014(var4 + 2.0), var0x -> var0x instanceof class_1309)) {
         class_1309 var12 = (class_1309)var11;
         if (var12 != var1.method_5854()
            && (var12 != hidden || clock >= hiddenUntil)
            && B2.m3(var1, var12, var2.players.enabled(), var2.mobs.enabled(), devMannequins)
            && !B2.m4(var12, var2.friends.enabled())) {
            class_238 var13 = var12.method_5829();
            double var14 = Math.sqrt(var13.method_49271(var6));
            if (!(var14 > var4) && !(var14 >= var8)) {
               boolean var16 = B2.m29(var0, var1, var6, var13);
               if (var3 ? var16 && !(Math.abs(var12.method_23318() - var1.method_5854().method_23318()) > 4.0) : var16 || openSky(var0, var12)) {
                  var8 = var14;
                  var7 = var12;
               }
            }
         }
      }

      return var7;
   }

   private static boolean openSky(class_310 var0, class_1309 var1) {
      class_2338 var2 = class_2338.method_49637(var1.method_23317(), var1.method_5829().field_1325, var1.method_23321());
      return var0.field_1687.method_8624(class_2903.field_13197, var2.method_10263(), var2.method_10260()) <= var2.method_10264() + 1;
   }

   private static boolean stillThere(class_746 var0, e var1, l var2) {
      class_1309 var3 = var2.entity();
      boolean var4 = alive(var2)
         && B2.m3(var0, var3, var1.players.enabled(), var1.mobs.enabled(), devMannequins)
         && !B2.m4(var3, var1.friends.enabled())
         && Math.sqrt(var3.method_5829().method_49271(var0.method_33571())) <= Math.max(var1.range.get() * 2.0, var1.range.get() + 48.0);
      if (!var4 && devTrace) {
         qo.LOGGER
            .info(
               "LANCE LOST alive {} removed {} health {} fightable {} spared {} distance {} target {} tracked {} self {}",
               new Object[]{
                  alive(var2),
                  var3.method_31481(),
                  var3.method_6032(),
                  B2.m3(var0, var3, var1.players.enabled(), var1.mobs.enabled(), devMannequins),
                  B2.m4(var3, var1.friends.enabled()),
                  Math.sqrt(var3.method_5829().method_49271(var0.method_33571())),
                  var3.method_73189(),
                  var2.position(),
                  var0.method_73189()
               }
            );
      }

      return var4;
   }

   private static boolean next(class_310 var0, class_746 var1, e var2) {
      l var3 = track;
      if (session && !aborted && devLoop && var2.enabled()) {
         boolean var4 = ride == z.w.MOUNT;
         boolean var5 = var3 != null && stillThere(var1, var2, var3) && (var3.entity() != hidden || clock >= hiddenUntil);
         class_1309 var6 = var5 ? var3.entity() : pick(var0, var1, var2, var4);
         if (var6 == null) {
            return false;
         } else {
            if (var3 == null || var6 != var3.entity()) {
               track = new l(var6);
               track.update(var0.field_1687, clock);
               approach = 0;
               extraRoom = 0.0;
               devLast = "new target";
            }

            passStart = clock;
            rocketsUsed = 0;
            outward = null;
            route = null;
            routeAt = null;
            plan = null;
            firstContact = -1;
            contactAt = -1;
            passEscape = null;
            devPasses++;
            return true;
         }
      } else {
         return false;
      }
   }

   private static z.w choose(class_310 var0, class_746 var1, e var2, boolean var3, boolean var4) {
      if (var3) {
         return z.w.MOUNT;
      } else {
         boolean var5 = var2.inventory.enabled();
         boolean var6 = u.wearingElytra(var1) || u.find(var1, u::elytra, var5) != -1;
         boolean var7 = u.find(var1, u::rocket, var5) != -1;
         boolean var8 = var1.method_6128() || clearAbove(var0, var1, 8.0);
         if (var6 && var7 && var8 && !var1.method_5799() && !var1.method_5765()) {
            return z.w.ELYTRA;
         } else {
            if (var4) {
               notify(var1.method_5765() ? "Can't charge on this mount" : (!var6 ? "No elytra or mount" : (!var7 ? "No rockets" : "No room to fly")));
            }

            return null;
         }
      }
   }

   private static boolean clearAbove(class_310 var0, class_746 var1, double var2) {
      class_243 var4 = var1.method_33571();
      return var0.field_1687
            .method_17742(new class_3959(var4, var4.method_1031(0.0, var2, 0.0), class_3960.field_17558, class_242.field_1348, var1))
            .method_17783()
         == class_240.field_1333;
   }

   private static void enter(z.r var0) {
      phase = var0;
      phaseTicks = 0;
   }

   private static void run(class_310 var0, class_746 var1, e var2) {
      l var3 = track;
      if (var3 == null) {
         hardStop();
      } else {
         switch (phase) {
            case EQUIP:
               equip(var0, var1, var2, var3);
               break;
            case TAKEOFF:
               takeOff(var0, var1, var3);
               break;
            case CLIMB:
               climb(var0, var1, var2, var3);
               break;
            case OUTBOUND:
               outbound(var0, var1, var2, var3);
               break;
            case TURN:
               turn(var0, var1, var2, var3);
               break;
            case RUN:
               pass(var0, var1, var2, var3);
               break;
            case BREAK:
               pullUp(var0, var1, var2, var3);
               break;
            case RIDE_OUT:
               rideOut(var0, var1, var2, var3);
               break;
            case RIDE_TURN:
               rideTurn(var0, var1, var2, var3);
               break;
            case RIDE_RUN:
               ridePass(var0, var1, var2, var3);
               break;
            case LAND:
               land(var0, var1, var2);
               break;
            case FINISH:
               finish(var0, var1, var2);
         }
      }
   }

   private static void equip(class_310 var0, class_746 var1, e var2, l var3) {
      B2.m16(yawTo(var1.method_73189(), var3.position()), -50.0F);
      B2.m13(false, false, false, false, false, false);
      if (!u.wearingElytra(var1)) {
         int var5 = u.find(var1, u::elytra, var2.inventory.enabled());
         if (var5 == -1) {
            abort(var0, var1, "No elytra");
         } else {
            pendingWear = var5;
         }
      } else if (u.find(var1, u::rocket, var2.inventory.enabled()) == -1) {
         abort(var0, var1, "No rockets");
      } else {
         int var4 = spearSlot(var1);
         if (var4 >= 9 && var4 != 40) {
            u.toHand(var0, var1, var4, returnSlot);
         } else if (!B2.m2(var1)) {
            enter(z.r.TAKEOFF);
            takeOff(var0, var1, var3);
         }
      }
   }

   private static void takeOff(class_310 var0, class_746 var1, l var2) {
      B2.m16(yawTo(var1.method_73189(), var2.position()), -55.0F);
      if (var1.method_6128()) {
         B2.m13(false, false, false, false, false, false);
         enter(z.r.CLIMB);
         climb(var0, var1, y.SPEAR_LANCE, var2);
      } else {
         double var3 = dev.uwuclient.h.p.floor(var0.field_1687, var1.method_73189(), var1);
         boolean var5 = var1.method_24828() || var1.method_23318() - var3 < 0.1 && var1.method_18798().field_1351 <= 0.0;
         boolean var6;
         if (var5) {
            var6 = true;
         } else if (var1.method_18798().field_1351 > 0.2 && B2.m44()) {
            var6 = false;
         } else {
            var6 = !B2.m44();
         }

         B2.m13(false, false, false, false, var6, false);
         if (phaseTicks > 14) {
            if (++takeoffTries < 3 && !aborted) {
               enter(z.r.EQUIP);
            } else {
               abort(var0, var1, "Could not take off");
            }
         }
      }
   }

   private static void climb(class_310 var0, class_746 var1, e var2, l var3) {
      if (!stillThere(var1, var2, var3)) {
         goOn(var0, var1, var2, "Target gone");
      } else if (!var1.method_6128()) {
         if (var1.method_24828() && ++takeoffTries < 3 && !aborted) {
            rocketTick = -100;
            enter(z.r.EQUIP);
         } else {
            landed(var0, var1, var2);
         }
      } else if (!blocked(var0, var1)) {
         B2.m13(false, false, false, false, false, false);
         boolean var4 = rocketWatch(var0, var1);
         if (!var4 && !rockets(var1, var2)) {
            landSafely(var0, var1, "Out of rockets");
         } else {
            j.c var5 = route(var0, var1, var2, var3);
            if (var5 == null) {
               unreachable(var0, var1, var2, var3);
            } else {
               class_243 var6 = var5.start(aimPoint(var3));
               class_243 var7 = var6.method_1020(var1.method_73189());
               double var8 = Math.max(var6.field_1351, j.clearHeight(var0.field_1687, var1.method_73189(), var7, 10.0)) - var1.method_23318();
               B2.m16(yawTo(var1.method_73189(), var6), var8 > 3.0 ? -50.0F : holdHeight(var8, var1.method_18798().field_1351));
               if (!var4 && var8 > 3.0 && rocketDue(var0, var1)) {
                  fireRocket(var1, var2, false);
               }

               if (var8 <= 3.0 || phaseTicks > 60) {
                  enter(z.r.OUTBOUND);
               }
            }
         }
      }
   }

   private static void outbound(class_310 var0, class_746 var1, e var2, l var3) {
      if (!stillThere(var1, var2, var3)) {
         goOn(var0, var1, var2, "Target gone");
      } else if (!var1.method_6128()) {
         landed(var0, var1, var2);
      } else if (!blocked(var0, var1)) {
         B2.m13(false, false, false, false, false, false);
         boolean var4 = rocketWatch(var0, var1);
         if (!var4 && !rockets(var1, var2)) {
            landSafely(var0, var1, "Out of rockets");
         } else {
            j.c var5 = route(var0, var1, var2, var3);
            if (var5 == null) {
               unreachable(var0, var1, var2, var3);
            } else {
               class_243 var6 = aimPoint(var3);
               class_243 var7 = var5.start(var6);
               class_243 var8 = var7.method_1020(var1.method_73189());
               class_243 var9 = var1.method_18798();
               double var10 = Math.max(var7.field_1351, j.clearHeight(var0.field_1687, var1.method_73189(), var8, 14.0)) - var1.method_23318();
               float var12 = wallAhead(var0, var1) ? -35.0F : holdHeight(var10, var9.field_1351);
               B2.m16(yawTo(var1.method_73189(), var7), var12);
               if (!var4 && (var9.method_1033() < 0.9 || var10 > 3.0 && var9.field_1351 < -0.2) && rocketDue(var0, var1)) {
                  fireRocket(var1, var2, false);
               }

               class_243 var13 = var1.method_73189().method_1020(var6);
               double var14 = var13.field_1352 * var5.out().field_1352 + var13.field_1350 * var5.out().field_1350;
               if (var14 >= var5.length() - 7.0 || horizontal(var1.method_73189(), var7) < 7.0 || phaseTicks > 100) {
                  enter(z.r.TURN);
               }
            }
         }
      }
   }

   private static void turn(class_310 var0, class_746 var1, e var2, l var3) {
      if (!stillThere(var1, var2, var3)) {
         goOn(var0, var1, var2, "Target gone");
      } else if (!var1.method_6128()) {
         landed(var0, var1, var2);
      } else if (!blocked(var0, var1)) {
         B2.m13(false, false, false, false, false, false);
         boolean var4 = rocketWatch(var0, var1);
         if (!var4 && !rockets(var1, var2)) {
            landSafely(var0, var1, "Out of rockets");
         } else {
            class_243 var5 = var1.method_33571();
            class_243 var6 = p.intercept(var3, var5, 1.65, latency(var0, var1), aimHeight(var3));
            class_243 var7 = var1.method_18798();
            double var8 = Math.max(passHeight(var3), j.clearHeight(var0.field_1687, var1.method_73189(), var7, 8.0)) - var1.method_23318();
            B2.m16(p.yawTo(var5, var6), wallAhead(var0, var1) ? -35.0F : holdHeight(var8, var7.field_1351));
            B2.m15(true);
            if (!var4 && rocketDue(var0, var1) && rocketsUsed < 5) {
               fireRocket(var1, var2, false);
            }

            float var10 = (float)(class_3532.method_15349(var7.field_1350, var7.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
            boolean var11 = Math.abs(class_3532.method_15393(var10 - p.yawTo(var5, var6))) < 25.0F && B2.m19(var1) < 20.0F;
            if (var11 || phaseTicks > 40) {
               B2.m15(false);
               float var12 = p.pitchTo(var5, var6);
               class_243 var13 = var5.method_1020(var6);
               double var14 = 1.65 + Math.max(0.0, var3.motion().method_1026(new class_243(var13.field_1352, 0.0, var13.field_1350).method_1029()));
               double var16 = var14 * (n.delay(spear(var1)) + 3 + 3) + 5.0;
               if (horizontal(var5, var6) < var16 || var12 > 16.0F || var12 < -16.0F) {
                  extraRoom = Math.min(16.0, extraRoom + 5.0);
                  route = null;
                  devLast = "round again: " + (var12 > 16.0F ? "too steep" : (var12 < -16.0F ? "too low" : "too near"));
                  enter(z.r.OUTBOUND);
                  return;
               }

               contactAt = -1;
               firstContact = -1;
               plan = null;
               passEscape = null;
               enter(z.r.RUN);
            }
         }
      }
   }

   private static void pass(class_310 var0, class_746 var1, e var2, l var3) {
      if (!stillThere(var1, var2, var3)) {
         letGo();
         goOn(var0, var1, var2, "Target gone");
      } else if (!var1.method_6128()) {
         letGo();
         landed(var0, var1, var2);
      } else {
         B2.m13(false, false, false, false, false, false);
         boolean var4 = rocketWatch(var0, var1);
         int var5 = latency(var0, var1);
         class_1799 var6 = spear(var1);
         class_12392 var7 = n.range(var6);
         int var8 = var4 ? rocketLeft(var0, var1) : (rocketTick >= 0 && !rocketSeen && clock - rocketTick <= var5 + 3 ? rocketLife() : 0);
         boolean var9 = chargeWanted || var1.method_6115();
         boolean var10 = rockets(var1, var2);
         boolean var11 = var10 && rocketsUsed < 5;
         int var12 = !var9 && var11 ? Math.max(var8, rocketLife()) : var8;
         int var13 = !var9 && var11 ? 2 : 0;
         j.g var14 = passEscape;
         j.g var15 = var14 != null ? var14 : escape();
         p.d var16 = late(var0, var1);
         p.j var17 = p.elytra(var0.field_1687, var1, var3, var7, var5, var12, aimHeight(var3), var15, var13, var15.steered() && var10, var16);
         if (!var17.safe() && var17.contact() >= 0 && var17.blockedAt() > var17.contact()) {
            for (j.g var21 : j.ESCAPES) {
               if (!var21.equals(var15)) {
                  p.j var22 = p.elytra(var0.field_1687, var1, var3, var7, var5, var12, aimHeight(var3), var21, var13, var21.steered() && var10, var16);
                  if (var22.safe() && var22.contact() >= 0) {
                     var17 = var22;
                     passEscape = var21;
                     break;
                  }
               }
            }
         }

         plan = var17;
         class_243 var29 = var1.method_33571();
         float var30 = p.pitchTo(var29, var17.aim());
         int var31 = var17.contact();
         int var32 = n.delay(var6);
         int var33 = var32 + 3;
         int var23 = chargeTick < 0 ? -var33 : clock - chargeTick - var32;
         if (firstContact < 0 && var9 && var23 >= 0) {
            class_243 var24 = h.direction(var1.method_36454(), var1.method_36455());
            double var25 = var1.method_73189().method_1020(var1.method_61411()).method_1026(var24);
            if (var25 > 0.0 && n.reaches(var29, var24, var25, var7, var3.box(var5))) {
               firstContact = clock;
            }
         }

         if (firstContact < 0 || clock <= firstContact) {
            B2.m16(p.yawTo(var29, var17.aim()), var30);
         }

         B2.m15(phaseTicks <= 6);
         contactAt = var31 >= 1 ? clock + var31 - 1 : -1;
         if (var31 >= 0 && var31 <= 2) {
            B2.m45(var1);
         }

         if (firstContact < 0 || clock <= firstContact) {
            forecast(var1, var6, var3, var17, var9 ? var23 + Math.max(0, var31) : 3);
         }

         if (devTrace) {
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "LANCE PASS contact %d at %d yours %.1f theirs %.1f safe %s blocked %d boost %d charging %s charged %d need %d angle %.1f target v%.2f",
                     var31,
                     contactAt,
                     var17.yours(),
                     var17.theirs(),
                     var17.safe(),
                     var17.blockedAt(),
                     var8,
                     var9,
                     var23,
                     var33,
                     var30,
                     var3.speed()
                  )
               );
         }

         boolean var34 = stabTick >= passStart && chargeTick >= 0 && stabTick >= chargeTick;
         boolean var35 = firstContact >= 0 && clock >= firstContact + 2;
         if (!var9 || !var34 && !var35) {
            int var26 = var31 < 0 ? (var9 ? 5 : 14) : var31 + var16.line() + (var9 ? 0 : 10);
            if (!var17.safe() && var17.blockedAt() <= var26) {
               approach++;
               route = null;
               breakOff(var1, "Line blocked");
            } else if (var9 && !var17.safe() && var31 >= 3 && var31 <= 6) {
               approach++;
               route = null;
               breakOff(var1, "No way out");
            } else if (var9) {
               if (!passed(var1, var3, var5) && phaseTicks <= 160) {
                  if (var31 >= 0 && var31 <= 3 && var17.yours() < 18.0 && var17.yours() - var17.theirs() < 18.0) {
                     breakOff(var1, "Too slow");
                  } else if (chargeTick < 0 || var23 < n.damageWindow(var6) - 3 && (var31 < var33 + 2 || var23 + var31 < n.damageWindow(var6) - 3)) {
                     if (var31 < 0 && !var4 && var10 && var1.method_18798().method_1033() < 1.1 && clock - chargeTick > var33) {
                        letGo();
                        devLast = "chase";
                     }
                  } else {
                     letGo();
                     firstContact = -1;
                     devLast = "Refreshing charge";
                  }
               } else {
                  breakOff(var1, "Missed");
               }
            } else if (var30 > 20.0F) {
               extraRoom = Math.min(16.0, extraRoom + 4.0);
               breakOff(var1, "Too steep");
            } else if (var31 < 0) {
               if (!var4 && var1.method_18798().method_1033() < 1.2 && rocketDue(var0, var1) && rocketsUsed < 5) {
                  fireRocket(var1, var2, false);
               }

               if (passed(var1, var3, var5) || phaseTicks > 160) {
                  breakOff(var1, "Missed");
               }
            } else if (var31 < var33) {
               extraRoom = Math.min(16.0, extraRoom + 1.65 * (var33 - var31 + 2));
               breakOff(var1, "Too close");
            } else {
               boolean var27 = var8 >= var31 + 5;
               if (!var27 && var10 && rocketsUsed < 5 && var31 >= var33 + 1) {
                  boolean var28 = rocketDue(var0, var1);
                  if (var28 && rocketLife() >= var31 + 5) {
                     fireRocket(var1, var2, false);
                     return;
                  }

                  if (var31 > var33 + 4 || !var28 && var31 > var33 + 1) {
                     if (var28 && !var4 && var1.method_18798().method_1033() < 1.25) {
                        fireRocket(var1, var2, false);
                     }

                     return;
                  }
               }

               pendingCharge = true;
            }
         } else {
            breakOff(var1, var34 ? "Stabbed" : "Past it");
         }
      }
   }

   private static boolean rockets(class_746 var0, e var1) {
      return u.find(var0, u::rocket, var1.inventory.enabled()) != -1;
   }

   private static void breakOff(class_746 var0, String var1) {
      if (devTrace) {
         qo.LOGGER.info("LANCE BREAK {} contact {} armed {}", new Object[]{var1, plan == null ? -1 : plan.contact(), chargeTick < 0 ? -1 : clock - chargeTick});
      }

      letGo();
      devLast = var1;
      contactAt = -1;
      l var2 = track;
      j.g var3 = passEscape;
      j.g var4 = var2 != null && !(horizontal(var0.method_73189(), var2.position()) >= 14.0) ? (var3 != null ? var3 : escape()) : j.STRAIGHT;
      passEscape = null;
      escapePitch = var4.pitch();
      escapeTurn = var4.turn();
      escapeYaw = var0.method_36454() + var4.turn();
      escapeSteered = var4.steered();
      escapeRocket = false;
      firstContact = -1;
      B2.m16(escapeTurn == 0.0F ? heading(var0) : escapeYaw, escapePitch);
      B2.m15(true);
      enter(z.r.BREAK);
   }

   private static void pullUp(class_310 var0, class_746 var1, e var2, l var3) {
      if (!var1.method_6128()) {
         landed(var0, var1, var2);
      } else {
         B2.m13(false, false, false, false, false, false);
         boolean var4 = rocketWatch(var0, var1);
         class_243 var5 = var1.method_18798();
         B2.m16(escapeTurn == 0.0F ? heading(var1) : escapeYaw, escapePitch);
         B2.m15(true);
         double var6 = dev.uwuclient.h.p.floor(var0.field_1687, var1.method_73189(), var1);
         if (!escapeSteered || escapeRocket || var1.method_6115() || var4 && rocketLeft(var0, var1) >= 8) {
            if (!var4 && !var1.method_6115() && (var1.method_23318() - var6 < 8.0 || var5.method_1033() < 1.1) && rocketDue(var0, var1)) {
               fireRocket(var1, var2, true);
            }
         } else {
            escapeRocket = fireRocket(var1, var2, true);
         }

         boolean var8 = var5.field_1351 > 0.0 && var1.method_23318() > aimY(var3) + 2.0 || var1.method_23318() > aimY(var3) + 4.0;
         boolean var9 = var1.method_23318() > j.clearHeight(var0.field_1687, var1.method_73189(), var5, 10.0);
         if (phaseTicks >= 3 && var8 && var9 || phaseTicks > 30) {
            B2.m15(false);
            plan = null;
            if (!next(var0, var1, var2)) {
               landSafely(var0, var1, "Target gone");
               return;
            }

            outward = null;
            route = null;
            enter(z.r.OUTBOUND);
         }
      }
   }

   private static float heading(class_746 var0) {
      class_243 var1 = var0.method_18798();
      return var1.method_37268() > 1.0E-4
         ? (float)(class_3532.method_15349(var1.field_1350, var1.field_1352) * 180.0F / (float)Math.PI) - 90.0F
         : var0.method_36454();
   }

   private static float holdHeight(double var0, double var2) {
      return (float)class_3532.method_15350(-Math.toDegrees(Math.atan2(var0, 8.0)) + var2 * 30.0, -32.0, 30.0);
   }

   private static j.g escape() {
      j.c var0 = route;
      return var0 != null ? var0.escape() : j.STRAIGHT;
   }

   private static double passHeight(l var0) {
      j.c var1 = route;
      return aimY(var0) + (var1 != null ? var1.height() : 6.0);
   }

   private static j.c route(class_310 var0, class_746 var1, e var2, l var3) {
      class_243 var4 = var3.position();
      class_243 var5 = routeAt;
      if (route != null && var5 != null && horizontal(var5, var4) < 4.0 && Math.abs(var5.field_1351 - var4.field_1351) < 2.0) {
         return route;
      } else {
         j.c var6 = route;
         class_243 var7 = var6 != null ? var6.out() : preferred(var1, var2, var3);
         route = j.find(var0.field_1687, var1, aimPoint(var3), var7, runLength(var1), late(var0, var1));
         routeAt = var4;
         if (devTrace) {
            j.c var8 = route;
            qo.LOGGER
               .info(
                  var8 == null
                     ? "LANCE ROUTE none"
                     : String.format(
                        Locale.ROOT,
                        "LANCE ROUTE out %.2f/%.2f height %.1f length %.1f escape %.0f/%.0f reachable %s",
                        var8.out().field_1352,
                        var8.out().field_1350,
                        var8.height(),
                        var8.length(),
                        var8.escape().pitch(),
                        var8.escape().turn(),
                        var8.reachable()
                     )
               );
         }

         return route;
      }
   }

   private static void unreachable(class_310 var0, class_746 var1, e var2, l var3) {
      letGo();
      hidden = var3.entity();
      hiddenUntil = clock + 100;
      devLast = "out of reach";
      if (next(var0, var1, var2)) {
         route = null;
         enter(z.r.OUTBOUND);
      } else {
         landSafely(var0, var1, "Target out of reach");
      }
   }

   private static boolean wallAhead(class_310 var0, class_746 var1) {
      class_243 var2 = var1.method_18798().method_1021(5.0);
      class_238 var3 = var1.method_5829().method_1014(0.2).method_1012(var2.field_1352, Math.max(0.0, var2.field_1351), var2.field_1350);
      return !var0.field_1687.method_52569(var1, var3);
   }

   private static boolean passed(class_746 var0, l var1, int var2) {
      return t.passed(var0.method_33571(), var0.method_18798(), var1.box(0.0), var1.box(var2));
   }

   private static void forecast(class_746 var0, class_1799 var1, l var2, p.j var3, int var4) {
      if (var3.contact() < 0) {
         speed = var0.method_18798().method_1033() * 20.0;
         expected = 0.0;
         lethal = false;
      } else {
         speed = var3.yours();
         n.b var5 = n.stab(var0, var1, var2.entity(), var3.yours(), var3.theirs(), Math.max(0, var4));
         expected = var5.taken();
         lethal = var5.damage() && var5.taken() >= n.left(var2.entity());
      }
   }

   private static void reach(class_746 var0) {
      l var1 = track;
      if (var1 != null && var0.method_6115() && n.spear(var0.method_6030())) {
         class_243 var2 = h.direction(var0.method_36454(), var0.method_36455());
         class_243 var3 = var0.method_73189().method_1020(var0.method_61411());
         inReach = n.reaches(var0.method_33571(), var2, var3.method_1026(var2), n.range(var0.method_6030()), var1.entity().method_5829());
      } else {
         inReach = false;
      }
   }

   private static void rideOut(class_310 var0, class_746 var1, e var2, l var3) {
      if (!riding(var1)) {
         finish(var0, var1, var2);
      } else if (!stillThere(var1, var2, var3)) {
         if (!next(var0, var1, var2)) {
            finish(var0, var1, var2);
         }
      } else {
         class_243 var4 = outward(var1, var2, var3);
         if (stuck > 6) {
            outward = new class_243(-var4.field_1350, 0.0, var4.field_1352);
            stuck = 0;
            var4 = outward;
         }

         B2.m16(yawOf(var4), 5.0F);
         B2.m13(true, false, false, false, false, false);
         class_243 var5 = var1.method_73189().method_1020(var3.position());
         double var6 = var5.field_1352 * var4.field_1352 + var5.field_1350 * var4.field_1350;
         if (var6 >= rideDistance(var1) || phaseTicks > 160) {
            enter(z.r.RIDE_TURN);
         }
      }
   }

   private static void rideTurn(class_310 var0, class_746 var1, e var2, l var3) {
      if (!riding(var1)) {
         finish(var0, var1, var2);
      } else if (!stillThere(var1, var2, var3)) {
         if (!next(var0, var1, var2)) {
            finish(var0, var1, var2);
         }
      } else {
         class_243 var4 = var1.method_33571();
         class_243 var5 = p.intercept(var3, var4, Math.max(0.3, mountSpeed), latency(var0, var1), 0.5);
         B2.m16(p.yawTo(var4, var5), 5.0F);
         B2.m15(true);
         B2.m13(true, false, false, false, false, false);
         if (B2.m19(var1) < 12.0F || phaseTicks > 30) {
            B2.m15(false);
            double var6 = horizontal(var1.method_73189(), var3.position());
            if (var6 < rideDistance(var1) * 0.6) {
               outward = null;
               enter(z.r.RIDE_OUT);
            } else {
               plan = null;
               enter(z.r.RIDE_RUN);
            }
         }
      }
   }

   private static void ridePass(class_310 var0, class_746 var1, e var2, l var3) {
      if (!riding(var1)) {
         letGo();
         finish(var0, var1, var2);
      } else if (!stillThere(var1, var2, var3)) {
         letGo();
         if (!next(var0, var1, var2)) {
            finish(var0, var1, var2);
         }
      } else {
         B2.m13(true, false, false, false, false, false);
         int var4 = latency(var0, var1);
         class_1799 var5 = spear(var1);
         p.j var6 = p.mount(var0.field_1687, var1, var3, n.range(var5), var4, mountSpeed, mountTop, 0.5);
         plan = var6;
         class_243 var7 = var1.method_33571();
         B2.m16(p.yawTo(var7, var6.aim()), p.pitchTo(var7, var6.aim()));
         int var8 = var6.contact();
         if (var8 >= 0 && var8 <= 2) {
            B2.m45(var1);
         }

         int var9 = n.delay(var5);
         int var10 = var9 + 3;
         boolean var11 = chargeWanted || var1.method_6115();
         int var12 = chargeTick < 0 ? -var10 : clock - chargeTick - var9;
         forecast(var1, var5, var3, var6, var11 ? var12 + Math.max(0, var8) : 3);
         boolean var13 = stabTick >= passStart && chargeTick >= 0 && stabTick >= chargeTick;
         if ((!var13 || clock - stabTick < 1) && (!var11 || var8 >= 0 || !ridden(var1, var3)) && phaseTicks <= 160) {
            if (!var6.safe()) {
               letGo();
               outward = null;
               stuck = 7;
               enter(z.r.RIDE_OUT);
            } else {
               if (!var11 && var8 >= 0) {
                  if (var8 < var10) {
                     extraRoom = Math.min(10.0, extraRoom + mountSpeed * (var10 - var8 + 2));
                     outward = null;
                     enter(z.r.RIDE_OUT);
                  } else {
                     pendingCharge = true;
                  }
               } else if (var11 && chargeTick >= 0 && var12 >= n.damageWindow(var5) - 3) {
                  letGo();
                  devLast = "Refreshing charge";
               }
            }
         } else {
            letGo();
            devLast = var13 ? "Stabbed" : "Missed";
            if (!next(var0, var1, var2)) {
               finish(var0, var1, var2);
            } else {
               outward = null;
               enter(z.r.RIDE_OUT);
            }
         }
      }
   }

   private static boolean ridden(class_746 var0, l var1) {
      class_243 var2 = h.direction(var0.method_36454(), 0.0F);
      class_243 var3 = var1.position().method_1020(var0.method_73189());
      return var2.field_1352 * var3.field_1352 + var2.field_1350 * var3.field_1350 < 0.0;
   }

   private static void watchMount(class_746 var0) {
      class_1297 var1 = var0.method_5854();
      if (var1 == null) {
         mountLast = null;
         mountSpeed = 0.0;
         stuck = 0;
      } else {
         class_243 var2 = var1.method_73189();
         if (mountLast != null) {
            mountSpeed = Math.sqrt(
               class_3532.method_33723(var2.field_1352 - mountLast.field_1352) + class_3532.method_33723(var2.field_1350 - mountLast.field_1350)
            );
            mountTop = Math.max(mountTop * 0.999, mountSpeed);
         }

         mountLast = var2;
         stuck = var1.field_5976 ? stuck + 1 : 0;
      }
   }

   private static void landSafely(class_310 var0, class_746 var1, String var2) {
      letGo();
      B2.m15(false);
      devLast = "glide down: " + var2;
      if (!var2.equals("Target gone")) {
         notify(var2);
      }

      enter(z.r.LAND);
   }

   private static void land(class_310 var0, class_746 var1, e var2) {
      if (var1.method_24828() || var1.method_5799() || var1.method_6101()) {
         finish(var0, var1, var2);
      } else if (var1.method_6128()) {
         double var3 = dev.uwuclient.h.p.floor(var0.field_1687, var1.method_73189(), var1);
         class_243 var5 = home;
         if (var5 != null && horizontal(var1.method_73189(), var5) > 8.0) {
            var3 = Math.max(var3, var5.field_1351);
         }

         double var6 = var1.method_23318() - var3;
         double var8 = var1.method_18798().field_1351;
         B2.m13(false, false, false, false, false, false);
         boolean var10 = rocketWatch(var0, var1);
         if (!var10 && fall > 2.5 && var8 < -0.5) {
            if (u.find(var1, u::rocket, var2.inventory.enabled()) != -1) {
               B2.m16(B2.m46(), -60.0F);
               if (rocketDue(var0, var1) && B2.m17(var1) < 30.0F) {
                  fireRocket(var1, var2, true);
               }
            } else {
               B2.m16(B2.m46(), -25.0F);
            }
         } else if (var10) {
            boolean var14 = var6 < 8.0;
            B2.m16(B2.m46() + (var14 ? 0.0F : 14.0F), var14 ? -60.0F : 0.0F);
         } else {
            float var11;
            if (var6 <= 5.0) {
               var11 = var8 < -0.45 ? -22.0F : -12.0F;
            } else if (var6 <= 12.0) {
               var11 = var8 < -0.9 ? -6.0F : 14.0F;
            } else {
               var11 = var8 < -1.4 ? 10.0F : 32.0F;
            }

            float var12 = B2.m46() + (var6 > 4.0 ? 7.0F : 0.0F);
            if (var5 != null && horizontal(var1.method_73189(), var5) > 8.0) {
               var12 = yawTo(var1.method_73189(), var5);
            }

            class_243 var13 = var1.method_33571().method_1019(class_243.method_1030(0.0F, var1.method_36454()).method_1021(6.0));
            if (var0.field_1687.method_17742(new class_3959(var1.method_33571(), var13, class_3960.field_17558, class_242.field_1348, var1)).method_17783()
               != class_240.field_1333) {
               var12 += 35.0F;
            }

            B2.m16(var12, var11);
            if (phaseTicks > 600) {
               hardStop();
            }
         }
      } else {
         B2.m13(false, false, false, false, !B2.m44() && phaseTicks % 4 == 1, false);
         if (phaseTicks > 40) {
            enter(z.r.FINISH);
         }
      }
   }

   private static void landed(class_310 var0, class_746 var1, e var2) {
      letGo();
      if (!var1.method_24828() && !var1.method_5799()) {
         enter(z.r.LAND);
      } else {
         finish(var0, var1, var2);
      }
   }

   private static void goOn(class_310 var0, class_746 var1, e var2, String var3) {
      letGo();
      if (next(var0, var1, var2)) {
         enter(z.r.OUTBOUND);
      } else {
         landSafely(var0, var1, var3);
      }
   }

   private static void abort(class_310 var0, class_746 var1, String var2) {
      clearPending();
      letGo();
      aborted = true;
      notify(var2);
      devLast = "abort: " + var2;
      if (var1.method_6128()) {
         enter(z.r.LAND);
      } else {
         enter(z.r.FINISH);
         finish(var0, var1, y.SPEAR_LANCE);
      }
   }

   private static void finish(class_310 var0, class_746 var1, e var2) {
      if (phase != z.r.FINISH) {
         enter(z.r.FINISH);
      }

      letGo();
      B2.m13(false, false, false, false, false, false);
      if (!var1.method_6115()) {
         boolean var3 = var1.method_5799() || var1.method_5765() || var1.method_6101();
         if (!var3 && !var1.method_24828()) {
            standTicks = 0;
            if (!var1.method_6128() && (!u.wearingElytra(var1) || !(var1.method_18798().field_1351 < -0.3))) {
               if (phaseTicks >= 60) {
                  stopQuietly();
                  cooldown = 10;
               }
            } else {
               enter(z.r.LAND);
            }
         } else {
            if (!var3) {
               standTicks = var1.method_18798().method_37268() < 0.0025 ? standTicks + 1 : 0;
               if (standTicks < 3 && phaseTicks < 60) {
                  return;
               }
            }

            if (startChest == 2 && u.wearingElytra(var1) && var2.chestplate.enabled()) {
               int var4 = u.bestChestplate(var1);
               if (var4 != -1 && !u.wear(var0, var1, var4)) {
                  return;
               }
            }

            if (var2.restore.enabled() && returnSlot >= 0 && returnSlot < 9) {
               u.select(var1, returnSlot);
            }

            boolean var5 = var2.automatic() && !aborted;
            stopQuietly();
            cooldown = var5 ? 6 : 10;
         }
      }
   }

   public static void stop() {
      hardStop();
   }

   private static void hardStop() {
      stopQuietly();
      requested = false;
   }

   private static void stopQuietly() {
      boolean var0 = phase != z.r.IDLE;
      if (var0 || B2.m39() && !y.MACE_BOT.enabled()) {
         B2.m42(class_310.method_1551());
      }

      if (var0) {
         B2.m10();
         class_310.method_1551().field_1690.field_1904.method_23481(false);
      }

      session = false;
      phase = z.r.IDLE;
      phaseTicks = 0;
      track = null;
      ride = null;
      plan = null;
      chargeWanted = false;
      chargeTick = -1;
      expected = 0.0;
      lethal = false;
      inReach = false;
      outward = null;
      route = null;
      routeAt = null;
      passEscape = null;
      firstContact = -1;
      contactAt = -1;
      clearPending();
   }

   private static boolean use(class_310 var0, class_746 var1, int var2) {
      if (var1.method_6115()) {
         letGo();
         return false;
      } else if (var2 == 40) {
         int var6 = freeHand(var1);
         if (var6 == -1) {
            return true;
         } else {
            u.select(var1, var6);
            boolean var7 = u.use(var0, var1, class_1268.field_5810);
            trace("off hand", var1, var7);
            return true;
         }
      } else {
         int var3 = var1.method_31548().method_67532();
         int var4 = u.toHand(var0, var1, var2, var3);
         if (var4 == -1) {
            return false;
         } else if (B2.m2(var1)) {
            pendingUse = var4;
            return false;
         } else {
            u.select(var1, var4);
            boolean var5 = u.use(var0, var1, class_1268.field_5808);
            trace("slot " + var4, var1, var5);
            return true;
         }
      }
   }

   private static void trace(String var0, class_746 var1, boolean var2) {
      if (devTrace) {
         qo.LOGGER.info("LANCE USE {} {} used {} pitch {}", new Object[]{var0, var1.method_6047(), var2, var1.method_36455()});
      }
   }

   private static boolean rocketWatch(class_310 var0, class_746 var1) {
      boolean var2 = u.boosting(var0, var1);
      if (var2 && !rocketSeen && rocketTick >= 0) {
         measured(clock - rocketTick);
      }

      if (var2) {
         rocketSeen = true;
      }

      return var2;
   }

   private static boolean rocketDue(class_310 var0, class_746 var1) {
      if (rocketTick < 0) {
         return true;
      } else {
         return rocketSeen ? clock - rocketTick > 2 : clock - rocketTick > 18 + 2 * latency(var0, var1);
      }
   }

   private static boolean fireRocket(class_746 var0, e var1, boolean var2) {
      if (rocketTick >= 0 && clock - rocketTick < 8 && !var2) {
         return false;
      } else {
         int var3 = u.find(var0, u::rocket, var1.inventory.enabled());
         if (var3 != -1 && (rocketsUsed < 5 || var2)) {
            class_9284 var4 = (class_9284)u.item(var0, var3).method_58694(class_9334.field_49616);
            rocketFlight = var4 == null ? 1 : Math.max(1, var4.comp_2391());
            pendingUse = var3;
            rocketsUsed++;
            rocketTick = clock;
            rocketSeen = false;
            return true;
         } else {
            return false;
         }
      }
   }

   private static int rocketLife() {
      return 10 * (rocketFlight + 1);
   }

   private static int rocketLeft(class_310 var0, class_746 var1) {
      int var2 = 0;

      for (class_1297 var4 : var0.field_1687.method_18112()) {
         if (var4 instanceof class_1671 var5 && !var5.method_31481() && ((M1600)var5).uwuclient$attachedTo() == var1) {
            class_9284 var6 = (class_9284)var5.method_7495().method_58694(class_9334.field_49616);
            int var7 = var6 == null ? 1 : Math.max(1, var6.comp_2391());
            var2 = Math.max(var2, 10 * (var7 + 1) - var5.field_6012 - (int)Math.ceil(rtt / 2.0));
         }
      }

      return Math.max(var2, 0);
   }

   private static class_243 outward(class_746 var0, e var1, l var2) {
      j.c var3 = route;
      if (var3 != null) {
         return var3.out();
      } else {
         if (outward == null) {
            outward = preferred(var0, var1, var2);
         }

         return outward;
      }
   }

   private static class_243 preferred(class_746 var0, e var1, l var2) {
      class_1309 var3 = var2.entity();
      class_243 var4 = var0.method_73189().method_1020(var2.position());
      class_243 var5 = new class_243(var4.field_1352, 0.0, var4.field_1350);
      class_243 var6 = var5.method_1027() < 1.0E-4 ? class_243.method_1030(0.0F, var0.method_36454()) : var5.method_1029();
      class_243 var7 = var2.motion();
      if (var2.speed() > 0.12) {
         var6 = new class_243(var7.field_1352, 0.0, var7.field_1350).method_1029();
      }

      if (var1.flank.enabled() && shielded(var3)) {
         var6 = class_243.method_1030(0.0F, var3.method_5791()).method_1021(-1.0);
      }

      double var8 = approach * Math.PI / 2.0 * (approach % 2 == 0 ? 1.0 : -1.0) / 2.0;
      double var10 = Math.cos(var8);
      double var12 = Math.sin(var8);
      return new class_243(var6.field_1352 * var10 - var6.field_1350 * var12, 0.0, var6.field_1352 * var12 + var6.field_1350 * var10).method_1029();
   }

   private static boolean shielded(class_1309 var0) {
      return var0.method_6039() || var0.method_62821() != null;
   }

   private static double runLength(class_746 var0) {
      int var1 = n.delay(spear(var0));
      l var2 = track;
      double var3 = 1.65 + (var2 == null ? 0.0 : var2.speed());
      return var3 * (var1 + 3 + 6) + 5.0 + extraRoom;
   }

   private static double turnDistance(class_746 var0) {
      j.c var1 = route;
      return (var1 != null ? var1.length() : runLength(var0)) - 7.0;
   }

   private static double rideDistance(class_746 var0) {
      int var1 = n.delay(spear(var0));
      l var2 = track;
      double var3 = Math.max(0.35, mountTop) + (var2 == null ? 0.0 : var2.speed());
      return var3 * (var1 + 3 + 2) + 9.0 + extraRoom;
   }

   private static double aimY(l var0) {
      class_238 var1 = var0.box(0.0);
      return var1.field_1322 + var1.method_17940() * aimHeight(var0);
   }

   private static class_243 aimPoint(l var0) {
      return p.aimPoint(var0.box(0.0), aimHeight(var0));
   }

   private static double aimHeight(l var0) {
      return var0.airborne() ? 0.5 : 0.8;
   }

   private static boolean blocked(class_310 var0, class_746 var1) {
      if (!var1.field_5976 && (!var1.field_5992 || var1.field_36331)) {
         return false;
      } else {
         approach++;
         outward = null;
         breakOff(var1, "Something in the way");
         return true;
      }
   }

   private static boolean facing(class_746 var0, class_243 var1, float var2) {
      class_243 var3 = var0.method_18798();
      if (var3.method_37268() < 1.0E-4) {
         return Math.abs(class_3532.method_15393(var0.method_36454() - yawTo(var0.method_73189(), var1))) < var2;
      } else {
         float var4 = (float)(class_3532.method_15349(var3.field_1350, var3.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
         return Math.abs(class_3532.method_15393(var4 - yawTo(var0.method_73189(), var1))) < var2;
      }
   }

   private static boolean alive(l var0) {
      class_1309 var1 = var0.entity();
      return (var1.method_5805() || var1 instanceof class_1657 && Float.isNaN(var1.method_6032())) && !var1.method_31481() && var1.field_6213 == 0;
   }

   private static void watchDamage() {
      l var0 = track;
      if (var0 != null && !Double.isNaN(stabHealth) && clock - stabWatch <= 20) {
         double var1 = var0.entity().method_5805() ? n.left(var0.entity()) : 0.0;
         if (var1 < stabHealth - 0.01) {
            dealt = (float)(stabHealth - var1);
            dealtAt = System.nanoTime();
            stabHealth = Double.NaN;
         }
      }
   }

   private static p.d late(class_310 var0, class_746 var1) {
      return p.d.late(connectionLatency(var0, var1));
   }

   private static int connectionLatency(class_310 var0, class_746 var1) {
      int var2 = 1;
      if (!var0.method_1496()) {
         class_640 var3 = var1.field_3944.method_2871(var1.method_5667());
         var2 = 1 + class_3532.method_15384((var3 == null ? 100 : var3.method_2959()) / 50.0);
      }

      return var2;
   }

   private static int latency(class_310 var0, class_746 var1) {
      return Math.max(connectionLatency(var0, var1), (int)Math.ceil(rtt));
   }

   private static void measured(int var0) {
      rtt = var0 > rtt ? Math.min(var0, 10) : rtt * 0.75 + var0 * 0.25;
   }

   static double horizontal(class_243 var0, class_243 var1) {
      double var2 = var0.field_1352 - var1.field_1352;
      double var4 = var0.field_1350 - var1.field_1350;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   static float yawTo(class_243 var0, class_243 var1) {
      return (float)(class_3532.method_15349(var1.field_1350 - var0.field_1350, var1.field_1352 - var0.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static float yawOf(class_243 var0) {
      return (float)(class_3532.method_15349(var0.field_1350, var0.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   private static void notify(String var0) {
      d.push("Spear Lance", var0, "move-up-right", false);
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "mannequins":
            devMannequins = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "trace":
            devTrace = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "loop":
            devLoop = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "start":
            requested = true;
            break;
         default:
            qo.LOGGER
               .info(
                  "Spear Lance: phase {} ride {} tick {} stabs {} expected {} last '{}'",
                  new Object[]{phase, ride, strikeTicks, devStabs, String.format(Locale.ROOT, "%.1f", expected), devLast}
               );
      }
   }

   private static void trace(class_746 var0) {
      if (devTrace && phase != z.r.IDLE) {
         class_243 var1 = var0.method_18798();
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "LANCE TICK %d %s x%.2f y%.2f z%.2f v(%.2f %.2f %.2f) %.1fm/s fall %.2f rtt %.1f gliding %s ground %s view %.1f/%.1f using %s %d reach %s keys %s%s%s%s%s%s",
                  strikeTicks,
                  phase,
                  var0.method_23317(),
                  var0.method_23318(),
                  var0.method_23321(),
                  var1.field_1352,
                  var1.field_1351,
                  var1.field_1350,
                  var1.method_1033() * 20.0,
                  fall,
                  rtt,
                  var0.method_6128(),
                  var0.method_24828(),
                  var0.method_36454(),
                  var0.method_36455(),
                  var0.method_6115(),
                  var0.method_6048(),
                  inReach,
                  B2.m32('W'),
                  B2.m32('S'),
                  B2.m32('A'),
                  B2.m32('D'),
                  B2.m32('J'),
                  B2.m32('R')
               )
            );
      }
   }

   public static int devStabs() {
      return devStabs;
   }

   public static int devStrikes() {
      return devStrikes;
   }

   public static int devPasses() {
      return devPasses;
   }

   public static String devPhase() {
      return phase.name();
   }

   public static String devLast() {
      return devLast;
   }

   public static double devFall() {
      return fall;
   }

   public static double devExpected() {
      return expected;
   }

   public static double devSpeed() {
      return speed;
   }

   static boolean devMannequins() {
      return devMannequins;
   }

   record b(String status, z.w ride, double speed, double expected, boolean lethal, int stabs, float dealt) {
   }

   record o(boolean pass, float windUp, boolean reach, long stabbedAt) {
   }

   static enum r {
      IDLE("Ready"),
      EQUIP("Elytra on"),
      TAKEOFF("Taking off"),
      CLIMB("Climbing"),
      OUTBOUND("Lining up"),
      TURN("Turning"),
      RUN("Charging"),
      BREAK("Pulling up"),
      RIDE_OUT("Riding out"),
      RIDE_TURN("Turning"),
      RIDE_RUN("Charging"),
      LAND("Gliding down"),
      FINISH("Done");

      final String label;

      private r(String var3) {
         this.label = var3;
      }
   }

   static enum w {
      ELYTRA,
      MOUNT;
   }
}
