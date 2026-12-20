package dev.uwuclient.mixin;

import dev.uwuclient.qw.z;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/irisshaders/iris/uniforms/CommonUniforms"},
   remap = false
)
public abstract class M1502 {
   @Inject(
      method = {"getNightVision"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0,
      remap = false
   )
   private static void uwuclient$fullbright(CallbackInfoReturnable<Float> var0) {
      float var1 = z.nightVision();
      if (var1 > var0.getReturnValueF()) {
         var0.setReturnValue(var1);
      }
   }
}
