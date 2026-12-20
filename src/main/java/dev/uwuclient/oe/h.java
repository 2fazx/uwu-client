package dev.uwuclient.oe;

public final class h {
   private static final double MAX_DT = 0.05;
   private static final double EASE_DEGREES = 6.0;
   private static final double VELOCITY_SECONDS = 0.035;
   private static final double DRIFT_SECONDS = 0.045;
   private static final double DRIFT_GAIN = 0.65;
   private static final h.w STILL = new h.w(0.0, 0.0);
   private final h.i yaw = new h.i();
   private final h.i pitch = new h.i();
   private final dev.uwuclient.qu.c hand;
   private double lastSpeed = Double.NaN;
   private double lastSensitivity = Double.NaN;
   private boolean lastVertical;

   public h() {
      this(true);
   }

   private h(boolean var1) {
      this.hand = var1 ? new dev.uwuclient.qu.c() : null;
   }

   public static h classic() {
      return new h(false);
   }

   public void reset() {
      if (this.hand != null) {
         this.hand.retarget();
      } else {
         this.clear();
      }
   }

   public void stop() {
      if (this.hand != null) {
         this.hand.stop();
      }

      this.clear();
   }

   public boolean moving() {
      return this.hand != null && this.hand.moving();
   }

   public void at(double var1) {
      if (this.hand != null) {
         this.hand.at(var1);
      }
   }

