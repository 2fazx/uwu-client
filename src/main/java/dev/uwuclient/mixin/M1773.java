package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class M1773 {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$hitDummy(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (B0.m375(var2)) {
         B0.m376(var1, false);
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_2905"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$touchDummy(class_1657 var1, class_1297 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4) {
      if (B0.m375(var2)) {
         var4.setReturnValue(class_1269.field_5811);
      }
   }

   @Inject(
      method = {"method_2917"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$touchDummyAt(class_1657 var1, class_1297 var2, class_3966 var3, class_1268 var4, CallbackInfoReturnable<class_1269> var5) {
      if (B0.m375(var2)) {
         var5.setReturnValue(class_1269.field_5811);
      }
   }
}
