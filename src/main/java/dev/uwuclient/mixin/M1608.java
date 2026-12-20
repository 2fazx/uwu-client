package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_897.class})
public abstract class M1608 {
   @Inject(
      method = {"method_62358(Lnet/minecraft/class_1297;)Lnet/minecraft/class_238;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$mountBounds(class_1297 var1, CallbackInfoReturnable<class_238> var2) {
      class_310 var3 = class_310.method_1551();
      if (var1 == var3.field_1724 && var3.field_1724 != null && B0.m295()) {
         float var4 = B0.m288();
         if (B0.m41() || !(B0.m285(var4) <= 0.0F)) {
            class_243 var5 = B0.m289(var4);
            class_238 var6 = (class_238)var2.getReturnValue();
            class_238 var7 = var6.method_997(var5).method_1014(0.8 * var3.field_1724.method_55693());
            var2.setReturnValue(var6.method_991(var7));
         }
      }
   }
}
