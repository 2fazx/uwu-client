package dev.uwuclient.qe;

final class da {
   private static final int HORIZON = 30;
   private static final double GRAVITY = 0.08;
   private static final double HALF = 0.3;
   private static final double TALL = 0.6;
   private static final float[] YAWS = new float[]{0.0F, 9.0F, -9.0F, 22.0F, -22.0F, 40.0F, -40.0F, 65.0F, -65.0F, 100.0F, -100.0F};
   private static final float[] PITCHES = new float[]{0.0F, -10.0F, 10.0F, -24.0F, 24.0F, -42.0F, 42.0F};
   private static final float[] FINE_YAWS = new float[]{-5.0F, 5.0F, 0.0F, 0.0F, -13.0F, 13.0F, 0.0F, 0.0F};
   private static final float[] FINE_PITCHES = new float[]{0.0F, 0.0F, -5.0F, 5.0F, 0.0F, 0.0F, -13.0F, 13.0F};
   private final double[] s = new double[6];
   private final double[] carrot = new double[3];
   private da.n air;
   private s.j flow;
   private da.c style;
   private int crashed;
   private double crashSpeed;
   private boolean burnt;
   private double part;

   da.p decide(double[] var1, float var2, float var3, int var4, boolean var5, s.j var6, da.n var7, da.c var8) {
      this.air = var7;
      this.flow = var6;
      this.style = var8;
      int var9 = var6.map().near(var1[0], var1[1] + 0.3, var1[2]);
      float var10 = var2;
      float var11 = var3;
      if (var9 >= 0 && var6.togo[var9] < Float.POSITIVE_INFINITY) {
         this.aim(var1, var9, speed(var1));
         var10 = yawTo(var1, this.carrot);
         var11 = pitchTo(var1, this.carrot);
      }

      da.p var12 = null;

      for (int var13 = 0; var13 < (var5 && var4 == 0 ? 2 : 1); var13++) {
         for (float var17 : PITCHES) {
            for (float var21 : YAWS) {
               if ((!(Math.abs(var21) > 50.0F) || !(Math.abs(var17) > 12.0F)) && (!(Math.abs(var21) > 30.0F) || !(Math.abs(var17) > 30.0F))) {
                  var12 = this.better(var12, var1, var2, var3, var10 + var21, clamp(var11 + var17), var4, var13 == 1);
               }
            }
         }

         var12 = this.better(var12, var1, var2, var3, var2, var3, var4, var13 == 1);
         var12 = this.better(var12, var1, var2, var3, var2, -55.0F, var4, var13 == 1);
         var12 = this.better(var12, var1, var2, var3, var10, -80.0F, var4, var13 == 1);
      }

      da.p var24 = var12;

      for (int var25 = 0; var25 < FINE_YAWS.length; var25++) {
         var12 = this.better(var12, var1, var2, var3, var24.yaw + FINE_YAWS[var25], clamp(var24.pitch + FINE_PITCHES[var25]), var4, var24.rocket);
      }

      return var12;
   }

   private da.p better(da.p var1, double[] var2, float var3, float var4, float var5, float var6, int var7, boolean var8) {
      double var9 = this.play(var2, var3, var4, var5, var6, var7, var8, var1 == null ? Double.MAX_VALUE : var1.cost);
      return var1 != null && !(var9 < var1.cost) ? var1 : new da.p(var5, var6, var8, this.crashed, var9);
   }

