package dev.uwuclient.ot;

import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiPredicate;

public final class j {
   static final double SETTLE = 1.5;
   static final double GIVE_UP = 15.0;
   static final double FRESH_SECONDS = 5.0;
   static final double SLOWEST_RATE = 200.0;
   static final double PERSISTENT = 2.0;
   static final int NEIGHBOURS = 2;
   static final int FRESH_MOBS = 2;
   static final double FIRST_KNOWN = 8.0;
   static final double RECHECK = 45.0;
   static final double LATE_MIN_AGE = 120.0;
   static final int MAX_YOUNG = 600;
   public double minAge = 30.0;
   public long minGap = 20000L;
   public int loadRadius = 11;
   public int freshRadius = 9;
   public boolean round;
   public BiPredicate<Integer, Integer> ignored = (var0, var1x) -> false;
   private final v counter;
   private final a book;
   private final LinkedList<j.t> pending = new LinkedList<>();
   private final Map<Long, int[]> verdicts = new HashMap<>();
   private final ArrayDeque<j.i> young = new ArrayDeque<>();
   private long rechecked = -1L;
   private int staleSeen;
   private boolean landed;
   private int landX;
   private int landZ;
   private int judged;
   private int old;
   private static final int OLD = 0;
   private static final int FRESH = 1;
   private static final int YOUNG = 2;

   public j(v var1, a var2) {
      this.counter = var1;
      this.book = var2;
   }

   public void clear() {
      this.pending.clear();
      this.verdicts.clear();
      this.forgetYoung();
      this.landed = false;
   }

   private void forgetYoung() {
      this.young.clear();
      this.rechecked = -1L;
      this.staleSeen = this.counter.stale();
   }

   public void keep(j.x var1) {
      this.pending.removeIf(var1x -> !var1.at(var1x.x, var1x.z));
      this.forgetYoung();
   }

   public void visit(double var1, int var3, int var4) {
      this.verdicts.clear();
      this.forgetYoung();
      this.landed = true;
      this.landX = var3;
      this.landZ = var4;
      this.judged = 0;
      this.old = 0;
   }

   public void seen(int var1, int var2, int var3, int var4, double var5, double var7, String var9) {
      if (var1 > 0 && var1 < 1500000000L && !(var7 <= 0.0)) {
         if (this.pending.size() > 4000) {
            this.pending.removeFirst();
         }

         this.pending.add(new j.t(var1, var2, var3, var4, var5, var7, var9));
      }
   }

   public List<j.n> judge(double var1) {
      ArrayList var3 = new ArrayList();
      double var4 = this.counter.rate(var1);
      double var6 = this.counter.ageRate(var1);
      boolean var8 = !Double.isNaN(this.counter.measured()) || this.counter.vouched();
      long var9 = this.freshWindow(var8 ? var4 : Math.min(var4, 200.0), var6);
      Iterator var11 = this.pending.iterator();

      while (var11.hasNext()) {
         j.t var12 = (j.t)var11.next();
         int var13 = var12.chunkX();
         int var14 = var12.chunkZ();
         double var15 = this.book.arrivedAt(var13, var14);
         if (Double.isNaN(var15)) {
            if (var1 - var12.seen > 2.0) {
               var11.remove();
            }
         } else if (!(var1 < Math.max(var15, var12.seen) + 1.5)) {
            long var17 = this.reference(var13, var14);
            if (var17 <= 0L) {
               if (var1 - var12.seen > 15.0) {
                  var11.remove();
               }
            } else {
               var11.remove();
               if (!this.book.nearTrail(var13, var14, 2) && !this.ignored.test(var13, var14)) {
                  long var19 = var17 - var12.id;
                  double var21 = var19 / var6;
                  boolean var23 = var19 >= this.minGap && var21 >= this.minAge;
                  int var24 = this.landed ? Math.max(Math.abs(var13 - this.landX), Math.abs(var14 - this.landZ)) : Integer.MAX_VALUE;
                  this.judged++;
                  long var25 = a.key(var13, var14);
                  int[] var27 = this.verdicts.computeIfAbsent(var25, var0 -> new int[3]);
                  if (var23) {
                     var27[0]++;
                     this.old++;
                     var3.add(this.old(var12, var17, var21, var24, var1, false));
                  } else {
                     int var28 = var12.weight < 2.0 ? 0 : (var19 < var9 ? 1 : 2);
                     if (var28 != 0) {
                        var27[var28]++;
                     }

                     if (this.young.size() >= 600) {
                        this.young.removeFirst();
                     }

                     this.young.addLast(new j.i(var12, this.since(var13, var14), var17, var28, var25, var24));
                  }
               }
            }
         }
      }

      this.recheck(var1, var6, var3);
      return var3;
   }

