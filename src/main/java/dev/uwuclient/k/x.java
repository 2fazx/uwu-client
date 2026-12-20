package dev.uwuclient.k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

final class x {
   static final int KELP = 0;
   static final int CAVE_VINES = 1;
   static final int VINES = 2;
   static final int BAMBOO = 3;
   static final int COCOA = 4;
   static final int KINDS = 5;
   static final int ALL_KINDS = 31;
   static final double[] WORTH = new double[]{1.0, 0.35, 0.2, 0.35, 0.35};
   static final double OPEN = 12.0;
   static final double WILD = 2.0;
   static final double VOICES = 3.0;
   static final double OBJECTION = 3.0;
   static final double PLATEAU = 0.85;
   static final double COVERAGE = 0.7;
   static final double NEAR_MOST = 0.9;
   private static final int MAX_SPOTS = 24;
   private static final int MAX_SIDE = 256;

   private x() {
   }

   static List<x.f> spots(Map<Long, x.p> var0, int var1, int var2, int var3, double var4, int var6) {
      Object var7 = new ArrayList();
      int var8 = Integer.MAX_VALUE;
      int var9 = Integer.MAX_VALUE;
      int var10 = Integer.MIN_VALUE;
      int var11 = Integer.MIN_VALUE;
      boolean var12 = false;

      for (Entry var14 : var0.entrySet()) {
         int var15 = y.keyX((Long)var14.getKey());
         int var16 = y.keyZ((Long)var14.getKey());
         var8 = Math.min(var8, var15);
         var9 = Math.min(var9, var16);
         var10 = Math.max(var10, var15);
         var11 = Math.max(var11, var16);
         var12 |= ((x.p)var14.getValue()).any();
      }

      if (var12 && var10 - var8 < 256 && var11 - var9 < 256) {
         int var28 = var10 - var8 + 1;
         int var29 = var11 - var9 + 1;
         boolean[] var30 = new boolean[var28 * var29];
         double[][] var31 = new double[5][];

         for (int var17 = 0; var17 < 5; var17++) {
            if ((var6 & 1 << var17) != 0) {
               var31[var17] = new double[var28 * var29];
            }
         }

         for (Entry var18 : var0.entrySet()) {
            int var19 = (y.keyZ((Long)var18.getKey()) - var9) * var28 + y.keyX((Long)var18.getKey()) - var8;
            var30[var19] = true;

            for (int var20 = 0; var20 < 5; var20++) {
               if (var31[var20] != null) {
                  double var21 = var4 / (3.0 * WORTH[var20]);
                  var31[var20][var19] = Math.max(-3.0 * var21, Math.min(var21, ((x.p)var18.getValue()).value(var20)));
               }
            }
         }

         double[] var33 = new double[var28 * var29];

         for (int var34 = 0; var34 < var33.length; var34++) {
            var33[var34] = var30[var34] ? 1.0 : 0.0;
         }

         double[] var35 = sums(var33, var28, var29);
         ArrayList<List<x.f>> var36 = new ArrayList<>();
         double var37 = 0.0;

         for (int var22 = var3; var22 >= var2; var22--) {
            double[][] var23 = new double[5][];

            for (int var24 = 0; var24 < 5; var24++) {
               var23[var24] = var31[var24] == null ? null : (double[])var31[var24].clone();
            }

            ArrayList<x.f> var40 = new ArrayList<>();
            double var25 = 0.0;

            x.f var27;
            while (var40.size() < 24 && (var27 = best(var23, var30, var35, var28, var29, var8, var9, var22, var4)) != null) {
               var40.add(var27);
               var25 += var27.score();
            }

            var36.add(var40);
            var37 = Math.max(var37, var25);
         }

         int var38 = Integer.MAX_VALUE;

         for (List<x.f> var41 : var36) {
            if (!var41.isEmpty() && var41.stream().mapToDouble(x.f::score).sum() >= 0.9 * var37) {
               int var42 = var41.size() + Math.abs(((x.f)var41.getFirst()).radius() - var1);
               if (var42 < var38) {
                  var38 = var42;
                  var7 = var41;
               }
            }
         }

         return (List<x.f>)var7;
      } else {
         return (List<x.f>)var7;
      }
   }

