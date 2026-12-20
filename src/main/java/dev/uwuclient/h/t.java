package dev.uwuclient.h;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.o.d;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.class_10185;
import net.minecraft.class_1132;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1684;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class t {
   private static final double WIND_LAUNCH = 3.2;
   private static final double WIND_APPROACH = 14.0;
   private static final double STANDOFF = 8.0;
   private static final double CRUISE = 5.0;
   private static final double DIVE_ROOM = 10.0;
   private static final int REATTACKS = 2;
   private static final int MAX_ROCKETS = 8;
   private static final int ROCKET_GAP = 10;
   private static final int STRIKE_TICKS = 320;
   private static final double REACH_MARGIN = 0.1;
   private static final double GROUND_MARGIN = 1.0;
   private static final double SMASH_FALL = 2.0;
   private static final double DAMAGE_OK = 0.5;
   private static final float SPIRAL = 7.0F;
   private static final float LEVEL_PITCH = -15.0F;
   private static final double RECOVER_MARGIN = 1.5;
   private static final long LAG_NANOS = 150000000L;
   private static final int PEARL_SPAWN = 20;
   private static final int PEARL_FLIGHT = 200;
   private static final t.m[] NO_SAVES = new t.m[0];
   private static t.z phase = t.z.IDLE;
   private static t.v method;
   private static int phaseTicks;
   private static int strikeTicks;
   private static p track;
   private static final j avoidance = new j();
   private static class_638 level;
   private static boolean requested;
   private static int cooldown;
   private static int returnSlot = -1;
   private static int startChest;
   private static boolean session;
   private static int passStart;
   private static int takeoffTries;
   private static double fall;
   private static double lastY;
   private static boolean lastYKnown;
   private static double impulseY = Double.NaN;
   private static int rocketsUsed;
   private static int rocketTick = -100;
   private static int reattacks;
   private static int blocked;
   private static int pearlThrowTick = -1;
   private static int pearlChargeTick = -1;
   private static int pearlRetryAt;
   private static class_1684 pearl;
   private static class_243 pearlOrigin;
   private static class_243 pearlDestination;
   private static boolean pearlTeleported;
   private static int pearlMovedAt = -1;
   private static boolean pearlLate;
   private static int releaseAt;
   private static int releaseGlide;
   private static boolean releaseLost;
   private static boolean lagDive;
   private static long tickAt;
   private static long frameAt;
   private static double frameNanos = 1.6E7;
   private static int frames;
   private static int lagFrame = -1;
   private static boolean lastJump;
   private static int windThrowTick = -100;
   private static int windJumpOffset;
   private static int launchTries;
   private static boolean windSeen;
   private static int windGone = -1;
   private static boolean rocketSeen;
   private static boolean windJump;
   private static double headVy;
   private static double kick;
   private static double rtt = 1.0;
   private static double rocketRtt = 1.0;
   private static int answeredTick = -1;
   private static int smashes;
   private static int smashTick = -100;
   private static int shieldBreakTick = -100;
   private static boolean bounced;
   private static double smashHealth;
   private static float dealt;
   private static long dealtAt;
   private static boolean maceReady;
   private static double expected;
   private static boolean lethal;
   private static t.m save = t.m.NONE;
   private static int saveTick;
   private static class_2338 waterAt;
   private static boolean aborted;
   private static int pendingWear = -1;
   private static boolean pendingTakeOff;
   private static int pendingUse = -1;
   private static boolean pendingSmash;
   private static int pendingTicks;
   private static boolean devMannequins;
   private static boolean devShield;
   private static String devSaves = "all";
   private static boolean devTrace;
   private static boolean devLoop = true;
   private static boolean devPearlMiss;
   private static int devSmashes;
   private static int devStrikes;
   private static String devLast = "";
   private static long devTraceAt;

   private t() {
   }

   public static boolean driving() {
      return phase != t.z.IDLE || dev.uwuclient.o5.z.driving();
   }

   public static class_1309 target() {
      p var0 = track;
      return phase != t.z.IDLE && var0 != null && y.MACE_BOT.enabled() ? var0.entity() : null;
   }

   static t.e card(class_746 var0) {
      p var1 = track;
      double var2 = var1 == null ? 0.0 : var0.method_23318() - var1.groundY();
      double var4 = method != t.v.WIND && var1 != null ? diveTop(y.MACE_BOT, var1) - var1.groundY() : 7.0;
      float var6 = System.nanoTime() - dealtAt < 2200000000L ? dealt : 0.0F;
      return new t.e(phase.label, method, var2, var4, expected, lethal, smashes, var6, save);
   }

   static boolean active() {
      return phase != t.z.IDLE || System.nanoTime() - dealtAt < 2200000000L;
   }

   public static class_10185 keys(class_10185 var0) {
      class_10185 var1 = B2.m43() ? new class_10185(false, false, false, false, false, false, false) : B2.m47(var0);
      lastJump = var1.comp_3163();
      return var1;
   }

   public static class_241 moveVector(class_10185 var0) {
      return B2.m48(var0);
   }

   public static boolean holdsView() {
      return B2.m49();
   }

   public static void frame(class_310 var0) {
      long var1 = System.nanoTime();
      if (frameAt != 0L) {
         frameNanos = frameNanos * 0.9 + Math.min(var1 - frameAt, 500000000L) * 0.1;
      }

      frameAt = var1;
      frames++;
      if (!B2.m43()) {
         B2.m50(var0);
      }
   }

   private static boolean lagging() {
      return lagFrame == frames;
   }

   public static void onKey(int var0) {
      g var1 = y.MACE_BOT;
      if (var1.enabled() && var1.rockets() && var1.strikeKey.matches(var0)) {
         requested = true;
      }
   }

   public static void tick(class_310 var0) {
      long var1 = System.nanoTime();
      if (tickAt != 0L && var1 - tickAt > Math.max(1.5E8, frameNanos * 2.5)) {
         lagFrame = frames;
      }

      tickAt = var1;
      u.beginTick();
      class_746 var3 = var0.field_1724;
      B2.m38(var3);
      g var4 = y.MACE_BOT;
      if (var3 != null && var0.field_1687 != null) {
         if (var0.field_1687 != level) {
            hardStop();
            level = var0.field_1687;
            lastYKnown = false;
            rtt = 1.0;
            rocketRtt = 1.0;
         }

         if (var4.enabled() && var4.rockets()) {
            boolean var5 = var0.field_1755 != null && !B2.m20(var0);
            if ((!var5 && !B2.m39() || B2.m40(var0, var3))
               && var0.method_18506() == null
               && !var0.method_1493()
               && var3.field_7512 == var3.field_7498
               && var3.field_7498.method_34255().method_7960()) {
               if (var3.method_5805() && !var3.method_7325() && !var3.method_5765() && !B0.m41() && !var3.method_31549().field_7479) {
                  p var6 = track;
                  if (var6 != null) {
                     var6.update(var0.field_1687);
                  }

                  if (B2.m39()) {
                     swallowHands(var0);
                     B2.m13(false, false, false, false, false, false);
                     if (phase == t.z.RELEASE && B2.m51() && !B2.m52() && !releaseHolds(var0, var3)) {
                        B2.m42(var0);
                        clearPending();
                        devLast = "release called off";
                        lagDive = lagging();
                        enter(t.z.DIVE);
                        B2.m16(var3.method_36454(), -15.0F);
                        B2.m15(true);
                     } else {
                        if (!B2.m41(var0, var3)) {
                           B2.m42(var0);
                           if (phase != t.z.IDLE) {
                              abort(var0, var3, "Inventory action unavailable");
                           }
                        } else if (!B2.m39()) {
                           finishSwap(var0, var3);
                        }
                     }
                  } else {
                     if (phase != t.z.IDLE) {
                        swallowHands(var0);
                     }

                     double var7 = var3.method_18798().field_1351;
                     kick = var7 - headVy;
                     headVy = var7;
                     if (requested) {
                        requested = false;
                        if (phase == t.z.IDLE) {
                           begin(var0, var3, var4, false);
                        } else if (phase != t.z.CLUTCH && phase != t.z.LAND && phase != t.z.PICKUP && phase != t.z.FINISH) {
                           abort(var0, var3, "Broken off");
                        } else {
                           aborted = true;
                        }
                     }

                     if (cooldown > 0) {
                        cooldown--;
                     }

                     if (phase == t.z.IDLE
                        && var4.automatic()
                        && cooldown == 0
                        && B2.m1(var0)
                        && !var3.method_6115()
                        && (var3.method_24828() || var4.pearlCatch.enabled())) {
                        begin(var0, var3, var4, true);
                     }

                     if (phase != t.z.IDLE) {
                        if (pendingWear == -1 && !pendingTakeOff && pendingUse == -1) {
                           pendingTicks = 0;
                           phaseTicks++;
                           strikeTicks++;
                           if (var3.field_6012 != pearlMovedAt || phase == t.z.PEARL_CATCH && pearlTeleported) {
                              if (pearlLate) {
                                 pearlLate = false;
                                 latePearl(var0, var3, var4);
                              } else {
                                 run(var0, var3, var4);
                              }
                           } else {
                              B2.m13(false, false, false, false, false, false);
                           }

                           if (u.waitingForInventory() || B2.m43() || pendingWear != -1 || pendingTakeOff) {
                              B2.m13(false, false, false, false, false, false);
                           }

                           if (phase != t.z.IDLE && !B2.m43()) {
                              B2.m30(var0);
                              if (strikeTicks - passStart > 320 && phase != t.z.LAND && phase != t.z.PICKUP && phase != t.z.CLUTCH) {
                                 abort(var0, var3, "Took too long");
                              }
                           }
                        } else {
                           B2.m13(false, false, false, false, false, false);
                           if (++pendingTicks > 10) {
                              clearPending();
                              abort(var0, var3, "Inventory action unavailable");
                           }

                           B2.m30(var0);
                        }
                     }
                  }
               } else {
                  requested = false;
                  if (phase != t.z.IDLE || B2.m39()) {
                     hardStop();
                  }
               }
            } else {
               hardStop();
            }
         } else {
            requested = false;
            if (phase != t.z.IDLE || B2.m39() && !y.SPEAR_LANCE.enabled()) {
               hardStop();
            }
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
         } else if (phase == t.z.IDLE) {
            clearPending();
            keepTotem(var0, var1);
         } else if (var0.field_1755 != null
            || var0.method_18506() != null
            || var1.field_7512 != var1.field_7498
            || !var1.field_7498.method_34255().method_7960()) {
            hardStop();
         } else if (pendingWear != -1) {
            pendingSmash = false;
            if (devTrace) {
               qo.LOGGER
                  .info(
                     "MACE CLICK wear slot {} ({}) chest {} phase {}",
                     new Object[]{pendingWear, u.item(var1, pendingWear).method_7909(), u.chest(var1).method_7909(), phase}
                  );
            }

            if (u.wear(var0, var1, pendingWear)) {
               pendingWear = -1;
            }
         } else if (pendingTakeOff) {
            pendingSmash = false;
            if (devTrace) {
               qo.LOGGER.info("MACE CLICK take off chest {} phase {}", u.chest(var1).method_7909(), phase);
            }

            if (!u.wearingElytra(var1) || u.takeOffChest(var0, var1)) {
               pendingTakeOff = false;
            }
         } else if (B2.m2(var1)) {
            pendingSmash = false;
         } else if (pendingSmash) {
            smash(var0, var1);
            pendingSmash = false;
         } else if (pendingUse == -1) {
            clearPending();
            keepTotem(var0, var1);
         } else if (phase == t.z.PEARL_CATCH && !aimPearlCharge(var0, var1)) {
            clearPending();
         } else if (!use(var0, var1, pendingUse)) {
            B2.m13(false, false, false, false, false, false);
         } else {
            clearPending();
         }
      }
   }

   private static void keepTotem(class_310 var0, class_746 var1) {
      g var2 = y.MACE_BOT;
      if (var2.enabled() && var2.rockets() && var2.totem.enabled() && !B2.m2(var1)) {
         u.totemToOffhand(var0, var1);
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
            && !var1.method_31549().field_7479) {
            if (var4 < 0.0) {
               fall -= var4;
            }

            if (var1.method_18798().field_1351 > -0.5) {
               fall = Math.min(fall, 1.0);
            }
         } else {
            fall = 0.0;
            if (var1.method_24828() || var1.method_5799()) {
               impulseY = Double.NaN;
            }
         }

         watchDamage();
         trace(var1);
      }
   }

   private static void finishSwap(class_310 var0, class_746 var1) {
      if (pendingWear != -1) {
         if (u.wear(var0, var1, pendingWear)) {
            pendingWear = -1;
         }
      } else if (pendingTakeOff && (!u.wearingElytra(var1) || u.takeOffChest(var0, var1))) {
         pendingTakeOff = false;
      }
   }

   private static void clearPending() {
      pendingWear = -1;
      pendingTakeOff = false;
      pendingUse = -1;
      pendingSmash = false;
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

   private static void begin(class_310 var0, class_746 var1, g var2, boolean var3) {
      class_1309 var4 = pick(var0, var1, var2);
      if (!var1.method_6115() && !var1.method_3144() && var0.field_1761 != null && !var0.field_1761.method_2923()) {
         if (var4 == null) {
            if (!var3) {
               notify("No target in range");
            }
         } else if (u.find(var1, u::mace, var2.inventory.enabled()) == -1) {
            if (!var3) {
               notify("No mace with you");
            }
         } else {
            t.v var5 = choose(var0, var1, var2, var4, !var3);
            if (var5 != null) {
               returnSlot = var1.method_31548().method_67532();
               class_1799 var6 = u.chest(var1);
               startChest = var6.method_7960() ? 0 : (u.elytra(var6) ? 1 : 2);
               session = true;
               smashes = 0;
               devStrikes++;
               B2.m31(var1, var2.camera);
               attack(var0, var1, var4, var5);
            }
         }
      }
   }

   private static void attack(class_310 var0, class_746 var1, class_1309 var2, t.v var3) {
      method = var3;
      track = new p(var2);
      avoidance.reset();
      track.update(var0.field_1687);
      strikeTicks = 0;
      passStart = 0;
      rocketsUsed = 0;
      rocketTick = -100;
      reattacks = 0;
      blocked = 0;
      releaseLost = false;
      lagDive = false;
      smashTick = -100;
      shieldBreakTick = -100;
      bounced = false;
      rocketSeen = false;
      windSeen = false;
      windGone = -1;
      answeredTick = -1;
      launchTries = 0;
      maceReady = false;
      save = t.m.NONE;
      waterAt = null;
      aborted = false;
      expected = 0.0;
      lethal = false;
      takeoffTries = 0;
      if (var3 == t.v.ELYTRA) {
         enter(t.z.EQUIP);
         equip(var0, var1, y.MACE_BOT, track);
      } else if (var3 == t.v.PEARL) {
         startPearl();
      } else {
         if (var3 == t.v.WIND) {
            enter(horizontal(var1.method_73189(), var2.method_73189()) <= 3.2 ? t.z.WIND_AIM : t.z.APPROACH);
         } else {
            enter(t.z.EQUIP);
         }
      }
   }

   private static class_1309 pick(class_310 var0, class_746 var1, g var2) {
      double var3 = var2.range.get();
      class_243 var5 = var1.method_33571();
      class_1309 var6 = null;
      double var7 = Double.MAX_VALUE;

      for (class_1297 var10 : var0.field_1687.method_8333(var1, var1.method_5829().method_1014(var3 + 2.0), var0x -> var0x instanceof class_1309)) {
         class_1309 var11 = (class_1309)var10;
         if (B2.m3(var1, var11, var2.players.enabled(), var2.mobs.enabled(), devMannequins) && !B2.m4(var11, var2.friends.enabled())) {
            class_238 var12 = var11.method_5829();
            double var13 = Math.sqrt(var12.method_49271(var5));
            if (!(var13 > var3) && !(var13 >= var7) && (B2.m29(var0, var1, var5, var12) || openSky(var0, var11))) {
               var7 = var13;
               var6 = var11;
            }
         }
      }

      return var6;
   }

   private static boolean openSky(class_310 var0, class_1309 var1) {
      class_2338 var2 = class_2338.method_49637(var1.method_23317(), var1.method_5829().field_1325, var1.method_23321());
      return var0.field_1687.method_8624(class_2903.field_13197, var2.method_10263(), var2.method_10260()) <= var2.method_10264() + 1;
   }

   private static boolean stillThere(class_746 var0, g var1, p var2) {
      class_1309 var3 = var2.entity();
      return alive(var2)
         && B2.m3(var0, var3, var1.players.enabled(), var1.mobs.enabled(), devMannequins)
         && !B2.m4(var3, var1.friends.enabled())
         && Math.sqrt(var3.method_5829().method_49271(var0.method_33571())) <= chaseDistance(var1);
   }

   private static double chaseDistance(g var0) {
      return Math.max(var0.range.get() * 2.0, var0.range.get() + 48.0);
   }

   private static boolean next(class_310 var0, class_746 var1, g var2) {
      p var3 = track;
      if (session && !aborted && devLoop && var2.enabled()) {
         class_1309 var4 = var3 != null && stillThere(var1, var2, var3) ? var3.entity() : pick(var0, var1, var2);
         if (var4 == null) {
            return false;
         } else {
            t.v var5 = choose(var0, var1, var2, var4, false);
            if (var5 == null) {
               return false;
            } else {
               devLast = "next attack";
               attack(var0, var1, var4, var5);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean retarget(class_310 var0, class_746 var1, g var2) {
      if (session && !aborted && devLoop) {
         class_1309 var3 = pick(var0, var1, var2);
         if (var3 == null) {
            return false;
         } else {
            track = new p(var3);
            track.update(var0.field_1687);
            expected = 0.0;
            lethal = false;
            passStart = strikeTicks;
            B2.m15(false);
            devLast = "new target";
            enter(t.z.CLIMB);
            return true;
         }
      } else {
         return false;
      }
   }

   private static t.v choose(class_310 var0, class_746 var1, g var2, class_1309 var3, boolean var4) {
      boolean var5 = var2.inventory.enabled();
      double var6 = horizontal(var1.method_73189(), var3.method_73189());
      double var8 = var3.method_23318() - var1.method_23318();
      if (canPearl(var0, var1, var2, var3)) {
         return t.v.PEARL;
      } else {
         boolean var10 = u.find(var1, u::windCharge, var5) != -1 && var1.method_24828() && var8 < 3.0 && clearAbove(var0, var1, 6.0);
         boolean var11 = u.wearingElytra(var1) || u.find(var1, u::elytra, var5) != -1;
         boolean var12 = u.find(var1, u::rocket, var5) != -1;
         boolean var13 = clearAbove(var0, var1, 8.0);
         boolean var14 = var11 && var12 && var13 && !var1.method_5799();
         double var15 = session ? chaseDistance(var2) : 14.0;
         String var17;
         if (var2.launch.is("Wind charge")) {
            if (var10 && var6 <= var15) {
               return t.v.WIND;
            }

            boolean var18 = u.find(var1, u::windCharge, var5) != -1;
            if (!var18 && var14) {
               return t.v.ELYTRA;
            }

            var17 = !var18 ? "No wind charges" : (!var10 ? "No room to launch" : "Too far for a wind charge");
         } else if (var2.launch.is("Elytra")) {
            if (var14) {
               return t.v.ELYTRA;
            }

            if (var10 && var6 <= var15) {
               return t.v.WIND;
            }

            var17 = !var11 ? "No elytra" : (!var12 ? "No rockets" : "No room to fly");
         } else {
            if (var10 && var6 <= 6.0 && var8 < 2.0) {
               return t.v.WIND;
            }

            if (var14) {
               return t.v.ELYTRA;
            }

            if (var10 && var6 <= var15) {
               return t.v.WIND;
            }

            var17 = !var11 && !var10 ? "No elytra or wind charges" : (!var12 && !var10 ? "No rockets" : "No room to launch");
         }

         if (var4) {
            notify(var17);
         }

         return null;
      }
   }

   private static boolean clearAbove(class_310 var0, class_746 var1, double var2) {
      class_243 var4 = var1.method_33571();
      return var0.field_1687
            .method_17742(new class_3959(var4, var4.method_1031(0.0, var2, 0.0), class_3960.field_17558, class_242.field_1348, var1))
            .method_17783()
         == class_240.field_1333;
   }

   private static void enter(t.z var0) {
      phase = var0;
      phaseTicks = 0;
   }

   private static void run(class_310 var0, class_746 var1, g var2) {
      p var3 = track;
      if (var3 == null) {
         hardStop();
      } else {
         if ((phase == t.z.CLIMB || phase == t.z.DIVE || phase == t.z.PEARL_ROUTE) && var1.method_6128() && stillThere(var1, var2, var3)) {
            avoidance.update(var1.method_5829(), overheadPlayer(var0, var1, var3), B2.m46());
            if (avoidance.active() && phase != t.z.CLIMB) {
               devLast = "avoiding player above";
               rocketsUsed = 0;
               passStart = strikeTicks;
               enter(t.z.CLIMB);
            }
         } else {
            avoidance.reset();
         }

         switch (phase) {
            case APPROACH:
               approach(var0, var1, var2, var3);
               break;
            case WIND_AIM:
               windAim(var0, var1, var2, var3);
               break;
            case WIND_LIFT:
               windLift(var0, var1, var2, var3);
               break;
            case EQUIP:
               equip(var0, var1, var2, var3);
               break;
            case TAKEOFF:
               takeOff(var0, var1, var3);
               break;
            case CLIMB:
               climb(var0, var1, var2, var3);
               break;
            case DIVE:
               dive(var0, var1, var2, var3);
               break;
            case RELEASE:
               release(var0, var1, var3);
               break;
            case FALL:
               fall(var0, var1, var2, var3);
               break;
            case CLUTCH:
               clutch(var0, var1, var2);
               break;
            case LAND:
               land(var0, var1, var2);
               break;
            case PEARL_AIM:
               pearlAim(var0, var1, var2, var3);
               break;
            case PEARL_CATCH:
               pearlCatch(var0, var1, var2, var3);
               break;
            case PEARL_ROUTE:
               pearlRoute(var0, var1, var2, var3);
               break;
            case PICKUP:
               pickUp(var0, var1);
               break;
            case FINISH:
               finish(var0, var1, var2);
         }
      }
   }

   private static class_238 overheadPlayer(class_310 var0, class_746 var1, p var2) {
      class_238 var3 = var1.method_5829();
      class_238 var4 = j.futureColumn(var3, var1.method_18798());
      if (j.overhead(var3, var2.box(0))) {
         return var2.box(0);
      } else if (j.overhead(var4, var2.box(4))) {
         return var2.box(4);
      } else {
         for (class_742 var6 : var0.field_1687.method_18456()) {
            if (var6 != var1 && var6.method_5805() && !var6.method_7325() && var6 != var2.entity()) {
               class_238 var7 = var6.method_5829();
               if (j.overhead(var3, var7)) {
                  return var7;
               }

               class_243 var8 = var6.method_73189().method_1023(var6.field_6014, var6.field_6036, var6.field_5969);
               if (var8.method_1027() <= 64.0) {
                  class_238 var9 = var7.method_997(var8.method_1021(4.0));
                  if (j.overhead(var4, var9)) {
                     return var9;
                  }
               }
            }
         }

         return null;
      }
   }

   private static boolean canPearl(class_310 var0, class_746 var1, g var2, class_1309 var3) {
      if (var2.pearlCatch.enabled()
         && var1.field_6012 >= pearlRetryAt
         && !var1.method_5799()
         && !var1.method_5771()
         && !(var1.method_6032() + var1.method_6067() <= 8.0F)
         && !(var1.method_18798().field_1351 < -0.6)
         && !u.boosting(var0, var1)
         && clearAbove(var0, var1, 32.0)) {
         boolean var4 = var2.inventory.enabled();
         if (u.find(var1, u::pearl, var4) != -1 && u.find(var1, u::windCharge, var4) != -1 && ownPearl(var0, var1) == null && !pearlFlying(var0, var1)) {
            double var5 = horizontal(var1.method_73189(), var3.method_73189());
            boolean var7 = u.wearingElytra(var1) || u.find(var1, u::elytra, var4) != -1;
            if ((var7 || !(var5 > 5.0)) && !(var5 > 40.0) && !(var3.method_23318() - var1.method_23318() > 18.0)) {
               double var8 = p.floor(var0.field_1687, var1.method_73189(), var1);
               return var1.method_24828() || h.ticksToFloor(var1.method_23318(), var1.method_18798().field_1351, var8) >= 22 + latency(var0, var1);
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

   private static class_1684 ownPearl(class_310 var0, class_746 var1) {
      for (class_1297 var3 : var0.field_1687.method_18112()) {
         if (var3 instanceof class_1684 var4 && !var4.method_31481() && var4.method_24921() == var1) {
            return var4;
         }
      }

      return null;
   }

   private static boolean pearlFlying(class_310 var0, class_746 var1) {
      if (pearlThrowTick >= 0 && var0.field_1687 != null) {
         if (pearl == null) {
            pearl = ownPearl(var0, var1);
         }

         int var2 = var1.field_6012 - pearlThrowTick;
         return pearl == null ? var2 <= 20 + 2 * latency(var0, var1) : !pearl.method_31481() && var2 <= 200;
      } else {
         return false;
      }
   }

   private static void clearPearl() {
      pearlThrowTick = -1;
      pearlChargeTick = -1;
      pearl = null;
      pearlOrigin = null;
      pearlDestination = null;
      pearlTeleported = false;
      pearlMovedAt = -1;
      pearlLate = false;
   }

   private static void startPearl() {
      clearPearl();
      method = t.v.PEARL;
      passStart = strikeTicks;
      B2.m15(false);
      B2.m13(false, false, false, false, false, false);
      enter(t.z.PEARL_AIM);
   }

   private static void pearlAim(class_310 var0, class_746 var1, g var2, p var3) {
      B2.m13(false, false, false, false, false, false);
      if (!stillThere(var1, var2, var3)) {
         saveOrLand(var0, var1, var2, "Target gone");
      } else if (phaseTicks > 20 || !canPearl(var0, var1, var2, var3.entity())) {
         pearlFallback(var0, var1, var2, "Pearl catch unavailable");
      } else if (u.wearingElytra(var1)) {
         pendingRelease(var1, var2);
      } else if (!var1.method_6128()) {
         int var4 = u.find(var1, u::pearl, var2.inventory.enabled());
         int var5 = u.find(var1, u::windCharge, var2.inventory.enabled());
         if (var4 >= 9 && var4 != 40) {
            u.toHand(var0, var1, var4, var5);
         } else if (var5 >= 9 && var5 != 40) {
            u.toHand(var0, var1, var5, var4);
         } else {
            class_243 var6 = pearlInheritance(var1);
            double var7 = var6.method_37267();
            if (var7 > 1.0) {
               B2.m16(var1.method_36454(), -90.0F);
            } else {
               class_243 var9 = new class_243(-var6.field_1352 / 1.5, Math.sqrt(1.0 - var7 * var7 / 2.25), -var6.field_1350 / 1.5);
               lookAt(var1, var1.method_33571().method_1019(var9));
               B2.m45(var1);
               plan(var4);
            }
         }
      }
   }

   private static void pearlUsed(class_746 var0, class_1799 var1, boolean var2) {
      if (var2) {
         if (phase == t.z.PEARL_AIM && u.pearl(var1)) {
            pearlThrowTick = var0.field_6012;
            pearlOrigin = var0.method_73189();
            enter(t.z.PEARL_CATCH);
         } else if (phase == t.z.PEARL_CATCH && u.windCharge(var1)) {
            pearlChargeTick = var0.field_6012;
         }
      }
   }

   public static void movedByServer() {
      class_310 var0 = class_310.method_1551();
      class_746 var1 = var0.field_1724;
      if (var1 != null && pearlFlying(var0, var1)) {
         fall = 0.0;
         lastY = var1.method_23318();
         lastYKnown = true;
         impulseY = Double.NaN;
         pearlMovedAt = var1.field_6012;
         if (devTrace) {
            qo.LOGGER
               .info(
                  "MACE PEARL teleport {} expected {} observed {} in {}",
                  new Object[]{var1.method_73189(), pearlDestination, pearl == null ? null : pearl.method_73189(), phase}
               );
         }

         if (phase != t.z.PEARL_CATCH) {
            pearlLate = true;
         } else if (pearlChargeTick >= 0
            && pearlOrigin != null
            && pearlDestination != null
            && var1.method_23318() > pearlOrigin.field_1351 + 3.0
            && (var1.method_73189().method_1022(pearlDestination) < 6.0 || pearl != null && var1.method_73189().method_1022(pearl.method_73189()) < 6.0)) {
            pearlTeleported = true;
         }
      }
   }

   private static boolean aimPearlCharge(class_310 var0, class_746 var1) {
      if (pearlChargeTick < 0 && pearl != null && !pearl.method_31481()) {
         class_243 var2 = pearlInheritance(var1);
         int var3 = Math.min(8, Math.max(2, connectionLatency(var0, var1) + 1));
         b.i var4 = b.aim(pearl.method_73189(), pearl.method_18798(), pearl.field_6012, var1.method_33571(), var2, var3);
         if (var4 != null
            && !(var4.position().field_1351 < var1.method_23318() + 4.0)
            && var0.field_1687.method_8587(var1, var1.method_5829().method_997(var4.position().method_1020(var1.method_73189())))
            && var0.field_1687
                  .method_17742(new class_3959(var1.method_33571(), var4.position(), class_3960.field_17558, class_242.field_1348, var1))
                  .method_17783()
               == class_240.field_1333) {
            pearlDestination = var4.position();
            lookAt(var1, var1.method_33571().method_1019(var4.direction()));
            B2.m45(var1);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static class_243 pearlInheritance(class_746 var0) {
      class_243 var1 = var0.method_73189().method_1020(var0.method_61411());
      if (var1.method_1027() > 16.0) {
         var1 = var0.method_18798();
      }

      return new class_243(var1.field_1352, var0.method_24828() ? 0.0 : var1.field_1351, var1.field_1350);
   }

   private static void pearlCatch(class_310 var0, class_746 var1, g var2, p var3) {
      B2.m13(false, false, false, false, false, false);
      if (pearlTeleported) {
         pearlRetryAt = var1.field_6012 + 12;
         devLast = "pearl caught";
         clearPearl();
         enter(t.z.PEARL_ROUTE);
      } else if (devPearlMiss && pearlChargeTick >= 0) {
         pearlFallback(var0, var1, var2, "Pearl catch missed");
      } else {
         if (pearl == null) {
            pearl = ownPearl(var0, var1);
         }

         int var4 = var1.field_6012 - pearlThrowTick;
         double var5 = p.floor(var0.field_1687, var1.method_73189(), var1);
         if (pearlFlying(var0, var1)
            && var4 <= 40 + latency(var0, var1)
            && (
               var1.method_24828()
                  || h.ticksToFloor(var1.method_23318(), var1.method_18798().field_1351, var5) >= 7 + latency(var0, var1)
                  || !danger(var0, var1, var5)
            )) {
            if (pearlChargeTick < 0) {
               int var7 = u.find(var1, u::windCharge, var2.inventory.enabled());
               if (var7 == -1) {
                  pearlFallback(var0, var1, var2, "No wind charges");
               } else if (aimPearlCharge(var0, var1)) {
                  plan(var7);
               }
            } else {
               holdMace(var0, var1, var2, var3);
            }
         } else {
            pearlFallback(var0, var1, var2, "Pearl catch missed");
         }
      }
   }

   private static void pearlRoute(class_310 var0, class_746 var1, g var2, p var3) {
      boolean var4 = B2.m44();
      B2.m13(false, false, false, false, false, false);
      if (aborted) {
         saveOrLand(var0, var1, var2, "Broken off");
      } else if (!stillThere(var1, var2, var3)) {
         if (!next(var0, var1, var2)) {
            saveOrLand(var0, var1, var2, "Target gone");
         }
      } else {
         double var5 = p.floor(var0.field_1687, var1.method_73189(), var1);
         double var7 = var1.method_23318() - var3.top();
         if (var7 > 3.0 && canStillSmash(var1, var3, reach(var1) - 0.1, var5) && clearTo(var0, var1, var1.method_33571(), var3.entity().method_5829())) {
            if (!u.wearingElytra(var1) && !var1.method_6128()) {
               enter(t.z.FALL);
               fall(var0, var1, var2, var3);
            } else {
               enter(t.z.RELEASE);
               pendingRelease(var1, var2);
            }
         } else if (var7 < 7.0 && canPearl(var0, var1, var2, var3.entity())) {
            startPearl();
         } else if (var7 < 3.0 || phaseTicks > 100 || var1.field_5976 || var1.method_24828()) {
            pearlFallback(var0, var1, var2, "Repositioning");
         } else if (!u.wearingElytra(var1)) {
            int var13 = u.find(var1, u::elytra, var2.inventory.enabled());
            if (var13 == -1) {
               pearlFallback(var0, var1, var2, "Target out of reach");
            } else {
               pendingWear = var13;
            }
         } else {
            holdMace(var0, var1, var2, var3);
            class_243 var9 = var3.feet(12);
            double var10 = horizontal(var1.method_73189(), var9);
            float var12 = (float)class_3532.method_15350(Math.toDegrees(Math.atan2(Math.max(0.0, var7 - 8.0), Math.max(1.0, var10))), -5.0, 32.0);
            B2.m16(yawTo(var1.method_73189(), var9), var12);
            if (!var1.method_6128()) {
               B2.m13(false, false, false, false, !var4, false);
            }
         }
      }
   }

   private static void pearlFallback(class_310 var0, class_746 var1, g var2, String var3) {
      pearlRetryAt = var1.field_6012 + 80;
      clearPending();
      devLast = var3;
      if (!next(var0, var1, var2)) {
         saveOrLand(var0, var1, var2, var3);
      }
   }

   private static void latePearl(class_310 var0, class_746 var1, g var2) {
      devLast = "late pearl";
      if (var1.method_6128()) {
         run(var0, var1, var2);
      } else {
         saveOrLand(var0, var1, var2, "Late pearl");
      }
   }

   private static void approach(class_310 var0, class_746 var1, g var2, p var3) {
      if (!stillThere(var1, var2, var3)) {
         finish(var0, var1, var2);
      } else {
         class_243 var4 = var3.feet(6);
         double var5 = horizontal(var1.method_73189(), var4);
         lookAt(var1, var3.entity().method_5829().method_1005());
         B2.m13(true, false, false, false, var1.field_5976 && var1.method_24828(), true);
         if (var5 <= 3.2 && var1.method_24828()) {
            enter(t.z.WIND_AIM);
         } else if (phaseTicks > (session ? 400 : 70) || var5 > (session ? chaseDistance(var2) : 14.0) + 4.0) {
            abort(var0, var1, "Could not get close");
         }
      }
   }

   private static void windAim(class_310 var0, class_746 var1, g var2, p var3) {
      if (!alive(var3)) {
         finish(var0, var1, var2);
      } else {
         int var4 = u.find(var1, u::windCharge, var2.inventory.enabled());
         if (var4 == -1) {
            abort(var0, var1, "No wind charges");
         } else {
            if (var2.critical.enabled() || var4 == 40) {
               holdMace(var0, var1, var2, var3);
            }

            float var5 = yawTo(var1.method_73189(), var3.entity().method_73189());
            B2.m16(horizontal(var1.method_73189(), var3.entity().method_73189()) > 0.6 ? var5 : var1.method_36454(), 90.0F);
            boolean var6 = horizontal(var1.method_73189(), var3.feet(4)) > 1.8;
            B2.m13(var6, false, false, false, false, false);
            if (var1.method_24828()) {
               boolean var7 = !var2.critical.enabled()
                  || !u.mace(var1.method_6047())
                  || var1.method_7261(0.5F) >= (serverKeepsUp(var0) ? 0.2F : 0.5F)
                  || phaseTicks > 30;
               if (var7 && (B2.m19(var1) < 25.0F || phaseTicks > 8)) {
                  enter(t.z.WIND_LIFT);
                  windJump = serverKeepsUp(var0);
                  windThrowTick = strikeTicks + (windJump ? Math.max(0, -windJumpOffset) : 0);
                  launchTries++;
                  windLift(var0, var1, var2, var3);
               }
            }
         }
      }
   }

   private static void windLift(class_310 var0, class_746 var1, g var2, p var3) {
      B2.m53(90.0F);
      int var4 = windThrowTick + windJumpOffset;
      boolean var5 = windJump && strikeTicks == var4 && var1.method_24828();
      B2.m13(false, false, false, false, var5, false);
      if (strikeTicks == windThrowTick) {
         int var9 = u.find(var1, u::windCharge, var2.inventory.enabled());
         if (var9 == -1) {
            abort(var0, var1, "No wind charges");
         } else {
            B2.m45(var1);
            plan(var9);
            impulseY = var1.method_23318();
            windSeen = false;
            windGone = -1;
         }
      } else {
         if (strikeTicks > windThrowTick) {
            holdMace(var0, var1, var2, var3);
         }

         double var6 = var1.method_18798().field_1351;
         if (var1.method_24828() || !(var6 > 0.55) && (!(var6 > 0.2) || !(kick > 0.3) || strikeTicks <= var4 + 1)) {
            if (u.windChargeFlying(var0, var1)) {
               if (!windSeen) {
                  measured(strikeTicks - windThrowTick);
               }

               windSeen = true;
            } else if (windSeen && windGone < 0) {
               windGone = strikeTicks;
            }

            boolean var8 = windGone >= 0 && strikeTicks - windGone > 3 + latency(var0, var1);
            if (var8 || !windSeen && phaseTicks > 40) {
               if (var1.method_24828() && launchTries < 2 && u.find(var1, u::windCharge, var2.inventory.enabled()) != -1) {
                  enter(t.z.WIND_AIM);
               } else {
                  abort(var0, var1, "The launch failed");
               }
            }
         } else {
            enter(t.z.FALL);
         }
      }
   }

   private static void equip(class_310 var0, class_746 var1, g var2, p var3) {
      B2.m16(yawTo(var1.method_73189(), var3.entity().method_73189()), -50.0F);
      B2.m13(false, false, false, false, false, false);
      if (u.wearingElytra(var1)) {
         if (u.find(var1, u::rocket, var2.inventory.enabled()) == -1) {
            abort(var0, var1, "No rockets");
         } else {
            holdMace(var0, var1, var2, var3);
            if (maceReady && !B2.m2(var1)) {
               enter(t.z.TAKEOFF);
               takeOff(var0, var1, var3);
            }
         }
      } else {
         int var4 = u.find(var1, u::elytra, var2.inventory.enabled());
         if (var4 == -1) {
            abort(var0, var1, "No elytra");
         } else if (!quickWear(var1, var4)) {
            pendingWear = var4;
         } else {
            plan(var4);
            B2.m13(false, false, false, false, !var1.method_6128() && !lastJump, false);
            B2.m15(true);
         }
      }
   }

   private static void takeOff(class_310 var0, class_746 var1, p var2) {
      B2.m16(yawTo(var1.method_73189(), var2.entity().method_73189()), -55.0F);
      if (var1.method_6128()) {
         enter(t.z.CLIMB);
         B2.m13(false, false, false, false, false, false);
         climb(var0, var1, y.MACE_BOT, var2);
      } else {
         double var3 = p.floor(var0.field_1687, var1.method_73189(), var1);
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
            if (++takeoffTries < 3 && session && !aborted) {
               enter(t.z.EQUIP);
            } else {
               abort(var0, var1, "Could not take off");
            }
         }
      }
   }

   private static void climb(class_310 var0, class_746 var1, g var2, p var3) {
      if (!stillThere(var1, var2, var3)) {
         if (!retarget(var0, var1, var2)) {
            landSafely(var0, var1, "Target gone");
         }
      } else if (!avoidance.active() && var1.method_23318() < diveTop(var2, var3) - 4.0 && canPearl(var0, var1, var2, var3.entity())) {
         startPearl();
      } else if (!var1.method_6128()) {
         enter(t.z.FALL);
      } else if (var1.field_5992 && !var1.field_36331) {
         landSafely(var0, var1, "Something in the way");
      } else {
         blocked = var1.field_5976 ? blocked + 1 : 0;
         if (blocked > 20) {
            landSafely(var0, var1, "Something in the way");
         } else if (u.chest(var1).method_63692()) {
            landSafely(var0, var1, "Elytra worn out");
         } else {
            class_243 var4 = var1.method_73189();
            class_243 var5 = var3.feet(20);
            double var6 = horizontal(var4, var5);
            double var8 = diveTop(var2, var3);
            if (!otherSave(var0, var1, var2)) {
               var8 = Math.max(var8, var3.groundY() + (backOnTicks(var1, var2) > 1 ? 19.0 : 14.0));
            }

            double var10 = var8 - var1.method_23318();
            float var12 = var6 > 0.8 ? yawTo(var4, var5) : B2.m46();
            float var13;
            if (avoidance.active()) {
               var12 = avoidance.yaw();
               var13 = !u.boosting(var0, var1) && var1.method_18798().field_1351 < -0.5 ? -15.0F : -55.0F;
            } else if (blocked > 0) {
               var13 = -88.0F;
            } else if (var6 < 6.0 && var10 > 6.0) {
               var12 = var6 > 2.5 ? yawTo(var5, var4) : B2.m46();
               var13 = -68.0F;
            } else if (var6 <= 9.0) {
               var13 = -88.0F;
            } else if (var10 < 3.0 && var6 > 13.0) {
               var13 = (float)class_3532.method_15350(-Math.toDegrees(Math.atan2(var10, 12.0)), -15.0, 12.0);
            } else {
               var13 = (float)class_3532.method_15350(-Math.toDegrees(Math.atan2(Math.max(0.0, var10), var6 - 8.0)), -88.0, -22.0);
            }

            B2.m16(var12, var13);
            B2.m13(false, false, false, false, false, false);
            boolean var14 = rocketWatch(var0, var1);
            if (lagging() && !var14 && var1.method_18798().field_1351 < -0.5) {
               B2.m16(var1.method_36454(), -15.0F);
               B2.m15(true);
            } else {
               B2.m15(avoidance.active() || var1.method_18798().field_1351 < -0.5);
               expected = expectedDamage(var1, var2, var3, var8 - var3.top(), (int)((Math.max(0.0, var10) + var8 - var3.top()) / 1.6), var2.critical.enabled());
               if (!avoidance.active() && var10 <= Math.max(1.0, var1.method_18798().field_1351 * 2.0) && var6 <= 13.0 && diveClearance(var1, var3)) {
                  enter(t.z.DIVE);
                  B2.m15(true);
               } else {
                  if (!var14 && rocketDue(var0, var1) && !fireRocket(var1, var2, false)) {
                     if (!avoidance.active() && var1.method_23318() - var3.top() >= 8.0 && var6 <= 28.0 && diveClearance(var1, var3)) {
                        enter(t.z.DIVE);
                     } else if (var1.method_18798().field_1351 < 0.1) {
                        landSafely(var0, var1, u.find(var1, u::rocket, var2.inventory.enabled()) == -1 ? "Out of rockets" : "Not high enough");
                     }
                  }
               }
            }
         }
      }
   }

   private static void dive(class_310 var0, class_746 var1, g var2, p var3) {
      if (!stillThere(var1, var2, var3)) {
         B2.m15(false);
         if (!retarget(var0, var1, var2)) {
            landSafely(var0, var1, "Target gone");
         }
      } else if (!var1.method_6128()) {
         B2.m15(false);
         enter(t.z.FALL);
      } else {
         boolean var4 = rocketWatch(var0, var1);
         if (!diveClearance(var1, var3)) {
            reattack(var0, var1, var2, "Target above you");
         } else {
            class_243 var5 = var1.method_33571();
            class_243 var6 = var1.method_18798();
            class_243 var7 = diveAim(var3, var5, Math.max(1.2, var6.method_1033()));
            diveLook(var5, var7);
            B2.m13(false, false, false, false, false, false);
            boolean var8 = B2.m17(var1) < 25.0F;
            if (var8 || phaseTicks > 8) {
               B2.m15(false);
            }

            double var9 = p.floor(var0.field_1687, var1.method_73189(), var1);
            double var11 = reach(var1) - 0.1;
            if (!var1.field_5976 && (phaseTicks <= 4 || B2.m29(var0, var1, var5, var3.entity().method_5829()))) {
               if (lagging()) {
                  B2.m16(var1.method_36454(), -15.0F);
                  B2.m15(true);
                  lagDive = true;
               } else if (lagDive) {
                  lagDive = false;
                  reattack(var0, var1, var2, "Lag");
               } else {
                  int var13 = latency(var0, var1) + 3;
                  boolean var14 = var2.critical.enabled();
                  t.n var15 = diveHit(var1, var3, var13, var4, var11, var9, var14);
                  boolean var16 = false;
                  String var17 = "-";
                  if (var15.hits() && var8) {
                     t.n var18 = diveHit(var1, var3, var13 + 1, var4, var11, var9, var14);
                     boolean var19 = var15.ticks() <= var13 + 3;
                     if (!var18.hits()) {
                        var16 = var6.field_1351 < 0.0 || var19;
                     } else if (!var14) {
                        var16 = var19;
                     } else {
                        boolean var20 = var18.crit();

                        for (int var21 = 2; var21 <= 6 && !var20; var21++) {
                           t.n var22 = diveHit(var1, var3, var13 + var21, var4, var11, var9, true);
                           var20 = var22.hits() && var22.crit();
                        }

                        var16 = var15.crit() ? var19 || !var20 && var15.ticks() <= var13 + 5 : var19 && !var20;
                     }

                     if (!otherSave(var0, var1, var2)) {
                        double[] var29 = h.state(var1.method_73189(), var6);
                        boolean var31 = recoverable(var0, var1, var2, var3, var29, 0, var13, var4, var9);
                        diveStep(var29, var3, 1, B2.m46(), var4);
                        boolean var33 = recoverable(var0, var1, var2, var3, var29, 1, var13, var4, var9);
                        var17 = var31 ? (var33 ? "later" : "now") : "never";
                        if (!var31) {
                           reattack(var0, var1, var2, "Too low to let go");
                           return;
                        }

                        var16 = var16 || !var33;
                     }
                  }

                  double var28 = Math.max(0.0, var1.method_23318() - var3.top());
                  int var30 = var15.hits() ? var15.ticks() : var13 + (int)(var5.method_1022(var7) / 1.7);
                  expected = expectedDamage(var1, var2, var3, var15.hits() ? var15.fall() : fall + var28, var30, var15.hits() ? var15.crit() : var14);
                  if (devTrace) {
                     qo.LOGGER
                        .info(
                           String.format(
                              Locale.ROOT,
                              "MACE DIVE up %.1f flat %.1f hit %s in %d fall %.1f crit %s glide %d last %s aimed %s rtt %.1f safe %s",
                              var1.method_23318() - var9,
                              horizontal(var5, var7),
                              var15.hits(),
                              var15.ticks(),
                              var15.fall(),
                              var15.crit(),
                              var13,
                              var16,
                              var8,
                              rtt,
                              var17
                           )
                        );
                  }

                  if (var16) {
                     enter(t.z.RELEASE);
                     pendingRelease(var1, var2);
                     releaseAt = var1.field_6012;
                     releaseGlide = var13;
                     releaseLost = false;
                  } else {
                     class_243 var32 = var7.method_1020(var5);
                     boolean var34 = var14 && var1.method_7261(var30 + 0.5F) > 0.9F;
                     boolean var23 = var15.hits();
                     if (!var4 && var34) {
                        for (int var24 = 1; var24 <= 16 && !var23; var24++) {
                           var23 = diveHit(var1, var3, var13 + var24, false, var11, var9, false).hits();
                        }
                     }

                     boolean var35 = var6.field_1351 > -0.5 || !var23 || !var34;
                     if (!var4 && var35 && var8 && var1.method_36455() > 20.0F && rocketDue(var0, var1) && var5.method_1022(var7) > 6.0) {
                        fireRocket(var1, var2, false);
                     }

                     if (!var15.hits()) {
                        boolean var25 = var6.field_1352 * var32.field_1352 + var6.field_1350 * var32.field_1350 < 0.0
                           && horizontal(var1.method_73189(), var3.entity().method_73189()) > 3.0
                           && var5.field_1351 < var7.field_1351 + 4.0;
                        double var26 = 2.0 + Math.max(0.0, -var6.field_1351) * (var4 ? 4 : latency(var0, var1) + 5);
                        if (var25 || var6.field_1351 < 0.0 && var1.method_23318() - var9 < var26 || phaseTicks > 80) {
                           reattack(var0, var1, var2, "Missed");
                        }
                     }
                  }
               }
            } else {
               reattack(var0, var1, var2, "Something in the way");
            }
         }
      }
   }

   private static void diveLook(class_243 var0, class_243 var1) {
      float[] var2 = diveAngles(var0, var1, B2.m46());
      B2.m16(var2[0], var2[1]);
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
         return new float[]{yawTo(var0, var1), pitchTo(var0, var1)};
      }
   }

   private static t.n diveHit(class_746 var0, p var1, int var2, boolean var3, double var4, double var6, boolean var8) {
      double[] var9 = h.state(var0.method_73189(), var0.method_18798());
      double var10 = fall;
      float var12 = B2.m46();

      for (int var13 = 1; var13 <= 160; var13++) {
         double var14 = var9[1];
         if (var13 <= var2) {
            var12 = diveStep(var9, var1, var13, var12, var3);
         } else {
            h.fall(var9, 0.0, 0.0);
         }

         if (var9[1] < var14) {
            var10 += var14 - var9[1];
         }

         if (var9[4] > -0.5) {
            var10 = Math.min(var10, 1.0);
         }

         if (var9[1] <= var6) {
            return new t.n(false, 0.0, var13, false);
         }

         if (var13 > var2) {
            class_238 var16 = var1.box(var13);
            double var17 = h.reach(var13 - var2, false) * 0.6;
            double var19 = var9[1] + 1.62;
            double var21 = Math.max(0.0, Math.max(var16.field_1323 - var9[0], var9[0] - var16.field_1320) - var17);
            double var23 = Math.max(0.0, Math.max(var16.field_1321 - var9[2], var9[2] - var16.field_1324) - var17);
            double var25 = var19 > var16.field_1325 ? var19 - var16.field_1325 : (var19 < var16.field_1322 ? var16.field_1322 - var19 : 0.0);
            double var27 = var4 - 0.3;
            if (var9[4] < 0.0 && var21 * var21 + var25 * var25 + var23 * var23 <= var27 * var27) {
               double[] var29 = (double[])var9.clone();
               h.fall(var29, 0.0, 0.0);
               boolean var30 = var8 && var29[1] > var6 + 0.05 && var0.method_7261(var13 + 0.5F) > 0.9F;
               return new t.n(true, var10, var13, var30);
            }

            if (var19 < var16.field_1322 - 1.0) {
               return new t.n(false, 0.0, var13, false);
            }
         }
      }

      return new t.n(false, 0.0, 160, false);
   }

   private static float diveStep(double[] var0, p var1, int var2, float var3, boolean var4) {
      class_238 var5 = var1.box(var2);
      class_243 var6 = new class_243(var0[0], var0[1] + 1.62, var0[2]);
      class_243 var7 = new class_243(
         (var5.field_1323 + var5.field_1320) / 2.0, var5.field_1322 + var5.method_17940() * 0.7, (var5.field_1321 + var5.field_1324) / 2.0
      );
      float[] var8 = diveAngles(var6, var7, var3);
      h.glide(var0, var8[0], var8[1], var4);
      return var8[0];
   }

   private static boolean recoverable(class_310 var0, class_746 var1, g var2, p var3, double[] var4, int var5, int var6, boolean var7, double var8) {
      double[] var10 = (double[])var4.clone();
      float var11 = B2.m46();
      int var12 = Math.max(3, var6);

      for (int var13 = 1; var13 <= var12; var13++) {
         var11 = diveStep(var10, var3, var5 + var13, var11, var7);
      }

      int var15 = 1 + backOnTicks(var1, var2) + 1 + Math.max(connectionLatency(var0, var1), (int)Math.ceil(rocketRtt));

      for (int var14 = 0; var14 < var15; var14++) {
         h.fall(var10, 0.0, 0.0);
      }

      return var10[1] >= var8 + 1.5;
   }

   private static int backOnTicks(class_746 var0, g var1) {
      int var2 = var1.chestplate.enabled() ? u.bestChestplate(var0) : -1;
      return var2 != -1 && var2 < 9 ? 1 : 4;
   }

   private static int launchTicks(class_746 var0, g var1) {
      if (u.wearingElytra(var0)) {
         return 1;
      } else {
         return quickWear(var0, u.find(var0, u::elytra, var1.inventory.enabled())) ? 1 : 4;
      }
   }

   private static boolean quickWear(class_746 var0, int var1) {
      return var1 != -1 && var1 < 9 && !var0.method_24828() && var0.method_18798().field_1351 < -0.5;
   }

   private static boolean otherSave(class_310 var0, class_746 var1, g var2) {
      boolean var3 = var2.inventory.enabled();
      return var2.clutch.enabled() && (u.find(var1, u::waterBucket, var3) != -1 && !evaporates(var0, var1) || u.find(var1, u::windCharge, var3) != -1);
   }

   private static void reattack(class_310 var0, class_746 var1, g var2, String var3) {
      B2.m16(var1.method_36454(), -15.0F);
      B2.m15(true);
      if (canPearl(var0, var1, var2, track.entity())) {
         startPearl();
      } else {
         boolean var4 = u.find(var1, u::rocket, var2.inventory.enabled()) != -1;
         boolean var5 = session && devLoop && !aborted || reattacks < 2 && rocketsUsed < 8;
         if (var5 && var4 && var1.method_6128()) {
            reattacks++;
            rocketsUsed = 0;
            passStart = strikeTicks;
            devLast = "again: " + var3;
            enter(t.z.CLIMB);
            climb(var0, var1, var2, track);
         } else {
            landSafely(var0, var1, var3);
         }
      }
   }

   private static void landSafely(class_310 var0, class_746 var1, String var2) {
      B2.m15(false);
      glideDown(var0, var1, var2);
   }

   private static void pendingRelease(class_746 var0, g var1) {
      releaseAt = var0.field_6012;
      releaseGlide = latency(class_310.method_1551(), var0) + 3;
      int var2 = var1.chestplate.enabled() ? u.bestChestplate(var0) : -1;
      if (var2 != -1) {
         pendingWear = var2;
      } else {
         pendingTakeOff = true;
      }
   }

   private static void release(class_310 var0, class_746 var1, p var2) {
      g var3 = y.MACE_BOT;
      B2.m13(false, false, false, false, false, false);
      if (phaseTicks == 1 && !releaseLost && u.wearingElytra(var1)) {
         pendingRelease(var1, var3);
         releaseAt = var1.field_6012;
      }

      if (!var1.method_6128()) {
         B2.m15(false);
         if (!releaseLost) {
            measured(Math.max(1, var1.field_6012 - releaseAt - 2));
         }

         releaseLost = false;
         enter(t.z.FALL);
         fall(var0, var1, var3, var2);
      } else {
         if (!releaseLost && pendingWear == -1 && !pendingTakeOff && !releaseHolds(var0, var1)) {
            releaseLost = true;
            devLast = "release lost";
            int var4 = u.find(var1, u::elytra, false);
            if (!u.wearingElytra(var1) && var4 != -1 && var4 < 9) {
               plan(var4);
            }
         }

         if (releaseLost) {
            B2.m16(var1.method_36454(), -15.0F);
            B2.m15(true);
            if (u.wearingElytra(var1) && pendingUse == -1 && !lagging() && (var1.method_18798().field_1351 > -0.6 || phaseTicks > 12 + latency(var0, var1))) {
               releaseLost = false;
               reattack(var0, var1, var3, "Missed");
               return;
            }
         } else {
            class_243 var5 = var1.method_33571();
            diveLook(var5, diveAim(var2, var5, Math.max(1.2, var1.method_18798().method_1033())));
         }

         if (phaseTicks > 12 + latency(var0, var1)) {
            releaseLost = false;
            B2.m15(false);
            abort(var0, var1, "The elytra stayed open");
         }
      }
   }

   private static boolean releaseHolds(class_310 var0, class_746 var1) {
      p var2 = track;
      if (var2 != null && !lagging() && diveClearance(var1, var2) && overheadPlayer(var0, var1, var2) == null) {
         double var3 = p.floor(var0.field_1687, var1.method_73189(), var1);
         int var5 = var1.field_6012 - releaseAt;
         return var5 > releaseGlide + 1 && var1.method_23318() - var3 < levelOut(var1)
            ? false
            : canStillSmash(var1, var2, reach(var1) - 0.1, var3, Math.max(1, releaseGlide - var5), u.boosting(var0, var1));
      } else {
         return false;
      }
   }

   private static void fall(class_310 var0, class_746 var1, g var2, p var3) {
      boolean var4 = smashTick >= 0 && answeredTick >= smashTick;
      boolean var5 = smashTick >= 0 && (var4 ? strikeTicks - answeredTick < 4 + latency(var0, var1) : strikeTicks - smashTick < 40);
      if (var5 && var1.method_18798().field_1351 > 0.3 && !var1.method_24828()) {
         impulseY = Double.NaN;
         bounced = true;
      }

      boolean var6 = u.windBurst(var1, var1.method_6047()) > 0;
      boolean var7 = smashTick >= 0 && strikeTicks > smashTick && !bounced && (!var6 || var4 && !var5);
      if (!var7 || var1.method_5799() || !next(var0, var1, var2)) {
         if (!var1.method_24828() && !var1.method_5799()) {
            if (var1.method_6128()) {
               enter(t.z.DIVE);
            } else {
               boolean var8 = alive(var3);
               if (var8 || var5 && !bounced) {
                  holdMace(var0, var1, var2, var3);
                  class_243 var9 = var1.method_33571();
                  class_243 var10 = var1.method_18798();
                  class_238 var11 = var3.entity().method_5829();
                  class_243 var12 = var11.method_1005();
                  double var13 = reach(var1) - 0.1;
                  double var15 = p.floor(var0.field_1687, var1.method_73189(), var1);
                  h.m var17 = h.drop(h.state(var1.method_73189(), var10), var1.method_5751(), var11.field_1325 + 1.4, 0, 0.0F, 0.0F, false);
                  int var18 = Math.max(1, var17.ticks());
                  expected = expectedDamage(var1, var2, var3, fall + Math.max(0.0, var1.method_23318() - var17.y()), var18, var2.critical.enabled());
                  double var19 = horizontal(var1.method_73189(), var3.entity().method_73189());
                  float var21 = var19 > 0.9 ? yawTo(var9, var12) : B2.m46();
                  B2.m16(var21, pitchTo(var9, new class_243(var12.field_1352, var11.field_1322 + var11.method_17940() * 0.75, var12.field_1350)));
                  double var22 = Math.sqrt(var11.method_49271(var9));
                  boolean var24 = var22 <= var13 + Math.abs(var10.field_1351) + 0.3;
                  if (var24 && fall >= 2.0) {
                     double[] var25 = h.state(var1.method_73189(), var10);
                     h.fall(var25, 0.0, 0.0);
                     class_243 var26 = new class_243(var25[0], var25[1] + var1.method_5751(), var25[2]);
                     class_243 var27 = var3.box(1).method_1005();
                     B2.m16(yawTo(var26, var27), pitchTo(var26, var27));
                     B2.m45(var1);
                  }

                  boolean var32 = smashTick < 0 || bounced || answeredTick < smashTick && strikeTicks - smashTick > 10;
                  boolean var33 = var8 && var32 && fall >= 2.0 && !var1.method_6128() && maceReady && strikeTicks - smashTick >= 3;
                  if (var33 && var22 <= var13 && clearTo(var0, var1, var9, var11)) {
                     float var34 = var1.method_7261(0.5F);
                     boolean var28 = var2.critical.enabled() && var34 <= 0.9F && var1.method_7261(1.5F) > 0.9F;
                     boolean var29 = var2.critical.enabled() && var1.method_5624();
                     boolean var30 = var2.stunSlam.enabled()
                        && shieldBreakTick < 0
                        && (devShield || var3.entity().method_6039() && facing(var3.entity(), var1));
                     boolean var31 = !var30
                        && (var2.lateHit.enabled() || var28 || var29)
                        && laterSmash(var1, var3, var13, var15, var2.lateHit.enabled() ? 3 : 1);
                     if (!var31) {
                        B2.m16(yawTo(var9, var12), pitchTo(var9, aimPoint(var9, var11)));
                        B2.m45(var1);
                        pendingSmash = true;
                     }
                  }

                  if (pendingSmash) {
                     B2.m13(false, false, false, false, false, false);
                  } else {
                     steer(var1, var3, var18, !var24 || !var2.critical.enabled());
                  }

                  if (!var5 && !pendingSmash && !canStillSmash(var1, var3, var13, var15)) {
                     if ((var1.method_23318() - var15 >= relaunchNeed(var0, var1, var2) || !otherSave(var0, var1, var2)) && next(var0, var1, var2)) {
                        devLast = "again from the air";
                     } else {
                        saveOrLand(var0, var1, var2, var8 ? "Missed" : "Target gone");
                     }
                  } else if (!var5 || !(var1.method_18798().field_1351 <= 0.0) || !(fall < 2.0) || !(var1.method_23318() - var15 < 2.0)) {
                     if (danger(var0, var1, var15) && !var8 && var1.method_18798().field_1351 < 0.0) {
                        saveOrLand(var0, var1, var2, "Target gone");
                     }
                  }
               } else {
                  saveOrLand(var0, var1, var2, "Target gone");
               }
            }
         } else if (var5 && var6 && !var1.method_5799()) {
            B2.m13(false, false, false, false, false, false);
         } else {
            finish(var0, var1, var2);
         }
      }
   }

   private static boolean laterSmash(class_746 var0, p var1, double var2, double var4, int var6) {
      double[] var7 = h.state(var0.method_73189(), var0.method_18798());
      double var8 = var0.method_5751();

      for (int var10 = 1; var10 <= var6; var10++) {
         h.fall(var7, 0.0, 0.0);
         double[] var11 = (double[])var7.clone();
         h.fall(var11, 0.0, 0.0);
         if (var7[1] <= var4 + 1.0 || var11[1] <= var4 + 0.05) {
            return false;
         }

         class_243 var12 = new class_243(var7[0], var7[1] + var8, var7[2]);
         class_238 var13 = var1.box(var10);
         if (Math.sqrt(var13.method_49271(var12)) <= var2 - (0.25 + 0.3 * var10) && var12.field_1351 > var13.field_1322 + 0.2) {
            return true;
         }
      }

      return false;
   }

   private static void steer(class_746 var0, p var1, int var2, boolean var3) {
      class_243 var4 = var1.feet(var2);
      float var5 = var0.method_36454() * (float) (Math.PI / 180.0);
      double var6 = class_3532.method_15374(var5);
      double var8 = class_3532.method_15362(var5);
      boolean var10 = var0.method_5624() && var3;
      int var11 = 0;
      int var12 = 0;
      double var13 = Double.MAX_VALUE;
      class_243 var15 = var0.method_18798();

      for (int var16 = -1; var16 <= 1; var16++) {
         for (int var17 = -1; var17 <= 1; var17++) {
            if (var3 || var16 <= 0) {
               double var18 = Math.sqrt(var16 * var16 + var17 * var17);
               double var20 = (var16 > 0 && var10 ? 0.026F : 0.02F) * 0.98;
               double var22 = 0.0;
               double var24 = 0.0;
               if (var18 > 0.0) {
                  double var26 = var17 / var18 * var20;
                  double var28 = var16 / var18 * var20;
                  var22 = var26 * var8 - var28 * var6;
                  var24 = var28 * var8 + var26 * var6;
               }

               double[] var31 = h.state(var0.method_73189(), var15);

               for (int var27 = 0; var27 < var2; var27++) {
                  h.fall(var31, var22, var24);
               }

               double var32 = Math.hypot(var31[0] - var4.field_1352, var31[2] - var4.field_1350) + (var18 > 0.0 ? 0.02 : 0.0);
               if (var32 < var13) {
                  var13 = var32;
                  var11 = var16;
                  var12 = var17;
               }
            }
         }
      }

      boolean var30 = var11 > 0 && var3;
      B2.m13(var30, var11 < 0, var12 > 0, var12 < 0, false, var30);
   }

   private static boolean canStillSmash(class_746 var0, p var1, double var2, double var4) {
      return canStillSmash(var0, var1, var2, var4, 0, false);
   }

   private static boolean canStillSmash(class_746 var0, p var1, double var2, double var4, int var6, boolean var7) {
      if (var6 == 0 && Math.sqrt(var1.entity().method_5829().method_49271(var0.method_33571())) <= var2) {
         return true;
      } else {
         double[] var8 = h.state(var0.method_73189(), var0.method_18798());
         double var9 = var0.method_5751();
         float var11 = B2.m46();

         for (int var12 = 1; var12 <= 160; var12++) {
            if (var12 <= var6) {
               var11 = diveStep(var8, var1, var12, var11, var7);
            } else {
               h.fall(var8, 0.0, 0.0);
            }

            if (var8[1] <= var4) {
               return false;
            }

            if (var12 > var6) {
               class_238 var13 = var1.box(var12);
               double var14 = h.reach(var12 - var6, false);
               double var16 = Math.max(0.0, Math.max(var13.field_1323 - var8[0], var8[0] - var13.field_1320) - var14);
               double var18 = Math.max(0.0, Math.max(var13.field_1321 - var8[2], var8[2] - var13.field_1324) - var14);
               double var20 = var8[1] + var9;
               double var22 = var20 > var13.field_1325 ? var20 - var13.field_1325 : (var20 < var13.field_1322 ? var13.field_1322 - var20 : 0.0);
               if (var8[4] < 0.0 && var16 * var16 + var22 * var22 + var18 * var18 <= var2 * var2) {
                  return true;
               }

               if (var20 < var13.field_1322 - 1.0 && var8[4] < 0.0) {
                  return false;
               }
            }
         }

         return false;
      }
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

   private static boolean clearTo(class_310 var0, class_746 var1, class_243 var2, class_238 var3) {
      if (var3.method_1006(var2)) {
         return true;
      } else {
         class_243 var4 = aimPoint(var2, var3);
         return var0.field_1687.method_17742(new class_3959(var2, var4, class_3960.field_17558, class_242.field_1348, var1)).method_17783()
            == class_240.field_1333;
      }
   }

   private static void holdMace(class_310 var0, class_746 var1, g var2, p var3) {
      class_1799 var4 = var1.method_6047();
      if (!maceReady || !u.mace(var4)) {
         double var5 = method == t.v.ELYTRA ? var2.height.get() : 7.0;
         if (method == t.v.PEARL) {
            var5 = Math.max(var5, (pearlDestination == null ? var1.method_23318() : pearlDestination.field_1351) - var3.top());
         }

         int var7 = u.bestMace(var1, var3.entity(), var5, var2.bestMace.enabled(), var2.inventory.enabled());
         if (var7 == -1) {
            if (u.mace(var4)) {
               maceReady = true;
            }
         } else {
            var7 = u.toHand(var0, var1, var7, returnSlot);
            if (var7 == -1) {
               maceReady = false;
            } else {
               u.select(var1, var7);
               maceReady = true;
            }
         }
      }
   }

   private static void smash(class_310 var0, class_746 var1) {
      p var2 = track;
      if (var2 != null) {
         class_1309 var3 = var2.entity();
         class_3966 var4 = pickTarget(var1, var3);
         if (var4 != null && !B2.m5(var1) && (var3.method_5829().method_1006(var1.method_33571()) || B2.m6(var1, var3))) {
            M1702 var5 = (M1702)var0;
            if (var5.uwuclient$missTime() <= 0 && !var1.method_3144() && !var1.method_6115() && !var0.field_1761.method_2923()) {
               g var6 = y.MACE_BOT;
               boolean var7 = devShield && shieldBreakTick < 0 || var3.method_6039() && facing(var3, var1);
               int var8 = var7 && var6.stunSlam.enabled() ? hotbar(var1, u::shieldBreaker) : -1;
               if (var8 == -1 || strikeTicks - shieldBreakTick > 3 + latency(var0, var1)) {
                  smashHealth = x.left(var3);
                  class_239 var9 = var0.field_1765;

                  try {
                     if (var8 != -1) {
                        u.select(var1, var8);
                        var0.field_1765 = var4;
                        var5.uwuclient$startAttack();
                        shieldBreakTick = strikeTicks;
                        maceReady = false;
                        return;
                     }

                     var0.field_1765 = var4;
                     var5.uwuclient$startAttack();
                  } finally {
                     var0.field_1765 = var9;
                  }

                  smashes++;
                  devSmashes++;
                  smashTick = strikeTicks;
                  bounced = false;
                  fall = 0.0;
                  impulseY = var1.method_23318();
                  dealtAt = 0L;
                  devLast = String.format(Locale.ROOT, "smash %d expected %.1f stun %s", smashes, expected, var8 != -1);
               }
            }
         }
      }
   }

   private static class_3966 pickTarget(class_746 var0, class_1309 var1) {
      if (var0.method_76762(1.0F, var0) instanceof class_3966 var3 && var3.method_17782() == var1) {
         return var3;
      } else {
         return var1.method_5829().method_1006(var0.method_33571()) ? new class_3966(var1, var0.method_33571()) : null;
      }
   }

   private static boolean facing(class_1309 var0, class_746 var1) {
      class_243 var2 = class_243.method_1030(0.0F, var0.method_5791());
      class_243 var3 = var1.method_73189().method_1020(var0.method_73189());
      class_243 var4 = new class_243(var3.field_1352, 0.0, var3.field_1350);
      return var4.method_1027() < 1.0E-4 ? true : Math.acos(class_3532.method_15350(var4.method_1029().method_1026(var2), -1.0, 1.0)) <= 1.7207963267948965;
   }

   private static int hotbar(class_746 var0, Predicate<class_1799> var1) {
      class_1661 var2 = var0.method_31548();

      for (int var3 = 0; var3 < 9; var3++) {
         class_1799 var4 = var2.method_5438(var3);
         if (!var4.method_7960() && var1.test(var4) && !var0.method_7357().method_7904(var4)) {
            return var3;
         }
      }

      return -1;
   }

   private static void watchDamage() {
      p var0 = track;
      if (var0 != null && smashTick >= 0 && strikeTicks - smashTick <= 40) {
         double var1 = var0.entity().method_5805() ? x.left(var0.entity()) : 0.0;
         if (var1 < smashHealth - 0.01) {
            if (answeredTick < smashTick) {
               answeredTick = strikeTicks;
               measured(strikeTicks - smashTick);
            }

            dealt = (float)(smashHealth - var1);
            dealtAt = System.nanoTime();
         }
      }
   }

   private static boolean danger(class_310 var0, class_746 var1, double var2) {
      return !var1.method_6059(class_1294.field_5906) && !waterBelow(var0, var1) ? fallDamage(var1, var2) > 0.5 : false;
   }

   private static double fallDamage(class_746 var0, double var1) {
      double var3 = fall + Math.max(0.0, var0.method_23318() - var1);
      if (!Double.isNaN(impulseY)) {
         var3 = Math.min(var3, Math.max(0.0, impulseY - var1));
      }

      double var5 = var0.method_45325(class_5134.field_49079);
      double var7 = var0.method_45325(class_5134.field_49077);
      return Math.floor((var3 - var5) * var7);
   }

   private static boolean evaporates(class_310 var0, class_746 var1) {
      return Boolean.TRUE.equals(var0.field_1687.method_75728().method_75697(class_12206.field_63755, var1.method_24515()));
   }

   private static boolean waterBelow(class_310 var0, class_746 var1) {
      class_243 var2 = var1.method_73189();
      class_3965 var3 = var0.field_1687
         .method_17742(new class_3959(var2, var2.method_1031(0.0, -64.0, 0.0), class_3960.field_17558, class_242.field_1347, var1));
      if (var3.method_17783() == class_240.field_1333) {
         return false;
      } else {
         class_2338 var4 = class_2338.method_49638(var3.method_17784().method_1023(0.0, 0.01, 0.0));
         return var0.field_1687.method_8316(var4).method_15767(class_3486.field_15517);
      }
   }

   private static void saveOrLand(class_310 var0, class_746 var1, g var2, String var3) {
      double var4 = p.floor(var0.field_1687, var1.method_73189(), var1);
      if (var2.clutch.enabled() && danger(var0, var1, var4)) {
         devLast = "save: " + var3;
         save = t.m.NONE;
         enter(t.z.CLUTCH);
         clutch(var0, var1, var2);
      } else {
         enter(t.z.FINISH);
      }
   }

   private static void clutch(class_310 var0, class_746 var1, g var2) {
      if (!var1.method_24828() && !var1.method_5799()) {
         if (var1.method_6128()) {
            enter(t.z.LAND);
            land(var0, var1, var2);
         } else {
            double var3 = p.floor(var0.field_1687, var1.method_73189(), var1);
            if (!danger(var0, var1, var3)) {
               B2.m13(false, false, false, false, false, false);
            } else {
               boolean var5 = var2.inventory.enabled();
               double var6 = var1.method_23318() - var3;
               double var8 = var1.method_18798().field_1351;
               if (save == t.m.ELYTRA) {
                  B2.m16(var1.method_36454(), -5.0F);
                  B2.m13(false, false, false, false, strikeTicks - saveTick >= 1 && !B2.m44(), false);
                  if (strikeTicks - saveTick > 6) {
                     save = t.m.NONE;
                  }
               } else {
                  boolean var10 = u.wearingElytra(var1);
                  int var11 = var10 ? -1 : u.find(var1, u::elytra, var5);
                  if (allowed(t.m.ELYTRA) && (var10 || var11 != -1) && var6 >= elytraNeed(var8)) {
                     save = t.m.ELYTRA;
                     saveTick = strikeTicks;
                     pendingWear = var11;
                     B2.m13(false, false, false, false, false, false);
                     B2.m16(var1.method_36454(), -5.0F);
                  } else {
                     B2.m16(var1.method_36454(), 90.0F);
                     B2.m13(false, false, false, false, false, false);
                     int var12 = !evaporates(var0, var1) && allowed(t.m.WATER) ? u.find(var1, u::waterBucket, var5) : -1;
                     if (var12 != -1 && save != t.m.WIND) {
                        double var19 = var1.method_33571().field_1351 - var3;
                        double var15 = var19 + var8;
                        double var17 = var1.method_55754() - 0.3;
                        if (var19 <= var17 && (var1.method_23318() + var8 - var3 < 1.2 || var15 <= var17 - 1.0)) {
                           B2.m45(var1);
                           plan(var12);
                           save = t.m.WATER;
                           saveTick = strikeTicks;
                           waterAt = class_2338.method_49637(var1.method_23317(), var3 + 0.01, var1.method_23321());
                        }
                     } else {
                        int var13 = allowed(t.m.WIND) ? u.find(var1, u::windCharge, var5) : -1;
                        if (var13 != -1 && save != t.m.WATER && windClutchNow(var1.method_23318(), var8, var1.method_5751(), var3)) {
                           B2.m45(var1);
                           plan(var13);
                           save = t.m.WIND;
                           saveTick = strikeTicks;
                        }
                     }
                  }
               }
            }
         }
      } else if (save == t.m.WATER && waterAt != null) {
         enter(t.z.PICKUP);
      } else {
         finish(var0, var1, var2);
      }
   }

   private static double elytraNeed(double var0) {
      double[] var2 = new double[]{0.0, 0.0, 0.0, 0.0, var0, 0.0};
      h.fall(var2, 0.0, 0.0);
      h.fall(var2, 0.0, 0.0);

      for (int var3 = 0; var3 < 60 && var2[4] < -0.45; var3++) {
         h.glide(var2, 0.0F, -5.0F, false);
      }

      return -var2[1] + 3.0;
   }

   private static boolean windClutchNow(double var0, double var2, double var4, double var6) {
      double var8 = var0 + var4;
      double var10 = -1.5 + var2;
      int var12 = Math.max(0, (int)Math.round(rtt / 2.0));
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
            return true;
         }

         if (var8 <= var6) {
            double var19 = var13[Math.max(0, var18 - var12)] - var6;
            return var19 <= 2.0 || var14 + var16 - var6 <= 0.8;
         }
      }

      return false;
   }

   private static void land(class_310 var0, class_746 var1, g var2) {
      if (var1.method_24828() || var1.method_5799() || var1.method_6101()) {
         finish(var0, var1, var2);
      } else if (!var1.method_6128()) {
         if (phaseTicks > 8 || fall > 2.5) {
            enter(t.z.CLUTCH);
            save = t.m.NONE;
         }
      } else {
         p var3 = track;
         boolean var4 = u.find(var1, u::rocket, var2.inventory.enabled()) != -1;
         if (session && devLoop && !aborted && var4) {
            if (var3 != null && stillThere(var1, var2, var3)) {
               passStart = strikeTicks;
               rocketsUsed = 0;
               devLast = "on at it";
               enter(t.z.CLIMB);
               return;
            }

            if (retarget(var0, var1, var2)) {
               return;
            }
         }

         boolean var5 = session && devLoop && !aborted && var3 != null && stillThere(var1, var2, var3);
         if (var5 && var1.method_23318() - var3.top() >= 8.0 && horizontal(var1.method_73189(), var3.entity().method_73189()) <= 28.0) {
            passStart = strikeTicks;
            devLast = "dive without rockets";
            enter(t.z.DIVE);
         } else {
            double var6 = p.floor(var0.field_1687, var1.method_73189(), var1);
            double var8 = var1.method_23318() - var6;
            double var10 = var1.method_18798().field_1351;
            B2.m13(false, false, false, false, false, false);
            boolean var12 = rocketWatch(var0, var1);
            if (!var12 && fall > 2.5 && var10 < -0.5) {
               if (u.find(var1, u::rocket, var2.inventory.enabled()) != -1) {
                  B2.m16(B2.m46(), -60.0F);
                  if (rocketDue(var0, var1) && B2.m17(var1) < 30.0F) {
                     fireRocket(var1, var2, true);
                  }
               } else if (var8 < levelOut(var1)) {
                  if (u.wearingElytra(var1)) {
                     pendingRelease(var1, var2);
                  }
               } else {
                  B2.m16(B2.m46(), -25.0F);
               }
            } else if (var12) {
               boolean var16 = var8 < 8.0;
               B2.m16(B2.m46() + (var16 ? 0.0F : 14.0F), var16 ? -60.0F : 0.0F);
            } else {
               float var13;
               if (var8 <= 5.0) {
                  var13 = var10 < -0.45 ? -22.0F : -12.0F;
               } else if (var8 <= 12.0) {
                  var13 = var10 < -0.9 ? -6.0F : 14.0F;
               } else {
                  var13 = var10 < -1.4 ? 10.0F : 32.0F;
               }

               float var14 = B2.m46() + (var8 > 4.0 ? 7.0F : 0.0F);
               if (var5 && horizontal(var1.method_73189(), var3.entity().method_73189()) > 2.0) {
                  var14 = yawTo(var1.method_73189(), var3.entity().method_73189());
               }

               class_243 var15 = var1.method_33571().method_1019(class_243.method_1030(0.0F, var1.method_36454()).method_1021(6.0));
               if (var0.field_1687.method_17742(new class_3959(var1.method_33571(), var15, class_3960.field_17558, class_242.field_1348, var1)).method_17783()
                  != class_240.field_1333) {
                  var14 += 35.0F;
               }

               B2.m16(var14, var13);
               if (phaseTicks > 600) {
                  hardStop();
               }
            }
         }
      }
   }

   private static double relaunchNeed(class_310 var0, class_746 var1, g var2) {
      double[] var3 = h.state(var1.method_73189(), var1.method_18798());
      double var4 = var3[1];
      int var6 = launchTicks(var1, var2) + 1 + latency(var0, var1);

      for (int var7 = 0; var7 < var6; var7++) {
         h.fall(var3, 0.0, 0.0);
      }

      return var4 - var3[1] + 3.0;
   }

   private static double levelOut(class_746 var0) {
      double[] var1 = h.state(var0.method_73189(), var0.method_18798());
      double var2 = var1[1];

      for (int var4 = 0; var4 < 60 && var1[4] < -0.45; var4++) {
         h.glide(var1, var0.method_36454(), -25.0F, false);
      }

      return var2 - var1[1] + 2.0;
   }

   private static void pickUp(class_310 var0, class_746 var1) {
      class_2338 var2 = waterAt;
      B2.m13(false, false, false, false, false, false);
      if (var2 != null && phaseTicks <= 16 && (phaseTicks < 2 || var0.field_1687.method_8316(var2).method_15771())) {
         lookAt(var1, new class_243(var2.method_10263() + 0.5, var2.method_10264() + 0.4, var2.method_10260() + 0.5));
         if (phaseTicks >= 2 && pendingUse == -1) {
            int var3 = u.find(var1, u::emptyBucket, false);
            if (var3 == -1) {
               waterAt = null;
               finish(var0, var1, y.MACE_BOT);
               return;
            }

            B2.m45(var1);
            plan(var3);
         }
      } else {
         waterAt = null;
         finish(var0, var1, y.MACE_BOT);
      }
   }

   private static void glideDown(class_310 var0, class_746 var1, String var2) {
      devLast = "glide down: " + var2;
      if (!var2.equals("Target gone")) {
         notify(var2);
      }

      enter(t.z.LAND);
   }

   private static void abort(class_310 var0, class_746 var1, String var2) {
      clearPending();
      aborted = true;
      notify(var2);
      devLast = "abort: " + var2;
      if (phase != t.z.PEARL_CATCH || pearlThrowTick < 0) {
         if (var1.method_6128()) {
            enter(t.z.LAND);
         } else if (!var1.method_24828()) {
            saveOrLand(var0, var1, y.MACE_BOT, var2);
         } else {
            enter(t.z.FINISH);
            finish(var0, var1, y.MACE_BOT);
         }
      }
   }

   private static void finish(class_310 var0, class_746 var1, g var2) {
      if (phase != t.z.FINISH) {
         enter(t.z.FINISH);
      }

      B2.m13(false, false, false, false, false, false);
      if (!var1.method_24828() && !var1.method_5799() && phaseTicks < 40) {
         double var6 = p.floor(var0.field_1687, var1.method_73189(), var1);
         if (var2.clutch.enabled() && danger(var0, var1, var6)) {
            enter(t.z.CLUTCH);
         }
      } else if (!var1.method_6128() || phaseTicks >= 40 || var1.method_6101()) {
         if (!pearlFlying(var0, var1)) {
            if (!next(var0, var1, var2)) {
               if (startChest == 2 && u.wearingElytra(var1) && var2.chestplate.enabled()) {
                  int var3 = u.bestChestplate(var1);
                  if (var3 != -1 && !u.wear(var0, var1, var3)) {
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
   }

   public static void stop() {
      hardStop();
   }

   private static void hardStop() {
      stopQuietly();
      requested = false;
   }

   private static void stopQuietly() {
      B2.m42(class_310.method_1551());
      session = false;
      phase = t.z.IDLE;
      phaseTicks = 0;
      releaseLost = false;
      lagDive = false;
      avoidance.reset();
      track = null;
      method = null;
      save = t.m.NONE;
      waterAt = null;
      maceReady = false;
      expected = 0.0;
      lethal = false;
      clearPearl();
      pearlRetryAt = 0;
      clearPending();
      B2.m10();
   }

   private static void plan(int var0) {
      pendingUse = var0;
   }

   private static boolean use(class_310 var0, class_746 var1, int var2) {
      if (var2 == 40) {
         class_1799 var7 = var1.method_6079().method_7972();
         boolean var8 = u.use(var0, var1, class_1268.field_5810);
         pearlUsed(var1, var7, var8);
         if (devTrace) {
            qo.LOGGER.info("MACE USE off hand {} used {}", var1.method_6079(), var8);
         }

         return true;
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
            class_1799 var5 = var1.method_6047().method_7972();
            boolean var6 = u.use(var0, var1, class_1268.field_5808);
            pearlUsed(var1, var5, var6);
            if (devTrace) {
               qo.LOGGER.info("MACE USE slot {} (from {}) {} used {} pitch {}", new Object[]{var4, var2, var1.method_6047(), var6, var1.method_36455()});
            }

            if (var4 != var3 && u.mace(u.item(var1, var3))) {
               maceReady = false;
            }

            return true;
         }
      }
   }

   static double diveTop(g var0, p var1) {
      double var2 = Math.max(var1.top(), var1.box(6).field_1325) - var1.groundY() + 10.0;
      return var1.groundY() + Math.max(var0.height.get(), var2);
   }

   private static boolean diveClearance(class_746 var0, p var1) {
      return j.above(var0.method_23318(), var0.method_23318() + Math.max(0.0, var0.method_18798().field_1351) * 3.0, var1.top(), var1.box(3).field_1325);
   }

   private static class_243 diveAim(p var0, class_243 var1, double var2) {
      class_238 var4 = var0.entity().method_5829();
      class_243 var5 = new class_243(
         (var4.field_1323 + var4.field_1320) / 2.0, var4.field_1322 + var4.method_17940() * 0.7, (var4.field_1321 + var4.field_1324) / 2.0
      );

      for (int var6 = 0; var6 < 2; var6++) {
         int var7 = (int)Math.min(40.0, var1.method_1022(var5) / var2);
         class_238 var8 = var0.box(var7);
         var5 = new class_243((var8.field_1323 + var8.field_1320) / 2.0, var8.field_1322 + var8.method_17940() * 0.7, (var8.field_1321 + var8.field_1324) / 2.0);
      }

      return var5;
   }

   private static boolean rocketWatch(class_310 var0, class_746 var1) {
      boolean var2 = u.boosting(var0, var1);
      if (var2 && !rocketSeen && rocketTick >= 0) {
         int var3 = strikeTicks - rocketTick;
         measured(var3);
         rocketRtt = var3 > rocketRtt ? var3 : rocketRtt * 0.75 + var3 * 0.25;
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
         return rocketSeen ? strikeTicks - rocketTick > 2 : strikeTicks - rocketTick > 20 + 2 * latency(var0, var1);
      }
   }

   private static boolean fireRocket(class_746 var0, g var1, boolean var2) {
      int var3 = u.find(var0, u::rocket, var1.inventory.enabled());
      if (var3 != -1 && (rocketsUsed < 8 || var2)) {
         plan(var3);
         rocketsUsed++;
         rocketTick = strikeTicks;
         rocketSeen = false;
         return true;
      } else {
         return false;
      }
   }

   private static boolean alive(p var0) {
      class_1309 var1 = var0.entity();
      return var1.method_5805() && !var1.method_31481() && var1.field_6213 == 0;
   }

   private static double expectedDamage(class_746 var0, g var1, p var2, double var3, int var5, boolean var6) {
      class_1799 var7 = var0.method_6047();
      if (!u.mace(var7)) {
         int var8 = u.bestMace(var0, var2.entity(), Math.max(3.0, var3), var1.bestMace.enabled(), var1.inventory.enabled());
         var7 = u.item(var0, var8);
      }

      if (var7.method_7960()) {
         return 0.0;
      } else {
         float var14 = var0.method_7261(Math.max(0, var5) + 0.5F);
         boolean var9 = var6 && var14 > 0.9F;
         double var10 = x.raw(var0, var7, Math.max(0.0, var3), var14, var9);
         double var12 = x.taken(var0, var7, var2.entity(), var10);
         lethal = var12 >= x.left(var2.entity());
         return var12;
      }
   }

   private static double reach(class_746 var0) {
      return var0.method_76693().method_76739(var0);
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
      rtt = var0 > rtt ? var0 : rtt * 0.75 + var0 * 0.25;
   }

   private static boolean serverKeepsUp(class_310 var0) {
      if (rtt > 2.5) {
         return false;
      } else {
         class_1132 var1 = var0.method_1576();
         return var1 == null || var1.method_54832() < 45.0F;
      }
   }

   private static void lookAt(class_746 var0, class_243 var1) {
      class_243 var2 = var0.method_33571();
      B2.m16(yawTo(var2, var1), pitchTo(var2, var1));
   }

   static double horizontal(class_243 var0, class_243 var1) {
      double var2 = var0.field_1352 - var1.field_1352;
      double var4 = var0.field_1350 - var1.field_1350;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   static float yawTo(class_243 var0, class_243 var1) {
      return (float)(class_3532.method_15349(var1.field_1350 - var0.field_1350, var1.field_1352 - var0.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   static float pitchTo(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      return (float)(-(class_3532.method_15349(var4, Math.sqrt(var2 * var2 + var6 * var6)) * 180.0F / (float)Math.PI));
   }

   private static void notify(String var0) {
      d.push("Mace Bot", var0, "hammer", false);
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "mannequins":
            devMannequins = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "shield":
            devShield = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "windjump":
            windJumpOffset = Integer.parseInt(var1[1]);
            break;
         case "saves":
            devSaves = var1.length < 2 ? "all" : var1[1];
            break;
         case "trace":
            devTrace = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "loop":
            devLoop = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "pearlmiss":
            devPearlMiss = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "start":
            requested = true;
            break;
         default:
            qo.LOGGER
               .info(
                  "Mace Bot: phase {} method {} tick {} fall {} smashes {} expected {} last '{}'",
                  new Object[]{
                     phase, method, strikeTicks, String.format(Locale.ROOT, "%.2f", fall), devSmashes, String.format(Locale.ROOT, "%.1f", expected), devLast
                  }
               );
      }
   }

   static boolean devMannequins() {
      return devMannequins;
   }

   private static boolean allowed(t.m var0) {
      return devSaves.equals("all") || devSaves.contains(var0.name().toLowerCase(Locale.ROOT));
   }

   private static void trace(class_746 var0) {
      if (devTrace && phase != t.z.IDLE) {
         class_243 var1 = var0.method_18798();
         p var2 = track;
         long var3 = System.nanoTime();
         long var5 = devTraceAt == 0L ? 0L : (var3 - devTraceAt) / 1000000L;
         devTraceAt = var3;
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "MACE TICK %d %s x%.2f y%.2f z%.2f v(%.2f %.2f %.2f) fall %.2f rtt %.1f gliding %s ground %s view %.0f/%.0f keys %s%s%s%s%s%s target x%.2f z%.2f dt %d%s%s%s chest %s age %d",
                  strikeTicks,
                  phase,
                  var0.method_23317(),
                  var0.method_23318(),
                  var0.method_23321(),
                  var1.field_1352,
                  var1.field_1351,
                  var1.field_1350,
                  fall,
                  rtt,
                  var0.method_6128(),
                  var0.method_24828(),
                  var0.method_36454(),
                  var0.method_36455(),
                  B2.m32('W'),
                  B2.m32('S'),
                  B2.m32('A'),
                  B2.m32('D'),
                  B2.m32('J'),
                  B2.m32('R'),
                  var2 == null ? Double.NaN : var2.entity().method_23317(),
                  var2 == null ? Double.NaN : var2.entity().method_23321(),
                  var5,
                  lagging() ? " lagging" : "",
                  releaseLost ? " lost" : "",
                  pearlFlying(class_310.method_1551(), var0) ? " pearl " + (var0.field_6012 - pearlThrowTick) : "",
                  u.chest(var0).method_7909(),
                  var0.field_6012
               )
            );
      }
   }

   public static int devSmashes() {
      return devSmashes;
   }

   public static int devStrikes() {
      return devStrikes;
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

   record e(String status, t.v method, double height, double planned, double expected, boolean lethal, int smashes, float dealt, t.m save) {
   }

   static enum m {
      NONE,
      ELYTRA,
      WATER,
      WIND;
   }

   private record n(boolean hits, double fall, int ticks, boolean crit) {
   }

   static enum v {
      ELYTRA,
      WIND,
      PEARL;
   }

   static enum z {
      IDLE("Ready"),
      APPROACH("Closing in"),
      WIND_AIM("Aiming down"),
      WIND_LIFT("Launching"),
      EQUIP("Elytra on"),
      TAKEOFF("Taking off"),
      CLIMB("Climbing"),
      DIVE("Diving"),
      RELEASE("Elytra off"),
      FALL("Falling"),
      CLUTCH("Saving the landing"),
      LAND("Gliding down"),
      PEARL_AIM("Pearl ready"),
      PEARL_CATCH("Catching pearl"),
      PEARL_ROUTE("Above target"),
      PICKUP("Water back"),
      FINISH("Done");

      final String label;

      private z(String var3) {
         this.label = var3;
      }
   }
}
