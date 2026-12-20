package dev.uwuclient.mixin;

import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_465.class})
public interface M1565 {
   @Invoker("method_2383")
   void uwuclient$inventoryClick(class_1735 var1, int var2, int var3, class_1713 var4);
}
