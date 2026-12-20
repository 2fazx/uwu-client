package dev.uwuclient.mixin;

import dev.uwuclient.ea.k;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/gl/shader/ShaderLoader"},
   remap = false
)
public abstract class M1498 {
   @Inject(
      method = {"getShaderSource"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private static void uwuclient$freelookCutSource(CallbackInfoReturnable<String> var0) {
      String var1 = k.patch((String)var0.getReturnValue());
      if (var1 != null) {
         var0.setReturnValue(var1);
      }
   }
}
