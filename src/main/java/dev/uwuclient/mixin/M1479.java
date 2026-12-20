package dev.uwuclient.mixin;

import dev.uwuclient.c.p;
import net.minecraft.class_2622;
import net.minecraft.class_2623;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1479 {
   @Inject(
      method = {"method_11128"},
      at = {@At("RETURN")}
   )
   private void uwuclient$espChunk(class_2672 var1, CallbackInfo var2) {
      p.chunkPacket(var1);
   }

   @Inject(
      method = {"method_11094"},
      at = {@At("RETURN")}
   )
   private void uwuclient$espBlockEntity(class_2622 var1, CallbackInfo var2) {
      p.blockEntityPacket(var1);
   }

   @Inject(
      method = {"method_11158"},
      at = {@At("RETURN")}
   )
   private void uwuclient$espBlockEvent(class_2623 var1, CallbackInfo var2) {
      p.blockEventPacket(var1);
   }

   @Inject(
      method = {"method_11107"},
      at = {@At("RETURN")}
   )
   private void uwuclient$espForget(class_2666 var1, CallbackInfo var2) {
      p.forgetPacket(var1);
   }
}
