package dev.uwuclient.mixin;

import dev.uwuclient.qe.c;
import dev.uwuclient.qe.d6;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_4184.class},
   priority = 1200
)
public abstract class BaseFinderPhotoM1401 {
   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(
      method = {"method_19321"},
      at = {@At("TAIL")}
   )
   private void uwuclient$basePhotoCamera(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      d6.l var7 = var2 == class_310.method_1551().field_1724 ? c.camera() : null;
      if (var7 != null) {
         this.method_19325(var7.yaw(), var7.pitch());
         this.method_19327(var7.x(), var7.y(), var7.z());
      }
   }
}
