package dev.uwuclient.eo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public final class b {
   private final int limit;
   private final Map<String, b.a> hits = new LinkedHashMap<>();
   private final TreeSet<b.a> weakestFirst = new TreeSet<>(
      Comparator.comparingInt(b.a::score)
         .thenComparingLong(b.a::last)
         .thenComparing(b.a::source)
         .thenComparing(b.a::detail)
         .thenComparingInt(b.a::x)
         .thenComparingInt(b.a::y)
         .thenComparingInt(b.a::z)
   );
   private final Map<Long, b.n> chunks = new LinkedHashMap<>();
   private final Map<Long, b.r> lightCoverage = new LinkedHashMap<>();
   private final ArrayDeque<b.i> route = new ArrayDeque<>();
   private final Map<String, Long> packets = new LinkedHashMap<>();
   private final ArrayDeque<String> marks = new ArrayDeque<>();
   private long evictedHits;
   private long evictedChunks;
   private long rejected;
   private long errors;
   private long observations;
   private long evictedLightCoverage;
   private long evictedRoute;
   private long version;
   private long rankedVersion = -1L;
   private List<b.a> ranked = List.of();

   public b(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("limit");
      } else {
         this.limit = var1;
      }
   }

   public void packet(String var1) {
      this.packets.merge(var1, 1L, Long::sum);
   }

   public void sample(b.i var1) {
      if (this.route.isEmpty() || var1.time() - this.route.getLast().time() >= 250L) {
         if (this.route.size() >= 7200) {
            this.route.removeFirst();
            this.evictedRoute++;
         }

         this.route.addLast(var1);
      }
   }

   public void lightCoverage(int var1, int var2, int var3, int var4, int var5, int var6, long var7, int var9, b.i var10) {
      long var11 = chunkKey(var1, var2);
      b.r var13 = this.lightCoverage.get(var11);
      if (var13 == null && this.lightCoverage.size() >= this.limit) {
         this.lightCoverage.remove(this.lightCoverage.keySet().iterator().next());
         this.evictedLightCoverage++;
      }

      this.lightCoverage
         .put(
            var11,
            new b.r(
               var1,
               var2,
               var13 == null ? 1L : var13.packets() + 1L,
               var3 + (var13 == null ? 0L : var13.arrays()),
               var4 + (var13 == null ? 0L : var13.zeroArrays()),
               var5 + (var13 == null ? 0L : var13.emptySections()),
               var6 + (var13 == null ? 0L : var13.omittedSections()),
               var7 + (var13 == null ? 0L : var13.litVoxels()),
               Math.max(var9, var13 == null ? 0 : var13.peakLight()),
               var10.time(),
               var10
            )
         );
   }

   public void error(String var1) {
      this.errors++;
      this.mark("ERROR " + var1);
   }

   public void mark(String var1) {
      if (this.marks.size() == 256) {
         this.marks.removeFirst();
      }

      this.marks.addLast(var1);
   }

   public void hit(String var1, String var2, double var3, double var5, double var7, int var9, long var10, b.i var12) {
      if (Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var12.x())
         && Double.isFinite(var12.y())
         && Double.isFinite(var12.z())
         && !(var5 >= 0.0)
         && var10 >= 1L
         && !(Math.abs(var3) > 3.0E7)
         && !(Math.abs(var7) > 3.0E7)
         && !(var5 < -2.0E7)) {
         int var13 = (int)Math.floor(var3);
         int var14 = (int)Math.floor(var5);
         int var15 = (int)Math.floor(var7);
         String var16 = var1 + "|" + var2 + "|" + var13 + "|" + var14 + "|" + var15;
         b.a var17 = this.hits.get(var16);
         if (var17 == null && this.hits.size() >= this.limit) {
            b.a var18 = this.weakestFirst.first();
            if (var9 < var18.score()) {
               this.rejected++;
               return;
            }

            this.weakestFirst.remove(var18);
            this.hits.remove(var18.source() + "|" + var18.detail() + "|" + var18.x() + "|" + var18.y() + "|" + var18.z());
            this.evictedHits++;
         }

         if (var17 != null) {
            this.weakestFirst.remove(var17);
         }

         int var20 = Math.max(Math.abs((var13 >> 4) - ((int)Math.floor(var12.x()) >> 4)), Math.abs((var15 >> 4) - ((int)Math.floor(var12.z()) >> 4)));
         b.a var19 = new b.a(
            var1,
            var2,
            var13,
            var14,
            var15,
            Math.max(0, Math.min(100, var9)),
            var10 + (var17 == null ? 0L : var17.count()),
            var17 == null ? var12.time() : var17.first(),
            var12.time(),
            var12,
            var12.y() >= 0.0 || var17 != null && var17.seenFromAbove(),
            Math.max(var20, var17 == null ? 0 : var17.maxChunkDistance()),
            false
         );
         this.hits.put(var16, var19);
         this.weakestFirst.add(var19);
         this.observations++;
         this.version++;
      } else {
         this.rejected++;
      }
   }

   public void chunk(int var1, int var2, long var3, String var5, b.i var6) {
      long var7 = chunkKey(var1, var2);
      b.n var9 = this.chunks.get(var7);
      if (var9 == null && this.chunks.size() >= this.limit) {
         this.chunks.remove(this.chunks.keySet().iterator().next());
         this.evictedChunks++;
      }

      this.chunks.put(var7, new b.n(var1, var2, var9 == null ? 1L : var9.packets() + 1L, var3, var5, var6.time(), var6, false));
   }

   public void forget(int var1, int var2) {
      b.n var3 = this.chunks.get(chunkKey(var1, var2));
      if (var3 != null) {
         this.chunks.put(chunkKey(var1, var2), new b.n(var1, var2, var3.packets(), var3.nonAir(), var3.blocks(), var3.last(), var3.observer(), true));
      }

      this.hits
         .replaceAll(
            (var2x, var3x) -> var3x.x() >> 4 == var1 && var3x.z() >> 4 == var2
               ? new b.a(
                  var3x.source(),
                  var3x.detail(),
                  var3x.x(),
                  var3x.y(),
                  var3x.z(),
                  var3x.score(),
                  var3x.count(),
                  var3x.first(),
                  var3x.last(),
                  var3x.observer(),
                  var3x.seenFromAbove(),
                  var3x.maxChunkDistance(),
                  true
               )
               : var3x
         );
      this.version++;
   }

   public List<b.a> ranked() {
      if (this.rankedVersion != this.version) {
         this.ranked = this.hits
            .values()
            .stream()
            .sorted(
               Comparator.comparingInt(b.a::score)
                  .reversed()
                  .thenComparing(b.a::seenFromAbove, Comparator.reverseOrder())
                  .thenComparing(Comparator.comparingLong(b.a::last).reversed())
            )
            .toList();
         this.rankedVersion = this.version;
      }

      return this.ranked;
   }

   public List<b.n> chunks() {
      return new ArrayList<>(this.chunks.values());
   }

   public List<b.i> route() {
      return new ArrayList<>(this.route);
   }

   public List<b.r> lightCoverage() {
      return new ArrayList<>(this.lightCoverage.values());
   }

   public Map<String, Long> packets() {
      return new LinkedHashMap<>(this.packets);
   }

   public List<String> marks() {
      return new ArrayList<>(this.marks);
   }

   public long errors() {
      return this.errors;
   }

   public long observations() {
      return this.observations;
   }

   public long evictedHits() {
      return this.evictedHits;
   }

   public long evictedChunks() {
      return this.evictedChunks;
   }

   public long rejected() {
      return this.rejected;
   }

   public long evictedRoute() {
      return this.evictedRoute;
   }

   public long evictedLightCoverage() {
      return this.evictedLightCoverage;
   }

   private static long chunkKey(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public record a(
      String source,
      String detail,
      int x,
      int y,
      int z,
      int score,
      long count,
      long first,
      long last,
      b.i observer,
      boolean seenFromAbove,
      int maxChunkDistance,
      boolean unloaded
   ) {
   }

   public record i(double x, double y, double z, long time, double cameraX, double cameraY, double cameraZ, boolean freecam) {
      public i(double var1, double var3, double var5, long var7) {
         this(var1, var3, var5, var7, var1, var3, var5, false);
      }
   }

   public record n(int x, int z, long packets, long nonAir, String blocks, long last, b.i observer, boolean unloaded) {
   }

   public record r(
      int x,
      int z,
      long packets,
      long arrays,
      long zeroArrays,
      long emptySections,
      long omittedSections,
      long litVoxels,
      int peakLight,
      long last,
      b.i observer
   ) {
   }
}
