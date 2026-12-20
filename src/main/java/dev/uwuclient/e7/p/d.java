package dev.uwuclient.e7.p;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.m.t;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.q;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class d extends class_437 {
   private static final String[] TITLES = new String[]{"Shapes", "Gradients", "Depth", "Arcs", "Typography", "Icons", "Glass", "Motion"};
   private static final String[] SUBTITLES = new String[]{
      "Anti-aliased signed distance fields",
      "Linear, mesh, radial and outline",
      "Gaussian shadows and additive glow",
      "Rings, conic gradients, orbits",
      "Inter, rendered as distance fields",
      "Lucide, 2100+ vector icons",
      "Layered live backdrop blur",
      "Transforms, clipping and springs"
   };
   private static final String[] ICONS = new String[]{
      "sparkles", "orbit", "rocket", "swords", "eye", "zap", "palette", "shield", "crosshair", "gauge", "moon", "settings"
   };
   private static final String[] MODULES = new String[]{
      "Keystrokes", "Zoom", "Freelook", "Crosshair", "FPS Boost", "Armor Status", "Coordinates", "Motion Blur", "Waypoints", "Chat Tweaks"
   };
   private static t mark;
   private static t wordmark;
   private final class_437 parent;
   private float openedAt = -1.0F;
   private float closingAt = -1.0F;
   private final z[] cardHover = new z[8];
   private final float[][] cardRects = new float[8][4];
   private final z[] iconHover = new z[ICONS.length];
   private final z[] iconBounce = new z[ICONS.length];
   private final float[][] iconRects = new float[ICONS.length][4];
   private final boolean[] toggles = new boolean[]{true, false, true};
   private final z[] toggleSprings = new z[3];
   private final float[][] toggleRects = new float[3][4];

   public d(class_437 var1) {
      super(class_2561.method_43471("uwuclient.showcase.title"));
      this.parent = var1;

      for (int var2 = 0; var2 < this.cardHover.length; var2++) {
         this.cardHover[var2] = z.smooth(0.0F);
      }

      for (int var3 = 0; var3 < ICONS.length; var3++) {
         this.iconHover[var3] = z.smooth(0.0F);
         this.iconBounce[var3] = z.bouncy(1.0F);
      }

      for (int var4 = 0; var4 < 3; var4++) {
         this.toggleSprings[var4] = z.snappy(this.toggles[var4] ? 1.0F : 0.0F);
      }
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(var1, var4);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      if (this.closingAt < 0.0F) {
         this.closingAt = dev.uwuclient.er.t.get().time();
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      dev.uwuclient.er.t var3 = dev.uwuclient.er.t.get();
      float var4 = var3.mouseX();
      float var5 = var3.mouseY();

      for (int var6 = 0; var6 < ICONS.length; var6++) {
         if (inside(this.iconRects[var6], var4, var5)) {
            this.iconBounce[var6].snap(0.82F).target(1.0F).impulse(6.0F);
            return true;
         }
      }

      for (int var7 = 0; var7 < 3; var7++) {
         if (inside(this.toggleRects[var7], var4, var5)) {
            this.toggles[var7] = !this.toggles[var7];
            this.toggleSprings[var7].target(this.toggles[var7] ? 1.0F : 0.0F);
            return true;
         }
      }

      return super.method_25402(var1, var2);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      dev.uwuclient.er.t var5 = dev.uwuclient.er.t.get();
      w var6 = var5.canvas();
      float var7 = var5.time();
      float var8 = var5.delta();
      if (this.openedAt < 0.0F) {
         this.openedAt = var7;
      }

      if (this.closingAt >= 0.0F && var7 - this.closingAt > 0.22F) {
         this.field_22787.method_1507(this.parent);
      } else {
         ensureTextures();
         float var9 = var6.width();
         float var10 = var6.height();
         float var11 = var5.mouseX();
         float var12 = var5.mouseY();
         float var13 = s.EMPHASIZED.apply(s.clamp01((var7 - this.openedAt) / 0.8F));
         float var14 = this.closingAt >= 0.0F ? 1.0F - s.CUBIC_OUT.apply(s.clamp01((var7 - this.closingAt) / 0.22F)) : 1.0F;
         var6.pushAlpha(var14);
         this.backdrop(var6, var9, var10, var7, var13, var11, var12);
         this.header(var6, var9, var7, var13);
         this.cards(var6, var9, var10, var7, var8, var11, var12);
         this.footer(var6, var9, var10, var13);
         var6.popAlpha();
      }
   }

   private void backdrop(w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      var1.blurStrength(var5);
      var1.glass(0.0F, 0.0F, var2, var3, 0.0F, B0.m32(-1778056176), 1.0F, 1.2F, 0.012F);
      float var8 = var6 / var2 - 0.5F;
      float var9 = var7 / var3 - 0.5F;
      var1.glowCircle(
         var2 * 0.15F + sin(var4 * 0.13F) * 40.0F - var8 * 18.0F,
         var3 * 0.22F + cos(var4 * 0.11F) * 30.0F - var9 * 12.0F,
         170.0F,
         300.0F,
         v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.4F * var5)
      );
      var1.glowCircle(
         var2 * 0.88F + cos(var4 * 0.09F) * 50.0F - var8 * 26.0F,
         var3 * 0.86F + sin(var4 * 0.12F) * 34.0F - var9 * 16.0F,
         200.0F,
         320.0F,
         v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.22F * var5)
      );
      var1.glowCircle(
         var2 * 0.58F + sin(var4 * 0.07F) * 60.0F - var8 * 10.0F,
         var3 * 0.02F - var9 * 6.0F,
         150.0F,
         280.0F,
         v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.26F * var5)
      );

      for (int var10 = 0; var10 < 120; var10++) {
         float var11 = 0.25F + hash(var10 * 3 + 2) * 0.75F;
         float var12 = hash(var10 * 3) * var2 - var8 * var11 * 16.0F;
         float var13 = hash(var10 * 3 + 1) * var3 - var9 * var11 * 10.0F;
         float var14 = 0.5F + 0.5F * sin(var4 * (0.6F + var11 * 1.9F) + var10 * 1.7F);
         var1.circle(var12, var13, 0.45F + var11 * 0.9F, v.withAlpha(-1, (0.1F + 0.6F * var14 * var11) * var5));
      }

      var1.roundRectRadial(-var2 * 0.15F, -var3 * 0.15F, var2 * 1.3F, var3 * 1.3F, 0.0F, 0, v.withAlpha(-16777216, 0.5F * var5));
      var1.captureBackdrop();
   }

   private void header(w var1, float var2, float var3, float var4) {
      var1.pushAlpha(var4);
      float var5 = 36.0F;
      float var6 = 24.0F - (1.0F - var4) * 14.0F;
      float var7 = 42.0F;
      float var8 = var7 * mark.aspect();
      float var9 = 0.72F + 0.28F * sin(var3 * 2.2F);
      var1.glowCircle(var5 + var8 * 0.5F, var6 + var7 * 0.55F, 14.0F, 44.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F * var9));
      var1.logo(mark, var5, var6, var8, var7, -1);
      float var10 = var5 + var8 + 14.0F;
      float var11 = 13.0F;
      float var12 = var11 * wordmark.aspect();
      var1.image(wordmark, var10, var6 + 7.0F, var12, var11, 0.0F, -218103809);
      var1.text(y.SEMIBOLD, "RENDERER SHOWCASE", var10 + 1.0F, var6 + 27.0F, 9.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, dev.uwuclient.er.o.z.TOP, 0.24F);
      dev.uwuclient.er.t.c var13 = dev.uwuclient.er.t.get().stats();
      String[] var14 = new String[]{
         this.field_22787.method_47599() + " fps",
         String.format(Locale.ROOT, "%.2f ms", var13.cpuMillis),
         var13.quads + " quads · " + var13.batches + " batches",
         y.ATLAS.glyphCount() + " glyphs"
      };
      String[] var15 = new String[]{"activity", "cpu", "layers", "type"};
      float var16 = var2 - 36.0F;

      for (int var17 = var14.length - 1; var17 >= 0; var17--) {
         float var18 = var1.textWidth(y.MEDIUM, var14[var17], 11.0F);
         float var19 = 32.0F + var18 + 14.0F;
         var16 -= var19;
         float var20 = var6 + 7.0F;
         var1.glass(var16, var20, var19, 28.0F, 14.0F, B0.m32(-1945170914));
         var1.roundRectOutline(var16, var20, var19, 28.0F, 14.0F, 1.0F, 520093695);
         var1.icon(var15[var17], var16 + 12.0F + 6.5F, var20 + 14.0F, 13.0F, var17 == 0 ? dev.uwuclient.e7.w.PURPLE : dev.uwuclient.e7.w.TEXT_2);
         var1.text(y.MEDIUM, var14[var17], var16 + 12.0F + 13.0F + 7.0F, var20 + 14.0F, 11.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var16 -= 8.0F;
      }

      var1.popAlpha();
   }

   private void cards(w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 36.0F;
      float var9 = 18.0F;
      float var10 = 104.0F;
      float var11 = 46.0F;
      float var12 = (var2 - var8 * 2.0F - var9 * 3.0F) / 4.0F;
      float var13 = (var3 - var10 - var11 - var9) / 2.0F;

      for (int var14 = 0; var14 < 8; var14++) {
         int var15 = var14 % 4;
         int var16 = var14 / 4;
         float var17 = var8 + var15 * (var12 + var9);
         float var18 = var10 + var16 * (var13 + var9);
         float var19 = s.EMPHASIZED.apply(s.clamp01((var4 - this.openedAt - 0.08F - var14 * 0.055F) / 0.7F));
         float[] var20 = this.cardRects[var14];
         var20[0] = var17;
         var20[1] = var18;
         var20[2] = var12;
         var20[3] = var13;
         float var21 = this.cardHover[var14].target(inside(var20, var6, var7) ? 1.0F : 0.0F).update(var5);
         var1.push();
         var1.translate(0.0F, (1.0F - var19) * 34.0F - var21 * 3.0F);
         var1.scaleAround(0.965F + 0.035F * var19 + var21 * 0.012F, var17 + var12 / 2.0F, var18 + var13 / 2.0F);
         var1.pushAlpha(var19);
         this.cardFrame(var1, var17, var18, var12, var13, var21);
         var1.text(y.SEMIBOLD, TITLES[var14], var17 + 20.0F, var18 + 18.0F, 15.0F, dev.uwuclient.e7.w.TEXT);
         var1.text(y.REGULAR, SUBTITLES[var14], var17 + 20.0F, var18 + 40.0F, 11.0F, dev.uwuclient.e7.w.TEXT_2);
         float var22 = var17 + 20.0F;
         float var23 = var18 + 66.0F;
         float var24 = var12 - 40.0F;
         float var25 = var13 - 86.0F;
         switch (var14) {
            case 0:
               this.shapes(var1, var22, var23, var24, var25, var4);
               break;
            case 1:
               this.gradients(var1, var22, var23, var24, var25, var4);
               break;
            case 2:
               this.depth(var1, var22, var23, var24, var25, var4);
               break;
            case 3:
               this.arcs(var1, var22, var23, var24, var25, var4);
               break;
            case 4:
               this.typography(var1, var22, var23, var24, var25, var4);
               break;
            case 5:
               this.icons(var1, var22, var23, var24, var25, var5, var6, var7);
               break;
            case 6:
               this.glassDemo(var1, var22, var23, var24, var25, var4);
               break;
            default:
               this.motion(var1, var22, var23, var24, var25, var4, var5);
         }

         var1.popAlpha();
         var1.pop();
      }
   }

   private void cardFrame(w var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 20.0F;
      var1.shadow(var2, var3, var4, var5, var7, 44.0F, 0.0F, 0.0F, 16.0F + var6 * 8.0F, v.withAlpha(-16777216, 0.42F + var6 * 0.1F));
      if (var6 > 0.005F) {
         var1.glow(var2, var3, var4, var5, var7, 34.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F * var6));
      }

      var1.glass(var2, var3, var4, var5, var7, dev.uwuclient.e7.w.GLASS_TINT);
      var1.roundRectCorners(var2, var3, var4, var5, var7, 318767103, 184549375, 16777215, 67108863);
      var1.roundRectOutlineGradient(
         var2, var3, var4, var5, var7, 1.0F, 90.0F, v.lerp(822083583, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.85F), var6), 184549375
      );
   }

   private void footer(w var1, float var2, float var3, float var4) {
      var1.pushAlpha(var4);
      var1.text(
         y.MEDIUM,
         "uwu client Renderer  ·  SDF shapes & text  ·  dual Kawase glass  ·  one draw call per texture",
         var2 / 2.0F,
         var3 - 22.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var5 = var2 - 36.0F;
      float var6 = var1.textWidth(y.MEDIUM, "close", 10.5F);
      var1.text(y.MEDIUM, "close", var5, var3 - 22.0F, 10.5F, dev.uwuclient.e7.w.TEXT_3, b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      float var7 = 30.0F;
      var1.roundRectBordered(var5 - var6 - 8.0F - var7, var3 - 22.0F - 10.0F, var7, 20.0F, 6.0F, 352321535, 1.0F, 520093695);
      var1.text(y.SEMIBOLD, "ESC", var5 - var6 - 8.0F - var7 / 2.0F, var3 - 22.0F, 9.0F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      var1.popAlpha();
   }

   private void shapes(w var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 / 3.0F;
      float var8 = var5 / 2.0F;
      String[] var9 = new String[]{"Rounded", "Pill", "Circle", "Corners", "Outline", "Border"};

      for (int var10 = 0; var10 < 6; var10++) {
         float var11 = var2 + var7 * (var10 % 3) + var7 / 2.0F;
         float var12 = var3 + var8 * (var10 / 3) + var8 / 2.0F - 8.0F;
         float var13 = 26.0F;
         switch (var10) {
            case 0:
               var1.push();
               var1.rotateAround(var6 * 0.5F, var11, var12);
               var1.roundRectGradient(
                  var11 - var13, var12 - var13, var13 * 2.0F, var13 * 2.0F, 14.0F, 135.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.MAGENTA
               );
               var1.pop();
               break;
            case 1:
               var1.roundRectGradient(var11 - 34.0F, var12 - 14.0F, 68.0F, 28.0F, 14.0F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.PURPLE);
               break;
            case 2:
               var1.circleRadial(var11, var12, var13, dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.INDIGO);
               break;
            case 3:
               var1.roundRect(var11 - var13, var12 - var13, var13 * 2.0F, var13 * 2.0F, 4.0F, 22.0F, 4.0F, 22.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.85F));
               break;
            case 4:
               var1.roundRectOutline(var11 - var13, var12 - var13, var13 * 2.0F, var13 * 2.0F, 14.0F, 1.5F, -1275068417);
               break;
            default:
               var1.roundRectBordered(
                  var11 - var13, var12 - var13, var13 * 2.0F, var13 * 2.0F, 14.0F, dev.uwuclient.e7.w.SURFACE_HI, 2.0F, dev.uwuclient.e7.w.MAGENTA
               );
         }

         var1.text(y.MEDIUM, var9[var10], var11, var12 + var13 + 12.0F, 10.0F, dev.uwuclient.e7.w.TEXT_3, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void gradients(w var1, float var2, float var3, float var4, float var5, float var6) {
      var1.roundRectGradient(var2, var3, var4, 56.0F, 14.0F, var6 * 45.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.PINK);
      var1.text(
         y.SEMIBOLD,
         String.format("%03d°", (int)(var6 * 45.0F) % 360),
         var2 + var4 - 14.0F,
         var3 + 28.0F,
         11.0F,
         -419430401,
         b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var7 = Math.min(76.0F, (var4 - 32.0F) / 3.0F);
      float var8 = var3 + 72.0F;
      float var9 = (var4 - var7 * 3.0F) / 2.0F;
      var1.roundRectCorners(
         var2, var8, var7, var7, 16.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.VIOLET
      );
      var1.circleRadial(
         var2 + var7 + var9 + var7 / 2.0F,
         var8 + var7 / 2.0F,
         var7 / 2.0F,
         v.withAlpha(dev.uwuclient.e7.w.PINK, 0.95F),
         v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.0F)
      );
      float var10 = var2 + (var7 + var9) * 2.0F;
      var1.roundRectOutlineGradient(var10, var8, var7, var7, 18.0F, 2.5F, var6 * 70.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK);
      var1.text(y.SEMIBOLD, "2.5px", var10 + var7 / 2.0F, var8 + var7 / 2.0F, 11.0F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
   }

   private void depth(w var1, float var2, float var3, float var4, float var5, float var6) {
      for (int var7 = 0; var7 < 3; var7++) {
         float var8 = var2 + var7 * 16;
         float var9 = var3 + var7 * 40;
         float var10 = new float[]{6.0F, 18.0F, 36.0F}[var7];
         float var11 = new float[]{2.0F, 7.0F, 16.0F}[var7];
         var1.shadow(var8, var9, 124.0F, 32.0F, 11.0F, var10, 0.0F, 0.0F, var11, -1946157056);
         var1.roundRectBordered(var8, var9, 124.0F, 32.0F, 11.0F, dev.uwuclient.e7.w.SURFACE_HI, 1.0F, 352321535);
         var1.text(y.MEDIUM, "Elevation " + (var7 + 1), var8 + 14.0F, var9 + 16.0F, 11.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }

      float var12 = 104.0F;
      float var13 = 40.0F;
      float var14 = var2 + var4 - var12;
      float var15 = var3 + var5 - var13 - 6.0F;
      float var16 = 0.6F + 0.4F * sin(var6 * 2.6F);
      var1.glow(var14, var15, var12, var13, 20.0F, 36.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.9F * var16));
      var1.glow(var14 + 10.0F, var15 + 6.0F, var12 - 20.0F, var13 - 12.0F, 16.0F, 14.0F, v.withAlpha(dev.uwuclient.e7.w.PINK, 0.5F * var16));
      var1.roundRectGradient(var14, var15, var12, var13, 20.0F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
      var1.roundRectCorners(var14, var15, var12, var13, 20.0F, 822083583, 822083583, 16777215, 16777215);
      var1.text(y.BOLD, "Neon", var14 + var12 / 2.0F, var15 + var13 / 2.0F, 13.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
   }

   private void arcs(w var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var3 + var5 / 2.0F - 10.0F;
      float var8 = Math.min(36.0F, var4 / 7.4F);
      float var9 = var2 + var8 + 4.0F;
      var1.ring(var9, var7, var8, 5.0F, 352321535);
      var1.arc(
         var9, var7, var8, 5.0F, var6 * 300.0F, 110.0F + 70.0F * sin(var6 * 2.0F), v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.0F), dev.uwuclient.e7.w.PINK, true
      );
      float var10 = var2 + var4 / 2.0F;
      float var11 = s.CUBIC_IN_OUT.apply(s.clamp01(var6 * 0.3F % 1.25F));
      var1.ring(var10, var7, var8, 6.0F, 352321535);
      var1.arc(var10, var7, var8, 6.0F, -90.0F, Math.max(0.5F, 360.0F * var11), dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.MAGENTA, true);
      var1.text(y.BOLD, Math.round(var11 * 100.0F) + "%", var10, var7, 13.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      float var12 = var2 + var4 - var8 - 6.0F;
      this.orbit(var1, var12, var7, var8, var6, false);
      var1.circleRadial(var12, var7, 9.0F, dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.INDIGO);
      this.orbit(var1, var12, var7, var8, var6, true);
      String[] var13 = new String[]{"Spinner", "Progress", "Orbit"};
      float[] var14 = new float[]{var9, var10, var12};

      for (int var15 = 0; var15 < 3; var15++) {
         var1.text(y.MEDIUM, var13[var15], var14[var15], var7 + var8 + 20.0F, 10.0F, dev.uwuclient.e7.w.TEXT_3, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void orbit(w var1, float var2, float var3, float var4, float var5, boolean var6) {
      for (int var7 = 0; var7 < 2; var7++) {
         float var8 = var4 * (0.78F + var7 * 0.42F);
         float var9 = var5 * (var7 == 0 ? 1.3F : -0.8F) + var7;
         var1.push();
         var1.translate(var2, var3);
         var1.rotate(-0.35F);
         var1.scale(1.0F, 0.38F);
         int var10 = v.withAlpha(dev.uwuclient.e7.w.PURPLE, var6 ? 0.9F : 0.35F);
         var1.arc(0.0F, 0.0F, var8, 1.4F, var6 ? 0.0F : 180.0F, 180.0F, var10, var10, false);
         float var11 = (float)Math.cos(var9) * var8;
         float var12 = (float)Math.sin(var9) * var8;
         boolean var13 = var12 > 0.0F;
         var1.pop();
         if (var13 == var6) {
            var1.push();
            var1.translate(var2, var3);
            var1.rotate(-0.35F);
            float var15 = var12 * 0.38F;
            var1.circle(var11, var15, 2.6F + var7 * 0.6F, var6 ? dev.uwuclient.e7.w.TEXT : v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.7F));
            var1.pop();
         }
      }
   }

   private void typography(w var1, float var2, float var3, float var4, float var5, float var6) {
      var1.textGlow(
         y.BOLD,
         "uwu client",
         var2 - 1.0F,
         var3 - 4.0F,
         36.0F,
         v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.8F),
         b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         -0.01F,
         1.2F,
         5.0F
      );
      var1.textGradient(
         y.BOLD, "uwu client", var2 - 1.0F, var3 - 4.0F, 36.0F, dev.uwuclient.e7.w.TEXT, B0.m32(-2508545), b.LEFT, dev.uwuclient.er.o.z.TOP, -0.01F
      );
      float var7 = var2 + var4 - 30.0F;
      float var8 = var3 + 16.0F;
      var1.push();
      var1.scaleAround(1.0F + 0.22F * sin(var6 * 1.4F), var7, var8);
      var1.text(y.SEMIBOLD, "Aa", var7, var8, 18.0F, dev.uwuclient.e7.w.PURPLE, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      var1.pop();
      float var9 = var3 + 48.0F;
      float var10 = var2;
      String[] var11 = new String[]{"Regular", "Medium", "SemiBold", "Bold"};

      for (int var12 = 0; var12 < 4; var12++) {
         q var13 = switch (var12) {
            case 0 -> y.REGULAR;
            case 1 -> y.MEDIUM;
            case 2 -> y.SEMIBOLD;
            default -> y.BOLD;
         };
         var10 += var1.text(var13, var11[var12], var10, var9, 12.0F, dev.uwuclient.e7.w.TEXT) + 10.0F;
      }

      float var20 = var1.paragraph(
         y.REGULAR,
         "The quick brown fox jumps over the lazy dog. Één avondster, haarscherp op élke schaal.",
         var2,
         var9 + 22.0F,
         11.0F,
         var4,
         1.5F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT
      );
      float var21 = var9 + 22.0F + var20 + 6.0F;
      var1.text(y.SEMIBOLD, "EVENING STAR", var2, var21, 10.0F, dev.uwuclient.e7.w.PURPLE, b.LEFT, dev.uwuclient.er.o.z.TOP, 0.42F);
      var1.text(y.MEDIUM, "8 · 10 · 12 · 16 px", var2 + var4, var21, 10.0F, dev.uwuclient.e7.w.TEXT_3, b.RIGHT, dev.uwuclient.er.o.z.TOP);
      float var14 = var21 + 20.0F;
      float var15 = var2;

      for (float var19 : new float[]{8.0F, 10.0F, 12.0F, 16.0F}) {
         var15 += var1.text(y.MEDIUM, "uwu client", var15, var14 + (16.0F - var19), var19, dev.uwuclient.e7.w.TEXT) + 10.0F;
      }
   }

   private void icons(w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      byte var9 = 4;
      byte var10 = 3;
      float var11 = 10.0F;
      float var12 = Math.min((var4 - var11 * (var9 - 1)) / var9, (var5 - var11 * (var10 - 1)) / var10);
      float var13 = var2 + (var4 - (var12 * var9 + var11 * (var9 - 1))) / 2.0F;

      for (int var14 = 0; var14 < ICONS.length; var14++) {
         float var15 = var13 + var14 % var9 * (var12 + var11);
         float var16 = var3 + var14 / var9 * (var12 + var11);
         float[] var17 = this.iconRects[var14];
         var17[0] = var15;
         var17[1] = var16;
         var17[2] = var12;
         var17[3] = var12;
         float var18 = this.iconHover[var14].target(inside(var17, var7, var8) ? 1.0F : 0.0F).update(var6);
         float var19 = this.iconBounce[var14].update(var6);
         float var20 = var15 + var12 / 2.0F;
         float var21 = var16 + var12 / 2.0F;
         var1.push();
         var1.scaleAround(var19 * (1.0F + var18 * 0.06F), var20, var21);
         if (var18 > 0.005F) {
            var1.glow(var15, var16, var12, var12, 14.0F, 22.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.35F * var18));
         }

         var1.roundRect(var15, var16, var12, var12, 14.0F, v.lerp(234881023, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.32F), var18));
         var1.roundRectOutline(var15, var16, var12, var12, 14.0F, 1.0F, v.lerp(285212671, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.7F), var18));
         int var22 = var14 == 0 ? dev.uwuclient.e7.w.PURPLE : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var18);
         var1.icon(ICONS[var14], var20, var21, 20.0F, var22);
         var1.pop();
      }
   }

   private void glassDemo(w var1, float var2, float var3, float var4, float var5, float var6) {
      var1.pushClip(var2, var3, var4, var5, 14.0F);
      var1.roundRect(var2, var3, var4, var5, 14.0F, 1073741824);

      for (int var7 = 0; var7 < 7; var7++) {
         float var8 = var2 + var7 * (var4 / 7.0F);
         var1.rect(var8, var3, var4 / 14.0F, var5, var7 % 2 == 0 ? 654311423 : v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.25F));
      }

      var1.circleRadial(
         var2 + var4 * 0.3F + sin(var6 * 0.9F) * 30.0F,
         var3 + var5 * 0.4F + cos(var6 * 1.1F) * 18.0F,
         34.0F,
         dev.uwuclient.e7.w.PINK,
         v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.0F)
      );
      var1.circleRadial(
         var2 + var4 * 0.7F + cos(var6 * 0.7F) * 34.0F,
         var3 + var5 * 0.6F + sin(var6 * 1.3F) * 14.0F,
         40.0F,
         dev.uwuclient.e7.w.VIOLET,
         v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.0F)
      );
      var1.circle(var2 + var4 * 0.5F + sin(var6 * 1.7F) * 50.0F, var3 + var5 * 0.3F, 12.0F, dev.uwuclient.e7.w.TEXT);
      var1.popClip();
      var1.captureBackdrop();
      float var11 = var4 * 0.72F;
      float var12 = var5 * 0.56F;
      float var9 = var2 + (var4 - var11) / 2.0F + sin(var6 * 0.8F) * (var4 - var11) * 0.42F;
      float var10 = var3 + (var5 - var12) / 2.0F;
      var1.shadow(var9, var10, var11, var12, 16.0F, 24.0F, 0.0F, 0.0F, 8.0F, 1711276032);
      var1.glass(var9, var10, var11, var12, 16.0F, B0.m32(974524202), 1.0F, 1.3F, 0.02F);
      var1.roundRectCorners(var9, var10, var11, var12, 16.0F, 452984831, 285212671, 16777215, 83886079);
      var1.roundRectOutlineGradient(var9, var10, var11, var12, 16.0F, 1.0F, 90.0F, 1090519039, 218103807);
      var1.text(
         y.SEMIBOLD, "Frosted glass", var9 + var11 / 2.0F, var10 + var12 / 2.0F - 8.0F, 13.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, dev.uwuclient.er.o.z.MIDDLE
      );
      var1.text(
         y.REGULAR,
         "live dual Kawase blur",
         var9 + var11 / 2.0F,
         var10 + var12 / 2.0F + 10.0F,
         10.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void motion(w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var4 * 0.36F;
      float var9 = Math.min(var8 - 8.0F, 60.0F);
      float var10 = var2 + var8 / 2.0F;
      float var11 = var3 + var9 / 2.0F + 4.0F;
      var1.push();
      var1.rotateAround(var6 * 0.9F, var10, var11);
      var1.scaleAround(1.0F + 0.06F * sin(var6 * 2.3F), var10, var11);
      float var13 = var9 * mark.aspect();
      var1.logo(mark, var10 - var13 / 2.0F, var11 - var9 / 2.0F, var13, var9, -1);
      var1.pop();

      for (int var14 = 0; var14 < 3; var14++) {
         float var15 = var3 + var9 + 22.0F + var14 * 26;
         float[] var16 = this.toggleRects[var14];
         float var17 = 34.0F;
         float var18 = 20.0F;
         var16[0] = var2;
         var16[1] = var15 - var18 / 2.0F;
         var16[2] = var17;
         var16[3] = var18;
         float var19 = this.toggleSprings[var14].update(var7);
         var1.roundRect(var2, var15 - var18 / 2.0F, var17, var18, var18 / 2.0F, v.lerp(536870911, dev.uwuclient.e7.w.VIOLET, var19));
         if (var19 > 0.01F) {
            var1.glow(var2, var15 - var18 / 2.0F, var17, var18, var18 / 2.0F, 14.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.45F * var19));
         }

         float var20 = var2 + 3.0F + (var17 - var18) * var19;
         var1.shadow(var20, var15 - var18 / 2.0F + 3.0F, var18 - 6.0F, var18 - 6.0F, (var18 - 6.0F) / 2.0F, 4.0F, 0.0F, 0.0F, 1.0F, 1711276032);
         var1.circle(var20 + (var18 - 6.0F) / 2.0F, var15, (var18 - 6.0F) / 2.0F, dev.uwuclient.e7.w.TEXT);
         var1.text(
            y.MEDIUM,
            new String[]{"Blur", "Sounds", "Glow"}[var14],
            var2 + var17 + 8.0F,
            var15,
            10.5F,
            dev.uwuclient.e7.w.TEXT_2,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      float var27 = var2 + var8 + 6.0F;
      float var28 = var4 - var8 - 6.0F;
      float var29 = var5;
      float var30 = 14.0F;
      var1.roundRect(var27, var3, var28, var5, var30, 855638016);
      var1.roundRectOutline(var27, var3, var28, var5, var30, 1.0F, 520093695);
      var1.pushClip(var27, var3, var28, var5, var30);
      float var31 = 30.0F;
      float var32 = var31 * MODULES.length;
      float var33 = var6 * 16.0F % var32;

      for (int var21 = 0; var21 < MODULES.length * 2; var21++) {
         float var22 = var3 + var21 * var31 - var33;
         if (!(var22 > var3 + var29) && !(var22 + var31 < var3)) {
            int var23 = var21 % MODULES.length;
            boolean var24 = var23 * 7 % 3 != 0;
            float var25 = var22 + var31 / 2.0F;
            float var26 = Math.min(var25 - var3, var3 + var29 - var25);
            var1.pushAlpha(s.SMOOTHSTEP.apply(s.clamp01(var26 / 34.0F)));
            var1.circle(var27 + 16.0F, var25, 3.0F, var24 ? dev.uwuclient.e7.w.MAGENTA : 872415231);
            var1.text(
               y.MEDIUM,
               MODULES[var23],
               var27 + 28.0F,
               var25,
               11.0F,
               var24 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
               b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.rect(var27 + 12.0F, var22 + var31 - 0.5F, var28 - 24.0F, 1.0F, 234881023);
            var1.popAlpha();
         }
      }

      var1.popClip();
   }

   private static void ensureTextures() {
      if (mark == null) {
         mark = t.load("textures/brand/mark.png");
         wordmark = t.load("textures/brand/wordmark.png");
      }
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var1 >= var0[0] && var2 >= var0[1] && var1 < var0[0] + var0[2] && var2 < var0[1] + var0[3];
   }

   private static float hash(int var0) {
      double var1 = Math.sin(var0 * 12.9898 + 78.233) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   private static float sin(float var0) {
      return (float)Math.sin(var0);
   }

   private static float cos(float var0) {
      return (float)Math.cos(var0);
   }
}
