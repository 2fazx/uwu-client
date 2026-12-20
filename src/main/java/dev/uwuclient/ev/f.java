package dev.uwuclient.ev;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;

public final class f extends v {
   public final y style = this.mode("style", "Style", "Every edge, or only the corners", "Outline", new String[]{"Outline", "Corners"});
   public final w color = this.color("color", "Colour", null, -4907020, true).followsAccent();
   public final dev.uwuclient.eb.k.v gradient = this.bool("gradient", "Gradient", "Blend into a second colour towards the top", true);
   public final w color2 = this.color("color2", "Second colour", null, -42279, true).followsAccent();
   public final t width = this.number("width", "Line width", null, 2.0, 0.5, 5.0, 0.5, t.j.unit(" px"));
   public final t glow = this.number("glow", "Glow", "A soft halo of light around the lines", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t fill = this.number("fill", "Fill", "Tint the faces as well", 0.0, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t aimLight = this.number("aim_light", "Aim light", "A soft light that follows your crosshair over the block", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v glide = this.bool("glide", "Glide", "Slide smoothly from block to block", true);
   public final t speed = this.number("speed", "Animation speed", "How fast the outline glides, fades and shimmers", 1.0, 0.25, 3.0, 0.05, t.j.MULTIPLIER);
   public final t shimmer = this.number("shimmer", "Shimmer", "Now and then, a sheen of light sweeps over the edges", 0.4, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v mining = this.bool("mining", "Mining progress", "The outline draws itself in while you break a block", true);
   public final dev.uwuclient.eb.k.v feedback = this.bool("feedback", "Feedback", "A flash when you place a block, a ripple when one breaks", true);
   public final dev.uwuclient.eb.k.v hiddenEdges = this.bool("hidden_edges", "Hidden edges", "Faintly dashed edges behind the block, like a blueprint", false);

   public f() {
      super("block_outline", "Block Outline", "A cleaner outline for the block you target", "square-dashed", b.RENDER);
      this.color2.visibleWhen(this.gradient::enabled);
   }

   public boolean corners() {
      return this.style.is("Corners");
   }
}
