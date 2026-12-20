package dev.uwuclient.r;

import dev.uwuclient.e7.i.y;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;

public final class z extends v {
   public final w color = this.section("Look").color("color", "Colour", "White glass, or tinted any colour you like", -1, false);
   public final t frost = this.number("frost", "Frosted", "Clear as a window, or soft and milky", 0.35, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t glow = this.number("glow", "Glow", "How much light the glass gives off", 0.2, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v shimmer = this.bool("shimmer", "Shimmer", "Now and then a soft sheen glides over the glass", true);
   public final dev.uwuclient.eb.k.v self = this.section("What turns to glass")
      .bool("self", "You", "Your body in third person, your arm in first person", true);
   public final dev.uwuclient.eb.k.v players = this.bool("players", "Other players", "Everyone else around you", true);
   public final dev.uwuclient.eb.k.v items = this.bool("items", "Items", "Held, dropped and in item frames", true);
   public final dev.uwuclient.eb.k.v armour = this.bool("armour", "Armour", "Worn armour too (off: it keeps its own look)", true);

   public z() {
      super("glass", "Glass", "Players and items made of glass", "gem", dev.uwuclient.eb.b.RENDER);
   }

   @Override
   protected void onDisable() {
      d.clear();
   }

   @Override
   public y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
