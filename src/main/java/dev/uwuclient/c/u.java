package dev.uwuclient.c;

public final class u extends dev.uwuclient.eb.v implements i {
   public static final String LOOKING = "Looking at";
   public static final String NEARBY = "Nearby";
   public static final String ALWAYS = "Always";
   public final dev.uwuclient.eb.k.m types = this.add(
         new dev.uwuclient.eb.k.m("types", "Block entities", "Choose which kinds you inspect", "block entity", "block entities", "bug", k.defaults())
      )
      .catalog(k::choices);
   public final dev.uwuclient.eb.k.y card = this.section("Packets")
      .mode("card", "Data card", "When the card with what the server sent shows", "Looking at", "Looking at", "Nearby", "Always");
   public final dev.uwuclient.eb.k.v pings = this.bool("pings", "Packet flashes", "A flash of light with every packet that arrives", true);
   public final dev.uwuclient.eb.k.v ghosts = this.bool("ghosts", "Ghosts", "Also what packets spoke of but the world does not hold", true);
   public final dev.uwuclient.eb.k.y colours = this.section("Look")
      .mode("colours", "Colours", "Each kind in its own colour, or all in one palette", "By type", n.modes())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number("opacity", "Fill", "How solid the boxes are", 0.55, 0.1, 0.9, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t glow = this.number("halo", "Glow", "A soft glow around the boxes", 0.5, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.v tracers = this.section("Tracers").bool("tracers", "Tracers", "A line from your crosshair to each block entity", false);
   public final dev.uwuclient.eb.k.y walls = this.section("Visibility")
      .mode("walls", "Behind blocks", "How block entities behind blocks show", "Soft", "Soft", "Bright", "Hide");
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far away block entities still show", 32.0, 8.0, 128.0, 8.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );

   public u() {
      super("block_entity_debug", "Block Entity Debug", "What the server sends about block entities, live", "bug", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.colours.is("Custom"));
   }

   @Override
   protected void onEnable() {
      h.seed();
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
