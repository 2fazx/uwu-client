package dev.uwuclient.mixin;

import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_765.class})
public interface StreamM1747 {
   @Accessor("field_4135")
   void uwuclient$streamRefresh(boolean var1);
}
