package dev.uwuclient.om;

import dev.uwuclient.h.u;
import net.minecraft.class_746;

public final class p {
   private int selected = -1;
   private int readyAt;
   private int retryAt;

   public void reset() {
      this.selected = -1;
      this.readyAt = this.retryAt = 0;
   }

   public p.e next(int var1, int var2, int var3, int var4) {
      if (var3 == 40) {
         return p.e.READY;
      } else if (var3 < 0 || var3 >= 9) {
         return p.e.WAIT;
      } else if (var2 == var3) {
         return var3 == this.selected && var1 < this.readyAt ? p.e.WAIT : p.e.READY;
      } else if (var1 < this.retryAt) {
         return p.e.WAIT;
      } else {
         this.selected = var3;
         this.readyAt = var1 + Math.clamp((long)var4, 1, 6);
         this.retryAt = this.readyAt + Math.clamp((long)var4, 3, 10);
         return p.e.SELECT;
      }
   }

   public boolean ready(class_746 var1, int var2, int var3) {
      if (var2 == 40 || var2 >= 0 && var2 < 9) {
         if (!var1.method_6115() && u.rocket(var1.method_31548().method_5438(var2))) {
            p.e var4 = this.next(var1.field_6012, var1.method_31548().method_67532(), var2, var3);
            if (var4 == p.e.SELECT) {
               u.select(var1, var2);
            }

            return var4 == p.e.READY;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static enum e {
      WAIT,
      SELECT,
      READY;
   }
}
