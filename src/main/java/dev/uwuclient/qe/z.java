package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

final class z {
   private static final Set<String> MACHINES = Set.of(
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
      "note_block",
      "ender_chest",
      "comparator",
      "repeater",
      "daylight_detector",
      "conduit",
      "target",
      "redstone_block",
      "slime_block",
      "honey_block",
      "bookshelf",
      "crafting_table",
      "scaffolding",
      "item_frame",
      "armor_stand",
      "redstone_lamp",
      "beehive"
   );
   private static final Set<String> FARMS = Set.of(
      "kelp",
      "kelp_plant",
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
      "cactus",
      "cocoa",
      "sweet_berry_bush",
      "hay_block",
      "dried_kelp_block"
   );

   static z.w kind(String var0) {
      if (var0.equals("air") || var0.equals("cave_air") || var0.equals("deepslate") || var0.equals("stone") || var0.equals("tuff") || var0.endsWith("_ore")) {
         return z.w.NOTHING;
      } else if (var0.endsWith("shulker_box") || var0.equals("trapped_chest") || var0.endsWith("copper_chest")) {
         return z.w.OWN_STORAGE;
      } else if (var0.equals("chest") || var0.equals("barrel")) {
         return z.w.STORAGE;
      } else if (var0.equals("hopper") || var0.equals("dispenser") || var0.equals("dropper")) {
         return z.w.TRANSFER;
      } else if (var0.equals("observer") || var0.equals("piston") || var0.equals("sticky_piston") || var0.equals("crafter")) {
         return z.w.AUTOMATION;
      } else if (var0.equals("farmland")) {
         return z.w.SOIL;
      } else if (var0.equals("spawner")) {
         return z.w.SPAWNER;
      } else if (MACHINES.contains(var0) || var0.endsWith("anvil")) {
         return z.w.MACHINE;
      } else if (FARMS.contains(var0)) {
         return z.w.FARM;
      } else {
         switch (var0) {
            case "cobweb":
               return z.w.WEB;
            case "rail":
            case "powered_rail":
            case "detector_rail":
            case "activator_rail":
               return z.w.RAIL;
            case "torch":
            case "wall_torch":
            case "iron_chain":
            case "chain":
            case "lantern":
               return z.w.TORCH;
            case "mossy_cobblestone":
               return z.w.MOSSY;
            case "cobblestone":
               return z.w.COBBLE;
            case "end_portal_frame":
            case "iron_bars":
               return z.w.STRONGHOLD;
            case "amethyst_block":
            case "budding_amethyst":
            case "calcite":
            case "smooth_basalt":
            case "amethyst_cluster":
               return z.w.GEODE;
            case "crying_obsidian":
            case "netherrack":
            case "magma_block":
               return z.w.PORTAL;
            case "reinforced_deepslate":
            case "soul_lantern":
            case "soul_sand":
            case "soul_fire":
            case "packed_ice":
            case "blue_ice":
               return z.w.CITY;
            case "trial_spawner":
            case "vault":
            case "decorated_pot":
            case "oxidized_copper_grate":
               return z.w.COPPER;
            default:
               if (var0.startsWith("sculk")) {
                  return z.w.SCULK;
               } else if (var0.startsWith("waxed_")) {
                  return z.w.COPPER;
               } else if (var0.contains("tuff_brick") || var0.startsWith("polished_tuff") || var0.startsWith("chiseled_tuff")) {
                  return z.w.TUFF;
               } else if (var0.startsWith("deepslate_brick")
                  || var0.startsWith("deepslate_tile")
                  || var0.startsWith("polished_deepslate")
                  || var0.startsWith("chiseled_deepslate")
                  || var0.startsWith("cracked_deepslate")
                  || var0.startsWith("cobbled_deepslate")) {
                  return z.w.CITY;
               } else if (var0.contains("stone_brick")) {
                  return !var0.startsWith("mossy") && !var0.startsWith("cracked") && !var0.startsWith("infested") ? z.w.STRONGHOLD : z.w.WORN;
               } else if (!var0.startsWith("oak_") && !var0.startsWith("dark_oak_")) {
                  return !var0.endsWith("_planks")
                        && !var0.endsWith("_wool")
                        && (!var0.endsWith("_carpet") || var0.endsWith("moss_carpet"))
                        && !var0.endsWith("glass")
                        && !var0.endsWith("glass_pane")
                        && !var0.endsWith("_bed")
                        && !var0.endsWith("concrete")
                        && (!var0.endsWith("_powder") || !var0.contains("concrete"))
                        && !var0.endsWith("glazed_terracotta")
                        && (!var0.contains("quartz") || var0.contains("ore"))
                        && !var0.endsWith("_bricks")
                        && !var0.equals("bricks")
                        && !var0.endsWith("_stairs")
                        && !var0.endsWith("_slab")
                        && !var0.endsWith("_wall")
                        && !var0.endsWith("_door")
                        && !var0.endsWith("trapdoor")
                        && !var0.endsWith("_fence")
                        && !var0.endsWith("fence_gate")
                        && !var0.equals("ladder")
                        && !var0.endsWith("_sign")
                        && !var0.endsWith("_banner")
                        && !var0.endsWith("_button")
                        && !var0.endsWith("pressure_plate")
                        && !var0.equals("lever")
                        && (!var0.startsWith("redstone_") || var0.endsWith("ore"))
                        && !var0.equals("sea_lantern")
                        && !var0.equals("glowstone")
                        && !var0.equals("shroomlight")
                        && !var0.endsWith("froglight")
                        && !var0.endsWith("candle")
                        && !var0.endsWith("_head")
                        && !var0.endsWith("_skull")
                        && !var0.startsWith("smooth_stone")
                        && !var0.startsWith("polished_")
                        && !var0.endsWith("end_rod")
                        && !var0.equals("campfire")
                        && !var0.equals("soul_campfire")
                        && !var0.endsWith("_shelf")
                        && !var0.equals("iron_block")
                        && !var0.equals("gold_block")
                        && !var0.equals("diamond_block")
                        && !var0.equals("emerald_block")
                        && !var0.equals("netherite_block")
                        && !var0.endsWith("_log")
                        && !var0.endsWith("_wood")
                     ? z.w.NOTHING
                     : z.w.BUILT;
               } else {
                  return !var0.endsWith("planks") && !var0.endsWith("fence") && !var0.endsWith("log") && !var0.endsWith("slab") && !var0.endsWith("stairs")
                     ? (!var0.endsWith("leaves") && !var0.endsWith("sapling") ? z.w.BUILT : z.w.NOTHING)
                     : z.w.TIMBER;
               }
         }
      }
   }

