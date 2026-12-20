package dev.uwuclient.ol;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.Arrays;
import java.util.List;

final class v {
   static final int WORDS = 3;
   static final int FAR = 31;
   static final int NEAR = 4;
   static final int SETTLE = 18;
   private static final int NATURAL = 0;
   private static final int DUG = 1;
   private static final int WATER = 2;
   private static final int LAVA = 3;
   private static final int[] LEVEL = new int[]{0, 3, 5, 8, 10, 12, 13, 14, 15};
   final int originX;
   final int originZ;
   final int[] words;
   final int count;
   final int small;
   final boolean unsettled;

   private v(int var1, int var2, int[] var3, int var4, int var5, boolean var6) {
      this.originX = var1;
      this.originZ = var2;
      this.words = var3;
      this.count = var4;
      this.small = var5;
      this.unsettled = var6;
   }

   interface j {
      int unseen(int var1, int var2);
   }

   static final class s {
      private int[] words = new int[12288];
      private int n;
      private int tick;
      private boolean unsettled;
      private final Long2IntOpenHashMap dugAt = new Long2IntOpenHashMap();

      s() {
         this.dugAt.defaultReturnValue(Integer.MIN_VALUE);
      }

      v write(m var1, int var2, int var3, List<int[]> var4, int var5, int var6, v.j var7, int var8, int var9) {
         this.n = 0;
         this.tick = var8;
         this.unsettled = false;
         int var10 = var2 - 32 << 4;
         int var11 = var3 - 32 << 4;
         this.dug(var4, var5 - var10, var6 - var11, var5, var6, var7);
         int var12 = this.n;
         if (var1 != null) {
            this.small(var1, var2, var3, var7);
            var12 = this.n;
            this.large(var1, var2, var3, var7);
         }

         int var13 = Math.min(this.n / 3, var9);
         return new v(var10, var11, Arrays.copyOf(this.words, var13 * 3), var13, Math.min(var12 / 3, var13), this.unsettled);
      }

      private void add(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
         if (this.n + 3 > this.words.length) {
            this.words = Arrays.copyOf(this.words, this.words.length * 2);
         }

         boolean var11 = this.tick - var7 > 18;
         this.unsettled |= !var11;
         this.words[this.n++] = var1 & 1023 | (var3 & 1023) << 10 | (var2 & 0xFF) << 20 | var4;
         this.words[this.n++] = var5 | (var6 & 0xFF) << 4 | (var11 ? 4096 : 0) | (var10 ? 8192 : 0) | (var7 & 65535) << 16;
         this.words[this.n++] = var8 | var9 << 24;
      }

      private void dug(List<int[]> var1, int var2, int var3, int var4, int var5, v.j var6) {
         Long2IntOpenHashMap var7 = new Long2IntOpenHashMap();

         for (int[] var9 : var1) {
            for (byte var10 = 0; var10 < var9.length; var10 += 2) {
               int var11 = var9[var10];
               int var12 = var11 & 511;
               int var13 = var11 >> 9 & 511;
               int var14 = var11 >> 18;
               long var15 = (long)(var4 + var12 & 67108863) << 34 | (long)(var5 + var13 & 67108863) << 8 | var14;
               int var17 = this.dugAt.get(var15);
               if (var17 == Integer.MIN_VALUE) {
                  var17 = this.tick;
               }

               var7.put(var15, var17);
               this.add(
                  var12 + var2,
                  var14,
                  var13 + var3,
                  -1879048192,
                  11,
                  var9[var10 + 1],
                  var17,
                  0,
                  255,
                  (var6.unseen(var4 + var12 >> 4, var5 + var13 >> 4) >> (var14 >> 4) & 1) != 0
               );
            }
         }

         this.dugAt.clear();
         this.dugAt.putAll(var7);
      }

