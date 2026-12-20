package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.stream.S2349;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4071;
import net.minecraft.class_425;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_425.class})
public abstract class StreamM1748 {
   @WrapWithCondition(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_18502(Lnet/minecraft/class_4071;)V"
      )}
   )
   private boolean uwuclient$streamKeepOverlay(class_310 var1, class_4071 var2) {
      return !S2349.clean();
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_47413(Lnet/minecraft/class_332;IIF)V"
      )}
   )
   private void uwuclient$streamBehind(class_437 var1, class_332 var2, int var3, int var4, float var5, Operation<Void> var6) {
      class_437 var7 = S2349.clean() ? S2354.get().standIn(var1) : var1;
      if (var7 != null) {
         var6.call(new Object[]{var7, var2, var3, var4, var5});
      }
   }
}
