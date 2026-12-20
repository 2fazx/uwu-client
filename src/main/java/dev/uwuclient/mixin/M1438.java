package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ox.d;
import net.minecraft.class_9955;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9955.class})
public abstract class M1438 {
   @Inject(
      method = {"method_62168"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$cleanSky(CallbackInfo var1) {
      if (!B0.m38() && (d.hideVanillaClouds() || B0.m228())) {
         var1.cancel();
      }
   }

   @ModifyVariable(
      method = {"method_62168"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private int uwuclient$tint(int var1) {
      return B0.m218(d.cloudColor(var1), "cloud");
   }
}
