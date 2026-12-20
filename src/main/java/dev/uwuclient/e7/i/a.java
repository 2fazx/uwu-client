package dev.uwuclient.e7.i;

import dev.uwuclient.e7.m.p;
import dev.uwuclient.eb.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Set;
import net.minecraft.class_310;
import net.minecraft.class_315;

final class a {
   private static final float REST = 2.0F;
   private static final float CUE = 0.4F;
   private static final float NEXT = 0.5F;
   private static final float GRACE = 0.3F;
   private static Set<v> visuals;
   private static v seen;
   private static final float[] seenRect = new float[4];
   private static v hovering;
   private static float held;
   private static float away;
   private static v shown;
   private static final float[] shownRect = new float[4];
   private static v lent;
   private static final z clear = new z(0.0F, 150.0F, 24.0F);
   private static final z swap = z.smooth(0.0F);
   private static final p toggle = new p(false);
   private static Boolean hudWas;

   private a() {
   }

   private static Set<v> visuals() {
      if (visuals == null) {
         visuals = Set.of(
            dev.uwuclient.eb.y.SKY,
            dev.uwuclient.eb.y.TIME,
            dev.uwuclient.eb.y.HAZE,
            dev.uwuclient.eb.y.MIST,
            dev.uwuclient.eb.y.AMBIENCE,
            dev.uwuclient.eb.y.WEATHER,
            dev.uwuclient.eb.y.CHROMA,
            dev.uwuclient.eb.y.CYBERSPACE,
            dev.uwuclient.eb.y.BOKEH,
            dev.uwuclient.eb.y.CUTE_WORLD
         );
      }

      return visuals;
   }

   static void hovered(v var0, float var1, float var2, float var3, float var4) {
      seen = var0;
      seenRect[0] = var1;
      seenRect[1] = var2;
      seenRect[2] = var3;
      seenRect[3] = var4;
   }

   static float update(float var0) {
      boolean var1 = dev.uwuclient.eb.y.INTERFACE.hoverSee.enabled() && class_310.method_1551().field_1687 != null;
      v var2 = var1 ? seen : null;
      seen = null;
      if (var2 != null && !visuals().contains(var2)) {
         var2 = null;
      }

      if (var2 != hovering) {
         hovering = var2;
         held = 0.0F;
      } else if (var2 != null) {
         held += var0;
      }

      away = var2 == null ? away + var0 : 0.0F;
      if (var2 != null && var2 != shown && held >= (shown == null ? 2.0F : 0.5F)) {
         show(var2);
         System.arraycopy(seenRect, 0, shownRect, 0, 4);
      } else if (var2 != null && var2 == shown) {
         System.arraycopy(seenRect, 0, shownRect, 0, 4);
      }

      if (var2 == null && shown != null && away > 0.3F) {
         release();
         shown = null;
      }

      swap.update(t.HOVER.dt(var0));
      float var3 = clear.target(shown != null ? 1.0F : 0.0F).update(t.MENU.dt(var0));
      hud(var3 > 0.02F);
      return var3;
   }

   private static void show(v var0) {
      release();
      shown = var0;
      toggle.snap(var0.switchedOn());
      if (!var0.switchedOn()) {
         var0.setPreviewing(true);
         lent = var0;
      }

      swap.snap(0.0F).target(1.0F);
   }

   private static void hud(boolean var0) {
      class_315 var1 = class_310.method_1551().field_1690;
      if (var0 && hudWas == null) {
         hudWas = var1.field_1842;
         var1.field_1842 = true;
      } else if (!var0 && hudWas != null) {
         var1.field_1842 = hudWas;
         hudWas = null;
      }
   }

   static void release() {
      if (lent != null) {
         lent.setPreviewing(false);
         lent = null;
      }
   }

   static void closed() {
      hud(false);
      release();
      shown = null;
      hovering = null;
      clear.snap(0.0F);
   }

