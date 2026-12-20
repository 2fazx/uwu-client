package dev.uwuclient.mixin;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_743.class})
public abstract class M1610 extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void uwuclient$mountThrottle(CallbackInfo var1) {
      if (B0.m303()) {
         if (!B0.m304(class_310.method_1551())) {
            this.field_55868 = class_241.field_1340;
         } else if (B0.m305()) {
            this.field_55868 = new class_241(0.0F, 1.0F);
            this.field_54155 = new class_10185(false, false, false, false, false, false, false);
         } else {
            float var2 = B0.m306();
            if (!Float.isFinite(var2)) {
               var2 = 0.0F;
            }

            var2 = Math.clamp(var2, 0.0F, 1.0F);
            float var3 = (this.field_54155.comp_3159() ? 1 : 0) - (this.field_54155.comp_3160() ? 1 : 0);
            this.field_55868 = new class_241(0.0F, var3 * var2);
            class_10185 var4 = this.field_54155;
            this.field_54155 = new class_10185(
               var4.comp_3159(), var4.comp_3160(), false, false, var4.comp_3163() || B0.m307(), var4.comp_3164(), var4.comp_3165() || var3 > 0.0F
            );
         }
      }
   }
}
