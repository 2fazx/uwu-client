package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_1297;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_898.class})
public abstract class StreamM1738 {
   @ModifyReturnValue(
      method = {"method_3950"},
      at = {@At("RETURN")}
   )
   private boolean uwuclient$streamEntity(boolean var1, @Local(argsOnly = true) class_1297 var2) {
      return var1 && (!S2349.clean() || !var2.getClass().getName().startsWith("dev.uwuclient."));
   }
}
