package dev.uwuclient.o4;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class o {
   public static final int GRID = 36;
   public static final int SQUARE = 12500;
   public static final int HALF = 225000;
   private static final int[][][] CELLS = new int[][][]{
      {
            {12, 20, 14, 24},
            {14, 20, 16, 24},
            {16, 20, 18, 24},
            {18, 20, 20, 24},
            {20, 20, 22, 24},
            {22, 20, 24, 22},
            {26, 20, 28, 24},
            {28, 20, 30, 24},
            {30, 20, 32, 22},
            {22, 22, 24, 24},
            {24, 22, 25, 24},
            {25, 22, 26, 24},
            {12, 24, 14, 28},
            {14, 24, 16, 28},
            {16, 24, 18, 28},
            {18, 24, 20, 28},
            {20, 24, 22, 28},
            {22, 24, 24, 28},
            {24, 24, 26, 28},
            {26, 24, 28, 26},
            {28, 24, 30, 26},
            {30, 24, 32, 28},
            {26, 26, 28, 28},
            {0, 28, 4, 29},
            {8, 28, 10, 30},
            {10, 28, 12, 32},
            {12, 28, 14, 30},
            {14, 28, 16, 30},
            {16, 28, 18, 30},
            {18, 28, 20, 30},
            {20, 28, 22, 30},
            {22, 28, 24, 30},
            {24, 28, 26, 30},
            {26, 28, 28, 32},
            {28, 28, 30, 30},
            {30, 28, 32, 30},
            {32, 28, 34, 30},
            {0, 29, 4, 30},
            {0, 30, 2, 32},
            {2, 30, 4, 32},
            {16, 30, 18, 32},
            {18, 30, 20, 32},
            {22, 30, 24, 32},
            {24, 30, 26, 32},
            {32, 30, 34, 32},
            {34, 30, 36, 32},
            {0, 32, 2, 34},
            {28, 32, 30, 36},
            {32, 32, 34, 36},
            {0, 34, 4, 36},
            {30, 34, 32, 36},
            {34, 34, 36, 36}
      },
      {
            {4, 20, 6, 24},
            {6, 20, 8, 24},
            {8, 20, 10, 24},
            {10, 20, 12, 24},
            {4, 24, 6, 28},
            {6, 24, 8, 28},
            {8, 24, 10, 28},
            {10, 24, 12, 28},
            {4, 28, 6, 32},
            {6, 28, 8, 32},
            {4, 32, 6, 36},
            {6, 32, 8, 34},
            {8, 32, 10, 34},
            {10, 32, 12, 34},
            {12, 32, 14, 34},
            {14, 32, 16, 36},
            {16, 32, 18, 36},
            {18, 32, 20, 34},
            {20, 32, 22, 36},
            {22, 32, 24, 36},
            {24, 32, 26, 36},
            {26, 32, 28, 36},
            {6, 34, 8, 36},
            {8, 34, 10, 36},
            {10, 34, 12, 36},
            {12, 34, 14, 36},
            {18, 34, 20, 36}
      },
      {
            {24, 20, 26, 22},
            {30, 22, 32, 24},
            {28, 26, 30, 28},
            {34, 28, 36, 30},
            {8, 30, 10, 32},
            {12, 30, 14, 32},
            {14, 30, 16, 32},
            {20, 30, 22, 32},
            {28, 30, 30, 32},
            {30, 30, 32, 32},
            {2, 32, 4, 34},
            {30, 32, 32, 34},
            {34, 32, 36, 34}
      },
      {
            {4, 0, 6, 4},
            {6, 0, 8, 4},
            {8, 0, 10, 4},
            {10, 0, 12, 4},
            {12, 0, 14, 4},
            {14, 0, 16, 4},
            {4, 4, 6, 8},
            {6, 4, 8, 8},
            {8, 4, 10, 8},
            {10, 4, 12, 8},
            {12, 4, 14, 8},
            {14, 4, 16, 8},
            {4, 8, 6, 12},
            {6, 8, 8, 12},
            {8, 8, 10, 12},
            {10, 8, 12, 12},
            {12, 8, 14, 12},
            {14, 8, 16, 12},
            {12, 12, 14, 16},
            {14, 12, 16, 16}
      },
      {
            {16, 0, 18, 4},
            {18, 0, 20, 4},
            {20, 0, 22, 4},
            {22, 0, 24, 4},
            {24, 0, 28, 4},
            {28, 0, 30, 4},
            {30, 0, 32, 4},
            {32, 0, 34, 4},
            {34, 0, 36, 4},
            {16, 4, 18, 6},
            {18, 4, 20, 6},
            {20, 4, 22, 6},
            {22, 4, 24, 6},
            {24, 4, 26, 6},
            {26, 4, 28, 8},
            {28, 4, 30, 6},
            {30, 4, 32, 6},
            {32, 4, 34, 8},
            {34, 4, 36, 8},
            {16, 6, 18, 8},
            {18, 6, 20, 8},
            {20, 6, 22, 8},
            {22, 6, 24, 8},
            {24, 6, 26, 8},
            {28, 6, 30, 8},
            {30, 6, 32, 8},
            {16, 8, 18, 12},
            {18, 8, 20, 12},
            {20, 8, 24, 12},
            {24, 8, 26, 12},
            {26, 8, 28, 12},
            {28, 8, 30, 12},
            {30, 8, 32, 12},
            {32, 8, 34, 12},
            {34, 8, 36, 12},
            {16, 12, 18, 16},
            {18, 12, 20, 16},
            {20, 12, 24, 16},
            {24, 12, 26, 16},
            {26, 12, 28, 16},
            {28, 12, 30, 16},
            {30, 12, 32, 16},
            {32, 12, 34, 16},
            {34, 12, 36, 16},
            {16, 16, 20, 20},
            {20, 16, 22, 20},
            {22, 16, 24, 18},
            {24, 16, 28, 20},
            {28, 16, 30, 20},
            {30, 16, 32, 20},
            {32, 16, 34, 20},
            {34, 16, 36, 20},
            {22, 18, 24, 20},
            {32, 20, 34, 24},
            {34, 20, 36, 24},
            {32, 24, 34, 28},
            {34, 24, 36, 28}
      },
      {
            {0, 16, 2, 20},
            {2, 16, 4, 20},
            {4, 16, 6, 20},
            {6, 16, 8, 20},
            {8, 16, 10, 18},
            {10, 16, 12, 18},
            {12, 16, 14, 18},
            {14, 16, 16, 18},
            {8, 18, 10, 20},
            {10, 18, 12, 20},
            {12, 18, 14, 20},
            {14, 18, 16, 20},
            {0, 20, 2, 24},
            {2, 20, 4, 24},
            {0, 24, 2, 28},
            {2, 24, 4, 28}
      },
      {
            {0, 0, 2, 2},
            {2, 0, 4, 4},
            {0, 2, 2, 4},
            {0, 4, 2, 6},
            {2, 4, 4, 8},
            {0, 6, 2, 8},
            {0, 8, 2, 10},
            {2, 8, 4, 12},
            {0, 10, 2, 12},
            {0, 12, 2, 14},
            {2, 12, 4, 16},
            {4, 12, 6, 16},
            {6, 12, 8, 16},
            {8, 12, 10, 16},
            {10, 12, 12, 16},
            {0, 14, 2, 16}
      }
   };
   private static final o.l[] REGIONS = (o.l[])((o.l[])EnumValues.values(o.l.class));
   private static final int[] LOOKUP = new int[1296];
   private static final List<o.p> ALL;
   public static final int WEST = 1;
   public static final int NORTH = 2;
   public static final int EAST = 4;
   public static final int SOUTH = 8;
   private static final int[][] JOINS = new int[CELLS.length][];
   private static final String[][] ALIASES;

   private static int regionOf(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0 && var0 < 36 && var1 < 36) {
         int var2 = LOOKUP[var1 * 36 + var0];
         return var2 < 0 ? -1 : var2 / 1000;
      } else {
         return -1;
      }
   }

   public static int joins(o.p var0) {
      return JOINS[var0.region().ordinal()][var0.number() - 1];
   }

   public static o.n ahead(double var0, double var2, double var4, double var6) {
      double var8 = Math.hypot(var4, var6);
      if (var8 < 1.0E-9) {
         return null;
      } else {
         var4 /= var8;
         var6 /= var8;
         double var10 = (var0 + 225000.0) / 12500.0;
         double var12 = (var2 + 225000.0) / 12500.0;
         int var14 = (int)Math.floor(var10);
         int var15 = (int)Math.floor(var12);
         if (var14 >= 0 && var15 >= 0 && var14 < 36 && var15 < 36) {
            o.p var16 = square(var14, var15);
            int var17 = var4 > 0.0 ? 1 : -1;
            int var18 = var6 > 0.0 ? 1 : -1;
            double var19 = var4 == 0.0 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var4);
            double var21 = var6 == 0.0 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var6);
            double var23 = var4 == 0.0 ? Double.POSITIVE_INFINITY : (var4 > 0.0 ? var14 + 1 - var10 : var10 - var14) * var19;
            double var25 = var6 == 0.0 ? Double.POSITIVE_INFINITY : (var6 > 0.0 ? var15 + 1 - var12 : var12 - var15) * var21;

            for (int var27 = 0; var27 < 74; var27++) {
               double var28;
               if (var23 < var25) {
                  var14 += var17;
                  var28 = var23;
                  var23 += var19;
               } else {
                  var15 += var18;
                  var28 = var25;
                  var25 += var21;
               }

               if (var14 < 0 || var15 < 0 || var14 >= 36 || var15 >= 36) {
                  return new o.n(null, var28 * 12500.0);
               }

               o.p var30 = square(var14, var15);
               if (var30 != null && !var30.equals(var16)) {
                  return new o.n(var30, var28 * 12500.0);
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   private o() {
   }

   public static List<o.p> all() {
      return ALL;
   }

   public static o.p at(double var0, double var2) {
      return square((int)Math.floor((var0 + 225000.0) / 12500.0), (int)Math.floor((var2 + 225000.0) / 12500.0));
   }

   public static o.p square(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0 && var0 < 36 && var1 < 36) {
         int var2 = LOOKUP[var1 * 36 + var0];
         return var2 < 0 ? null : new o.p(REGIONS[var2 / 1000], var2 % 1000 + 1);
      } else {
         return null;
      }
   }

   public static o.p in(String var0, double var1, double var3) {
      return switch (var0) {
         case "overworld" -> at(var1, var3);
         case "the_nether" -> at(var1 * 8.0, var3 * 8.0);
         default -> null;
      };
   }

   public static o.p parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim();
         int var2 = var1.lastIndexOf(32);
         if (var2 <= 0) {
            return null;
         } else {
            try {
               int var3 = Integer.parseInt(var1.substring(var2 + 1));
               String var4 = var1.substring(0, var2).trim().toLowerCase(Locale.ROOT);

               for (o.l var8 : REGIONS) {
                  if (var8.title.toLowerCase(Locale.ROOT).equals(var4) && var3 >= 1 && var3 <= var8.size()) {
                     return new o.p(var8, var3);
                  }
               }
            } catch (NumberFormatException var9) {
            }

            return null;
         }
      }
   }

   public static o.p find(String var0) {
      if (var0 != null && !var0.isBlank()) {
         o.p var1 = parse(var0);
         if (var1 != null) {
            return var1;
         } else {
            String var2 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
            o.p var3 = null;
            int var4 = 0;

            for (o.l var8 : REGIONS) {
               for (String var12 : ALIASES[var8.ordinal()]) {
                  if (var12.length() > var4) {
                     for (int var13 = var2.indexOf(var12); var13 >= 0; var13 = var2.indexOf(var12, var13 + 1)) {
                        int var14 = var13 + var12.length();
                        int var15 = var14;

                        while (var15 < var2.length() && Character.isDigit(var2.charAt(var15))) {
                           var15++;
                        }

                        if (var15 != var14 && var15 - var14 <= 3) {
                           int var16 = Integer.parseInt(var2.substring(var14, var15));
                           if (var16 >= 1 && var16 <= var8.size()) {
                              var3 = new o.p(var8, var16);
                              var4 = var12.length();
                              break;
                           }
                        }
                     }
                  }
               }
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   static {
      Arrays.fill(LOOKUP, -1);
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < CELLS.length; var1++) {
         for (int var2 = 0; var2 < CELLS[var1].length; var2++) {
            int[] var3 = CELLS[var1][var2];

            for (int var4 = var3[1]; var4 < var3[3]; var4++) {
               for (int var5 = var3[0]; var5 < var3[2]; var5++) {
                  LOOKUP[var4 * 36 + var5] = var1 * 1000 + var2;
               }
            }

            var0.add(new o.p(REGIONS[var1], var2 + 1));
         }
      }

      ALL = Collections.unmodifiableList(var0);

      for (int var10 = 0; var10 < CELLS.length; var10++) {
         JOINS[var10] = new int[CELLS[var10].length];

         for (int var11 = 0; var11 < CELLS[var10].length; var11++) {
            int[] var12 = CELLS[var10][var11];
            int var13 = 0;
            boolean var18 = true;
            boolean var6 = true;
            boolean var7 = true;
            boolean var8 = true;

            for (int var9 = var12[1]; var9 < var12[3]; var9++) {
               var18 &= regionOf(var12[0] - 1, var9) == var10;
               var6 &= regionOf(var12[2], var9) == var10;
            }

            for (int var19 = var12[0]; var19 < var12[2]; var19++) {
               var7 &= regionOf(var19, var12[1] - 1) == var10;
               var8 &= regionOf(var19, var12[3]) == var10;
            }

            var13 |= var18 ? 1 : 0;
            var13 |= var7 ? 2 : 0;
            var13 |= var6 ? 4 : 0;
            var13 |= var8 ? 8 : 0;
            JOINS[var10][var11] = var13;
         }
      }

      ALIASES = new String[][]{
         {"eucentral", "centraleu", "eucentre", "euc"},
         {"euwest", "westeu", "euw"},
         {"europe", "eur"},
         {"nawest", "uswest", "westna", "naw", "west"},
         {"naeast", "useast", "eastna", "nae", "east"},
         {"asia"},
         {"oceania", "oce"}
      };
   }

   public static enum l {
      EU_CENTRAL("EU Central", "EU-C", "eu central", -6304157),
      EU_WEST("EU West", "EU-W", "eu west", -16734621),
      EUROPE("Europe", "EUR", null, -3633936),
      NA_WEST("NA West", "NA-W", "west", -13668678),
      NA_EAST("NA East", "NA-E", "east", -11555350),
      ASIA("Asia", "Asia", "asia", -671166),
      OCEANIA("Oceania", "Oce", "oceania", -227325);

      public final String title;
      public final String tag;
      public final String rtp;
      public final int donut;
      public final int color;

      private l(String var3, String var4, String var5, int var6) {
         this.title = var3;
         this.tag = var4;
         this.rtp = var5;
         this.donut = var6;
         this.color = soften(var6);
      }

      public int size() {
         return o.CELLS[this.ordinal()].length;
      }

      public boolean hasRtp() {
         return this.rtp != null;
      }

      public o.l hop() {
         return switch (this) {
            case EU_CENTRAL -> EU_WEST;
            case EU_WEST, EUROPE -> EU_CENTRAL;
            case NA_WEST -> NA_EAST;
            case NA_EAST -> NA_WEST;
            case ASIA -> OCEANIA;
            case OCEANIA -> ASIA;
         };
      }

      private static int soften(int var0) {
         int var1 = var0 >> 16 & 0xFF;
         int var2 = var0 >> 8 & 0xFF;
         int var3 = var0 & 0xFF;
         var1 = Math.round(var1 + (243 - var1) * 0.18F);
         var2 = Math.round(var2 + (238 - var2) * 0.18F);
         var3 = Math.round(var3 + (255 - var3) * 0.18F);
         return 0xFF000000 | var1 << 16 | var2 << 8 | var3;
      }
   }

   public record n(o.p goliath, double distance) {
   }

   public record p(o.l region, int number) {
      public String label() {
         return this.region.title + " " + this.number;
      }

      public int[] cells() {
         return (int[])o.CELLS[this.region.ordinal()][this.number - 1].clone();
      }

      public int[] blocks() {
         int[] var1 = o.CELLS[this.region.ordinal()][this.number - 1];
         return new int[]{(var1[2] - var1[0]) * 12500, (var1[3] - var1[1]) * 12500};
      }

      public String shortLabel() {
         return this.region.tag + " " + this.number;
      }

      public int centerX() {
         int[] var1 = o.CELLS[this.region.ordinal()][this.number - 1];
         return (var1[0] + var1[2]) * 12500 / 2 - 225000;
      }

      public int centerZ() {
         int[] var1 = o.CELLS[this.region.ordinal()][this.number - 1];
         return (var1[1] + var1[3]) * 12500 / 2 - 225000;
      }
   }
}
