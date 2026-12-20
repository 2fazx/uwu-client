package dev.uwuclient.e;

final class z {
   static final float LEFT = -0.9F;
   static final float RIGHT = 0.9F;
   static final float BOTTOM = -0.94F;
   static final float TOP = 0.82F;
   static final float SIDES = 0.72F;
   static final float SLANT = 0.26F;
   static final float LOST = 0.45F;
   static final int MAX_OBSTACLES = 48;
   static final int MAX_WRITTEN = 8;
   private final float[] obstacles = new float[240];
   private int obstacleCount;
   private final float[] written = new float[40];
   private int writtenCount;
   private float lastX = Float.NaN;
   private float lastY = Float.NaN;

   void clear() {
      this.obstacleCount = 0;
      this.writtenCount = 0;
   }

   void obstacle(float var1, float var2, float var3, float var4, float var5) {
      if (this.obstacleCount < 48 && !(var3 <= var1) && !(var4 <= var2) && !(var5 <= 0.0F)) {
         int var6 = this.obstacleCount++ * 5;
         this.obstacles[var6] = var1;
         this.obstacles[var6 + 1] = var2;
         this.obstacles[var6 + 2] = var3;
         this.obstacles[var6 + 3] = var4;
         this.obstacles[var6 + 4] = var5;
      }
   }

   void written(z.s var1, float var2) {
      if (this.writtenCount < 8 && var1.valid() && !(var2 <= 0.0F)) {
         int var3 = this.writtenCount++ * 5;
         this.written[var3] = var1.x0;
         this.written[var3 + 1] = var1.y0;
         this.written[var3 + 2] = var1.x1;
         this.written[var3 + 3] = var1.y1;
         this.written[var3 + 4] = var2;
      }
   }

   void last(float var1, float var2) {
      this.lastX = var1;
      this.lastY = var2;
   }

   void forgetLast() {
      this.lastX = Float.NaN;
      this.lastY = Float.NaN;
   }

   boolean hasLast() {
      return !Float.isNaN(this.lastX);
   }

   float lastX() {
      return this.lastX;
   }

   int obstacleCount() {
      return this.obstacleCount;
   }

   float score(z.s var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = Math.max(1.0E-4F, var1.area());
      float var9 = 1.0F;
      var9 -= 3.0F * (1.0F - inside(var1));
      var9 -= 1.5F * (1.0F - var1.overlap(-0.72F, -1.0F, 0.72F, 1.0F) / var8);
      var9 -= this.covered(var1);
      if (this.hasLast()) {
         float var10 = var1.centerX();
         float var11 = var1.centerY();
         float var12 = (float)Math.hypot(var10 - this.lastX, (var11 - this.lastY) * 0.8F);
         var9 += 0.5F * Math.min(1.0F, var12 / 0.55F);
         if (this.lastX < -0.12F && var10 > 0.05F || this.lastX > 0.12F && var10 < -0.05F) {
            var9 += 0.08F;
         }
      }

      var9 -= 2.2F * (1.0F - clamp01(var5));
      var9 -= 1.0F * (1.0F - clamp01(var6));
      var9 -= (var2 < var3 ? 0.25F : 0.14F) * Math.abs(var2 - var3);
      var9 -= 5.0F * Math.max(0.0F, 0.26F - var4);
      var9 -= 0.3F * Math.abs(var1.centerX());
      float var21 = var1.x1 - var1.x0;
      if (var21 > 1.6F) {
         var9 -= 2.0F * (var21 - 1.6F);
      }

      return var9 + var7;
   }

   float covered(z.s var1) {
      float var2 = Math.max(1.0E-4F, var1.area());
      float var3 = 0.0F;

      for (int var4 = 0; var4 < this.obstacleCount; var4++) {
         int var5 = var4 * 5;
         var3 += this.obstacles[var5 + 4]
            * var1.overlap(this.obstacles[var5], this.obstacles[var5 + 1], this.obstacles[var5 + 2], this.obstacles[var5 + 3])
            / var2;
      }

      for (int var6 = 0; var6 < this.writtenCount; var6++) {
         int var7 = var6 * 5;
         var3 += 4.0F
            * this.written[var7 + 4]
            * var1.overlap(this.written[var7], this.written[var7 + 1], this.written[var7 + 2], this.written[var7 + 3])
            / var2;
      }

      return var3;
   }

   static float inside(z.s var0) {
      float var1 = var0.area();
      return var1 <= 0.0F ? 0.0F : var0.overlap(-0.9F, -0.94F, 0.9F, 0.82F) / var1;
   }

   static float shown(z.s var0) {
      float var1 = var0.area();
      return var1 <= 0.0F ? 0.0F : var0.overlap(-1.0F, -1.0F, 1.0F, 1.0F) / var1;
   }

   static float hash(long var0) {
      long var2 = var0 * -7046029254386353131L + 7146057691288625177L;
      var2 = (var2 ^ var2 >>> 30) * -4658895280553007687L;
      var2 = (var2 ^ var2 >>> 27) * -7723592293110705685L;
      var2 ^= var2 >>> 31;
      return (float)(var2 >>> 40) / 1.6777216E7F;
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   static final class s {
      float x0;
      float y0;
      float x1;
      float y1;

      z.s set(float var1, float var2, float var3, float var4) {
         this.x0 = var1;
         this.y0 = var2;
         this.x1 = var3;
         this.y1 = var4;
         return this;
      }

      z.s set(z.s var1) {
         return this.set(var1.x0, var1.y0, var1.x1, var1.y1);
      }

      z.s empty() {
         return this.set(Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE);
      }

      z.s add(float var1, float var2) {
         this.x0 = Math.min(this.x0, var1);
         this.y0 = Math.min(this.y0, var2);
         this.x1 = Math.max(this.x1, var1);
         this.y1 = Math.max(this.y1, var2);
         return this;
      }

      boolean valid() {
         return this.x1 > this.x0 && this.y1 > this.y0;
      }

      float area() {
         return Math.max(0.0F, this.x1 - this.x0) * Math.max(0.0F, this.y1 - this.y0);
      }

      float centerX() {
         return (this.x0 + this.x1) / 2.0F;
      }

      float centerY() {
         return (this.y0 + this.y1) / 2.0F;
      }

      float overlap(float var1, float var2, float var3, float var4) {
         float var5 = Math.min(this.x1, var3) - Math.max(this.x0, var1);
         float var6 = Math.min(this.y1, var4) - Math.max(this.y0, var2);
         return var5 > 0.0F && var6 > 0.0F ? var5 * var6 : 0.0F;
      }

      boolean onScreen() {
         return this.x1 > -1.0F && this.x0 < 1.0F && this.y1 > -1.0F && this.y0 < 1.0F;
      }
   }
}
