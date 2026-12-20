package dev.uwuclient.mixin;

import dev.uwuclient.e6.q;
import net.minecraft.class_1297;
import net.minecraft.class_2394;
import net.minecraft.class_702;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_702.class})
public abstract class M1683 {
   @Inject(
      method = {"method_3061(Lnet/minecraft/class_1297;Lnet/minecraft/class_2394;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$rippleCrits(class_1297 var1, class_2394 var2, CallbackInfo var3) {
      if (q.replacesParticles(var1, var2)) {
         var3.cancel();
      }
   }
}