   private double play(double[] var1, float var2, float var3, float var4, float var5, int var6, boolean var7, double var8) {
      double[] var10 = this.s;
      System.arraycopy(var1, 0, var10, 0, 6);
      s var11 = this.flow.map();
      this.crashed = -1;
      this.burnt = false;
      int var12 = this.style.landing ? 6 : 4;
      double var13 = var7 ? this.style.thrift : 0.0;
      var13 += 0.02 * (Math.abs(wrap(var4 - var2)) + Math.abs(var5 - var3));
      float var15 = var2;
      float var16 = var3;
      float var17 = var4;
      float var18 = var5;
      int var19 = var7 ? this.style.delay : 0;
      int var20 = var7 ? this.style.delay + this.style.burn : var6;
      double var21 = 0.0;

      for (int var23 = 0; var23 < 30; var23++) {
         if (var23 >= var12 && var23 % 2 == 0) {
            int var24 = var11.near(var10[0], var10[1] + 0.3, var10[2]);
            if (var24 >= 0 && this.flow.togo[var24] < Float.POSITIVE_INFINITY) {
               this.aim(var10, var24, speed(var10));
               var17 = yawTo(var10, this.carrot);
               var18 = clamp(pitchTo(var10, this.carrot));
            }
         }

         double var45 = var10[0];
         double var26 = var10[1];
         double var28 = var10[2];
         glide(var10, var15, var16, var23 >= var19 && var23 < var20);
         var15 += (float)(wrap(var17 - var15) * this.style.view);
         var16 += (float)((var18 - var16) * this.style.view);
         double var30 = var10[0] - var45;
         double var32 = var10[1] - var26;
         double var34 = var10[2] - var28;
         int var36 = Math.max(1, (int)Math.ceil(Math.max(Math.abs(var30), Math.max(Math.abs(var32), Math.abs(var34))) / 0.4));
         double var37 = var23 < 3 ? 0.02 : Math.min(0.28, 0.06 + var23 * 0.02);

         for (int var39 = 1; var39 <= var36; var39++) {
            double var40 = (double)var39 / var36;
            if (this.touches(var45 + var30 * var40, var26 + var32 * var40, var28 + var34 * var40, var37)) {
               this.crashed = var23;
               this.crashSpeed = Math.sqrt(var30 * var30 + var34 * var34);
               this.part = var40;
               break;
            }
         }

         if (this.crashed >= 0) {
            if (this.style.landing && this.soft(var45, var26, var28, var30, var32, var34)) {
               double var50 = Math.abs(var45 - this.goalX()) + Math.abs(var28 - this.goalZ());
               this.crashed = -1;
               return var13 + var50 * 1.5 + var23 * 0.2 - 40.0;
            }

            int var49 = var11.cube(var45, var26 + 0.3, var28);
            return var13 + 260.0 + (30 - var23) * 26.0 + this.crashSpeed * 60.0 + (this.burnt ? 900.0 : (var49 >= 0 && var11.hot(var49) ? 250.0 : 0.0));
         }

         int var48 = var11.cube(var10[0], var10[1] + 0.3, var10[2]);
         byte var51 = var48 < 0 ? 0 : var11.room[var48];
         var21 += var51 == 0 ? 1.6 : (var51 == 1 ? 0.7 : (var51 == 2 ? 0.15 : 0.0));
         if (var48 >= 0 && var11.hot(var48)) {
            var21 += 0.35;
         }

         if (var13 + var21 > var8) {
            return var8 + 1.0;
         }
      }

      var13 += var21;
      int var44 = var11.near(var10[0], var10[1] + 0.3, var10[2]);
      double var46 = var44 < 0 ? 900.0 : Math.min(900.0, (double)this.flow.togo[var44]);
      if (this.style.landing) {
         double var47 = Math.sqrt(sq(var10[0] - this.goalX()) + sq(var10[1] - this.goalY()) + sq(var10[2] - this.goalZ()));
         return var13 + var46 * 0.6 + var47 * 1.2 + speed(var10) * (var47 < 16.0 ? 26.0 : 8.0);
      } else {
         return var13 + var46 - 7.0 * Math.min(1.5, speed(var10)) - 0.12 * (var10[1] - var1[1]);
      }
   }

   private double goalX() {
      this.flow.map().middle(this.flow.goal, this.carrot);
      return this.carrot[0];
   }

   private double goalY() {
      this.flow.map().middle(this.flow.goal, this.carrot);
      return this.carrot[1];
   }

   private double goalZ() {
      this.flow.map().middle(this.flow.goal, this.carrot);
      return this.carrot[2];
   }

   private boolean soft(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (!this.burnt
         && !(var9 >= 0.0)
         && !(var9 <= -0.62)
         && !(var7 * var7 + var11 * var11 >= 0.5625)
         && !this.touches(var1 + var7, var3 + 0.02, var5 + var11, 0.0)) {
         double var13 = var1 + var7 * this.part;
         double var15 = var3 + var9 * this.part;
         double var17 = var5 + var11 * this.part;
         return this.floor(var13, var15, var17) == 1
            && this.floor(var13 + var7, var15, var17 + var11) >= 0
            && this.floor(var13 + var7 * 2.0, var15, var17 + var11 * 2.0) >= 0;
      } else {
         return false;
      }
   }

   private int floor(double var1, double var3, double var5) {
      int var7 = floor(var1 - 0.3);
      int var8 = floor(var1 + 0.3);
      int var9 = floor(var5 - 0.3);
      int var10 = floor(var5 + 0.3);
      int var11 = floor(var3 - 0.35);
      int var12 = floor(var3 + 0.1);
      int var13 = 0;

      for (int var14 = var11; var14 <= var12; var14++) {
         for (int var15 = var9; var15 <= var10; var15++) {
            for (int var16 = var7; var16 <= var8; var16++) {
               if (this.air.deadly(var16, var14, var15)) {
                  return -1;
               }

               var13 = var13 != 1 && this.air.free(var16, var14, var15) ? 0 : 1;
            }
         }
      }

      return var13;
   }

