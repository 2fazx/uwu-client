package dev.uwuclient.mixin;

import java.util.Map;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_4235.class_4236;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1140.class})
public interface StreamM1757 {
   @Accessor("field_18950")
   Map<class_1113, class_4236> uwuclient$streamPlaying();
}
