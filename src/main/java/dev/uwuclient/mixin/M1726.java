package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_2604;
import net.minecraft.class_2708;
import net.minecraft.class_2739;
import net.minecraft.class_2761;
import net.minecraft.class_2767;
import net.minecraft.class_2923;
import net.minecraft.class_634;
import net.minecraft.class_7439;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1726 {
   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$spearMaceMoved(class_2708 var1, CallbackInfo var2) {
      B2.m98();
   }

   @Inject(
      method = {"method_11112"},
      at = {@At("TAIL")}
   )
   private void uwuclient$spearMaceAdded(class_2604 var1, CallbackInfo var2) {
      B2.m99(var1);
   }

   @Inject(
      method = {"method_11093"},
      at = {@At("HEAD")}
   )
   private void uwuclient$spearMaceEntityDataIn(class_2739 var1, CallbackInfo var2) {
      B2.m100(var1);
   }

   @Inject(
      method = {"method_11093"},
      at = {@At("TAIL")}
   )
   private void uwuclient$spearMaceEntityData(class_2739 var1, CallbackInfo var2) {
      B2.m101(var1);
   }

   @Inject(
      method = {"method_11079"},
      at = {@At("HEAD")}
   )
   private void uwuclient$spearMaceTime(class_2761 var1, CallbackInfo var2) {
      B2.m102(var1.comp_3219());
   }

   @Inject(
      method = {"method_49034"},
      at = {@At("TAIL")}
   )
   private void uwuclient$spearMaceDamage(class_8143 var1, CallbackInfo var2) {
      B2.m103(var1.comp_1267());
   }

   @Inject(
      method = {"method_11146"},
      at = {@At("TAIL")}
   )
   private void uwuclient$spearMaceSound(class_2767 var1, CallbackInfo var2) {
      B2.m104(var1.method_11894(), var1.method_11890(), var1.method_11889(), var1.method_11893());
   }

   @Inject(
      method = {"method_12666"},
      at = {@At("HEAD")}
   )
   private void uwuclient$spearMacePong(class_2923 var1, CallbackInfo var2) {
      B2.m105(var1.comp_2201());
   }

   @Inject(
      method = {"method_43596"},
      at = {@At("RETURN")}
   )
   private void uwuclient$spearMaceHeard(class_7439 var1, CallbackInfo var2) {
      B2.m95(var1.comp_763());
   }
}
