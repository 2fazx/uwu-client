package dev.uwuclient.packages.duels.oe;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.oe.c;
import dev.uwuclient.oe.h;
import dev.uwuclient.packages.duels.oa.p;
import net.minecraft.class_11891;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class l {
   private static final double KEEP_RANGE = 0.5;
   private static final float KEEP_FOV = 10.0F;
   private static final int UNSEEN_TICKS = 10;
   private static final double MOB_PENALTY = 45.0;
   private static final long CLICK_GRACE = 250000000L;
   private static final float MAX_STEP = 0.05F;
   private static final h motion = h.classic();
   private static class_746 sessionPlayer;
   private static class_638 sessionLevel;
   private static class_1309 target;
   private static int unseen;
   private static int pickedAt = Integer.MIN_VALUE;
   private static long lastStep;
   private static float centreYaw;
   private static float centrePitch;
   private static boolean centreKnown;
   private static boolean attackDown;
   private static boolean breakingHold;
   private static long attackAt = -4611686018427387904L;
   private static float devFastest;
   private static float devTurned;

   private l() {
   }

   public static class_1309 target() {
      return y.AIM_ASSIST.enabled() ? target : null;
   }

   public static void frame(class_310 var0) {
      update(var0, var0.method_61966().method_60637(true), false);
   }

   public static void tick(class_310 var0) {
      update(var0, 1.0F, true);
   }

   private static void update(class_310 var0, float var1, boolean var2) {
      long var3 = System.nanoTime();
      if (var0.field_1724 != sessionPlayer || var0.field_1687 != sessionLevel) {
         letGo();
         breakingHold = false;
         attackDown = false;
         attackAt = -4611686018427387904L;
         sessionPlayer = var0.field_1724;
         sessionLevel = var0.field_1687;
      }

      watchAttackKey(var0, var3);
      c var5 = y.AIM_ASSIST;
      class_746 var6 = var0.field_1724;
      if (var5.enabled() && var6 != null && var0.field_1687 != null && helps(var0, var6, var5, var3)) {
         if (var2 || target == null && var6.field_6012 != pickedAt) {
            pickedAt = var6.field_6012;
            choose(var0, var6, var5);
         }

         if (!var2) {
            float var7 = lastStep == 0L ? 0.0F : Math.max(0.0F, (float)(var3 - lastStep) / 1.0E9F);
            lastStep = var3;
            if (var7 > 0.1F) {
               motion.reset();
               centreKnown = false;
            }

            float var8 = Math.min(0.05F, var7);
            class_1309 var9 = target;
            if (var9 != null && var9.method_31481()) {
               release();
            } else if (var9 != null && unseen == 0 && var8 > 0.0F) {
               pull(var0, var6, var9, var5, var1, var8);
            } else {
               motion.reset();
               centreKnown = false;
            }
         }
      } else {
         letGo();
      }
   }

   private static void watchAttackKey(class_310 var0, long var1) {
      boolean var3 = var0.field_1690.field_1886.method_1434();
      if (var3 && !attackDown) {
         breakingHold = var0.field_1765 instanceof class_3965 var4 && var4.method_17783() == class_240.field_1332;
      }

      attackDown = var3;
      if (var3) {
         attackAt = var1;
      }
   }

   private static boolean helps(class_310 var0, class_746 var1, c var2, long var3) {
      if (!p.playing(var0)
         || var0.method_1493()
         || B0.m40()
         || y.TARGET_STRAFE.aiming()
         || var0.method_1560() != var1
         || !var1.method_5805()
         || var1.method_7325()
         || var1.method_6113()
         || var1.method_5765()
         || B0.m41()) {
         return false;
      } else if (var2.weaponOnly.enabled() && !p.weapon(var1.method_6047())) {
         return false;
      } else {
         return !var1.method_6115() && !var0.field_1690.field_1904.method_1434() && (!attackDown || !breakingHold)
            ? !var2.clicking.enabled() || var3 - attackAt <= 250000000L
            : false;
      }
   }

   private static void choose(class_310 var0, class_746 var1, c var2) {
      double var3 = var2.range.get();
      float var5 = var2.fov.floatValue() / 2.0F;
      class_243 var6 = var1.method_33571();
      class_243 var7 = var1.method_5828(1.0F);
      class_1309 var8 = target;
      if (var8 != null) {
         if (fightable(var1, var8, var2) && distance(var6, var8) <= var3 + 0.5 && angle(var6, var7, var8) <= var5 + 10.0F) {
            unseen = p.visible(var0, var1, var6, var8.method_5829()) ? 0 : unseen + 1;
            if (unseen <= 10) {
               return;
            }
         }

         release();
      }

      class_1309 var9 = null;
      double var10 = Double.MAX_VALUE;
      class_238 var12 = var1.method_5829().method_1014(var3 + 1.0);

      for (class_1297 var14 : var0.field_1687.method_8333(var1, var12, var0x -> var0x instanceof class_1309)) {
         class_1309 var15 = (class_1309)var14;
         if (fightable(var1, var15, var2)) {
            double var16 = distance(var6, var15);
            double var18 = angle(var6, var7, var15);
            if (!(var16 > var3) && !(var18 > var5) && p.visible(var0, var1, var6, var15.method_5829())) {
               double var20 = var18 + var16 * 6.0 + (!(var15 instanceof class_1657) && !(var15 instanceof class_11891) ? 45.0 : 0.0);
               if (var20 < var10) {
                  var10 = var20;
                  var9 = var15;
               }
            }
         }
      }

      if (var9 != null) {
         target = var9;
         unseen = 0;
         motion.reset();
         centreKnown = false;
      }
   }

   private static boolean fightable(class_746 var0, class_1309 var1, c var2) {
      return p.fightable(var0, var1, var2.players.enabled(), var2.mobs.enabled()) && !p.spared(var1, var2.friends.enabled());
   }

   private static void release() {
      target = null;
      unseen = 0;
      motion.reset();
      centreKnown = false;
      lastStep = 0L;
   }

   public static void letGo() {
      release();
      pickedAt = Integer.MIN_VALUE;
   }

   private static double distance(class_243 var0, class_1309 var1) {
      return Math.sqrt(var1.method_5829().method_49271(var0));
   }

   private static double angle(class_243 var0, class_243 var1, class_1309 var2) {
      class_243 var3 = var2.method_5829().method_1005().method_1020(var0);
      double var4 = var3.method_1033();
      return var4 < 1.0E-6 ? 0.0 : Math.toDegrees(Math.acos(class_3532.method_15350(var1.method_1026(var3) / var4, -1.0, 1.0)));
   }

   private static void pull(class_310 var0, class_746 var1, class_1309 var2, c var3, float var4, float var5) {
      class_243 var6 = var1.method_5836(var4);
      class_238 var7 = var2.method_5829().method_997(var2.method_30950(var4).method_1020(var2.method_73189()));
      float[] var8 = angles(var6, var7.method_1005());
      float var9 = centreKnown ? class_3532.method_15393(var8[0] - centreYaw) : 0.0F;
      float var10 = centreKnown ? var8[1] - centrePitch : 0.0F;
      centreYaw = var8[0];
      centrePitch = var8[1];
      centreKnown = true;
      class_243 var11 = var1.method_33571();
      float[] var12 = angles(var11, aimPoint(var1, var11, var2.method_5829()));
      h.w var13 = motion.step(
         class_3532.method_15393(var12[0] - var1.method_36454()),
         var12[1] - var1.method_36455(),
         var9 / var5,
         var10 / var5,
         var3.speed.get(),
         (Double)var0.field_1690.method_42495().method_41753(),
         y.ZOOM.mouseScale(),
         var3.vertical.enabled(),
         var5
      );
      float var14 = (float)Math.hypot(var13.yaw(), var13.pitch());
      if (var14 > 1.0E-5F) {
         var1.method_5872(var13.yaw() / 0.15F, var13.pitch() / 0.15F);
         devFastest = Math.max(devFastest, var14 / var5);
         devTurned += var14;
      }
   }

   private static class_243 aimPoint(class_746 var0, class_243 var1, class_238 var2) {
      double var3 = var2.method_17939();
      double var5 = var2.method_17940();
      double var7 = var2.method_17941();
      class_243 var9 = var1.method_1019(var0.method_5828(1.0F).method_1021(var1.method_1022(var2.method_1005())));
      return new class_243(
         class_3532.method_15350(var9.field_1352, var2.field_1323 + var3 * 0.3, var2.field_1320 - var3 * 0.3),
         class_3532.method_15350(var9.field_1351, var2.field_1322 + var5 * 0.45, var2.field_1322 + var5 * 0.85),
         class_3532.method_15350(var9.field_1350, var2.field_1321 + var7 * 0.3, var2.field_1324 - var7 * 0.3)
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

   public static void dev(String var0) {
      if (var0.equals("reset")) {
         devFastest = 0.0F;
         devTurned = 0.0F;
      } else {
         qo.LOGGER.info("Aim Assist: target {} fastest {}°/s turned {}°", new Object[]{target, devFastest, devTurned});
      }
   }

   public static float devFastest() {
      return devFastest;
   }

   public static float devTurned() {
      return devTurned;
   }

}
