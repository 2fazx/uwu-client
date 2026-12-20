package dev.uwuclient.oi;

final class n implements l.z {
   private static final int CAPACITY = 512;
   private static final double SPACING = 0.004;
   private static final double JUMP = 4.0;
   static final float COME = 1.1F;
   static final float GO = 0.7F;
   private final double[] time = new double[512];
   private final double[] xs = new double[512];
   private final double[] ys = new double[512];
   private final double[] zs = new double[512];
   private int newest = -1;
   private int count;
   private double camX;
   private double camY;
   private double camZ;
   private float height = 1.8F;
   private float width = 1.0F;
   private boolean sized;
   float presence;
   boolean seen;

   void follow(double var1, double var3, double var5, double var7, float var9, float var10, float var11) {
      if (this.count > 0) {
         int var12 = this.newest;
         double var13 = var3 - this.xs[var12];
         double var15 = var5 - this.ys[var12];
         double var17 = var7 - this.zs[var12];
         if (var13 * var13 + var15 * var15 + var17 * var17 > 16.0) {
            this.count = 0;
         }
      }

      if (this.count >= 2 && var1 - this.time[this.before(this.newest)] < 0.004) {
         this.put(this.newest, var1, var3, var5, var7);
      } else {
         this.newest = (this.newest + 1) % 512;
         this.count = Math.min(this.count + 1, 512);
         this.put(this.newest, var1, var3, var5, var7);
      }

      if (!this.sized) {
         this.sized = true;
         this.height = var9;
         this.width = var10;
      } else {
         float var19 = 1.0F - (float)Math.exp(-var11 * 10.0F);
         this.height = this.height + (var9 - this.height) * var19;
         this.width = this.width + (var10 - this.width) * var19;
      }
   }

   void come(boolean var1, float var2) {
      this.presence = var1 ? Math.min(1.0F, this.presence + var2 / 1.1F) : Math.max(0.0F, this.presence - var2 / 0.7F);
   }

   void from(double var1, double var3, double var5) {
      this.camX = var1;
      this.camY = var3;
      this.camZ = var5;
   }

   private void put(int var1, double var2, double var4, double var6, double var8) {
      this.time[var1] = var2;
      this.xs[var1] = var4;
      this.ys[var1] = var6;
      this.zs[var1] = var8;
   }

   private int before(int var1) {
      return (var1 - 1 + 512) % 512;
   }

   @Override
   public void feet(float var1, float[] var2) {
      if (this.count == 0) {
         var2[0] = var2[1] = var2[2] = 0.0F;
      } else {
         int var3 = this.newest;
         double var4 = this.time[var3] - var1;
         if (!(var1 <= 0.0F) && this.count != 1 && !(var4 >= this.time[var3])) {
            int var6 = (this.newest - this.count + 1 + 512) % 512;
            if (var4 <= this.time[var6]) {
               this.write(var6, var6, 0.0, var2);
            } else {
               int var7 = 0;
               int var8 = this.count - 1;

               while (var8 - var7 > 1) {
                  int var9 = var7 + var8 >>> 1;
                  if (this.time[(var6 + var9) % 512] <= var4) {
                     var7 = var9;
                  } else {
                     var8 = var9;
                  }
               }

               int var13 = (var6 + var7) % 512;
               int var10 = (var6 + var8) % 512;
               double var11 = this.time[var10] - this.time[var13];
               this.write(var13, var10, var11 > 1.0E-9 ? (var4 - this.time[var13]) / var11 : 1.0, var2);
            }
         } else {
            this.write(var3, var3, 0.0, var2);
         }
      }
   }

   private void write(int var1, int var2, double var3, float[] var5) {
      var5[0] = (float)(this.xs[var1] + (this.xs[var2] - this.xs[var1]) * var3 - this.camX);
      var5[1] = (float)(this.ys[var1] + (this.ys[var2] - this.ys[var1]) * var3 - this.camY);
      var5[2] = (float)(this.zs[var1] + (this.zs[var2] - this.zs[var1]) * var3 - this.camZ);
   }

   @Override
   public float height() {
      return this.height;
   }

   @Override
   public float width() {
      return this.width;
   }

   void forget() {
      this.count = 0;
      this.newest = -1;
   }

   double span() {
      return this.count < 2 ? 0.0 : this.time[this.newest] - this.time[(this.newest - this.count + 1 + 512) % 512];
   }
}
