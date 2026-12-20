package dev.uwuclient.ol;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_1923;

final class m {
   private static final int[] RATINGS = new int[]{60, 250, 800, 2500, 8000, 25000, 80000};
   static final int BEST = 7;
   private static final int POCKET = 160;
   private final int radius;
   private final int side;
   private final y[] chunks;
   final boolean[] lit;
   private final int[] stack;
   private final byte[] seen;
   private int originX;
   private int originZ;

   m(int var1) {
      this.radius = var1;
      this.side = (2 * var1 + 1) * 4;
      this.chunks = new y[(2 * var1 + 1) * (2 * var1 + 1)];
      int var2 = this.side * this.side * 32;
      this.lit = new boolean[var2];
      this.seen = new byte[var2];
      this.stack = new int[var2];
   }

   int radius() {
      return this.radius;
   }

   y chunk(int var1, int var2) {
      return this.chunks[(var2 + this.radius) * (2 * this.radius + 1) + var1 + this.radius];
   }

   int at(int var1, int var2, int var3) {
      int var4 = (var1 + this.radius) * 4 + (var3 & 3);
      int var5 = (var2 + this.radius) * 4 + (var3 >> 2 & 3);
      return ((var3 >> 4) * this.side + var5) * this.side + var4;
   }

   private y cellsAt(int var1) {
      int var2 = var1 % this.side;
      int var3 = var1 / this.side % this.side;
      return this.chunks[(var3 >> 2) * (2 * this.radius + 1) + (var2 >> 2)];
   }

   private int cellOf(int var1) {
      int var2 = var1 % this.side;
      int var3 = var1 / this.side % this.side;
      int var4 = var1 / (this.side * this.side);
      return var4 << 4 | (var3 & 3) << 2 | var2 & 3;
   }

   int roomAt(int var1) {
      y var2 = this.cellsAt(var1);
      return var2 == null ? 0 : var2.room[this.cellOf(var1)];
   }

   int side() {
      return this.side;
   }

   List<m.b> look(Long2ObjectMap<y> var1, int var2, int var3) {
      int var4 = 2 * this.radius + 1;
      this.originX = var2 - this.radius << 4;
      this.originZ = var3 - this.radius << 4;

      for (int var5 = 0; var5 < var4; var5++) {
         for (int var6 = 0; var6 < var4; var6++) {
            this.chunks[var5 * var4 + var6] = (y)var1.get(class_1923.method_8331(var2 - this.radius + var6, var3 - this.radius + var5));
         }
      }

      Arrays.fill(this.lit, false);
      Arrays.fill(this.seen, (byte)0);
      ArrayList<m.b> var8 = new ArrayList<>();

      for (int var9 = 0; var9 < this.seen.length; var9++) {
         if ((this.seen[var9] & 1) == 0) {
            this.pocket(var9);
         }

         if ((this.seen[var9] & 2) == 0) {
            m.b var7 = this.cave(var9);
            if (var7 != null) {
               var8.add(var7);
            }
         }
      }

      var8.sort((var0, var1x) -> Integer.compare(var1x.spots, var0.spots));
      return var8;
   }

   private void pocket(int var1) {
      if (this.value(var1, false) <= 0) {
         this.seen[var1] = (byte)(this.seen[var1] | 1);
      } else {
         int var2 = this.flood(var1, 1, false);
         byte var3 = 0;
         boolean var4 = false;

         for (int var5 = 0; var5 < var2; var5++) {
            int var6 = this.stack[var5];
            var3 += this.cellsAt(var6).open[this.cellOf(var6)];
            int var7 = var6 % this.side;
            int var8 = var6 / this.side % this.side;
            var4 |= var7 == 0 || var8 == 0 || var7 == this.side - 1 || var8 == this.side - 1;
         }

         if (var3 >= 160 || var4) {
            for (int var9 = 0; var9 < var2; var9++) {
               this.lit[this.stack[var9]] = true;
            }
         }
      }
   }

