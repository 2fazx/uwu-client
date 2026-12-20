package dev.uwuclient.ol;

import java.util.Arrays;

final class j {
   final int radius;
   final int wide;
   final long[] open;
   final long[] solid;
   final long[] dug;
   final long[] lava;
   final long[] shaft;
   final long[] hall;
   int originX;
   int originZ;
   int base;
   boolean compared;
   int dugBlocks;
   private final int[] blank;
   private final int[] veil;
   private final int side;
   boolean veiled;
   private static final int REACH = 16;

   j(int var1) {
      this.radius = var1;
      this.wide = 2 * var1 + 1 << 4;
      int var2 = this.wide * this.wide * 2;
      this.open = new long[var2];
      this.solid = new long[var2];
      this.dug = new long[var2];
      this.lava = new long[var2];
      this.shaft = new long[var2];
      this.hall = new long[var2];
      this.side = this.wide >> 2;
      this.blank = new int[this.side * this.side];
      this.veil = new int[this.side * this.side];
   }

   void load(j.h var1, int var2, int var3, boolean var4) {
      this.originX = var2 - this.radius << 4;
      this.originZ = var3 - this.radius << 4;
      this.compared = var4;
      this.dugBlocks = 0;
      boolean var5 = false;

      for (int var6 = 0; var6 <= 2 * this.radius; var6++) {
         for (int var7 = 0; var7 <= 2 * this.radius; var7++) {
            k var8 = var1.server(var2 - this.radius + var7, var3 - this.radius + var6);
            k var9 = var4 && var8 != null ? var1.seed(var8.cx, var8.cz) : null;
            if (var8 != null) {
               this.base = var8.base;
            }

            var5 |= this.cubes(var8, var9, var7 << 2, var6 << 2);

            for (int var10 = 0; var10 < 256; var10++) {
               int var11 = var8 == null ? 0 : (var9 == null ? var8.cover[var10] : Math.min(var8.cover[var10], var9.cover[var10]));
               int var12 = (((var6 << 4) + (var10 >> 4)) * this.wide + (var7 << 4) + (var10 & 15)) * 2;

               for (int var13 = 0; var13 < 2; var12++) {
                  if (var8 != null && (!var4 || var9 != null)) {
                     int var14 = (var10 << 1) + var13;
                     long var15 = ~var8.hiddenMask(var13);
                     long var17 = k.under(var11, var13) & var15;
                     this.open[var12] = (var8.air[var14] | var8.water[var14]) & var17;
                     this.solid[var12] = ~var8.any(var10, var13) & var15;
                     this.lava[var12] = var8.lava[var14];
                     this.shaft[var12] = var8.shaft[var14];
                     this.hall[var12] = var8.hall[var14];
                     long var19 = var9 == null ? 0L : var8.air[var14] & var17 & ~var9.any(var10, var13) & ~var8.hall[var14];
                     this.dug[var12] = var19;
                     this.dugBlocks = this.dugBlocks + Long.bitCount(var19);
                  } else {
                     this.open[var12] = this.solid[var12] = this.dug[var12] = this.lava[var12] = this.shaft[var12] = this.hall[var12] = 0L;
                  }

                  var13++;
               }
            }
         }
      }

      this.veiled = var5;
      if (var5) {
         this.unveil();
      }
   }

   boolean bare(int var1, int var2, int var3) {
      return (this.blank[(var3 >> 2) * this.side + (var1 >> 2)] >>> (var2 >> 2) & 1) != 0;
   }

   double bare(int[] var1) {
      int var2 = 0;

      for (int var6 : var1) {
         var2 += this.bare(var6 & 511, var6 >> 18, var6 >> 9 & 511) ? 1 : 0;
      }

      return var1.length == 0 ? 0.0 : (double)var2 / var1.length;
   }

   private boolean cubes(k var1, k var2, int var3, int var4) {
      int var5 = 0;

      for (int var6 = 0; var1 != null && var6 < 8; var6++) {
         if ((var1.hidden >> var6 & 1) != 0 && (var2 == null || rocky(var2, var6))) {
            var5 |= 15 << (var6 << 2);
         }
      }

      for (int var14 = 0; var14 < 4; var14++) {
         for (int var7 = 0; var7 < 4; var7++) {
            long var8 = 0L;
            long var10 = 0L;

            for (int var12 = 0; var1 != null && var12 < 16; var12++) {
               int var13 = ((var14 << 2) + (var12 >> 2) << 4 | (var7 << 2) + (var12 & 3)) << 1;
               var8 |= ~var1.air[var13] | var1.hall[var13] | var1.shaft[var13];
               var10 |= ~var1.air[var13 + 1] | var1.hall[var13 + 1] | var1.shaft[var13 + 1];
            }

            int var15 = (var4 + var14) * this.side + var3 + var7;
            this.blank[var15] = var1 == null ? 0 : empty(var8) | empty(var10) << 16;
            this.veil[var15] = var5;
         }
      }

      return var5 != 0;
   }

   private static boolean rocky(k var0, int var1) {
      long var2 = 65535L << ((var1 & 3) << 4);
      int var4 = 0;

      for (byte var5 = 0; var5 < 256; var5 += 5) {
         var4 += 16 - Long.bitCount(var0.any(var5, var1 >> 2) & var2);
      }

      return var4 > 80;
   }

