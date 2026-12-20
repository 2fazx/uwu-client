package dev.uwuclient.mixin;

import dev.uwuclient.eq.u;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class M1668 {
   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$pearlKey(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      if (var3 == 1 && var1 == class_310.method_1551().method_22683().method_4490() && u.press(var4.comp_4795(), false)) {
         var5.cancel();
      }
   }
}
