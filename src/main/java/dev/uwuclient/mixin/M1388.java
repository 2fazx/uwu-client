package dev.uwuclient.mixin;

import dev.uwuclient.eb.y;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class M1388 {
   @Inject(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_6115()Z",
         ordinal = 0
      )}
   )
   private void uwuclient$autoTool(CallbackInfo var1) {
      y.AUTO_TOOL.beforeAttackKeys((class_310)(Object)this);
   }
}
