package dev.uwuclient.mixin;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_2535.class})
public interface M1394 {
   @Invoker("method_10770")
   void uwuclient$backtrackRead(ChannelHandlerContext var1, class_2596<?> var2);
}
