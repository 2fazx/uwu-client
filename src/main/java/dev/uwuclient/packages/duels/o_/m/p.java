package dev.uwuclient.packages.duels.o_.m;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.opt.EnumValues;
import java.util.function.Predicate;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class p {
   private static final double[][] FACE_POINTS = new double[][]{{0.0, 0.0}, {0.28, 0.0}, {-0.28, 0.0}, {0.0, 0.28}, {0.0, -0.28}};

   private p() {
   }

   static boolean loaded(class_310 var0, class_2338 var1) {
      return var0.field_1687.method_22340(var1) && !var0.field_1687.method_31606(var1) && var0.field_1687.method_8621().method_11952(var1);
   }

   static class_3965 clip(class_310 var0, class_243 var1, class_243 var2) {
      return var0.field_1687.method_17742(new class_3959(var1, var2, class_3960.field_17559, class_242.field_1348, var0.field_1724));
   }

   static boolean base(class_2680 var0) {
      return var0.method_27852(class_2246.field_10540) || var0.method_27852(class_2246.field_9987);
   }

   static boolean inert(class_310 var0, class_2338 var1) {
      if (!loaded(var0, var1)) {
         return false;
      } else {
         class_2680 var2 = var0.field_1687.method_8320(var1);
         return var2.method_26234(var0.field_1687, var1)
            && !var2.method_31709()
            && !var2.method_27852(class_2246.field_23152)
            && !var2.method_27852(class_2246.field_9980)
            && !var2.method_27852(class_2246.field_16336)
            && !var2.method_27852(class_2246.field_16329)
            && !var2.method_27852(class_2246.field_10083)
            && !var2.method_27852(class_2246.field_10179)
            && !var2.method_26164(class_3481.field_25147)
            && !var2.method_26164(class_3481.field_15487)
            && !var2.method_26164(class_3481.field_15493);
      }
   }

   static boolean clearBlock(class_310 var0, class_2338 var1) {
      return loaded(var0, var1)
         && var0.field_1687.method_8320(var1).method_45474()
         && var0.field_1687.method_8316(var1).method_15769()
         && var0.field_1687.method_8628(class_2246.field_10540.method_9564(), var1, class_3726.method_67715(var0.field_1724));
   }

   static class_243 crystalCenter(class_2338 var0) {
      return new class_243(var0.method_10263() + 0.5, var0.method_10264() + 1.0, var0.method_10260() + 0.5);
   }

   static class_238 crystalBox(class_2338 var0) {
      return new class_238(
         var0.method_10263() - 0.5,
         var0.method_10264() + 1.0,
         var0.method_10260() - 0.5,
         var0.method_10263() + 1.5,
         var0.method_10264() + 3.0,
         var0.method_10260() + 1.5
      );
   }

   static boolean crystalSpace(class_310 var0, class_2338 var1, Predicate<class_1297> var2) {
      class_2338 var3 = var1.method_10084();
      if (loaded(var0, var3.method_10084()) && var0.field_1687.method_22347(var3)) {
         class_238 var4 = new class_238(
            var3.method_10263(), var3.method_10264(), var3.method_10260(), var3.method_10263() + 1, var3.method_10264() + 2, var3.method_10260() + 1
         );

         for (class_1297 var6 : var0.field_1687.method_8335(null, var4)) {
            if (var2 == null || !var2.test(var6)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static boolean crystalHittable(class_310 var0, class_2338 var1) {
      class_243 var2 = var0.field_1724.method_33571();
      class_238 var3 = crystalBox(var1);
      double var4 = var2.field_1352 - class_3532.method_15350(var2.field_1352, var3.field_1323, var3.field_1320);
      double var6 = var2.field_1351 - class_3532.method_15350(var2.field_1351, var3.field_1322, var3.field_1325);
      double var8 = var2.field_1350 - class_3532.method_15350(var2.field_1350, var3.field_1321, var3.field_1324);
      return var4 * var4 + var6 * var6 + var8 * var8 <= class_3532.method_33723(var0.field_1724.method_55755() - 0.2);
   }

   static class_3965 faceAim(class_310 var0, class_2338 var1, class_2350 var2, Predicate<class_1297> var3) {
      return faceAim(var0, var1, var2, var3, null);
   }

   static class_3965 faceAim(class_310 var0, class_2338 var1, class_2350 var2, Predicate<class_1297> var3, class_238 var4) {
      if (!loaded(var0, var1)) {
         return null;
      } else {
         class_243 var5 = var0.field_1724.method_33571();
         class_243 var6 = B0.m75(var0.field_1724);
         double var7 = var0.field_1724.method_55754() - 0.3;
         class_243 var9 = var1.method_46558();
         class_3965 var10 = null;
         double var11 = -2.0;

         for (class_2350 var16 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            if (var2 == null || var16 == var2) {
               double var17 = var9.field_1352 + var16.method_10148() * 0.5;
               double var19 = var9.field_1351 + var16.method_10164() * 0.5;
               double var21 = var9.field_1350 + var16.method_10165() * 0.5;
               if (!(
                  (var5.field_1352 - var17) * var16.method_10148()
                        + (var5.field_1351 - var19) * var16.method_10164()
                        + (var5.field_1350 - var21) * var16.method_10165()
                     <= 0.02
               )) {
                  for (double[] var26 : FACE_POINTS) {
                     class_243 var27 = switch (var16.method_10166()) {
                        case field_11048 -> new class_243(var17, var19 + var26[0], var21 + var26[1]);
                        case field_11052 -> new class_243(var17 + var26[0], var19, var21 + var26[1]);
                        case field_11051 -> new class_243(var17 + var26[0], var19 + var26[1], var21);
                        default -> throw new MatchException(null, null);
                     };
                     class_243 var28 = var27.method_1020(var5);
                     double var29 = var28.method_1033();
                     if (!(var29 > var7) && !(var29 < 1.0E-4)) {
                        class_3965 var31 = clip(var0, var5, var5.method_1019(var28.method_1021((var29 + 0.05) / var29)));
                        if (var31.method_17783() == class_240.field_1332 && var31.method_17777().equals(var1) && var31.method_17780() == var16) {
                           double var32 = var6.method_1026(var28.method_1021(1.0 / var29));
                           if (!(var32 <= var11)
                              && (var4 == null || !var4.method_992(var5, var31.method_17784()).isPresent())
                              && !obstructed(var0, var5, var31.method_17784(), var3)) {
                              var11 = var32;
                              var10 = var31;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var10;
      }
   }

   static class_3965 support(class_310 var0, class_2338 var1, class_2338 var2) {
      if (!clearBlock(var0, var1)) {
         return null;
      } else {
         class_243 var3 = B0.m75(var0.field_1724);
         class_243 var4 = var0.field_1724.method_33571();
         class_3965 var5 = null;
         double var6 = -2.0;

         for (class_2350 var11 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_2338 var12 = var1.method_10093(var11);
            if (!var12.equals(var2) && inert(var0, var12)) {
               class_3965 var13 = faceAim(var0, var12, var11.method_10153(), null);
               if (var13 != null) {
                  double var14 = var3.method_1026(var13.method_17784().method_1020(var4).method_1029());
                  if (var14 > var6) {
                     var6 = var14;
                     var5 = var13;
                  }
               }
            }
         }

         return var5;
      }
   }

   static class_243 entityAim(class_310 var0, class_1297 var1) {
      class_238 var2 = var1.method_5829();
      class_243 var3 = var0.field_1724.method_33571();
      class_243 var4 = B0.m75(var0.field_1724);
      double var5 = var0.field_1724.method_55755() - 0.12;
      double var7 = (var2.field_1323 + var2.field_1320) / 2.0;
      double var9 = (var2.field_1321 + var2.field_1324) / 2.0;
      class_243 var11 = null;
      double var12 = -2.0;

      for (double var17 : new double[]{0.15, 0.4, 0.65, 0.9}) {
         class_243 var19 = new class_243(var7, var2.field_1322 + var2.method_17940() * var17, var9);
         class_243 var20 = var2.method_1006(var3) ? var3 : (class_243)var2.method_992(var3, var19).orElse(null);
         if (var20 != null
            && !(var3.method_1025(var20) > var5 * var5)
            && clip(var0, var3, var20).method_17783() == class_240.field_1333
            && !obstructed(var0, var3, var20, var1x -> var1x == var1)) {
            double var21 = var4.method_1026(var19.method_1020(var3).method_1029());
            if (var21 > var12) {
               var12 = var21;
               var11 = var19;
            }
         }
      }

      return var11;
   }

   static boolean obstructed(class_310 var0, class_243 var1, class_243 var2, Predicate<class_1297> var3) {
      for (class_1297 var5 : var0.field_1687
         .method_8333(var0.field_1724, new class_238(var1, var2).method_1014(1.0), var0x -> var0x.method_5863() && !var0x.method_7325())) {
         if (var3 == null || !var3.test(var5)) {
            class_238 var6 = var5.method_5829().method_1014(var5.method_5871());
            if (var6.method_1006(var1) || var6.method_992(var1, var2).isPresent()) {
               return true;
            }
         }
      }

      return false;
   }

   static class_3965 viewBlock(class_310 var0, Predicate<class_1297> var1) {
      class_746 var2 = var0.field_1724;
      return ray(var0, var2.method_33571(), B0.m75(var2), var1);
   }

   static class_3965 sentBlock(class_310 var0, Predicate<class_1297> var1) {
      class_746 var2 = var0.field_1724;
      M1706 var3 = (M1706)var2;
      class_243 var4 = new class_243(var3.uwuclient$xLast(), var3.uwuclient$yLast() + var2.method_5751(), var3.uwuclient$zLast());
      return ray(var0, var4, class_243.method_1030(var3.uwuclient$xRotLast(), var3.uwuclient$yRotLast()), var1);
   }

   private static class_3965 ray(class_310 var0, class_243 var1, class_243 var2, Predicate<class_1297> var3) {
      double var4 = var0.field_1724.method_55754() - 0.05;
      class_3965 var6 = clip(var0, var1, var1.method_1019(var2.method_1021(var4)));
      if (var6.method_17783() == class_240.field_1332 && !(var1.method_1025(var6.method_17784()) > var4 * var4)) {
         return obstructed(var0, var1, var6.method_17784(), var3) ? null : var6;
      } else {
         return null;
      }
   }

   static boolean anchorsExplode(class_1937 var0, class_2338 var1) {
      return !(Boolean)var0.method_75728().method_75697(class_12206.field_63757, var1);
   }

   static boolean gate(class_2680 var0) {
      return var0.method_26164(class_3481.field_16584)
         || var0.method_26164(class_3481.field_25147)
         || var0.method_26164(class_3481.field_15504)
         || var0.method_26164(class_3481.field_61890);
   }

   static boolean hazard(class_310 var0, class_2338 var1) {
      class_2680 var2 = var0.field_1687.method_8320(var1);
      return !var0.field_1687.method_8316(var1).method_15769()
         || var2.method_27852(class_2246.field_10343)
         || var2.method_27852(class_2246.field_10029)
         || var2.method_27852(class_2246.field_10092)
         || var2.method_27852(class_2246.field_17350)
         || var2.method_27852(class_2246.field_23860)
         || var2.method_27852(class_2246.field_27879)
         || var2.method_27852(class_2246.field_16999)
         || var2.method_27852(class_2246.field_10606)
         || var2.method_27852(class_2246.field_28048);
   }

   static boolean fire(class_310 var0, class_2338 var1) {
      return var0.field_1687.method_8320(var1).method_26164(class_3481.field_21952);
   }

}
