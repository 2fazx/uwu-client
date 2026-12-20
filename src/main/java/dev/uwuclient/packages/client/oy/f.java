package dev.uwuclient.packages.client.oy;

import dev.uwuclient.mixin.M1392;
import net.minecraft.class_10185;
import net.minecraft.class_1659;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class f {
   private f() {
   }

   public static boolean still(class_746 var0) {
      class_10185 var1 = var0.method_71091();
      return !var1.comp_3159()
         && !var1.comp_3160()
         && !var1.comp_3161()
         && !var1.comp_3162()
         && !var1.comp_3163()
         && !var1.comp_3164()
         && !((M1392)var0).uwuclient$wasSprinting();
   }

   public static boolean chatHidden(class_310 var0) {
      return var0.field_1690.method_42539().method_41753() == class_1659.field_7536;
   }

}
