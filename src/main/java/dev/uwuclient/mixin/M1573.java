package dev.uwuclient.mixin;

import dev.uwuclient.e8.j;
import dev.uwuclient.eb.y;
import dev.uwuclient.el.s;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class M1573 {
   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$moduleKeybinds(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      class_310 var6 = class_310.method_1551();
      if (var1 == var6.method_22683().method_4490()) {
         B0.m266(var6, var3, var4);
         if (var3 == 1 && var6.field_1755 == null && var6.method_18506() == null && y.FREECAM.onKey(var4.comp_4795())) {
            var5.cancel();
            return;
         }

         y.CREAMY_KEYS.onKeyboardInput(var4.comp_4795(), var4.comp_4796(), var3);
         y.ZOOM.onKey(var4.comp_4795(), var3);
         y.FREELOOK.onKey(var4.comp_4795(), var3);
         if (y.MOUNTS.onKey(var4.comp_4795(), var3)) {
            var5.cancel();
            return;
         }
      }

      if (var3 == 1 && var1 == var6.method_22683().method_4490() && var6.field_1755 == null && var6.method_18506() == null) {
         if (j.onKey(var4.comp_4795())) {
            var5.cancel();
            return;
         }

         y.HAND_MOVEMENT.onKey(var4.comp_4795());
         B0.m267(var4.comp_4795());
         y.onKey(var4.comp_4795());
         s.onKey(var4.comp_4795());
         B0.m268(var4.comp_4795());
      }

      if (var3 != 0 && var1 == var6.method_22683().method_4490() && var6.field_1755 == null && var6.method_18506() == null) {
         y.SPOTIFY.onKey(var4.comp_4795(), var3 == 2);
      }
   }
}
