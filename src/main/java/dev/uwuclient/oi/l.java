package dev.uwuclient.oi;

final class l {
   static final int LINE = 0;
   static final int MOTE = 1;
   static final int FLOATS = 16;
   private static final float TAU = (float) (Math.PI * 2);
   private static final float DRAG = 0.55F;
   private static final float HAZE = 0.34F;
   private static final float HAZE_BEHIND = 0.45F;
   private static final int COMETS = 3;
   private static final float ORBIT_RADIUS = 0.76F;
   private static final float ORBIT_SPEED = 2.3F;
   private static final float ORBIT_TAIL = 2.5F;
   private static final int ORBIT_PIECES = 26;
   private static final float COMET_CORE = 0.064F;
   private static final float COMET_REACH = 0.52F;
   private static final float COMET_TAIL = 0.046F;
   private static final float COMET_TAIL_REACH = 0.36F;
   private static final int FIREFLIES = 28;
   private static final float FIREFLY_CORE = 0.027F;
   private static final float FIREFLY_REACH = 0.21F;
   private static final int STRANDS = 3;
   private static final float RISE = 2.6F;
   private static final float TURNS = 1.7F;
   private static final float STRAND_TAIL = 0.46F;
   private static final int SPIRAL_PIECES = 28;
   private static final float SPIRAL_RADIUS = 0.64F;
   private static final float STRAND_RADIUS = 0.04F;
   private static final float STRAND_REACH = 0.32F;
   private static final float STAR_DISTANCE = 0.86F;
   private static final float STAR_SPIN = 0.28F;
   private static final float STAR_CORE = 0.033F;
   private static final float STAR_REACH = 0.3F;
   private static final float LINE_GAP = 0.075F;
   private static final float LINE_RADIUS = 0.0105F;
   private static final float LINE_REACH = 0.13F;
   private static final float[][] STARS = new float[][]{
      {0.0F, 0.8F, 1.0F, 1.25F},
      {19.0F, 0.88F, 0.95F, 0.85F},
      {39.0F, 0.84F, 1.0F, 1.0F},
      {54.0F, 0.71F, 0.97F, 1.1F},
      {140.0F, 0.4F, 1.0F, 1.15F},
      {161.0F, 0.53F, 0.96F, 0.9F},
      {178.0F, 0.36F, 1.02F, 1.0F},
      {200.0F, 0.22F, 0.98F, 0.85F},
      {255.0F, 0.62F, 1.0F, 1.0F},
      {276.0F, 0.55F, 0.95F, 1.3F},
      {297.0F, 0.66F, 1.0F, 0.9F},
      {95.0F, 0.56F, 1.06F, 0.7F},
      {226.0F, 0.86F, 1.0F, 0.65F},
      {322.0F, 0.3F, 1.05F, 0.75F},
      {62.0F, 0.24F, 1.0F, 0.6F}
   };
   private static final int[][] LINES = new int[][]{{0, 1}, {1, 2}, {2, 3}, {4, 5}, {5, 6}, {6, 4}, {6, 7}, {8, 9}, {9, 10}};
   private final float[] v = new float[16];
   private final float[] feet = new float[3];
   private final float[] tx = new float[32];
   private final float[] ty = new float[32];
   private final float[] tz = new float[32];
   private final float[] starX = new float[STARS.length];
   private final float[] starY = new float[STARS.length];
   private final float[] starZ = new float[STARS.length];
   private final float[] starShine = new float[STARS.length];
   private final int[] starColor = new int[STARS.length];

   int draw(l.z var1, l.d var2, l.g var3) {
      if (var2.presence <= 0.002F) {
         return 0;
      } else {
         int var4 = var2.haze > 0.0F ? this.haze(var1, var2, var3) : 0;

         return var4 + switch (var2.style) {
            case ORBIT -> this.orbit(var1, var2, var3);
            case FIREFLIES -> this.fireflies(var1, var2, var3);
            case SPIRAL -> this.spiral(var1, var2, var3);
            case CONSTELLATION -> this.constellation(var1, var2, var3);
         };
      }
   }

