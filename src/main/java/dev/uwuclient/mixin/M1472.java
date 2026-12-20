package dev.uwuclient.mixin;

import dev.uwuclient.oz.z;
import net.minecraft.class_1007;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class M1472 {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void uwuclient$emoteLayer(class_5618 var1, boolean var2, CallbackInfo var3) {
      class_1007 var4 = (class_1007)(Object)this;
      ((M1439)var4).uwuclient$addLayer(new z(var4));
   }
}
