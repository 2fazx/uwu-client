package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1297.class})
public abstract class M1704 {
   @ModifyExpressionValue(
      method = {"method_5724"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_36454()F"
      )}
   )
   private float uwuclient$movementYaw(float var1) {
      return (Object)this instanceof class_746 ? B0.m366(var1) : var1;
   }
}
