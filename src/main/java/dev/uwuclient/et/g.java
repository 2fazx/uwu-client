package dev.uwuclient.et;

import net.minecraft.class_1944;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2902.class_2903;

final class g {
   static final int CAPACITY = 2400;
   static final byte WAITING = 0;
   static final byte FLYING = 1;
   static final byte RESTING = 2;
   static final byte FLOATING = 3;
   private static final float TAU = (float) (Math.PI * 2);
   private static final float SPAWN_CLEARANCE = 2.6F;
   private static final float WAKE = 1.8F;
   private static final float MAX_IMPULSE = 3.0F;
   private static final float CURIOUS = 0.08F;
   private static final float CURIOUS_REACH = 12.0F;
   private static final float FLOW_STEP = 0.05F;
   final double[] x = new double[2400];
   final double[] y = new double[2400];
   final double[] z = new double[2400];
   final float[] vx = new float[2400];
   final float[] vy = new float[2400];
   final float[] vz = new float[2400];
   final byte[] state = new byte[2400];
   final byte[] style = new byte[2400];
   private final boolean[] retiring = new boolean[2400];
   private final boolean[] fresh = new boolean[2400];
   final float[] age = new float[2400];
   final float[] life = new float[2400];
   final float[] rest = new float[2400];
   final float[] restTotal = new float[2400];
   private final float[] wait = new float[2400];
   private final float[] fade = new float[2400];
   private final float[] shown = new float[2400];
   final float[] visibility = new float[2400];
   final float[] size = new float[2400];
   final float[] hue = new float[2400];
   final float[] seed = new float[2400];
   final float[] shy = new float[2400];
   final float[] phase = new float[2400];
   final float[] rate = new float[2400];
   final float[] turn = new float[2400];
   final float[] spin = new float[2400];
   final float[] skyLight = new float[2400];
   final float[] blockLight = new float[2400];
   final float[] qx = new float[2400];
   final float[] qy = new float[2400];
   final float[] qz = new float[2400];
   final float[] qw = new float[2400];
   private final float[] wx = new float[2400];
   private final float[] wy = new float[2400];
   private final float[] wz = new float[2400];
   private final long[] cell = new long[2400];
   private final float[] solidLo = new float[2400];
   private final float[] solidHi = new float[2400];
   private final boolean[] liquid = new boolean[2400];
   private final float[] airX = new float[2400];
   private final float[] airY = new float[2400];
   private final float[] airZ = new float[2400];
   private final float[] airAge = new float[2400];
   int count;
   private long random = -7046029254386353131L;
   private final class_2339 pos = new class_2339();
   private float wantX;
   private float wantY;
   private float wantZ;

   void clear() {
      this.count = 0;
   }

   void scatter() {
      for (int var1 = 0; var1 < this.count; var1++) {
         if (!this.retiring[var1]) {
            this.state[var1] = 0;
            this.wait[var1] = 0.0F;
            this.fresh[var1] = true;
         }
      }
   }

