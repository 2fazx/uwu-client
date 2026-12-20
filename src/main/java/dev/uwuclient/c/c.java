package dev.uwuclient.c;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_638;

final class c {
   private static final int MAX_PER_CHUNK = 1024;
   private static final long BUDGET = 2500000L;
   private static final Long2ObjectOpenHashMap<Long2ObjectOpenHashMap<class_2248>> FOUND = new Long2ObjectOpenHashMap();
   private static final LongOpenHashSet SCANNED = new LongOpenHashSet();
   private static final LongOpenHashSet QUEUED = new LongOpenHashSet();
   private static final LongArrayFIFOQueue QUEUE = new LongArrayFIFOQueue();
   private static final Set<class_2248> CHOSEN = new ReferenceOpenHashSet();
   private static final Predicate<class_2680> WANTED = c::wanted;
   private static class_638 lastLevel;
   private static int generation = -1;
   private static boolean restart = true;
   private static int version;
   private static int ticks;

   private c() {
   }

   static void init() {
      ClientChunkEvents.CHUNK_LOAD
         .register(
            (Load)(var0, var1) -> {
               class_310 var2 = class_310.method_1551();
               if (dev.uwuclient.eb.y.BLOCK_ESP.enabled() && var2.field_1724 != null) {
                  long var3 = var1.method_12004().method_8324();
                  forget(var3);
                  int var5 = (int)Math.ceil(dev.uwuclient.eb.y.BLOCK_ESP.range.get() / 16.0) + 1;
                  if (Math.abs(var1.method_12004().field_9181 - class_4076.method_42615(var2.field_1724.method_23317())) <= var5
                     && Math.abs(var1.method_12004().field_9180 - class_4076.method_42615(var2.field_1724.method_23321())) <= var5) {
                     queue(var3);
                  }
               }
            }
         );
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> forget(var1.method_12004().method_8324()));
      ClientTickEvents.END_CLIENT_TICK.register(c::tick);
   }

   static void restart() {
      restart = true;
   }

   static int version() {
      return version;
   }

   static Long2ObjectOpenHashMap<Long2ObjectOpenHashMap<class_2248>> found() {
      return FOUND;
   }

   static int pending() {
      return QUEUE.size();
   }

   private static boolean wanted(class_2680 var0) {
      class_2248 var1 = hs.chosenAs(var0.method_26204());
      return var1 != null && CHOSEN.contains(var1);
   }

   static void blockChanged(class_2338 var0, class_2680 var1) {
      if (dev.uwuclient.eb.y.BLOCK_ESP.enabled() && !CHOSEN.isEmpty()) {
         long var2 = class_1923.method_8331(class_4076.method_18675(var0.method_10263()), class_4076.method_18675(var0.method_10260()));
         if (SCANNED.contains(var2)) {
            Long2ObjectOpenHashMap var4 = (Long2ObjectOpenHashMap)FOUND.get(var2);
            if (wanted(var1)) {
               if (var4 == null) {
                  var4 = new Long2ObjectOpenHashMap();
                  FOUND.put(var2, var4);
               }

               class_2248 var5 = hs.chosenAs(var1.method_26204());
               if (var4.size() < 1024 && var4.put(var0.method_10063(), var5) != var5) {
                  version++;
               }
            } else if (var4 != null && var4.remove(var0.method_10063()) != null) {
               if (var4.isEmpty()) {
                  FOUND.remove(var2);
               }

               version++;
            }
         }
      }
   }

   private static void queue(long var0) {
      if (!SCANNED.contains(var0) && QUEUED.add(var0)) {
         QUEUE.enqueue(var0);
      }
   }

   private static void forget(long var0) {
      SCANNED.remove(var0);
      QUEUED.remove(var0);
      if (FOUND.remove(var0) != null) {
         version++;
      }
   }

   private static void clear() {
      FOUND.clear();
      SCANNED.clear();
      QUEUED.clear();
      QUEUE.clear();
      version++;
   }

   private static void tick(class_310 var0) {
      l var1 = dev.uwuclient.eb.y.BLOCK_ESP;
      if (var0.field_1687 != lastLevel) {
         lastLevel = var0.field_1687;
         clear();
         restart = true;
      }

      if (var1.enabled() && var0.field_1687 != null && var0.field_1724 != null) {
         if (restart || generation != var1.blocks.generation()) {
            restart = false;
            generation = var1.blocks.generation();
            CHOSEN.clear();

            for (String var3 : var1.blocks.get().ids()) {
               class_2248 var4 = hs.block(var3);
               if (var4 != null) {
                  CHOSEN.add(var4);
               }
            }

            clear();
            sweep(var0, var1);
         } else if (++ticks % 10 == 0) {
            sweep(var0, var1);
         }

         if (!CHOSEN.isEmpty()) {
            long var5 = System.nanoTime() + 2500000L;

            while (!QUEUE.isEmpty() && System.nanoTime() < var5) {
               scan(var0.field_1687, QUEUE.dequeueLong());
            }
         }
      } else {
         if (!FOUND.isEmpty() || !QUEUE.isEmpty()) {
            clear();
         }

         restart = true;
      }
   }

   private static void sweep(class_310 var0, l var1) {
      int var2 = class_4076.method_42615(var0.field_1724.method_23317());
      int var3 = class_4076.method_42615(var0.field_1724.method_23321());
      int var4 = (int)Math.ceil(var1.range.get() / 16.0) + 1;

      for (int var5 = 0; var5 <= var4; var5++) {
         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               if (Math.max(Math.abs(var6), Math.abs(var7)) == var5) {
                  queue(class_1923.method_8331(var2 + var6, var3 + var7));
               }
            }
         }
      }
   }

   private static void scan(class_638 var0, long var1) {
      QUEUED.remove(var1);
      int var3 = class_1923.method_8325(var1);
      int var4 = class_1923.method_8332(var1);
      class_2818 var5 = var0.method_2935().method_2857(var3, var4, class_2806.field_12803, false);
      if (var5 != null) {
         SCANNED.add(var1);
         Long2ObjectOpenHashMap var6 = null;
         class_2826[] var7 = var5.method_12006();
         int var8 = var5.method_31607();

         label73:
         for (int var9 = 0; var9 < var7.length; var9++) {
            class_2826 var10 = var7[var9];
            if (var10 != null && !var10.method_38292()) {
               class_2841 var11 = var10.method_12265();
               if (var11.method_19526(WANTED)) {
                  int var12 = var3 << 4;
                  int var13 = var8 + (var9 << 4);
                  int var14 = var4 << 4;

                  for (int var15 = 0; var15 < 16; var15++) {
                     for (int var16 = 0; var16 < 16; var16++) {
                        for (int var17 = 0; var17 < 16; var17++) {
                           class_2680 var18 = (class_2680)var11.method_12321(var17, var15, var16);
                           if (wanted(var18)) {
                              if (var6 == null) {
                                 var6 = new Long2ObjectOpenHashMap();
                              }

                              var6.put(class_2338.method_10064(var12 + var17, var13 + var15, var14 + var16), hs.chosenAs(var18.method_26204()));
                              if (var6.size() >= 1024) {
                                 break label73;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         Long2ObjectOpenHashMap var19 = var6 == null ? (Long2ObjectOpenHashMap)FOUND.remove(var1) : (Long2ObjectOpenHashMap)FOUND.put(var1, var6);
         if (var6 != null || var19 != null) {
            version++;
         }
      }
   }

   static String describe() {
      int var0 = 0;
      ObjectIterator var1 = FOUND.long2ObjectEntrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         var0 += ((Long2ObjectOpenHashMap)var2.getValue()).size();
      }

      return var0 + " blocks in " + FOUND.size() + " chunks, " + SCANNED.size() + " chunks looked through, " + QUEUE.size() + " queued";
   }
}
