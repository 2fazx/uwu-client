package dev.uwuclient.packages.duels.ed;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ed.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1541;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.o5.z;
import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2831;

public final class t {
   private static final double TRACK_RANGE = 12.0;
   private static final double FOCUS_ANGLE = 16.0;
   private static final double FOCUS_BEYOND = 1.6;
   private static final int RECOVERED = 10;
   private static final o WORLD = new o();
   private static final e.h SHOT = new e.h();
   private static final e.j NEXT = new e.j();
   private static final e.j AT_HIT = new e.j();
   private static final Int2ObjectMap<t.j> TRACKS = new Int2ObjectOpenHashMap();
   private static long tick;
   private static class_1309 focus;
   private static boolean planned;
   private static boolean ready;
   private static int heldId = -1;
   private static float heldYaw = Float.NaN;
   private static boolean serverSprinting;
   private static class_746 sprintPlayer;
   private static int lastHitId = -1;
   private static long lastHitTick = -4611686018427387904L;
   private static boolean devMannequins;
   private static boolean devAssumeSprint;
   private static boolean devTiming;
   private static int devPlans;
   private static long devPlanNanos;
   private static int devFlicks;
   private static int devHits;
   private static boolean devLog;
   private static final e.j DEV_LAST = new e.j();
   private static float devLastServerYaw;

   private t() {
   }

   static class_1309 focus() {
      return planned ? focus : null;
   }

   static e.j next() {
      return NEXT;
   }

   static boolean ready() {
      return ready;
   }

   public static void endTick(class_310 var0) {
      tick++;
      class_746 var1 = var0.field_1724;
      v var2 = y.HIT_FLICK;
      planned = false;
      if (var1 != null && var0.field_1687 != null && var2.enabled()) {
         if (var1 != sprintPlayer) {
            sprintPlayer = var1;
            serverSprinting = ((M1541)var1).uwuclient$wasSprinting();
         }

         track(var0, var1);
         class_1309 var3 = pickFocus(var0, var1, var2);
         focus = var3;
         if (var3 == null) {
            heldId = -1;
            heldYaw = Float.NaN;
            ready = false;
         } else {
            boolean var4 = var1.method_7261(0.5F) > 0.9F;
            if (!shot(var1, var3, true, SHOT)) {
               heldId = -1;
            } else {
               long var5 = devTiming ? System.nanoTime() : 0L;
               WORLD.reset(var0.field_1687, var3);
               float var7 = var3.method_5628() == heldId ? heldYaw : Float.NaN;
               e.plan(WORLD, SHOT, var2.mode.get(), dangers(var2), var7, side(var1), NEXT);
               if (devTiming) {
                  devPlanNanos = devPlanNanos + (System.nanoTime() - var5);
                  if (++devPlans == 200) {
                     qo.LOGGER.info("Hit Flick: {} ms to plan a hit (mean of 200 ticks)", String.format(Locale.ROOT, "%.3f", devPlanNanos / 200L / 1000000.0));
                     devPlans = 0;
                     devPlanNanos = 0L;
                  }
               }

               if (NEXT.flick && (!mayTurn(var1) || !hitsWithYaw(var1, var3, NEXT.yaw))) {
                  unsteered(NEXT);
               }

               heldId = var3.method_5628();
               heldYaw = NEXT.flick ? NEXT.yaw : Float.NaN;
               planned = true;
               ready = var4 && recovered(var1, var3) && !dev.uwuclient.packages.duels.oa.r.shielded(var1, var3);
            }
         }
      } else {
         focus = null;
         TRACKS.clear();
         heldId = -1;
      }
   }

   private static void track(class_310 var0, class_746 var1) {
      class_238 var2 = var1.method_5829().method_1014(12.0);

      for (class_1297 var4 : var0.field_1687.method_8333(var1, var2, var0x -> var0x instanceof class_1309 && var0x.method_5805())) {
         t.j var5 = (t.j)TRACKS.get(var4.method_5628());
         if (var5 == null) {
            var5 = new t.j();
            TRACKS.put(var4.method_5628(), var5);
         }

         var5.see(c.serverPosition((class_1309)var4), var4.method_24828(), tick);
      }

      TRACKS.values().removeIf(var0x -> tick - var0x.seen > 40L);
   }

