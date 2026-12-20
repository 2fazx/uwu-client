package dev.uwuclient.mixin;

import dev.uwuclient.s.v;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class M1413 {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void uwuclient$capeFrame(class_9779 var1, boolean var2, CallbackInfo var3) {
      v.frame();
   }
}
