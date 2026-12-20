package dev.uwuclient.packages.duels.o_.m;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.class_10707;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7924;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class g {
   static final float CRYSTAL = 6.0F;
   static final float ANCHOR = 5.0F;

   private g() {
   }

   static float damage(class_1937 var0, class_1309 var1, class_243 var2, float var3, class_2338 var4, class_2338 var5) {
      return damage(var0, var1, var1.method_5829(), var2, var3, var4, var5);
   }

   static float damage(class_1937 var0, class_1309 var1, class_238 var2, class_243 var3, float var4, class_2338 var5, class_2338 var6) {
      return reduce(var1, raw(var0, var1, var2, var3, var4, var5, var6));
   }

   static float raw(class_1937 var0, class_1309 var1, class_238 var2, class_243 var3, float var4, class_2338 var5, class_2338 var6) {
      if (!var1.method_7325() && !(var1 instanceof class_1657 var7 && (var7.method_68878() || var7.method_31549().field_7480))) {
         double var20 = var4 * 2.0;
         double var9 = (var2.field_1323 + var2.field_1320) / 2.0 - var3.field_1352;
         double var11 = var2.field_1322 - var3.field_1351;
         double var13 = (var2.field_1321 + var2.field_1324) / 2.0 - var3.field_1350;
         double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13) / var20;
         if (var15 > 1.0) {
            return 0.0F;
         } else {
            double var17 = (1.0 - var15) * seen(var0, var3, var1, var2, var5, var6);
            float var19 = (float)((var17 * var17 + var17) / 2.0 * 7.0 * var20 + 1.0);
            if (var1 instanceof class_1657) {
               var19 = switch (var0.method_8407()) {
                  case field_5801 -> 0.0F;
                  case field_5805 -> Math.min(var19 / 2.0F + 1.0F, var19);
                  case field_5802 -> var19;
                  case field_5807 -> var19 * 3.0F / 2.0F;
                  default -> throw new MatchException(null, null);
               };
            }

            if (var19 <= 0.0F) {
               return 0.0F;
            } else {
               var19 -= shielded(var0, var1, var3, var19, var5 != null);
               return Math.max(0.0F, var19);
            }
         }
      } else {
         return 0.0F;
      }
   }

   static float reduce(class_1309 var0, float var1) {
      if (var1 <= 0.0F) {
         return 0.0F;
      } else {
         float var2 = var0.method_6096();
         float var3 = (float)var0.method_45325(class_5134.field_23725);
         float var4 = class_3532.method_15363(var2 - var1 / (2.0F + var3 / 4.0F), var2 * 0.2F, 20.0F);
         var1 *= 1.0F - var4 / 25.0F;
         class_1293 var5 = var0.method_6112(class_1294.field_5907);
         if (var5 != null) {
            var1 = Math.max(var1 * (25 - (var5.method_5578() + 1) * 5) / 25.0F, 0.0F);
         }

         int var6 = Math.min(20, protection(var0));
         return var1 * (1.0F - var6 / 25.0F);
      }
   }

   static float life(class_1309 var0) {
      float var1 = var0.method_6032();
      return (Float.isNaN(var1) ? var0.method_6063() : var1) + Math.max(0.0F, var0.method_6067());
   }

   static boolean holdsTotem(class_1309 var0) {
      return var0.method_6047().method_57826(class_9334.field_54274) || var0.method_6079().method_57826(class_9334.field_54274);
   }

   private static float seen(class_1937 var0, class_243 var1, class_1309 var2, class_238 var3, class_2338 var4, class_2338 var5) {
      double var6 = 1.0 / ((var3.field_1320 - var3.field_1323) * 2.0 + 1.0);
      double var8 = 1.0 / ((var3.field_1325 - var3.field_1322) * 2.0 + 1.0);
      double var10 = 1.0 / ((var3.field_1324 - var3.field_1321) * 2.0 + 1.0);
      double var12 = (1.0 - Math.floor(1.0 / var6) * var6) / 2.0;
      double var14 = (1.0 - Math.floor(1.0 / var10) * var10) / 2.0;
      if (!(var6 < 0.0) && !(var8 < 0.0) && !(var10 < 0.0)) {
         int var16 = 0;
         int var17 = 0;

         for (double var18 = 0.0; var18 <= 1.0; var18 += var6) {
            for (double var20 = 0.0; var20 <= 1.0; var20 += var8) {
               for (double var22 = 0.0; var22 <= 1.0; var22 += var10) {
                  class_243 var24 = new class_243(
                     class_3532.method_16436(var18, var3.field_1323, var3.field_1320) + var12,
                     class_3532.method_16436(var20, var3.field_1322, var3.field_1325),
                     class_3532.method_16436(var22, var3.field_1321, var3.field_1324) + var14
                  );
                  if (!blocked(var0, var24, var1, var2, var4, var5)) {
                     var16++;
                  }

                  var17++;
               }
            }
         }

         return (float)var16 / var17;
      } else {
         return 0.0F;
      }
   }

   private static boolean blocked(class_1937 var0, class_243 var1, class_243 var2, class_1309 var3, class_2338 var4, class_2338 var5) {
      if (var4 == null && var5 == null) {
         return var0.method_17742(new class_3959(var1, var2, class_3960.field_17558, class_242.field_1348, var3)).method_17783() != class_240.field_1333;
      } else {
         class_3726 var6 = class_3726.method_16195(var3);
         return (Boolean)class_1922.method_17744(var1, var2, var6, (var5x, var6x) -> {
            if (var6x.equals(var4)) {
               return null;
            } else {
               class_265 var7 = var6x.equals(var5) ? class_259.method_1077() : var0.method_8320(var6x).method_26194(var0, var6x, var5x);
               return var7.method_1092(var1, var2, var6x) != null ? Boolean.TRUE : null;
            }
         }, var0x -> Boolean.FALSE);
      }
   }

   private static float shielded(class_1937 var0, class_1309 var1, class_243 var2, float var3, boolean var4) {
      class_1799 var5 = var1.method_62821();
      class_10707 var6 = var5 == null ? null : (class_10707)var5.method_58694(class_9334.field_56396);
      if (var6 == null) {
         return 0.0F;
      } else {
         class_1282 var7 = new class_1282(type(var0, var4 ? class_8111.field_42334 : class_8111.field_42332), var2);
         if (var6.comp_3637().<Boolean>map(var7::method_48789).orElse(false)) {
            return 0.0F;
         } else {
            class_243 var8 = var1.method_5631(0.0F, var1.method_5791());
            class_243 var9 = var2.method_1020(var1.method_73189());
            var9 = new class_243(var9.field_1352, 0.0, var9.field_1350).method_1029();
            return var6.method_67202(var7, var3, Math.acos(class_3532.method_15350(var9.method_1026(var8), -1.0, 1.0)));
         }
      }
   }

   private static class_6880<class_8110> type(class_1937 var0, class_5321<class_8110> var1) {
      return var0.method_30349().method_30530(class_7924.field_42534).method_46747(var1);
   }

   private static int protection(class_1309 var0) {
      int var1 = 0;

      for (class_1304 var5 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         class_9304 var6 = var0.method_6118(var5).method_58657();

         for (Entry var8 : var6.method_57539()) {
            if (((class_6880)var8.getKey()).method_40225(class_1893.field_9111)) {
               var1 += var8.getIntValue();
            } else if (((class_6880)var8.getKey()).method_40225(class_1893.field_9107)) {
               var1 += 2 * var8.getIntValue();
            }
         }
      }

      return var1;
   }

}
