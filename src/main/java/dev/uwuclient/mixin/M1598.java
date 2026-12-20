package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_2708;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1598 {
   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$maceDuelMoved(class_2708 var1, CallbackInfo var2) {
      B2.m86();
   }
}
