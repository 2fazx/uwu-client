package dev.uwuclient.mixin;

import net.minecraft.class_766;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_766.class})
public interface StreamM1751 {
   @Accessor("field_40510")
   float uwuclient$streamSpin();

   @Accessor("field_40510")
   void uwuclient$streamSetSpin(float var1);
}
