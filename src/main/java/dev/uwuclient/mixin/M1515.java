package dev.uwuclient.mixin;

import net.minecraft.class_1921;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1921.class})
public interface M1515 {
   @Accessor("field_64011")
   String uwuclient$name();
}
