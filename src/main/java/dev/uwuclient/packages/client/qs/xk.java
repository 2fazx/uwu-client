package dev.uwuclient.packages.client.qs;

import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.qs.q;
import dev.uwuclient.qs.t;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1109;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3675;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3f;

public final class xk {
   private static final e motion = new e();
   private static final a drive = new a();
   private static final x4 kin = new x4();
   private static final xg ground = new xg();
   private static class_638 level;
   private static class_243 position = class_243.field_1353;
   private static class_243 previousPosition = class_243.field_1353;
   private static class_243 lastPlayer;
   private static class_243 parkedTarget;
   private static String style;
   private static t.r spec;
   private static class_5498 savedCamera;
   private static int ticks;
   private static float boardingPlayerYaw;
   private static float throttleDemand;
   private static float indicatorClock;
   private static boolean wantsHop;
   private static boolean engineOn;
   private static boolean doorShut;
   private static final List<Vector3f> entryPath = new ArrayList<>();
   private static float[] devCamera;
   private static String preloaded = NativeModuleVault.literal(xk.class, "2ChbZ33cmdFWCxrmt9OWP13My6KsZbcAOajp9g==");
   private static String notice = NativeModuleVault.literal(xk.class, "C0fMkw8M3pfHQV1kfmIwmQu0WZjNd/Uw5kulrQ==");
   private static int noticeTicks;

   private xk() {
   }

   public static t.r spec() {
      String var0 = dev.uwuclient.eb.y.MOUNTS.style.get();
      if (spec == null || !var0.equals(style)) {
         style = var0;
         spec = t.get(var0);
      }

      return spec;
   }

