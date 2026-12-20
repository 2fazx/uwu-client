package dev.uwuclient.ot;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class t {
   static final double CHUNK_SETTLE = 3.0;
   static final double ENTITY_SETTLE = 2.0;
   static final double MY_HISTORY = 4.0;
   static final double AGAIN = 3.0;
   static final int BLOCK_REACH = 1;
   static final int REVEAL = 8;
   static final double STILL = 2.0;
   static final double STILL_DRIFT = 0.25;
   static final double BURST = 0.35;
   static final int BURST_PIECES = 3;
   static final int SAMPLES = 24;
   public int simDistance = 5;
   public int hiddenBelow = Integer.MIN_VALUE;
   private final a book;
   private final ArrayDeque<double[]> mine = new ArrayDeque<>();
   private final Map<Integer, Double> lastByEntity = new HashMap<>();
   private final Map<Long, Double> lastByChunk = new HashMap<>();
   private int events;
   private int masked;
   private int bursts;
   private double stillX = Double.NaN;
   private double stillZ = Double.NaN;
   private double movedAt;
   private final ArrayDeque<m> held = new ArrayDeque<>();
   private final List<t.f> samples = new ArrayList<>();

   public t(a var1) {
      this.book = var1;
   }

   public static boolean ticks(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 || var1 || var2 && var3;
   }

   public static boolean reveal(int var0, int var1) {
      return var0 >= 8 || var1 >= 8;
   }

   public void visit() {
      this.lastByEntity.clear();
      this.lastByChunk.clear();
      this.held.clear();
      this.samples.clear();
      this.events = 0;
      this.masked = 0;
      this.bursts = 0;
   }

   public void forgetMobs() {
      this.lastByEntity.clear();
   }

   public void feet(double var1, double var3, double var5) {
      if (Double.isNaN(this.stillX) || Math.hypot(var3 - this.stillX, var5 - this.stillZ) > 0.25) {
         this.stillX = var3;
         this.stillZ = var5;
         this.movedAt = var1;
      }
   }

   public double stillFor(double var1) {
      return Double.isNaN(this.stillX) ? 0.0 : Math.max(0.0, var1 - this.movedAt);
   }

   public boolean still(double var1) {
      return !Double.isNaN(this.stillX) && var1 - this.movedAt >= 2.0;
   }

   public boolean moving(double var1) {
      return !Double.isNaN(this.stillX) && var1 - this.movedAt < 2.0;
   }

   public void me(double var1, int var3, int var4) {
      double[] var5 = this.mine.peekLast();
      if (var5 != null && var5[1] == var3 && var5[2] == var4) {
         var5[0] = var1;
      } else {
         this.mine.addLast(new double[]{var1, var3, var4});
      }

      while (this.mine.size() > 1 && ((double[])this.mine.peekFirst())[0] < var1 - 4.0) {
         this.mine.pollFirst();
      }
   }

   public boolean inRing(int var1, int var2, double var3) {
      return this.inRing(var1, var2, var3, this.simDistance + 1);
   }

   private boolean inRing(int var1, int var2, double var3, int var5) {
      double var6 = this.book.arrivedAt(var1, var2);
      return !Double.isNaN(var6) && var3 - var6 >= 3.0 && this.beyond(var1, var2, var5);
   }

   boolean beyond(int var1, int var2, int var3) {
      if (this.mine.isEmpty()) {
         return false;
      } else {
         for (double[] var5 : this.mine) {
            if (Math.max(Math.abs(var1 - (int)var5[1]), Math.abs(var2 - (int)var5[2])) <= var3) {
               return false;
            }
         }

         return true;
      }
   }

   public m entity(p var1, int var2, int var3, int var4, int var5, double var6, double var8) {
      if (!(var8 - var6 < 2.0) && this.inRing(var3 >> 4, var5 >> 4, var8)) {
         Double var10 = this.lastByEntity.get(var2);
         if (var10 != null && var8 - var10 < 3.0) {
            return null;
         } else {
            this.lastByEntity.put(var2, var8);
            if (this.lastByEntity.size() > 4096) {
               this.lastByEntity.clear();
            }

            return this.evidence(var1, var3, var4, var5, this.simDistance + 1, var8);
         }
      } else {
         return null;
      }
   }

   public m at(p var1, int var2, int var3, int var4, double var5) {
      return this.at(var1, var2, var3, var4, var5, var1.what);
   }

   public m at(p var1, int var2, int var3, int var4, double var5, String var7) {
      return this.at(var1, var2, var3, var4, var5, () -> var7);
   }

   public m at(p var1, int var2, int var3, int var4, double var5, Supplier<String> var7) {
      if (var1 == p.BLOCK && var3 < this.hiddenBelow) {
         this.masked++;
         return null;
      } else if (var1 == p.SPAWN && !this.still(var5)) {
         return null;
      } else {
         int var8 = var2 >> 4;
         int var9 = var4 >> 4;
         int var10 = this.simDistance + 1 + 1;
         if (!this.inRing(var8, var9, var5, var10)) {
            return null;
         } else {
            long var11 = a.key(var8, var9) * 31L + var1.ordinal();
            Double var13 = this.lastByChunk.get(var11);
            if (var13 != null && var5 - var13 < 3.0) {
               return null;
            } else {
               this.lastByChunk.put(var11, var5);
               if (this.lastByChunk.size() > 4096) {
                  this.lastByChunk.clear();
               }

               if (var1 == p.BLOCK && this.moving(var5)) {
                  this.held.addLast(this.evidence(var1, var2, var3, var4, var10, var5, (String)var7.get() + " · while you moved", var1.weight));
                  return null;
               } else {
                  return this.evidence(var1, var2, var3, var4, var10, var5, (String)var7.get(), var1.weight);
               }
            }
         }
      }
   }

   public List<m> flush(double var1) {
      ArrayList var3 = new ArrayList();

      while (!this.held.isEmpty() && var1 - this.held.peekFirst().time() >= 0.35) {
         ArrayList<m> var4 = new ArrayList();
         var4.add(this.held.pollFirst());
         double var5 = ((m)var4.getFirst()).time();

         while (!this.held.isEmpty() && this.held.peekFirst().time() - var5 < 0.35) {
            var4.add(this.held.pollFirst());
         }

         if (var4.size() >= 3) {
            this.bursts++;
         }

         for (m var8 : var4) {
            var3.add(
               var4.size() < 2
                  ? var8
                  : new m(var8.kind(), var8.x(), var8.y(), var8.z(), var8.radius(), var8.weight(), var8.time(), var8.note() + " · " + var4.size() + " at once")
            );
         }
      }

      return var3;
   }

   public void revealed() {
      this.masked++;
   }

   public void revealed(int var1, int var2, int var3, double var4, Supplier<String> var6) {
      this.masked++;
      if (this.samples.size() < 24 && this.inRing(var1 >> 4, var3 >> 4, var4, this.simDistance + 1 + 1)) {
         this.samples.add(new t.f(var4, (String)var6.get()));
      }
   }

   public List<t.f> samples() {
      return this.samples;
   }

   private m evidence(p var1, int var2, int var3, int var4, int var5, double var6) {
      return this.evidence(var1, var2, var3, var4, var5, var6, var1.what, var1.weight);
   }

   private m evidence(p var1, int var2, int var3, int var4, int var5, double var6, String var8, double var9) {
      this.events++;
      return new m(m.l.TICK, var2, var3, var4, var5, var9, var6, var8);
   }

   public int bursts() {
      return this.bursts;
   }

   public int events() {
      return this.events;
   }

   public int masked() {
      return this.masked;
   }

   public record f(double time, String note) {
   }
}