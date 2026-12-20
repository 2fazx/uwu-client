package dev.uwuclient.mixin;

import dev.uwuclient.qw.z;
import net.minecraft.class_1944;
import net.minecraft.class_4076;
import net.minecraft.class_631;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_631.class})
public abstract class M1504 {
   @Inject(
      method = {"method_12247"},
      at = {@At("HEAD")}
   )
   private void uwuclient$fullbrightLight(class_1944 var1, class_4076 var2, CallbackInfo var3) {
      z.lightChanged(var2);
   }
}
