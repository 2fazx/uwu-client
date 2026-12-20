package dev.uwuclient.mixin;

import dev.uwuclient.eb.y;
import dev.uwuclient.eq.a;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1665 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$pvpTick(CallbackInfo var1) {
      a.tick();
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void uwuclient$strafeAttacks(CallbackInfo var1) {
      y.TARGET_STRAFE.beforeKeys();
   }
}
