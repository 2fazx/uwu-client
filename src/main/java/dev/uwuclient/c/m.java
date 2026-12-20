package dev.uwuclient.c;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.class_10256;
import net.minecraft.class_11582;
import net.minecraft.class_11586;
import net.minecraft.class_1297;
import net.minecraft.class_1492;
import net.minecraft.class_1694;
import net.minecraft.class_1700;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_7923;

public final class m {
   public static final String CHESTS = "Chests";
   public static final String COOKING = "Cooking";
   public static final String REDSTONE = "Redstone";
   public static final String DECOR = "Decor";
   public static final String VEHICLES = "On the move";
   public static final List<m.h> ALL;
   private static Map<class_2248, m.h> byBlock;

   private m() {
   }

   private static void block(
      List<m.h> var0,
      String var1,
      String var2,
      String var3,
      int var4,
      Supplier<class_1799> var5,
      Predicate<class_2248> var6,
      boolean var7,
      String var8
   ) {
      var0.add(new m.h(var1, var2, var3, var4, var5, var6, null, var7, var8, var0.size()));
   }

   private static void entity(
      List<m.h> var0, String var1, String var2, int var3, Supplier<class_1799> var4, Predicate<class_1297> var5, boolean var6, String var7
   ) {
      var0.add(new m.h(var1, var2, "On the move", var3, var4, null, var5, var6, var7, var0.size()));
   }

   public static List<String> defaults() {
      return ALL.stream().filter(m.h::byDefault).map(m.h::id).toList();
   }

   public static m.h of(class_2248 var0) {
      Map<class_2248, m.h> var1 = byBlock;
      if (var1 == null) {
         var1 = new IdentityHashMap();

         for (class_2248 var3 : class_7923.field_41175) {
            for (m.h var5 : ALL) {
               if (var5.blocks() != null && var5.blocks().test(var3)) {
                  var1.put(var3, var5);
                  break;
               }
            }
         }

         byBlock = (Map<class_2248, m.h>)var1;
      }

      return (m.h)var1.get(var0);
   }

   public static m.h of(class_1297 var0) {
      for (m.h var2 : ALL) {
         if (var2.entities() != null && var2.entities().test(var0)) {
            return var2;
         }
      }

      return null;
   }

   public static boolean anyEntities(dev.uwuclient.eb.k.m var0) {
      for (m.h var2 : ALL) {
         if (var2.entities() != null && var0.has(var2.id())) {
            return true;
         }
      }

      return false;
   }

   public static List<dev.uwuclient.eb.k.m.e> choices() {
      ArrayList var0 = new ArrayList(ALL.size());

      for (m.h var2 : ALL) {
         var0.add(new dev.uwuclient.eb.k.m.e(var2.id(), var2.name(), var2.icon(), var2.group(), var2.color(), var2.note(), false));
      }

      return var0;
   }

   public static int shulkerColor(class_2248 var0, int var1) {
      return var0 instanceof class_2480 var2 && var2.method_10528() != null ? var2.method_10528().method_7787() & 16777215 : var1;
   }

