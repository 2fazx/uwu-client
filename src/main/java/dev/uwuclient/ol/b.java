package dev.uwuclient.ol;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Arrays;

public final class b extends dev.uwuclient.eb.v {
   public static final String SEED = "Seed";
   public static final String LOADED = "Loaded chunks";
   public static final String LOOK = "When you look";
   public static final String ALWAYS = "Always";
   public static final String OFF = "Off";
   public static final String STARDUST = "Stardust";
   public static final String GLOW = "Glow";
   public static final String DEPTH = "Depth";
   static final String DONUT_SEED = "6608149111735331168";
   public final dev.uwuclient.eb.k.v light = this.bool("light", "Cave light", "Caves glow through the rock", true);
   public final dev.uwuclient.eb.k.y source = this.mode(
      "source", "Caves from", "The seed needs no loaded chunks", "Seed", new String[]{"Seed", "Loaded chunks"}
   );
   public final dev.uwuclient.eb.k.l seed = this.add(
         new dev.uwuclient.eb.k.l("seed", "World seed", "Donut SMP's is already filled in", "6608149111735331168", 64)
      )
      .placeholder("Seed");
   public final t range = this.number("range", "Range", "How far around you caves show", 12.0, 3.0, 30.0, 1.0, t.j.unit(" chunks"));
   public final t below = this.number("below", "From Y", "Caves show only under this height", 48.0, -48.0, 64.0, 1.0, t.j.INTEGER);
   public final t above = this.number("above", "Down to Y", "Deeper caves are left out", -64.0, -64.0, 48.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v tunnels = this.section("Tunnels")
      .bool("tunnels", "Drill tunnels", "Three by three tunnels, straight, slanting or sloping", true);
   public final dev.uwuclient.eb.k.v narrow = this.bool("narrow", "Narrow tunnels", "Also those one or two blocks wide (needs the seed)", false);
   public final dev.uwuclient.eb.k.v rooms = this.bool("rooms", "Dug rooms", "Rooms players dug into the rock (needs the seed)", true);
   public final t shortest = this.number("shortest", "Shortest tunnel", "Shorter ones are left out", 12.0, 8.0, 80.0, 1.0, t.j.unit(" blocks"));
   public final dev.uwuclient.eb.k.v alerts = this.bool("alerts", "Alerts", "A message when a new tunnel or room is found", true);
   public final w dug = this.color("dug", "Colour", "The light of what players dug", -15253, false);
   public final dev.uwuclient.eb.k.y labels = this.section("Labels")
      .mode("labels", "Labels", "How big a cave is and how far", "When you look", "When you look", "Always", "Off");
   public final t smallest = this.number("smallest", "Smallest cave", "Caves are rated 1 to 7; lower ones get no label", 4.0, 1.0, 7.0, 1.0, t.j.INTEGER);
   public final t most = this.number("most", "At once", "Most labels on screen", 4.0, 1.0, 12.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v nearest = this.bool("nearest", "Nearest big cave", "The nearest cave from 5 up keeps its label", true);
   public final dev.uwuclient.eb.k.y style = this.section("Look")
      .mode("style", "Style", "Small stars in a soft haze, or the haze alone", "Stardust", "Stardust", "Glow");
   public final dev.uwuclient.eb.k.y colours = this.mode("colours", "Colours", "By how roomy it is, or by how deep it lies", "Violet", colourNames());
   public final dev.uwuclient.eb.k.v behind = this.bool("behind", "Only behind rock", "No light in the cave you stand in", true);
   public final dev.uwuclient.eb.k.v flow = this.bool("flow", "Flow", "The light streams slowly from roomy to narrow", true);
   public final t strength = this.number("strength", "Strength", "How strongly the light shows", 0.6, 0.15, 1.0, 0.05, t.j.PERCENT);
   public final t size = this.number("size", "Size", "How large the stars and their haze are", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);

   public b() {
      super("cave_analyzer", "Cave Analyzer", "Caves from the seed and drill tunnels", "mountain", dev.uwuclient.eb.b.WORLD);
      this.source.visibleWhen(this.light::enabled);
      this.seed.visibleWhen(() -> this.source.is("Seed") || this.tunnels.enabled() || this.rooms.enabled());
      this.range.visibleWhen(this.light::enabled);
      this.below.visibleWhen(this.light::enabled);
      this.above.visibleWhen(this.light::enabled);
      this.narrow.visibleWhen(this.tunnels::enabled);
      this.shortest.visibleWhen(this.tunnels::enabled);
      this.alerts.visibleWhen(this::digs);
      this.dug.visibleWhen(this::digs);
      this.smallest.visibleWhen(() -> !this.labels.is("Off"));
      this.most.visibleWhen(() -> !this.labels.is("Off"));
      this.nearest.visibleWhen(() -> !this.labels.is("Off"));
   }

   private boolean digs() {
      return this.tunnels.enabled() || this.rooms.enabled();
   }

   private static String[] colourNames() {
      String[] var0 = B0.m84();
      String[] var1 = Arrays.copyOf(var0, var0.length + 1);
      var1[var0.length] = "Depth";
      return var1;
   }

   @Override
   protected void onDisable() {
      l.disabled();
   }
}
