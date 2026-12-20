package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;

public final class l {
   public static final float HEIGHT = 282.0F;
   private static final String[] PRESETS = new String[]{"Focus", "Signature", "Supernova"};
   private final dev.uwuclient.on.z module;
   private final Object[] hoverKeys = new Object[10];
   private float x;
   private float y;
   private float w;
   private float time;
   private float hit;
   private boolean interactive;

   public l(dev.uwuclient.on.z var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hoverKeys.length; var2++) {
         this.hoverKeys[var2] = new Object();
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      this.time = this.time + dev.uwuclient.ex.t.HOVER.dt(var1.dt) * this.module.speed.floatValue();
      this.hit = Math.max(0.0F, this.hit - var1.dt / 0.32F);
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose your signature", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Six shapes. A perfectly steady centre.", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = (var4 - 40.0F) / 6.0F;

      for (int var8 = 0; var8 < 6; var8++) {
         String var9 = this.module.style.modes().get(var8);
         float var10 = var2 + var8 * (var7 + 8.0F);
         float var11 = var3 + 51.0F;
         boolean var12 = this.module.style.is(var9);
         boolean var13 = var5 && var1.hover(this.hoverKeys[var8], var10, var11, var7, 75.0F, dev.uwuclient.e7.e.s.a.HAND);
         var6.roundRect(var10, var11, var7, 75.0F, 10.0F, var12 ? B0.m32(-13623231) : (var13 ? B0.m32(-14542287) : B0.m32(-15725540)));
         var6.roundRectOutline(var10, var11, var7, 75.0F, 10.0F, 1.0F, var12 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.pushClip(var10 + 2.0F, var11 + 2.0F, var7 - 4.0F, 48.0F);
         B0.m133(var6, this.module, var9, var10 + var7 / 2.0F, var11 + 27.0F, 0.95F / this.module.size.floatValue(), 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, false);
         var6.popClip();
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var9,
            var10 + var7 / 2.0F,
            var11 + 59.0F,
            10.5F,
            var12 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      float var16 = var3 + 137.0F;
      float var17 = (var4 - 8.0F) / 2.0F;
      boolean var18 = var5 && var1.hover(this.hoverKeys[9], var2, var16, var4, 82.0F, dev.uwuclient.e7.e.s.a.HAND);

      for (int var19 = 0; var19 < 2; var19++) {
         float var21 = var2 + var19 * (var17 + 8.0F);
         var6.roundRectGradient(
            var21, var16, var17, 82.0F, 10.0F, 90.0F, var19 == 0 ? B0.m32(-15133907) : B0.m32(-1712659), var19 == 0 ? B0.m32(-16251376) : B0.m32(-4804662)
         );
         var6.pushClip(var21, var16, var17, 82.0F, 10.0F);
         B0.m133(
            var6,
            this.module,
            this.module.style.get(),
            var21 + var17 / 2.0F,
            var16 + 43.0F,
            1.7F,
            this.time,
            0.0F,
            this.hit,
            var18 ? 1.0F : 0.0F,
            this.hit,
            1.0F - this.hit,
            !this.module.cooldown.is("Off")
         );
         var6.popClip();
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var19 == 0 ? "NIGHT" : "DAY",
            var21 + 10.0F,
            var16 + 9.0F,
            8.5F,
            var19 == 0 ? dev.uwuclient.e7.w.TEXT_3 : B0.m32(-10398352)
         );
      }

      var6.text(dev.uwuclient.er.o.y.REGULAR, "Click preview to try a hit · quick presets below", var2, var3 + 227.0F, 10.5F, dev.uwuclient.e7.w.TEXT_3);
      float var20 = (var4 - 16.0F) / 3.0F;

      for (int var22 = 0; var22 < 3; var22++) {
         float var23 = var2 + var22 * (var20 + 8.0F);
         float var14 = var3 + 246.0F;
         boolean var15 = var5 && var1.hover(this.hoverKeys[var22 + 6], var23, var14, var20, 27.0F, dev.uwuclient.e7.e.s.a.HAND);
         var6.roundRect(var23, var14, var20, 27.0F, 8.0F, var15 ? B0.m32(901155562) : B0.m32(313953002));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            PRESETS[var22],
            var23 + var20 / 2.0F,
            var14 + 13.5F,
            11.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var15 ? 1.0F : 0.0F),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         float var5 = var1 - this.x;
         if (var4 >= 51.0F && var4 < 126.0F) {
            float var8 = (this.w + 8.0F) / 6.0F;
            int var9 = (int)(var5 / var8);
            if (var9 < 6 && var5 - var9 * var8 < var8 - 8.0F) {
               this.module.style.select(var9);
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            }
         } else {
            if (var4 >= 137.0F && var4 < 219.0F) {
               this.hit = 1.0F;
               this.module.playHitSound();
               return true;
            }

            if (var4 >= 246.0F && var4 < 273.0F) {
               float var6 = (this.w + 8.0F) / 3.0F;
               int var7 = (int)(var5 / var6);
               if (var7 < 3 && var5 - var7 * var6 < var6 - 8.0F) {
                  this.module.applyPreset(var7);
                  B0.m37(dev.uwuclient.or.h.SELECT);
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
