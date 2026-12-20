package dev.uwuclient.c;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import net.minecraft.class_2338;

final class f {
   private static final int[][] ACROSS = new int[][]{{0, 1, 0, 0, 0, 1}, {0, 0, 1, 1, 0, 0}, {1, 0, 0, 0, 1, 0}};
   private static final int[][] ALONG = new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

   private f() {
   }

   static void build(LongArrayList var0, DoubleArrayList var1, DoubleArrayList var2, IntArrayList var3) {
      var1.clear();
      var2.clear();
      var3.clear();
      LongOpenHashSet var4 = new LongOpenHashSet(var0);
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MAX_VALUE;

      for (int var8 = 0; var8 < var0.size(); var8++) {
         long var9 = var0.getLong(var8);
         var5 = Math.min(var5, class_2338.method_10061(var9));
         var6 = Math.min(var6, class_2338.method_10071(var9));
         var7 = Math.min(var7, class_2338.method_10083(var9));
      }

      Long2ObjectOpenHashMap var35 = new Long2ObjectOpenHashMap();
      LongOpenHashSet[] var36 = new LongOpenHashSet[]{new LongOpenHashSet(), new LongOpenHashSet(), new LongOpenHashSet()};

      for (int var10 = 0; var10 < var0.size(); var10++) {
         long var11 = var0.getLong(var10);
         int var13 = class_2338.method_10061(var11);
         int var14 = class_2338.method_10071(var11);
         int var15 = class_2338.method_10083(var11);

         for (int var16 = 0; var16 < 3; var16++) {
            int[] var17 = ACROSS[var16];

            for (int var18 = 0; var18 <= 1; var18++) {
               for (int var19 = 0; var19 <= 1; var19++) {
                  boolean var20 = has(var4, var13, var14, var15, var17, var18 - 1, var19 - 1);
                  boolean var21 = has(var4, var13, var14, var15, var17, var18, var19 - 1);
                  boolean var22 = has(var4, var13, var14, var15, var17, var18 - 1, var19);
                  boolean var23 = has(var4, var13, var14, var15, var17, var18, var19);
                  int var24 = (var20 ? 1 : 0) + (var21 ? 1 : 0) + (var22 ? 1 : 0) + (var23 ? 1 : 0);
                  boolean var25 = var24 == 2 && (var20 && var23 || var21 && var22);
                  if (var24 == 1 || var24 == 3 || var25) {
                     int var26 = var13 + var17[0] * var18 + var17[3] * var19;
                     int var27 = var14 + var17[1] * var18 + var17[4] * var19;
                     int var28 = var15 + var17[2] * var18 + var17[5] * var19;
                     if (var36[var16].add(class_2338.method_10064(var26, var27, var28))) {
                        int var29 = var26 - var5;
                        int var30 = var27 - var6;
                        int var31 = var28 - var7;
                        long var32;
                        int var34;
                        switch (var16) {
                           case 0:
                              var32 = pack(var16, var30, var31);
                              var34 = var29;
                              break;
                           case 1:
                              var32 = pack(var16, var31, var29);
                              var34 = var30;
                              break;
                           default:
                              var32 = pack(var16, var29, var30);
                              var34 = var31;
                        }

                        ((IntArrayList)var35.computeIfAbsent(var32, var0x -> new IntArrayList())).add(var34);
                     }
                  }
               }
            }
         }
      }

      ObjectIterator var37 = var35.long2ObjectEntrySet().iterator();

      while (var37.hasNext()) {
         Entry var39 = (Entry)var37.next();
         long var12 = var39.getLongKey();
         int var42 = (int)(var12 & 3L);
         int var44 = (int)(var12 >>> 2 & 2097151L);
         int var46 = (int)(var12 >>> 23 & 2097151L);
         int[] var48 = ((IntArrayList)var39.getValue()).toIntArray();
         Arrays.sort(var48);
         int var50 = var48[0];
         int var52 = var48[0] + 1;

         for (int var54 = 1; var54 <= var48.length; var54++) {
            if (var54 < var48.length && var48[var54] == var52) {
               var52++;
            } else {
               addLine(var1, var42, var44, var46, var50, var52, var5, var6, var7);
               if (var54 < var48.length) {
                  var50 = var48[var54];
                  var52 = var50 + 1;
               }
            }
         }
      }

      for (int var38 = 0; var38 < var0.size(); var38++) {
         long var40 = var0.getLong(var38);
         int var41 = class_2338.method_10061(var40);
         int var43 = class_2338.method_10071(var40);
         int var45 = class_2338.method_10083(var40);

         for (int var47 = 0; var47 < 3; var47++) {
            for (byte var49 = -1; var49 <= 1; var49 += 2) {
               int[] var51 = ALONG[var47];
               int var53 = var51[0] * var49;
               int var55 = var51[1] * var49;
               int var56 = var51[2] * var49;
               if (!var4.contains(class_2338.method_10064(var41 + var53, var43 + var55, var45 + var56))) {
                  int[] var57 = var47 == 0 ? ALONG[2] : ALONG[0];
                  int[] var58 = var47 == 1 ? ALONG[2] : ALONG[1];
                  double var59 = var41 + (var49 > 0 ? var51[0] : 0);
                  double var60 = var43 + (var49 > 0 ? var51[1] : 0);
                  double var61 = var45 + (var49 > 0 ? var51[2] : 0);
                  var2.add(var59);
                  var2.add(var60);
                  var2.add(var61);
                  var2.add(var59 + var57[0]);
                  var2.add(var60 + var57[1]);
                  var2.add(var61 + var57[2]);
                  var2.add(var59 + var57[0] + var58[0]);
                  var2.add(var60 + var57[1] + var58[1]);
                  var2.add(var61 + var57[2] + var58[2]);
                  var2.add(var59 + var58[0]);
                  var2.add(var60 + var58[1]);
                  var2.add(var61 + var58[2]);
                  int var62 = 0;
                  var62 |= continues(var4, var41 - var58[0], var43 - var58[1], var45 - var58[2], var53, var55, var56) ? 0 : 1;
                  var62 |= continues(var4, var41 + var57[0], var43 + var57[1], var45 + var57[2], var53, var55, var56) ? 0 : 2;
                  var62 |= continues(var4, var41 + var58[0], var43 + var58[1], var45 + var58[2], var53, var55, var56) ? 0 : 4;
                  var62 |= continues(var4, var41 - var57[0], var43 - var57[1], var45 - var57[2], var53, var55, var56) ? 0 : 8;
                  var3.add(var62 | var47 << 4 | (var49 > 0 ? 64 : 0));
               }
            }
         }
      }
   }

