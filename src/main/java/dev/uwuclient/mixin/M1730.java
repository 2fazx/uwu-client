package dev.uwuclient.mixin;

import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.class_7764.class_12298;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_12298.class})
public interface M1730 {
   @Accessor("field_64239")
   Int2ObjectMap<GpuTextureView> uwuclient$frames();
}
