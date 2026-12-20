package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class M1653 {
   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$touchAttack(CallbackInfoReturnable<Boolean> var1) {
      if (B0.m332()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$touchHold(boolean var1, CallbackInfo var2) {
      if (var1 && B0.m333()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$touchDisplay(CallbackInfo var1) {
      if (B0.m334()) {
         var1.cancel();
      }
   }
}
