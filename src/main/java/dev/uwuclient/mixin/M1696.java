package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_2664;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1696 {
   @Inject(
      method = {"method_11124"},
      at = {@At("TAIL")}
   )
   private void uwuclient$shockwaveBlast(class_2664 var1, CallbackInfo var2) {
      B0.m359(var1.comp_2883(), var1.comp_4594());
   }
}
