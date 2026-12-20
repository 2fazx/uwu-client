package dev.uwuclient.qp;

import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;

final class f extends s {
   private static final float HEIGHT = 226.0F;
   private static final float DIAMETER = 178.0F;
   private static final float TILT = -0.12F;
   private static final String[] HOW = new String[]{"Open your photo folder", "Put a picture of yourself in it", "It shows up here: drag to frame it"};
   private final boolean alone;
   private final h folder = new h();
   private final h remove = new h();
   private final h reset = new h();
   private final z hover = z.smooth(0.0F);
   private final z[] done = new z[]{z.snappy(0.0F), z.snappy(0.0F), z.snappy(0.0F)};
   private final Object photoKey = new Object();
   private float pcx;
   private float pcy;
   private float diameter;
   private boolean dragging;
   private boolean dragged;
   private float lastX;
   private float lastY;
   private boolean openedFolder;

   f(k var1, boolean var2) {
      super(
         var1,
         "Profile photo",
         var2 ? "Your profile photo" : "Put a face to your profile",
         var2
            ? "Put a picture in your photo folder and it shows up here. Drag to move it, scroll to zoom."
            : "Your profile shows this photo instead of your skin. Click the button, put a picture in the folder that opens, and it appears here."
      );
      this.alone = var2;
   }

   @Override
   String nextLabel() {
      return this.alone ? "Done" : (B0.m129() ? "Continue" : "Skip for now");
   }

   @Override
   float height(float var1) {
      return 226.0F;
   }

   @Override
   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      dev.uwuclient.er.w var6 = var1.canvas;
      float var7 = var1.time;
      boolean var8 = B0.m129();
      float var9 = this.in(var7, 3);
      this.diameter = 178.0F;
      this.pcx = var2 + 20.0F + 89.0F;
      this.pcy = var3 + 113.0F;
      var6.push();
      var6.translate(0.0F, (1.0F - var9) * 14.0F);
      var6.pushAlpha(var9);
      this.photo(var1, var6, var8, var5 && var9 > 0.8F);
      var6.popAlpha();
      var6.pop();
      float var10 = this.pcx + 89.0F + 60.0F;
      float var11 = var2 + var4 - var10;
      boolean[] var12 = new boolean[]{this.openedFolder || var8, var8, var8};

