package dev.uwuclient.mixin;

import dev.uwuclient.oz.e;
import dev.uwuclient.oz.w;
import net.minecraft.class_4184;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class M1470 {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void uwuclient$emoteFrame(class_9779 var1, boolean var2, CallbackInfo var3) {
      e.frame();
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$emoteFov(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      if (var3 && w.active()) {
         var4.setReturnValue(w.fov(var4.getReturnValueF()));
      }
   }
}
