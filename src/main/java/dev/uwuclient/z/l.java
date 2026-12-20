package dev.uwuclient.z;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class l extends v {
   public final y backdrop = this.mode(
      "backdrop", "Background", "What the world behind an open inventory looks like", "Blur", new String[]{"Blur", "Dim", "None"}
   );
   public final t opacity = this.number("opacity", "Panel opacity", "How much of the world shows through the glass", 0.85, 0.4, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v ripples = this.bool("ripples", "Click ripples", "A soft ring of light where you click a slot", true);
   public final dev.uwuclient.eb.k.v animations = this.bool(
      "animations", "Animations", "The panel fades in, slots glide in and the highlight follows your mouse; off: everything is in place at once", true
   );

   public l() {
      super(
         "inventory",
         "Inventory",
         "Your inventory, chests, furnaces and crafting table as rounded glass, with gliding slots",
         "backpack",
         dev.uwuclient.eb.b.HUD
      );
      this.enabledByDefault();
   }
}
