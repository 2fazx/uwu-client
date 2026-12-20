package dev.uwuclient.k;

import dev.uwuclient.q.s;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.LongPredicate;

final class z {
   private static final int NEIGHBOURS = 3;
   private final Long2ObjectOpenHashMap<z.x> chunks = new Long2ObjectOpenHashMap();

   void put(long var1, z.x var3) {
      this.chunks.put(var1, var3);
   }

   z.x get(long var1) {
      return (z.x)this.chunks.get(var1);
   }

   boolean has(long var1) {
      return this.chunks.containsKey(var1);
   }

   int size() {
      return this.chunks.size();
   }

   boolean removeIf(LongPredicate var1) {
      return this.chunks.keySet().removeIf(var1);
   }

   void clear() {
      this.chunks.clear();
   }

   LongOpenHashSet stood(int var1, int var2, int var3, int var4, int var5, LongPredicate var6) {
      int var7 = 2 * (var3 + var4) + 1;
      int var8 = var7 + 1;
      int var9 = var1 - var3 - var4;
      int var10 = var2 - var3 - var4;
      byte var11 = 7;
      int[][] var12 = new int[var11][];
      int[][] var13 = new int[var11][];
      boolean[] var14 = new boolean[var7 * var7];
      ObjectIterator var15 = this.chunks.long2ObjectEntrySet().iterator();

      while (var15.hasNext()) {
         Entry var16 = (Entry)var15.next();
         int var17 = x(var16.getLongKey()) - var9;
         int var18 = z(var16.getLongKey()) - var10;
         if (var17 >= 0 && var18 >= 0 && var17 < var7 && var18 < var7) {
            z.x var19 = (z.x)var16.getValue();
            var14[var17 * var7 + var18] = true;

            for (int var20 = 0; var20 < var11; var20++) {
               if (var19.grown[var20] > 0) {
                  (var12[var20] == null ? (var12[var20] = new int[var8 * var8]) : var12[var20])[(var17 + 1) * var8 + var18 + 1] = var19.grown[var20];
               }

               if ((var19.growing >> var20 & 1) != 0) {
                  (var13[var20] == null ? (var13[var20] = new int[var8 * var8]) : var13[var20])[(var17 + 1) * var8 + var18 + 1] = 1;
               }
            }
         }
      }

      int var26 = 2 * var3 + 1;
      int var27 = 2 * var4 + 1;
      int[] var28 = new int[var26 * var26];
      int[] var29 = new int[var26 * var26];

      for (int var30 = 0; var30 < var11; var30++) {
         if (var12[var30] != null) {
            sum(var12[var30], var8);
            if (var13[var30] != null) {
               sum(var13[var30], var8);
            }

            for (int var33 = 0; var33 < var26; var33++) {
               for (int var21 = 0; var21 < var26; var21++) {
                  int var22 = within(var12[var30], var8, var33, var21, var27);
                  if (var22 > 0 && (var13[var30] == null || within(var13[var30], var8, var33, var21, var27) == 0)) {
                     var28[var33 * var26 + var21] = var28[var33 * var26 + var21] + var22;
                     if (var30 == 0) {
                        var29[var33 * var26 + var21] = var22;
                     }
                  }
               }
            }
         }
      }

      for (int var31 = 0; var31 < var28.length; var31++) {
         if (var28[var31] > 0) {
            int var34 = var31 / var26;
            int var36 = var31 % var26;
            if (readAround(var14, var7, var34 + var4, var36 + var4) < 3 || !var6.test(key(var1 - var3 + var34, var2 - var3 + var36))) {
               var28[var31] = 0;
            }
         }
      }

      LongOpenHashSet var32 = new LongOpenHashSet();

      for (int var35 = 0; var35 < var26; var35++) {
         for (int var37 = 0; var37 < var26; var37++) {
            int var38 = var28[var35 * var26 + var37];
            if (var38 != 0) {
               long var23 = key(var1 - var3 + var35, var2 - var3 + var37);
               if (var38 < var5) {
                  z.x var25 = (z.x)this.chunks.get(var23);
                  if (var29[var35 * var26 + var37] == 0 || var25 == null || var25.ground) {
                     continue;
                  }
               }

               if (top(var28, var26, var35, var37, var4)) {
                  var32.add(var23);
               }
            }
         }
      }

      return var32;
   }