   private static x.f best(double[][] var0, boolean[] var1, double[] var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      double[] var10 = new double[var3 * var4];

      for (int var11 = 0; var11 < 5; var11++) {
         if (var0[var11] != null) {
            double[] var12 = sums(var0[var11], var3, var4);

            for (int var13 = 0; var13 < var4; var13++) {
               for (int var14 = 0; var14 < var3; var14++) {
                  double var15 = within(var12, var3, var4, var14, var13, var7);
                  if (var15 > 0.0) {
                     var10[var13 * var3 + var14] = var10[var13 * var3 + var14] + WORTH[var11] * var15;
                  }
               }
            }
         }
      }

      double var41 = 0.7 * (2 * var7 + 1) * (2 * var7 + 1);
      int var42 = -1;

      for (int var43 = 0; var43 < var10.length; var43++) {
         if (!var1[var43] || within(var2, var3, var4, var43 % var3, var43 / var3, var7) < var41) {
            var10[var43] = 0.0;
         } else if (var10[var43] >= var8 && (var42 < 0 || var10[var43] > var10[var42])) {
            var42 = var43;
         }
      }

      if (var42 < 0) {
         return null;
      } else {
         double var44 = Math.max(var8, 0.85 * var10[var42]);
         boolean[] var16 = new boolean[var10.length];
         int[] var17 = new int[var10.length];
         int var18 = 0;
         int var19 = 0;
         long var20 = 0L;
         long var22 = 0L;
         var17[var18++] = var42;
         var16[var42] = true;
         ArrayList<Integer> var24 = new ArrayList<>();

         while (var18 > 0) {
            int var25 = var17[--var18];
            int var26 = var25 % var3;
            int var27 = var25 / var3;
            var24.add(var25);
            var20 += var26;
            var22 += var27;
            var19++;

            for (int var28 = 0; var28 < 4; var28++) {
               int var29 = var26 + (var28 == 0 ? 1 : (var28 == 1 ? -1 : 0));
               int var30 = var27 + (var28 == 2 ? 1 : (var28 == 3 ? -1 : 0));
               int var31 = var30 * var3 + var29;
               if (var29 >= 0 && var30 >= 0 && var29 < var3 && var30 < var4 && !var16[var31] && var10[var31] >= var44) {
                  var16[var31] = true;
                  var17[var18++] = var31;
               }
            }
         }

         double var46 = (double)var20 / var19;
         double var47 = (double)var22 / var19;
         int var48 = var42;
         double var49 = Double.MAX_VALUE;
         HashSet var32 = new HashSet();
         boolean[] var33 = new boolean[var10.length];

         for (int var35 : var24) {
            int var36 = var35 % var3;
            int var37 = var35 / var3;
            var32.add(y.key(var5 + var36, var6 + var37));
            double var38 = (var36 - var46) * (var36 - var46) + (var37 - var47) * (var37 - var47);
            if (var38 < var49 - 1.0E-9 || var38 < var49 + 1.0E-9 && var10[var35] > var10[var48]) {
               var49 = Math.min(var49, var38);
               var48 = var35;
            }

            for (int var40 = Math.max(0, var37 - var7); var40 <= Math.min(var4 - 1, var37 + var7); var40++) {
               Arrays.fill(var33, var40 * var3 + Math.max(0, var36 - var7), var40 * var3 + Math.min(var3 - 1, var36 + var7) + 1, true);
            }
         }

         ArrayList var50 = new ArrayList();

         for (int var51 = 0; var51 < var33.length; var51++) {
            if (var33[var51]) {
               boolean var52 = false;

               for (double[] var55 : var0) {
                  if (var55 != null && var55[var51] > 0.0) {
                     var55[var51] = 0.0;
                     var52 = true;
                  }
               }

               if (var52) {
                  var50.add(y.key(var5 + var51 % var3, var6 + var51 / var3));
               }
            }
         }

         return new x.f(var5 + var48 % var3, var6 + var48 / var3, Set.copyOf(var32), List.copyOf(var50), var10[var42], var7);
      }
   }

   private static double[] sums(double[] var0, int var1, int var2) {
      double[] var3 = new double[(var1 + 1) * (var2 + 1)];

      for (int var4 = 0; var4 < var2; var4++) {
         double var5 = 0.0;

         for (int var7 = 0; var7 < var1; var7++) {
            var5 += var0[var4 * var1 + var7];
            var3[(var4 + 1) * (var1 + 1) + var7 + 1] = var3[var4 * (var1 + 1) + var7 + 1] + var5;
         }
      }

      return var3;
   }

   private static double within(double[] var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(0, var3 - var5);
      int var7 = Math.min(var1, var3 + var5 + 1);
      int var8 = Math.max(0, var4 - var5);
      int var9 = Math.min(var2, var4 + var5 + 1);
      int var10 = var1 + 1;
      return var0[var9 * var10 + var7] - var0[var8 * var10 + var7] - var0[var9 * var10 + var6] + var0[var8 * var10 + var6];
   }

   record f(int x, int z, Set<Long> cells, List<Long> plants, double score, int radius) {
   }

   record p(int[] done, int[] open, int[] wild) {
      static final x.p NONE = new x.p(new int[5], new int[5], new int[5]);

      boolean any() {
         for (int var1 = 0; var1 < 5; var1++) {
            if ((this.done[var1] | this.open[var1] | this.wild[var1]) != 0) {
               return true;
            }
         }

         return false;
      }

      double value(int var1) {
         return this.done[var1] - 12.0 * this.open[var1] - 2.0 * this.wild[var1];
      }

      @Override
      public boolean equals(Object var1) {
         return var1 instanceof x.p var2 && Arrays.equals(this.done, var2.done) && Arrays.equals(this.open, var2.open) && Arrays.equals(this.wild, var2.wild);
      }

      @Override
      public int hashCode() {
         return 31 * (31 * Arrays.hashCode(this.done) + Arrays.hashCode(this.open)) + Arrays.hashCode(this.wild);
      }
   }
}