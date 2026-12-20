package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1657.class})
public abstract class M1708 {
   @ModifyExpressionValue(
      method = {"method_6091"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1657;method_5720()Lnet/minecraft/class_243;"
      )}
   )
   private class_243 uwuclient$swimLook(class_243 var1) {
      return (Object)this instanceof class_746 var2 && B0.m40() ? B0.m75(var2) : var1;
   }
}
