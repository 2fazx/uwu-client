package dev.uwuclient.mixin;

import dev.uwuclient.ei.k;
import dev.uwuclient.ei.u;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class M1530 {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void uwuclient$haloLayer(class_5618 var1, boolean var2, CallbackInfo var3) {
      class_1007 var4 = (class_1007)(Object)this;
      ((M1439)var4).uwuclient$addLayer(new u(var4));
   }

   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$haloName(class_11890 var1, class_10055 var2, float var3, CallbackInfo var4) {
      k.liftName(var1, var2);
   }
}
