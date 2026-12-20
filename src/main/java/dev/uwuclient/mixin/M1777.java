package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1777 {
   @Inject(
      method = {"method_41927"},
      at = {@At("TAIL")}
   )
   private void uwuclient$uhcAnswer(int var1, CallbackInfo var2) {
      B2.m123((class_638)(Object)this, var1);
   }
}