      for (int var13 = 0; var13 < 3; var13++) {
         float var14 = this.in(var7, 4 + var13);
         float var15 = var3 + 26.0F + var13 * 40 + (1.0F - var14) * 8.0F;
         float var16 = this.done[var13].target(var12[var13] ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         var6.pushAlpha(var14);
         this.badge(var6, var13, var10 + 11.0F, var15, var16);
         var6.text(
            y.MEDIUM,
            B0.m34(y.MEDIUM, HOW[var13], 13.5F, var11 - 34.0F, 0.0F),
            var10 + 34.0F,
            var15,
            13.5F,
            v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var16),
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.popAlpha();
      }

      float var18 = this.in(var7, 7);
      var6.pushAlpha(var18);
      float var19 = var3 + 26.0F + 120.0F + 20.0F + (1.0F - var18) * 8.0F;
      float var20 = var10
         + (this.folder.render(var1, var10, var19, 40.0F, "Open photo folder", "folder-open", null, h.u.ACCENT, true, var5 && var18 > 0.8F) + 8.0F);
      if (var8) {
         this.remove.render(var1, var20, var19, 40.0F, "", "trash-2", null, h.u.GLASS, true, var5 && var18 > 0.8F);
         tooltip(var6, "Remove photo", var20 + 20.0F, var19 - 30.0F, this.remove.hover());
         var20 += 46.0F;
         if (B0.m441()) {
            this.reset.render(var1, var20, var19, 40.0F, "", "rotate-ccw", null, h.u.GLASS, true, var5 && var18 > 0.8F);
            tooltip(var6, "Reset framing", var20 + 20.0F, var19 - 30.0F, this.reset.hover());
         }
      }

      String var22 = B0.m442();
      String var17 = var22 != null ? var22 : (var8 ? "Drag the photo to move it  ·  Scroll to zoom" : "PNG or JPG  ·  or drop a picture on this window");
      var6.text(
         y.REGULAR,
         B0.m34(y.REGULAR, var17, 11.5F, var11 + 20.0F, 0.0F),
         var10,
         var19 + 38.0F,
         11.5F,
         var22 != null ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT_3,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var6.popAlpha();
   }

   private void photo(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, boolean var3, boolean var4) {
      float var5 = var1.time;
      float var6 = this.diameter;
      float var7 = var6 / 2.0F;
      float var8 = this.pcx;
      float var9 = this.pcy;
      boolean var10 = var4 && var1.insideCircle(var8, var9, var7);
      if (var10 || this.dragging) {
         var1.claim(this.photoKey, var3 ? dev.uwuclient.e7.e.s.a.MOVE : dev.uwuclient.e7.e.s.a.HAND);
      }

      float var11 = this.hover.target(!var10 && !this.dragging ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var12 = var5 - B0.m443();
      float var13 = dev.uwuclient.ex.s.EMPHASIZED.apply(q.clamp01(var12 / 0.6F));
      float var14 = var7 * 1.42F;
      float var15 = var14 * 0.24F;
      float var16 = var9 + var7 * 0.16F;
      var2.softCircle(var8, var9 + var7 * 0.16F, var7 * 0.92F, 34.0F, 1509949440);
      var2.glowCircle(var8, var9, var7, 30.0F + 10.0F * var11, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.24F + 0.12F * var11));
      q.ring(var2, var8, var16, var14, var15, -0.12F, 0.85F, false, 1.0F);
      q.moons(var2, var8, var16, var14, var15, -0.12F, var5, 0.85F, false, 3);
      if (var3) {
         float var17 = (0.9F + 0.1F * var13) * (1.0F + 0.015F * var11);
         float var18 = var6 * var17;
         B0.m406(var2, var8 - var18 / 2.0F, var9 - var18 / 2.0F, var18, var18 / 2.0F, v.withAlpha(-1, var13));
         var2.pushClip(var8 - var18 / 2.0F, var9 - var18 / 2.0F, var18, var18, var18 / 2.0F);
         var2.circleRadial(var8 - var18 * 0.2F, var9 - var18 * 0.26F, var18 * 0.55F, 452984831, 16777215);
         var2.popClip();
         var2.arc(
            var8,
            var9,
            var18 / 2.0F + 0.5F,
            1.6F,
            -90.0F,
            360.0F,
            v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.8F + 0.2F * var11),
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.55F),
            false
         );
         if (var12 < 0.9F) {
            float var19 = var12 / 0.9F;
            var2.ring(var8, var9, var7 + 4.0F + var19 * 34.0F, 2.0F * (1.0F - var19), v.withAlpha(dev.uwuclient.e7.w.PINK, 0.5F * (1.0F - var19)));
         }
      } else {
         var2.circle(var8, var9, var7, B0.m32(-15593948));
         var2.circle(var8, var9, var7, v.lerp(234881023, 385875967, var11));
         var2.circleRadial(var8, var9 - var7 * 0.2F, var7, B0.m32(347414516), 0);
         float var20 = dev.uwuclient.ex.t.reduced() ? 0.0F : var5 * 12.0F;
         int var23 = v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.35F + 0.35F * var11);

         for (int var24 = 0; var24 < 18; var24++) {
            var2.arc(var8, var9, var7 - 1.0F, 1.4F, var20 + var24 * 20, 11.0F, var23);
         }

