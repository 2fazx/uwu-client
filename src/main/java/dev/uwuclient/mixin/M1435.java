package dev.uwuclient.mixin;

import dev.uwuclient.ey.f;
import net.minecraft.class_11954;
import net.minecraft.class_2586;
import net.minecraft.class_824;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_824.class})
public abstract class M1435 {
   @Inject(
      method = {"method_74348"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$closetCleared(class_2586 var1, float var2, class_11792 var3, CallbackInfoReturnable<class_11954> var4) {
      if (f.active() && f.hidden(var1.method_11016())) {
         var4.setReturnValue(null);
      }
   }
}
