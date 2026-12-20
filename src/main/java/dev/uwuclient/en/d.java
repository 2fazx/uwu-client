package dev.uwuclient.en;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_922;

public final class d extends class_3887<class_10055, class_591> {
   private static final class_1921 SURFACE = class_12249.method_75994(w.ALBEDO);
   private static final class_1921 LIGHT = class_12249.method_76014(w.GLOW);

   public d(class_3883<class_10055, class_591> var1) {
      super(var1);
   }

   public void method_4199(class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6) {
      if (e.wears(var4) && w.ready()) {
         l var7 = e.update(var4, var3);
         if (var7.quads() != 0) {
            int var8 = class_922.method_23622(var4, 0.0F);
            var1.method_22903();
            class_591 var9 = (class_591)this.method_17165();
            var9.method_63512().method_22703(var1);
            var9.field_3391.method_22703(var1);
            e.drawn(var4, var1.method_23760().method_23761(), var7);
            var2.method_73483(var1, SURFACE, (var3x, var4x) -> e.emitSurface(var7, var3x, var4x, var3, var8));
            if (e.glows(var7)) {
               var2.method_73483(var1, LIGHT, (var1x, var2x) -> e.emitGlow(var7, var1x, var2x));
            }

            var1.method_22909();
         }
      }
   }
}
