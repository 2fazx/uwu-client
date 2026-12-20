package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;

final class i {
   private static class_437 aside;
   private static class_1799 held;

   private i() {
   }

   static boolean free(class_310 var0) {
      return var0.field_1755 == null || dh.playsOn() && B2.m20(var0);
   }

   static boolean ready(class_310 var0, class_746 var1) {
      return var0.field_1761 != null
         && var0.field_1687 == var1.method_73183()
         && var0.method_1560() == var1
         && !var0.method_1493()
         && var0.method_18506() == null
         && free(var0)
         && var1.method_5805()
         && !var1.method_7325()
         && !pressed(var0.field_1690.field_1886)
         && !pressed(var0.field_1690.field_1904)
         && !var1.method_3144()
         && !var1.method_6115()
         && !o.busy()
         && !B2.m2(var1);
   }

   private static boolean pressed(class_304 var0) {
      return var0.method_1434() || ((M1384)var0).uwuclient$clickCount() > 0;
   }

   static boolean room(class_310 var0) {
      return free(var0) && !(var0.field_1755 instanceof class_408);
   }

   static void setAside(class_310 var0) {
      if (var0.field_1755 != null && room(var0)) {
         aside = var0.field_1755;
      }
   }

   static void giveBack(class_310 var0) {
      class_437 var1 = aside;
      aside = null;
      if (var1 != null && var0.field_1755 == null) {
         var0.method_1507(var1);
      }
   }

   static boolean letGo(class_310 var0) {
      if (var0.field_1761 != null && var0.field_1761.method_2923()) {
         var0.field_1761.method_2925();
         return true;
      } else {
         return false;
      }
   }

   static boolean use(class_310 var0, class_746 var1, class_1268 var2) {
      class_1799 var3 = var1.method_5998(var2);
      if (ready(var0, var1) && !var3.method_7960() && !var1.method_7357().method_7904(var3)) {
         letGo(var0);
         if (var0.field_1761.method_2919(var1, var2) instanceof class_9860 var4) {
            if (var4.comp_2909() == class_9861.field_52427) {
               var1.method_6104(var2);
               var1.method_7350();
            }

            var0.field_1773.field_4012.method_3215(var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean useOn(class_310 var0, class_746 var1, class_3965 var2, boolean var3) {
      if (ready(var0, var1) && !var1.method_5715()) {
         letGo(var0);
         class_1799 var4 = var1.method_6047();
         int var5 = var4.method_7947();
         if (!(var0.field_1761.method_2896(var1, class_1268.field_5808, var2) instanceof class_9860 var6)) {
            return var3;
         } else {
            if (var6.comp_2909() == class_9861.field_52427) {
               var1.method_6104(class_1268.field_5808);
               var1.method_7350();
               if (!var4.method_7960() && (var5 != var4.method_7947() || var1.method_56992())) {
                  var0.field_1773.field_4012.method_3215(class_1268.field_5808);
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static void harmless(class_746 var0, dp var1) {
      class_1661 var2 = var0.method_31548();
      int var3 = var1.sword >= 0 && var1.sword < 9 ? var1.sword : var1.tool;

      for (int var4 = 8; var4 >= 0; var4--) {
         var3 = var2.method_5438(var4).method_7960() ? var4 : var3;
      }

      if (var3 >= 0 && var3 < 9 && var2.method_67532() != var3) {
         var2.method_61496(var3);
      }
   }

   static void hold(class_310 var0, boolean var1) {
      held = var1 && var0.field_1724 != null && var0.field_1724.method_6115() ? var0.field_1724.method_6030() : null;
   }

   static boolean holding(class_746 var0) {
      return held != null && var0.method_6115() && var0.method_6030() == held;
   }
}