   void populate(b var1, int var2) {
      byte var3 = (byte)var1.index();
      int var4 = 0;

      for (int var5 = 0; var5 < this.count; var5++) {
         if (!this.retiring[var5] && this.style[var5] != var3) {
            this.retiring[var5] = true;
         }

         if (!this.retiring[var5]) {
            var4++;
         }
      }

      var2 = Math.min(var2, 2400);

      for (int var7 = this.count - 1; var7 >= 0 && var4 > var2; var7--) {
         if (!this.retiring[var7]) {
            this.retiring[var7] = true;
            var4--;
         }
      }

      while (var4 < var2 && this.count < 2400) {
         int var8 = this.count++;
         this.style[var8] = var3;
         this.state[var8] = 0;
         this.retiring[var8] = false;
         this.fresh[var8] = true;
         this.wait[var8] = 0.0F;
         this.fade[var8] = 0.0F;
         var4++;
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
         this.state[var1] = this.state[var2];
         this.style[var1] = this.style[var2];
         this.retiring[var1] = this.retiring[var2];
         this.fresh[var1] = this.fresh[var2];
         this.age[var1] = this.age[var2];
         this.life[var1] = this.life[var2];
         this.rest[var1] = this.rest[var2];
         this.restTotal[var1] = this.restTotal[var2];
         this.wait[var1] = this.wait[var2];
         this.fade[var1] = this.fade[var2];
         this.shown[var1] = this.shown[var2];
         this.visibility[var1] = this.visibility[var2];
         this.size[var1] = this.size[var2];
         this.hue[var1] = this.hue[var2];
         this.seed[var1] = this.seed[var2];
         this.shy[var1] = this.shy[var2];
         this.phase[var1] = this.phase[var2];
         this.rate[var1] = this.rate[var2];
         this.turn[var1] = this.turn[var2];
         this.spin[var1] = this.spin[var2];
         this.skyLight[var1] = this.skyLight[var2];
         this.blockLight[var1] = this.blockLight[var2];
         this.qx[var1] = this.qx[var2];
         this.qy[var1] = this.qy[var2];
         this.qz[var1] = this.qz[var2];
         this.qw[var1] = this.qw[var2];
         this.wx[var1] = this.wx[var2];
         this.wy[var1] = this.wy[var2];
         this.wz[var1] = this.wz[var2];
         this.cell[var1] = this.cell[var2];
         this.solidLo[var1] = this.solidLo[var2];
         this.solidHi[var1] = this.solidHi[var2];
         this.liquid[var1] = this.liquid[var2];
         this.airX[var1] = this.airX[var2];
         this.airY[var1] = this.airY[var2];
         this.airZ[var1] = this.airZ[var2];
         this.airAge[var1] = this.airAge[var2];
      }
   }

   void update(g.i var1, float var2) {
      float var3 = (float)Math.exp(-var2 * 1.6);
      float var4 = var2 / 0.7F;
      float var5 = var2 / 0.8F;
      float var6 = 1.0F - (float)Math.exp(-var2 * 2.5);
      float var7 = 1.0F - (float)Math.exp(-var2 * 9.0);

      for (int var8 = this.count - 1; var8 >= 0; var8--) {
         if (this.retiring[var8]) {
            this.fade[var8] = this.fade[var8] - var5;
            if (this.fade[var8] <= 0.0F || this.state[var8] == 0) {
               this.remove(var8);
               continue;
            }
         } else if (this.fade[var8] < 1.0F) {
            this.fade[var8] = Math.min(1.0F, this.fade[var8] + var4);
         }

         b var9 = b.ALL.get(this.style[var8]);
         switch (this.state[var8]) {
            case 0:
               this.visibility[var8] = 0.0F;
               this.wait[var8] = this.wait[var8] - var2;
               if (this.wait[var8] <= 0.0F && !this.spawn(var8, var9, var1)) {
                  this.wait[var8] = 0.4F + this.random();
               }
               continue;
            case 1:
               this.fly(var8, var9, var1, var2, var3);
               break;
            case 2:
            case 3:
               this.settle(var8, var9, var1, var2, var7);
         }

         if (this.state[var8] == 0) {
            this.visibility[var8] = 0.0F;
         } else if (!this.contain(var8, var1)) {
            this.visibility[var8] = 0.0F;
         } else {
            this.visibility[var8] = this.measure(var8, var9, var1, var6);
         }
      }
   }

