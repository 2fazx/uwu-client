package dev.uwuclient.oh;

import dev.uwuclient.er.m.t;
import dev.uwuclient.loader.api.winter.B0;

final class g {
   static final float WORD = 0.155F;
   static final float GAP = 0.15F;
   private static final float GLINT_X = 0.9244F;
   private static final float GLINT_Y = 0.3156F;
   private static final float GLOW_PAD = 0.2F;
   private static final float SWEEP_ANGLE = 0.5F;
   private static final float SWEEP_WIDTH = 0.26F;
   static final float SWEEP_FROM = -1.75F;
   static final float SWEEP_TO = 1.75F;
   private static t mark;
   private static t glow;
   private static t word;

   private g() {
   }

   private static void load() {
      if (mark == null) {
         mark = t.load("textures/brand/mark.png");
         glow = t.load("textures/brand/mark_glow.png");
         word = t.load("textures/brand/wordmark.png");
      }
   }

   static float height(float var0) {
      return var0 * 1.305F;
   }

   static float markWidth(float var0) {
      load();
      return var0 * mark.aspect();
   }

   static float sweepAt(float var0) {
      return -1.75F + 3.5F * var0;
   }

   static void draw(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, -1.75F, 0.0F, 0.0F);
   }

   static void draw(
      dev.uwuclient.er.w var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      load();
      if (!(var4 <= 0.003F)) {
         float var14 = var3 * mark.aspect();
         float var15 = var1 - var14 / 2.0F;
         float var16 = var3 * 0.2F;
         var0.pushAlpha(var4);
         var0.glowCircle(
            var1, var2 + var3 * 0.52F, var3 * 0.34F, var3 * 0.85F, dev.uwuclient.er.v.withAlpha(B0.m114(-7860231), 0.2F + 0.08F * var6 + 0.12F * var12)
         );
         if (var9 > 0.01F) {
            var0.softCircle(var1, var2 + var3 * 0.52F, var3 * 0.42F, var3 * 0.5F, dev.uwuclient.er.v.withAlpha(B0.m114(-16120298), 0.22F * var9));
         }

         var0.logo(mark, var15, var2, var14, var3, -1);
         var0.snowContour(mark, var15, var2, var14, var3, dev.uwuclient.o0.g.MARK_TOP);
         if (var6 > 0.01F) {
            var0.pushAlpha(var6);
            var0.logo(glow, var15 - var16, var2 - var16, var14 + 2.0F * var16, var3 + 2.0F * var16, -1);
            var0.popAlpha();
         }

         if (var11 > 0.003F && var10 > -1.75F && var10 < 1.75F) {
            var0.imageSheen(
               glow,
               var15 - var16,
               var2 - var16,
               var14 + 2.0F * var16,
               var3 + 2.0F * var16,
               dev.uwuclient.er.v.withAlpha(-1, 0.62F * var11),
               0.5F,
               var10,
               0.26F
            );
         }

         if (var7 > 0.01F || var12 > 0.01F) {
            sparkle(var0, var15 + var14 * 0.9244F, var2 + var3 * 0.3156F, var3 * 0.085F, Math.max(var7, var12), var8, var12);
         }

         if (var5 > 0.003F) {
            float var17 = var3 * 0.155F;
            float var18 = var17 * word.aspect();
            float var19 = var2 + var3 * 1.15F;
            float var20 = var5 * var5 * (3.0F - 2.0F * var5);
            if (var9 > 0.01F) {
               var0.shadow(
                  var1 - var18 / 2.0F, var19, var18, var17, var17 / 2.0F, var17 * 1.4F, dev.uwuclient.er.v.withAlpha(B0.m114(-16317425), 0.32F * var9 * var20)
               );
            }

            float var21 = var18 * var20;
            var0.pushClip(var1 - var21 / 2.0F, var19 - var17, var21, var17 * 3.0F);
            var0.pushAlpha(var20);
            var0.image(word, var1 - var18 / 2.0F, var19 + (1.0F - var20) * var17 * 0.35F, var18, var17, 0.0F, -1);
            var0.popAlpha();
            var0.popClip();
         }

         var0.popAlpha();
      }
   }

   private static void sparkle(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = Math.max((float)Math.pow(Math.max(0.0, Math.sin(var5 * 1.7F)), 6.0), var6);
      float var8 = var3 * (0.8F + 0.55F * var7 + 0.6F * var6);
      float var9 = var4 * (0.35F + 0.65F * var7);
      var0.glowCircle(var1, var2, var8 * 0.18F, var8 * 1.6F, dev.uwuclient.er.v.withAlpha(B0.m114(-42279), 0.38F * var9 + 0.3F * var6));
      var0.line(
         var1 - var8,
         var2,
         var1,
         var2,
         var8 * 0.12F,
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.0F),
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.9F * var9)
      );
      var0.line(
         var1,
         var2,
         var1 + var8,
         var2,
         var8 * 0.12F,
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.9F * var9),
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.0F)
      );
      var0.line(
         var1,
         var2 - var8,
         var1,
         var2,
         var8 * 0.12F,
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.0F),
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.9F * var9)
      );
      var0.line(
         var1,
         var2,
         var1,
         var2 + var8,
         var8 * 0.12F,
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.9F * var9),
         dev.uwuclient.er.v.withAlpha(B0.m114(-2817), 0.0F)
      );
      var0.circle(var1, var2, var8 * 0.12F, dev.uwuclient.er.v.withAlpha(-1, var9));
   }
}
