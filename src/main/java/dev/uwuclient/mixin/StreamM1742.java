package dev.uwuclient.mixin;

import java.util.List;
import net.minecraft.class_11400;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_758.class})
public interface StreamM1742 {
   @Accessor("field_60586")
   static List<class_11400> uwuclient$streamEnvironments() {
      throw new AssertionError();
   }
}
