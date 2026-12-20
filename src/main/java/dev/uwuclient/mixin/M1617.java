package dev.uwuclient.mixin;

import net.minecraft.class_304;
import net.minecraft.class_3675.class_306;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface M1617 {
   @Accessor("field_1655")
   class_306 uwuclient$movementKey();
}
