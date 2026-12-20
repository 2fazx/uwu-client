package dev.uwuclient.mixin;

import dev.uwuclient.oz.n;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_2960;
import net.minecraft.class_4234;
import net.minecraft.class_4237;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4237.class})
public abstract class M1475 {
   @Inject(
      method = {"method_19744"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$ownEmoteSound(class_2960 var1, boolean var2, CallbackInfoReturnable<CompletableFuture<class_4234>> var3) {
      CompletableFuture var4 = n.stream(var1, var2);
      if (var4 != null) {
         var3.setReturnValue(var4);
      }
   }
}
