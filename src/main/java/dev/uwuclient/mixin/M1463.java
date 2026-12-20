package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_9955;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9955.class})
public abstract class M1463 {
   @Inject(
      method = {"method_62168"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$cyberspaceClouds(CallbackInfo var1) {
      if (B0.m232()) {
         var1.cancel();
      }
   }
}
