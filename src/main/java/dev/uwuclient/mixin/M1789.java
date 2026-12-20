package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1041;
import net.minecraft.class_3262;
import net.minecraft.class_8518;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1041.class})
public abstract class M1789 {
   @Shadow
   @Final
   private long field_5187;

   @Inject(
      method = {"method_4491"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$icon(class_3262 var1, class_8518 var2, CallbackInfo var3) {
      if (B0.m388(this.field_5187)) {
         var3.cancel();
      }
   }
}