   public static void tick(class_310 var0) {
      if (level != var0.field_1687) {
         clear();
         level = var0.field_1687;
      }

      if (!dev.uwuclient.eb.y.MOUNTS.enabled() || var0.field_1687 == null || var0.field_1724 == null || !var0.field_1724.method_5805()) {
         clear();
      } else if (!available(var0)) {
         if (motion.riding()) {
            dismount();
         }

         lastPlayer = var0.field_1724.method_73189();
         g.stop();
      } else if (var0.method_1493()) {
         g.stop();
      } else {
         ticks++;
         if (noticeTicks > 0) {
            noticeTicks--;
         }

         String var1 = dev.uwuclient.eb.y.MOUNTS.style.get();
         if (!var1.equals(style)) {
            boolean var2 = motion.visible();
            spec();
            if (var2) {
               clear();
               summon();
            }
         }

         t.r var13 = spec();
         if (!var1.equals(preloaded) && o.acquire(var13.id()) != null) {
            preloaded = var1;
         }

         n.warmUp();
         if (!motion.visible()) {
            lastPlayer = var0.field_1724.method_73189();
            g.stop();
         } else {
            class_243 var3 = var0.field_1724.method_73189();
            class_243 var4 = lastPlayer == null ? class_243.field_1353 : var3.method_1020(lastPlayer);
            double var5 = var4.method_37267();
            if (lastPlayer != null && var3.method_1025(lastPlayer) > 64.0) {
               if (motion.riding()) {
                  position = var3;
                  previousPosition = var3;
                  ground.reset();
                  kin.reset(var0.field_1724.method_36454());
               }

               lastPlayer = var3;
            } else {
               lastPlayer = var3;
               boolean var7 = controlsAvailable(var0);
               if (motion.riding() && var7 && var0.field_1690.field_1832.method_1434()) {
                  dismount();
               }

               boolean var8 = entering();
               if (var8 && !doorShut && var13.kind() == t.j.CAR && motion.boarding(1.0F) > 0.62F) {
                  doorShut = true;
                  play(class_3417.field_14819, 0.72F, 0.55F);
               }

               if (motion.riding() && !var8 && !engineOn) {
                  engineOn = true;
                  g.start(var13);
               }

               if (motion.riding() && var0.field_1724.method_31549().field_7479) {
                  dismount();
               }

               previousPosition = position;
               boolean var9 = var0.field_1724.method_24828() || !ground.airborne();
               if (motion.riding()) {
                  if (!var0.method_1496()) {
                     kin.heading(var0.field_1724.method_36454());
                  }

                  float var10 = var7 && !var8 && var0.method_1496()
                     ? (var0.field_1690.field_1913.method_1434() ? 1 : 0) - (var0.field_1690.field_1849.method_1434() ? 1 : 0)
                     : 0.0F;
                  kin.tick(0.05F, var8 ? 0.0 : var4.field_1352, var8 ? 0.0 : var4.field_1350, var10, var9, var7 && !var8, var13);
                  motion.tickDriving(0.05F, var8 ? 0.0F : (float)(var5 * 20.0), kin.yaw(1.0F), kin.steering(1.0F), false);
               } else {
                  motion.tick(0.05F, 0.0F, motion.yaw(1.0F), false);
               }

               float var14 = var7 && !var8 ? (var0.field_1690.field_1894.method_1434() ? 1 : 0) - (var0.field_1690.field_1881.method_1434() ? 1 : 0) : 0.0F;
               throttleDemand = var14;
               int var11 = drive.gear();
               drive.tick(
                  0.05F,
                  motion.riding() && !var8,
                  var13,
                  var14,
                  var8 ? 0.0F : (float)(var5 * 20.0),
                  kin.signedDistance() * 20.0F,
                  -kin.steering(1.0F),
                  dev.uwuclient.eb.y.MOUNTS.acceleration.floatValue(),
                  dev.uwuclient.eb.y.MOUNTS.gearbox.is("Manual"),
                  ground.landing(1.0F)
               );
               if (drive.gear() != var11 && var7) {
                  g.shift();
                  shiftPuff(var0);
               }

               indicatorClock += 0.05F;
               wantsHop = var0.method_1496()
                  && motion.riding()
                  && !var8
                  && var7
                  && var0.field_1724.method_24828()
                  && var14 != 0.0F
                  && blockedAhead(var0, var13, var14);
               if (motion.riding()) {
                  float var12 = motion.boarding(1.0F);
                  if (var12 >= 0.999F) {
                     position = var3;
                  } else if (var12 > 0.8F || var3.method_1025(position) < 0.09) {
                     position = position.method_35590(var3, 0.36);
                  }

                  if (var7 && !var8) {
                     ridingEffects(var0, var5, var13);
                  }
               } else {
                  if (parkedTarget != null) {
                     position = position.method_35590(parkedTarget, 0.22);
                     if (position.method_1025(parkedTarget) < 4.0E-4) {
                        position = parkedTarget;
                        parkedTarget = null;
                     }
                  }

                  class_243 var15 = position.method_1020(previousPosition);
                  kin.tick(0.05F, var15.field_1352, var15.field_1350, 0.0F, false, false, var13);
                  if (var3.method_1025(position) > 16384.0) {
                     clear();
                  }
               }

               if (motion.visible()) {
                  ground.tick(
                     var0,
                     var13,
                     position,
                     yaw(1.0F),
                     motion.riding() ? var3.field_1351 : (ground.ready() ? ground.y(1.0F) : position.field_1351),
                     motion.riding()
                  );
                  g.tick(
                     var0,
                     motion.riding() && var7 && !var8,
                     var13,
                     drive.rpm(1.0F),
                     drive.throttle(1.0F),
                     drive.startup(1.0F),
                     drive.gear(),
                     motion.speed(),
                     drive.stunt(1.0F),
                     kin.steering(1.0F)
                  );
               }
            }
         }
      }
   }

   public static boolean available(class_310 var0) {
      return dev.uwuclient.eb.y.MOUNTS.enabled()
         && var0.field_1687 != null
         && var0.field_1724 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1724.method_5765()
         && !var0.field_1724.method_6113()
         && !var0.field_1724.method_6128()
         && !var0.field_1724.method_5681()
         && !var0.field_1724.method_5869();
   }

