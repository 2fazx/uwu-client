package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1576 {
   @Inject(
      method = {"method_8465(Lnet/minecraft/class_1297;DDDLnet/minecraft/class_6880;Lnet/minecraft/class_3419;FFJ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$knifeQuietSword(
      class_1297 var1,
      double var2,
      double var4,
      double var6,
      class_6880<class_3414> var8,
      class_3419 var9,
      float var10,
      float var11,
      long var12,
      CallbackInfo var14
   ) {
      if (B0.m271(var8, var2, var4, var6)) {
         var14.cancel();
      }
   }
}
