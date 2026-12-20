package dev.uwuclient.o0;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_922;

public final class x extends class_3887<class_10055, class_591> {
   private static final class_2960 WOOL = class_2960.method_60656("textures/block/white_wool.png");
   private static final class_1921 FELT = class_12249.method_75994(WOOL);
   private static final class_1921 SHINE = class_12249.method_76014(WOOL);

   public x(class_3883<class_10055, class_591> var1) {
      super(var1);
   }

   public void method_4199(class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6) {
      if (r.wears(var4)) {
         class_591 var7 = (class_591)this.method_17165();
         b.r var8 = r.update(var4, var7);
         if (var8.vertices != 0) {
            int var9 = class_922.method_23622(var4, 0.0F);
            var1.method_22903();
            var7.method_63512().method_22703(var1);
            var7.field_3398.method_22703(var1);
            var2.method_73483(var1, FELT, (var3x, var4x) -> var8.emit(var3x, var4x, var3, var9));
            if (var8.glows) {
               var2.method_73483(var1, SHINE, (var2x, var3x) -> var8.emitGlow(var2x, var3x, var3));
            }

            var1.method_22909();
         }
      }
   }
}
