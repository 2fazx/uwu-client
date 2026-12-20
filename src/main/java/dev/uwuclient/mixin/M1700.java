package dev.uwuclient.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class M1700 {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void uwuclient$auraFrame(
      class_9922 var1,
      class_9779 var2,
      boolean var3,
      class_4184 var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      B0.m364(var4, var5, var6, var8);
      B0.m365(true);
   }

   @Inject(
      method = {"method_22710"},
      at = {@At("RETURN")}
   )
   private void uwuclient$auraFrameEnd(CallbackInfo var1) {
      B0.m365(false);
   }
}
