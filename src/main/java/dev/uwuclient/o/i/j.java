package dev.uwuclient.o.i;

import dev.uwuclient.opt.EnumValues;

final class j {
   static final int GRID = 9;
   static final double REGION = 50000.0;
   static final double OFFSET = 225000.0;
   private static final int[][] LAYOUT = new int[][]{
      {82, 5},
      {100, 3},
      {101, 3},
      {102, 3},
      {103, 2},
      {104, 2},
      {105, 2},
      {106, 2},
      {91, 2},
      {83, 5},
      {44, 3},
      {75, 3},
      {42, 3},
      {41, 2},
      {40, 2},
      {39, 2},
      {38, 2},
      {92, 2},
      {84, 5},
      {45, 3},
      {14, 3},
      {13, 3},
      {12, 2},
      {11, 2},
      {10, 2},
      {37, 2},
      {93, 2},
      {85, 5},
      {46, 5},
      {74, 5},
      {3, 3},
      {2, 2},
      {1, 2},
      {25, 2},
      {36, 2},
      {94, 2},
      {86, 4},
      {47, 4},
      {72, 4},
      {71, 4},
      {5, 2},
      {4, 2},
      {24, 2},
      {35, 2},
      {95, 2},
      {87, 4},
      {51, 1},
      {17, 1},
      {9, 0},
      {8, 0},
      {7, 0},
      {23, 0},
      {34, 0},
      {96, 2},
      {88, 4},
      {54, 1},
      {18, 1},
      {61, 0},
      {62, 0},
      {21, 0},
      {22, 0},
      {33, 0},
      {97, 0},
      {89, 0},
      {26, 1},
      {27, 0},
      {28, 0},
      {29, 0},
      {30, 0},
      {59, 0},
      {32, 0},
      {98, 0},
      {90, 0},
      {107, 1},
      {108, 1},
      {109, 1},
      {110, 1},
      {111, 1},
      {112, 1},
      {113, 1},
      {99, 0}
   };
   private static final j.g[] HOSTS = (j.g[])((j.g[])EnumValues.values(j.g.class));
   private static final String[] NUMBERS = new String[LAYOUT.length];

   private j() {
   }

   static double grid(double var0) {
      return (var0 + 225000.0) / 50000.0;
   }

   static int cell(double var0) {
      return (int)Math.floor(grid(var0));
   }

   static boolean inside(int var0, int var1) {
      return var0 >= 0 && var0 < 9 && var1 >= 0 && var1 < 9;
   }

   static int id(int var0, int var1) {
      return inside(var0, var1) ? LAYOUT[var1 * 9 + var0][0] : -1;
   }

   static String number(int var0, int var1) {
      return inside(var0, var1) ? NUMBERS[var1 * 9 + var0] : null;
   }

   static j.g host(int var0, int var1) {
      return inside(var0, var1) ? HOSTS[LAYOUT[var1 * 9 + var0][1]] : null;
   }

   static j.c ahead(double var0, double var2, double var4, double var6) {
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 1.0E-9) {
         return null;
      } else {
         var4 /= var8;
         var6 /= var8;
         double var10 = grid(var0);
         double var12 = grid(var2);
         int var14 = (int)Math.floor(var10);
         int var15 = (int)Math.floor(var12);
         int var16 = id(var14, var15);
         int var17 = var4 > 0.0 ? 1 : -1;
         int var18 = var6 > 0.0 ? 1 : -1;
         double var19 = Math.abs(var4) < 1.0E-9 ? Double.POSITIVE_INFINITY : (var17 > 0 ? var14 + 1 - var10 : var10 - var14) / Math.abs(var4);
         double var21 = Math.abs(var6) < 1.0E-9 ? Double.POSITIVE_INFINITY : (var18 > 0 ? var15 + 1 - var12 : var12 - var15) / Math.abs(var6);
         double var23 = Math.abs(var4) < 1.0E-9 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var4);
         double var25 = Math.abs(var6) < 1.0E-9 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var6);

         for (int var27 = 0; var27 < 100; var27++) {
            double var28;
            if (var19 < var21) {
               var14 += var17;
               var28 = var19;
               var19 += var23;
            } else {
               var15 += var18;
               var28 = var21;
               var21 += var25;
            }

            int var30 = id(var14, var15);
            if (var16 >= 0 && var30 < 0) {
               return new j.c(-1, var28 * 50000.0);
            }

            if (var30 >= 0 && var30 != var16) {
               return new j.c(var30, var28 * 50000.0);
            }

            if (var30 < 0 && away(var14, var15, var17, var18)) {
               return null;
            }
         }

         return null;
      }
   }

   private static boolean away(int var0, int var1, int var2, int var3) {
      boolean var4 = var0 < 0 && var2 < 0 || var0 >= 9 && var2 > 0;
      boolean var5 = var1 < 0 && var3 < 0 || var1 >= 9 && var3 > 0;
      return var4 || var5;
   }

   static {
      for (int var0 = 0; var0 < LAYOUT.length; var0++) {
         NUMBERS[var0] = Integer.toString(LAYOUT[var0][0]);
      }
   }

   record c(int id, double distance) {
   }

   static enum g {
      EU_CENTRAL("EU Central", -3294977),
      EU_WEST("EU West", -7509003),
      NA_EAST("NA East", -7942913),
      NA_WEST("NA West", -11632657),
      ASIA("Asia", -27950),
      OCEANIA("Oceania", -19323);

      final String title;
      final int color;

      private g(String var3, int var4) {
         this.title = var3;
         this.color = var4;
      }
   }
}
