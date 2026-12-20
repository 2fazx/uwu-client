package dev.uwuclient.packages.duels.ed;

import java.util.Arrays;

final class h {
   static final int LINE = 0;
   static final int BEAD = 1;
   static final int RING = 2;
   static final int FLOATS = 20;
   private static final int PIECES = 3;
   private final float[] v = new float[20];

   void line(float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, int var6, float var7, float var8, float var9, float var10, h.k var11) {
      if (var6 >= 2) {
         float var12 = 0.0F;
         float var13 = var1[0];
         float var14 = var2[0];
         float var15 = var3[0];
         float var16 = var4[0] * fade(0.0F, var9);
         float var17 = var5[0];

         for (int var18 = 0; var18 < var6 - 1; var18++) {
            int var19 = Math.max(0, var18 - 1);
            int var20 = var18 + 1;
            int var21 = Math.min(var6 - 1, var18 + 2);

            for (int var22 = 1; var22 <= 3; var22++) {
               float var23 = var22 / 3.0F;
               float var24 = curve(var1[var19], var1[var18], var1[var20], var1[var21], var23);
               float var25 = curve(var2[var19], var2[var18], var2[var20], var2[var21], var23);
               float var26 = curve(var3[var19], var3[var18], var3[var20], var3[var21], var23);
               float var27 = var24 - var13;
               float var28 = var25 - var14;
               float var29 = var26 - var15;
               float var30 = (float)Math.sqrt(var27 * var27 + var28 * var28 + var29 * var29);
               if (!(var30 < 1.0E-4F) || var22 >= 3) {
                  float var31 = var12 + var30;
                  float var32 = (var4[var18] + (var4[var20] - var4[var18]) * var23) * fade(var31, var9);
                  float var33 = var5[var18] + (var5[var20] - var5[var18]) * var23;
                  if (var16 > 0.002F || var32 > 0.002F) {
                     this.piece(var13, var14, var15, var24, var25, var26, var7, var8, var16, var32, var17, var33, var12, var31, var10, var11);
                  }

                  var13 = var24;
                  var14 = var25;
                  var15 = var26;
                  var16 = var32;
                  var17 = var33;
                  var12 = var31;
               }
            }
         }
      }
   }

   private static float fade(float var0, float var1) {
      if (var1 <= 0.0F) {
         return 1.0F;
      } else {
         float var2 = Math.min(1.0F, var0 / var1);
         return var2 * var2 * (3.0F - 2.0F * var2);
      }
   }

   private static float curve(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return 0.5F
         * (2.0F * var1 + (-var0 + var2) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (-var0 + 3.0F * var1 - 3.0F * var2 + var3) * var6);
   }

   private void piece(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      h.k var16
   ) {
      float[] var17 = this.v;
      var17[0] = var1;
      var17[1] = var2;
      var17[2] = var3;
      var17[3] = 0.0F;
      var17[4] = var4;
      var17[5] = var5;
      var17[6] = var6;
      var17[7] = 0.0F;
      var17[8] = var7;
      var17[9] = var7;
      var17[10] = var8;
      var17[11] = var8;
      var17[12] = var9;
      var17[13] = var10;
      var17[14] = var11;
      var17[15] = var12;
      var17[16] = var13;
      var17[17] = var14;
      var17[18] = var15;
      var17[19] = var15;

      for (int var18 = 0; var18 < 4; var18++) {
         var16.vertex(var17);
      }
   }

   void bead(float var1, float var2, float var3, float var4, float var5, float var6, float var7, h.k var8) {
      if (!(var6 <= 0.002F)) {
         float[] var9 = this.v;
         Arrays.fill(var9, 0.0F);
         var9[0] = var1;
         var9[1] = var2;
         var9[2] = var3;
         var9[3] = 1.0F;
         var9[4] = var4;
         var9[5] = var5;
         var9[12] = var6;
         var9[13] = var7;

         for (int var10 = 0; var10 < 4; var10++) {
            var8.vertex(var9);
         }
      }
   }

   void ring(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, h.k var10) {
      if (!(var6 <= 0.002F)) {
         float[] var11 = this.v;
         Arrays.fill(var11, 0.0F);
         var11[0] = var1;
         var11[1] = var2;
         var11[2] = var3;
         var11[3] = 2.0F;
         var11[4] = var4;
         var11[5] = var5;
         var11[8] = var4 * (1.0F + 0.9F * var8) + Math.max(var4 * 0.6F, 0.15F) + var5 * 4.0F;
         var11[12] = var6;
         var11[13] = var7;
         var11[14] = var8;
         var11[15] = var9;

         for (int var12 = 0; var12 < 4; var12++) {
            var10.vertex(var11);
         }
      }
   }

interface k {
      void vertex(float[] var1);

}
}
