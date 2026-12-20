package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1163;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1163.class})
public abstract class M1458 {
   @Inject(
      method = {"method_4962"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void uwuclient$grass(CallbackInfoReturnable<Integer> var0) {
      var0.setReturnValue(B0.m218(var0.getReturnValueI(), "grass"));
   }

   @Inject(
      method = {"method_4966", "method_68163"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void uwuclient$leaves(CallbackInfoReturnable<Integer> var0) {
      var0.setReturnValue(B0.m218(var0.getReturnValueI(), "leaves"));
   }

   @Inject(
      method = {"method_4961"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void uwuclient$water(CallbackInfoReturnable<Integer> var0) {
      var0.setReturnValue(B0.m218(var0.getReturnValueI(), "water"));
   }
}
