package dev.uwuclient.mixin;

import dev.uwuclient.oh.c;
import dev.uwuclient.oh.x;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class M1554 {
   @Inject(
      method = {"method_57728"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$world(class_332 var1, float var2, CallbackInfo var3) {
      if (c.get().drawBackground((class_437)(Object)this)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_57734"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$noBlur(class_332 var1, CallbackInfo var2) {
      if (c.get().drawnThisFrame()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_57735(Lnet/minecraft/class_332;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$noBackdrop(class_332 var1, CallbackInfo var2) {
      if (c.get().drawnThisFrame()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("HEAD")}
   )
   private void uwuclient$skinBegin(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      x.begin((class_437)(Object)this, var1, var2, var3);
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("RETURN")}
   )
   private void uwuclient$skinEnd(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      x.end((class_437)(Object)this);
   }
}