   private int value(int var1, boolean var2) {
      y var3 = this.cellsAt(var1);
      if (var3 == null) {
         return 0;
      } else {
         int var4 = this.cellOf(var1);
         return var2 ? var3.flight[var4] - 2 : var3.open[var4];
      }
   }

   private int flood(int var1, int var2, boolean var3) {
      int var4 = 1;
      this.stack[0] = var1;
      this.seen[var1] = (byte)(this.seen[var1] | (byte)var2);
      int var5 = this.side * this.side;

      for (int var6 = 0; var6 < var4; var6++) {
         int var7 = this.stack[var6];
         int var8 = var7 % this.side;
         int var9 = var7 / this.side % this.side;
         int var10 = var7 / var5;

         for (int var11 = 0; var11 < 6; var11++) {
            int var12 = switch (var11) {
               case 0 -> var8 > 0 ? var7 - 1 : -1;
               case 1 -> var8 < this.side - 1 ? var7 + 1 : -1;
               case 2 -> var9 > 0 ? var7 - this.side : -1;
               case 3 -> var9 < this.side - 1 ? var7 + this.side : -1;
               case 4 -> var10 > 0 ? var7 - var5 : -1;
               default -> var10 < 31 ? var7 + var5 : -1;
            };
            if (var12 >= 0 && (this.seen[var12] & var2) == 0 && this.value(var12, var3) > 0) {
               this.seen[var12] = (byte)(this.seen[var12] | (byte)var2);
               this.stack[var4++] = var12;
            }
         }
      }

      return var4;
   }

   private m.b cave(int var1) {
      if (this.value(var1, true) <= 0) {
         this.seen[var1] = (byte)(this.seen[var1] | 2);
         return null;
      } else {
         int var2 = this.flood(var1, 2, true);
         byte var3 = 0;
         int var4 = -1;
         byte var5 = 0;
         byte var6 = 0;
         int var7 = Integer.MAX_VALUE;
         int var8 = 0;
         int var9 = Integer.MAX_VALUE;
         int var10 = 0;
         int var11 = Integer.MAX_VALUE;
         int var12 = 0;

         for (int var13 = 0; var13 < var2; var13++) {
            int var14 = this.stack[var13];
            int var15 = this.cellOf(var14);
            y var16 = this.cellsAt(var14);
            var3 += var16.spots[var15];
            if (var16.flight[var15] > var5 || var16.flight[var15] == var5 && (var16.spots[var15] > var6 || var16.spots[var15] == var6 && var14 < var4)) {
               var5 = var16.flight[var15];
               var6 = var16.spots[var15];
               var4 = var14;
            }

            int var17 = var14 % this.side;
            int var18 = var14 / this.side % this.side;
            int var19 = var14 / (this.side * this.side);
            var7 = Math.min(var7, var17);
            var8 = Math.max(var8, var17);
            var9 = Math.min(var9, var19);
            var10 = Math.max(var10, var19);
            var11 = Math.min(var11, var18);
            var12 = Math.max(var12, var18);
         }

         int var20 = rating(var3);
         if (var20 == 0) {
            return null;
         } else {
            y var21 = this.cellsAt(var4);
            short var22 = var21.spot[this.cellOf(var4)];
            return new m.b(
               (var21.cx << 4) + (var22 & 15) + 0.5,
               var21.base + (var22 >> 8) + 0.5,
               (var21.cz << 4) + (var22 >> 4 & 15) + 0.5,
               var20,
               (var8 - var7 + 1) * 4,
               (var12 - var11 + 1) * 4,
               (var10 - var9 + 1) * 4,
               var21.base + var9 * 4,
               var3
            );
         }
      }
   }

   static int rating(int var0) {
      int var1 = 0;

      while (var1 < 7 && var0 >= RATINGS[var1]) {
         var1++;
      }

      return var1;
   }

   int originX() {
      return this.originX;
   }

   int originZ() {
      return this.originZ;
   }

   record b(double x, double y, double z, int rating, int width, int depth, int height, int floorY, int spots) {
   }
}
