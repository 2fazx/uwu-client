package dev.uwuclient.mixin;

import dev.uwuclient.ea.k;
import dev.uwuclient.eb.y;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class M1492 {
   private static final String CULL = "Lnet/minecraft/client/renderer/LevelRenderer;cullTerrain(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Z)V";

   @ModifyArg(
      method = {"method_22710"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"
      ),
      index = 2
   )
   private boolean uwuclient$freelookCulling(boolean var1) {
      return var1 || y.FREELOOK.passesWalls();
   }

   @Inject(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"
      )}
   )
   private void uwuclient$freelookCutCulling(CallbackInfo var1) {
      k.cullBefore();
   }

   @Inject(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$freelookCutCulled(CallbackInfo var1) {
      k.cullAfter();
   }
}
