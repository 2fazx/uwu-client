package dev.uwuclient.mixin;

import dev.uwuclient.el.s;
import net.minecraft.class_1113;
import net.minecraft.class_1142;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1142.class})
public abstract class M1675 {
   @Shadow
   private class_1113 field_5574;

   @Shadow
   public abstract void method_4859();

   @Inject(
      method = {"method_18669"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$radioHush(CallbackInfo var1) {
      if (s.playing()) {
         if (this.field_5574 != null) {
            this.method_4859();
         }

         var1.cancel();
      }
   }
}
