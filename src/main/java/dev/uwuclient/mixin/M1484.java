package dev.uwuclient.mixin;

import dev.uwuclient.e1.d;
import dev.uwuclient.eb.y;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4184.class})
public abstract class M1484 {
   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(
      method = {"method_19321"},
      at = {@At("TAIL")}
   )
   private void uwuclient$freecam(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      d var7 = y.FREECAM;
      if (var2 == class_310.method_1551().field_1724) {
         class_243 var8 = var7.cameraPosition(var2, var5);
         if (var8 != null) {
            this.method_19325(var7.cameraYaw(var2, var5), var7.cameraPitch(var2, var5));
            this.method_19327(var8.field_1352, var8.field_1351, var8.field_1350);
         }
      }
   }
}
