package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2346;
import java.util.function.Function;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(
   targets = {"net/fabricmc/fabric/impl/client/rendering/hud/HudElementRegistryImpl"},
   remap = false
)
public abstract class StreamM1740 {
   @ModifyVariable(
      method = {"addFirst", "addLast", "attachElementBefore", "attachElementAfter"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private static HudElement uwuclient$streamElement(HudElement var0) {
      return S2346.element(var0);
   }

   @ModifyVariable(
      method = {"replaceElement"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private static Function<HudElement, HudElement> uwuclient$streamReplacement(Function<HudElement, HudElement> var0) {
      return S2346.replacement(var0);
   }
}
