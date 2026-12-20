package dev.uwuclient.of;

import java.util.function.IntPredicate;

final class p {
   private p() {
   }

   static int chooseHotbar(int var0, int var1, IntPredicate var2) {
      return chooseHotbar(var0, -1, var1, var2);
   }

   static int chooseHotbar(int var0, int var1, int var2, IntPredicate var3) {
      if (var0 >= 0 && var0 <= 9) {
         if (var0 > 0) {
            return var3.test(var0 - 1) ? var0 - 1 : -1;
         } else if (var2 >= 0 && var2 < 9 && var3.test(var2)) {
            return var2;
         } else if (var1 >= 0 && var1 < 9 && var3.test(var1)) {
            return var1;
         } else {
            for (int var4 = 0; var4 < 9; var4++) {
               if (var3.test(var4)) {
                  return var4;
               }
            }

            return -1;
         }
      } else {
         return -1;
      }
   }

   static int choose(int var0, boolean var1, int var2, IntPredicate var3) {
      if (var0 >= 1 && var0 <= 36) {
         int var4 = var0 - 1;
         if ((var4 >= 9 || !var1) && var3.test(var4)) {
            return var4;
         }

         if (!var1) {
            return -1;
         }
      }

      for (int var5 = 9; var5 < 36; var5++) {
         if (var3.test(var5)) {
            return var5;
         }
      }

      if (var0 >= 1 && var0 <= 9 && var3.test(var0 - 1)) {
         return var0 - 1;
      } else {
         for (int var6 = 0; var6 < 9; var6++) {
            if (var6 != var2 && var3.test(var6)) {
               return var6;
            }
         }

         return var2 >= 0 && var2 < 9 && var3.test(var2) ? var2 : -1;
      }
   }

   static int chooseRefill(int var0, boolean var1, IntPredicate var2) {
      int var3 = var0 >= 10 && var0 <= 36 ? var0 - 1 : -1;

      for (int var4 = 9; var4 < 36; var4++) {
         if (var4 != var3 && var2.test(var4)) {
            return var4;
         }
      }

      return var3 >= 0 && var1 && var2.test(var3) ? var3 : -1;
   }

   static int menuSlot(int var0) {
      if (var0 >= 0 && var0 < 36) {
         return var0 < 9 ? 36 + var0 : var0;
      } else {
         throw new IllegalArgumentException("Invalid totem source slot");
      }
   }
}
