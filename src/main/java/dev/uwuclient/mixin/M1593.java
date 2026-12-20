package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.eb.y;
import dev.uwuclient.h.t;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class M1593 {
   @WrapOperation(
      method = {"method_1606"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )}
   )
   private void uwuclient$maceHoldsView(class_746 var1, double var2, double var4, Operation<Void> var6) {
      if (!t.holdsView() || y.FREELOOK.engaged()) {
         var6.call(new Object[]{var1, var2, var4});
      }
   }

   @Inject(
      method = {"method_55793"},
      at = {@At("TAIL")}
   )
   private void uwuclient$maceView(CallbackInfo var1) {
      t.frame(class_310.method_1551());
   }
}
