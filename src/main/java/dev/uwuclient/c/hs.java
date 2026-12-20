package dev.uwuclient.c;

import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1011;
import net.minecraft.class_1058;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2682;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_7923;

public final class hs {
   public static final String ORES = "Ores";
   public static final String RARE = "Rare";
   public static final String BLOCKS = "Blocks";
   private static final Set<String> RARE_IDS = Set.of(
      "ancient_debris",
      "spawner",
      "trial_spawner",
      "vault",
      "budding_amethyst",
      "end_portal_frame",
      "dragon_egg",
      "beacon",
      "conduit",
      "sponge",
      "wet_sponge",
      "reinforced_deepslate",
      "suspicious_sand",
      "suspicious_gravel",
      "creaking_heart",
      "sculk_shrieker",
      "sculk_catalyst",
      "heavy_core",
      "end_portal",
      "nether_portal",
      "end_gateway",
      "bedrock",
      "obsidian",
      "crying_obsidian",
      "respawn_anchor",
      "enchanting_table",
      "ender_chest",
      "lodestone"
   );
   private static final Map<String, Integer> KNOWN = new HashMap<>();
   private static final Map<class_2248, class_1792> ITEMLESS;
   private static final Reference2IntOpenHashMap<class_2248> COLORS;

   private hs() {
   }

   public static List<String> defaults() {
      return List.of("minecraft:diamond_ore", "minecraft:deepslate_diamond_ore", "minecraft:ancient_debris");
   }

   static class_2248 block(String var0) {
      class_2960 var1 = class_2960.method_12829(var0);
      return var1 == null ? null : (class_2248)class_7923.field_41175.method_17966(var1).orElse(null);
   }

   static class_2248 chosenAs(class_2248 var0) {
      if (ITEMLESS.containsKey(var0)) {
         return var0;
      } else {
         class_1792 var1 = var0.method_8389();
         if (var1 == class_1802.field_8162) {
            return null;
         } else {
            class_2248 var2 = class_2248.method_9503(var1);
            return var2 == class_2246.field_10124 ? var0 : var2;
         }
      }
   }

   static String group(class_2248 var0) {
      String var1 = class_7923.field_41175.method_10221(var0).method_12832();
      if (!var1.endsWith("_ore") && !var1.equals("ancient_debris")) {
         return RARE_IDS.contains(var1) ? "Rare" : "Blocks";
      } else {
         return "Ores";
      }
   }

   static int color(class_2248 var0) {
      if (COLORS.containsKey(var0)) {
         return COLORS.getInt(var0);
      } else {
         String var1 = class_7923.field_41175.method_10221(var0).method_12832();
         Integer var2 = KNOWN.get(var1);
         int var3 = var2 != null ? var2 : textureColor(var0.method_9564());
         var3 = n.readable(var3) & 16777215;
         COLORS.put(var0, var3);
         return var3;
      }
   }

   private static int textureColor(class_2680 var0) {
      try {
         class_1058 var1 = class_310.method_1551().method_1541().method_3349(var0).method_68511();
         if (var1.method_45851() instanceof dev.uwuclient.e3.e var2 && var2.uwuclient$images() != null && var2.uwuclient$images().length > 0) {
            class_1011 var21 = var2.uwuclient$images()[0];
            int var4 = Math.min(var1.method_45851().method_45807(), var21.method_4307());
            int var5 = Math.min(var1.method_45851().method_45815(), var21.method_4323());
            double[] var6 = new double[4];
            double[] var7 = new double[4];

            for (int var8 = 0; var8 < var5; var8++) {
               for (int var9 = 0; var9 < var4; var9++) {
                  int var10 = var21.method_61940(var9, var8);
                  if (var10 >>> 24 >= 128) {
                     int var11 = var10 >> 16 & 0xFF;
                     int var12 = var10 >> 8 & 0xFF;
                     int var13 = var10 & 0xFF;
                     int var14 = Math.max(var11, Math.max(var12, var13));
                     int var15 = Math.min(var11, Math.min(var12, var13));
                     double var16 = (var14 - var15) / 255.0;
                     double var18 = var16 * var16 * (0.3 + var14 / 255.0);
                     var6[0] += var11 * var18;
                     var6[1] += var12 * var18;
                     var6[2] += var13 * var18;
                     var6[3] += var18;
                     var7[0] += var11;
                     var7[1] += var12;
                     var7[2] += var13;
                     var7[3]++;
                  }
               }
            }

            double[] var22 = var6[3] > var7[3] * 0.012 ? var6 : var7;
            if (var22[3] > 0.0) {
               return (int)Math.min(255.0, var22[0] / var22[3]) << 16
                  | (int)Math.min(255.0, var22[1] / var22[3]) << 8
                  | (int)Math.min(255.0, var22[2] / var22[3]);
            }
         }
      } catch (RuntimeException var20) {
      }

      return var0.method_26205(class_2682.field_12294, class_2338.field_10980).field_16011 & 16777215;
   }

