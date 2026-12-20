package dev.uwuclient.qe;

import it.unimi.dsi.fastutil.longs.Long2LongLinkedOpenHashMap;

final class h {
   private static final int MOST = 120000;
   private final Long2LongLinkedOpenHashMap seen = new Long2LongLinkedOpenHashMap();
   private String world = "";

   void world(String var1) {
      if (!var1.equals(this.world)) {
         this.world = var1;
         this.seen.clear();
      }
   }

   static long bit(int var0, int var1, int var2) {
      return 1L << var1 * 16 + var2 * 4 + var0;
   }

   void add(h.g var1) {
      if (var1.cubes != 0L) {
         long var2 = z.key(var1.x, var1.layer, var1.z);
         this.seen.putAndMoveToLast(var2, this.seen.get(var2) | var1.cubes);
         if (this.seen.size() > 120000) {
            this.seen.removeFirstLong();
         }
      }
   }

   boolean has(int var1, int var2, int var3) {
      long var4 = this.seen.get(z.key(var1 >> 2, var2, var3 >> 2));
      long var6 = 281479271743489L * bit(var1 & 3, 0, var3 & 3);
      return (var4 & var6) == var6;
   }

   boolean complete(int var1, int var2, int var3) {
      return this.seen.get(z.key(var1, var2, var3)) == -1L;
   }

   boolean caveCell(int var1, int var2, int var3) {
      int var4 = var1 * 2;
      int var5 = var3 * 2;
      return this.has(var4, var2, var5) && this.has(var4 + 1, var2, var5) && this.has(var4, var2, var5 + 1) && this.has(var4 + 1, var2, var5 + 1);
   }

   int size() {
      return this.seen.size();
   }

   record g(int x, int layer, int z, long cubes) {
   }
}