   private void aim(double[] var1, int var2, double var3) {
      int var5 = (int)Math.max(3.0, Math.min(9.0, 2.0 + var3 * 4.0));
      this.flow.ahead(var2, var5, this.carrot);
   }

   private boolean touches(double var1, double var3, double var5, double var7) {
      int var9 = floor(var1 - 0.3 - var7);
      int var10 = floor(var1 + 0.3 + var7);
      int var11 = floor(var5 - 0.3 - var7);
      int var12 = floor(var5 + 0.3 + var7);
      int var13 = floor(var3 - var7 * 0.5 + 1.0E-4);
      int var14 = floor(var3 + 0.6 + var7);
      boolean var15 = false;

      for (int var16 = var13; var16 <= var14; var16++) {
         for (int var17 = var11; var17 <= var12; var17++) {
            for (int var18 = var9; var18 <= var10; var18++) {
               if (!this.air.free(var18, var16, var17)) {
                  var15 = true;
                  this.burnt = this.burnt | this.air.deadly(var18, var16, var17);
               }
            }
         }
      }

      return var15;
   }

   static void glide(double[] var0, float var1, float var2, boolean var3) {
      double var4 = Math.toRadians(var2);
      double var6 = Math.toRadians(var1);
      double var8 = Math.cos(var4);
      double var10 = -Math.sin(var6) * var8;
      double var12 = -Math.sin(var4);
      double var14 = Math.cos(var6) * var8;
      double var16 = Math.abs(var8);
      double var18 = Math.sqrt(var0[3] * var0[3] + var0[5] * var0[5]);
      double var20 = var8 * var8;
      var0[4] += 0.08 * (-1.0 + var20 * 0.75);
      if (var16 > 1.0E-6) {
         if (var0[4] < 0.0) {
            double var22 = var0[4] * -0.1 * var20;
            var0[3] += var10 * var22 / var16;
            var0[4] += var22;
            var0[5] += var14 * var22 / var16;
         }

         if (var4 < 0.0) {
            double var24 = var18 * -Math.sin(var4) * 0.04;
            var0[3] -= var10 * var24 / var16;
            var0[4] += var24 * 3.2;
            var0[5] -= var14 * var24 / var16;
         }

         var0[3] += (var10 / var16 * var18 - var0[3]) * 0.1;
         var0[5] += (var14 / var16 * var18 - var0[5]) * 0.1;
      }

      var0[3] *= 0.99F;
      var0[4] *= 0.98F;
      var0[5] *= 0.99F;
      var0[0] += var0[3];
      var0[1] += var0[4];
      var0[2] += var0[5];
      if (var3) {
         var0[3] += var10 * 0.1 + (var10 * 1.5 - var0[3]) * 0.5;
         var0[4] += var12 * 0.1 + (var12 * 1.5 - var0[4]) * 0.5;
         var0[5] += var14 * 0.1 + (var14 * 1.5 - var0[5]) * 0.5;
      }
   }

   private static double speed(double[] var0) {
      return Math.sqrt(var0[3] * var0[3] + var0[4] * var0[4] + var0[5] * var0[5]);
   }

   private static float yawTo(double[] var0, double[] var1) {
      return (float)Math.toDegrees(Math.atan2(-(var1[0] - var0[0]), var1[2] - var0[2]));
   }

   private static float pitchTo(double[] var0, double[] var1) {
      return (float)(-Math.toDegrees(Math.atan2(var1[1] - (var0[1] + 0.4), Math.hypot(var1[0] - var0[0], var1[2] - var0[2]))));
   }

   static float wrap(float var0) {
      float var1 = var0 % 360.0F;
      return var1 >= 180.0F ? var1 - 360.0F : (var1 < -180.0F ? var1 + 360.0F : var1);
   }

   private static float clamp(float var0) {
      return Math.max(-85.0F, Math.min(70.0F, var0));
   }

   private static double sq(double var0) {
      return var0 * var0;
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   record c(double thrift, int delay, int burn, double view, boolean landing) {
   }

   interface n {
      boolean free(int var1, int var2, int var3);

      default boolean deadly(int var1, int var2, int var3) {
         return false;
      }
   }

   record p(float yaw, float pitch, boolean rocket, int crash, double cost) {
   }
}
