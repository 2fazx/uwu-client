package dev.uwuclient.mixin;

import dev.uwuclient.x.w;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2673;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1433 {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_11128"},
      at = {@At("TAIL")}
   )
   private void uwuclient$chunkFinderChunk(class_2672 var1, CallbackInfo var2) {
      w.onChunk(var1.method_11523(), var1.method_11524());
   }

   @Inject(
      method = {"method_11107"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$chunkFinderForget(class_2666 var1, CallbackInfo var2) {
      w.onForget(var1.comp_1726().field_9181, var1.comp_1726().field_9180);
   }

   @Inject(
      method = {"method_11098"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$chunkFinderGlobalEvent(class_2673 var1, CallbackInfo var2) {
      if (var1.method_11533()) {
         w.onGlobalEvent(var1.method_11532(), var1.method_11531());
      }
   }
}