   private int haze(l.z var1, l.d var2, l.g var3) {
      float var4 = 0.34F * var2.haze * smooth(var2.presence) * (1.0F + 0.6F * var2.pulse);
      if (var4 < 0.004F) {
         return 0;
      } else {
         var1.feet(0.06F, this.feet);
         float var5 = var1.height();
         float var6 = var1.width() * var2.size;
         float var7 = this.feet[0];
         float var8 = this.feet[1] + var5 * 0.55F;
         float var9 = this.feet[2];
         float var10 = (float)Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
         if (var10 < 0.6F) {
            return 0;
         } else {
            float var11 = 0.45F * var6 / var10;

            for (int var12 = 0; var12 < 3; var12++) {
               float var13 = 1.0F + 0.08F * (float)Math.sin(var2.phase * 0.8 + var12 * 2.1);
               float var14 = (var12 == 1 ? 1.05F : 0.85F) * var6 * var13;
               this.mote(
                  var7 * (1.0F + var11),
                  var8 * (1.0F + var11) + var5 * (0.27F * var12 - 0.27F),
                  var9 * (1.0F + var11),
                  0.0F,
                  var14,
                  0.0F,
                  0.0F,
                  var4 * (var12 == 1 ? 1.0F : 0.8F),
                  0.0F,
                  this.color(var2, 0.15F + 0.3F * var12),
                  var3
               );
            }

            return 3;
         }
      }
   }

   private int orbit(l.z var1, l.d var2, l.g var3) {
      float var4 = smooth(var2.presence);
      float var5 = spread(var4) * (1.0F + 0.18F * var2.pulse);
      float var6 = (float)Math.pow(var4, 1.2) * (1.0F + 0.45F * var2.pulse);
      float var7 = (1.0F - var4) * (1.0F - var4) * 3.2F;
      float var8 = var1.height();
      float var9 = var1.width() * var2.size;
      float var10 = Math.max(var2.speed, 0.05F);
      int var11 = 0;

      for (int var12 = 0; var12 < 3; var12++) {
         float var13 = (float)Math.toRadians(17 + 9 * var12);
         float var14 = var12 == 1 ? -0.19F : 0.23F;
         float var15 = 0.76F * (0.97F + 0.05F * var12) * var9 * var5;
         float var16 = var8 * (0.5F + 0.065F * (var12 - 1));
         double var17 = 2.3F * var2.phase + var12 * (float) (Math.PI * 2) / 3.0F + var7;
         double var19 = var12 * (float) (Math.PI * 2) / 3.0F + var14 * var2.phase;
         float var21 = var12 * 0.16F;
         byte var22 = 26;

         for (int var23 = 0; var23 <= var22; var23++) {
            float var24 = 2.5F * var23 / var22;
            float var25 = var24 / (2.3F * var10);
            var1.feet(var25 * 0.55F, this.feet);
            double var26 = var17 - var24;
            double var28 = var19 - var14 * var25 * var10;
            this.ring(var26, var28, var13, var15, var23);
            this.tx[var23] = this.tx[var23] + this.feet[0];
            this.ty[var23] = this.ty[var23] + (this.feet[1] + var16);
            this.tz[var23] = this.tz[var23] + this.feet[2];
         }

         for (int var34 = 0; var34 < var22; var34++) {
            float var36 = (float)var34 / var22;
            float var37 = (float)(var34 + 1) / var22;
            float var38 = tailStrength(var36) * var6;
            float var27 = tailStrength(var37) * var6;
            if (var38 < 0.004F) {
               break;
            }

            float var39 = 0.046F * var2.size * (float)Math.pow(1.0F - var36, 1.25);
            float var29 = 0.046F * var2.size * (float)Math.pow(1.0F - var37, 1.25);
            float var30 = 0.36F * var2.size * (0.25F + 0.75F * (1.0F - var36));
            float var31 = 0.36F * var2.size * (0.25F + 0.75F * (1.0F - var37));
            int var32 = this.color(var2, var21 + 0.55F * var36);
            int var33 = this.color(var2, var21 + 0.55F * var37);
            this.line(
               this.tx[var34],
               this.ty[var34],
               this.tz[var34],
               this.tx[var34 + 1],
               this.ty[var34 + 1],
               this.tz[var34 + 1],
               var39,
               var29,
               var30,
               var31,
               var38,
               var27,
               0.35F * (1.0F - var36),
               0.35F * (1.0F - var37),
               var32,
               var33,
               var3
            );
            var11++;
         }

         float var35 = Math.min(var6, 1.6F);
         this.mote(
            this.tx[0],
            this.ty[0],
            this.tz[0],
            0.064F * var2.size * var2.bold,
            0.52F * var2.size * var2.bold,
            0.5F,
            0.32F,
            var35,
            0.38F + 0.3F * var2.pulse,
            this.color(var2, var21),
            var3
         );
         var11++;
      }

      return var11;
   }

