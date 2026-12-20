package dev.uwuclient.packages.duels.o_.u;

import java.util.function.Predicate;
import net.minecraft.class_10185;
import net.minecraft.class_243;

final class a {
   private a() {
   }

   static class_10185 openingStep(float var0, class_243 var1, Predicate<class_243> var2) {
      class_243 var3 = dev.uwuclient.h.h.direction(var0, 0.0F);
      class_243 var4 = new class_243(var3.field_1350, 0.0, -var3.field_1352);
      double var5 = var1.method_1026(var4);
      double var7 = -var1.method_1026(var3);
      boolean var9 = var5 >= 0.0;
      class_243 var10 = var9 ? var4 : var4.method_1021(-1.0);
      boolean var11 = var7 > Math.abs(var5);
      if (!var11 && var2.test(var10)) {
         return new class_10185(false, false, var9, !var9, false, false, false);
      } else if (var7 >= 0.0 && var2.test(var3.method_1021(-1.0))) {
         return new class_10185(false, true, false, false, false, false, false);
      } else if (var11 && var2.test(var10)) {
         return new class_10185(false, false, var9, !var9, false, false, false);
      } else {
         return var2.test(var10.method_1021(-1.0)) ? new class_10185(false, false, !var9, var9, false, false, false) : class_10185.field_54098;
      }
   }

   static class_243 intercept(class_243 var0, class_243 var1, double var2, int var4, double var5) {
      double var7 = Math.hypot(var1.field_1352 - var0.field_1352, var1.field_1350 - var0.field_1350);
      double var9 = var7 < 1.0E-6 ? 0.0 : Math.min(1.0, var2 * Math.max(0, var4) / var7);
      return new class_243(var0.field_1352 + (var1.field_1352 - var0.field_1352) * var9, var5, var0.field_1350 + (var1.field_1350 - var0.field_1350) * var9);
   }

   static float landingPitch(double var0, double var2) {
      if (var0 <= 5.0) {
         return var2 < -0.42 ? -22.0F : 0.0F;
      } else if (var0 <= 12.0) {
         return var2 < -0.9 ? -6.0F : 14.0F;
      } else {
         return var2 < -1.4 ? 10.0F : 32.0F;
      }
   }

   static boolean brakeForPass(class_243 var0, class_243 var1, double var2, double var4, int var6, int var7) {
      double var8 = var0.method_37267();
      if (!(var8 < 0.1) && var6 <= var7 + 6) {
         double var10 = ((var1.field_1352 - var2) * var0.field_1352 + (var1.field_1350 - var4) * var0.field_1350) / var8;
         return var10 > 0.45 && var8 - var10 * var6 < 2.0;
      } else {
         return false;
      }
   }

}
