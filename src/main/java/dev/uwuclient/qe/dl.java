package dev.uwuclient.qe;

final class dl {
   private static final int LONGEST = 170;
   private static final double HALF = 0.3;
   private static final double TALL = 0.6;
   private static final int[][] WAYS = new int[][]{
      {0, 0},
      {5, -2},
      {10, -2},
      {16, -2},
      {24, -2},
      {34, -2},
      {46, -2},
      {60, -2},
      {80, -2},
      {5, -45},
      {10, -45},
      {16, -45},
      {24, -50},
      {34, -50},
      {8, 35},
      {16, 35},
      {26, 35},
      {7, 62},
      {13, 62},
      {20, 62},
      {28, 62},
      {38, 62}
   };
   private static final float[] TURNS = new float[]{0.0F, 120.0F, -120.0F};
   private final double[] s = new double[6];
   private q ground;
   private double x;
   private double z;
   private double view;
   private double miss;
   private double hurt;
   private int ticks;
   private boolean land;

   dl.v best(double[] var1, float var2, float var3, double var4, double var6, double var8, q var10) {
      this.ground = var10;
      this.x = var6;
      this.z = var8;
      this.view = var4;
      dl.v var11 = null;
      double var12 = Double.MAX_VALUE;

      for (float var17 : TURNS) {
         for (int[] var21 : WAYS) {
            if (var17 == 0.0F || var21[0] >= 10) {
               double var22 = this.play(var1, var2, var3, var21[0], var21[1], var17);
               if (var22 < var12) {
                  var12 = var22;
                  float var24 = this.yaw(var1, var2, var17, var21[0] > 0);
                  float var25 = var21[0] > 0 ? var21[1] : down(var1[4]);
                  var11 = new dl.v(var24, var25, this.miss, this.land && this.hurt < 0.5, this.ticks);
               }
            }
         }

         if (var11 != null && var11.safe && var11.miss < 12.0) {
            break;
         }
      }

      return var11;
   }

   private static float down(double var0) {
      return var0 < -0.44 ? -25.0F : (var0 < -0.3 ? 20.0F : 62.0F);
   }

   private float yaw(double[] var1, float var2, float var3, boolean var4) {
      double var5 = this.x - var1[0];
      double var7 = this.z - var1[2];
      return var5 * var5 + var7 * var7 < 16.0 ? var2 : (float)Math.toDegrees(Math.atan2(-var5, var7)) + (var4 ? var3 : 0.0F);
   }

   private double play(double[] var1, float var2, float var3, int var4, int var5, float var6) {
      double[] var7 = this.s;
      System.arraycopy(var1, 0, var7, 0, 6);
      this.land = false;
      this.hurt = 0.0;
      float var8 = var2;
      float var9 = var3;
      double var10 = 0.0;
      double var12 = 0.0;

      int var14;
      label58:
      for (var14 = 0; var14 < 170; var14++) {
         boolean var15 = var14 < var4;
         float var16 = this.yaw(var7, var8, var6, var15);
         float var17 = var15 ? var5 : down(var7[4]);
         double var18 = var7[0];
         double var20 = var7[1];
         double var22 = var7[2];
         da.glide(var7, var8, var9, false);
         var8 += (float)(da.wrap(var16 - var8) * this.view);
         var9 += (float)((var17 - var9) * this.view);
         double var24 = var7[0] - var18;
         double var26 = var7[1] - var20;
         double var28 = var7[2] - var22;
         var10 = var7[4] > -0.5 ? Math.min(var10, 1.0) : var10 - var26;
         int var30 = Math.max(1, (int)Math.ceil(Math.max(Math.abs(var24), Math.max(Math.abs(var26), Math.abs(var28))) / 0.45));

         for (int var31 = 1; var31 <= var30; var31++) {
            double var32 = (double)var31 / var30;
            double var34 = var18 + var24 * var32;
            double var36 = var20 + var26 * var32;
            double var38 = var22 + var28 * var32;
            byte var40 = this.touches(var34, var36, var38);
            if (var40 != 0) {
               double var41 = (double)(var31 - 1) / var30;
               var7[0] = var18 + var24 * var41;
               var7[1] = var20 + var26 * var41;
               var7[2] = var22 + var28 * var41;
               if (var40 == 9) {
                  var12 += 900.0;
               } else if (var40 == 8) {
                  var12 += 25.0;
               } else if (var40 != 4 && var26 < 0.0 && this.touches(var34, var7[1] + 0.02, var38) == 0) {
                  this.land = true;
                  this.hurt = Math.max(0.0, var10 - 3.0);
                  var12 += this.edge(var34, var36, var38, var24, var28);
               } else {
                  this.hurt = Math.max(0.0, Math.hypot(var24, var28) * 10.0 - 3.0);
                  var12 += 22.0;
               }
               break label58;
            }
         }
      }

      this.ticks = var14;
      this.miss = Math.hypot(var7[0] - this.x, var7[2] - this.z);
      return var12 + this.miss + this.hurt * 12.0 + var14 * 0.1 + (var14 >= 170 ? 60.0 : 0.0);
   }

   private double edge(double var1, double var3, double var5, double var7, double var9) {
      double var11 = Math.hypot(var7, var9);
      double var13 = var11 * 2.2;
      double var15 = 0.0;

      for (double var17 = 0.6; var17 < var13 + 0.5 && var11 > 0.05; var17 += 0.7) {
         int var19 = floor(var1 + var7 / var11 * var17);
         int var20 = floor(var5 + var9 / var11 * var17);
         int var21 = floor(var3 + 0.3);
         int var22 = 0;

         while (var22 < 5 && this.ground.at(var19, var21 - var22, var20) == 0) {
            var22++;
         }

         byte var23 = this.ground.at(var19, var21 - var22, var20);
         var15 = Math.max(var15, var23 == 9 ? 400.0 : (var22 >= 5 ? 14.0 : 0.0));
      }

      return var15;
   }

   private byte touches(double var1, double var3, double var5) {
      int var7 = floor(var1 - 0.3);
      int var8 = floor(var1 + 0.3);
      int var9 = floor(var5 - 0.3);
      int var10 = floor(var5 + 0.3);
      int var11 = floor(var3 + 1.0E-4);
      int var12 = floor(var3 + 0.6);
      byte var13 = 0;

      for (int var14 = var11; var14 <= var12; var14++) {
         for (int var15 = var9; var15 <= var10; var15++) {
            for (int var16 = var7; var16 <= var8; var16++) {
               byte var17 = this.ground.at(var16, var14, var15);
               if (var17 == 9) {
                  return var17;
               }

               var13 = var17 == 0 || var13 != 0 && var13 != 8 ? var13 : var17;
            }
         }
      }

      return var13;
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   record v(float yaw, float pitch, double miss, boolean safe, int ticks) {
   }
}
