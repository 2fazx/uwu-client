package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_746;

final class dx {
   private static final int HOLD = 13;
   private static final int REST = 24;
   private boolean holding;
   private int ticks;
   private int held;
   private int restUntil;
   private int thrownAt = -1000;

   boolean can(class_746 var1, dp var2, dd var3) {
      return var3.trident.get() && var2.trident != -1 && var2.riptide > 0 && var1.method_5721() && !var1.method_5765();
   }

   int sinceThrow() {
      return this.ticks - this.thrownAt;
   }

   void stop(class_310 var1) {
      if (this.holding) {
         this.holding = false;
         class_746 var2 = var1.field_1724;
         if (var2 != null && i.holding(var2) && var2.method_6047() == var2.method_6030() && var2.method_6030().method_31574(class_1802.field_8547)) {
            dev.uwuclient.h.u.select(var2, (var2.method_31548().method_67532() + 1) % 9);
         }

         i.hold(var1, false);
      }
   }

   boolean tick(class_310 var1, class_746 var2, dp var3, dd var4, boolean var5) {
      this.ticks++;
      if (this.holding) {
         this.held++;
         if (!i.holding(var2) || !var2.method_6030().method_31574(class_1802.field_8547) || var2.method_6058() != class_1268.field_5808) {
            this.holding = false;
            this.restUntil = this.ticks + 24;
            i.hold(var1, false);
            return true;
         } else if (this.held > 80) {
            this.stop(var1);
            this.restUntil = this.ticks + 60;
            return false;
         } else if (this.held >= 13 && var2.method_5721() && B2.m19(var2) < 14.0F) {
            this.holding = false;
            this.thrownAt = this.ticks;
            this.restUntil = this.ticks + 24;
            i.hold(var1, false);
            return true;
         } else {
            i.hold(var1, true);
            return true;
         }
      } else if (!var5 || this.ticks < this.restUntil || !this.can(var2, var3, var4) || !i.ready(var1, var2)) {
         return false;
      } else if (var3.trident >= 9) {
         o.toHotbar(var1, var2, var3.trident, var3.hotbarRoom(var2));
         this.restUntil = this.ticks + 6;
         return false;
      } else if (var2.method_31548().method_67532() != var3.trident) {
         dev.uwuclient.h.u.select(var2, var3.trident);
         return true;
      } else if (i.use(var1, var2, class_1268.field_5808) && var2.method_6115()) {
         this.holding = true;
         this.held = 0;
         i.hold(var1, true);
         return true;
      } else {
         this.restUntil = this.ticks + 20;
         return false;
      }
   }
}
