package dev.uwuclient.mixin;

import dev.uwuclient.of.v;
import net.minecraft.class_10265;
import net.minecraft.class_2708;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1441 {
   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$assistTeleported(class_2708 var1, CallbackInfo var2) {
      v.corrected();
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("RETURN")}
   )
   private void uwuclient$assistTurned(class_10265 var1, CallbackInfo var2) {
      v.corrected();
   }
}
