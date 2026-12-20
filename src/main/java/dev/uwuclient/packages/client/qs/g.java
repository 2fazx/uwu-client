package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.qs.t;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1101;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_1113.class_1114;

public final class g {
   private static final List<g.m> oneShots = new ArrayList<>();
   private static g.m idle;
   private static g.m low;
   private static g.m high;
   private static class_638 level;
   private static String playing = NativeModuleVault.literal(g.class, "OILQgr4o6HSp/K3rrFBSgWUxZdLkSb2QVSF9Qg==");
   private static t.r ride;
   private static float rpm;
   private static float throttle;
   private static float previousStunt;
   private static int releaseCooldown;
   private static int shiftCooldown;
   private static int ticks;
   private static int generation;
   private static int popTicks;
   private static int chainTicks;
   private static boolean active;
   private static boolean exhaustLoaded;

   private g() {
   }

   private static class_3414 event(String var0) {
      return class_3414.method_47908(qo.id("mounts." + var0));
   }

   private static String id(String var0) {
      return ride.engine() + "_" + var0;
   }

   public static void start(t.r var0) {
      stop();
      class_310 var1 = class_310.method_1551();
      ride = var0;
      if (allowed(var1)) {
         level = var1.field_1687;
         active = true;
         playing = var0.id();
         play(event(id("start")), 1.0F, 0.95F);
      }
   }

   public static void tick(class_310 var0, boolean var1, t.r var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      if (var1 && allowed(var0)) {
         if (level != var0.field_1687 || !playing.equals(var2.id())) {
            stop();
            level = var0.field_1687;
            playing = var2.id();
         }

         ride = var2;
         active = true;
         ticks++;
         if (releaseCooldown > 0) {
            releaseCooldown--;
         }

         if (shiftCooldown > 0) {
            shiftCooldown--;
         }

         rpm = rpm + (clamp(var3) - rpm) * 0.27F;
         throttle = throttle + (clamp(var4) - throttle) * 0.34F;
         float var10 = dev.uwuclient.eb.y.MOUNTS.volume.floatValue();
         float var11 = var2.hasEngine() ? smooth((var5 - 0.38F) / 0.62F) : clamp(var5 * 1.35F);
         oneShots.removeIf(var1x -> {
            if (var1x.method_4793() || ticks - var1x.createdAt > 10 && !var0.method_1483().method_4877(var1x)) {
               var1x.finish(var0);
               return true;
            } else {
               return false;
            }
         });
         if (!var2.hasEngine()) {
            idle = ensure(var0, idle, event(id("roll")));
            low = ensure(var0, low, event(id("pedal")));
            float var20 = clamp(var7 / 5.6F);
            idle.target(var20 * 0.75F * var10 * var11, 0.85F + var20 * 0.3F);
            low.target((var4 > 0.1F ? var20 : 0.0F) * 0.65F * var10 * var11, 0.8F + var20 * 0.5F);
         } else {
            idle = ensure(var0, idle, event(id("idle")));
            low = ensure(var0, low, event(id("low")));
            high = ensure(var0, high, event(id("high")));
            float var12 = 0.42F + 0.58F * throttle;
            float var13 = 1.0F - smooth(rpm / 0.34F);
            float var14 = smooth(rpm / 0.28F) * (1.0F - smooth((rpm - 0.52F) / 0.34F));
            float var15 = smooth((rpm - 0.46F) / 0.42F);
            float var16 = 0.82F + rpm * 1.1F;
            float var17 = 0.72F + rpm * 1.0F;
            float var18 = 0.68F + rpm * 0.62F;
            idle.target(0.85F * var13 * var10 * var11, var16);
            float var19 = shiftCooldown > 4 ? 0.55F : 1.0F;
            low.target(0.92F * var14 * var12 * var10 * var11 * var19, var17);
            high.target(1.0F * var15 * var12 * var10 * var11 * var19, var18);
            if ((var4 > 0.65F || var8 > 0.6F) && rpm > 0.35F) {
               exhaustLoaded = true;
            }

            if (exhaustLoaded && var4 < 0.28F && var8 < 0.25F) {
               if (rpm > 0.25F && releaseCooldown == 0) {
                  play(event(id("pop")), 0.93F + rpm * 0.13F, 0.46F + rpm * 0.16F);
                  releaseCooldown = 18;
               }

               exhaustLoaded = false;
            }

            previousStunt = var8;
         }
      } else {
         stop();
      }
   }

   public static void shift() {
      if (active && shiftCooldown <= 0 && ride != null && ride.hasEngine()) {
         shiftCooldown = 8;
         play(event(id("shift")), 0.98F + rpm * 0.06F, 0.85F);
      }
   }

   public static void stunt(t.r var0) {
   }

   public static void horn() {
      if (ride == null) {
         ride = xk.spec();
      }

      if (active) {
         play(event(id("horn")), 1.0F, 0.9F);
      }
   }