   private void ring(double var1, double var3, float var5, float var6, int var7) {
      float var8 = (float)Math.cos(var1);
      float var9 = (float)Math.sin(var1);
      float var10 = (float)Math.cos(var3);
      float var11 = (float)Math.sin(var3);
      float var12 = (float)Math.cos(var5);
      float var13 = (float)Math.sin(var5);
      float var14 = var8 * var10 + var9 * var11;
      float var15 = var11 * var8 - var10 * var9;
      this.tx[var7] = (var8 * var12 + var10 * var14 * (1.0F - var12)) * var6;
      this.ty[var7] = var15 * var13 * var6;
      this.tz[var7] = (var9 * var12 + var11 * var14 * (1.0F - var12)) * var6;
   }

   private static float tailStrength(float var0) {
      return (float)Math.pow(1.0F - var0, 1.6F);
   }

   private int fireflies(l.z var1, l.d var2, l.g var3) {
      float var4 = smooth(var2.presence);
      float var5 = spread(var4) * (1.0F + 0.14F * var2.pulse);
      float var6 = (float)Math.pow(var4, 1.2) * (1.0F + 0.5F * var2.pulse);
      float var7 = var1.height();
      float var8 = var1.width() * var2.size;
      int var9 = 0;

      for (int var10 = 0; var10 < 28; var10++) {
         float var11 = 3.4F + 2.4F * hash(var10, 1);
         double var12 = var2.phase / var11 + hash(var10, 2);
         int var14 = (int)Math.floor(var12);
         float var15 = (float)(var12 - var14);
         int var16 = var10 * 7919 + var14 * 104729;
         float var17 = (float) (Math.PI * 2) * hash(var16, 3);
         float var18 = (0.44F + 0.5F * hash(var16, 4)) * var8 * var5;
         float var19 = var7 * (0.02F + 0.9F * hash(var16, 5));
         float var20 = (hash(var16, 6) < 0.5F ? -1 : 1) * (0.2F + 0.24F * hash(var16, 7));
         float var21 = 0.05F + 0.1F * hash(var16, 8);
         float var22 = var15 * var11;
         float var23 = var17 + var20 * var22 + (1.0F - var4) * (1.0F - var4) * 2.4F;
         float var24 = var18 * (1.0F + 0.08F * (float)Math.sin(var22 * 0.9F + var17));
         float var25 = var24 * (float)Math.cos(var23) + 0.035F * (float)Math.sin(var22 * 1.9F + hash(var16, 9) * (float) (Math.PI * 2));
         float var26 = var24 * (float)Math.sin(var23) + 0.035F * (float)Math.cos(var22 * 1.6F + hash(var16, 10) * (float) (Math.PI * 2));
         float var27 = var19 + var21 * var22 + 0.03F * (float)Math.sin(var22 * 2.3F + hash(var16, 11) * (float) (Math.PI * 2));
         var1.feet(0.04F + 0.26F * hash(var10, 12), this.feet);
         float var28 = smoothstep(0.0F, 0.2F, var15) * (1.0F - smoothstep(0.58F, 1.0F, var15));
         double var29 = var2.phase;
         float var31 = 0.66F + 0.34F * (0.5F + 0.5F * (float)Math.sin(var29 * (1.7 + 2.6 * hash(var10, 13)) + hash(var10, 14) * (float) (Math.PI * 2)));
         float var32 = (float)Math.pow(Math.max(0.0, Math.sin(var29 * (0.42 + 0.3 * hash(var10, 15)) + hash(var10, 16) * (float) (Math.PI * 2))), 28.0);
         float var33 = var28 * var6 * (var31 + 0.55F * var32);
         if (!(var33 < 0.004F)) {
            float var34 = (0.75F + 0.6F * hash(var10, 17)) * var2.size * var2.bold;
            float var35 = hash(var10, 18);
            int var36 = this.color(var2, var35 < 0.78F ? var35 * 0.7F : 0.82F + 0.18F * hash(var10, 19));
            this.mote(
               this.feet[0] + var25,
               this.feet[1] + var27,
               this.feet[2] + var26,
               0.027F * var34,
               0.21F * var34 * (1.0F + 0.35F * var32),
               0.7F * var32,
               0.2F,
               var33,
               0.16F + 0.5F * var32,
               var36,
               var3
            );
            var9++;
         }
      }

      return var9;
   }

