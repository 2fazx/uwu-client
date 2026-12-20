package dev.uwuclient.x;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class t {
   private static final long SHAFT_WAIT = 5000L;
   static int spawnRadius = 1000;
   private static final float SEEN_ENOUGH = 0.7F;
   final String server;
   final String dimension;
   final boolean overworldLike;
   final boolean nether;
   final j classes = j.get();
   final p book = new p();
   final f withers = new f();
   private final d links;
   private final LongLinkedOpenHashSet shaftQueue = new LongLinkedOpenHashSet();
   private final Long2LongOpenHashMap shaftQueuedAt = new Long2LongOpenHashMap();
   private final LongOpenHashSet seen = new LongOpenHashSet();
   private final LongOpenHashSet portalsAbove = new LongOpenHashSet();
   private final ArrayDeque<double[]> trail = new ArrayDeque<>();
   private final float[] maskVotes = new float[64];
   private int maskSamples;
   private int hideSection;
   private boolean masked;
   private final int minY;
   int chunksRead;
   int witherEvents;
   private long lastPortals;
   private long lastWithers;
   private boolean withersChanged;
   boolean dirty;
   boolean noted;

   t(String var1, class_638 var2, d var3) {
      this.server = var1;
      this.dimension = var2.method_27983().method_29177().toString();
      this.overworldLike = var2.method_31607() < 0;
      this.nether = var2.method_27983() == class_1937.field_25180;
      this.links = var3;
      this.minY = var2.method_31607();
   }

   boolean masked() {
      return this.masked;
   }

   int hideY() {
      return this.masked ? this.minY + this.hideSection * 16 : this.minY;
   }

   boolean settled() {
      return this.maskSamples >= 12;
   }

   private void observeMask(int var1, double var2) {
      if (this.overworldLike && !(var2 < 16.0) && !(var2 < this.minY + var1 * 16 + 16)) {
         var1 = Math.min(var1, Math.min(this.maskVotes.length - 1, Math.max(0, 16 - this.minY >> 4)));

         for (int var4 = 0; var4 < this.maskVotes.length; var4++) {
            this.maskVotes[var4] = this.maskVotes[var4] * 0.985F;
         }

         this.maskVotes[var1]++;
         this.maskSamples++;
         int var8 = 0;
         float var5 = 0.0F;

         for (int var6 = 0; var6 < this.maskVotes.length; var6++) {
            var5 += this.maskVotes[var6];
            if (this.maskVotes[var6] > this.maskVotes[var8]) {
               var8 = var6;
            }
         }

         if (this.maskSamples >= 12 && this.maskVotes[var8] >= var5 * 0.6F) {
            boolean var9 = this.masked;
            this.hideSection = var8;
            this.masked = var8 > 0;
            if (this.masked != var9) {
               w.log("hidden layer: " + (this.masked ? "below y " + this.hideY() : "none"));
            }
         }
      }
   }

   private static boolean maskSection(class_2826 var0) {
      return var0.method_38292() || !var0.method_12265().method_19526(var0x -> !maskState(var0x));
   }

   private static boolean maskState(class_2680 var0) {
      return var0.method_26215()
         || var0.method_27852(class_2246.field_28888)
         || var0.method_27852(class_2246.field_10340)
         || var0.method_27852(class_2246.field_9987);
   }

   void onChunk(class_310 var1, class_638 var2, int var3, int var4, long var5) {
      class_2818 var7 = var2.method_2935().method_12126(var3, var4, false);
      if (var7 != null && var1.field_1724 != null) {
         this.chunksRead++;
         long var8 = key(var3, var4);
         this.seen.add(var8);
         class_2826[] var10 = var7.method_12006();
         if (this.overworldLike) {
            int var11 = 0;

            while (var11 < var10.length && maskSection(var10[var11])) {
               var11++;
            }

            this.observeMask(var11, var1.field_1724.method_23318());
         }

         h var15 = w.module();
         if (var15.portals.get()) {
            int var12 = this.masked ? this.hideSection : 0;

            for (int var13 = var12; var13 < var10.length; var13++) {
               class_2826 var14 = var10[var13];
               if (!var14.method_38292() && var14.method_12265().method_19526(var0 -> var0.method_27852(class_2246.field_10316))) {
                  this.scanPortals(var14, var3, this.minY + var13 * 16, var4, var5);
               }
            }
         }

         if (this.overworldLike) {
            dev.uwuclient.k.d.p var16 = dev.uwuclient.k.d.scan(var7, this.masked ? this.hideY() : this.minY);
            class_2338 var17 = w.spawn(var2);
            if (var16.any() && (Math.abs(var16.x() - var17.method_10263()) >= spawnRadius || Math.abs(var16.z() - var17.method_10260()) >= spawnRadius)) {
               this.book.offer(g.d.ACTIVITY, var16.x() + 0.5, var16.z() + 0.5, Integer.MIN_VALUE, var16.strength(), "lived-in", null, false, var5);
               this.dirty = true;
            }
         }

         if (this.masked && var15.entrances.get()) {
            this.shaftQueue.add(var8);
            this.shaftQueuedAt.put(var8, var5);
         }
      }
   }

   private void scanPortals(class_2826 var1, int var2, int var3, int var4, long var5) {
      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            for (int var9 = 0; var9 < 16; var9++) {
               if (var1.method_12254(var9, var7, var8).method_27852(class_2246.field_10316)) {
                  int var10 = var2 * 16 + var9;
                  int var11 = var3 + var7;
                  int var12 = var4 * 16 + var8;
                  if (this.nether) {
                     d.y var13 = this.links.record(var10, var11, var12, var5);
                     if (var13 != null) {
                        w.portalFound(var13);
                     }
                  } else {
                     this.portalsAbove.add(class_2338.method_10064(var10, var11, var12));
                  }
               }
            }
         }
      }
   }

   void forget(int var1, int var2) {
      long var3 = key(var1, var2);
      this.shaftQueue.remove(var3);
      this.shaftQueuedAt.remove(var3);
   }

   void onWither(class_310 var1, class_2338 var2, long var3) {
      if (var1.field_1724 != null && w.module().withers.get()) {
         double[] var5 = this.whereYouWere(var3 - w.ping(var1), var1);
         f.q var6 = this.withers.add(var5[0], var5[1], var5[2], var2.method_10263(), var2.method_10264(), var2.method_10260(), w.viewDistance() * 16, var3);
         if (var6 != f.q.NONE) {
            this.witherEvents++;
            this.withersChanged = true;
            this.dirty = true;
            w.log("wither announced: " + var6 + " " + var2.method_23854() + " from " + String.format(Locale.ROOT, "%.0f %.0f %.0f", var5[0], var5[1], var5[2]));
            boolean var7 = var6 != f.q.SPACE && this.masked && var2.method_10264() < this.hideY();
            w.witherHeard(var5, var2, var6, var7);
         }
      }
   }

   private double[] whereYouWere(long var1, class_310 var3) {
      double[] var4 = null;

      for (double[] var6 : this.trail) {
         if (var4 == null || Math.abs(var6[0] - var1) < Math.abs(var4[0] - var1)) {
            var4 = var6;
         }
      }

      return var4 == null
         ? new double[]{var3.field_1724.method_23317(), var3.field_1724.method_23318(), var3.field_1724.method_23321()}
         : new double[]{var4[1], var4[2], var4[3]};
   }

   void tick(class_310 var1, class_638 var2, long var3) {
      if (var1.field_1724 != null) {
         this.trail.addLast(new double[]{var3, var1.field_1724.method_23317(), var1.field_1724.method_23318(), var1.field_1724.method_23321()});

         while (this.trail.size() > 60) {
            this.trail.removeFirst();
         }

         if (this.masked) {
            this.readShafts(var2, var3);
         }

         if (var3 - this.lastPortals >= 1000L) {
            this.lastPortals = var3;
            if (!this.nether && this.overworldLike) {
               this.rebuildPortals(var2, var3);
            }
         }

         if (this.withersChanged || var3 - this.lastWithers >= 30000L) {
            this.withersChanged = false;
            this.lastWithers = var3;
            this.withers.expire(var3);
            this.rebuildWithers(var3);
         }
      }
   }

   private void readShafts(class_638 var1, long var2) {
      if (!this.shaftQueue.isEmpty()) {
         int var4 = 0;
         LongListIterator var5 = this.shaftQueue.iterator();
         int var6 = this.hideY();
         class_2339 var7 = new class_2339();
         z.x var8 = (var4x, var5x, var6x) -> {
            if (var5x < var6) {
               return 1;
            } else {
               return !var1.method_8393(var4x >> 4, var6x >> 4)
                  ? 0
                  : this.classes.kind(class_2248.method_9507(var1.method_8320(var7.method_10103(var4x, var5x, var6x))));
            }
         };

         while (var5.hasNext() && var4 < 3) {
            long var9 = var5.nextLong();
            int var11 = x(var9);
            int var12 = z(var9);
            boolean var13 = true;

            for (int var14 = -1; var14 <= 1 && var13; var14++) {
               for (int var15 = -1; var15 <= 1; var15++) {
                  if (!var1.method_8393(var11 + var15, var12 + var14)) {
                     var13 = false;
                     break;
                  }
               }
            }

            if (var13 || var2 - this.shaftQueuedAt.get(var9) >= 5000L) {
               var5.remove();
               this.shaftQueuedAt.remove(var9);
               if (var1.method_8393(var11, var12)) {
                  var4++;

                  for (z.e var18 : z.find(var8, var11, var12, var6)) {
                     String var16 = switch (var18.kind()) {
                        case SHAFT -> (var18.cells() == 1 ? "1×1" : (var18.cells() == 2 ? "1×2" : "narrow"))
                           + " shaft, "
                           + var18.length()
                           + " blocks"
                           + (var18.climbs() > 0 ? ", climbable" : "");
                        case STAIRS -> "staircase, " + var18.length() + " steps";
                        case LIFT -> "bubble lift from under Y " + var6;
                        case LADDER -> "ladder into the hidden layer";
                     };
                     this.book.offer(g.d.ENTRANCE, var18.x() + 0.5, var18.z() + 0.5, var18.y(), var18.strength(), var16, null, false, var2);
                     this.dirty = true;
                  }
               }
            }
         }
      }
   }

   private void rebuildPortals(class_638 var1, long var2) {
      if (w.module().portals.get()) {
         class_2338 var4 = w.spawn(var1);

         for (d.y var6 : this.links.all()) {
            int var7 = var6.overworldX();
            int var8 = var6.overworldZ();
            if (Math.abs(var7 - var4.method_10263()) >= spawnRadius || Math.abs(var8 - var4.method_10260()) >= spawnRadius) {
               int[] var9 = d.region(var6.x, var6.z);
               int var10 = 0;
               int var11 = 0;

               for (int var12 = var9[1]; var12 <= var9[3]; var12++) {
                  for (int var13 = var9[0]; var13 <= var9[2]; var13++) {
                     var10++;
                     if (this.seen.contains(key(var13, var12))) {
                        var11++;
                     }
                  }
               }

               class_2338 var16 = this.portalAbove(var9);
               float var17 = var10 == 0 ? 0.0F : (float)var11 / var10;
               String var14 = "Nether portal at " + var6.x + " " + var6.y + " " + var6.z;
               if (var16 != null) {
                  this.book
                     .offer(
                        g.d.PORTAL,
                        var16.method_10263() + 0.5,
                        var16.method_10260() + 0.5,
                        Integer.MIN_VALUE,
                        0.12F,
                        var14 + " leads to a portal in sight at " + var16.method_10263() + " " + var16.method_10264() + " " + var16.method_10260(),
                        var9,
                        true,
                        var2
                     );
               } else if (this.masked && var17 >= 0.7F) {
                  g var15 = this.book
                     .offer(
                        g.d.PORTAL,
                        var7 + 0.5,
                        var8 + 0.5,
                        Integer.MIN_VALUE,
                        0.82F,
                        var14 + " leads here, but no portal stands above Y " + this.hideY() + ": it is under it",
                        var9,
                        true,
                        var2
                     );
                  var15.hiddenPortal = true;
               } else {
                  this.book
                     .offer(
                        g.d.PORTAL,
                        var7 + 0.5,
                        var8 + 0.5,
                        Integer.MIN_VALUE,
                        0.45F,
                        var14 + " leads within 128 blocks of here (" + Math.round(var17 * 100.0F) + "% of the area seen)",
                        var9,
                        true,
                        var2
                     );
               }
            }
         }
      }
   }

   private class_2338 portalAbove(int[] var1) {
      LongIterator var2 = this.portalsAbove.iterator();

      while (var2.hasNext()) {
         long var3 = var2.nextLong();
         int var5 = class_2338.method_10061(var3) >> 4;
         int var6 = class_2338.method_10083(var3) >> 4;
         if (var5 >= var1[0] && var5 <= var1[2] && var6 >= var1[1] && var6 <= var1[3]) {
            return class_2338.method_10092(var3);
         }
      }

      return null;
   }

   private void rebuildWithers(long var1) {
      if (w.module().withers.get()) {
         for (f.e var4 : this.withers.spots()) {
            boolean var5 = this.masked && var4.y() < this.hideY();
            float var6;
            String var7;
            if (var4.exact()) {
               var6 = var5 ? 0.85F : 0.5F;
               var7 = "a wither spawned right here, at Y " + Math.round(var4.y());
            } else {
               var6 = Math.min(0.95F, (var5 ? 0.72F : 0.5F) + 0.08F * (var4.bearings() - 2));
               var7 = var4.bearings() + " wither announcements meet here, at Y " + Math.round(var4.y());
            }

            this.book.offer(g.d.WITHER, var4.x(), var4.z(), (int)Math.floor(var4.y()), var6, var7, null, false, var1);
            this.dirty = true;
         }
      }
   }

   List<g> finds() {
      return this.book.all();
   }

   String status() {
      return (this.masked ? "hidden below y " + this.hideY() : (this.maskSamples < 12 ? "looking for the hidden layer" : "no hidden layer"))
         + " · view "
         + w.viewDistance()
         + " · read "
         + this.chunksRead
         + " · portals known "
         + this.links.all().size()
         + " · in sight here "
         + this.portalsAbove.size()
         + " · wither bearings "
         + this.withers.bearings().size()
         + " (exact "
         + this.withers.exact().size()
         + ")";
   }

   static long key(int var0, int var1) {
      return var0 & 4294967295L | (long)var1 << 32;
   }

   static int x(long var0) {
      return (int)var0;
   }

   static int z(long var0) {
      return (int)(var0 >>> 32);
   }
}
