package dev.uwuclient.mixin;

import net.minecraft.class_12202;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_4184.class})
public interface StreamM1735 {
   @Accessor("field_63830")
   class_12202 uwuclient$streamProbe();

   @Mutable
   @Accessor("field_63830")
   void uwuclient$streamSetProbe(class_12202 var1);
}
