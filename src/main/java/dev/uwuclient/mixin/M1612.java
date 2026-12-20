package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class M1612 {
   @Inject(
      method = {"method_5828"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$driverView(float var1, CallbackInfoReturnable<class_243> var2) {
      class_1297 var3 = (class_1297)(Object)this;
      if (B0.m309(var3)) {
         var2.setReturnValue(B0.m310(var3));
      }
   }

   @Inject(
      method = {"method_75117"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$driverHeadView(CallbackInfoReturnable<class_243> var1) {
      class_1297 var2 = (class_1297)(Object)this;
      if (B0.m309(var2)) {
         var1.setReturnValue(B0.m310(var2));
      }
   }

   @Inject(
      method = {"method_5836(F)Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$driverEye(float var1, CallbackInfoReturnable<class_243> var2) {
      class_1297 var3 = (class_1297)(Object)this;
      if (B0.m309(var3)) {
         var2.setReturnValue(B0.m311(var3, (class_243)var2.getReturnValue()));
      }
   }

   @Inject(
      method = {"method_33571()Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$driverEyeNow(CallbackInfoReturnable<class_243> var1) {
      class_1297 var2 = (class_1297)(Object)this;
      if (B0.m309(var2)) {
         var1.setReturnValue(B0.m311(var2, (class_243)var1.getReturnValue()));
      }
   }
}
