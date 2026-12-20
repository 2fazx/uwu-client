package dev.uwuclient.mixin;

import dev.uwuclient.o4.f;
import java.util.ArrayList;
import java.util.EnumSet;
import net.minecraft.class_2703;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_2703.class_2705;
import net.minecraft.class_2703.class_5893;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1516 {
   @Inject(
      method = {"method_11113"},
      at = {@At("HEAD")}
   )
   private void uwuclient$goliathTwice(class_2703 var1, CallbackInfo var2) {
      if (var1.method_46327().contains(class_5893.field_29136) && class_310.method_1551().method_18854()) {
         for (class_2705 var4 : var1.method_46330()) {
            class_640 var5 = var4.comp_1106() != null ? ((class_634)(Object)this).method_2871(var4.comp_1106()) : null;
            if (var5 != null) {
               f.twice(var5.method_2966().name());
            }
         }
      }
   }

   @Inject(
      method = {"method_11113"},
      at = {@At("TAIL")}
   )
   private void uwuclient$goliathNews(class_2703 var1, CallbackInfo var2) {
      EnumSet var3 = var1.method_46327();
      if (!var3.contains(class_5893.field_29136)) {
         f.y var4;
         if (var3.contains(class_5893.field_29137)) {
            var4 = f.y.GAME_MODE;
         } else {
            if (var3.size() != 2 || !var3.contains(class_5893.field_29139) || !var3.contains(class_5893.field_52324) || var1.method_46329().size() > 3) {
               return;
            }

            var4 = f.y.SORTED;
         }

         ArrayList var5 = new ArrayList(var1.method_46329().size());

         for (class_2705 var7 : var1.method_46329()) {
            if (var7.comp_1106() != null) {
               var5.add(var7.comp_1106());
            }
         }

         f.heard(var4, var5);
      }
   }
}
