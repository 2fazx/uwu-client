package dev.uwuclient.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface M1456 {
   @Accessor("field_1752")
   int uwuclient$rightClickDelay();

   @Accessor("field_1752")
   void uwuclient$setRightClickDelay(int var1);

   @Invoker("method_1536")
   boolean uwuclient$crystalAttack();
}
