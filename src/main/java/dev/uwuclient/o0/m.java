package dev.uwuclient.o0;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.ey.d;
import dev.uwuclient.loader.api.winter.B1;

public final class m extends v {
   public final y design = this.mode("design", "Hat", "Which hat you wear", i.SANTA.label, i.labels());
   public final dev.uwuclient.eb.k.w colour = this.color("tint", "Colour", "The frosty hat's brim and glowing pompom, and the beanie's wool", -4222985, false)
      .followsAccent();
   public final dev.uwuclient.eb.k.v floppy = this.bool("floppy", "Floppy", "The tip and the bobble swing as you move", true);

   public m() {
      super("christmas_hat", "Christmas Hat", "A Santa hat with a floppy tip, antlers or a beanie", "candy-cane", dev.uwuclient.eb.b.CHRISTMAS);
      this.colour.visibleWhen(() -> this.selected().tinted);
   }

   public i selected() {
      return i.byLabel(this.design.get());
   }

   public boolean wearing() {
      return B1.m0(this);
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
