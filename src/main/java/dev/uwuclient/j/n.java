package dev.uwuclient.j;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.ey.d;
import dev.uwuclient.loader.api.winter.B0;

public final class n extends v {
   public final y palette = this.mode("palette", "Palette", "The colours of the rings", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t size = this.number("size", "Size", "How far a ring spreads", 1.2, 0.5, 3.0, 0.1, t.j.unit(" blocks"));
   public final t duration = this.number("duration", "Duration", "How long a ring lasts", 1.1, 0.4, 3.0, 0.1, t.j.unit("s"));
   public final t glow = this.number("glow", "Glow", "A soft halo of light around the ring", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Rings where other players jump too", false);

   public n() {
      super("jump_circles", "Jump Circles", "A ring of light where you jump", "circle-dot", b.COSMETICS);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   @Override
   protected void onDisable() {
      B0.m209();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
