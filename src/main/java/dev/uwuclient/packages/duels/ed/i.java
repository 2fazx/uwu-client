package dev.uwuclient.packages.duels.ed;

import net.minecraft.class_3532;

final class i {
   static final double BASE = 0.4;
   static final double SPRINT = 0.5;

   private i() {
   }

   static void push(double[] var0, double var1, double var3, double var5, boolean var7, double var8) {
      var1 *= 1.0 - var8;
      if (!(var1 <= 0.0)) {
         if (var3 * var3 + var5 * var5 < 1.0E-5F) {
            var3 = 0.001;
            var5 = 0.0;
         }

         double var10 = Math.sqrt(var3 * var3 + var5 * var5);
         double var12 = var3 / var10 * var1;
         double var14 = var5 / var10 * var1;
         var0[0] = var0[0] / 2.0 - var12;
         var0[1] = var7 ? Math.min(0.4, var0[1] / 2.0 + var1) : var0[1];
         var0[2] = var0[2] / 2.0 - var14;
      }
   }

   static void hit(double[] var0, double var1, double var3, double var5, double var7, float var9, double var10, boolean var12, double var13) {
      push(var0, 0.4, var1 - var5, var3 - var7, var12, var13);
      if (var10 > 0.0) {
         float var15 = var9 * (float) (Math.PI / 180.0);
         push(var0, var10, class_3532.method_15374(var15), -class_3532.method_15362(var15), var12, var13);
      }
   }

   static float yawOf(double var0, double var2) {
      return (float)(class_3532.method_15349(var2, var0) * 180.0F / (float)Math.PI) - 90.0F;
   }

}