   private void fly(int var1, b var2, g.i var3, float var4, float var5) {
      this.age[var1] = this.age[var1] + var4;
      if (this.age[var1] >= this.life[var1]) {
         this.die(var1);
      } else {
         float var6 = var3.time;
         float var7 = var3.speed;
         this.airAge[var1] = this.airAge[var1] - var4;
         if (this.airAge[var1] <= 0.0F) {
            this.airAge[var1] = 0.05F;
            float var8 = this.phase[var1];
            float var9 = this.rate[var1];
            double var10 = this.x[var1];
            double var12 = this.y[var1];
            double var14 = this.z[var1];
            float var16 = 0.5F * class_3532.method_15374(var14 * 0.23 + var6 * 0.05)
               + 0.5F * class_3532.method_15362(var12 * 0.23 - var6 * 0.043)
               + 0.22F * class_3532.method_15374(var14 * 0.57 - var6 * 0.091)
               + 0.22F * class_3532.method_15362(var12 * 0.57 + var6 * 0.077);
            float var17 = 0.5F * class_3532.method_15374(var10 * 0.23 + var6 * 0.061)
               + 0.5F * class_3532.method_15362(var14 * 0.23 + var6 * 0.037)
               + 0.22F * class_3532.method_15374(var10 * 0.57 + var6 * 0.083)
               + 0.22F * class_3532.method_15362(var14 * 0.57 - var6 * 0.069);
            float var18 = 0.5F * class_3532.method_15374(var12 * 0.23 - var6 * 0.047)
               + 0.5F * class_3532.method_15362(var10 * 0.23 + var6 * 0.055)
               + 0.22F * class_3532.method_15374(var12 * 0.57 + var6 * 0.073)
               + 0.22F * class_3532.method_15362(var10 * 0.57 - var6 * 0.087);
            float var19 = var2.wander * (0.6F + 0.8F * this.seed[var1]);
            this.airX[var1] = var16 * var2.wind + var19 * class_3532.method_15374(var8 + var6 * var9 * 0.7F);
            this.airY[var1] = var17 * var2.wind * (var2.falls ? 0.35F : 0.6F) + var19 * 0.5F * class_3532.method_15374(var8 * 0.7F + var6 * var9 * 0.9F);
            this.airZ[var1] = var18 * var2.wind + var19 * class_3532.method_15362(var8 * 1.3F + var6 * var9 * 0.6F);
         }

         float var20 = this.airX[var1] + var3.breezeX * var2.breeze;
         float var21 = this.airY[var1];
         float var23 = this.airZ[var1] + var3.breezeZ * var2.breeze;
         if (var2.rise >= 0.0F) {
            var21 += var2.rise * (0.6F + 0.8F * this.seed[var1]);
         } else {
            float var11 = -var2.rise * (0.75F + 0.5F * this.seed[var1]) * (1.0F + var3.rain * 0.6F);
            if (var2.shape == 2) {
               float var26 = 2.0F * (this.qx[var1] * this.qz[var1] + this.qw[var1] * this.qy[var1]);
               float var13 = 1.0F - 2.0F * (this.qx[var1] * this.qx[var1] + this.qy[var1] * this.qy[var1]);
               float var29 = 2.0F * (this.qy[var1] * this.qz[var1] - this.qw[var1] * this.qx[var1]);
               var11 *= 1.2F - 0.45F * Math.abs(var13);
               float var15 = Math.signum(var13) * 0.35F * var11;
               var20 += var26 * var15;
               var23 += var29 * var15;
               this.tumble(var1, var4 * var7);
            }

            var21 -= var11;
         }

         if (var2.shape == 1 || var2.shape == 3) {
            this.turn[var1] = (this.turn[var1] + this.spin[var1] * var4 * var7) % (float) (Math.PI * 2);
         }

         if (!var2.falls && var3.gather > 0.0F && this.shy[var1] < 0.08F) {
            float var24 = this.gather(var1, var3);
            if (var24 > 0.0F) {
               var20 += (this.wantX - var20) * var24;
               var21 += (this.wantY - var21) * var24;
               var23 += (this.wantZ - var23) * var24;
               this.age[var1] = this.age[var1] - var4 * var24;
            }
         }

         if (var3.react) {
            this.wake(var1, var3, var4);
         }

         float var25 = this.vx[var1] = this.vx[var1] * var5;
         float var27 = this.vy[var1] = this.vy[var1] * var5;
         float var28 = this.vz[var1] = this.vz[var1] * var5;
         float var30 = (var20 * var7 + var25) * var4;
         float var31 = (var21 * var7 + var27) * var4;
         float var32 = (var23 * var7 + var28) * var4;
         this.x[var1] = this.x[var1] + var30;
         this.y[var1] = this.y[var1] + var31;
         this.z[var1] = this.z[var1] + var32;
         this.collide(var1, var2, var3.level, var30, var31, var32);
      }
   }

