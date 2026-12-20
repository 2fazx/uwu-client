package dev.uwuclient.mixin;

import dev.uwuclient.eq.a;
import net.minecraft.class_1657;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public abstract class M1667 {
   @Inject(
      method = {"method_2897"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$pvpSustain(class_1657 var1, CallbackInfo var2) {
      if (var1 instanceof class_746 var3 && a.sustain(var3)) {
         var2.cancel();
      }
   }
}
