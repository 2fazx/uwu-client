package dev.uwuclient.ez;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class x extends v {
   public final y palette = this.section("Mist").mode("palette", "Colour", "The colour of the mist", k.AUTUMN.name, k.names());
   public final t density = this.number("density", "Density", "How thick the mist hangs; less lets you see further", 0.5, 0.1, 1.0, 0.05, t.j.PERCENT);
   public final t height = this.number("height", "Height", "How high the mist rises above the ground", 10.0, 3.0, 32.0, 1.0, t.j.unit(" blocks"));
   public final t clear = this.number("clear", "Clear around you", "How far around you the air stays clear", 6.0, 0.0, 24.0, 1.0, t.j.unit(" blocks"));
   public final t drift = this.number("drift", "Drift", "How fast the banks of mist roll by; at 0 they hang still", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t rays = this.section("Light")
      .number("rays", "Sun rays", "Warm light through the mist, in beams between the trees", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t lanterns = this.number(
      "lanterns", "Lantern glow", "Torches, lanterns and fire glow softly in the mist at night", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v creatures = this.bool("creatures", "See players", "Players and mobs show clearly through the mist", true);

   public x() {
      super("mist", "Mist", "Soft autumn mist that hangs low in the world", "cloud-fog", b.RENDER);
   }
}