   private float gather(int var1, g.i var2) {
      double var3 = this.x[var1] - var2.homeX;
      double var5 = this.z[var1] - var2.homeZ;
      if (var3 * var3 + var5 * var5 > 144.0) {
         return 0.0F;
      } else {
         float var7 = this.seed[var1];
         float var8 = this.phase[var1];
         float var9 = var2.time;
         float var10 = var7 < 0.5F ? -0.22F : 0.22F;
         float var11 = var8 + var9 * var10;
         float var12 = 2.3F + 1.1F * var7;
         float var13 = class_3532.method_15362(var11);
         float var14 = class_3532.method_15374(var11);
         double var15 = var2.homeX + var12 * var13 - this.x[var1];
         double var17 = var2.homeY + 1.0 + 0.9 * var7 + 0.25 * class_3532.method_15374(var9 * 0.7F + var8) - this.y[var1];
         double var19 = var2.homeZ + var12 * var14 - this.z[var1];
         float var21 = -var12 * var10 * var14 + (float)var15 * 0.5F;
         float var22 = (float)var17 * 0.5F;
         float var23 = var12 * var10 * var13 + (float)var19 * 0.5F;
         float var24 = (float)Math.sqrt(var21 * var21 + var22 * var22 + var23 * var23);
         float var25 = var24 > 0.9F ? 0.9F / var24 : 1.0F;
         this.wantX = var21 * var25;
         this.wantY = var22 * var25;
         this.wantZ = var23 * var25;
         return var2.gather;
      }
   }

   private void wake(int var1, g.i var2, float var3) {
      for (int var4 = 0; var4 < var2.players; var4++) {
         double var5 = this.x[var1] - var2.playerX[var4];
         double var7 = this.z[var1] - var2.playerZ[var4];
         if (!(Math.abs(var5) > 1.8F) && !(Math.abs(var7) > 1.8F)) {
            double var9 = var2.playerY[var4];
            double var11 = var9 + var2.playerHeight[var4];
            double var13 = Math.min(Math.max(this.y[var1], Math.min(var9 + 0.2, var11)), var11);
            double var15 = this.y[var1] - var13;
            double var17 = var5 * var5 + var15 * var15 + var7 * var7;
            if (!(var17 >= 3.2399998F) && !(var17 < 1.0E-6)) {
               float var19 = (float)Math.sqrt(var17);
               float var20 = 1.0F - var19 / 1.8F;
               var20 *= var20;
               float var21 = var2.playerVX[var4];
               float var22 = var2.playerVY[var4];
               float var23 = var2.playerVZ[var4];
               float var24 = (float)Math.sqrt(var21 * var21 + var22 * var22 + var23 * var23);
               float var25 = (0.8F + 2.6F * var24) * var20 * var3 / var19;
               float var26 = 1.4F * var20 * var3;
               float var27 = (this.seed[var1] < 0.5F ? -0.9F : 0.9F) * var24 * var20 * var3 / var19;
               this.vx[var1] = this.vx[var1] + ((float)var5 * var25 + var21 * var26 - (float)var7 * var27);
               this.vy[var1] = this.vy[var1] + ((float)var15 * var25 * 0.6F + var22 * var26 * 0.5F);
               this.vz[var1] = this.vz[var1] + ((float)var7 * var25 + var23 * var26 + (float)var5 * var27);
            }
         }
      }

      float var28 = this.vx[var1] * this.vx[var1] + this.vy[var1] * this.vy[var1] + this.vz[var1] * this.vz[var1];
      if (var28 > 9.0F) {
         float var29 = 3.0F / (float)Math.sqrt(var28);
         this.vx[var1] = this.vx[var1] * var29;
         this.vy[var1] = this.vy[var1] * var29;
         this.vz[var1] = this.vz[var1] * var29;
      }
   }

