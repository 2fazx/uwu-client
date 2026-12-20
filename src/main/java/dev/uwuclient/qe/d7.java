package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.List;

final class d7 {
   static final int CELL = 4;
   final List<d7.o> rects;
   final int x0;
   final int z0;
   final int width;
   final int depth;
   final byte[] cells;
   private int total;
   private int seen;
   private List<int[]> stops = new ArrayList<>();
   private int at;

   d7(List<d7.o> var1) {
      this.rects = List.copyOf(var1);
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;
      int var5 = Integer.MIN_VALUE;

      for (d7.o var7 : var1) {
         var2 = Math.min(var2, var7.minX);
         var3 = Math.min(var3, var7.minZ);
         var4 = Math.max(var4, var7.maxX);
         var5 = Math.max(var5, var7.maxZ);
      }

      this.x0 = Math.floorDiv(var2, 4);
      this.z0 = Math.floorDiv(var3, 4);
      this.width = Math.floorDiv(var4, 4) - this.x0 + 1;
      this.depth = Math.floorDiv(var5, 4) - this.z0 + 1;
      this.cells = new byte[this.width * this.depth];
      int var15 = 0;

      for (int var16 = 0; var16 < this.depth; var16++) {
         for (int var8 = 0; var8 < this.width; var8++) {
            double var9 = (this.x0 + var8 + 0.5) * 4.0;
            double var11 = (this.z0 + var16 + 0.5) * 4.0;

            for (d7.o var14 : var1) {
               if (var14.contains(var9, var11)) {
                  this.cells[var16 * this.width + var8] = 1;
                  var15++;
                  break;
               }
            }
         }
      }

      this.total = Math.max(1, var15);
   }

   void lay(double var1, double var3, double var5) {
      List var7 = List.of();
      double var8 = Double.MAX_VALUE;

      for (int var10 = 0; var10 < 8; var10++) {
         List var11 = this.lanes(var1, (var10 & 1) != 0, (var10 & 2) != 0, (var10 & 4) != 0);
         double var12 = 0.0;
         double var14 = var3;
         double var16 = var5;

         for (int var18 = 0; var18 < var11.size(); var18++) {
            int[] var19 = (int[])var11.get(var18);
            var12 += Math.hypot(var19[0] - var14, var19[1] - var16) * (var18 == 0 ? 0.15 : 1.0);
            var14 = var19[0];
            var16 = var19[1];
         }

         if (!var11.isEmpty() && var12 < var8) {
            var8 = var12;
            var7 = var11;
         }
      }

      this.stops = new ArrayList<>(var7);
      this.at = 0;
   }

   private List<int[]> lanes(double var1, boolean var3, boolean var4, boolean var5) {
      int var6 = var3 ? this.width : this.depth;
      int var7 = var3 ? this.depth : this.width;
      double var8 = Math.max(6.0, var1 - 4.0);
      int var10 = Math.max(1, (int)Math.ceil((var6 * 4 - 8) / (2.0 * var8)));
      double var11 = var6 * 4.0 / var10;
      ArrayList var13 = new ArrayList();
      boolean var14 = var5;

      for (int var15 = 0; var15 < var10; var15++) {
         int var16 = var4 ? var10 - 1 - var15 : var15;
         double var17 = (var16 + 0.5) * var11;
         int var19 = Integer.MAX_VALUE;
         int var20 = Integer.MIN_VALUE;

         for (int var21 = 0; var21 < var7; var21++) {
            for (int var22 = (int)Math.floor((var17 - var11 / 2.0) / 4.0); var22 < (var17 + var11 / 2.0) / 4.0; var22++) {
               if (var22 >= 0 && var22 < var6 && this.cells[var3 ? var21 * this.width + var22 : var22 * this.width + var21] == 1) {
                  var19 = Math.min(var19, var21);
                  var20 = Math.max(var20, var21);
                  break;
               }
            }
         }

         if (var20 >= var19) {
            double var36 = Math.sqrt(Math.max(0.0, var1 * var1 - var11 * var11 / 4.0)) * 0.85;
            double var23 = var19 * 4 + var36;
            double var25 = (var20 + 1) * 4 - var36;
            if (var23 > var25) {
               var23 = var25 = (var19 + var20 + 1) * 4 / 2.0;
            }

            double[] var27 = var14 ? new double[]{var25, var23} : new double[]{var23, var25};

            for (int var28 = 0; var28 < (var25 - var23 < 3.0 ? 1 : 2); var28++) {
               double var29 = var3 ? var17 : var27[var28];
               double var31 = var3 ? var27[var28] : var17;
               int var33 = this.x0 * 4 + (int)Math.floor(var29);
               int var34 = this.z0 * 4 + (int)Math.floor(var31);
               int[] var35 = this.destination(var33, var34, var1);
               if (var35 != null) {
                  var13.add(var35);
               }
            }

            var14 = !var14;
         }
      }

      return var13;
   }

