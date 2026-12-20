package dev.uwuclient.h;

import net.minecraft.class_238;
import net.minecraft.class_243;

final class b {
   static final double SPEED = 1.5;
   private static final double DRAG = 0.99F;
   private static final double GRAVITY = 0.03;
   private static final double WIND_HALF_WIDTH = 0.15625;
   private static final double WIND_BOTTOM = -0.15F;
   private static final double WIND_CENTER = 0.006249994F;
   private static final double SPREAD = 0.02584125;
   private static final int HORIZON = 24;
   private static final double[] SEGMENT_SAMPLES = new double[]{0.5, 0.25, 0.75, 0.0, 1.0};

   private b() {
   }

   static class_243 pearlVelocity(class_243 var0) {
      return var0.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
   }

   static b.i aim(class_243 var0, class_243 var1, int var2, class_243 var3, class_243 var4, int var5) {
      return solve(var0, var1, var2, var3, var4, var5, null, 0.02584125);
   }

   static b.i follow(class_243 var0, class_243 var1, int var2, class_243 var3, class_243 var4, int var5, class_243 var6) {
      return solve(var0, var1, var2, var3, var4, var5, var6, 0.01550475);
   }

   private static b.i solve(class_243 var0, class_243 var1, int var2, class_243 var3, class_243 var4, int var5, class_243 var6, double var7) {
      if (finite(var0)
         && finite(var1)
         && finite(var3)
         && finite(var4)
         && var2 >= 0
         && var5 >= 0
         && var5 <= 24
         && (var6 == null || finite(var6) && !(var6.method_1027() < 1.0E-8))) {
         class_243 var9 = var0;
         class_243 var10 = var1;

         for (int var11 = 0; var11 < var5; var11++) {
            var10 = pearlVelocity(var10);
            var9 = var9.method_1019(var10);
         }

         class_243[] var28 = new class_243[25];
         class_243[] var12 = new class_243[25];
         int var13 = 0;

         for (int var14 = 1; var14 <= 24; var13 = var14++) {
            var28[var14] = var9;
            var10 = pearlVelocity(var10);
            if (var10.field_1351 <= 0.0) {
               break;
            }

            var9 = var9.method_1019(var10);
            var12[var14] = var9;
         }

         int var29 = var2 + var5;
         if (var6 != null) {
            class_243 var30 = var6.method_1029();
            class_243 var31 = var30.method_1021(1.5).method_1019(var4);
            int var32 = firstCatch(var28, var12, var13, var29, var3, var31);
            return var32 > 0 && spreadCatches(var28, var12, var13, var29, var3, var31, var7) ? new b.i(var30, var28[var32], var32) : null;
         } else {
            for (int var15 = 2; var15 <= var13; var15++) {
               int var16 = var15 - 1;
               if (!(var28[var15].field_1351 < var3.field_1351 + 1.0)) {
                  for (double var20 : SEGMENT_SAMPLES) {
                     class_243 var22 = var28[var15].method_35590(var12[var15], var20).method_1031(0.0, -0.006249994F, 0.0);
                     class_243 var23 = var22.method_1020(var3).method_1020(var4.method_1021(var16));
                     if (!(var23.method_1027() < 1.0E-8)) {
                        class_243 var24 = var23.method_1029();
                        class_243 var25 = var24.method_1021(1.5).method_1019(var4);
                        class_243 var26 = var3.method_1019(var25.method_1021(var16));
                        if (intersects(windBox(var26, margin(var29 + var15 - 1)), var28[var15], var12[var15])) {
                           int var27 = firstCatch(var28, var12, var13, var29, var3, var25);
                           if (var27 > 0 && spreadCatches(var28, var12, var13, var29, var3, var25, var7)) {
                              return new b.i(var24, var28[var27], var27);
                           }
                        }
                     }
                  }
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean spreadCatches(class_243[] var0, class_243[] var1, int var2, int var3, class_243 var4, class_243 var5, double var6) {
      for (int var8 = -1; var8 <= 1; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            for (int var10 = -1; var10 <= 1; var10++) {
               if (firstCatch(var0, var1, var2, var3, var4, var5.method_1031(var8 * var6, var9 * var6, var10 * var6)) < 0) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static int firstCatch(class_243[] var0, class_243[] var1, int var2, int var3, class_243 var4, class_243 var5) {
      for (int var6 = 1; var6 <= var2; var6++) {
         class_243 var7 = var4.method_1019(var5.method_1021(var6 - 1));
         if (intersects(windBox(var7, margin(var3 + var6 - 1)), var0[var6], var1[var6])) {
            return var0[var6].field_1351 >= var4.field_1351 + 1.0 ? var6 : -1;
         }
      }

      return -1;
   }

   private static double margin(int var0) {
      return Math.max(0.0, (double)Math.min(0.3F, (var0 - 2) / 20.0F));
   }

   private static class_238 windBox(class_243 var0, double var1) {
      return new class_238(
         var0.field_1352 - 0.15625 - var1,
         var0.field_1351 + -0.15F - var1,
         var0.field_1350 - 0.15625 - var1,
         var0.field_1352 + 0.15625 + var1,
         var0.field_1351 + -0.15F + 0.3125 + var1,
         var0.field_1350 + 0.15625 + var1
      );
   }

   private static boolean intersects(class_238 var0, class_243 var1, class_243 var2) {
      return var0.method_992(var1, var2).isPresent();
   }

   private static boolean finite(class_243 var0) {
      return Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   record i(class_243 direction, class_243 position, int ticks) {
   }
}
