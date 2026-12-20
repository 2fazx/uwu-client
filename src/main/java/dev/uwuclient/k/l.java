package dev.uwuclient.k;

import net.minecraft.class_2211;
import net.minecraft.class_2246;
import net.minecraft.class_2282;
import net.minecraft.class_2393;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3481;
import net.minecraft.class_5805;
import net.minecraft.class_2338.class_2339;

final class l {
   private static final int BAMBOO_MIN = 12;
   private static final int BAMBOO_MAX = 16;
   private static final int VINES_MIN = 7;
   private static final int KELP_YOUNGEST = 20;
   private static final int CAVE_VINE_YOUNGEST = 23;
   private static final int NOTHING = 0;
   private static final int DONE = 1;
   private static final int OPEN = 2;
   private static final int WILD = 3;

   private l() {
   }

   static l.p read(class_2818 var0) {
      class_2826[] var1 = var0.method_12006();
      int[] var2 = null;
      int[] var3 = null;
      int[] var4 = null;
      int var5 = 0;
      int var6 = var0.method_12004().method_8326();
      int var7 = var0.method_12004().method_8328();
      class_2339 var8 = new class_2339();

      for (int var9 = 0; var9 < var1.length; var9++) {
         class_2826 var10 = var1[var9];
         if (var10 != null && !var10.method_38292() && var10.method_19523(l::counts)) {
            var5++;
            int var11 = var0.method_31607() + (var9 << 4);

            for (int var12 = 0; var12 < 16; var12++) {
               for (int var13 = 0; var13 < 16; var13++) {
                  for (int var14 = 0; var14 < 16; var14++) {
                     class_2680 var15 = var10.method_12254(var14, var12, var13);
                     int var16 = kind(var15);
                     if (var16 >= 0) {
                        int var17 = says(var0, var8, var15, var16, var6 + var14, var11 + var12, var7 + var13);
                        if (var17 != 0) {
                           if (var2 == null) {
                              var2 = new int[5];
                              var3 = new int[5];
                              var4 = new int[5];
                           }

                           (var17 == 1 ? var2 : (var17 == 2 ? var3 : var4))[var16]++;
                        }
                     }
                  }
               }
            }
         }
      }

      return new l.p(var2 == null ? x.p.NONE : new x.p(var2, var3, var4), var5);
   }

   private static boolean counts(class_2680 var0) {
      return kind(var0) >= 0;
   }

   static int kind(class_2680 var0) {
      if (var0.method_27852(class_2246.field_9993)) {
         return 0;
      } else if (var0.method_27852(class_2246.field_10597)) {
         return 2;
      } else if (var0.method_27852(class_2246.field_28675)) {
         return 1;
      } else if (var0.method_27852(class_2246.field_10211)) {
         return 3;
      } else {
         return var0.method_27852(class_2246.field_10302) ? 4 : -1;
      }
   }

   private static int says(class_2818 var0, class_2339 var1, class_2680 var2, int var3, int var4, int var5, int var6) {
      switch (var3) {
         case 0:
            int var11 = (Integer)var2.method_11654(class_2393.field_22509);
            if (var11 == 25) {
               return 1;
            } else {
               class_2680 var12 = var0.method_8320(var1.method_10103(var4, var5 + 1, var6));
               if (var12.method_27852(class_2246.field_10382)) {
                  return var11 >= 20 ? 2 : 0;
               }

               return var12.method_26164(class_3481.field_15467) ? 0 : 1;
            }
         case 1:
            int var10 = (Integer)var2.method_11654(class_5805.field_22509);
            if (var10 == 25) {
               return 1;
            }

            return var10 >= 23 && var0.method_8320(var1.method_10103(var4, var5 - 1, var6)).method_26215() ? 2 : 0;
         case 2:
            class_2680 var9 = var0.method_8320(var1.method_10103(var4, var5 - 1, var6));
            if (var9.method_27852(class_2246.field_10597)) {
               return 0;
            } else {
               if (var9.method_26215()) {
                  return !var2.method_11654(class_2541.field_11706)
                        && !var2.method_11654(class_2541.field_11702)
                        && !var2.method_11654(class_2541.field_11699)
                        && !var2.method_11654(class_2541.field_11696)
                     ? 0
                     : 2;
               }

               int var8 = 1;

               while (var8 < 7 && var0.method_8320(var1.method_10103(var4, var5 + var8, var6)).method_27852(class_2246.field_10597)) {
                  var8++;
               }

               return var8 == 7 ? 1 : 0;
            }
         case 3:
            if ((Integer)var2.method_11654(class_2211.field_9916) == 1
               && !var0.method_8320(var1.method_10103(var4, var5 + 1, var6)).method_27852(class_2246.field_10211)) {
               int var7 = 1;

               while (var7 <= 17 && var0.method_8320(var1.method_10103(var4, var5 - var7, var6)).method_27852(class_2246.field_10211)) {
                  var7++;
               }

               return var7 >= 12 && var7 <= 16 ? 1 : 3;
            }

            return 0;
         default:
            return var2.method_11654(class_2282.field_10779) == 2 ? 1 : 2;
      }
   }

   record p(x.p counts, int cost) {
   }
}
