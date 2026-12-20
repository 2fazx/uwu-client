package dev.uwuclient.qu;

public final class c {
   private static final double MAX_DT = 0.05;
   private static final long IDLE_NANOS = 250000000L;
   private static final double REFERENCE_SPEED = 540.0;
   private static final double FITTS_A = 0.042;
   private static final double FITTS_B = 0.0286;
   private static final double FITTS_WIDTH = 2.0;
   private static final double PEAK = 2.2;
   private static final double FEEDBACK = 0.72;
   private static final double SHORT = 0.065;
   private static final double PAST = 0.035;
   private static final double CALM_PEAK = 650.0;
   private static final double FLICK_PEAK = 1250.0;
   private static final double BOW = 0.035;
   private static final double PURSUIT_GAIN = 0.88;
   private static final double PURSUIT_SECONDS = 0.085;
   private static final double BRAKE_SECONDS = 0.035;
   private static final double ESTIMATE_SECONDS = 0.04;
   private static final int STROKES = 4;
   private static final c.p STILL = new c.p(0.0, 0.0);
   private final double[] strokeYaw = new double[4];
   private final double[] strokePitch = new double[4];
   private final double[] bowYaw = new double[4];
   private final double[] bowPitch = new double[4];
   private final double[] elapsed = new double[4];
   private final double[] length = new double[4];
   private int strokes;
   private double newestDistance;
   private double sinceStroke = 1.0;
   private double pursuitYaw;
   private double pursuitPitch;
   private double paceYaw;
   private double pacePitch;
   private boolean known;
   private double lastErrorYaw;
   private double lastErrorPitch;
   private double lastTurnYaw;
   private double lastTurnPitch;
   private boolean lastStrokedPitch;
   private double restYaw;
   private double restPitch;
   private boolean redirected;
   private long lastNanos;
   private double pitch = Double.NaN;

   public void retarget() {
      this.redirected = true;
      this.known = false;
   }

   public void stop() {
      this.strokes = 0;
      this.newestDistance = 0.0;
      this.sinceStroke = 1.0;
      this.pursuitYaw = this.pursuitPitch = 0.0;
      this.paceYaw = this.pacePitch = 0.0;
      this.known = false;
      this.lastStrokedPitch = false;
      this.restYaw = this.restPitch = 0.0;
      this.redirected = false;
      this.lastNanos = 0L;
      this.pitch = Double.NaN;
   }

   public void at(double var1) {
      this.pitch = var1;
   }

   public boolean moving() {
      return this.strokes > 0 || Math.abs(this.pursuitYaw) + Math.abs(this.pursuitPitch) > 0.5;
   }

