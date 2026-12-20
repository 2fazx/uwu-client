package dev.uwuclient.mixin;

import dev.uwuclient.of.t;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1443 {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void uwuclient$crystalAuraPlan(CallbackInfo var1) {
      t.beforeTick((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void uwuclient$crystalAuraActions(CallbackInfo var1) {
      t.beforeKeys((class_310)(Object)this);
   }
}
