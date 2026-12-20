package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.ey.f;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_638.class})
public abstract class M1434 {
   @WrapOperation(
      method = {"method_2943"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2248;method_9496(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_5819;)V"
      )}
   )
   private void uwuclient$closetQuiet(class_2248 var1, class_2680 var2, class_1937 var3, class_2338 var4, class_5819 var5, Operation<Void> var6) {
      if (!f.hidden(var4)) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }
}
