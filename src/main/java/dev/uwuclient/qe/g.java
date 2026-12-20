package dev.uwuclient.qe;

import java.util.List;
import net.minecraft.class_3532;

final class g {
   private static final double ALONG = 0.27;
   private static final double SLANT = 0.31;
   static final double FAR = 28.0;
   static final double LEAST = 3.0;
   static final double LEAP = 5.6;
   static final double HOP = 3.2;
   static final double BRAKE = 1.5;
   private static final int DROP = 2;
   private static final int STEEP = 3;
   private static final double FEW = 3.0;
   private static final int BESIDE = 1;
   private static final int NEXT = 12;
   private static final double NEAR = 1.2;
   private static final double AWAY = 2.7;
   private static final int NO = Integer.MIN_VALUE;
   private static final double NEVER = 99.0;
   int end;
   double x;
   double z;
   double length;
   double up = 99.0;
   double down = 99.0;
   double low = 99.0;
   double roofed;
   int deep;

   private g() {
   }

   static g find(q var0, List<dv.i> var1, int var2, int var3, double var4, int var6, double var7) {
      int var9 = Math.min(var3, var1.size() - 1);
      g var10 = null;
      int var11 = var2 + 3;

      for (byte var12 = 5; var11 <= var9; var11 += var12) {
         dv.i var13 = (dv.i)var1.get(var11);
         double var14 = Math.hypot(var13.x() + 0.5 - var4, var13.z() + 0.5 - var7);
         g var16 = var14 > 28.0 ? null : line(var0, var4, var6, var7, var1, var2, var11);
         if (var16 != null) {
            var10 = var16;
            if (var11 == var9) {
               break;
            }

            if (var11 + var12 > var9) {
               var12 = 1;
            }
         } else {
            if (var12 <= 1 || var10 == null) {
               break;
            }

            var11 -= var12;
            var12 = 1;
         }
      }

      return var10 != null && !(var10.length < 3.0) ? var10 : null;
   }

   static g back(q var0, List<dv.i> var1, int var2, int var3, double var4, int var6, double var7) {
      g var9 = null;

      for (int var10 = Math.max(0, var2 - 4); var10 <= Math.min(Math.min(var3, var1.size() - 1), var2 + 14); var10++) {
         dv.i var11 = (dv.i)var1.get(var10);
         double var12 = Math.hypot(var11.x() + 0.5 - var4, var11.z() + 0.5 - var7);
         if (var9 == null || !(var12 > var9.length + 1.0)) {
            g var14 = line(var0, var4, var6, var7, var1, -1, var10);
            if (var14 != null) {
               var9 = var14;
            }
         }
      }

      return var9;
   }

   static g line(q var0, double var1, int var3, double var4, List<dv.i> var6, int var7, int var8) {
      double var9 = ((dv.i)var6.get(var8)).x() + 0.5;
      double var11 = ((dv.i)var6.get(var8)).z() + 0.5;
      double var13 = var9 - var1;
      double var15 = var11 - var4;
      double var17 = Math.hypot(var13, var15);
      if (var17 < 0.01) {
         return null;
      } else {
         double var19 = Math.min(Math.abs(var13), Math.abs(var15)) < var17 * 0.14 ? 0.27 : 0.31;
         g var21 = new g();
         var21.end = var8;
         var21.x = var9;
         var21.z = var11;
         var21.length = var17;
         int var22 = Math.max(1, (int)Math.ceil(var17 / 0.2));
         int var23 = var3;
         int var24 = Integer.MIN_VALUE;
         int var25 = Integer.MIN_VALUE;
         int var26 = Integer.MIN_VALUE;
         int var27 = Integer.MIN_VALUE;
         boolean var28 = true;
         int var29 = (int)Math.ceil(3.0 * var22 / var17);
         int[] var30 = new int[var22 + 1];

         for (int var31 = 0; var31 <= var22; var31++) {
            double var32 = var1 + var13 * var31 / var22;
            double var34 = var4 + var15 * var31 / var22;
            double var36 = var17 * var31 / var22;
            int var38 = class_3532.method_15357(var32 - var19);
            int var39 = class_3532.method_15357(var32 + var19);
            int var40 = class_3532.method_15357(var34 - var19);
            int var41 = class_3532.method_15357(var34 + var19);
            if (var38 != var24 || var39 != var25 || var40 != var26 || var41 != var27) {
               int var42 = Integer.MIN_VALUE;

               for (int var43 = var38; var43 <= var39; var43++) {
                  for (int var44 = var40; var44 <= var41; var44++) {
                     int var45 = feet(var0, var43, var23, var44);
                     if (var45 == Integer.MIN_VALUE) {
                        return null;
                     }

                     var42 = Math.max(var42, var45);
                  }
               }

               if (var42 <= var23) {
                  if (var42 < var23) {
                     var21.down = Math.min(var21.down, var36);
                  }
               } else {
                  for (int var46 = Math.min(var38, var24 == Integer.MIN_VALUE ? var38 : var24);
                     var46 <= Math.max(var39, var25 == Integer.MIN_VALUE ? var39 : var25);
                     var46++
                  ) {
                     for (int var48 = Math.min(var40, var26 == Integer.MIN_VALUE ? var40 : var26);
                        var48 <= Math.max(var41, var27 == Integer.MIN_VALUE ? var41 : var27);
                        var48++
                     ) {
                        if (var0.at(var46, var23 + 2, var48) != 0) {
                           return null;
                        }
                     }
                  }

                  var21.up = Math.min(var21.up, var36);
               }

               boolean var47 = false;

               for (int var49 = var38; var49 <= var39; var49++) {
                  for (int var50 = var40; var50 <= var41; var50++) {
                     if (var0.at(var49, var42, var50) != 0 || var0.at(var49, var42 + 1, var50) != 0) {
                        return null;
                     }

                     var47 |= q.solid(var0.at(var49, var42 + 2, var50));
                  }
               }

               var23 = var42;
               if (var7 >= 0) {
                  var7 = beside(var6, var7, var8, var32, var34);
                  if (Math.abs(((dv.i)var6.get(var7)).y() - var42) > 1) {
                     return null;
                  }
               }

               if (var47) {
                  var21.low = Math.min(var21.low, var36);
               }

               var28 &= var47;
               if (lava(var0, var38 - 1, var39 + 1, var42, var40 - 1, var41 + 1)) {
                  return null;
               }

               var24 = var38;
               var25 = var39;
               var26 = var40;
               var27 = var41;
            }

            var30[var31] = var23;
            if (var30[Math.max(0, var31 - var29)] - var23 > 3) {
               return null;
            }

            if (var36 < 6.6) {
               var21.deep = Math.max(var21.deep, var3 - var23);
            }

            if (var28) {
               var21.roofed = var36;
            }
         }

         return var23 == ((dv.i)var6.get(var8)).y() ? var21 : null;
      }
   }

