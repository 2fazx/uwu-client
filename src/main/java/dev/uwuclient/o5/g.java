package dev.uwuclient.o5;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_310;

public final class g {
   private static final float OPEN = 13.5F;
   private static final float TIGHT = 10.0F;
   private static final float WIDTH = 1.6F;
   private static final float BLOOM = 0.45F;
   private static final int CORE = -791297;
   private static final int TIP = -3954945;
   private static final int GLOW = -4944641;
   private static final int TRACK = 788529151;
   private static final int SHADE = -1979119853;
   private static long extractedFrame = -1L;
   private static float presence;
   private static float windUp;
   private static float reach;
   private static float[] devStill;

   private g() {
   }

   public static void init() {
      HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, var0 -> (var1, var2) -> {
         var0.render(var1, var2);
         extractedFrame = dev.uwuclient.er.t.get().frame();
      });
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      dev.uwuclient.er.t var1 = dev.uwuclient.er.t.get();
      float[] var2 = devStill;
      if (var2 != null) {
         if (extractedFrame == var1.frame() && visible(var0)) {
            w var12 = var1.hudCanvas();
            draw(var12, var12.width() / 2.0F, var12.height() / 2.0F, var12.height() / 720.0F, var2[0], var2[1], var2[2], var2[3], true, 0.0F);
         }
      } else {
         e var3 = y.SPEAR_LANCE;
         float var4 = var0.method_1493() ? 0.0F : Math.min(0.1F, var1.delta());
         z.o var5 = var0.field_1724 != null && z.driving() ? z.sight(var0.field_1724) : null;
         boolean var6 = var3.enabled() && var3.sight.enabled() && extractedFrame == var1.frame() && visible(var0) && var5 != null && var5.pass();
         float var7 = 1.0F - (float)Math.exp(-var4 * 12.0F);
         presence = presence + ((var6 ? 1.0F : 0.0F) - presence) * var7;
         if (!var6 && presence < 0.004F) {
            reach = 0.0F;
            windUp = 0.0F;
            presence = 0.0F;
         } else {
            if (var6) {
               float var8 = var5.windUp();
               windUp = windUp + (var8 - windUp) * (1.0F - (float)Math.exp(-var4 * (var8 < windUp ? 20.0F : 16.0F)));
               reach = reach + ((var5.reach() ? 1.0F : 0.0F) - reach) * (1.0F - (float)Math.exp(-var4 * 18.0F));
            }

            long var13 = var5 == null ? 0L : var5.stabbedAt();
            float var10 = var13 == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(System.nanoTime() - var13) / 4.5E8F);
            w var11 = var1.hudCanvas();
            draw(var11, var11.width() / 2.0F, var11.height() / 2.0F, var11.height() / 720.0F, presence, windUp, reach, var10, false, var1.time());
         }
      }
   }

   private static boolean visible(class_310 var0) {
      return var0.field_1724 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1690.field_1842
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.field_1724.method_31550()
         && var0.field_1690.method_31044().method_31034();
   }

   static void draw(w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, float var9) {
      float var10 = var6 * var6 * (3.0F - 2.0F * var6);
      float var11 = 13.5F + -3.5F * var10;
      if (!var8) {
         var11 += (1.0F - var4) * 6.0F - var7 * var7 * 1.6F;
      }

      boolean var12 = var5 >= 0.999F;
      float var13 = !var8 && var12 ? 0.5F + 0.5F * (float)Math.sin(var9 * 4.0F) : 0.0F;
      var0.push();
      var0.translate(var1, var2);
      var0.scale(var3);
      var0.pushAlpha(var4);
      var0.ring(0.0F, 0.0F, var11, 3.4F, B0.m32(-1979119853));
      var0.ring(0.0F, 0.0F, var11, 1.6F, 788529151);
      if (var5 > 0.001F) {
         int var14 = v.lerp(B0.m32(-791297), -1, Math.max(var7 * 0.6F, var10 * 0.45F));
         var0.arc(
            0.0F,
            0.0F,
            var11,
            6.1F,
            -90.0F,
            360.0F * var5,
            v.withAlpha(B0.m32(-4944641), 0.1F + 0.08F * var13 + 0.22F * var10),
            v.withAlpha(B0.m32(-4944641), 0.0F),
            true
         );
         var0.arc(0.0F, 0.0F, var11, 1.6F, -90.0F, 360.0F * var5, var12 ? var14 : B0.m32(-3954945), var14, true);
      }

      if (var10 > 0.01F) {
         var0.glowCircle(0.0F, 0.0F, var11 + 2.0F, 10.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.36F * var10));

         for (int var21 = 0; var21 < 4; var21++) {
            double var15 = Math.toRadians(45.0 + 90.0 * var21);
            float var17 = (float)Math.cos(var15);
            float var18 = (float)Math.sin(var15);
            float var19 = var11 + 5.0F;
            float var20 = var11 + 1.3F;
            var0.pushAlpha(var10);
            var0.line(var17 * var19, var18 * var19, var17 * var20, var18 * var20, 3.4F, B0.m32(-1979119853), v.fade(B0.m32(-1979119853), 0.5F));
            var0.line(var17 * var19, var18 * var19, var17 * var20, var18 * var20, 1.6F, v.withAlpha(B0.m32(-3954945), 0.9F), B0.m32(-791297));
            var0.popAlpha();
         }
      }

      if (var7 > 0.0F && !var8) {
         float var22 = 1.0F - var7;
         var0.pushAlpha(var7 * 0.6F);
         var0.ring(0.0F, 0.0F, var11 + var22 * (2.0F - var22) * 11.0F, 1.1F, B0.m32(-791297));
         var0.popAlpha();
      }

      var0.popAlpha();
      var0.pop();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      if (!var1[0].equals("freeze")) {
         devStill = null;
      } else {
         float[] var2 = new float[]{1.0F, 1.0F, 1.0F, 0.0F};

         for (int var3 = 1; var3 < var1.length && var3 <= var2.length; var3++) {
            var2[var3 - 1] = Float.parseFloat(var1[var3]);
         }

         devStill = var2;
      }
   }
}
