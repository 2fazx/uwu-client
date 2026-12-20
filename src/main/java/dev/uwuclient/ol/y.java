package dev.uwuclient.ol;

final class y {
   static final int SIDE = 4;
   static final int LAYERS = 32;
   static final int COUNT = 512;
   static final int ROOMIEST = 8;
   static final byte DRY = 0;
   static final byte WATER = 2;
   static final byte LAVA = 3;
   final int cx;
   final int cz;
   final int base;
   final byte[] open = new byte[512];
   final byte[] room = new byte[512];
   final byte[] kind = new byte[512];
   final byte[] flight = new byte[512];
   final byte[] spots = new byte[512];
   final short[] spot = new short[512];
   int born;

   private y(int var1, int var2, int var3) {
      this.cx = var1;
      this.cz = var2;
      this.base = var3;
   }

   static int index(int var0, int var1, int var2) {
      return var1 << 4 | var2 << 2 | var0;
   }

   static final class e {
      private static final int EDGE = 8;
      private static final int W = 32;
      private final long[] all = new long[2048];
      private final long[] dry = new long[2048];
      private final long[] across = new long[2048];
      private final long[] next = new long[2048];

      y make(k[] var1) {
         k var2 = var1[4];
         y var3 = new y(var2.cx, var2.cz, var2.base);

         for (int var4 = 0; var4 < 32; var4++) {
            for (int var5 = 0; var5 < 32; var5++) {
               int var6 = var5 - 8;
               int var7 = var4 - 8;
               k var8 = var1[((var7 >> 4) + 1) * 3 + (var6 >> 4) + 1];
               int var9 = (var7 & 15) << 4 | var6 & 15;
               int var10 = (var4 * 32 + var5) * 2;

               for (int var11 = 0; var11 < 2; var11++) {
                  this.all[var10 + var11] = var8 == null ? 0L : var8.caves(var9, var11);
                  this.dry[var10 + var11] = var8 == null ? 0L : var8.dry(var9, var11);
               }
            }
         }

         this.kinds(var2, var3);
         this.shave(this.all, var3, var3.room, var3.spot);
         this.shave(this.dry, var3, var3.flight, null);
         return var3;
      }

      private void kinds(k var1, y var2) {
         for (int var3 = 0; var3 < 512; var3++) {
            int var4 = var3 & 3;
            int var5 = var3 >> 2 & 3;
            int var6 = (var3 >> 4) * 4;
            int var7 = var6 >> 6;
            long var8 = 15L << var6;
            int var10 = 0;
            int var11 = 0;
            int var12 = 0;

            for (int var13 = 0; var13 < 16; var13++) {
               int var14 = (var5 << 2) + (var13 >> 2) << 4 | (var4 << 2) + (var13 & 3);
               int var15 = (var14 << 1) + var7;
               long var16 = var8 & k.under(var1.cover[var14], var7);
               var10 += Long.bitCount(var1.air[var15] & var16);
               var11 += Long.bitCount(var1.water[var15] & var16);
               var12 += Long.bitCount(var1.lava[var15] & var16);
            }

            var2.open[var3] = (byte)(var10 + var11 + var12);
            var2.kind[var3] = (byte)(var10 >= var11 + var12 ? 0 : (var11 >= var12 ? 2 : 3));
         }
      }

      private void shave(long[] var1, y var2, byte[] var3, short[] var4) {
         long[] var5 = var1;

         for (int var6 = 1; var6 <= 8; var6++) {
            if (var6 > 1) {
               this.erode(var5, var6 - 1);
               var5 = var1;
            }

            boolean var7 = false;

            for (int var8 = 0; var8 < 512; var8++) {
               if (var6 <= 1 || var3[var8] >= var6 - 1) {
                  int var9 = 8 + (var8 & 3) * 4;
                  int var10 = 8 + (var8 >> 2 & 3) * 4;
                  int var11 = (var8 >> 4) * 4;
                  int var12 = var11 >> 6;
                  int var13 = Integer.MAX_VALUE;
                  int var14 = 0;
                  int var15 = 0;

                  for (int var16 = 0; var16 < 16; var16++) {
                     int var17 = var9 + (var16 & 3);
                     int var18 = var10 + (var16 >> 2);
                     long var19 = var5[(var18 * 32 + var17) * 2 + var12] >>> var11 & 15L;

                     while (var19 != 0L) {
                        int var21 = Long.numberOfTrailingZeros(var19);
                        var19 &= var19 - 1L;
                        var15++;
                        int var22 = 2 * (var16 & 3) - 3;
                        int var23 = 2 * (var16 >> 2) - 3;
                        int var24 = 2 * var21 - 3;
                        int var25 = var22 * var22 + var24 * var24 + var23 * var23;
                        if (var25 < var13) {
                           var13 = var25;
                           var14 = var17 - 8 | var18 - 8 << 4 | var11 + var21 << 8;
                        }
                     }
                  }

                  if (var15 > 0) {
                     var7 = true;
                     var3[var8] = (byte)var6;
                     if (var4 != null) {
                        var4[var8] = (short)var14;
                     } else if (var6 == 2) {
                        var2.spots[var8] = (byte)var15;
                     }
                  }
               }
            }

            if (!var7) {
               return;
            }
         }
      }

      private void erode(long[] var1, int var2) {
         int var3 = var2;
         int var4 = 32 - var2;

         for (int var5 = var2 - 1; var5 < var4 + 1; var5++) {
            for (int var6 = var3; var6 < var4; var6++) {
               int var7 = (var5 * 32 + var6) * 2;
               this.across[var7] = var1[var7 - 2] & var1[var7] & var1[var7 + 2];
               this.across[var7 + 1] = var1[var7 - 1] & var1[var7 + 1] & var1[var7 + 3];
            }
         }

         for (int var12 = var3; var12 < var4; var12++) {
            for (int var14 = var3; var14 < var4; var14++) {
               int var15 = (var12 * 32 + var14) * 2;
               long var8 = this.across[var15 - 64] & this.across[var15] & this.across[var15 + 64];
               long var10 = this.across[var15 + 1 - 64] & this.across[var15 + 1] & this.across[var15 + 1 + 64];
               this.next[var15] = var8 & var8 << 1 & (var8 >>> 1 | var10 << 63);
               this.next[var15 + 1] = var10 & (var10 << 1 | var8 >>> 63) & var10 >>> 1;
            }
         }

         for (int var13 = var3; var13 < var4; var13++) {
            System.arraycopy(this.next, (var13 * 32 + var3) * 2, var1, (var13 * 32 + var3) * 2, (var4 - var3) * 2);
         }
      }
   }
}
