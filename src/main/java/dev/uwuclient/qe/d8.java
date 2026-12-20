package dev.uwuclient.qe;

import java.util.List;
import net.minecraft.class_3532;

final class d8 {
   private static final int LOOK = 3;
   private static final int TIRED = 50;
   private static final float STRAIGHT = 7.0F;
   private static final double MAX_SIDEWAYS = Math.tan(Math.toRadians(10.0));
   private static final double BESIDE = 1.0;
   private g run;
   private int lookedAt;
   private int tired;
   private int wall;
   private double fromX;
   private double fromZ;
   private boolean stood;
   private boolean back;
   double x;
   double z;
   double y;
   boolean sprint;
   boolean jump;
   int at;

   void stop(int var1, int var2) {
      this.run = null;
      this.wall = 0;
      this.tired = Math.max(this.tired, var1 + var2);
   }

   boolean running() {
      return this.run != null;
   }

   boolean tick(
      q var1,
      List<dv.i> var2,
      int var3,
      int var4,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      float var15,
      boolean var16,
      boolean var17,
      boolean var18,
      int var19
   ) {
      this.at = var3;
      if (var19 < this.tired) {
         this.run = null;
         return false;
      } else {
         if (var16 && (this.run == null || !this.stood || var19 - this.lookedAt >= 3)) {
            int var20 = this.nearest(var2, var3, var4, var5, var9);
            int var21 = class_3532.method_15357(var7 + 0.3);
            this.run = g.find(var1, var2, var20, var4, var5, var21, var9);
            dv.i var22 = (dv.i)var2.get(var20);
            this.back = this.run == null && Math.hypot(var22.x() + 0.5 - var5, var22.z() + 0.5 - var9) > 1.0;
            if (this.back) {
               this.run = g.back(var1, var2, var20, var4, var5, var21, var9);
            }

            this.lookedAt = var19;
            this.fromX = var5;
            this.fromZ = var9;
         }

         this.stood = var16;
         g var24 = this.run;
         if (var24 == null) {
            return false;
         } else {
            this.at = this.nearest(var2, var3, var24.end, var5, var9);
            double var25 = Math.hypot(var24.x - var5, var24.z - var9);
            if (var25 < (this.back ? 0.4 : 1.5) && var16) {
               this.run = null;
               return false;
            } else {
               this.wall = var18 && var16 ? this.wall + 1 : Math.max(0, this.wall - 1);
               if (this.wall > 12) {
                  this.stop(var19, 50);
                  return false;
               } else {
                  this.x = var24.x;
                  this.z = var24.z;
                  this.y = ((dv.i)var2.get(var24.end)).y();
                  this.sprint = var25 > 1.5 && !this.back;
                  float var23 = Math.abs(class_3532.method_15393((float)Math.toDegrees(Math.atan2(var5 - var24.x, var24.z - var9)) - var15));
                  this.jump = var16
                     && (
                        this.sprint
                              && var17
                              && var23 < 7.0F
                              && aligned(var24.x - var5, var24.z - var9, var11, var13)
                              && var24.jumps(Math.hypot(var5 - this.fromX, var9 - this.fromZ))
                           || var18 && this.wall > 1 && var23 < 22.5F
                     );
                  return true;
               }
            }
         }
      }
   }

   static boolean aligned(double var0, double var2, double var4, double var6) {
      double var8 = var0 * var4 + var2 * var6;
      double var10 = var0 * var6 - var2 * var4;
      return var8 > 0.0 && Math.abs(var10) < var8 * MAX_SIDEWAYS;
   }

   private int nearest(List<dv.i> var1, int var2, int var3, double var4, double var6) {
      int var8 = var2;
      double var9 = Double.MAX_VALUE;

      for (int var11 = var2; var11 <= Math.min(var3, var1.size() - 1); var11++) {
         dv.i var12 = (dv.i)var1.get(var11);
         double var13 = var12.x() + 0.5 - var4;
         double var15 = var12.z() + 0.5 - var6;
         double var17 = var13 * var13 + var15 * var15;
         if (var17 <= var9) {
            var9 = var17;
            var8 = var11;
         } else if (var17 > 3600.0) {
            break;
         }
      }

      return var8;
   }
}
