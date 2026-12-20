package dev.uwuclient.ej;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B2;

public final class k extends v {
   public final t length = this.number("length", "Tap length", "How long W is let go", 100.0, 50.0, 250.0, 50.0, t.j.unit(" ms"));
   public final t delay = this.number("delay", "Delay", "How long after the hit W is let go", 0.0, 0.0, 150.0, 50.0, t.j.unit(" ms"));
   public final dev.uwuclient.eb.k.v players = this.bool("players", "Players only", "Only tap after hitting a player", true);

   public k() {
      super("w_tap", "W-Tap", "Resets your sprint after every hit", "arrow-big-up-dash", b.COMBAT);
   }

   @Override
   protected void onDisable() {
      B2.m137();
   }
}
