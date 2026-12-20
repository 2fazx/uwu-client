package dev.uwuclient.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class M1788 {
   @Shadow
   @Final
   private class_9960 field_53081;

   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void uwuclient$weatherView(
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
      B0.m382(var5, var6);
      B0.m383(var5, var6);
      B0.m384(var5, var6);
   }

   @Inject(
      method = {"method_62201"},
      at = {@At("HEAD")}
   )
   private void uwuclient$surfaces(class_9909 var1, GpuBufferSlice var2, CallbackInfo var3) {
      B0.m385(var1, this.field_53081, var2);
      B0.m386(var1, this.field_53081, var2);
   }

   @Inject(
      method = {"method_62201"},
      at = {@At("TAIL")}
   )
   private void uwuclient$weather(class_9909 var1, GpuBufferSlice var2, CallbackInfo var3) {
      B0.m387(var1, this.field_53081, var2);
   }
}
