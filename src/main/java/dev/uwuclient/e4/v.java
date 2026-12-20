package dev.uwuclient.e4;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.ey.d;

public final class v extends dev.uwuclient.eb.v {
   public final y palette = this.mode("palette", "Palette", "The colours of the ink", "Accent", s.names()).renamed(s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t size = this.number("size", "Size", "How big the splashes are", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t duration = this.number("duration", "Duration", "How long a splash stays on the ground", 6.0, 2.0, 20.0, 0.5, t.j.unit("s"));
   public final t glow = this.number("glow", "Glow", "Its light, brightest where hits pile up", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Splashes where other players land hits too", false);

   public v() {
      super("hit_splash", "Hit Splash", "Glowing splashes where your hits land", "droplets", dev.uwuclient.eb.b.COMBAT);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   @Override
   protected void onEnable() {
      q.prepare();
   }

   @Override
   protected void onDisable() {
      w.clear();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
