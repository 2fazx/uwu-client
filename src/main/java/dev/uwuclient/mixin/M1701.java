package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1309.class})
public abstract class M1701 {
   @ModifyExpressionValue(
      method = {"method_6043"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_36454()F"
      )}
   )
   private float uwuclient$jumpYaw(float var1) {
      return (Object)this instanceof class_746 ? B0.m366(var1) : var1;
   }

   @ModifyExpressionValue(
      method = {"method_61430"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_36455()F"
      )}
   )
   private float uwuclient$glidePitch(float var1) {
      return (Object)this instanceof class_746 ? B0.m367(var1) : var1;
   }

   @ModifyExpressionValue(
      method = {"method_61430"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_5720()Lnet/minecraft/class_243;"
      )}
   )
   private class_243 uwuclient$glideLook(class_243 var1) {
      return (Object)this instanceof class_746 var2 && B0.m40() ? B0.m75(var2) : var1;
   }
}
