package dev.uwuclient.c;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class e {
   private static final long NONE = Long.MIN_VALUE;
   private static final int RESCAN = 4;
   private static final Long2ObjectOpenHashMap<e.y> MEASURED = new Long2ObjectOpenHashMap();
   private static final Long2ObjectOpenHashMap<e.r> CHUNKS = new Long2ObjectOpenHashMap();
   private static final class_2339 PARTNER = new class_2339();
   private static int measuredGeneration = -1;
   private static Object measuredStorages;
   private static Object measuredColours;
   private static Object measuredColor;
   private static long ticks;
   private static long scans;
   private static long synced = -1L;
   private static final List<e.q> FOUND = new ArrayList<>();
   private static final Long2ObjectOpenHashMap<dev.uwuclient.c.r> BLOCKS = new Long2ObjectOpenHashMap();
   private static final Int2ObjectOpenHashMap<dev.uwuclient.c.r> MOVING = new Int2ObjectOpenHashMap();
   private static final LongOpenHashSet OPENED = new LongOpenHashSet();
   private static final dev.uwuclient.c.q LOOK = new dev.uwuclient.c.q();
   private static final List<dev.uwuclient.c.r> DRAW = new ArrayList<>();
   private static class_638 lastLevel;

   private e() {
   }

   static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(e::tick);
      UseBlockCallback.EVENT.register((UseBlockCallback)(var0, var1, var2, var3) -> {
         if (var1.method_8608()) {
            opened(var1, var3.method_17777());
         }

         return class_1269.field_5811;
      });
   }

   static boolean active() {
      return dev.uwuclient.eb.y.STORAGE_ESP.enabled() || !BLOCKS.isEmpty() || !MOVING.isEmpty();
   }

   private static void opened(class_1937 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      if (m.of(var2.method_26204()) != null) {
         OPENED.add(var1.method_10063());
         if (var2.method_26204() instanceof class_2281
            && var2.method_28498(class_2281.field_10770)
            && var2.method_11654(class_2281.field_10770) != class_2745.field_12569) {
            OPENED.add(class_2281.method_72581(var1, var2).method_10063());
         }
      }
   }

   private static void tick(class_310 var0) {
      if (var0.field_1687 != lastLevel) {
         lastLevel = var0.field_1687;
         BLOCKS.clear();
         MOVING.clear();
         OPENED.clear();
         FOUND.clear();
         MEASURED.clear();
         CHUNKS.clear();
      }

      FOUND.clear();
      scans++;
      v var1 = dev.uwuclient.eb.y.STORAGE_ESP;
      if (var1.enabled() && var0.field_1687 != null && var0.field_1724 != null) {
         scan(var0.field_1687, var0.field_1724.method_23317(), var0.field_1724.method_23318(), var0.field_1724.method_23321(), var1);
      }
   }

   private static void scan(class_638 var0, double var1, double var3, double var5, v var7) {
      double var8 = var7.range.get();
      double var10 = var8 * var8;
      int var12 = class_4076.method_42615(var1);
      int var13 = class_4076.method_42615(var5);
      int var14 = (int)Math.ceil(var8 / 16.0);
      long var15 = ++ticks;
      if (var7.storages.generation() != measuredGeneration
         || var7.storages.get() != measuredStorages
         || !var7.colours.get().equals(measuredColours)
         || !var7.color.get().equals(measuredColor)) {
         measuredGeneration = var7.storages.generation();
         measuredStorages = var7.storages.get();
         measuredColours = var7.colours.get();
         measuredColor = var7.color.get();
         MEASURED.clear();
         CHUNKS.clear();
      }

      boolean var17 = !OPENED.isEmpty();

      for (int var18 = -var14; var18 <= var14; var18++) {
         for (int var19 = -var14; var19 <= var14; var19++) {
            int var20 = var12 + var18;
            int var21 = var13 + var19;
            class_2818 var22 = var0.method_2935().method_2857(var20, var21, class_2806.field_12803, false);
            if (var22 != null) {
               long var23 = class_1923.method_8331(var20, var21);
               e.r var25 = (e.r)CHUNKS.get(var23);
               if (var25 == null) {
                  var25 = new e.r();
                  CHUNKS.put(var23, var25);
               }

               if (var25.chunk != var22 || Math.floorMod(var20 * 7 + var21 * 13, 4) == var15 % 4L) {
                  var25.chunk = var22;
                  look(var0, var22, var25, var7, var15);
               }

               var25.seen = var15;
               int var26 = 0;

               for (int var27 = var25.storages.size(); var26 < var27; var26++) {
                  e.y var28 = var25.storages.get(var26);
                  double var29 = var28.x - var1;
                  double var31 = var28.y - var3;
                  double var33 = var28.z - var5;
                  if (!(var29 * var29 + var31 * var31 + var33 * var33 > var10)) {
                     boolean var35 = var17 && (OPENED.contains(var28.at) || var28.paired && OPENED.contains(var28.partner));
                     FOUND.add(var35 ? var28.foundOpened : var28.found);
                  }
               }
            }
         }
      }

      if (var15 % 20L == 0L) {
         CHUNKS.values().removeIf(var2 -> var15 - var2.seen > 20L);
      }

      if (var15 % 200L == 0L) {
         MEASURED.values().removeIf(var2 -> var15 - var2.seen > 200L);
      }
   }

   private static void look(class_638 var0, class_2818 var1, e.r var2, v var3, long var4) {
      var2.storages.clear();

      for (class_2586 var7 : var1.method_12214().values()) {
         class_2338 var8 = var7.method_11016();
         long var9 = var8.method_10063();
         class_2680 var11 = var1.method_8320(var8);
         e.y var12 = (e.y)MEASURED.get(var9);
         if (var12 == null
            || var12.state != var11
            || var12.partner != Long.MIN_VALUE
               && var0.method_8320(
                     PARTNER.method_10103(
                        class_2338.method_10061(var12.partner), class_2338.method_10071(var12.partner), class_2338.method_10083(var12.partner)
                     )
                  )
                  != var12.partnerState) {
            var12 = measure(var0, var8, var11, var3);
            MEASURED.put(var9, var12);
         }

         var12.seen = var4;
         if (var12.found != null && (!var12.paired || var12.partner >= var9)) {
            var2.storages.add(var12);
         }
      }
   }

   private static e.y measure(class_638 var0, class_2338 var1, class_2680 var2, v var3) {
      e.y var4 = new e.y();
      var4.state = var2;
      var4.at = var1.method_10063();
      m.h var5 = m.of(var2.method_26204());
      if (var5 != null && var3.storages.has(var5.id())) {
         long var6 = var4.at;
         class_238 var8 = bounds(var0, var1, var2);
         if (var2.method_26204() instanceof class_2281 && var2.method_11654(class_2281.field_10770) != class_2745.field_12569) {
            class_2338 var9 = class_2281.method_72581(var1, var2);
            class_2680 var10 = var0.method_8320(var9);
            var4.partner = var9.method_10063();
            var4.partnerState = var10;
            if (var10.method_26204() == var2.method_26204()
               && var10.method_11654(class_2281.field_10770) == ((class_2745)var2.method_11654(class_2281.field_10770)).method_11824()) {
               var4.paired = true;
               var8 = var8.method_991(bounds(var0, var9, var10));
               var6 = Math.min(var6, var9.method_10063());
            }
         }

         int var11 = color(var3, var5, var2.method_26204());
         var4.found = new e.q(var6, var8, var11, false);
         var4.foundOpened = new e.q(var6, var8, var11, true);
         var4.x = (var8.field_1323 + var8.field_1320) * 0.5;
         var4.y = (var8.field_1322 + var8.field_1325) * 0.5;
         var4.z = (var8.field_1321 + var8.field_1324) * 0.5;
         return var4;
      } else {
         return var4;
      }
   }

   private static class_238 bounds(class_638 var0, class_2338 var1, class_2680 var2) {
      class_265 var3 = var2.method_26218(var0, var1);
      class_238 var4 = var3.method_1110() ? new class_238(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) : var3.method_1107();
      return var4.method_996(var1);
   }

   private static int color(v var0, m.h var1, class_2248 var2) {
      int var3 = var0.storages.customColor(var1.id());
      if (var3 == -1) {
         var3 = var2 != null && var1.id().equals("shulker_box") ? m.shulkerColor(var2, var1.color()) : var1.color();
      }

      return n.of(var0.colours, var0.color, var3 & 16777215, var1.index());
   }

   static void collect(s var0, x var1, class_310 var2) {
      v var3 = dev.uwuclient.eb.y.STORAGE_ESP;
      boolean var4 = var3.enabled();
      LOOK.boxes(var3);
      float var5 = var3.range.floatValue();
      boolean var6 = var3.opened.enabled();
      if (synced != scans) {
         synced = scans;
         ObjectIterator var7 = BLOCKS.values().iterator();

         while (var7.hasNext()) {
            dev.uwuclient.c.r var8 = (dev.uwuclient.c.r)var7.next();
            var8.present = false;
         }

         if (var4) {
            for (e.q var24 : FOUND) {
               dev.uwuclient.c.r var9 = (dev.uwuclient.c.r)BLOCKS.get(var24.key);
               class_238 var10 = var24.box;
               if (var9 == null) {
                  var9 = new dev.uwuclient.c.r();
                  BLOCKS.put(var24.key, var9);
               }

               var9.box(var10.field_1323, var10.field_1322, var10.field_1321, var10.field_1320, var10.field_1325, var10.field_1324);
               var9.color = var24.color;
               var9.strength = var24.opened && var6 ? 0.42F : 1.0F;
               var9.present = true;
            }
         }

         BLOCKS.values().removeIf(dev.uwuclient.c.r::gone);
      }

      ObjectIterator var22 = MOVING.values().iterator();

      while (var22.hasNext()) {
         dev.uwuclient.c.r var25 = (dev.uwuclient.c.r)var22.next();
         var25.present = false;
      }

      if (var4 && var2.field_1687 != null && m.anyEntities(var3.storages)) {
         float var23 = var1.partialTick;

         for (class_1297 var27 : var2.field_1687.method_18112()) {
            m.h var28 = m.of(var27);
            if (var28 != null && var3.storages.has(var28.id()) && !var27.method_31481()) {
               double var11 = class_3532.method_16436(var23, var27.field_6038, var27.method_23317());
               double var13 = class_3532.method_16436(var23, var27.field_5971, var27.method_23318());
               double var15 = class_3532.method_16436(var23, var27.field_5989, var27.method_23321());
               double var17 = Math.sqrt(
                  (var11 - var1.camX) * (var11 - var1.camX) + (var13 - var1.camY) * (var13 - var1.camY) + (var15 - var1.camZ) * (var15 - var1.camZ)
               );
               if (!(var17 > var5)) {
                  class_238 var19 = var27.method_5829().method_989(var11 - var27.method_23317(), var13 - var27.method_23318(), var15 - var27.method_23321());
                  dev.uwuclient.c.r var20 = (dev.uwuclient.c.r)MOVING.get(var27.method_5628());
                  if (var20 == null) {
                     var20 = new dev.uwuclient.c.r();
                     MOVING.put(var27.method_5628(), var20);
                  }

                  var20.box(var19.field_1323, var19.field_1322, var19.field_1321, var19.field_1320, var19.field_1325, var19.field_1324);
                  var20.color = color(var3, var28, null);
                  var20.strength = 1.0F;
                  var20.present = true;
               }
            }
         }
      }

      DRAW.clear();
      step(BLOCKS.values(), var1, DRAW);
      step(MOVING.values(), var1, DRAW);
      MOVING.values().removeIf(dev.uwuclient.c.r::gone);
      dev.uwuclient.c.y.marks(var0, var1, LOOK, DRAW, var5);
   }

   private static void step(Iterable<dev.uwuclient.c.r> var0, x var1, List<dev.uwuclient.c.r> var2) {
      for (dev.uwuclient.c.r var4 : var0) {
         var4.step(var1.dt);
         if (var4.present) {
            double var5 = var4.tx - var1.camX;
            double var7 = var4.ty - var1.camY;
            double var9 = var4.tz - var1.camZ;
            var4.distance = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            var2.add(var4);
         }
      }
   }

   static String describe() {
      return BLOCKS.size() + " storages, " + MOVING.size() + " moving, " + OPENED.size() + " opened, " + FOUND.size() + " found this tick";
   }

   private record q(long key, class_238 box, int color, boolean opened) {
   }

   private static final class r {
      final List<e.y> storages = new ArrayList<>();
      class_2818 chunk;
      long seen;
   }

   private static final class y {
      class_2680 state;
      long at;
      long partner = Long.MIN_VALUE;
      class_2680 partnerState;
      boolean paired;
      e.q found;
      e.q foundOpened;
      double x;
      double y;
      double z;
      long seen;
   }
}