   private static int empty(long var0) {
      int var2 = 0;

      for (int var3 = 0; var3 < 16; var3++) {
         if ((var0 >>> (var3 << 2) & 15L) == 0L) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   private void unveil() {
      boolean var1 = true;

      while (var1) {
         var1 = false;

         for (int var2 = 0; var2 < this.veil.length; var2++) {
            var1 |= this.spread(var2);
         }

         for (int var8 = this.veil.length - 1; var8 >= 0; var8--) {
            var1 |= this.spread(var8);
         }
      }

      this.dugBlocks = 0;

      for (int var7 = 0; var7 < this.wide * this.wide; var7++) {
         int var9 = this.veil[(var7 / this.wide >> 2) * this.side + (var7 % this.wide >> 2)];
         long var3 = ~fours(var9 & 65535);
         long var5 = ~fours(var9 >>> 16);
         this.open[var7 * 2] = this.open[var7 * 2] & var3;
         this.open[var7 * 2 + 1] = this.open[var7 * 2 + 1] & var5;
         this.dug[var7 * 2] = this.dug[var7 * 2] & var3;
         this.dug[var7 * 2 + 1] = this.dug[var7 * 2 + 1] & var5;
         this.dugBlocks = this.dugBlocks + Long.bitCount(this.dug[var7 * 2]) + Long.bitCount(this.dug[var7 * 2 + 1]);
      }
   }

   private boolean spread(int var1) {
      int var2 = this.veil[var1];
      int var3 = var1 % this.side;
      int var4 = this.blank[var1];
      int var5 = var2;
      if (var3 > 0) {
         var5 = var2 | this.veil[var1 - 1];
      }

      if (var3 < this.side - 1) {
         var5 |= this.veil[var1 + 1];
      }

      if (var1 >= this.side) {
         var5 |= this.veil[var1 - this.side];
      }

      if (var1 < this.veil.length - this.side) {
         var5 |= this.veil[var1 + this.side];
      }

      var5 = var5 & var4 | var2;

      for (int var6 = 0; var6 != var5; var5 |= (var5 << 1 | var5 >>> 1) & var4) {
         var6 = var5;
      }

      this.veil[var1] = var5;
      return var5 != var2;
   }

   private static long fours(int var0) {
      long var1 = 0L;

      for (int var3 = 0; var3 < 16; var3++) {
         var1 |= (var0 >> var3 & 1) == 0 ? 0L : 15L << (var3 << 2);
      }

      return var1;
   }

   int index(int var1, int var2) {
      return (var2 * this.wide + var1) * 2;
   }

   static boolean bit(long[] var0, int var1, int var2) {
      return var2 >= 0 && var2 < 128 && (var0[var1 + (var2 >> 6)] >>> var2 & 1L) != 0L;
   }

   boolean is(long[] var1, int var2, int var3, int var4) {
      return var2 >= 0 && var4 >= 0 && var2 < this.wide && var4 < this.wide && bit(var1, this.index(var2, var4), var3);
   }

   long[] closedIn(long[] var1) {
      int var2 = this.open.length;
      long[][] var3 = new long[6][var2];

      for (byte var4 = 0; var4 < var2; var4 += 2) {
         long var5 = this.solid[var4];
         long var7 = this.solid[var4 + 1];
         long var9 = var5 >>> 1 | var7 << 63;
         long var11 = var7 >>> 1;
         long var13 = var5 << 1;
         long var15 = var7 << 1 | var5 >>> 63;

         for (byte var17 = 1; var17 < 16; var17 <<= 1) {
            var9 |= var9 >>> var17 | var11 << 64 - var17;
            var11 |= var11 >>> var17;
            var15 |= var15 << var17 | var13 >>> 64 - var17;
            var13 |= var13 << var17;
         }

         var3[0][var4] = var9;
         var3[0][var4 + 1] = var11;
         var3[1][var4] = var13;
         var3[1][var4 + 1] = var15;
      }

      this.along(var3[2], 2, true);
      this.along(var3[3], 2, false);
      this.along(var3[4], 2 * this.wide, true);
      this.along(var3[5], 2 * this.wide, false);
      long[] var28 = new long[var2];

      for (int var29 = 0; var29 < var2; var29++) {
         if (var1[var29] != 0L) {
            long var6 = var3[0][var29];
            long var8 = var3[1][var29];
            long var10 = var3[2][var29];
            long var12 = var3[3][var29];
            long var14 = var3[4][var29];
            long var16 = var3[5][var29];
            long var18 = var6 ^ var8 ^ var10;
            long var20 = var6 & var8 | var10 & (var6 ^ var8);
            long var22 = var12 ^ var14 ^ var16;
            long var24 = var12 & var14 | var16 & (var12 ^ var14);
            long var26 = var18 & var22;
            var28[var29] = var1[var29] & (var20 & var24 | var26 & (var20 ^ var24));
         }
      }

      return var28;
   }

   private void along(long[] var1, int var2, boolean var3) {
      int var4 = var1.length;
      if (var3) {
         System.arraycopy(this.solid, var2, var1, 0, var4 - var2);

         for (int var5 = var2; var5 < 16 * var2; var5 <<= 1) {
            for (int var6 = 0; var6 + var5 < var4; var6++) {
               var1[var6] |= var1[var6 + var5];
            }
         }
      } else {
         Arrays.fill(var1, 0, var2, 0L);
         System.arraycopy(this.solid, 0, var1, var2, var4 - var2);

         for (int var7 = var2; var7 < 16 * var2; var7 <<= 1) {
            for (int var8 = var4 - 1; var8 - var7 >= 0; var8--) {
               var1[var8] |= var1[var8 - var7];
            }
         }
      }
   }

   interface h {
      k server(int var1, int var2);

      k seed(int var1, int var2);
   }
}
