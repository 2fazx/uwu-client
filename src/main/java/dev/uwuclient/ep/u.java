package dev.uwuclient.ep;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B2;

public final class u extends v {
   public final dev.uwuclient.eb.k.v charge = this.section("Wait for")
      .bool("charge", "Full charge", "A hit waits until your weapon is fully charged (1.9+)", true);
   public final dev.uwuclient.eb.k.v hurtTime = this.bool("hurt_time", "Hurt time", "A hit waits while the target cannot take damage", true);
   public final dev.uwuclient.eb.k.v crits = this.bool("crits", "Critical hits", "In a jump, a hit waits until you fall, so it crits", true);
   public final t maxWait = this.section("Timing")
      .number("max_wait", "Max wait", "How long a click may wait for its moment", 400.0, 100.0, 800.0, 50.0, t.j.unit(" ms"));

   public u() {
      super("hit_select", "Hit Select", "Lets your hits through only when they count", "hourglass", b.COMBAT);
   }

   @Override
   protected void onDisable() {
      B2.m37();
   }
}
