package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.uwuclient.stream.S2349;
import dev.uwuclient.stream.S2353;
import net.minecraft.class_11940;
import net.minecraft.class_11944;
import net.minecraft.class_3940;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11940.class})
public abstract class StreamM1755 {
   @WrapWithCondition(
      method = {"method_74276"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3940;method_3074(Lnet/minecraft/class_11944;Lnet/minecraft/class_4184;F)V"
      )}
   )
   private boolean uwuclient$streamParticle(class_3940 var1, class_11944 var2, class_4184 var3, float var4) {
      return !S2349.clean() || !((S2353)var1).uwuclient$streamClient();
   }
}
