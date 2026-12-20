package dev.uwuclient.k;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.q.s;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongPredicate;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6606;

final class b {
   private static final long BUDGET_NANOS = 2000000L;
   private static final int FULL_TICKS = 1200;
   private static final int LIGHT_TICKS = 20;
   private static final int PRUNE_TICKS = 200;
   private static final int MINED_TICKS = 20;
   private static final int FRESH_TICKS = 5;
   private static final int STALE_TICKS = 20;
   private static final int LIGHT_WAIT_TICKS = 200;
   private static final int GROUND_MIN_Y = -16;
   private static final int GROUND_MAX_Y = 30;
   private static final int SURE = 3;
   private static final int HOLES_PER_CRYSTAL = 12;
   private static final int KEEP_MARGIN = 4;
   private static final int LOADED_MARGIN = 5;
   private static final String DONUT_BRAND = "DonutFolia";
   private final u sent = new u();
   private final z map = new z();
   private final g geodes = new g();
   private final LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
   private final LongOpenHashSet queued = new LongOpenHashSet();
   private final LongOpenHashSet again = new LongOpenHashSet();
   private final Long2IntOpenHashMap waitingSince = new Long2IntOpenHashMap();
   private final LongOpenHashSet lined = new LongOpenHashSet();
   private final Long2LongOpenHashMap most = new Long2LongOpenHashMap();
   private final LongOpenHashSet built = new LongOpenHashSet();
   private LongOpenHashSet stood = new LongOpenHashSet();
   private LongOpenHashSet mined = new LongOpenHashSet();
   private class_638 level;
   private b.w setup;
   private int tick;
   private int age;
   private long seenFrom;
   private int seenLoaded;
   private int seenHalf;
   private boolean dirty;
   private int dark;
   private int glowing;

   LongOpenHashSet stood() {
      return this.stood;
   }

   LongOpenHashSet mined() {
      return this.mined;
   }

   LongOpenHashSet shown() {
      if (this.built.isEmpty()) {
         return this.stood;
      } else {
         LongOpenHashSet var1 = new LongOpenHashSet(this.stood);
         var1.addAll(this.built);
         return var1;
      }
   }

   int sources(z.q var1) {
      int var2 = this.setup == null ? 0 : this.map.speaks(var1.middle(), this.setup.reach);
      int var3 = (var2 & 1) != 0 ? y.i.GEODE.bit() : 0;
      var3 |= (var2 >> 1 & 31) != 0 ? y.i.PLANTS.bit() : 0;
      return (var2 & 64) == 0 && !var1.all().longStream().anyMatch(this.built::contains) ? var3 : var3 | y.i.SIGN.bit();
   }

   static List<s.t> rects(LongCollection var0) {
      ArrayList var1 = new ArrayList(var0.size());
      LongIterator var2 = var0.iterator();

      while (var2.hasNext()) {
         long var3 = var2.nextLong();
         int var5 = class_1923.method_8325(var3);
         int var6 = class_1923.method_8332(var3);
         var1.add(new s.t(var5, var6, var5, var6));
      }

      return var1;
   }

   z.x read(long var1) {
      return this.map.get(var1);
   }

   int size() {
      return this.map.size();
   }

   int waiting() {
      return this.queue.size() + this.again.size();
   }

   void stop() {
      this.forget();
      this.sent.clear();
      this.dark = this.glowing = 0;
      this.level = null;
      this.setup = null;
   }

   private void forget() {
      this.map.clear();
      this.geodes.clear();
      this.queue.clear();
      this.queued.clear();
      this.again.clear();
      this.waitingSince.clear();
      this.lined.clear();
      this.most.clear();
      this.built.clear();
      this.stood = new LongOpenHashSet();
      this.mined = new LongOpenHashSet();
      this.dirty = true;
   }

   void chunkCame(class_638 var1, int var2, int var3, class_6606 var4) {
      this.sent.chunk(var1, var2, var3, var4);
      this.enqueue(class_1923.method_8331(var2, var3));
      this.lightChanged(var2, var3);
   }

   void lightCame(class_638 var1, int var2, int var3, class_6606 var4) {
      this.sent.update(var1, var2, var3, var4);
      this.lightChanged(var2, var3);
   }

