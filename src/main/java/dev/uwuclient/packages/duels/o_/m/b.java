package dev.uwuclient.packages.duels.o_.m;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;

final class b {
   private static final int[][] DIRECTIONS = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   private static final int RADIUS = 6;
   private static final int VISITS = 220;
   private static final int FINALISTS = 8;

   private b() {
   }

   static b.q cell(class_243 var0) {
      class_2338 var1 = class_2338.method_49637(var0.field_1352, var0.field_1351 + 0.01, var0.field_1350);
      return new b.q(var1.method_10263(), var1.method_10264(), var1.method_10260());
   }

   static b.f find(b.e var0, b.q var1, b.p var2, b.q var3) {
      if (!var0.standable(var1)) {
         return null;
      } else {
         HashMap<b.q, Double> var4 = new HashMap<>();
         HashMap<b.q, b.q> var5 = new HashMap<>();
         PriorityQueue<b.i> var6 = new PriorityQueue<>(Comparator.comparingDouble(b.i::cost));
         var4.put(var1, 0.0);
         var6.add(new b.i(var1, 0.0));
         ArrayList<b.i> var7 = new ArrayList<>();

         while (!var6.isEmpty() && var7.size() < 220) {
            b.i var8 = (b.i)var6.remove();
            if (!(var8.cost > var4.getOrDefault(var8.cell, Double.POSITIVE_INFINITY) + 1.0E-6)) {
               var7.add(var8);

               for (int[] var12 : DIRECTIONS) {
                  for (int var16 : new int[]{0, 1, -1, -2, -3}) {
                     b.q var17 = var8.cell.offset(var12[0], var16, var12[1]);
                     if (Math.abs(var17.x - var1.x) <= 6
                        && Math.abs(var17.z - var1.z) <= 6
                        && Math.abs(var17.y - var1.y) <= 5
                        && var0.standable(var17)
                        && var0.move(var8.cell, var17)) {
                        double var18 = var8.cost + (var12[0] != 0 && var12[1] != 0 ? 1.414 : 1.0) + Math.abs(var16) * 0.5;
                        if (var18 + 1.0E-6 < var4.getOrDefault(var17, Double.POSITIVE_INFINITY)) {
                           var4.put(var17, var18);
                           var5.put(var17, var8.cell);
                           var6.add(new b.i(var17, var18));
                        }
                        break;
                     }
                  }
               }
            }
         }

         ArrayList<double[]> var20 = new ArrayList<>();

         for (int var21 = 0; var21 < var7.size(); var21++) {
            b.i var23 = (b.i)var7.get(var21);
            double var25 = var2.cheap(var23.cell, var23.cost);
            if (Double.isFinite(var25)) {
               var20.add(new double[]{var21, var25});
            }
         }

         var20.sort((var0x, var1x) -> Double.compare(var1x[1], var0x[1]));
         b.q var22 = var1;
         double var24 = Double.NEGATIVE_INFINITY;
         boolean var26 = false;
         boolean var27 = false;

         for (int var28 = 0; var28 < var20.size(); var28++) {
            b.q var30 = ((b.i)var7.get((int)((double[])var20.get(var28))[0])).cell;
            boolean var32 = var30.equals(var3);
            boolean var34 = var30.equals(var1);
            if (var28 < 8 || var32 && !var26 || var34 && !var27) {
               var26 |= var32;
               var27 |= var34;
               double var35 = ((double[])var20.get(var28))[1] - var2.costly(var30) + (var32 ? 0.8 : 0.0) + (var34 ? 0.4 : 0.0);
               if (var35 > var24) {
                  var24 = var35;
                  var22 = var30;
               }
            }
         }

         b.q var29 = null;
         int var31 = 0;

         for (b.q var33 = var22; var33 != null && !var33.equals(var1); var33 = (b.q)var5.get(var33)) {
            var29 = var33;
            if (++var31 > 256) {
               return null;
            }
         }

         return new b.f(var22, var29);
      }
   }

static final class e {
      private final class_310 mc;
      private final double width;
      private final double height;
      private final b.q origin;
      private final class_243 originPosition;
      private final Map<b.q, Boolean> standing = new HashMap<>();

      e(class_310 var1) {
         this.mc = var1;
         this.width = var1.field_1724.method_17681();
         this.height = var1.field_1724.method_17682();
         this.originPosition = var1.field_1724.method_73189();
         this.origin = b.cell(this.originPosition);
      }

