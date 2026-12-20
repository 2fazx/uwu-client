package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class M1520 {
   @Inject(
      method = {"method_2910"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimStartMining(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      B0.m241((class_636)(Object)this, var1, var2);
   }

   @Inject(
      method = {"method_2902"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimMining(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      B0.m242((class_636)(Object)this, var1, var2);
   }
}
