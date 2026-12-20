package dev.uwuclient.mixin;

import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface M1384 {
   @Accessor("field_1661")
   int uwuclient$clickCount();

   @Accessor("field_1661")
   void uwuclient$setClickCount(int var1);
}
