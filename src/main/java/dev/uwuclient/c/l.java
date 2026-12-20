package dev.uwuclient.c;

public final class l extends dev.uwuclient.eb.v implements i {
   public final dev.uwuclient.eb.k.m blocks = this.add(
         new dev.uwuclient.eb.k.m("blocks", "Blocks", "Choose which blocks light up", "block", "blocks", "gem", hs.defaults())
      )
      .catalog(hs::choices);
   public final dev.uwuclient.eb.k.y colours = this.section("Look")
      .mode("colours", "Colours", "Each block in its own colour, or all in one palette", "By type", n.modes())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number("opacity", "Fill", "How solid the boxes are", 0.7, 0.1, 0.9, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t glow = this.number("halo", "Glow", "A soft glow around the boxes", 0.5, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.v veins = this.bool("veins", "Join veins", "Blocks that touch are one shape", true);
   public final dev.uwuclient.eb.k.v tracers = this.section("Tracers").bool("tracers", "Tracers", "A line from your crosshair to each find", true);
   public final dev.uwuclient.eb.k.y walls = this.section("Visibility")
      .mode("walls", "Behind blocks", "How finds behind blocks show", "Soft", "Soft", "Bright", "Hide");
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far around you blocks are looked for", 48.0, 8.0, 128.0, 8.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );

   public l() {
      super("block_esp", "Block ESP", "The blocks you choose, through walls", "gem", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.colours.is("Custom"));
   }

   @Override
   protected void onEnable() {
      c.restart();
   }

   @Override
   public dev.uwuclient.eb.k.t glow() {
      return this.glow;
   }

   @Override
   public dev.uwuclient.eb.k.t fill() {
      return this.fill;
   }

   @Override
   public dev.uwuclient.eb.k.y walls() {
      return this.walls;
   }

   @Override
   public dev.uwuclient.eb.k.v tracers() {
      return this.tracers;
   }
}
