package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.uwuclient.z.b;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_437.class})
public abstract class M1566 {
   @WrapWithCondition(
      method = {"method_25420"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_52752(Lnet/minecraft/class_332;)V"
      )}
   )
   private boolean uwuclient$skinBackdrop(class_437 var1, class_332 var2) {
      return !b.skins(var1);
   }
}
