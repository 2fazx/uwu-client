package dev.uwuclient.mixin;

import dev.uwuclient.d.g;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class M1690 {
   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void uwuclient$shieldBreaker(CallbackInfo var1) {
      g.tick((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void uwuclient$shieldBreakerAttack(CallbackInfoReturnable<Boolean> var1) {
      g.beforeAttack((class_310)(Object)this);
   }
}
