package dev.uwuclient.mixin;

import dev.uwuclient.oz.e;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class M1471 {
   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$emoteKey(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      class_310 var6 = class_310.method_1551();
      if (var1 == var6.method_22683().method_4490()) {
         boolean var7 = var6.field_1755 == null && var6.method_18506() == null && var6.field_1724 != null;
         if ((var3 == 0 || var7) && e.onKey(var4.comp_4795(), var3) && var7) {
            var5.cancel();
         }
      }
   }
}