   static {
      ArrayList var0 = new ArrayList();
      block(
         var0,
         "chest",
         "Chest",
         "Chests",
         16757852,
         () -> new class_1799(class_1802.field_8106),
         var0x -> var0x == class_2246.field_10034,
         true,
         "Double chests as one"
      );
      block(
         var0,
         "trapped_chest",
         "Trapped chest",
         "Chests",
         16740230,
         () -> new class_1799(class_1802.field_8247),
         var0x -> var0x == class_2246.field_10380,
         true,
         null
      );
      block(
         var0,
         "copper_chest",
         "Copper chest",
         "Chests",
         15765855,
         () -> new class_1799(class_1802.field_61303),
         var0x -> var0x instanceof class_11582,
         true,
         "Every weathering, waxed too"
      );
      block(
         var0,
         "ender_chest",
         "Ender chest",
         "Chests",
         12160255,
         () -> new class_1799(class_1802.field_8466),
         var0x -> var0x == class_2246.field_10443,
         true,
         null
      );
      block(var0, "barrel", "Barrel", "Chests", 15319676, () -> new class_1799(class_1802.field_16307), var0x -> var0x == class_2246.field_16328, true, null);
      block(
         var0,
         "shulker_box",
         "Shulker box",
         "Chests",
         13213938,
         () -> new class_1799(class_1802.field_8816),
         var0x -> var0x instanceof class_2480,
         true,
         "Each in its own colour"
      );
      block(var0, "furnace", "Furnace", "Cooking", 16749672, () -> new class_1799(class_1802.field_8732), var0x -> var0x == class_2246.field_10181, false, null);
      block(
         var0,
         "blast_furnace",
         "Blast furnace",
         "Cooking",
         16743786,
         () -> new class_1799(class_1802.field_16306),
         var0x -> var0x == class_2246.field_16333,
         false,
         null
      );
      block(var0, "smoker", "Smoker", "Cooking", 14525567, () -> new class_1799(class_1802.field_16309), var0x -> var0x == class_2246.field_16334, false, null);
      block(
         var0,
         "brewing_stand",
         "Brewing stand",
         "Cooking",
         16177267,
         () -> new class_1799(class_1802.field_8740),
         var0x -> var0x == class_2246.field_10333,
         false,
         null
      );
      block(var0, "hopper", "Hopper", "Redstone", 11123664, () -> new class_1799(class_1802.field_8239), var0x -> var0x == class_2246.field_10312, false, null);
      block(
         var0, "dropper", "Dropper", "Redstone", 11780302, () -> new class_1799(class_1802.field_8878), var0x -> var0x == class_2246.field_10228, false, null
      );
      block(
         var0,
         "dispenser",
         "Dispenser",
         "Redstone",
         9620715,
         () -> new class_1799(class_1802.field_8357),
         var0x -> var0x == class_2246.field_10200,
         false,
         null
      );
      block(
         var0, "crafter", "Crafter", "Redstone", 9430726, () -> new class_1799(class_1802.field_46791), var0x -> var0x == class_2246.field_46797, false, null
      );
      block(
         var0,
         "decorated_pot",
         "Decorated pot",
         "Decor",
         15705228,
         () -> new class_1799(class_1802.field_42699),
         var0x -> var0x == class_2246.field_42752,
         false,
         null
      );
      block(
         var0,
         "chiseled_bookshelf",
         "Chiseled bookshelf",
         "Decor",
         14267534,
         () -> new class_1799(class_1802.field_40215),
         var0x -> var0x == class_2246.field_40276,
         false,
         null
      );
      block(var0, "shelf", "Shelf", "Decor", 14795930, () -> new class_1799(class_1802.field_61327), var0x -> var0x instanceof class_11586, false, "Every wood");
      block(var0, "lectern", "Lectern", "Decor", 13607538, () -> new class_1799(class_1802.field_16312), var0x -> var0x == class_2246.field_16330, false, null);
      block(var0, "jukebox", "Jukebox", "Decor", 16748498, () -> new class_1799(class_1802.field_8565), var0x -> var0x == class_2246.field_10223, false, null);
      entity(
         var0, "chest_minecart", "Minecart with chest", 16762223, () -> new class_1799(class_1802.field_8388), var0x -> var0x instanceof class_1694, true, null
      );
      entity(
         var0,
         "hopper_minecart",
         "Minecart with hopper",
         11518678,
         () -> new class_1799(class_1802.field_8836),
         var0x -> var0x instanceof class_1700,
         false,
         null
      );
      entity(
         var0,
         "chest_boat",
         "Boat with chest",
         16038002,
         () -> new class_1799(class_1802.field_38216),
         var0x -> var0x instanceof class_10256,
         true,
         "Rafts too"
      );
      entity(
         var0,
         "pack_animal",
         "Pack animal",
         15255970,
         () -> new class_1799(class_1802.field_8175),
         var0x -> var0x instanceof class_1492 var1 && var1.method_6703(),
         false,
         "Donkeys, mules, llamas with a chest"
      );
      ALL = List.copyOf(var0);
   }

   public record h(
      String id,
      String name,
      String group,
      int color,
      Supplier<class_1799> icon,
      Predicate<class_2248> blocks,
      Predicate<class_1297> entities,
      boolean byDefault,
      String note,
      int index
   ) {
   }
}
