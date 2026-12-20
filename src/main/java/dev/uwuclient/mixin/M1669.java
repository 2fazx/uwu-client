package dev.uwuclient.mixin;

import dev.uwuclient.eq.a;
import dev.uwuclient.eq.u;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class M1669 {
   @Inject(
      method = {"method_55793"},
      at = {@At("TAIL")}
   )
   private void uwuclient$strafeView(CallbackInfo var1) {
      a.frame();
   }

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$pearlMouse(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      if (var4 == 1 && var1 == class_310.method_1551().method_22683().method_4490() && u.press(var3.comp_4801(), true)) {
         var5.cancel();
      }
   }
}
