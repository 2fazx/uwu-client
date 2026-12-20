package dev.uwuclient.oh;

final class w {
   private final int[] perm = new int[512];
   private final float[] gradX = new float[256];
   private final float[] gradY = new float[256];

   w(long var1) {
      int[] var3 = new int[256];
      int var4 = 0;

      while (var4 < 256) {
         var3[var4] = var4++;
      }

      long var9 = var1;

      for (int var6 = 255; var6 > 0; var6--) {
         var9 = mix(var9 + var6);
         int var7 = Math.floorMod(var9, var6 + 1);
         int var8 = var3[var6];
         var3[var6] = var3[var7];
         var3[var7] = var8;
      }

      for (int var10 = 0; var10 < 512; var10++) {
         this.perm[var10] = var3[var10 & 0xFF];
      }

      for (int var11 = 0; var11 < 256; var11++) {
         double var12 = unit(mix(var1 * 31L + var11)) * Math.PI * 2.0;
         this.gradX[var11] = (float)Math.cos(var12);
         this.gradY[var11] = (float)Math.sin(var12);
      }
   }

   float noise(float var1, float var2) {
      int var3 = floor(var1);
      int var4 = floor(var2);
      float var5 = var1 - var3;
      float var6 = var2 - var4;
      int var7 = var3 & 0xFF;
      int var8 = var4 & 0xFF;
      float var9 = fade(var5);
      float var10 = fade(var6);
      float var11 = this.dot(this.perm[var7 + this.perm[var8]], var5, var6);
      float var12 = this.dot(this.perm[var7 + 1 + this.perm[var8]], var5 - 1.0F, var6);
      float var13 = this.dot(this.perm[var7 + this.perm[var8 + 1]], var5, var6 - 1.0F);
      float var14 = this.dot(this.perm[var7 + 1 + this.perm[var8 + 1]], var5 - 1.0F, var6 - 1.0F);
      float var15 = var11 + var9 * (var12 - var11);
      float var16 = var13 + var9 * (var14 - var13);
      return (var15 + var10 * (var16 - var15)) * 1.41F;
   }

   float fbm(float var1, float var2, int var3) {
      float var4 = 0.0F;
      float var5 = 1.0F;
      float var6 = 0.0F;
      float var7 = 1.0F;

      for (int var8 = 0; var8 < var3; var8++) {
         var4 += this.noise(var1 * var7 + var8 * 17.3F, var2 * var7 - var8 * 9.1F) * var5;
         var6 += var5;
         var5 *= 0.5F;
         var7 *= 2.03F;
      }

      return var4 / var6;
   }

   private float dot(int var1, float var2, float var3) {
      return this.gradX[var1] * var2 + this.gradY[var1] * var3;
   }

   private static float fade(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private static int floor(float var0) {
      int var1 = (int)var0;
      return var0 < var1 ? var1 - 1 : var1;
   }

   static long mix(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   static float unit(long var0) {
      return (float)(mix(var0) >>> 40) / 1.6777216E7F;
   }

   static float hash(long var0, int var2, int var3, int var4, int var5) {
      return unit(var0 ^ var2 * -7046029254386353131L ^ var3 * -4417276706812531889L ^ var4 * 1609587929392839161L ^ var5 * 2870177450012600261L);
   }
}
