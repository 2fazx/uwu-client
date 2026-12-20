package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin({class_310.class})
public abstract class M1410 {
   @WrapOperation(
      method = {"method_1574"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_310;field_1771:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void uwuclient$noMissPauseBehindMenus(class_310 var1, int var2, Operation<Void> var3) {
      if (!B2.m20(var1)) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @ModifyExpressionValue(
      method = {"method_1574"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_310;field_1755:Lnet/minecraft/class_437;",
         ordinal = 0
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_340;method_53536()Z"
         ),
         to = @At(
            value = "CONSTANT",
            args = {"stringValue=Keybindings"}
         )
      )}
   )
   private class_437 uwuclient$botsBehindMenus(class_437 var1) {
      return var1 != null && B2.m20((class_310)(Object)this) ? null : var1;
   }
}
