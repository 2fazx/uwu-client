package dev.uwuclient.og;

public final class p {
   public static final double MIN = 1.25;
   public static final double MAX = 32.0;
   private boolean down;
   private boolean active;
   private double targetFactor = 4.0;
   private double position;
   private double velocity;

   public boolean active() {
      return this.active;
   }

   public double factor() {
      return Math.exp(this.position);
   }

   public double targetFactor() {
      return this.targetFactor;
   }

   public void press(boolean var1, double var2) {
      if (!this.down) {
         this.down = true;
         this.active = !var1 || !this.active;
         if (this.active) {
            this.targetFactor = clamp(var2);
         }
      }
   }

   public void release(boolean var1) {
      this.down = false;
      if (!var1) {
         this.active = false;
      }
   }

   public void cancel() {
      this.active = this.down = false;
   }

   public void reset() {
      this.cancel();
      this.position = this.velocity = 0.0;
   }

   public void scroll(double var1, double var3) {
      if (this.active && Double.isFinite(var1) && Double.isFinite(var3)) {
         this.targetFactor = clamp(this.targetFactor * Math.exp(Math.max(-32.0, Math.min(32.0, var1 * Math.log1p(var3)))));
      }
   }

   public void advance(double var1, double var3) {
      double var5 = this.active ? Math.log(this.targetFactor) : 0.0;
      if (var3 <= 0.0) {
         this.position = var5;
         this.velocity = 0.0;
      } else if (Double.isFinite(var1) && !(var1 <= 0.0)) {
         double var7 = 6.64 / var3;
         double var9 = this.position - var5;
         double var11 = this.velocity + var7 * var9;
         double var13 = Math.exp(-var7 * var1);
         this.position = var5 + (var9 + var11 * var1) * var13;
         this.velocity = (this.velocity - var7 * var11 * var1) * var13;
         if (this.position < 0.0 || this.position > Math.log(32.0)) {
            this.position = Math.max(0.0, Math.min(Math.log(32.0), this.position));
            this.velocity = 0.0;
         }

         if (Math.abs(this.position - var5) < 1.0E-5 && Math.abs(this.velocity) < 1.0E-4) {
            this.position = var5;
            this.velocity = 0.0;
         }
      }
   }

   public static float zoomFov(float var0, double var1) {
      return var1 <= 1.0 ? var0 : (float)Math.toDegrees(2.0 * Math.atan(Math.tan(Math.toRadians(var0) / 2.0) / var1));
   }

   private static double clamp(double var0) {
      return Double.isFinite(var0) ? Math.max(1.25, Math.min(32.0, var0)) : 4.0;
   }
}
