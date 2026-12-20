package dev.uwuclient.oz;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_922;

public final class z extends class_3887<class_10055, class_591> {
   private final y partner = new y();

   public z(class_3883<class_10055, class_591> var1) {
      super(var1);
   }

   public void method_4199(class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6) {
      e.z var7 = e.of(var4);
      if (var7 != null) {
         s.submit(var1, var2, var3, class_922.method_23622(var4, 0.0F), (class_591)this.method_17165(), var7);
         this.partner.submit(var1, var2, var3, var4, var7);
      }
   }
}
