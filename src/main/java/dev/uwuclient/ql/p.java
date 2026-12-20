package dev.uwuclient.ql;

final class p {
   static final int CAPACITY = 768;
   private static final float DRAG = 1.6F;
   private final double[] x = new double[768];
   private final double[] y = new double[768];
   private final double[] z = new double[768];
   private final float[] vx = new float[768];
   private final float[] vy = new float[768];
   private final float[] vz = new float[768];
   private final float[] lift = new float[768];
   private final float[] age = new float[768];
   private final float[] life = new float[768];
   private final float[] size = new float[768];
   private final float[] phase = new float[768];
   private final int[] color = new int[768];
   private int count;

   void spawn(double var1, double var3, double var5, float var7, float var8, float var9, float var10, float var11, float var12, float var13, int var14) {
      if (this.count != 768) {
         int var15 = this.count++;
         this.x[var15] = var1;
         this.y[var15] = var3;
         this.z[var15] = var5;
         this.vx[var15] = var7;
         this.vy[var15] = var8;
         this.vz[var15] = var9;
         this.lift[var15] = var10;
         this.age[var15] = 0.0F;
         this.life[var15] = var11;
         this.size[var15] = var12;
         this.phase[var15] = var13;
         this.color[var15] = var14;
      }
   }

   void update(float var1) {
      if (!(var1 <= 0.0F)) {
         float var2 = (float)Math.exp(-1.6F * var1);

         for (int var3 = 0; var3 < this.count; var3++) {
            this.age[var3] = this.age[var3] + var1;
            if (this.age[var3] >= this.life[var3]) {
               this.remove(var3--);
            } else {
               this.vx[var3] = this.vx[var3] * var2;
               this.vz[var3] = this.vz[var3] * var2;
               this.vy[var3] = this.vy[var3] * var2 + this.lift[var3] * var1;
               this.x[var3] = this.x[var3] + this.vx[var3] * var1;
               this.y[var3] = this.y[var3] + this.vy[var3] * var1;
               this.z[var3] = this.z[var3] + this.vz[var3] * var1;
            }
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
         this.lift[var1] = this.lift[var2];
         this.age[var1] = this.age[var2];
         this.life[var1] = this.life[var2];
         this.size[var1] = this.size[var2];
         this.phase[var1] = this.phase[var2];
         this.color[var1] = this.color[var2];
      }
   }

   void clear() {
      this.count = 0;
   }

   int count() {
      return this.count;
   }

   double x(int var1) {
      return this.x[var1];
   }

   double y(int var1) {
      return this.y[var1];
   }

   double z(int var1) {
      return this.z[var1];
   }

   float progress(int var1) {
      return this.age[var1] / this.life[var1];
   }

   float size(int var1) {
      return this.size[var1];
   }

   float phase(int var1) {
      return this.phase[var1];
   }

   int color(int var1) {
      return this.color[var1];
   }
}
