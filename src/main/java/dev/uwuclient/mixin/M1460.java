package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1920;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_324;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_324.class})
public abstract class M1460 {
   @Inject(
      method = {"method_1697(Lnet/minecraft/class_2680;Lnet/minecraft/class_1920;Lnet/minecraft/class_2338;I)I"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$leaves(class_2680 var1, class_1920 var2, class_2338 var3, int var4, CallbackInfoReturnable<Integer> var5) {
      if (var1.method_27852(class_2246.field_10539) || var1.method_27852(class_2246.field_9988)) {
         var5.setReturnValue(B0.m218(var5.getReturnValueI(), "leaves"));
      }
   }
}
