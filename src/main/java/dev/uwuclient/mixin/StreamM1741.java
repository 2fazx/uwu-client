package dev.uwuclient.mixin;

import net.minecraft.class_11398;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_11398.class})
public interface StreamM1741 {
   @Accessor("field_60589")
   float uwuclient$streamRainFog();

   @Accessor("field_60589")
   void uwuclient$streamSetRainFog(float var1);
}
