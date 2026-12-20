package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public abstract class M1571 {
   @Inject(
      method = {"method_6043"},
      at = {@At("HEAD")}
   )
   private void uwuclient$jumpCircle(CallbackInfo var1) {
      B0.m264((class_1309)(Object)this);
   }
}
