package dev.uwuclient.mixin;

import net.minecraft.class_329;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_329.class})
public interface M1562 {
   @Accessor("field_59817")
   Pair<?, ?> uwuclient$contextualInfoBar();
}
