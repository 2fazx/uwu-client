package dev.uwuclient.mixin;

import dev.uwuclient.x.e;
import java.util.List;
import net.minecraft.class_2540;
import net.minecraft.class_2818;
import net.minecraft.class_6603;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_6603.class})
public abstract class M1431 {
   @Shadow
   @Final
   private List<?> field_34865;

   @Inject(
      method = {"method_38591"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void uwuclient$chunkFinderMask(class_2540 var0, class_2818 var1, CallbackInfo var2) {
      if (e.on) {
         e.write(var0, var1);
         var2.cancel();
      }
   }

   @Inject(
      method = {"<init>(Lnet/minecraft/class_2818;)V"},
      at = {@At("RETURN")}
   )
   private void uwuclient$chunkFinderMaskBlockEntities(class_2818 var1, CallbackInfo var2) {
      if (e.on) {
         this.field_34865.removeIf(var0 -> ((M1428)var0).uwuclient$y() < 0);
      }
   }
}
