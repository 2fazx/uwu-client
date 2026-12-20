package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_4606;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4606.class})
public abstract class M1459 {
   @Inject(
      method = {"method_4199"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$cuteEyes(class_4587 var1, class_11659 var2, int var3, class_10017 var4, float var5, float var6, CallbackInfo var7) {
      if (var4 instanceof class_10042 var8 && B0.m229(var8)) {
         var7.cancel();
      }
   }
}
