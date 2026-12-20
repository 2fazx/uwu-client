package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2346;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(
   targets = {"net/fabricmc/fabric/impl/base/event/ArrayBackedEvent"},
   remap = false
)
public abstract class StreamM1739 {
   @Shadow
   private Object[] handlers;

   @ModifyVariable(
      method = {"register(Ljava/lang/Object;)V", "register(Lnet/minecraft/class_2960;Ljava/lang/Object;)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private Object uwuclient$streamListener(Object var1) {
      return S2346.listener(var1, this.handlers);
   }
}
