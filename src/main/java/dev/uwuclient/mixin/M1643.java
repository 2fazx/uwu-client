package dev.uwuclient.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_761.class})
public interface M1643 {
   @Invoker("method_16037")
   void uwuclient$setBlockDirty(class_2338 var1, boolean var2);
}
