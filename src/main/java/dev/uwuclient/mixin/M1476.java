package dev.uwuclient.mixin;

import dev.uwuclient.c.p;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1476 {
   @Inject(
      method = {"method_8413"},
      at = {@At("HEAD")}
   )
   private void uwuclient$espBlockChanged(class_2338 var1, class_2680 var2, class_2680 var3, int var4, CallbackInfo var5) {
      p.blockChanged(var1, var3);
   }
}
