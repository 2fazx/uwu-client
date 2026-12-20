package dev.uwuclient.mixin;

import dev.uwuclient.ea.e;
import dev.uwuclient.ea.k;
import dev.uwuclient.eb.y;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4184.class})
public abstract class M1490 {
   @Shadow
   private class_243 field_18712;
   @Shadow
   private float field_18717;
   @Shadow
   private float field_18718;
   @Shadow
   private boolean field_18719;
   @Shadow
   @Final
   private Vector3f field_18714;
   @Unique
   private class_243 uwuclient$pivot;

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(
      method = {"method_19321"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19327(DDD)V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19322(Lnet/minecraft/class_243;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$freelookPivot(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      this.uwuclient$pivot = this.field_18712;
   }

   @Inject(
      method = {"method_19321"},
      at = {@At("TAIL")}
   )
   private void uwuclient$freelook(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      e var7 = y.FREELOOK;
      class_310 var8 = class_310.method_1551();
      class_243 var9 = this.uwuclient$pivot;
      this.uwuclient$pivot = null;
      if (var7.active() && var9 != null && var2 == var8.field_1724 && (Object)this == var8.field_1773.method_19418()) {
         e.t var10 = var7.view(var9, this.field_18712, this.field_18718, this.field_18717);
         this.method_19325(var10.yaw(), var10.pitch());
         boolean var13 = var7.through() && k.available();
         double var11;
         if (var13) {
            var11 = var7.afterWalls(var10.distance(), var10.distance());
         } else {
            double var14 = var7.through()
               ? e.throughFirstWall(var1, var2, var9, this.field_18714, var10.distance())
               : e.clearance(var1, var2, var9, this.field_18714, var10.distance());
            var11 = var7.afterWalls(var10.distance(), var14);
         }

         class_243 var16 = var10.offset();
         this.method_19327(
            var9.field_1352 - this.field_18714.x() * var11 + var16.field_1352,
            var9.field_1351 - this.field_18714.y() * var11 + var16.field_1351,
            var9.field_1350 - this.field_18714.z() * var11 + var16.field_1350
         );
         if (var13) {
            var7.walls(var2, var9, this.field_18712, var11, e.clearance(var1, var2, var9, this.field_18714, var11));
         } else {
            var7.noWalls();
         }

         if (var7.hidesBody()) {
            this.field_18719 = false;
         }
      }
   }

   @Inject(
      method = {"method_19334"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$freelookFog(CallbackInfoReturnable<class_5636> var1) {
      class_310 var2 = class_310.method_1551();
      if (y.FREELOOK.passesWalls() && var2.field_1773 != null && (Object)this == var2.field_1773.method_19418()) {
         var1.setReturnValue(e.eyeFog(var2.method_1560()));
      }
   }
}
