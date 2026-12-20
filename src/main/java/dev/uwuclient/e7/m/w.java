package dev.uwuclient.e7.m;

import dev.uwuclient.eb.t.k;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class w {
   private static final float STAGE_TOP = 14.0F;
   private static final float STAGE_H = 210.0F;
   private static final float TITLE_Y = 250.0F;
   private static final float CARDS_TOP = 268.0F;
   private static final float CARD_H = 82.0F;
   private static final float CARD_GAP = 10.0F;
   public static final float HEIGHT = 360.0F;
   private static final int ALPHA = 0;
   private static final int MOD = 1;
   private static final int ACCENT = 2;
   private static final dev.uwuclient.or.f.m[] STYLES = (dev.uwuclient.or.f.m[])((dev.uwuclient.or.f.m[])EnumValues.values(dev.uwuclient.or.f.m.class));
   private static final long PRESS_NANOS = 140000000L;
   private static final long RIPPLE_NANOS = 620000000L;
   private static final long PLAY_NANOS = 700000000L;
   private static final w.s[] COLORWAYS = new w.s[]{
      new w.s(-527877, -2306572, -5338891, -10663045, -1, -1779214, -3692801),
      new w.s(-788484, -3483412, -9128974, -13746857, -1, -2629138, -7351809),
      new w.s(-12503206, -13686971, -5207304, -1647361, -14937040, -14673361, -5735425),
      new w.s(-199709, -928348, -1858484, -9745627, -1, -1122106, -867718)
   };
   private static final w.q[][] BOARD = board();
   private static final int CAPS = count();
   private final k module;
   private final dev.uwuclient.ex.z[] capHovers = new dev.uwuclient.ex.z[CAPS];
   private final dev.uwuclient.ex.z[] capPresses = new dev.uwuclient.ex.z[CAPS];
   private final long[] capPressedUntil = new long[CAPS];
   private final long[] capSeen = new long[CAPS];
   private final float[] capX = new float[CAPS];
   private final float[] capY = new float[CAPS];
   private final float[] capW = new float[CAPS];
   private final float[] capH = new float[CAPS];
   private final dev.uwuclient.ex.z[] buttonHovers = new dev.uwuclient.ex.z[3];
   private final dev.uwuclient.ex.z[] buttonPresses = new dev.uwuclient.ex.z[3];
   private final long[] buttonPressedUntil = new long[3];
   private final long[] buttonSeen = new long[3];
   private final dev.uwuclient.ex.z[] cardHovers = new dev.uwuclient.ex.z[4];
   private final long[] cardPlayed = new long[4];
   private final dev.uwuclient.ex.z theme = dev.uwuclient.ex.z.smooth(1.0F);
   private final dev.uwuclient.ex.z wheel = new dev.uwuclient.ex.z(0.0F, 160.0F, 18.0F);
   private final List<w.d> ripples = new ArrayList<>();
   private int themeFrom;
   private int themeTo = -1;
   private long scrollSeen;
   private float x;
   private float y;
   private float w;
   private float mouseX;
   private float mouseY;
   private float mouseW;
   private float mouseH;
   private float unit;
   private boolean interactive;

   public w(k var1) {
      this.module = var1;

      for (int var2 = 0; var2 < CAPS; var2++) {
         this.capHovers[var2] = dev.uwuclient.ex.z.smooth(0.0F);
         this.capPresses[var2] = new dev.uwuclient.ex.z(0.0F, 520.0F, 30.0F);
      }

      for (int var3 = 0; var3 < 3; var3++) {
         this.buttonHovers[var3] = dev.uwuclient.ex.z.smooth(0.0F);
         this.buttonPresses[var3] = new dev.uwuclient.ex.z(0.0F, 520.0F, 30.0F);
      }

      for (int var4 = 0; var4 < 4; var4++) {
         this.cardHovers[var4] = dev.uwuclient.ex.z.smooth(0.0F);
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      if (var5) {
         this.module.audition();
      }

      dev.uwuclient.er.w var6 = var1.canvas;
      long var7 = System.nanoTime();
      int var9 = this.module.style().ordinal();
      if (this.themeTo != var9) {
         this.themeFrom = this.themeTo < 0 ? var9 : this.themeTo;
         this.themeTo = var9;
         this.theme.snap(this.themeFrom == var9 ? 1.0F : 0.0F).target(1.0F);
      }

      float var10 = Math.clamp(this.theme.update(dev.uwuclient.ex.t.PANEL.dt(var1.dt)), 0.0F, 1.0F);
      w.s var11 = COLORWAYS[this.themeFrom].mix(COLORWAYS[this.themeTo], var10);
      float var13 = var3 + 14.0F;
      float var15 = 210.0F;
      this.stage(var6, var2, var13, var4, var15, var11, var9);
      var6.pushClip(var2 + 1.0F, var13 + 1.0F, var4 - 2.0F, var15 - 2.0F, 15.0F);
      this.desk(var1, var6, var2, var13, var4, var15, var11, var7);
      this.drawRipples(var6, var7);
      var6.popClip();
      var6.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Sound style",
         var2,
         var3 + 250.0F,
         13.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var6.text(
         dev.uwuclient.er.o.y.REGULAR,
         STYLES.length + " recordings",
         var2 + var4,
         var3 + 250.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.cards(var1, var6, var9, var7);
   }

   private void stage(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, w.s var6, int var7) {
      var1.roundRectGradient(var2, var3, var4, var5, 16.0F, 90.0F, B0.m32(-14936784), B0.m32(-16053996));
      var1.pushClip(var2 + 1.0F, var3 + 1.0F, var4 - 2.0F, var5 - 2.0F, 15.0F);
      var1.glowCircle(var2 + var4 / 2.0F, var3 + var5 * 0.3F, var4 * 0.2F, 150.0F, dev.uwuclient.er.v.withAlpha(var6.glow, 0.11F));
      var1.glowCircle(var2 + var4 / 2.0F, var3 - 10.0F, var4 * 0.12F, 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F));
      var1.popClip();
      var1.roundRectOutlineGradient(
         var2,
         var3,
         var4,
         var5,
         16.0F,
         1.0F,
         90.0F,
         dev.uwuclient.er.v.withAlpha(B0.m32(-3826187), 0.24F),
         dev.uwuclient.er.v.withAlpha(B0.m32(-3826187), 0.08F)
      );
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "0" + (var7 + 1) + " / " + STYLES[var7].label.toUpperCase(Locale.ROOT),
         var2 + 16.0F,
         var3 + 18.0F,
         8.6F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.06F
      );
      String var8 = "Type or click to listen";
      float var9 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var8, 9.5F) + 36.0F;
      float var10 = var2 + var4 - 14.0F - var9;
      float var11 = var3 + 8.0F;
      var1.roundRect(var10, var11, var9, 22.0F, 7.0F, 318767103);
      var1.roundRectOutline(var10, var11, var9, 22.0F, 7.0F, 1.0F, 486539263);
      var1.icon("keyboard", var10 + 14.0F, var11 + 11.0F, 11.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, var6.glow, 0.55F));
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var8,
         var10 + 26.0F,
         var11 + 11.0F,
         9.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (this.module.keyboardVolume.floatValue() <= 0.001F) {
         String var12 = "Muted  ·  raise Keyboard volume to listen";
         float var13 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var12, 9.5F) + 34.0F;
         float var14 = var2 + var4 / 2.0F - var13 / 2.0F;
         float var15 = var3 + var5 - 30.0F;
         var1.roundRect(var14, var15, var13, 22.0F, 11.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16053996), 0.8F));
         var1.roundRectOutline(var14, var15, var13, 22.0F, 11.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-867718, 0.35F));
         var1.icon("volume-x", var14 + 14.0F, var15 + 11.0F, 11.0F, -867718);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var12,
            var14 + 25.0F,
            var15 + 11.0F,
            9.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void desk(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6, w.s var7, long var8) {
      float var10 = Math.min((var5 - 52.0F) / 18.85F, 31.0F);
      this.unit = var10;
      float var11 = 15.9F * var10;
      float var12 = 4.9F * var10;
      float var13 = var11 + 0.95F * var10 + 2.0F * var10;
      float var14 = var3 + (var5 - var13) / 2.0F;
      float var15 = var4 + 38.0F + (var6 - 38.0F - 22.0F - var12) / 2.0F;
      this.board(var1, var2, var14, var15, var11, var12, var10, var7, var8);
      this.mouseW = 2.0F * var10;
      this.mouseH = 3.55F * var10;
      this.mouseX = var14 + var11 + 0.95F * var10;
      this.mouseY = var15 + (var12 - this.mouseH) / 2.0F + 0.25F * var10;
      this.mouse(var1, var2, this.mouseX, this.mouseY, this.mouseW, this.mouseH, var10, var7, var8);
   }

   private void board(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6, float var7, w.s var8, long var9) {
      float var11 = 0.42F * var7;
      float var12 = 0.2F * var7;
      var2.push();
      var2.translate(var3 + var5 / 2.0F, var4 + var6 + var12 * 0.6F);
      var2.scale(1.0F, 0.16F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.5F, 60.0F, -1342177280);
      var2.pop();
      var2.shadow(var3, var4, var5, var6 + var12, var11, 28.0F, 0.0F, 0.0F, 12.0F, -1979711488);
      var2.roundRect(var3, var4 + var12, var5, var6, var11, dev.uwuclient.er.v.shade(var8.shell, -0.34F));
      var2.roundRectGradient(var3, var4, var5, var6, var11, 90.0F, dev.uwuclient.er.v.shade(var8.shell, 0.07F), dev.uwuclient.er.v.shade(var8.shell, -0.09F));
      var2.roundRectOutlineGradient(
         var3, var4, var5, var6, var11, 1.0F, 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.42F), dev.uwuclient.er.v.withAlpha(-1, 0.02F)
      );
      float var13 = 0.45F * var7;
      var2.roundRect(
         var3 + var13 - 0.13F * var7,
         var4 + var13 - 0.13F * var7,
         var5 - var13 * 2.0F + 0.26F * var7,
         var6 - var13 * 2.0F + 0.26F * var7,
         0.2F * var7,
         dev.uwuclient.er.v.shade(var8.shell, -0.22F)
      );
      float var14 = 0.085F * var7;
      int var15 = 0;

      for (int var16 = 0; var16 < BOARD.length; var16++) {
         float var17 = var3 + var13;
         float var18 = var4 + var13 + var16 * var7;

         for (w.q var22 : BOARD[var16]) {
            float var23 = var22.units() * var7;
            this.capX[var15] = var17 + var14 / 2.0F;
            this.capY[var15] = var18 + var14 / 2.0F;
            this.capW[var15] = var23 - var14;
            this.capH[var15] = var7 - var14;
            boolean var24 = this.interactive
               && var1.hover(this.capHovers[var15], this.capX[var15], this.capY[var15], this.capW[var15], this.capH[var15], dev.uwuclient.e7.e.s.a.HAND);
            float var25 = this.capHovers[var15].target(var24 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
            long var26 = this.module.lastPress(var22.key());
            if (var26 != 0L && var26 != this.capSeen[var15]) {
               if (this.capSeen[var15] != 0L || var9 - var26 < 400000000L) {
                  this.stroke(var15, var22, var8, var26);
               }

               this.capSeen[var15] = var26;
            }

            boolean var28 = var9 < this.capPressedUntil[var15] || this.module.physicallyDown(var22.key());
            float var29 = this.capPresses[var15].target(var28 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
            int var30 = var22.role() == 2 ? var8.accent : (var22.role() == 1 ? var8.mod : var8.alpha);
            int var31 = var22.role() == 2 ? var8.accentLegend : var8.legend;
            float var32 = Math.max(0.0F, 1.0F - (float)(var9 - this.capSeenOrClick(var15)) / 2.6E8F);
            keycap(var2, this.capX[var15], this.capY[var15], this.capW[var15], this.capH[var15], var7, var22, var30, var31, var25, var29, var32, var8.glow);
            var17 += var23;
            var15++;
         }
      }
   }

   private long capSeenOrClick(int var1) {
      return Math.max(this.capSeen[var1], this.capPressedUntil[var1] - 140000000L);
   }

   private static void keycap(
      dev.uwuclient.er.w var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      w.q var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      int var12
   ) {
      float var13 = Math.clamp(var10, 0.0F, 1.2F) * 0.075F * var5;
      float var14 = 0.17F * var5;
      var0.shadow(var1, var2 + 0.06F * var5, var3, var4, var14, 0.3F * var5, 0.0F, 0.0F, 0.05F * var5, 1073741824);
      var0.roundRectGradient(
         var1, var2 + var13 * 0.45F, var3, var4 - var13 * 0.45F, var14, 90.0F, dev.uwuclient.er.v.shade(var7, -0.15F), dev.uwuclient.er.v.shade(var7, -0.34F)
      );
      float var15 = 0.105F * var5;
      float var16 = 0.05F * var5;
      float var17 = 0.2F * var5;
      float var18 = var1 + var15;
      float var19 = var2 + var16 + var13;
      float var20 = var3 - var15 * 2.0F;
      float var21 = var4 - var16 - var17;
      var0.roundRectGradient(
         var18,
         var19,
         var20,
         var21,
         var14 * 0.78F,
         90.0F,
         dev.uwuclient.er.v.shade(var7, 0.12F + var9 * 0.06F),
         dev.uwuclient.er.v.shade(var7, -0.035F + var9 * 0.05F)
      );
      var0.roundRectOutlineGradient(
         var18, var19, var20, var21, var14 * 0.78F, 0.8F, 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.38F), dev.uwuclient.er.v.withAlpha(-1, 0.0F)
      );
      if (var11 > 0.01F) {
         var0.glow(var18, var19, var20, var21, var14, 0.5F * var5, dev.uwuclient.er.v.withAlpha(var12, 0.5F * var11));
      }

      if (var6.key() == 32) {
         var0.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "uwuclient",
            var18 + var20 / 2.0F,
            var19 + var21 / 2.0F,
            0.25F * var5,
            dev.uwuclient.er.v.withAlpha(var8, 0.42F),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE,
            0.18F
         );
      } else if (!var6.label().isEmpty()) {
         float var22 = var6.label().length() > 1 ? 0.25F * var5 : 0.32F * var5;
         var0.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6.label(),
            var18 + var20 / 2.0F,
            var19 + var21 / 2.0F,
            var22,
            var8,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void mouse(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6, float var7, w.s var8, long var9) {
      float var11 = var6 * 0.42F;
      float[] var12 = new float[3];

      for (int var13 = 0; var13 < 3; var13++) {
         float[] var14 = this.buttonArea(var13);
         boolean var15 = this.interactive && var1.hover(this.buttonHovers[var13], var14[0], var14[1], var14[2], var14[3], dev.uwuclient.e7.e.s.a.HAND);
         var12[var13] = this.buttonHovers[var13].target(var15 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         long var16 = this.module.lastClick(var13);
         if (var16 != 0L && var16 != this.buttonSeen[var13]) {
            if (this.buttonSeen[var13] != 0L) {
               this.ripple(var14[0] + var14[2] / 2.0F, var14[1] + var14[3] / 2.0F, var7 * 1.4F, var8.glow, var16);
            }

            this.buttonSeen[var13] = var16;
         }
      }

      float[] var30 = new float[3];

      for (int var31 = 0; var31 < 3; var31++) {
         boolean var33 = var9 < this.buttonPressedUntil[var31] || this.module.buttonDown(var31);
         var30[var31] = this.buttonPresses[var31].target(var33 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      }

      long var32 = this.module.lastScroll();
      if (var32 != 0L && var32 != this.scrollSeen) {
         if (this.scrollSeen != 0L) {
            this.wheel.target(this.wheel.target() - this.module.scrollDirection() * 0.34F);
         }

         this.scrollSeen = var32;
      }

      float var34 = this.wheel.update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var17 = var5 / 2.0F;
      float var18 = 0.16F * var7;
      int var19 = var8.alpha;
      var2.push();
      var2.translate(var3 + var5 / 2.0F, var4 + var6 + var18 * 0.7F);
      var2.scale(1.0F, 0.2F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.62F, 30.0F, -1610612736);
      var2.pop();
      var2.shadow(var3, var4, var5, var6 + var18, var17, 22.0F, 0.0F, 0.0F, 10.0F, Integer.MIN_VALUE);
      var2.roundRect(var3, var4 + var18, var5, var6, var17, dev.uwuclient.er.v.shade(var8.shell, -0.34F));
      var2.roundRectGradient(var3, var4, var5, var6, var17, 90.0F, dev.uwuclient.er.v.shade(var19, 0.08F), dev.uwuclient.er.v.shade(var19, -0.12F));
      var2.pushClip(var3, var4, var5, var6, var17);
      int var20 = dev.uwuclient.er.v.shade(var19, -0.42F);

      for (int var21 = 0; var21 < 2; var21++) {
         float var22 = Math.clamp(var30[var21], 0.0F, 1.0F) * 0.34F + var12[var21] * 0.06F;
         if (var22 > 0.005F) {
            var2.rect(var3 + var21 * var5 / 2.0F, var4, var5 / 2.0F, var11, dev.uwuclient.er.v.withAlpha(var20, var22));
         }
      }

      var2.popClip();
      int var35 = dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var19, -0.45F), 0.8F);
      var2.line(var3 + var5 / 2.0F, var4 + 1.0F, var3 + var5 / 2.0F, var4 + var11, 0.9F, var35);
      var2.line(var3 + var5 * 0.07F, var4 + var11, var3 + var5 * 0.93F, var4 + var11, 0.9F, var35);
      float var36 = var5 * 0.17F;
      float var23 = var11 * 0.42F;
      float var24 = var3 + var5 / 2.0F - var36 / 2.0F;
      float var25 = var4 + var11 * 0.22F + Math.clamp(var30[2], 0.0F, 1.0F) * 0.04F * var7;
      var2.roundRect(var24 - 1.6F, var25 - 1.6F, var36 + 3.2F, var23 + 3.2F, var36 / 2.0F + 1.6F, dev.uwuclient.er.v.shade(var19, -0.5F));
      var2.roundRectGradient(
         var24,
         var25,
         var36,
         var23,
         var36 / 2.0F,
         90.0F,
         dev.uwuclient.er.v.shade(var8.accent, 0.18F + var12[2] * 0.1F),
         dev.uwuclient.er.v.shade(var8.accent, -0.2F)
      );
      var2.pushClip(var24, var25, var36, var23, var36 / 2.0F);
      float var26 = var23 / 3.2F;
      float var27 = (var34 * var23 % var26 + var26) % var26;

      for (int var28 = -1; var28 < 5; var28++) {
         float var29 = var25 + var28 * var26 + var27;
         var2.line(var24 + 1.0F, var29, var24 + var36 - 1.0F, var29, 0.8F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var8.accent, -0.45F), 0.55F));
      }

      var2.popClip();
      var2.roundRectOutlineGradient(
         var3, var4, var5, var6, var17, 1.0F, 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.45F), dev.uwuclient.er.v.withAlpha(-1, 0.02F)
      );

      for (int var37 = 0; var37 < 2; var37++) {
         float var38 = Math.max(0.0F, 1.0F - (float)(var9 - Math.max(this.buttonSeen[var37], this.buttonPressedUntil[var37] - 140000000L)) / 2.6E8F);
         if (var38 > 0.01F) {
            var2.pushClip(var3, var4, var5, var6, var17);
            var2.glow(
               var3 + var37 * var5 / 2.0F + 2.0F,
               var4 + 2.0F,
               var5 / 2.0F - 4.0F,
               var11 - 4.0F,
               6.0F,
               0.5F * var7,
               dev.uwuclient.er.v.withAlpha(var8.glow, 0.35F * var38)
            );
            var2.popClip();
         }
      }
   }

   private float[] buttonArea(int var1) {
      float var2 = this.mouseH * 0.42F;
      if (var1 == 2) {
         float var3 = this.mouseW * 0.34F;
         return new float[]{this.mouseX + this.mouseW / 2.0F - var3 / 2.0F, this.mouseY + var2 * 0.12F, var3, var2 * 0.62F};
      } else {
         return new float[]{this.mouseX + var1 * this.mouseW / 2.0F, this.mouseY, this.mouseW / 2.0F, var2};
      }
   }

   private void cards(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, int var3, long var4) {
      float var6 = (this.w - 30.0F) / 4.0F;

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = this.x + var7 * (var6 + 10.0F);
         float var9 = this.y + 268.0F;
         w.s var10 = COLORWAYS[var7];
         boolean var11 = var7 == var3;
         boolean var12 = this.interactive && var1.hover(this.cardHovers[var7], var8, var9, var6, 82.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var13 = this.cardHovers[var7].target(var12 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         int var14 = var10.glow;
         var2.roundRect(var8, var9, var6, 82.0F, 12.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), var14, (var11 ? 0.1F : 0.025F) + var13 * 0.04F));
         var2.roundRectOutline(var8, var9, var6, 82.0F, 12.0F, var11 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(var14, var11 ? 0.72F : 0.12F + var13 * 0.2F));
         swatch(var2, var8 + 14.0F, var9 + 13.0F, var10.alpha, var10.legend);
         swatch(var2, var8 + 30.0F, var9 + 13.0F, var10.accent, var10.accentLegend);
         if (var11) {
            var2.circle(var8 + var6 - 15.0F, var9 + 20.0F, 6.0F, var14);
            var2.icon("check", var8 + var6 - 15.0F, var9 + 20.0F, 8.5F, dev.uwuclient.e7.w.BG_1);
         }

         float var15 = Math.clamp((float)(var4 - this.cardPlayed[var7]) / 7.0E8F, 0.0F, 1.0F);
         wave(
            var2,
            var7,
            var8 + 52.0F,
            var9 + 20.0F,
            var6 - 52.0F - (var11 ? 30 : 14),
            7.0F,
            var14,
            var11 ? 0.85F : 0.45F + var13 * 0.25F,
            this.cardPlayed[var7] == 0L ? 1.0F : var15
         );
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            STYLES[var7].label,
            var8 + 14.0F,
            var9 + 48.0F,
            12.5F,
            var11 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            STYLES[var7].description,
            var8 + 14.0F,
            var9 + 66.0F,
            10.5F,
            var6 - 24.0F,
            var11 ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, var14, 0.35F) : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private static void swatch(dev.uwuclient.er.w var0, float var1, float var2, int var3, int var4) {
      var0.roundRect(var1, var2 + 2.0F, 14.0F, 14.0F, 4.0F, dev.uwuclient.er.v.shade(var3, -0.35F));
      var0.roundRectGradient(var1, var2, 14.0F, 13.0F, 4.0F, 90.0F, dev.uwuclient.er.v.shade(var3, 0.1F), dev.uwuclient.er.v.shade(var3, -0.05F));
      var0.roundRectOutline(var1, var2, 14.0F, 13.0F, 4.0F, 0.8F, dev.uwuclient.er.v.withAlpha(-1, 0.25F));
      var0.circle(var1 + 7.0F, var2 + 6.5F, 1.4F, dev.uwuclient.er.v.withAlpha(var4, 0.7F));
   }

   private static void wave(dev.uwuclient.er.w var0, int var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      if (!(var4 <= 10.0F)) {
         byte var9 = 40;
         float var10 = 1.0F + 0.45F * (1.0F - var8) * (var8 < 1.0F ? 1 : 0);
         float var11 = var2;
         float var12 = var3;

         for (int var13 = 0; var13 <= var9; var13++) {
            float var14 = (float)var13 / var9;
            float var15 = var2 + var4 * var14;
            float var16 = var3 - signature(var1, var14) * var5 * var10;
            if (var13 > 0) {
               boolean var17 = var8 < 1.0F && var14 <= var8;
               var0.line(var11, var12, var15, var16, var17 ? 1.6F : 1.2F, dev.uwuclient.er.v.withAlpha(var6, var17 ? Math.min(1.0F, var7 + 0.3F) : var7));
            }

            var11 = var15;
            var12 = var16;
         }
      }
   }

   private static float signature(int var0, float var1) {
      float var2 = Math.clamp(var1 / 0.06F, 0.0F, 1.0F);
      double var3 = Math.PI * 2;

      return var2
         * switch (var0) {
            case 0 -> (float)(Math.sin(var3 * 3.4 * var1) * Math.exp(-4.2 * var1));
            case 1 -> (float)(
               Math.sin(var3 * 9.0 * var1) * Math.exp(-10.0F * var1)
                  + (var1 > 0.46 ? 0.62 * Math.sin(var3 * 9.0 * (var1 - 0.46)) * Math.exp(-11.0 * (var1 - 0.46)) : 0.0)
            );
            case 2 -> (float)(Math.sin(var3 * 1.9 * var1) * Math.exp(-2.5 * var1));
            default -> (float)(0.8 * Math.sin(var3 * 2.7 * var1) * Math.exp(-3.2 * var1) + 0.28 * Math.sin(var3 * 5.4 * var1) * Math.exp(-5.0F * var1));
         };
   }

   private void stroke(int var1, w.q var2, w.s var3, long var4) {
      this.ripple(
         this.capX[var1] + this.capW[var1] / 2.0F, this.capY[var1] + this.capH[var1] / 2.0F, this.unit * (var2.units() > 2.0F ? 1.9F : 1.35F), var3.glow, var4
      );
      this.cardPlayed[this.module.style().ordinal()] = var4;
   }

   private void ripple(float var1, float var2, float var3, int var4, long var5) {
      if (this.ripples.size() >= 24) {
         this.ripples.removeFirst();
      }

      this.ripples.add(new w.d(var1, var2, var3, var4, var5));
   }

   private void drawRipples(dev.uwuclient.er.w var1, long var2) {
      this.ripples.removeIf(var2x -> var2 - var2x.born() > 620000000L);

      for (w.d var5 : this.ripples) {
         float var6 = Math.clamp((float)(var2 - var5.born()) / 6.2E8F, 0.0F, 1.0F);
         float var7 = 1.0F - (1.0F - var6) * (1.0F - var6) * (1.0F - var6);
         float var8 = (1.0F - var6) * (1.0F - var6);
         var1.ring(var5.x(), var5.y(), var5.size() * (0.35F + 0.9F * var7), 1.6F - var6, dev.uwuclient.er.v.withAlpha(var5.color(), 0.55F * var8));
         if (var6 < 0.4F) {
            var1.glowCircle(
               var5.x(), var5.y(), var5.size() * 0.25F, var5.size() * 0.6F, dev.uwuclient.er.v.withAlpha(var5.color(), 0.22F * (1.0F - var6 / 0.4F))
            );
         }
      }
   }

   private int hit(float var1, float var2) {
      if (!this.interactive) {
         return Integer.MIN_VALUE;
      } else {
         float var3 = (this.w - 30.0F) / 4.0F;

         for (int var4 = 0; var4 < 4; var4++) {
            if (inside(var1, var2, this.x + var4 * (var3 + 10.0F), this.y + 268.0F, var3, 82.0F)) {
               return var4;
            }
         }

         for (int var9 = 0; var9 < CAPS; var9++) {
            if (inside(var1, var2, this.capX[var9], this.capY[var9], this.capW[var9], this.capH[var9])) {
               return 10 + var9;
            }
         }

         for (int var7 : new int[]{2, 0, 1}) {
            float[] var8 = this.buttonArea(var7);
            if (inside(var1, var2, var8[0], var8[1], var8[2], var8[3])) {
               return -1 - var7;
            }
         }

         return Integer.MIN_VALUE;
      }
   }

   public boolean contains(float var1, float var2) {
      return this.hit(var1, var2) != Integer.MIN_VALUE;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      int var4 = this.hit(var1, var2);
      if (var3 == 0 && var4 != Integer.MIN_VALUE) {
         long var5 = System.nanoTime();
         if (var4 < 0) {
            int var10 = -1 - var4;
            this.module.previewMouse(var10);
            this.buttonPressedUntil[var10] = var5 + 140000000L;
            float[] var11 = this.buttonArea(var10);
            this.ripple(var11[0] + var11[2] / 2.0F, var11[1] + var11[3] / 2.0F, this.unit * 1.4F, COLORWAYS[this.module.style().ordinal()].glow, var5);
            if (var10 == 2) {
               this.wheel.target(this.wheel.target() + 0.34F);
            }

            return true;
         } else {
            if (var4 < 10) {
               this.module.soundStyle.set(STYLES[var4].label);
               var4 = 10 + this.indexOf(65);
            }

            int var8 = var4 - 10;
            w.q var9 = this.cap(var8);
            w.s var7 = COLORWAYS[this.module.style().ordinal()];
            this.module.preview(this.module.style(), var9.key());
            this.capPressedUntil[var8] = var5 + 140000000L;
            this.stroke(var8, var9, var7, var5);
            return true;
         }
      } else {
         return false;
      }
   }

   private w.q cap(int var1) {
      for (w.q[] var5 : BOARD) {
         if (var1 < var5.length) {
            return var5[var1];
         }

         var1 -= var5.length;
      }

      return BOARD[0][0];
   }

   private int indexOf(int var1) {
      int var2 = 0;

      for (w.q[] var6 : BOARD) {
         for (w.q var10 : var6) {
            if (var10.key() == var1) {
               return var2;
            }

            var2++;
         }
      }

      return 0;
   }

   private static boolean inside(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var0 >= var2 && var0 < var2 + var4 && var1 >= var3 && var1 < var3 + var5;
   }

   private static w.q[][] board() {
      ArrayList<w.q> var0 = new ArrayList<>();
      ArrayList<w.q> var1 = new ArrayList<>();
      ArrayList<w.q> var2 = new ArrayList<>();
      ArrayList<w.q> var3 = new ArrayList<>();
      var0.add(new w.q("Tab", 1.5F, 258, 1));

      for (char var7 : "QWERTYUIOP".toCharArray()) {
         var0.add(letter(var7));
      }

      var0.add(new w.q("[", 1.0F, 91, 0));
      var0.add(new w.q("]", 1.0F, 93, 0));
      var0.add(new w.q("\\", 1.5F, 92, 1));
      var1.add(new w.q("Caps", 1.75F, 280, 1));

      for (char var14 : "ASDFGHJKL".toCharArray()) {
         var1.add(letter(var14));
      }

      var1.add(new w.q(";", 1.0F, 59, 0));
      var1.add(new w.q("'", 1.0F, 39, 0));
      var1.add(new w.q("Enter", 2.25F, 257, 2));
      var2.add(new w.q("Shift", 2.25F, 340, 1));

      for (char var15 : "ZXCVBNM".toCharArray()) {
         var2.add(letter(var15));
      }

      var2.add(new w.q(",", 1.0F, 44, 0));
      var2.add(new w.q(".", 1.0F, 46, 0));
      var2.add(new w.q("/", 1.0F, 47, 0));
      var2.add(new w.q("Shift", 2.75F, 344, 1));
      var3.add(new w.q("Ctrl", 1.5F, 341, 1));
      var3.add(new w.q("Alt", 1.5F, 342, 1));
      var3.add(new w.q("", 9.0F, 32, 0));
      var3.add(new w.q("Alt", 1.5F, 346, 1));
      var3.add(new w.q("Ctrl", 1.5F, 345, 1));
      return new w.q[][]{var0.toArray(w.q[]::new), var1.toArray(w.q[]::new), var2.toArray(w.q[]::new), var3.toArray(w.q[]::new)};
   }

   private static w.q letter(char var0) {
      return new w.q(String.valueOf(var0), 1.0F, 65 + (var0 - 'A'), 0);
   }

   private static int count() {
      int var0 = 0;

      for (w.q[] var4 : BOARD) {
         var0 += var4.length;
      }

      return var0;
   }

   private record d(float x, float y, float size, int color, long born) {
   }

   private record q(String label, float units, int key, int role) {
   }

   private record s(int alpha, int mod, int accent, int legend, int accentLegend, int shell, int glow) {
      w.s mix(w.s var1, float var2) {
         return new w.s(
            dev.uwuclient.er.v.lerp(this.alpha, var1.alpha, var2),
            dev.uwuclient.er.v.lerp(this.mod, var1.mod, var2),
            dev.uwuclient.er.v.lerp(this.accent, var1.accent, var2),
            dev.uwuclient.er.v.lerp(this.legend, var1.legend, var2),
            dev.uwuclient.er.v.lerp(this.accentLegend, var1.accentLegend, var2),
            dev.uwuclient.er.v.lerp(this.shell, var1.shell, var2),
            dev.uwuclient.er.v.lerp(this.glow, var1.glow, var2)
         );
      }
   }
}
