package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class M1450 {
   @Inject(
      method = {"method_41928"},
      at = {@At("RETURN")}
   )
   private void uwuclient$crystalBotBlock(class_2338 var1, class_2680 var2, int var3, CallbackInfo var4) {
      B2.m67((class_638)(Object)this, var1, var2);
   }

   @Inject(
      method = {"method_41927"},
      at = {@At("TAIL")}
   )
   private void uwuclient$crystalBotAnswer(int var1, CallbackInfo var2) {
      B2.m68((class_638)(Object)this, var1);
   }
}
