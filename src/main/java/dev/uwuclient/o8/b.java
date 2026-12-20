package dev.uwuclient.o8;

import dev.uwuclient.e7.w;
import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.om.d;
import java.util.Arrays;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

final class b {
   private static final float BEAM_HEIGHT = 300.0F;
   private static final float GATE_RADIUS = 4.0F;
   private static final int GATE_POINTS = 56;
   private static final int MAX_GATES = 9;
   private static final int PATH_POINTS = 56;
   private static final float PATH_START = 2.0F;
   private static final float GATE_NEAR = 6.0F;
   private static final float LABEL_SIZE = 8.5F;
   private static final float INFO_SIZE = 7.0F;
   private static final float LABEL_H = 27.0F;
   private static final float LABEL_R = 9.0F;
   private static final float BADGE = 19.0F;
   private static float[] xs = new float[128];
   private static float[] ys = new float[128];
   private static float[] half = new float[128];
   private static int[] colors = new int[128];
   private static final float[] screen = new float[2];
   private static final double[] at = new double[3];

   private b() {
   }

   static void render(class_310 var0) {
      class_638 var1 = var0.field_1687;
      class_746 var2 = var0.field_1724;
      if (var1 != null && var2 != null && !var0.field_1690.field_1842 && B0.m60() && y.here(var1, at)) {
         d var3 = y.module();
         t var4 = t.get();
         float var5 = var4.time();
         float var6 = B0.m102();
         class_243 var7 = var2.method_30950(var6);
         double var8 = at[0];
         double var10 = at[2];
         float var12 = y.baseY(var1, at, var7.field_1351);
         double var13 = var8 - var7.field_1352;
         double var15 = var10 - var7.field_1350;
         float var17 = (float)Math.sqrt(var13 * var13 + var15 * var15);
         int var18 = 0xFF000000 | var3.color.get();
         int var19 = v.lerp(var18, w.PINK, 0.35F) | 0xFF000000;
         int var20 = v.lerp(var18, -1, 0.72F);
         float var21 = Math.max(0.0F, 1.0F - (var5 - y.setAt()) / 1.6F);
         float var22 = Math.max(0.0F, 1.0F - (var5 - y.arrivedAt()) / 2.2F);
         var4.beginWorld();
         dev.uwuclient.er.w var23 = var4.worldCanvas();
         float var24 = smoothstep(var3.arrive.floatValue() * 0.6F, var3.arrive.floatValue() * 2.0F + 6.0F, var17);
         if (var24 > 0.01F && (var3.path.get() || var3.gates.get())) {
            class_243 var25 = var7.method_1031(0.0, var2.method_5751() * 0.85, 0.0);
            double var28 = var12 + 1.2;
            if (var3.path.get()) {
               class_243 var32 = var7.method_1031(0.0, var2.method_24828() ? 0.06 : -1.8, 0.0);
               path(var23, var32, var8, var12 + 0.06, var10, var18, var19, var20, var24, var5);
            }

            if (var3.gates.get()) {
               gates(var23, var3, var25, var8, var28 + 2.4, var10, var18, var19, var20, var24, var5);
            }
         }

         if (var3.beam.get()) {
            beam(var23, var8, var12, var10, var17, var18, var19, var20, var21 + var22 * 1.4F, var5);
         }

         ripples(var23, var8, var12, var10, var18, var19, var5, var22);
         if (var3.label.get()) {
            label(var23, var0, var8, var12, var10, var17, var7.field_1351, var18, var19);
         }

         var4.flushWorld();
      }
   }