   public c.p step(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, double var14) {
      if (Double.isFinite(var1)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && !(var9 <= 0.0)
         && Double.isFinite(var11)
         && !(var11 <= 0.0)
         && Double.isFinite(var14)
         && !(var14 < 0.0)) {
         this.wake();
         if (var14 == 0.0) {
            return STILL;
         } else {
            var14 = Math.min(var14, 0.05);
            if (!var13) {
               var3 = 0.0;
               var7 = 0.0;
            }

            if (this.known) {
               double var16 = (var1 - this.lastErrorYaw + this.lastTurnYaw) / var14;
               double var18 = this.lastStrokedPitch ? this.pacePitch : (var3 - this.lastErrorPitch + this.lastTurnPitch) / var14;
               if (Math.hypot(var16, var18) > 3.0 * var9 + 240.0) {
                  this.paceYaw = this.pacePitch = 0.0;
                  this.redirected = true;
               } else {
                  double var20 = -Math.expm1(-var14 / 0.04);
                  this.paceYaw = this.paceYaw + (var16 - this.paceYaw) * var20;
                  this.pacePitch = this.pacePitch + (var18 - this.pacePitch) * var20;
               }
            } else {
               this.paceYaw = this.pacePitch = 0.0;
            }

            boolean var51 = var5 != 0.0 || var7 != 0.0;
            double var17 = var51 ? var5 : this.paceYaw;
            double var19 = var13 ? (var51 ? var7 : this.pacePitch) : 0.0;
            double var21 = Math.hypot(var17, var19);
            double var23 = 0.0;
            double var25 = 0.0;
            double var27 = 1.0;

            for (int var29 = 0; var29 < this.strokes; var29++) {
               double var30 = Math.min(1.0, this.elapsed[var29] / this.length[var29]);
               var23 += this.strokeYaw[var29] * (1.0 - jerk(var30)) - this.bowYaw[var29] * bulge(var30);
               var25 += this.strokePitch[var29] * (1.0 - jerk(var30)) - this.bowPitch[var29] * bulge(var30);
               var27 = var30;
            }

            if (Double.isFinite(this.pitch)) {
               var25 = Math.min(Math.max(var25, -90.0 - this.pitch), 90.0 - this.pitch);
            }

            this.pitch = Double.NaN;
            double var52 = var1 - var23;
            double var31 = var3 - var25;
            double var33 = Math.hypot(var52, var31);
            double var35 = Math.max(1.5 * var11, 0.12);
            double var37 = var17 * 0.88;
            double var39 = var19 * 0.88;
            double var41 = Math.hypot(var37, var39);
            if (var41 > 2.0 * var9) {
               var37 *= 2.0 * var9 / var41;
               var39 *= 2.0 * var9 / var41;
            }

            boolean var43 = var33 > var35 && var52 * this.pursuitYaw + var31 * this.pursuitPitch < 0.0;
            double var44 = -Math.expm1(-var14 / (var43 ? 0.035 : 0.085));
            this.pursuitYaw = this.pursuitYaw + (var37 - this.pursuitYaw) * var44;
            this.pursuitPitch = this.pursuitPitch + (var39 - this.pursuitPitch) * var44;
            double var46 = var21 > 4.0 ? Math.min(2.2, Math.max(var35, 0.35 + 0.012 * var21)) : var35;
            boolean var48 = this.strokes == 0 || var27 >= 0.72 || this.redirected && var33 > 1.0 || var33 > Math.max(6.0, 0.6 * this.newestDistance);
            if (var48 && var33 > var46 && this.strokes < 4) {
               this.plan(var52, var31, var9, this.strokes > 0 || this.sinceStroke < 0.12, var13);
            }

            this.redirected = false;
            c.p var49 = this.advance(var11, var9, var14);
            this.known = true;
            this.lastErrorYaw = var1;
            this.lastErrorPitch = var3;
            return var49;
         }
      } else {
         this.stop();
         return STILL;
      }
   }

   public c.p coast(double var1, double var3) {
      if (Double.isFinite(var1) && !(var1 <= 0.0) && Double.isFinite(var3) && !(var3 < 0.0)) {
         this.wake();
         if (var3 == 0.0) {
            return STILL;
         } else {
            var3 = Math.min(var3, 0.05);
            double var5 = -Math.expm1(-var3 / 0.035);
            this.pursuitYaw = this.pursuitYaw - this.pursuitYaw * var5;
            this.pursuitPitch = this.pursuitPitch - this.pursuitPitch * var5;
            this.known = false;
            this.redirected = true;
            return this.advance(var1, Double.POSITIVE_INFINITY, var3);
         }
      } else {
         this.stop();
         return STILL;
      }
   }

   private void wake() {
      long var1 = System.nanoTime();
      if (this.lastNanos != 0L && var1 - this.lastNanos > 250000000L) {
         this.stop();
      }

      this.lastNanos = var1;
   }

