package dev.uwuclient.h;

import net.minecraft.class_238;
import net.minecraft.class_243;

final class j {
   private boolean active;
   private float yaw;
   private int clearTicks;

   static class_238 futureColumn(class_238 var0, class_243 var1) {
      return var0.method_989(var1.field_1352 * 4.0, Math.max(0.0, var1.field_1351) * 4.0, var1.field_1350 * 4.0);
   }

   static boolean overhead(class_238 var0, class_238 var1) {
      if (!(var1.field_1322 < var0.field_1322 + 0.8) && !(var1.field_1322 > var0.field_1325 + 12.0)) {
         double var2 = Math.max(0.0, Math.max(var1.field_1323 - var0.field_1320, var0.field_1323 - var1.field_1320));
         double var4 = Math.max(0.0, Math.max(var1.field_1321 - var0.field_1324, var0.field_1321 - var1.field_1324));
         return var2 * var2 + var4 * var4 < 16.0;
      } else {
         return false;
      }
   }

   static boolean above(double var0, double var2, double var4, double var6) {
      return var0 >= var4 + 1.0 && var2 >= var6 + 1.0;
   }

   void update(class_238 var1, class_238 var2, float var3) {
      if (var2 == null) {
         if (this.active && ++this.clearTicks >= 4) {
            this.reset();
         }
      } else {
         this.clearTicks = 0;
         if (!this.active) {
            double var4 = var1.method_1005().field_1352 - var2.method_1005().field_1352;
            double var6 = var1.method_1005().field_1350 - var2.method_1005().field_1350;
            this.yaw = var4 * var4 + var6 * var6 < 0.25 ? var3 : (float)(Math.atan2(var6, var4) * 180.0F / (float)Math.PI) - 90.0F;
            this.active = true;
         }
      }
   }

   boolean active() {
      return this.active;
   }

   float yaw() {
      return this.yaw;
   }

   void reset() {
      this.active = false;
      this.clearTicks = 0;
   }
}
