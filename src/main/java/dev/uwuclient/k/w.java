package dev.uwuclient.k;

import java.util.Arrays;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_638;

final class w {
   private static final int TOP_SECTION = 2;
   private static final int PAD = 4;
   private static final int SIZE = 24;
   private static final int CELLS = 13824;
   private static final int[] SIDES = new int[]{1, -1, 24, -24, 576, -576};
   private static final byte NOWHERE = 0;
   private static final byte OPEN = 1;
   private static final byte LINING = 2;
   private static final byte CRYSTAL = 3;
   private static final byte LAMP = 4;
   private static final byte SOLID = 5;
   private static final byte TOUCHES = 1;
   private static final byte PASSES = 2;
   private static final byte DARKENED = 4;
   private static final byte HOLLOW = 8;
   private static final int CRYSTAL_LIGHT = 5;
   private static final int RING_LIGHT = 4;
   private static final int SHINE = 2;
   private final class_638 level;
   private final u sent;
   private final byte[] light = new byte[13824];
   private final byte[] what = new byte[13824];
   private final byte[] is = new byte[13824];
   private final class_2818[] chunks = new class_2818[9];
   private final u.b[] columns = new u.b[9];

   w(class_638 var1, u var2) {
      this.level = var1;
      this.sent = var2;
   }

   w.x read(class_2818 var1, Boolean var2) {
      int var3 = var1.method_32891();
      int var4 = Math.min(2, var1.method_31597());
      if (var4 < var3) {
         return w.x.NONE;
      } else {
         int var5 = amethyst(var1, var3, var4);
         if (var5 == 0) {
            return w.x.NONE;
         } else {
            int var6 = var1.method_12004().field_9181;
            int var7 = var1.method_12004().field_9180;

            for (int var8 = 0; var8 < 9; var8++) {
               int var9 = var6 + var8 % 3 - 1;
               int var10 = var7 + var8 / 3 - 1;
               this.chunks[var8] = var8 == 4 ? var1 : this.level.method_2935().method_12126(var9, var10, false);
               this.columns[var8] = this.sent.column(this.level, var9, var10);
            }

            int var15 = var5 | var5 << 1 | var5 >> 1;

            for (byte var16 = 1; var16 < 9; var16 += 2) {
               var15 |= amethyst(this.chunks[var16], var3, var4);
            }

            int var17 = 0;
            int var18 = 0;
            int var11 = 0;
            int var12 = 0;

            for (int var13 = var3; var13 <= var4; var13++) {
               if ((var15 >> var13 - var3 & 1) != 0 && this.fill(var6 << 4, var13 << 4, var7 << 4)) {
                  w.x var14 = this.section(Boolean.TRUE.equals(var2), !Boolean.FALSE.equals(var2));
                  var17 += var14.crystals;
                  var18 += var14.buds;
                  var11 += var14.dark;
                  var12 += var14.glowing;
               }
            }

            return new w.x(var17, var18, var11, var12);
         }
      }
   }

   private static int amethyst(class_2818 var0, int var1, int var2) {
      int var3 = 0;
      if (var0 != null) {
         for (int var4 = var1; var4 <= var2; var4++) {
            class_2826 var5 = var0.method_38259(var0.method_31603(var4));
            if (!var5.method_38292() && var5.method_19523(dev.uwuclient.k.h::isAmethyst)) {
               var3 |= 1 << var4 - var1;
            }
         }
      }

      return var3;
   }

   private boolean fill(int var1, int var2, int var3) {
      boolean var4 = false;
      int var5 = 0;

      for (int var6 = 0; var5 < 24; var5++) {
         for (int var7 = 0; var7 < 24; var7++) {
            for (int var8 = 0; var8 < 24; var6++) {
               u.b var9 = this.columns[slot(var8, var7)];
               int var10 = var9 == null ? -1 : var9.get(var1 + var8 - 4, var2 + var5 - 4, var3 + var7 - 4);
               this.light[var6] = (byte)var10;
               var4 |= var10 > 0;
               var8++;
            }
         }
      }

      if (!var4) {
         return false;
      } else {
         class_2680 var15 = null;
         byte var16 = 0;
         int var17 = 0;

         for (int var18 = 0; var17 < 24; var17++) {
            int var19 = var2 + var17 - 4;
            boolean var20 = this.level.method_31601(var19);

            for (int var11 = 0; var11 < 24; var11++) {
               for (int var12 = 0; var12 < 24; var18++) {
                  class_2818 var13 = var20 ? null : this.chunks[slot(var12, var11)];
                  if (var13 == null) {
                     this.what[var18] = 0;
                  } else {
                     class_2680 var14 = var13.method_38259(var13.method_31602(var19)).method_12254(var1 + var12 - 4 & 15, var19 & 15, var3 + var11 - 4 & 15);
                     if (var14 != var15) {
                        var15 = var14;
                        var16 = what(var14);
                     }

                     this.what[var18] = var16;
                  }

                  var12++;
               }
            }
         }

         return true;
      }
   }

