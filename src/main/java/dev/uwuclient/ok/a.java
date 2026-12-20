package dev.uwuclient.ok;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.Locale;

final class a {
   static final float HEIGHT = 124.0F;
   private static final float GAP = 14.0F;
   private static final s[] METRICS = (s[])((s[])EnumValues.values(s.class));
   private static final int DAYS = 14;
   private final dev.uwuclient.ex.z[] hover = new dev.uwuclient.ex.z[METRICS.length];
   private final Object[] keys = new Object[METRICS.length];
   private final float[] xs = new float[14];
   private final float[] ys = new float[14];
   private final float[] curveX = new float[53];
   private final float[] curveY = new float[53];

   a() {
      for (int var1 = 0; var1 < METRICS.length; var1++) {
         this.hover[var1] = dev.uwuclient.ex.z.smooth(0.0F);
         this.keys[var1] = new Object();
      }
   }

   void render(dev.uwuclient.e7.e.s var1, b var2, float var3, float var4, float var5, float var6, boolean var7) {
      w var8 = var1.canvas;
      float var9 = (var5 - 14.0F * (METRICS.length - 1)) / METRICS.length;

      for (int var10 = 0; var10 < METRICS.length; var10++) {
         float var11 = dev.uwuclient.ex.s.EMPHASIZED.apply(i.clamp01((var6 - 0.08F - var10 * 0.06F) / 0.55F));
         if (!(var11 <= 0.005F)) {
            float var12 = var3 + var10 * (var9 + 14.0F);
            boolean var13 = var7 && var1.hover(this.keys[var10], var12, var4, var9, 124.0F, dev.uwuclient.e7.e.s.a.ARROW);
            float var14 = this.hover[var10].target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
            var8.push();
            var8.translate(0.0F, (1.0F - var11) * 14.0F - var14 * 2.0F);
            var8.pushAlpha(var11);
            this.tile(var8, var2, METRICS[var10], var12, var4, var9, var14, var6 - 0.1F - var10 * 0.06F);
            var8.popAlpha();
            var8.pop();
         }
      }
   }

   private void tile(w var1, b var2, s var3, float var4, float var5, float var6, float var7, float var8) {
      l.card(var1, var4, var5, var6, 124.0F, var7);
      float var9 = 16.0F;
      float var10 = 26.0F;
      var1.roundRect(var4 + var9, var5 + var9, var10, var10, 8.0F, v.lerp(318767103, 486539263, var7));
      var1.roundRectOutline(var4 + var9, var5 + var9, var10, var10, 8.0F, 1.0F, 352321535);
      var1.icon(var3.icon, var4 + var9 + var10 / 2.0F, var5 + var9 + var10 / 2.0F, 13.5F, B0.m32(-4611329));
      l.label(
         var1,
         var3.label.toUpperCase(Locale.ROOT),
         var4 + var9 + var10 + 10.0F,
         var5 + var9 + var10 / 2.0F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT
      );
      this.trend(var1, var2, var3, var4 + var6 - var9, var5 + var9 + var10 / 2.0F);
      double var11 = i.countUp(var3.of(var2.lifetime), (var8 - 0.05F) / 0.9F);
      var1.text(
         dev.uwuclient.er.o.y.BOLD,
         var3.format(var11),
         var4 + var9,
         var5 + 54.0F,
         23.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         -0.01F
      );
      String var13 = var3.format(var3.of(var2.week)) + " this week";
      if (var3 == s.COMBAT) {
         int var14 = var2.lifetime.deaths;
         var13 = "K/D "
            + (var14 == 0 ? B0.m411(var2.lifetime.kills) : String.format(Locale.ROOT, "%.2f", (double)var2.lifetime.kills / var14))
            + "  ·  "
            + B0.m411(var2.week.allKills())
            + " this week";
      }

      var1.text(
         dev.uwuclient.er.o.y.REGULAR, var13, var4 + var9, var5 + 84.0F, 11.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.TOP
      );
      var1.pushClip(var4, var5, var6, 124.0F, 18.0F);
      this.sparkline(var1, var2, var3, var4, var5 + 124.0F - 24.0F, var6, 20.0F, var8);
      var1.popClip();
   }

   private void trend(w var1, b var2, s var3, float var4, float var5) {
      double var6 = var2.trend(var3);
      if (!Double.isNaN(var6) && !(Math.abs(var6) < 0.005)) {
         boolean var8 = var6 > 0.0;
         String var9 = B0.m422(Math.max(-9.99, Math.min(9.99, var6)));
         float var10 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9, 10.0F);
         float var11 = var10 + 26.0F;
         float var12 = 18.0F;
         int var13 = var8 ? B0.m32(-1012489) : dev.uwuclient.e7.w.TEXT_3;
         var1.roundRect(
            var4 - var11, var5 - var12 / 2.0F, var11, var12, var12 / 2.0F, v.withAlpha(var8 ? dev.uwuclient.e7.w.MAGENTA : -1, var8 ? 0.14F : 0.06F)
         );
         var1.icon(var8 ? "trending-up" : "trending-down", var4 - var11 + 11.0F, var5, 11.0F, var13);
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var9, var4 - 7.0F, var5, 10.0F, var13, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void sparkline(w var1, b var2, s var3, float var4, float var5, float var6, float var7, float var8) {
      double[] var9 = h.series(var2.data, var3, var2.today, 14);
      double var10 = 0.0;

      for (double var15 : var9) {
         var10 = Math.max(var10, var15);
      }

      int var18 = 0;

      for (double var16 : var9) {
         var18 += var16 > 0.0 ? 1 : 0;
      }

      if (var18 < 2) {
         var1.rect(var4, var5 + var7 - 1.0F, var6, 1.0F, 352321535);
         if (var9[13] > 0.0) {
            float var21 = var4 + var6 - 20.0F;
            float var25 = var5 + var7 - 0.5F;
            var1.glowCircle(var21, var25, 2.0F, 8.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F));
            var1.circle(var21, var25, 2.2F, B0.m32(-1012489));
         }
      } else {
         float var20 = dev.uwuclient.ex.s.STANDARD.apply(i.clamp01((var8 - 0.2F) / 0.8F));

         for (int var23 = 0; var23 < 14; var23++) {
            this.xs[var23] = var4 + var6 * var23 / 13.0F;
            this.ys[var23] = var5 + var7 - (float)(var9[var23] / var10) * var7 * var20;
         }

         int var24 = i.smooth(this.xs, this.ys, 14, 4, this.curveX, this.curveY);
         i.area(
            var1,
            this.curveX,
            this.curveY,
            var24,
            var5,
            var5 + var7 + 4.0F,
            v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.22F),
            v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.0F)
         );
         i.ribbon(
            var1, this.curveX, this.curveY, var24, 1.4F, 0.9F, v.withAlpha(B0.m32(-4611329), 0.8F), v.withAlpha(B0.m32(-1012489), 0.95F), var4, var4 + var6
         );
      }
   }
}