   private static int beside(List<dv.i> var0, int var1, int var2, double var3, double var5) {
      int var7 = var1;
      double var8 = Double.MAX_VALUE;

      for (int var10 = var1; var10 <= Math.min(var2, var1 + 12); var10++) {
         dv.i var11 = (dv.i)var0.get(var10);
         double var12 = var11.x() + 0.5 - var3;
         double var14 = var11.z() + 0.5 - var5;
         double var16 = var12 * var12 + var14 * var14;
         if (var16 <= var8) {
            var8 = var16;
            var7 = var10;
         }
      }

      return var7;
   }

   private static int feet(q var0, int var1, int var2, int var3) {
      byte var4 = var0.at(var1, var2, var3);
      if (q.solid(var4)) {
         return var4 != 4 && var4 != 5 && var0.at(var1, var2 + 1, var3) == 0 && var0.at(var1, var2 + 2, var3) == 0 && q.holds(var0, var1, var2, var3)
            ? var2 + 1
            : Integer.MIN_VALUE;
      } else if (var4 == 0 && var0.at(var1, var2 + 1, var3) == 0) {
         for (int var5 = 1; var5 <= 3; var5++) {
            var4 = var0.at(var1, var2 - var5, var3);
            if (var4 != 0) {
               return var4 != 4 && var4 != 5 && q.holds(var0, var1, var2 - var5, var3) ? var2 - var5 + 1 : Integer.MIN_VALUE;
            }
         }

         return Integer.MIN_VALUE;
      } else {
         return Integer.MIN_VALUE;
      }
   }

   private static boolean lava(q var0, int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = var1; var6 <= var2; var6++) {
         for (int var7 = var4; var7 <= var5; var7++) {
            if (var0.at(var6, var3 - 1, var7) == 9 || var0.at(var6, var3, var7) == 9 || var0.at(var6, var3 + 1, var7) == 9) {
               return true;
            }
         }
      }

      return false;
   }

   boolean jumps(double var1) {
      double var3 = this.length - var1;
      double var5 = this.up - var1;
      if (var5 > -0.5 && var5 < 2.7) {
         return var5 > 1.2 || var5 < 0.5;
      } else {
         boolean var7 = this.down - var1 < 5.6;
         if (this.deep > 1) {
            return false;
         } else if (var5 < 6.1) {
            return false;
         } else if (this.roofed > var1 + 0.05) {
            return this.roofed - var1 > 3.2 ? var3 > 3.2 : var3 > (var7 ? 8.1 : 5.6);
         } else {
            return this.low - var1 < 5.6 && this.low > var1 ? false : var3 > (var7 ? 8.1 : 5.6);
         }
      }
   }
}
