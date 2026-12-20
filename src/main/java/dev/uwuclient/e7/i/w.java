package dev.uwuclient.e7.i;

import dev.uwuclient.e7.m.p;
import dev.uwuclient.eb.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;

final class w {
   static final float HEIGHT = 112.0F;
   static final float RADIUS = 18.0F;
   private static final float PAD = 18.0F;
   private static final float SWITCH_W = 40.0F;
   private static final float SWITCH_H = 22.0F;
   private static final float BUTTON = 28.0F;
   final v module;
   final Object key = new Object();
   final Object settingsKey = new Object();
   private final z hover = z.smooth(0.0F);
   private final z press = z.snappy(0.0F);
   private final z active;
   private final z buttonHover = z.smooth(0.0F);
   private final p toggle;
   private float rippleStart = -10.0F;
   private float rippleX;
   private float rippleY;
   float x;
   float y;
   float w;
   float h;
   boolean pressed;

   w(v var1) {
      this.module = var1;
      this.active = z.snappy(var1.switchedOn() ? 1.0F : 0.0F);
      this.toggle = new p(var1.switchedOn());
   }

   boolean hasSettingsButton() {
      return this.module.toggleable() && !this.module.settings().isEmpty();
   }

   boolean overSettingsButton(float var1, float var2) {
      if (!this.hasSettingsButton()) {
         return false;
      } else {
         float var3 = this.x + this.w - 18.0F - 40.0F - 10.0F - 28.0F;
         float var4 = this.y + 19.0F;
         return var1 >= var3 && var1 <= var3 + 28.0F && var2 >= var4 && var2 <= var4 + 28.0F;
      }
   }

   boolean overSwitch(float var1, float var2) {
      float var3 = this.x + this.w - 18.0F - 40.0F;
      float var4 = this.y + 22.0F;
      return this.module.toggleable() && var1 >= var3 - 6.0F && var1 <= var3 + 40.0F + 6.0F && var2 >= var4 - 6.0F && var2 <= var4 + 22.0F + 6.0F;
   }

   void ripple(float var1, float var2, float var3) {
      this.rippleStart = var1;
      this.rippleX = var2;
      this.rippleY = var3;
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.h = 112.0F;
      dev.uwuclient.er.w var8 = var1.canvas;
      float var9 = var1.dt;
      boolean var10 = var7 && var1.hover(this.key, var2, var3, var4, 112.0F, dev.uwuclient.e7.e.s.a.HAND);
      if (var10) {
         a.hovered(this.module, var2, var3, var4, 112.0F);
      }

      boolean var11 = var10 && this.overSettingsButton(var1.mouseX, var1.mouseY);
      if (var11) {
         var1.claim(this.settingsKey, dev.uwuclient.e7.e.s.a.HAND);
      }

      float var12 = this.hover.target(var10 ? 1.0F : 0.0F).update(t.HOVER.dt(var9));
      float var13 = this.press.target(this.pressed && var10 ? 1.0F : 0.0F).update(t.TOGGLE.dt(var9));
      float var14 = this.active.target(this.module.switchedOn() ? 1.0F : 0.0F).update(t.TOGGLE.dt(var9));
      float var15 = this.buttonHover.target(var11 ? 1.0F : 0.0F).update(t.HOVER.dt(var9));
      float var16 = Math.max(0.0F, Math.min(1.0F, var14));
      var8.push();
      var8.translate(var6 * (1.0F - var5), (1.0F - var5) * 18.0F - var12 * 2.5F);
      var8.scaleAround((0.97F + 0.03F * var5) * (1.0F - var13 * 0.018F), var2 + var4 / 2.0F, var3 + 56.0F);
      var8.pushAlpha(var5);
      B0.m33(var8, var2, var3, var4, 112.0F, 18.0F, 0.25F + var12 * 0.55F, Math.max(var16 * 0.5F, var12 * 0.3F));
      this.drawRipple(var8, var1.time);
      var8.snowLedge(this.module, var2, var3, var4, 112.0F, 18.0F);
      B0.m112(var8, var2 + 18.0F, var3 + 18.0F, 40.0F, 12.0F, this.module.icon(), var16, var12);
      if (this.module.toggleable()) {
         this.toggle.render(var1, var2 + var4 - 18.0F - 40.0F, var3 + 22.0F, 40.0F, 22.0F, this.module.switchedOn(), var10, this.pressed && var10);
      } else if (!(this.module instanceof dev.uwuclient.eb.t.y)) {
         var8.icon(
            "chevron-right",
            var2 + var4 - 18.0F - 8.0F,
            var3 + 33.0F,
            16.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var12)
         );
      }

