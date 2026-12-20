package dev.uwuclient.mixin;

import dev.uwuclient.i.c;
import net.minecraft.class_333;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_333.class})
public abstract class NickM1628 {
   @ModifyVariable(
      method = {"method_66522"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private String uwuclient$hideNames(String var1) {
      return c.plain(var1);
   }
}
