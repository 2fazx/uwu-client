package dev.uwuclient.mixin;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface M1541 {
   @Accessor("field_3919")
   boolean uwuclient$wasSprinting();

   @Accessor("field_3920")
   boolean uwuclient$lastOnGround();

   @Accessor("field_53040")
   boolean uwuclient$lastHorizontalCollision();
}
