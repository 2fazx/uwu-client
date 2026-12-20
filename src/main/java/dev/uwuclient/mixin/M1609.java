package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.qs.t;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_3532;
import net.minecraft.class_572;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_572.class})
public abstract class M1609 {
   @Shadow
   @Final
   public class_630 field_3401;
   @Shadow
   @Final
   public class_630 field_27433;
   @Shadow
   @Final
   public class_630 field_3392;
   @Shadow
   @Final
   public class_630 field_3397;

   @Inject(
      method = {"method_17087(Lnet/minecraft/class_10034;)V"},
      at = {@At("TAIL")}
   )
   private void uwuclient$mountPose(class_10034 var1, CallbackInfo var2) {
      if (var1 instanceof class_10055 var3 && B0.m284(var3)) {
         float var4 = B0.m288();
         float var5 = B0.m285(var4);
         t.r var6 = B0.m293();
         boolean var7 = var6.bike();
         boolean var8 = var6.kind() == t.j.BICYCLE;
         boolean var9 = var6.kind() == t.j.QUAD;
         float var10 = var8 ? B0.m301(var4) : 0.0F;
         float var11 = var8 ? (float)Math.sin(var10) * 0.42F : 0.0F;
         float var12 = var8 ? -((float)Math.sin(var10)) * 0.42F : 0.0F;
         float var13 = var8 ? 0.28F : (var7 ? 0.22F : (var9 ? 0.26F : 0.08F));
         float var14 = var8 ? -1.05F : (var7 ? -1.1F : (var9 ? -1.05F : -1.3F));
         this.field_3392.field_3654 = class_3532.method_16439(var5, this.field_3392.field_3654, var14 + var11);
         this.field_3397.field_3654 = class_3532.method_16439(var5, this.field_3397.field_3654, var14 + var12);
         this.field_3392.field_3675 = class_3532.method_16439(var5, this.field_3392.field_3675, var13);
         this.field_3397.field_3675 = class_3532.method_16439(var5, this.field_3397.field_3675, -var13);
         this.field_3392.field_3674 = class_3532.method_16439(var5, this.field_3392.field_3674, 0.04F);
         this.field_3397.field_3674 = class_3532.method_16439(var5, this.field_3397.field_3674, -0.04F);
         if (!var1.field_53414 && var1.field_63604 <= 0.0F) {
            float var15 = var6.reach();
            float var16 = B0.m302() * (var7 ? 0.16F : 0.12F);
            this.field_3401.field_3654 = class_3532.method_16439(var5, this.field_3401.field_3654, var15 + var16);
            this.field_27433.field_3654 = class_3532.method_16439(var5, this.field_27433.field_3654, var15 - var16);
            this.field_3401.field_3675 = class_3532.method_16439(var5, this.field_3401.field_3675, var7 ? 0.1F : -0.18F);
            this.field_27433.field_3675 = class_3532.method_16439(var5, this.field_27433.field_3675, var7 ? -0.1F : 0.18F);
            this.field_3401.field_3674 = class_3532.method_16439(var5, this.field_3401.field_3674, 0.02F);
            this.field_27433.field_3674 = class_3532.method_16439(var5, this.field_27433.field_3674, -0.02F);
         }
      }
   }
}
