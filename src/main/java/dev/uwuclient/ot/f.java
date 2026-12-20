package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.List;

public final class f {
   static final int MAX_SIDE = 256;
   static final double TOLERANCE = 0.15;

   private f() {
   }

   static int roundHalf(int var0, int var1) {
      long var2 = Math.max(0, var1 - 2);
      long var4 = (long)var0 * var0 - var2 * var2;
      if (var4 <= 0L) {
         return -1;
      } else {
         long var6 = (long)Math.sqrt(var4);

         while (var6 > 0L && var6 * var6 >= var4) {
            var6--;
         }

         while ((var6 + 1L) * (var6 + 1L) < var4) {
            var6++;
         }

         return (int)var6 + 2;
      }
   }

   public static List<f.u> solve(List<f.n> var0, List<f.n> var1, double var2, int var4) {
      ArrayList var5 = new ArrayList();
      boolean[] var6 = new boolean[var0.size()];

      for (int var7 = 0; var7 < var4; var7++) {
         int var8 = Integer.MAX_VALUE;
         int var9 = Integer.MAX_VALUE;
         int var10 = Integer.MIN_VALUE;
         int var11 = Integer.MIN_VALUE;
         double var12 = 0.0;

         for (int var14 = 0; var14 < var0.size(); var14++) {
            if (!var6[var14]) {
               f.n var15 = (f.n)var0.get(var14);
               var12 += var15.w;
               int var16 = var15.reach();
               var8 = Math.min(var8, var15.x - var16);
               var9 = Math.min(var9, var15.z - var16);
               var10 = Math.max(var10, var15.x + var16);
               var11 = Math.max(var11, var15.z + var16);
            }
         }

         if (var12 <= 0.0 || var7 > 0 && var12 < var2) {
            break;
         }

         if (var10 - var8 + 1 > 256 || var11 - var9 + 1 > 256) {
            f.n var45 = null;

            for (int var47 = 0; var47 < var0.size(); var47++) {
               if (!var6[var47] && (var45 == null || ((f.n)var0.get(var47)).w > var45.w)) {
                  var45 = (f.n)var0.get(var47);
               }
            }

            var8 = var45.x - 128 + 1;
            var10 = var45.x + 128;
            var9 = var45.z - 128 + 1;
            var11 = var45.z + 128;
         }

         int var46 = var10 - var8 + 1;
         int var48 = var11 - var9 + 1;
         double[] var49 = new double[var46 * var48];

         for (int var17 = 0; var17 < var0.size(); var17++) {
            if (!var6[var17]) {
               paint(var49, var46, var48, var8, var9, (f.n)var0.get(var17));
            }
         }

         boolean[] var50 = new boolean[var46 * var48];

         for (f.n var19 : var1) {
            cut(var50, var46, var48, var8, var9, var19);
         }

         double var51 = 0.0;
         double var20 = 0.0;

         for (int var22 = 0; var22 < var49.length; var22++) {
            var51 = Math.max(var51, var49[var22]);
            if (!var50[var22]) {
               var20 = Math.max(var20, var49[var22]);
            }
         }

         if (var51 <= 0.0) {
            break;
         }

         boolean var52 = var20 < var51 * 0.5;
         double var23 = var52 ? var51 : var20;
         double var25 = 0.0;
         double var27 = 0.0;
         int var29 = 0;

         for (int var30 = 0; var30 < var48; var30++) {
            for (int var31 = 0; var31 < var46; var31++) {
               int var32 = var30 * var46 + var31;
               if ((var52 || !var50[var32]) && var49[var32] >= var23 - 1.0E-9) {
                  var25 += var31;
                  var27 += var30;
                  var29++;
               }
            }
         }

         var25 /= var29;
         var27 /= var29;
         int var55 = -1;
         double var56 = Double.MAX_VALUE;

         for (int var33 = 0; var33 < var48; var33++) {
            for (int var34 = 0; var34 < var46; var34++) {
               int var35 = var33 * var46 + var34;
               if ((var52 || !var50[var35]) && var49[var35] >= var23 - 1.0E-9) {
                  double var36 = (var34 - var25) * (var34 - var25) + (var33 - var27) * (var33 - var27);
                  if (var36 < var56) {
                     var56 = var36;
                     var55 = var35;
                  }
               }
            }
         }

         int var57 = var8 + var55 % var46;
         int var58 = var9 + var55 / var46;
         ArrayList<Integer> var59 = new ArrayList<>();
         double var60 = 0.0;

         for (int var38 = 0; var38 < var0.size(); var38++) {
            if (!var6[var38] && ((f.n)var0.get(var38)).holds(var57, var58)) {
               var59.add(var38);
               var60 += ((f.n)var0.get(var38)).w;
            }
         }

         if (var59.isEmpty()) {
            break;
         }

         double[] var61 = new double[var46 * var48];

         for (int var40 : var59) {
            paint(var61, var46, var48, var8, var9, (f.n)var0.get(var40));
         }

         double var62 = var60 * 0.85 - 1.0E-9;
         boolean[] var41 = new boolean[var46 * var48];
         int var42 = 0;

         for (int var43 = 0; var43 < var41.length; var43++) {
            if ((var52 || !var50[var43]) && var61[var43] >= var62) {
               var41[var43] = true;
               var42++;
            }
         }

         for (int var44 : var59) {
            var6[var44] = true;
         }

         if (var7 <= 0 || !(var60 < var2)) {
            var5.add(new f.u(rects(var41, var46, var48, var8, var9), var42, List.copyOf(var59), var60, var57, var58, var52));
         }
      }

      return var5;
   }

