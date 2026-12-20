package dev.uwuclient.mixin;

import dev.uwuclient.ec.i;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1499 {
   @Inject(
      method = {"method_1511"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$friend(CallbackInfo var1) {
      if (i.middleClick((class_310)(Object)this)) {
         var1.cancel();
      }
   }
}
