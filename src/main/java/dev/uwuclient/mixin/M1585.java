package dev.uwuclient.mixin;

import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_922.class})
public interface M1585 {
   @Invoker("method_3919")
   float uwuclient$flipDegrees();
}
