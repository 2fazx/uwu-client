package dev.uwuclient.k;

import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;

final class q {
   private static final int MIN_Y = -58;
   private static final int MAX_Y = 30;
   private static final int RING_LIGHT = 4;
   private static final int PAD = 1;
   private static final int SIZE = 18;
   private static final int[] SIDES = new int[]{1, -1, 18, -18, 324, -324};
   private final class_638 level;
   private final class_3562 engine;
   private final byte[] light = new byte[5832];
   private final boolean[] open = new boolean[5832];

   q(class_638 var1) {
      this.level = var1;
      this.engine = var1.method_22336().method_15562(class_1944.field_9282);
   }

   int holes(class_2818 var1) {
      int var2 = var1.method_12004().field_9181;
      int var3 = var1.method_12004().field_9180;
      int var4 = 0;

      for (int var5 = -4; var5 <= 1; var5++) {
         int var6 = var1.method_31603(var5);
         if (var6 >= 0 && var6 < var1.method_12006().length && this.lit(var2, var5, var3)) {
            this.blocks(var2, var5, var3);
            int var7 = Math.max(-58, var5 << 4) & 15;
            int var8 = Math.min(30, (var5 << 4) + 15) & 15;

            for (int var9 = var7; var9 <= var8; var9++) {
               for (int var10 = 0; var10 < 16; var10++) {
                  for (int var11 = 0; var11 < 16; var11++) {
                     var4 += this.hole(((var9 + 1) * 18 + var10 + 1) * 18 + var11 + 1) ? 1 : 0;
                  }
               }
            }
         }
      }

      return var4;
   }

   private boolean hole(int var1) {
      if (this.open[var1] && this.light[var1] == 0) {
         boolean var2 = false;

         for (int var6 : SIDES) {
            byte var7 = this.light[var1 + var6];
            if (var7 > 4) {
               return false;
            }

            var2 |= var7 == 4 && this.open[var1 + var6];
         }

         return var2;
      } else {
         return false;
      }
   }

   private boolean lit(int var1, int var2, int var3) {
      boolean var4 = false;

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               class_2804 var8 = this.engine.method_15544(class_4076.method_18676(var1 + var7, var2 + var5, var3 + var6));
               boolean var9 = var8 == null || var8.method_12146();

               for (int var10 = first(var5); var10 <= last(var5); var10++) {
                  for (int var11 = first(var6); var11 <= last(var6); var11++) {
                     for (int var12 = first(var7); var12 <= last(var7); var12++) {
                        byte var13 = var9 ? 0 : (byte)var8.method_12139(var12 & 15, var10 & 15, var11 & 15);
                        this.light[((var10 + 1) * 18 + var11 + 1) * 18 + var12 + 1] = var13;
                        var4 |= var13 != 0;
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   private void blocks(int var1, int var2, int var3) {
      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            class_2818 var6 = this.level.method_2935().method_12126(var1 + var5, var3 + var4, false);

            for (int var7 = -1; var7 < 17; var7++) {
               int var8 = (var2 << 4) + var7;
               class_2826 var9 = var6 != null && !this.level.method_31601(var8) ? var6.method_38259(var6.method_31602(var8)) : null;

               for (int var10 = first(var4); var10 <= last(var4); var10++) {
                  for (int var11 = first(var5); var11 <= last(var5); var11++) {
                     this.open[((var7 + 1) * 18 + var10 + 1) * 18 + var11 + 1] = var9 == null || open(var9.method_12254(var11 & 15, var8 & 15, var10 & 15));
                  }
               }
            }
         }
      }
   }

   private static int first(int var0) {
      return var0 > 0 ? 16 : (var0 < 0 ? -1 : 0);
   }

   private static int last(int var0) {
      return var0 > 0 ? 16 : (var0 < 0 ? -1 : 15);
   }

   private static boolean open(class_2680 var0) {
      return var0.method_26215() || var0.method_27852(class_2246.field_27161);
   }
}
