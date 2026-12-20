package dev.uwuclient.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_1671;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1671.class})
public interface M1600 {
   @Accessor("field_7616")
   class_1309 uwuclient$attachedTo();
}
