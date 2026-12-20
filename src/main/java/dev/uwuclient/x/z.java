package dev.uwuclient.x;

import java.util.ArrayList;
import java.util.List;

final class z {
   static final int MIN_SHAFT = 6;
   static final int MIN_STEPS = 7;
   private static final int MAX_CELLS = 4;
   private static final int MAX_RISE = 96;
   private static final int[] DX = new int[]{1, -1, 0, 0};
   private static final int[] DZ = new int[]{0, 0, 1, -1};

   private z() {
   }

   static List<z.e> find(z.x var0, int var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();
      int var5 = var1 << 4;
      int var6 = var2 << 4;
      boolean[] var7 = new boolean[256];
      int[] var8 = new int[5];
      int[] var9 = new int[5];

      for (int var10 = 0; var10 < 16; var10++) {
         for (int var11 = 0; var11 < 16; var11++) {
            if (!var7[var10 << 4 | var11]) {
               int var12 = var5 + var11;
               int var13 = var6 + var10;
               byte var14 = var0.kind(var12, var3, var13);
               if (j.open(var14)) {
                  int var15 = component(var0, var12, var3, var13, var8, var9);

                  for (int var16 = 0; var16 < Math.min(var15, 5); var16++) {
                     int var17 = var8[var16] - var5;
                     int var18 = var9[var16] - var6;
                     if (var17 >= 0 && var17 < 16 && var18 >= 0 && var18 < 16) {
                        var7[var18 << 4 | var17] = true;
                     }
                  }

                  if (var15 <= 4) {
                     z.e var19 = shaft(var0, var8, var9, var15, var3);
                     if (var19 != null) {
                        var4.add(
                           var14 == 3 && var15 <= 2
                              ? new z.e(
                                 z.l.LIFT, var19.x(), var19.y(), var19.z(), var19.length(), var19.cells(), var19.climbs(), Math.max(var19.strength(), 0.9F)
                              )
                              : var19
                        );
                        continue;
                     }
                  }

                  z.e var20 = stairs(var0, var12, var3, var13);
                  if (var20 != null) {
                     var4.add(var20);
                  } else if (var14 == 4 || var14 == 6) {
                     var4.add(new z.e(z.l.LADDER, var12, var3, var13, rise(var0, var12, var3, var13), 1, 1, 0.7F));
                  }
               }
            }
         }
      }

      return var4;
   }

   static int component(z.x var0, int var1, int var2, int var3, int[] var4, int[] var5) {
      int var6 = 0;
      var4[var6] = var1;
      var5[var6] = var3;
      var6++;

      for (int var7 = 0; var7 < var6 && var6 <= 4; var7++) {
         for (int var8 = 0; var8 < 4; var8++) {
            int var9 = var4[var7] + DX[var8];
            int var10 = var5[var7] + DZ[var8];
            if (j.open(var0.kind(var9, var2, var10)) && !contains(var4, var5, var6, var9, var10)) {
               var4[var6] = var9;
               var5[var6] = var10;
               if (++var6 > 4) {
                  return var6;
               }
            }
         }
      }

      return var6;
   }

   private static z.e shaft(z.x var0, int[] var1, int[] var2, int var3, int var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;

      for (int var8 = var4; var8 < var4 + 96; var8++) {
         boolean var9 = true;

         for (int var10 = 0; var10 < var3; var10++) {
            byte var11 = var0.kind(var1[var10], var8, var2[var10]);
            if (!j.open(var11)) {
               var9 = false;
               break;
            }
         }

         if (!var9) {
            break;
         }

         int var17 = 0;

         for (int var19 = 0; var19 < var3; var19++) {
            for (int var12 = 0; var12 < 4; var12++) {
               int var13 = var1[var19] + DX[var12];
               int var14 = var2[var19] + DZ[var12];
               if (!contains(var1, var2, var3, var13, var14) && j.open(var0.kind(var13, var8, var14))) {
                  var17++;
               }
            }
         }

         if (var17 > 0) {
            if (var5 >= 6 || var17 > 1 || ++var7 > 1) {
               break;
            }
         }

         int var20 = 0;

         while (true) {
            if (var20 < var3) {
               if (!j.climbable(var0.kind(var1[var20], var8, var2[var20]))) {
                  var20++;
                  continue;
               }

               var6++;
            }

            var5++;
            break;
         }
      }

      if (var5 < 6) {
         return null;
      } else {
         float var15 = 0.35F + 0.02F * Math.min(var5, 30);
         if (var6 > 0) {
            var15 += 0.35F * Math.min(1.0F, (float)var6 / Math.max(3, var5 / 2));
         }

         if (var3 == 1) {
            var15 += 0.05F;
         }

         int var16 = 0;
         int var18 = 0;

         for (int var21 = 0; var21 < var3; var21++) {
            var16 += var1[var21];
            var18 += var2[var21];
         }

         return new z.e(z.l.SHAFT, Math.round((float)var16 / var3), var4, Math.round((float)var18 / var3), var5, var3, var6, Math.min(0.98F, var15));
      }
   }

   private static z.e stairs(z.x var0, int var1, int var2, int var3) {
      if (!j.open(var0.kind(var1, var2 + 1, var3))) {
         return null;
      } else {
         z.e var4 = null;

         for (int var5 = 0; var5 < 4; var5++) {
            int var6 = DX[var5];
            int var7 = DZ[var5];
            int var8 = -var7;
            int var9 = var6;
            int var10 = 0;
            int var11 = 0;
            byte var12 = 0;

            for (int var13 = 1; var13 < 40; var13++) {
               int var14 = var1 + var6 * var13;
               int var15 = var3 + var7 * var13;
               int var16 = var2 + var13;
               if (!j.open(var0.kind(var14, var16, var15)) || !j.open(var0.kind(var14, var16 + 1, var15)) || j.open(var0.kind(var14, var16 - 1, var15))) {
                  break;
               }

               for (int var17 = 0; var17 < 2; var17++) {
                  var12 += 2;
                  if (!j.open(var0.kind(var14 + var8, var16 + var17, var15 + var9))) {
                     var11++;
                  }

                  if (!j.open(var0.kind(var14 - var8, var16 + var17, var15 - var9))) {
                     var11++;
                  }
               }

               var10++;
            }

            if (var10 >= 7 && var11 >= var12 * 0.85F) {
               float var18 = Math.min(0.9F, 0.45F + 0.02F * Math.min(var10, 22));
               if (var4 == null || var18 > var4.strength()) {
                  var4 = new z.e(z.l.STAIRS, var1, var2, var3, var10, 1, 0, var18);
               }
            }
         }

         return var4;
      }
   }

   private static int rise(z.x var0, int var1, int var2, int var3) {
      int var4 = 0;

      while (var4 < 96 && j.open(var0.kind(var1, var2 + var4, var3))) {
         var4++;
      }

      return var4;
   }

   private static boolean contains(int[] var0, int[] var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         if (var0[var5] == var3 && var1[var5] == var4) {
            return true;
         }
      }

      return false;
   }

   record e(z.l kind, int x, int y, int z, int length, int cells, int climbs, float strength) {
   }

   static enum l {
      SHAFT,
      STAIRS,
      LIFT,
      LADDER;
   }

   interface x {
      byte kind(int var1, int var2, int var3);
   }
}