   public static void keyAction() {
      class_310 var0 = class_310.method_1551();
      if (available(var0) && var0.field_1755 == null && var0.method_18506() == null && var0.method_1569() && var0.field_1729.method_1613()) {
         boolean var1 = class_3675.method_15987(var0.method_22683(), 342) || class_3675.method_15987(var0.method_22683(), 346);
         if (var1) {
            cycle();
         } else {
            summon();
         }
      }
   }

   public static void boardAction() {
      if (controlsAvailable(class_310.method_1551()) && motion.visible()) {
         interact();
      }
   }

   public static void interact() {
      class_310 var0 = class_310.method_1551();
      if (available(var0)) {
         if (!motion.visible()) {
            summon();
         } else if (motion.riding()) {
            dismount();
         } else if (var0.field_1724.method_31549().field_7479) {
            tell("Land before entering your ride");
         } else {
            t.r var1 = spec();
            float var2 = planEntry(var1, toRide(var0.field_1724.method_33571()));
            if (!var0.method_1496()) {
               var2 = 0.35F;
            }

            if (!motion.enter(canEnter(), var2)) {
               tell("Come closer to your ride");
            } else {
               drive.enter(var1);
               kin.heading(motion.yaw(1.0F));
               if (var0.method_1496()) {
                  var0.field_1724.method_5728(false);
               }

               boardingPlayerYaw = kin.yaw(1.0F) - e.wrap(kin.yaw(1.0F) - var0.field_1724.method_36454());
               throttleDemand = 0.0F;
               doorShut = false;
               engineOn = false;
               c.boot();
               if (dev.uwuclient.eb.y.MOUNTS.autoCamera.enabled()) {
                  savedCamera = var0.field_1690.method_31044();
                  var0.field_1690.method_31043(class_5498.field_26664);
               }

               parkedTarget = null;
               lastPlayer = var0.field_1724.method_73189();
               noticeTicks = 0;
            }
         }
      }
   }

   private static Vector3f toRide(class_243 var0) {
      class_243 var1 = var0.method_1020(renderPosition(1.0F));
      double var2 = Math.toRadians(motion.yaw(1.0F));
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      return new Vector3f(
         (float)(var1.field_1352 * var4 + var1.field_1350 * var6), (float)var1.field_1351, (float)(-var1.field_1352 * var6 + var1.field_1350 * var4)
      );
   }

   private static float planEntry(t.r var0, Vector3f var1) {
      Vector3f var2 = var0.eye();
      Vector3f var3 = var0.seat();
      float var4 = var1.x >= 0.0F ? 1.0F : -1.0F;
      entryPath.clear();
      entryPath.add(var1);
      if (var0.kind() != t.j.CAR) {
         entryPath.add(new Vector3f(var4 * 0.55F, var2.y + 0.16F, var3.z - 0.02F));
         entryPath.add(new Vector3f(var4 * 0.14F, var2.y + 0.14F, var3.z + 0.05F));
         entryPath.add(new Vector3f(var2));
         return 0.85F;
      } else {
         float var5 = var0.halfWidth();
         float var6 = var2.z + 0.08F;
         entryPath.add(new Vector3f(var4 * (var5 + 0.14F), var2.y + 0.07F, var6));
         entryPath.add(new Vector3f(var4 * (var5 - 0.16F), var2.y - 0.05F, var6 - 0.02F));
         if (var4 > 0.0F) {
            entryPath.add(new Vector3f(var2));
            return 1.2F;
         } else {
            entryPath.add(new Vector3f(-var2.x, var2.y, var2.z));
            entryPath.add(new Vector3f(-var2.x * 0.4F, var2.y - 0.04F, var2.z - 0.01F));
            entryPath.add(new Vector3f(var2));
            return 2.0F;
         }
      }
   }

   public static boolean entering() {
      return motion.riding() && motion.boarding(1.0F) < 1.0F;
   }

