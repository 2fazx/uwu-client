package dev.uwuclient.e;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import org.joml.Matrix3x2f;

final class y {
   static final float HINT = 29.44F;
   static final float APPEAR = 0.46F;
   static final float STAGGER = 0.055F;
   static final float FLASH = 0.5F;
   static final float LEAVE = 0.6F;
   static final float LEAVE_STAGGER = 0.045F;
   static final float RISE = 0.34F;
   static final float RISE_STAGGER = 0.02F;
   static final float RISE_DEPTH = 0.62F;
   static final float FOOT = 0.06F;
   static final float ROLL = 1.1F;
   static final float ROLL_TIME = 0.3F;
   static final float BREAK = 0.52F;
   static final float BREAK_STAGGER = 0.04F;
   static final float PASSED = 0.6F;
   static final float PREVIOUS_WORD = 0.72F;
   static final float GHOST_LEAVE = 0.3F;
   static final float GHOST_STAGGER = 0.02F;
   static final int REST = -2699789;
   static final int WHITE = -263681;
   static final int SHADE = -16317425;
   private static final float EM = 64.0F;

   private y() {
   }

   static float leaveTime(t.s<?> var0) {
      int var1 = Math.max(3, var0.item.words.length);
      return var0.ghost ? 0.3F + var1 * 0.02F : 0.6F + var1 * 0.045F;
   }

   static float breakTime(d.q<?> var0) {
      return (0.52F + Math.max(0, var0.letters().length - 1) * 0.04F) * (var0.passed ? 0.6F : 1.0F);
   }

   static float standHeight(d.q<?> var0) {
      return 0.06F + var0.inkBelow() + var0.inkAbove();
   }

   static float presence(t.s<?> var0, double var1, float var3, y.p var4) {
      t.y var5 = var0.item;
      float var6 = Float.isNaN(var0.replay) ? var0.born : var0.replay;
      boolean var7 = var4.wholeLine || var5.kind == t.q.MESSAGE;
      float var8 = 0.0F;

      for (int var9 = 0; var9 < var5.words.length; var9++) {
         float var10 = reveal(var0, var9, var1, var3, var6, var7);
         var8 = Math.max(var8, ease(var10) * (1.0F - smooth(leave(var0, var9, var3))));
      }

      return var8 * var0.role;
   }

   static float presence(d.q<?> var0, float var1) {
      float var2 = ease((var1 - var0.born) / (0.34F + 0.5F * var0.letters().length * 0.02F));
      float var3 = var0.leaving() ? smooth((var1 - var0.leaving) / (var0.passed ? breakTime(var0) : 0.3F)) : 0.0F;
      return var2 * (1.0F - var3) * (0.72F + 0.27999997F * var0.role);
   }

   static void draw(w var0, t.s<?> var1, double var2, float var4, y.p var5) {
      B0.m35();

      try {
         words(var0, var1, var2, var4, var5);
      } finally {
         B0.m36();
      }
   }

