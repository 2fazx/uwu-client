package dev.uwuclient.packages.duels.o_.h;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2354;
import net.minecraft.class_2382;
import net.minecraft.class_2389;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class j {
   private static final int RADIUS = 9;

   private j() {
   }

   static j.p find(class_638 var0, class_746 var1, List<? extends class_1297> var2) {
      class_2338 var3 = class_2338.method_49637(var1.method_23317(), var1.method_23318() + 0.2, var1.method_23321());
      if (!passable(var0, var3)) {
         return null;
      } else {
         HashSet var4 = new HashSet();
         ArrayDeque var5 = new ArrayDeque();
         ArrayList<class_2338> var6 = new ArrayList();
         HashSet var7 = new HashSet();
         var4.add(var3);
         var5.add(var3);

         while (!var5.isEmpty()) {
            class_2338 var8 = (class_2338)var5.poll();
            if (Math.abs(var8.method_10263() - var3.method_10263()) >= 9 || Math.abs(var8.method_10260() - var3.method_10260()) >= 9) {
               return null;
            }

            for (int[] var12 : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
               class_2338 var13 = var8.method_10069(var12[0], 0, var12[1]);
               if (!var4.contains(var13)) {
                  if (passable(var0, var13)) {
                     var4.add(var13);
                     var5.add(var13);
                  } else {
                     for (int var17 : new int[]{1, 0, 2}) {
                        class_2338 var18 = var13.method_10086(var17);
                        if (fence(var0.method_8320(var18)) && var7.add(var18)) {
                           var6.add(var18);
                           break;
                        }
                     }
                  }
               }
            }
         }

         if (!var6.isEmpty() && var4.size() >= 2) {
            for (class_1297 var21 : var2) {
               if (var4.contains(class_2338.method_49637(var21.method_23317(), var3.method_10264(), var21.method_23321()))
                  && Math.abs(var21.method_23318() - var1.method_23318()) < 4.0) {
                  return null;
               }
            }

            double var20 = 0.0;
            double var22 = 0.0;
            double var23 = 0.0;

            for (class_2338 var26 : var6) {
               var20 += var26.method_10263() + 0.5;
               var22 += var26.method_10264() + 0.5;
               var23 += var26.method_10260() + 0.5;
            }

            class_243 var25 = new class_243(var20 / var6.size(), var22 / var6.size(), var23 / var6.size());
            var6.sort(Comparator.comparingDouble(var1x -> var1x.method_19770(var25)));
            class_243 var27 = var1.method_33571();

            for (class_2338 var29 : var6) {
               class_243 var30 = aimAt(var0, var1, var27, var29);
               if (var30 != null) {
                  return new j.p(var29, var30);
               }
            }

            return new j.p((class_2338)var6.get(0), class_243.method_24953((class_2382)var6.get(0)));
         } else {
            return null;
         }
      }
   }

   private static class_243 aimAt(class_638 var0, class_746 var1, class_243 var2, class_2338 var3) {
      class_243 var4 = class_243.method_24953(var3);

      for (double var8 : new double[]{0.0, 0.25, -0.25}) {
         class_243 var10 = var4.method_1031(0.0, var8, 0.0);
         class_243 var11 = var10.method_1019(var10.method_1020(var2).method_1029().method_1021(0.4));
         class_3965 var12 = var0.method_17742(new class_3959(var2, var11, class_3960.field_17559, class_242.field_1348, var1));
         if (var12.method_17783() == class_240.field_1332 && var12.method_17777().equals(var3)) {
            return var12.method_17784();
         }
      }

      return null;
   }

   static boolean fence(class_2680 var0) {
      return var0.method_26204() instanceof class_2354 || var0.method_26204() instanceof class_2349 || var0.method_26204() instanceof class_2389;
   }

   private static boolean passable(class_638 var0, class_2338 var1) {
      class_265 var2 = var0.method_8320(var1).method_26220(var0, var1);
      if (!var2.method_1110() && var2.method_1105(class_2351.field_11052) > 0.2) {
         return false;
      } else {
         class_2338 var3 = var1.method_10084();
         return var0.method_8320(var3).method_26220(var0, var3).method_1110();
      }
   }

record p(class_2338 pos, class_243 aim) {
}
}