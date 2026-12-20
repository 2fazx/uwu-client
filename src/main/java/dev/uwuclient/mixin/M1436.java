package dev.uwuclient.mixin;

import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_638.class})
public interface M1436 {
   @Invoker("method_23789")
   int uwuclient$skyFlashTime();
}
