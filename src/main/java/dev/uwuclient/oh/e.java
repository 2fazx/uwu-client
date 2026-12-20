package dev.uwuclient.oh;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_11697;
import net.minecraft.class_2960;
import net.minecraft.class_310;

final class e {
   static final String[] BLOCKS = new String[]{
      "grass_block_top",
      "grass_block_side",
      "grass_block_side_overlay",
      "dirt",
      "stone",
      "sand",
      "gravel",
      "clay",
      "water_still",
      "oak_log",
      "oak_log_top",
      "oak_leaves",
      "oak_sapling",
      "birch_log",
      "birch_log_top",
      "birch_leaves",
      "birch_sapling",
      "cherry_log",
      "cherry_log_top",
      "cherry_leaves",
      "cherry_sapling",
      "spruce_log",
      "spruce_log_top",
      "spruce_leaves",
      "spruce_sapling",
      "short_grass",
      "tall_grass_bottom",
      "tall_grass_top",
      "fern",
      "poppy",
      "dandelion",
      "cornflower",
      "azure_bluet",
      "oxeye_daisy",
      "allium",
      "blue_orchid",
      "lilac_bottom",
      "lilac_top",
      "rose_bush_bottom",
      "rose_bush_top",
      "peony_bottom",
      "peony_top",
      "sugar_cane",
      "lily_pad",
      "firefly_bush",
      "firefly_bush_emissive",
      "bush",
      "pink_petals",
      "leaf_litter",
      "snow",
      "grass_block_snow",
      "ice",
      "red_wool",
      "white_wool",
      "coal_block",
      "orange_terracotta"
   };
   static final String[] PARTICLES = new String[]{
      "glint",
      "firefly",
      "cherry_0",
      "cherry_1",
      "cherry_2",
      "cherry_3",
      "cherry_4",
      "cherry_5",
      "cherry_6",
      "cherry_7",
      "cherry_8",
      "cherry_9",
      "cherry_10",
      "cherry_11",
      "leaf_0",
      "leaf_1",
      "leaf_2",
      "leaf_3",
      "leaf_4",
      "leaf_5",
      "leaf_6",
      "leaf_7",
      "leaf_8",
      "leaf_9",
      "leaf_10",
      "leaf_11",
      "flash",
      "glow"
   };
   private final Map<String, float[]> blocks = new HashMap<>();
   private final Map<String, float[]> particles = new HashMap<>();
   final float[] sun;
   final float[] moon;
   final Object blockAtlas;

   private e(class_1059 var1, class_1059 var2, class_1059 var3) {
      this.blockAtlas = key(var1);

      for (String var7 : BLOCKS) {
         this.blocks.put(var7, uv(var1.method_4608(class_2960.method_60656("block/" + var7))));
      }

      for (String var11 : PARTICLES) {
         this.particles.put(var11, uv(var2.method_4608(class_2960.method_60656(var11))));
      }

      this.sun = var3 != null ? uv(var3.method_4608(class_2960.method_60656("sun"))) : new float[4];
      this.moon = var3 != null ? uv(var3.method_4608(class_2960.method_60656("moon/" + moonPhase()))) : new float[4];
   }

   static e read() {
      try {
         class_11697 var0 = class_310.method_1551().method_72703();
         class_1059 var1 = var0.method_73025(class_10725.field_56382);
         class_1059 var2 = var0.method_73025(class_10725.field_56389);
         class_1059 var3 = null;

         try {
            var3 = var0.method_73025(class_10725.field_63647);
         } catch (RuntimeException var5) {
         }

         return new e(var1, var2, var3);
      } catch (RuntimeException var6) {
         return null;
      }
   }

   static Object key(class_1059 var0) {
      return var0.method_4608(class_2960.method_60656("block/grass_block_top"));
   }

   float[] block(String var1) {
      float[] var2 = this.blocks.get(var1);
      return var2 != null ? var2 : this.blocks.get("dirt");
   }

   float[] particle(String var1) {
      float[] var2 = this.particles.get(var1);
      return var2 != null ? var2 : this.particles.get("glint");
   }

   private static float[] uv(class_1058 var0) {
      return new float[]{var0.method_4594(), var0.method_4593(), var0.method_4577(), var0.method_4575()};
   }

   private static String moonPhase() {
      double var0 = System.currentTimeMillis() / 8.64E7 - 10962.76;
      double var2 = (var0 % 29.530588 + 29.530588) % 29.530588 / 29.530588;
      String[] var4 = new String[]{
         "new_moon", "waxing_crescent", "first_quarter", "waxing_gibbous", "full_moon", "waning_gibbous", "third_quarter", "waning_crescent"
      };
      int var5 = (int)Math.floor(var2 * 8.0 + 0.5) % 8;
      return var5 == 0 ? "waxing_crescent" : var4[var5];
   }
}
