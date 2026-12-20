package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1775 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$uhcPlan(CallbackInfo var1) {
      B2.m117((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void uwuclient$uhcAct(CallbackInfo var1) {
      B2.m118((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$uhcKeepMining(boolean var1, CallbackInfo var2) {
      if (B2.m119()) {
         var2.cancel();
      }
   }

   @WrapOperation(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2897(Lnet/minecraft/class_1657;)V"
      )},
      require = 1
   )
   private void uwuclient$uhcHoldUse(class_636 var1, class_1657 var2, Operation<Void> var3) {
      if (!B2.m120() && !B2.m121()) {
         var3.call(new Object[]{var1, var2});
      }
   }
}
