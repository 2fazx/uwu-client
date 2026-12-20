package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.m.x;
import net.minecraft.class_1297;
import net.minecraft.class_2663;
import net.minecraft.class_2767;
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
public abstract class M1437 {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_11148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$entityEvent(class_2663 var1, CallbackInfo var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         B0.m223(var1.method_11469(var3), var1.method_11470());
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
   private void uwuclient$damageEvent(class_8143 var1, CallbackInfo var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         class_1297 var4 = var3.method_8469(var1.comp_1267());
         B0.m224(var4, var1.comp_1268(), var1.comp_1269());
         x.onDamage(var4, var1.comp_1269());
         B0.m225(var4, var1.comp_1269());
         B0.m226(var4, var1.comp_1269(), var1.comp_1270());
      }
   }

   @Inject(
      method = {"method_11146"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$sound(class_2767 var1, CallbackInfo var2) {
      B0.m227(var1.method_11894(), var1.method_11890(), var1.method_11889(), var1.method_11893());
   }
}
