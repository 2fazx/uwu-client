package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public abstract class M1620 {
   @Inject(
      method = {"method_72977"},
      at = {@At("RETURN")}
   )
   private void uwuclient$nameTag(class_1297 var1, float var2, CallbackInfoReturnable<class_10017> var3) {
      B0.m322(var1, (class_10017)var3.getReturnValue());
      B0.m323(var1, (class_10017)var3.getReturnValue());
   }
}