   private static void paint(double[] var0, int var1, int var2, int var3, int var4, f.n var5) {
      int var6 = var5.reach();
      int var7 = Math.max(var5.z - var6 - var4, 0);
      int var8 = Math.min(var5.z + var6 - var4, var2 - 1);

      for (int var9 = var7; var9 <= var8; var9++) {
         int var10 = var5.halfWidth(var4 + var9 - var5.z);
         if (var10 >= 0) {
            int var11 = Math.max(var5.x - var10 - var3, 0);
            int var12 = Math.min(var5.x + var10 - var3, var1 - 1);
            int var13 = var9 * var1;

            for (int var14 = var11; var14 <= var12; var14++) {
               var0[var13 + var14] = var0[var13 + var14] + var5.w;
            }
         }
      }
   }

   private static void cut(boolean[] var0, int var1, int var2, int var3, int var4, f.n var5) {
      int var6 = var5.reach();
      int var7 = Math.max(var5.z - var6 - var4, 0);
      int var8 = Math.min(var5.z + var6 - var4, var2 - 1);

      for (int var9 = var7; var9 <= var8; var9++) {
         int var10 = var5.halfWidth(var4 + var9 - var5.z);
         if (var10 >= 0) {
            int var11 = Math.max(var5.x - var10 - var3, 0);
            int var12 = Math.min(var5.x + var10 - var3, var1 - 1);
            int var13 = var9 * var1;

            for (int var14 = var11; var14 <= var12; var14++) {
               var0[var13 + var14] = true;
            }
         }
      }
   }

   static List<f.c> rects(boolean[] var0, int var1, int var2, int var3, int var4) {
      ArrayList var5 = new ArrayList();
      boolean[] var6 = new boolean[var0.length];

      for (int var7 = 0; var7 < var2; var7++) {
         int var8 = 0;

         while (var8 < var1) {
            int var9 = var7 * var1 + var8;
            if (var0[var9] && !var6[var9]) {
               int var10 = var8;

               while (var10 + 1 < var1 && var0[var7 * var1 + var10 + 1] && !var6[var7 * var1 + var10 + 1]) {
                  var10++;
               }

               int var11;
               label68:
               for (var11 = var7; var11 + 1 < var2; var11++) {
                  for (int var12 = var8; var12 <= var10; var12++) {
                     int var13 = (var11 + 1) * var1 + var12;
                     if (!var0[var13] || var6[var13]) {
                        break label68;
                     }
                  }
               }

               for (int var14 = var7; var14 <= var11; var14++) {
                  for (int var15 = var8; var15 <= var10; var15++) {
                     var6[var14 * var1 + var15] = true;
                  }
               }

               var5.add(new f.c(var3 + var8, var4 + var7, var3 + var10, var4 + var11));
               var8 = var10 + 1;
            } else {
               var8++;
            }
         }
      }

      return var5;
   }

   public record c(int minX, int minZ, int maxX, int maxZ) {
   }

   public record n(int x, int z, int r, double w, boolean round) {
      public n(int var1, int var2, int var3, double var4) {
         this(var1, var2, var3, var4, false);
      }

      public f.n rounded() {
         return new f.n(this.x, this.z, this.r, this.w, true);
      }

      public int reach() {
         return this.round ? this.r + 1 : this.r;
      }

      boolean holds(int var1, int var2) {
         int var3 = this.halfWidth(var2 - this.z);
         return var3 >= 0 && Math.abs(var1 - this.x) <= var3;
      }

      int halfWidth(int var1) {
         int var2 = Math.abs(var1);
         if (!this.round) {
            return var2 <= this.r ? this.r : -1;
         } else {
            return f.roundHalf(this.r, var2);
         }
      }

      public int area() {
         int var1 = 0;

         for (int var2 = -this.reach(); var2 <= this.reach(); var2++) {
            int var3 = this.halfWidth(var2);
            var1 += var3 < 0 ? 0 : 2 * var3 + 1;
         }

         return var1;
      }
   }

   public record u(List<f.c> rects, int cells, List<Integer> explained, double weight, int bestX, int bestZ, boolean contradicted) {
      public double centerX() {
         double var1 = 0.0;
         double var3 = 0.0;

         for (f.c var6 : this.rects) {
            double var7 = (var6.maxX - var6.minX + 1.0) * (var6.maxZ - var6.minZ + 1.0);
            var1 += (var6.minX + var6.maxX) / 2.0 * var7;
            var3 += var7;
         }

         return var3 == 0.0 ? this.bestX : var1 / var3;
      }

      public double centerZ() {
         double var1 = 0.0;
         double var3 = 0.0;

         for (f.c var6 : this.rects) {
            double var7 = (var6.maxX - var6.minX + 1.0) * (var6.maxZ - var6.minZ + 1.0);
            var1 += (var6.minZ + var6.maxZ) / 2.0 * var7;
            var3 += var7;
         }

         return var3 == 0.0 ? this.bestZ : var1 / var3;
      }
   }
}