   public h.w coast(double var1, double var3, double var5) {
      if (this.hand != null && Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 1.0) && Double.isFinite(var3) && !(var3 <= 0.0)) {
         dev.uwuclient.qu.c.p var7 = this.hand.coast(quantum(var1, var3), var5);
         return var7.yaw() == 0.0 && var7.pitch() == 0.0 ? STILL : new h.w(var7.yaw(), var7.pitch());
      } else {
         this.stop();
         return STILL;
      }
   }

   private static double quantum(double var0, double var2) {
      double var4 = var0 * 0.6F + 0.2F;
      return var4 * var4 * var4 * 8.0 * 0.15F * var2;
   }

   private void clear() {
      this.yaw.reset();
      this.pitch.reset();
      this.lastSpeed = Double.NaN;
      this.lastSensitivity = Double.NaN;
   }

   public h.w step(double var1, double var3, double var5, double var7, double var9, double var11, double var13, boolean var15, double var16) {
      if (!Double.isFinite(var1)
         || !Double.isFinite(var3)
         || !Double.isFinite(var5)
         || !Double.isFinite(var7)
         || !Double.isFinite(var9)
         || var9 <= 0.0
         || !Double.isFinite(2.0 * var9)
         || !Double.isFinite(var11)
         || var11 < 0.0
         || var11 > 1.0
         || !Double.isFinite(var13)
         || var13 <= 0.0
         || !Double.isFinite(var16)
         || var16 < 0.0) {
         this.stop();
         return STILL;
      } else if (this.hand != null) {
         double var55 = quantum(var11, var13);
         if (Double.isFinite(var55) && !(var55 <= 0.0)) {
            dev.uwuclient.qu.c.p var56 = this.hand.step(var1, var3, var5, var7, var9, var55, var15, var16);
            return var56.yaw() == 0.0 && var56.pitch() == 0.0 ? STILL : new h.w(var56.yaw(), var56.pitch());
         } else {
            this.stop();
            return STILL;
         }
      } else if (var16 == 0.0) {
         return STILL;
      } else {
         var16 = Math.min(var16, 0.05);
         if (var9 != this.lastSpeed || var11 != this.lastSensitivity || var15 != this.lastVertical) {
            this.clear();
            this.lastSpeed = var9;
            this.lastSensitivity = var11;
            this.lastVertical = var15;
         }

         double var18 = quantum(var11, var13);
         if (Double.isFinite(var18) && !(var18 <= 0.0)) {
            if (!var15) {
               var3 = 0.0;
               var7 = 0.0;
            }

            this.yaw.prepare(var1, var5);
            this.pitch.prepare(var3, var7);
            double var20 = 2.0 * var9;
            double var22 = Math.hypot(var5, var7);
            double var24 = var22 > var20 ? var20 / var22 : 1.0;
            double var26 = -Math.expm1(-var16 / 0.045);
            this.yaw.drift = this.yaw.drift + (var5 * var24 - this.yaw.drift) * var26;
            this.pitch.drift = this.pitch.drift + (var7 * var24 - this.pitch.drift) * var26;
            double var28 = Math.hypot(var1, var3);
            double var30 = var9 * Math.tanh(var28 / 6.0);
            double var32 = (var28 == 0.0 ? 0.0 : var1 / var28 * var30) + 0.65 * this.yaw.drift;
            double var34 = (var28 == 0.0 ? 0.0 : var3 / var28 * var30) + 0.65 * this.pitch.drift;
            double var36 = Math.hypot(var32, var34);
            if (var36 > var20) {
               var32 *= var20 / var36;
               var34 *= var20 / var36;
            }

            double var38 = -Math.expm1(-var16 / 0.035);
            double var40 = this.yaw.counts(var1, var5, var32, var16, var38, var18);
            double var42 = this.pitch.counts(var3, var7, var34, var16, var38, var18);
            if (Double.isFinite(var40) && Double.isFinite(var42)) {
               double var44 = Math.hypot(var40, var42);
               double var46 = var20 * var16 / var18 + 1.0;
               if (var44 > var46) {
                  double var48 = var46 / var44;
                  double var50 = whole(var40 * var48);
                  double var52 = whole(var42 * var48);
                  if (Math.hypot(var50 + Math.signum(var40), var52) <= var46) {
                     var50 += Math.signum(var40);
                  }

                  if (Math.hypot(var50, var52 + Math.signum(var42)) <= var46) {
                     var52 += Math.signum(var42);
                  }

                  this.yaw.defer(var40 - var50, var18);
                  this.pitch.defer(var42 - var52, var18);
                  var40 = var50;
                  var42 = var52;
               }

               return new h.w(var40 * var18, var42 * var18);
            } else {
               this.clear();
               return STILL;
            }
         } else {
            this.clear();
            return STILL;
         }
      }
   }

   private static double whole(double var0) {
      return Math.copySign(Math.floor(Math.abs(var0)), var0);
   }

   private static final class i {
      private double velocity;
      private double drift;
      private double remainderDegrees;
      private double direction;

      private void reset() {
         this.velocity = 0.0;
         this.drift = 0.0;
         this.remainderDegrees = 0.0;
         this.direction = 0.0;
      }

      private void prepare(double var1, double var3) {
         double var5 = Math.signum(var1 != 0.0 ? var1 : var3);
         if (var5 == 0.0 || this.direction != 0.0 && var5 != this.direction) {
            this.reset();
         }

         this.direction = var5;
      }

      private void defer(double var1, double var3) {
         double var5 = this.remainderDegrees + var1 * var3;
         this.remainderDegrees = Math.copySign(Math.min(Math.abs(var5), 2.0 * var3), var5);
      }

      private double counts(double var1, double var3, double var5, double var7, double var9, double var11) {
         double var13 = var5 * var7 + (this.velocity - var5) * 0.035 * var9;
         this.velocity = this.velocity + (var5 - this.velocity) * var9;
         if (var3 == 0.0) {
            if (var1 == 0.0 || Math.signum(var13) != Math.signum(var1)) {
               this.remainderDegrees = 0.0;
               return 0.0;
            }

            var13 = Math.copySign(Math.min(Math.abs(var13), Math.abs(var1)), var1);
         }

         double var15 = (var13 + this.remainderDegrees) / var11;
         double var17 = h.whole(var15);
         this.remainderDegrees = (var15 - var17) * var11;
         if (var3 == 0.0) {
            double var19 = Math.floor(Math.abs(var1) / var11);
            if (Math.abs(var17) > var19 || var19 == 0.0) {
               var17 = Math.copySign(var19, var1);
               this.remainderDegrees = 0.0;
            }

            if (Math.abs(var17 * var11) > Math.abs(var1)) {
               var17 -= Math.signum(var17);
            }
         }

         return var17;
      }
   }

   public record w(double yaw, double pitch) {
   }
}
