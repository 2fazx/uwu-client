package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_10185;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_743.class})
public abstract class M1784 extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void uwuclient$wTap(CallbackInfo var1) {
      class_10185 var2 = B2.m126(this.field_54155);
      if (var2 != this.field_54155) {
         this.field_54155 = var2;
         this.field_55868 = B2.m127(var2);
      }
   }
}