   private void collide(int var1, b var2, class_638 var3, float var4, float var5, float var6) {
      this.enter(var1, var3);
      float var7 = this.solidLo[var1];
      float var8 = this.solidHi[var1];
      if (!Float.isNaN(var7) && !(this.y[var1] < var7) && !(this.y[var1] >= var8)) {
         double var9 = this.y[var1] - var5;
         if (var9 >= var8 - 0.001) {
            if (var2.falls) {
               this.land(var1, var2, var8);
            } else {
               this.y[var1] = var8 + 0.02;
               this.vy[var1] = Math.max(this.vy[var1], 0.08F);
            }
         } else if (var9 < var7) {
            this.y[var1] = var7 - 0.02;
            this.vy[var1] = Math.min(this.vy[var1], 0.0F);
         } else {
            this.x[var1] = this.x[var1] - var4;
            this.z[var1] = this.z[var1] - var6;
            this.vx[var1] = 0.0F;
            this.vz[var1] = 0.0F;
            this.enter(var1, var3);
            if (!Float.isNaN(this.solidLo[var1]) && this.y[var1] >= this.solidLo[var1] && this.y[var1] < this.solidHi[var1]) {
               this.die(var1);
            }
         }
      }
   }

   private void land(int var1, b var2, float var3) {
      boolean var4 = this.liquid[var1];
      this.y[var1] = var3 + (var2.shape == 2 ? 0.012 : this.size[var1] * 0.6);
      this.vx[var1] = 0.0F;
      this.vy[var1] = 0.0F;
      this.vz[var1] = 0.0F;
      float var5 = var2.restMin + (var2.restMax - var2.restMin) * this.random();
      if (var4 && var2.shape == 2) {
         this.state[var1] = 3;
         var5 += 2.0F;
      } else {
         this.state[var1] = 2;
      }

      this.rest[var1] = var5;
      this.restTotal[var1] = var5;
   }

   private void settle(int var1, b var2, g.i var3, float var4, float var5) {
      this.rest[var1] = this.rest[var1] - var4;
      if (this.rest[var1] <= 0.0F) {
         this.die(var1);
      } else if (var2.shape == 2) {
         this.flatten(var1, var5);
         if (this.state[var1] == 3) {
            this.x[var1] = this.x[var1] + var3.breezeX * 0.12F * var3.speed * var4;
            this.z[var1] = this.z[var1] + var3.breezeZ * 0.12F * var3.speed * var4;
            this.enter(var1, var3.level);
            if (!this.liquid[var1]) {
               this.state[var1] = 2;
            } else {
               this.y[var1] = this.solidHi[var1] + 0.012;
            }
         } else if (var3.react) {
            for (int var6 = 0; var6 < var3.players; var6++) {
               double var7 = this.x[var1] - var3.playerX[var6];
               double var9 = this.z[var1] - var3.playerZ[var6];
               double var11 = this.y[var1] - var3.playerY[var6];
               float var13 = (float)Math.sqrt(var3.playerVX[var6] * var3.playerVX[var6] + var3.playerVZ[var6] * var3.playerVZ[var6]);
               double var14 = var7 * var7 + var9 * var9;
               if (var13 > 1.2F && var14 < 0.8 && Math.abs(var11) < 0.7) {
                  float var16 = (float)Math.sqrt(Math.max(var14, 1.0E-4));
                  this.state[var1] = 1;
                  this.airAge[var1] = 0.0F;
                  this.age[var1] = Math.min(this.age[var1], this.life[var1] * 0.5F);
                  this.vx[var1] = (float)var7 / var16 * 0.9F + var3.playerVX[var6] * 0.35F;
                  this.vy[var1] = 1.2F + 0.8F * this.random();
                  this.vz[var1] = (float)var9 / var16 * 0.9F + var3.playerVZ[var6] * 0.35F;
                  this.y[var1] = this.y[var1] + 0.05;
                  return;
               }
            }
         }
      }
   }

