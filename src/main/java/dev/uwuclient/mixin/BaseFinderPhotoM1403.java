package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.qe.c;
import net.minecraft.class_310;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_310.class})
public abstract class BaseFinderPhotoM1403 {
   @WrapOperation(
      method = {"method_1523"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3192(Lnet/minecraft/class_9779;Z)V"
      )}
   )
   private void uwuclient$basePhotoFrame(class_757 var1, class_9779 var2, boolean var3, Operation<Void> var4) {
      if (!c.frame((class_310)(Object)this, var3)) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         try {
            var4.call(new Object[]{var1, var2, var3});
         } finally {
            c.after();
         }
      }
   }
}