   static boolean keep(z.w var0, String var1) {
      return var0 == z.w.STORAGE
         || var0 == z.w.OWN_STORAGE
         || var0 == z.w.TRANSFER
         || var1.equals("ender_chest")
         || var0 == z.w.SPAWNER
         || var1.equals("beacon")
         || var1.equals("enchanting_table")
         || var1.endsWith("anvil")
         || var1.equals("trial_spawner")
         || var1.equals("vault")
         || var1.equals("respawn_anchor")
         || var1.equals("tnt");
   }

   private z() {
   }

   static String shown(String var0) {
      if (!B0.m30()) {
         return var0;
      } else {
         StringBuilder var1 = new StringBuilder();

         for (String var5 : var0.split(", ")) {
            var1.append(var1.isEmpty() ? "" : ", ").append(B0.m50(var5));
         }

         return var1.toString();
      }
   }

   static long key(int var0, int var1, int var2) {
      return (var0 & 67108863L) << 38 | (var2 & 67108863L) << 12 | var1 & 4095L;
   }

   private static int keyX(long var0) {
      return (int)(var0 >> 38);
   }

   private static int keyZ(long var0) {
      return (int)(var0 << 26 >> 38);
   }

   private static int keyY(long var0) {
      return (int)(var0 << 52 >> 52);
   }

   static List<z.l> sites(Map<Long, z.o> var0, List<z.n> var1) {
      return sites(var0, var1, null);
   }

