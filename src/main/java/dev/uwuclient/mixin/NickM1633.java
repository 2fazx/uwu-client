package dev.uwuclient.mixin;

import dev.uwuclient.i.c;
import dev.uwuclient.i.v;
import net.minecraft.class_5225;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5225.class_5231;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_5225.class})
public abstract class NickM1633 {
   @Shadow
   @Final
   class_5231 field_24216;

   @Inject(
      method = {"method_27482(Ljava/lang/String;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$widthOfString(String var1, CallbackInfoReturnable<Float> var2) {
      if (var1 != null && v.active()) {
         var2.setReturnValue(c.width(var1, this.field_24216));
      }
   }

   @Inject(
      method = {"method_27488(Lnet/minecraft/class_5348;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$widthOfText(class_5348 var1, CallbackInfoReturnable<Float> var2) {
      if (!(var1 instanceof c.s) && v.active()) {
         var2.setReturnValue(c.width(var1, this.field_24216));
      }
   }

   @ModifyVariable(
      method = {"method_30875(Lnet/minecraft/class_5481;)F"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5481 uwuclient$widthOfSequence(class_5481 var1) {
      return c.sequence(var1);
   }

   @ModifyVariable(
      method = {"method_27490"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5348 uwuclient$cut(class_5348 var1) {
      return c.text(var1);
   }

   @ModifyVariable(
      method = {"method_29971(Lnet/minecraft/class_5348;ILnet/minecraft/class_2583;Ljava/util/function/BiConsumer;)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5348 uwuclient$wrap(class_5348 var1) {
      return c.text(var1);
   }
}
