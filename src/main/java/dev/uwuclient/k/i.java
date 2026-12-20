package dev.uwuclient.k;

import dev.uwuclient.q.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class i {
   static final double BUDGET_SQUARES = 1.5;
   static final double NEAR_LEAST = 1.25;
   static final double HOLD = 1.2;
   static final long MAX_CELLS = 524288L;
   private static final int OPEN_SHIFT = 42;
   private static final int ALL_SHIFT = 21;
   private static final long CELL_MASK = 2097151L;

   private i() {
   }

   static long budget(int var0) {
      long var1 = 2L * var0 + 1L;
      return (long)(1.5 * var1 * var1);
   }

   static y.l areas(List<y.x> var0, List<y.x> var1, Set<Long> var2, int var3, int var4) {
      var3 = Math.max(0, var3);
      if (var0.isEmpty()) {
         return new y.l(List.of(), var3);
      } else {
         int var5 = var0.size();
         long[][] var6 = new long[var5][];

         for (int var7 = 0; var7 < var5; var7++) {
            var6[var7] = ((y.x)var0.get(var7)).chunks().stream().filter(var2::contains).mapToLong(Long::longValue).sorted().toArray();
         }

         long var21 = budget(var3);
         int var9 = var4 >= 0 && var4 <= var3 ? var4 : -1;
         List var10 = spots(var0, var6, var1, var3, (long)(var21 * hold(var3, var9)));
         if (var10 != null) {
            return new y.l(var10, var3);
         } else {
            long[] var11 = new long[var3 + 1];
            ArrayList var12 = new ArrayList();
            long var13 = Long.MAX_VALUE;
            int var15 = 0;

            for (int var16 = 0; var16 <= var3; var16++) {
               long var17 = var13 == Long.MAX_VALUE ? Long.MAX_VALUE : (long)(Math.max((double)var21, var13 * 1.25) * 1.2);
               List var19 = spots(var0, var6, var1, var16, var17);
               var11[var16] = var19 == null ? -1L : painted(var19);
               var12.add(var19);
               if (var19 != null && var11[var16] < var13) {
                  var13 = var11[var16];
                  var15 = var16;
               }
            }

            double var22 = Math.max((double)var21, var13 * 1.25);

            for (int var18 = var3; var18 >= 0; var18--) {
               if (var11[var18] >= 0L && var11[var18] <= var22 * hold(var18, var9)) {
                  return new y.l((List<y.q>)var12.get(var18), var18);
               }
            }

            return new y.l((List<y.q>)var12.get(var15), var15);
         }
      }
   }

   private static double hold(int var0, int var1) {
      return var1 >= 0 && var0 >= var1 ? (var0 == var1 ? 1.2 : 0.8333333333333334) : 1.0;
   }

   static List<y.q> spots(List<y.x> var0, long[][] var1, List<y.x> var2, int var3, long var4) {
      int var6 = var0.size();
      int[][] var7 = new int[var6][];

      for (int var8 = 0; var8 < var6; var8++) {
         var7[var8] = ((y.x)var0.get(var8)).box(var3);
      }

      int var46 = Integer.MAX_VALUE;
      int var9 = Integer.MAX_VALUE;
      int var10 = Integer.MIN_VALUE;
      int var11 = Integer.MIN_VALUE;

      for (int[] var15 : var7) {
         var46 = Math.min(var46, var15[0]);
         var9 = Math.min(var9, var15[1]);
         var10 = Math.max(var10, var15[2]);
         var11 = Math.max(var11, var15[3]);
      }

      ArrayList var47 = new ArrayList();
      HashSet var48 = new HashSet();
      long var49 = 0L;
      long var16 = ((long)var10 - var46 + 1L) * ((long)var11 - var9 + 1L);
      if (var16 > 524288L) {
         for (int var50 = 0; var50 < var6; var50++) {
            if (var1[var50].length == 0) {
               ArrayList var51 = new ArrayList();
               List var52 = List.of((y.x)var0.get(var50));
               y.cut(var7[var50], var52, var2, var3, var51, var48);
               add(var51, var52, var47);
            }
         }

         standing(var0, var1, var47, var48);
         return painted(var47) <= var4 ? List.copyOf(var47) : null;
      } else {
         int var18 = var10 - var46 + 1;
         int[] var19 = new int[(int)var16];
         int[] var20 = new int[(int)var16];

         for (int var21 = 0; var21 < var6; var21++) {
            int[] var22 = var7[var21];
            y.x var23 = (y.x)var0.get(var21);

            for (int var24 = var22[1]; var24 <= var22[3]; var24++) {
               int var25 = (var24 - var9) * var18;

               for (int var26 = var22[0]; var26 <= var22[2]; var26++) {
                  if (var23.allows(var26, var24)) {
                     var19[var25 + var26 - var46]++;
                     var20[var25 + var26 - var46]++;
                  }
               }
            }
         }

         i.w var53 = new i.w(Math.min((int)var16, 1024));

         for (int var54 = 0; var54 < var19.length; var54++) {
            if (var19[var54] > 0) {
               var53.push(rank(var19[var54], var20[var54], var54));
            }
         }

         boolean[] var55 = new boolean[var6];
         int[] var56 = new int[var6];
         int var57 = var6;

         while (var57 > 0 && !var53.isEmpty()) {
            long var58 = var53.pop();
            int var27 = (int)(2097151L - (var58 & 2097151L));
            if (var19[var27] != 0) {
               if ((int)(var58 >>> 42) != var19[var27]) {
                  var53.push(rank(var19[var27], var20[var27], var27));
               } else {
                  int var28 = var46 + var27 % var18;
                  int var29 = var9 + var27 / var18;
                  int var30 = Integer.MIN_VALUE;
                  int var31 = Integer.MIN_VALUE;
                  int var32 = Integer.MAX_VALUE;
                  int var33 = Integer.MAX_VALUE;
                  int var34 = 0;
                  ArrayList var35 = new ArrayList();

                  for (int var36 = 0; var36 < var6; var36++) {
                     int[] var37 = var7[var36];
                     y.x var38 = (y.x)var0.get(var36);
                     if (var28 >= var37[0] && var28 <= var37[2] && var29 >= var37[1] && var29 <= var37[3] && var38.allows(var28, var29)) {
                        var35.add(var38);
                        var30 = Math.max(var30, var37[0]);
                        var31 = Math.max(var31, var37[1]);
                        var32 = Math.min(var32, var37[2]);
                        var33 = Math.min(var33, var37[3]);
                        if (var1[var36].length > 0) {
                           var56[var34++] = var36;
                        }

                        if (!var55[var36]) {
                           var55[var36] = true;
                           var57--;

                           for (int var39 = var37[1]; var39 <= var37[3]; var39++) {
                              int var40 = (var39 - var9) * var18;

                              for (int var41 = var37[0]; var41 <= var37[2]; var41++) {
                                 if (var38.allows(var41, var39)) {
                                    var19[var40 + var41 - var46]--;
                                 }
                              }
                           }
                        }
                     }
                  }

                  ArrayList var59 = new ArrayList();
                  boolean var60 = false;

                  for (int var61 = 0; var61 < var34; var61++) {
                     for (long var42 : var1[var56[var61]]) {
                        int var44 = y.keyX(var42);
                        int var45 = y.keyZ(var42);
                        if (var44 >= var30 && var44 <= var32 && var45 >= var31 && var45 <= var33) {
                           add(var44, var45, var59, var48);
                           var60 = true;
                        }
                     }
                  }

                  if (!var60) {
                     y.cut(new int[]{var30, var31, var32, var33}, var35, var2, var3, var59, var48);
                  }

                  add(var59, var35, var47);
                  var49 += area(var59);
                  if (var49 > var4) {
                     return null;
                  }
               }
            }
         }

         standing(var0, var1, var47, var48);
         return painted(var47) <= var4 ? List.copyOf(var47) : null;
      }
   }

   private static void standing(List<y.x> var0, long[][] var1, List<y.q> var2, Set<s.t> var3) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         ArrayList var5 = new ArrayList();

         for (long var9 : var1[var4]) {
            int var11 = y.keyX(var9);
            int var12 = y.keyZ(var9);
            boolean var13 = false;

            for (y.q var15 : var2) {
               for (s.t var17 : var15.rects()) {
                  var13 |= var11 >= var17.minX() && var11 <= var17.maxX() && var12 >= var17.minZ() && var12 <= var17.maxZ();
               }
            }

            if (!var13) {
               add(var11, var12, var5, var3);
            }
         }

         add(var5, List.of((y.x)var0.get(var4)), var2);
      }
   }

   private static void add(List<s.t> var0, List<y.x> var1, List<y.q> var2) {
      if (!var0.isEmpty()) {
         var2.add(new y.q(List.copyOf(var0), y.sources(var1)));
      }
   }

   private static void add(int var0, int var1, List<s.t> var2, Set<s.t> var3) {
      s.t var4 = new s.t(var0, var1, var0, var1);
      if (var3.add(var4)) {
         var2.add(var4);
      }
   }

   private static long painted(List<y.q> var0) {
      long var1 = 0L;

      for (y.q var4 : var0) {
         var1 += area(var4.rects());
      }

      return var1;
   }

   static long area(List<s.t> var0) {
      long var1 = 0L;

      for (s.t var4 : var0) {
         var1 += ((long)var4.maxX() - var4.minX() + 1L) * ((long)var4.maxZ() - var4.minZ() + 1L);
      }

      return var1;
   }

   private static long rank(int var0, int var1, int var2) {
      return (long)var0 << 42 | (long)Math.min(var1, 2097151) << 21 | 2097151L - var2;
   }

   private static final class w {
      private long[] items;
      private int size;

      w(int var1) {
         this.items = new long[Math.max(16, var1)];
      }

      boolean isEmpty() {
         return this.size == 0;
      }

      void push(long var1) {
         if (this.size == this.items.length) {
            this.items = Arrays.copyOf(this.items, this.size * 2);
         }

         int var3 = this.size++;

         while (var3 > 0) {
            int var4 = var3 - 1 >>> 1;
            if (this.items[var4] >= var1) {
               break;
            }

            this.items[var3] = this.items[var4];
            var3 = var4;
         }

         this.items[var3] = var1;
      }

      long pop() {
         long var1 = this.items[0];
         long var3 = this.items[--this.size];
         int var5 = 0;

         while (true) {
            int var6 = 2 * var5 + 1;
            if (var6 >= this.size) {
               break;
            }

            if (var6 + 1 < this.size && this.items[var6 + 1] > this.items[var6]) {
               var6++;
            }

            if (this.items[var6] <= var3) {
               break;
            }

            this.items[var5] = this.items[var6];
            var5 = var6;
         }

         if (this.size > 0) {
            this.items[var5] = var3;
         }

         return var1;
      }
   }
}
