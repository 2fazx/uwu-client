package dev.uwuclient.mixin;

import net.minecraft.class_1043;
import net.minecraft.class_4608;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_4608.class})
public interface M1636 {
   @Accessor("field_21013")
   class_1043 uwuclient$texture();
}
