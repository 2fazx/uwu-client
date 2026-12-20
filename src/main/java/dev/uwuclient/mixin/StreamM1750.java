package dev.uwuclient.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.uwuclient.stream.S2349;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2673;
import net.minecraft.class_2675;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_634.class})
public abstract class StreamM1750 {
   @WrapMethod(
      method = {"method_11077"}
   )
   private void uwuclient$streamParticles(class_2675 var1, Operation<Void> var2) {
      boolean var3 = class_310.method_1551().method_18854();
      S2349.enterVanilla(var3);

      try {
         var2.call(new Object[]{var1});
      } finally {
         S2349.exitVanilla(var3);
      }
   }

   @WrapMethod(
      method = {"method_11124"}
   )
   private void uwuclient$streamExplosion(class_2664 var1, Operation<Void> var2) {
      boolean var3 = class_310.method_1551().method_18854();
      S2349.enterVanilla(var3);

      try {
         var2.call(new Object[]{var1});
      } finally {
         S2349.exitVanilla(var3);
      }
   }

   @WrapMethod(
      method = {"method_11098"}
   )
   private void uwuclient$streamLevelEvent(class_2673 var1, Operation<Void> var2) {
      boolean var3 = class_310.method_1551().method_18854();
      S2349.enterVanilla(var3);

      try {
         var2.call(new Object[]{var1});
      } finally {
         S2349.exitVanilla(var3);
      }
   }

   @WrapMethod(
      method = {"method_11148"}
   )
   private void uwuclient$streamEntityEvent(class_2663 var1, Operation<Void> var2) {
      boolean var3 = class_310.method_1551().method_18854();
      S2349.enterVanilla(var3);

      try {
         var2.call(new Object[]{var1});
      } finally {
         S2349.exitVanilla(var3);
      }
   }
}
