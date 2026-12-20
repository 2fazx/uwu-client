package dev.uwuclient.packages.client.u;

import dev.uwuclient.u.e;
import dev.uwuclient.u.k;
import dev.uwuclient.u.q;
import dev.uwuclient.u.x;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_898;

public final class z {
   private z() {
   }

   public static boolean render(
      class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4, float var5, class_4587 var6, class_11659 var7, int var8, class_898 var9
   ) {
      if (q.shows(var2, var1) && !var0.method_7325()) {
         if (var0.method_6115() && var0.method_6058() == var1) {
            return false;
         } else {
            k var10 = q.selected();
            class_1306 var11 = var1 == class_1268.field_5808 ? var0.method_6068() : var0.method_6068().method_5928();
            int var12 = var11 == class_1306.field_6183 ? 1 : -1;
            float var13 = d.frame(var1, var2, var10, var3);
            e var14 = q.module();
            var6.method_22903();

            boolean var16;
            try {
               if (var12 < 0) {
                  var6.method_22905(-1.0F, 1.0F, 1.0F);
               }

               x var15 = new x(
                  var0,
                  var1,
                  var12,
                  var3,
                  var4,
                  var13,
                  var5,
                  var6,
                  var7,
                  var8,
                  q.camo(var10),
                  var14.size.get().floatValue(),
                  d.otherHandFree(var1),
                  var2.method_7958(),
                  var9
               );
               var16 = var10.drawFirstPerson(var15);
            } finally {
               var6.method_22909();
               dev.uwuclient.f.k.sweeps(true);
            }

            return var16;
         }
      } else {
         return false;
      }
   }

}
