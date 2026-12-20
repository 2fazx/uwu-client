package dev.uwuclient.mixin;

import dev.uwuclient.r.d;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10444.class})
public abstract class M1513 {
   @Inject(
      method = {"method_65604"},
      at = {@At("HEAD")}
   )
   private void uwuclient$glassItemStart(class_4587 var1, class_11659 var2, int var3, int var4, int var5, CallbackInfo var6) {
      d.enterItem();
   }

   @Inject(
      method = {"method_65604"},
      at = {@At("RETURN")}
   )
   private void uwuclient$glassItemEnd(class_4587 var1, class_11659 var2, int var3, int var4, int var5, CallbackInfo var6) {
      d.exitItem();
   }
}
