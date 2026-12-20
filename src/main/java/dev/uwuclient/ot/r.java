package dev.uwuclient.ot;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

final class r {
   static final int SIZE = 4096;
   private static final int LEAST_GROUND = 40;
   private static final int LEAST_VARIED = 6;
   private static final int CAVE_AIR = 512;
   private static final int DUNGEON_WALLS = 6;
   private static final int DUNGEON_HIGH_WALLS = 16;
   private static final int SHAFT_WEBS = 5;
   private static final int CHAMBER_TUFF = 48;
   private static final int CHAMBER_COPPER = 5;
   private static final int CITY_SCULK = 8;
   private static final Set<String> OWN = Set.of(
      "trapped_chest",
      "ender_chest",
      "dropper",
      "crafter",
      "furnace",
      "blast_furnace",
      "smoker",
      "brewing_stand",
      "enchanting_table",
      "smithing_table",
      "grindstone",
      "stonecutter",
      "loom",
      "cartography_table",
      "fletching_table",
      "composter",
      "beacon",
      "respawn_anchor",
      "lodestone",
      "jukebox",
      "farmland",
      "wheat",
      "carrots",
      "potatoes",
      "beetroots",
      "melon_stem",
      "pumpkin_stem",
      "attached_melon_stem",
      "attached_pumpkin_stem",
      "torchflower_crop",
      "pitcher_crop",
      "nether_wart",
      "sugar_cane",
      "bamboo",
      "melon",
      "pumpkin",
      "observer",
      "piston",
      "sticky_piston",
      "comparator",
      "repeater"
   );
   private static final Set<String> CHAMBER = Set.of("barrel", "hopper", "dispenser", "crafting_table", "cactus");
   private final int[] blocks = new int[((r.x[])EnumValues.values(r.x.class)).length];
   private int filler;
   boolean mossyBelow;
   long cubes;
   int nearest = -1;
   private final Map<String, Integer> names = new TreeMap<>();

   static r.x kind(String var0) {
      if (var0.equals("air") || var0.equals("cave_air") || var0.equals("void_air")) {
         return r.x.AIR;
      } else if (OWN.contains(var0) || var0.endsWith("shulker_box") || var0.endsWith("copper_chest") || var0.endsWith("anvil")) {
         return r.x.OWN;
      } else if (CHAMBER.contains(var0) || var0.endsWith("_bed")) {
         return r.x.CHAMBER;
      } else if (var0.startsWith("waxed_")) {
         return r.x.COPPER;
      } else if (var0.startsWith("sculk")) {
         return r.x.SCULK;
      } else if (!var0.contains("tuff_brick") && !var0.startsWith("polished_tuff") && !var0.equals("chiseled_tuff")) {
         return switch (var0) {
            case "chest" -> r.x.CHEST;
            case "spawner" -> r.x.SPAWNER;
            case "cobblestone" -> r.x.COBBLESTONE;
            case "mossy_cobblestone" -> r.x.MOSSY;
            case "cobweb" -> r.x.WEB;
            default -> !var0.equals("glass") && !var0.endsWith("_glass") ? r.x.GROUND : r.x.GLASS;
         };
      } else {
         return r.x.TUFF;
      }
   }

   void clear() {
      Arrays.fill(this.blocks, 0);
      this.filler = 0;
      this.mossyBelow = false;
      this.cubes = 0L;
      this.nearest = -1;
      this.names.clear();
   }

   void add(r.x var1, String var2, int var3) {
      this.blocks[var1.ordinal()] += var3;
      if (var1 != r.x.AIR) {
         this.filler = Math.max(this.filler, var3);
      }

      if (var1 == r.x.CHEST || var1 == r.x.SPAWNER || var1 == r.x.CHAMBER || var1 == r.x.GLASS || var1 == r.x.OWN) {
         this.names.merge(var2, var3, Integer::sum);
      }
   }

   int count(r.x var1) {
      return this.blocks[var1.ordinal()];
   }

   boolean real() {
      int var1 = this.count(r.x.AIR);
      return 4096 - var1 >= 40 && (var1 >= 512 || 4096 - var1 - this.filler >= 6);
   }

   boolean airy() {
      return this.count(r.x.AIR) >= 2048;
   }

   r.q thing() {
      int var1 = this.count(r.x.CHEST);
      int var2 = this.count(r.x.SPAWNER);
      int var3 = this.count(r.x.CHAMBER);
      int var4 = this.count(r.x.GLASS);
      if (this.count(r.x.OWN) > 0) {
         return r.q.PLACED;
      } else if (var1 + var2 + var3 + var4 == 0) {
         return r.q.NOTHING;
      } else if (var2 <= 1 && var1 <= 3 && var3 <= 20 && this.count(r.x.TUFF) >= 48 && this.count(r.x.COPPER) >= 5) {
         return r.q.NATURAL;
      } else if (var2 <= 1 && var1 <= 2 && var3 + var4 <= 0) {
         int var5 = this.count(r.x.COBBLESTONE);
         int var6 = this.count(r.x.MOSSY);
         boolean var7 = var6 > 0 && var5 + var6 >= 6 || this.mossyBelow && var5 >= 16;
         boolean var8 = var1 == 0 && this.count(r.x.WEB) >= 5;
         return !var7 && !var8 && this.count(r.x.SCULK) < 8 ? r.q.PLACED : r.q.NATURAL;
      } else {
         return r.q.PLACED;
      }
   }

   String names() {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : this.names.entrySet()) {
         if (var1.length() > 100) {
            return var1.append(", ...").toString();
         }

         var1.append(var1.isEmpty() ? "" : ", ").append((String)var3.getKey()).append(' ').append(var3.getValue());
      }

      return var1.toString();
   }

   static enum q {
      NOTHING,
      NATURAL,
      PLACED;
   }

   static enum x {
      AIR,
      GROUND,
      CHEST,
      SPAWNER,
      CHAMBER,
      GLASS,
      OWN,
      COBBLESTONE,
      MOSSY,
      WEB,
      TUFF,
      COPPER,
      SCULK;
   }
}
