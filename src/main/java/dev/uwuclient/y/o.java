package dev.uwuclient.y;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;

public final class o extends v {
   public final t delay;
   public final dev.uwuclient.eb.k.v blocks;
   public final dev.uwuclient.eb.k.v experience;
   public final dev.uwuclient.eb.k.v projectiles;
   public final dev.uwuclient.eb.k.v potions;
   public final dev.uwuclient.eb.k.v offhand;

   public o() {
      super("face_use", "Face Use", "Use selected items faster while holding use", "zap", b.PLAYER);
      this.section("Timing");
      this.delay = this.number("delay", "Repeat interval", "1 tick is fastest; 4 ticks is the normal repeat interval", 1.0, 1.0, 4.0, 1.0, t.j.unit(" ticks"));
      this.section("Items");
      this.blocks = this.bool("blocks", "Place blocks", "Repeat ordinary block placement", true);
      this.experience = this.bool("experience", "Experience bottles", "Repeat throwing bottles o' enchanting", true);
      this.projectiles = this.bool("projectiles", "Snowballs and eggs", "Repeat throwing snowballs and eggs", false);
      this.potions = this.bool("potions", "Throwable potions", "Repeat splash and lingering potions", false);
      this.offhand = this.bool("offhand", "Use offhand", "Also repeat with an empty main hand and a selected offhand item", true);
   }
}
