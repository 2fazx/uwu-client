package dev.uwuclient.o5;

import net.minecraft.class_243;

final class i {
   private static final int HISTORY = 8;
   private static final int SPAN = 4;
   private static final int STALE = 4;
   private final class_243[] positions = new class_243[8];
   private final int[] ticks = new int[8];
   private int samples;
   private int clock;
   private class_243 velocity = class_243.field_1353;

   void update(class_243 var1, int var2) {
      if (this.samples != 0 && var2 >= this.clock) {
         this.clock = var2;
         class_243 var3 = this.positions[0];
         if (var1.method_1025(var3) < 1.0E-12) {
            if (var2 - this.ticks[0] >= 4) {
               this.velocity = class_243.field_1353;
            }
         } else {
            int var4 = var2 - this.ticks[0];
            if (var4 > 0 && !(var1.method_1022(var3) > Math.max(8.0, var4 * 4.0))) {
               boolean var5 = var4 >= 4;

               for (int var6 = 7; var6 > 0; var6--) {
                  this.positions[var6] = this.positions[var6 - 1];
                  this.ticks[var6] = this.ticks[var6 - 1];
               }

               this.positions[0] = var1;
               this.ticks[0] = var2;
               this.samples = Math.min(8, this.samples + 1);
               int var15 = 1;

               while (var15 < this.samples - 1 && var2 - this.ticks[var15] < 4) {
                  var15++;
               }

               class_243 var7 = var1.method_1020(this.positions[var15]).method_1021(1.0 / Math.max(1, var2 - this.ticks[var15]));
               class_243 var8 = var1.method_1020(var3).method_1021(1.0 / var4);
               double var9 = var8.field_1352 * var7.field_1352 + var8.field_1350 * var7.field_1350;
               double var11 = Math.sqrt(var8.method_37268() * var7.method_37268());
               double var13 = var11 > 1.0E-6 && var9 < var11 * 0.5 ? 1.0 : 0.25;
               this.velocity = new class_243(
                  var7.field_1352 + (var8.field_1352 - var7.field_1352) * var13, var7.field_1351, var7.field_1350 + (var8.field_1350 - var7.field_1350) * var13
               );
               if (var5) {
                  this.samples = 1;
               }
            } else {
               this.reset(var1, var2);
            }
         }
      } else {
         this.reset(var1, var2);
      }
   }

   private void reset(class_243 var1, int var2) {
      this.positions[0] = var1;
      this.ticks[0] = var2;
      this.samples = 1;
      this.clock = var2;
      this.velocity = class_243.field_1353;
   }

   class_243 velocity() {
      return this.velocity;
   }

   static double carried(double var0) {
      double var2 = Math.max(0.0, var0);
      if (var2 <= 8.0) {
         return var2;
      } else {
         double var4 = Math.min(var2 - 8.0, 16.0);
         return 8.0 + var4 - var4 * var4 / 32.0;
      }
   }
}
