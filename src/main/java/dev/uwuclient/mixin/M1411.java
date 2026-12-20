package dev.uwuclient.mixin;

import dev.uwuclient.ob.f;
import net.minecraft.class_11980;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2600;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2600.class})
public abstract class M1411 {
   @Inject(
      method = {"method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V"},
      at = {@At("RETURN")}
   )
   private static void uwuclient$bypass(class_2596<?> var0, class_2547 var1, class_11980 var2, CallbackInfo var3) {
      if (var1 instanceof class_634 var4) {
         f.receive(var4, var0);
      }
   }
}
