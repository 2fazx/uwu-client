package dev.uwuclient.mixin;

import dev.uwuclient.ey.f;
import dev.uwuclient.o1.a;
import net.minecraft.class_1920;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_853;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_853.class})
public abstract class M1645 implements class_1920 {
   @Shadow
   @Final
   private int field_60943;
   @Shadow
   @Final
   private int field_60944;
   @Shadow
   @Final
   private int field_60945;
   @Unique
   private a.b uwuclient$hiddenLight;
   @Unique
   private f.k uwuclient$clearedLight;

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void uwuclient$placeLight(CallbackInfo var1) {
      this.uwuclient$hiddenLight = a.lightIn(this.field_60943, this.field_60944, this.field_60945);
      this.uwuclient$clearedLight = f.lightIn(this.field_60943, this.field_60944, this.field_60945);
   }

   public int method_8314(class_1944 var1, class_2338 var2) {
      a.b var3 = this.uwuclient$hiddenLight;
      if (var3 != null) {
         int var4 = var3.at(var1, var2);
         if (var4 >= 0) {
            return var4;
         }
      }

      f.k var6 = this.uwuclient$clearedLight;
      if (var6 != null) {
         int var5 = var6.at(var1, var2);
         if (var5 >= 0) {
            return var5;
         }
      }

      return this.method_22336().method_15562(var1).method_15543(var2);
   }
}
