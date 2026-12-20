package dev.uwuclient.ol;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class f {
   private static final int LEAST = 40;
   private static final int MOST_BLOCKS = 400000;
   private static final int SURE = 16;
   private int[] stack = new int[16384];

   List<f.m> find(j var1, List<a.r> var2) {
      ArrayList var3 = new ArrayList();
      if (var1.compared && var1.dugBlocks >= 40 && var1.dugBlocks <= 400000) {
         long[] var4 = var1.closedIn(var1.dug);
         int var5 = var1.wide;

         for (a.r var7 : var2) {
            for (int var11 : var7.light()) {
               int var12 = var11 & 511;
               int var13 = var11 >> 9 & 511;
               int var14 = var11 >> 18;

               for (int var15 = -1; var15 <= 2; var15++) {
                  for (int var16 = -1; var16 <= 2; var16++) {
                     if (var12 + var16 >= 0 && var13 + var15 >= 0 && var12 + var16 < var5 && var13 + var15 < var5) {
                        for (int var17 = 0; var17 <= 1; var17++) {
                           if (var14 + var17 < 128) {
                              var4[var1.index(var12 + var16, var13 + var15) + (var14 + var17 >> 6)] &= ~(1L << var14 + var17);
                           }
                        }
                     }
                  }
               }
            }
         }

         for (int var18 = 0; var18 < var4.length; var18++) {
            while (var4[var18] != 0L) {
               int var19 = Long.numberOfTrailingZeros(var4[var18]) + ((var18 & 1) << 6);
               int var20 = var18 >> 1;
               f.m var21 = this.room(var1, var4, var20 % var5, var19, var20 / var5);
               if (var21 != null) {
                  var3.add(var21);
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   private f.m room(j var1, long[] var2, int var3, int var4, int var5) {
      int var6 = var1.wide;
      int var7 = 0;
      this.stack[var7++] = var5 * var6 + var3 << 7 | var4;
      var2[var1.index(var3, var5) + (var4 >> 6)] &= ~(1L << var4);
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = var3;
      int var14 = var3;
      int var15 = var4;
      int var16 = var4;
      int var17 = var5;
      int var18 = var5;
      long var19 = 0L;
      long var21 = 0L;
      long var23 = 0L;

      for (int var25 = 0; var25 < var7; var25++) {
         int var26 = this.stack[var25];
         int var27 = var26 & 127;
         int var28 = var26 >> 7;
         int var29 = var28 % var6;
         int var30 = var28 / var6;
         var13 = Math.min(var13, var29);
         var14 = Math.max(var14, var29);
         var15 = Math.min(var15, var27);
         var16 = Math.max(var16, var27);
         var17 = Math.min(var17, var30);
         var18 = Math.max(var18, var30);
         var19 += var29;
         var21 += var27;
         var23 += var30;
         if (j.bit(var1.shaft, var28 * 2, var27)) {
            var9++;
         }

         if (var1.veiled && var1.bare(var29, var27, var30)) {
            var12++;
         }

         for (int var31 = 0; var31 < 6; var31++) {
            int var32 = var29 + (var31 == 0 ? -1 : (var31 == 1 ? 1 : 0));
            int var33 = var27 + (var31 == 2 ? -1 : (var31 == 3 ? 1 : 0));
            int var34 = var30 + (var31 == 4 ? -1 : (var31 == 5 ? 1 : 0));
            if (var32 >= 0 && var34 >= 0 && var33 >= 0 && var32 < var6 && var34 < var6 && var33 < 128) {
               int var35 = var1.index(var32, var34) + (var33 >> 6);
               long var36 = 1L << var33;
               if ((var2[var35] & var36) != 0L) {
                  var2[var35] &= ~var36;
                  if (var7 == this.stack.length) {
                     this.stack = Arrays.copyOf(this.stack, var7 * 2);
                  }

                  this.stack[var7++] = var34 * var6 + var32 << 7 | var33;
               } else if ((var1.solid[var35] & var36) != 0L) {
                  var8++;
                  var9 += (var1.shaft[var35] & var36) != 0L ? 1 : 0;
                  var10 += (var1.hall[var35] & var36) != 0L ? 1 : 0;
               } else if ((var1.lava[var35] & var36) != 0L) {
                  var8++;
                  var11++;
               }
            }
         }
      }

      if (var7 >= 40 && var16 != var15 && (!var1.veiled || var7 - var12 >= 16) && !natural(var7, var8, var9, var10, var11)) {
         Arrays.sort(this.stack, 0, var7);
         return new f.m(
            var1.originX + (double)var19 / var7 + 0.5,
            var1.base + (double)var21 / var7 + 0.5,
            var1.originZ + (double)var23 / var7 + 0.5,
            var7,
            var14 - var13 + 1,
            var18 - var17 + 1,
            var16 - var15 + 1,
            var1.base + var15,
            this.light(var6, var7)
         );
      } else {
         return null;
      }
   }

   static boolean natural(int var0, int var1, int var2, int var3, int var4) {
      if (var1 == 0) {
         return true;
      } else {
         double var5 = var1;
         return var2 / var5 > 0.02 && var2 / var5 < 0.45 || var3 / var5 > 0.05 || var4 / var5 > 0.06 && var0 < 900;
      }
   }

   private int[] light(int var1, int var2) {
      IntOpenHashSet var3 = new IntOpenHashSet();

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = this.stack[var4];
         int var6 = var5 & 127;
         int var7 = var5 >> 7;
         var3.add(var7 % var1 & -2 | (var7 / var1 & -2) << 9 | (var6 & -2) << 18);
      }

      return var3.toIntArray();
   }

   record m(double x, double y, double z, int blocks, int width, int depth, int height, int floorY, int[] light) {
   }
}
