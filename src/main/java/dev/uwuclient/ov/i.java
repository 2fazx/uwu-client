package dev.uwuclient.ov;

import dev.uwuclient.qo;
import dev.uwuclient.er.t;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterRender;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_442;

public final class i {
   private static final z SHOWN = z.smooth(0.0F);
   private static final z HOVER = z.smooth(0.0F);
   private static final float H = 17.0F;
   private static float x;
   private static float y;
   private static float w;
   private static boolean live;
   private static boolean wasHovered;

   private i() {
   }

   public static void init() {
      ScreenEvents.AFTER_INIT.register((AfterInit)(var0, var1, var2, var3) -> {
         if (var1 instanceof class_442) {
            ScreenEvents.afterRender(var1).register((AfterRender)(var0x, var1x, var2x, var3x, var4) -> render(var0x, var2x, var3x));
            ScreenMouseEvents.allowMouseClick(var1).register((AllowMouseClick)(var1x, var2x) -> !click(var0, var2x.comp_4798(), var2x.comp_4799()));
         }
      });
   }

   private static void render(class_437 var0, int var1, int var2) {
      t var3 = t.get();
      float var4 = var3.delta();
      float var5 = SHOWN.target(dev.uwuclient.ov.x.allows() ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.MENU.dt(var4));
      live = var5 > 0.6F;
      if (!(var5 <= 0.01F)) {
         w var6 = var3.canvas();
         var6.push();
         var6.scale(var3.fromGui(1.0));
         String var7 = "uwu client is locked";
         String var8 = "Link account";
         float var9 = 7.4F;
         float var10 = var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var7, var9);
         float var11 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var8, var9);
         float var12 = 9.0F;
         w = 22.0F + var10 + var12 + var11 + 10.0F;
         x = var0.field_22789 / 2.0F - w / 2.0F;
         y = 7.0F + (1.0F - var5) * -4.0F;
         boolean var13 = live && var1 >= x && var1 <= x + w && var2 >= y && var2 <= y + 17.0F;
         if (var13 && !wasHovered) {
            B0.m37(h.HOVER);
         }

         wasHovered = var13;
         float var14 = HOVER.target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
         float var15 = 8.5F;
         var6.pushAlpha(var5);
         if (var14 > 0.01F) {
            var6.glow(x, y, w, 17.0F, var15, 10.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.28F * var14));
         }

         var6.roundRect(x, y, w, 17.0F, var15, dev.uwuclient.er.v.lerp(B0.m32(-1207039204), B0.m32(-803860692), var14));
         var6.roundRectOutline(x, y, w, 17.0F, var15, 0.6F, dev.uwuclient.er.v.lerp(B0.m32(1087223551), B0.m32(-2134001921), var14));
         float var16 = y + 8.5F;
         float var17 = x + 9.0F;
         var6.icon("lock", var17 + 4.0F, var16, 7.5F, B0.m32(-3295489));
         var17 += 13.0F;
         var17 += var6.text(dev.uwuclient.er.o.y.MEDIUM, var7, var17, var16, var9, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var6.circle(var17 + var12 / 2.0F, var16, 0.9F, dev.uwuclient.e7.w.TEXT_3);
         var17 += var12;
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var8, var17, var16, var9, dev.uwuclient.er.v.lerp(B0.m32(-3295489), -1, var14), b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.popAlpha();
         var6.pop();
      }
   }

   private static boolean click(class_310 var0, double var1, double var3) {
      if (live && !dev.uwuclient.ov.x.allows() && !(var1 < x) && !(var1 > x + w) && !(var3 < y) && !(var3 > y + 17.0F)) {
         B0.m37(h.CLICK);
         qo.openMenu(var0);
         return true;
      } else {
         return false;
      }
   }
}
