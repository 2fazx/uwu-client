package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.uwuclient.eb.y;
import dev.uwuclient.oh.c;
import dev.uwuclient.oh.h;
import dev.uwuclient.oh.x;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8020;
import net.minecraft.class_8519;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_442.class})
public abstract class M1560 extends class_437 {
   @Shadow
   private boolean field_18222;
   @Shadow
   private class_8519 field_2586;

   protected M1560(class_2561 var1) {
      super(var1);
   }

   @Inject(
      method = {"method_25426"},
      at = {@At("HEAD")}
   )
   private void uwuclient$noFade(CallbackInfo var1) {
      if (y.HOME.menus.enabled()) {
         this.field_18222 = false;
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8020;method_48209(Lnet/minecraft/class_332;IF)V"
      )}
   )
   private void uwuclient$logo(class_8020 var1, class_332 var2, int var3, float var4, Operation<Void> var5) {
      if (!x.active()) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8519;method_51453(Lnet/minecraft/class_332;ILnet/minecraft/class_327;F)V"
      )}
   )
   private void uwuclient$splash(class_8519 var1, class_332 var2, int var3, class_327 var4, float var5, Operation<Void> var6) {
      if (!x.active()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_25303(Lnet/minecraft/class_327;Ljava/lang/String;III)V"
      )}
   )
   private void uwuclient$version(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!x.active()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @Inject(
      method = {"method_25394"},
      at = {@At("TAIL")}
   )
   private void uwuclient$chrome(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (x.active()) {
         class_8519 var6 = this.field_2586;
         h.render((class_442)(Object)this, var6 == null ? null : ((M1557)var6).uwuclient$text());
      }
   }

   @ModifyVariable(
      method = {"method_25394"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private int uwuclient$maskX(int var1) {
      return x.skins(this) ? h.maskPointer(var1) : var1;
   }

   @ModifyVariable(
      method = {"method_25394"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 1
   )
   private int uwuclient$maskY(int var1) {
      return x.skins(this) ? h.maskPointer(var1) : var1;
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void uwuclient$plant(class_11909 var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (!var3.getReturnValueZ() && var1.method_74245() == 0 && x.skins(this) && c.get().plant(var1.comp_4798(), var1.comp_4799())) {
         var3.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$click(class_11909 var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (x.skins(this) && h.mouseClicked(var1.comp_4798(), var1.comp_4799(), var1.method_74245())) {
         var3.setReturnValue(true);
      }
   }
}
