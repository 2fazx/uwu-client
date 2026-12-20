package dev.uwuclient.eb.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;

public final class n extends v {
   public final t global = this.number("global", "Overall speed", "Scales every animation in uwu client", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t menu = this.number("menu", "Menu transitions", "Opening, closing and moving between views", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t orbit = this.number("orbit", "Orbit", "How quickly the ring turns to a category", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t hover = this.number("hover", "Hover", "Highlights that follow your cursor", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t toggles = this.number("toggles", "Switches", "Switches, sliders and button presses", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t panels = this.number("panels", "Panels", "Settings panels opening and closing", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t cascade = this.number("cascade", "Cascade", "Modules flowing in one after another", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final dev.uwuclient.eb.k.v reduce = this.bool("reduce", "Reduce motion", "Calmer: no parallax, floating or cascades", false);

   public n() {
      super("motion", "Motion", "Animation speeds for every kind of animation", "waves", b.CLIENT, false);
   }
}