   static Vector3f entryEye(float var0, Vector3f var1) {
      if (entryPath.size() < 2) {
         return var1.set(spec().eye());
      } else {
         float var2 = Math.clamp(motion.boarding(var0), 0.0F, 1.0F);
         int var3 = entryPath.size() - 1;
         float var4 = var2 * var2 * (3.0F - 2.0F * var2) * var3;
         int var5 = Math.min(var3 - 1, (int)var4);
         float var6 = var4 - var5;
         float var7 = var6 * var6;
         float var8 = var7 * var6;
         Vector3f var9 = entryPath.get(Math.max(0, var5 - 1));
         Vector3f var10 = entryPath.get(var5);
         Vector3f var11 = entryPath.get(var5 + 1);
         Vector3f var12 = entryPath.get(Math.min(var3, var5 + 2));
         return var1.set(
            spline(var9.x, var10.x, var11.x, var12.x, var6, var7, var8),
            spline(var9.y, var10.y, var11.y, var12.y, var6, var7, var8),
            spline(var9.z, var10.z, var11.z, var12.z, var6, var7, var8)
         );
      }
   }

   private static float spline(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      return 0.5F
         * (2.0F * var1 + (var2 - var0) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (3.0F * var1 - var0 - 3.0F * var2 + var3) * var6);
   }

   public static void frame(float var0) {
      class_310 var1 = class_310.method_1551();
      if (entering() && var1.field_1724 != null && var1.field_1690.method_31044().method_31034()) {
         float var2 = var1.field_1724.method_36455();
         var1.field_1724.method_36457(var2 + (8.0F - var2) * (1.0F - (float)Math.exp(-var0 * 5.0F)));
      }
   }

   public static void devCamera(float[] var0) {
      devCamera = var0;
   }

   public static float[] devCamera() {
      return devCamera;
   }

   public static void summon() {
      class_310 var0 = class_310.method_1551();
      if (available(var0)) {
         t.r var1 = spec();
         class_243 var2 = findSpot(
            var0, var1, var0.field_1724.method_36454(), new double[]{0.0, 45.0, -45.0, 90.0, -90.0, 180.0}, Math.max(3.2, var1.halfLength() * 0.5 + 1.9)
         );
         if (var2 == null) {
            tell("Find a flat, open space to summon your ride");
         } else {
            restoreCamera();
            g.stop();
            drive.reset();
            ground.reset();
            throttleDemand = 0.0F;
            previousPosition = var2;
            position = var2;
            k.reset();
            parkedTarget = null;
            float var3 = var0.field_1724.method_36454() + 160.0F;
            motion.summon(var3);
            kin.reset(var3);
            lastPlayer = var0.field_1724.method_73189();
            play(class_3417.field_26980, 0.85F, 0.7F);
            if (dev.uwuclient.eb.y.MOUNTS.particles.enabled()) {
               for (int var4 = 0; var4 < 28; var4++) {
                  double var5 = var4 * Math.PI * 2.0 / 28.0;
                  var0.field_1687
                     .method_8406(
                        class_2398.field_11207,
                        var2.field_1352 + Math.cos(var5) * 1.4,
                        var2.field_1351 + 0.12,
                        var2.field_1350 + Math.sin(var5) * 1.4,
                        0.0,
                        0.022,
                        0.0
                     );
               }
            }

            noticeTicks = 0;
         }
      }
   }

