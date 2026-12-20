package dev.uwuclient.mixin;

import dev.uwuclient.qe.c;
import dev.uwuclient.qe.d6;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_757.class},
   priority = 1200
)
public abstract class BaseFinderPhotoM1405 {
   private static final String RENDER_LEVEL = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V";
   @Shadow
   @Final
   private class_310 field_4015;

   @Inject(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$basePhoto(class_9779 var1, CallbackInfo var2) {
      c.drawn(this.field_4015);
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$basePhotoLens(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      d6.l var5 = var3 ? c.camera() : null;
      if (var5 != null) {
         var4.setReturnValue(var5.fov());
      }
   }

   @Inject(
      method = {"method_3174"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void uwuclient$basePhotoNight(class_1309 var0, float var1, CallbackInfoReturnable<Float> var2) {
      if (c.camera() != null) {
         var2.setReturnValue(1.0F);
      }
   }

   @Inject(
      method = {"method_3202"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$basePhotoOutline(CallbackInfoReturnable<Boolean> var1) {
      if (c.camera() != null) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_3172"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$basePhotoHand(float var1, boolean var2, Matrix4f var3, CallbackInfo var4) {
      if (c.camera() != null) {
         var4.cancel();
      }
   }
}
