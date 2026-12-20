package dev.uwuclient.mixin;

import dev.uwuclient.o1.a;
import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class M1639 {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void uwuclient$placeFrame(CallbackInfo var1) {
      a.beginFrame();
   }

   @Inject(
      method = {"method_62208"},
      at = {@At("TAIL")}
   )
   private void uwuclient$placeSubmit(class_4587 var1, class_11658 var2, class_11661 var3, CallbackInfo var4) {
      a.submit(var1, var2, var3);
   }
}