   private static class_243 findSpot(class_310 var0, t.r var1, float var2, double[] var3, double var4) {
      double var6 = Math.toRadians(var2);

      for (double var11 : var3) {
         double var13 = var6 + Math.toRadians(var11);
         double var15 = var0.field_1724.method_23317() - Math.sin(var13) * var4;
         double var17 = var0.field_1724.method_23321() + Math.cos(var13) * var4;
         class_2338 var19 = class_2338.method_49637(var15, var0.field_1724.method_23318(), var17);
         if (var0.field_1687.method_22340(var19)) {
            class_243 var20 = new class_243(var15, var0.field_1724.method_23318() + 1.5, var17);
            class_3965 var21 = var0.field_1687
               .method_17742(new class_3959(var20, var20.method_1031(0.0, -4.5, 0.0), class_3960.field_17558, class_242.field_1347, var0.field_1724));
            if (var21.method_17783() == class_240.field_1332
               && var21.method_17780() == class_2350.field_11036
               && var0.field_1687.method_8316(var21.method_17777()).method_15769()) {
               class_243 var22 = var21.method_17784();
               double var23 = var1.halfWidth();
               double var25 = var1.halfLength();
               double var27 = var1.height();
               double var29 = var6 + Math.toRadians(160.0);
               double var31 = Math.abs(Math.cos(var29)) * var23 + Math.abs(Math.sin(var29)) * var25;
               double var33 = Math.abs(Math.sin(var29)) * var23 + Math.abs(Math.cos(var29)) * var25;
               class_238 var35 = new class_238(
                  var22.field_1352 - var31,
                  var22.field_1351 + 0.05,
                  var22.field_1350 - var33,
                  var22.field_1352 + var31,
                  var22.field_1351 + var27,
                  var22.field_1350 + var33
               );
               if (var0.field_1687.method_8587(var0.field_1724, var35)) {
                  boolean var36 = true;

                  for (int var37 = 0; var37 < 4; var37++) {
                     double var38 = (var37 % 2 == 0 ? -0.72 : 0.72) * var23;
                     double var40 = (var37 < 2 ? -0.72 : 0.72) * var25;
                     class_243 var42 = var22.method_1031(
                        var38 * Math.cos(var29) - var40 * Math.sin(var29), 0.25, var38 * Math.sin(var29) + var40 * Math.cos(var29)
                     );
                     class_3965 var43 = var0.field_1687
                        .method_17742(new class_3959(var42, var42.method_1031(0.0, -0.7, 0.0), class_3960.field_17558, class_242.field_1348, var0.field_1724));
                     if (var43.method_17783() != class_240.field_1332) {
                        var36 = false;
                        break;
                     }
                  }

                  if (var36) {
                     return var22;
                  }
               }
            }
         }
      }

      return null;
   }

   public static boolean canEnter() {
      class_310 var0 = class_310.method_1551();
      t.r var1 = spec();
      double var2 = Math.max(3.4, var1.halfLength() + 0.9);
      if (motion.visible() && !motion.riding() && available(var0) && !(var0.field_1724.method_5707(position) > var2 * var2)) {
         class_243 var4 = position.method_1031(0.0, 0.7, 0.0);
         class_3965 var5 = var0.field_1687
            .method_17742(new class_3959(var0.field_1724.method_33571(), var4, class_3960.field_17558, class_242.field_1348, var0.field_1724));
         return var5.method_17783() == class_240.field_1333 || var5.method_17784().method_1025(var4) < 0.25;
      } else {
         return false;
      }
   }

   public static void dismount() {
      if (motion.riding()) {
         class_310 var0 = class_310.method_1551();
         t.r var1 = spec();
         motion.leave();
         drive.leave();
         throttleDemand = 0.0F;
         g.stop();
         parkedTarget = findSpot(var0, var1, motion.yaw(1.0F) - 160.0F, new double[]{160.0, 0.0, -20.0, 20.0, 90.0, -90.0}, var1.halfLength() + 1.1);
         restoreCamera();
         noticeTicks = 0;
      }
   }

   public static void cycle() {
      q var0 = dev.uwuclient.eb.y.MOUNTS;
      List var1 = var0.style.modes();
      String var2 = (String)var1.get((var1.indexOf(var0.style.get()) + 1) % var1.size());
      clear();
      var0.selectStyle(var2);
      spec();
      summon();
   }

   public static void clear() {
      motion.clear();
      drive.reset();
      ground.reset();
      kin.reset(0.0F);
      throttleDemand = 0.0F;
      boardingPlayerYaw = 0.0F;
      g.stop();
      restoreCamera();
      lastPlayer = null;
      parkedTarget = null;
      noticeTicks = 0;
      k.reset();
   }

   private static void restoreCamera() {
      if (savedCamera != null) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1690.method_31044() == class_5498.field_26664) {
            var0.field_1690.method_31043(savedCamera);
         }

