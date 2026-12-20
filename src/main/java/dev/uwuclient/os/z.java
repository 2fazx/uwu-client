package dev.uwuclient.os;

import dev.uwuclient.loader.api.winter.B0;

final class z {
   private static final float HEIGHT = 40.0F;
   private z.c current;
   private z.c leaving;
   private float leftAt = -100.0F;
   private final o.j button = new o.j();

   void show(String var1, String var2, float var3) {
      this.show(var1, var2, null, null, false, var3);
   }

   void warn(String var1, float var2) {
      this.show("circle-alert", var1, null, null, true, var2);
   }

   void show(String var1, String var2, String var3, Runnable var4, boolean var5, float var6) {
      if (this.current != null) {
         this.leaving = this.current;
         this.leftAt = var6;
      }

      this.current = new z.c(var1, var2, var3, var4, var5, var6, var3 != null ? 5.5F : 2.8F);
   }

   void dismiss(float var1) {
      if (this.current != null) {
         this.leaving = this.current;
         this.leftAt = var1;
         this.current = null;
      }
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, boolean var4) {
      dev.uwuclient.er.w var5 = var1.canvas;
      float var6 = var1.time;
      if (this.leaving != null) {
         float var7 = (var6 - this.leftAt) * dev.uwuclient.ex.t.MENU.speed() / 0.16F;
         if (var7 >= 1.0F) {
            this.leaving = null;
         } else {
            this.draw(var1, var5, this.leaving, var2, var3 + var7 * 10.0F, (1.0F - var7) * (1.0F - var7), false);
         }
      }

      z.c var10 = this.current;
      if (var10 != null) {
         float var8 = (var6 - var10.born()) * dev.uwuclient.ex.t.MENU.speed();
         if (var8 > var10.life()) {
            this.dismiss(var6);
         } else {
            float var9 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, var8 / 0.4F));
            this.draw(var1, var5, var10, var2, var3 + (1.0F - var9) * 14.0F, var9, var4);
         }
      }
   }

   private void draw(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, z.c var3, float var4, float var5, float var6, boolean var7) {
      float var8 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var3.text(), 12.5F);
      float var9 = var3.action() != null ? o.j.width(var2, null, var3.action(), 28.0F) + 10.0F : 0.0F;
      float var10 = 50.0F + var8 + 18.0F + var9;
      float var11 = var4 - var10 / 2.0F;
      float var12 = var5 - 40.0F;
      var2.pushAlpha(var6);
      B0.m33(var2, var11, var12, var10, 40.0F, 20.0F, 0.9F, var3.warn() ? 0.0F : 0.35F);
      float var13 = var12 + 20.0F;
      int var14 = var3.warn() ? -29785 : dev.uwuclient.e7.w.MAGENTA;
      var2.circle(var11 + 14.0F + 13.0F, var13, 13.0F, dev.uwuclient.er.v.withAlpha(var14, 0.16F));
      var2.icon(var3.icon(), var11 + 14.0F + 13.0F, var13, 13.5F, var3.warn() ? -29785 : B0.m32(-1783297));
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var3.text(),
         var11 + 14.0F + 26.0F + 10.0F,
         var13,
         12.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var3.action() != null) {
         this.button.render(var1, var11 + var10 - 8.0F - (var9 - 10.0F), var13, 28.0F, null, var3.action(), o.u.QUIET, var7 && var6 > 0.9F);
      }

      float var15 = Math.min(1.0F, (var1.time - var3.born()) * dev.uwuclient.ex.t.MENU.speed() / var3.life());
      float var16 = (var10 - 40.0F) * (1.0F - var15);
      if (var16 > 1.0F) {
         var2.roundRect(var11 + 20.0F, var12 + 40.0F - 2.5F, var16, 1.5F, 0.75F, dev.uwuclient.er.v.withAlpha(var14, 0.45F));
      }

      var2.popAlpha();
   }

   void act(float var1) {
      z.c var2 = this.current;
      if (var2 != null && var2.run() != null) {
         var2.run().run();
         this.dismiss(var1);
      }
   }

   boolean mouseDown(float var1, float var2, float var3) {
      z.c var4 = this.current;
      if (var4 != null && var4.run() != null && this.button.hit(var1, var2)) {
         this.button.press();
         var4.run().run();
         this.dismiss(var3);
         return true;
      } else {
         return false;
      }
   }

   private record c(String icon, String text, String action, Runnable run, boolean warn, float born, float life) {
   }
}
