package dev.uwuclient.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_636.class})
public interface M1618 {
   @Accessor("field_3715")
   float uwuclient$destroyProgress();

   @Accessor("field_3714")
   class_2338 uwuclient$destroyBlockPos();
}
