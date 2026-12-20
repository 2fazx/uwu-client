package dev.uwuclient.mixin;

import dev.uwuclient.s.v;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_4184.class})
public abstract class M1412 {
   @Shadow
   private boolean field_18719;

   @ModifyArgs(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19325(FF)V",
         ordinal = 1
      )
   )
   private void uwuclient$capeOrbit(Args var1) {
      float var2 = v.devOrbit();
      if (this.field_18719 && var2 != 0.0F) {
         var1.set(0, (Float)var1.get(0) + var2);
      }
   }
}
