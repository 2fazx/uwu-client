package dev.uwuclient.x;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

final class f {
   static final long KEEP = 10800000L;
   private static final int MAX = 400;
   private static final double MIN_BASE = 24.0;
   private static final double MIN_ANGLE = Math.toRadians(6.0);
   private static final double SAME_HEIGHT = 4.0;
   private final List<f.w> bearings = new ArrayList<>();
   private final List<double[]> exact = new ArrayList<>();

   List<f.w> bearings() {
      return this.bearings;
   }

   List<double[]> exact() {
      return this.exact;
   }

   void clear() {
      this.bearings.clear();
      this.exact.clear();
   }

   f.q add(double var1, double var3, double var5, int var7, int var8, int var9, int var10, long var11) {
      double var13 = var7 + 0.5 - var1;
      double var15 = var8 + 0.5 - var3;
      double var17 = var9 + 0.5 - var5;
      double var19 = Math.sqrt(var13 * var13 + var17 * var17);
      double var21 = Math.sqrt(var13 * var13 + var15 * var15 + var17 * var17);
      f.q var23 = read(var19, var21, var10);
      switch (var23) {
         case SPACE:
            this.keep(new f.w(var1, var3, var5, var13 / var21, var15 / var21, var17 / var21, false, 0.0, var11));
            break;
         case FLAT:
            this.keep(new f.w(var1, var3, var5, var13 / var19, 0.0, var17 / var19, true, var8 + 0.5, var11));
            break;
         case EXACT:
            this.exact.add(new double[]{var7 + 0.5, var8 + 0.5, var9 + 0.5, var11});
      }

      return var23;
   }

   private void keep(f.w var1) {
      this.bearings.add(var1);

      while (this.bearings.size() > 400) {
         this.bearings.removeFirst();
      }
   }

   static f.q read(double var0, double var2, int var4) {
      if (var2 < 3.0) {
         return f.q.NONE;
      } else if (var4 >= 32 && Math.abs(var0 - var4) < Math.max(3.0, var4 * 0.03)) {
         return f.q.FLAT;
      } else {
         double var5 = Math.rint(var0 / 16.0);
         if (var0 > 40.0 && var5 >= 3.0 && var5 <= 32.0 && Math.abs(var0 - var5 * 16.0) < 2.5) {
            return f.q.FLAT;
         } else {
            return Math.abs(var2 - 32.0) < 4.0 ? f.q.SPACE : f.q.EXACT;
         }
      }
   }

   void expire(long var1) {
      this.bearings.removeIf(var2 -> var1 - var2.time() > 10800000L);
      this.exact.removeIf(var2 -> var1 - (long)var2[3] > 10800000L);
   }

   List<f.e> spots() {
      ArrayList var1 = new ArrayList();
      int var2 = this.bearings.size();

      for (int var3 = 0; var3 < var2; var3++) {
         f.w var4 = this.bearings.get(var3);

         for (int var5 = var3 + 1; var5 < var2; var5++) {
            f.w var6 = this.bearings.get(var5);
            double[] var7 = var4.flat() && var6.flat() ? meetFlat(var4, var6) : (!var4.flat() && !var6.flat() ? meet(var4, var6) : null);
            if (var7 != null) {
               var1.add(new double[]{var7[0], var7[1], var7[2], var3, var5});
            }
         }
      }

      ArrayList var16 = new ArrayList();
      boolean[] var17 = new boolean[var1.size()];

      for (int var18 = 0; var18 < var1.size(); var18++) {
         if (!var17[var18]) {
            ArrayList<double[]> var20 = new ArrayList();
            var20.add((double[])var1.get(var18));
            var17[var18] = true;

            for (int var22 = 0; var22 < var20.size(); var22++) {
               double[] var8 = (double[])var20.get(var22);

               for (int var9 = var18 + 1; var9 < var1.size(); var9++) {
                  double[] var10 = (double[])var1.get(var9);
                  if (!var17[var9] && Math.hypot(var8[0] - var10[0], var8[2] - var10[2]) < 40.0 && Math.abs(var8[1] - var10[1]) < 12.0) {
                     var17[var9] = true;
                     var20.add(var10);
                  }
               }
            }

            double var23 = 0.0;
            double var24 = 0.0;
            double var11 = 0.0;
            BitSet var13 = new BitSet();

            for (double[] var15 : var20) {
               var23 += var15[0];
               var24 += var15[1];
               var11 += var15[2];
               var13.set((int)var15[3]);
               var13.set((int)var15[4]);
            }

            var16.add(new f.e(var23 / var20.size(), var24 / var20.size(), var11 / var20.size(), var13.cardinality(), false));
         }
      }

      for (double[] var21 : this.exact) {
         var16.add(new f.e(var21[0], var21[1], var21[2], 1, true));
      }

      return var16;
   }

