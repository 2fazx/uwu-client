package dev.uwuclient.of;

import java.util.Set;

final class x {
   private x() {
   }

   static boolean retainAction(double var0, double var2) {
      return Double.isFinite(var0) && (!Double.isFinite(var2) || var2 <= var0 + Math.max(1.0, Math.abs(var0) * 0.12));
   }

   static boolean stationary(boolean var0, double var1, double var3, double var5) {
      return var0 && Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5) && var1 * var1 + var5 * var5 <= 4.0E-4 && Math.abs(var3) <= 0.08;
   }

   static boolean safe(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && var0 >= 0.0
         && var2 > 0.0
         && var4 >= 0.0
         && var6 >= 0.0
         && var0 <= var4
         && var2 > var0
         && var2 - var0 >= var6;
   }

   static double score(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && !(var0 < 0.0)
         && !(var2 < 0.0)
         && !(var4 <= 0.0)
         && !(var6 < 0.0)) {
         boolean var8 = var0 >= var4;
         if (var0 < var6 && !var8) {
            return Double.NEGATIVE_INFINITY;
         } else {
            double var9 = var0 - 1.4 * var2 + (var8 ? 100.0 : 0.0);
            return Double.isFinite(var9) ? var9 : Double.NEGATIVE_INFINITY;
         }
      } else {
         return Double.NEGATIVE_INFINITY;
      }
   }

   static final class p {
      private Set<Integer> crystals = Set.of();
      private boolean observed;
      private int lastObservation;
      private int lastPressure;

      void observe(int var1, Set<Integer> var2, boolean var3) {
         Set var4 = Set.copyOf(var2);
         if (!this.observed || var1 < this.lastObservation || var3 || !var4.equals(this.crystals)) {
            this.lastPressure = var1;
         }

         this.crystals = var4;
         this.lastObservation = var1;
         this.observed = true;
      }

      boolean quiet(int var1, int var2) {
         return this.observed && var2 >= 0 && var1 >= this.lastObservation && (long)var1 - this.lastPressure >= var2;
      }

      boolean recent(int var1, int var2) {
         return this.observed && var2 >= 0 && var1 >= this.lastObservation && (long)var1 - this.lastPressure <= var2;
      }

      void reset() {
         this.crystals = Set.of();
         this.observed = false;
         this.lastObservation = 0;
         this.lastPressure = 0;
      }
   }
}
