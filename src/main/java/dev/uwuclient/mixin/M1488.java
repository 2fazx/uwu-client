package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.eb.y;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.joml.Vector2i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_312.class})
public abstract class M1488 {
   @Unique
   private static final Vector2i uwuclient$noSteps = new Vector2i();

   @WrapOperation(
      method = {"method_1606"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )}
   )
   private void uwuclient$turnFreecam(class_746 var1, double var2, double var4, Operation<Void> var6) {
      if (y.FREECAM.flying()) {
         y.FREECAM.turn(var2, var4);
      } else {
         var6.call(new Object[]{var1, var2, var4});
      }
   }

   @ModifyExpressionValue(
      method = {"method_1598"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9928;method_61971(DD)Lorg/joml/Vector2i;"
      )}
   )
   private Vector2i uwuclient$freecamSpeed(Vector2i var1) {
      return class_310.method_1551().field_1755 == null && y.FREECAM.scroll(var1.y) ? uwuclient$noSteps : var1;
   }
}
