package dev.uwuclient.mixin;

import java.util.Map;
import net.minecraft.class_12245;
import net.minecraft.class_12247;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_12247.class})
public interface M1676 {
   @Accessor("field_63987")
   Map<String, Object> uwuclient$textures();

   @Accessor("field_63996")
   class_12245 uwuclient$layeringTransform();

   @Accessor("field_63994")
   boolean uwuclient$sortOnUpload();
}
