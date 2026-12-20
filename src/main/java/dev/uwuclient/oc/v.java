package dev.uwuclient.oc;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class v extends dev.uwuclient.eb.v {
   public static final String AUTO = "Auto";
   public static final String DISTANCE = "Distance";
   public static final String TILT_SHIFT = "Tilt-shift";
   public final y focus = this.section("Focus").mode("focus", "Focus", "What the lens keeps sharp", "Auto", "Auto", "Distance", "Tilt-shift");
   public final t speed = this.number("speed", "Focus speed", "How quickly the focus follows your look", 1.0, 0.25, 3.0, 0.05, t.j.MULTIPLIER);
   public final dev.uwuclient.eb.k.v near = this.bool("near", "Near blur", "What is closer than the focus melts away too", true);
   public final t distance = this.number("distance", "Distance", "Everything nearer than this stays sharp", 24.0, 4.0, 96.0, 1.0, t.j.unit(" blocks"));
   public final t band = this.number("band", "Sharp band", "How much of the picture stays sharp", 0.26, 0.06, 0.6, 0.02, t.j.PERCENT);
   public final y shape = this.section("Lens").mode("shape", "Bokeh", "The shape lights take when they blur", n.ROUND.displayName, n.names());
   public final t blur = this.number("blur", "Blur", "How soft the out-of-focus world becomes", 0.5, 0.1, 1.0, 0.05, t.j.PERCENT);
   public final t highlights = this.number("highlights", "Highlights", "How brightly lights bloom into discs", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t fringe = this.number("fringe", "Fringe", "A soft lilac edge around every disc", 0.45, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v swirl = this.bool("swirl", "Swirl", "Discs near the edges turn, like an old lens", false);

   public v() {
      super("bokeh", "Bokeh", "Sharp where you look, creamy light behind", "aperture", b.RENDER);
      this.speed.visibleWhen(() -> this.focus.is("Auto"));
      this.near.visibleWhen(() -> this.focus.is("Auto"));
      this.distance.visibleWhen(() -> this.focus.is("Distance"));
      this.band.visibleWhen(() -> this.focus.is("Tilt-shift"));
   }
}
