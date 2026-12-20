package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_304.class})
public abstract class M1652 {
   @Inject(
      method = {"method_23481"},
      at = {@At("TAIL")}
   )
   private void uwuclient$touchPress(boolean var1, CallbackInfo var2) {
      B0.m331((class_304)(Object)this, var1);
   }
}
