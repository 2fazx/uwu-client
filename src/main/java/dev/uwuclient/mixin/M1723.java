package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_2561;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public abstract class M1723 {
   @Inject(
      method = {"method_1758"},
      at = {@At("HEAD")}
   )
   private void uwuclient$spearMaceOverlay(class_2561 var1, boolean var2, CallbackInfo var3) {
      B2.m95(var1);
   }

   @Inject(
      method = {"method_34004", "method_34002"},
      at = {@At("HEAD")}
   )
   private void uwuclient$spearMaceTitle(class_2561 var1, CallbackInfo var2) {
      B2.m95(var1);
   }
}
