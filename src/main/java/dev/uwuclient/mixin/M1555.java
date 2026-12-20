package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_5912;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class M1555 {
   @Inject(
      method = {"method_34521"},
      at = {@At("TAIL")}
   )
   private void uwuclient$preload(class_5912 var1, CallbackInfo var2) {
      B0.m262(var1);
   }
}
