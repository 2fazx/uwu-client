package dev.uwuclient.qe;

import net.minecraft.class_3532;

final class dq {
   static final double MOST = 16.0;
   static final double LEAST = 0.03;
   static final int STILL = 4;
   static final int BACK = 6;
   static final int REST = 3;
   static final int OTHER_WAY = 3;
   static final int ENOUGH = 8;
   private static final double SPOT = 5.0;
   private static final int SOON = 500;
   private static final int HANG = 40;
   private static final int LONG = 100;
   private dq.t move = dq.t.NONE;
   private boolean stepped;
   private boolean resting;
   private int left;
   private int hung;
   private int times;
   private int began;
   private int lastAt;
   private boolean ever;
   private double x;
   private double y;
   private double z;
   private int all;

   void put(double var1, double var3, double var5, int var7) {
      boolean var8 = this.move != dq.t.NONE;
      if (!var8 || var7 - this.began > 100) {
         double var9 = var1 - this.x;
         double var11 = var3 - this.y;
         double var13 = var5 - this.z;
         boolean var15 = this.ever && var7 - this.lastAt < 500 && var9 * var9 + var11 * var11 + var13 * var13 < 25.0;
         this.times = var15 ? this.times + 1 : 1;
         this.all++;
         this.ever = true;
         this.began = var7;
         this.x = var1;
         this.y = var3;
         this.z = var5;
      }

      this.stepped = var8 && (this.stepped || this.move == dq.t.BACK);
      this.resting = false;
      this.move = dq.t.STILL;
      this.left = 4 + Math.min(30, (this.times - 1) * 7);
      this.hung = 0;
      this.lastAt = var7;
   }

   boolean on() {
      return this.move != dq.t.NONE;
   }

   dq.t tick(boolean var1, boolean var2) {
      if (this.move == dq.t.NONE) {
         return dq.t.NONE;
      } else {
         if (this.move == dq.t.BACK && !var2) {
            this.left = 0;
         }

         if (this.left > 0) {
            this.left--;
            return this.move;
         } else if (!var1 && this.hung++ < 40) {
            return dq.t.STILL;
         } else {
            if (!this.stepped) {
               this.stepped = true;
               if (var2) {
                  this.move = dq.t.BACK;
                  this.left = 5;
                  return dq.t.BACK;
               }
            }

            if (!this.resting) {
               this.resting = true;
               this.move = dq.t.STILL;
               this.left = 2;
               return dq.t.STILL;
            } else {
               this.move = dq.t.NONE;
               return dq.t.NONE;
            }
         }
      }
   }

   int times() {
      return this.times;
   }

   int all() {
      return this.all;
   }

   void leave() {
      this.move = dq.t.NONE;
      this.times = 0;
      this.ever = false;
   }

   void reset() {
      this.leave();
      this.all = 0;
   }

   static boolean room(q var0, double var1, double var3, double var5, float var7) {
      double var8 = Math.toRadians(var7);
      double var10 = Math.sin(var8);
      double var12 = -Math.cos(var8);
      int var14 = class_3532.method_15357(var3 + 0.1);

      for (double var15 = 0.0; var15 <= 1.45; var15 += 0.24) {
         boolean var17 = false;

         for (int var18 = 0; var18 < 4; var18++) {
            int var19 = class_3532.method_15357(var1 + var10 * var15 + ((var18 & 1) == 0 ? -0.31 : 0.31));
            int var20 = class_3532.method_15357(var5 + var12 * var15 + ((var18 & 2) == 0 ? -0.31 : 0.31));
            byte var21 = var0.at(var19, var14, var20);
            byte var22 = var0.at(var19, var14 + 1, var20);
            if ((!q.solid(var21) || var21 == 4) && (!q.solid(var22) || var22 == 4)) {
               if (var21 != 0 || var22 != 0 || var15 > 0.0 && !q.holds(var0, var19, var14 - 1, var20)) {
                  return false;
               }
            } else {
               var17 |= var15 > 0.0;
            }
         }

         if (var17) {
            return true;
         }
      }

      return true;
   }

   static enum t {
      NONE,
      STILL,
      BACK;
   }
}
