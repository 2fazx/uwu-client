package dev.uwuclient.mixin;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1309.class})
public interface M1533 {
   @Invoker("method_6028")
   int uwuclient$swingDuration();
}
