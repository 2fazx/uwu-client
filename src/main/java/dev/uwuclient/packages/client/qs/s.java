package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.q;
import dev.uwuclient.qs.t;

final class s {
   private static float head;

   private s() {
   }

   static void apply(o.p var0, q var1, t.r var2, float var3, float var4, float var5, float var6) {
      boolean var7 = var1.lights.enabled() && xk.mounted();
      boolean var8 = var2.kind() == t.j.BICYCLE;
      float var9 = var7 ? xk.startup(var6) : 0.0F;
      float var10 = 1.0F - Math.clamp(Math.max(var3 * var4, var5 * 0.8F) * 1.6F - 0.25F, 0.0F, 1.0F);
      head = head + ((var7 && var10 > 0.35F ? 1 : 0) - head) * 0.08F;
      var0.drl = var8 ? 0.0F : var9;
      var0.head = var8 ? 0.0F : head * var9;
      var0.tail = var8 ? 0.0F : var9 * Math.max(0.55F, head);
      var0.brake = var8 ? 0.0F : (var7 ? xk.brake(var6) * var9 : 0.0F);
      float var11 = xk.steering(var6);
      boolean var12 = (xk.indicatorClock() + var6 * 0.05F) % 0.8F < 0.42F;
      var0.indicatorL = var7 && var11 > 0.22F && var12 ? 1.0F : 0.0F;
      var0.indicatorR = var7 && var11 < -0.22F && var12 ? 1.0F : 0.0F;
      var0.reverse = var7 && xk.dashboardGear() == -1 ? 1.0F : 0.0F;
      var0.interior = var7 ? var10 : 0.0F;
      if (dev.uwuclient.eb.y.MOUNTS == null) {
         var0.drl = 0.0F;
      }
   }

   static float headlights() {
      return head;
   }

}
