package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_922.class})
public abstract class StreamM1745 {
   @WrapWithCondition(
      method = {"method_4054"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3887;method_4199(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10017;FF)V"
      )}
   )
   private boolean uwuclient$streamLayer(class_3887 var1, class_4587 var2, class_11659 var3, int var4, class_10017 var5, float var6, float var7) {
      return !S2349.clean() || !var1.getClass().getName().startsWith("dev.uwuclient.");
   }
}
