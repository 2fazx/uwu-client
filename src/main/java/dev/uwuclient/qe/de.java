package dev.uwuclient.qe;

import net.minecraft.class_10185;
import net.minecraft.class_3532;

final class de {
   private de() {
   }

   static class_10185 towards(double var0, double var2, double var4, double var6, float var8, boolean var9, boolean var10, boolean var11, class_10185 var12) {
      if (var9 && !var10) {
         var0 -= var4 * 1.2;
         var2 -= var6 * 1.2;
      }

      double var13 = var0 * var0 + var2 * var2;
      if (var13 < 0.0121) {
         return new class_10185(false, false, false, false, var11, false, false);
      } else {
         float var15 = class_3532.method_15393((float)Math.toDegrees(Math.atan2(-var0, var2)) - var8);
         int var16 = Math.round(var15 / 45.0F);
         if (var13 > 0.5625) {
            int var17 = (var12.comp_3159() ? 1 : 0) - (var12.comp_3160() ? 1 : 0);
            int var18 = (var12.comp_3162() ? 1 : 0) - (var12.comp_3161() ? 1 : 0);
            if (var17 != 0 || var18 != 0) {
               int var19 = (int)Math.round(Math.atan2(var18, var17) * 4.0 / Math.PI);
               if (Math.abs(class_3532.method_15393(var15 - var19 * 45.0F)) < 27.0F) {
                  var16 = var19;
               }
            }
         }

         int var20 = Math.abs(var16);
         boolean var21 = var20 > 0 && var20 < 4;
         return new class_10185(
            var20 <= 1,
            var20 >= 3,
            var21 && var16 < 0,
            var21 && var16 > 0,
            var11,
            false,
            var10 && var20 <= 1 && Math.abs(var15) < (var12.comp_3165() ? 42.0F : 35.0F)
         );
      }
   }
}
