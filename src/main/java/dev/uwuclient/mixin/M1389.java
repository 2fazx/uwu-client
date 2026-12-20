package dev.uwuclient.mixin;

import dev.uwuclient.oy.i;
import dev.uwuclient.oy.t;
import net.minecraft.class_2761;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1389 {
   @Inject(
      method = {"method_45730"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$interceptCommand(String var1, CallbackInfo var2) {
      if (i.intercept(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_11079"},
      at = {@At("TAIL")}
   )
   private void uwuclient$serverTime(class_2761 var1, CallbackInfo var2) {
      t.onServerTime(var1.comp_3219());
   }
}
