package dev.uwuclient.packages.client.qr;


final class y {
   private static final double PITCH_SPEED = 0.7;
   private double yawVelocity;
   private double pitchVelocity;
   private double yawDrift;
   private double pitchDrift;

   void reset() {
      this.yawVelocity = this.pitchVelocity = this.yawDrift = this.pitchDrift = 0.0;
   }

   y.e step(float var1, float var2, float var3, float var4, float var5, float var6, float var7, double var8) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4)) {
         var2 = clampPitch(var2);
         if (Float.isFinite(var7) && !(var7 <= 0.0F)) {
            double var10 = Math.min((double)var7, 180.0);
            double var12 = mouseScale(var8);
            double var14 = (float)var12 * 0.15F;
            double var16 = wrap((double)var3 - var1);
            double var18 = (double)clampPitch(var4) - var2;
            double var20 = var14 * 0.5 + Math.ulp(var1) * 0.5;
            double var22 = var14 * 0.5 + Math.ulp(var2) * 0.5;
            double var24 = Float.isFinite(var5) ? wrap(var5) : 0.0;
            double var26 = Float.isFinite(var6) ? var6 : 0.0;
            double var28 = Math.hypot(var24, var26 / 0.7);
            double var30 = var28 > var10 * 0.65 ? var10 * 0.65 / var28 : 1.0;
            this.yawDrift = this.yawDrift + (var24 * var30 - this.yawDrift) * 0.35;
            this.pitchDrift = this.pitchDrift + (var26 * var30 - this.pitchDrift) * 0.28;
            double var32 = Math.abs(var16) <= var20 ? 0.0 : var16 * 0.48 + this.yawDrift;
            double var34 = Math.abs(var18) <= var22 ? 0.0 : var18 * 0.36 + this.pitchDrift;
            double var36 = var10 / (var10 + Math.hypot(var32, var34 / 0.7));
            var32 *= var36;
            var34 *= var36;
            double var38 = Math.hypot(this.yawVelocity, this.pitchVelocity / 0.7);
            if (var38 > var10) {
               this.yawVelocity *= var10 / var38;
               this.pitchVelocity *= var10 / var38;
            }

            double var40 = var32 - this.yawVelocity;
            double var42 = var34 - this.pitchVelocity;
            double var44 = Math.hypot(var40, var42);
            double var46 = var10 * 0.28;
            double var48 = var44 > var46 ? var46 / var44 : 1.0;
            this.yawVelocity += var40 * var48;
            this.pitchVelocity += var42 * var48;
            double var50 = arriving(this.yawVelocity, var16, Math.max(var14, (double)Math.ulp(var1)), var20);
            double var52 = arriving(this.pitchVelocity, var18, Math.max(var14, (double)Math.ulp(var2)), var22);
            y.e var54 = quantize(var1, var2, var50, var52, var12, var14, var10);
            if (var54.yaw == var1 && Math.abs(var16) <= var20) {
               this.yawVelocity = 0.0;
               if (var24 == 0.0) {
                  this.yawDrift = 0.0;
               }
            }

            if (var54.pitch == var2 && Math.abs(var18) <= var22) {
               this.pitchVelocity = 0.0;
               if (var26 == 0.0) {
                  this.pitchDrift = 0.0;
               }
            }

            return var54;
         } else {
            this.reset();
            return new y.e(var1, var2);
         }
      } else {
         this.reset();
         return new y.e(Float.isFinite(var1) ? var1 : 0.0F, Float.isFinite(var2) ? clampPitch(var2) : 0.0F);
      }
   }

   static double quantum(double var0) {
      return (float)mouseScale(var0) * 0.15F;
   }

   private static double mouseScale(double var0) {
      if (!Double.isFinite(var0)) {
         var0 = 0.5;
      }

      double var2 = Math.max(0.0, Math.min(1.0, var0)) * 0.6F + 0.2F;
      return var2 * var2 * var2 * 8.0;
   }

   private static double arriving(double var0, double var2, double var4, double var6) {
      if (Math.abs(var0) >= var4 * 0.5) {
         return var0;
      } else if (Math.abs(var2) <= var6) {
         return 0.0;
      } else {
         return var0 * var2 >= 0.0 ? Math.copySign(var4, var2) : var0;
      }
   }

   private static y.e quantize(float var0, float var1, double var2, double var4, double var6, double var8, double var10) {
      long var12 = Math.round(var2 / var8);
      long var14 = Math.round(var4 / var8);
      float var16 = var0;
      float var17 = var1;
      double var18 = var2 * var2 + var4 * var4;

      for (int var20 = -1; var20 <= 2; var20++) {
         long var21 = var20 == 2 ? 0L : var12 + var20;
         float var23 = var0 + (float)(var21 * var6) * 0.15F;

         for (int var24 = -1; var24 <= 2; var24++) {
            long var25 = var24 == 2 ? 0L : var14 + var24;
            float var27 = clampPitch(var1 + (float)(var25 * var6) * 0.15F);
            double var28 = (double)var23 - var0;
            double var30 = (double)var27 - var1;
            if (!(Math.hypot(var28, var30) > var10)) {
               double var32 = var28 - var2;
               double var34 = var30 - var4;
               double var36 = var32 * var32 + var34 * var34;
               if (var36 < var18) {
                  var18 = var36;
                  var16 = var23;
                  var17 = var27;
               }
            }
         }
      }

      return new y.e(var16, var17);
   }

   private static double wrap(double var0) {
      var0 %= 360.0;
      if (var0 >= 180.0) {
         var0 -= 360.0;
      }

      if (var0 < -180.0) {
         var0 += 360.0;
      }

      return var0;
   }

   private static float clampPitch(float var0) {
      return Math.max(-90.0F, Math.min(90.0F, var0));
   }

record e(float yaw, float pitch) {
}
}
