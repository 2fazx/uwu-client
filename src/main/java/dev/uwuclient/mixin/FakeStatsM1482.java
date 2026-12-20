package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.eb.y;
import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_5348;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public abstract class FakeStatsM1482 {
   @Inject(
      method = {"method_1757"},
      at = {@At("HEAD")}
   )
   private void uwuclient$beginSidebar(class_332 var1, class_266 var2, CallbackInfo var3) {
      y.FAKE_STATS.beginSidebar();
   }

   @WrapOperation(
      method = {"method_1757"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_327;method_27525(Lnet/minecraft/class_5348;)I",
         ordinal = 1
      )}
   )
   private int uwuclient$lineWidth(class_327 var1, class_5348 var2, Operation<Integer> var3) {
      return (Integer)var3.call(new Object[]{var1, var2 instanceof class_2561 var4 ? y.FAKE_STATS.lineForWidth(var4) : var2});
   }

   @ModifyArg(
      method = {"method_1757"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V",
         ordinal = 1
      ),
      index = 1
   )
   private class_2561 uwuclient$lineText(class_2561 var1) {
      return y.FAKE_STATS.lineForDraw(var1);
   }
}
