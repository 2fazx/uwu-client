package dev.uwuclient.qe;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class d {
   private final Set<d.e> marked = new HashSet<>();
   private final Set<d.e> pending = new HashSet<>();
   private final Set<d.e> retired = new HashSet<>();
   private Set<d.e> shrinking = Set.of();
   private d.v snapshot;
   private static final int SIDE = 6;

   d.v snapshot() {
      if (this.snapshot == null) {
         Set var1 = Set.copyOf(this.marked);
         this.snapshot = (var1x, var2) -> var1.contains(new d.e(var1x, var2));
      }

      return this.snapshot;
   }

   void clear() {
      this.marked.clear();
      this.pending.clear();
      this.retired.clear();
      this.shrinking = Set.of();
      this.snapshot = null;
   }

   void collect(List<dev.uwuclient.k.y.q> var1, boolean var2, int var3, int var4, int var5, d7.r var6) {
      for (dev.uwuclient.k.y.q var8 : var1) {
         if (!var8.minedOnly() && (!var2 || var8.strong())) {
            for (dev.uwuclient.q.s.t var10 : var8.rects()) {
               for (int var11 = Math.max(var4 - var5, var10.minZ()); var11 <= Math.min(var4 + var5, var10.maxZ()); var11++) {
                  for (int var12 = Math.max(var3 - var5, var10.minX()); var12 <= Math.min(var3 + var5, var10.maxX()); var12++) {
                     d.e var13 = new d.e(var12, var11);
                     if (var6.at(var12, var11) && !this.retired.contains(var13) && this.marked.add(var13)) {
                        this.pending.add(var13);
                        this.snapshot = null;
                     }
                  }
               }
            }
         }
      }
   }

   boolean accepts(double var1, double var3, double var5) {
      return this.snapshot().accepts(var1, var3, var5);
   }

   boolean narrow(d7.o var1, List<dev.uwuclient.k.y.q> var2, boolean var3, d7.r var4) {
      d var5 = new d();
      var5.collect(var2, var3, var1.minX() >> 4, var1.minZ() >> 4, 6, var4);
      HashSet<d.e> var6 = new HashSet<>();
      boolean var7 = false;

      for (d.e var9 : this.marked) {
         if (var1.contains(var9.x * 16 + 8, var9.z * 16 + 8) && var4.at(var9.x, var9.z)) {
            if (var5.marked.contains(var9)) {
               var7 = true;
            } else {
               var6.add(var9);
            }
         }
      }

      if (var7 && !var6.isEmpty() && this.shrinking.equals(var6)) {
         this.retired.addAll(var6);
         this.marked.removeAll(var6);
         this.pending.removeAll(var6);
         this.snapshot = null;
         this.shrinking = Set.of();
         return true;
      } else {
         this.shrinking = (Set<d.e>)(var7 ? var6 : Set.of());
         return false;
      }
   }

   d7.o next(double var1, double var3, d7.r var5) {
      this.pending.removeIf(var1x -> var5.at(var1x.x, var1x.z));
      d.e var6 = null;
      double var7 = Double.POSITIVE_INFINITY;

      for (d.e var10 : this.pending) {
         double var11 = var10.x * 16 + 8 - var1;
         double var13 = var10.z * 16 + 8 - var3;
         double var15 = var11 * var11 + var13 * var13;
         if (var15 < var7) {
            var6 = var10;
            var7 = var15;
         }
      }

      if (var6 == null) {
         return null;
      } else {
         int var17 = var6.x;
         int var18 = var17;
         int var19 = var6.z;
         int var12 = var19;

         while (var18 - var17 + 1 < 6) {
            if (this.pending.contains(new d.e(var17 - 1, var19))) {
               var17--;
            } else {
               if (!this.pending.contains(new d.e(var18 + 1, var19))) {
                  break;
               }

               var18++;
            }
         }

         while (var12 - var19 + 1 < 6) {
            if (this.row(var17, var18, var19 - 1)) {
               var19--;
            } else {
               if (!this.row(var17, var18, var12 + 1)) {
                  break;
               }

               var12++;
            }
         }

         return new d7.o(var17 * 16, var19 * 16, var18 * 16 + 15, var12 * 16 + 15);
      }
   }

   private boolean row(int var1, int var2, int var3) {
      for (int var4 = var1; var4 <= var2; var4++) {
         if (!this.pending.contains(new d.e(var4, var3))) {
            return false;
         }
      }

      return true;
   }

   void retire(d7.o var1) {
      this.shrinking = Set.of();
      this.pending.removeIf(var1x -> var1.contains(var1x.x * 16 + 8, var1x.z * 16 + 8));
   }

   private record e(int x, int z) {
   }

   interface v {
      boolean includes(int var1, int var2);

      default boolean accepts(double var1, double var3, double var5) {
         return var3 < 0.0 && this.includes((int)Math.floor(var1) >> 4, (int)Math.floor(var5) >> 4);
      }
   }
}
