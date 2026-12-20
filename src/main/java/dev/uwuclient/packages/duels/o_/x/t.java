package dev.uwuclient.packages.duels.o_.x;

import dev.uwuclient.qu.s;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class t {
   private static final double AHEAD = 0.5;
   private static final s.a HELD = new s.a();
   private static final int BLOCKED = 0;
   private static final int CLEAR = 1;
   private static final int HOP = 2;

   private t() {
   }

   static t.y choose(class_638 var0, class_746 var1, class_243 var2, boolean var3, double var4) {
      double var6 = Math.toRadians(var1.method_36454());
      double var8 = Math.sin(var6);
      double var10 = Math.cos(var6);
      t.y var12 = null;
      double var13 = Double.NEGATIVE_INFINITY;

      for (int var15 = -1; var15 <= 1; var15++) {
         if (!var3 || var15 > 0) {
            for (int var16 = -1; var16 <= 1; var16++) {
               if (var15 != 0 || var16 != 0) {
                  class_243 var17 = new class_243(-var8 * var15 + var10 * var16, 0.0, var10 * var15 + var8 * var16).method_1029();
                  double var18 = var17.method_1026(var2);
                  double var20 = var18 + HELD.lead(var15, var16, var1.field_6012);
                  if (var12 == null || !(var20 <= var13)) {
                     int var22 = safe(var0, var1, var17, var4);
                     if (var22 != 0) {
                        var12 = new t.y(var15, var16, var22 == 2, var18);
                        var13 = var20;
                     }
                  }
               }
            }
         }
      }

      if (var12 != null) {
         HELD.held(var12.forward(), var12.left(), var1.field_6012);
      }

      return var12;
   }

   static int safe(class_638 var0, class_746 var1, class_243 var2, double var3) {
      class_243 var5 = var2.method_1021(0.5);
      class_238 var6 = var1.method_5829();
      class_238 var7 = var6.method_997(var5);
      double var8 = 0.0;
      boolean var10 = false;
      if (!var0.method_8587(var1, var7)) {
         if (var0.method_8587(var1, var7.method_989(0.0, 0.6, 0.0))) {
            var8 = 0.6;
         } else {
            if (!var1.method_24828() || !var0.method_8587(var1, var7.method_989(0.0, 1.1, 0.0)) || !var0.method_8587(var1, var6.method_989(0.0, 1.1, 0.0))) {
               return 0;
            }

            var8 = 1.1;
            var10 = true;
         }
      }

      double var11 = (var1.method_24828() ? var3 : Math.max(var3, 3.5)) + var8;

      for (double var16 : new double[]{-0.25, 0.25}) {
         for (double var21 : new double[]{-0.25, 0.25}) {
            class_243 var23 = var1.method_73189().method_1019(var5).method_1031(var16, 0.1 + var8, var21);
            class_3965 var24 = var0.method_17742(
               new class_3959(var23, var23.method_1031(0.0, -var11 - 0.1, 0.0), class_3960.field_17558, class_242.field_1348, var1)
            );
            if (var24.method_17783() == class_240.field_1333) {
               return 0;
            }

            if (hazard(var0, var1, var24.method_17777())
               || hazard(var0, var1, var24.method_17777().method_10084())
               || hazard(var0, var1, class_2338.method_49638(var23))) {
               return 0;
            }
         }
      }

      return var10 ? 2 : 1;
   }

   static boolean runway(class_638 var0, class_746 var1, class_243 var2, double var3, double var5) {
      double var7 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350);
      if (var7 < 1.0E-4) {
         return true;
      } else {
         class_243 var9 = new class_243(var2.field_1352 / var7, 0.0, var2.field_1350 / var7);

         for (double var10 = 0.5; var10 <= var3; var10 += 0.5) {
            class_243 var12 = var1.method_73189().method_1019(var9.method_1021(var10)).method_1031(0.0, 0.6, 0.0);
            class_3965 var13 = var0.method_17742(
               new class_3959(var12, var12.method_1031(0.0, -var5 - 0.6, 0.0), class_3960.field_17558, class_242.field_1348, var1)
            );
            if (var13.method_17783() == class_240.field_1333) {
               return !var0.method_8587(var1, var1.method_5829().method_997(var9.method_1021(var10)).method_989(0.0, 0.6, 0.0)) && var10 > 0.5;
            }

            if (hazard(var0, var1, var13.method_17777()) || hazard(var0, var1, var13.method_17777().method_10084())) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean hazard(class_638 var0, class_746 var1, class_2338 var2) {
      class_2680 var3 = var0.method_8320(var2);
      if (var3.method_27852(class_2246.field_10164)
         || var3.method_27852(class_2246.field_10036)
         || var3.method_27852(class_2246.field_22089)
         || var3.method_27852(class_2246.field_10029)
         || var3.method_27852(class_2246.field_10092)
         || var3.method_27852(class_2246.field_17350)
         || var3.method_27852(class_2246.field_23860)
         || var3.method_27852(class_2246.field_16999)
         || var3.method_27852(class_2246.field_27879)) {
         return true;
      } else if (var3.method_27852(class_2246.field_10343)) {
         return !var0.method_8320(var1.method_24515()).method_27852(class_2246.field_10343);
      } else {
         class_3610 var4 = var0.method_8316(var2);
         return !var4.method_15769() && (!var1.method_5799() || !var4.method_15767(class_3486.field_15517));
      }
   }

record y(int forward, int left, boolean hop, double score) {
}
}
