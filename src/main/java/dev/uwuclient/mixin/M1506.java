package dev.uwuclient.mixin;

import dev.uwuclient.er.t;
import dev.uwuclient.o.q;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class M1506 {
   private static final String GUI_RENDER = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V";

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11246;method_70926()V"
      )}
   )
   private void uwuclient$beginFrame(class_9779 var1, boolean var2, CallbackInfo var3) {
      t.get().beginFrame();
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void uwuclient$hudLayer(class_9779 var1, boolean var2, CallbackInfo var3) {
      t.get().flushMenu();
      q.renderLayer();
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$endFrame(class_9779 var1, boolean var2, CallbackInfo var3) {
      t.get().endFrame();
   }
}
