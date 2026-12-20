package dev.uwuclient.mixin;

import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_634.class})
public interface M1430 {
   @Accessor("field_35164")
   int uwuclient$simulationDistance();

   @Accessor("field_19144")
   int uwuclient$viewDistance();
}
