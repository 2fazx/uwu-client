package dev.uwuclient.ol;

final class k {
   static final int HEIGHT = 128;
   static final int WORDS = 2;
   static final int SIZE = 512;
   static final int SECTIONS = 8;
   final int cx;
   final int cz;
   final int base;
   final long[] air = new long[512];
   final long[] water = new long[512];
   final long[] lava = new long[512];
   final long[] shaft;
   final long[] hall;
   private static final long[] NOTHING = new long[512];
   int hidden;
   final byte[] cover = new byte[256];

   k(int var1, int var2, int var3, boolean var4) {
      this.shaft = var4 ? new long[512] : NOTHING;
      this.hall = var4 ? new long[512] : NOTHING;
      this.cx = var1;
      this.cz = var2;
      this.base = var3;
   }

   static int index(int var0, int var1, int var2) {
      return ((var2 << 4 | var0) << 1) + (var1 >> 6);
   }

   static boolean get(long[] var0, int var1, int var2, int var3) {
      return (var0[index(var1, var2, var3)] >>> var2 & 1L) != 0L;
   }

   static void set(long[] var0, int var1, int var2, int var3) {
      var0[index(var1, var2, var3)] |= 1L << var2;
   }

   static void clear(long[] var0, int var1, int var2, int var3) {
      var0[index(var1, var2, var3)] &= ~(1L << var2);
   }

   static long under(int var0, int var1) {
      int var2 = var0 - (var1 << 6);
      return var2 <= 0 ? 0L : (var2 >= 64 ? -1L : (1L << var2) - 1L);
   }

   long any(int var1, int var2) {
      int var3 = (var1 << 1) + var2;
      return this.air[var3] | this.water[var3] | this.lava[var3];
   }

   long caves(int var1, int var2) {
      int var3 = (var1 << 1) + var2;
      return (this.air[var3] | this.water[var3] | this.lava[var3]) & under(this.cover[var1], var2) & ~this.hiddenMask(var2);
   }

   long dry(int var1, int var2) {
      return this.air[(var1 << 1) + var2] & under(this.cover[var1], var2) & ~this.hiddenMask(var2);
   }

   long hiddenMask(int var1) {
      if (this.hidden == 0) {
         return 0L;
      } else {
         int var2 = this.hidden >> (var1 << 2) & 15;
         long var3 = 0L;

         for (int var5 = 0; var5 < 4; var5++) {
            if ((var2 >> var5 & 1) != 0) {
               var3 |= 65535L << (var5 << 4);
            }
         }

         return var3;
      }
   }
}