      private class_243 point(b.q var1) {
         return var1.equals(this.origin) ? this.originPosition : var1.position();
      }

      class_238 body(class_243 var1) {
         return new class_238(
            var1.field_1352 - this.width / 2.0,
            var1.field_1351 + 0.002,
            var1.field_1350 - this.width / 2.0,
            var1.field_1352 + this.width / 2.0,
            var1.field_1351 + this.height,
            var1.field_1350 + this.width / 2.0
         );
      }

      boolean standable(b.q var1) {
         return var1.equals(this.origin) && this.mc.field_1724.method_24828()
            ? true
            : this.standing.computeIfAbsent(var1, var1x -> this.clear(this.point(var1x), true));
      }

      boolean clear(class_243 var1, boolean var2) {
         class_238 var3 = this.body(var1);

         for (class_2338 var5 : class_2338.method_10097(
            class_2338.method_49637(var3.field_1323, var3.field_1322, var3.field_1321),
            class_2338.method_49637(var3.field_1320, var3.field_1325, var3.field_1324)
         )) {
            if (!dev.uwuclient.packages.duels.o_.m.p.loaded(this.mc, var5) || dev.uwuclient.packages.duels.o_.m.p.hazard(this.mc, var5)) {
               return false;
            }
         }

         if (!this.mc.field_1687.method_8587(this.mc.field_1724, var3)) {
            return false;
         } else if (!var2) {
            return true;
         } else {
            boolean var7 = false;

            for (class_2338 var6 : class_2338.method_10097(
               class_2338.method_49637(var3.field_1323 + 0.001, var1.field_1351 - 0.05, var3.field_1321 + 0.001),
               class_2338.method_49637(var3.field_1320 - 0.001, var1.field_1351 - 0.05, var3.field_1324 - 0.001)
            )) {
               if (!dev.uwuclient.packages.duels.o_.m.p.loaded(this.mc, var6) || dev.uwuclient.packages.duels.o_.m.p.hazard(this.mc, var6)) {
                  return false;
               }

               var7 |= this.mc.field_1687.method_8320(var6).method_26206(this.mc.field_1687, var6, class_2350.field_11036);
            }

            return var7;
         }
      }

      boolean move(b.q var1, b.q var2) {
         return this.sweep(this.point(var1), this.point(var2));
      }

      boolean sweep(class_243 var1, class_243 var2) {
         double var3 = var2.field_1351 - var1.field_1351;
         if (!(var3 > 1.01) && !(var3 < -3.01)) {
            int var5 = Math.max(5, (int)Math.ceil(var1.method_1022(var2) * 8.0));

            for (int var6 = 1; var6 <= var5; var6++) {
               double var7 = (double)var6 / var5;
               class_243 var9;
               if (var3 > 0.4) {
                  double var10 = Math.clamp((var7 - 0.4) / 0.6, 0.0, 1.0);
                  var9 = new class_243(
                     var1.field_1352 + (var2.field_1352 - var1.field_1352) * var10,
                     var1.field_1351 + (var7 < 0.4 ? var7 / 0.4 * 1.2 : 1.2 - (var7 - 0.4) / 0.6 * (1.2 - var3)),
                     var1.field_1350 + (var2.field_1350 - var1.field_1350) * var10
                  );
               } else if (var3 < -0.4) {
                  var9 = new class_243(
                     var1.field_1352 + (var2.field_1352 - var1.field_1352) * var7,
                     var7 < 0.8 ? var1.field_1351 : var1.field_1351 + var3 * ((var7 - 0.8) / 0.2),
                     var1.field_1350 + (var2.field_1350 - var1.field_1350) * var7
                  );
               } else {
                  var9 = var1.method_35590(var2, var7);
               }

               if (!this.clear(var9, Math.abs(var3) < 0.4)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }

}

   record f(b.q goal, b.q next) {
}

   private record i(b.q cell, double cost) {
}

   interface p {
      double cheap(b.q var1, double var2);

      double costly(b.q var1);

}

   record q(int x, int y, int z) {
      b.q offset(int var1, int var2, int var3) {
         return new b.q(this.x + var1, this.y + var2, this.z + var3);
      }

      class_243 position() {
         return new class_243(this.x + 0.5, this.y, this.z + 0.5);
      }

      class_2338 pos() {
         return new class_2338(this.x, this.y, this.z);
      }

}
}