   private void recheck(double var1, double var3, List<j.n> var5) {
      if (this.counter.stale() != this.staleSeen) {
         this.forgetYoung();
      } else {
         long var6 = this.counter.newest();
         double var8 = this.counter.newestTime();
         if (!this.young.isEmpty() && var6 > this.rechecked && !Double.isNaN(var8)) {
            this.rechecked = var6;
            double var10 = Math.max(this.minAge, 120.0);
            Iterator var12 = this.young.iterator();

            while (var12.hasNext()) {
               j.i var13 = (j.i)var12.next();
               if (var1 - var13.since() > 45.0) {
                  var12.remove();
               } else {
                  long var14 = Math.max(var13.reference(), var6 - (long)(var3 * Math.max(0.0, var8 - var13.since())));
                  long var16 = var14 - var13.mob().id();
                  if (var16 >= this.minGap && !(var16 / var3 < var10)) {
                     var12.remove();
                     int[] var18 = this.verdicts.get(var13.chunk());
                     if (var18 != null) {
                        var18[0]++;
                        if (var13.slot() != 0) {
                           var18[var13.slot()]--;
                        }
                     }

                     this.old++;
                     var5.add(this.old(var13.mob(), var14, var16 / var3, var13.fromLanding(), var1, true));
                  }
               }
            }
         }
      }
   }

   private j.n old(j.t var1, long var2, double var4, int var6, double var7, boolean var9) {
      double var10 = Math.min(2.0, 1.0 + Math.log10(var4 / this.minAge));
      m var12 = new m(m.l.OLD, var1.x, var1.y, var1.z, this.loadRadius, var1.weight * var10, var7, var1.name + " · " + B0.m399(var4));
      return new j.n(var12, var1.id, var2, var4, var6, var9);
   }

   private double since(int var1, int var2) {
      double var3 = Double.NaN;

      for (int var5 = -2; var5 <= 2; var5++) {
         for (int var6 = -2; var6 <= 2; var6++) {
            double var7 = this.book.arrivedAt(var1 + var6, var2 + var5);
            if (!Double.isNaN(var7) && !(var7 >= var3)) {
               var3 = var7;
            }
         }
      }

      return var3 + 1.5;
   }

   private long reference(int var1, int var2) {
      long var3 = Long.MAX_VALUE;

      for (int var5 = -2; var5 <= 2; var5++) {
         for (int var6 = -2; var6 <= 2; var6++) {
            double var7 = this.book.arrivedAt(var1 + var6, var2 + var5);
            if (!Double.isNaN(var7)) {
               long var9 = this.counter.newestAt(var7 + 1.5);
               double[] var11 = this.counter.first();
               if (var9 <= 0L && var11 != null && !this.counter.leapt() && var11[0] <= var7 + 1.5 + 8.0) {
                  var9 = (long)var11[1];
               }

               if (var9 > 0L) {
                  var3 = Math.min(var3, var9);
               }
            }
         }
      }

      return var3 == Long.MAX_VALUE ? -1L : var3;
   }

   long freshWindow(double var1, double var3) {
      double var5 = Math.max((double)this.minGap, this.minAge * var3);
      return (long)Math.min(var5 / 2.0, 5.0 * var1);
   }

   public List<f.n> fresh() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : this.verdicts.entrySet()) {
         int[] var4 = (int[])var3.getValue();
         if (var4[0] == 0 && var4[2] == 0 && var4[1] >= 2) {
            var1.add(new f.n(a.keyX((Long)var3.getKey()), a.keyZ((Long)var3.getKey()), this.freshRadius, 0.0, this.round));
         }
      }

      return var1;
   }

   public int youngChunks() {
      int var1 = 0;

      for (int[] var3 : this.verdicts.values()) {
         if (var3[0] == 0 && var3[2] > 0) {
            var1++;
         }
      }

      return var1;
   }

   public int judged() {
      return this.judged;
   }

   public int oldCount() {
      return this.old;
   }

   public int waiting() {
      return this.pending.size();
   }

   public int young() {
      return this.young.size();
   }

   private record i(j.t mob, double since, long reference, int slot, long chunk, int fromLanding) {
   }

   public record n(m evidence, int id, long reference, double age, int fromLanding, boolean late) {
   }

   record t(int id, int x, int y, int z, double seen, double weight, String name) {
      int chunkX() {
         return this.x >> 4;
      }

      int chunkZ() {
         return this.z >> 4;
      }
   }

   @FunctionalInterface
   public interface x {
      boolean at(int var1, int var2);
   }
}
