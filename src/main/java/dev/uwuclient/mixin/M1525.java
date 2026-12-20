package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.er.h;
import net.minecraft.class_11228;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11228.class})
public abstract class M1525 {
   @WrapOperation(
      method = {"method_71291"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_57796()V"
      )}
   )
   private void uwuclient$seam(class_757 var1, Operation<Void> var2) {
      h.split(() -> var2.call(new Object[]{var1}));
   }
}
