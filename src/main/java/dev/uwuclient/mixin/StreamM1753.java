package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2353;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_702.class})
public abstract class StreamM1753 {
   @Inject(
      method = {"method_3058"},
      at = {@At("HEAD")}
   )
   private void uwuclient$streamMark(class_703 var1, CallbackInfo var2) {
      if (var1 != null && S2354.get().clientParticle(var1)) {
         ((S2353)var1).uwuclient$streamMarkClient();
      }
   }
}
