package dev.uwuclient.en;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;

public final class a extends v {
   public static final String FOLDED = "Folded";
   public static final String UNFOLDED = "Unfolded";
   public final dev.uwuclient.eb.k.y design = this.mode("design", "Wings", "Which wings you wear", f.SERAPH.label, f.labels());
   public final dev.uwuclient.eb.k.w colour = this.section("Look").color("tint", "Colour", "The colour in your wings", -4222985, false).followsAccent();
   public final dev.uwuclient.eb.k.t size = this.number(
      "size", "Size", "How large they are (drag a wingtip in the wardrobe)", 1.0, 0.5, 1.6, 0.01, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t glow = this.number(
      "glow", "Glow", "How brightly they shine in the dark", 0.7, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.y rest = this.section("Movement").mode("rest", "At rest", "How they rest while you stand", "Folded", "Folded", "Unfolded");
   public final dev.uwuclient.eb.k.v jump = this.bool("jump", "Beat as you jump", "Two strong beats lift you off the ground", true);
   public final dev.uwuclient.eb.k.v elytra = this.bool("elytra", "In place of your elytra", "Gliding, your wings carry you instead", true);

   public a() {
      super("wings", "Wings", "Real, living wings on your back", "feather", b.COSMETICS);
   }

   public f selected() {
      return f.byLabel(this.design.get());
   }

   public boolean restsOpen() {
      return this.rest.is("Unfolded");
   }

   public boolean flapOnJump() {
      return this.jump.enabled();
   }

   public float size() {
      return this.size.get().floatValue();
   }

   @Override
   protected void onEnable() {
      w.prepare();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
