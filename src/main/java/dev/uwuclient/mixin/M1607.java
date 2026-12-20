package dev.uwuclient.mixin;

import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_4184.class})
public abstract class M1607 {
   @Shadow
   private class_1297 field_18711;
   @Shadow
   private boolean field_18719;
   @Shadow
   private float field_47549;

   @ModifyArgs(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19327(DDD)V"
      )
   )
   private void uwuclient$mountFocus(Args var1) {
      float[] var2 = B0.m294();
      if (var2 != null && this.field_18711 == class_310.method_1551().field_1724 && B0.m295()) {
         class_243 var7 = B0.m296(var2[0], var2[1], var2[2], this.field_47549);
         var1.set(0, var7.field_1352);
         var1.set(1, var7.field_1351);
         var1.set(2, var7.field_1350);
      } else if (!this.field_18719 && this.field_18711 == class_310.method_1551().field_1724 && B0.m297()) {
         class_243 var6 = B0.m298(this.field_47549);
         var1.set(0, var6.field_1352);
         var1.set(1, var6.field_1351);
         var1.set(2, var6.field_1350);
      } else if (!this.field_18719 && this.field_18711 == class_310.method_1551().field_1724 && B0.m295() && !B0.m41() && B0.m285(this.field_47549) > 0.0F) {
         class_243 var5 = B0.m299(this.field_47549);
         float var4 = B0.m285(this.field_47549);
         var1.set(0, (Double)var1.get(0) + (var5.field_1352 - (Double)var1.get(0)) * var4);
         var1.set(1, (Double)var1.get(1) + (var5.field_1351 - (Double)var1.get(1)) * var4);
         var1.set(2, (Double)var1.get(2) + (var5.field_1350 - (Double)var1.get(2)) * var4);
      } else if (this.field_18719 && this.field_18711 == class_310.method_1551().field_1724 && B0.m295() && (B0.m41() || B0.m285(this.field_47549) > 0.0F)) {
         class_243 var3 = B0.m300(this.field_47549);
         var1.set(0, (Double)var1.get(0) + var3.field_1352);
         var1.set(1, (Double)var1.get(1) + var3.field_1351);
         var1.set(2, (Double)var1.get(2) + var3.field_1350);
      }
   }

   @ModifyArgs(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19325(FF)V",
         ordinal = 1
      )
   )
   private void uwuclient$drivingView(Args var1) {
      float[] var2 = B0.m294();
      if (var2 != null && this.field_18711 == class_310.method_1551().field_1724 && B0.m295()) {
         class_243 var3 = B0.m296(var2[0], var2[1], var2[2], this.field_47549);
         class_243 var4 = B0.m296(var2[3], var2[4], var2[5], this.field_47549).method_1020(var3);
         var1.set(0, (float)Math.toDegrees(Math.atan2(-var4.field_1352, var4.field_1350)));
         var1.set(1, (float)Math.toDegrees(-Math.atan2(var4.field_1351, var4.method_37267())));
      } else if (this.field_18711 == class_310.method_1551().field_1724 && B0.m41()) {
         var1.set(0, (Float)var1.get(0) + B0.m286(this.field_47549));
      }
   }

   @ModifyArg(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19318(F)F"
      ),
      index = 0
   )
   private float uwuclient$mountDistance(float var1) {
      if (this.field_18719 && this.field_18711 == class_310.method_1551().field_1724 && B0.m295()) {
         float var2 = B0.m285(this.field_47549);
         float var3 = Math.max(var1, y.MOUNTS.cameraDistance.floatValue() * B0.m293().cameraScale());
         return var1 + (var3 - var1) * var2;
      } else {
         return var1;
      }
   }
}
