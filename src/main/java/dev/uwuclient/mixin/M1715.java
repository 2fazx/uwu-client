package dev.uwuclient.mixin;

import dev.uwuclient.e8.f;
import dev.uwuclient.e8.o;
import dev.uwuclient.e8.w;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_583;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class M1715 {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void uwuclient$body(class_5618 var1, boolean var2, CallbackInfo var3) {
      class_583 var4 = ((class_1007)(Object)this).method_4038();
      ((o)var4).uwuclient$body(var2);
      w.equipment(var1.method_64071());
   }

   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$height(class_11890 var1, class_10055 var2, float var3, CallbackInfo var4) {
      w.size(var1, var2);
      w.hideArmor(var1, var2);
      f.extract(var1, var2);
   }

   @Inject(
      method = {"method_23205"},
      at = {@At("HEAD")}
   )
   private void uwuclient$hand(class_4587 var1, class_11659 var2, int var3, class_2960 var4, class_630 var5, boolean var6, CallbackInfo var7) {
      w.hand((class_591)((class_1007)(Object)this).method_4038(), var4, var5);
   }

   @Inject(
      method = {"method_23205"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_630;method_41923()V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$pawPose(class_4587 var1, class_11659 var2, int var3, class_2960 var4, class_630 var5, boolean var6, CallbackInfo var7) {
      w.handPose(var5);
   }
}
