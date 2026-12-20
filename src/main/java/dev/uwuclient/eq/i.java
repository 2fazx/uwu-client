package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import net.minecraft.class_10185;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_746;

public final class i extends dev.uwuclient.eb.v {
   public i() {
      super("water_speed", "Water Speed", "Automatically sprint forward in water", "waves", b.MOVEMENT);
   }

   public static boolean sprint(class_1309 var0, boolean var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      return var1 || var0 == var2 && var2 != null && eligible(var2.field_3913.field_54155);
   }

   public static class_10185 input(class_10185 var0) {
      return !var0.comp_3165() && eligible(var0)
         ? new class_10185(var0.comp_3159(), var0.comp_3160(), var0.comp_3161(), var0.comp_3162(), var0.comp_3163(), var0.comp_3164(), true)
         : var0;
   }

   private static boolean eligible(class_10185 var0) {
      if (dev.uwuclient.eb.y.WATER_SPEED.enabled() && f.ready()) {
         class_746 var1 = class_310.method_1551().field_1724;
         if (!var1.method_31549().field_7479
            && !var1.method_6128()
            && !var1.method_5771()
            && var0.comp_3159()
            && !var0.comp_3160()
            && !var0.comp_3164()
            && var1.method_7344().method_7586() > 6) {
            class_2338 var2 = class_2338.method_49637(var1.method_23317(), var1.method_23318() - 0.5, var1.method_23321());
            return var1.method_5799() || var1.method_73183().method_8316(var2).method_15767(class_3486.field_15517);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