   private static void beam(dev.uwuclient.er.w var0, double var1, float var3, double var4, float var6, int var7, int var8, int var9, float var10, float var11) {
      float var12 = smoothstep(2.0F, 10.0F, var6);
      if (!(var12 <= 0.01F)) {
         float var13 = 0.88F + 0.12F * (float)Math.sin(var11 * 1.9F);
         float var14 = var12 * var13 * (1.0F + var10);
         float var15 = Math.max(300.0F, var6 * 1.2F);
         byte var16 = 28;
         float[] var17 = new float[var16 + 1];
         float[] var18 = new float[var16 + 1];
         int var19 = 0;
         grow(var16 + 1);

         for (int var20 = 0; var20 <= var16; var20++) {
            float var21 = (float)var20 / var16;
            float var22 = var15 * var21 * var21;
            if (!B0.m62(var1, var3 + var22, var4, var0.width(), var0.height(), screen)) {
               if (var19 > 0) {
                  break;
               }
            } else {
               xs[var19] = screen[0];
               ys[var19] = screen[1];
               var17[var19] = var21;
               var18[var19] = B0.m70(var1, var3 + var22, var4);
               var19++;
            }
         }

         if (var19 >= 2) {
            for (int var25 = 0; var25 < 3; var25++) {
               for (int var26 = 0; var26 < var19; var26++) {
                  float var27 = var17[var26];
                  float var23 = (float)Math.pow(1.0F - var27, 0.8) * smoothstep(0.0F, 0.04F, var27 + 0.02F);
                  int var24 = v.lerp(var7, var8, var27);
                  switch (var25) {
                     case 0:
                        half[var26] = Math.clamp(blocks(var0, var18[var26], 1.6F + var10 * 1.0F), 11.0F + var10 * 8.0F, 60.0F);
                        colors[var26] = v.withAlpha(var24, var23 * Math.min(0.75F, 0.32F * var14));
                        break;
                     case 1:
                        half[var26] = Math.clamp(blocks(var0, var18[var26], 0.4F), 2.6F, 12.0F);
                        colors[var26] = v.withAlpha(var24, var23 * Math.min(1.0F, 0.95F * var14));
                        break;
                     default:
                        half[var26] = Math.clamp(blocks(var0, var18[var26], 0.12F), 1.0F, 4.0F);
                        colors[var26] = v.withAlpha(var9, var23 * Math.min(1.0F, 0.9F * var14));
                  }
               }

               band(var0, var19, false);
            }
         }
      }
   }

