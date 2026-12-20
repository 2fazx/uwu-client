package dev.uwuclient.packages.duels.eg;

import dev.uwuclient.mixin.M1706;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class w {
   private w() {
   }

   private static double speed(class_1799 var0) {
      return var0.method_31574(class_1802.field_8399) ? 3.15 : 3.0;
   }

   static class_243 aim(class_310 var0, class_1309 var1, p var2, class_1799 var3) {
      class_243 var4 = var0.field_1724.method_33571();
      double var5 = speed(var3);
      double var7 = var4.method_1022(var2.position()) / var5;
      class_243 var9 = var2.velocity().method_18805(1.0, 0.0, 1.0).method_1021(Math.min(3.0, var7));
      if (var9.method_1027() > 2.25) {
         return null;
      } else {
         class_243 var10 = var2.position().method_1019(var9);
         class_238 var11 = var1.method_5829().method_997(var10.method_1020(var1.method_73189()));

         for (double var15 : new double[]{0.65, 0.85, 0.45}) {
            class_243 var17 = var10.method_1031(0.0, var1.method_17682() * var15, 0.0);
            class_243 var18 = var17.method_1031(0.0, 0.1 + 0.025 * var7 * Math.max(0.0, var7 - 1.0), 0.0);
            if (clear(var0, var1, var11, var4, var18.method_1020(var4).method_1029().method_1021(var5))) {
               return var18;
            }
         }

         return null;
      }
   }

   static boolean aligned(class_310 var0, class_1309 var1, p var2, class_1799 var3) {
      class_746 var4 = var0.field_1724;
      M1706 var5 = (M1706)var4;
      class_243 var6 = var4.method_33571();
      class_243 var7 = new class_243(var5.uwuclient$xLast(), var5.uwuclient$yLast() + var4.method_5751(), var5.uwuclient$zLast());
      double var8 = speed(var3);
      class_243 var10 = var2.velocity().method_18805(1.0, 0.0, 1.0).method_1021(Math.min(3.0, var6.method_1022(var2.position()) / var8));
      class_238 var11 = var1.method_5829().method_997(var2.position().method_1019(var10).method_1020(var1.method_73189()));
      return var4.method_24828()
         && var4.method_18798().method_37268() < 0.001
         && clear(var0, var1, var11, var6, var4.method_5828(1.0F).method_1021(var8))
         && clear(var0, var1, var11, var7, class_243.method_1030(var5.uwuclient$xRotLast(), var5.uwuclient$yRotLast()).method_1021(var8));
   }

   private static boolean clear(class_310 var0, class_1309 var1, class_238 var2, class_243 var3, class_243 var4) {
      class_243 var5 = var3.method_1031(0.0, -0.1, 0.0);

      for (int var6 = 0; var6 < 13; var6++) {
         class_243 var7 = var5.method_1019(var4);
         Optional<class_243> var8 = var2.method_992(var5, var7);
         class_243 var9 = var8.orElse(var7);
         if (var0.field_1687.method_17742(new class_3959(var5, var9, class_3960.field_17558, class_242.field_1347, var0.field_1724)).method_17783()
            != class_240.field_1333) {
            return false;
         }

         for (class_1297 var11 : var0.field_1687
            .method_8333(var0.field_1724, new class_238(var5, var9).method_1014(0.4), var1x -> var1x != var1 && var1x.method_5863() && !var1x.method_7325())) {
            class_238 var12 = var11.method_5829().method_1014(0.35);
            if (var12.method_1006(var5) || var12.method_992(var5, var9).isPresent()) {
               return false;
            }
         }

         if (var8.isPresent()) {
            return true;
         }

         var5 = var7;
         var4 = var4.method_1021(0.99).method_1031(0.0, -0.05, 0.0);
      }

      return false;
   }

}
