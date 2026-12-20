package dev.uwuclient.packages.duels.o_.x;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2389;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

final class q {
   private static final int REACH = 7;
   private static final int PLACES = 140;
   private static final int DROP = 3;
   private static final class_2338 EDGE = new class_2338(0, Integer.MIN_VALUE, 0);

   private q() {
   }

   static q.m scan(class_638 var0, class_746 var1) {
      class_2338 var2 = class_2338.method_49637(var1.method_23317(), var1.method_23318() + 0.2, var1.method_23321());

      for (int var3 = 0; var3 < 2 && free(var0, var2.method_10074()); var3++) {
         var2 = var2.method_10074();
      }

      if (free(var0, var2) && free(var0, var2.method_10084())) {
         HashSet var15 = new HashSet();
         ArrayDeque var4 = new ArrayDeque();
         var15.add(var2);
         var4.add(var2);
         class_2338 var5 = null;
         class_2338 var6 = null;
         int var7 = Integer.MIN_VALUE;

         while (!var4.isEmpty()) {
            class_2338 var8 = (class_2338)var4.poll();

            for (class_2350 var10 : class_2353.field_11062) {
               class_2338 var11 = var8.method_10093(var10);

               for (int var12 = 1; var12 >= 0; var12--) {
                  class_2338 var13 = var11.method_10086(var12);
                  if (gate(var0.method_8320(var13))) {
                     int var14 = cluster(var0, var13) * 4 + var12 * 3 - (int)Math.sqrt(var13.method_10262(var2));
                     if (var14 > var7) {
                        var7 = var14;
                        var5 = var13;
                        var6 = var8;
                     }
                  }
               }

               class_2338 var16 = step(var0, var8, var11);
               if (var16 != null) {
                  if (var16 == EDGE
                     || Math.abs(var16.method_10263() - var2.method_10263()) > 7
                     || Math.abs(var16.method_10260() - var2.method_10260()) > 7
                     || var15.size() >= 140) {
                     return q.m.OPEN;
                  }

                  if (var15.add(var16)) {
                     var4.add(var16);
                  }
               }
            }
         }

         return new q.m(true, var15.size(), var5, var6, var15);
      } else {
         return q.m.OPEN;
      }
   }

   private static class_2338 step(class_638 var0, class_2338 var1, class_2338 var2) {
      if (free(var0, var2) && free(var0, var2.method_10084())) {
         class_2338 var5 = var2;

         for (int var6 = 0; var6 <= 3; var6++) {
            if (!free(var0, var5.method_10074())) {
               return var5;
            }

            var5 = var5.method_10074();
         }

         return EDGE;
      } else {
         class_2680 var3 = var0.method_8320(var2);
         class_265 var4 = var3.method_26220(var0, var2);
         return !var4.method_1110()
               && var4.method_1105(class_2351.field_11052) <= 1.0
               && free(var0, var2.method_10084())
               && free(var0, var2.method_10086(2))
               && free(var0, var1.method_10086(2))
            ? var2.method_10084()
            : null;
      }
   }

   private static boolean free(class_638 var0, class_2338 var1) {
      return var0.method_8320(var1).method_26220(var0, var1).method_1110();
   }

   static boolean gate(class_2680 var0) {
      return var0.method_26164(class_3481.field_16584)
         || var0.method_26164(class_3481.field_25147)
         || var0.method_26164(class_3481.field_15504)
         || var0.method_26204() instanceof class_2389;
   }

   private static int cluster(class_638 var0, class_2338 var1) {
      int var2 = 0;

      for (class_2350 var6 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         if (gate(var0.method_8320(var1.method_10093(var6)))) {
            var2++;
         }
      }

      return var2;
   }

record m(boolean closed, int places, class_2338 gate, class_2338 stand, Set<class_2338> inside) {
      static final q.m OPEN = new q.m(false, 0, null, null, Set.of());

      boolean holds(class_243 var1) {
         class_2338 var2 = class_2338.method_49637(var1.field_1352, var1.field_1351 + 0.2, var1.field_1350);
         return this.inside.contains(var2) || this.inside.contains(var2.method_10074()) || this.inside.contains(var2.method_10084());
      }

      class_243 gatePoint() {
         return class_243.method_24953(this.gate);
      }

}
}