   private static void path(
      dev.uwuclient.er.w var0, class_243 var1, double var2, double var4, double var6, int var8, int var9, int var10, float var11, float var12
   ) {
      double var13 = var2 - var1.field_1352;
      double var15 = var4 - var1.field_1351;
      double var17 = var6 - var1.field_1350;
      double var19 = Math.sqrt(var13 * var13 + var15 * var15 + var17 * var17);
      if (!(var19 < 3.0)) {
         var13 /= var19;
         var15 /= var19;
         var17 /= var19;
         double var21 = -var17;
         double var25 = Math.sqrt(var21 * var21 + var13 * var13);
         if (!(var25 < 1.0E-4)) {
            var21 /= var25;
            double var23 = var13 / var25;
            double var27 = 0.7;
            int var29 = 0;
            float[] var30 = new float[56];
            float[] var31 = new float[56];
            float[] var32 = new float[56];
            float[] var33 = new float[56];
            float[] var34 = new float[56];
            float[] var35 = new float[56];
            grow(56);

            for (int var36 = 0; var36 < 56; var36++) {
               double var37 = 2.0 * Math.pow(var19 / 2.0, var36 / 55.0);
               double var39 = var1.field_1352 + var13 * var37;
               double var41 = var1.field_1351 + var15 * var37;
               double var43 = var1.field_1350 + var17 * var37;
               if (!B0.m62(var39 - var21 * var27, var41, var43 - var23 * var27, var0.width(), var0.height(), screen)) {
                  if (var29 > 0) {
                     break;
                  }
               } else {
                  var32[var29] = screen[0];
                  var33[var29] = screen[1];
                  if (!B0.m62(var39 + var21 * var27, var41, var43 + var23 * var27, var0.width(), var0.height(), screen)) {
                     if (var29 > 0) {
                        break;
                     }
                  } else {
                     var34[var29] = screen[0];
                     var35[var29] = screen[1];
                     if (!B0.m62(var39, var41, var43, var0.width(), var0.height(), screen)) {
                        if (var29 > 0) {
                           break;
                        }
                     } else {
                        xs[var29] = screen[0];
                        ys[var29] = screen[1];
                        var30[var29] = (float)var37;
                        var31[var29] = B0.m70(var39, var41, var43);
                        var29++;
                     }
                  }
               }
            }

            if (var29 >= 2) {
               for (int var66 = 0; var66 < var29; var66++) {
                  float var70 = var30[var66] / (float)var19;
                  float var38 = smoothstep(2.0F, 6.0F, var30[var66]) * (1.0F - 0.45F * var70) * var11;
                  colors[var66] = v.withAlpha(v.lerp(var8, var9, var70), 0.42F * var38);
               }

               for (int var67 = 1; var67 < var29; var67++) {
                  int var71 = colors[var67 - 1];
                  int var74 = colors[var67];
                  if ((var71 | var74) >>> 24 != 0) {
                     int var77 = var71 & 16777215;
                     int var40 = var74 & 16777215;
                     var0.triangle(var32[var67 - 1], var33[var67 - 1], xs[var67 - 1], ys[var67 - 1], xs[var67], ys[var67], var77, var71, var74);
                     var0.triangle(var32[var67 - 1], var33[var67 - 1], xs[var67], ys[var67], var32[var67], var33[var67], var77, var74, var40);
                     var0.triangle(xs[var67 - 1], ys[var67 - 1], var34[var67 - 1], var35[var67 - 1], var34[var67], var35[var67], var71, var77, var40);
                     var0.triangle(xs[var67 - 1], ys[var67 - 1], var34[var67], var35[var67], xs[var67], ys[var67], var71, var40, var74);
                  }
               }

               for (int var68 = 0; var68 < var29; var68++) {
                  float var72 = var30[var68] / (float)var19;
                  float var75 = smoothstep(2.0F, 6.0F, var30[var68]) * (1.0F - 0.35F * var72) * var11;
                  half[var68] = Math.clamp(blocks(var0, var31[var68], 0.08F), 0.8F, 3.0F);
                  colors[var68] = v.withAlpha(v.lerp(var10, var9, var72), 0.9F * var75);
               }

               band(var0, var29, false);
               float var69 = 6.0F;
               float var73 = var12 * 12.0F % var69;
               float var76 = (float)Math.min(var19 - 3.0, 140.0);

               for (float var78 = 2.0F + var73; var78 < var76; var78 += var69) {
                  double var79 = var1.field_1352 + var13 * var78;
                  double var42 = var1.field_1351 + var15 * var78 + 0.02;
                  double var44 = var1.field_1350 + var17 * var78;
                  double var46 = var79 + var13 * 0.55;
                  double var48 = var42 + var15 * 0.55;
                  double var50 = var44 + var17 * 0.55;
                  if (B0.m62(var46, var48, var50, var0.width(), var0.height(), screen)) {
                     float var52 = screen[0];
                     float var53 = screen[1];
                     if (B0.m62(
                        var79 - var13 * 0.25 - var21 * 0.5, var42 - var15 * 0.25, var44 - var17 * 0.25 - var23 * 0.5, var0.width(), var0.height(), screen
                     )) {
                        float var54 = screen[0];
                        float var55 = screen[1];
                        if (B0.m62(
                           var79 - var13 * 0.25 + var21 * 0.5, var42 - var15 * 0.25, var44 - var17 * 0.25 + var23 * 0.5, var0.width(), var0.height(), screen
                        )) {
                           float var56 = screen[0];
                           float var57 = screen[1];
                           float var58 = B0.m70(var79, var42, var44);
                           float var59 = smoothstep(2.0F, 6.0F, var78) * (1.0F - smoothstep(var76 * 0.5F, var76, var78)) * var11;
                           float var60 = Math.clamp(blocks(var0, var58, 0.16F), 1.0F, 7.0F);
                           int var61 = v.withAlpha(var10, 0.95F * var59);
                           var0.line(var54, var55, var52, var53, var60, var61);
                           var0.line(var52, var53, var56, var57, var60, var61);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void gates(
      dev.uwuclient.er.w var0, d var1, class_243 var2, double var3, double var5, double var7, int var9, int var10, int var11, float var12, float var13
   ) {
      double var14 = var3 - var2.field_1352;
      double var16 = var5 - var2.field_1351;
      double var18 = var7 - var2.field_1350;
      double var20 = Math.sqrt(var14 * var14 + var16 * var16 + var18 * var18);
      float var22 = var1.spacing.floatValue();
      if (!(var20 < 6.0 + var22 * 0.5)) {
         var14 /= var20;
         var16 /= var20;
         var18 /= var20;
         double var23 = -var18;
         double var27 = Math.sqrt(var23 * var23 + var14 * var14);
         double var25;
         if (var27 < 1.0E-4) {
            var23 = 1.0;
            var25 = 0.0;
         } else {
            var23 /= var27;
            var25 = var14 / var27;
         }

         double var29 = var25 * var16;
         double var31 = var25 * var14 - var23 * var18;
         double var33 = -var23 * var16;
         int var35 = (int)Math.floor((var20 - 6.0) / var22);
         int var36 = 0;

         for (float var37 = 0.5F + 0.5F * (float)Math.sin(var13 * 4.0F); var35 >= 1 && var36 < 9; var36++) {
            double var38 = var35 * var22;
            double var40 = var20 - var38;
            double var42 = var3 - var14 * var38;
            double var44 = var5 - var16 * var38;
            double var46 = var7 - var18 * var38;
            int var48 = 0;
            boolean var49 = true;
            grow(56);
            float var50 = B0.m70(var42, var44, var46);

            for (int var51 = 0; var51 < 56; var51++) {
               double var52 = (Math.PI * 2) * var51 / 56.0;
               double var54 = Math.cos(var52) * 4.0;
               double var56 = Math.sin(var52) * 4.0;
               if (!B0.m62(
                  var42 + var23 * var54 + var29 * var56, var44 + var31 * var56, var46 + var25 * var54 + var33 * var56, var0.width(), var0.height(), screen
               )) {
                  var49 = false;
                  break;
               }

               xs[var48] = screen[0];
               ys[var48] = screen[1];
               var48++;
            }

            if (var49) {
               boolean var62 = var36 == 0;
               float var63 = var12 * smoothstep(6.0F, 16.0F, (float)var40) * (var62 ? 1.0F : 0.75F - 0.5F * var36 / 9.0F);
               var63 *= 1.0F - smoothstep(6.5F, 9.0F, var36 + 0.5F);
               int var53 = v.lerp(var9, var10, Math.min(1.0F, var36 / 9.0F));

               for (int var65 = 0; var65 < var48; var65++) {
                  half[var65] = Math.clamp(blocks(var0, var50, 0.9F), 6.0F, 30.0F);
                  colors[var65] = v.withAlpha(var53, (var62 ? 0.3F + 0.12F * var37 : 0.2F) * var63);
               }

               band(var0, var48, true);

               for (int var66 = 0; var66 < var48; var66++) {
                  half[var66] = Math.clamp(blocks(var0, var50, var62 ? 0.22F : 0.16F), var62 ? 1.6F : 1.2F, 5.0F);
                  float var55 = 0.5F + 0.5F * (float)Math.sin((Math.PI * 2) * var66 / 56.0);
                  colors[var66] = v.withAlpha(v.lerp(var53, var11, 0.15F + 0.45F * var55), 0.92F * var63);
               }

               band(var0, var48, true);
               if (var62 && var63 > 0.05F && B0.m62(var42, var44 - 4.0 - 0.6, var46, var0.width(), var0.height(), screen)) {
                  float var67 = Math.clamp(blocks(var0, var50, 0.55F), 6.0F, 9.0F);
                  var0.text(
                     dev.uwuclient.er.o.y.SEMIBOLD,
                     Math.round(var40) + " m",
                     screen[0],
                     screen[1] + var67 * 0.6F,
                     var67,
                     v.withAlpha(w.TEXT, 0.85F * var63),
                     dev.uwuclient.er.o.b.CENTER,
                     z.MIDDLE
                  );
               }
            }

            var35--;
         }
      }
   }

   private static void ripples(dev.uwuclient.er.w var0, double var1, float var3, double var4, int var6, int var7, float var8, float var9) {
      float var10 = B0.m70(var1, var3, var4);
      if (!(var10 > 220.0F)) {
         float var11 = 1.0F - smoothstep(140.0F, 220.0F, var10);
         ring(var0, var1, var3 + 0.06, var4, 1.1F, v.withAlpha(var6, 0.85F * var11), 0.11F);

         for (int var12 = 0; var12 < 2; var12++) {
            float var13 = (var8 * 0.55F + var12 * 0.5F) % 1.0F;
            float var14 = 1.2F + 5.5F * var13;
            ring(var0, var1, var3 + 0.06, var4, var14, v.withAlpha(v.lerp(var6, var7, var13), 0.7F * (1.0F - var13) * (1.0F - var13) * var11), 0.08F);
         }

         if (var9 > 0.0F) {
            float var15 = 1.0F - var9;
            float var16 = 1.5F + 16.0F * (1.0F - (1.0F - var15) * (1.0F - var15));
            ring(var0, var1, var3 + 0.08, var4, var16, v.withAlpha(w.TEXT, var9 * var9), 0.16F);
            ring(var0, var1, var3 + 0.08, var4, var16 * 0.7F, v.withAlpha(var7, var9 * 0.8F), 0.1F);
         }
      }
   }

   private static void ring(dev.uwuclient.er.w var0, double var1, double var3, double var5, float var7, int var8, float var9) {
      if (v.alpha(var8) >= 3) {
         int var10 = 0;
         grow(48);

         for (int var11 = 0; var11 < 48; var11++) {
            double var12 = (Math.PI * 2) * var11 / 48.0;
            if (!B0.m62(var1 + Math.cos(var12) * var7, var3, var5 + Math.sin(var12) * var7, var0.width(), var0.height(), screen)) {
               return;
            }

            xs[var10] = screen[0];
            ys[var10] = screen[1];
            var10++;
         }

         float var14 = B0.m70(var1, var3, var5);

         for (int var15 = 0; var15 < var10; var15++) {
            half[var15] = Math.clamp(blocks(var0, var14, var9), 0.7F, 4.0F);
            colors[var15] = var8;
         }

         band(var0, var10, true);
      }
   }

   private static void label(dev.uwuclient.er.w var0, class_310 var1, double var2, float var4, double var5, float var7, double var8, int var10, int var11) {
      float var12 = 3.2F;
      if (B0.m62(var2, var4 + var12, var5, var0.width(), var0.height(), screen)) {
         float var13 = screen[0];
         float var14 = screen[1];
         if (!(var13 < -160.0F) && !(var13 > var0.width() + 160.0F) && !(var14 < -60.0F) && !(var14 > var0.height() + 120.0F)) {
            float var15 = Math.clamp((var7 - 3.0F) / 8.0F, 0.2F, 1.0F);
            float var16 = B0.m70(var2, var4 + var12, var5);
            float var17 = Math.max(0.95F, B0.m71(var16, B0.m69(), 0.35F));
            y.t var18 = y.destination();
            boolean var19 = var18 != null && !var18.name().isEmpty();
            String var20 = var19 ? var18.name() : "Destination";
            String var21 = s.distance(var7);
            double var22 = var4 - var8;
            boolean var24 = !Double.isNaN(at[1]) || !Float.isNaN(y.groundAt(var1.field_1687, var2, var5));
            if (var24 && Math.abs(var22) >= 8.0) {
               var21 = var21 + (var22 > 0.0 ? "  ·  " + Math.round(var22) + " up" : "  ·  " + Math.round(-var22) + " down");
            }

            B0.m35();
            float var25 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var20, 8.5F);
            B0.m36();
            float var26 = var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var21, 7.0F);
            float var27 = 29.0F;
            float var28 = var27 + Math.max(var25, var26) + 12.0F;
            float var29 = 27.0F;
            var0.push();
            var0.translate(var13, var14);
            var0.scale(var17);
            var0.pushAlpha(var15);
            var0.translate(-var28 / 2.0F, -var29 - 3.0F);
            var0.shadow(0.0F, 0.0F, var28, var29, 9.0F, 10.0F, 0.0F, 0.0F, 2.0F, v.withAlpha(-16777216, 0.3F));
            var0.glass(0.0F, 0.0F, var28, var29, 9.0F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
            var0.roundRectCorners(0.0F, 0.0F, var28, var29, 9.0F, 352321535, 184549375, 16777215, 16777215);
            var0.roundRectOutlineGradient(0.0F, 0.0F, var28, var29, 9.0F, 1.0F, 90.0F, v.withAlpha(var10, 0.6F), 218103807);
            float var30 = (var29 - 19.0F) / 2.0F;
            var0.glow(var30, var30, 19.0F, 19.0F, 9.5F, 8.0F, v.withAlpha(var11, 0.35F));
            var0.roundRectGradient(var30, var30, 19.0F, 19.0F, 9.5F, 135.0F, var10, var11);
            var0.icon("flag", var30 + 9.5F, var30 + 9.5F, 9.879999F, -1);
            if (var19) {
               B0.m35();
            }

            var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var20, var27, 9.5F, 8.5F, w.TEXT, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
            if (var19) {
               B0.m36();
            }

            var0.text(dev.uwuclient.er.o.y.MEDIUM, var21, var27, 18.5F, 7.0F, w.TEXT_2, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
            var0.popAlpha();
            var0.pop();
         }
      }
   }

   private static float blocks(dev.uwuclient.er.w var0, float var1, float var2) {
      return B0.m69() * var0.height() * 0.5F * var2 / Math.max(0.3F, var1);
   }

   private static void grow(int var0) {
      if (xs.length < var0) {
         int var1 = Math.max(var0, xs.length * 2);
         xs = Arrays.copyOf(xs, var1);
         ys = Arrays.copyOf(ys, var1);
         half = Arrays.copyOf(half, var1);
         colors = Arrays.copyOf(colors, var1);
      }
   }

   private static void band(dev.uwuclient.er.w var0, int var1, boolean var2) {
      if (var1 >= 2) {
         int var3 = var2 ? var1 : var1 - 1;
         float var4 = 0.0F;
         float var5 = 0.0F;
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 <= var3; var8++) {
            int var9 = var2 ? var8 % var1 : var8;
            int var10 = var2 ? (var9 - 1 + var1) % var1 : Math.max(0, var9 - 1);
            int var11 = var2 ? (var9 + 1) % var1 : Math.min(var1 - 1, var9 + 1);
            float var12 = xs[var11] - xs[var10];
            float var13 = ys[var11] - ys[var10];
            float var14 = (float)Math.sqrt(var12 * var12 + var13 * var13);
            float var15 = var14 > 1.0E-4F ? -var13 / var14 : 0.0F;
            float var16 = var14 > 1.0E-4F ? var12 / var14 : 1.0F;
            float var17 = half[var9];
            float var18 = xs[var9] - var15 * var17;
            float var19 = ys[var9] - var16 * var17;
            float var20 = xs[var9] + var15 * var17;
            float var21 = ys[var9] + var16 * var17;
            if (var8 > 0) {
               int var22 = var2 ? (var8 - 1) % var1 : var8 - 1;
               int var23 = colors[var22];
               int var24 = colors[var9];
               int var25 = var23 & 16777215;
               int var26 = var24 & 16777215;
               if ((var23 | var24) >>> 24 != 0) {
                  float var27 = xs[var22];
                  float var28 = ys[var22];
                  var0.triangle(var4, var5, var27, var28, xs[var9], ys[var9], var25, var23, var24);
                  var0.triangle(var4, var5, xs[var9], ys[var9], var18, var19, var25, var24, var26);
                  var0.triangle(var27, var28, var6, var7, var20, var21, var23, var25, var26);
                  var0.triangle(var27, var28, var20, var21, xs[var9], ys[var9], var23, var26, var24);
               }
            }

            var4 = var18;
            var5 = var19;
            var6 = var20;
            var7 = var21;
         }
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
