package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_10265;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2708;
import net.minecraft.class_2743;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1451 {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_11157"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalBotPosition(class_2708 var1, CallbackInfo var2) {
      B2.m69();
   }

   @Inject(
      method = {"method_64554"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalBotRotation(class_10265 var1, CallbackInfo var2) {
      B2.m69();
   }

   @Inject(
      method = {"method_11148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$crystalBotEntityEvent(class_2663 var1, CallbackInfo var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         B2.m70(var1.method_11469(var3), var1.method_11470());
      }
   }

   @Inject(
      method = {"method_49034"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$crystalBotDamage(class_8143 var1, CallbackInfo var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         B2.m71(var3.method_8469(var1.comp_1267()), var1.comp_1268(), var1.comp_1269());
      }
   }

   @Inject(
      method = {"method_11124"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalBotBlast(class_2664 var1, CallbackInfo var2) {
      var1.comp_2884().ifPresent(B2::m72);
   }

   @Inject(
      method = {"method_11132"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalBotMotion(class_2743 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1724 != null && var1.method_11818() == var3.field_1724.method_5628()) {
         B2.m72(var1.method_73085());
      }
   }
}
