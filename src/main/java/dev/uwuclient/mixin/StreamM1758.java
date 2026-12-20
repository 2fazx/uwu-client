package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2354;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_1140.class_11518;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1140.class})
public abstract class StreamM1758 {
   @Inject(
      method = {"method_4854"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$streamMute(class_1113 var1, CallbackInfoReturnable<class_11518> var2) {
      if (S2354.get().mutes(var1)) {
         var2.setReturnValue(class_11518.field_60956);
      }
   }
}
