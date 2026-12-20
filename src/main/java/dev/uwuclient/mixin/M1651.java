package dev.uwuclient.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface M1651 {
   @Invoker("method_1536")
   boolean uwuclient$startAttack();

   @Invoker("method_1590")
   void uwuclient$continueAttack(boolean var1);

   @Invoker("method_1583")
   void uwuclient$startUseItem();
}
