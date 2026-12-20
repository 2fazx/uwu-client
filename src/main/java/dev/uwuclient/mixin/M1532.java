package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.uwuclient.f.k;
import dev.uwuclient.f.w;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public abstract class M1532 {
   private static final String RENDER_ARM_WITH_ITEM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V";
   private static final String SWING_ARM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V";
   private static final String RENDER_PLAYER_ARM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderPlayerArm(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IFFLnet/minecraft/world/entity/HumanoidArm;)V";
   private static final String ROTATION_DEGREES = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;";
   private static final String ITEM_SWAP_SCALE = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F";
   private static final String INSTANT_REPLACE = "Lnet/minecraft/client/renderer/ItemInHandRenderer;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z";
   @Shadow
   @Final
   private class_898 field_4046;

   @Inject(
      method = {"method_22976"},
      at = {@At("HEAD")}
   )
   private void uwuclient$handsBegin(float var1, class_4587 var2, class_11659 var3, class_746 var4, int var5, CallbackInfo var6) {
      B0.m247(var2, var1, var4);
      k.beginHands(var5, w.measuring());
   }

   @ModifyArg(
      method = {"method_22976"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7833;rotationDegrees(F)Lorg/joml/Quaternionf;",
         ordinal = 0
      )
   )
   private float uwuclient$swayPitch(float var1) {
      return B0.m248(var1);
   }

   @ModifyArg(
      method = {"method_22976"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7833;rotationDegrees(F)Lorg/joml/Quaternionf;",
         ordinal = 1
      )
   )
   private float uwuclient$swayYaw(float var1) {
      return B0.m249(var1);
   }

   @WrapOperation(
      method = {"method_22976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )}
   )
   private void uwuclient$hand(
      class_759 var1,
      class_742 var2,
      float var3,
      float var4,
      class_1268 var5,
      float var6,
      class_1799 var7,
      float var8,
      class_4587 var9,
      class_11659 var10,
      int var11,
      Operation<Void> var12
   ) {
      class_1799 var13 = var7;
      float var14 = var8;
      class_1799 var15 = B0.m250(var5);
      if (var15 != null) {
         var13 = var15;
         var14 = 0.0F;
      }

      if (var5 == class_1268.field_5808 && w.measuring()) {
         var14 = B0.m251(var13);
      }

      if (var5 == class_1268.field_5808) {
         B0.m252(var14);
      }

      if (!var13.method_7960() || B0.m253()) {
         var14 = B0.m254(var5, var14);
         class_1306 var16 = var5 == class_1268.field_5808 ? var2.method_6068() : var2.method_6068().method_5928();
         int var17 = var16 == class_1306.field_6183 ? 1 : -1;
         var9.method_22903();
         B0.m255(var9, var5, var17);
         class_11659 var18 = k.collector(var5, var10);

         try {
            if (!B0.m256(var2, var5, var13, var6, var14, var3, var9, var18, var11, this.field_4046)) {
               var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var13, var14, var9, var18, var11});
            }
         } finally {
            k.endHand();
            var9.method_22909();
         }
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65816(FLnet/minecraft/class_4587;ILnet/minecraft/class_1306;)V"
      )}
   )
   private void uwuclient$swing(
      class_759 var1, float var2, class_4587 var3, int var4, class_1306 var5, Operation<Void> var6, @Local(argsOnly = true) class_1268 var7
   ) {
      if (!B0.m257(var3, var7, var4)) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"
      )}
   )
   private void uwuclient$arm(
      class_759 var1,
      class_4587 var2,
      class_11659 var3,
      int var4,
      float var5,
      float var6,
      class_1306 var7,
      Operation<Void> var8,
      @Local(argsOnly = true) class_1268 var9
   ) {
      class_746 var10 = class_310.method_1551().field_1724;
      if (B0.m212() && var10 != null) {
         boolean var11 = var7 == class_1306.field_6183;
         B0.m213(var2, var9, var11 ? 1 : -1, var5);
         class_1007 var12 = this.field_4046.method_74405(var10);
         class_2960 var13 = var10.method_52814().comp_1626().comp_3627();
         if (var11) {
            var12.method_4220(var2, var3, var4, var13, var10.method_74091(class_1664.field_7570));
         } else {
            var12.method_4221(var2, var3, var4, var13, var10.method_74091(class_1664.field_7568));
         }
      } else {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @WrapOperation(
      method = {"method_3220"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_75194(F)F"
      )}
   )
   private float uwuclient$cooldownDip(class_746 var1, float var2, Operation<Float> var3) {
      return B0.m258() ? (Float)var3.call(new Object[]{var1, var2}) : 1.0F;
   }

   @WrapOperation(
      method = {"method_3220"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65910(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z"
      )}
   )
   private boolean uwuclient$instantSwitch(class_759 var1, class_1799 var2, class_1799 var3, Operation<Boolean> var4) {
      return B0.m259() || (Boolean)var4.call(new Object[]{var1, var2, var3});
   }
}
