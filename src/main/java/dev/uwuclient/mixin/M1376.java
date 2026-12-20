package dev.uwuclient.mixin;

import dev.uwuclient.m.x;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public abstract class M1376 {
   @Inject(
      method = {"method_36549"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$noPoof(CallbackInfo var1) {
      if (x.hidesPoof((class_1309)(Object)this)) {
         var1.cancel();
      }
   }
}
