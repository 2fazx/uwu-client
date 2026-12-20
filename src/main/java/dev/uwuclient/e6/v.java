package dev.uwuclient.e6;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;

public final class v extends dev.uwuclient.eb.v {
   public static final String EVERYONE = "Everyone";
   public static final String YOURS = "Your hits";
   public final y palette = this.section("Look").mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t glow = this.number("glow", "Glow", "How brightly a hit lights them up", 0.8, 0.2, 1.0, 0.05, t.j.PERCENT);
   public final t duration = this.number("duration", "Duration", "How long the light lingers", 0.8, 0.4, 2.0, 0.1, t.j.unit("s"));
   public final y who = this.section("Hits").mode("who", "Whose hits", "Every hit you see, or only the ones you land", "Everyone", "Everyone", "Your hits");
   public final dev.uwuclient.eb.k.v crits = this.bool("crits", "Critical stars", "A burst of stars where a critical hit lands", true);
   public final t stars = this.number("stars", "Stars", "How many stars a critical hit throws", 1.0, 0.25, 2.0, 0.05, t.j.MULTIPLIER);
   public final dev.uwuclient.eb.k.v kills = this.section("Kills").bool("kills", "Light pillar", "A pillar of light where your kills fall", true);
   public final dev.uwuclient.eb.k.v ring = this.bool("ring", "Shockwave", "A ring of light that rolls over the ground", true);

   public v() {
      super("ripple", "Ripple", "A wave of light where every hit lands", "waves", b.COMBAT);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.stars.visibleWhen(this.crits::enabled);
      this.ring.visibleWhen(this.kills::enabled);
   }

   @Override
   protected void onEnable() {
      q.moduleChanged();
   }

   @Override
   protected void onDisable() {
      q.moduleChanged();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
