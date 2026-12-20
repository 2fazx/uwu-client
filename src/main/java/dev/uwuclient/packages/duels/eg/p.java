package dev.uwuclient.packages.duels.eg;

import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;

final class p {
   private class_243 position;
   private class_243 velocity = class_243.field_1353;
   private int movedAt;
   private int hitAt = -1000;
   private int unstableUntil;
   private boolean hurt;

   void attacked(int var1) {
      this.hitAt = var1;
      this.hurt = false;
   }

   void update(class_243 var1, int var2, int var3) {
      if (var2 > this.hitAt && var3 > 0) {
         this.hurt = true;
      }

      if (this.position == null) {
         this.position = var1;
         this.movedAt = var2;
      } else {
         class_243 var4 = var1.method_1020(this.position);
         int var5 = var2 - this.movedAt;
         if (var4.method_1027() < 1.0E-8) {
            if (var5 >= 3) {
               this.velocity = class_243.field_1353;
            }
         } else {
            class_243 var6 = var4.method_1021(1.0 / Math.clamp((long)var5, 1, 2));
            if (var6.method_1027() > 1.44 || var4.method_1027() > 4.0) {
               this.hitAt = -1000;
               var6 = class_243.field_1353;
               this.unstableUntil = var2 + 4;
            } else if (var6.field_1352 * this.velocity.field_1352 + var6.field_1350 * this.velocity.field_1350 < -0.02) {
               this.unstableUntil = var2 + 2;
            }

            this.velocity = var6;
            this.movedAt = var2;
            this.position = var1;
         }
      }
   }

   class_243 position() {
      return this.position;
   }

   class_243 velocity() {
      return this.velocity;
   }

   boolean canTrap(int var1, int var2) {
      return var1 >= this.unstableUntil && f.webWindow(var1 - this.hitAt, var2, this.hurt) && (this.movedAt > this.hitAt || var1 - this.hitAt >= 4);
   }

   boolean waitingForLanding(int var1) {
      return var1 - this.hitAt < 9 && this.velocity.field_1351 > -0.32;
   }

   class_238 predict(class_310 var1, class_1309 var2, int var3, int var4) {
      class_238 var5 = var2.method_5829().method_997(this.position.method_1020(var2.method_73189()));
      class_243 var6 = this.velocity;
      boolean var7 = var2.method_24828() && var6.field_1351 <= 0.0;
      int var8 = Math.clamp((long)(var4 + Math.min(2, var3 - this.movedAt)), 1, 6);

      for (int var9 = 0; var9 < var8; var9++) {
         class_243 var10 = new class_243(var6.field_1352, var7 ? -0.08 : (var6.field_1351 - 0.08) * 0.98, var6.field_1350);
         class_243 var11 = class_1297.method_20736(var2, var10, var5, var1.field_1687, List.of());
         var5 = var5.method_997(var11);
         var7 = var10.field_1351 < 0.0 && var11.field_1351 > var10.field_1351 + 1.0E-6;
         double var12 = var7 ? 0.72 : 0.91;
         var6 = new class_243(var11.field_1352 * var12, var11.field_1351, var11.field_1350 * var12);
      }

      return var5;
   }

   static double overlap(class_238 var0, class_238 var1) {
      double var2 = Math.min(var0.field_1320, var1.field_1320) - Math.max(var0.field_1323, var1.field_1323);
      double var4 = Math.min(var0.field_1324, var1.field_1324) - Math.max(var0.field_1321, var1.field_1321);
      double var6 = Math.min(var0.field_1322 + 0.85, var1.field_1325) - Math.max(var0.field_1322, var1.field_1322);
      return !(var2 < 0.16) && !(var4 < 0.16) && !(var6 < 0.12) ? var2 * var4 * var6 : 0.0;
   }

}
