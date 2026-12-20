package dev.uwuclient.c;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2591;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class k {
   public static final String STORAGE = "Storage";
   public static final String WORK = "Workstations";
   public static final String LIFE = "Spawners";
   public static final String REDSTONE = "Redstone";
   public static final String DECOR = "Decor";
   private static final Map<String, String> GROUPS = new HashMap<>();
   private static final Map<String, Integer> COLORS = new HashMap<>();
   private static final Map<class_2591<?>, class_1792> ICONS = new HashMap<>();

   private k() {
   }

   public static List<String> defaults() {
      ArrayList var0 = new ArrayList();

      for (class_2591 var2 : class_7923.field_41181) {
         var0.add(class_7923.field_41181.method_10221(var2).toString());
      }

      return var0;
   }

   static String id(class_2591<?> var0) {
      class_2960 var1 = class_7923.field_41181.method_10221(var0);
      return var1 == null ? "?" : var1.toString();
   }

   static String name(class_2591<?> var0) {
      class_2960 var1 = class_7923.field_41181.method_10221(var0);
      if (var1 == null) {
         return "?";
      } else {
         String var2 = var1.method_12832().replace('_', ' ');
         return var2.isEmpty() ? "?" : var2.substring(0, 1).toUpperCase(Locale.ROOT) + var2.substring(1);
      }
   }

   static String group(class_2591<?> var0) {
      class_2960 var1 = class_7923.field_41181.method_10221(var0);
      return var1 == null ? "Decor" : GROUPS.getOrDefault(var1.method_12832(), "Decor");
   }

   static int color(class_2591<?> var0) {
      class_2960 var1 = class_7923.field_41181.method_10221(var0);
      Integer var2 = var1 == null ? null : COLORS.get(var1.method_12832());
      if (var2 != null) {
         return var2;
      } else {
         float var3 = class_7923.field_41181.method_10206(var0) * 0.618034F % 1.0F;
         return hsv(var3, 0.42F, 1.0F);
      }
   }

   private static int hsv(float var0, float var1, float var2) {
      float var3 = Math.abs(var0 * 6.0F - 3.0F) - 1.0F;
      float var4 = 2.0F - Math.abs(var0 * 6.0F - 2.0F);
      float var5 = 2.0F - Math.abs(var0 * 6.0F - 4.0F);
      var3 = var2 * (1.0F - var1 + var1 * Math.max(0.0F, Math.min(1.0F, var3)));
      var4 = var2 * (1.0F - var1 + var1 * Math.max(0.0F, Math.min(1.0F, var4)));
      var5 = var2 * (1.0F - var1 + var1 * Math.max(0.0F, Math.min(1.0F, var5)));
      return Math.round(var3 * 255.0F) << 16 | Math.round(var4 * 255.0F) << 8 | Math.round(var5 * 255.0F);
   }

   static class_1792 icon(class_2591<?> var0) {
      class_1792 var1 = ICONS.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_1792 var2 = class_1802.field_8077;

         for (class_2248 var4 : class_7923.field_41175) {
            if (var0.method_20526(var4.method_9564()) && var4.method_8389() != class_1802.field_8162) {
               var2 = var4.method_8389();
               break;
            }
         }

         ICONS.put(var0, var2);
         return var2;
      }
   }

   static class_2591<?> type(String var0) {
      class_2960 var1 = class_2960.method_12829(var0);
      return var1 == null ? null : (class_2591)class_7923.field_41181.method_17966(var1).orElse(null);
   }

   public static List<dev.uwuclient.eb.k.m.e> choices() {
      ArrayList var0 = new ArrayList();

      for (String var4 : new String[]{"Storage", "Workstations", "Spawners", "Redstone", "Decor"}) {
         ArrayList var5 = new ArrayList();

         for (class_2591 var7 : class_7923.field_41181) {
            if (group(var7).equals(var4)) {
               class_1792 var8 = icon(var7);
               var5.add(new dev.uwuclient.eb.k.m.e(id(var7), name(var7), () -> new class_1799(var8), var4, color(var7), id(var7), false));
            }
         }

         var5.sort(Comparator.comparing(dev.uwuclient.eb.k.m.e::name));
         var0.addAll(var5);
      }

      return var0;
   }

   static {
      for (String var3 : new String[]{
         "chest",
         "trapped_chest",
         "ender_chest",
         "barrel",
         "shulker_box",
         "hopper",
         "dispenser",
         "dropper",
         "crafter",
         "decorated_pot",
         "chiseled_bookshelf",
         "shelf",
         "lectern",
         "jukebox"
      }) {
         GROUPS.put(var3, "Storage");
      }

      for (String var13 : new String[]{"furnace", "blast_furnace", "smoker", "brewing_stand", "campfire", "enchanting_table", "beacon", "conduit", "bell"}) {
         GROUPS.put(var13, "Workstations");
      }

      for (String var14 : new String[]{"mob_spawner", "trial_spawner", "vault", "creaking_heart", "beehive"}) {
         GROUPS.put(var14, "Spawners");
      }

      for (String var15 : new String[]{
         "piston",
         "comparator",
         "daylight_detector",
         "sculk_sensor",
         "calibrated_sculk_sensor",
         "sculk_catalyst",
         "sculk_shrieker",
         "command_block",
         "structure_block",
         "jigsaw",
         "test_block",
         "test_instance_block"
      }) {
         GROUPS.put(var15, "Redstone");
      }

      COLORS.put("chest", 16757852);
      COLORS.put("trapped_chest", 16740230);
      COLORS.put("ender_chest", 12160255);
      COLORS.put("barrel", 15319676);
      COLORS.put("shulker_box", 13213938);
      COLORS.put("furnace", 16749672);
      COLORS.put("blast_furnace", 16743786);
      COLORS.put("smoker", 14525567);
      COLORS.put("hopper", 11123664);
      COLORS.put("mob_spawner", 16747100);
      COLORS.put("trial_spawner", 16755051);
      COLORS.put("vault", 9427199);
      COLORS.put("beacon", 9433832);
      COLORS.put("sign", 15258278);
      COLORS.put("hanging_sign", 15258278);
      COLORS.put("command_block", 15902831);
      COLORS.put("structure_block", 12822760);
      COLORS.put("beehive", 16766044);
   }
}
