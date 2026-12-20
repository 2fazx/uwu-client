package dev.uwuclient.packages.client.qr;

import dev.uwuclient.qo;
import dev.uwuclient.d.g;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1702;
import dev.uwuclient.oa.l;
import dev.uwuclient.packages.client.ew.b;
import dev.uwuclient.packages.client.qs.xk;
import dev.uwuclient.qr.z;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_11891;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class e {
   private static final double PRE_AIM = 1.2;
   private static final double KEEP_RANGE = 0.5;
   private static final float KEEP_FOV = 10.0F;
   private static final int UNSEEN_TICKS = 10;
   private static final int MIN_COOLDOWN_TICKS = 3;
   private static final double MOB_PENALTY = 45.0;
   private static class_1309 target;
   private static class_638 level;
   private static long tick;
   private static int unseen;
   private static boolean aiming;
   private static boolean waiting;
   private static final l cadence = new l();
   private static class_746 sessionPlayer;
   private static long lastHitTick = -4611686018427387904L;
   private static float centreYaw;
   private static float centrePitch;
   private static boolean centreKnown;
   private static boolean devMannequins;
   private static int devHits;

   private e() {
   }

   public static class_1309 target() {
      return dev.uwuclient.eb.y.SILENT_AURA.enabled() ? target : null;
   }

   public static boolean waiting() {
      return waiting;
   }

   public static void tick(class_310 var0) {
      tick++;
      class_746 var1 = var0.field_1724;
      if (var1 != sessionPlayer || var0.field_1687 != level) {
         cadence.reset();
         lastHitTick = -4611686018427387904L;
         sessionPlayer = var1;
      }

      if (var1 != null && var0.field_1687 != null) {
         if (var0.field_1687 != level) {
            letGo();
            p.reset();
            level = var0.field_1687;
         }

         if (var1.method_5765() || xk.mounted()) {
            b.reset();
            letGo();
            p.reset();
         } else if (b.tick(var0)) {
            letGo();
         } else {
            z var2 = dev.uwuclient.eb.y.SILENT_AURA;
            if (var2.enabled() && ready(var0, var1, var2)) {
               choose(var0, var1, var2);
            } else {
               letGo();
            }

            class_1309 var3 = target;
            boolean var4 = p.takeClaim();
            if (var4) {
               centreKnown = false;
            }

            waiting = var3 != null && (holdsBack(var0, var1) || var4);
            aiming = var3 != null && !waiting;
            float var5 = var2.turnSpeed.floatValue() / 20.0F;
            if (var3 != null && aiming) {
               aim(var1, var3, var5);
            } else if (!var4) {
               centreKnown = false;
               boolean var6 = var1.method_6115() || var0.field_1690.field_1904.method_1434();
               p.release(var1, var6 ? var5 * 2.0F : var5);
            }
         }
      } else {
         b.reset();
         letGo();
         p.reset();
         level = null;
      }
   }

   public static void endTick(class_310 var0) {
      if (var0.field_1724 != null) {
         p.tickBody(var0.field_1724);
      }
   }

   private static boolean ready(class_310 var0, class_746 var1, z var2) {
      return var0.field_1761 != null
         && var0.method_1560() == var1
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6113()
         && (!var2.weaponOnly.enabled() || weapon(var1.method_6047()));
   }

   private static boolean weapon(class_1799 var0) {
      return var0.method_31573(class_3489.field_42611)
         || var0.method_31573(class_3489.field_42612)
         || var0.method_31573(class_3489.field_63257)
         || var0.method_31574(class_1802.field_49814)
         || var0.method_31574(class_1802.field_8547);
   }

   private static boolean holdsBack(class_310 var0, class_746 var1) {
      return !B2.m1(var0) || var1.method_6115() || var1.method_3144() || var0.field_1690.field_1904.method_1434() || mining(var0) || B2.m2(var1);
   }

   private static boolean mining(class_310 var0) {
      return var0.field_1761 != null && var0.field_1761.method_2923()
         ? true
         : var0.field_1690.field_1886.method_1434()
            && var0.field_1687 != null
            && var0.field_1765 instanceof class_3965 var1
            && var1.method_17783() == class_240.field_1332
            && !var0.field_1687.method_8320(var1.method_17777()).method_26215();
   }

   private static void choose(class_310 var0, class_746 var1, z var2) {
      double var3 = reach(var1, var2) + 1.2;
      float var5 = var2.fov.floatValue() / 2.0F;
      class_243 var6 = var1.method_33571();
      class_243 var7 = var1.method_5828(1.0F);
      class_1309 var8 = target;
      if (var8 != null) {
         if (fightable(var1, var8, var2) && distance(var6, var8) <= var3 + 0.5 && angle(var6, var7, var8) <= var5 + 10.0F) {
            unseen = visible(var0, var1, var6, var8) ? 0 : unseen + 1;
            if (unseen <= 10) {
               return;
            }
         }

         letGo();
      }

      class_1309 var9 = null;
      double var10 = Double.MAX_VALUE;
      class_238 var12 = var1.method_5829().method_1014(var3 + 1.0);

      for (class_1297 var14 : var0.field_1687.method_8333(var1, var12, var0x -> var0x instanceof class_1309)) {
         class_1309 var15 = (class_1309)var14;
         if (fightable(var1, var15, var2)) {
            double var16 = distance(var6, var15);
            double var18 = angle(var6, var7, var15);
            if (!(var16 > var3) && !(var18 > var5) && visible(var0, var1, var6, var15)) {
               double var20 = var18 + var16 * 6.0 + (!(var15 instanceof class_1657) && !(var15 instanceof class_11891) ? 45.0 : 0.0);
               if (var20 < var10) {
                  var10 = var20;
                  var9 = var15;
               }
            }
         }
      }

      if (var9 != null) {
         acquire(var9);
      }
   }

   private static void acquire(class_1309 var0) {
      target = var0;
      unseen = 0;
      centreKnown = false;
      k.acquire(var0);
   }

   public static void letGo() {
      if (target != null) {
         k.release(target);
      }

      target = null;
      unseen = 0;
      aiming = false;
      waiting = false;
      centreKnown = false;
   }

   private static boolean fightable(class_746 var0, class_1309 var1, z var2) {
      return B2.m3(var0, var1, var2.players.enabled(), var2.mobs.enabled(), devMannequins) && !B2.m4(var1, var2.friends.enabled());
   }

   private static double distance(class_243 var0, class_1309 var1) {
      return Math.sqrt(var1.method_5829().method_49271(var0));
   }

   private static double angle(class_243 var0, class_243 var1, class_1309 var2) {
      class_243 var3 = var2.method_5829().method_1005().method_1020(var0);
      double var4 = var3.method_1033();
      return var4 < 1.0E-6 ? 0.0 : Math.toDegrees(Math.acos(class_3532.method_15350(var1.method_1026(var3) / var4, -1.0, 1.0)));
   }

   private static boolean visible(class_310 var0, class_746 var1, class_243 var2, class_1309 var3) {
      class_238 var4 = var3.method_5829();
      double var5 = (var4.field_1323 + var4.field_1320) / 2.0;
      double var7 = (var4.field_1321 + var4.field_1324) / 2.0;

      for (double var12 : new double[]{0.85, 0.5, 0.15}) {
         class_243 var14 = new class_243(var5, var4.field_1322 + var4.method_17940() * var12, var7);
         if (var0.field_1687.method_17742(new class_3959(var2, var14, class_3960.field_17558, class_242.field_1348, var1)).method_17783()
            == class_240.field_1333) {
            return true;
         }
      }

      return false;
   }

   private static double reach(class_746 var0, z var1) {
      return Math.min(var1.range.get(), (double)var0.method_76693().method_76739(var0));
   }

   private static void aim(class_746 var0, class_1309 var1, float var2) {
      class_243 var3 = var0.method_33571();
      class_238 var4 = var1.method_5829();
      float[] var5 = angles(var3, var4.method_1005());
      float var6 = centreKnown ? class_3532.method_15393(var5[0] - centreYaw) : 0.0F;
      float var7 = centreKnown ? var5[1] - centrePitch : 0.0F;
      centreYaw = var5[0];
      centrePitch = var5[1];
      centreKnown = true;
      float[] var8 = angles(var3, aimPoint(var0, var3, var4));
      p.turnAuraTowards(var0, var8[0], var8[1], var6, var7, var2);
   }

   private static class_243 aimPoint(class_746 var0, class_243 var1, class_238 var2) {
      double var3 = var2.method_17939();
      double var5 = var2.method_17940();
      double var7 = var2.method_17941();
      double var9 = var2.field_1323 + var3 * 0.15;
      double var11 = var2.field_1320 - var3 * 0.15;
      double var13 = var2.field_1322 + var5 * 0.45;
      double var15 = var2.field_1322 + var5 * 0.88;
      double var17 = var2.field_1321 + var7 * 0.15;
      double var19 = var2.field_1324 - var7 * 0.15;
      class_243 var21 = new class_243((var2.field_1323 + var2.field_1320) / 2.0, var2.field_1322 + var5 * 0.68, (var2.field_1321 + var2.field_1324) / 2.0);
      class_243 var22 = var1.method_1019(p.look(var0).method_1021(var1.method_1022(var21)));
      return new class_243(
         class_3532.method_16436(0.35, class_3532.method_15350(var22.field_1352, var9, var11), var21.field_1352),
         class_3532.method_16436(0.35, class_3532.method_15350(var22.field_1351, var13, var15), var21.field_1351),
         class_3532.method_16436(0.35, class_3532.method_15350(var22.field_1350, var17, var19), var21.field_1350)
      );
   }

   private static float[] angles(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return new float[]{
         (float)(class_3532.method_15349(var6, var2) * 180.0F / (float)Math.PI) - 90.0F,
         (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI))
      };
   }

   public static void attackTick(class_310 var0) {
      class_746 var1 = var0.field_1724;
      class_1309 var2 = target;
      z var3 = dev.uwuclient.eb.y.SILENT_AURA;
      if (aiming && var2 != null && var1 != null && var0.field_1761 != null && var0.field_1687 != null) {
         if (!B2.m5(var1)) {
            long var4 = System.nanoTime();
            int var6 = var3.timing.is("CPS") ? cpsClicks(var3, var4) : (cooldownClick(var1) ? 1 : 0);
            if (!holdsBack(var0, var1)) {
               if (var6 == 0 && g.watching() && g.hitsNow(var0, var1, var2, hitAlongAim(var1, var2, reach(var1, var3)))) {
                  var6 = 1;
               }

               for (int var7 = 0; var7 < var6; var7++) {
                  class_3966 var8 = hitAlongAim(var1, var2, reach(var1, var3));
                  if (var8 == null || !canClick(var0, var1)) {
                     return;
                  }

                  click(var0, var8);
                  lastHitTick = tick;
                  devHits++;
                  k.onHit();
               }
            }
         }
      }
   }

   private static boolean cooldownClick(class_746 var0) {
      return var0.method_7261(0.5F) >= 1.0F && tick - lastHitTick >= 3L;
   }

   private static int cpsClicks(z var0, long var1) {
      return cadence.due(tick, var1, cps(var0)) ? 1 : 0;
   }

   private static double cps(z var0) {
      double var1 = var0.slowestCps();
      double var3 = var0.fastestCps();
      return var1 + (var3 - var1) * ThreadLocalRandom.current().nextDouble();
   }

   private static class_3966 hitAlongAim(class_746 var0, class_1309 var1, double var2) {
      class_3966 var4 = pick(var0, p.yaw(var0), p.pitch(var0), var1, var2);
      return var4 != null && !B2.m6(var0, var1) ? null : var4;
   }

   private static class_3966 pick(class_746 var0, float var1, float var2, class_1309 var3, double var4) {
      return B2.m7(var0, var1, var2, var3, var4);
   }

   private static boolean canClick(class_310 var0, class_746 var1) {
      class_1799 var2 = var1.method_6047();
      return ((M1702)var0).uwuclient$missTime() <= 0 && !var1.method_3144() && var2.method_45435(var0.field_1687.method_45162()) && !var1.method_75202(var2, 0);
   }

   private static void click(class_310 var0, class_3966 var1) {
      class_239 var2 = var0.field_1765;
      var0.field_1765 = var1;

      try {
         ((M1702)var0).uwuclient$startAttack();
      } finally {
         var0.field_1765 = var2;
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "mannequins":
            devMannequins = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         default:
            qo.LOGGER.info("Silent Aura: target {} aiming {} waiting {} hits {} aim active {}", new Object[]{target, aiming, waiting, devHits, p.active()});
      }
   }

   public static int devHits() {
      return devHits;
   }

}
