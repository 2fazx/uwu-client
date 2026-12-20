package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_746.class})
public abstract class M1611 {
   @Inject(
      method = {"method_67270"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$driveHeading(class_241 var1, CallbackInfoReturnable<class_241> var2) {
      if (B0.m303()) {
         var2.setReturnValue(B0.m308((class_241)var2.getReturnValue()));
      }
   }
}