   static List<z.l> sites(Map<Long, z.o> var0, List<z.n> var1, d.v var2) {
      HashMap<Long, double[]> var3 = new HashMap<>();

      for (Entry var5 : var0.entrySet()) {
         long var6 = (Long)var5.getKey();
         if ((var2 == null || keyY(var6) < 0 && var2.includes(keyX(var6), keyZ(var6))) && !((z.o)var5.getValue()).empty()) {
            double[] var8 = part((Long)var5.getKey(), (z.o)var5.getValue(), var0);
            if (var8 != null && (var2 == null || var8[4] + var8[5] + var8[6] + var8[7] + var8[10] + var8[13] > 0.0)) {
               var3.put((Long)var5.getKey(), var8);
            }
         }
      }

      for (z.n var24 : var1) {
         if (var2 == null) {
            long var26 = key((int)Math.floor(var24.x) >> 4, (int)Math.floor(var24.y) >> 4, (int)Math.floor(var24.z) >> 4);
            double[] var28 = var3.computeIfAbsent(var26, var0x -> new double[14]);
            var28[8] += var24.blocks;
            double var9 = Math.clamp(var24.blocks / 1000.0, 0.02, 2.0);
            var28[0] += var24.x * var9;
            var28[1] += var24.y * var9;
            var28[2] += var24.z * var9;
            var28[3] += var9;
         }
      }

      ArrayList<z.l> var23 = new ArrayList<>();
      HashSet<Long> var25 = new HashSet<>();

      for (long var7 : var3.keySet()) {
         if (var25.add(var7)) {
            double[] var29 = new double[14];
            ArrayList var10 = new ArrayList<>(List.of(var7));
            ArrayList<Long> var11 = new ArrayList<>();

            while (!var10.isEmpty()) {
               long var12 = (Long)var10.remove(var10.size() - 1);
               var11.add(var12);
               double[] var14 = (double[])var3.get(var12);

               for (int var15 = 0; var15 < var29.length; var15++) {
                  var29[var15] += var14[var15];
               }

               for (int var32 = -2; var32 <= 2; var32++) {
                  for (int var16 = -2; var16 <= 2; var16++) {
                     for (int var17 = -2; var17 <= 2; var17++) {
                        long var18 = key(keyX(var12) + var32, keyY(var12) + var16, keyZ(var12) + var17);
                        if (var3.containsKey(var18) && var25.add(var18)) {
                           var10.add(var18);
                        }
                     }
                  }
               }
            }

            if (!(var29[3] <= 0.0)) {
               int var30 = (int)var29[4];
               int var13 = (int)var29[5];
               int var31 = (int)var29[6];
               int var33 = (int)var29[7];
               int var34 = (int)var29[8];
               int var35 = (int)var29[9];
               int var36 = (int)var29[10];
               double var19 = Math.min(90.0, var30 * 2.5)
                  + var13 * 9.0
                  + Math.min(40.0, var31 * 3.0)
                  + Math.min(15.0, var33 * 0.4)
                  + Math.min(24.0, var35 * 0.3);
               var19 += Math.min(var19 < 2.5 ? 8.0 : 18.0, var34 / 25.0);
               z.c var21 = heart(var11, var3);
               var23.add(new z.l(var21.x, var21.y, var21.z, var19, var30, var13, var36, var31, var33, var35, var34, box(var11), var21.storage, var21.farmSize));
            }
         }
      }

      var23.sort((var0x, var1x) -> var0x.certain() != var1x.certain() ? (var0x.certain() ? -1 : 1) : Double.compare(var1x.score, var0x.score));
      return var23;
   }

   private static z.c heart(List<Long> var0, Map<Long, double[]> var1) {
      double[] var2 = null;
      int var3 = 0;
      int var4 = 0;

      for (long var6 : var0) {
         double[] var8 = new double[14];

         for (int var9 = -1; var9 <= 1; var9++) {
            for (int var10 = -1; var10 <= 1; var10++) {
               for (int var11 = -1; var11 <= 1; var11++) {
                  double[] var12 = (double[])var1.get(key(keyX(var6) + var9, keyY(var6) + var10, keyZ(var6) + var11));

                  for (int var13 = 0; var12 != null && var13 < var8.length; var13++) {
                     var8[var13] += var12[var13];
                  }
               }
            }
         }

         var3 = Math.max(var3, (int)var8[4]);

         for (byte var18 = 1; var18 <= 3; var18 += 2) {
            double var19 = var8[7];
            double var20 = var8[11];
            double var14 = var8[12];
            double var16 = var8[13];
            if (var16 >= 48 * var18 && var19 >= 32 * var18
               || var19 >= 16 * var18 && var14 >= 6 * var18 && var20 >= 4 * var18
               || var14 >= 16 * var18 && var20 >= 16 * var18 && var8[9] >= 32 * var18) {
               var4 = Math.max(var4, var18 == 1 ? 1 : 2);
            }
         }

         if (var2 == null || var8[3] > var2[3]) {
            var2 = var8;
         }
      }

      return new z.c(var2[0] / var2[3], var2[1] / var2[3], var2[2] / var2[3], var3, var4);
   }

   private static int[] box(List<Long> var0) {
      int[] var1 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};

