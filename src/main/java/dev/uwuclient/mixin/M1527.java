package dev.uwuclient.mixin;

import dev.uwuclient.er.h;
import java.util.List;
import net.minecraft.class_11246;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11246.class})
public abstract class M1527 implements h.v {
   @Shadow
   private int field_60314;
   @Shadow
   @Final
   private List<?> field_60043;

   @Override
   public int uwuclient$blurStratum() {
      return this.field_60314;
   }

   @Override
   public void uwuclient$setBlurStratum(int var1) {
      this.field_60314 = var1;
   }

   @Override
   public int uwuclient$stratumCount() {
      return this.field_60043.size();
   }

   @Inject(
      method = {"method_71299"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$seamBlur(CallbackInfo var1) {
      if (h.blur((class_11246)(Object)this)) {
         var1.cancel();
      }
   }
}
