package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class M1523 {
   @Inject(
      method = {"method_3136"},
      at = {@At("RETURN")}
   )
   private void uwuclient$grimAfterMovement(CallbackInfo var1) {
      B0.m245((class_746)(Object)this);
   }
}
