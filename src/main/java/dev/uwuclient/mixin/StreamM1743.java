package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.stream.S2349;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class StreamM1743 {
   private static final String SCREEN = "Lnet/minecraft/client/gui/screens/Screen;renderWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphics;IIF)V";

   @WrapOperation(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_47413(Lnet/minecraft/class_332;IIF)V"
      )}
   )
   private void uwuclient$streamScreen(class_437 var1, class_332 var2, int var3, int var4, float var5, Operation<Void> var6) {
      if (!S2349.clean()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         class_437 var7 = S2354.get().standIn(var1);
         if (var7 == var1) {
            var6.call(new Object[]{var1, var2, var3, var4, 0.0F});
         } else if (var7 != null) {
            var6.call(new Object[]{var7, var2, -1000, -1000, var5});
         }
      }
   }

   @WrapWithCondition(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_20539(Z)V"
      )}
   )
   private boolean uwuclient$streamNoPause(class_310 var1, boolean var2) {
      return !S2349.clean();
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void uwuclient$streamPreview(class_9779 var1, boolean var2, CallbackInfo var3) {
      if (!S2349.clean()) {
         S2354.get().drawPreview();
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void uwuclient$streamClose(CallbackInfo var1) {
      S2354.get().stop();
   }
}
