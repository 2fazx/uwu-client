package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.z.b;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_465.class})
public abstract class M1567 implements b.t {
   @Shadow
   protected int field_2776;
   @Shadow
   protected int field_2800;
   @Shadow
   protected int field_2792;
   @Shadow
   protected int field_2779;
   @Shadow
   protected int field_25267;
   @Shadow
   protected int field_25268;
   @Shadow
   protected int field_25269;
   @Shadow
   protected int field_25270;
   @Shadow
   @Final
   protected class_2561 field_29347;

   @Override
   public int uwuclient$left() {
      return this.field_2776;
   }

   @Override
   public int uwuclient$top() {
      return this.field_2800;
   }

   @Override
   public int uwuclient$imageWidth() {
      return this.field_2792;
   }

   @Override
   public int uwuclient$imageHeight() {
      return this.field_2779;
   }

   @Override
   public int uwuclient$titleX() {
      return this.field_25267;
   }

   @Override
   public int uwuclient$titleY() {
      return this.field_25268;
   }

   @Override
   public int uwuclient$inventoryLabelX() {
      return this.field_25269;
   }

   @Override
   public int uwuclient$inventoryLabelY() {
      return this.field_25270;
   }

   @Override
   public class_2561 uwuclient$inventoryTitle() {
      return this.field_29347;
   }

   @Inject(
      method = {"method_25420"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_465;method_2389(Lnet/minecraft/class_332;FII)V"
      )}
   )
   private void uwuclient$skinBackground(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      class_465 var6 = (class_465)(Object)this;
      if (b.skins(var6)) {
         b.background(var6, var2, var3);
      }
   }

   @WrapOperation(
      method = {"method_71085"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_465;method_2388(Lnet/minecraft/class_332;II)V"
      )}
   )
   private void uwuclient$skinLabels(class_465<?> var1, class_332 var2, int var3, int var4, Operation<Void> var5) {
      if (b.skins(var1)) {
         b.labels(var1);
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @WrapWithCondition(
      method = {"method_71085"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_465;method_64241(Lnet/minecraft/class_332;)V"
      )}
   )
   private boolean uwuclient$skinHighlightBack(class_465<?> var1, class_332 var2) {
      return !b.skins(var1);
   }

   @WrapWithCondition(
      method = {"method_71085"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_465;method_64242(Lnet/minecraft/class_332;)V"
      )}
   )
   private boolean uwuclient$skinHighlightFront(class_465<?> var1, class_332 var2) {
      return !b.skins(var1);
   }
}
