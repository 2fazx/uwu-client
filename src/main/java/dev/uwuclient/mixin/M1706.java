package dev.uwuclient.mixin;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface M1706 {
   @Accessor("field_3926")
   double uwuclient$xLast();

   @Accessor("field_3940")
   double uwuclient$yLast();

   @Accessor("field_3924")
   double uwuclient$zLast();

   @Accessor("field_3941")
   float uwuclient$yRotLast();

   @Accessor("field_3941")
   void uwuclient$setYRotLast(float var1);

   @Accessor("field_3925")
   float uwuclient$xRotLast();

   @Accessor("field_3925")
   void uwuclient$setXRotLast(float var1);
}
