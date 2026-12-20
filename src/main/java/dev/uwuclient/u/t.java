package dev.uwuclient.u;

import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class t {
   private static final float STAGE_H = 250.0F;
   private static final float CHIP_H = 26.0F;
   private static final float CHIP_GAP = 6.0F;
   private static final float LABEL_TO_CHIPS = 12.0F;
   private static final float GROUP_GAP = 20.0F;
   private static final float CARD_H = 96.0F;
   private static final float SWATCH_R = 15.0F;
   private static final float SWATCH_ROW = 60.0F;
   private static final float MIN_COLUMN = 58.0F;
   private static final int LILAC = -4222985;
   private static final float FRONT = -0.32F;
   private final e module;
   private final Map<String, z> hovers = new HashMap<>();
   private final List<float[]> chipRects = new ArrayList<>();
   private final List<float[]> cardRects = new ArrayList<>();
   private final List<float[]> swatchRects = new ArrayList<>();
   private float x;
   private float y;
   private float w;
   private float height = 450.0F;
   private boolean interactive;
   private k lastKind;
   private float time;
   private float playTime;
   private float manualTime;
   private float orbit = -0.32F;
   private float orbitTarget = Float.NaN;
   private float dragX;
   private String playing;
   private boolean dragging;
   private int hoveredCamo = -1;

   public t(e var1) {
      this.module = var1;
   }

   public float height() {
      return this.height;
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      k var7 = q.selected();
      if (var7 != this.lastKind) {
         this.lastKind = var7;
         this.playing = null;
         if (!var7.showcase().isEmpty()) {
            this.play(var7.showcase().getFirst());
         }
      }

      this.time += var6;
      this.manualTime = Math.max(0.0F, this.manualTime - var6);
      this.advance(var7, var6);
      if (!Float.isNaN(this.orbitTarget) && !this.dragging) {
         this.orbit = this.orbit + (this.orbitTarget - this.orbit) * (1.0F - (float)Math.exp(-var6 * 4.5F));
         if (Math.abs(this.orbitTarget - this.orbit) < 0.002F) {
            this.orbitTarget = Float.NaN;
         }
      }

      if (!this.dragging && this.manualTime == 0.0F && this.playing == null && Float.isNaN(this.orbitTarget)) {
         this.orbit += var6 * 0.16F;
      }

      w var8 = var1.canvas;
      this.chipRects.clear();
      this.cardRects.clear();
      this.swatchRects.clear();
      this.stage(var1, var8, var7);
      float var9 = this.tricks(var1, var8, var7, this.y + 250.0F + 16.0F);
      var9 = this.cards(var1, var8, var7, var9);
      var9 = this.camos(var1, var8, var7, var9);
      this.height = var9 - this.y + 6.0F;
   }

   private void play(String var1) {
      this.playing = var1;
      this.playTime = 0.0F;
      this.orbitTarget = -0.32F + (float) (Math.PI * 2) * (float)Math.round((this.orbit - -0.32F) / (Math.PI * 2));
   }

   private void advance(k var1, float var2) {
      if (this.playing != null) {
         if (!var1.showcase().contains(this.playing)) {
            this.playing = null;
         } else {
            float var3 = this.playTime;
            this.playTime = this.playTime + var2 * this.module.speed.get().floatValue();
            if (this.interactive) {
               var1.stageSounds(this.playing, var3, this.playTime);
            }

            if (this.playTime >= var1.showcaseLength(this.playing)) {
               this.playing = null;
            }
         }
      }
   }

   private void stage(s var1, w var2, k var3) {
      float var4 = this.x;
      float var5 = this.y;
      float var6 = this.w;
      float var7 = 250.0F;
      float var8 = var4 + var6 * 0.56F;
      float var9 = var5 + var7 * 0.76F;
      var2.roundRectGradient(var4, var5, var6, var7, 16.0F, 90.0F, B0.m32(-14805452), B0.m32(-16316915));
      var2.pushClip(var4 + 1.0F, var5 + 1.0F, var6 - 2.0F, var7 - 2.0F, 15.0F);
      int var10 = v.withAlpha(B0.m32(-1647873), 0.0F);

      for (int var11 = 0; var11 < 4; var11++) {
         int var12 = v.withAlpha(B0.m32(-1647873), 0.015F);
         float var13 = var6 * (0.025F + var11 * 0.01F);
         float var14 = var6 * (0.17F + var11 * 0.035F);
         var2.triangle(var8 - var13, var5, var8 + var13, var5, var8 + var14, var9, var12, var12, var10);
         var2.triangle(var8 - var13, var5, var8 + var14, var9, var8 - var14, var9, var12, var10, var10);
      }

      var2.glowCircle(var8, var5 - 6.0F, var6 * 0.045F, 46.0F, v.withAlpha(-1, 0.07F));
      var2.glowCircle(var8, var5 + var7 * 0.46F, var6 * 0.19F, 170.0F, v.withAlpha(B0.m32(-4222985), 0.1F));
      var2.roundRectGradient(var4, var9 - 30.0F, var6, var7 - (var9 - 30.0F - var5), 0.0F, 90.0F, 0, 1778384896);
      var2.push();
      var2.translate(var8, var9 + 4.0F);
      var2.scale(1.0F, 0.2F);
      var2.softCircle(0.0F, 0.0F, var6 * 0.22F, 70.0F, v.withAlpha(B0.m32(-4222985), 0.1F));
      var2.softCircle(0.0F, 0.0F, var6 * 0.1F, 34.0F, 1073741824);
      var2.ring(0.0F, 0.0F, var6 * 0.19F, 1.2F, v.withAlpha(B0.m32(-4222985), 0.12F));
      var2.pop();
      int var16 = q.KINDS.indexOf(var3);
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "UWU CLIENT KNIVES  ·  " + two(var16 + 1) + " / " + two(q.KINDS.size()),
         var4 + 20.0F,
         var5 + 22.0F,
         8.4F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.1F
      );
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var3.name(),
         var4 + 19.0F,
         var5 + 48.0F,
         24.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var3.description(),
         var4 + 20.0F,
         var5 + 72.0F,
         11.5F,
         var6 * 0.42F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var17 = this.hoveredCamo >= 0 && this.hoveredCamo < var3.camos().size() ? var3.camos().get(this.hoveredCamo) : q.camo(var3);
      b.m var18 = new b.m(var3, var17, this.playing != null ? this.playTime : this.time, this.playing, this.orbit, 0.22F, 0.9F);
      b.draw(var2, 0, var18, var4 + 4.0F, var5 + 4.0F, var6 - 8.0F, var7 - 8.0F, -1);
      boolean var19 = this.interactive && var1.hover(this.hover("stage"), var4 + 5.0F, var5 + 84.0F, var6 - 10.0F, var7 - 100.0F, s.a.HAND);
      this.keyHint(var2, var4 + var6 - 18.0F, var5 + 24.0F);
      float var15 = !var19 && !this.dragging ? 0.75F : 1.0F;
      var2.icon("rotate-3d", var4 + 26.0F, var5 + var7 - 20.0F, 11.0F, v.withAlpha(dev.uwuclient.e7.w.TEXT_3, var15));
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         this.dragging ? "Turning" : "Drag to turn",
         var4 + 38.0F,
         var5 + var7 - 20.0F,
         9.5F,
         !var19 && !this.dragging ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (!var3.credit().isEmpty()) {
         var2.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            var3.credit(),
            var4 + var6 - 18.0F,
            var5 + var7 - 20.0F,
            8.5F,
            var6 * 0.5F,
            v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.8F),
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var2.popClip();
      var2.roundRectOutlineGradient(var4, var5, var6, var7, 16.0F, 1.0F, 90.0F, v.withAlpha(B0.m32(-4222985), 0.3F), v.withAlpha(B0.m32(-4222985), 0.07F));
   }

   private static String two(int var0) {
      return var0 < 10 ? "0" + var0 : Integer.toString(var0);
   }

   private void keyHint(w var1, float var2, float var3) {
      String var4 = B0.m113(this.module.inspectKey.key());
      float var5 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, "Inspect", 9.5F);
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM, "Inspect", var2 - var5, var3, 9.5F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      float var6 = Math.max(18.5F, var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var4, 8.5F) + 12.0F);
      B0.m93(var1, var4, var2 - var5 - 6.0F - var6, var3, 8.5F, dev.uwuclient.e7.w.TEXT_2);
   }

   private float tricks(s var1, w var2, k var3, float var4) {
      List var5 = var3.showcase();
      if (var5.isEmpty()) {
         return var4;
      } else {
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM, "TRICKS", this.x, var4, 8.4F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.1F
         );
         float var6 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, "TRICKS", 8.4F) + 5.04F;
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            "click to watch one  ·  in game they come by themselves, or press " + B0.m113(this.module.inspectKey.key()),
            this.x + var6 + 10.0F,
            var4,
            8.5F,
            v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.8F),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var7 = this.x;
         float var8 = var4 + 12.0F;

         for (int var9 = 0; var9 < var5.size(); var9++) {
            String var10 = (String)var5.get(var9);
            boolean var11 = var10.equals(this.playing);
            float var12 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var10, 9.5F) + 34.0F;
            if (var7 > this.x && var7 + var12 > this.x + this.w + 0.5F) {
               var7 = this.x;
               var8 += 32.0F;
            }

            float var13 = this.hoverValue(var1, "chip:" + var9, var7, var8, var12, 26.0F);
            var2.roundRect(var7, var8, var12, 26.0F, 8.0F, var11 ? v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.26F) : v.lerp(385875967, 587202559, var13));
            var2.roundRectOutline(
               var7,
               var8,
               var12,
               26.0F,
               8.0F,
               1.0F,
               var11 ? v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.45F + 0.15F * var13) : v.lerp(486539263, 956301311, var13)
            );
            if (var11) {
               float var14 = Math.clamp(this.playTime / var3.showcaseLength(var10), 0.0F, 1.0F);
               var2.roundRect(var7 + 8.0F, var8 + 26.0F - 3.5F, (var12 - 16.0F) * var14, 1.6F, 0.8F, v.withAlpha(B0.m32(-4222985), 0.85F));
            }

            var2.icon(var11 ? "pause" : "play", var7 + 15.0F, var8 + 13.0F, 10.0F, var11 ? dev.uwuclient.e7.w.TEXT : B0.m32(-4222985));
            var2.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var10,
               var7 + 26.0F,
               var8 + 13.0F,
               9.5F,
               var11 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            this.chipRects.add(new float[]{var7, var8, var12, 26.0F, var9});
            var7 += var12 + 6.0F;
         }

         return var8 + 26.0F + 20.0F;
      }
   }

   private float cards(s var1, w var2, k var3, float var4) {
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM, "KNIVES", this.x, var4, 8.4F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.1F
      );
      float var5 = var4 + 12.0F;
      int var6 = q.KINDS.size();
      int var7 = Math.max(3, var6);
      float var8 = (this.w - (var7 - 1) * 8) / var7;

      for (int var9 = 0; var9 < var6; var9++) {
         k var10 = q.KINDS.get(var9);
         float var11 = this.x + var9 % var7 * (var8 + 8.0F);
         float var12 = var5 + var9 / var7 * 104.0F;
         boolean var13 = var10 == var3;
         float var14 = this.hoverValue(var1, "card:" + var9, var11, var12, var8, 96.0F);
         tile(var2, var11, var12, var8, 96.0F, 12.0F, var13, var14);
         var2.pushClip(var11 + 1.0F, var12 + 1.0F, var8 - 2.0F, 94.0F, 11.0F);
         var2.glowCircle(var11 + var8 / 2.0F, var12 + 34.0F, var8 * 0.3F, 40.0F, v.withAlpha(B0.m32(-4222985), var13 ? 0.1F : 0.04F + var14 * 0.04F));
         b.m var15 = new b.m(var10, q.camo(var10), 0.0F, null, -0.32F + Math.round(var14 * 8.0F) / 8.0F * 0.25F, 0.22F, 0.86F);
         b.draw(var2, 1 + var9, var15, var11 + 4.0F, var12 + 4.0F, var8 - 8.0F, 60.0F, -1);
         var2.popClip();
         var2.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var10.name(),
            var11 + 11.0F,
            var12 + 96.0F - 26.0F,
            11.0F,
            var8 - 18.0F,
            var13 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var14),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            var10.description(),
            var11 + 11.0F,
            var12 + 96.0F - 12.0F,
            8.0F,
            var8 - 18.0F,
            var13 ? v.lerp(dev.uwuclient.e7.w.TEXT_3, B0.m32(-4222985), 0.6F) : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var13) {
            var2.circle(var11 + var8 - 14.0F, var12 + 14.0F, 6.0F, B0.m32(-4222985));
            var2.icon("check", var11 + var8 - 14.0F, var12 + 14.0F, 8.5F, dev.uwuclient.e7.w.BG_1);
         }

         this.cardRects.add(new float[]{var11, var12, var8, 96.0F, var9});
      }

      int var16 = (var6 + var7 - 1) / var7;
      return var5 + var16 * 96.0F + (var16 - 1) * 8 + 20.0F + 4.0F;
   }

   private static void tile(w var0, float var1, float var2, float var3, float var4, float var5, boolean var6, float var7) {
      var0.roundRectGradient(
         var1,
         var2,
         var3,
         var4,
         var5,
         90.0F,
         v.lerp(B0.m32(-15330778), B0.m32(-4222985), (var6 ? 0.1F : 0.02F) + var7 * 0.04F),
         v.lerp(B0.m32(-15922411), B0.m32(-4222985), (var6 ? 0.06F : 0.01F) + var7 * 0.02F)
      );
      var0.roundRectOutline(var1, var2, var3, var4, var5, var6 ? 1.3F : 1.0F, v.withAlpha(B0.m32(-4222985), var6 ? 0.7F : 0.12F + var7 * 0.2F));
   }

   private float camos(s var1, w var2, k var3, float var4) {
      List var5 = var3.camos();
      String var6 = q.camo(var3);
      int var7 = var5.indexOf(var6);
      String var8 = this.hoveredCamo >= 0 && this.hoveredCamo < var5.size() ? (String)var5.get(this.hoveredCamo) : var6;
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM, "CAMO", this.x, var4, 8.4F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.1F
      );
      float var9 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, "CAMO", 8.4F) + 3.36F;
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         "remembered for each knife",
         this.x + var9 + 10.0F,
         var4,
         8.5F,
         v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.8F),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var8,
         this.x + this.w,
         var4,
         10.5F,
         var8.equals(var6) ? B0.m32(-4222985) : dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      int var10 = Math.max(1, Math.min(var5.size(), (int)(this.w / 58.0F)));
      float var11 = this.w / var10;
      int var12 = -1;
      float var13 = var4 + 12.0F + 4.0F;

      for (int var14 = 0; var14 < var5.size(); var14++) {
         float var15 = this.x + var11 * (var14 % var10 + 0.5F);
         float var16 = var13 + var14 / var10 * 60.0F + 15.0F;
         z var17 = this.hover("camo:" + var14);
         float var18 = this.hoverValue(var1, "camo:" + var14, var15 - var11 / 2.0F + 2.0F, var16 - 15.0F - 4.0F, var11 - 4.0F, 54.0F);
         if (this.interactive && var1.hoverTarget() == var17) {
            var12 = var14;
         }

         float var19 = 15.0F * (1.0F + 0.06F * var18);
         if (var14 == var7 || var18 > 0.01F) {
            var2.ring(var15, var16, var19 + 4.5F, var14 == var7 ? 1.6F : 1.2F, v.withAlpha(B0.m32(-4222985), var14 == var7 ? 0.9F : 0.45F * var18));
         }

         var2.shadow(var15 - var19, var16 - var19, var19 * 2.0F, var19 * 2.0F, var19, 10.0F, 0.0F, 0.0F, 3.0F, 1879048192);
         int[] var20 = var3.swatch((String)var5.get(var14));
         int var21 = var20.length > 0 ? var20[0] : -6508865;
         int var22 = var20.length > 1 ? var20[1] : var21;
         var2.roundRectGradient(var15 - var19, var16 - var19, var19 * 2.0F, var19 * 2.0F, var19, 120.0F, var22, v.lerp(var21, -16777216, 0.3F));
         if (var20.length > 2) {
            var2.softCircle(var15 + var19 * 0.28F, var16 + var19 * 0.22F, var19 * 0.42F, var19 * 0.35F, v.withAlpha(var20[2], 0.85F));
         }

         var2.softCircle(var15 - var19 * 0.32F, var16 - var19 * 0.42F, var19 * 0.28F, var19 * 0.5F, v.withAlpha(-1, 0.3F));
         var2.ring(var15, var16, var19 - 0.5F, 1.0F, v.withAlpha(-1, 0.12F));
         var2.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            (String)var5.get(var14),
            var15,
            var16 + 15.0F + 15.0F,
            9.0F,
            var11 - 6.0F,
            var14 == var7 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_2, var18),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.swatchRects.add(new float[]{var15 - var11 / 2.0F + 2.0F, var16 - 15.0F - 4.0F, var11 - 4.0F, 54.0F, var14});
      }

      this.hoveredCamo = var12;
      int var23 = (var5.size() + var10 - 1) / var10;
      return var13 + var23 * 60.0F;
   }

   private z hover(String var1) {
      return this.hovers.computeIfAbsent(var1, var0 -> z.smooth(0.0F));
   }

   private float hoverValue(s var1, String var2, float var3, float var4, float var5, float var6) {
      z var7 = this.hover(var2);
      boolean var8 = this.interactive && var1.hover(var7, var3, var4, var5, var6, s.a.HAND);
      return var7.target(var8 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var1 >= var0[0] && var1 < var0[0] + var0[2] && var2 >= var0[1] && var2 < var0[1] + var0[3];
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         k var4 = q.selected();

         for (float[] var6 : this.chipRects) {
            if (inside(var6, var1, var2)) {
               String var7 = var4.showcase().get((int)var6[4]);
               if (var7.equals(this.playing)) {
                  this.playing = null;
               } else {
                  this.play(var7);
               }

               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            }
         }

         for (float[] var11 : this.cardRects) {
            if (inside(var11, var1, var2)) {
               k var13 = q.KINDS.get((int)var11[4]);
               if (var13 != var4) {
                  this.module.knife.set(var13.name());
                  this.manualTime = 3.0F;
               }

               B0.m37(dev.uwuclient.or.h.SELECT);
               return true;
            }
         }

         for (float[] var12 : this.swatchRects) {
            if (inside(var12, var1, var2)) {
               this.module.camoSetting(var4).set(var4.camos().get((int)var12[4]));
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            }
         }

         float var10 = var2 - this.y;
         if (var10 >= 84.0F && var10 < 244.0F) {
            this.dragging = true;
            this.orbitTarget = Float.NaN;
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
}
