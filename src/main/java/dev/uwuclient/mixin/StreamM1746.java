package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_638.class})
public abstract class StreamM1746 {
   @WrapMethod(
      method = {"method_2941"}
   )
   private void uwuclient$streamBlocks(int var1, int var2, int var3, Operation<Void> var4) {
      S2349.enterVanilla(true);

      try {
         var4.call(new Object[]{var1, var2, var3});
      } finally {
         S2349.exitVanilla(true);
      }
   }

   @WrapMethod(
      method = {"method_18116"}
   )
   private void uwuclient$streamBodies(Operation<Void> var1) {
      S2349.enterVanilla(true);

      try {
         var1.call(new Object[0]);
      } finally {
         S2349.exitVanilla(true);
      }
   }
}