   static void render(dev.uwuclient.e7.e.s var0, float var1) {
      waiting(var0, var1);
      float var2 = clear.value() * var1;
      v var3 = shown;
      if (!(var2 < 0.003F) && var3 != null) {
         dev.uwuclient.er.w var4 = var0.canvas;
         float var5 = shownRect[0];
         float var6 = shownRect[1];
         float var7 = shownRect[2];
         float var8 = shownRect[3];
         int var9 = B0.m49();
         float var10 = swap.value();
         var4.pushAlpha(var2);
         var4.push();
         var4.scaleAround(0.97F + 0.03F * var10, var5 + var7 / 2.0F, var6 + var8 / 2.0F);
         var4.shadow(var5, var6 + 6.0F, var7, var8, 18.0F, 26.0F, 1426063360);
         var4.glass(var5, var6, var7, var8, 18.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var4.roundRectOutline(var5, var6, var7, var8, 18.0F, 1.2F, dev.uwuclient.er.v.withAlpha(var9, 0.6F));
         float var11 = 40.0F;
         var4.roundRectGradient(
            var5 + 18.0F, var6 + 18.0F, var11, var11, 12.0F, 135.0F, dev.uwuclient.er.v.lerp(var9, -1, 0.12F), dev.uwuclient.er.v.lerp(var9, -16053995, 0.5F)
         );
         var4.icon(var3.icon(), var5 + 18.0F + var11 / 2.0F, var6 + 18.0F + var11 / 2.0F, 19.0F, -1);
         if (var3.toggleable()) {
            toggle.render(var0, var5 + var7 - 18.0F - 40.0F, var6 + 22.0F, 40.0F, 22.0F, var3.switchedOn(), true, false);
            if (!var3.settings().isEmpty()) {
               float var12 = var5 + var7 - 18.0F - 40.0F - 10.0F - 28.0F;
               float var13 = var6 + 19.0F;
               var4.circle(var12 + 14.0F, var13 + 14.0F, 14.0F, dev.uwuclient.er.v.withAlpha(-1, 0.07F));
               var4.icon("sliders-horizontal", var12 + 14.0F, var13 + 14.0F, 14.0F, dev.uwuclient.e7.w.TEXT_2);
            }
         }

         float var20 = var4.text(dev.uwuclient.er.o.y.SEMIBOLD, var3.name(), var5 + 18.0F, var6 + 66.0F, 14.5F, dev.uwuclient.e7.w.TEXT);
         float var21 = 0.5F + 0.5F * (float)Math.sin(var0.time * 4.0F);
         float var14 = var5 + 18.0F + var20 + 11.0F;
         float var15 = var6 + 66.0F + 8.5F;
         var4.glowCircle(var14, var15, 4.0F, 10.0F, dev.uwuclient.er.v.withAlpha(var9, 0.35F + 0.25F * var21));
         var4.circle(var14, var15, 3.5F, var9);
         String var16 = var3.switchedOn() ? "On  ·  this is your world" : "Showing in your world  ·  click to keep";
         var4.text(dev.uwuclient.er.o.y.REGULAR, var16, var5 + 18.0F, var6 + 86.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
         var4.pop();
         var4.popAlpha();
         String var17 = "Hover to see";
         float var18 = 30.0F + var4.textWidth(dev.uwuclient.er.o.y.MEDIUM, var17, 10.5F) + 13.0F;
         float var19 = var5 + var7 / 2.0F - var18 / 2.0F;
         var4.pushAlpha(var2 * 0.9F);
         var4.roundRect(var19, var6 - 34.0F, var18, 24.0F, 12.0F, dev.uwuclient.er.v.withAlpha(-15725538, 0.8F));
         var4.icon("eye", var19 + 12.0F + 5.5F, var6 - 22.0F, 11.0F, dev.uwuclient.e7.w.TEXT_2);
         var4.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var17,
            var19 + 12.0F + 11.0F + 7.0F,
            var6 - 22.0F,
            10.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var4.popAlpha();
      }
   }

   private static void waiting(dev.uwuclient.e7.e.s var0, float var1) {
      v var2 = hovering;
      if (var2 != null && shown == null && seen == var2 && !(held < 0.4F)) {
         float var3 = Math.min(1.0F, (held - 0.4F) / 1.6F);
         float var4 = Math.min(1.0F, (held - 0.4F) / 0.25F);
         var4 = var4 * var4 * (3.0F - 2.0F * var4);
         float var5 = seenRect[0];
         float var6 = seenRect[1];
         float var7 = seenRect[2];
         float var8 = seenRect[3];
         float var9 = 2.5F;
         float var10 = var5 + 18.0F;
         float var11 = var7 - 36.0F;
         float var12 = var6 + var8 - 2.5F - 6.0F - var9;
         int var13 = B0.m49();
         dev.uwuclient.er.w var14 = var0.canvas;
         var14.pushAlpha(var1 * var4);
         var14.roundRect(var10, var12, var11, var9, var9 / 2.0F, dev.uwuclient.er.v.withAlpha(-1, 0.07F));
         var14.roundRectGradient(var10, var12, Math.max(var9, var11 * var3), var9, var9 / 2.0F, 0.0F, dev.uwuclient.er.v.withAlpha(var13, 0.5F), var13);
         var14.popAlpha();
      }
   }
}
