package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class M1577 {
   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void uwuclient$knifeAttackStarts(CallbackInfoReturnable<Boolean> var1) {
      B0.m272();
   }

   @Inject(
      method = {"method_1536"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_6104(Lnet/minecraft/class_1268;)V"
      )}
   )
   private void uwuclient$knifeAttackSwings(CallbackInfoReturnable<Boolean> var1) {
      B0.m273();
   }
}