   private int spiral(l.z var1, l.d var2, l.g var3) {
      float var4 = smooth(var2.presence);
      float var5 = spread(var4) * (1.0F + 0.16F * var2.pulse);
      float var6 = (float)Math.pow(var4, 1.2) * (1.0F + 0.45F * var2.pulse);
      float var7 = var1.height();
      float var8 = var1.width() * var2.size;
      float var9 = Math.max(var2.speed, 0.05F);
      float var10 = (1.0F - var4) * (1.0F - var4) * 2.6F;
      int var11 = 0;

      for (int var12 = 0; var12 < 3; var12++) {
         double var13 = var2.phase / 2.6F + var12 / 3.0;
         int var15 = (int)Math.floor(var13);
         float var16 = (float)(var13 - var15);
         float var17 = var15 * 2.3999631F + var12 * (float) (Math.PI * 2) / 3.0F + var10;
         float var18 = Math.min(0.46F, var16);
         int var19 = Math.max(2, Math.round(28.0F * var18 / 0.46F));

         for (int var20 = 0; var20 <= var19; var20++) {
            float var21 = var16 - var18 * var20 / var19;
            var1.feet((var16 - var21) * 2.6F / var9 * 0.55F, this.feet);
            float var22 = var17 + 10.681416F * var21;
            float var23 = 0.64F * (1.0F - 0.32F * var21) * var8 * var5;
            this.tx[var20] = this.feet[0] + var23 * (float)Math.cos(var22);
            this.ty[var20] = this.feet[1] + var7 * (-0.04F + 1.16F * var21);
            this.tz[var20] = this.feet[2] + var23 * (float)Math.sin(var22);
         }

         float var34 = smoothstep(0.0F, 0.12F, var16) * (1.0F - smoothstep(0.7F, 1.0F, var16)) * var6;
         if (!(var34 < 0.004F)) {
            for (int var35 = 0; var35 < var19; var35++) {
               float var36 = var18 * var35 / var19 / 0.46F;
               float var37 = var18 * (var35 + 1) / var19 / 0.46F;
               float var24 = var16 - var18 * var35 / var19;
               float var25 = var16 - var18 * (var35 + 1) / var19;
               float var26 = tailStrength(var36) * var34;
               float var27 = tailStrength(var37) * var34;
               float var28 = 0.04F * var2.size * (float)Math.pow(1.0F - var36, 1.2F) * (1.0F - 0.3F * var24);
               float var29 = 0.04F * var2.size * (float)Math.pow(1.0F - var37, 1.2F) * (1.0F - 0.3F * var25);
               float var30 = 0.32F * var2.size * (0.3F + 0.7F * (1.0F - var36));
               float var31 = 0.32F * var2.size * (0.3F + 0.7F * (1.0F - var37));
               int var32 = this.color(var2, 0.08F + 0.75F * var24 + 0.12F * var12);
               int var33 = this.color(var2, 0.08F + 0.75F * var25 + 0.12F * var12);
               this.line(
                  this.tx[var35],
                  this.ty[var35],
                  this.tz[var35],
                  this.tx[var35 + 1],
                  this.ty[var35 + 1],
                  this.tz[var35 + 1],
                  var28,
                  var29,
                  var30,
                  var31,
                  var26,
                  var27,
                  0.32F * (1.0F - var36),
                  0.32F * (1.0F - var37),
                  var32,
                  var33,
                  var3
               );
               var11++;
            }

            this.mote(
               this.tx[0],
               this.ty[0],
               this.tz[0],
               0.058F * var2.size * var2.bold * (1.0F - 0.25F * var16),
               0.46F * var2.size * var2.bold,
               0.32F,
               0.32F,
               var34,
               0.38F + 0.3F * var2.pulse,
               this.color(var2, 0.08F + 0.75F * var16 + 0.12F * var12),
               var3
            );
            var11++;
         }
      }

      return var11;
   }