      private void small(m var1, int var2, int var3, v.j var4) {
         int var5 = var1.side();
         int var6 = var5 * var5;

         for (int var7 = -4; var7 <= 4; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               y var9 = var1.chunk(var8, var7);
               if (var9 != null) {
                  if (var9.born == Integer.MIN_VALUE) {
                     var9.born = this.tick;
                  }

                  int var10 = var4.unseen(var2 + var8, var3 + var7);

                  for (int var11 = 0; var11 < 512; var11++) {
                     if (var9.open[var11] != 0) {
                        int var12 = var1.at(var8, var7, var11);
                        if (var1.lit[var12]) {
                           short var13 = var9.spot[var11];
                           byte var14 = var9.room[var11];
                           int var15 = var1.roomAt(var12 - 1) - var1.roomAt(var12 + 1);
                           int var16 = var1.roomAt(var12 - var5) - var1.roomAt(var12 + var5);
                           int var17 = (var11 >> 4 > 0 ? var1.roomAt(var12 - var6) : var14) - (var11 >> 4 < 31 ? var1.roomAt(var12 + var6) : var14);
                           this.add(
                              32 + var8 << 4 | var13 & 15,
                              var13 >> 8,
                              32 + var7 << 4 | var13 >> 4 & 15,
                              kind(var9.kind[var11]) << 28,
                              v.LEVEL[var14],
                              0,
                              var9.born,
                              flow(var15, var17, var16),
                              Math.min(255, (var9.open[var11] & 255) * 4),
                              (var10 >> (var11 >> 6) & 1) != 0
                           );
                        }
                     }
                  }
               }
            }
         }
      }

      private void large(m var1, int var2, int var3, v.j var4) {
         int var5 = var1.radius() - 1;

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               y var8 = var1.chunk(var7, var6);
               if (var8 != null) {
                  if (var8.born == Integer.MIN_VALUE) {
                     var8.born = this.tick;
                  }

                  int var9 = var4.unseen(var2 + var7, var3 + var6);

                  for (byte var10 = 0; var10 < 32; var10 += 2) {
                     for (int var11 = 0; var11 < 4; var11++) {
                        byte var12 = 0;
                        int var13 = 0;
                        int var14 = 0;
                        int var15 = 0;
                        int var16 = 0;
                        byte var17 = 0;
                        byte var18 = 0;

                        for (int var19 = 0; var19 < 8; var19++) {
                           int var20 = y.index((var11 & 1) * 2 + (var19 & 1), var10 + (var19 >> 2), (var11 >> 1) * 2 + (var19 >> 1 & 1));
                           byte var21 = var8.open[var20];
                           if (var21 != 0 && var1.lit[var1.at(var7, var6, var20)]) {
                              short var22 = var8.spot[var20];
                              var12 += var21;
                              var13 += (var22 & 15) * var21;
                              var15 += (var22 >> 4 & 15) * var21;
                              var14 += (var22 >> 8) * var21;
                              var16 = Math.max(var16, var8.room[var20]);
                              var17 += var8.kind[var20] == 2 ? var21 : 0;
                              var18 += var8.kind[var20] == 3 ? var21 : 0;
                           }
                        }

                        if (var12 >= 24) {
                           int var23 = var17 * 2 > var12 ? 2 : (var18 * 2 > var12 ? 3 : 0);
                           this.add(
                              32 + var7 << 4 | var13 / var12,
                              var14 / var12,
                              32 + var6 << 4 | var15 / var12,
                              var23 << 28 | 1073741824,
                              v.LEVEL[var16],
                              0,
                              var8.born,
                              0,
                              Math.min(255, var12 / 2),
                              (var9 >> (var10 >> 2) & 1) != 0
                           );
                        }
                     }
                  }
               }
            }
         }
      }

      private static int kind(byte var0) {
         return var0 == 2 ? 2 : (var0 == 3 ? 3 : 0);
      }

      private static int flow(int var0, int var1, int var2) {
         double var3 = Math.sqrt(var0 * var0 + var1 * var1 + var2 * var2);
         return var3 < 0.5
            ? 0
            : (int)Math.round(var0 * 127.0 / var3) & 0xFF
               | ((int)Math.round(var1 * 127.0 / var3) & 0xFF) << 8
               | ((int)Math.round(var2 * 127.0 / var3) & 0xFF) << 16;
      }
   }
}
