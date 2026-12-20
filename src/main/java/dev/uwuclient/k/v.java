package dev.uwuclient.k;

import net.minecraft.class_2211;
import net.minecraft.class_2246;
import net.minecraft.class_2282;
import net.minecraft.class_2350;
import net.minecraft.class_2393;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4481;
import net.minecraft.class_5542;
import net.minecraft.class_5805;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class v {
   static final int CRYSTALS = 0;
   static final int PLANTS = 1;
   static final int OTHER = 6;
   static final int KINDS = 7;
   private static final int BAMBOO_LIGHT = 9;
   private static final int BAMBOO_TALLEST = 16;
   private static final int GROWN = 1;
   private static final int GROWING = -1;
   private static final int NOTHING = 0;

   private v() {
   }

   static int read(class_638 var0, class_2818 var1, int var2, int[] var3) {
      int var4 = 0;
      class_2826[] var5 = var1.method_12006();
      int var6 = var1.method_12004().method_8326();
      int var7 = var1.method_12004().method_8328();
      class_2339 var8 = new class_2339();
      class_2680 var9 = null;
      int var10 = -1;

      for (int var11 = 0; var11 < var5.length; var11++) {
         class_2826 var12 = var5[var11];
         if (var12 != null && !var12.method_38292() && var12.method_19523(var1x -> counts(kind(var1x), var2))) {
            int var13 = var1.method_31607() + (var11 << 4);

            for (int var14 = 0; var14 < 4096; var14++) {
               int var15 = var14 & 15;
               int var16 = var14 >> 4 & 15;
               int var17 = var14 >> 8;
               class_2680 var18 = var12.method_12254(var15, var17, var16);
               if (var18 != var9) {
                  var9 = var18;
                  var10 = kind(var18);
               }

               if (counts(var10, var2)) {
                  int var19 = says(var0, var8.method_10103(var6 + var15, var13 + var17, var7 + var16), var18, var10);
                  if (var19 == 1) {
                     var3[var10]++;
                  } else if (var19 == -1) {
                     var4 |= 1 << var10;
                  }
               }
            }
         }
      }

      return var4;
   }

   static boolean filled(class_2818 var0, int var1, int var2) {
      class_2826[] var3 = var0.method_12006();

      for (int var4 = 0; var4 < var3.length; var4++) {
         int var5 = var0.method_31607() + (var4 << 4);
         class_2826 var6 = var3[var4];
         if (var6 != null && !var6.method_38292() && var5 + 15 >= var1 && var5 <= var2) {
            int var7 = Math.min(15, var2 - var5);

            for (int var8 = Math.max(0, var1 - var5) << 8; var8 < var7 + 1 << 8; var8++) {
               if (!var6.method_12254(var8 & 15, var8 >> 8, var8 >> 4 & 15).method_26215()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static boolean counts(int var0, int var1) {
      return var0 >= 0 && (var1 >> var0 & 1) != 0;
   }

   private static int kind(class_2680 var0) {
      if (var0.method_26204() instanceof class_5542) {
         return 0;
      } else {
         int var1 = l.kind(var0);
         return var1 >= 0 ? 1 + var1 : (var0.method_27852(class_2246.field_20421) ? 6 : -1);
      }
   }

   private static int says(class_638 var0, class_2339 var1, class_2680 var2, int var3) {
      return switch (var3) {
         case 0 -> !var2.method_27852(class_2246.field_27161)
               && var0.method_8320(var1.method_10098(((class_2350)var2.method_11654(class_5542.field_27087)).method_10153()))
                  .method_27852(class_2246.field_27160)
            ? -1
            : 1;
         case 1 -> var2.method_11654(class_2393.field_22509) < 25
               && var0.method_8320(var1.method_10098(class_2350.field_11036)).method_27852(class_2246.field_10382)
            ? -1
            : 1;
         case 2 -> var2.method_11654(class_5805.field_22509) < 25 && var0.method_8320(var1.method_10098(class_2350.field_11033)).method_26215() ? -1 : 1;
         case 3 -> {
            class_2680 var4 = var0.method_8320(var1.method_10098(class_2350.field_11033));
            boolean var5 = (Boolean)var2.method_11654(class_2541.field_11706)
               || (Boolean)var2.method_11654(class_2541.field_11702)
               || (Boolean)var2.method_11654(class_2541.field_11699)
               || (Boolean)var2.method_11654(class_2541.field_11696);
            yield var4.method_27852(class_2246.field_10597) ? 0 : (var4.method_26215() && var5 ? -1 : 1);
         }
         case 4 -> bamboo(var0, var1, var2);
         case 5 -> var2.method_11654(class_2282.field_10779) == 2 ? 1 : -1;
         default -> var2.method_11654(class_4481.field_20420) == 5 ? 1 : -1;
      };
   }

   private static int bamboo(class_638 var0, class_2339 var1, class_2680 var2) {
      class_2680 var3 = var0.method_8320(var1.method_10098(class_2350.field_11036));
      if (var3.method_27852(class_2246.field_10211)) {
         return 0;
      } else if ((Integer)var2.method_11654(class_2211.field_9916) == 1) {
         return 1;
      } else if (var3.method_26215() && var0.method_22335(var1, 0) >= 9) {
         var1.method_10098(class_2350.field_11033);

         for (int var4 = 1; var4 < 16; var4++) {
            if (!var0.method_8320(var1.method_10098(class_2350.field_11033)).method_27852(class_2246.field_10211)) {
               return -1;
            }
         }

         return 0;
      } else {
         return 0;
      }
   }
}