   void blockChanged(class_2338 var1, class_2680 var2, class_2680 var3) {
      this.sent.blockChanged(var1);
      if (h.isAmethyst(var2) || h.isAmethyst(var3)) {
         this.again.add(class_1923.method_8331(var1.method_10263() >> 4, var1.method_10260() >> 4));
      }
   }

   private void lightChanged(int var1, int var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         long var4 = class_1923.method_8331(var1 + var3 % 3 - 1, var2 + var3 / 3 - 1);
         if (this.lined.contains(var4) || !this.map.has(var4)) {
            this.again.add(var4);
         }
      }
   }

   private void enqueue(long var1) {
      if (this.queued.add(var1)) {
         this.queue.enqueue(var1);
      }
   }

   private void enqueueLoaded(class_310 var1, class_638 var2) {
      int var3 = (Integer)var1.field_1690.method_42503().method_41753() + 1;
      class_1923 var4 = var1.field_1724.method_31476();

      for (int var5 = var4.field_9181 - var3; var5 <= var4.field_9181 + var3; var5++) {
         for (int var6 = var4.field_9180 - var3; var6 <= var4.field_9180 + var3; var6++) {
            if (var2.method_2935().method_12123(var5, var6)) {
               this.enqueue(class_1923.method_8331(var5, var6));
            }
         }
      }
   }

   boolean tick(class_310 var1, b.w var2) {
      class_638 var3 = var1.field_1687;
      if (var3 != this.level) {
         this.stop();
         this.level = var3;
      }

      if (this.setup == null
         || this.setup.lightScan != var2.lightScan
         || this.setup.reach != var2.reach
         || this.setup.kinds != var2.kinds
         || this.setup.mined != var2.mined) {
         this.forget();
         this.enqueueLoaded(var1, var3);
      } else if (this.setup.bar != var2.bar) {
         this.dirty = true;
      }

      this.setup = var2;
      this.tick++;
      if (this.tick % 1200 == 0) {
         this.again.clear();
         this.enqueueLoaded(var1, var3);
      } else if (this.tick % 20 == 0) {
         LongIterator var4 = this.again.iterator();

         while (var4.hasNext()) {
            long var5 = var4.nextLong();
            if (loaded(var3, var5)) {
               this.enqueue(var5);
            }
         }

         this.again.clear();
      }

      this.readQueue(var1, var3, var2);
      if (this.tick % 200 == 0) {
         this.prune(var1, var3, var2);
      }

      if (var2.mined && this.tick % 20 == 0) {
         this.mined = this.geodes.mined(var3, this.tick);
         this.age = 20;
      }

      this.age++;
      if (this.age >= 20 || this.dirty && this.age >= 5) {
         this.age = 0;
         class_1923 var7 = var1.field_1724.method_31476();
         int var8 = Math.max(var1.field_1690.method_38521(), (Integer)var1.field_1690.method_42503().method_41753()) + 5;
         int var6 = var3.method_2935().method_14151();
         if (!this.dirty && var7.method_8324() == this.seenFrom && var6 == this.seenLoaded && var8 == this.seenHalf) {
            return var2.mined;
         } else {
            this.dirty = false;
            this.seenFrom = var7.method_8324();
            this.seenLoaded = var6;
            this.seenHalf = var8;
            this.stood = this.map.stood(var7.field_9181, var7.field_9180, var8, var2.reach, var2.bar, var1x -> loaded(var3, var1x));
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean loaded(class_638 var0, long var1) {
      return var0.method_2935().method_12123(class_1923.method_8325(var1), class_1923.method_8332(var1));
   }

   private void readQueue(class_310 var1, class_638 var2, b.w var3) {
      if (!this.queue.isEmpty()) {
         dev.uwuclient.k.w var4 = var3.lightScan ? null : new dev.uwuclient.k.w(var2, this.sent);
         q var5 = var3.lightScan ? new q(var2) : null;
         long var6 = System.nanoTime() + 2000000L;
         boolean var8 = onDonut(var1);

         while (!this.queue.isEmpty() && System.nanoTime() < var6) {
            long var9 = this.queue.dequeueLong();
            this.queued.remove(var9);
            if (!loaded(var2, var9)) {
               this.waitingSince.remove(var9);
            } else if (var5 != null && !this.lightInPlace(var2, var9)) {
               this.again.add(var9);
            } else {
               this.waitingSince.remove(var9);
               this.read(
                  var2,
                  var2.method_8497(class_1923.method_8325(var9), class_1923.method_8332(var9)),
                  var9,
                  var3,
                  var4,
                  var5,
                  var8 ? Boolean.TRUE : this.hidesBehindBlocks()
               );
               this.dirty = true;
            }
         }
      }
   }

   private void read(class_638 var1, class_2818 var2, long var3, b.w var5, dev.uwuclient.k.w var6, q var7, Boolean var8) {
      int[] var9 = new int[7];
      int var10 = 0;
      if (var7 != null) {
         var9[0] = var7.holes(var2) / 12;
      } else {
         var10 = v.read(var1, var2, var5.kinds, var9);
         if ((var5.kinds & 1) != 0) {
            dev.uwuclient.k.w.x var11 = var6.read(var2, var8);
            this.dark = this.dark + var11.dark();
            this.glowing = this.glowing + var11.glowing();
            long var12 = Math.max(this.most.get(var3), (long)var11.crystals() << 32 | var11.buds());
            if (var12 != 0L) {
               this.most.put(var3, var12);
               var9[0] += (int)(var12 >> 32);
               var10 |= (int)var12 > 0 ? 1 : 0;
            }
         }

         if (d.scan(var2, var1.method_31607()).built() > 0) {
            this.built.add(var3);
         } else {
            this.built.remove(var3);
         }
      }

      boolean var14 = false;

      for (int var15 = 0; var15 < var2.method_12006().length && !var14; var15++) {
         var14 = !var2.method_38259(var15).method_38292() && var2.method_38259(var15).method_19523(h::isAmethyst);
      }

      if (var14) {
         this.lined.add(var3);
      } else {
         this.lined.remove(var3);
      }

      this.map.put(var3, new z.x(var9, var10, v.filled(var2, -16, 30)));
      if (var5.mined) {
         LongArrayList var16 = new LongArrayList();
         this.geodes.read(var1, var2, this.tick, var16);
         var16.forEach(this::enqueue);
      }
   }

   private static boolean onDonut(class_310 var0) {
      class_634 var1 = var0.method_1562();
      String var2 = var1 == null ? null : var1.method_52790();
      return var2 != null && var2.contains("DonutFolia") || B0.m65(var0);
   }

   private Boolean hidesBehindBlocks() {
      return this.dark >= 3 && this.dark > this.glowing ? Boolean.TRUE : (this.glowing >= 3 && this.glowing > this.dark ? Boolean.FALSE : null);
   }

   private boolean lightInPlace(class_638 var1, long var2) {
      int var4 = this.waitingSince.computeIfAbsent(var2, var1x -> this.tick);
      if (this.tick - var4 >= 200) {
         return true;
      } else {
         class_3568 var5 = var1.method_22336();
         if (var5.method_15518()) {
            return false;
         } else {
            for (int var6 = 0; var6 < 9; var6++) {
               int var7 = class_1923.method_8325(var2) + var6 % 3 - 1;
               int var8 = class_1923.method_8332(var2) + var6 / 3 - 1;
               if (!var1.method_2935().method_12123(var7, var8) || !var5.method_62874(class_4076.method_51687(var7, var8))) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private void prune(class_310 var1, class_638 var2, b.w var3) {
      int var4 = var1.field_1690.method_38521() + 2 * var3.reach + 4;
      class_1923 var5 = var1.field_1724.method_31476();
      LongPredicate var6 = var2x -> Math.max(
            Math.abs(class_1923.method_8325(var2x) - var5.field_9181), Math.abs(class_1923.method_8332(var2x) - var5.field_9180)
         )
         > var4;
      this.dirty = this.dirty | this.map.removeIf(var6);
      this.lined.removeIf(var6);
      this.built.removeIf(var6);
      this.again.removeIf(var6);
      this.most.keySet().removeIf(var6);
      this.waitingSince.keySet().removeIf(var6);
      this.sent.forgetUnloaded(var2);
   }

   record w(boolean lightScan, int reach, int bar, int kinds, boolean mined) {
   }
}
