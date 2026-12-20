package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.List;

final class dt {
   static final int RANGE = 24;
   static final int HEIGHT = 14;
   private static final int WIDTH = 49;
   private static final int LAYER = 2401;
   static final byte UNKNOWN = 0;
   static final byte AIR = 1;
   static final byte SOLID = 2;
   static final byte STORAGE = 3;
   static final byte OBSIDIAN = 4;
   static final byte OTHER = 5;
   private static final int[] AXES = new int[]{1, 49, 2401};
   private final byte[] blocks = new byte[69629];
   private final List<Integer> storage = new ArrayList<>();
   private final List<Integer> obsidian = new ArrayList<>();
   private boolean crystal;

   private static int index(int var0, int var1, int var2) {
      return (var1 + 14) * 2401 + (var2 + 24) * 49 + var0 + 24;
   }

   void put(int var1, int var2, int var3, byte var4) {
      int var5 = index(var1, var2, var3);
      this.blocks[var5] = var4;
      if (var4 == 3) {
         this.storage.add(var5);
      }

      if (var4 == 4) {
         this.obsidian.add(var5);
      }
   }

   private static boolean near(int var0, int var1, int var2) {
      return Math.abs(var0 / 2401 - var1 / 2401) <= Math.min(6, var2)
         && Math.abs(var0 % 49 - var1 % 49) <= var2
         && Math.abs(var0 / 49 % 49 - var1 / 49 % 49) <= var2;
   }

   private boolean inside(int var1) {
      if (near(var1, index(0, 0, 0), 9)) {
         return true;
      } else {
         for (int var3 : this.storage) {
            if (near(var1, var3, 6)) {
               return true;
            }
         }

         return false;
      }
   }

   void crystal(int var1, int var2, int var3, boolean var4) {
      if (Math.abs(var1) <= 24 && Math.abs(var3) <= 24 && Math.abs(var2) <= 14) {
         int var5 = index(var1, var2, var3);
         if (this.inside(var5) && (!var4 || this.obsidian.stream().anyMatch(var1x -> near(var5, var1x, 3)))) {
            this.crystal = true;
         }
      }
   }

   private byte at(int var1, int var2, int var3) {
      int var4 = var1 + var2 * var3;
      return var4 >= 0 && var4 < this.blocks.length && near(var1, var4, Math.abs(var3)) ? this.blocks[var4] : 0;
   }

   private boolean gap(int var1, int var2) {
      if (this.at(var1, var2, -1) == 3 && this.at(var1, var2, 1) == 1) {
         int var3 = this.at(var1, var2, 2) == 1 ? 3 : 2;
         return this.at(var1, var2, var3) == 3 && this.at(var1, var2, var3 + 1) == 3
            ? this.at(var1, var2, -2) == 3 || this.at(var1, var2, var3 + 2) == 3
            : false;
      } else {
         return false;
      }
   }

   private boolean solid(int var1) {
      return this.blocks[var1] == 2 || this.blocks[var1] == 4;
   }

   private boolean hole(int var1, int var2, int var3, int var4, int var5) {
      if (this.solid(var1 - var5 * var2) && this.solid(var1 + var5 * var2) && this.solid(var1 - var5 * var3) && this.solid(var1 + var5 * var3)) {
         int var6 = 0;
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;

         for (int var10 = -var5; var10 <= var5; var10++) {
            for (int var11 = -var5; var11 <= var5; var11++) {
               int var12 = var1 + var10 * var2 + var11 * var3;
               byte var13 = this.blocks[var12];
               if (var13 == 0) {
                  return false;
               }

               if (Math.abs(var10) != var5 && Math.abs(var11) != var5) {
                  if (var13 == 1) {
                     var6++;
                  }
               } else if (this.solid(var12)) {
                  var7++;
                  if (this.blocks[var12 + var4] == 1) {
                     var8++;
                  }

                  if (this.blocks[var12 - var4] == 1) {
                     var9++;
                  }
               }
            }
         }

         return var7 >= var5 * 6 + 1 && var6 >= (var5 == 2 ? 5 : 12) && Math.max(var8, var9) >= var5 * 4;
      } else {
         return false;
      }
   }

   dt.i reason() {
      if (this.crystal) {
         return dt.i.CRYSTAL;
      } else {
         int var1 = 0;

         for (int var3 : this.obsidian) {
            int var4 = 0;

            for (int var8 : AXES) {
               if (this.at(var3, var8, 1) == 4) {
                  var4++;
               }

               if (this.at(var3, var8, -1) == 4) {
                  var4++;
               }
            }

            if (var4 == 0 && this.inside(var3)) {
               if (++var1 >= 3) {
                  return dt.i.DEBRIS;
               }
            }
         }

         int var13 = 0;

         for (int var16 : this.storage) {
            boolean var18 = false;

            for (int var9 : AXES) {
               if (this.gap(var16, var9)) {
                  return dt.i.MISSING_STORAGE;
               }

               for (int var10 = 1; var10 <= 2; var10++) {
                  if (this.at(var16, var9, var10) == 3 || this.at(var16, var9, -var10) == 3) {
                     var18 = true;
                  }
               }
            }

            if (!var18) {
               var13++;
            }
         }

         int var15 = this.storage.size();
         if ((var15 < 6 || var13 * 2 < var15) && (var1 <= 0 || var13 < 2 || var13 * 3 < var15)) {
            for (int var17 = -12; var17 <= 12; var17++) {
               for (int var19 = -22; var19 <= 22; var19++) {
                  for (int var21 = -22; var21 <= 22; var21++) {
                     int var23 = index(var21, var17, var19);
                     if (this.blocks[var23] == 1) {
                        boolean var25 = Math.abs(var21) <= 21 && Math.abs(var19) <= 21 && Math.abs(var17) <= 11;

                        for (int var26 = 0; var26 < 3; var26++) {
                           int var27 = AXES[var26];
                           int var11 = AXES[(var26 + 1) % 3];
                           int var12 = AXES[(var26 + 2) % 3];
                           if (this.blocks[var23 + var27] == 1
                              && this.blocks[var23 + var11] == 1
                              && (this.hole(var23, var27, var11, var12, 2) || var25 && this.hole(var23, var27, var11, var12, 3))
                              && this.inside(var23)) {
                              return dt.i.BREACH;
                           }
                        }
                     }
                  }
               }
            }

            return dt.i.CLEAR;
         } else {
            return dt.i.SCATTERED;
         }
      }
   }

   static enum i {
      CLEAR,
      CRYSTAL,
      DEBRIS,
      MISSING_STORAGE,
      SCATTERED,
      BREACH;
   }
}
