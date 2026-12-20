package dev.uwuclient.mixin;

import dev.uwuclient.er.h;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class M1526 {
   @Inject(
      method = {"method_47413"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_71048()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$seam(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      h.mark(((M1524)var1).uwuclient$guiRenderState());
   }
}
