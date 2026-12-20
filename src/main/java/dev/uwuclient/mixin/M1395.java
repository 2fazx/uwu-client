package dev.uwuclient.mixin;

import dev.uwuclient.n.b;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2535.class})
public abstract class M1395 {
   @Inject(
      method = {"method_10770(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/class_2596;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$backtrackReceive(ChannelHandlerContext var1, class_2596<?> var2, CallbackInfo var3) {
      if (b.onReceive((class_2535)(Object)this, var1, var2)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"channelInactive"},
      at = {@At("HEAD")}
   )
   private void uwuclient$backtrackClosed(ChannelHandlerContext var1, CallbackInfo var2) {
      b.onClosed((class_2535)(Object)this);
   }
}
