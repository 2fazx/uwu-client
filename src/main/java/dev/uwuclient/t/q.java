package dev.uwuclient.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;

public final class q extends v {
   public final y style = this.mode("style", "Style", "Frosted glass, a solid pill or only the name", "Glass", new String[]{"Glass", "Solid", "Minimal"});
   public final dev.uwuclient.eb.k.v faces;
   public final y health;
   public final dev.uwuclient.eb.k.v belowName;
   public final dev.uwuclient.eb.k.v own;
   public final dev.uwuclient.eb.k.v mobs;
   public final y items;
   public final t itemRange;
   public final dev.uwuclient.eb.k.v piles;
   public final t size;
   public final t shrink;
   public final t opacity;
   public final y font;
   public final dev.uwuclient.eb.k.v teamColours;
   public final y walls;
   public final t entityRange;

   public q() {
      super("name_tags", "Name Tags", "Clean tags for players, pets and the items around you", "tag", b.RENDER);
      this.section("Players");
      this.faces = this.bool("faces", "Faces", "Their face next to the name (mobs get an icon)", true);
      this.health = this.mode("health", "Health", "A line along the tag, or hearts as a number", "Bar", new String[]{"Off", "Bar", "Hearts"});
      this.belowName = this.bool("below_name", "Below name", "The line a server shows under names, like a score", true);
      this.own = this.bool("own", "Your own tag", "See your own tag in third person", true);
      this.section("Mobs & items");
      this.mobs = this.bool("mobs", "Named mobs", "Pets and every other mob with a name", true);
      this.items = this.mode("items", "Dropped items", "Name and amount above items on the ground", "Nearby", new String[]{"Off", "Looking at", "Nearby"});
      this.itemRange = this.number(
         "item_range", "Item range", "How far away loaded item tags show, including through walls", 12.0, 4.0, 128.0, 1.0, t.j.unit(" blocks")
      );
      this.itemRange.visibleWhen(() -> !this.items.is("Off"));
      this.piles = this.bool("piles", "Group piles", "Items lying together share one card", true);
      this.piles.visibleWhen(() -> !this.items.is("Off"));
      this.section("Look");
      this.size = this.number("size", "Size", null, 1.0, 0.5, 2.0, 0.05, t.j.PERCENT);
      this.shrink = this.number("shrink", "Shrink with distance", "At 0% every tag keeps the same size", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.opacity = this.number("opacity", "Background opacity", null, 0.8, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.opacity.visibleWhen(() -> !this.style.is("Minimal"));
      this.font = this.mode("font", "Font", "uwu client's Inter or Minecraft's own letters", "uwu client", new String[]{"uwu client", "Minecraft"});
      this.teamColours = this.bool("team_colours", "Team colours", "Names in the colours the server gives them", true);
      this.section("Visibility");
      this.walls = this.mode(
         "walls", "Through walls", "Players, mobs and dropped items behind blocks; sneaking tags stay hidden", "Dim", new String[]{"Hide", "Dim", "Show"}
      );
      this.entityRange = this.number(
         "entity_range", "Player & mob range", "Maximum distance for player and mob tags", 128.0, 4.0, 512.0, 1.0, t.j.unit(" blocks")
      );
      this.enabledByDefault();
   }

   public f.i look() {
      String var1 = this.style.get();

      return switch (var1) {
         case "Solid" -> f.i.SOLID;
         case "Minimal" -> f.i.MINIMAL;
         default -> f.i.GLASS;
      };
   }

   @Override
   protected void onDisable() {
      B0.m396();
   }
}
