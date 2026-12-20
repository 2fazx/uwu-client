package dev.uwuclient.of;

final class u {
   private static final double ARRIVAL = 0.13;
   private static final u.p STILL = new u.p(false, false, false);
   private double yawVelocity;
   private double pitchVelocity;
   private float previousYaw;
   private float previousPitch;
   private boolean turned;
   private double waypointX = Double.NaN;
   private double waypointY;
   private double waypointZ;
   private boolean arrived;
   private boolean braking;
   private boolean jumpIssued;
   private boolean airborne;
   private int jumpTick = Integer.MIN_VALUE;
   private int movementTick = Integer.MIN_VALUE;
   private u.p previousMovement = STILL;

   boolean arrived() {
      return this.arrived;
   }

   void reset() {
      this.resetTurn();
      this.resetMovement();
   }

   void resetTurn() {
      this.yawVelocity = this.pitchVelocity = 0.0;
      this.turned = false;
   }

   void resetMovement() {
      this.waypointX = Double.NaN;
      this.arrived = this.braking = this.jumpIssued = this.airborne = false;
      this.jumpTick = Integer.MIN_VALUE;
      this.movementTick = Integer.MIN_VALUE;
      this.previousMovement = STILL;
   }

   u.q turn(float var1, float var2, float var3, float var4, float var5, double var6) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4) && Float.isFinite(var5) && !(var5 <= 0.0F)) {
         var2 = clampPitch(var2);
         double var8 = mouseScale(var6);
         double var10 = (float)var8 * 0.15F;
         if (this.turned
            && (
               Math.abs(wrap((double)var1 - this.previousYaw)) > var10 * 2.0 + Math.ulp(var1)
                  || Math.abs((double)var2 - this.previousPitch) > var10 * 2.0 + Math.ulp(var2)
            )) {
            this.resetTurn();
         }

         double var12 = Math.min(180.0, (double)var5);
         double var14 = Math.hypot(this.yawVelocity, this.pitchVelocity);
         if (var14 > var12) {
            this.yawVelocity *= var12 / var14;
            this.pitchVelocity *= var12 / var14;
         }

         double var16 = wrap((double)var3 - var1);
         double var18 = (double)clampPitch(var4) - var2;
         double var20 = desired(var16, var10, Math.ulp(var1));
         double var22 = desired(var18, var10, Math.ulp(var2));
         double var24 = Math.hypot(var20, var22);
         if (var24 > var12) {
            var20 *= var12 / var24;
            var22 *= var12 / var24;
         }

         double var26 = var20 - this.yawVelocity;
         double var28 = var22 - this.pitchVelocity;
         double var30 = Math.hypot(var26, var28);
         double var32 = Math.max(var10 * 2.0, var12 * 0.28);
         double var34 = var30 > var32 ? var32 / var30 : 1.0;
         double var36 = this.yawVelocity + var26 * var34;
         double var38 = this.pitchVelocity + var28 * var34;
         u.q var40 = quantize(var1, var2, var36, var38, var8, var10, var12);
         this.yawVelocity = (double)var40.yaw - var1;
         this.pitchVelocity = (double)var40.pitch - var2;
         this.previousYaw = var40.yaw;
         this.previousPitch = var40.pitch;
         this.turned = true;
         return var40;
      } else {
         this.resetTurn();
         return new u.q(Float.isFinite(var1) ? var1 : 0.0F, Float.isFinite(var2) ? clampPitch(var2) : 0.0F);
      }
   }

   private static double desired(double var0, double var2, double var4) {
      return Math.abs(var0) <= var2 * 0.5 + var4 * 0.5 ? 0.0 : Math.copySign(Math.max(var2, Math.abs(var0) * 0.4), var0);
   }

   u.p move(
      int var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      double var15,
      double var17,
      double var19,
      boolean var21
   ) {
      return this.move(var1, var2, var4, var6, var8, var10, var12, var14, var15, var17, var19, var21, 0.546);
   }

   u.p move(
      int var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      double var15,
      double var17,
      double var19,
      boolean var21,
      double var22
   ) {
      if (!finite(var2, var4, var6, var8, var10, var12, var14, var15, var17, var19, var22)) {
         this.resetMovement();
         return STILL;
      } else {
         if (var15 != this.waypointX || var17 != this.waypointY || var19 != this.waypointZ) {
            this.resetMovement();
            this.waypointX = var15;
            this.waypointY = var17;
            this.waypointZ = var19;
         }

         if (var1 == this.movementTick) {
            return this.previousMovement;
         } else {
            this.movementTick = var1;
            double var24 = var15 - var2;
            double var26 = var19 - var6;
            double var28 = var17 - var4;
            double var30 = Math.hypot(var24, var26);
            if (!var21) {
               this.airborne = true;
            } else if (this.airborne) {
               this.airborne = false;
               this.jumpIssued = false;
            }

            if (var21 && Math.abs(var28) < 0.25 && var30 <= 0.13) {
               this.arrived = true;
            }

            if (this.arrived && (var30 > 0.35 || Math.abs(var28) > 0.4)) {
               this.arrived = false;
            }

            if (this.arrived) {
               return this.remember(new u.p(false, false, true));
            } else if (var30 <= 0.13) {
               return this.remember(STILL);
            } else {
               double var32 = Math.toRadians(var14);
               double var34 = -var24 * Math.sin(var32) + var26 * Math.cos(var32);
               double var36 = var24 * Math.cos(var32) + var26 * Math.sin(var32);
               if (!(var34 <= 0.0) && !(Math.abs(var36) > var34 * 0.07)) {
                  double var38 = Math.hypot(var8, var12);
                  double var40 = Math.max(0.0, (var24 * var8 + var26 * var12) / var30);
                  boolean var42 = var28 > 0.4 && var21;
                  if (var42) {
                     if (!(var38 > 0.055) && (!this.jumpIssued || (long)var1 - this.jumpTick >= 8L)) {
                        this.jumpIssued = true;
                        this.jumpTick = var1;
                        this.braking = false;
                        return this.remember(new u.p(true, true, false));
                     } else {
                        return this.remember(STILL);
                     }
                  } else {
                     double var43 = var21 ? var40 / (1.0 - Math.max(0.0, Math.min(0.98, var22))) : var40 * airCoastTicks(var4, var10, var17);
                     boolean var45 = !var21 || Math.abs(var28) < 0.25;
                     if (var45 && var30 <= 0.13 + var43) {
                        this.braking = true;
                     }

                     if (this.braking && var40 < 0.025 && var30 - var43 > 0.13) {
                        this.braking = false;
                     }

                     return this.braking ? this.remember(STILL) : this.remember(new u.p(true, false, false));
                  }
               } else {
                  return this.remember(STILL);
               }
            }
         }
      }
   }

   private u.p remember(u.p var1) {
      this.previousMovement = var1;
      return var1;
   }

   private static double airCoastTicks(double var0, double var2, double var4) {
      double var6 = 1.0;
      double var8 = 0.0;

      for (int var10 = 0; var10 < 20; var10++) {
         var8 += var6;
         var6 *= 0.91;
         var0 += var2;
         if (var2 <= 0.0 && var0 <= var4 + 0.02) {
            break;
         }

         var2 = (var2 - 0.08) * 0.98;
      }

      return var8;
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

   private static u.q quantize(float var0, float var1, double var2, double var4, double var6, double var8, double var10) {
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

      return new u.q(var16, var17);
   }

   private static boolean finite(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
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

   record p(boolean forward, boolean jump, boolean arrived) {
   }

   record q(float yaw, float pitch) {
   }
}
