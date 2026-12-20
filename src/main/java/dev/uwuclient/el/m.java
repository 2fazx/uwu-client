package dev.uwuclient.el;

import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.p;
import dev.uwuclient.o.t;
import java.util.Arrays;

final class m extends p {
   private static final float W = 216.0F;
   private static final float PAD = 9.0F;
   private static final float ART = 46.0F;
   private static final float H = 64.0F;
   private static final float COLUMN = 65.0F;
   private static final float TITLE_Y = 11.5F;
   private static final float ARTIST_Y = 27.0F;
   private static final float ROW_Y = 49.0F;
   private static final int BARS = 26;
   private final c owner;
   private final v spectrum = new v();
   private final float[] bands = new float[26];
   private final float[] shown = new float[26];
   private float bass;

   m(c var1) {
      super("christmas_radio_card", "Christmas Radio", "The station and the song", "radio", 1.0, 1.0, var1, "card_", 0.6);
      this.owner = var1;
      this.size.visibleWhen(var1.card::enabled);
      this.background.visibleWhen(var1.card::enabled);
      this.opacity.visibleWhen(() -> var1.card.enabled() && this.background.enabled());
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.card.enabled();
   }

   @Override
   protected boolean hasContent(t var1) {
      return var1.editing || s.status() != s.m.OFF;
   }

   @Override
   protected void measure(t var1, float[] var2) {
      var2[0] = 216.0F;
      var2[1] = 64.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, t var2) {
      this.panel(var1, 0.0F, 0.0F, 216.0F, 64.0F, 11.0F);
      boolean var3 = this.needsShadow();
      s.m var4 = s.status();
      boolean var5 = var4 == s.m.PLAYING;
      if (!s.bands(this.spectrum, this.bands, var2.dt)) {
         Arrays.fill(this.bands, 0.0F);
      }

      float var6 = 0.0F;

      for (int var7 = 0; var7 < 26; var7++) {
         float var8 = this.bands[var7];
         this.shown[var7] = var8 > this.shown[var7] ? var8 : Math.max(var8, this.shown[var7] - var2.dt * 2.2F);
         if (var7 < 4) {
            var6 += this.shown[var7] / 4.0F;
         }
      }

      this.bass = this.bass + (var6 - this.bass) * Math.min(1.0F, var2.dt * 10.0F);
      this.globe(var1, var2.time, var5);
      this.titles(var1, var4, var3, var2.time);
      this.liveRow(var1, var4, var2.time);
   }

   private void globe(dev.uwuclient.er.w var1, float var2, boolean var3) {
      float var4 = 9.0F;
      float var5 = 9.0F;
      float var6 = 46.0F;
      float var7 = 9.0F;
      int var8 = B0.m32(-5215233);
      var1.glow(var4, var5, var6, var6, var7, 16.0F, dev.uwuclient.er.v.withAlpha(var8, 0.16F + (var3 ? 0.3F * this.bass : 0.0F)));
      var1.shadow(var4, var5, var6, var6, var7, 10.0F, 0.0F, 0.0F, 3.0F, 1426063360);
      var1.roundRectGradient(var4, var5, var6, var6, var7, 135.0F, B0.m32(-14544824), B0.m32(-10806634));
      var1.roundRectRadial(var4, var5, var6, var6, var7, B0.m32(872389610), B0.m32(16751594));
      var1.pushClip(var4, var5, var6, var6, var7);

      for (int var9 = 0; var9 < 9; var9++) {
         float var10 = var9 * 0.618034F % 1.0F;
         float var11 = (var9 * 0.414214F + 0.3F) % 1.0F;
         float var12 = (var2 * (0.06F + 0.05F * var11) + var10) % 1.0F;
         float var13 = var4 + var6 * (0.1F + 0.8F * var10) + 2.2F * (float)Math.sin(var2 * 0.8F + var9 * 2.1F);
         float var14 = var5 - 2.0F + (var6 + 4.0F) * var12;
         float var15 = Math.min(1.0F, Math.min(var12 * 5.0F, (1.0F - var12) * 3.0F));
         var1.circle(var13, var14, 0.75F + 0.6F * var11, dev.uwuclient.er.v.withAlpha(-1, 0.8F * var15));
      }

      var1.circle(var4 + var6 * 0.56F, var5 + var6 * 1.3F, var6 * 0.62F, dev.uwuclient.er.v.withAlpha(B0.m32(-3555096), 0.55F));
      var1.circle(var4 + var6 * 0.46F, var5 + var6 * 1.34F, var6 * 0.62F, -218696961);
      var1.popClip();
      var1.icon("tree-pine", var4 + var6 / 2.0F, var5 + var6 * 0.47F, var6 * 0.42F, -218103809);
      var1.roundRectCorners(var4, var5, var6, var6, var7, 822083583, 318767103, 16777215, 117440511);
      var1.roundRectOutline(var4, var5, var6, var6, var7, 1.0F, 486539263);
   }

