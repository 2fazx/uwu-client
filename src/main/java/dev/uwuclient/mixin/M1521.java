package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public abstract class M1521 {
   @Inject(
      method = {"method_6091"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimTravel(class_243 var1, CallbackInfo var2) {
      if ((Object)this instanceof class_746 var3) {
         B0.m243(var3);
      }
   }
}
