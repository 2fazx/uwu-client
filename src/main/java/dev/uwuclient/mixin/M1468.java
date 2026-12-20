package dev.uwuclient.mixin;

import dev.uwuclient.oz.w;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4184.class})
public abstract class M1468 {
   @Unique
   private static final float[] uwuclient$emoteRotation = new float[2];
   @Unique
   private static final double[] uwuclient$emotePosition = new double[3];

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(
      method = {"method_19321"},
      at = {@At("TAIL")}
   )
   private void uwuclient$emoteCamera(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      class_310 var7 = class_310.method_1551();
      if (var3
         && var2 == var7.field_1724
         && (Object)this == var7.field_1773.method_19418()
         && w.place(var1, var2, var5, uwuclient$emoteRotation, uwuclient$emotePosition)) {
         this.method_19325(uwuclient$emoteRotation[0], uwuclient$emoteRotation[1]);
         this.method_19327(uwuclient$emotePosition[0], uwuclient$emotePosition[1], uwuclient$emotePosition[2]);
      }
   }
}
