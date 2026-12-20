package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_702;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_702.class})
public abstract class StreamM1737 {
   @WrapMethod(
      method = {"method_3057"}
   )
   private void uwuclient$streamEmitters(Operation<Void> var1) {
      S2349.enterVanilla(true);

      try {
         var1.call(new Object[0]);
      } finally {
         S2349.exitVanilla(true);
      }
   }
}