   static double[] meet(f.w var0, f.w var1) {
      double var2 = var0.ox() - var1.ox();
      double var4 = var0.oy() - var1.oy();
      double var6 = var0.oz() - var1.oz();
      if (Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6) < 24.0) {
         return null;
      } else {
         double var8 = var0.dx() * var1.dx() + var0.dy() * var1.dy() + var0.dz() * var1.dz();
         double var10 = 1.0 - var8 * var8;
         if (var10 < Math.sin(MIN_ANGLE) * Math.sin(MIN_ANGLE)) {
            return null;
         } else {
            double var12 = var0.dx() * var2 + var0.dy() * var4 + var0.dz() * var6;
            double var14 = var1.dx() * var2 + var1.dy() * var4 + var1.dz() * var6;
            double var16 = (var8 * var14 - var12) / var10;
            double var18 = (var14 - var8 * var12) / var10;
            if (!(var16 < 8.0) && !(var18 < 8.0)) {
               double var20 = var0.ox() + var0.dx() * var16;
               double var22 = var0.oy() + var0.dy() * var16;
               double var24 = var0.oz() + var0.dz() * var16;
               double var26 = var1.ox() + var1.dx() * var18;
               double var28 = var1.oy() + var1.dy() * var18;
               double var30 = var1.oz() + var1.dz() * var18;
               double var32 = Math.sqrt((var20 - var26) * (var20 - var26) + (var22 - var28) * (var22 - var28) + (var24 - var30) * (var24 - var30));
               return var32 > 4.0 + 0.035 * Math.max(var16, var18) ? null : new double[]{(var20 + var26) / 2.0, (var22 + var28) / 2.0, (var24 + var30) / 2.0};
            } else {
               return null;
            }
         }
      }
   }

   static double[] meetFlat(f.w var0, f.w var1) {
      if (!(Math.abs(var0.height() - var1.height()) > 4.0) && !(Math.hypot(var0.ox() - var1.ox(), var0.oz() - var1.oz()) < 24.0)) {
         double var2 = var0.dx() * var1.dz() - var0.dz() * var1.dx();
         if (Math.abs(var2) < Math.sin(MIN_ANGLE)) {
            return null;
         } else {
            double var4 = var1.ox() - var0.ox();
            double var6 = var1.oz() - var0.oz();
            double var8 = (var4 * var1.dz() - var6 * var1.dx()) / var2;
            double var10 = (var4 * var0.dz() - var6 * var0.dx()) / var2;
            return !(var8 < 8.0) && !(var10 < 8.0)
               ? new double[]{var0.ox() + var0.dx() * var8, (var0.height() + var1.height()) / 2.0, var0.oz() + var0.dz() * var8}
               : null;
         }
      } else {
         return null;
      }
   }

   void restore(f.w var1) {
      this.bearings.add(var1);
   }

   record e(double x, double y, double z, int bearings, boolean exact) {
   }

   static enum q {
      NONE,
      SPACE,
      FLAT,
      EXACT;
   }

   record w(double ox, double oy, double oz, double dx, double dy, double dz, boolean flat, double height, long time) {
   }
}