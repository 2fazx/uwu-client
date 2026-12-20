package dev.uwuclient.mixin;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface M1392 {
   @Accessor("field_3919")
   boolean uwuclient$wasSprinting();
}
