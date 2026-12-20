package dev.uwuclient.mixin;

import dev.uwuclient.k.p;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1761 {
   @Inject(
      method = {"method_11128"},
      at = {@At("RETURN")}
   )
   private void uwuclient$susChunk(class_2672 var1, CallbackInfo var2) {
      p.chunkCame(var1.method_11523(), var1.method_11524(), var1.method_38599());
   }

   @Inject(
      method = {"method_11143"},
      at = {@At("RETURN")}
   )
   private void uwuclient$susLight(class_2676 var1, CallbackInfo var2) {
      p.lightCame(var1.method_11558(), var1.method_11554(), var1.method_38600());
   }
}