   void see(double var1, double var3, double var5) {
      int var7 = (int)Math.ceil(var5 / 4.0) + 1;
      int var8 = (int)Math.floor(var1 / 4.0) - this.x0;
      int var9 = (int)Math.floor(var3 / 4.0) - this.z0;

      for (int var10 = Math.max(0, var9 - var7); var10 <= Math.min(this.depth - 1, var9 + var7); var10++) {
         for (int var11 = Math.max(0, var8 - var7); var11 <= Math.min(this.width - 1, var8 + var7); var11++) {
            int var12 = var10 * this.width + var11;
            if (this.cells[var12] == 1) {
               double var13 = (this.x0 + var11 + 0.5) * 4.0 - var1;
               double var15 = (this.z0 + var10 + 0.5) * 4.0 - var3;
               if (var13 * var13 + var15 * var15 <= var5 * var5) {
                  this.cells[var12] = 2;
                  this.seen++;
               }
            }
         }
      }
   }

   boolean contains(double var1, double var3) {
      int var5 = (int)Math.floor(var1 / 4.0) - this.x0;
      int var6 = (int)Math.floor(var3 / 4.0) - this.z0;
      if (var5 >= 0 && var5 < this.width && var6 >= 0 && var6 < this.depth && this.cells[var6 * this.width + var5] != 0) {
         for (d7.o var8 : this.rects) {
            if (var8.contains(var1, var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   void retain(d.v var1) {
      for (int var2 = 0; var2 < this.cells.length; var2++) {
         if (this.cells[var2] != 0 && !var1.includes(this.x0 + var2 % this.width >> 2, this.z0 + var2 / this.width >> 2)) {
            if (this.cells[var2] == 2) {
               this.seen--;
            }

            this.cells[var2] = 0;
            this.total--;
         }
      }

      this.total = Math.max(1, this.total);
   }

   boolean pending(int var1, int var2) {
      int var3 = Math.floorDiv(var1, 4) - this.x0;
      int var4 = Math.floorDiv(var2, 4) - this.z0;
      return var3 >= 0 && var3 < this.width && var4 >= 0 && var4 < this.depth && this.cells[var4 * this.width + var3] == 1;
   }

   private int[] destination(int var1, int var2, double var3) {
      if (this.pending(var1, var2)) {
         return new int[]{var1, var2};
      } else {
         int var5 = Math.floorDiv(var1, 4) - this.x0;
         int var6 = Math.floorDiv(var2, 4) - this.z0;
         int var7 = (int)Math.ceil(var3 / 4.0);
         double var8 = var3 * var3;
         int[] var10 = null;

         for (int var11 = Math.max(0, var6 - var7); var11 <= Math.min(this.depth - 1, var6 + var7); var11++) {
            for (int var12 = Math.max(0, var5 - var7); var12 <= Math.min(this.width - 1, var5 + var7); var12++) {
               if (this.cells[var11 * this.width + var12] == 1) {
                  int var13 = (this.x0 + var12) * 4 + 2;
                  int var14 = (this.z0 + var11) * 4 + 2;
                  double var15 = (var13 - var1) * (var13 - var1) + (var14 - var2) * (var14 - var2);
                  if (var15 < var8) {
                     var8 = var15;
                     var10 = new int[]{var13, var14};
                  }
               }
            }
         }

         return var10;
      }
   }

   void blocked(int[] var1) {
      if (this.pending(var1[0], var1[1])) {
         int var2 = Math.floorDiv(var1[0], 4) - this.x0;
         int var3 = Math.floorDiv(var1[1], 4) - this.z0;
         this.cells[var3 * this.width + var2] = 3;
      }

      this.passed();
   }

   void known(d7.r var1) {
      for (int var2 = 0; var2 < this.depth; var2++) {
         for (int var3 = 0; var3 < this.width; var3++) {
            int var4 = var2 * this.width + var3;
            if ((this.cells[var4] == 1 || this.cells[var4] == 3) && var1.at(this.x0 + var3, this.z0 + var2)) {
               this.cells[var2 * this.width + var3] = 2;
               this.seen++;
            }
         }
      }
   }

   double done() {
      return (double)this.seen / this.total;
   }

   int[] next(double var1, double var3, double var5) {
      while (this.at < this.stops.size()) {
         int[] var7 = this.stops.get(this.at);
         int[] var8 = this.destination(var7[0], var7[1], var5);
         if (var8 != null) {
            return var8;
         }

         this.at++;
      }

      return this.rest(var1, var3, var5);
   }

   boolean worth(int[] var1, double var2) {
      return this.count(var1[0] + 0.5, var1[1] + 0.5, var2) > 0;
   }

   void passed() {
      this.at++;
   }

   List<int[]> ahead() {
      return this.stops.subList(Math.min(this.at, this.stops.size()), this.stops.size());
   }

   private int[] rest(double var1, double var3, double var5) {
      if (this.seen == this.total) {
         return null;
      } else {
         int[] var7 = null;
         double var8 = 0.0;

         for (int var10 = 0; var10 < this.depth; var10++) {
            for (int var11 = 0; var11 < this.width; var11++) {
               if (this.cells[var10 * this.width + var11] == 1) {
                  double var12 = (this.x0 + var11 + 0.5) * 4.0;
                  double var14 = (this.z0 + var10 + 0.5) * 4.0;
                  double var16 = this.count(var12, var14, var5 * 0.9) / (Math.hypot(var12 - var1, var14 - var3) + 10.0);
                  if (var16 > var8) {
                     var8 = var16;
                     var7 = new int[]{(int)Math.floor(var12), (int)Math.floor(var14)};
                  }
               }
            }
         }

         return var7;
      }
   }

   private int count(double var1, double var3, double var5) {
      int var7 = 0;
      int var8 = (int)Math.ceil(var5 / 4.0);
      int var9 = (int)Math.floor(var1 / 4.0) - this.x0;
      int var10 = (int)Math.floor(var3 / 4.0) - this.z0;

      for (int var11 = Math.max(0, var10 - var8); var11 <= Math.min(this.depth - 1, var10 + var8); var11++) {
         for (int var12 = Math.max(0, var9 - var8); var12 <= Math.min(this.width - 1, var9 + var8); var12++) {
            double var13 = (this.x0 + var12 + 0.5) * 4.0 - var1;
            double var15 = (this.z0 + var11 + 0.5) * 4.0 - var3;
            if (this.cells[var11 * this.width + var12] == 1 && var13 * var13 + var15 * var15 <= var5 * var5) {
               var7++;
            }
         }
      }

      return var7;
   }

   double left(double var1, double var3) {
      double var5 = 0.0;

      for (int[] var8 : this.ahead()) {
         var5 += Math.abs(var8[0] - var1) + Math.abs(var8[1] - var3);
         var1 = var8[0];
         var3 = var8[1];
      }

      return var5;
   }

   record o(int minX, int minZ, int maxX, int maxZ) {
      boolean contains(double var1, double var3) {
         return var1 >= this.minX && var1 < this.maxX + 1 && var3 >= this.minZ && var3 < this.maxZ + 1;
      }

      double middleX() {
         return (this.minX + this.maxX + 1) / 2.0;
      }

      double middleZ() {
         return (this.minZ + this.maxZ + 1) / 2.0;
      }
   }

   interface r {
      boolean at(int var1, int var2);
   }
}
