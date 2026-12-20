package dev.uwuclient.mixin;

import dev.uwuclient.oz.m;
import net.minecraft.class_10055;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_591.class},
   priority = 1100
)
public abstract class M1473 {
   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$emotePose(class_10055 var1, CallbackInfo var2) {
      m.pose((class_591)(Object)this, var1);
   }
}
