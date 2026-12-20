package dev.uwuclient.x;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import java.util.List;

public final class h extends v {
   public final dev.uwuclient.eb.k.v entrances;
   public final dev.uwuclient.eb.k.v portals;
   public final dev.uwuclient.eb.k.v withers;
   public final dev.uwuclient.eb.k.y sensitivity;
   public final dev.uwuclient.eb.k.v notify;
   public final dev.uwuclient.eb.k.y memory;
   public final dev.uwuclient.eb.k.k clear;
   public final dev.uwuclient.eb.k.w color;
   public final dev.uwuclient.eb.k.v tiles;
   public final dev.uwuclient.eb.k.v beams;
   public final dev.uwuclient.eb.k.t range;
   public final dev.uwuclient.eb.k.v list;
   final k card;

   public h() {
      super("chunk_finder", "Chunk Finder", "Finds hidden bases under Y 0 from above", "scan-search", b.WORLD);
      this.section("Signals");
      this.entrances = this.bool("entrances", "Ways down", "Shafts, stairs and lifts into the hidden layer", true);
      this.portals = this.bool("portals", "Portal links", "Nether portals lead to a spot ×8 in the overworld", true);
      this.withers = this.bool("withers", "Wither farms", "The server tells everyone where withers spawn", true);
      this.section("Results");
      this.sensitivity = this.mode(
         "sensitivity", "Sensitivity", "Careful shows strong finds, Eager faint ones too", "Balanced", new String[]{"Careful", "Balanced", "Eager"}
      );
      this.notify = this.bool("notify", "Notify", "A notification for every likely base", true);
      this.memory = this.mode("memory", "Remember finds", "Keep finds per server, or only this session", "Per server", new String[]{"Per server", "Session"});
      this.clear = this.keybind("clear", "Clear finds", "Forgets every find in this world");
      this.section("Look");
      this.color = this.color("color", "Colour", null, -6923009, false).followsAccent();
      this.tiles = this.bool("tiles", "Highlight chunks", "Paint the chunks a find points at", true);
      this.beams = this.bool("beams", "Beams", "A soft beam over likely bases, seen from afar", true);
      this.range = this.number("range", "Show within", "Farther finds stay on the list only", 800.0, 64.0, 4000.0, 32.0, dev.uwuclient.eb.k.t.j.unit(" blocks"));
      this.list = this.bool("list", "Finds on screen", "The nearest finds and the way to go", true);
      this.card = new k(this);
   }

   public List<dev.uwuclient.o.p> parts() {
      return List.of(this.card);
   }

   float showAt() {
      String var1 = this.sensitivity.get();

      return switch (var1) {
         case "Careful" -> 0.6F;
         case "Eager" -> 0.3F;
         default -> 0.4F;
      };
   }

   float likelyAt() {
      String var1 = this.sensitivity.get();

      return switch (var1) {
         case "Careful" -> 0.88F;
         case "Eager" -> 0.65F;
         default -> 0.78F;
      };
   }

   @Override
   protected void onEnable() {
      w.enabled();
   }

   @Override
   protected void onDisable() {
      w.disabled();
   }
}