   private void plan(double var1, double var3, double var5, boolean var7, boolean var8) {
      double var9 = Math.hypot(var1, var3);
      double var11 = 540.0 / var5;
      double var13 = 0.042 * Math.pow(var11, 0.3) + 0.0286 * Math.pow(var11, 0.9) * Math.log1p(var9 / 2.0) / Math.log(2.0);
      var13 = Math.max(var13, 1.875 * var9 / (2.2 * var5));
      var13 = Math.min(Math.max(var13, 0.03), 0.9);
      double var15 = 1.875 * var9 / var13;
      double var17 = smooth(4.0, 45.0, var9);
      double var19 = smooth(650.0, 1250.0, var15);
      double var21 = var7 ? 1.0 - 0.03 * smooth(1.0, 12.0, var9) : 1.0 + var17 * (0.035 * var19 - 0.065 * (1.0 - var19));
      double var23 = 0.035 * var9 * var17 * (var7 ? 0.35 : 1.0);
      double var25 = var1 / var9;
      double var27 = var3 / var9;
      int var29 = this.strokes++;
      this.strokeYaw[var29] = var1 * var21;
      this.strokePitch[var29] = var3 * var21;
      this.bowYaw[var29] = var8 ? var23 * 0.45 * var27 : 0.0;
      this.bowPitch[var29] = var8 ? -var23 * Math.abs(var25) : 0.0;
      this.elapsed[var29] = 0.0;
      this.length[var29] = var13;
      this.newestDistance = var9;
   }

   private c.p advance(double var1, double var3, double var5) {
      double var7 = this.pursuitYaw * var5;
      double var9 = this.pursuitPitch * var5;
      boolean var11 = false;
      int var12 = 0;

      for (int var13 = 0; var13 < this.strokes; var13++) {
         double var14 = Math.min(1.0, this.elapsed[var13] / this.length[var13]);
         this.elapsed[var13] = this.elapsed[var13] + var5;
         double var16 = Math.min(1.0, this.elapsed[var13] / this.length[var13]);
         double var18 = jerk(var16) - jerk(var14);
         double var20 = bulge(var16) - bulge(var14);
         var7 += this.strokeYaw[var13] * var18 + this.bowYaw[var13] * var20;
         var9 += this.strokePitch[var13] * var18 + this.bowPitch[var13] * var20;
         var11 |= this.strokePitch[var13] != 0.0 || this.bowPitch[var13] != 0.0;
         if (var16 < 1.0) {
            this.strokeYaw[var12] = this.strokeYaw[var13];
            this.strokePitch[var12] = this.strokePitch[var13];
            this.bowYaw[var12] = this.bowYaw[var13];
            this.bowPitch[var12] = this.bowPitch[var13];
            this.elapsed[var12] = this.elapsed[var13];
            this.length[var12] = this.length[var13];
            var12++;
         } else {
            this.sinceStroke = 0.0;
         }
      }

      if (var12 == 0 && this.strokes == 0) {
         this.sinceStroke += var5;
      }

      this.strokes = var12;
      double var22 = whole((var7 + this.restYaw) / var1);
      double var15 = whole((var9 + this.restPitch) / var1);
      this.restYaw += var7 - var22 * var1;
      this.restPitch += var9 - var15 * var1;
      if (!this.moving()) {
         this.restYaw = this.restPitch = 0.0;
      }

      double var17 = Math.hypot(var22, var15) * var1;
      double var19 = 3.0 * var3 * var5 + 2.0 * var1;
      if (var17 > var19) {
         var22 = whole(var22 * var19 / var17);
         var15 = whole(var15 * var19 / var17);
         this.restYaw = this.restPitch = 0.0;
      }

      this.lastTurnYaw = var22 * var1;
      this.lastTurnPitch = var15 * var1;
      this.lastStrokedPitch = var11;
      return var22 == 0.0 && var15 == 0.0 ? STILL : new c.p(this.lastTurnYaw, this.lastTurnPitch);
   }

   static double jerk(double var0) {
      return var0 * var0 * var0 * (10.0 + var0 * (-15.0 + 6.0 * var0));
   }

   static double bulge(double var0) {
      double var2 = var0 * (1.0 - var0);
      return 16.0 * var2 * var2;
   }

   private static double smooth(double var0, double var2, double var4) {
      double var6 = Math.min(1.0, Math.max(0.0, (var4 - var0) / (var2 - var0)));
      return var6 * var6 * (3.0 - 2.0 * var6);
   }

   private static double whole(double var0) {
      return var0 < 0.0 ? Math.ceil(var0) : Math.floor(var0);
   }

   public record p(double yaw, double pitch) {
   }
}
