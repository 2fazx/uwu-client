package dev.uwuclient.oh;

import java.time.LocalTime;

final class r {
   static final r.m MORNING = palette(
      8365800, 16044470, 15390150, 16756872, 0.6F, 1.0F, 0.87F, 0.76F, 0.05F, 16772578, 0.6F, 9.0F, 98.0F, -30.0F, 278.0F, 0.05F, 0.0F
   );
   static final r.m DAY = palette(
      7249663, 12572415, 12900863, 16777215, 0.0F, 1.0F, 0.985F, 0.95F, 0.0F, 16777215, 0.62F, 56.0F, 150.0F, -40.0F, 330.0F, 0.0F, 0.0F
   );
   static final r.m SUNSET = palette(
      4872114, 15506865, 13540023, 16751194, 0.9F, 1.0F, 0.74F, 0.6F, 0.08F, 16762048, 0.62F, 3.0F, 262.0F, -20.0F, 82.0F, 0.18F, 0.15F
   );
   static final r.m NIGHT = palette(395803, 1712454, 1317431, 0, 0.0F, 0.3F, 0.35F, 0.55F, 0.05F, 5397632, 0.5F, -35.0F, 82.0F, 44.0F, 205.0F, 1.0F, 1.0F);
   private final r.m current = DAY.copy();
   private r.m from = DAY.copy();
   private r.m to = DAY;
   private String target = "Day";
   private double changedAt = -100.0;
   private boolean first = true;
   private r.m live = DAY.copy();

   r.m update(String var1, double var2, double var4) {
      r.m var6 = this.paletteFor(var1);
      if (this.first) {
         this.first = false;
         this.target = var1;
         this.to = var6;
         this.current.set(var6, var6, 0.0F);
         this.from = this.current.copy();
         return this.current;
      } else {
         if (!var1.equals(this.target)) {
            this.target = var1;
            this.from = this.current.copy();
            this.changedAt = var2;
         }

         this.to = var6;
         float var7 = (float)Math.min(1.0, Math.max(0.0, (var2 - this.changedAt) / var4));
         var7 = var7 * var7 * (3.0F - 2.0F * var7);
         this.current.set(this.from, this.to, var7);
         return this.current;
      }
   }

   r.m current() {
      return this.current;
   }

   private r.m paletteFor(String var1) {
      return switch (var1) {
         case "Morning" -> MORNING;
         case "Sunset" -> SUNSET;
         case "Night" -> NIGHT;
         case "Real time" -> this.clock();
         default -> DAY;
      };
   }

   private r.m clock() {
      LocalTime var1 = LocalTime.now();
      float var2 = var1.getHour() + var1.getMinute() / 60.0F + var1.getSecond() / 3600.0F;
      float[] var3 = new float[]{0.0F, 5.4F, 6.6F, 8.6F, 17.6F, 19.4F, 20.7F, 24.0F};
      r.m[] var4 = new r.m[]{NIGHT, NIGHT, MORNING, DAY, DAY, SUNSET, NIGHT, NIGHT};

      for (int var5 = 0; var5 < var3.length - 1; var5++) {
         if (var2 >= var3[var5] && var2 <= var3[var5 + 1]) {
            float var6 = (var2 - var3[var5]) / Math.max(0.001F, var3[var5 + 1] - var3[var5]);
            var6 = var6 * var6 * (3.0F - 2.0F * var6);
            this.live.set(var4[var5], var4[var5 + 1], var6);
            break;
         }
      }

      return this.live;
   }

   private static r.m palette(
      int var0,
      int var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      r.m var17 = new r.m();
      rgb(var17.zenith, var0);
      rgb(var17.horizon, var1);
      rgb(var17.fog, var2);
      rgb(var17.glow, var3);
      var17.glowAmount = var4;
      var17.light[0] = var5;
      var17.light[1] = var6;
      var17.light[2] = var7;
      var17.ambient[0] = var8;
      var17.ambient[1] = var8;
      var17.ambient[2] = var8 * 1.5F;
      rgb(var17.clouds, var9);
      var17.cloudAlpha = var10;
      var17.sunElevation = var11;
      var17.sunAzimuth = var12;
      var17.moonElevation = var13;
      var17.moonAzimuth = var14;
      var17.stars = var15;
      var17.night = var16;
      var17.fogStart = var16 > 0.5F ? 30.0F : 40.0F;
      var17.fogEnd = 64.0F;
      return var17;
   }

   private static void rgb(float[] var0, int var1) {
      var0[0] = (var1 >> 16 & 0xFF) / 255.0F;
      var0[1] = (var1 >> 8 & 0xFF) / 255.0F;
      var0[2] = (var1 & 0xFF) / 255.0F;
   }

   static void mix(float[] var0, float[] var1, float[] var2, float var3) {
      for (int var4 = 0; var4 < var0.length; var4++) {
         var0[var4] = var1[var4] + (var2[var4] - var1[var4]) * var3;
      }
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float lerpAngle(float var0, float var1, float var2) {
      float var3 = ((var1 - var0) % 360.0F + 540.0F) % 360.0F - 180.0F;
      return var0 + var3 * var2;
   }

   static float[] direction(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new float[]{(float)(Math.cos(var2) * Math.sin(var4)), (float)Math.sin(var2), (float)(Math.cos(var2) * Math.cos(var4))};
   }

   static final class m {
      float[] zenith = new float[3];
      float[] horizon = new float[3];
      float[] fog = new float[3];
      float[] glow = new float[3];
      float glowAmount;
      float[] light = new float[3];
      float[] ambient = new float[3];
      float[] clouds = new float[3];
      float cloudAlpha;
      float sunElevation;
      float sunAzimuth;
      float moonElevation;
      float moonAzimuth;
      float stars;
      float night;
      float fogStart;
      float fogEnd;

      r.m copy() {
         r.m var1 = new r.m();
         var1.set(this, this, 0.0F);
         return var1;
      }

      void set(r.m var1, r.m var2, float var3) {
         r.mix(this.zenith, var1.zenith, var2.zenith, var3);
         r.mix(this.horizon, var1.horizon, var2.horizon, var3);
         r.mix(this.fog, var1.fog, var2.fog, var3);
         r.mix(this.glow, var1.glow, var2.glow, var3);
         r.mix(this.light, var1.light, var2.light, var3);
         r.mix(this.ambient, var1.ambient, var2.ambient, var3);
         r.mix(this.clouds, var1.clouds, var2.clouds, var3);
         this.glowAmount = r.lerp(var1.glowAmount, var2.glowAmount, var3);
         this.cloudAlpha = r.lerp(var1.cloudAlpha, var2.cloudAlpha, var3);
         this.sunElevation = r.lerp(var1.sunElevation, var2.sunElevation, var3);
         this.sunAzimuth = r.lerpAngle(var1.sunAzimuth, var2.sunAzimuth, var3);
         this.moonElevation = r.lerp(var1.moonElevation, var2.moonElevation, var3);
         this.moonAzimuth = r.lerpAngle(var1.moonAzimuth, var2.moonAzimuth, var3);
         this.stars = r.lerp(var1.stars, var2.stars, var3);
         this.night = r.lerp(var1.night, var2.night, var3);
         this.fogStart = r.lerp(var1.fogStart, var2.fogStart, var3);
         this.fogEnd = r.lerp(var1.fogEnd, var2.fogEnd, var3);
      }
   }
}
