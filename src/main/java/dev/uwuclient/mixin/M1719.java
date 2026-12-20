package dev.uwuclient.mixin;

import dev.uwuclient.o5.z;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1719 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$lancePlan(CallbackInfo var1) {
      z.tick((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1590(Z)V"
      )}
   )
   private void uwuclient$lanceActions(CallbackInfo var1) {
      z.attackTick((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1574"},
      at = {@At("TAIL")}
   )
   private void uwuclient$lanceFall(CallbackInfo var1) {
      z.endTick((class_310)(Object)this);
   }
}
