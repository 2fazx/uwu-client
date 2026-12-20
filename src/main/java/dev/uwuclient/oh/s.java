package dev.uwuclient.oh;

import java.util.SplittableRandom;

final class s {
   static final int GLINT = 0;
   static final int PETAL = 1;
   static final int LEAF = 2;
   static final int FIREFLY = 3;
   static final int SNOW = 4;
   private static final int MAX = 1500;
   private static final float[][] CORNERS = new float[][]{{-1.0F, 1.0F}, {-1.0F, -1.0F}, {1.0F, -1.0F}, {1.0F, 1.0F}};
   private static final int SNOWFLAKES = 640;
   private final float[] x = new float[1500];
   private final float[] y = new float[1500];
   private final float[] z = new float[1500];
   private final float[] vx = new float[1500];
   private final float[] vy = new float[1500];
   private final float[] vz = new float[1500];
   private final float[] age = new float[1500];
   private final float[] life = new float[1500];
   private final float[] size = new float[1500];
   private final float[] turn = new float[1500];
   private final float[] spin = new float[1500];
   private final float[] phase = new float[1500];
   private final int[] kind = new int[1500];
   private final int[] sprite = new int[1500];
   private final int[] tint = new int[1500];
   private int count;
   private final SplittableRandom random = new SplittableRandom(24301L);
   private float petalDebt;
   private float leafDebt;
   private float snowGlow;

   int count() {
      return this.count;
   }

   void clear() {
      this.count = 0;
   }

   private int spawn(int var1, float var2, float var3, float var4, float var5, float var6) {
      if (this.count >= 1500) {
         return -1;
      } else {
         int var7 = this.count++;
         this.kind[var7] = var1;
         this.x[var7] = var2;
         this.y[var7] = var3;
         this.z[var7] = var4;
         this.vx[var7] = 0.0F;
         this.vy[var7] = 0.0F;
         this.vz[var7] = 0.0F;
         this.age[var7] = 0.0F;
         this.life[var7] = var5;
         this.size[var7] = var6;
         this.turn[var7] = this.random.nextFloat() * (float) (Math.PI * 2);
         this.spin[var7] = (this.random.nextFloat() - 0.5F) * 2.4F;
         this.phase[var7] = this.random.nextFloat() * (float) (Math.PI * 2);
         this.sprite[var7] = this.random.nextInt(12);
         this.tint[var7] = 16777215;
         return var7;
      }
   }

   void boneMeal(float var1, float var2, float var3, int var4, float var5) {
      for (int var6 = 0; var6 < var4; var6++) {
         int var7 = this.spawn(
            0,
            var1 + (this.random.nextFloat() - 0.5F) * var5,
            var2 + this.random.nextFloat() * var5 * 0.8F,
            var3 + (this.random.nextFloat() - 0.5F) * var5,
            0.7F + this.random.nextFloat() * 0.6F,
            0.09F + this.random.nextFloat() * 0.06F
         );
         if (var7 >= 0) {
            this.vy[var7] = 0.25F + this.random.nextFloat() * 0.35F;
            this.vx[var7] = (this.random.nextFloat() - 0.5F) * 0.2F;
            this.vz[var7] = (this.random.nextFloat() - 0.5F) * 0.2F;
         }
      }
   }

   void scatter(u.c var1, int var2, int var3) {
      for (int var4 = 0; var4 < var2; var4++) {
         this.fall(var1, var3, 1.4F);
      }
   }

   private void fall(u.c var1, int var2, float var3) {
      float var4 = var1.crownRadius;
      float var5 = var1.crownX + (this.random.nextFloat() - 0.5F) * var4 * 2.0F;
      float var6 = var1.crownZ + (this.random.nextFloat() - 0.5F) * var4 * 2.0F;
      float var7 = var1.crownY - 0.5F - this.random.nextFloat() * 1.2F;
      boolean var8 = var1.cherry();
      int var9 = this.spawn(var8 ? 1 : 2, var5, var7, var6, 6.0F + this.random.nextFloat() * 4.0F, var8 ? 0.085F : 0.1F);
      if (var9 >= 0) {
         this.vy[var9] = -0.35F - this.random.nextFloat() * 0.25F;
         this.vx[var9] = (this.random.nextFloat() - 0.5F) * var3;
         this.vz[var9] = (this.random.nextFloat() - 0.5F) * var3;
         this.tint[var9] = var8 ? 16777215 : var2;
      }
   }

