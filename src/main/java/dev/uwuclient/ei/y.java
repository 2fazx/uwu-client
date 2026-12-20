package dev.uwuclient.ei;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.ey.d;

public final class y extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.y design = this.mode("design", "Halo", "Which halo you wear", h.SERAPH.label, h.labels());
   public final dev.uwuclient.eb.k.v skin = this.section("Look").bool("skin_colour", "Match your skin", "Its colour comes from the skin you wear", false);
   public final w colour = this.color("tint", "Colour", "The colour of its light", -4222985, false).followsAccent();
   public final t size = this.number("size", "Size", "How wide the ring is", 1.0, 0.7, 1.4, 0.05, t.j.PERCENT);
   public final t glow = this.number("glow", "Glow", "How brightly it shines", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t height = this.number("height", "Height", "How far it floats above your head", 1.0, 0.6, 1.8, 0.05, t.j.PERCENT);
   public final t follow = this.section("Movement")
      .number("follow", "Follow your head", "How far it tilts as you look up and down", 0.4, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v floats = this.bool("float", "Float", "It bobs and sways softly over your head", true);

   public y() {
      super("halo", "Halo", "A gently glowing halo", "circle-dashed", dev.uwuclient.eb.b.COSMETICS);
      this.colour.visibleWhen(() -> !this.skin.enabled());
   }

   public h selected() {
      return h.byLabel(this.design.get());
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
