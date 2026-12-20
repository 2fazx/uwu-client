package dev.uwuclient.e9;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.api.winter.B0;

public final class z extends v {
   public final y palette = this.section("Look").mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t strength = this.number("strength", "Strength", "How deep the blocks sink", 1.0, 0.4, 2.0, 0.05, t.j.MULTIPLIER);
   public final t size = this.number("size", "Size", "How far the wave runs", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t glow = this.number("glow", "Glow", "The light that wells up between the blocks", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v steps = this.section("What moves the ground").bool("steps", "Footsteps", "Every step softly presses the ground", true);
   public final dev.uwuclient.eb.k.v blasts = this.bool("blasts", "Explosions", "Blasts send a wave through the ground", true);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Their landings and steps move the ground too", false);

   public z() {
      super("shockwave", "Shockwave", "Land, and a wave runs through the ground", "waves", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   @Override
   protected void onDisable() {
      B0.m428();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
