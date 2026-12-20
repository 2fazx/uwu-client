package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.ox.o;

public final class v {
   private static final int COLUMNS = 3;
   private static final float GAP = 9.0F;
   private static final float TOP = 38.0F;
   private static final float CARD_HEIGHT = 82.0F;
   private static final int[] ACCENTS = new int[]{-3431681, -1906705, -3756065, -4089105, -4856599, -5520687, -1379336, -18584};
   private static final int ROWS = (ACCENTS.length + 3 - 1) / 3;
   public static final float HEIGHT = 38.0F + ROWS * 82.0F + (ROWS - 1) * 9.0F + 33.0F;
   private static final String[] DESCRIPTIONS = new String[]{
      "A luminous nebula with a quiet field of stars.",
      "Silver caustics flowing across a charcoal sky.",
      "Soft violet clouds, drifting through the dark.",
      "Violet light curtains and glimmering crystal dust.",
      "Pearlescent folds of lavender and pale cyan.",
      "Heavy rain clouds over a misty silver horizon.",
      "Soft winter clouds in a luminous, snowy white sky.",
      "Crimson clouds and golden fire, like a living fairy tale."
   };
   private final dev.uwuclient.ox.c module;
   private final dev.uwuclient.ex.z[] hovers = new dev.uwuclient.ex.z[ACCENTS.length];
   private final o[] tints = new o[ACCENTS.length];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;
   private boolean started;

   public v(dev.uwuclient.ox.c var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = dev.uwuclient.ex.z.smooth(0.0F);
      }