   public static List<dev.uwuclient.eb.k.m.e> choices() {
      ArrayList var0 = new ArrayList();

      for (class_2248 var2 : class_7923.field_41175) {
         if (var2 != class_2246.field_10124 && var2 != class_2246.field_10543 && var2 != class_2246.field_10243) {
            class_1792 var3 = ITEMLESS.getOrDefault(var2, var2.method_8389());
            if (var3 != class_1802.field_8162 && chosenAs(var2) == var2) {
               String var4 = class_7923.field_41175.method_10221(var2).toString();
               var0.add(
                  new dev.uwuclient.eb.k.m.e(
                     var4,
                     var2.method_9518().getString(),
                     () -> new class_1799(var3),
                     group(var2),
                     color(var2),
                     class_7923.field_41175.method_10221(var2).method_12832(),
                     true
                  )
               );
            }
         }
      }

      var0.sort(
         Comparator.<dev.uwuclient.eb.k.m.e>comparingInt(var0x -> var0x.group().equals("Ores") ? 0 : (var0x.group().equals("Rare") ? 1 : 2))
            .thenComparing(dev.uwuclient.eb.k.m.e::name)
      );
      return var0;
   }

   static {
      for (String var3 : new String[]{"", "deepslate_"}) {
         KNOWN.put(var3 + "diamond_ore", 6091494);
         KNOWN.put(var3 + "emerald_ore", 5435530);
         KNOWN.put(var3 + "gold_ore", 16766044);
         KNOWN.put(var3 + "iron_ore", 15909024);
         KNOWN.put(var3 + "copper_ore", 16094304);
         KNOWN.put(var3 + "coal_ore", 12104904);
         KNOWN.put(var3 + "lapis_ore", 7310591);
         KNOWN.put(var3 + "redstone_ore", 16735340);
      }

      KNOWN.put("nether_gold_ore", 16766044);
      KNOWN.put("nether_quartz_ore", 16051684);
      KNOWN.put("ancient_debris", 14718058);
      KNOWN.put("spawner", 16747100);
      KNOWN.put("trial_spawner", 16755051);
      KNOWN.put("vault", 9427199);
      KNOWN.put("budding_amethyst", 13081599);
      KNOWN.put("amethyst_cluster", 13081599);
      KNOWN.put("water", 6069503);
      KNOWN.put("lava", 16747068);
      KNOWN.put("fire", 16754252);
      KNOWN.put("soul_fire", 7334130);
      KNOWN.put("nether_portal", 11824127);
      KNOWN.put("end_portal", 7329480);
      KNOWN.put("end_portal_frame", 10477752);
      KNOWN.put("end_gateway", 7329480);
      KNOWN.put("obsidian", 10255359);
      KNOWN.put("crying_obsidian", 11824127);
      KNOWN.put("bedrock", 12104904);
      KNOWN.put("dragon_egg", 11824127);
      ITEMLESS = Map.of(
         class_2246.field_10382,
         class_1802.field_8705,
         class_2246.field_10164,
         class_1802.field_8187,
         class_2246.field_10036,
         class_1802.field_8884,
         class_2246.field_22089,
         class_1802.field_22001,
         class_2246.field_10316,
         class_1802.field_8281,
         class_2246.field_10027,
         class_1802.field_8449,
         class_2246.field_10613,
         class_1802.field_8634
      );
      COLORS = new Reference2IntOpenHashMap();
   }
}
