package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.t;

public final class x4 {
   private float yaw;
   private float previousYaw;
   private float steering;
   private float previousSteering;
   private float speed;
   private float previousSpeed;
   private float signedDistance;
   private float slip;
   private final float[] spin = new float[4];
   private final float[] previousSpin = new float[4];
   private float crank;
   private float previousCrank;

   public void reset(float var1) {
      this.yaw = this.previousYaw = Float.isFinite(var1) ? var1 : 0.0F;
      this.steering = this.previousSteering = this.speed = this.previousSpeed = this.signedDistance = this.slip = 0.0F;

      for (int var2 = 0; var2 < 4; var2++) {
         this.spin[var2] = this.previousSpin[var2] = 0.0F;
      }

      this.crank = this.previousCrank = 0.0F;
   }

   public void heading(float var1) {
      this.yaw = this.previousYaw = Float.isFinite(var1) ? var1 : 0.0F;
      this.steering = this.previousSteering = 0.0F;
   }

   public void tick(float var1, double var2, double var4, float var6, boolean var7, boolean var8, t.r var9) {
      if (Float.isFinite(var1) && !(var1 <= 0.0F)) {
         float var10 = Math.min(var1, 0.1F);
         this.previousYaw = this.yaw;
         this.previousSteering = this.steering;
         this.previousSpeed = this.speed;
         this.previousCrank = this.crank;
         System.arraycopy(this.spin, 0, this.previousSpin, 0, 4);
         double var11 = Math.hypot(var2, var4);
         if (Double.isFinite(var11) && !(var11 > 8.0)) {
            this.speed = Math.min(40.0F, (float)var11 / var10);
            double var13 = Math.toRadians(this.yaw);
            this.signedDistance = Math.clamp((float)(-Math.sin(var13) * var2 + Math.cos(var13) * var4), -40.0F * var10, 40.0F * var10);
            float var15 = var8 && Float.isFinite(var6) ? Math.clamp(var6, -1.0F, 1.0F) : 0.0F;
            this.steering = this.steering + (var15 - this.steering) * (1.0F - (float)Math.exp(-var10 * 11.0F));
            if (Math.abs(this.steering) < 1.0E-4F) {
               this.steering = 0.0F;
            }

            float var16 = this.steering * maxAngle(var9);
            this.slip = (float)Math.atan(0.5 * Math.tan(var16));
            if (var7 && var8 && Math.abs(this.signedDistance) > 0.001F) {
               float var17 = Math.max(1.1F, effectiveWheelbase(var9));
               this.yaw = this.yaw - (float)Math.toDegrees(this.signedDistance * Math.cos(this.slip) / var17 * Math.tan(var16));
            }

            for (int var19 = 0; var19 < 4; var19++) {
               t.a var18 = var9.wheels()[var19];
               if (var18 != null) {
                  this.spin[var19] = wrapped(this.spin[var19] + this.signedDistance / var18.radius());
               }
            }

            if (var9.crank() != null) {
               this.crank = wrapped(this.crank + this.signedDistance / var9.wheels()[2].radius() * var9.crank().ratio());
            }
         } else {
            this.speed = this.signedDistance = 0.0F;
         }
      }
   }

   private static float effectiveWheelbase(t.r var0) {
      return var0.bike() ? var0.wheelbase() * 1.25F : Math.min(var0.wheelbase(), 2.75F);
   }

   private static float maxAngle(t.r var0) {
      return (float)Math.toRadians(var0.turnAngle());
   }

   private static float wrapped(float var0) {
      float var1 = (float) (Math.PI * 2);
      return var0 % var1;
   }

   public x4.b input(float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2)) {
         double var3 = Math.toRadians(e.wrap(this.yaw - (float)Math.toDegrees(this.slip) - var2));
         return new x4.b((float)(-Math.sin(var3) * var1), (float)(Math.cos(var3) * var1));
      } else {
         return new x4.b(0.0F, 0.0F);
      }
   }

   public float yaw(float var1) {
      return lerp(this.previousYaw, this.yaw, var1);
   }

   public float steering(float var1) {
      return lerp(this.previousSteering, this.steering, var1);
   }

   public float speedKmh(float var1) {
      return lerp(this.previousSpeed, this.speed, var1) * 3.6F;
   }

   public float speed() {
      return this.speed;
   }

   public float signedDistance() {
      return this.signedDistance;
   }

   public float spin(int var1, float var2) {
      return angle(this.previousSpin[var1], this.spin[var1], var2);
   }

   public float crank(float var1) {
      return angle(this.previousCrank, this.crank, var1);
   }

   public float angleRadians(t.r var1, float var2) {
      return this.steering(var2) * (float)Math.toRadians(var1.steerVisual());
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * Math.clamp(var2, 0.0F, 1.0F);
   }

   private static float angle(float var0, float var1, float var2) {
      float var3 = (float) (Math.PI * 2);
      float var4 = (var1 - var0) % var3;
      if (var4 > Math.PI) {
         var4 -= var3;
      }

      if (var4 < -Math.PI) {
         var4 += var3;
      }

      return var0 + var4 * Math.clamp(var2, 0.0F, 1.0F);
   }

public record b(float sideways, float forward) {
}
}
