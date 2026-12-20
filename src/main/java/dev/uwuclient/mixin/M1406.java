package dev.uwuclient.mixin;

import dev.uwuclient.qe.dh;
import net.minecraft.class_2708;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1406 {
   @Inject(
      method = {"method_11157"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$baseFinderBefore(class_2708 var1, CallbackInfo var2) {
      dh.putting();
   }

   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$baseFinderAfter(class_2708 var1, CallbackInfo var2) {
      dh.put();
   }
}
