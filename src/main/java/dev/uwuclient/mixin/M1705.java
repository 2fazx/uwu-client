package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10265;
import net.minecraft.class_2708;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1705 {
   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$auraTeleported(class_2708 var1, CallbackInfo var2) {
      if (class_310.method_1551().field_1724 != null) {
         B0.m369(class_310.method_1551().field_1724);
      }
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("RETURN")}
   )
   private void uwuclient$auraTurned(class_10265 var1, CallbackInfo var2) {
      if (class_310.method_1551().field_1724 != null) {
         B0.m369(class_310.method_1551().field_1724);
      }
   }
}
