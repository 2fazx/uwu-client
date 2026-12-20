package dev.uwuclient.et;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;

public final class j extends v {
   public final y style = this.mode("style", "Style", "What drifts through the air", "Motes", b.names());
   public final y palette = this.mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t amount = this.number("amount", "Amount", "How many drift around you", 1.0, 0.1, 2.0, 0.05, t.j.PERCENT);
   public final t size = this.number("size", "Size", null, 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t glow = this.number("glow", "Glow", "The soft light around each one", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Speed", "How fast they drift; at 0 they hang still", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t twinkle = this.number("twinkle", "Twinkle", "How much they sparkle and breathe", 0.5, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t range = this.number("range", "Range", "How far around you they appear, in blocks", 24.0, 8.0, 40.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v depthOfField = this.bool("depth_of_field", "Depth of field", "The closest ones melt into soft bokeh", true);
   public final dev.uwuclient.eb.k.v react = this.bool("react", "React to you", "They swirl aside as you move through them", true);
   public final dev.uwuclient.eb.k.v curious = this.bool("curious", "Curious", "Stand still and a few drift over to circle around you", false);
   public final t daylight = this.number("daylight", "Daylight", "How many stay out in the open by day", 0.5, 0.0, 1.0, 0.05, t.j.PERCENT);

   public j() {
      super("ambience", "Ambience", "Glowing particles drifting through the world around you", "sparkles", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.curious.visibleWhen(() -> !b.byName(this.style.get()).falls);
   }
}
