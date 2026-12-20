package dev.uwuclient.v;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;

public final class x extends v {
   public final y palette;
   public final w color;
   public final y theme;
   public final t reality;
   public final t glow;
   public final dev.uwuclient.eb.k.v circuits;
   public final dev.uwuclient.eb.k.v flight;
   public final dev.uwuclient.eb.k.v scan;
   public final t interval;
   public final dev.uwuclient.eb.k.v sky;
   public final dev.uwuclient.eb.k.v glitch;

   public x() {
      super("cyberspace", "Cyberspace", "Step into a digital dimension of light, wires and data", "circuit-board", b.RENDER);
      this.section("The grid");
      this.palette = this.mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
      this.color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.theme = this.mode("theme", "Theme", "A midnight network, or a bright one of porcelain", "Midnight", new String[]{"Midnight", "Porcelain"});
      this.reality = this.number("reality", "Reality", "How much of the real world shows through", 0.15, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.glow = this.number("glow", "Glow", "How brightly the lines shine", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.section("A living network");
      this.circuits = this.bool("circuits", "Circuits", "Wiring on every block, with data running through it", true);
      this.flight = this.bool("flight", "Flying data", "Packets of light race through the air, bits drift up from the ground", true);
      this.scan = this.bool("scan", "Scan wave", "A wave of light sweeps out from you every few seconds", true);
      this.interval = this.number("interval", "Scan every", null, 8.0, 3.0, 20.0, 1.0, t.j.unit("s"));
      this.sky = this.bool("sky", "Digital sky", "An endless grid below the horizon, stars of data above", true);
      this.glitch = this.bool("glitch", "Glitch when hurt", "The simulation stutters for a moment when you take damage", true);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.interval.visibleWhen(this.scan::get);
   }
}
