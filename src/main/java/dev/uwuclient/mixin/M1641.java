package dev.uwuclient.mixin;

import dev.uwuclient.o1.a;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1747.class})
public abstract class M1641 {
   @Inject(
      method = {"method_7712"},
      at = {@At("HEAD")}
   )
   private void uwuclient$placeStarted(class_1750 var1, CallbackInfoReturnable<class_1269> var2) {
      a.placeStarted(var1);
   }

   @Inject(
      method = {"method_7712"},
      at = {@At("RETURN")}
   )
   private void uwuclient$placeEnded(class_1750 var1, CallbackInfoReturnable<class_1269> var2) {
      a.placeEnded(var1, (class_1269)var2.getReturnValue());
   }
}
