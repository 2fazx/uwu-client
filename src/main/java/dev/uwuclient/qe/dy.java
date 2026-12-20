package dev.uwuclient.qe;

import java.util.Set;

final class dy {
   static final int ENOUGH = 4;
   private static final int MOST = 9;
   private static final int SOME = 8;
   private static final int STOCKED = 3;
   private static final Set<String> JUNK = Set.of(
      "stone",
      "cobblestone",
      "deepslate",
      "cobbled_deepslate",
      "tuff",
      "dirt",
      "coarse_dirt",
      "grass_block",
      "gravel",
      "sand",
      "red_sand",
      "sandstone",
      "granite",
      "diorite",
      "andesite",
      "calcite",
      "netherrack",
      "clay_ball",
      "flint",
      "stick",
      "rotten_flesh",
      "spider_eye",
      "poisonous_potato",
      "wheat_seeds",
      "beetroot_seeds",
      "melon_seeds",
      "pumpkin_seeds",
      "bowl",
      "snowball",
      "egg",
      "feather",
      "kelp",
      "bamboo",
      "cactus",
      "torch",
      "ladder",
      "furnace",
      "crafting_table",
      "chest",
      "hopper",
      "leather_boots",
      "leather_helmet",
      "stone_pickaxe",
      "stone_sword",
      "stone_axe",
      "stone_shovel",
      "wooden_pickaxe",
      "wooden_sword",
      "wooden_axe",
      "wooden_shovel",
      "wooden_hoe",
      "stone_hoe",
      "glass_bottle",
      "string",
      "ink_sac",
      "vine",
      "moss_block",
      "pointed_dripstone",
      "dripstone_block",
      "cobweb"
   );
   private static final Set<String> TREASURE = Set.of(
      "spawner",
      "beacon",
      "elytra",
      "totem_of_undying",
      "nether_star",
      "netherite_ingot",
      "netherite_block",
      "netherite_scrap",
      "ancient_debris",
      "enchanted_golden_apple",
      "diamond_block",
      "emerald_block",
      "gold_block",
      "iron_block",
      "mace",
      "heavy_core",
      "trident",
      "netherite_upgrade_smithing_template",
      "dragon_egg",
      "dragon_head",
      "conduit",
      "heart_of_the_sea"
   );

   private dy() {
   }

   static dy.x seen(int var0, int var1, int var2, int var3) {
      if (var2 > 0) {
         return dy.x.LOOK;
      } else if (var3 > 0) {
         return dy.x.UNSURE;
      } else {
         return var0 + var1 > 0 ? dy.x.WHOLE : dy.x.RAIDED;
      }
   }

   static int worth(String var0) {
      if (var0.equals("end_crystal") || var0.equals("obsidian")) {
         return 0;
      } else if (!TREASURE.contains(var0) && !var0.endsWith("shulker_box") && !var0.startsWith("netherite_")) {
         return !JUNK.contains(var0) && !var0.endsWith("_sapling") && !var0.endsWith("_leaves") ? 1 : 0;
      } else {
         return 100;
      }
   }

   static int enough(int var0) {
      return Math.clamp((long)(4 + (var0 - 8) / 5), 4, 9);
   }

   static final class t {
      private int total;
      private int opened;
      private int stocked;
      private int worth;

      void seen(int var1) {
         this.total = Math.max(this.total, var1);
      }

      void add(int var1) {
         this.opened++;
         if (var1 >= 3) {
            this.stocked++;
         }

         this.worth = this.worth + Math.min(var1, 8);
      }

      dy.x verdict(int var1) {
         int var2 = Math.max(this.total, this.opened + var1);
         int var3 = Math.min(var2, dy.enough(var2));
         if (this.opened < var3) {
            return var1 > 0 ? dy.x.LOOK : dy.x.UNSURE;
         } else if (this.opened == 0) {
            return dy.x.UNSURE;
         } else {
            return this.stocked * 2 > this.opened && this.worth >= Math.max(8, this.opened * 3) ? dy.x.WHOLE : dy.x.RAIDED;
         }
      }

      @Override
      public String toString() {
         return this.stocked + " stocked out of " + this.opened + " opened, " + this.total + " seen";
      }
   }

   static enum x {
      WHOLE,
      RAIDED,
      LOOK,
      UNSURE;
   }
}
