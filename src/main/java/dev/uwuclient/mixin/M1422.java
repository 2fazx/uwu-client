package dev.uwuclient.mixin;

import dev.uwuclient.oq.q;
import net.minecraft.class_10055;
import net.minecraft.class_1306;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class M1422 {
   @Inject(
      method = {"method_72859(Lnet/minecraft/class_10055;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$forearm(class_10055 var1, class_1306 var2, class_4587 var3, CallbackInfo var4) {
      class_630 var5 = ((class_591)(Object)this).method_2808(var2);
      q.hand(var5, ((M1605)(Object)var5).uwuclient$cubes(), var3);
   }
}
