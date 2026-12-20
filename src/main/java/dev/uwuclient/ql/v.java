package dev.uwuclient.ql;

final class v {
   final g path = new g();
   final p motes = new p();
   private float speed;
   private double lastX;
   private double lastY;
   private double lastZ;
   private boolean placed;
   private float owed;
   private int random;
   boolean seen;
   private double groundY = Double.NaN;

   v(int var1) {
      this.random = var1 * 625341585 | 1;
   }

   void follow(double var1, double var3, double var5, double var7, float var9, y var10, int[] var11, float var12, float var13) {
      if (this.placed && var9 > 0.0F) {
         double var14 = var1 - this.lastX;
         double var16 = var3 - this.lastY;
         double var18 = var5 - this.lastZ;
         float var20 = (float)Math.sqrt(var14 * var14 + var16 * var16 + var18 * var18);
         float var21 = var20 > 8.0 ? 0.0F : var20 / var9;
         this.speed = this.speed + (var21 - this.speed) * (1.0F - (float)Math.exp(-var9 * 10.0F));
      }

      double var22 = this.placed ? this.lastX : var1;
      double var23 = this.placed ? this.lastY : var3;
      double var24 = this.placed ? this.lastZ : var5;
      this.placed = true;
      this.lastX = var1;
      this.lastY = var3;
      this.lastZ = var5;
      this.path.follow(var1, var3, var5, var7);
      this.path.trim(var7, var13);
      this.motes.update(var9);
      if (var9 > 0.0F && var10 == y.STARDUST) {
         this.leaveMotes(var22, var23, var24, var1, var3, var5, var9, var11, var12, var13);
      }
   }

   double ground(boolean var1, double var2, double var4) {
      if (var1 || Double.isNaN(this.groundY)) {
         this.groundY = var1 ? var2 : var4;
      } else if (var4 < this.groundY) {
         this.groundY = var4;
      }

      float var6 = w.smoothstep(1.3F, 2.6F, (float)(var4 - this.groundY));
      return this.groundY + (var4 - this.groundY) * var6;
   }

   void idle(double var1, float var3, float var4) {
      this.path.trim(var1, var4);
      this.motes.update(var3);
      this.placed = false;
      this.speed = 0.0F;
   }

   boolean finished(double var1, float var3) {
      return !this.path.visible(var1, var3) && this.motes.count() == 0;
   }

   void clear() {
      this.path.clear();
      this.motes.clear();
      this.placed = false;
      this.speed = 0.0F;
      this.owed = 0.0F;
      this.groundY = Double.NaN;
   }

   float speed() {
      return this.speed;
   }

   private void leaveMotes(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int[] var14, float var15, float var16) {
      float var17 = Math.min(this.speed, 12.0F);
      if (!(var17 < 0.4F)) {
         this.owed += var17 * 6.5F * var13;
         int var18 = Math.min((int)this.owed, 24);
         this.owed = this.owed - (int)this.owed;

         for (int var19 = 0; var19 < var18; var19++) {
            float var20 = this.next();
            double var21 = var1 + (var7 - var1) * var20;
            double var23 = var3 + (var9 - var3) * var20;
            double var25 = var5 + (var11 - var5) * var20;
            float var27 = this.next() * (float) (Math.PI * 2);
            float var28 = (float)Math.sqrt(this.next()) * 0.3F * var15;
            float var29 = this.next();
            var29 = var29 * var29 * 1.05F * var15;
            float var30 = (0.09F + 0.07F * this.next() * this.next()) * var15;
            float var31 = 0.22F;
            this.motes
               .spawn(
                  var21 + Math.cos(var27) * var28,
                  var23 + 0.05 + var29,
                  var25 + Math.sin(var27) * var28,
                  (this.next() - 0.5F) * var31,
                  0.12F + 0.22F * this.next(),
                  (this.next() - 0.5F) * var31,
                  0.04F + 0.08F * this.next(),
                  (0.6F + 0.5F * this.next()) * var16,
                  var30,
                  this.next(),
                  this.color(var14)
               );
         }
      }
   }

   private int color(int[] var1) {
      float var2 = this.next();
      int var3 = var2 < 0.42F ? var1[0] : (var2 < 0.8F ? var1[1] : var1[2]);
      float var4 = this.next() * this.next() * 0.4F;
      int var5 = var3 >> 16 & 0xFF;
      int var6 = var3 >> 8 & 0xFF;
      int var7 = var3 & 0xFF;
      var5 += (int)((255 - var5) * var4);
      var6 += (int)((255 - var6) * var4);
      var7 += (int)((255 - var7) * var4);
      return var5 << 16 | var6 << 8 | var7;
   }

   private float next() {
      int var1 = this.random;
      var1 ^= var1 << 13;
      var1 ^= var1 >>> 17;
      var1 ^= var1 << 5;
      this.random = var1;
      return (var1 >>> 8) / 1.6777216E7F;
   }
}
