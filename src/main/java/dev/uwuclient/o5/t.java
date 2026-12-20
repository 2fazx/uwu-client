package dev.uwuclient.o5;

import java.util.function.DoubleFunction;
import net.minecraft.class_238;
import net.minecraft.class_243;

final class t {
   private t() {
   }

   static class_243 intercept(DoubleFunction<class_238> var0, class_243 var1, double var2, int var4, double var5) {
      double var7 = Math.max(0.05, var2);
      double var9 = Math.max(0, var4);
      class_243 var11 = point((class_238)var0.apply(var9), var5);

      for (int var12 = 0; var12 < 4; var12++) {
         double var13 = Math.min(40.0, var1.method_1022(var11) / var7);
         var11 = point((class_238)var0.apply(var9 + var13), var5);
      }

      return var11;
   }

   static class_243 point(class_238 var0, double var1) {
      return new class_243((var0.field_1323 + var0.field_1320) * 0.5, var0.field_1322 + var0.method_17940() * var1, (var0.field_1321 + var0.field_1324) * 0.5);
   }

   static boolean passed(class_243 var0, class_243 var1, class_238 var2, class_238 var3) {
      double var4 = var1.method_37267();
      if (var4 < 0.05) {
         return false;
      } else {
         double var6 = var1.field_1352 / var4;
         double var8 = var1.field_1350 / var4;
         return behind(var0, var6, var8, var2) && behind(var0, var6, var8, var3);
      }
   }

   private static boolean behind(class_243 var0, double var1, double var3, class_238 var5) {
      class_243 var6 = var5.method_1005().method_1020(var0);
      double var7 = (Math.abs(var1) * var5.method_17939() + Math.abs(var3) * var5.method_17941()) * 0.5;
      return var6.field_1352 * var1 + var6.field_1350 * var3 + var7 < -0.75;
   }
}
