package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_4066;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9976;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_9976.class})
public abstract class StreamM1756 {
   @WrapMethod(
      method = {"method_62319"}
   )
   private void uwuclient$streamRain(class_638 var1, class_4184 var2, int var3, class_4066 var4, int var5, Operation<Void> var6) {
      S2349.enterVanilla(true);

      try {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } finally {
         S2349.exitVanilla(true);
      }
   }
}