   private static class_1309 pickFocus(class_310 var0, class_746 var1, v var2) {
      class_1309 var3 = B0.m68();
      if (var3 != null && steerable(var1, var3, var2)) {
         return var3;
      } else if (var0.field_1765 instanceof class_3966 var4 && var4.method_17782() instanceof class_1309 var5 && steerable(var1, var5, var2)) {
         return var5;
      } else {
         double var20 = var1.method_76693().method_76739(var1) + 1.6;
         class_243 var22 = var1.method_33571();
         class_243 var7 = var1.method_5828(1.0F);
         class_1309 var8 = null;
         double var9 = 16.0;

         for (class_1297 var12 : var0.field_1687.method_8333(var1, var1.method_5829().method_1014(var20 + 1.0), var0x -> var0x instanceof class_1309)) {
            class_1309 var13 = (class_1309)var12;
            class_238 var14 = var13.method_5829();
            if (!(Math.sqrt(var14.method_49271(var22)) > var20) && steerable(var1, var13, var2)) {
               class_243 var15 = var14.method_1005().method_1020(var22);
               double var16 = var15.method_1033();
               double var18 = var16 < 1.0E-6 ? 0.0 : Math.toDegrees(Math.acos(class_3532.method_15350(var7.method_1026(var15) / var16, -1.0, 1.0)));
               if (var18 < var9 && dev.uwuclient.packages.duels.oa.p.visible(var0, var1, var22, var14)) {
                  var9 = var18;
                  var8 = var13;
               }
            }
         }

         return var8;
      }
   }

   public static void beforeAttack(class_1657 var0, class_1297 var1) {
      if (var0 instanceof class_746 var2 && var1 instanceof class_1309 var3) {
         class_310 var4 = class_310.method_1551();
         v var5 = y.HIT_FLICK;
         if (var5.enabled() && var4.field_1687 != null && !var2.method_7325()) {
            boolean var6 = recovered(var2, var3);
            boolean var7 = var2.method_7261(0.5F) > 0.9F;
            boolean var8 = shot(var2, var3, var7, SHOT);
            boolean var9 = var8 && SHOT.extra > 0.0;
            if (var8 && var6 && steerable(var2, var3, var5) && !dev.uwuclient.packages.duels.oa.r.shielded(var2, var3)) {
               WORLD.reset(var4.field_1687, var3);
               float var10 = var3.method_5628() == heldId ? heldYaw : Float.NaN;
               e.plan(WORLD, SHOT, var5.mode.get(), dangers(var5), var10, side(var2), AT_HIT);
               if (AT_HIT.flick && mayTurn(var2) && hitsWithYaw(var2, var3, AT_HIT.yaw)) {
                  send(var2, AT_HIT.yaw);
               } else {
                  unsteered(AT_HIT);
               }

               dev.uwuclient.packages.duels.ed.j.hit(var3, AT_HIT);
               DEV_LAST.copyFrom(AT_HIT);
               devLastServerYaw = SHOT.serverYaw;
               devHits++;
               if (devLog) {
                  log("hit", var3, AT_HIT);
               }
            }

            if (var9 && var6 && !dev.uwuclient.packages.duels.oa.r.shielded(var2, var3)) {
               serverSprinting = false;
            }

            lastHitId = var3.method_5628();
            lastHitTick = tick;
         }
      }
   }

   public static void sprintSent(boolean var0) {
      serverSprinting = var0;
   }

   private static void send(class_746 var0, float var1) {
      M1706 var2 = (M1706)var0;
      M1541 var3 = (M1541)var0;
      float var4 = B0.m188(var2.uwuclient$yRotLast(), var1);
      var0.field_3944.method_52787(new class_2831(var4, var2.uwuclient$xRotLast(), var3.uwuclient$lastOnGround(), var3.uwuclient$lastHorizontalCollision()));
      var2.uwuclient$setYRotLast(var4);
      devFlicks++;
   }

   private static void unsteered(e.j var0) {
      var0.flick = false;
      var0.yaw = SHOT.serverYaw;
      var0.flight.copyFrom(var0.straight);
      var0.score = var0.straightScore;
      var0.sure = false;
   }

