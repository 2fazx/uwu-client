package dev.uwuclient.h;

import net.minecraft.class_243;

final class l {
   private static final int TRUST = 10;
   private static final int FADE = 20;
   private class_243 previous;
   private class_243 velocity = class_243.field_1353;
   private int stillTicks;

   void observe(class_243 var1) {
      class_243 var2 = this.previous;
      this.previous = var1;
      if (var2 != null && !(var1.method_1025(var2) > 64.0)) {
         class_243 var3 = var1.method_1020(var2);
         this.stillTicks = var3.method_37268() < 1.0E-6 ? this.stillTicks + 1 : 0;
         double var4 = var3.field_1352 * this.velocity.field_1352 + var3.field_1350 * this.velocity.field_1350 < 0.0 ? 1.0 : 0.65;
         double var6 = this.stillTicks >= 2 ? 0.0 : this.velocity.field_1352 + (var3.field_1352 - this.velocity.field_1352) * var4;
         double var8 = this.stillTicks >= 2 ? 0.0 : this.velocity.field_1350 + (var3.field_1350 - this.velocity.field_1350) * var4;
         this.velocity = new class_243(var6, var3.field_1351, var8);
      } else {
         this.velocity = class_243.field_1353;
         this.stillTicks = 0;
      }
   }

   class_243 velocity() {
      return this.velocity;
   }

   class_243 predict(class_243 var1, int var2, boolean var3, boolean var4, double var5) {
      int var7 = Math.max(0, Math.min(var2, 160));
      double var8 = carried(var7);
      double var10 = var1.field_1351;
      if (!var3 && var7 > 0) {
         if (var4) {
            var10 += this.velocity.field_1351 * var8;
         } else {
            double var12 = this.velocity.field_1351;

            for (int var14 = 0; var14 < var7; var14++) {
               var12 = (var12 - 0.08) * 0.98F;
               var10 += var12;
               if (var10 <= var5) {
                  var10 = var5;
                  break;
               }
            }
         }

         var10 = Math.max(var5, var10);
      }

      return new class_243(var1.field_1352 + this.velocity.field_1352 * var8, var10, var1.field_1350 + this.velocity.field_1350 * var8);
   }

   private static double carried(int var0) {
      if (var0 <= 10) {
         return var0;
      } else {
         int var1 = Math.min(var0 - 10, 20);
         return 10 + var1 - var1 * var1 / 40.0;
      }
   }
}
