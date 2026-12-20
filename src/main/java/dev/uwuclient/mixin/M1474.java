package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.oz.e;
import dev.uwuclient.oz.k;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class M1474 {
   @WrapOperation(
      method = {"method_1606"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )}
   )
   private void uwuclient$emoteTurn(class_746 var1, double var2, double var4, Operation<Void> var6) {
      if (!e.turn(var2, var4)) {
         var6.call(new Object[]{var1, var2, var4});
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$emoteScroll(long var1, double var3, double var5, CallbackInfo var7) {
      class_310 var8 = class_310.method_1551();
      if (var1 == var8.method_22683().method_4490() && var8.field_1755 == null && k.scroll(var5)) {
         var7.cancel();
      }
   }

   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$emoteClick(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      class_310 var6 = class_310.method_1551();
      if (var1 == var6.method_22683().method_4490() && var6.field_1755 == null && k.open()) {
         if (var4 == 1) {
            k.click(var3.comp_4801());
         }

         var5.cancel();
      }
   }
}
