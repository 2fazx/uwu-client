package dev.uwuclient.ew;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B0;

public final class k extends v {
   public final dev.uwuclient.eb.k.v silentAim = this.section("Aim").bool("silent_aim", "Silent aim", "Aim at the bridge without moving your camera", true);
   public final t turnSpeed = this.number(
      "turn_speed", "Turn speed", "How quickly your aim follows the next block face", 1080.0, 180.0, 1800.0, 60.0, t.j.unit("°/s")
   );
   public final t placeDelay = this.section("Bridging")
      .number("place_delay", "Place interval", "Minimum ticks between placements; one attempt per tick at most", 1.0, 1.0, 5.0, 1.0, t.j.unit(" ticks"));
   public final t edgeMargin = this.number(
      "edge_margin", "Edge margin", "How early to crouch before reaching an unsupported edge", 0.06, 0.02, 0.25, 0.01, t.j.unit(" blocks")
   );

   public k() {
      super("velocity", "Velocity", "Fast bridging with automatic aim, placement and edge crouching", "layers", b.COMBAT);
   }

   @Override
   protected void onDisable() {
      B0.m440();
   }
}
