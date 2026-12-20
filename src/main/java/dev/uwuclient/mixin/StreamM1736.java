package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2354;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4184.class})
public abstract class StreamM1736 {
   @Shadow
   private class_1937 field_18710;
   @Shadow
   private class_1297 field_18711;
   @Shadow
   private class_243 field_18712;

   @Inject(
      method = {"method_19317"},
      at = {@At("TAIL")}
   )
   private void uwuclient$streamProbe(CallbackInfo var1) {
      if (this.field_18710 != null && this.field_18711 != null) {
         S2354.get().tickProbe((class_4184)(Object)this, this.field_18710, this.field_18712);
      }
   }
}