   private int constellation(l.z var1, l.d var2, l.g var3) {
      float var4 = smooth(var2.presence);
      float var5 = spread(var4) * (1.0F + 0.12F * var2.pulse);
      float var6 = (float)Math.pow(var4, 1.2) * (1.0F + 0.5F * var2.pulse);
      float var7 = var1.height();
      float var8 = var1.width() * var2.size;
      double var9 = 0.28F * var2.phase + (1.0F - var4) * (1.0F - var4) * 2.2F;
      int var11 = 0;

      for (int var12 = 0; var12 < STARS.length; var12++) {
         float[] var13 = STARS[var12];
         float var14 = var13[1];
         var1.feet(0.05F + 0.12F * var14, this.feet);
         double var15 = Math.toRadians(var13[0]) + var9;
         float var17 = 0.86F * var13[2] * var8 * var5;
         float var18 = 0.035F * (float)Math.sin(var2.phase * 0.9 + var12 * 1.7);
         this.starX[var12] = this.feet[0] + var17 * (float)Math.cos(var15);
         this.starY[var12] = this.feet[1] + var7 * var14 + var18;
         this.starZ[var12] = this.feet[2] + var17 * (float)Math.sin(var15);
         float var19 = 0.72F + 0.28F * (float)Math.sin(var2.phase * (1.2 + 1.6 * hash(var12, 31)) + var12 * 2.1);
         float var20 = smoothstep(0.08F * (var12 % 5), 0.6F + 0.08F * (var12 % 5), var4);
         this.starShine[var12] = var20 * var6;
         this.starColor[var12] = this.color(var2, 0.05F + 0.35F * hash(var12, 32) + (var13[3] > 1.2F ? 0.5F : 0.0F));
         float var21 = this.starShine[var12] * var19;
         if (!(var21 < 0.004F)) {
            float var22 = var13[3] * var2.size * var2.bold;
            this.mote(
               this.starX[var12],
               this.starY[var12],
               this.starZ[var12],
               0.033F * var22,
               0.3F * var22,
               var13[3] >= 0.85F ? 0.95F : 0.6F,
               (hash(var12, 33) - 0.5F) * 0.5F,
               var21,
               0.5F + 0.25F * var2.pulse,
               this.starColor[var12],
               var3
            );
            var11++;
         }
      }

      for (int var24 = 0; var24 < LINES.length; var24++) {
         int var25 = LINES[var24][0];
         int var26 = LINES[var24][1];
         float var27 = this.starX[var26] - this.starX[var25];
         float var16 = this.starY[var26] - this.starY[var25];
         float var28 = this.starZ[var26] - this.starZ[var25];
         float var29 = (float)Math.sqrt(var27 * var27 + var16 * var16 + var28 * var28);
         float var30 = 0.075F * var2.size;
         if (!(var29 < var30 * 2.0F + 0.02F)) {
            float var31 = smoothstep(0.35F + 0.05F * var24, 0.95F, var4);
            float var32 = var30 / var29;
            float var33 = var32 + (1.0F - 2.0F * var32) * var31;
            float var23 = 0.75F * Math.min(this.starShine[var25], this.starShine[var26]) * (0.85F + 0.15F * (float)Math.sin(var2.phase * 0.7 + var24));
            if (!(var31 <= 0.0F) && !(var23 < 0.004F)) {
               this.line(
                  this.starX[var25] + var27 * var32,
                  this.starY[var25] + var16 * var32,
                  this.starZ[var25] + var28 * var32,
                  this.starX[var25] + var27 * var33,
                  this.starY[var25] + var16 * var33,
                  this.starZ[var25] + var28 * var33,
                  0.0105F * var2.size * var2.bold,
                  0.0105F * var2.size * var2.bold,
                  0.13F * var2.size,
                  0.13F * var2.size,
                  var23,
                  var23,
                  0.22F,
                  0.22F,
                  this.starColor[var25],
                  this.starColor[var26],
                  var3
               );
               var11++;
            }
         }
      }

      return var11;
   }

