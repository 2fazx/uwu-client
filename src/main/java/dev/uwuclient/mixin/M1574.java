package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public abstract class M1574 {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void uwuclient$knifeHit(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      B0.m269(var1, var2);
   }
}