   private void titles(dev.uwuclient.er.w var1, s.m var2, boolean var3, float var4) {
      n var5 = this.owner.current();
      String var6 = s.title();
      boolean var9 = false;
      String var7;
      String var8;
      if (var2 == s.m.PLAYING && !var6.isEmpty()) {
         var6 = dev.uwuclient.e.q.get().shown(var6);
         int var10 = var6.indexOf(" - ");
         var7 = var10 > 0 ? var6.substring(var10 + 3).strip() : var6;
         var8 = var10 > 0 ? var6.substring(0, var10).strip() : var5.name();
      } else {
         var7 = var5.name();

         var8 = switch (var2) {
            case PLAYING -> var5.about();
            case WAITING -> "Waiting while your music plays";
            case MUTED -> "Muted by Stream Pro";
            case RECONNECTING -> "Reconnecting…";
            case UNAVAILABLE -> "Can't reach this station right now";
            default -> "Tuning in…";
         };
         var9 = true;
      }

      float var23 = 142.0F;
      float var11 = 11.5F;
      B0.m35();

      try {
         float var12 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var7, var11);
         float var13 = scroll(var12, var23, var4);
         var1.pushClip(65.0F, 7.0F, var23, 18.0F);
         if (var3) {
            var1.textGlow(dev.uwuclient.er.o.y.SEMIBOLD, var7, 65.0F - var13, 12.3F, var11, -1728053248, b.LEFT, z.TOP, 0.0F, 0.6F, 1.8F);
         }

         if (var12 > var23) {
            var1.textSweep(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var7,
               65.0F - var13,
               11.5F,
               var11,
               dev.uwuclient.e7.w.TEXT,
               B0.m32(16184319),
               65.0F + var23 - 6.0F,
               12.0F,
               b.LEFT,
               z.TOP,
               0.0F
            );
         } else {
            var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var7, 65.0F, 11.5F, var11, dev.uwuclient.e7.w.TEXT);
         }

         var1.popClip();
      } finally {
         B0.m36();
      }

      if (var9) {
         var8 = B0.m50(var8);
      }

      B0.m35();

      try {
         String var24 = B0.m34(dev.uwuclient.er.o.y.MEDIUM, var8, 9.5F, var23, 0.0F);
         if (var3) {
            var1.textGlow(dev.uwuclient.er.o.y.MEDIUM, var24, 65.0F, 27.8F, 9.5F, -2013265920, b.LEFT, z.TOP, 0.0F, 0.6F, 1.8F);
         }

         var1.text(dev.uwuclient.er.o.y.MEDIUM, var24, 65.0F, 27.0F, 9.5F, B0.m32(-4607786));
      } finally {
         B0.m36();
      }
   }

   private void liveRow(dev.uwuclient.er.w var1, s.m var2, float var3) {
      boolean var4 = var2 == s.m.PLAYING;
      String var5 = var4 ? "ON AIR" : (var2 == s.m.UNAVAILABLE ? "OFF AIR" : "RADIO");
      float var6 = 13.0F;
      float var7 = 7.5F;
      float var8 = 17.0F + var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, var7) + 6.0F;
      float var9 = 65.0F;
      float var10 = 49.0F - var6 / 2.0F;
      var1.roundRect(var9, var10, var8, var6, var6 / 2.0F, var4 ? dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.2F) : 385875967);
      var1.roundRectOutline(var9, var10, var8, var6, var6 / 2.0F, 1.0F, var4 ? dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.35F) : 352321535);
      float var11 = var4 ? 0.65F + 0.35F * (float)Math.sin(var3 * 3.2F) : 1.0F;
      var1.circle(var9 + 8.0F, 49.0F, 2.3F, var4 ? dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, var11) : B0.m32(-8620647));
      var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var5, var9 + 14.0F, 49.0F, var7, var4 ? dev.uwuclient.e7.w.TEXT : B0.m32(-6515523), b.LEFT, z.MIDDLE);
      float var12 = var9 + var8 + 8.0F;
      float var13 = 207.0F;
      float var14 = (var13 - var12) / 26.0F;
      float var15 = Math.max(1.2F, var14 * 0.55F);
      int var16 = dev.uwuclient.e7.w.INDIGO;
      int var17 = dev.uwuclient.e7.w.MAGENTA;

      for (int var18 = 0; var18 < 26; var18++) {
         float var19 = this.shown[var18];
         float var20 = Math.max(1.6F, 11.0F * var19);
         float var21 = var12 + var18 * var14 + (var14 - var15) / 2.0F;
         int var22 = dev.uwuclient.er.v.lerp(var16, var17, var18 / 25.0F);
         var1.roundRect(
            var21,
            49.0F - var20 / 2.0F,
            var15,
            var20,
            var15 / 2.0F,
            var4 ? dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.withAlpha(var22, 0.55F), var22, var19) : 587202559
         );
      }
   }

   private static float scroll(float var0, float var1, float var2) {
      if (var0 <= var1) {
         return 0.0F;
      } else {
         float var3 = var0 - var1 + 10.0F;
         float var4 = Math.max(1.2F, var3 / 20.0F);
         float var5 = 2.6F + var4 + 1.8F + var4;
         float var6 = var2 % var5;
         if (var6 < 2.6F) {
            return 0.0F;
         } else if (var6 < 2.6F + var4) {
            return var3 * ease((var6 - 2.6F) / var4);
         } else {
            return var6 < 2.6F + var4 + 1.8F ? var3 : var3 * (1.0F - ease((var6 - 2.6F - var4 - 1.8F) / var4));
         }
      }
   }

   private static float ease(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
}