   void update(float var1, v var2, u var3, float var4, float var5, float var6) {
      this.update(var1, var2, var3, var4, var5, var6, false, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   void update(float var1, v var2, u var3, float var4, float var5, float var6, boolean var7, float var8, float var9, float var10, float var11, float var12) {
      boolean var13 = var3 != null && var3.winter;
      this.snowGlow = 0.3F * var5;
      this.snow(var7 ? 640 : 0, var8, var9, var10, var11, var12, var6);
      if (!var13 && var3 != null && var4 > 0.95F && !var3.trees.isEmpty()) {
         this.petalDebt += var1 * 0.9F * var6;
         this.leafDebt += var1 * 0.35F * var6;
         int var14 = 0;

         while ((this.petalDebt >= 1.0F || this.leafDebt >= 1.0F) && var14++ < 8) {
            u.c var15 = var3.trees.get(this.random.nextInt(var3.trees.size()));
            boolean var16 = var15.cherry();
            if (!var16 || !(this.petalDebt >= 1.0F)) {
               if (var16 || !(this.leafDebt >= 1.0F) || !(var15.crownRadius > 0.0F)) {
                  this.petalDebt = Math.min(this.petalDebt, 1.5F);
                  this.leafDebt = Math.min(this.leafDebt, 1.5F);
                  break;
               }

               this.leafDebt--;
               this.fall(var15, b.wood(var15.species).equals("birch") ? 8431445 : (b.wood(var15.species).equals("spruce") ? 6396257 : 7842607), 0.4F);
            } else {
               this.petalDebt--;
               this.fall(var15, 16777215, 0.4F);
            }
         }
      }

      int var23 = 0;

      for (int var24 = 0; var24 < this.count; var24++) {
         if (this.kind[var24] == 3) {
            var23++;
         }
      }

      int var25 = var13 ? 0 : (int)(70.0F * var5);

      for (int var26 = var23; var26 < var25 && var26 < var23 + 3; var26++) {
         float var17 = this.random.nextFloat() * (float) (Math.PI * 2);
         float var18 = 5.0F + this.random.nextFloat() * 26.0F;
         float var19 = (float)Math.cos(var17) * var18;
         float var20 = (float)Math.sin(var17) * var18;
         int var21 = Math.max(var2.heightAt((int)Math.floor(var19), (int)Math.floor(var20)), 63);
         int var22 = this.spawn(3, var19, var21 + 1.2F + this.random.nextFloat() * 2.2F, var20, 7.0F + this.random.nextFloat() * 7.0F, 0.07F);
         if (var22 >= 0) {
            this.vx[var22] = (this.random.nextFloat() - 0.5F) * 0.3F;
            this.vz[var22] = (this.random.nextFloat() - 0.5F) * 0.3F;
         }
      }

      float var27 = 0.0F;

      for (int var28 = 0; var28 < this.count; var28++) {
         this.age[var28] = this.age[var28] + var1;
         float var30 = this.age[var28];
         switch (this.kind[var28]) {
            case 0:
               this.vy[var28] = this.vy[var28] * (float)Math.pow(0.4, var1);
               break;
            case 1:
            case 2:
               float var32 = (float)Math.sin(var30 * 1.9F + this.phase[var28]);
               this.vx[var28] = this.vx[var28] + (var32 * 0.6F + 0.25F * var6 - this.vx[var28]) * var1 * 1.5F;
               this.vz[var28] = this.vz[var28] + ((float)Math.cos(var30 * 1.4F + this.phase[var28]) * 0.5F - this.vz[var28]) * var1 * 1.5F;
               this.vy[var28] = this.vy[var28] + (-0.42F - this.vy[var28]) * var1 * 2.0F;
               this.turn[var28] = this.turn[var28] + this.spin[var28] * var1;
               int var34 = var2.heightAt((int)Math.floor(this.x[var28]), (int)Math.floor(this.z[var28]));
               float var36 = Math.max(var34 + 1.02F, 63.895F);
               if (this.y[var28] <= var36) {
                  this.y[var28] = var36;
                  this.vx[var28] = this.vy[var28] = this.vz[var28] = 0.0F;
                  this.life[var28] = Math.min(this.life[var28], var30 + 1.2F);
               }
               break;
            case 3:
               this.vx[var28] = this.vx[var28] + ((float)Math.sin(var30 * 0.7F + this.phase[var28]) * 0.35F - this.vx[var28]) * var1;
               this.vz[var28] = this.vz[var28] + ((float)Math.cos(var30 * 0.6F + this.phase[var28] * 1.7F) * 0.35F - this.vz[var28]) * var1;
               this.vy[var28] = (float)Math.sin(var30 * 0.9F + this.phase[var28]) * 0.12F;
               if (var5 < 0.2F) {
                  this.life[var28] = Math.min(this.life[var28], var30 + 1.0F);
               }
               break;
            case 4:
               float var31 = (float)Math.sin(var30 * 1.3F + this.phase[var28]);
               this.vx[var28] = this.vx[var28] + (var31 * 0.32F + 0.28F * var6 - this.vx[var28]) * var1 * 1.2F;
               this.vz[var28] = this.vz[var28] + ((float)Math.cos(var30 * 1.05F + this.phase[var28] * 1.7F) * 0.28F - this.vz[var28]) * var1 * 1.2F;
               int var33 = var2.heightAt((int)Math.floor(this.x[var28]), (int)Math.floor(this.z[var28]));
               float var35 = Math.max(var33 + 1.01F, 63.885F);
               if (this.y[var28] <= var35) {
                  this.y[var28] = var35;
                  this.vx[var28] = this.vy[var28] = this.vz[var28] = 0.0F;
                  this.life[var28] = Math.min(this.life[var28], var30 + 0.9F);
               }
         }

         this.x[var28] = this.x[var28] + this.vx[var28] * var1;
         this.y[var28] = this.y[var28] + this.vy[var28] * var1;
         this.z[var28] = this.z[var28] + this.vz[var28] * var1;
      }

      int var29 = 0;

      while (var29 < this.count) {
         if (this.age[var29] >= this.life[var29]) {
            this.remove(var29);
         } else {
            var29++;
         }
      }
   }

   private void remove(int var1) {
      int var2 = --this.count;
      if (var1 != var2) {
         this.x[var1] = this.x[var2];
         this.y[var1] = this.y[var2];
         this.z[var1] = this.z[var2];
         this.vx[var1] = this.vx[var2];
         this.vy[var1] = this.vy[var2];
         this.vz[var1] = this.vz[var2];
         this.age[var1] = this.age[var2];
         this.life[var1] = this.life[var2];
         this.size[var1] = this.size[var2];
         this.turn[var1] = this.turn[var2];
         this.spin[var1] = this.spin[var2];
         this.phase[var1] = this.phase[var2];
         this.kind[var1] = this.kind[var2];
         this.sprite[var1] = this.sprite[var2];
         this.tint[var1] = this.tint[var2];
      }
   }

   private void snow(int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = (float)Math.atan2(var6, var5);
      int var9 = 0;

      for (int var10 = 0; var10 < this.count; var10++) {
         if (this.kind[var10] == 4) {
            var9++;
         }
      }

      boolean var18 = var9 < var1 / 3;

      for (int var11 = var9; var11 < var1 && (var18 || var11 < var9 + 14); var11++) {
         float var12 = var8 + (this.random.nextFloat() - 0.5F) * 2.6F;
         float var13 = 1.2F + (float)Math.sqrt(this.random.nextFloat()) * 40.0F;
         float var14 = var2 + (float)Math.cos(var12) * var13;
         float var15 = var4 + (float)Math.sin(var12) * var13;
         float var16 = var18 ? var3 - 7.0F + this.random.nextFloat() * 22.0F : var3 + 9.0F + this.random.nextFloat() * 7.0F;
         int var17 = this.spawn(4, var14, var16, var15, 40.0F, 0.03F + this.random.nextFloat() * 0.04F);
         if (var17 < 0) {
            break;
         }

         this.vy[var17] = -(0.7F + this.random.nextFloat() * 0.55F);
         this.vx[var17] = 0.28F * var7;
      }

      if (var1 == 0 && var9 > 0) {
         for (int var19 = 0; var19 < this.count; var19++) {
            if (this.kind[var19] == 4) {
               this.life[var19] = Math.min(this.life[var19], this.age[var19] + 0.6F);
            }
         }
      }
   }

   void lights(i var1, e var2, u var3, float var4, float var5, float var6, boolean var7) {
      float[] var8 = var2.particle("flash");
      float var9 = 0.4F + 0.6F * var6;

      for (u.w var11 : var3.lights) {
         float var12 = (var4 - var11.birth()) / 0.16F;
         if (!(var12 <= 0.0F)) {
            var12 = Math.min(1.0F, var12);
            float var13 = 0.6F + 0.4F * (0.5F + 0.5F * (float)Math.sin(var5 * (var7 ? 1.1F : 2.1F) - var11.along() * 5.2F));
            float var14 = var12 * var13;
            quad(var1, var8, var11.x(), var11.y(), var11.z(), var11.rgb(), var12 * (1.0F - var6) * 0.95F, 0.1F, false, 0.0F);
            quad(var1, var8, var11.x(), var11.y(), var11.z(), var11.rgb(), var14 * 0.75F * var9, 0.24F + 0.12F * var6, true, 0.0F);
            quad(var1, var8, var11.x(), var11.y(), var11.z(), whiter(var11.rgb()), var14, 0.075F, true, 0.0F);
         }
      }

      if (var3.starBirth >= 0.0F && var4 > var3.starBirth) {
         float var18 = Math.min(1.0F, (var4 - var3.starBirth) / 0.5F);
         float var19 = 1.0F + 0.6F * Math.max(0.0F, 1.0F - (var4 - var3.starBirth) / 0.6F);
         float var21 = 0.9F + 0.1F * (float)Math.sin(var5 * 1.6F);
         float var22 = var5 * (var7 ? 0.1F : 0.22F);
         float var23 = var3.starX;
         float var15 = var3.starY;
         float var16 = var3.starZ;
         float[] var17 = var2.particle("glow");
         quad(var1, var8, var23, var15, var16, 16762976, var18 * (0.12F + 0.73F * var6) * var21, 1.35F * var19, true, 0.0F);
         quad(var1, var17, var23, var15, var16, 16761402, var18 * (1.0F - var6) * 0.95F, 0.62F * var19, false, var22);
         quad(var1, var17, var23, var15, var16, 16766842, var18 * var21 * (0.35F + 0.65F * var6), 0.62F * var19, true, var22);
         quad(var1, var8, var23, var15, var16, 16774360, var18, 0.16F * var19, true, 0.0F);
      }
   }

   private static int whiter(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      var1 = (int)(var1 + (255 - var1) * 0.45F);
      var2 = (int)(var2 + (255 - var2) * 0.45F);
      var3 = (int)(var3 + (255 - var3) * 0.45F);
      return var1 << 16 | var2 << 8 | var3;
   }

   private static void quad(i var0, float[] var1, float var2, float var3, float var4, int var5, float var6, float var7, boolean var8, float var9) {
      int var10 = Math.round(Math.max(0.0F, Math.min(1.0F, var6)) * 255.0F);
      if (var10 > 2) {
         float[][] var11 = new float[][]{{var1[0], var1[1]}, {var1[0], var1[3]}, {var1[2], var1[3]}, {var1[2], var1[1]}};

         for (int var12 = 0; var12 < 4; var12++) {
            var0.vertex(var2, var3, var4, var11[var12][0], var11[var12][1], var5, var10, CORNERS[var12][0], CORNERS[var12][1], var8 ? -var7 : var7, var9);
         }
      }
   }

   void write(i var1, e var2, float var3) {
      float[][] var4 = CORNERS;

      for (int var5 = 0; var5 < this.count; var5++) {
         float var6 = this.age[var5];
         float var7 = this.life[var5];
         float var8 = Math.min(1.0F, var6 / 0.25F) * Math.min(1.0F, (var7 - var6) / 0.8F);
         float var10 = this.size[var5];
         int var11 = this.tint[var5];
         float[] var9;
         switch (this.kind[var5]) {
            case 0:
               var9 = var2.particle("glint");
               var8 = Math.min(1.0F, var6 / 0.1F) * Math.min(1.0F, (var7 - var6) / 0.4F);
               break;
            case 1:
               var9 = var2.particle("cherry_" + this.sprite[var5]);
               break;
            case 2:
               var9 = var2.particle("leaf_" + this.sprite[var5]);
               break;
            case 3:
            default:
               var9 = var2.particle("firefly");
               float var12 = 0.5F + 0.5F * (float)Math.sin(var3 * (1.1F + this.phase[var5] * 0.3F) + this.phase[var5] * 3.0F);
               var8 *= 0.25F + 0.75F * var12 * var12;
               var10 = -var10;
               break;
            case 4:
               var9 = var2.particle("flash");
               var8 *= 0.92F;
         }

         int var16 = Math.round(Math.max(0.0F, Math.min(1.0F, var8)) * 255.0F);
         if (var16 > 2) {
            float[][] var13 = new float[][]{{var9[0], var9[1]}, {var9[0], var9[3]}, {var9[2], var9[3]}, {var9[2], var9[1]}};

            for (int var14 = 0; var14 < 4; var14++) {
               var1.vertex(
                  this.x[var5],
                  this.y[var5],
                  this.z[var5],
                  var13[var14][0],
                  var13[var14][1],
                  var11,
                  var16,
                  var4[var14][0],
                  var4[var14][1],
                  var10,
                  this.turn[var5]
               );
            }

            int var17 = this.kind[var5] == 4 ? Math.round(var16 * this.snowGlow) : 0;
            if (var17 > 2) {
               for (int var15 = 0; var15 < 4; var15++) {
                  var1.vertex(
                     this.x[var5],
                     this.y[var5],
                     this.z[var5],
                     var13[var15][0],
                     var13[var15][1],
                     var11,
                     var17,
                     var4[var15][0],
                     var4[var15][1],
                     -var10 * 1.2F,
                     0.0F
                  );
               }
            }
         }
      }
   }
}
