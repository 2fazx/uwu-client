package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ox.d;
import net.minecraft.class_11398;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11398.class})
public abstract class M1383 {
   @Inject(
      method = {"method_71654"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$skyFog(class_638 var1, class_4184 var2, int var3, float var4, CallbackInfoReturnable<Integer> var5) {
      var5.setReturnValue(B0.m218(d.fogColor(var1, var5.getReturnValueI()), "fog"));
   }
}
