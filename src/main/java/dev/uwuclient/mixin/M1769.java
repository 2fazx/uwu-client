package dev.uwuclient.mixin;

import dev.uwuclient.eb.y;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public abstract class M1769 {
   @Inject(
      method = {"method_8532"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$visibleTime(CallbackInfoReturnable<Long> var1) {
      if ((Object)this instanceof class_638 var2 && y.TIME.appliesTo(var2)) {
         var1.setReturnValue(y.TIME.visualTime(var1.getReturnValueJ()));
      }
   }
}
