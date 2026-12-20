package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class M1709 {
   @ModifyArg(
      method = {"method_41929"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2886;<init>(Lnet/minecraft/class_1268;IFF)V"
      ),
      index = 2
   )
   private float uwuclient$itemYaw(float var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      return var2 == null ? var1 : B0.m373(var2, var1);
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("RETURN")}
   )
   private void uwuclient$auraUsedItem(class_1657 var1, class_1268 var2, CallbackInfoReturnable<class_1269> var3) {
      if (var1 instanceof class_746 var4 && !var4.method_7325()) {
         B0.m374(var4);
      }
   }
}
