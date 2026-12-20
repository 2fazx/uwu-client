package dev.uwuclient.packages.duels.o_.h;

import net.minecraft.class_238;
import net.minecraft.class_243;

record e(int axes, double risk, double blocking) {
   static final double SURE = 0.97;

   static boolean straightDown(class_243 var0, class_238 var1) {
      return var0.field_1351 > var1.field_1325
         && var0.field_1352 > var1.field_1323 + 0.05
         && var0.field_1352 < var1.field_1320 - 0.05
         && var0.field_1350 > var1.field_1321 + 0.05
         && var0.field_1350 < var1.field_1324 - 0.05;
   }

   static boolean crouchForAxe(class_238 var0, class_243 var1, double var2, double var4) {
      return var2 > 0.0
         && var1.field_1351 > var0.field_1325
         && var0.method_49271(var1) > var4 * var4
         && var0.method_49271(var1.method_1031(0.0, -var2, 0.0)) <= var4 * var4;
   }

   static e plan(int var0, double var1, double var3, double var5, double var7) {
      int var9 = 0;
      double var10 = chance(var3, var5, var1, var1 - var7);

      for (int var12 = 1; var12 < var0; var12++) {
         double var13 = 50.0 * var12;
         double var15 = chance(var3, var5, var1 - var13, var1 - var13 + 50.0);
         if (var15 < var10 - 1.0E-9) {
            var10 = var15;
            var9 = var12;
         }
      }

      return new e(var9, var10, chance(var3, var5, var1, Double.POSITIVE_INFINITY));
   }

   static double chance(double var0, double var2, double var4, double var6) {
      return Math.max(0.0, Math.min(var2, var6) - Math.max(var0, var4)) / Math.max(1.0E-6, var2 - var0);
   }

   boolean sureAxe() {
      return this.blocking >= 0.97;
   }

}
