package dev.uwuclient.mixin;

import dev.uwuclient.e8.o;
import dev.uwuclient.e8.w;
import net.minecraft.class_10055;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class M1711 implements o {
   @Unique
   private boolean uwuclient$body;
   @Unique
   private boolean uwuclient$slim;

   @Override
   public boolean uwuclient$body() {
      return this.uwuclient$body;
   }

   @Override
   public boolean uwuclient$slim() {
      return this.uwuclient$slim;
   }

   @Override
   public void uwuclient$body(boolean var1) {
      this.uwuclient$body = true;
      this.uwuclient$slim = var1;
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$voxels(class_10055 var1, CallbackInfo var2) {
      class_591 var3 = (class_591)(Object)this;
      w.shape(var3, var1);
      w.pose(var3, var1);
   }
}