   private boolean contain(int var1, g.i var2) {
      double var3 = (this.x[var1] - var2.camX) / var2.radius;
      double var5 = (this.y[var1] - var2.camY) / var2.height;
      double var7 = (this.z[var1] - var2.camZ) / var2.radius;
      double var9 = var3 * var3 + var5 * var5 + var7 * var7;
      if (var9 <= 1.0) {
         return true;
      } else {
         if (this.state[var1] == 1 && var9 < 2.25) {
            double var11 = -0.97 / Math.sqrt(var9);
            double var13 = var2.camX + var3 * var11 * var2.radius;
            double var15 = var2.camY + var5 * var11 * var2.height;
            double var17 = var2.camZ + var7 * var11 * var2.radius;
            if (this.open(var2.level, var13, var15, var17, b.ALL.get(this.style[var1]).falls)) {
               this.x[var1] = var13;
               this.y[var1] = var15;
               this.z[var1] = var17;
               this.cell[var1] = Long.MIN_VALUE;
               return true;
            }
         }

         this.die(var1);
         return false;
      }
   }

   private float measure(int var1, b var2, g.i var3, float var4) {
      float var5 = this.fade[var1];
      if (this.state[var1] == 1) {
         float var6 = this.age[var1];
         float var7 = this.life[var1];
         var5 *= smoothstep(0.0F, var2.fadeIn, var6) * (1.0F - smoothstep(var7 - var2.fadeOut, var7, var6));
      } else {
         var5 *= Math.min(1.0F, this.rest[var1] / Math.min(1.5F, this.restTotal[var1] * 0.6F));
      }

      double var22 = this.x[var1] - var3.camX;
      double var8 = this.y[var1] - var3.camY;
      double var10 = this.z[var1] - var3.camZ;
      double var12 = var22 / var3.radius;
      double var14 = var8 / var3.height;
      double var16 = var10 / var3.radius;
      float var18 = (float)Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
      float var19 = (float)Math.sqrt(var22 * var22 + var8 * var8 + var10 * var10);
      var5 *= (1.0F - smoothstep(0.72F, 1.0F, var18)) * smoothstep(0.7F, 1.7F, var19);
      this.shown[var1] = this.shown[var1] + (this.outInTheOpen(var1, var3) - this.shown[var1]) * var4;
      return var5 * this.shown[var1];
   }

   private float outInTheOpen(int var1, g.i var2) {
      float var3 = 1.0F - var2.day * this.skyLight[var1] * (1.0F - var2.daylight);
      return Math.clamp((var3 - this.shy[var1]) / 0.12F + 0.5F, 0.0F, 1.0F);
   }

   private void die(int var1) {
      this.state[var1] = 0;
      this.wait[var1] = 0.2F + 1.2F * this.random();
   }

