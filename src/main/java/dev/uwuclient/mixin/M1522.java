package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10265;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1522 {
   @Unique
   private class_746 uwuclient$positionPlayer;
   @Unique
   private class_638 uwuclient$positionLevel;
   @Unique
   private class_243 uwuclient$positionBefore;
   @Unique
   private float uwuclient$positionYaw;
   @Unique
   private float uwuclient$positionPitch;
   @Unique
   private class_746 uwuclient$rotationPlayer;
   @Unique
   private class_638 uwuclient$rotationLevel;
   @Unique
   private class_243 uwuclient$rotationBefore;
   @Unique
   private float uwuclient$rotationYaw;
   @Unique
   private float uwuclient$rotationPitch;

   @Inject(
      method = {"method_11157"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimBeforePosition(class_2708 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()) {
         this.uwuclient$positionPlayer = var3.field_1724;
         this.uwuclient$positionLevel = var3.field_1687;
         if (var3.field_1724 != null) {
            this.uwuclient$positionBefore = var3.field_1724.method_73189();
            this.uwuclient$positionYaw = var3.field_1724.method_36454();
            this.uwuclient$positionPitch = var3.field_1724.method_36455();
         }
      }
   }

   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$grimPositionCorrected(class_2708 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()) {
         if (this.uwuclient$positionPlayer != null && var3.field_1724 == this.uwuclient$positionPlayer && var3.field_1687 == this.uwuclient$positionLevel) {
            B0.m244(this.uwuclient$positionBefore, this.uwuclient$positionYaw, this.uwuclient$positionPitch);
         }

         this.uwuclient$positionPlayer = null;
         this.uwuclient$positionLevel = null;
         this.uwuclient$positionBefore = null;
      }
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("HEAD")}
   )
   private void uwuclient$grimBeforeRotation(class_10265 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()) {
         this.uwuclient$rotationPlayer = var3.field_1724;
         this.uwuclient$rotationLevel = var3.field_1687;
         if (var3.field_1724 != null) {
            this.uwuclient$rotationBefore = var3.field_1724.method_73189();
            this.uwuclient$rotationYaw = var3.field_1724.method_36454();
            this.uwuclient$rotationPitch = var3.field_1724.method_36455();
         }
      }
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("RETURN")}
   )
   private void uwuclient$grimRotationCorrected(class_10265 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()) {
         if (this.uwuclient$rotationPlayer != null && var3.field_1724 == this.uwuclient$rotationPlayer && var3.field_1687 == this.uwuclient$rotationLevel) {
            B0.m244(this.uwuclient$rotationBefore, this.uwuclient$rotationYaw, this.uwuclient$rotationPitch);
         }

         this.uwuclient$rotationPlayer = null;
         this.uwuclient$rotationLevel = null;
         this.uwuclient$rotationBefore = null;
      }
   }
}
