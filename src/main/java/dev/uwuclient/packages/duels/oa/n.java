package dev.uwuclient.packages.duels.oa;

import dev.uwuclient.mixin.M1384;
import net.minecraft.class_310;

public final class n {
   private n() {
   }

   public static void click(class_310 var0) {
      M1384 var1 = (M1384)var0.field_1690.field_1886;
      if (var1.uwuclient$clickCount() == 0) {
         var1.uwuclient$setClickCount(1);
      }
   }

}