      for (long var3 : var0) {
         int[] var5 = new int[]{keyX(var3) << 4, keyY(var3) << 4, keyZ(var3) << 4};

         for (int var6 = 0; var6 < 3; var6++) {
            var1[var6] = Math.min(var1[var6], var5[var6]);
            var1[var6 + 3] = Math.max(var1[var6 + 3], var5[var6] + 16);
         }
      }

      return var1;
   }

   private static double[] part(long var0, z.o var2, Map<Long, z.o> var3) {
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var15 = 0;

      for (int var16 = -3; var16 <= 3; var16++) {
         for (int var17 = -2; var17 <= 2; var17++) {
            for (int var18 = -3; var18 <= 3; var18++) {
               z.o var19 = (z.o)var3.get(key(keyX(var0) + var16, keyY(var0) + var17, keyZ(var0) + var18));
               if (var19 != null) {
                  var4 += var19.of(z.w.WEB);
                  var5 += var19.of(z.w.RAIL);
                  var14 += var19.of(z.w.TIMBER);
                  var8 += var19.of(z.w.COPPER);
                  var9 += var19.of(z.w.TUFF);
                  var10 += var19.of(z.w.SCULK);
                  var11 += var19.of(z.w.CITY);
                  var12 += var19.of(z.w.STRONGHOLD);
                  var13 += var19.of(z.w.WORN);
                  if (Math.abs(var16) <= 1 && Math.abs(var17) <= 1 && Math.abs(var18) <= 1) {
                     var6 += var19.of(z.w.MOSSY);
                     var7 += var19.of(z.w.COBBLE);
                     var15 += var19.of(z.w.PORTAL);
                  }
               }
            }
         }
      }

      boolean var36 = var4 >= 2 || var5 >= 4 && var14 >= 8;
      boolean var37 = var6 >= 3 && var6 + var7 >= 8;
      boolean var38 = var9 >= 40 && var8 >= 5;
      boolean var39 = var10 >= 12 && var11 >= 10 || var10 >= 60;
      boolean var20 = var12 >= 40 && var13 * 6 > var12;
      int var21 = var2.of(z.w.TRANSFER);
      int var22 = var2.of(z.w.AUTOMATION);
      int var23 = var2.of(z.w.SOIL);
      int var24 = var2.of(z.w.STORAGE);
      int var25 = var2.of(z.w.SPAWNER);
      int var26 = var2.of(z.w.MACHINE) + var21 + var22;
      int var27 = var2.of(z.w.BUILT);
      boolean var28 = var2.of(z.w.OWN_STORAGE) + var26 > 0 || var24 > 2 || var27 > 5;
      int var29 = (var28 ? var2.of(z.w.TIMBER) + var2.of(z.w.TORCH) : 0)
         + var2.of(z.w.CITY)
         + var2.of(z.w.STRONGHOLD)
         + var2.of(z.w.WORN)
         + var2.of(z.w.TUFF)
         + var2.of(z.w.COBBLE) / 4;
      if (var37) {
         var24 = Math.max(0, var24 - 2);
         var29 -= var2.of(z.w.COBBLE) / 4;
      }

      if (var36) {
         var24 = Math.max(0, var24 - 1);
         var29 = 0;
      }

      if (var38) {
         var24 = var24 > 14 ? var24 : 0;
         var26 = 0;
         var27 = 0;
         var29 = 0;
      }

      if (var39) {
         var24 = var24 > 6 ? var24 : 0;
         var26 = 0;
         var27 = 0;
         var29 = 0;
      }

      if (var20) {
         var24 = var24 > 6 ? var24 : 0;
         var26 = 0;
         var27 = 0;
         var29 = 0;
      }

      if (var15 > 0 && var24 <= 1) {
         var24 = 0;
         var29 = 0;
      }

      var27 += Math.max(0, var29) >= 4 ? var29 : 0;
      int var30 = var24 + var2.of(z.w.OWN_STORAGE);
      int var31 = var38 ? 0 : var2.of(z.w.FARM);
      int var32 = var2.of(z.w.DOUBT);
      if (var30 + var25 + var32 + var26 + var31 + var23 == 0 && var27 < 3) {
         return null;
      } else {
         double var33 = Math.max(var2.weight, 1.0E-6);
         return new double[]{
            var2.sx, var2.sy, var2.sz, var33, var30, var25, var26, var31, 0.0, var27, var32, var26 > 0 ? var21 : 0.0, var26 > 0 ? var22 : 0.0, var23
         };
      }
   }

   private record c(double x, double y, double z, int storage, int farmSize) {
   }

   record l(
      double x,
      double y,
      double z,
      double score,
      int storage,
      int spawners,
      int doubt,
      int machines,
      int farm,
      int built,
      int dug,
      int[] box,
      int nearbyStorage,
      int farmSize
   ) {
      boolean certain() {
         return this.spawners > 0;
      }

      boolean qualifies(int var1, boolean var2, boolean var3, boolean var4) {
         return this.nearbyStorage >= (var2 ? Math.max(64, var1) : var1) || var3 && this.farmSize >= (var2 ? 2 : 1) || var4 && this.certain();
      }

      boolean trace() {
         return this.certain() || this.farmSize > 0 || this.nearbyStorage >= 3 && this.score >= 5.0;
      }

      int goods() {
         return this.storage + this.spawners * 3;
      }

      boolean around(double var1, double var3, double var5) {
         return var1 > this.box[0] - 8
            && var1 < this.box[3] + 8
            && var3 > this.box[1] - 8
            && var3 < this.box[4] + 8
            && var5 > this.box[2] - 8
            && var5 < this.box[5] + 8;
      }

      boolean grew(double var1, int var3) {
         return this.score >= var1 * 1.5 + 4.0 || this.goods() > var3 + 2;
      }

      String words() {
         StringBuilder var1 = new StringBuilder();
         part(var1, this.spawners, "spawner", "spawners");
         part(var1, this.storage, "container", "containers");
         part(var1, this.machines, "machine", "machines");
         if (this.farm >= 4) {
            part(var1, this.farm, "crop", "crops");
         }

         if (var1.isEmpty() && this.built > 0) {
            part(var1, this.built, "built block", "built blocks");
         }

         if (var1.isEmpty() && this.doubt > 0) {
            return this.doubt == 1 ? "maybe a spawner" : "maybe spawners";
         } else {
            if (var1.isEmpty() || var1.length() < 14 && this.dug > 0) {
               part(var1, this.dug > 0 ? 1 : 0, "dug room", "dug rooms");
            }

            return var1.toString().replaceAll("^1 dug room$", "dug room").replace(", 1 dug room", ", dug room");
         }
      }

      String shown() {
         return dev.uwuclient.qe.z.shown(this.words());
      }

      private static void part(StringBuilder var0, int var1, String var2, String var3) {
         if (var1 > 0 && var0.length() < 34) {
            var0.append(var0.isEmpty() ? "" : ", ").append(var1).append(' ').append(var1 == 1 ? var2 : var3);
         }
      }
   }

   record n(double x, double y, double z, int blocks) {
   }

   static final class o {
      final int[] count = new int[((z.w[])EnumValues.values(z.w.class)).length];
      double sx;
      double sy;
      double sz;
      double weight;

      o() {
      }

      o(z.o var1) {
         if (var1 != null) {
            System.arraycopy(var1.count, 0, this.count, 0, this.count.length);
            this.sx = var1.sx;
            this.sy = var1.sy;
            this.sz = var1.sz;
            this.weight = var1.weight;
         }
      }

      void add(z.w var1, int var2, int var3, int var4) {
         this.count[var1.ordinal()]++;

         double var5 = switch (var1) {
            case STORAGE, TRANSFER, AUTOMATION, MACHINE -> 4.0;
            case OWN_STORAGE, SPAWNER, DOUBT -> 6.0;
            case SOIL, FARM, BUILT -> 1.0;
            default -> 0.0;
            case TIMBER, TORCH, COBBLE, TUFF, CITY, STRONGHOLD, WORN -> 0.2;
         };
         this.sx += var2 * var5;
         this.sy += var3 * var5;
         this.sz += var4 * var5;
         this.weight += var5;
      }

      int of(z.w var1) {
         return this.count[var1.ordinal()];
      }

      boolean empty() {
         for (int var1 = 1; var1 < this.count.length; var1++) {
            if (this.count[var1] > 0) {
               return false;
            }
         }

         return true;
      }
   }

   static enum w {
      NOTHING,
      STORAGE,
      OWN_STORAGE,
      SPAWNER,
      TRANSFER,
      AUTOMATION,
      SOIL,
      MACHINE,
      FARM,
      BUILT,
      WEB,
      RAIL,
      TIMBER,
      TORCH,
      MOSSY,
      COBBLE,
      COPPER,
      TUFF,
      SCULK,
      CITY,
      STRONGHOLD,
      WORN,
      GEODE,
      PORTAL,
      DOUBT;
   }
}