   private static boolean mayTurn(class_746 var0) {
      return class_310.method_1551().method_1560() == var0 && !var0.method_5765() && !B0.m41() && !dev.uwuclient.h.t.driving() && !z.driving() && !B0.m87();
   }

   private static boolean hitsWithYaw(class_746 var0, class_1309 var1, float var2) {
      return dev.uwuclient.packages.duels.oa.j.pick(var0, var2, ((M1706)var0).uwuclient$xRotLast(), var1, var0.method_76693().method_76739(var0)) != null;
   }

   private static boolean shot(class_746 var0, class_1309 var1, boolean var2, e.h var3) {
      if (var1.method_5805() && !var1.method_31481()) {
         var3.target = var1;
         var3.attackerX = var0.method_23317();
         var3.attackerZ = var0.method_23321();
         class_243 var4 = c.serverPosition(var1);
         var3.x = var4.field_1352;
         var3.y = var4.field_1351;
         var3.z = var4.field_1350;
         t.j var5 = (t.j)TRACKS.get(var1.method_5628());
         var3.vx = var5 == null ? 0.0 : var5.vx(tick);
         var3.vy = var5 == null ? 0.0 : var5.vy(tick);
         var3.vz = var5 == null ? 0.0 : var5.vz(tick);
         var3.onGround = var1.method_24828();
         if (var3.onGround) {
            var3.vy = 0.0;
         }

         double var6 = !var3.onGround && var5 != null ? Math.max(0.0, var5.apex - var4.field_1351) : 0.0;
         var3.fallDistance = var3.vy > -0.5 ? Math.min(var6, 1.0) : var6;
         boolean var8 = var2 && (var0.method_5624() && serverSprinting || devAssumeSprint);
         var3.extra = c.knockbackLevel(var0.method_6047()) * 0.5 + (var8 ? 0.5 : 0.0);
         var3.resistance = c.resistance(var1);
         var3.serverYaw = ((M1706)var0).uwuclient$yRotLast();
         c.describe(var1, var3.body);
         return true;
      } else {
         return false;
      }
   }

   private static boolean steerable(class_746 var0, class_1309 var1, v var2) {
      return dev.uwuclient.packages.duels.oa.p.fightable(var0, var1, var2.players.enabled(), var2.mobs.enabled(), devMannequins)
         && !dev.uwuclient.packages.duels.oa.p.spared(var1, var2.friends.enabled());
   }

   private static boolean recovered(class_746 var0, class_1309 var1) {
      return var1.field_6008 > 10 ? false : var1.method_5628() != lastHitId || tick - lastHitTick >= 10L;
   }

   private static int dangers(v var0) {
      return var0.mode.is("Pull") ? 7 : var0.dangers();
   }

   private static int side(class_746 var0) {
      boolean var1 = var0.field_3913.field_54155.comp_3161();
      boolean var2 = var0.field_3913.field_54155.comp_3162();
      return var1 == var2 ? 0 : (var2 ? 1 : -1);
   }

   public static void reset() {
      focus = null;
      planned = false;
      ready = false;
      heldId = -1;
      heldYaw = Float.NaN;
      TRACKS.clear();
      dev.uwuclient.packages.duels.ed.j.clear();
   }

   private static void log(String var0, class_1309 var1, e.j var2) {
      p var3 = var2.flight;
      int var4 = var3.end();
      qo.LOGGER
         .info(
            "Hit Flick {}: {} flick {} yaw {} (server {}) danger {} at {} harm {} lethal {} sure {} land {} {} {} score {} straight {}",
            new Object[]{
               var0,
               var1.method_5477().getString(),
               var2.flick,
               fmt(var2.yaw),
               fmt(SHOT.serverYaw),
               var3.danger,
               var3.dangerAt,
               fmt(var3.harm),
               var3.lethal,
               var2.sure,
               fmt(var3.xs[var4]),
               fmt(var3.ys[var4]),
               fmt(var3.zs[var4]),
               fmt(var2.score),
               fmt(var2.straightScore)
            }
         );
   }

