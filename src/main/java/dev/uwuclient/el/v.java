package dev.uwuclient.el;

final class v {
   static final int N = 1024;
   private static final float[] WINDOW = new float[1024];
   private static final float[] COS = new float[512];
   private static final float[] SIN = new float[512];
   private static final int[] REVERSE = new int[1024];
   private final float[] re = new float[1024];
   private final float[] im = new float[1024];
   private float peak = -30.0F;

   void bands(float[] var1, int var2, float[] var3, float var4) {
      for (int var5 = 0; var5 < 1024; var5++) {
         this.re[REVERSE[var5]] = var1[var5] * WINDOW[var5];
         this.im[REVERSE[var5]] = 0.0F;
      }

      for (byte var20 = 2; var20 <= 1024; var20 <<= 1) {
         int var6 = var20 >> 1;
         int var7 = 1024 / var20;

         for (byte var8 = 0; var8 < 1024; var8 += var20) {
            for (int var9 = 0; var9 < var6; var9++) {
               float var10 = COS[var9 * var7];
               float var11 = SIN[var9 * var7];
               int var12 = var8 + var9;
               int var13 = var12 + var6;
               float var14 = this.re[var13] * var10 - this.im[var13] * var11;
               float var15 = this.re[var13] * var11 + this.im[var13] * var10;
               this.re[var13] = this.re[var12] - var14;
               this.im[var13] = this.im[var12] - var15;
               this.re[var12] = this.re[var12] + var14;
               this.im[var12] = this.im[var12] + var15;
            }
         }
      }

      int var21 = var3.length;
      float var22 = -120.0F;
      double var23 = 70.0;
      double var24 = Math.min(14000.0, var2 * 0.45);

      for (int var25 = 0; var25 < var21; var25++) {
         double var27 = var23 * Math.pow(var24 / var23, (double)var25 / var21);
         double var28 = var23 * Math.pow(var24 / var23, (double)(var25 + 1) / var21);
         int var16 = Math.max(1, (int)Math.floor(var27 * 1024.0 / var2));
         int var17 = Math.max(var16 + 1, (int)Math.ceil(var28 * 1024.0 / var2));
         float var18 = 0.0F;

         for (int var19 = var16; var19 < var17 && var19 < 512; var19++) {
            var18 += this.re[var19] * this.re[var19] + this.im[var19] * this.im[var19];
         }

         float var29 = (float)(10.0 * Math.log10(var18 / (var17 - var16) / 65536.0 + 1.0E-12)) + var25 * 0.55F;
         var3[var25] = var29;
         var22 = Math.max(var22, var29);
      }

      this.peak = var22 > this.peak ? var22 : this.peak - 7.0F * var4;
      this.peak = Math.max(this.peak, -55.0F);

      for (int var26 = 0; var26 < var21; var26++) {
         var3[var26] = Math.max(0.0F, Math.min(1.0F, 1.0F - (this.peak - var3[var26]) / 34.0F));
      }
   }

   static {
      for (int var0 = 0; var0 < 1024; var0++) {
         WINDOW[var0] = (float)(0.5 - 0.5 * Math.cos((Math.PI * 2) * var0 / 1023.0));
         int var1 = 0;
         int var2 = 0;

         for (int var3 = var0; var2 < 10; var3 >>= 1) {
            var1 = var1 << 1 | var3 & 1;
            var2++;
         }

         REVERSE[var0] = var1;
      }

      for (int var4 = 0; var4 < 512; var4++) {
         COS[var4] = (float)Math.cos((Math.PI * 2) * var4 / 1024.0);
         SIN[var4] = (float)(-Math.sin((Math.PI * 2) * var4 / 1024.0));
      }
   }
}
