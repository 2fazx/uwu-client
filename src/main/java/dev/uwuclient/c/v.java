package dev.uwuclient.c;

public final class v extends dev.uwuclient.eb.v implements i {
   public final dev.uwuclient.eb.k.m storages = this.add(
         new dev.uwuclient.eb.k.m("storages", "Storages", "Choose which storages light up", "storage", "storages", "package-search", m.defaults())
      )
      .catalog(m::choices);
   public final dev.uwuclient.eb.k.y colours = this.section("Look")
      .mode("colours", "Colours", "Each storage in its own colour, or all in one palette", "By type", n.modes())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number("opacity", "Fill", "How solid the boxes are", 0.7, 0.1, 0.9, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t glow = this.number("halo", "Glow", "A soft glow around the boxes", 0.5, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.v tracers = this.section("Tracers").bool("tracers", "Tracers", "A line from your crosshair to each storage", true);
   public final dev.uwuclient.eb.k.y walls = this.section("Visibility")
      .mode("walls", "Behind blocks", "How storages behind blocks show", "Soft", "Soft", "Bright", "Hide");
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far away storages still show", 96.0, 8.0, 256.0, 8.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.v opened = this.bool("opened", "Dim opened", "Storages you opened glow softer", true);

   public v() {
      super("storage_esp", "Storage ESP", "Chests and every other storage, through walls", "package-search", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.colours.is("Custom"));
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
