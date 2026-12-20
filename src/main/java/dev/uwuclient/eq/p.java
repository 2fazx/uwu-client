package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class p extends dev.uwuclient.eb.v {
   public final t health = this.number("health", "Health", "Start eating below this health plus absorption", 10.0, 2.0, 20.0, 1.0, t.j.DECIMAL);
   public final dev.uwuclient.eb.k.v enchanted = this.bool("enchanted", "Enchanted apples", "Also use enchanted golden apples", true);
   private v action;
   private boolean eating;
   private int retryAt;
   private long meals;
   private class_746 seenPlayer;
   private class_638 seenLevel;

   public p() {
      super("auto_gapple", "Auto Gapple", "Eat a hotbar or offhand golden apple when health is low", "apple", b.COMBAT);
   }

   private boolean apple(class_1799 var1) {
      return var1.method_31574(class_1802.field_8463) || this.enchanted.enabled() && var1.method_31574(class_1802.field_8367);
   }

   void tick() {
      class_310 var1 = class_310.method_1551();
      if (this.seenPlayer != var1.field_1724 || this.seenLevel != var1.field_1687) {
         this.stop();
         this.retryAt = 0;
         this.seenPlayer = var1.field_1724;
         this.seenLevel = var1.field_1687;
      }

      if (this.action != null) {
         if (!this.action.valid() || this.action.age() > 80) {
            this.stop();
         } else if (this.eating && !this.action.player.method_6115()) {
            this.meals++;
            this.retryAt = this.action.player.field_6012 + 40;
            this.stop();
         } else if (!this.action.matches()) {
            this.stop();
         } else {
            if (!this.eating && this.action.age() >= 2) {
               if (!this.action.use()) {
                  this.stop();
                  return;
               }

               this.eating = true;
            }
         }
      } else if (this.enabled()
         && v.ready()
         && var1.field_1724.field_6012 >= this.retryAt
         && !var1.field_1724.method_6115()
         && !(var1.field_1724.method_6032() + var1.field_1724.method_6067() >= this.health.get())
         && !(var1.field_1724.method_6032() >= var1.field_1724.method_6063())
         && !var1.field_1724.method_6059(class_1294.field_5924)) {
         class_1268 var2 = this.apple(var1.field_1724.method_6079()) ? class_1268.field_5810 : class_1268.field_5808;
         int var3 = var1.field_1724.method_31548().method_67532();
         if (var2 == class_1268.field_5808) {
            var3 = -1;

            for (int var4 = 0; var4 < 9; var4++) {
               if (this.apple(var1.field_1724.method_31548().method_5438(var4))) {
                  var3 = var4;
                  break;
               }
            }
         }

         if (var3 >= 0) {
            this.action = v.acquire(this, var3, var2);
         }
      }
   }

   private void stop() {
      if (this.action != null) {
         this.action.close();
      }

      this.action = null;
      this.eating = false;
   }

   public String diagnostics() {
      return "meals=" + this.meals + " active=" + (this.action != null);
   }

   @Override
   protected void onEnable() {
      this.retryAt = 0;
   }

   @Override
   protected void onDisable() {
      this.stop();
   }
}
