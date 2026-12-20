package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_2558;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class M1686 {
   @Inject(
      method = {"method_71999"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void uwuclient$roles(class_2558 var0, class_310 var1, class_437 var2, CallbackInfo var3) {
      if (B0.m353(var0)) {
         var3.cancel();
      }
   }
}