   public static void stop() {
      class_310 var0 = class_310.method_1551();
      active = false;
      generation++;
      if (idle != null) {
         idle.finish(var0);
      }

      if (low != null) {
         low.finish(var0);
      }

      if (high != null) {
         high.finish(var0);
      }

      for (g.m var2 : oneShots) {
         var2.finish(var0);
      }

      oneShots.clear();
      high = null;
      low = null;
      idle = null;
      level = null;
      playing = "";
      previousStunt = 0.0F;
      throttle = 0.0F;
      rpm = 0.0F;
      chainTicks = 0;
      popTicks = 0;
      ticks = 0;
      shiftCooldown = 0;
      releaseCooldown = 0;
      exhaustLoaded = false;
   }

   private static boolean allowed(class_310 var0) {
      return dev.uwuclient.eb.y.MOUNTS.enabled()
         && dev.uwuclient.eb.y.MOUNTS.sounds.enabled()
         && dev.uwuclient.eb.y.MOUNTS.volume.get() > 0.0
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_5805()
         && !var0.method_1493()
         && var0.field_1755 == null
         && var0.method_18506() == null
         && var0.method_1569()
         && var0.field_1690.method_71978(class_3419.field_15248) > 0.0F;
   }

   private static g.m ensure(class_310 var0, g.m var1, class_3414 var2) {
      if (var1 == null || var1.method_4793() || ticks - var1.createdAt >= 25 && !var0.method_1483().method_4877(var1)) {
         if (var1 != null) {
            var1.finish(var0);
         }

         g.m var3 = new g.m(var2, true, 0.0F, 1.0F);
         var0.method_1483().method_4873(var3);
         return var3;
      } else {
         return var1;
      }
   }

   private static void play(class_3414 var0, float var1, float var2) {
      class_310 var3 = class_310.method_1551();
      if (allowed(var3) && active && level == var3.field_1687) {
         g.m var4 = new g.m(var0, false, var2 * dev.uwuclient.eb.y.MOUNTS.volume.floatValue(), var1);
         oneShots.add(var4);
         var3.method_1483().method_4873(var4);
      }
   }

   private static float clamp(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private static float smooth(float var0) {
      var0 = clamp(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

private static final class m extends class_1101 {
      private final class_638 owner;
      private final boolean continuous;
      private final int createdAt;
      private final int ownerGeneration;
      private final float originalGain;
      private float targetVolume;
      private float targetPitch;
      private int age;
      private int maximumAge = 160;

      m(class_3414 var1, boolean var2, float var3, float var4) {
         super(var1, class_3419.field_15248, class_5819.method_43047());
         this.owner = g.level;
         this.continuous = var2;
         this.createdAt = g.ticks;
         this.ownerGeneration = g.generation;
         float var5 = dev.uwuclient.eb.y.MOUNTS.volume.floatValue();
         this.originalGain = var5 > 0.0F ? var3 / var5 : 0.0F;
         this.field_5446 = var2;
         this.field_5451 = 0;
         this.field_18936 = false;
         this.field_5440 = class_1114.field_5476;
         this.field_5442 = this.targetVolume = var3;
         this.field_5441 = this.targetPitch = var4;
         this.locate(class_310.method_1551());
      }

      void target(float var1, float var2) {
         this.targetVolume = Math.max(0.0F, var1);
         this.targetPitch = Math.clamp(var2, 0.5F, 2.0F);
      }

      public boolean method_4785() {
         return this.continuous;
      }

      public boolean method_26273() {
         class_310 var1 = class_310.method_1551();
         return !this.method_4793() && g.active && this.ownerGeneration == g.generation && this.owner == var1.field_1687 && g.allowed(var1);
      }

      public void method_16896() {
         class_310 var1 = class_310.method_1551();
         this.age++;
         if (this.method_26273() && (this.continuous || this.age <= this.maximumAge)) {
            if (!this.continuous) {
               this.targetVolume = this.originalGain * dev.uwuclient.eb.y.MOUNTS.volume.floatValue();
            }

            this.field_5442 = this.field_5442 + (this.targetVolume - this.field_5442) * 0.28F;
            this.field_5441 = this.field_5441 + (this.targetPitch - this.field_5441) * 0.34F;
            this.locate(var1);
         } else {
            this.finish(var1);
         }
      }

      private void locate(class_310 var1) {
         if (var1.field_1724 != null) {
            class_243 var2 = xk.renderPosition(1.0F);
            double var3 = Math.toRadians(xk.yaw(1.0F));
            double var5 = 0.9;
            this.field_5439 = var2.field_1352 + Math.sin(var3) * var5;
            this.field_5450 = var2.field_1351 + 0.55;
            this.field_5449 = var2.field_1350 - Math.cos(var3) * var5;
         }
      }

      void finish(class_310 var1) {
         this.method_24876();
         var1.method_1483().method_4870(this);
      }

}
}
