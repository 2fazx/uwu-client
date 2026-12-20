package dev.uwuclient.e8;

final class n {
   static final double HALF_X = 0.205;
   static final double HALF_Z = 0.27;
   static final double HEIGHT = 0.075;
   double x;
   double y;
   double z;
   double vx;
   double vy;
   double vz;
   float yaw;
   float pitch;
   float roll;
   boolean resting;
   int bounces;
   transient double oldX;
   transient double oldY;
   transient double oldZ;
   transient float oldYaw;
   transient float oldPitch;
   transient float oldRoll;

   n(double var1, double var3, double var5, double var7, double var9, double var11, float var13) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.vx = var7;
      this.vy = var9;
      this.vz = var11;
      this.yaw = var13;
      this.pitch = -0.6F;
      this.snapshot();
   }

   void snapshot() {
      this.oldX = this.x;
      this.oldY = this.y;
      this.oldZ = this.z;
      this.oldYaw = this.yaw;
      this.oldPitch = this.pitch;
      this.oldRoll = this.roll;
   }

   void tick(n.h var1) {
      this.snapshot();
      if (this.resting) {
         if (var1.move(this.x, this.y, this.z, 0.0, -0.025, 0.0).y() > -0.024) {
            return;
         }

         this.resting = false;
         this.bounces = 1;
      }

      this.vy -= 0.035;
      n.e var2 = var1.move(this.x, this.y, this.z, this.vx, this.vy, this.vz);
      this.x = this.x + var2.x();
      this.y = this.y + var2.y();
      this.z = this.z + var2.z();
      boolean var3 = this.vy < 0.0 && Math.abs(var2.y() - this.vy) > 1.0E-7;
      if (Math.abs(var2.x() - this.vx) > 1.0E-7) {
         this.vx *= -0.14;
      }

      if (Math.abs(var2.z() - this.vz) > 1.0E-7) {
         this.vz *= -0.14;
      }

      if (Math.abs(var2.y() - this.vy) > 1.0E-7) {
         this.vy = var3 && this.bounces++ == 0 ? Math.min(0.075, -this.vy * 0.15) : 0.0;
      }

      this.vx *= var3 ? 0.5 : 0.98;
      this.vy *= 0.98;
      this.vz *= var3 ? 0.5 : 0.98;
      if (var3) {
         this.pitch *= 0.35F;
         this.roll *= 0.35F;
         if (this.vy == 0.0 && this.vx * this.vx + this.vz * this.vz < 1.0E-4) {
            this.resting = true;
            this.vx = this.vy = this.vz = 0.0;
            this.pitch = this.roll = 0.0F;
         }
      } else {
         this.yaw += 0.12F;
         this.pitch += 0.18F;
         this.roll += 0.11F;
      }
   }

   boolean valid() {
      return finite(this.x, 3.0E7)
         && finite(this.y, 3.0E7)
         && finite(this.z, 3.0E7)
         && finite(this.vx, 4.0)
         && finite(this.vy, 8.0)
         && finite(this.vz, 4.0)
         && Float.isFinite(this.yaw)
         && Float.isFinite(this.pitch)
         && Float.isFinite(this.roll)
         && this.bounces >= 0;
   }

   private static boolean finite(double var0, double var2) {
      return Double.isFinite(var0) && Math.abs(var0) <= var2;
   }

   record e(double x, double y, double z) {
   }

   @FunctionalInterface
   interface h {
      n.e move(double var1, double var3, double var5, double var7, double var9, double var11);
   }
}
