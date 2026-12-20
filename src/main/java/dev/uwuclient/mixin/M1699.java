package dev.uwuclient.mixin;

import net.minecraft.class_241;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_744.class})
public interface M1699 {
   @Accessor("field_55868")
   void uwuclient$setMoveVector(class_241 var1);
}
