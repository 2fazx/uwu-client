package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1697 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$auraAim(CallbackInfo var1) {
      B0.m360((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1590(Z)V"
      )}
   )
   private void uwuclient$auraAttack(CallbackInfo var1) {
      B0.m361((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1574"},
      at = {@At("TAIL")}
   )
   private void uwuclient$auraBody(CallbackInfo var1) {
      B0.m362((class_310)(Object)this);
   }
}
