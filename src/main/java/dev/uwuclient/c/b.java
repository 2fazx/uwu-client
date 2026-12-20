package dev.uwuclient.c;

import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;

final class b {
   private b() {
   }

   static boolean any() {
      a var0 = dev.uwuclient.eb.y.PLAYER_ESP;
      if (var0.enabled() && (var0.distance.enabled() || var0.names.enabled())) {
         for (r var2 : d.drawn()) {
            if (((d.p)var2.data).labelled) {
               return true;
            }
         }
      }

      return false;
   }

   static void players(dev.uwuclient.er.w var0, x var1) {
      a var2 = dev.uwuclient.eb.y.PLAYER_ESP;
      boolean var3 = var2.names.enabled();
      boolean var4 = var2.distance.enabled();
      if (var3 || var4) {
         float var5 = var0.pixelScale();

         for (r var7 : d.drawn()) {
            d.p var8 = (d.p)var7.data;
            if (var8.labelled && !(var7.appear <= 0.01F)) {
               float var9 = (1.0F - o.smoothstep(var2.range.floatValue() * 0.85F, var2.range.floatValue(), (float)var7.distance))
                  * o.smoothstep(0.35F, 1.0F, var7.appear)
                  * (0.55F + 0.45F * var8.sight);
               if (!(var9 <= 0.01F)) {
                  String var10 = String.format(Locale.ROOT, "%dm", Math.round(var8.away));
                  pill(var0, var8.labelX / var5, var8.labelY / var5, var3 ? var8.name : null, var4 ? var10 : null, var7.color, var9);
               }
            }
         }
      }
   }

   static void pill(dev.uwuclient.er.w var0, float var1, float var2, String var3, String var4, int var5, float var6) {
      float var7 = 10.5F;
      float var8 = var3 != null && var4 != null ? 6.0F : 0.0F;
      B0.m35();
      float var9 = var3 == null ? 0.0F : var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var3, var7);
      B0.m36();
      float var10 = var4 == null ? 0.0F : var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var4, var7);
      float var11 = 6.0F;
      float var12 = var9 + var8 + var10 + 14.0F + var11 + 5.0F;
      float var13 = 18.0F;
      float var14 = var13 / 2.0F;
      float var15 = var1 - var12 / 2.0F;
      var0.push();
      var0.translate(var15, var2);
      var0.pushAlpha(var6);
      var0.glass(0.0F, 0.0F, var12, var13, var14, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var12, var13, var14, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var12, var13, var14, 1.0F, 90.0F, 654311423, 150994943);
      float var17 = var13 / 2.0F;
      var0.glowCircle(7.0F + var11 / 2.0F, var17, 2.2F, 6.0F, dev.uwuclient.er.v.withAlpha(var5, 0.55F));
      var0.circle(7.0F + var11 / 2.0F, var17, 2.2F, dev.uwuclient.er.v.withAlpha(var5, 1.0F));
      float var18 = 7.0F + var11 + 5.0F;
      if (var3 != null) {
         B0.m35();
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var3, var18, var17, var7, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         B0.m36();
         var18 += var9 + var8;
      }

      if (var4 != null) {
         var0.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var4,
            var18,
            var17,
            var7,
            var3 == null ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var0.popAlpha();
      var0.pop();
   }
}