   int speaks(long var1, int var3) {
      int var4 = 0;
      int var5 = 0;

      for (int var6 = x(var1) - var3; var6 <= x(var1) + var3; var6++) {
         for (int var7 = z(var1) - var3; var7 <= z(var1) + var3; var7++) {
            z.x var8 = (z.x)this.chunks.get(key(var6, var7));
            if (var8 != null) {
               var5 |= var8.growing;

               for (int var9 = 0; var9 < var8.grown.length; var9++) {
                  var4 |= var8.grown[var9] > 0 ? 1 << var9 : 0;
               }
            }
         }
      }

      return var4 & ~var5;
   }

   private static void sum(int[] var0, int var1) {
      for (int var2 = 1; var2 < var1; var2++) {
         int var3 = 0;

         for (int var4 = 1; var4 < var1; var4++) {
            var3 += var0[var2 * var1 + var4];
            var0[var2 * var1 + var4] = var0[(var2 - 1) * var1 + var4] + var3;
         }
      }
   }

   private static int within(int[] var0, int var1, int var2, int var3, int var4) {
      return var0[(var2 + var4) * var1 + var3 + var4] - var0[var2 * var1 + var3 + var4] - var0[(var2 + var4) * var1 + var3] + var0[var2 * var1 + var3];
   }

   private static boolean top(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = var0[var2 * var1 + var3];

      for (int var6 = Math.max(0, var2 - var4); var6 <= Math.min(var1 - 1, var2 + var4); var6++) {
         for (int var7 = Math.max(0, var3 - var4); var7 <= Math.min(var1 - 1, var3 + var4); var7++) {
            if (var0[var6 * var1 + var7] > var5) {
               return false;
            }
         }
      }

      return true;
   }

   private static int readAround(boolean[] var0, int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < 9; var5++) {
         var4 += var5 != 4 && var0[(var2 + var5 % 3 - 1) * var1 + var3 + var5 / 3 - 1] ? 1 : 0;
      }

      return var4;
   }

   static List<z.q> places(LongOpenHashSet var0) {
      ArrayList var1 = new ArrayList();
      LongOpenHashSet var2 = new LongOpenHashSet(var0);

      while (!var2.isEmpty()) {
         LongArrayList var3 = new LongArrayList();
         var3.add(var2.iterator().nextLong());
         var2.remove(var3.getLong(0));
         double var4 = 0.0;
         double var6 = 0.0;

         for (int var8 = 0; var8 < var3.size(); var8++) {
            int var9 = x(var3.getLong(var8));
            int var10 = z(var3.getLong(var8));
            var4 += var9 * 16 + 8;
            var6 += var10 * 16 + 8;

            for (int var11 = 0; var11 < 9; var11++) {
               long var12 = key(var9 + var11 % 3 - 1, var10 + var11 / 3 - 1);
               if (var2.remove(var12)) {
                  var3.add(var12);
               }
            }
         }

         var4 /= var3.size();
         var6 /= var3.size();
         long var25 = key((int)Math.floor(var4) >> 4, (int)Math.floor(var6) >> 4);
         if (!var0.contains(var25)) {
            double var26 = Double.MAX_VALUE;
            double var27 = var4;
            double var14 = var6;

            for (int var16 = 0; var16 < var3.size(); var16++) {
               double var17 = x(var3.getLong(var16)) * 16 + 8;
               double var19 = z(var3.getLong(var16)) * 16 + 8;
               double var21 = (var17 - var27) * (var17 - var27) + (var19 - var14) * (var19 - var14);
               if (var21 < var26) {
                  var26 = var21;
                  var25 = var3.getLong(var16);
                  var4 = var17;
                  var6 = var19;
               }
            }
         }

         var1.add(new z.q(var4, var6, var25, var3));
      }

      return var1;
   }

   static long key(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   static int x(long var0) {
      return (int)var0;
   }

   static int z(long var0) {
      return (int)(var0 >>> 32);
   }

   record q(double x, double z, long middle, LongArrayList all) {
      int chunks() {
         return this.all.size();
      }

      List<s.t> rects() {
         return b.rects(this.all);
      }
   }

   record x(int[] grown, int growing, boolean ground) {
   }
}
