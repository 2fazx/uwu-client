package dev.uwuclient.packages.client.w;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1101;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_1113.class_1114;
import net.minecraft.class_2902.class_2903;

public final class o {
   private static final class_3414 RAIN = event(NativeModuleVault.literal(o.class, "wI90z3TiBI+CbzPH+/FgjmkQP4/mNATm6W3sSix/6zc="));
   private static final class_3414 SNOW = event(NativeModuleVault.literal(o.class, "NnQe02GDZEg0z/zV6WwQchC9/+d8+GXWUaJezqMf21Q="));
   private static final class_3414 FIRE = event(NativeModuleVault.literal(o.class, "6eh0yLoN51Gl+7NvCls28XXROc+QRHszVmD2Nx71Uoc="));
   private static final class_3414 WIND = event(NativeModuleVault.literal(o.class, "Zf/rEazFe4aAbm5YWPq1ICbfTZ71TGp4QlmYZPKkIWg="));
   private static final class_3414 THUNDER = event(NativeModuleVault.literal(o.class, "Nztm0cS1Zzq8GM4kd5J1Tp09nSLd2CgZz4sjRfGD0ROOXvQ="));
   private static final List<o.r> retiring = new ArrayList<>();
   private static final List<o.r> oneShots = new ArrayList<>();
   private static final List<o.m> pending = new ArrayList<>();
   private static class_638 level;
   private static o.r bed;
   private static o.r wind;
   private static String playingMode = NativeModuleVault.literal(o.class, "AiL5+MCgHBmNPbGFseWtUaZDuX7JIy+edsDjYQ==");
   private static long ticks;
   private static int generation;
   private static float exposure = 1.0F;
   private static boolean active;

   private o() {
   }

   private static class_3414 event(String var0) {
      return class_3414.method_47908(qo.id("weather." + var0));
   }

   public static void tick(class_310 var0) {
      if (!allowed(var0)) {
         stop();
      } else {
         if (level != var0.field_1687) {
            stop();
            level = var0.field_1687;
            exposure = exposure(var0);
         }

         active = true;
         ticks++;
         String var1 = y.WEATHER.mode.get();
         if (!var1.equals(playingMode)) {
            if (bed != null) {
               retire(bed);
            }

            bed = null;
            playingMode = var1;
            cancelThunder(var0);
         }

         if (ticks % 5L == 1L) {
            exposure = exposure + (exposure(var0) - exposure) * 0.3F;
         }

         float var2 = y.WEATHER.volume.floatValue() * exposure;
         float var3 = Math.clamp(y.WEATHER.intensity.floatValue(), 0.1F, 2.0F);
         float var4 = Math.clamp(y.WEATHER.wind.floatValue(), 0.0F, 2.0F);
         boolean var5 = var1.equals("Rain") && y.WEATHER.storm.enabled();

         class_3414 var6 = switch (var1) {
            case "Snow" -> SNOW;
            case "Fire" -> FIRE;
            default -> RAIN;
         };
         bed = ensure(var0, bed, var6);
         float var7 = var1.equals("Snow") ? 0.4F : (var1.equals("Fire") ? 0.72F : 0.85F);
         bed.target(var2 * var7 * (0.35F + 0.4F * var3), 1.0F);
         float var13 = var2 * (0.045F + var4 * 0.1F + (var5 ? 0.17F : 0.0F));
         wind = ensure(var0, wind, WIND);
         wind.target(var13, 0.9F + var4 * 0.05F);
         clean(var0, retiring);
         clean(var0, oneShots);
         if (!var5) {
            cancelThunder(var0);
         } else {
            for (int var9 = pending.size() - 1; var9 >= 0; var9--) {
               o.m var10 = pending.get(var9);
               if (ticks >= var10.due) {
                  pending.remove(var9);
                  if (oneShots.size() < 4) {
                     float var11 = (float)(1.0 / (1.0 + var10.distance / 180.0));
                     o.r var12 = new o.r(THUNDER, false, y.WEATHER.volume.floatValue() * var11 * (0.4F + 0.6F * exposure), 0.9F + (float)Math.random() * 0.13F);
                     oneShots.add(var12);
                     var0.method_1483().method_4873(var12);
                  }
               }
            }
         }
      }
   }

   public static void thunder(double var0) {
      class_310 var2 = class_310.method_1551();
      if (active
         && level == var2.field_1687
         && allowed(var2)
         && y.WEATHER.storm.enabled()
         && y.WEATHER.mode.is("Rain")
         && Double.isFinite(var0)
         && pending.size() < 6) {
         var0 = Math.max(0.0, var0);
         long var3 = Math.clamp((long)Math.ceil(var0 / 343.0 * 20.0), 1, 80);
         pending.add(new o.m(ticks + var3, var0));
      }
   }

   public static void stop() {
      if (active || level != null || bed != null || wind != null || !retiring.isEmpty() || !oneShots.isEmpty() || !pending.isEmpty()) {
         class_310 var0 = class_310.method_1551();
         active = false;
         generation++;
         if (bed != null) {
            bed.finish(var0);
         }

         if (wind != null) {
            wind.finish(var0);
         }

         for (o.r var2 : retiring) {
            var2.finish(var0);
         }

         for (o.r var4 : oneShots) {
            var4.finish(var0);
         }

         retiring.clear();
         oneShots.clear();
         pending.clear();
         wind = null;
         bed = null;
         level = null;
         playingMode = "";
         ticks = 0L;
         exposure = 1.0F;
      }
   }

