package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class M1733 {
   @Inject(
      method = {"method_55793"},
      at = {@At("TAIL")}
   )
   private void uwuclient$startGateView(CallbackInfo var1) {
      B2.m110(class_310.method_1551());
   }
}