      if (this.hasSettingsButton()) {
         float var17 = var2 + var4 - 18.0F - 40.0F - 10.0F - 28.0F;
         float var18 = var3 + 19.0F;
         var8.circle(var17 + 14.0F, var18 + 14.0F, 14.0F, dev.uwuclient.er.v.withAlpha(-1, 0.04F + 0.08F * var15 + 0.03F * var12));
         var8.icon(
            "sliders-horizontal",
            var17 + 14.0F,
            var18 + 14.0F,
            14.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, Math.max(var15, var12 * 0.5F))
         );
      }

      float var23 = var4 - 36.0F;
      float var24 = 0.0F;
      if (this.module.key() != -1) {
         String var19 = B0.m113(this.module.key());
         var24 = var8.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var19, 10.0F) + 12.0F;
         B0.m93(var8, var19, var2 + var4 - 18.0F - var24, var3 + 112.0F - 26.0F, 10.0F, dev.uwuclient.e7.w.TEXT_2);
         var24 += 10.0F;
      }

      float var26 = var8.text(dev.uwuclient.er.o.y.SEMIBOLD, this.module.name(), var2 + 18.0F, var3 + 66.0F, 14.5F, dev.uwuclient.e7.w.TEXT);
      if (this.module instanceof dev.uwuclient.o_.z var20 && var20.blank()) {
         soon(var8, var2 + 18.0F + var26 + 8.0F, var3 + 66.0F + 8.5F);
      }

      String var27 = this.module instanceof dev.uwuclient.eb.t.y var28 ? var28.buttonText() : this.module.description();
      var8.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, var27, 11.5F, var23 - var24, 0.0F),
         var2 + 18.0F,
         var3 + 86.0F,
         11.5F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, B0.m32(-3159830), var12 * 0.5F)
      );
      var8.popAlpha();
      var8.pop();
   }

   private static void soon(dev.uwuclient.er.w var0, float var1, float var2) {
      String var3 = "Soon";
      float var4 = 9.5F;
      float var5 = 17.0F;
      float var6 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var3, var4, 0.04F) + 14.0F;
      var0.roundRectGradient(
         var1,
         var2 - var5 / 2.0F,
         var6,
         var5,
         var5 / 2.0F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.32F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.32F)
      );
      var0.roundRectOutline(var1, var2 - var5 / 2.0F, var6, var5, var5 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.45F));
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD, var3, var1 + var6 / 2.0F, var2, var4, B0.m32(-1449729), dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE, 0.04F
      );
   }

   private void drawRipple(dev.uwuclient.er.w var1, float var2) {
      float var3 = (var2 - this.rippleStart) * t.TOGGLE.speed();
      if (!(var3 < 0.0F) && !(var3 > 0.7F)) {
         float var4 = var3 / 0.7F;
         float var5 = 1.0F - (1.0F - var4) * (1.0F - var4) * (1.0F - var4);
         float var6 = 20.0F + var5 * Math.max(this.w, 112.0F) * 1.1F;
         int var7 = this.module.switchedOn() ? dev.uwuclient.e7.w.MAGENTA : dev.uwuclient.e7.w.INDIGO;
         var1.pushClip(this.x, this.y, this.w, 112.0F, 18.0F);
         var1.glowCircle(this.rippleX, this.rippleY, var6 * 0.5F, var6, dev.uwuclient.er.v.withAlpha(var7, 0.3F * (1.0F - var4) * (1.0F - var4)));
         var1.popClip();
      }
   }
}
