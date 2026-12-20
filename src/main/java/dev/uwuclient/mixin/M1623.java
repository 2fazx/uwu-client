package dev.uwuclient.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_897.class})
public interface M1623 {
   @Invoker("method_3921")
   boolean uwuclient$shouldShowName(class_1297 var1, double var2);

   @Invoker("method_62426")
   class_2561 uwuclient$nameTag(class_1297 var1);
}
