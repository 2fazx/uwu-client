package dev.uwuclient.e_;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class e extends v {
   private static final int[] MEMORY_SECONDS = new int[]{30, 120, 600, 0};
   public final y tone = this.section("The grey world").mode("tone", "Tone", "The shade the world waits in", "Lilac", o.names());
   public final t hint = this.number("hint", "Hint of colour", "How much colour the grey world keeps", 0.06, 0.0, 0.5, 0.01, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v living = this.bool("living", "Living colour", "Players, mobs and items keep their colour", true);
   public final t brush = this.section("Your brush")
      .number("brush", "Brush size", "How far colour blooms around you", 6.0, 3.0, 12.0, 0.5, t.j.unit(" blocks"));
   public final y memory = this.mode(
      "memory", "Memory", "How long colour stays where you have been", "2 min", new String[]{"30 s", "2 min", "10 min", "Forever"}
   );
   public final dev.uwuclient.eb.k.v splashes = this.bool("splashes", "Splashes", "Landings, hits and blasts splash colour", true);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Colour blooms where they walk too", false);

   public e() {
      super("chroma", "Chroma", "The world waits in grey, and colour blooms wherever you walk", "paintbrush", b.RENDER);
   }

   public int memorySeconds() {
      int var1 = this.memory.index();
      return var1 >= 0 && var1 < MEMORY_SECONDS.length ? MEMORY_SECONDS[var1] : 120;
   }

   @Override
   protected void onEnable() {
      n.onEnable();
   }
}
