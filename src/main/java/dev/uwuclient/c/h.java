package dev.uwuclient.c;

import dev.uwuclient.qo;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2622;
import net.minecraft.class_2623;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_638;

final class h {
   private static final int MAX = 40000;
   static final Long2ObjectOpenHashMap<h.k> RECORDS = new Long2ObjectOpenHashMap();
   private static final Long2ObjectOpenHashMap<LongOpenHashSet> BY_CHUNK = new Long2ObjectOpenHashMap();
   static long chunkPackets;
   static long updatePackets;
   static long eventPackets;

   private h() {
   }

   private static boolean recording() {
      return dev.uwuclient.eb.y.BLOCK_ENTITY_DEBUG.enabled();
   }

   static void chunk(class_2672 var0) {
      if (recording()) {
         int var1 = var0.method_11523();
         int var2 = var0.method_11524();
         forget(new class_1923(var1, var2));
         chunkPackets++;
         long var3 = System.nanoTime();

         try {
            var0.method_38598().method_38587(var1, var2).accept((var2x, var3x, var4) -> record(var2x, var3x, var4, h.i.CHUNK, var3));
         } catch (RuntimeException var6) {
            qo.LOGGER.debug("Block Entity Debug could not read a chunk's block entities", var6);
         }
      }
   }

   static void update(class_2622 var0) {
      if (recording()) {
         updatePackets++;
         h.k var1 = record(var0.method_11293(), var0.method_11291(), var0.method_11290(), h.i.UPDATE, System.nanoTime());
         if (var1 != null) {
            j.ping(var1);
         }
      }
   }

   static void event(class_2623 var0) {
      if (recording()) {
         eventPackets++;
         h.k var1 = (h.k)RECORDS.get(var0.method_11298().method_10063());
         if (var1 != null) {
            long var2 = System.nanoTime();
            var1.events++;
            var1.lastB0 = var0.method_11294();
            var1.lastB1 = var0.method_11296();
            var1.lastEvent = var2;
            var1.last = var2;
            j.ping(var1);
         }
      }
   }

   private static h.k record(class_2338 var0, class_2591<?> var1, class_2487 var2, h.i var3, long var4) {
      long var6 = var0.method_10063();
      h.k var8 = (h.k)RECORDS.get(var6);
      if (var8 == null || var8.type != var1) {
         if (var8 == null && RECORDS.size() >= 40000) {
            return null;
         }

         var8 = new h.k(var6, var1, var4);
         RECORDS.put(var6, var8);
         ((LongOpenHashSet)BY_CHUNK.computeIfAbsent(chunkOf(var6), var0x -> new LongOpenHashSet())).add(var6);
      }

      var8.tag = var2;
      var8.bytes = var2 == null ? 0 : var2.method_47988();
      var8.source = var3;
      var8.last = var4;
      if (var3 == h.i.CHUNK) {
         var8.chunkPackets++;
      } else if (var3 == h.i.UPDATE) {
         var8.updates++;
      }

      return var8;
   }

   static void forget(class_1923 var0) {
      LongOpenHashSet var1 = (LongOpenHashSet)BY_CHUNK.remove(var0.method_8324());
      if (var1 != null) {
         LongIterator var2 = var1.iterator();

         while (var2.hasNext()) {
            long var3 = (Long)var2.next();
            RECORDS.remove(var3);
         }
      }
   }

   private static long chunkOf(long var0) {
      return class_1923.method_8331(class_4076.method_18675(class_2338.method_10061(var0)), class_4076.method_18675(class_2338.method_10083(var0)));
   }

   static void blockChanged(class_2338 var0, class_2680 var1) {
      h.k var2 = RECORDS.isEmpty() ? null : (h.k)RECORDS.get(var0.method_10063());
      if (var2 != null && !var2.type.method_20526(var1)) {
         RECORDS.remove(var0.method_10063());
         LongOpenHashSet var3 = (LongOpenHashSet)BY_CHUNK.get(chunkOf(var0.method_10063()));
         if (var3 != null) {
            var3.remove(var0.method_10063());
         }
      }
   }

   static void clear() {
      RECORDS.clear();
      BY_CHUNK.clear();
      eventPackets = 0L;
      updatePackets = 0L;
      chunkPackets = 0L;
   }

   static void seed() {
      class_310 var0 = class_310.method_1551();
      class_638 var1 = var0.field_1687;
      if (var1 != null && var0.field_1724 != null) {
         long var2 = System.nanoTime();
         int var4 = class_4076.method_42615(var0.field_1724.method_23317());
         int var5 = class_4076.method_42615(var0.field_1724.method_23321());
         int var6 = var0.field_1690.method_38521() + 1;

         for (int var7 = -var6; var7 <= var6; var7++) {
            for (int var8 = -var6; var8 <= var6; var8++) {
               class_2818 var9 = var1.method_2935().method_2857(var4 + var7, var5 + var8, class_2806.field_12803, false);
               if (var9 != null) {
                  for (class_2586 var11 : var9.method_12214().values()) {
                     if (!RECORDS.containsKey(var11.method_11016().method_10063())) {
                        class_2487 var12;
                        try {
                           var12 = var11.method_38244(var1.method_30349());
                        } catch (RuntimeException var14) {
                           var12 = null;
                        }

                        record(var11.method_11016(), var11.method_11017(), var12, h.i.WORLD, var2);
                     }
                  }
               }
            }
         }
      }
   }

   static String describe() {
      return RECORDS.size() + " block entities known; packets: " + chunkPackets + " chunks, " + updatePackets + " updates, " + eventPackets + " events";
   }

   static enum i {
      WORLD,
      CHUNK,
      UPDATE;
   }

   static final class k {
      final long pos;
      class_2591<?> type;
      class_2487 tag;
      h.i source;
      int chunkPackets;
      int updates;
      int events;
      final long born;
      long last;
      int lastB0;
      int lastB1;
      long lastEvent;
      int bytes;

      k(long var1, class_2591<?> var3, long var4) {
         this.pos = var1;
         this.type = var3;
         this.born = var4;
      }
   }
}
