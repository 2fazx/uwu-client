package dev.uwuclient.e1;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.ex.s;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.ov.x;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class d extends v {
   private static final double[] SPEEDS = new double[]{
      0.1, 0.15, 0.2, 0.25, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9, 1.0, 1.2, 1.4, 1.6, 1.8, 2.0, 2.5, 3.0, 3.5, 4.0, 5.0, 6.0, 7.0, 8.0, 10.0
   };
   private static final double BLOCKS_PER_TICK = 0.5;
   private static final double SPRINT_FACTOR = 2.0;
   private static final double SMOOTH_RESPONSE = 0.35;
   private static final double STOPPED = 1.0E-4;
   private static final double DEGREES_PER_UNIT = 0.15;
   private static final float MAX_PITCH = 90.0F;
   private static final double SPEED_EPSILON = 1.0E-6;
   private static final double MAX_GLIDE_DISTANCE = 64.0;
   private static final float GLIDE_SECONDS = 0.55F;
   private static final double GLIDE_PER_SQRT_BLOCK = 0.12;
   private static final double LOCK_REACH = 256.0;
   private static final double LOCK_EMPTY = 12.0;
   private static final double LOCK_MIN_RADIUS = 1.0;
   private static final double LOCK_MAX_RADIUS = 512.0;
   private static final double LOCK_MAX_ELEVATION = 89.0;
   private static final double CIRCLE_PACE_RADIUS = 4.0;
   public final t speed;
   public final t vertical;
   public final dev.uwuclient.eb.k.v smooth;
   public final dev.uwuclient.eb.k.v scroll;
   public final t sensitivity;
   public final dev.uwuclient.eb.k.v crosshair;
   public final dev.uwuclient.eb.k.v hands;
   public final k lockKey;
   public final t circleSpeed;
   public final dev.uwuclient.eb.k.v keepMoving;
   public final dev.uwuclient.eb.k.v keepBotsPlaying;
   public final dev.uwuclient.eb.k.v exitOnHurt;
   private boolean active;
   private class_746 body;
   private class_10185 bodyKeys = class_10185.field_54098;
   private class_5498 cameraBefore;
   private int lastHurtTime;
   private double x;
   private double y;
   private double z;
   private double prevX;
   private double prevY;
   private double prevZ;
   private float yaw;
   private float pitch;
   private float prevYaw;
   private float prevPitch;
   private double vx;
   private double vy;
   private double vz;
   private boolean locked;
   private double lockX;
   private double lockY;
   private double lockZ;
   private double orbitYaw;
   private double radius;
   private double height;
   private double prevOrbitYaw;
   private double prevRadius;
   private double prevHeight;
   private double vAround;
   private double vOut;
   private double vUp;
   private boolean returning;
   private long returnStart;
   private float returnSeconds;
   private float shownPartialTick = 1.0F;
   private double fromX;
   private double fromY;
   private double fromZ;
   private float fromYaw;
   private float fromPitch;
   private int speedChanges;
   private int speedDirection;
   private int limitHits;

   public d() {
      super("freecam", "Freecam", "Fly the camera freely, through walls, while your body stays put", "move-3d", b.PLAYER);
      this.section("Camera");
      this.speed = this.number(
         "speed",
         "Speed",
         "1× is about creative flight. Scroll while flying to change it, sprint doubles it",
         1.0,
         SPEEDS[0],
         SPEEDS[SPEEDS.length - 1],
         0.05,
         t.j.MULTIPLIER
      );
      this.vertical = this.number("vertical", "Vertical speed", "Up and down (jump and sneak) as a share of the speed", 1.0, 0.25, 3.0, 0.05, t.j.PERCENT);
      this.smooth = this.bool("smooth", "Smooth", "Speed up and slow down softly instead of stopping dead", true);
      this.scroll = this.bool("scroll", "Scroll for speed", "While flying, the wheel changes the speed instead of the hotbar slot", true);
      this.sensitivity = this.number(
         "sensitivity", "Look sensitivity", "How fast the mouse turns the camera, compared with turning yourself", 1.0, 0.25, 2.0, 0.05, t.j.PERCENT
      );
      this.crosshair = this.bool("crosshair", "Show crosshair", "Your crosshair stays in the middle of the screen while you fly", true);
      this.hands = this.bool("hands", "Show hands", "Your hands and held item stay in view while you fly", true);
      this.lockKey = this.add(
         new k("lock_key", "Lock on", "While flying: locks the camera on what you look at, then your movement keys circle round it. Press again to let go", 82)
      );
      this.circleSpeed = this.number(
         "circle_speed",
         "Circle speed",
         "How fast A and D take a locked camera round the point; closer and further, up and down, keep to the same pace. Sprint doubles it",
         30.0,
         5.0,
         120.0,
         5.0,
         t.j.unit("°/s")
      );
      this.section("Body");
      this.keepMoving = this.bool("keep_moving", "Keep moving", "Movement keys you hold as Freecam starts keep moving your body", true);
      this.keepBotsPlaying = this.bool(
         "keep_bots_playing", "Keep bots playing", "Enabled bots control your body while you fly the camera; taking damage keeps Freecam open", false
      );
      this.exitOnHurt = this.bool("exit_on_hurt", "Leave when hurt", "Freecam switches off the moment your body takes damage", true);
   }

   public void init() {
      ClientTickEvents.START_CLIENT_TICK.register(this::startTick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> var2.execute(this::resetConnection));
   }

   public boolean flying() {
      return this.active;
   }

   public boolean blocksBots() {
      return this.enabled() && !this.keepBotsPlaying.enabled();
   }

   private boolean botsPlaying() {
      return this.keepBotsPlaying.enabled() && B2.m11();
   }

   public boolean detached() {
      return this.active || this.returning;
   }

   public boolean showsHands() {
      return this.active && this.hands.enabled();
   }

   public boolean showsCrosshair() {
      return this.active && this.crosshair.enabled();
   }

   public boolean returning() {
      return this.returning;
   }

   @Override
   protected void onEnable() {
   }

   @Override
   protected void onDisable() {
      class_310 var1 = class_310.method_1551();
      double var2 = this.distance();
      if (this.active && var1.field_1724 != null && var1.field_1687 != null && var2 <= 64.0) {
         this.returning = true;
         float var4 = this.shownPartialTick;
         if (this.locked) {
            class_243 var5 = this.orbitPosition(var4);
            this.fromX = var5.field_1352;
            this.fromY = var5.field_1351;
            this.fromZ = var5.field_1350;
            this.fromYaw = this.orbitYaw(var4);
            this.fromPitch = this.orbitPitch(var4);
         } else {
            this.fromX = class_3532.method_16436(var4, this.prevX, this.x);
            this.fromY = class_3532.method_16436(var4, this.prevY, this.y);
            this.fromZ = class_3532.method_16436(var4, this.prevZ, this.z);
            this.fromYaw = class_3532.method_17821(var4, this.prevYaw, this.yaw);
            this.fromPitch = class_3532.method_16439(var4, this.prevPitch, this.pitch);
         }

         this.returnStart = System.nanoTime();
         this.returnSeconds = glideSeconds(var2);
      } else {
         this.finishReturn(var1);
      }

      this.active = false;
      this.locked = false;
      this.body = null;
      this.bodyKeys = class_10185.field_54098;
   }

   private void activate(class_310 var1, class_746 var2) {
      this.body = var2;
      class_243 var3 = var2.method_33571();
      if (this.returning) {
         float var4 = this.returnProgress();
         this.x = class_3532.method_16436(var4, this.fromX, var3.field_1352);
         this.y = class_3532.method_16436(var4, this.fromY, var3.field_1351);
         this.z = class_3532.method_16436(var4, this.fromZ, var3.field_1350);
         this.yaw = this.fromYaw + class_3532.method_15393(var2.method_36454() - this.fromYaw) * var4;
         this.pitch = class_3532.method_16439(var4, this.fromPitch, var2.method_36455());
      } else {
         this.x = var3.field_1352;
         this.y = var3.field_1351;
         this.z = var3.field_1350;
         this.yaw = var2.method_36454();
         this.pitch = var2.method_36455();
      }

      this.prevX = this.x;
      this.prevY = this.y;
      this.prevZ = this.z;
      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
      this.vx = this.vy = this.vz = 0.0;
      this.lastHurtTime = var2.field_6235;
      class_315 var5 = var1.field_1690;
      this.bodyKeys = this.keepMoving.enabled() && !this.botsPlaying()
         ? new class_10185(
            var5.field_1894.method_1434(),
            var5.field_1881.method_1434(),
            var5.field_1913.method_1434(),
            var5.field_1849.method_1434(),
            var5.field_1903.method_1434(),
            var5.field_1832.method_1434(),
            var5.field_1867.method_1434() || var2.method_5624()
         )
         : class_10185.field_54098;
      this.locked = false;
      if (!this.returning) {
         this.cameraBefore = var5.method_31044();
      }

      this.returning = false;
      if (var5.method_31044().method_31034()) {
         var5.method_31043(class_5498.field_26665);
      }

      this.active = true;
   }

   private float returnProgress() {
      float var1 = dev.uwuclient.ex.t.MENU.dt((float)(System.nanoTime() - this.returnStart) / 1.0E9F);
      return s.CUBIC_IN_OUT.apply(Math.min(1.0F, var1 / this.returnSeconds));
   }

   private static float glideSeconds(double var0) {
      return (float)class_3532.method_15350(0.55F * (0.75 + Math.sqrt(var0) * 0.12), 0.55F, 1.1F);
   }

   private void finishReturn(class_310 var1) {
      this.returning = false;
      if (this.cameraBefore != null && var1.field_1690.method_31044() != this.cameraBefore) {
         var1.field_1690.method_31043(this.cameraBefore);
      }

      this.cameraBefore = null;
   }

   private void exit(String var1, boolean var2) {
      if (var1 != null) {
         dev.uwuclient.o.d.push(this.name(), var1, this.icon(), false);
      }

      if (!var2) {
         this.active = false;
      }

      this.setEnabled(false);
   }

   private void resetConnection() {
      this.setEnabled(false);
      this.active = false;
      this.body = null;
      this.finishReturn(class_310.method_1551());
   }

   private void startTick(class_310 var1) {
      if (this.returning && this.returnProgress() >= 1.0F) {
         this.finishReturn(var1);
      }

      if (this.switchedOn() && dev.uwuclient.ov.x.allows()) {
         class_746 var2 = var1.field_1724;
         if (var2 != null && var1.field_1687 != null) {
            if (!this.active) {
               this.activate(var1, var2);
            } else if (var2 != this.body || var2.method_29504()) {
               this.exit(null, false);
            } else if (this.exitOnHurt.enabled() && !this.botsPlaying() && var2.field_6235 > this.lastHurtTime) {
               this.exit("Off: you were hit", true);
            } else {
               this.lastHurtTime = var2.field_6235;

               while (var1.field_1690.field_1824.method_1436()) {
               }

               if (this.locked) {
                  this.circle(var1.field_1690);
               } else {
                  this.fly(var1.field_1690);
               }
            }
         } else {
            if (this.active) {
               this.exit(null, false);
            }
         }
      } else {
         if (this.active && !dev.uwuclient.ov.x.allows()) {
            this.exit(null, false);
         }
      }
   }

   public boolean locked() {
      return this.active && this.locked;
   }

   public boolean onKey(int var1) {
      if (this.active && this.lockKey.matches(var1)) {
         this.toggleLock();
         return true;
      } else {
         return false;
      }
   }

   public void toggleLock() {
      if (this.active) {
         if (this.locked) {
            this.unlock();
         } else {
            class_310 var1 = class_310.method_1551();
            class_243 var2 = new class_243(this.x, this.y, this.z);
            class_243 var3 = class_243.method_1030(this.pitch, this.yaw);
            class_243 var4 = var2.method_1019(var3.method_1021(12.0));
            if (var1.field_1687 != null && this.body != null) {
               class_3965 var5 = var1.field_1687
                  .method_17742(new class_3959(var2, var2.method_1019(var3.method_1021(256.0)), class_3960.field_17559, class_242.field_1348, this.body));
               if (var5.method_17783() != class_240.field_1333) {
                  var4 = var5.method_17784();
               }
            }

            this.lockX = var4.field_1352;
            this.lockY = var4.field_1351;
            this.lockZ = var4.field_1350;
            double var15 = this.x - var4.field_1352;
            double var7 = this.z - var4.field_1350;
            this.radius = Math.max(1.0, Math.sqrt(var15 * var15 + var7 * var7));
            this.orbitYaw = var15 * var15 + var7 * var7 < 1.0E-6 ? this.yaw : Math.toDegrees(Math.atan2(var15, -var7));
            this.height = this.y - var4.field_1351;
            this.prevOrbitYaw = this.orbitYaw;
            this.prevRadius = this.radius;
            this.prevHeight = this.height;
            double var9 = Math.toRadians(this.orbitYaw);
            double var11 = Math.sin(var9);
            double var13 = -Math.cos(var9);
            this.vOut = this.vx * var11 + this.vz * var13;
            this.vAround = this.vx * Math.cos(var9) + this.vz * Math.sin(var9);
            this.vUp = this.vy;
            this.locked = true;
            this.syncFromOrbit();
         }
      }
   }

   private void unlock() {
      this.syncFromOrbit();
      double var1 = Math.toRadians(this.orbitYaw);
      this.vx = Math.sin(var1) * this.vOut + Math.cos(var1) * this.vAround;
      this.vz = -Math.cos(var1) * this.vOut + Math.sin(var1) * this.vAround;
      this.vy = this.vUp;
      this.prevX = this.x;
      this.prevY = this.y;
      this.prevZ = this.z;
      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
      this.locked = false;
   }

   private void circle(class_315 var1) {
      this.prevOrbitYaw = this.orbitYaw;
      this.prevRadius = this.radius;
      this.prevHeight = this.height;
      boolean var2 = class_310.method_1551().field_1755 == null;
      double var3 = var2 ? impulse(var1.field_1894.method_1434(), var1.field_1881.method_1434()) : 0.0;
      double var5 = var2 ? impulse(var1.field_1913.method_1434(), var1.field_1849.method_1434()) : 0.0;
      double var7 = var2 ? impulse(var1.field_1903.method_1434(), var1.field_1832.method_1434()) : 0.0;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var9 > 1.0) {
         var3 /= var9;
         var5 /= var9;
      }

      double var11 = Math.toRadians(this.circleSpeed.get()) / 20.0 * (var2 && var1.field_1867.method_1434() ? 2.0 : 1.0);
      double var13 = var11 * Math.max(this.radius, 4.0);
      double var15 = var5 * var11 * this.radius;
      double var17 = -var3 * var13;
      double var19 = var7 * var13 * this.vertical.get();
      if (this.smooth.enabled()) {
         this.vAround = this.vAround + (var15 - this.vAround) * 0.35;
         this.vOut = this.vOut + (var17 - this.vOut) * 0.35;
         this.vUp = this.vUp + (var19 - this.vUp) * 0.35;
      } else {
         this.vAround = var15;
         this.vOut = var17;
         this.vUp = var19;
      }

      if (Math.abs(this.vAround) < 1.0E-4 && Math.abs(this.vOut) < 1.0E-4 && Math.abs(this.vUp) < 1.0E-4) {
         this.vAround = this.vOut = this.vUp = 0.0;
      }

      this.orbitYaw = this.orbitYaw + Math.toDegrees(this.vAround / this.radius);
      this.radius = class_3532.method_15350(this.radius + this.vOut, 1.0, 512.0);
      this.height = this.height + this.vUp;
      this.syncFromOrbit();
   }

   private static double[] tilt(double var0, double var2, double var4) {
      double var6 = Math.sqrt(var0 * var0 + var2 * var2);
      double var8 = Math.toRadians(class_3532.method_15350(Math.toDegrees(Math.atan2(var2, var0)) + var4, -89.0, 89.0));
      return new double[]{Math.max(1.0, var6 * Math.cos(var8)), var6 * Math.sin(var8)};
   }

   private void syncFromOrbit() {
      class_243 var1 = this.orbitPosition(1.0F);
      this.x = var1.field_1352;
      this.y = var1.field_1351;
      this.z = var1.field_1350;
      this.yaw = this.orbitYaw(1.0F);
      this.pitch = this.orbitPitch(1.0F);
   }

   private class_243 orbitPosition(float var1) {
      double var2 = Math.toRadians(class_3532.method_17821(var1, (float)this.prevOrbitYaw, (float)this.orbitYaw));
      double var4 = class_3532.method_16436(var1, this.prevRadius, this.radius);
      double var6 = class_3532.method_16436(var1, this.prevHeight, this.height);
      return new class_243(this.lockX + Math.sin(var2) * var4, this.lockY + var6, this.lockZ - Math.cos(var2) * var4);
   }

   private float orbitYaw(float var1) {
      return class_3532.method_17821(var1, (float)this.prevOrbitYaw, (float)this.orbitYaw);
   }

   private float orbitPitch(float var1) {
      double var2 = class_3532.method_16436(var1, this.prevRadius, this.radius);
      double var4 = class_3532.method_16436(var1, this.prevHeight, this.height);
      return (float)Math.toDegrees(Math.atan2(var4, var2));
   }

   private void fly(class_315 var1) {
      this.prevX = this.x;
      this.prevY = this.y;
      this.prevZ = this.z;
      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
      boolean var2 = class_310.method_1551().field_1755 == null;
      double var3 = var2 ? impulse(var1.field_1894.method_1434(), var1.field_1881.method_1434()) : 0.0;
      double var5 = var2 ? impulse(var1.field_1913.method_1434(), var1.field_1849.method_1434()) : 0.0;
      double var7 = var2 ? impulse(var1.field_1903.method_1434(), var1.field_1832.method_1434()) : 0.0;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var9 > 1.0) {
         var3 /= var9;
         var5 /= var9;
      }

      double var11 = this.speed.get() * 0.5 * (var2 && var1.field_1867.method_1434() ? 2.0 : 1.0);
      double var13 = Math.toRadians(this.yaw);
      double var15 = Math.sin(var13);
      double var17 = Math.cos(var13);
      double var19 = (-var15 * var3 + var17 * var5) * var11;
      double var21 = (var17 * var3 + var15 * var5) * var11;
      double var23 = var7 * var11 * this.vertical.get();
      if (this.smooth.enabled()) {
         this.vx = this.vx + (var19 - this.vx) * 0.35;
         this.vy = this.vy + (var23 - this.vy) * 0.35;
         this.vz = this.vz + (var21 - this.vz) * 0.35;
      } else {
         this.vx = var19;
         this.vy = var23;
         this.vz = var21;
      }

      if (Math.abs(this.vx) < 1.0E-4 && Math.abs(this.vy) < 1.0E-4 && Math.abs(this.vz) < 1.0E-4) {
         this.vx = this.vy = this.vz = 0.0;
      }

      this.x = this.x + this.vx;
      this.y = this.y + this.vy;
      this.z = this.z + this.vz;
   }

   private static double impulse(boolean var0, boolean var1) {
      return var0 == var1 ? 0.0 : (var0 ? 1.0 : -1.0);
   }

   public class_10185 bodyInput() {
      if (!this.active) {
         return null;
      } else {
         if (this.botsPlaying()) {
            this.bodyKeys = class_10185.field_54098;
         }

         return class_310.method_1551().field_1755 != null ? class_10185.field_54098 : this.bodyKeys;
      }
   }

   public static class_241 moveVector(class_10185 var0) {
      return new class_241((float)impulse(var0.comp_3161(), var0.comp_3162()), (float)impulse(var0.comp_3159(), var0.comp_3160())).method_35581();
   }

   public void turn(double var1, double var3) {
      double var5 = this.sensitivity.get() * 0.15;
      if (this.locked) {
         this.orbitYaw += var1 * var5;
         this.prevOrbitYaw += var1 * var5;
         double[] var7 = tilt(this.radius, this.height, var3 * var5);
         double[] var8 = tilt(this.prevRadius, this.prevHeight, var3 * var5);
         this.radius = var7[0];
         this.height = var7[1];
         this.prevRadius = var8[0];
         this.prevHeight = var8[1];
         this.syncFromOrbit();
      } else {
         this.yaw += (float)(var1 * var5);
         this.pitch = class_3532.method_15363(this.pitch + (float)(var3 * var5), -90.0F, 90.0F);
         this.prevYaw = this.yaw;
         this.prevPitch = this.pitch;
      }
   }

   public boolean scroll(int var1) {
      if (this.active && this.scroll.enabled() && var1 != 0) {
         int var2 = var1 > 0 ? 1 : -1;
         double var3 = this.speed.get();

         for (int var5 = 0; var5 < Math.abs(var1); var5++) {
            double var6 = nextSpeed(var3, var2);
            if (Double.isNaN(var6)) {
               this.limitHits++;
               break;
            }

            var3 = var6;
         }

         if (var3 != this.speed.get()) {
            this.speed.set(var3);
            this.speedChanges++;
            this.speedDirection = var2;
         }

         return true;
      } else {
         return false;
      }
   }

   private static double nextSpeed(double var0, int var2) {
      if (var2 > 0) {
         for (double var6 : SPEEDS) {
            if (var6 > var0 + 1.0E-6) {
               return var6;
            }
         }

         return Double.NaN;
      } else {
         for (int var3 = SPEEDS.length - 1; var3 >= 0; var3--) {
            if (SPEEDS[var3] < var0 - 1.0E-6) {
               return SPEEDS[var3];
            }
         }

         return Double.NaN;
      }
   }

   public class_243 cameraPosition(class_1297 var1, float var2) {
      if (this.active) {
         this.shownPartialTick = var2;
         return this.locked
            ? this.orbitPosition(var2)
            : new class_243(
               class_3532.method_16436(var2, this.prevX, this.x),
               class_3532.method_16436(var2, this.prevY, this.y),
               class_3532.method_16436(var2, this.prevZ, this.z)
            );
      } else if (!this.returning) {
         return null;
      } else {
         float var3 = this.returnProgress();
         class_243 var4 = var1.method_5836(var2);
         if (var3 >= 1.0F) {
            this.finishReturn(class_310.method_1551());
            return var4;
         } else {
            return new class_243(
               class_3532.method_16436(var3, this.fromX, var4.field_1352),
               class_3532.method_16436(var3, this.fromY, var4.field_1351),
               class_3532.method_16436(var3, this.fromZ, var4.field_1350)
            );
         }
      }
   }

   public float cameraYaw(class_1297 var1, float var2) {
      if (this.active) {
         return this.locked ? this.orbitYaw(var2) : class_3532.method_17821(var2, this.prevYaw, this.yaw);
      } else {
         return this.fromYaw + class_3532.method_15393(var1.method_5705(var2) - this.fromYaw) * this.returnProgress();
      }
   }

   public float cameraPitch(class_1297 var1, float var2) {
      if (this.active) {
         return this.locked ? this.orbitPitch(var2) : class_3532.method_16439(var2, this.prevPitch, this.pitch);
      } else {
         return class_3532.method_16439(this.returnProgress(), this.fromPitch, var1.method_5695(var2));
      }
   }

   public double speedFraction() {
      return fractionOf(this.speed.get());
   }

   public static double fractionOf(double var0) {
      double var2 = Math.log(SPEEDS[0]);
      double var4 = Math.log(SPEEDS[SPEEDS.length - 1]);
      return class_3532.method_15350((Math.log(var0) - var2) / (var4 - var2), 0.0, 1.0);
   }

   public int speedChanges() {
      return this.speedChanges;
   }

   public int speedDirection() {
      return this.speedDirection;
   }

   public int limitHits() {
      return this.limitHits;
   }

   public double distance() {
      class_746 var1 = this.body;
      if (this.active && var1 != null) {
         class_243 var2 = var1.method_33571();
         double var3 = this.x - var2.field_1352;
         double var5 = this.y - var2.field_1351;
         double var7 = this.z - var2.field_1350;
         return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      } else {
         return 0.0;
      }
   }

   public String describe(class_310 var1) {
      class_746 var2 = var1.field_1724;
      class_243 var3 = var1.field_1773.method_19418().method_71156();
      return String.format(
         Locale.ROOT,
         "flying %s, returning %s, locked %s (on %.2f %.2f %.2f, radius %.2f, height %.2f, yaw %.1f), speed %.2f, distance %.2f, camera %.2f %.2f %.2f, body %s, input %s, view %s",
         this.active,
         this.returning,
         this.locked,
         this.lockX,
         this.lockY,
         this.lockZ,
         this.radius,
         this.height,
         this.orbitYaw,
         this.speed.get(),
         this.distance(),
         var3.field_1352,
         var3.field_1351,
         var3.field_1350,
         var2 == null
            ? "none"
            : String.format(Locale.ROOT, "%.2f %.2f %.2f yaw %.1f", var2.method_23317(), var2.method_23318(), var2.method_23321(), var2.method_36454()),
         var2 == null ? "none" : var2.field_3913.field_54155,
         var1.field_1690.method_31044()
      );
   }
}
