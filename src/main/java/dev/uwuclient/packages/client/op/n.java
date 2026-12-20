package dev.uwuclient.packages.client.op;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.op.j;
import dev.uwuclient.packages.client.e7.x;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_310;

public final class n {
   private static final float OPEN = 15.5F;
   private static final float CLOSED = 11.0F;
   private static final float ARM = 4.2F;
   private static final float WIDTH = 1.5F;
   private static final float TWIST = 10.0F;
   private static final float BLOOM = 0.34F;
   private static final int CORE = -791297;
   private static final int TIP = -3954945;
   private static final int GLOW = -4944641;
   private static final int SHADE = -1710684397;
   private static final int HELD = -6646859;
   private static long extractedFrame = -1L;
   private static float presence;
   private static float progress;
   private static float held;
   private static float[] devStill;

   private n() {
   }

   public static void init() {
      HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, var0 -> (var1, var2) -> {
         var0.render(var1, var2);
         extractedFrame = t.get().frame();
      });
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      j var1 = y.TRIGGERBOT;
      t var2 = t.get();
      float[] var3 = devStill;
      if (var3 != null) {
         if (extractedFrame == var2.frame() && visible(var0)) {
            w var11 = var2.hudCanvas();
            draw(var11, var11.width() / 2.0F, var11.height() / 2.0F, var11.height() / 720.0F, var3[0], var3[1], var3[2], var3[3]);
         }
      } else {
         float var4 = var0.method_1493() ? 0.0F : Math.min(0.1F, var2.delta());
         boolean var5 = var1.enabled() && var1.cue.enabled() && extractedFrame == var2.frame() && visible(var0) && k.locked() != null;
         float var6 = 1.0F - (float)Math.exp(-var4 * 14.0F);
         presence = presence + ((var5 ? 1.0F : 0.0F) - presence) * var6;
         if (!var5 && presence < 0.004F) {
            held = 0.0F;
            progress = 0.0F;
            presence = 0.0F;
         } else {
            if (var5) {
               float var7 = k.progress();
               progress = progress + (var7 - progress) * (1.0F - (float)Math.exp(-var4 * (var7 < progress ? 22.0F : 12.0F)));
               held = held + ((k.shieldHeld() ? 1.0F : 0.0F) - held) * var6;
            }

            long var12 = k.firedAt();
            float var9 = var12 == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(System.nanoTime() - var12) / 3.4E8F);
            w var10 = var2.hudCanvas();
            draw(var10, var10.width() / 2.0F, var10.height() / 2.0F, var10.height() / 720.0F, presence, progress, held, var9);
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

   static void draw(w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var5 * var5 * (3.0F - 2.0F * var5);
      float var9 = 15.5F + -4.5F * var8 + var6 * 3.0F;
      float var10 = 10.0F * (1.0F - var8) * (1.0F - var6);
      var9 += (1.0F - var4) * 7.0F - var7 * var7 * 1.8F;
      int var11 = v.lerp(v.lerp(x.tint(-791297), -1, var7 * 0.6F), x.tint(-6646859), var6 * 0.75F);
      int var12 = v.lerp(x.tint(-3954945), x.tint(-6646859), var6 * 0.75F);
      var0.push();
      var0.translate(var1, var2);
      var0.scale(var3);
      var0.pushAlpha(var4 * (1.0F - 0.3F * var6));

      for (int var13 = 0; var13 < 4; var13++) {
         var0.push();
         var0.rotate((float)Math.toRadians(var10 + var13 * 90.0F));
         arms(var0, var9, 5.5F, v.withAlpha(x.tint(-4944641), 0.16F), v.withAlpha(x.tint(-4944641), 0.0F));
         arms(var0, var9, 3.3F, x.tint(-1710684397), v.fade(x.tint(-1710684397), 0.6F));
         arms(var0, var9, 1.5F, var11, var12);
         var0.pop();
      }

      if (var7 > 0.0F) {
         float var17 = 1.0F - var7;
         float var14 = var9 + var17 * (2.0F - var17) * 9.0F;
         var0.pushAlpha(var7 * 0.55F);

         for (int var15 = 0; var15 < 4; var15++) {
            var0.push();
            var0.rotate((float)Math.toRadians(var15 * 90.0F));
            arms(var0, var14, 1.1F, var11, v.fade(var12, 0.4F));
            var0.pop();
         }

         var0.popAlpha();
      }

      var0.popAlpha();
      var0.pop();
   }

   private static void arms(w var0, float var1, float var2, int var3, int var4) {
      var0.line(var1, var1, var1 - 4.2F, var1, var2, var3, var4);
      var0.line(var1, var1, var1, var1 - 4.2F, var2, var3, var4);
   }

   static void dev(String var0) {
      String[] var1 = var0.split(";");
      if (!var1[0].equals("freeze")) {
         devStill = null;
      } else {
         float[] var2 = new float[]{1.0F, 1.0F, 0.0F, 0.0F};

         for (int var3 = 1; var3 < var1.length && var3 <= var2.length; var3++) {
            var2[var3 - 1] = Float.parseFloat(var1[var3]);
         }

         devStill = var2;
      }
   }

}