   private boolean spawn(int var1, b var2, g.i var3) {
      float var4 = this.random() * 2.0F - 1.0F;
      float var5 = this.random() * (float) (Math.PI * 2);
      float var6 = (float)Math.sqrt(1.0F - var4 * var4);
      float var7 = 2.6F / var3.radius;
      float var8 = var7 + (1.0F - var7) * this.random();
      double var9 = var3.camX + var6 * class_3532.method_15362(var5) * var8 * var3.radius;
      double var11 = var3.camY + var4 * var8 * var3.height;
      double var13 = var3.camZ + var6 * class_3532.method_15374(var5) * var8 * var3.radius;
      double var15 = var9 - var3.camX;
      double var17 = var11 - var3.camY;
      double var19 = var13 - var3.camZ;
      if (!(var15 * var15 + var17 * var17 + var19 * var19 < 6.7599993F) && this.open(var3.level, var9, var11, var13, var2.falls)) {
         this.x[var1] = var9;
         this.y[var1] = var11;
         this.z[var1] = var13;
         this.vx[var1] = 0.0F;
         this.vy[var1] = 0.0F;
         this.vz[var1] = 0.0F;
         this.life[var1] = var2.lifeMin + (var2.lifeMax - var2.lifeMin) * this.random();
         this.age[var1] = this.fresh[var1] ? this.random() * this.life[var1] * 0.8F : 0.0F;
         if (this.fresh[var1]) {
            this.fade[var1] = 0.0F;
            this.fresh[var1] = false;
         }

         float var21 = var2.shape == 0 && this.random() < 0.08F ? 1.5F : 1.0F;
         float var22 = this.random();
         this.size[var1] = (var2.sizeMin + (var2.sizeMax - var2.sizeMin) * var22 * var22) * var21;
         this.hue[var1] = (float)Math.pow(this.random(), 1.35);
         this.seed[var1] = this.random();
         this.shy[var1] = this.random();
         this.phase[var1] = this.random() * (float) (Math.PI * 2);
         this.rate[var1] = 0.5F + 0.9F * this.random();
         this.turn[var1] = this.random() * (float) (Math.PI * 2);
         this.spin[var1] = (var2.spinMin + (var2.spinMax - var2.spinMin) * this.random()) * (this.random() < 0.5F ? -1.0F : 1.0F);
         if (var2.shape == 2) {
            this.randomOrientation(var1);
            float var23 = this.random() * 2.0F - 1.0F;
            float var24 = (this.random() * 2.0F - 1.0F) * 0.45F;
            float var25 = this.random() * 2.0F - 1.0F;
            float var26 = Math.abs(this.spin[var1]) / Math.max(1.0E-4F, (float)Math.sqrt(var23 * var23 + var24 * var24 + var25 * var25));
            this.wx[var1] = var23 * var26;
            this.wy[var1] = var24 * var26;
            this.wz[var1] = var25 * var26;
         }

         this.state[var1] = 1;
         this.airAge[var1] = 0.0F;
         this.cell[var1] = Long.MIN_VALUE;
         this.enter(var1, var3.level);
         this.shown[var1] = this.outInTheOpen(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   private boolean open(class_638 var1, double var2, double var4, double var6, boolean var8) {
      class_2339 var9 = this.pos.method_10102(var2, var4, var6);
      if (var8 && var4 < var1.method_8624(class_2903.field_13197, var9.method_10263(), var9.method_10260())) {
         return false;
      } else {
         class_2680 var10 = var1.method_8320(var9);
         if (!var10.method_26227().method_15769()) {
            return false;
         } else {
            class_265 var11 = var10.method_26220(var1, var9);
            return var11.method_1110()
               || var4 < var9.method_10264() + var11.method_1091(class_2351.field_11052)
               || var4 >= var9.method_10264() + var11.method_1105(class_2351.field_11052);
         }
      }
   }

   private void enter(int var1, class_638 var2) {
      class_2339 var3 = this.pos.method_10102(this.x[var1], this.y[var1], this.z[var1]);
      long var4 = var3.method_10063();
      if (var4 != this.cell[var1]) {
         this.cell[var1] = var4;
         class_2680 var6 = var2.method_8320(var3);
         class_265 var7 = var6.method_26220(var2, var3);
         class_3610 var8 = var6.method_26227();
         if (!var7.method_1110()) {
            this.solidLo[var1] = (float)(var3.method_10264() + var7.method_1091(class_2351.field_11052));
            this.solidHi[var1] = (float)(var3.method_10264() + var7.method_1105(class_2351.field_11052));
            this.liquid[var1] = false;
         } else if (!var8.method_15769()) {
            this.solidLo[var1] = var3.method_10264();
            this.solidHi[var1] = var3.method_10264() + var8.method_15763(var2, var3);
            this.liquid[var1] = true;
         } else {
            this.solidLo[var1] = Float.NaN;
            this.solidHi[var1] = Float.NaN;
            this.liquid[var1] = false;
         }

         this.skyLight[var1] = var2.method_8314(class_1944.field_9284, var3) / 15.0F;
         this.blockLight[var1] = var2.method_8314(class_1944.field_9282, var3) / 15.0F;
      }
   }

   private void randomOrientation(int var1) {
      float var2 = this.random();
      float var3 = this.random() * (float) (Math.PI * 2);
      float var4 = this.random() * (float) (Math.PI * 2);
      float var5 = (float)Math.sqrt(1.0F - var2);
      float var6 = (float)Math.sqrt(var2);
      this.qx[var1] = var5 * class_3532.method_15374(var3);
      this.qy[var1] = var5 * class_3532.method_15362(var3);
      this.qz[var1] = var6 * class_3532.method_15374(var4);
      this.qw[var1] = var6 * class_3532.method_15362(var4);
   }

   private void tumble(int var1, float var2) {
      float var3 = this.qx[var1];
      float var4 = this.qy[var1];
      float var5 = this.qz[var1];
      float var6 = this.qw[var1];
      float var7 = this.wx[var1] * 0.5F * var2;
      float var8 = this.wy[var1] * 0.5F * var2;
      float var9 = this.wz[var1] * 0.5F * var2;
      this.setOrientation(
         var1,
         var3 + var6 * var7 + (var8 * var5 - var9 * var4),
         var4 + var6 * var8 + (var9 * var3 - var7 * var5),
         var5 + var6 * var9 + (var7 * var4 - var8 * var3),
         var6 - (var7 * var3 + var8 * var4 + var9 * var5)
      );
   }

   private void flatten(int var1, float var2) {
      float var3 = this.seed[var1] * (float) Math.PI;
      float var4 = 0.70710677F;
      float var5 = class_3532.method_15362(var3);
      float var6 = class_3532.method_15374(var3);
      float var7 = -var4 * var5;
      float var8 = var4 * var6;
      float var9 = var4 * var6;
      float var10 = var4 * var5;
      float var11 = var7 * this.qx[var1] + var8 * this.qy[var1] + var9 * this.qz[var1] + var10 * this.qw[var1];
      if (var11 < 0.0F) {
         var7 = -var7;
         var8 = -var8;
         var9 = -var9;
         var10 = -var10;
      }

      if (!(Math.abs(var11) > 0.999999F)) {
         this.setOrientation(
            var1,
            this.qx[var1] + (var7 - this.qx[var1]) * var2,
            this.qy[var1] + (var8 - this.qy[var1]) * var2,
            this.qz[var1] + (var9 - this.qz[var1]) * var2,
            this.qw[var1] + (var10 - this.qw[var1]) * var2
         );
      }
   }

   private void setOrientation(int var1, float var2, float var3, float var4, float var5) {
      float var6 = (float)(1.0 / Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4 + var5 * var5));
      this.qx[var1] = var2 * var6;
      this.qy[var1] = var3 * var6;
      this.qz[var1] = var4 * var6;
      this.qw[var1] = var5 * var6;
   }

   private float random() {
      long var1 = this.random;
      var1 ^= var1 << 13;
      var1 ^= var1 >>> 7;
      var1 ^= var1 << 17;
      this.random = var1;
      return (float)(var1 >>> 40) * 5.9604645E-8F;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static final class i {
      static final int MAX_PLAYERS = 8;
      class_638 level;
      double camX;
      double camY;
      double camZ;
      float radius;
      float height;
      float time;
      float speed;
      float rain;
      float day;
      float daylight;
      float breezeX;
      float breezeZ;
      boolean react;
      float gather;
      double homeX;
      double homeY;
      double homeZ;
      int players;
      final double[] playerX = new double[8];
      final double[] playerY = new double[8];
      final double[] playerZ = new double[8];
      final float[] playerHeight = new float[8];
      final float[] playerVX = new float[8];
      final float[] playerVY = new float[8];
      final float[] playerVZ = new float[8];
   }
}
