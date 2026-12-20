package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.uwuclient.e7.i.h;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class M1616 {
   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")}
   )
   private void uwuclient$countClicks(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      class_310 var6 = class_310.method_1551();
      if (var1 == var6.method_22683().method_4490()) {
         boolean var7 = var6.field_1755 instanceof h var8 && var8.creamyPreviewHovered();
         if (var4 != 1 || !var7) {
            y.CREAMY_KEYS.onMouseInput(var3.comp_4801(), var4);
         }
      }

      if (var4 == 1 && var1 == var6.method_22683().method_4490() && var6.field_1755 == null) {
         B0.m74(var3.comp_4801());
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$scrollSound(long var1, double var3, double var5, CallbackInfo var7) {
      if (var1 == class_310.method_1551().method_22683().method_4490()) {
         y.CREAMY_KEYS.onMouseScroll(var5);
         if (class_310.method_1551().field_1755 != null) {
            return;
         }

         if (y.ZOOM.onScroll(var3, var5) || y.FREELOOK.onScroll(var3, var5)) {
            var7.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = {"method_1606"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_312;field_1789:D"
      ), @At(
         value = "FIELD",
         target = "Lnet/minecraft/class_312;field_1787:D"
      )}
   )
   private double uwuclient$zoomSensitivity(double var1) {
      return var1 * y.ZOOM.mouseScale() * B0.m317();
   }
}
