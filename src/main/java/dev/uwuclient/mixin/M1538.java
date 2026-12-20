package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1538 {
   @Inject(
      method = {"method_1574"},
      at = {@At("TAIL")}
   )
   private void uwuclient$hitFlickTick(CallbackInfo var1) {
      B2.m75((class_310)(Object)this);
   }
}
