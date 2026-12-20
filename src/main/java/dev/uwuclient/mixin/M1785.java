package dev.uwuclient.mixin;

import dev.uwuclient.eq.i;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_1309.class})
public abstract class M1785 {
   @ModifyVariable(
      method = {"method_5728"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private boolean uwuclient$waterSprint(boolean var1) {
      return i.sprint((class_1309)(Object)this, var1);
   }
}
