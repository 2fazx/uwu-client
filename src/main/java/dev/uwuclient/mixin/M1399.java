package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.qe.dh;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_310.class})
public abstract class M1399 {
   @WrapOperation(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2897(Lnet/minecraft/class_1657;)V"
      )}
   )
   private void uwuclient$baseFinderUse(class_636 var1, class_1657 var2, Operation<Void> var3) {
      if (!dh.holdingUse((class_310)(Object)this)) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @ModifyArg(
      method = {"method_1508"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1590(Z)V"
      )
   )
   private boolean uwuclient$baseFinderAttack(boolean var1) {
      return var1 || dh.attack((class_310)(Object)this);
   }
}
