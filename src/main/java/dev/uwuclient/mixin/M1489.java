package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.eb.y;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class M1489 {
   @Inject(
      method = {"method_3202"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$noOutline(CallbackInfoReturnable<Boolean> var1) {
      if (y.FREECAM.detached()) {
         var1.setReturnValue(false);
      }
   }

   @ModifyExpressionValue(
      method = {"method_3172"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5498;method_31034()Z"
      )}
   )
   private boolean uwuclient$freecamHands(boolean var1) {
      return var1 || y.FREECAM.showsHands();
   }
}
