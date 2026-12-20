package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class M1619 {
   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")}
   )
   private void uwuclient$beforeBreak(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      B0.m318(var1);
   }

   @Inject(
      method = {"method_2899"},
      at = {@At("RETURN")}
   )
   private void uwuclient$afterBreak(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      B0.m319(var1, var2.getReturnValueZ());
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void uwuclient$beforeUse(class_746 var1, class_1268 var2, class_3965 var3, CallbackInfoReturnable<class_1269> var4) {
      B0.m320(var3);
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("RETURN")}
   )
   private void uwuclient$afterUse(class_746 var1, class_1268 var2, class_3965 var3, CallbackInfoReturnable<class_1269> var4) {
      B0.m321(var3, (class_1269)var4.getReturnValue());
   }
}
