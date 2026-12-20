package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1517 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimTick(CallbackInfo var1) {
      B0.m238((class_310)(Object)this);
   }

   @ModifyExpressionValue(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_312;method_1613()Z"
      )}
   )
   private boolean uwuclient$grimSmokeMouse(boolean var1) {
      return var1 || B0.m239();
   }
}