   private static boolean has(LongOpenHashSet var0, int var1, int var2, int var3, int[] var4, int var5, int var6) {
      return var0.contains(
         class_2338.method_10064(var1 + var4[0] * var5 + var4[3] * var6, var2 + var4[1] * var5 + var4[4] * var6, var3 + var4[2] * var5 + var4[5] * var6)
      );
   }

   private static boolean continues(LongOpenHashSet var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return var0.contains(class_2338.method_10064(var1, var2, var3)) && !var0.contains(class_2338.method_10064(var1 + var4, var2 + var5, var3 + var6));
   }

   private static long pack(int var0, int var1, int var2) {
      return var0 | (long)var1 << 2 | (long)var2 << 23;
   }

   private static void addLine(DoubleArrayList var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      double var9;
      double var11;
      double var13;
      double var15;
      double var17;
      double var19;
      switch (var1) {
         case 0:
            var9 = var6 + var4;
            var15 = var6 + var5;
            var11 = var17 = var7 + var2;
            var13 = var19 = var8 + var3;
            break;
         case 1:
            var11 = var7 + var4;
            var17 = var7 + var5;
            var13 = var19 = var8 + var2;
            var9 = var15 = var6 + var3;
            break;
         default:
            var13 = var8 + var4;
            var19 = var8 + var5;
            var9 = var15 = var6 + var2;
            var11 = var17 = var7 + var3;
      }

      var0.add(var9);
      var0.add(var11);
      var0.add(var13);
      var0.add(var15);
      var0.add(var17);
      var0.add(var19);
   }
}
