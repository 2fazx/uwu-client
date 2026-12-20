package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_10219;
import net.minecraft.class_1041;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_310.class})
public abstract class StreamM1749 {
   @WrapOperation(
      method = {"method_1523"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3192(Lnet/minecraft/class_9779;Z)V"
      )}
   )
   private void uwuclient$streamFrame(class_757 var1, class_9779 var2, boolean var3, Operation<Void> var4) {
      S2354.get().beforeFrame((class_310)(Object)this, var3);
      var4.call(new Object[]{var1, var2, var3});
   }

   @WrapOperation(
      method = {"method_1523"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_276;method_1237()V"
      )}
   )
   private void uwuclient$streamBlit(class_276 var1, Operation<Void> var2) {
      S2354.get().blit(var1, var2);
   }

   @WrapOperation(
      method = {"method_1523"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1041;method_15998(Lnet/minecraft/class_10219;)V"
      )}
   )
   private void uwuclient$streamAfter(class_1041 var1, class_10219 var2, Operation<Void> var3) {
      var3.call(new Object[]{var1, var2});
      S2354.get().afterFrame((class_310)(Object)this);
   }
}
