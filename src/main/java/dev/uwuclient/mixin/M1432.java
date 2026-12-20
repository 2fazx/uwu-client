package dev.uwuclient.mixin;

import dev.uwuclient.x.e;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2596;
import net.minecraft.class_8609;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8609.class})
public abstract class M1432 {
   @Inject(
      method = {"method_52391(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$chunkFinderMask(class_2596<?> var1, ChannelFutureListener var2, CallbackInfo var3) {
      if (e.on && e.holds(var1)) {
         var3.cancel();
      }
   }
}
