package dev.uwuclient.k;

import dev.uwuclient.et.s;
import java.util.List;

public final class t extends dev.uwuclient.eb.v {
   public static final String CLASSIC = "Classic";
   public static final String LIGHT_SCAN = "Light scan";
   public static final String SMART = "Smart";
   public final dev.uwuclient.eb.k.y method = this.section("Detection")
      .mode("method", "Method", "Classic finds the most, Smart is surest", "Classic", "Classic", "Light scan", "Smart");
   public final dev.uwuclient.eb.k.t distance = this.number(
      "distance", "Simulation distance", "How far from a player the server grows things", 5.0, 2.0, 16.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" chunks")
   );
   public final dev.uwuclient.eb.k.t count = this.number(
      "count", "Sensitivity", "Grown crystals and plants a spot needs", 6.0, 1.0, 20.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.t simDistance = this.number(
      "sim_distance", "Simulation distance", "How far from a player the server grows things", 4.0, 2.0, 16.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" chunks")
   );
   public final dev.uwuclient.eb.k.v autoSize = this.bool("auto_size", "Auto size", "Smaller areas when there are many finds", true);
   public final dev.uwuclient.eb.k.v alerts = this.bool("alerts", "Alerts", "A notification when something is found", true);
   public final dev.uwuclient.eb.k.v geodes = this.section("Geodes").bool("geodes", "Geodes", "Crystals only grow where a player stays", true);
   public final dev.uwuclient.eb.k.t sensitivity = this.number(
      "sensitivity", "Sensitivity", "Crystals a geode needs to count as grown", 12.0, 1.0, 100.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.v mined = this.bool("mined", "Mined geodes", "Also large geodes someone emptied", false);
   public final dev.uwuclient.eb.k.v deepOnly = this.bool("deep_only", "Below Y 16", "Only scan where geodes grow: much lighter", false);
   public final dev.uwuclient.eb.k.v plants = this.section("Plants").bool("plants", "Plants", "Spots where everything is fully grown", true);
   public final dev.uwuclient.eb.k.t plantSensitivity = this.number(
      "plant_sensitivity", "Plant sensitivity", "Grown plants a spot needs, counted in kelp", 6.0, 1.0, 50.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.v kelp = this.bool("kelp", "Kelp", "The strongest sign of them", true);
   public final dev.uwuclient.eb.k.v caveVines = this.bool("cave_vines", "Cave vines", "Glow berry vines in lush caves", true);
   public final dev.uwuclient.eb.k.v vines = this.bool("vines", "Vines", "Strings that reached the ground", true);
   public final dev.uwuclient.eb.k.v bamboo = this.bool("bamboo", "Bamboo", "Stalks at their full height", true);
   public final dev.uwuclient.eb.k.v cocoa = this.bool("cocoa", "Cocoa", "Ripe pods", true);
   public static final String TERRAIN = "Terrain";
   public static final String FLAT = "Flat";
   public final dev.uwuclient.eb.k.y style = this.section("Look")
      .mode("style", "Style", "Painted on the terrain, or a flat plate", "Terrain", "Terrain", "Flat");
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of the highlight", "uwu client", s.names()).renamed(s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -6071041, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number(
      "fill", "Fill", "How strongly the area is coloured", 0.35, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t glow = this.number("glow", "Glow", "Soft light around the edge", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t roundness = this.number(
      "roundness", "Roundness", "How round the corners are", 0.55, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v walls = this.bool("walls", "Through walls", "Its edge shows faintly through terrain", true);
   public final dev.uwuclient.eb.k.v labels = this.bool("labels", "Labels", "A tag above each area with its size and distance", true);
   public final dev.uwuclient.eb.k.v tracers = this.bool("tracers", "Tracers", "A line to every area", true);
   public final dev.uwuclient.eb.k.v strong = this.bool("strong", "Strong matches", "Brighter where different finds agree", true);
   public final dev.uwuclient.eb.k.v crystals = this.bool("crystals", "Crystals", "A soft dot on every crystal it counted", false);

   public t() {
      super("sus_chunk_finder", "Sus Chunk Finder", "Finds where players stayed by what grew", "radar", dev.uwuclient.eb.b.WORLD);
      this.color.visibleWhen(() -> this.palette.is("Custom"));

      for (dev.uwuclient.eb.k.d var2 : List.of(this.distance, this.count)) {
         var2.visibleWhen(() -> !this.smart());
      }

      for (dev.uwuclient.eb.k.d var6 : List.of(this.simDistance, this.autoSize, this.strong, this.crystals)) {
         var6.visibleWhen(this::smart);
      }

      this.geodes.visibleWhen(() -> !this.method.is("Light scan"));
      this.mined.visibleWhen(() -> !this.smart() || this.geodes.enabled());

      for (dev.uwuclient.eb.k.d var7 : List.of(this.sensitivity, this.deepOnly)) {
         var7.visibleWhen(() -> this.smart() && this.geodes.enabled());
      }

      this.plants.visibleWhen(() -> !this.method.is("Light scan"));
      this.plantSensitivity.visibleWhen(() -> this.smart() && this.plants.enabled());

      for (dev.uwuclient.eb.k.d var8 : List.of(this.kelp, this.caveVines, this.vines, this.bamboo, this.cocoa)) {
         var8.visibleWhen(() -> !this.method.is("Light scan") && this.plants.enabled());
      }
   }

   boolean smart() {
      return this.method.is("Smart");
   }

   b.w plain() {
      int var1 = (this.geodes.enabled() ? 1 : 0) | (this.plants.enabled() ? this.kinds() << 1 : 0) | 64;
      return new b.w(this.method.is("Light scan"), this.distance.intValue(), this.count.intValue(), var1, this.mined.enabled());
   }

   int kinds() {
      return (this.kelp.enabled() ? 1 : 0)
         | (this.caveVines.enabled() ? 2 : 0)
         | (this.vines.enabled() ? 4 : 0)
         | (this.bamboo.enabled() ? 8 : 0)
         | (this.cocoa.enabled() ? 16 : 0);
   }

   @Override
   protected void onDisable() {
      p.stop();
   }
}