      for (int var3 = 0; var3 < this.tints.length; var3++) {
         this.tints[var3] = new o();
      }
   }

   static int accent(int var0) {
      return ACCENTS[var0];
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && this.module.style.visible();
      this.time = this.time + dev.uwuclient.ex.t.HOVER.dt(Math.min(var1.dt, 0.1F)) * 0.42F * this.module.speed.floatValue();
      float var6 = this.started ? 1.0F - (float)Math.exp(-Math.min(var1.dt, 0.1F) * 7.0F) : 1.0F;
      this.started = true;

      for (int var7 = 0; var7 < this.tints.length; var7++) {
         this.tints[var7].followPicture(this.module, ((dev.uwuclient.ox.y[])EnumValues.values(dev.uwuclient.ox.y.class))[var7], var6);
      }

      dev.uwuclient.er.w var17 = var1.canvas;
      var17.text(dev.uwuclient.er.o.y.MEDIUM, "Sky style", var2, var3 + 13.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var17.text(
         dev.uwuclient.er.o.y.REGULAR,
         this.hovers.length + " skies",
         var2 + var4,
         var3 + 15.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      float var8 = this.cardWidth();
      int var9 = this.module.style.index();

      for (int var10 = 0; var10 < this.hovers.length; var10++) {
         float var11 = this.cardX(var10);
         float var12 = this.cardY(var10);
         int var13 = this.tints[var10].carry(ACCENTS[var10]);
         boolean var14 = this.interactive && var1.hover(this.hovers[var10], var11, var12, var8, 82.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var15 = this.hovers[var10].target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         boolean var16 = var10 == var9;
         var17.roundRect(var11, var12, var8, 82.0F, 11.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), var13, (var16 ? 0.1F : 0.025F) + var15 * 0.04F));
         var17.pushClip(var11 + 3.0F, var12 + 3.0F, var8 - 6.0F, 50.0F, 8.0F);
         paint(var17, var10, var11 + 3.0F, var12 + 3.0F, var8 - 6.0F, 50.0F, this.time, this.tints[var10]);
         var17.popClip();
         var17.roundRectOutline(
            var11, var12, var8, 82.0F, 11.0F, var16 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(var13, var16 ? 0.76F : 0.12F + var15 * 0.21F)
         );
         if (var16) {
            var17.circle(var11 + var8 - 13.0F, var12 + 13.0F, 6.0F, B0.m32(-552595943));
            var17.icon("check", var11 + var8 - 13.0F, var12 + 13.0F, 9.0F, var13);
         }

         var17.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.module.style.modes().get(var10),
            var11 + var8 / 2.0F,
            var12 + 66.0F,
            11.5F,
            var16 ? var13 : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var17.circle(var2 + 3.0F, var3 + HEIGHT - 19.0F, 2.5F, this.tints[var9].carry(ACCENTS[var9]));
      var17.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         DESCRIPTIONS[var9],
         var2 + 14.0F,
         var3 + HEIGHT - 19.0F,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   static void paint(dev.uwuclient.er.w var0, int var1, float var2, float var3, float var4, float var5, float var6, o var7) {
      switch (var1) {
         case 0:
            galaxy(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 1:
            aether(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 2:
            nocturne(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 3:
            amethyst(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 4:
            opaline(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 5:
            rain(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 6:
            snow(var0, var2, var3, var4, var5, var6, var7);
            break;
         case 7:
            fire(var0, var2, var3, var4, var5, var6, var7);
      }
   }

   private static void galaxy(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 125.0F, var6.carry(-14937546), var6.carry(-16315880));

      for (int var7 = 0; var7 < 5; var7++) {
         float var8 = var7 / 4.0F;
         var0.softCircle(
            var1 + var3 * var8,
            var2 + var4 * (0.72F - 0.46F * var8 + 0.08F * sin(var5 + var7)),
            var4 * 0.2F,
            var4 * 0.58F,
            var7 % 2 == 0 ? var6.carry(-2057489009) : var6.carry(2017805717)
         );
      }

      for (int var10 = 0; var10 < 21; var10++) {
         float var11 = var1 + var3 * ((var10 * 37 + 17) % 101) / 101.0F;
         float var9 = var2 + var4 * ((var10 * 61 + 11) % 97) / 97.0F;
         var0.circle(var11, var9, var10 % 7 == 0 ? 0.8F : 0.45F, dev.uwuclient.er.v.withAlpha(var6.carry(-1187073), 0.36F + 0.24F * sin(var5 * 2.0F + var10)));
      }
   }

   private static void aether(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 70.0F, var6.carry(-14473685), var6.carry(-15921131));

      for (int var7 = 0; var7 < 5; var7++) {
         float var8 = var1;
         float var9 = var2;

         for (int var10 = 0; var10 <= 18; var10++) {
            float var11 = var10 / 18.0F;
            float var12 = var1 + var3 * var11;
            float var13 = var2
               + var4 * (0.12F + var7 * 0.18F + 0.18F * sin(var11 * 7.0F + var7 * 1.8F + var5) + 0.05F * sin(var11 * 15.0F - var7 + var5 * 0.7F));
            if (var10 > 0) {
               var0.line(var8, var9, var12, var13, 5.0F, var6.carry(198763247));
               var0.line(var8, var9, var12, var13, 1.8F, var6.carry(601416431));
               var0.line(var8, var9, var12, var13, 0.55F, var6.carry(-2099255570));
            }

            var8 = var12;
            var9 = var13;
         }
      }
   }

   private static void nocturne(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(-15265250), var6.carry(-15659496));

      for (int var7 = 0; var7 < 2; var7++) {
         for (int var8 = 0; var8 < 6; var8++) {
            float var9 = var8 / 5.0F;
            var0.softCircle(
               var1 + var3 * var9,
               var2 + var4 * (0.12F + var7 * 0.78F + 0.16F * sin(var9 * 5.0F + var5 + var7 * 3)),
               var4 * 0.22F,
               var4 * 0.58F,
               var7 == 0 ? var6.carry(-2056957827) : var6.carry(-2140449914)
            );
         }
      }

      var0.softCircle(var1 + var3 * 0.55F, var2 + var4 * 0.4F, var4 * 0.5F, var4 * 0.75F, var6.carry(-1441459940));
   }

   private static void amethyst(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(-16251367), var6.carry(-14282432));

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var8 = 0; var8 <= 36; var8++) {
            float var9 = var8 / 36.0F;
            float var10 = var1 + var3 * var9;
            float var11 = var2 + var4 * (0.42F + var7 * 0.19F + 0.12F * sin(var9 * 5.0F + var7 * 2 + var5 * 0.7F) + 0.035F * sin(var9 * 14.0F - var5 + var7));
            float var12 = var4 * (0.16F + 0.13F * (0.5F + 0.5F * sin(var9 * 27.0F + var7 * 4 - var5 * 2.0F)));
            int var13 = dev.uwuclient.er.v.lerp(var6.carry(-6786822), var6.carry(-942121), 0.5F + 0.5F * sin(var9 * 6.0F - var5 + var7));
            var0.line(var10, var11 - var12, var10, var11, var3 * 0.035F, dev.uwuclient.er.v.withAlpha(var13, 0.045F));
            var0.line(var10, var11 - var12 * 0.65F, var10, var11, var3 * 0.013F, dev.uwuclient.er.v.withAlpha(var13, 0.13F));
            var0.softCircle(var10, var11, 0.4F, 2.2F, dev.uwuclient.er.v.withAlpha(var13, 0.27F));
         }
      }

      for (int var14 = 0; var14 < 17; var14++) {
         float var15 = (var14 * 37 + 11) % 101 / 101.0F;
         float var16 = (var14 * 61 + 3) % 97 / 97.0F;
         var0.circle(
            var1 + var3 * var15,
            var2 + var4 * var16,
            var14 % 5 == 0 ? 0.65F : 0.4F,
            dev.uwuclient.er.v.withAlpha(var6.carry(-1845505), 0.42F + 0.2F * sin(var5 * 2.0F + var14 * 1.7F))
         );
      }
   }

   private static void opaline(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 25.0F, var6.carry(-14671819), var6.carry(-15192005));

      for (int var7 = 0; var7 < 7; var7++) {
         float var8 = var1;
         float var9 = var2;
         int var10 = var7 % 2 == 0 ? var6.carry(-3689235) : var6.carry(-5251616);

         for (int var11 = 0; var11 <= 12; var11++) {
            float var12 = var11 / 12.0F;
            float var13 = var1 + var3 * (-0.05F + var7 * 0.18F + 0.09F * sin(var12 * 3.5F + var7 * 0.55F + var5));
            float var14 = var2 + var4 * var12;
            if (var11 > 0) {
               var0.line(var8, var9, var13, var14, var3 * 0.085F, dev.uwuclient.er.v.withAlpha(var10, 0.05F));
               var0.line(var8, var9, var13, var14, var3 * 0.034F, dev.uwuclient.er.v.withAlpha(var10, 0.11F));
               var0.line(var8, var9, var13, var14, 0.8F, dev.uwuclient.er.v.withAlpha(var10, 0.26F));
            }

            var8 = var13;
            var9 = var14;
         }
      }
   }

   private static void rain(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(-14273473), var6.carry(-7101010));
      var0.softCircle(var1 + var3 * 0.58F, var2 + var4 * 0.95F, var3 * 0.28F, var3 * 0.4F, var6.carry(1920636062));

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var8 = 0; var8 < 6; var8++) {
            float var9 = var8 / 5.0F;
            float var10 = var2 + var4 * (0.05F + var7 * 0.19F + 0.08F * sin(var9 * 7.0F + var7 * 2 + var5 * 0.5F));
            var0.softCircle(
               var1 + var3 * var9,
               var10,
               var4 * 0.19F,
               var4 * 0.4F,
               var7 == 0 ? var6.carry(-753129166) : (var7 == 1 ? var6.carry(-1388754347) : var6.carry(-2024446095))
            );
         }
      }

      for (int var12 = 0; var12 < 16; var12++) {
         float var13 = (var12 * 37 + 13) % 101 / 101.0F;
         float var14 = ((var12 * 59 + 7) % 97 / 97.0F + var5 * 0.3F) % 1.0F;
         float var15 = var1 + var3 * var13;
         float var11 = var2 + var4 * (0.3F + var14 * 0.7F);
         var0.line(var15, var11, var15 - 1.4F, var11 + 5.0F, 0.55F, var6.carry(1724702180));
      }
   }

   private static void snow(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(-5522229), var6.carry(-985867));
      var0.softCircle(var1 + var3 * 0.7F, var2 + var4 * 0.3F, var4 * 0.08F, var4 * 0.38F, var6.carry(-1073741833));

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var8 = 0; var8 < 5; var8++) {
            float var9 = var8 / 4.0F;
            float var10 = var2 + var4 * (0.13F + var7 * 0.33F + 0.09F * sin(var9 * 6.0F + var7 + var5 * 0.35F));
            var0.softCircle(
               var1 + var3 * var9,
               var10,
               var4 * 0.22F,
               var4 * 0.45F,
               var7 == 0 ? var6.carry(-1832332323) : (var7 == 1 ? var6.carry(-1243025935) : var6.carry(-1056964609))
            );
         }
      }

      for (int var11 = 0; var11 < 15; var11++) {
         float var12 = (var11 * 43 + 19) % 101 / 101.0F + 0.012F * sin(var5 + var11);
         float var13 = ((var11 * 67 + 5) % 97 / 97.0F + var5 * 0.13F) % 1.0F;
         var0.circle(var1 + var3 * var12, var2 + var4 * var13, var11 % 4 == 0 ? 1.1F : 0.6F, var6.carry(-570425345));
      }
   }

   private static void fire(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, o var6) {
      var0.roundRectGradient(var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(-13299679), var6.carry(-1608666));
      var0.softCircle(var1 + var3 * 0.5F, var2 + var4, var3 * 0.3F, var3 * 0.5F, var6.carry(-1342194611));

      for (int var7 = 0; var7 < 6; var7++) {
         float var8 = var7 / 5.0F;
         var0.softCircle(
            var1 + var3 * var8,
            var2 + var4 * (0.1F + 0.1F * sin(var7 * 2 + var5 * 0.5F)),
            var4 * 0.18F,
            var4 * 0.38F,
            var7 % 2 == 0 ? var6.carry(-1402331088) : var6.carry(-1372187356)
         );
      }

      for (int var15 = 0; var15 < 7; var15++) {
         float var17 = var1;
         float var9 = var2;

         for (int var10 = 0; var10 <= 10; var10++) {
            float var11 = var10 / 10.0F;
            float var12 = var1 + var3 * (0.03F + var15 * 0.16F + 0.06F * sin(var11 * 5.0F + var15 * 1.7F + var5));
            float var13 = var2 + var4 * (1.15F - var11 * (0.6F + 0.22F * sin(var15 * 2 + 0.5F)));
            if (var10 > 0) {
               float var14 = 1.0F - var11 * 0.78F;
               var0.line(var17, var9, var12, var13, var3 * 0.11F * var14, var6.carry(1174366504));
               var0.line(var17, var9, var12, var13, var3 * 0.045F * var14, var6.carry(-1996512706));
               var0.line(var17, var9, var12, var13, var3 * 0.012F * var14, var6.carry(-1124080992));
            }

            var17 = var12;
            var9 = var13;
         }
      }

      for (int var16 = 0; var16 < 10; var16++) {
         float var18 = (var16 * 41 + 23) % 101 / 101.0F;
         float var19 = ((var16 * 61 + 11) % 97 / 97.0F + var5 * 0.18F) % 1.0F;
         var0.circle(
            var1 + var3 * (var18 + 0.015F * sin(var5 + var16)),
            var2 + var4 * (1.0F - var19),
            0.6F,
            dev.uwuclient.er.v.withAlpha(var6.carry(-12160), 0.42F + 0.18F * sin(var5 * 2.0F + var16))
         );
      }
   }

   private float cardWidth() {
      return (this.w - 18.0F) / 3.0F;
   }

   private float cardX(int var1) {
      int var2 = var1 / 3 * 3;
      int var3 = Math.min(3, this.hovers.length - var2);
      float var4 = var1 % 3 + (3 - var3) * 0.5F;
      return this.x + var4 * (this.cardWidth() + 9.0F);
   }

   private float cardY(int var1) {
      return this.y + 38.0F + var1 / 3 * 91.0F;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && this.module.style.visible() && var3 == 0) {
         for (int var4 = 0; var4 < this.hovers.length; var4++) {
            float var5 = this.cardX(var4);
            float var6 = this.cardY(var4);
            if (var1 >= var5 && var1 < var5 + this.cardWidth() && var2 >= var6 && var2 < var6 + 82.0F) {
               if (this.module.style.index() != var4) {
                  this.module.style.select(var4);
                  B0.m37(dev.uwuclient.or.h.SELECT);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static float sin(float var0) {
      return (float)Math.sin(var0);
   }
}
