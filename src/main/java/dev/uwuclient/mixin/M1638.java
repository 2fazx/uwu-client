package dev.uwuclient.mixin;

import net.minecraft.class_2684;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2684.class})
public interface M1638 {
   @Accessor("field_12310")
   int uwuclient$probeEntityId();
}
