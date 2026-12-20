package dev.uwuclient.of;

import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class l {
   private static final double INSET = 0.02;

   private l() {
   }

   static class_2338 placed(class_1937 var0, class_3965 var1) {
      class_2338 var2 = var1.method_17777();
      return var0.method_8320(var2).method_45474() ? var2 : var2.method_10093(var1.method_17780());
   }

   static boolean free(class_1937 var0, class_2338 var1, class_2680 var2) {
      return var0.method_8320(var1).method_45474() && var0.method_8628(var2, var1, class_3726.method_16194());
   }

   static boolean crystalRoom(class_1937 var0, class_2338 var1) {
      class_2338 var2 = var1.method_10084();
      if (!var0.method_22347(var2)) {
         return false;
      } else {
         double var3 = var2.method_10263();
         double var5 = var2.method_10264();
         double var7 = var2.method_10260();
         return var0.method_8335((class_1297)null, new class_238(var3, var5, var7, var3 + 1.0, var5 + 2.0, var7 + 1.0)).isEmpty();
      }
   }

   static l.j support(class_1937 var0, class_746 var1, class_2338 var2, class_2338 var3) {
      l.j var4 = replaceable(var0, var1, var2);
      if (var4 != null) {
         return var4;
      } else {
         l.j var5 = null;
         double var6 = Double.MAX_VALUE;
         class_243 var8 = var1.method_33571();

         for (class_2350 var12 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_2338 var13 = var2.method_10093(var12);
            if (!var13.equals(var3) && plain(var0, var13)) {
               class_2350 var14 = var12.method_10153();
               l.j var15 = reach(var0, var1, var13, var14);
               if (var15 != null) {
                  double var16 = var8.method_1025(var15.point()) + (var14 == class_2350.field_11036 ? 0.0 : 4.0);
                  if (var16 < var6) {
                     var6 = var16;
                     var5 = var15;
                  }
               }
            }
         }

         return var5;
      }
   }

   private static l.j replaceable(class_1937 var0, class_746 var1, class_2338 var2) {
      class_2680 var3 = var0.method_8320(var2);
      if (!var3.method_26215() && var3.method_45474()) {
         class_265 var4 = var3.method_26218(var0, var2);
         if (var4.method_1110()) {
            return null;
         } else {
            class_243 var5 = var4.method_1107().method_1005().method_1031(var2.method_10263(), var2.method_10264(), var2.method_10260());
            class_243 var6 = var1.method_33571();
            double var7 = var1.method_55754();
            if (var6.method_1025(var5) > var7 * var7) {
               return null;
            } else {
               class_3965 var9 = var0.method_17742(new class_3959(var6, var5, class_3960.field_17559, class_242.field_1348, var1));
               return var9.method_17783() == class_240.field_1332 && var9.method_17777().equals(var2)
                  ? new l.j(var2.method_10062(), var9.method_17780(), var5)
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   static l.j anyFace(class_1937 var0, class_746 var1, class_2338 var2) {
      class_243 var3 = var1.method_33571();
      class_243 var4 = var2.method_46558();
      l.j var5 = null;
      double var6 = -Double.MAX_VALUE;

      for (class_2350 var11 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         class_243 var12 = var3.method_1020(var4);
         double var13 = var12.field_1352 * var11.method_10148() + var12.field_1351 * var11.method_10164() + var12.field_1350 * var11.method_10165();
         if (!(var13 <= var6)) {
            l.j var15 = reach(var0, var1, var2, var11);
            if (var15 != null) {
               var5 = var15;
               var6 = var13;
            }
         }
      }

      return var5;
   }

   static l.j reach(class_1937 var0, class_746 var1, class_2338 var2, class_2350 var3) {
      class_243 var4 = var2.method_46558().method_1031(var3.method_10148() * 0.48, var3.method_10164() * 0.48, var3.method_10165() * 0.48);
      class_243 var5 = var1.method_33571();
      double var6 = var1.method_55754();
      if (var5.method_1025(var4) > var6 * var6) {
         return null;
      } else {
         class_3965 var8 = var0.method_17742(new class_3959(var5, var4, class_3960.field_17559, class_242.field_1348, var1));
         return var8.method_17783() == class_240.field_1332 && var8.method_17777().equals(var2) && var8.method_17780() == var3
            ? new l.j(var2, var3, var4)
            : null;
      }
   }

   static class_243 crystalPoint(class_2338 var0) {
      return new class_243(var0.method_10263() + 0.5, var0.method_10264() + 1.0 - 0.02, var0.method_10260() + 0.5);
   }

   static class_243 hitPoint(class_1297 var0, class_243 var1) {
      class_238 var2 = var0.method_5829().method_1011(0.05);
      class_243 var3 = new class_243(
         Math.clamp(var1.field_1352, var2.field_1323, var2.field_1320),
         Math.clamp(var1.field_1351, var2.field_1322, var2.field_1325),
         Math.clamp(var1.field_1350, var2.field_1321, var2.field_1324)
      );
      return var3.method_1025(var1) < 0.09 ? var2.method_1005() : var3;
   }

   static boolean reaches(class_1937 var0, class_746 var1, class_1297 var2, class_243 var3) {
      class_243 var4 = var1.method_33571();
      class_243 var5 = (class_243)var2.method_5829().method_992(var4, var3).orElse(null);
      if (var5 == null) {
         return false;
      } else {
         double var6 = var1.method_55755();
         return var4.method_1025(var5) > var6 * var6
            ? false
            : var0.method_17742(new class_3959(var4, var5, class_3960.field_17559, class_242.field_1348, var1)).method_17783() == class_240.field_1333;
      }
   }

   static boolean placementSupport(class_1937 var0, class_2338 var1) {
      return var0.method_8320(var1).method_45474() || plain(var0, var1);
   }

   private static boolean plain(class_1937 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      return var2.method_26216()
         && !var2.method_31709()
         && !var2.method_27852(class_2246.field_23152)
         && !var2.method_27852(class_2246.field_9980)
         && !var2.method_27852(class_2246.field_10179)
         && !var2.method_27852(class_2246.field_10375)
         && !var2.method_27852(class_2246.field_10080)
         && !var2.method_27852(class_2246.field_29030);
   }

   record j(class_2338 block, class_2350 face, class_243 point) {
   }
}
