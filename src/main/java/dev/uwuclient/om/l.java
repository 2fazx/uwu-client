package dev.uwuclient.om;

import dev.uwuclient.qf;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.h.u;
import dev.uwuclient.loader.api.winter.B2;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class l {
   private static final double SINK = 0.04;
   private static final int AHEAD = 192;
   private static final int STEP = 8;
   private static final double CLIMB_SLOPE = 0.3;
   private static final float SAFE_DIVE = 32.0F;
   private static final double FLARE_AT = 2.6;
   private static final double CIRCLE = 13.0;
   private static final int LOW_ELYTRA = 12;
   private static class_746 owner;
   private static class_638 level;
   private static boolean armed;
   private static l.b phase = l.b.IDLE;
   private static int phaseTicks;
   private static boolean holding;
   private static boolean landHere;
   private static int attempts;
   private static int surfacing;
   private static int landClock;
   private static double altitude = Double.NaN;
   private static int pullUp;
   private static int airTicks;
   private static int glideTicks;
   private static boolean warnedRockets;
   private static int rocketTick = -1;
   private static boolean rocketSeen;
   private static int rockets;
   private static int backSlot = -1;
   private static int backFrom = -1;
   private static int backAt;
   private static final p flightSlot = new p();
   private static class_490 refillScreen;
   private static class_437 refillAside;
   private static int refillFrom;
   private static int refillTo;
   private static int refillOpened;
   private static int refillClicked = -1;
   private static boolean flyHeld;
   private static boolean quiet;
   private static final double[] AT = new double[3];
   public static final String TOOK_OVER = "You took over";
   private static double[] guest;
   private static t guestCamera;
   private static l.x guestBoost;
   private static String guestWord = "";

   private l() {
   }

   public static d module() {
      return y.AUTO_ELYTRA;
   }

   public static void init() {
      if (qf.allows("auto_elytra")) {
         ClientTickEvents.START_CLIENT_TICK.register(l::tick);
         dev.uwuclient.o8.y.init();
      }
   }

   public static boolean armed() {
      return armed && guest == null && module().enabled() && module().autopilot();
   }

   public static void guest(class_310 var0, double var1, double var3, t var5, l.x var6) {
      if (var0.field_1724 != null) {
         if (guest == null && armed) {
            stop(null);
         }

         boolean var7 = guest != null && armed;
         if (!var7) {
            flightSlot.reset();
            backSlot = -1;
         }

         guest = new double[]{var1, var3};
         guestCamera = var5;
         guestBoost = var6;
         guestWord = "";
         attempts = 0;
         landClock = 0;
         landHere = false;
         if (!var7) {
            armed = true;
            surfacing = 0;
            altitude = Double.NaN;
            warnedRockets = false;
            enter(l.b.IDLE);
         } else {
            if (phase == l.b.LAND || phase == l.b.FLARE) {
               enter(l.b.CLIMB);
            }
         }
      }
   }

   public static boolean guestFlying() {
      return guest != null && armed;
   }

   public static String guestWord() {
      return guestWord;
   }

   public static void guestOff() {
      if (guest != null) {
         stop(null);
      }
   }

   private static void say(String var0, String var1, boolean var2) {
      if (guest == null) {
         dev.uwuclient.o.d.push("Auto Elytra", var0, var1, var2);
      }
   }

   private static boolean shut(class_310 var0) {
      return var0.field_1755 != null && (guest == null || !B2.m20(var0));
   }

   private static boolean deep(d var0) {
      return guest != null || var0.refill.get();
   }

   private static double near(d var0) {
      return guest != null ? 3.0 : var0.arrive.get();
   }

   private static double height(d var0) {
      return guest != null ? 24.0 : var0.height.get();
   }

   private static double pace(d var0) {
      return guest != null ? 30.0 : var0.speed.get();
   }

   public static l.b phase() {
      return armed() ? phase : null;
   }

   public static boolean landing() {
      return armed() && module().land.get() && !landHere;
   }

   public static int rocketsLeft(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      int var2 = 0;
      int var3 = deep(module()) ? 36 : 9;

      for (int var4 = 0; var4 < var3; var4++) {
         class_1799 var5 = var1.method_5438(var4);
         if (u.rocket(var5)) {
            var2 += var5.method_7947();
         }
      }

      class_1799 var6 = var1.method_5438(40);
      return u.rocket(var6) ? var2 + var6.method_7947() : var2;
   }

   static void enabled() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null && var0.field_1687 != null && module().switchedOn() && module().autopilot()) {
         arm(var0, false);
      }
   }

   static void disabled() {
      stop(null);
      refillAbort(class_310.method_1551());
   }

   public static void destinationChanged() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null && module().switchedOn() && module().autopilot()) {
         arm(var0, true);
      }
   }

   public static void quietly(Runnable var0) {
      boolean var1 = quiet;
      quiet = true;

      try {
         var0.run();
      } finally {
         quiet = var1;
      }
   }

   public static boolean arm(class_310 var0, boolean var1) {
      d var2 = module();
      if (quiet || !var2.enabled() || !var2.autopilot()) {
         return false;
      } else if (dev.uwuclient.o8.y.destination() == null) {
         if (!var1) {
            dev.uwuclient.o.d.push("Auto Elytra", "Type coordinates first, or /flyto x z", "map-pin", false);
         }

         return false;
      } else {
         guestOff();
         if (!armed) {
            armed = true;
            surfacing = 0;
            landClock = 0;
            enter(l.b.IDLE);
            landHere = false;
            attempts = 0;
            altitude = Double.NaN;
            warnedRockets = false;
            dev.uwuclient.o.d.push("Auto Elytra", "Flying there. Move to take over", "rocket", true);
         } else if (attempts > 0 || landHere || landClock > 0 || phase == l.b.LAND || phase == l.b.FLARE) {
            attempts = 0;
            landClock = 0;
            landHere = false;
            if (phase == l.b.LAND || phase == l.b.FLARE) {
               enter(l.b.CLIMB);
            }
         }

         return true;
      }
   }

   public static void stop(String var0) {
      boolean var1 = armed;
      armed = false;
      enter(l.b.IDLE);
      landHere = false;
      pullUp = 0;
      surfacing = 0;
      release();
      if (var1 && var0 != null) {
         say(var0, "hand", false);
      }

      if (guest != null) {
         guest = null;
         guestBoost = null;
         guestWord = var0 == null ? "" : var0;
      }
   }

   private static void release() {
      if (holding) {
         holding = false;
         if (!dev.uwuclient.h.t.driving()) {
            B2.m10();
         }
      }
   }

   private static void enter(l.b var0) {
      phase = var0;
      phaseTicks = 0;
      airTicks = 0;
   }

   private static void tick(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 != owner || var0.field_1687 != level) {
         armed = false;
         enter(l.b.IDLE);
         holding = false;
         rocketTick = -1;
         rocketSeen = false;
         backSlot = -1;
         refillScreen = null;
         refillClicked = -1;
         surfacing = 0;
         guest = null;
         guestBoost = null;
         owner = var1;
         level = var0.field_1687;
      }

      if (var1 != null && var0.field_1687 != null && var0.field_1761 != null) {
         d var2 = module();
         pollFlyKey(var0, var2);
         if (!var2.enabled() && guest == null) {
            if (armed || holding) {
               stop(null);
            }

            if (refillScreen != null) {
               refillAbort(var0);
            }
         } else {
            switchBack(var1);
            boolean var3 = u.boosting(var0, var1);
            if (var3) {
               rocketSeen = true;
            }

            glideTicks = var1.method_6128() ? glideTicks + 1 : 0;
            if (refillScreen != null) {
               refillTick(var0, var1);
               if (holding) {
                  B2.m13(false, false, false, false, false, false);
                  B2.m30(var0);
               }
            } else if (dev.uwuclient.h.t.driving()) {
               holding = false;
            } else if (!var2.autopilot() && guest == null) {
               release();
               armed = false;
               fireworks(var0, var1, var2, var3);
            } else if (!armed) {
               if (surfacing > 0) {
                  surface(var0, var1);
               } else {
                  release();
               }
            } else {
               autopilot(var0, var1, var2, var3);
            }
         }
      }
   }

   private static void surface(class_310 var0, class_746 var1) {
      boolean var2 = var0.field_1755 == null
         && (
            var0.field_1690.field_1894.method_1434()
               || var0.field_1690.field_1881.method_1434()
               || var0.field_1690.field_1913.method_1434()
               || var0.field_1690.field_1849.method_1434()
               || var0.field_1690.field_1903.method_1434()
               || var0.field_1690.field_1832.method_1434()
         );
      if (!var2 && --surfacing > 0 && var1.method_5805() && var1.method_5799() && (var1.method_5777(class_3486.field_15517) || surfacing >= 50)) {
         B2.m13(false, false, false, false, true, false);
         B2.m30(var0);
      } else {
         surfacing = 0;
         release();
      }
   }

   private static void pollFlyKey(class_310 var0, d var1) {
      int var2 = var1.fly.key();
      boolean var3 = var2 != -1 && var2 > 0 && var0.field_1755 == null && class_3675.method_15987(var0.method_22683(), var2);
      if (var3 && !flyHeld && var1.enabled() && var1.autopilot()) {
         if (armed) {
            stop("Autopilot stopped");
         } else {
            arm(var0, false);
         }
      }

      flyHeld = var3;
   }

   private static void fireworks(class_310 var0, class_746 var1, d var2, boolean var3) {
      if (var1.method_6128() && glideTicks >= 3 && var0.field_1755 == null && !var3 && rocketDue(var0, var1)) {
         if (!var0.field_1690.field_1832.method_1434() && !var1.method_6115()) {
            double var4 = var1.method_23318() - groundBelow(var0.field_1687, var1);
            if (!(var4 < 5.0) || !(var1.method_36455() > 12.0F)) {
               if (!(var1.method_18798().method_1033() * 20.0 >= var2.speed.get())) {
                  fire(var0, var1, var2);
               }
            }
         }
      }
   }

   private static void autopilot(class_310 var0, class_746 var1, d var2, boolean var3) {
      class_638 var4 = var0.field_1687;
      if (guest != null) {
         AT[0] = guest[0];
         AT[1] = Double.NaN;
         AT[2] = guest[1];
      } else {
         if (dev.uwuclient.o8.y.destination() == null) {
            stop("Destination cleared");
            return;
         }

         if (!dev.uwuclient.o8.y.here(var4, AT)) {
            stop(dev.uwuclient.o8.y.destination().world().equals("The End") ? "The spot is in the End" : "Leave the End first");
            return;
         }
      }

      boolean var5 = shut(var0);
      if (var0.field_1755 != null
         || !var0.field_1690.field_1894.method_1434()
            && !var0.field_1690.field_1881.method_1434()
            && !var0.field_1690.field_1913.method_1434()
            && !var0.field_1690.field_1849.method_1434()
            && !var0.field_1690.field_1903.method_1434()
            && !var0.field_1690.field_1832.method_1434()) {
         if (!var1.method_5805() || var1.method_7325() || var1.method_5765() || var1.method_31549().field_7479) {
            stop(null);
         } else if (!var1.method_6128() && !u.wearingElytra(var1)) {
            stop("Put on an elytra first");
         } else if (var4.method_27983() == class_1937.field_25180 && var1.method_23318() < 127.0 && phase != l.b.LAND && phase != l.b.FLARE) {
            stop("The autopilot can't fly under the Nether roof");
         } else if (var5 && (phase == l.b.IDLE || phase == l.b.TAKE_OFF) && !var1.method_6128()) {
            if (holding) {
               B2.m13(false, false, false, false, false, false);
               B2.m30(var0);
            }
         } else {
            if (guest != null && guestCamera != null) {
               B2.m12(var0, var1, guestCamera);
               holding = true;
            } else if (!holding) {
               B2.m31(var1, var2.camera);
               holding = true;
            }

            B2.m13(false, false, false, false, false, false);
            B2.m15(false);
            phaseTicks++;
            double var6 = AT[0] - var1.method_23317();
            double var8 = AT[2] - var1.method_23321();
            double var10 = Math.sqrt(var6 * var6 + var8 * var8);
            float var12 = (float)Math.toDegrees(Math.atan2(-var6, var8));
            switch (phase) {
               case IDLE:
                  start(var0, var1, var2, var10);
                  break;
               case TAKE_OFF:
                  takeOff(var0, var1, var2, var12, var3);
                  break;
               case CLIMB:
               case CRUISE:
                  cruise(var0, var1, var2, var3, var10, var12);
                  break;
               case LAND:
               case FLARE:
                  land(var0, var1, var2, var3, var10, var12);
            }

            if (holding) {
               B2.m30(var0);
            }
         }
      } else {
         stop("You took over");
      }
   }

   private static void start(class_310 var0, class_746 var1, d var2, double var3) {
      if (var1.method_6128()) {
         enter(l.b.CLIMB);
      } else if (var1.method_24828() && var3 <= near(var2)) {
         say("You're there already", "map-pin-check", true);
         stop(null);
      } else {
         int var5 = u.find(var1, u::rocket, deep(var2));
         if (var5 == -1) {
            stop("No fireworks to fly with");
         } else if (var1.method_5799() || var1.method_5771() || var1.method_6101() || var1.method_6059(class_1294.field_5902)) {
            stop("Can't take off from here");
         } else if (var1.method_24828() && !headroom(var0.field_1687, var1)) {
            stop("No room above you to take off");
         } else {
            if (guest != null && var1.method_24828()) {
               if (phaseTicks > 60) {
                  stop("Could not ready fireworks");
                  return;
               }

               if (var5 != 40 && var5 >= 9) {
                  refillBegin(var0, var1, var5);
                  return;
               }

               if (B2.m2(var1) || !flightSlot.ready(var1, var5, latency(var0, var1))) {
                  return;
               }
            }

            enter(l.b.TAKE_OFF);
         }
      }
   }

   private static void takeOff(class_310 var0, class_746 var1, d var2, float var3, boolean var4) {
      B2.m16(var3, -30.0F);
      if (var1.method_6128()) {
         enter(l.b.CLIMB);
         cruiseRocket(var0, var1, var2, var4, true);
      } else {
         boolean var5;
         if (var1.method_24828()) {
            airTicks = 0;
            var5 = true;
         } else {
            airTicks++;
            var5 = airTicks >= 2 && airTicks % 2 == 0;
         }

         B2.m13(false, false, false, false, var5, false);
         if (phaseTicks > 50) {
            stop("Couldn't take off");
         }
      }
   }

   private static void cruise(class_310 var0, class_746 var1, d var2, boolean var3, double var4, float var6) {
      class_638 var7 = var0.field_1687;
      if (var1.method_5799() || var1.method_5771()) {
         enter(l.b.IDLE);
      } else if (!var1.method_6128()) {
         if (var1.method_24828()) {
            enter(l.b.IDLE);
         } else {
            reopen(var1);
         }
      } else {
         int var8 = elytraLeft(var1);
         if (!landHere && (guest != null || var2.lowElytra.get()) && var8 >= 0 && var8 <= 12) {
            landHere = true;
            say("Elytra almost broken, landing", "plane-landing", false);
            enter(l.b.LAND);
         } else {
            boolean var9 = u.find(var1, u::rocket, deep(var2)) != -1;
            if (!var9 && !warnedRockets) {
               warnedRockets = true;
               say("Out of fireworks, gliding on", "rocket", false);
            }

            double var10 = route(var7, var1, var6, var4, height(var2));
            altitude = !Double.isNaN(altitude) && !(var10 > altitude) ? altitude + (var10 - altitude) * 0.04 : var10;
            double var12 = var1.method_23318();
            float var14 = top(var7, AT[0], AT[2]);
            double var15 = !Double.isNaN(AT[1]) ? AT[1] : var14;
            if (guest == null && !var2.land.get()) {
               if (var4 <= var2.arrive.get()) {
                  stop(null);
                  dev.uwuclient.o.d.push("Auto Elytra", "You're over the spot: your controls", "map-pin-check", true);
                  return;
               }
            } else if (!Double.isNaN(var15)) {
               double var17 = var12 - var15;
               if (pullUp == 0 && var4 <= Math.max(28.0, (var17 - 2.6) * 3.4 + 18.0)) {
                  enter(l.b.LAND);
                  return;
               }
            }

            if (!var9 && var12 - groundBelow(var7, var1) < height(var2) * 0.5) {
               landHere = true;
               enter(l.b.LAND);
            } else {
               class_243 var23 = var1.method_18798();
               if (var1.field_5976 || blocked(var7, var1, var23, 28)) {
                  pullUp = 16;
               }

               double var19 = Math.max(0.9, var23.method_1033());
               float var18;
               if (pullUp > 0) {
                  pullUp--;
                  var18 = -40.0F;
               } else if (var9) {
                  double var21 = class_3532.method_15350((altitude - var12) * 0.07, -0.5, 0.8);
                  var18 = (float)(-Math.toDegrees(Math.asin(class_3532.method_15350(var21 / var19, -0.45, 0.72))));
               } else {
                  var18 = 4.0F;
               }

               B2.m16(var4 > 2.0 ? var6 : var1.method_36454(), class_3532.method_15363(var18, -46.0F, 32.0F));
               phase = !(var12 < altitude - 6.0) && pullUp <= 0 ? l.b.CRUISE : l.b.CLIMB;
               boolean var24 = pullUp > 0 || var12 < altitude - 10.0;
               if (guestBoost == null || !guestBoost.push(var0, var1, var4, var24)) {
                  cruiseRocket(var0, var1, var2, var3, var24);
               }
            }
         }
      }
   }

   private static void cruiseRocket(class_310 var0, class_746 var1, d var2, boolean var3, boolean var4) {
      if (!var3 && !shut(var0) && rocketDue(var0, var1) && !(B2.m17(var1) > 30.0F)) {
         if (var4 || var1.method_18798().method_1033() * 20.0 < pace(var2)) {
            fire(var0, var1, var2);
         }
      }
   }

   private static void land(class_310 var0, class_746 var1, d var2, boolean var3, double var4, float var6) {
      class_638 var7 = var0.field_1687;
      double var8 = var1.method_23318() - groundBelow(var7, var1);
      if (var1.method_24828() || var1.method_5799() || var1.method_5771()) {
         landed(var0, var1, var2, var4);
      } else if (!var1.method_6128()) {
         if (var8 > 3.0) {
            reopen(var1);
         }
      } else if (++landClock > 1800) {
         stop("Couldn't land");
      } else {
         if (landClock > 600) {
            landHere = true;
         }

         class_243 var10 = var1.method_18798();
         float var11 = top(var7, AT[0], AT[2]);
         double var12 = !Double.isNaN(AT[1]) ? AT[1] : (Double.isNaN(var11) ? groundBelow(var7, var1) : var11);
         double var14 = var1.method_23318() - var12;
         if (var8 <= 2.6 || phase == l.b.FLARE && var8 < 6.5) {
            phase = l.b.FLARE;
            float var25 = !landHere && var4 > 4.0 ? var6 : var1.method_36454();
            float var26 = var10.method_37267() > 0.6 ? -14.0F : 6.0F;
            if (!Double.isNaN(wallAhead(var7, var1, var10, var25, 12))) {
               var26 = -30.0F;
            }

            B2.m16(var25, var26);
         } else {
            if (phase == l.b.FLARE) {
               phase = l.b.LAND;
            }

            boolean var18 = false;
            float var16;
            float var17;
            if (landHere && var4 > 19.0) {
               var16 = var6;
               var17 = 32.0F;
            } else if (landHere || !(var4 > 19.0) && !(var14 < 5.0) && !(var1.method_23318() - ringTop(var7) < 10.0)) {
               double var19 = Math.atan2(var1.method_23321() - AT[2], var1.method_23317() - AT[0]) + Math.toRadians(55.0);
               double var21 = AT[0] + Math.cos(var19) * 13.0;
               double var23 = AT[2] + Math.sin(var19) * 13.0;
               var16 = (float)Math.toDegrees(Math.atan2(-(var21 - var1.method_23317()), var23 - var1.method_23321()));
               var17 = 32.0F;
               var18 = true;
            } else {
               var16 = var6;
               var17 = (float)Math.toDegrees(Math.atan2(var14 - 1.5, Math.max(var4, 1.0)));
            }

            if (var10.field_1351 < -0.44) {
               var17 = Math.min(var17, -6.0F);
            }

            double var27 = wallAhead(var7, var1, var10, var16, var18 ? 10 : 26);
            if (!Double.isNaN(var27) || var1.field_5976) {
               if (!var1.field_5976 && var27 < var1.method_23318() - 1.0) {
                  var17 = Math.min(var17, -4.0F);
               } else {
                  if (!landHere && var8 > 6.0 && ++attempts <= 3 && u.find(var1, u::rocket, deep(var2)) != -1) {
                     pullUp = 20;
                     altitude = var1.method_23318() + 12.0;
                     enter(l.b.CLIMB);
                     cruiseRocket(var0, var1, var2, var3, true);
                     return;
                  }

                  if (attempts > 3) {
                     landHere = true;
                  }

                  var17 = -24.0F;
               }
            }

            B2.m16(var16, class_3532.method_15363(var17, -26.0F, 32.0F));
         }
      }
   }

   private static double wallAhead(class_638 var0, class_746 var1, class_243 var2, float var3, int var4) {
      double var5 = var2.method_37267();
      if (var5 < 0.25) {
         return Double.NaN;
      } else {
         double var7 = Math.toRadians(var3);
         double var9 = sideAhead(var0, var1, var2.field_1352, var2.field_1350, var2.field_1351, var4);
         double var11 = sideAhead(var0, var1, -Math.sin(var7) * var5, Math.cos(var7) * var5, var2.field_1351, var4);
         return Double.isNaN(var9) ? var11 : (Double.isNaN(var11) ? var9 : Math.max(var9, var11));
      }
   }

   private static double sideAhead(class_638 var0, class_746 var1, double var2, double var4, double var6, int var8) {
      double var9 = surface(var0, var1.method_23317(), var1.method_23318(), var1.method_23321());
      int var11 = Math.max(1, (int)Math.ceil(Math.sqrt(var2 * var2 + var4 * var4) * var8 / 0.75));

      for (int var12 = 1; var12 <= var11; var12++) {
         double var13 = (double)var12 * var8 / var11;
         double var15 = var1.method_23317() + var2 * var13;
         double var17 = var1.method_23321() + var4 * var13;
         double var19 = var1.method_23318() + var6 * var13;
         double var21 = surface(var0, var15, var19, var17);
         if (!Double.isNaN(var21)) {
            if (var19 <= var21 + 0.05) {
               return var21 - var9 >= 0.6 ? var21 : Double.NaN;
            }

            var9 = var21;
         }
      }

      return Double.NaN;
   }

   private static double surface(class_638 var0, double var1, double var3, double var5) {
      class_2339 var7 = new class_2339(class_3532.method_15357(var1), class_3532.method_15357(var3 + 0.6), class_3532.method_15357(var5));
      if (!var0.method_22340(var7)) {
         return Double.NaN;
      } else {
         int var8 = 0;

         while (var8 < 32 && var7.method_10264() >= var0.method_31607()) {
            class_2680 var9 = var0.method_8320(var7);
            if (!var9.method_26227().method_15769()) {
               return var7.method_10264() + var9.method_26227().method_15763(var0, var7);
            }

            class_265 var10 = var9.method_26220(var0, var7);
            if (!var10.method_1110()) {
               return var7.method_10264() + var10.method_1105(class_2351.field_11052);
            }

            var8++;
            var7.method_10098(class_2350.field_11033);
         }

         return Double.NEGATIVE_INFINITY;
      }
   }

   private static double ringTop(class_638 var0) {
      double var1 = Double.NEGATIVE_INFINITY;

      for (double var3 = 7.0; var3 <= 19.0; var3 += 3.0) {
         for (int var5 = 0; var5 < 24; var5++) {
            double var6 = var5 * Math.PI / 12.0;
            float var8 = top(var0, AT[0] + Math.cos(var6) * var3, AT[2] + Math.sin(var6) * var3);
            if (!Float.isNaN(var8)) {
               var1 = Math.max(var1, (double)var8);
            }
         }
      }

      return var1;
   }

   private static void landed(class_310 var0, class_746 var1, d var2, double var3) {
      if (guest != null) {
         stop(null);
      } else {
         boolean var5 = var3 <= var2.arrive.get() + 2.0;
         armed = false;
         enter(l.b.IDLE);
         landHere = false;
         if (var1.method_5799() && holding) {
            surfacing = 60;
         } else {
            release();
         }

         if (var5) {
            dev.uwuclient.o8.y.announceArrival(var0, true);
         } else {
            dev.uwuclient.o.d.push("Auto Elytra", "Landed, " + Math.round(var3) + " m to go", "plane-landing", false);
         }
      }
   }

   private static void reopen(class_746 var0) {
      airTicks++;
      B2.m13(false, false, false, false, airTicks >= 2 && airTicks % 2 == 0, false);
   }

   private static double route(class_638 var0, class_746 var1, float var2, double var3, double var5) {
      double var7 = Math.toRadians(var2);
      double var9 = -Math.sin(var7);
      double var11 = Math.cos(var7);
      double var13 = Double.NEGATIVE_INFINITY;
      double var15 = Math.min(192.0, var3 + 24.0);

      for (byte var17 = 0; var17 <= var15; var17 += 8) {
         for (int var18 = -1; var18 <= 1; var18++) {
            double var19 = var18 * 5.0;
            double var21 = var1.method_23317() + var9 * var17 - var11 * var19;
            double var23 = var1.method_23321() + var11 * var17 + var9 * var19;
            float var25 = top(var0, var21, var23);
            if (!Float.isNaN(var25)) {
               var13 = Math.max(var13, var25 + var5 - 0.3 * Math.max(0, var17 - 16));
            }
         }
      }

      return var13 == Double.NEGATIVE_INFINITY ? var1.method_23318() : Math.min(var13, var0.method_31600() + 24.0);
   }

   static float top(class_638 var0, double var1, double var3) {
      int var5 = class_3532.method_15357(var1);
      int var6 = class_3532.method_15357(var3);
      class_2818 var7 = var0.method_2935().method_12126(var5 >> 4, var6 >> 4, false);
      if (var7 != null && !var7.method_12223()) {
         int var8 = var7.method_12005(class_2903.field_13197, var5 & 15, var6 & 15) + 1;
         return var8 <= var0.method_31607() + 1 ? Float.NaN : var8;
      } else {
         return Float.NaN;
      }
   }

   private static double groundBelow(class_638 var0, class_746 var1) {
      float var2 = top(var0, var1.method_23317(), var1.method_23321());
      if (!Float.isNaN(var2) && !(var2 > var1.method_23318() + 2.0)) {
         return var2;
      } else {
         class_3965 var3 = var0.method_17742(
            new class_3959(var1.method_73189(), var1.method_73189().method_1031(0.0, -64.0, 0.0), class_3960.field_17558, class_242.field_1347, var1)
         );
         return var3.method_17783() == class_240.field_1333 ? var1.method_23318() - 64.0 : var3.method_17784().field_1351;
      }
   }

   private static boolean blocked(class_638 var0, class_746 var1, class_243 var2, int var3) {
      if (var2.method_1027() < 0.04) {
         return false;
      } else {
         class_243 var4 = var2.method_1021(var3);

         for (double var8 : new double[]{0.6, var1.method_5751()}) {
            class_243 var10 = var1.method_73189().method_1031(0.0, var8, 0.0);
            class_3965 var11 = var0.method_17742(new class_3959(var10, var10.method_1019(var4), class_3960.field_17558, class_242.field_1348, var1));
            if (var11.method_17783() != class_240.field_1333) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean headroom(class_638 var0, class_746 var1) {
      class_243 var2 = var1.method_33571();
      class_3965 var3 = var0.method_17742(new class_3959(var2, var2.method_1031(0.0, 2.6, 0.0), class_3960.field_17558, class_242.field_1348, var1));
      return var3.method_17783() == class_240.field_1333;
   }

   private static int elytraLeft(class_746 var0) {
      class_1799 var1 = u.chest(var0);
      return !var1.method_7963() ? -1 : var1.method_7936() - var1.method_7919();
   }

   private static boolean rocketDue(class_310 var0, class_746 var1) {
      if (rocketTick >= 0 && var1.field_6012 >= rocketTick) {
         int var2 = var1.field_6012 - rocketTick;
         return rocketSeen ? var2 > 2 : var2 > 20 + 2 * latency(var0, var1);
      } else {
         return true;
      }
   }

   private static boolean fire(class_310 var0, class_746 var1, d var2) {
      if (!shut(var0) && !var1.method_6115() && !B2.m2(var1)) {
         int var3 = u.find(var1, u::rocket, false);
         if (var3 == -1) {
            int var6 = u.find(var1, u::rocket, true);
            if (var6 != -1 && deep(var2)) {
               refillBegin(var0, var1, var6);
            }

            return false;
         } else {
            boolean var4;
            if (guest != null) {
               if (!var1.method_6128() || !flightSlot.ready(var1, var3, latency(var0, var1))) {
                  return false;
               }

               var4 = use(var0, var1, u.hand(var1, var3));
            } else if (var3 == 40) {
               var4 = use(var0, var1, class_1268.field_5810);
            } else {
               int var5 = var1.method_31548().method_67532();
               u.select(var1, var3);
               var4 = use(var0, var1, class_1268.field_5808);
               if (var2.switchBack.get() && var5 != var3) {
                  backSlot = var5;
                  backFrom = var3;
                  backAt = var1.field_6012;
               }
            }

            if (var4) {
               rocketTick = var1.field_6012;
               rocketSeen = false;
               rockets++;
            }

            return var4;
         }
      } else {
         return false;
      }
   }

   private static boolean use(class_310 var0, class_746 var1, class_1268 var2) {
      if (var0.field_1755 == null) {
         return u.use(var0, var1, var2);
      } else if (var0.field_1761.method_2919(var1, var2) instanceof class_9860 var3) {
         if (var3.comp_2909() == class_9861.field_52427) {
            var1.method_6104(var2);
            var1.method_7350();
         }

         var0.field_1773.field_4012.method_3215(var2);
         return true;
      } else {
         return false;
      }
   }

   private static void switchBack(class_746 var0) {
      if (backSlot != -1 && var0.field_6012 > backAt) {
         if (var0.method_31548().method_67532() == backFrom) {
            u.select(var0, backSlot);
         }

         backSlot = -1;
      }
   }

   private static int latency(class_310 var0, class_746 var1) {
      if (var0.method_1496()) {
         return 1;
      } else {
         class_640 var2 = var1.field_3944.method_2871(var1.method_5667());
         return 1 + class_3532.method_15384((var2 == null ? 100 : var2.method_2959()) / 50.0);
      }
   }

   private static void refillBegin(class_310 var0, class_746 var1, int var2) {
      if (refillScreen == null
         && !shut(var0)
         && !(var0.field_1755 instanceof class_408)
         && B2.m21(var0, var1)
         && !var1.method_56992()
         && !var0.field_1761.method_2895()) {
         refillAside = var0.field_1755;
         refillFrom = var2;
         refillTo = freeHotbarSlot(var1);
         refillOpened = var1.field_6012;
         refillClicked = -1;
         refillScreen = new class_490(var1);
         var0.method_1577().method_4912();
         var0.method_1507(refillScreen);
      }
   }

   private static void refillTick(class_310 var0, class_746 var1) {
      if (var0.field_1755 != refillScreen || var1.field_7512 != var1.field_7498 || var1.field_6012 - refillOpened > 24) {
         refillAbort(var0);
      } else if (refillClicked >= 0) {
         if (var1.field_6012 - refillClicked >= (guest == null ? 1 : Math.clamp((long)latency(var0, var1), 2, 10))) {
            refillAbort(var0);
         }
      } else if (var1.field_6012 > refillOpened && B2.m21(var0, var1)) {
         if (!u.rocket(var1.method_31548().method_5438(refillFrom))) {
            refillAbort(var0);
         } else {
            var0.field_1761.method_2906(var1.field_7498.field_7763, u.menuSlot(refillFrom), refillTo, class_1713.field_7791, var1);
            B2.m22(var1);
            refillClicked = var1.field_6012;
         }
      }
   }

   private static void refillAbort(class_310 var0) {
      class_490 var1 = refillScreen;
      refillScreen = null;
      refillClicked = -1;
      if (var1 != null && var0.field_1755 == var1 && var0.field_1724 != null && var0.field_1724.field_7512 == var0.field_1724.field_7498) {
         var0.field_1724.method_7346();
      }

      class_437 var2 = refillAside;
      refillAside = null;
      if (var2 != null && var0.field_1755 == null && var0.field_1724 != null) {
         var0.method_1507(var2);
      }
   }

   private static int freeHotbarSlot(class_746 var0) {
      class_1661 var1 = var0.method_31548();

      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.method_5438(var2).method_7960()) {
            return var2;
         }
      }

      for (int var4 = 8; var4 >= 0; var4--) {
         class_1799 var3 = var1.method_5438(var4);
         if (var4 != var1.method_67532() && !u.mace(var3) && !var3.method_31574(class_1802.field_8288) && !var3.method_31573(class_3489.field_42611)) {
            return var4;
         }
      }

      return var1.method_67532() == 8 ? 0 : 8;
   }

   public static void dev(String var0) {
      class_310 var1 = class_310.method_1551();
      String var2 = var0.trim();
      if (var2.startsWith("cmd;") && var1.field_1724 != null) {
         var1.field_1724.field_3944.method_45730(var2.substring(4));
      }

      switch (var2) {
         case "go":
            arm(var1, false);
            break;
         case "stop":
            stop("Autopilot stopped");
      }

      class_746 var3 = var1.field_1724;
      if (var3 == null) {
         qo.LOGGER.info("Auto Elytra: no player");
      } else {
         class_243 var5 = var3.method_18798();
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "Auto Elytra: armed=%s phase=%s ticks=%d pos=%.1f %.1f %.1f v=%.2f %.2f %.2f (%.1f b/s) yaw=%.1f pitch=%.1f gliding=%s ground=%s altitude=%.1f below=%.1f rockets=%d left=%d boost=%s landHere=%s keys=%s%s%s%s%s hp=%.1f fall=%.1f slot=%d",
                  armed,
                  phase,
                  phaseTicks,
                  var3.method_23317(),
                  var3.method_23318(),
                  var3.method_23321(),
                  var5.field_1352,
                  var5.field_1351,
                  var5.field_1350,
                  var5.method_1033() * 20.0,
                  var3.method_36454(),
                  var3.method_36455(),
                  var3.method_6128(),
                  var3.method_24828(),
                  altitude,
                  var1.field_1687 == null ? 0.0 : var3.method_23318() - groundBelow(var1.field_1687, var3),
                  rockets,
                  rocketsLeft(var3),
                  u.boosting(var1, var3),
                  landHere,
                  B2.m32('W'),
                  B2.m32('A'),
                  B2.m32('S'),
                  B2.m32('D'),
                  B2.m32('J'),
                  var3.method_6032(),
                  var3.field_6017,
                  var3.method_31548().method_67532()
               )
            );
      }
   }

   public static enum b {
      IDLE("Ready"),
      TAKE_OFF("Taking off"),
      CLIMB("Climbing"),
      CRUISE("Cruising"),
      LAND("Landing"),
      FLARE("Touching down");

      public final String label;

      private b(String var3) {
         this.label = var3;
      }
   }

   public interface x {
      boolean push(class_310 var1, class_746 var2, double var3, boolean var5);
   }
}