   private static void words(w var0, t.s<?> var1, double var2, float var4, y.p var5) {
      t.y var6 = var1.item;
      boolean var7 = var6.kind == t.q.MESSAGE;
      boolean var8 = var5.wholeLine || var7;
      float var9 = -var6.height * 64.0F / 2.0F;
      float var10 = 69.12F;
      float var11 = Float.isNaN(var1.replay) ? var1.born : var1.replay;
      boolean var12 = var1.rank == 0 && !var1.leaving();
      float var13 = var5.wholeLine && var6.line != null ? B0.m433(var6.line, var6.end, (long)var2) : Float.MAX_VALUE;
      float var14 = emPixels(var0);
      float var15 = 0.01F * var14;
      float var16 = 0.1F * var14;
      float var17 = 0.02F * var14;
      float var18 = 0.09F * var14;
      int var19 = v.lerp(var5.accent, -1, 0.4F);

      for (int var20 = 0; var20 < var6.rows.length; var20++) {
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 0.0F;

         for (int var24 = 0; var24 < var6.words.length; var24++) {
            if (var6.wordRow[var24] == var20) {
               float var25 = ease(reveal(var1, var24, var2, var4, var11, var8));
               float var26 = smooth(leave(var1, var24, var4));
               float var27 = var25 * (1.0F - var26);
               if (var27 > 0.002F) {
                  var21 = Math.max(var21, var6.wordX[var24] + var6.wordWidth[var24] * var25);
                  var22 = Math.max(var22, var27);
                  var23 = Math.max(var23, var27 * wordLit(var6, var24, var13));
               }
            }
         }

         if (!(var22 <= 0.002F)) {
            float var42 = -var6.rowWidth[var20] / 2.0F;
            float var44 = var9 + (var20 + 0.5F) * var10;
            float var46 = var5.alpha * var1.role * var22;
            var0.shadow(
               var42 - 11.52F,
               var44 - 32.0F,
               var21 + 23.04F,
               64.0F,
               32.0F,
               44.8F,
               v.withAlpha(B0.m32(-16317425), 0.2F * var5.shade * (1.0F - 0.6F * var5.dark) * var46)
            );
            if (var5.glow && var12) {
               var0.glow(
                  var42 - 6.4F, var44 - 21.76F, var21 + 12.8F, 43.52F, 21.76F, 57.6F, v.withAlpha(var5.accent, (0.1F + 0.22F * var5.dark) * var46 * var23)
               );
            }
         }
      }

      for (int var35 = 0; var35 < var6.words.length; var35++) {
         float var37 = reveal(var1, var35, var2, var4, var11, var8);
         if (!(var37 <= 0.0F)) {
            float var39 = ease(var37);
            float var41 = smooth(leave(var1, var35, var4));
            float var43 = var5.alpha * var1.role * var39 * (1.0F - var41);
            if (!(var43 <= 0.002F)) {
               int var45 = var6.wordRow[var35];
               float var47 = -var6.rowWidth[var45] / 2.0F + var6.wordX[var35] - (1.0F - var39) * 0.32F * 64.0F + var41 * 0.16F * 64.0F;
               float var48 = var9 + (var45 + 0.5F) * var10 - (1.0F - var39) * 0.1F * 64.0F - var41 * 0.06F * 64.0F;
               String var28 = var6.words[var35];
               float var29 = wordLit(var6, var35, var13);
               float var30 = var37 * 0.46F;
               float var31 = var8 ? 0.0F : (float)Math.exp(-var30 / 0.5F * 2.2F) * (1.0F - var41);
               float var32 = (var5.sky ? 0.3F : 0.42F) * var5.shade * (1.0F - 0.5F * var5.dark) * var43;
               var0.textGlow(
                  t.FONT,
                  var28,
                  var47,
                  var48 + (var5.sky ? 0.02F : 0.04F) * 64.0F,
                  64.0F,
                  v.withAlpha(B0.m32(-16317425), var32),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE,
                  0.0F,
                  var15,
                  var16
               );
               if (var5.glow) {
                  float var33 = (var12 ? 0.3F + 0.25F * var5.dark + 0.55F * var31 : 0.1F) * Math.max(var29, var31);
                  if (var33 > 0.01F) {
                     var0.textGlow(
                        t.FONT,
                        var28,
                        var47,
                        var48,
                        64.0F,
                        v.withAlpha(var19, var33 * var43),
                        dev.uwuclient.er.o.b.LEFT,
                        dev.uwuclient.er.o.z.MIDDLE,
                        0.0F,
                        var17,
                        var18
                     );
                  }
               }

               int var49 = v.lerp(B0.m32(-2699789), B0.m32(-263681), Math.min(1.0F, 0.25F + var1.role));
               if (var5.wholeLine && !var7 && var29 < 1.0F && var6.line != null) {
                  float var34 = sweepX(var28, var13 - var6.wordChar[var35], var47);
                  var0.textSweep(
                     t.FONT,
                     var28,
                     var47,
                     var48,
                     64.0F,
                     v.withAlpha(var49, var43),
                     v.withAlpha(B0.m32(-2699789), 0.62F * var43),
                     var34,
                     32.0F,
                     dev.uwuclient.er.o.b.LEFT,
                     dev.uwuclient.er.o.z.MIDDLE,
                     0.0F
                  );
               } else {
                  var0.text(
                     t.FONT,
                     var28,
                     var47,
                     var48,
                     64.0F,
                     v.withAlpha(v.lerp(var49, -1, var31 * 0.6F), var43),
                     dev.uwuclient.er.o.b.LEFT,
                     dev.uwuclient.er.o.z.MIDDLE,
                     0.0F
                  );
               }
            }
         }
      }

      if (var6.hint != null) {
         float var36 = clamp01((var4 - var11 - (var6.words.length * 0.055F + 0.2F)) / 0.46F);
         float var38 = var5.alpha * var1.role * ease(var36) * (1.0F - smooth(leave(var1, var6.words.length, var4)));
         if (var38 > 0.002F) {
            float var40 = var9 + var6.rows.length * var10 + 21.76F - (1.0F - ease(var36)) * 0.08F * 64.0F;
            var0.textGlow(
               dev.uwuclient.er.o.y.MEDIUM,
               var6.hint,
               -(1.0F - ease(var36)) * 0.2F * 64.0F,
               var40 + 1.92F,
               29.44F,
               v.withAlpha(B0.m32(-16317425), 0.6F * var5.shade * var38),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE,
               0.0F,
               var15 * 0.6F,
               var16 * 0.6F
            );
            var0.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var6.hint,
               -(1.0F - ease(var36)) * 0.2F * 64.0F,
               var40,
               29.44F,
               v.withAlpha(B0.m32(-3884060), var38),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE,
               0.0F
            );
         }
      }
   }

   static void stand(w var0, d.q<?> var1, float var2, y.p var3) {
      B0.m35();

      try {
         String[] var4 = var1.letters();
         int var5 = var4.length;
         float var6 = Math.max(0.0F, var2 - var1.born);
         float var7 = var1.leaving() ? var2 - var1.leaving : -1.0F;
         float var8 = -var1.width() / 2.0F;
         float var9 = -(0.06F + var1.inkBelow()) * 64.0F;
         float var10 = emPixels(var0);
         float var11 = (float)Math.exp(-var6 / 0.5F * 2.2F);
         int var12 = v.lerp(var3.accent, -1, 0.4F);
         float var13 = var3.alpha * (0.72F + 0.27999997F * var1.role);
         int var14 = v.lerp(B0.m32(-2699789), v.lerp(B0.m32(-263681), -1, var11 * 0.6F), 0.3F + 0.7F * var1.role);
         int var15 = B0.m32(-16317425);
         float var16 = 0.45F * var3.shade * (1.0F - 0.5F * var3.dark);
         float var17 = var3.glow ? (0.3F + 0.25F * var3.dark) * (0.45F + 0.55F * var1.role) + 0.55F * var11 : 0.0F;
         var0.pushClip(-4096.0F, -4096.0F, 8192.0F, 4096.0F);
         if (var7 < 0.0F && var6 >= 0.34F + (var5 - 1) * 0.02F) {
            String var39 = var1.text();
            var0.textGlow(
               t.FONT,
               var39,
               var8,
               var9 + 2.56F,
               64.0F,
               v.withAlpha(var15, var16 * var13),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.BASELINE,
               0.0F,
               0.01F * var10,
               0.1F * var10
            );
            if (var17 > 0.01F) {
               var0.textGlow(
                  t.FONT,
                  var39,
                  var8,
                  var9,
                  64.0F,
                  v.withAlpha(var12, var17 * var13),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.BASELINE,
                  0.0F,
                  0.02F * var10,
                  0.09F * var10
               );
            }

            var0.text(t.FONT, var39, var8, var9, 64.0F, v.withAlpha(var14, var13), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.BASELINE, 0.0F);
         } else {
            float var18 = t.FONT.capHeight * 64.0F / 2.0F;
            int var19 = var3.glow ? var12 : B0.m32(-263681);
            float var20 = !(var7 < 0.0F) && !var1.passed ? 70.4F * cubicOut(var7 / 0.3F) : 0.0F;
            float var21 = var1.passed ? 0.6F : 1.0F;

            for (int var22 = 0; var22 < var5; var22++) {
               float var23 = clamp01((var6 - var22 * 0.02F) / 0.34F);
               if (!(var23 <= 0.0F)) {
                  int var24 = var1.side < 0 ? var22 : var5 - 1 - var22;
                  float var25 = var7 < 0.0F ? 0.0F : clamp01((var7 - var24 * 0.04F * var21) / (0.52F * var21));
                  float var26 = var13 * smooth(var23 * 2.5F);
                  float var27 = var26 * (1.0F - smooth(var25 * 1.3F));
                  float var28 = var26 * (float)Math.sin(Math.PI * Math.min(1.0F, var25 * 1.15F)) * (var3.glow ? 0.42F : 0.26F);
                  if (!(var27 <= 0.002F) || !(var28 <= 0.002F)) {
                     String var29 = var4[var22];
                     float var30 = t.FONT.measure(var29, 64.0F, 0.0F);
                     float var31 = z.hash(var1.serial * 131L + var22);
                     float var32 = var8 + var1.letterX(var22) + var30 / 2.0F + var1.side * 0.5F * 64.0F * (float)Math.pow(var25, 1.5);
                     float var33 = var9 - var18 + (1.0F - springOut(var23)) * 0.62F * 64.0F - var20 - 0.35F * var25 * var25 * 64.0F;
                     float var34 = var1.side * (var31 < 0.25F ? -1 : 1) * (0.25F + 0.25F * var31) * var25;
                     var0.push();
                     var0.translate(var32, var33);
                     var0.rotate(var34);
                     var0.scale(1.0F - 0.25F * var25);
                     float var35 = -var30 / 2.0F;
                     if (var27 > 0.002F) {
                        var0.textGlow(
                           t.FONT,
                           var29,
                           var35,
                           var18 + 2.56F,
                           64.0F,
                           v.withAlpha(var15, var16 * var27),
                           dev.uwuclient.er.o.b.LEFT,
                           dev.uwuclient.er.o.z.BASELINE,
                           0.0F,
                           0.01F * var10,
                           0.1F * var10
                        );
                     }

                     if (var28 > 0.002F) {
                        var0.textGlow(
                           t.FONT,
                           var29,
                           var35,
                           var18,
                           64.0F,
                           v.withAlpha(var19, var28),
                           dev.uwuclient.er.o.b.LEFT,
                           dev.uwuclient.er.o.z.BASELINE,
                           0.0F,
                           (0.02F + 0.03F * var25) * var10,
                           (0.08F + 0.2F * var25) * var10
                        );
                     }

                     if (var27 > 0.002F) {
                        if (var17 > 0.01F) {
                           var0.textGlow(
                              t.FONT,
                              var29,
                              var35,
                              var18,
                              64.0F,
                              v.withAlpha(var12, var17 * var27),
                              dev.uwuclient.er.o.b.LEFT,
                              dev.uwuclient.er.o.z.BASELINE,
                              0.0F,
                              0.02F * var10,
                              0.09F * var10
                           );
                        }

                        var0.text(t.FONT, var29, var35, var18, 64.0F, v.withAlpha(var14, var27), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.BASELINE, 0.0F);
                     }

                     var0.pop();
                  }
               }
            }
         }

         var0.popClip();
      } finally {
         B0.m36();
      }
   }

   static void shadow(w var0, float var1, float var2, y.p var3) {
      if (!(var2 <= 0.002F)) {
         var0.shadow(
            -var1 / 2.0F - 12.8F,
            -30.72F,
            var1 + 25.6F,
            61.44F,
            30.72F,
            38.4F,
            v.withAlpha(B0.m32(-16317425), 0.42F * var3.shade * (1.0F - 0.55F * var3.dark) * var2)
         );
         if (var3.glow) {
            var0.glow(-var1 / 2.0F, -20.48F, var1, 40.96F, 20.48F, 51.2F, v.withAlpha(var3.accent, (0.05F + 0.25F * var3.dark) * var2));
         }
      }
   }

   static float reveal(t.s<?> var0, int var1, double var2, float var4, float var5, boolean var6) {
      float var7 = (var4 - var5 - var1 * 0.055F) / 0.46F;
      if (var6) {
         return clamp01(var7);
      } else {
         float var8 = (float)(var2 - (var0.item.appear[var1] - var0.item.lead)) / 1000.0F / 0.46F;
         return clamp01(Math.min(var7, var8));
      }
   }

   static float leave(t.s<?> var0, int var1, float var2) {
      if (!var0.leaving()) {
         return 0.0F;
      } else {
         float var3 = var0.ghost ? 0.02F : 0.045F;
         float var4 = var0.ghost ? 0.3F : 0.6F;
         return clamp01((var2 - var0.leaving - var1 * var3) / var4);
      }
   }

   private static float wordLit(t.y var0, int var1, float var2) {
      return var2 == Float.MAX_VALUE ? 1.0F : clamp01((var2 - var0.wordChar[var1]) / Math.max(1, var0.words[var1].length()));
   }

   private static float sweepX(String var0, float var1, float var2) {
      if (var1 <= 0.0F) {
         return var2 - 64.0F;
      } else if (var1 >= var0.length()) {
         return var2 + t.FONT.measure(var0, 64.0F, 0.0F) + 64.0F;
      } else {
         int var3 = (int)var1;
         float var4 = t.FONT.measure(var0.substring(0, var3), 64.0F, 0.0F);
         float var5 = t.FONT.measure(var0.substring(var3, var3 + 1), 64.0F, 0.0F);
         return var2 + var4 + var5 * (var1 - var3);
      }
   }

   private static float emPixels(w var0) {
      Matrix3x2f var1 = var0.transform();
      return 64.0F * var0.pixelScale() * (float)Math.sqrt(Math.abs(var1.m00() * var1.m11() - var1.m01() * var1.m10()));
   }

   static float ease(float var0) {
      float var1 = clamp01(var0);
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2 * var2;
   }

   static float cubicOut(float var0) {
      float var1 = 1.0F - clamp01(var0);
      return 1.0F - var1 * var1 * var1;
   }

   static float springOut(float var0) {
      float var1 = clamp01(var0) - 1.0F;
      return 1.0F + var1 * var1 * (2.0F * var1 + 1.0F);
   }

   static float smooth(float var0) {
      float var1 = clamp01(var0);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   static final class p {
      boolean wholeLine;
      boolean glow = true;
      int accent = B0.m32(-4907020);
      float alpha = 1.0F;
      float shade = 1.0F;
      float level;
      float time;
      float dark;
      boolean sky;
   }
}
