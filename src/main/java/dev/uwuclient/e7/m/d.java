package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import java.util.List;

public final class d {
   private static final float STAGE_H = 272.0F;
   private static final float TILES_TOP = 284.0F;
   private static final float TILE_H = 72.0F;
   private static final float TILE_GAP = 8.0F;
   private static final int ROWS = 3;
   private static final int COLUMNS = 3;
   private static final float FINISH_LABEL = 538.0F;
   private static final float SWATCHES_TOP = 554.0F;
   private static final float SWATCH_R = 16.0F;
   public static final float HEIGHT = 616.0F;
   private static final int LILAC = -4222985;
   private final dev.uwuclient.qs.q module;
   private final dev.uwuclient.ex.z[] hovers = new dev.uwuclient.ex.z[20];
   private final List<String> names = dev.uwuclient.qs.t.names();
   private final dev.uwuclient.er.m.t[] portraits = new dev.uwuclient.er.m.t[9];
   private final boolean[] portraitTried = new boolean[9];
   private float x;
   private float y;
   private float w;
   private float orbit = 0.72F;
   private float manualTime;
   private float dragX;
   private float wheelSpin;
   private float time;
   private boolean interactive;
   private boolean dragging;
   private boolean moving;
   private int hoveredFinish = -1;

   public d(dev.uwuclient.qs.q var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = dev.uwuclient.ex.z.smooth(0.0F);
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      if (this.moving) {
         this.wheelSpin += var6 * 7.0F;
      }

      this.manualTime = Math.max(0.0F, this.manualTime - var1.dt);
      if (!this.dragging && this.manualTime == 0.0F) {
         this.orbit += var6 * 0.14F;
      }

      dev.uwuclient.er.w var7 = var1.canvas;
      dev.uwuclient.qs.t.r var8 = dev.uwuclient.qs.t.get(this.module.style.get());
      int var9 = this.module.paint.argb();
      List var10 = var8.paints();
      if (this.hoveredFinish >= 0 && this.hoveredFinish < var10.size()) {
         var9 = ((dev.uwuclient.qs.t.u)var10.get(this.hoveredFinish)).color();
      }

      this.stage(var1, var7, var8, var9);
      this.tiles(var1, var7, var8);
      this.finishes(var1, var7, var8);
   }