   private static float spread(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F + 1.5F * var1 * var1;
   }

   private int color(l.d var1, float var2) {
      var2 %= 2.0F;
      if (var2 < 0.0F) {
         var2 += 2.0F;
      }

      if (var2 > 1.0F) {
         var2 = 2.0F - var2;
      }

      int[] var3 = var1.palette;
      int var4 = mix(var3[0], var3[1], smoothstep(0.0F, 0.55F, var2));
      return mix(var4, var3[2], smoothstep(0.5F, 1.0F, var2));
   }

   private void line(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15,
      int var16,
      l.g var17
   ) {
      float[] var18 = this.v;
      var18[0] = var1;
      var18[1] = var2;
      var18[2] = var3;
      var18[3] = 0.0F;
      var18[4] = var4;
      var18[5] = var5;
      var18[6] = var6;
      var18[7] = 0.0F;
      var18[8] = var7;
      var18[9] = var8;
      var18[10] = Math.max(var9, var7);
      var18[11] = Math.max(var10, var8);
      var18[12] = var11;
      var18[13] = var12;
      var18[14] = var13;
      var18[15] = var14;

      for (int var19 = 0; var19 < 4; var19++) {
         var17.vertex(var18, var15, var16);
      }
   }

   private void mote(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, l.g var11) {
      float[] var12 = this.v;
      var12[0] = var1;
      var12[1] = var2;
      var12[2] = var3;
      var12[3] = 1.0F;
      var12[4] = var4;
      var12[5] = Math.max(var5, var4);
      var12[6] = var6;
      var12[7] = var7;
      var12[8] = 0.0F;
      var12[9] = 0.0F;
      var12[10] = 0.0F;
      var12[11] = 0.0F;
      var12[12] = var8;
      var12[13] = var9;
      var12[14] = 0.0F;
      var12[15] = 0.0F;

      for (int var13 = 0; var13 < 4; var13++) {
         var11.vertex(var12, var10, var10);
      }
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var4 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var5 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var3 << 16 | var4 << 8 | var5;
   }

   static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float smoothstep(float var0, float var1, float var2) {
      return smooth((var2 - var0) / (var1 - var0));
   }

   private static float hash(int var0, int var1) {
      int var2 = var0 * -1640531535 + var1 * -2048144777 + 374761393;
      var2 ^= var2 >>> 15;
      var2 *= 739982445;
      var2 ^= var2 >>> 12;
      var2 *= 695872825;
      var2 ^= var2 >>> 15;
      return (var2 >>> 8) / 1.6777216E7F;
   }

   static final class d {
      dev.uwuclient.oi.z style = dev.uwuclient.oi.z.ORBIT;
      float size = 1.0F;
      float speed = 1.0F;
      double phase;
      float presence = 1.0F;
      float pulse;
      final int[] palette = new int[3];
      float bold = 1.0F;
      float haze = 1.0F;
   }

   interface g {
      void vertex(float[] var1, int var2, int var3);
   }

   interface z {
      void feet(float var1, float[] var2);

      float height();

      float width();
   }
}
