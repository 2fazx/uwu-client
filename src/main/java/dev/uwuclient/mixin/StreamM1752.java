package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.stream.S2349;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_766;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_766.class})
public abstract class StreamM1752 {
   @WrapOperation(
      method = {"method_3317"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9779;method_60638()F"
      )}
   )
   private float uwuclient$streamSpinTime(class_9779 var1, Operation<Float> var2) {
      return S2349.clean() ? S2354.get().cleanRealTicks() : (Float)var2.call(new Object[]{var1});
   }
}
