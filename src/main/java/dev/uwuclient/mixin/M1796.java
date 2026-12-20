package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.og.p;
import net.minecraft.class_4184;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class M1796 {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void uwuclient$zoomFrame(class_9779 var1, boolean var2, CallbackInfo var3) {
      y.ZOOM.frame();
      B0.m389();
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$zoomFov(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      if (var3) {
         var4.setReturnValue(p.zoomFov(B0.m390(var4.getReturnValueF()), y.ZOOM.magnification()));
      }
   }

   @ModifyExpressionValue(
      method = {"method_3172"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_315;field_1842:Z"
      )}
   )
   private boolean uwuclient$zoomHideHand(boolean var1) {
      return var1 || y.ZOOM.hidesHand();
   }
}
