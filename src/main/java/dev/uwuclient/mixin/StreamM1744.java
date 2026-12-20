package dev.uwuclient.mixin;

import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_329.class})
public interface StreamM1744 {
   @Accessor("field_27959")
   float uwuclient$streamScope();

   @Accessor("field_27959")
   void uwuclient$streamSetScope(float var1);
}
