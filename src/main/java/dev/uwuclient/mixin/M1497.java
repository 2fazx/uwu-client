package dev.uwuclient.mixin;

import dev.uwuclient.ea.k;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/chunk/ShaderChunkRenderer"},
   remap = false
)
public abstract class M1497 {
   @Inject(
      method = {"compileProgram"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void uwuclient$freelookProgram(@Coerce Object var1, CallbackInfoReturnable<Object> var2) {
      Object var3 = k.program(this, var1);
      if (var3 != null) {
         var2.setReturnValue(var3);
      }
   }

   @Inject(
      method = {"begin"},
      at = {@At("TAIL")},
      require = 0
   )
   private void uwuclient$freelookCutBegin(CallbackInfo var1) {
      k.begin();
   }

   @Inject(
      method = {"end"},
      at = {@At("HEAD")},
      require = 0
   )
   private void uwuclient$freelookCutEnd(CallbackInfo var1) {
      k.end();
   }
}
