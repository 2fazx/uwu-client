package dev.uwuclient.h;

import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;

final class x {
   static final double MACE_DAMAGE = 6.0;
   static final double SMASH_FALL = 1.5;

   private x() {
   }

   static double smashBonus(double var0) {
      if (var0 <= 1.5) {
         return 0.0;
      } else if (var0 <= 3.0) {
         return 4.0 * var0;
      } else {
         return var0 <= 8.0 ? 12.0 + 2.0 * (var0 - 3.0) : 22.0 + var0 - 8.0;
      }
   }

   static int level(class_746 var0, class_5321<class_1887> var1, class_1799 var2) {
      if (var2.method_7960()) {
         return 0;
      } else {
         class_6880 var3 = (class_6880)var0.method_73183().method_30349().method_30530(class_7924.field_41265).method_46746(var1).orElse(null);
         return var3 == null ? 0 : class_1890.method_8225(var3, var2);
      }
   }

   static double raw(class_746 var0, class_1799 var1, double var2, float var4, boolean var5) {
      double var6 = 6.0 * (0.2 + var4 * var4 * 0.8);
      double var8 = smashBonus(var2);
      if (var8 > 0.0) {
         var8 += 0.5 * level(var0, class_1893.field_50157, var1) * var2;
      }

      double var10 = var6 + var8;
      return var5 && var4 > 0.9F ? var10 * 1.5 : var10;
   }

   static double taken(class_746 var0, class_1799 var1, class_1309 var2, double var3) {
      double var5 = var2.method_6096();
      double var7 = var2.method_45325(class_5134.field_23725);
      double var9 = 2.0 + var7 / 4.0;
      double var11 = class_3532.method_15350(var5 - var3 / var9, var5 * 0.2, 20.0) / 25.0;
      var11 = class_3532.method_15350(var11 - 0.15 * level(var0, class_1893.field_50158, var1), 0.0, 1.0);
      double var13 = var3 * (1.0 - var11);
      int var15 = 0;

      for (class_1304 var19 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         var15 += level(var0, class_1893.field_9111, var2.method_6118(var19));
      }

      return var13 * (1.0 - Math.min(20, var15) / 25.0);
   }

   static double left(class_1309 var0) {
      return var0.method_6032() + var0.method_6067();
   }

   static double score(class_746 var0, class_1799 var1, class_1309 var2, double var3) {
      double var5 = taken(var0, var1, var2, raw(var0, var1, var3, 1.0F, true));
      int var7 = level(var0, class_1893.field_50159, var1);
      return var5 * (1.0 + 0.25 * Math.min(var7, 3)) + var1.method_7936() * 1.0E-6 - var1.method_7919() * 1.0E-6;
   }
}
