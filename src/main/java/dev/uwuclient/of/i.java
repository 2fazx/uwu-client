package dev.uwuclient.of;

import dev.uwuclient.eb.k.y;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class i extends dev.uwuclient.eb.v {
   public final y mode = this.mode(
      "mode", "Mode", "Always available, or only in your own inventory", "Auto Totem", new String[]{"Auto Totem", "Auto Inventory Totem"}
   );
   public final dev.uwuclient.eb.k.t totemSlot = this.number(
         "totem_slot",
         "Totem source slot",
         "Prefer inventory totems; turn Use other slots off to require this exact source",
         0.0,
         0.0,
         36.0,
         1.0,
         var0 -> var0 < 1.0 ? "Auto" : (var0 <= 9.0 ? "Hotbar " + Math.round(var0) : "Inventory " + Math.round(var0))
      )
      .slots(dev.uwuclient.eb.k.t.p.INVENTORY, i::totemIn);
   public final dev.uwuclient.eb.k.v totemFallback = this.bool(
      "totem_fallback", "Use other slots", "Prefers inventory over hotbar totems and allows backup sources", true
   );
   public final dev.uwuclient.eb.k.t totemDelay = this.number(
      "totem_delay", "Totem delay", "Wait after the offhand empties before refilling it", 0.0, 0.0, 500.0, 50.0, dev.uwuclient.eb.k.t.j.unit(" ms")
   );
   public final dev.uwuclient.eb.k.v hotbarTotem = this.section("Hotbar").bool("hotbar_totem", "Hotbar totem", "Keeps a spare totem on your hotbar", true);
   public final dev.uwuclient.eb.k.t hotbarTotemSlot = this.number(
         "hotbar_totem_slot",
         "Hotbar totem slot",
         "Auto Inventory Totem moves other items from this slot into your inventory",
         9.0,
         1.0,
         9.0,
         1.0,
         var0 -> "Hotbar " + Math.round(var0)
      )
      .slots(dev.uwuclient.eb.k.t.p.HOTBAR, i::totemIn);
   public final dev.uwuclient.eb.k.v swapMoving = this.bool(
      "swap_moving", "Swap while moving", "Uses an allowed hotbar source only when no inventory source is available; preserves the anchor totem", true
   );

   public i() {
      super("auto_totem", "Auto Totem", "Refill your offhand and keep a spare totem on your hotbar", "shield-plus", dev.uwuclient.eb.b.COMBAT);
      this.totemFallback.visibleWhen(() -> this.totemSlot.intValue() > 0);
      this.hotbarTotemSlot.visibleWhen(this.hotbarTotem::enabled);
      this.swapMoving.visibleWhen(() -> this.hotbarTotem.enabled() && !this.inventoryOnly());
   }

   public boolean inventoryOnly() {
      return this.mode.is("Auto Inventory Totem");
   }

   private static boolean totemIn(int var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return var1 != null && var1.method_31548().method_5438(var0).method_57826(class_9334.field_54274);
   }

   @Override
   protected void onDisable() {
      v.releaseTotems();
   }
}
