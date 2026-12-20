package dev.uwuclient.mixin;

import dev.uwuclient.e8.r;
import dev.uwuclient.e8.w;
import dev.uwuclient.e8.y;
import dev.uwuclient.oq.q;
import java.util.List;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_630.class})
public abstract class M1712 implements y {
   @Shadow
   @Final
   private List<class_628> field_3663;
   @Unique
   private r.p uwuclient$voxels;

   @Override
   public r.p uwuclient$voxels() {
      return this.uwuclient$voxels;
   }

   @Override
   public void uwuclient$voxels(r.p var1) {
      this.uwuclient$voxels = var1;
   }

   @Inject(
      method = {"method_22702"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void uwuclient$compile(class_4665 var1, class_4588 var2, int var3, int var4, int var5, CallbackInfo var6) {
      r.p var7 = this.uwuclient$voxels;
      if (var7 != null) {
         if (!Float.isNaN(var7.joint)) {
            q.retarget(var7.joint);
         }

         w.paint(var7, var1, var2, var3, var4, var5);
         var6.cancel();
      } else if (q.active()) {
         q.compile(this.field_3663, var1, var2, var3, var4, var5);
         var6.cancel();
      }
   }
}
