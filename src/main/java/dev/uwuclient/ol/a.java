package dev.uwuclient.ol;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class a {
   private static final double DRILL = 3.0;
   private static final double DRILL_MOST = 5.6;
   private static final double PIECE = 7.0;
   private static final int HALF = 8;
   private static final int MISS = 3;
   private static final double GAP = 15.0;
   private static final double BEND = 6.0;
   private int[] first = new int[0];
   private byte[] floors = new byte[16384];
   private byte[] heights = new byte[16384];
   private boolean[] taken = new boolean[16384];
   private boolean[] tried = new boolean[16384];
   private int count;
   private j field;
   private boolean compared;
   private double lo;
   private double hi;
   private double sectionFloor;
   private int sectionHeight;
   private boolean exact;
   private static final int LONGEST = 400;
   private final double[] middle = new double[801];
   private final double[] level = new double[801];
   private final double[] widths = new double[801];
   private final boolean[] good = new boolean[801];
   private final double[] sorted = new double[801];

   List<a.r> find(j var1, boolean var2, double var3) {
      this.field = var1;
      this.compared = var1.compared;
      this.cut(var1.compared ? var1.dug : var1.open);
      boolean var5 = var2 && this.compared;
      ArrayList var6 = new ArrayList();
      int var7 = var1.wide;

      for (int var8 = 0; var8 < var7 * var7; var8++) {
         if ((var8 % var7 + var8 / var7 & 1) == 0) {
            for (int var9 = this.first[var8]; var9 < this.first[var8 + 1]; var9++) {
               if (!this.taken[var9] && !this.tried[var9] && this.heights[var9] >= (var5 ? 2 : 3)) {
                  a.q var10 = this.grow(var8 % var7, var8 / var7, var9, var5);
                  if (var10 != null) {
                     this.take(var10);
                     var6.add(var10);
                  } else {
                     this.skip(var8 % var7, var8 / var7, this.floors[var9]);
                  }
               }
            }
         }
      }

      List<a.r> var12 = this.join(var6, var3);
      if (!var1.veiled) {
         return var12;
      } else {
         ArrayList var13 = new ArrayList();

         for (a.r var11 : var12) {
            if (var1.bare(var11.light()) < 0.3) {
               var13.add(var11);
            }
         }

         return var13;
      }
   }

   private void skip(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         int var5 = this.node(var1 + var4 % 3 - 1, var2 + var4 / 3 - 1, var3, 1.0);
         if (var5 >= 0) {
            this.tried[var5] = true;
         }
      }
   }

   private void cut(long[] var1) {
      int var2 = this.field.wide * this.field.wide;
      if (this.first.length != var2 + 1) {
         this.first = new int[var2 + 1];
      }

      int var3 = 0;

      for (int var4 = 0; var4 < var2; var4++) {
         this.first[var4] = var3;
         long var5 = var1[var4 * 2] & ~this.field.hall[var4 * 2];
         long var7 = var1[var4 * 2 + 1] & ~this.field.hall[var4 * 2 + 1];

         while ((var5 | var7) != 0L) {
            int var9 = var5 != 0L ? Long.numberOfTrailingZeros(var5) : 64 + Long.numberOfTrailingZeros(var7);
            int var10 = var9;

            while (var10 < 128 && ((var10 < 64 ? var5 : var7) >>> var10 & 1L) != 0L) {
               var10++;
            }

            var5 &= ~k.under(var10, 0);
            var7 &= ~k.under(var10, 1);
            if (var10 - var9 >= 2 && var10 - var9 <= (this.compared ? 6 : 4) && (this.compared || this.between(var4, var9, var10))) {
               if (var3 == this.floors.length) {
                  this.floors = Arrays.copyOf(this.floors, var3 * 2);
                  this.heights = Arrays.copyOf(this.heights, var3 * 2);
                  this.taken = new boolean[var3 * 2];
                  this.tried = new boolean[var3 * 2];
               }

               this.floors[var3] = (byte)var9;
               this.heights[var3++] = (byte)(var10 - var9);
            }
         }
      }

      this.first[var2] = var3;
      this.count = var3;
      Arrays.fill(this.taken, 0, var3, false);
      Arrays.fill(this.tried, 0, var3, false);
   }

   private boolean between(int var1, int var2, int var3) {
      return j.bit(this.field.solid, var1 * 2, var2 - 1) && j.bit(this.field.solid, var1 * 2, var3);
   }

   private int node(int var1, int var2, double var3, double var5) {
      int var7 = this.field.wide;
      if (var1 >= 0 && var2 >= 0 && var1 < var7 && var2 < var7) {
         int var8 = var2 * var7 + var1;
         int var9 = -1;

         for (int var10 = this.first[var8]; var10 < this.first[var8 + 1]; var10++) {
            double var11 = Math.abs(this.floors[var10] - var3);
            if (var11 <= var5) {
               var5 = var11;
               var9 = var10;
            }
         }

         return var9;
      } else {
         return -1;
      }
   }

   private a.q grow(int var1, int var2, int var3, boolean var4) {
      a.q var5 = new a.q();
      byte var6 = this.floors[var3];
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      double var17 = 0.0;
      double var19 = 0.0;
      double var21 = 0.0;
      double var23 = 0.0;

      for (int var25 = -6; var25 <= 6; var25++) {
         for (int var26 = -6; var26 <= 6; var26++) {
            int var27 = Math.max(Math.abs(var26), Math.abs(var25));
            int var28 = this.node(var1 + var26, var2 + var25, var6, 1.0 + var27 * 0.75);
            if (var28 >= 0 && this.heights[var28] >= (var4 ? 2 : 3)) {
               double var29 = this.floors[var28] - var6;
               var7++;
               var9 += var26;
               var11 += var25;
               var13 += var26 * var26;
               var15 += var25 * var25;
               var17 += var26 * var25;
               var19 += var29;
               var21 += var26 * var29;
               var23 += var25 * var29;
            }
         }
      }

      if (!(var7 < 7.0) && !(var7 > 110.0)) {
         double var49 = var9 / var7;
         double var50 = var11 / var7;
         double var51 = var13 / var7 - var49 * var49;
         double var31 = var15 / var7 - var50 * var50;
         double var33 = var17 / var7 - var49 * var50;
         double var35 = (var51 + var31) / 2.0;
         double var37 = Math.sqrt((var51 - var31) * (var51 - var31) / 4.0 + var33 * var33);
         if (var35 - var37 > 0.42 * (var35 + var37)) {
            return null;
         } else {
            double var39 = 0.5 * Math.atan2(2.0 * var33, var51 - var31);
            var5.ux = Math.cos(var39);
            var5.uz = Math.sin(var39);
            var5.x = var1 + 0.5 + var49;
            var5.z = var2 + 0.5 + var50;
            double var41 = var19 / var7;
            double var43 = (var21 / var7 - var49 * var41) * var5.ux + (var23 / var7 - var50 * var41) * var5.uz;
            var5.rise = Math.clamp(var43 / Math.max(0.5, var35 + var37), -1.2, 1.2);
            var5.floor = var6 + var41;

            for (int var45 = 0; var45 < 7; var45++) {
               int var46 = this.march(var5, 1, var4);
               int var47 = -this.march(var5, -1, var4);
               if (var46 - var47 < 4) {
                  return null;
               }

               boolean var48 = var47 < var5.from || var46 > var5.to;
               var5.from = var47;
               var5.to = var46;
               if (!this.lay(var5) || !var48 && var45 > 0) {
                  break;
               }
            }

            return this.judge(var5, var4) ? var5 : null;
         }
      } else {
         return null;
      }
   }

   private int march(a.q var1, int var2, boolean var3) {
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var6 <= 400; var6++) {
         int var7 = 400 + var6 * var2;
         this.good[var7] = this.section(var1, var6 * var2, var3);
         this.note(var6 * var2);
         if (this.good[var7]) {
            var4 = var6;
            var5 = 0;
         } else if (++var5 > 3) {
            break;
         }
      }

      return var4;
   }

   private void note(int var1) {
      int var2 = 400 + var1;
      this.middle[var2] = (this.lo + this.hi) / 2.0;
      this.widths[var2] = this.hi - this.lo + 0.5;
      this.level[var2] = this.sectionFloor;
   }

   private boolean section(a.q var1, double var2, boolean var4) {
      double var5 = var1.x + var1.ux * var2;
      double var7 = var1.z + var1.uz * var2;
      double var9 = var1.floor + var1.rise * var2;
      this.lo = this.hi = 0.0;
      this.sectionFloor = var9;
      double var11 = 1.3 + Math.abs(var1.rise);
      int var13 = 0;
      int var14 = -1;

      for (int var15 = 0; var15 <= 4 && var14 < 0; var15++) {
         var13 = (var15 & 1) == 0 ? var15 / 2 : -(var15 + 1) / 2;
         var14 = this.sample(var5, var7, var1, var13, var9, var11);
      }

      if (var14 < 0) {
         return false;
      } else {
         int var30 = var13;
         int var16 = var13;
         byte var17 = this.heights[var14];
         int var18 = this.floors[var14];
         int var19 = var18;
         int var20 = var17;
         double var21 = this.floors[var14];

         double var23;
         for (var23 = 1.0; var16 - var13 < 8 && (var14 = this.sample(var5, var7, var1, var16 + 1, var9, var11)) >= 0; var23++) {
            var16++;
            var21 += this.floors[var14];
            var17 += this.heights[var14];
            var18 = Math.min(var18, this.floors[var14]);
            var19 = Math.max(var19, this.floors[var14]);
            var20 = Math.max(var20, this.heights[var14]);
         }

         while (var13 - var30 < 8 && (var14 = this.sample(var5, var7, var1, var30 - 1, var9, var11)) >= 0) {
            var30--;
            var21 += this.floors[var14];
            var17 += this.heights[var14];
            var18 = Math.min(var18, this.floors[var14]);
            var19 = Math.max(var19, this.floors[var14]);
            var20 = Math.max(var20, this.heights[var14]);
            var23++;
         }

         this.lo = var30 * 0.5;
         this.hi = var16 * 0.5;
         this.sectionFloor = var21 / var23;
         this.sectionHeight = (int)Math.round(var17 / var23);
         int var25 = Math.abs(var1.rise) > 0.08 ? 1 : 0;
         this.exact = var19 - var18 <= var25 && var20 <= 3 + var25;
         double var26 = this.hi - this.lo + 0.5;
         return var26 <= 6.0 && (var4 || var26 >= 1.5);
      }
   }

   private int sample(double var1, double var3, a.q var5, int var6, double var7, double var9) {
      double var11 = var6 * 0.5;
      return this.node((int)Math.floor(var1 - var5.uz * var11), (int)Math.floor(var3 + var5.ux * var11), var7, var9);
   }

   private boolean lay(a.q var1) {
      double var2 = 0.0;
      double var4 = 0.0;
      double var6 = 0.0;
      double var8 = 0.0;
      double var10 = 0.0;
      double var12 = 0.0;
      double var14 = 0.0;

      for (int var16 = var1.from; var16 <= var1.to; var16++) {
         int var17 = 400 + var16;
         if (this.good[var17]) {
            var2++;
            var4 += var16;
            var6 += (double)var16 * var16;
            var8 += this.middle[var17];
            var10 += var16 * this.middle[var17];
            var12 += this.level[var17];
            var14 += var16 * this.level[var17];
         }
      }

      double var32 = var6 - var4 * var4 / var2;
      if (!(var2 < 4.0) && !(var32 < 4.0)) {
         double var18 = (var10 - var4 * var8 / var2) / var32;
         double var20 = (var8 - var18 * var4) / var2;
         double var22 = (var14 - var4 * var12 / var2) / var32;
         double var24 = (var12 - var22 * var4) / var2;
         var1.x = var1.x - var1.uz * var20;
         var1.z = var1.z + var1.ux * var20;
         double var26 = var1.ux - var1.uz * var18;
         double var28 = var1.uz + var1.ux * var18;
         double var30 = Math.sqrt(var26 * var26 + var28 * var28);
         var1.ux = var26 / var30;
         var1.uz = var28 / var30;
         var1.rise = Math.clamp(var22, -1.2, 1.2);
         var1.floor = var24;
         return true;
      } else {
         return false;
      }
   }

   private boolean judge(a.q var1, boolean var2) {
      int var3 = var1.from;
      int var4 = var1.to;
      int var5 = 0;
      int var6 = var4 - var3 + 1;
      if (var6 < 7.0) {
         return false;
      } else {
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         double var14 = 0.0;

         for (int var16 = var3; var16 <= var4; var16++) {
            int var17 = 400 + var16;
            this.good[var17] = this.section(var1, var16, var2);
            this.note(var16);
            if (this.good[var17]) {
               this.sorted[var5++] = this.widths[var17];
               var7 += this.sectionHeight >= 3 ? 1 : 0;
               var13 += this.exact && Math.abs(this.middle[var17]) <= 1.0 ? 1 : 0;
               var14 += Math.abs(this.middle[var17]);
               double var18 = var1.x + var1.ux * var16;
               double var20 = var1.z + var1.uz * var16;
               int var22 = (int)Math.round(this.sectionFloor);
               var8 += (this.wall(var18, var20, var1, this.lo - 1.0, var22) ? 1 : 0) + (this.wall(var18, var20, var1, this.hi + 1.0, var22) ? 1 : 0);
               double var23 = this.middle[var17];
               int var25 = (int)Math.floor(var18 - var1.uz * var23);
               int var26 = (int)Math.floor(var20 + var1.ux * var23);
               int var27 = this.node(var25, var26, this.sectionFloor, 2.5);
               if (var27 >= 0) {
                  int var28 = this.floors[var27] + this.heights[var27];
                  var9 += this.field.is(this.field.solid, var25, this.floors[var27] - 1, var26) && this.field.is(this.field.solid, var25, var28, var26) ? 1 : 0;
                  var12 += this.taken[var27] ? 1 : 0;
               }

               for (int var36 = 0; var36 < 5; var36++) {
                  double var29 = var36 == 0 ? this.lo - 0.8 : (var36 == 1 ? this.hi + 0.8 : (var36 == 2 ? this.lo : (var36 == 3 ? this.hi : var23)));
                  int var31 = (int)Math.floor(var18 - var1.uz * var29);
                  int var32 = (int)Math.floor(var20 + var1.ux * var29);

                  for (int var33 = var22 - 1; var33 <= var22 + 3; var33++) {
                     if (this.field.is(this.field.solid, var31, var33, var32)) {
                        var10 += this.field.is(this.field.shaft, var31, var33, var32) ? 1 : 0;
                        var11 += this.field.is(this.field.hall, var31, var33, var32) ? 1 : 0;
                     }
                  }
               }
            }
         }

         if (var5 >= 5 && !(var5 < 0.78 * var6) && !(var12 > 0.5 * var5)) {
            Arrays.sort(this.sorted, 0, var5);
            double var34 = this.sorted[var5 / 2];
            int var35 = 0;

            for (int var19 = 0; var19 < var5; var19++) {
               var35 += Math.abs(this.sorted[var19] - var34) <= 1.1 ? 1 : 0;
            }

            var1.width = var34;
            var1.drill = var34 >= 3.0 * Math.max(Math.abs(var1.ux), Math.abs(var1.uz)) - 0.45 && var7 >= 0.75 * var5;
            if (var6 < 7.0 + var34 || var14 / var5 > 0.8) {
               return false;
            } else if (var10 > 0.45 * var5 || var11 > 1.2 * var5) {
               return false;
            } else if (!var1.drill && !var2) {
               return false;
            } else {
               return this.compared
                  ? var35 >= 0.62 * var5 && var8 >= 0.8 * var5 && var9 >= 0.4 * var5
                  : Math.abs(var1.rise) < 0.03
                     && var6 >= 16
                     && var5 >= 0.9 * var6
                     && var13 >= 0.88 * var5
                     && var35 >= 0.88 * var5
                     && var8 >= 1.7 * var5
                     && var9 >= 0.94 * var5;
            }
         } else {
            return false;
         }
      }
   }

   private boolean wall(double var1, double var3, a.q var5, double var6, int var8) {
      for (double var9 = 0.0; var9 <= 0.5; var9 += 0.5) {
         double var11 = var6 < 0.0 ? var6 - var9 : var6 + var9;
         int var13 = (int)Math.floor(var1 - var5.uz * var11);
         int var14 = (int)Math.floor(var3 + var5.ux * var11);
         if (this.field.is(this.field.solid, var13, var8, var14) && this.field.is(this.field.solid, var13, var8 + 1, var14)) {
            return true;
         }
      }

      return false;
   }

   private void take(a.q var1) {
      double var2 = var1.width / 2.0 + 1.0;

      for (int var4 = var1.from - 1; var4 <= var1.to + 1; var4++) {
         double var5 = var1.x + var1.ux * var4;
         double var7 = var1.z + var1.uz * var4;
         double var9 = var1.floor + var1.rise * var4;

         for (double var11 = -var2; var11 <= var2; var11 += 0.5) {
            int var13 = this.node((int)Math.floor(var5 - var1.uz * var11), (int)Math.floor(var7 + var1.ux * var11), var9, 2.0 + Math.abs(var1.rise));
            if (var13 >= 0) {
               this.taken[var13] = true;
            }
         }
      }
   }

   private List<a.r> join(List<a.q> var1, double var2) {
      int var4 = var1.size();
      ArrayList<a.e> var5 = new ArrayList();

      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = var6 + 1; var7 < var4; var7++) {
            a.q var8 = (a.q)var1.get(var6);
            a.q var9 = (a.q)var1.get(var7);
            if (var8.drill == var9.drill || !(Math.abs(var8.width - var9.width) > 1.5)) {
               for (int var10 = 0; var10 < 4; var10++) {
                  boolean var11 = (var10 & 1) != 0;
                  boolean var12 = (var10 & 2) != 0;
                  double var13 = var9.endX(var12) - var8.endX(var11);
                  double var15 = var9.endZ(var12) - var8.endZ(var11);
                  double var17 = var9.endY(var12) - var8.endY(var11);
                  double var19 = Math.sqrt(var13 * var13 + var15 * var15);
                  if (!(var19 > 15.0) && !(Math.abs(var17) > 3.5 + var19 * 0.6)) {
                     double var21 = var11 ? var8.ux : -var8.ux;
                     double var23 = var11 ? var8.uz : -var8.uz;
                     double var25 = var12 ? -var9.ux : var9.ux;
                     double var27 = var12 ? -var9.uz : var9.uz;
                     double var29 = var21 * var25 + var23 * var27;
                     boolean var31 = var29 > 0.9 && (var19 < 3.0 || (var13 * var21 + var15 * var23) / var19 > 0.85);
                     if (var31 || var19 <= 6.0 && var29 > -0.35) {
                        var5.add(new a.e(var6, var11, var7, var12, var19 + (1.0 - var29) * 6.0 + Math.abs(var17)));
                     }
                  }
               }
            }
         }
      }

      var5.sort((var0, var1x) -> Double.compare(var0.cost, var1x.cost));
      int[][] var32 = new int[var4][2];
      int[] var33 = new int[var4];

      for (int var34 = 0; var34 < var4; var33[var34] = var34++) {
         var32[var34][0] = var32[var34][1] = -1;
      }

      for (a.e var37 : var5) {
         int var39 = var37.aFar ? 1 : 0;
         int var41 = var37.bFar ? 1 : 0;
         if (var32[var37.a][var39] < 0 && var32[var37.b][var41] < 0 && root(var33, var37.a) != root(var33, var37.b)) {
            var32[var37.a][var39] = var37.b << 1 | var41;
            var32[var37.b][var41] = var37.a << 1 | var39;
            var33[root(var33, var37.a)] = root(var33, var37.b);
         }
      }

      ArrayList<a.r> var36 = new ArrayList<>();

      for (int var38 = 0; var38 < var4; var38++) {
         a.q var40 = (a.q)var1.get(var38);
         if (!var40.used && (var32[var38][0] < 0 || var32[var38][1] < 0)) {
            a.r var42 = this.tunnel(var1, var32, var38, var32[var38][0] >= 0);
            if (var42.length >= var2) {
               var36.add(var42);
            }
         }
      }

      var36.sort((var0, var1x) -> Double.compare(var1x.length, var0.length));
      return var36;
   }

   private static int root(int[] var0, int var1) {
      while (var0[var1] != var1) {
         var1 = var0[var1] = var0[var0[var1]];
      }

      return var1;
   }

   private a.r tunnel(List<a.q> var1, int[][] var2, int var3, boolean var4) {
      ArrayList var5 = new ArrayList();
      Int2IntOpenHashMap var6 = new Int2IntOpenHashMap();
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      double var17 = 0.0;
      a.h var19 = this.end((a.q)var1.get(var3), var4);
      int var21 = var3;

      while (true) {
         a.q var22 = (a.q)var1.get(var21);
         var22.used = true;
         double var23 = var22.length();
         var9 += var23;
         var7 += var23;
         var11 += var22.width * var23;
         var17 += var22.drill ? var23 : 0.0;
         double var25 = Math.toDegrees(Math.atan2(Math.abs(var22.uz), Math.abs(var22.ux)));
         var13 += Math.min(var25, 90.0 - var25) * var23;
         var15 += Math.toDegrees(Math.atan(Math.abs(var22.rise))) * var23;
         double[] var27 = new double[]{var22.endX(var4), var22.endY(var4), var22.endZ(var4)};
         double[] var28 = new double[]{var22.endX(!var4), var22.endY(!var4), var22.endZ(!var4)};
         if (!var5.isEmpty()) {
            double[] var29 = (double[])var5.get(var5.size() - 1);
            double var30 = Math.sqrt(
               (var27[0] - var29[0]) * (var27[0] - var29[0]) + (var27[1] - var29[1]) * (var27[1] - var29[1]) + (var27[2] - var29[2]) * (var27[2] - var29[2])
            );
            var7 += var30;
            if (var30 < 5.0) {
               for (int var32 = 0; var32 < 3; var32++) {
                  var29[var32] = (var29[var32] + var27[var32]) / 2.0;
               }
            } else {
               var5.add(var27);
            }
         } else {
            var5.add(var27);
         }

         var5.add(var28);
         this.light(var22, var6, var7 - var23, var4);
         int var39 = var2[var21][var4 ? 0 : 1];
         if (var39 < 0) {
            a.h var20 = this.end(var22, !var4);
            int var33 = var5.size();
            double[] var34 = new double[var33];
            double[] var24 = new double[var33];
            double[] var35 = new double[var33];

            for (int var26 = 0; var26 < var33; var26++) {
               var34[var26] = this.field.originX + ((double[])var5.get(var26))[0];
               var24[var26] = this.field.base + ((double[])var5.get(var26))[1];
               var35[var26] = this.field.originZ + ((double[])var5.get(var26))[2];
            }

            int[] var36 = var6.keySet().toIntArray();
            int[] var37 = new int[var36.length];

            for (int var38 = 0; var38 < var36.length; var38++) {
               var37[var38] = var6.get(var36[var38]);
            }

            return new a.r(var34, var24, var35, var7, var11 / var9, var17 > var9 * 0.4, var13 / var9, var15 / var9, var19, var20, var36, var37);
         }

         var21 = var39 >> 1;
         var4 = (var39 & 1) != 0;
      }
   }

   private a.h end(a.q var1, boolean var2) {
      int var3 = var2 ? 1 : -1;
      int var4 = var2 ? var1.to : var1.from;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 1; var7 <= 3; var7++) {
         double var8 = var4 + var3 * (var7 + 0.5);
         int var10 = (int)Math.floor(var1.x + var1.ux * var8);
         int var11 = (int)Math.floor(var1.z + var1.uz * var8);
         int var12 = (int)Math.round(var1.floor + var1.rise * var8) + 1;
         if (this.field.is(this.field.solid, var10, var12, var11)) {
            var5++;
         } else if (!this.field.is(this.field.open, var10, var12, var11) && !this.field.is(this.field.lava, var10, var12, var11)) {
            var6++;
         }
      }

      return var5 >= 2 ? a.h.DEAD : (var6 >= 2 ? a.h.EDGE : a.h.OPEN);
   }

   private void light(a.q var1, Int2IntOpenHashMap var2, double var3, boolean var5) {
      double var6 = var1.width / 2.0 + 0.5;

      for (int var8 = var1.from; var8 <= var1.to; var8++) {
         double var9 = var1.x + var1.ux * var8;
         double var11 = var1.z + var1.uz * var8;
         double var13 = var1.floor + var1.rise * var8;

         for (double var15 = -var6; var15 <= var6; var15 += 0.5) {
            int var17 = (int)Math.floor(var9 - var1.uz * var15);
            int var18 = (int)Math.floor(var11 + var1.ux * var15);
            int var19 = this.node(var17, var18, var13, 2.0 + Math.abs(var1.rise));
            if (var19 >= 0) {
               for (int var20 = this.floors[var19]; var20 < this.floors[var19] + this.heights[var19]; var20++) {
                  var2.putIfAbsent(var17 & -2 | (var18 & -2) << 9 | (var20 & -2) << 18, (int)(var3 + (var5 ? var1.to - var8 : var8 - var1.from)));
               }
            }
         }
      }
   }

   int stretches() {
      return this.count;
   }

   private record e(int a, boolean aFar, int b, boolean bFar, double cost) {
   }

   static enum h {
      DEAD,
      OPEN,
      EDGE;
   }

   private static final class q {
      double x;
      double z;
      double ux;
      double uz;
      double floor;
      double rise;
      int from;
      int to;
      double width;
      boolean drill;
      boolean used;

      double endX(boolean var1) {
         return this.x + this.ux * (var1 ? this.to : this.from);
      }

      double endZ(boolean var1) {
         return this.z + this.uz * (var1 ? this.to : this.from);
      }

      double endY(boolean var1) {
         return this.floor + this.rise * (var1 ? this.to : this.from);
      }

      double length() {
         double var1 = this.to - this.from + 1;
         return var1 * Math.sqrt(1.0 + this.rise * this.rise);
      }
   }

   record r(
      double[] x, double[] y, double[] z, double length, double width, boolean drill, double slant, double climb, a.h from, a.h to, int[] light, int[] along
   ) {
      double middle(double[] var1) {
         double var2 = this.length / 2.0;

         for (int var4 = 1; var4 < var1.length; var4++) {
            double var5 = Math.sqrt(sq(this.x[var4] - this.x[var4 - 1]) + sq(this.y[var4] - this.y[var4 - 1]) + sq(this.z[var4] - this.z[var4 - 1]));
            if (var2 <= var5 || var4 == var1.length - 1) {
               double var7 = var5 < 1.0E-6 ? 0.0 : Math.min(1.0, var2 / var5);
               return var1[var4 - 1] + (var1[var4] - var1[var4 - 1]) * var7;
            }

            var2 -= var5;
         }

         return var1[0];
      }

      private static double sq(double var0) {
         return var0 * var0;
      }
   }
}