   public static int ownedVoices() {
      return (bed != null && !bed.method_4793() ? 1 : 0)
         + (wind != null && !wind.method_4793() ? 1 : 0)
         + (int)retiring.stream().filter(var0 -> !var0.method_4793()).count()
         + (int)oneShots.stream().filter(var0 -> !var0.method_4793()).count();
   }

   public static int pendingThunder() {
      return pending.size();
   }

   private static boolean allowed(class_310 var0) {
      return y.WEATHER.enabled()
         && y.WEATHER.sound.enabled()
         && y.WEATHER.volume.get() > 0.0
         && var0.field_1687 != null
         && var0.field_1724 != null
         && var0.field_1724.method_5805()
         && !var0.method_1493()
         && var0.field_1690.method_71978(class_3419.field_15252) > 0.0F;
   }

   private static float exposure(class_310 var0) {
      if (var0.field_1724.method_5869()) {
         return 0.035F;
      } else {
         int var1 = var0.field_1724.method_31477();
         int var2 = var0.field_1724.method_31479();
         int var3 = var0.field_1687.method_8624(class_2903.field_13197, var1, var2);
         double var4 = var3 - var0.field_1724.method_23320();
         return var4 <= 0.0 ? 1.0F : (float)(0.28 * Math.clamp(1.0 - var4 / 20.0, 0.0, 1.0));
      }
   }

   private static void cancelThunder(class_310 var0) {
      pending.clear();

      for (o.r var2 : oneShots) {
         var2.finish(var0);
      }

      oneShots.clear();
   }

   private static o.r ensure(class_310 var0, o.r var1, class_3414 var2) {
      if (var1 == null || var1.method_4793() || ticks - var1.createdAt >= 40L && !var0.method_1483().method_4877(var1)) {
         if (var1 != null) {
            var1.finish(var0);
         }

         o.r var3 = new o.r(var2, true, 0.0F, 1.0F);
         var0.method_1483().method_4873(var3);
         return var3;
      } else {
         return var1;
      }
   }

   private static void retire(o.r var0) {
      var0.retiring = true;
      var0.target(0.0F, 1.0F);
      retiring.add(var0);
   }

   private static void clean(class_310 var0, List<o.r> var1) {
      var1.removeIf(var1x -> {
         if (var1x.method_4793() || ticks - var1x.createdAt >= 40L && !var0.method_1483().method_4877(var1x)) {
            var1x.finish(var0);
            return true;
         } else {
            return false;
         }
      });
   }

private record m(long due, double distance) {
}

   private static final class r extends class_1101 {
      private final class_638 owner = o.level;
      private final int ownerGeneration = o.generation;
      private final long createdAt = o.ticks;
      private final boolean continuous;
      private final float oneShotGain;
      private float targetVolume;
      private float targetPitch;
      private boolean retiring;
      private int age;

      r(class_3414 var1, boolean var2, float var3, float var4) {
         super(var1, class_3419.field_15252, class_5819.method_43047());
         this.continuous = this.field_5446 = var2;
         this.oneShotGain = var3 / Math.max(0.001F, y.WEATHER.volume.floatValue());
         this.field_5451 = 0;
         this.field_18936 = true;
         this.field_5440 = class_1114.field_5478;
         this.field_5439 = this.field_5450 = this.field_5449 = 0.0;
         this.field_5442 = this.targetVolume = var3;
         this.field_5441 = this.targetPitch = var4;
      }

      void target(float var1, float var2) {
         this.targetVolume = Math.clamp(var1, 0.0F, 1.0F);
         this.targetPitch = Math.clamp(var2, 0.5F, 2.0F);
      }

      public boolean method_4785() {
         return this.continuous;
      }

      public boolean method_26273() {
         class_310 var1 = class_310.method_1551();
         return !this.method_4793()
            && o.active
            && this.ownerGeneration == o.generation
            && this.owner == var1.field_1687
            && o.allowed(var1)
            && (this.continuous || y.WEATHER.storm.enabled() && y.WEATHER.mode.is("Rain"));
      }

      public void method_16896() {
         class_310 var1 = class_310.method_1551();
         this.age++;
         if (this.method_26273() && (this.continuous || this.age <= 320)) {
            if (!this.continuous) {
               this.targetVolume = this.oneShotGain * y.WEATHER.volume.floatValue();
            }

            this.field_5442 = this.field_5442 + (this.targetVolume - this.field_5442) * 0.13F;
            this.field_5441 = this.field_5441 + (this.targetPitch - this.field_5441) * 0.1F;
            if (this.retiring && this.field_5442 < 0.001F) {
               this.finish(var1);
            }
         } else {
            this.finish(var1);
         }
      }

      void finish(class_310 var1) {
         this.method_24876();
         var1.method_1483().method_4870(this);
      }

}
}
