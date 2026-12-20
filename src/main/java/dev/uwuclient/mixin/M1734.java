package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_5903;
import net.minecraft.class_5904;
import net.minecraft.class_634;
import net.minecraft.class_7439;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1734 {
   @Inject(
      method = {"method_43596"},
      at = {@At("RETURN")}
   )
   private void uwuclient$startGateChat(class_7439 var1, CallbackInfo var2) {
      B2.m111(var1.comp_763(), !var1.comp_906());
   }

   @Inject(
      method = {"method_34083"},
      at = {@At("RETURN")}
   )
   private void uwuclient$startGateTitle(class_5904 var1, CallbackInfo var2) {
      B2.m111(var1.comp_2281(), false);
   }

   @Inject(
      method = {"method_34082"},
      at = {@At("RETURN")}
   )
   private void uwuclient$startGateSubtitle(class_5903 var1, CallbackInfo var2) {
      B2.m111(var1.comp_2280(), false);
   }
}
