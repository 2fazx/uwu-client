package dev.uwuclient.mixin;

import dev.uwuclient.oq.g;
import dev.uwuclient.oq.q;
import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_630.class_628;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_630.class})
public abstract class M1421 implements g {
   @Shadow
   @Final
   private List<class_628> field_3663;
   @Unique
   private float uwuclient$bend;
   @Unique
   private float uwuclient$bendDirection;

   @Override
   public float uwuclient$bend() {
      return this.uwuclient$bend;
   }

   @Override
   public float uwuclient$bendDirection() {
      return this.uwuclient$bendDirection;
   }

   @Override
   public void uwuclient$bend(float var1, float var2) {
      this.uwuclient$bend = var1;
      this.uwuclient$bendDirection = var2;
   }

   @Inject(
      method = {"method_41923"},
      at = {@At("TAIL")}
   )
   private void uwuclient$straighten(CallbackInfo var1) {
      this.uwuclient$bend = 0.0F;
   }

   @Inject(
      method = {"method_22699(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"},
      at = {@At("HEAD")}
   )
   private void uwuclient$bendBegin(class_4587 var1, class_4588 var2, int var3, int var4, int var5, CallbackInfo var6) {
      if (this.uwuclient$bend != 0.0F) {
         q.begin(this, this.field_3663, this.uwuclient$bend, this.uwuclient$bendDirection);
      }
   }

   @Inject(
      method = {"method_22699(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"},
      at = {@At("RETURN")}
   )
   private void uwuclient$bendEnd(class_4587 var1, class_4588 var2, int var3, int var4, int var5, CallbackInfo var6) {
      if (this.uwuclient$bend != 0.0F) {
         q.end(this);
      }
   }
}
