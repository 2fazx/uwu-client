package dev.uwuclient.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface M1702 {
   @Invoker("method_1536")
   boolean uwuclient$startAttack();

   @Accessor("field_1771")
   int uwuclient$missTime();
}
