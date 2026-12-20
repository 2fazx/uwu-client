package dev.uwuclient.mixin;

import dev.uwuclient.ea.k;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_4604;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public abstract class M1494 {
   @Inject(
      method = {"method_3950"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$freelookInFront(class_1297 var1, class_4604 var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (var1 != class_310.method_1551().method_1560() && k.hides(var1.method_5829())) {
         var9.setReturnValue(false);
      }
   }
}
