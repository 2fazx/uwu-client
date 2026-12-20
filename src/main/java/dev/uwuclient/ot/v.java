package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class v {
   public static final long MAX_ID = 1500000000L;
   public static final double DONUT_RATE = 4700.0;
   static final double MIN_RATE = 20.0;
   static final double MAX_RATE = 80000.0;
   static final int SUPPORT = 2;
   static final double SUPPORT_SECONDS = 30.0;
   static final double HISTORY = 240.0;
   public static final double MEASURE_SECONDS = 20.0;
   static final long MIN_CLIMB = 4000L;
   static final double JUMP_SECONDS = 600.0;
   static final long STALE_MIN = 500000L;
   static final double STALE_SECONDS = 120.0;
   public static final double CAUTIOUS_RATE = 20000.0;
   public static final double REMEMBERED_MARGIN = 1.5;
   static final double MARK_HOURS = 8.0;
   static final double MARK_FACTOR = 2.5;
   public static final int MARKS = 3;
   private final TreeMap<Long, Boolean> recent = new TreeMap<>();
   private final ArrayList<double[]> steps = new ArrayList<>();
   private final ArrayList<double[]> timely = new ArrayList<>();
   private long newest = -1L;
   private double prior = 4700.0;
   private double cautious = 20000.0;
   private int jumps;
   private int stale;
   private boolean vouched;
   private int version;
   private int measuredAt = -1;
   private double measuredCache = Double.NaN;
   private boolean leapt;

   public void reset(double var1) {
      this.recent.clear();
      this.steps.clear();
      this.timely.clear();
      this.version++;
      this.newest = -1L;
      this.prior = var1;
      this.cautious = 20000.0;
      this.vouched = false;
      this.jumps = 0;
      this.stale = 0;
      this.leapt = false;
   }

   public void cautious(double var1) {
      this.cautious = Math.max(20000.0, var1);
   }

   public void vouch(double var1) {
      this.prior = var1;
      this.cautious = var1 * 1.5;
      this.vouched = true;
   }

   public boolean vouched() {
      return this.vouched;
   }

   private void unvouch() {
      if (this.vouched) {
         this.vouched = false;
         this.cautious = Math.max(this.cautious, 20000.0);
      }
   }

   public static double vouched(List<v.u> var0, long var1, long var3) {
      if (var1 <= 0L) {
         return Double.NaN;
      } else {
         for (v.u var6 : var0) {
            if (plausible(var6.rate()) && var6.counter() > 0L && var1 >= var6.counter()) {
               double var7 = (var3 - var6.at()) / 1000.0;
               if (!(var7 < 0.0) && !(var7 > 28800.0)) {
                  double var9 = var1 - var6.counter();
                  if (var7 < 60.0) {
                     if (var9 <= var6.rate() * 2.5 * Math.max(var7, 1.0) + 20000.0) {
                        return var6.rate();
                     }
                  } else {
                     double var11 = var9 / var7;
                     if (var11 >= var6.rate() / 2.5 && var11 <= var6.rate() * 2.5) {
                        return Math.max(var11, var6.rate());
                     }
                  }
               }
            }
         }

         return Double.NaN;
      }
   }

   public static List<v.u> remember(List<v.u> var0, v.u var1) {
      ArrayList var2 = new ArrayList();
      var2.add(var1);

      for (v.u var4 : var0) {
         if (var2.size() >= 3) {
            break;
         }

         boolean var5 = !Double.isNaN(vouched(List.of(var4), var1.counter(), var1.at()));
         boolean var6 = (var1.at() - var4.at()) / 1000.0 > 28800.0;
         if (!var5 && !var6 && plausible(var4.rate())) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public static boolean plausible(double var0) {
      return var0 >= 20.0 && var0 < 80000.0;
   }

   public void prior(double var1) {
      this.prior = var1;
   }

   public void offer(long var1, double var3) {
      this.offer(var1, var3, true);
   }

   public void offer(long var1, double var3, boolean var5) {
      if (var1 > 0L && var1 < 1500000000L) {
         this.recent.put(var1, var5);

         while (this.recent.size() > 600) {
            this.recent.pollFirstEntry();
         }

         long var6 = (long)(this.rate(var3) * 30.0) + 20000L;
         int var8 = 0;

         for (Iterator var9 = this.recent.descendingKeySet().iterator(); var9.hasNext() && var8 < 24; var8++) {
            long var10 = (Long)var9.next();
            if (var10 <= this.newest) {
               break;
            }

            int var12 = this.recent.subMap(var10 - var6, true, var10 + var6, true).size() - 1;
            if (var12 >= 2) {
               this.step(var10, var3, Boolean.TRUE.equals(this.recent.get(var10)));
               break;
            }
         }

         this.forgetHistory(var3);
      }
   }

   public void fresh(long var1, double var3) {
      if (var1 > 0L && var1 < 1500000000L) {
         if (this.newest > 0L && var1 < this.newest - Math.max(500000L, (long)(this.rate(var3) * 120.0))) {
            this.recent.clear();
            this.steps.clear();
            this.timely.clear();
            this.version++;
            this.newest = -1L;
            this.stale++;
            this.leapt = true;
            this.unvouch();
         }

         this.recent.put(var1, true);

         while (this.recent.size() > 600) {
            this.recent.pollFirstEntry();
         }

         if (var1 > this.newest) {
            this.step(var1, var3, true);
         }

         this.forgetHistory(var3);
      }
   }

   private void step(long var1, double var3, boolean var5) {
      if (this.leaps(var1, var3)) {
         this.steps.clear();
         this.timely.clear();
         this.jumps++;
         this.leapt = true;
         this.unvouch();
      }

      this.newest = var1;
      this.steps.add(new double[]{var3, var1});
      if (var5) {
         this.timely.add(new double[]{var3, var1});
      }

      this.version++;
   }

   private void forgetHistory(double var1) {
      int var3 = 0;

      while (var3 < this.steps.size() - 2 && ((double[])this.steps.get(var3))[0] < var1 - 240.0) {
         var3++;
      }

      if (var3 > 0) {
         this.steps.subList(0, var3).clear();
         this.version++;
      }

      int var4 = 0;

      while (var4 < this.timely.size() - 2 && ((double[])this.timely.get(var4))[0] < var1 - 240.0) {
         var4++;
      }

      if (var4 > 0) {
         this.timely.subList(0, var4).clear();
         this.version++;
      }
   }

   private boolean leaps(long var1, double var3) {
      if (this.newest > 0L && !this.steps.isEmpty()) {
         double var5 = this.rate(var3);
         double var7 = var5 * Math.max(var3 - this.steps.getLast()[0], 1.0);
         return var1 - this.newest > Math.max(5.0 * var7, 600.0 * var5);
      } else {
         return false;
      }
   }

   public int jumps() {
      return this.jumps;
   }

   public int stale() {
      return this.stale;
   }

   public boolean leapt() {
      return this.leapt;
   }

   public double[] first() {
      return this.steps.isEmpty() ? null : (double[])this.steps.getFirst().clone();
   }

   public long newest() {
      return this.newest;
   }

   public double newestTime() {
      return this.steps.isEmpty() ? Double.NaN : this.steps.getLast()[0];
   }

   public long newestAt(double var1) {
      int var3 = 0;
      int var4 = this.steps.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (this.steps.get(var6)[0] <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5 < 0 ? -1L : (long)this.steps.get(var5)[1];
   }

   public double measured() {
      if (this.measuredAt != this.version) {
         this.measuredAt = this.version;
         this.measuredCache = this.measure();
      }

      return this.measuredCache;
   }

   private double measure() {
      if (this.timely.size() < 3) {
         return Double.NaN;
      } else {
         double[] var1 = this.timely.getFirst();
         double[] var2 = this.timely.getLast();
         double var3 = var2[0] - var1[0];
         double var5 = var2[1] - var1[1];
         if (!(var3 < 20.0) && !(var5 < 4000.0)) {
            double var7 = var5 / var3;
            return var7 >= 80000.0 ? Double.NaN : Math.max(var7, 20.0);
         } else {
            return Double.NaN;
         }
      }
   }

   public double measuredSpan() {
      return this.timely.size() < 2 ? 0.0 : this.timely.getLast()[0] - this.timely.getFirst()[0];
   }

   public double rate(double var1) {
      double var3 = this.measured();
      return Double.isNaN(var3) ? this.prior : var3;
   }

   public double ageRate(double var1) {
      double var3 = this.measured();
      return Double.isNaN(var3) ? Math.max(this.prior, this.cautious) : var3;
   }

   public boolean known() {
      return this.newest > 0L;
   }

   int held() {
      return this.recent.size();
   }

   Map<Long, Boolean> recent() {
      return this.recent;
   }

   public record u(double rate, long counter, long at) {
   }
}
