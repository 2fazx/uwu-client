package dev.uwuclient.mixin;

import dev.uwuclient.of.t;
import net.minecraft.class_10265;
import net.minecraft.class_2708;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1446 {
   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalAuraTeleported(class_2708 var1, CallbackInfo var2) {
      t.corrected();
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalAuraTurned(class_10265 var1, CallbackInfo var2) {
      t.corrected();
   }
}
