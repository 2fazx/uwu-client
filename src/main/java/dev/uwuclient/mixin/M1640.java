package dev.uwuclient.mixin;

import dev.uwuclient.o1.a;
import net.minecraft.class_2338;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class M1640 {
   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")}
   )
   private void uwuclient$placeDestroyStarted(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      a.destroyStarted(var1);
   }

   @Inject(
      method = {"method_2899"},
      at = {@At("RETURN")}
   )
   private void uwuclient$placeDestroyEnded(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      a.destroyEnded(var2.getReturnValueZ());
   }
}
