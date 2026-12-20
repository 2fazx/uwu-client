package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10185;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class M1707 {
   @Inject(
      method = {"method_6007"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_744;method_3129()V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$movementKeys(CallbackInfo var1) {
      if (B0.m40()) {
         class_746 var2 = (class_746)(Object)this;
         class_10185 var3 = B0.m370(var2.field_3913.field_54155, var2.method_36454(), B0.m76(var2));
         if (var3 != var2.field_3913.field_54155) {
            var2.field_3913.field_54155 = var3;
            ((M1699)var2.field_3913).uwuclient$setMoveVector(B0.m371(var3));
         }
      }
   }

   @ModifyExpressionValue(
      method = {"method_39759", "method_3148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36454()F"
      )}
   )
   private float uwuclient$collisionYaw(float var1) {
      return B0.m366(var1);
   }

   @ModifyExpressionValue(
      method = {"method_3148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5663()Lnet/minecraft/class_243;"
      )}
   )
   private class_243 uwuclient$autoJumpForward(class_243 var1) {
      return B0.m40() ? B0.m75((class_746)(Object)this) : var1;
   }

   @ModifyExpressionValue(
      method = {"method_3136", "method_5773"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36454()F"
      )}
   )
   private float uwuclient$sentYaw(float var1) {
      return B0.m372((class_746)(Object)this, var1);
   }

   @ModifyExpressionValue(
      method = {"method_3136", "method_5773"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36455()F"
      )}
   )
   private float uwuclient$sentPitch(float var1) {
      return B0.m367(var1);
   }
}
