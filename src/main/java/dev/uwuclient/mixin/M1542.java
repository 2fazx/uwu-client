package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class M1542 {
   @Shadow
   private boolean field_3919;
   @Unique
   private boolean uwuclient$sprintBefore;

   @Inject(
      method = {"method_46742"},
      at = {@At("HEAD")}
   )
   private void uwuclient$beforeSprint(CallbackInfo var1) {
      this.uwuclient$sprintBefore = this.field_3919;
   }

   @Inject(
      method = {"method_46742"},
      at = {@At("RETURN")}
   )
   private void uwuclient$afterSprint(CallbackInfo var1) {
      if (this.field_3919 != this.uwuclient$sprintBefore) {
         B2.m78(this.field_3919);
      }
   }
}