         savedCamera = null;
      }
   }

   private static void ridingEffects(class_310 var0, double var1, t.r var3) {
      if (dev.uwuclient.eb.y.MOUNTS.particles.enabled() && var3.hasEngine()) {
         if (!var3.bike() && Math.abs(kin.steering(1.0F)) > 0.75F && motion.speed() > 4.6F && ticks % 2 == 0) {
            for (int var4 = 2; var4 < 4; var4++) {
               t.a var5 = var3.wheels()[var4];
               if (var5 != null) {
                  class_243 var6 = attachment(var5.center().x, 0.05F, var5.center().z);
                  var0.field_1687.method_8406(class_2398.field_11204, var6.field_1352, var6.field_1351, var6.field_1350, 0.0, 0.01, 0.0);
               }
            }
         }

         int var12 = !(drive.throttle(1.0F) > 0.45F) && !(drive.stunt(1.0F) > 0.2F) ? 7 : 2;
         if (ticks % var12 == 0) {
            double var13 = Math.toRadians(yaw(1.0F));

            for (Vector3f var8 : var3.exhausts()) {
               class_243 var9 = attachment(var8.x, var8.y, var8.z);
               double var10 = 0.028 + drive.throttle(1.0F) * 0.055 + drive.stunt(1.0F) * 0.025;
               var0.field_1687
                  .method_8406(
                     class_2398.field_11251, var9.field_1352, var9.field_1351, var9.field_1350, Math.sin(var13) * var10, 0.012, -Math.cos(var13) * var10
                  );
            }
         }
      }
   }

   private static void shiftPuff(class_310 var0) {
      t.r var1 = spec();
      if (dev.uwuclient.eb.y.MOUNTS.particles.enabled() && !(drive.rpm(1.0F) < 0.5F)) {
         for (Vector3f var3 : var1.exhausts()) {
            class_243 var4 = attachment(var3.x, var3.y, var3.z - 0.05F);
            var0.field_1687.method_8406(class_2398.field_27783, var4.field_1352, var4.field_1351, var4.field_1350, 0.0, 0.003, 0.0);
         }
      }
   }

   private static class_243 attachment(float var0, float var1, float var2) {
      return n.worldPoint(var0, var1, var2, 1.0F);
   }

   private static boolean blockedAhead(class_310 var0, t.r var1, float var2) {
      double var3 = Math.toRadians(yaw(1.0F));
      double var5 = -Math.sin(var3) * var2;
      double var7 = Math.cos(var3) * var2;
      class_243 var9 = var0.field_1724.method_73189();
      class_238 var10 = var0.field_1724.method_5829();

      for (double var14 : new double[]{0.45, 0.85}) {
         class_238 var16 = var10.method_989(var5 * var14, 0.07, var7 * var14);
         if (!var0.field_1687.method_8587(var0.field_1724, var16)) {
            class_238 var17 = var10.method_989(var5 * var14, 1.15, var7 * var14);
            return var0.field_1687.method_8587(var0.field_1724, var17) && var0.field_1687.method_8587(var0.field_1724, var10.method_989(0.0, 1.25, 0.0));
         }
      }

      return false;
   }

   public static boolean controlsAvailable(class_310 var0) {
      return available(var0)
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.method_1493()
         && var0.method_1569()
         && var0.field_1729.method_1613();
   }

   public static void action() {
      class_310 var0 = class_310.method_1551();
      if (mounted() && controlsAvailable(var0)) {
         t.r var1 = spec();
         if (var1.kind() == t.j.BICYCLE) {
            g.horn();
         } else {
            if (drive.action()) {
               g.stunt(var1);
               show(actionLabel());
            }
         }
      }
   }

   public static void horn() {
      if (mounted() && controlsAvailable(class_310.method_1551())) {
         g.horn();
      }
   }

   public static void shift(int var0) {
      class_310 var1 = class_310.method_1551();
      if (mounted() && controlsAvailable(var1)) {
         if (drive.shift(var0)) {
            boolean var2 = !dev.uwuclient.eb.y.MOUNTS.gearbox.is("Manual");
            dev.uwuclient.eb.y.MOUNTS.gearbox.set("Manual");
            g.shift();
            shiftPuff(var1);
            if (var2) {
               tell("Manual · Gear " + drive.gear());
            } else {
               show("Manual · Gear " + drive.gear());
            }
         }
      }
   }

   public static float inputScale() {
      class_310 var0 = class_310.method_1551();
      if (!var0.method_1496()) {
         return 1.0F;
      } else {
         return mounted()
               && dev.uwuclient.eb.y.MOUNTS.smoothThrottle.enabled()
               && controlsAvailable(var0)
               && var0.field_1724.method_24828()
               && !var0.field_1724.method_31549().field_7479
            ? drive.inputScale(dev.uwuclient.eb.y.MOUNTS.gearbox.is("Manual"))
            : 1.0F;
      }
   }

   public static boolean driving() {
      return mounted() && available(class_310.method_1551());
   }

   public static boolean wantsHop() {
      return wantsHop;
   }

   public static class_241 drivingInput(class_241 var0) {
      if (!driving()) {
         return var0;
      } else {
         class_310 var1 = class_310.method_1551();
         if (!var1.method_1496()) {
            return var0;
         } else if (!controlsAvailable(var1)) {
            return class_241.field_1340;
         } else if (entering()) {
            return walkToRide(var1);
         } else {
            x4.b var2 = kin.input(var0.field_1342, var1.field_1724.method_36454());
            return new class_241(var2.sideways(), var2.forward());
         }
      }
   }

   private static class_241 walkToRide(class_310 var0) {
      class_243 var1 = position.method_1020(var0.field_1724.method_73189());
      double var2 = var1.method_37267();
      if (var2 < 0.12) {
         return class_241.field_1340;
      } else {
         float var4 = (float)Math.min(1.0, var2 / 0.45);
         double var5 = Math.toRadians(e.wrap((float)Math.toDegrees(Math.atan2(-var1.field_1352, var1.field_1350)) - var0.field_1724.method_36454()));
         return new class_241((float)(-Math.sin(var5)) * var4, (float)Math.cos(var5) * var4);
      }
   }

   public static float cameraYawOffset(float var0) {
      if (driving() && class_310.method_1551().method_1496()) {
         float var1 = kin.yaw(var0) - boardingPlayerYaw;
         if (!entering()) {
            return var1;
         } else {
            float var2 = Math.clamp((boarding(var0) - 0.08F) / 0.8F, 0.0F, 1.0F);
            return var1 * var2 * var2 * (3.0F - 2.0F * var2);
         }
      } else {
         return 0.0F;
      }
   }

   public static float speedKmh(float var0) {
      return driving() ? kin.speedKmh(var0) : 0.0F;
   }

   public static int dashboardGear() {
      if (driving() && !(startup(1.0F) < 0.1F)) {
         if (!(kin.signedDistance() < -0.001F) && (!(throttleDemand < 0.0F) || !(kin.speedKmh(1.0F) < 2.5F))) {
            return throttleDemand == 0.0F && kin.speedKmh(1.0F) < 0.2F ? 0 : gear();
         } else {
            return -1;
         }
      } else {
         return 0;
      }
   }

   public static String actionLabel() {
      return switch (spec().kind()) {
         case MOTORBIKE -> "Wheelie";
         case BICYCLE -> "Bell";
         default -> "Rev engine";
      };
   }

   public static float throttle(float var0) {
      return drive.throttle(var0);
   }

   public static float rpm(float var0) {
      return drive.rpm(var0);
   }

   public static float startup(float var0) {
      return drive.startup(var0);
   }

   public static float stunt(float var0) {
      return drive.stunt(var0);
   }

   public static float brake(float var0) {
      return drive.brake(var0);
   }

   public static int gear() {
      return drive.gear();
   }

   public static float actionCooldown() {
      return drive.cooldown();
   }

   public static float demand() {
      return throttleDemand;
   }

   public static float indicatorClock() {
      return indicatorClock;
   }

   public static void pose(p var0, float var1) {
      t.r var2 = spec();
      var0.yaw = yaw(var1);
      var0.groundPitch = ground.pitch(var1);
      var0.groundRoll = ground.roll(var1);
      var0.bodyPitch = Math.clamp(drive.pitch(var1), -0.06F, 0.06F);
      var0.bodyRoll = drive.bank(var1);
      float var3 = (float)Math.sin(startup(var1) * Math.PI) * (float)Math.sin(time(var1) * 32.0F) * 0.006F;
      float var4 = var2.hasEngine() && mounted() ? (float)Math.sin(time(var1) * 44.0F) * 0.0014F * (1.0F - Math.min(1.0F, speed() / 3.0F)) : 0.0F;
      var0.heave = drive.heave(var1) + var3 + var4 + (var2.bike() ? 0.0F : (float)Math.sin(time(var1) * 11.0F) * 0.004F * Math.min(1.0F, speed() / 5.6F));
      float var5 = var2.kind() == t.j.MOTORBIKE ? 0.15F : (var2.kind() == t.j.BICYCLE ? -0.075F : 0.0F);
      var0.lean = -drive.lean(var1) + var5 * (1.0F - boarding(var1));
      var0.wheelie = var2.kind() == t.j.MOTORBIKE ? drive.stunt(var1) * 0.62F : 0.0F;
      var0.steer = kin.steering(var1);
      var0.wheelAngle = kin.angleRadians(var2, var1);
      var0.crank = kin.crank(var1);
      var0.swing = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         var0.spin[var6] = kin.spin(var6, var1);
         var0.travel[var6] = ground.travel(var6, var1);
      }

      var0.needleSpeed = speedKmh(var1);
      var0.needleRpm = rpm(var1);
   }

   private static void play(class_3414 var0, float var1, float var2) {
      q var3 = dev.uwuclient.eb.y.MOUNTS;
      if (var3.sounds.enabled() && var3.volume.get() > 0.0) {
         class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var0, var1, var2 * var3.volume.floatValue()));
      }
   }

   private static void show(String var0) {
      notice = var0;
      noticeTicks = 90;
   }

   private static void tell(String var0) {
      show(var0);
      dev.uwuclient.o.d.push(dev.uwuclient.eb.y.MOUNTS.name(), var0, dev.uwuclient.eb.y.MOUNTS.icon(), false);
   }

   public static String notice() {
      return noticeTicks > 0 ? notice : "";
   }

   public static String keyName() {
      return dev.uwuclient.eb.y.MOUNTS.key() == -1 ? "Unbound" : dev.uwuclient.packages.client.e7.e.c.keyName(dev.uwuclient.eb.y.MOUNTS.key());
   }

   public static String boardKeyName() {
      return dev.uwuclient.packages.client.e7.e.c.keyName(dev.uwuclient.eb.y.MOUNTS.boardKey.key());
   }

   public static boolean visible() {
      return dev.uwuclient.eb.y.MOUNTS.enabled() && motion.visible();
   }

   public static boolean mounted() {
      return visible() && motion.riding();
   }

   public static String style() {
      return spec().name();
   }

   public static boolean bike() {
      return spec().bike();
   }

   public static class_243 renderPosition(float var0) {
      class_310 var1 = class_310.method_1551();
      class_243 var2 = mounted() && motion.boarding(1.0F) >= 0.999F && var1.field_1724 != null
         ? var1.field_1724.method_30950(var0)
         : previousPosition.method_35590(position, Math.clamp(var0, 0.0F, 1.0F));
      return ground.ready() ? new class_243(var2.field_1352, ground.y(var0), var2.field_1350) : var2;
   }

   public static float yaw(float var0) {
      return motion.yaw(var0);
   }

   public static float speed() {
      return motion.speed();
   }

   public static float steering() {
      return steering(1.0F);
   }

   public static float steering(float var0) {
      return mounted() ? kin.steering(var0) : motion.steering();
   }

   public static float boarding(float var0) {
      return motion.boarding(var0);
   }

   public static float time(float var0) {
      return motion.time(var0);
   }

   public static float crank(float var0) {
      return kin.crank(var0);
   }

   public static float lean(float var0) {
      return drive.lean(var0);
   }

}
