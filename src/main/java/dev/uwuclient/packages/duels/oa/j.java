package dev.uwuclient.packages.duels.oa;

import dev.uwuclient.mixin.M1706;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class j {
   private j() {
   }

   public static boolean sentHits(class_746 var0, class_1297 var1) {
      M1706 var2 = (M1706)var0;
      double var3 = var0.method_76693().method_76739(var0);
      class_243 var5 = new class_243(var2.uwuclient$xLast(), var2.uwuclient$yLast() + var0.method_5751(), var2.uwuclient$zLast());
      return intersects(var5, var2.uwuclient$yRotLast(), var2.uwuclient$xRotLast(), var1, var3)
         && pick(var0, var2.uwuclient$yRotLast(), var2.uwuclient$xRotLast(), var1, var3) != null;
   }

   private static boolean intersects(class_243 var0, float var1, float var2, class_1297 var3, double var4) {
      return var3.method_5829().method_1006(var0)
         || var3.method_5829().method_992(var0, var0.method_1019(class_243.method_1030(var2, var1).method_1021(var4))).isPresent();
   }

   public static class_3966 pick(class_746 var0, float var1, float var2, class_1297 var3, double var4) {
      if (Float.isFinite(var1)
         && Float.isFinite(var2)
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && !var3.method_31481()
         && var3.method_73183() == var0.method_73183()) {
         float var6 = var0.method_36454();
         float var7 = var0.method_36455();
         float var8 = var0.field_5982;
         float var9 = var0.field_6004;
         float var10 = var0.field_6241;
         float var11 = var0.field_6259;

         class_239 var12;
         try {
            var0.method_36456(var1);
            var0.method_36457(var2);
            var0.field_5982 = var1;
            var0.field_6004 = var0.method_36455();
            var0.field_6241 = var1;
            var0.field_6259 = var1;
            var12 = var0.method_76762(1.0F, var0);
         } finally {
            var0.method_36456(var6);
            var0.method_36457(var7);
            var0.field_5982 = var8;
            var0.field_6004 = var9;
            var0.field_6241 = var10;
            var0.field_6259 = var11;
         }

         return var12 instanceof class_3966 var13
               && var13.method_17782() == var3
               && intersects(var0.method_33571(), var1, var2, var3, var4)
               && var13.method_17784().method_1025(var0.method_33571()) <= var4 * var4 + 1.0E-6
            ? var13
            : null;
      } else {
         return null;
      }
   }

}
