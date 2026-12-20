package dev.uwuclient.packages.duels.eg;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.Predicate;

public final class k {
   private static final int[][] DIRECTIONS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

   private k() {
   }

   static double spacing(double var0) {
      return 2.6 - 0.5 * Math.clamp(var0, 0.0, 1.0);
   }

   static boolean corner(k.v var0, k.g var1) {
      return (!var0.standable(var1.offset(1, 0, 0)) || !var0.standable(var1.offset(-1, 0, 0)))
         && (!var0.standable(var1.offset(0, 0, 1)) || !var0.standable(var1.offset(0, 0, -1)));
   }

   static boolean corridor(k.v var0, k.g var1) {
      boolean var2 = var0.standable(var1.offset(1, 0, 0));
      boolean var3 = var0.standable(var1.offset(-1, 0, 0));
      boolean var4 = var0.standable(var1.offset(0, 0, -1));
      boolean var5 = var0.standable(var1.offset(0, 0, 1));
      return var2 && var3 && !var4 && !var5 || var4 && var5 && !var2 && !var3;
   }

   static k.g lookAhead(k.u var0, k.g var1, Predicate<k.g> var2) {
      k.g var3 = null;

      for (k.g var5 : var0.route()) {
         if (var5.y != var1.y) {
            return var3 == null && var5.equals(var0.next()) && var2.test(var5) ? var5 : var3;
         }

         if (!var5.equals(var1)) {
            if (distance(var5, var1.x + 0.5, var1.z + 0.5) > 4.5 || !var2.test(var5)) {
               break;
            }

            var3 = var5;
         }
      }

      return var3;
   }

   public static int exits(k.v var0, k.g var1) {
      int var2 = 0;

      for (int[] var6 : DIRECTIONS) {
         if (var0.standable(var1.offset(var6[0], 0, var6[1]))) {
            var2++;
         }
      }

      return var2;
   }

   public static k.u find(k.v var0, k.g var1, double var2, double var4, boolean var6, boolean var7, double var8) {
      if (Double.isFinite(var2) && Double.isFinite(var4) && var0.standable(var1)) {
         double var10 = spacing(var8);
         int var12 = exits(var0, var1);
         boolean var13 = var7 || var12 <= 3 && corner(var0, var1);
         boolean var14 = corridor(var0, var1);
         double var15 = var14 ? 0.0 : 0.7 - 0.3 * Math.clamp(var8, 0.0, 1.0);
         double var17 = distance(var1, var2, var4);
         HashMap<k.g, Double> var19 = new HashMap<>();
         HashMap var20 = new HashMap();
         PriorityQueue<k.t> var21 = new PriorityQueue<>(Comparator.comparingDouble(k.t::cost));
         var19.put(var1, 0.0);
         var21.add(new k.t(var1, 0.0));
         k.g var22 = var1;
         double var23 = 0.0;
         int var25 = 0;

         while (!var21.isEmpty() && var25 < 256) {
            k.t var26 = (k.t)var21.remove();
            if (!(var26.cost > var19.getOrDefault(var26.cell, Double.POSITIVE_INFINITY) + 1.0E-6)) {
               var25++;
               int var27 = exits(var0, var26.cell);
               double var28 = distance(var26.cell, var2, var4);
               if (var13 && !var26.cell.equals(var1) && var27 >= 6 && var28 >= 1.1) {
                  var22 = var26.cell;
                  break;
               }

               double var30;
               if (var13) {
                  var30 = (var27 - var12) * 2.4 + Math.min(4.0, distance(var26.cell, var1.x + 0.5, var1.z + 0.5)) * 0.4 - var26.cost * 0.12;
               } else if (var6) {
                  var30 = Math.min(6.0, var28 - var17) * 1.6 + (var27 - var12) * 0.8 - var26.cost * 0.18;
               } else {
                  var30 = (Math.abs(var17 - var10) - Math.abs(var28 - var10)) * 2.0
                     + (var27 - var12) * var15
                     + var0.pressure(var26.cell, var2, var4) * 0.8
                     - var26.cost * 0.12;
               }

               if (var27 <= 2 && (!var14 || !corridor(var0, var26.cell))) {
                  var30 -= 5.0;
               }

               if (var28 < 1.1) {
                  var30 -= 10.0;
               }

               if (var30 > var23 + 0.05) {
                  var23 = var30;
                  var22 = var26.cell;
               }

               for (int[] var35 : DIRECTIONS) {
                  for (int var39 : new int[]{0, 1, -1}) {
                     k.g var40 = var26.cell.offset(var35[0], var39, var35[1]);
                     if (Math.abs(var40.x - var1.x) <= 7
                        && Math.abs(var40.z - var1.z) <= 7
                        && Math.abs(var40.y - var1.y) <= 2
                        && var0.standable(var40)
                        && var0.move(var26.cell, var40)) {
                        double var41 = var26.cost + (var35[0] != 0 && var35[1] != 0 ? 1.414 : 1.0) + Math.abs(var39) * 0.45;
                        if (var41 + 1.0E-6 < var19.getOrDefault(var40, Double.POSITIVE_INFINITY)) {
                           var19.put(var40, var41);
                           var20.put(var40, var26.cell);
                           var21.add(new k.t(var40, var41));
                        }
                        break;
                     }
                  }
               }
            }
         }

         ArrayList var43 = new ArrayList();

         for (k.g var44 = var22; !var44.equals(var1); var44 = (k.g)var20.get(var44)) {
            if (var44 == null || var43.size() > 256) {
               return new k.u(List.of(), var13, var12, var25);
            }

            var43.addFirst(var44);
         }

         return new k.u(List.copyOf(var43), var13, var12, var25);
      } else {
         return new k.u(List.of(), false, 0, 0);
      }
   }

   private static double distance(k.g var0, double var1, double var3) {
      return Math.hypot(var0.x + 0.5 - var1, var0.z + 0.5 - var3);
   }

public record g(int x, int y, int z) {
      public k.g offset(int var1, int var2, int var3) {
         return new k.g(this.x + var1, this.y + var2, this.z + var3);
      }

}

   private record t(k.g cell, double cost) {
}

   public record u(List<k.g> route, boolean escaping, int exits, int visited) {
      public k.g next() {
         return this.route.isEmpty() ? null : this.route.getFirst();
      }

}

   public interface v {
      boolean standable(k.g var1);

      boolean move(k.g var1, k.g var2);

      default double pressure(k.g var1, double var2, double var4) {
         return 0.0;
      }

}
}
