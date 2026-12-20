package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1060;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1060.class})
public abstract class M1462 {
   @Inject(
      method = {"method_25931"},
      at = {@At("RETURN")}
   )
   private void uwuclient$reload(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      ((CompletableFuture)var1.getReturnValue()).thenRun(() -> class_310.method_1551().execute(B0::m231));
   }
}
