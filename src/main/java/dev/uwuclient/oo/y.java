package dev.uwuclient.oo;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.w;

public final class y extends v {
   public final dev.uwuclient.eb.k.y palette = this.section("Haze").mode("palette", "Colour", "The colour of the haze", f.ROSE.name, f.names());
   public final w color = this.color("color", "Your colour", "The rest of the haze is drawn from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t strength = this.number(
      "strength", "Strength", "How strongly the world takes on the colour", 0.45, 0.1, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t height = this.number(
      "height", "Height", "How high the haze rises above the ground", 24.0, 6.0, 64.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.t clear = this.number(
      "clear", "Clear around you", "How far around you the air stays clear", 8.0, 0.0, 32.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.t drift = this.number(
      "drift", "Drift", "How fast the colour drifts by", 1.0, 0.0, 3.0, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
   );
   public final dev.uwuclient.eb.k.t glow = this.section("Light")
      .number("glow", "Sun glow", "A soft glow towards the sun and moon", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.v creatures = this.bool("creatures", "See players", "Players and mobs keep their colours", true);

   public y() {
      super("haze", "Haze", "A soft haze of colour over the world around you", "haze", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }
}
