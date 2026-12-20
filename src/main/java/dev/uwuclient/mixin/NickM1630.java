package dev.uwuclient.mixin;

import dev.uwuclient.i.v;
import java.util.function.Function;
import net.minecraft.class_2561;
import net.minecraft.class_5481;
import net.minecraft.class_8242;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_8242.class})
public abstract class NickM1630 {
   @Shadow
   private class_5481[] field_43305;
   @Unique
   private int uwuclient$nickGeneration;

   @Inject(
      method = {"method_49868"},
      at = {@At("HEAD")}
   )
   private void uwuclient$refresh(boolean var1, Function<class_2561, class_5481> var2, CallbackInfoReturnable<class_5481[]> var3) {
      int var4 = v.generation();
      if (var4 != this.uwuclient$nickGeneration) {
         this.uwuclient$nickGeneration = var4;
         this.field_43305 = null;
      }
   }
}
