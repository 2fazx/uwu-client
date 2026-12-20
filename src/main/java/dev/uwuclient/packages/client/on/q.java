package dev.uwuclient.packages.client.on;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.w;
import dev.uwuclient.on.z;
import dev.uwuclient.oz.k;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_11631;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_4061;
import net.minecraft.class_638;

public final class q {
   private static long extractedFrame = -1L;
   private static long hitAt;
   private static class_638 level;
   private static float time;
   private static float movement;
   private static float target;
   private static float visibility = 1.0F;

   private q() {
   }

   public static void init() {
      HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, var0 -> (var1, var2) -> {
         class_310 var3 = class_310.method_1551();
         z var4 = y.CUSTOM_CROSSHAIR;
         if (var4.enabled() && var3.field_1724 != null && !var3.field_1724.method_7325() && !var3.field_61504.method_72772(class_11631.field_61583)) {
            if (visible(var3, var4)) {
               extractedFrame = t.get().frame();
            }
         } else {
            var0.render(var1, var2);
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (level != var0.field_1687) {
            reset();
            level = var0.field_1687;
         }
      });
   }

   private static boolean visible(class_310 var0, z var1) {
      return var0.field_1687 != null
         && var0.field_1724 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1690.field_1842
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.field_1724.method_31550()
         && !k.open()
         && (
            y.FREECAM.detached()
               ? y.FREECAM.showsCrosshair()
               : (y.FREELOOK.active() ? y.FREELOOK.inHead() : var0.field_1690.method_31044().method_31034() || var1.thirdPerson.enabled())
         );
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      z var1 = y.CUSTOM_CROSSHAIR;
      t var2 = t.get();
      if (var1.enabled() && extractedFrame == var2.frame() && visible(var0, var1)) {
         float var3 = var0.method_1493() ? 0.0F : var2.delta();
         time = time + dev.uwuclient.ex.t.HOVER.dt(var3) * var1.speed.floatValue();
         float var4 = 1.0F - (float)Math.exp(-var3 * 16.0F);
         float var5 = (float)Math.min(1.0, var0.field_1724.method_18798().method_37267() / 0.22);
         movement = movement + (var5 - movement) * var4;
         boolean var6 = var0.field_1765 instanceof class_3966 var8
            && var8.method_17782() instanceof class_1309 var7
            && var7.method_5805()
            && !var7.method_5756(var0.field_1724);
         target = target + ((var6 ? 1 : 0) - target) * var4;
         float var13 = var1.hideUsing.enabled() && var0.field_1724.method_6115() ? 0.0F : 1.0F;
         visibility = visibility + (var13 - visibility) * var4;
         float var14 = var0.method_61966().method_60637(true);
         float var16 = (float)Math.sin(var0.field_1724.method_6055(var14) * Math.PI);
         float var10 = hitAt == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(System.nanoTime() - hitAt) / 3.2E8F);
         boolean var11 = !var1.cooldown.is("Off") && (!var1.cooldown.is("Auto") || var0.field_1690.method_42565().method_41753() == class_4061.field_18152);
         w var12 = var2.hudCanvas();
         var12.pushAlpha(visibility);
         u.draw(
            var12,
            var1,
            var1.style.get(),
            var12.width() / 2.0F,
            var12.height() / 2.0F,
            var12.height() / 720.0F,
            time,
            movement,
            var16,
            target,
            var10,
            var0.field_1724.method_7261(var14),
            var11
         );
         var12.popAlpha();
      }
   }

   public static void onDamage(class_1297 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      z var3 = y.CUSTOM_CROSSHAIR;
      if (var3.enabled()
         && visible(var2, var3)
         && var2.field_1724 != null
         && var1 == var2.field_1724.method_5628()
         && var0 instanceof class_1309
         && var0 != var2.field_1724
         && !var0.method_5756(var2.field_1724)) {
         hitAt = System.nanoTime();
         var3.playHitSound();
      }
   }

   public static void reset() {
      extractedFrame = -1L;
      hitAt = 0L;
      target = 0.0F;
      movement = 0.0F;
      time = 0.0F;
      visibility = 1.0F;
   }

}
