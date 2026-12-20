package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.uwuclient.z.b;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_489;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_489.class})
public abstract class M1568 {
   @WrapWithCondition(
      method = {"method_2389"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_70846(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIIIIIII)V"
      )}
   )
   private boolean uwuclient$skinProgress(
      class_332 var1, RenderPipeline var2, class_2960 var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11
   ) {
      return !b.skins((class_437)(Object)this);
   }
}