   private static String fmt(double var0) {
      return String.format(Locale.ROOT, "%.3f", var0);
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      boolean var2 = var1.length < 2 || Boolean.parseBoolean(var1[1]);
      String var3 = var1[0];
      switch (var3) {
         case "mannequins":
            devMannequins = var2;
            break;
         case "log":
            devLog = var2;
            break;
         case "freeze":
            dev.uwuclient.packages.duels.ed.j.freeze(var2);
            break;
         case "assume":
            devAssumeSprint = var2;
            break;
         case "beads":
            dev.uwuclient.packages.duels.ed.j.devBeadScale = var1.length < 2 ? 1.0F : Float.parseFloat(var1[1]);
            break;
         case "timing":
            devTiming = var2;
            devPlans = 0;
            devPlanNanos = 0L;
            break;
         case "plan":
            class_1309 var5 = focus();
            if (var5 == null) {
               qo.LOGGER.info("Hit Flick: no one in focus");
               return;
            }

            log("plan", var5, NEXT);
            StringBuilder var6 = new StringBuilder();

            for (int var7 = 0; var7 < NEXT.flight.count; var7++) {
               var6.append(String.format(Locale.ROOT, " (%.3f %.3f %.3f)", NEXT.flight.xs[var7], NEXT.flight.ys[var7], NEXT.flight.zs[var7]));
            }

            qo.LOGGER.info("Hit Flick path:{}", var6);
            break;
         default:
            qo.LOGGER
               .info(
                  "Hit Flick: hits {} flicks {} server sprinting {} focus {} ready {}; drawn: {}",
                  new Object[]{
                     devHits,
                     devFlicks,
                     serverSprinting,
                     focus == null ? "none" : focus.method_5477().getString(),
                     ready,
                     dev.uwuclient.packages.duels.ed.j.devCounts()
                  }
               );
      }
   }

   public static int devHits() {
      return devHits;
   }

   public static int devFlicks() {
      return devFlicks;
   }

   public static double[] devLastPlan() {
      p var0 = DEV_LAST.flight;
      int var1 = Math.max(0, var0.end());
      double var2 = var0.count == 0 ? 0.0 : var0.ys[0];

      for (int var4 = 0; var4 < var0.count; var4++) {
         var2 = Math.max(var2, var0.ys[var4]);
      }

      int var5 = var0.landing >= 0 ? var0.landing : var1;
      return new double[]{
         DEV_LAST.flick ? 1.0 : 0.0,
         DEV_LAST.yaw,
         devLastServerYaw,
         var0.danger.ordinal(),
         var0.lethal ? 1.0 : 0.0,
         DEV_LAST.sure ? 1.0 : 0.0,
         var0.count == 0 ? 0.0 : var0.xs[var5],
         var0.count == 0 ? 0.0 : var0.ys[var5],
         var0.count == 0 ? 0.0 : var0.zs[var5],
         var2,
         var5
      };
   }

   public static String devDanger(int var0) {
      return ((p.f[])EnumValues.values(p.f.class))[var0].name();
   }

private static final class j {
      double x;
      double y;
      double z;
      long at;
      double px;
      double py;
      double pz;
      long pAt;
      double apex;
      long seen;

      void see(class_243 var1, boolean var2, long var3) {
         if (this.seen == 0L || var1.field_1352 != this.x || var1.field_1351 != this.y || var1.field_1350 != this.z) {
            this.px = this.seen == 0L ? var1.field_1352 : this.x;
            this.py = this.seen == 0L ? var1.field_1351 : this.y;
            this.pz = this.seen == 0L ? var1.field_1350 : this.z;
            this.pAt = this.seen == 0L ? var3 - 1L : this.at;
            this.x = var1.field_1352;
            this.y = var1.field_1351;
            this.z = var1.field_1350;
            this.at = var3;
         }

         this.apex = !var2 && this.seen != 0L ? Math.max(this.apex, var1.field_1351) : var1.field_1351;
         this.seen = var3;
      }

      double vx(long var1) {
         return this.moving(var1) ? (this.x - this.px) / (this.at - this.pAt) : 0.0;
      }

      double vy(long var1) {
         return this.moving(var1) ? (this.y - this.py) / (this.at - this.pAt) : 0.0;
      }

      double vz(long var1) {
         return this.moving(var1) ? (this.z - this.pz) / (this.at - this.pAt) : 0.0;
      }

      private boolean moving(long var1) {
         return var1 - this.at <= 3L && this.at > this.pAt && this.at - this.pAt <= 4L;
      }

}
}
