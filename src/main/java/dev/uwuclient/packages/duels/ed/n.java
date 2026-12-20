package dev.uwuclient.packages.duels.ed;

import dev.uwuclient.mixin.M1541;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_746;

public final class n {
   private final o world = new o();
   private final e.h shot = new e.h();
   private final p path = new p();

   public n(class_746 var1, class_1309 var2) {
      this.world.reset(var1.method_73183(), var2);
      this.shot.target = var2;
      this.shot.attackerX = var1.method_23317();
      this.shot.attackerZ = var1.method_23321();
      class_243 var3 = c.serverPosition(var2);
      this.shot.x = var3.field_1352;
      this.shot.y = var3.field_1351;
      this.shot.z = var3.field_1350;
      double var4 = var2.method_23317() - var2.field_6014;
      double var6 = var2.method_23321() - var2.field_5969;
      if (var4 * var4 + var6 * var6 <= 1.0) {
         this.shot.vx = var4;
         this.shot.vz = var6;
      }

      this.shot.onGround = true;
      boolean var8 = var1.method_7261(0.5F) > 0.9F && var1.method_5624() && ((M1541)var1).uwuclient$wasSprinting();
      this.shot.extra = c.knockbackLevel(var1.method_6047()) * 0.5 + (var8 ? 0.5 : 0.0);
      this.shot.resistance = c.resistance(var2);
      c.describe(var2, this.shot.body);
   }

   public boolean steerable() {
      return this.shot.steerable();
   }

   public class_238 after(float var1, int var2, boolean var3) {
      e.fly(this.world, this.shot, var1, var3, 0, this.path);
      if (this.path.unknown && this.path.count <= var2 + 1) {
         return null;
      } else {
         int var4 = Math.min(var2, this.path.count - 1);
         class_1309 var5 = this.shot.target;
         return var5.method_5829()
            .method_989(this.path.xs[var4] - var5.method_23317(), this.path.ys[var4] - var5.method_23318(), this.path.zs[var4] - var5.method_23321());
      }
   }

}
