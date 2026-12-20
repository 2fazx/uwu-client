package dev.uwuclient.mixin;

import dev.uwuclient.of.v;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1455 {
   @Inject(
      method = {"method_41927"},
      at = {@At("HEAD")}
   )
   private void uwuclient$crystalAnswer(int var1, CallbackInfo var2) {
      v.onAnswer((class_638)(Object)this, var1);
   }
}
