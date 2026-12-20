package dev.uwuclient.qe;

interface q {
   byte AIR = 0;
   byte ROCK = 1;
   byte WOOD = 2;
   byte LOOSE = 3;
   byte SOFT = 4;
   byte TALL = 5;
   byte HARD = 6;
   byte KEEP = 7;
   byte WATER = 8;
   byte LAVA = 9;
   byte SHUT = 10;

   byte at(int var1, int var2, int var3);

   static boolean solid(byte var0) {
      return var0 >= 1 && var0 <= 7;
   }

   static boolean diggable(byte var0) {
      return var0 >= 1 && var0 <= 5;
   }

   static boolean takes(q var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      if (!var4) {
         return var0.at(var1, var2, var3) == 7;
      } else {
         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if ((var5 || a.odd) && var0.at(var1, var2 + var6, var3 + var7) == 7 || (!var5 || a.odd) && var0.at(var1 + var7, var2 + var6, var3) == 7) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   static boolean holds(q var0, int var1, int var2, int var3) {
      byte var4 = var0.at(var1, var2, var3);

      while (var4 == 3) {
         var4 = var0.at(var1, --var2, var3);
      }

      return solid(var4) && var4 != 4;
   }

   static byte hangs(q var0, int var1, int var2, int var3) {
      byte var4 = var0.at(var1, var2, var3);
      if (var4 != 3) {
         return 0;
      } else {
         while (var4 == 3) {
            var4 = var0.at(var1, ++var2, var3);
         }

         return var4 != 9 && var4 != 8 ? 0 : var4;
      }
   }
}
