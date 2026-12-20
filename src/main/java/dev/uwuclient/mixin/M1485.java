package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.eb.y;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_329.class})
public abstract class M1485 {
   @ModifyExpressionValue(
      method = {"method_1736"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5498;method_31034()Z"
      )}
   )
   private boolean uwuclient$freecamCrosshair(boolean var1) {
      return var1 || y.FREECAM.showsCrosshair();
   }
}
