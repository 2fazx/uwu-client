package dev.uwuclient.mixin;

import dev.uwuclient.o1.a;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1642 {
   @Inject(
      method = {"method_8413"},
      at = {@At("HEAD")}
   )
   private void uwuclient$placeBlockChanged(class_2338 var1, class_2680 var2, class_2680 var3, int var4, CallbackInfo var5) {
      a.blockChanged(var1, var2, var3);
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("HEAD")}
   )
   private void uwuclient$placeServerStarted(class_2338 var1, class_2680 var2, int var3, CallbackInfo var4) {
      a.serverUpdateStarted(var1);
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("RETURN")}
   )
   private void uwuclient$placeServerEnded(class_2338 var1, class_2680 var2, int var3, CallbackInfo var4) {
      a.serverUpdateEnded(var1);
   }
}