         var2.icon("image-plus", var8, var9 - 10.0F, 30.0F, v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11));
         var2.text(y.MEDIUM, "No photo yet", var8, var9 + 22.0F, 11.5F, dev.uwuclient.e7.w.TEXT_3, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      }

      if (B0.m444()) {
         float var21 = var5 * 5.0F;
         var2.arc(
            var8,
            var9,
            var7 + 7.0F,
            2.2F,
            (float)Math.toDegrees(var21),
            100.0F,
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.0F),
            dev.uwuclient.e7.w.MAGENTA,
            true
         );
      }

      q.ring(var2, var8, var16, var14, var15, -0.12F, 0.85F, true, 1.0F);
      q.moons(var2, var8, var16, var14, var15, -0.12F, var5, 0.85F, true, 3);
      String var22 = dev.uwuclient.eb.y.PROFILE.displayName();
      B0.m35();
      var2.text(
         y.SEMIBOLD,
         B0.m34(y.SEMIBOLD, var22, 13.0F, var6 + 40.0F, 0.0F),
         var8,
         var9 + var7 + 30.0F,
         13.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
   }

   private static void tooltip(dev.uwuclient.er.w var0, String var1, float var2, float var3, float var4) {
      if (!(var4 <= 0.01F)) {
         float var5 = var0.textWidth(y.MEDIUM, var1, 11.0F);
         float var6 = var5 + 18.0F;
         float var7 = 24.0F;
         var0.pushAlpha(var4);
         var0.shadow(var2 - var6 / 2.0F, var3 - var7 / 2.0F + 3.0F * (1.0F - var4), var6, var7, 8.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
         var0.roundRect(var2 - var6 / 2.0F, var3 - var7 / 2.0F + 3.0F * (1.0F - var4), var6, var7, 8.0F, B0.m32(-233434583));
         var0.roundRectOutline(var2 - var6 / 2.0F, var3 - var7 / 2.0F + 3.0F * (1.0F - var4), var6, var7, 8.0F, 1.0F, 620756991);
         var0.text(y.MEDIUM, var1, var2, var3 + 3.0F * (1.0F - var4), 11.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
         var0.popAlpha();
      }
   }

   private void badge(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5) {
      var1.ring(var3, var4, 11.0F, 1.4F, v.lerp(872415231, 16777215, var5));
      if (var5 < 0.999F) {
         var1.text(
            y.SEMIBOLD,
            String.valueOf(var2 + 1),
            var3,
            var4 + 0.5F,
            11.0F,
            v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 1.0F - var5),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      if (var5 > 0.01F) {
         float var6 = 0.55F + 0.45F * var5;
         var1.pushAlpha(var5);
         var1.glowCircle(var3, var4, 11.0F * var6, 14.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F));
         var1.roundRectGradient(
            var3 - 11.0F * var6, var4 - 11.0F * var6, 22.0F * var6, 22.0F * var6, 11.0F * var6, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA
         );
         var1.icon("check", var3, var4 + 0.5F, 12.0F * var6, dev.uwuclient.e7.w.TEXT);
         var1.popAlpha();
      }
   }

   private boolean onPhoto(float var1, float var2) {
      float var3 = var1 - this.pcx;
      float var4 = var2 - this.pcy;
      return var3 * var3 + var4 * var4 <= this.diameter * this.diameter / 4.0F;
   }

   void openFolder() {
      B0.m445();
      this.openedFolder = true;
      B0.m37(dev.uwuclient.or.h.EXPAND);
   }

   @Override
   boolean mouseDown(float var1, float var2, int var3) {
      if (this.folder.hit(var1, var2)) {
         this.openFolder();
         return true;
      } else if (this.remove.hit(var1, var2)) {
         B0.m446();
         B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         return true;
      } else if (this.reset.hit(var1, var2) && B0.m441()) {
         B0.m447();
         B0.m448();
         B0.m37(dev.uwuclient.or.h.CLICK);
         return true;
      } else if (var3 == 0 && this.onPhoto(var1, var2)) {
         if (B0.m129()) {
            this.dragging = true;
            this.dragged = false;
            this.lastX = var1;
            this.lastY = var2;
         } else {
            this.openFolder();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   void mouseDrag(float var1, float var2) {
      if (this.dragging) {
         B0.m449((var1 - this.lastX) / this.diameter, (var2 - this.lastY) / this.diameter);
         this.dragged = this.dragged | Math.abs(var1 - this.lastX) + Math.abs(var2 - this.lastY) > 0.5F;
         this.lastX = var1;
         this.lastY = var2;
      }
   }

   @Override
   void mouseUp(float var1, float var2) {
      if (this.dragging) {
         this.dragging = false;
         if (this.dragged) {
            B0.m448();
         }
      }
   }

   @Override
   boolean scroll(float var1, float var2, double var3) {
      if (B0.m129() && this.onPhoto(var1, var2)) {
         B0.m450((float)Math.pow(1.12, var3), (var1 - this.pcx) / this.diameter, (var2 - this.pcy) / this.diameter);
         B0.m448();
         B0.m92(dev.uwuclient.or.h.SLIDER_TICK, 0.9F + 0.1F * B0.m451() / 4.0F);
         return true;
      } else {
         return false;
      }
   }

   @Override
   void leave() {
      this.dragging = false;
   }
}
