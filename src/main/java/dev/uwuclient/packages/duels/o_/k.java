package dev.uwuclient.packages.duels.o_;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2389;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

final class k {
   static final int RADIUS = 12;
   private static final int CELLS = 800;
   private static final int DROP = 3;
   private static final class_2338 EDGE = new class_2338(0, Integer.MIN_VALUE, 0);

   private k() {
   }

   static k.n scan(class_638 var0, class_746 var1, boolean var2) {
      class_2338 var3 = class_2338.method_49637(var1.method_23317(), var1.method_23318() + 0.2, var1.method_23321());
      if (!passable(var0, var3) && passable(var0, var3.method_10084())) {
         var3 = var3.method_10084();
      }

      for (int var4 = 0; var4 < 3 && passable(var0, var3) && !floored(var0, var3); var4++) {
         var3 = var3.method_10074();
      }

      if (!passable(var0, var3)) {
         return null;
      } else {
         HashMap var14 = new HashMap();
         LinkedHashSet<class_2338> var5 = new LinkedHashSet<>();
         ArrayDeque<class_2338> var6 = new ArrayDeque<>();
         var14.put(var3, null);
         var6.add(var3);
         boolean var7 = true;

         while (!var6.isEmpty()) {
            class_2338 var8 = (class_2338)var6.poll();

            for (class_2350 var10 : class_2353.field_11062) {
               class_2338 var11 = var8.method_10093(var10);

               for (int var12 = 0; var12 <= 2; var12++) {
                  class_2338 var13 = var11.method_10086(var12);
                  if (!var5.contains(var13) && gate(var0.method_8320(var13))) {
                     var5.add(var13);
                  }
               }

               class_2338 var18 = step(var0, var8, var11);
               if (var18 != null && !var14.containsKey(var18)) {
                  if (var18 != EDGE
                     && Math.abs(var18.method_10263() - var3.method_10263()) <= 12
                     && Math.abs(var18.method_10260() - var3.method_10260()) <= 12
                     && var14.size() < 800) {
                     var14.put(var18, var8);
                     var6.add(var18);
                  } else {
                     if (var2) {
                        return null;
                     }

                     var7 = false;
                  }
               }
            }
         }

         ArrayList<class_2338> var15 = new ArrayList<>();

         for (class_2338 var17 : var5) {
            if (cluster(var0, var17) >= 2) {
               var15.add(var17.method_10062());
            }
         }

         return new k.n(var7, var3, var15, var14);
      }
   }

   private static class_2338 step(class_638 var0, class_2338 var1, class_2338 var2) {
      if (passable(var0, var2)) {
         class_2338 var5 = var2;

         for (int var4 = 0; var4 <= 3; var4++) {
            if (floored(var0, var5)) {
               return var5;
            }

            var5 = var5.method_10074();
         }

         return EDGE;
      } else {
         class_265 var3 = var0.method_8320(var2).method_26220(var0, var2);
         return !var3.method_1110()
               && var3.method_1105(class_2351.field_11052) <= 1.0
               && passable(var0, var2.method_10084())
               && free(var0, var1.method_10086(2))
            ? var2.method_10084()
            : null;
      }
   }

   static boolean groundBelow(class_638 var0, class_2338 var1) {
      class_2338 var2 = var1;

      for (int var3 = 0; var3 <= 3; var3++) {
         if (floored(var0, var2)) {
            return true;
         }

         var2 = var2.method_10074();
      }

      return false;
   }

   static boolean passable(class_638 var0, class_2338 var1) {
      class_265 var2 = var0.method_8320(var1).method_26220(var0, var1);
      return (var2.method_1110() || var2.method_1105(class_2351.field_11052) <= 0.2) && free(var0, var1.method_10084());
   }

   private static boolean floored(class_638 var0, class_2338 var1) {
      return !var0.method_8320(var1).method_26220(var0, var1).method_1110() || !free(var0, var1.method_10074());
   }

   private static boolean free(class_638 var0, class_2338 var1) {
      return var0.method_8320(var1).method_26220(var0, var1).method_1110();
   }

   static boolean gate(class_2680 var0) {
      return var0.method_26164(class_3481.field_16584)
         || var0.method_26164(class_3481.field_25147)
         || var0.method_26164(class_3481.field_15504)
         || var0.method_26164(class_3481.field_61890)
         || var0.method_26204() instanceof class_2389;
   }

   static boolean pane(class_2680 var0) {
      return var0.method_26204() instanceof class_2389 && !var0.method_26164(class_3481.field_61890);
   }

   static int cluster(class_638 var0, class_2338 var1) {
      int var2 = 0;

      for (class_2350 var6 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         if (gate(var0.method_8320(var1.method_10093(var6)))) {
            var2++;
         }
      }

      return var2;
   }

   static float[] angles(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return new float[]{
         (float)(class_3532.method_15349(var6, var2) * 180.0F / (float)Math.PI) - 90.0F,
         (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI))
      };
   }

record n(boolean closed, class_2338 start, List<class_2338> gates, Map<class_2338, class_2338> from) {
      boolean below(class_243 var1) {
         class_2338 var2 = class_2338.method_49637(var1.field_1352, var1.field_1351 + 0.2, var1.field_1350);

         for (int var3 = -1; var3 <= 5; var3++) {
            if (this.from.containsKey(var2.method_10087(var3))) {
               return true;
            }
         }

         return false;
      }

}
}
