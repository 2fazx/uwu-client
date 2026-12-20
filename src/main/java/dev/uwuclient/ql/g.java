package dev.uwuclient.ql;

final class g {
   static final int CAPACITY = 2048;
   static final double SPACING = 0.08;
   static final double BREAK = 8.0;
   static final int MAX_FILL = 96;
   private final double[] x = new double[2048];
   private final double[] y = new double[2048];
   private final double[] z = new double[2048];
   private final double[] time = new double[2048];
   private final double[] odo = new double[2048];
   private final boolean[] runStart = new boolean[2048];
   private int start;
   private int count;
   private boolean hasHead;
   private double headX;
   private double headY;
   private double headZ;
   private double headTime;

   void follow(double var1, double var3, double var5, double var7) {
      if (!this.hasHead) {
         this.hasHead = true;
         this.moveHead(var1, var3, var5, var7);
         this.push(var1, var3, var5, var7, 0.0, true);
      } else {
         double var9 = var1 - this.headX;
         double var11 = var3 - this.headY;
         double var13 = var5 - this.headZ;
         double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
         if (var15 > 8.0) {
            this.moveHead(var1, var3, var5, var7);
            this.push(var1, var3, var5, var7, this.odo(this.count - 1), true);
         } else {
            if (var15 > 1.0E-4) {
               this.moveHead(var1, var3, var5, var7);
            }

            int var17 = this.index(this.count - 1);
            double var18 = this.x[var17];
            double var20 = this.y[var17];
            double var22 = this.z[var17];
            double var24 = this.time[var17];
            double var26 = this.odo[var17];
            double var28 = var1 - var18;
            double var30 = var3 - var20;
            double var32 = var5 - var22;
            double var34 = Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
            if (!(var34 < 0.08)) {
               int var36 = (int)Math.min(var34 / 0.08, 96.0);
               double var37 = var36 == 96 ? var34 / var36 : 0.08;

               for (int var39 = 1; var39 <= var36; var39++) {
                  double var40 = var39 * var37 / var34;
                  this.push(var18 + var28 * var40, var20 + var30 * var40, var22 + var32 * var40, var24 + (var7 - var24) * var40, var26 + var39 * var37, false);
               }
            }
         }
      }
   }

   void trim(double var1, double var3) {
      while (this.count > 1 && var1 - this.time[this.index(1)] > var3) {
         this.start = (this.start + 1) % 2048;
         this.count--;
      }
   }

   boolean visible(double var1, double var3) {
      return this.hasHead && var1 - this.headTime < var3;
   }

   void clear() {
      this.start = 0;
      this.count = 0;
      this.hasHead = false;
   }

   private void moveHead(double var1, double var3, double var5, double var7) {
      this.headX = var1;
      this.headY = var3;
      this.headZ = var5;
      this.headTime = var7;
   }

   private void push(double var1, double var3, double var5, double var7, double var9, boolean var11) {
      if (this.count == 2048) {
         this.start = (this.start + 1) % 2048;
         this.count--;
      }

      int var12 = this.index(this.count);
      this.x[var12] = var1;
      this.y[var12] = var3;
      this.z[var12] = var5;
      this.time[var12] = var7;
      this.odo[var12] = var9;
      this.runStart[var12] = var11 || this.count == 0;
      this.count++;
   }

   private int index(int var1) {
      return (this.start + var1) % 2048;
   }

   int count() {
      return this.count;
   }

   double x(int var1) {
      return this.x[this.index(var1)];
   }

   double y(int var1) {
      return this.y[this.index(var1)];
   }

   double z(int var1) {
      return this.z[this.index(var1)];
   }

   double time(int var1) {
      return this.time[this.index(var1)];
   }

   double odo(int var1) {
      return this.odo[this.index(var1)];
   }

   boolean runStart(int var1) {
      return this.runStart[this.index(var1)];
   }

   boolean hasHead() {
      return this.hasHead;
   }

   double headX() {
      return this.headX;
   }

   double headY() {
      return this.headY;
   }

   double headZ() {
      return this.headZ;
   }

   double headTime() {
      return this.headTime;
   }

   double headOdo() {
      if (this.count == 0) {
         return 0.0;
      } else {
         int var1 = this.index(this.count - 1);
         double var2 = this.headX - this.x[var1];
         double var4 = this.headY - this.y[var1];
         double var6 = this.headZ - this.z[var1];
         return this.odo[var1] + Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      }
   }
}
