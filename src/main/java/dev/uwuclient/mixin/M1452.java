package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class M1452 {
   @Shadow
   protected int field_3935;
   @Shadow
   private int field_3934;

   @Inject(
      method = {"method_6007"},
      at = {@At("HEAD"), @At("RETURN")}
   )
   private void uwuclient$crystalBotWalking(CallbackInfo var1) {
      if (B2.m73()) {
         this.field_3935 = 0;
         this.field_3934 = 0;
      }
   }
}
