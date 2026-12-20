package dev.uwuclient.mixin;

import dev.uwuclient.eq.z;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class M1563 {
   @Inject(
      method = {"method_5773"},
      at = {@At("HEAD")}
   )
   private void uwuclient$inventoryMoveTick(CallbackInfo var1) {
      z.beforeTick((class_746)(Object)this);
   }
}