   private static int slot(int var0, int var1) {
      return (var0 < 4 ? 0 : (var0 < 20 ? 1 : 2)) + 3 * (var1 < 4 ? 0 : (var1 < 20 ? 1 : 2));
   }

   private static byte what(class_2680 var0) {
      if (var0.method_27852(class_2246.field_10243)) {
         return 0;
      } else if (var0.method_26215() || var0.method_27852(class_2246.field_10382)) {
         return 1;
      } else if (!dev.uwuclient.k.h.isAmethyst(var0)) {
         return (byte)(var0.method_26213() > 0 ? 4 : 5);
      } else {
         return (byte)(!var0.method_27852(class_2246.field_27159) && !var0.method_27852(class_2246.field_27160) ? 3 : 2);
      }
   }

   private w.x section(boolean var1, boolean var2) {
      byte[] var3 = this.light;
      byte[] var4 = this.what;
      byte[] var5 = this.is;
      Arrays.fill(var5, (byte)0);
      this.each(1, var5x -> {
         for (int var9 : SIDES) {
            if (var4[var5x + var9] == 2) {
               var5[var5x] = (byte)(var5[var5x] | 1);
               break;
            }
         }

         if (var4[var5x] == 1 || var1 && this.cover(var5x) && var3[var5x] > 0) {
            var5[var5x] = (byte)(var5[var5x] | 2);
         }
      });
      this.each(2, var3x -> {
         if (var4[var3x] == 1 && var3[var3x] == 0) {
            for (int var7 : SIDES) {
               if ((var5[var3x + var7] & 2) != 0 && var3[var3x + var7] >= 2) {
                  var5[var3x] = (byte)(var5[var3x] | 4);
                  break;
               }
            }
         }
      });
      this.each(3, var5x -> {
         if (var3[var5x] == 0 && (var5[var5x] & 1) != 0 && (var4[var5x] == 1 || var1 && var4[var5x] == 5)) {
            int var6x = 0;

            for (int var10 : SIDES) {
               int var11 = var5x + var10;
               if (this.spreads(var11) && var3[var11] != -1) {
                  if (var3[var11] < 4) {
                     return;
                  }

                  var6x++;
               }
            }

            if (var6x >= (var4[var5x] == 1 ? 1 : 2)) {
               var5[var5x] = (byte)(var5[var5x] | 8);
            }
         }
      });
      int[] var6 = new int[4];
      this.each(4, var7 -> {
         if (var4[var7] != 3 && (var5[var7] & 1) != 0) {
            byte var8 = var3[var7];
            if (var8 == 0) {
               var6[0] += (var5[var7] & 8) != 0 ? 1 : 0;
               var6[2] += (var5[var7] & 4) != 0 ? 1 : 0;
            } else if (var8 > 0 && var8 <= 5 && var8 != 3 && (var5[var7] & 2) != 0 && this.peak(var7, var8, var1, var2)) {
               if (var8 == 5) {
                  var6[0]++;
                  var6[3]++;
               } else {
                  var6[1]++;
               }
            }
         }
      });
      return new w.x(var6[0], var6[1], var6[2], var6[3]);
   }

   private boolean peak(int var1, int var2, boolean var3, boolean var4) {
      for (int var8 : SIDES) {
         int var9 = var1 + var8;
         byte var10 = this.light[var9];
         if (var10 == -1) {
            if (this.what[var9] != 2 && (this.what[var9] != 5 || var3 && this.cover(var9))) {
               return false;
            }
         } else if (var10 > var2 || var10 < var2 - 1 && this.spreads(var9)) {
            return false;
         }

         if (var2 == 4 && ((this.is[var9] & 8) != 0 || var4 && var10 == 0 && this.cover(var9))) {
            return false;
         }
      }

      return true;
   }

   private boolean cover(int var1) {
      return this.what[var1] == 5 && (this.is[var1] & 1) != 0;
   }

   private boolean spreads(int var1) {
      return (this.is[var1] & 6) == 2;
   }

   private void each(int var1, w.h var2) {
      for (int var3 = var1; var3 < 24 - var1; var3++) {
         for (int var4 = var1; var4 < 24 - var1; var4++) {
            int var5 = (var3 * 24 + var4) * 24;

            for (int var6 = var1; var6 < 24 - var1; var6++) {
               var2.at(var5 + var6);
            }
         }
      }
   }

   private interface h {
      void at(int var1);
   }

   record x(int crystals, int buds, int dark, int glowing) {
      static final w.x NONE = new w.x(0, 0, 0, 0);
   }
}