   private void stage(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, dev.uwuclient.qs.t.r var3, int var4) {
      float var5 = this.x;
      float var6 = this.y;
      float var7 = this.w;
      float var8 = 272.0F;
      float var9 = var5 + var7 / 2.0F;
      float var10 = var6 + var8 * 0.79F;
      int var11 = this.names.indexOf(var3.name());
      var2.roundRectGradient(var5, var6, var7, var8, 16.0F, 90.0F, B0.m32(-14805452), B0.m32(-16316915));
      var2.pushClip(var5 + 1.0F, var6 + 1.0F, var7 - 2.0F, var8 - 2.0F, 15.0F);
      int var12 = dev.uwuclient.er.v.withAlpha(B0.m32(-1647873), 0.0F);

      for (int var13 = 0; var13 < 4; var13++) {
         int var14 = dev.uwuclient.er.v.withAlpha(B0.m32(-1647873), 0.016F);
         float var15 = var7 * (0.035F + var13 * 0.012F);
         float var16 = var7 * (0.24F + var13 * 0.045F);
         var2.triangle(var9 - var15, var6, var9 + var15, var6, var9 + var16, var10, var14, var14, var12);
         var2.triangle(var9 - var15, var6, var9 + var16, var10, var9 - var16, var10, var14, var12, var12);
      }

      var2.glowCircle(var9, var6 - 6.0F, var7 * 0.05F, 50.0F, dev.uwuclient.er.v.withAlpha(-1, 0.07F));
      var2.glowCircle(var9, var6 + var8 * 0.44F, var7 * 0.2F, 170.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.09F));
      var2.roundRectGradient(var5, var10 - 34.0F, var7, var8 - (var10 - 34.0F - var6), 0.0F, 90.0F, 0, 2046820352);
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "UWU CLIENT GARAGE  ·  " + (var11 + 1) + " / " + this.names.size(),
         var5 + 20.0F,
         var6 + 22.0F,
         8.4F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.1F
      );
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var3.name(),
         var5 + 19.0F,
         var6 + 48.0F,
         24.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         var3.line(),
         var5 + 20.0F,
         var6 + 72.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var23 = Math.min(var7 * 0.36F, 196.0F);
      this.turntable(var2, var9, var10, var23);
      float var24 = var3.hi().z - var3.lo().z;
      float var25 = Math.min(var7 * 0.72F / var24, var8 * 0.62F / Math.max(var3.hi().y, 1.2F));
      float var26 = var3.hi().y * 0.4F;
      float var17 = var10 - var26 * 0.97F * var25;
      boolean var18 = B0.m134(var3);
      if (var18) {
         B0.m135(var2, var3, var4, var9, var17, var25, this.orbit, var26, var7 - 8.0F, var8 - 8.0F, this.wheelSpin, 0.0F);
      } else {
         float var19 = this.time * 5.0F;
         var2.arc(var9, var10 - 56.0F, 15.0F, 2.4F, (float)Math.toDegrees(var19), 110.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.9F));
      }

      boolean var27 = this.interactive && var1.hover(this.hovers[0], var5 + 5.0F, var6 + 92.0F, var7 - 10.0F, var8 - 130.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var20 = !var27 && !this.dragging ? 0.75F : 1.0F;
      var2.icon("rotate-3d", var5 + 26.0F, var6 + var8 - 20.0F, 11.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, var20));
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         this.dragging ? "Turning" : "Drag to turn",
         var5 + 38.0F,
         var6 + var8 - 20.0F,
         9.5F,
         dev.uwuclient.er.v.withAlpha(!var27 && !this.dragging ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.e7.w.TEXT_2, 1.0F),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (!var3.credit().isEmpty()) {
         var2.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            "Model: " + var3.credit(),
            var5 + 20.0F,
            var6 + var8 - 40.0F,
            7.6F,
            var7 - 40.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.keys(var2, var5 + var7 - 18.0F, var6 + var8 - 20.0F);
      var2.popClip();
      var2.roundRectOutlineGradient(
         var5,
         var6,
         var7,
         var8,
         16.0F,
         1.0F,
         90.0F,
         dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.3F),
         dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.07F)
      );
      float var21 = var6 + 14.0F;
      float var22 = this.hover(var1, 1, var5 + var7 - 94.0F, var21, 80.0F, 26.0F);
      chip(var2, var5 + var7 - 94.0F, var21, 80.0F, 26.0F, var22, this.moving);
      var2.icon(this.moving ? "pause" : "play", var5 + var7 - 79.0F, var21 + 13.0F, 10.0F, this.moving ? dev.uwuclient.e7.w.TEXT : B0.m32(-4222985));
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         this.moving ? "Pause" : "Animate",
         var5 + var7 - 67.0F,
         var21 + 13.0F,
         9.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void turntable(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      var1.push();
      var1.translate(var2, var3 + 7.0F);
      var1.scale(1.0F, 0.2F);
      var1.softCircle(0.0F, 0.0F, var4 * 1.12F, 46.0F, -1342177280);
      var1.circle(0.0F, 0.0F, var4, B0.m32(-15856873));
      var1.pop();
      var1.push();
      var1.translate(var2, var3);
      var1.scale(1.0F, 0.2F);
      var1.circleRadial(0.0F, 0.0F, var4, B0.m32(-13950398), B0.m32(-15396832));
      var1.ring(0.0F, 0.0F, var4 - 1.0F, 1.6F, dev.uwuclient.er.v.withAlpha(-1, 0.07F));
      var1.ring(0.0F, 0.0F, var4 * 0.72F, 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.08F));
      var1.softCircle(0.0F, 0.0F, var4 * 0.55F, 34.0F, -1711276032);
      float var5 = ((23.0F - (float)Math.toDegrees(this.orbit)) % 360.0F + 360.0F) % 360.0F;
      var1.arc(0.0F, 0.0F, var4 - 1.0F, 2.2F, var5, 64.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.7F));
      var1.pop();
      var1.glowCircle(var2, var3, var4 * 0.5F, 60.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.05F));
   }

   private void keys(dev.uwuclient.er.w var1, float var2, float var3) {
      String var4 = B0.m136();
      String var5 = B0.m137();
      float var6 = var2 - var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, "Board", 9.5F);
      var1.text(dev.uwuclient.er.o.y.MEDIUM, "Board", var6, var3, 9.5F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var6 -= capWidth(var1, var4) + 6.0F;
      B0.m93(var1, var4, var6, var3, 8.5F, dev.uwuclient.e7.w.TEXT_2);
      var6 -= 16.0F;
      var6 -= var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, "Place", 9.5F);
      var1.text(dev.uwuclient.er.o.y.MEDIUM, "Place", var6, var3, 9.5F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var6 -= capWidth(var1, var5) + 6.0F;
      B0.m93(var1, var5, var6, var3, 8.5F, dev.uwuclient.e7.w.TEXT_2);
   }

   private static float capWidth(dev.uwuclient.er.w var0, String var1) {
      return Math.max(18.5F, var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1, 8.5F) + 12.0F);
   }

   private void tiles(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, dev.uwuclient.qs.t.r var3) {
      float var4 = (this.w - 16.0F) / 3.0F;

      for (int var5 = 0; var5 < this.names.size(); var5++) {
         int var6 = var5 % 3;
         int var7 = var5 / 3;
         float var8 = this.x + var6 * (var4 + 8.0F);
         float var9 = this.y + 284.0F + var7 * 80.0F;
         dev.uwuclient.qs.t.r var10 = dev.uwuclient.qs.t.get(this.names.get(var5));
         boolean var11 = var10 == var3;
         float var12 = this.hover(var1, 2 + var5, var8, var9, var4, 72.0F);
         tile(var2, var8, var9, var4, 72.0F, 11.0F, var11, var12);
         var2.pushClip(var8 + 1.0F, var9 + 1.0F, var4 - 2.0F, 70.0F, 10.0F);
         var2.glowCircle(
            var8 + var4 / 2.0F, var9 + 26.0F, var4 * 0.22F, 34.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var11 ? 0.1F : 0.04F + var12 * 0.04F)
         );
         dev.uwuclient.er.m.t var13 = this.portrait(var5, var10);
         if (var13 != null) {
            float var14 = 46.0F;
            float var15 = var14 * var13.aspect();
            if (var15 > var4 - 8.0F) {
               var15 = var4 - 8.0F;
               var14 = var15 / var13.aspect();
            }

            var2.image(var13, var8 + (var4 - var15) / 2.0F, var9 + 3.0F - var12, var15, var14);
         }

         var2.popClip();
         var2.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var10.name(),
            var8 + 10.0F,
            var9 + 72.0F - 13.0F,
            10.5F,
            var4 - 20.0F,
            var11 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var12),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var11) {
            check(var2, var8 + var4 - 13.0F, var9 + 13.0F);
         }
      }
   }

   private dev.uwuclient.er.m.t portrait(int var1, dev.uwuclient.qs.t.r var2) {
      if (!this.portraitTried[var1]) {
         this.portraitTried[var1] = true;

         try {
            this.portraits[var1] = dev.uwuclient.er.m.t.load("garage/portrait/" + var2.id() + ".png");
         } catch (Exception var4) {
            this.portraits[var1] = null;
         }
      }

      return this.portraits[var1];
   }

   private void finishes(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, dev.uwuclient.qs.t.r var3) {
      List var4 = var3.paints();
      int var5 = this.module.paint.argb();
      int var6 = -1;

      for (int var7 = 0; var7 < var4.size(); var7++) {
         if (var5 == ((dev.uwuclient.qs.t.u)var4.get(var7)).color()) {
            var6 = var7;
         }
      }

      int var15 = this.hoveredFinish >= 0 ? this.hoveredFinish : var6;
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Paint finish",
         this.x,
         this.y + 538.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var15 >= 0 ? ((dev.uwuclient.qs.t.u)var4.get(var15)).name() : "Custom",
         this.x + this.w,
         this.y + 538.0F,
         10.5F,
         this.hoveredFinish >= 0 && this.hoveredFinish != var6 ? dev.uwuclient.e7.w.TEXT : B0.m32(-4222985),
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var8 = this.w / Math.max(1, var4.size());
      int var9 = -1;

      for (int var10 = 0; var10 < var4.size(); var10++) {
         dev.uwuclient.qs.t.u var11 = (dev.uwuclient.qs.t.u)var4.get(var10);
         float var12 = this.x + var8 * (var10 + 0.5F);
         float var13 = this.y + 554.0F + 16.0F;
         float var14 = this.hover(var1, 11 + var10, var12 - var8 / 2.0F + 2.0F, var13 - 16.0F - 4.0F, var8 - 4.0F, 56.0F);
         if (this.interactive && var1.hoverTarget() == this.hovers[11 + var10]) {
            var9 = var10;
         }

         swatch(var2, var12, var13, 16.0F * (1.0F + 0.06F * var14), var11.color(), var10 == var6, var14);
         var2.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var11.name(),
            var12,
            var13 + 16.0F + 15.0F,
            9.0F,
            var8 - 6.0F,
            var10 == var6 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_2, var14),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.hoveredFinish = var9;
   }

   private static void swatch(dev.uwuclient.er.w var0, float var1, float var2, float var3, int var4, boolean var5, float var6) {
      if (var5 || var6 > 0.01F) {
         var0.ring(var1, var2, var3 + 4.5F, var5 ? 1.6F : 1.2F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var5 ? 0.9F : 0.45F * var6));
      }

      var0.shadow(var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, 10.0F, 0.0F, 0.0F, 3.0F, 1879048192);
      var0.roundRectGradient(
         var1 - var3,
         var2 - var3,
         var3 * 2.0F,
         var3 * 2.0F,
         var3,
         120.0F,
         dev.uwuclient.er.v.lerp(var4, -1, 0.28F),
         dev.uwuclient.er.v.lerp(var4, -16777216, 0.38F)
      );
      var0.softCircle(var1 - var3 * 0.32F, var2 - var3 * 0.42F, var3 * 0.28F, var3 * 0.5F, dev.uwuclient.er.v.withAlpha(-1, 0.32F));
      var0.ring(var1, var2, var3 - 0.5F, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.12F));
   }

   private float hover(dev.uwuclient.e7.e.s var1, int var2, float var3, float var4, float var5, float var6) {
      boolean var7 = this.interactive && var1.hover(this.hovers[var2], var3, var4, var5, var6, dev.uwuclient.e7.e.s.a.HAND);
      return this.hovers[var2].target(var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
   }

   private static void tile(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, boolean var6, float var7) {
      var0.roundRectGradient(
         var1,
         var2,
         var3,
         var4,
         var5,
         90.0F,
         dev.uwuclient.er.v.lerp(B0.m32(-15330778), B0.m32(-4222985), (var6 ? 0.1F : 0.02F) + var7 * 0.04F),
         dev.uwuclient.er.v.lerp(B0.m32(-15922411), B0.m32(-4222985), (var6 ? 0.06F : 0.01F) + var7 * 0.02F)
      );
      var0.roundRectOutline(var1, var2, var3, var4, var5, var6 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var6 ? 0.7F : 0.12F + var7 * 0.2F));
   }

   private static void check(dev.uwuclient.er.w var0, float var1, float var2) {
      var0.circle(var1, var2, 6.0F, B0.m32(-4222985));
      var0.icon("check", var1, var2, 8.5F, dev.uwuclient.e7.w.BG_1);
   }

   private static void chip(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, boolean var6) {
      var0.roundRect(
         var1,
         var2,
         var3,
         var4,
         8.0F,
         var6 ? dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.26F) : dev.uwuclient.er.v.lerp(385875967, 587202559, var5)
      );
      var0.roundRectOutline(
         var1,
         var2,
         var3,
         var4,
         8.0F,
         1.0F,
         var6 ? dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.45F + 0.15F * var5) : dev.uwuclient.er.v.lerp(486539263, 956301311, var5)
      );
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var1 - this.x;
         float var5 = var2 - this.y;
         float var6 = (this.w - 16.0F) / 3.0F;
         if (var5 >= 284.0F && var5 < 524.0F) {
            int var7 = (int)(var4 / (var6 + 8.0F));
            int var8 = (int)((var5 - 284.0F) / 80.0F);
            int var9 = var8 * 3 + var7;
            if (var9 >= 0 && var9 < this.names.size() && var4 - var7 * (var6 + 8.0F) < var6 && var5 - 284.0F - var8 * 80.0F < 72.0F) {
               String var10 = this.names.get(var9);
               if (!this.module.style.is(var10)) {
                  this.module.selectStyle(var10);
                  this.orbit = 0.72F;
                  this.manualTime = 3.0F;
               }

               B0.m37(dev.uwuclient.or.h.SELECT);
               return true;
            }
         }

         if (var5 >= 550.0F && var5 < 608.0F) {
            List var11 = dev.uwuclient.qs.t.get(this.module.style.get()).paints();
            int var12 = (int)(var4 / (this.w / var11.size()));
            if (var12 >= 0 && var12 < var11.size()) {
               this.module.paint.set(((dev.uwuclient.qs.t.u)var11.get(var12)).color());
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            }
         }

         if (var5 >= 14.0F && var5 < 40.0F && var4 >= this.w - 94.0F && var4 < this.w - 14.0F) {
            this.moving = !this.moving;
            B0.m37(dev.uwuclient.or.h.CLICK);
            return true;
         } else if (var5 >= 44.0F && var5 < 266.0F) {
            this.dragging = true;
            this.dragX = var1;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.dragging) {
         this.orbit = this.orbit + (var1 - this.dragX) * 0.012F;
         this.dragX = var1;
         this.manualTime = 6.0F;
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   public void close() {
      this.mouseUp();

      for (int var1 = 0; var1 < this.portraits.length; var1++) {
         if (this.portraits[var1] != null) {
            this.portraits[var1].close();
         }

         this.portraits[var1] = null;
      }
   }
}
