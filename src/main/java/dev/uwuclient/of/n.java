package dev.uwuclient.of;

import dev.uwuclient.eb.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_11901;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public final class n {
   private static final float CRYSTAL_SIDE = 0.55F;
   private static final float ANCHOR_SIDE = 0.75F;
   private static final float CRYSTAL_FOOT = 0.25F;
   private static final float GAP = 6.0F;
   private static final float MARGIN = 8.0F;
   private static final float SIZE = 1.2F;
   private static final a pill = new a();
   private static final z presence = new z(0.0F, 240.0F, 29.0F);
   private static final float[] screen = new float[2];
   private static final float[] side = new float[2];
   private static double x;
   private static double y;
   private static double z;
   private static float sideDistance = 0.55F;
   private static boolean placed;
   private static long lastNanos;

   private n() {
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      b var1 = dev.uwuclient.eb.y.CRYSTAL_ASSIST;
      if (!var1.preview.enabled()) {
         presence.snap(0.0F);
         placed = false;
         lastNanos = 0L;
      } else {
         long var2 = System.nanoTime();
         float var4 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - lastNanos) / 1.0E9F);
         lastNanos = var2;
         v.j var5 = var1.enabled() && var1.preview.enabled() && var0.field_1687 != null ? v.blast() : null;
         if (var5 != null) {
            follow(var5, var4);
         }

         float var6 = presence.target(var5 != null ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
         if (var6 <= 0.004F) {
            placed = false;
         } else {
            pill.update(dev.uwuclient.ex.t.HOVER.dt(var4));
            if (!var0.field_1690.field_1842 && var0.field_1687 != null) {
               dev.uwuclient.er.w var7 = dev.uwuclient.er.t.get().worldCanvas();
               dev.uwuclient.er.t var8 = dev.uwuclient.er.t.get();
               var8.beginWorld();
               B0.m61(x, z, side);
               if (B0.m62(x - side[0] * sideDistance, y, z - side[1] * sideDistance, var7.width(), var7.height(), screen)) {
                  float var9 = B0.m69() / 1.428148F * 4.5F / Math.max(0.5F, B0.m70(x, y, z));
                  float var10 = 1.2F * class_3532.method_15363((float)Math.sqrt(var9), 0.92F, 1.05F);
                  float var11 = pill.width() * var10;
                  float var12 = class_3532.method_15363(screen[0] - 6.0F, 8.0F + var11, var7.width() - 8.0F);
                  float var13 = class_3532.method_15363(screen[1], 8.0F + 18.0F * var10 / 2.0F, var7.height() - 8.0F - 18.0F * var10 / 2.0F);
                  var7.push();
                  var7.translate(var12 + (1.0F - var6) * 8.0F, var13);
                  var7.scale(var10 * (0.94F + 0.06F * var6));
                  var7.pushAlpha(var6);
                  pill.draw(var7);
                  var7.popAlpha();
                  var7.pop();
               }

               var8.flushWorld();
            }
         }
      }
   }

   private static void follow(v.j var0, float var1) {
      boolean var2 = var0.kind == v.e.ANCHOR || var0.kind == v.e.ANCHOR_SPOT;
      double var3 = var0.center.field_1352;
      double var5 = var0.center.field_1351 + (var2 ? 0.0 : 0.25);
      double var7 = var0.center.field_1350;
      float var9 = var2 ? 0.75F : 0.55F;
      boolean var10 = !placed || presence.value() < 0.05F;
      if (var10) {
         x = var3;
         y = var5;
         z = var7;
         sideDistance = var9;
         placed = true;
      } else {
         double var11 = 1.0 - Math.exp(-var1 * 18.0);
         x = x + (var3 - x) * var11;
         y = y + (var5 - y) * var11;
         z = z + (var7 - z) * var11;
         sideDistance = sideDistance + (float)((var9 - sideDistance) * var11);
      }

      boolean var15 = var0.target != null && var0.damage > 0.0F;
      boolean var12 = !var0.selfSafe;
      pill.show(
         var2,
         var15,
         var15 && var0.target instanceof class_11901 var13 ? var13.method_52814().comp_1626().comp_3627() : null,
         var0.damage / 2.0F,
         var0.lethal(),
         var15 && var0.totem(),
         var0.self / 2.0F,
         var12 || var0.self > 0.0F && var0.self >= var0.life,
         var12
      );
      if (var10) {
         pill.snap();
      }
   }
}
