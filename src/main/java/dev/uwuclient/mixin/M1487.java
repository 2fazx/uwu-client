package dev.uwuclient.mixin;

import dev.uwuclient.e1.d;
import dev.uwuclient.eb.y;
import net.minecraft.class_10185;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_743.class},
   priority = 900
)
public abstract class M1487 extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void uwuclient$freecamBody(CallbackInfo var1) {
      class_10185 var2 = y.FREECAM.bodyInput();
      if (var2 != null) {
         this.field_54155 = var2;
         this.field_55868 = d.moveVector(var2);
      }
   }
}
