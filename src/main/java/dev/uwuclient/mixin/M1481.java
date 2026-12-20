package dev.uwuclient.mixin;

import dev.uwuclient.eq.y;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2535.class})
public abstract class M1481 {
   @Inject(
      method = {"channelActive"},
      at = {@At("TAIL")}
   )
   private void uwuclient$fakeLagInstall(ChannelHandlerContext var1, CallbackInfo var2) {
      y.install((class_2535)(Object)this, var1);
   }
}
