package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1007.class})
public abstract class M1606 {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$mountState(class_11890 var1, class_10055 var2, float var3, CallbackInfo var4) {
      if (B0.m284(var2)) {
         float var5 = B0.m285(var3);
         float var6 = var2.field_53446 + var2.field_53447;
         if (B0.m41()) {
            var6 += B0.m286(var3);
         }

         var2.field_53446 = class_3532.method_17821(var5, var2.field_53446, B0.m287(var3));
         var2.field_53447 = Math.clamp(class_3532.method_15393(var6 - var2.field_53446), -80.0F, 80.0F);
         var2.field_53451 *= 1.0F - var5;
         var2.field_53410 = false;
      }
   }

   @Inject(
      method = {"method_23206(Lnet/minecraft/class_10055;)Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$mountSeat(class_10055 var1, CallbackInfoReturnable<class_243> var2) {
      if (B0.m284(var1)) {
         var2.setReturnValue(((class_243)var2.getReturnValue()).method_1019(B0.m289(B0.m288())));
      }
   }

   @Inject(
      method = {"method_4212(Lnet/minecraft/class_10055;Lnet/minecraft/class_4587;FF)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$mountAttitude(class_10055 var1, class_4587 var2, float var3, float var4, CallbackInfo var5) {
      if (B0.m284(var1)) {
         float var6 = B0.m288();
         float var7 = B0.m285(var6);
         float var8 = 0.70406246F;
         var2.method_46416(0.0F, var8, 0.0F);
         var2.method_22907(class_7833.field_40714.rotation(-B0.m290(var6) * var7 + B0.m291() * var7));
         var2.method_22907(class_7833.field_40718.rotation(-B0.m292(var6) * var7));
         float var9 = 1.0F + (B0.m293().riderScale() - 1.0F) * var7;
         var2.method_22905(var9, var9, var9);
         var2.method_46416(0.0F, -var8, 0.0F);
      }
   }
}
