package dev.uwuclient.ql;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.et.s;

public final class m extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.y style = this.mode("style", "Style", "How your trail looks", "Line", y.names());
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of the trail", "Accent", s.names()).renamed(s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t length = this.number("duration", "Length", "How long the light stays behind you", 1.2, 0.4, 3.0, 0.1, t.j.unit("s"));
   public final t size = this.number("size", "Size", "How wide the trail is", 1.0, 0.5, 2.0, 0.05, t.j.PERCENT);
   public final t glow = this.number("glow", "Glow", "A soft halo of light around the trail", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Trails behind other players too", false);

   public m() {
      super("trail", "Trail", "Leave a trail of light behind you", "wand-sparkles", b.COSMETICS);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   public y trailStyle() {
      return y.of(this.style.get());
   }

   @Override
   protected void onDisable() {
      o.clear();
   }
}
