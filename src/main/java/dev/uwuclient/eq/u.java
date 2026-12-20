package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class u extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.v middle = this.bool("middle", "Middle click", "Use the middle mouse button to throw", true);
   public final t delay = this.number("delay", "Switch delay", "Ticks before throwing and switching back", 3.0, 1.0, 5.0, 1.0, t.j.unit(" ticks"));
   private v action;
   private u.o pending;
   private boolean thrown;
   private long attempts;

   public u() {
      super("click_pearl", "Click Pearl", "Throw a hotbar pearl with middle click or your action key", "circle-dot", b.COMBAT);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   public static boolean press(int var0, boolean var1) {
      u var2 = dev.uwuclient.eb.y.CLICK_PEARL;
      return var2.enabled() && (var1 ? var0 == 2 && var2.middle.enabled() : var0 != -1 && var0 == var2.key()) ? var2.request() : false;
   }

   public boolean request() {
      class_310 var1 = class_310.method_1551();
      if (this.enabled() && this.action == null && this.pending == null && !v.busy() && v.ready()) {
         class_1268 var2 = var1.field_1724.method_6079().method_31574(class_1802.field_8634) ? class_1268.field_5810 : class_1268.field_5808;
         int var3 = var1.field_1724.method_31548().method_67532();
         if (var2 == class_1268.field_5808) {
            var3 = -1;

            for (int var4 = 0; var4 < 9; var4++) {
               if (var1.field_1724.method_31548().method_5438(var4).method_31574(class_1802.field_8634)) {
                  var3 = var4;
                  break;
               }
            }
         }

         if (var3 >= 0 && !var1.field_1724.method_7357().method_7904(class_1802.field_8634.method_7854())) {
            this.pending = new u.o(var1.field_1724, var1.field_1687, var3, var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   void tick() {
      if (this.pending != null) {
         class_310 var1 = class_310.method_1551();
         u.o var2 = this.pending;
         this.pending = null;
         if (this.enabled()
            && var1.field_1724 == var2.player
            && var1.field_1687 == var2.level
            && v.ready()
            && (var2.hand == class_1268.field_5810 ? var1.field_1724.method_6079() : var1.field_1724.method_31548().method_5438(var2.slot))
               .method_31574(class_1802.field_8634)) {
            this.action = v.acquire(this, var2.slot, var2.hand);
            this.thrown = false;
         }
      }

      if (this.action != null) {
         if (this.action.valid() && (this.thrown || this.action.matches())) {
            if (!this.thrown && this.action.age() >= this.delay.intValue()) {
               this.thrown = this.action.use();
               if (!this.thrown) {
                  this.stop();
                  return;
               }

               this.attempts++;
            }

            if (this.thrown && this.action.age() >= this.delay.intValue() * 2) {
               this.stop();
            }
         } else {
            this.stop();
         }
      }
   }

   private void stop() {
      if (this.action != null) {
         this.action.close();
      }

      this.action = null;
      this.pending = null;
      this.thrown = false;
   }

   public String diagnostics() {
      return "throws=" + this.attempts + " active=" + (this.action != null);
   }

   @Override
   protected void onDisable() {
      this.stop();
   }

   private record o(class_746 player, class_638 level, int slot, class_1268 hand) {
   }
}
