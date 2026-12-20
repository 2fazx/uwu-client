package dev.uwuclient.c;

final class o {
   static final float INFLATE = 0.004F;
   private static final double WAVE = 1.9;
   private static final double PERIOD = 52.91103416572283;
   static final float SHADE_UP = 1.0F;
   static final float SHADE_DOWN = 0.74F;
   static final float SHADE_X = 0.86F;
   static final float SHADE_Z = 0.93F;

   private o() {
   }

   static float arc(double var0, double var2, double var4) {
      double var6 = var0 * 0.55 + var2 * 0.8 + var4 * 0.35;
      return (float)(var6 - Math.floor(var6 / 52.91103416572283) * 52.91103416572283);
   }

   static void box(s var0, x var1, q var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, float var16, float var17) {
      if (!(var16 <= 0.001F)) {
         var3 -= 0.004F;
         var5 -= 0.004F;
         var7 -= 0.004F;
         var9 += 0.004F;
         var11 += 0.004F;
         var13 += 0.004F;
         float var18 = (float)(var3 - var1.camX);
         float var19 = (float)(var5 - var1.camY);
         float var20 = (float)(var7 - var1.camZ);
         float var21 = (float)(var9 - var1.camX);
         float var22 = (float)(var11 - var1.camY);
         float var23 = (float)(var13 - var1.camZ);
         int var24 = var17 > 0.001F ? dev.uwuclient.er.v.lerp(var15, var15 | 16777215, Math.min(1.0F, var17) * 0.55F) : var15;
         float var25 = easeOut(var16);
         float var26 = 1.0F + 0.6F * var17;
         float var27 = var2.seen * var26;
         float var28 = var2.hidden * var26;
         float var29 = var2.radius * (1.0F + 0.35F * var17);
         float var30 = var2.reach * (1.0F + 0.5F * var17);
         var0.box(var18, var19, var20, var21, var22, var23, var2.self * var26);
         if (var2.style.equals("Corners")) {
            float var31 = bracket(var21 - var18, var2);
            float var32 = bracket(var22 - var19, var2);
            float var33 = bracket(var23 - var20, var2);

            for (int var34 = 0; var34 < 8; var34++) {
               float var35 = (var34 & 1) == 0 ? var18 : var21;
               float var36 = (var34 & 2) == 0 ? var19 : var22;
               float var37 = (var34 & 4) == 0 ? var20 : var23;
               float var38 = (var34 & 1) == 0 ? var31 : -var31;
               float var39 = (var34 & 2) == 0 ? var32 : -var32;
               float var40 = (var34 & 4) == 0 ? var33 : -var33;
               float var41 = arc(var35 + var1.camX, var36 + var1.camY, var37 + var1.camZ);
               var0.edge(
                  var35,
                  var36,
                  var37,
                  var35 + var38,
                  var36,
                  var37,
                  var24,
                  var29,
                  var30,
                  var27,
                  var28,
                  var41,
                  var41 + Math.abs(var38) * 0.55F,
                  true,
                  var25,
                  0.0F
               );
               var0.edge(
                  var35, var36, var37, var35, var36 + var39, var37, var24, var29, var30, var27, var28, var41, var41 + Math.abs(var39) * 0.8F, true, var25, 0.0F
               );
               var0.edge(
                  var35,
                  var36,
                  var37,
                  var35,
                  var36,
                  var37 + var40,
                  var24,
                  var29,
                  var30,
                  var27,
                  var28,
                  var41,
                  var41 + Math.abs(var40) * 0.35F,
                  true,
                  var25,
                  0.0F
               );
               var0.dot(var35, var36, var37, var24, (var29 * 1.5F + 0.6F) * var25, var30 * 0.7F * var25, var27 * var25, var28 * var25);
            }
         } else {
            edge(var0, var1, var18, var19, var20, var21, var19, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var19, var20, var21, var19, var23, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var19, var23, var18, var19, var23, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var18, var19, var23, var18, var19, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var18, var22, var20, var21, var22, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var22, var20, var21, var22, var23, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var22, var23, var18, var22, var23, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var18, var22, var23, var18, var22, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var18, var19, var20, var18, var22, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var19, var20, var21, var22, var20, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var21, var19, var23, var21, var22, var23, var24, var2, var29, var30, var27, var28, var25);
            edge(var0, var1, var18, var19, var23, var18, var22, var23, var24, var2, var29, var30, var27, var28, var25);
         }

         float var48 = var2.fill;
         if (var48 > 0.001F) {
            var0.box(var18, var19, var20, var21, var22, var23, var2.fillSelf * var26);
            int var49 = dev.uwuclient.er.v.withAlpha(var24, Math.min(1.0F, var48) * (dev.uwuclient.er.v.alpha(var24) / 255.0F));
            float var50 = smoothstep(0.3F, 1.0F, var16);
            float var51 = var2.fillSeen;
            float var52 = var2.fillHidden;
            float var53 = var2.rimWeight;
            float var54 = var21 - var18;
            float var55 = var22 - var19;
            float var56 = var23 - var20;
            var0.face(
               var18,
               var19,
               var20,
               var21,
               var19,
               var20,
               var21,
               var19,
               var23,
               var18,
               var19,
               var23,
               var54,
               var56,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
            var0.face(
               var18,
               var22,
               var20,
               var21,
               var22,
               var20,
               var21,
               var22,
               var23,
               var18,
               var22,
               var23,
               var54,
               var56,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
            var0.face(
               var18,
               var19,
               var20,
               var21,
               var19,
               var20,
               var21,
               var22,
               var20,
               var18,
               var22,
               var20,
               var54,
               var55,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
            var0.face(
               var18,
               var19,
               var23,
               var21,
               var19,
               var23,
               var21,
               var22,
               var23,
               var18,
               var22,
               var23,
               var54,
               var55,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
            var0.face(
               var18,
               var19,
               var20,
               var18,
               var19,
               var23,
               var18,
               var22,
               var23,
               var18,
               var22,
               var20,
               var56,
               var55,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
            var0.face(
               var21,
               var19,
               var20,
               var21,
               var19,
               var23,
               var21,
               var22,
               var23,
               var21,
               var22,
               var20,
               var56,
               var55,
               var49,
               var2.rim,
               15,
               var51,
               var52,
               var50,
               var17,
               var53
            );
         }

         var0.noBox();
      }
   }

   private static void edge(
      s var0,
      x var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      q var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      float var15 = arc(var2 + var1.camX, var3 + var1.camY, var4 + var1.camZ);
      float var16 = var15 + (var5 - var2) * 0.55F + (var6 - var3) * 0.8F + (var7 - var4) * 0.35F;
      var0.edge(var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var15, var16, false, var14, var9.glint);
   }

   static void tracer(s var0, x var1, q var2, double var3, double var5, double var7, int var9, float var10) {
      float var11 = Math.max(1.0F, var1.height / 1080.0F);
      var0.tracer(
         (float)(var3 - var1.camX),
         (float)(var5 - var1.camY),
         (float)(var7 - var1.camZ),
         var9,
         var2.tracerRadius * var11,
         var2.tracerStrength * var10,
         var2.node * var11
      );
   }

   static void arrow(s var0, x var1, q var2, double var3, double var5, double var7, int var9, float var10, float var11) {
      float var12 = sharp(var1);
      var0.arrow(
         (float)(var3 - var1.camX),
         (float)(var5 - var1.camY),
         (float)(var7 - var1.camZ),
         var9,
         var10,
         var2.arrowSize * var12,
         var2.arrowReach * var12,
         var2.arrowGlow,
         var2.tracerStrength * var11
      );
   }

   static float sharp(x var0) {
      return Math.max(1.0F, var0.height / 1080.0F);
   }

   static void filled(s var0, x var1, q var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, float var16) {
      float var17 = (float)(var3 - 0.004F - var1.camX);
      float var18 = (float)(var5 - 0.004F - var1.camY);
      float var19 = (float)(var7 - 0.004F - var1.camZ);
      float var20 = (float)(var9 + 0.004F - var1.camX);
      float var21 = (float)(var11 + 0.004F - var1.camY);
      float var22 = (float)(var13 + 0.004F - var1.camZ);
      boolean var23 = var17 > 0.0F;
      boolean var24 = var20 < 0.0F;
      boolean var25 = var18 > 0.0F;
      boolean var26 = var21 < 0.0F;
      boolean var27 = var19 > 0.0F;
      boolean var28 = var22 < 0.0F;
      if (var23 || var24 || var25 || var26 || var27 || var28) {
         var0.noBox();
         int var29 = tint(var15, var2);
         float var30 = var2.fillSeen;
         float var31 = var2.fillHidden;
         if (var25) {
            var0.fill(var17, var18, var19, var20, var18, var19, var20, var18, var22, var17, var18, var22, var29, 0.74F, var30, var31, var16);
         }

         if (var26) {
            var0.fill(var17, var21, var19, var20, var21, var19, var20, var21, var22, var17, var21, var22, var29, 1.0F, var30, var31, var16);
         }

         if (var27) {
            var0.fill(var17, var18, var19, var20, var18, var19, var20, var21, var19, var17, var21, var19, var29, 0.93F, var30, var31, var16);
         }

         if (var28) {
            var0.fill(var17, var18, var22, var20, var18, var22, var20, var21, var22, var17, var21, var22, var29, 0.93F, var30, var31, var16);
         }

         if (var23) {
            var0.fill(var17, var18, var19, var17, var18, var22, var17, var21, var22, var17, var21, var19, var29, 0.86F, var30, var31, var16);
         }

         if (var24) {
            var0.fill(var20, var18, var19, var20, var18, var22, var20, var21, var22, var20, var21, var19, var29, 0.86F, var30, var31, var16);
         }

         for (int var32 = 0; var32 < 2; var32++) {
            boolean var33 = var32 == 0 ? var23 : var24;
            boolean var34 = var32 == 0 ? var25 : var26;
            float var35 = var32 == 0 ? var17 : var20;
            float var36 = var32 == 0 ? var18 : var21;

            for (int var37 = 0; var37 < 2; var37++) {
               boolean var38 = var37 == 0 ? var25 : var26;
               boolean var39 = var37 == 0 ? var27 : var28;
               float var40 = var37 == 0 ? var18 : var21;
               float var41 = var37 == 0 ? var19 : var22;
               if (var34 != var39) {
                  glow(var0, var1, var2, var17, var36, var41, var20, var36, var41, var29);
               }

               if (var33 != var39) {
                  glow(var0, var1, var2, var35, var18, var41, var35, var21, var41, var29);
               }

               if (var33 != var38) {
                  glow(var0, var1, var2, var35, var40, var19, var35, var40, var22, var29);
               }
            }
         }
      }
   }

   static void filledVein(s var0, x var1, q var2, double[] var3, int var4, int[] var5, double[] var6, int var7, int var8, float var9) {
      var0.noBox();
      int var10 = tint(var8, var2);
      float var11 = var2.fillSeen;
      float var12 = var2.fillHidden;
      double var13 = var1.camX;
      double var15 = var1.camY;
      double var17 = var1.camZ;

      for (int var19 = 0; var19 < var4; var19++) {
         int var20 = var19 * 12;
         int var21 = var5[var19] >> 4;
         int var22 = var21 & 3;
         boolean var23 = (var21 & 4) != 0;
         double var24 = var22 == 0 ? var3[var20] - var13 : (var22 == 1 ? var3[var20 + 1] - var15 : var3[var20 + 2] - var17);
         var24 += var23 ? 0.004F : -0.004F;
         if (var23 ? !(var24 >= 0.0) : !(var24 <= 0.0)) {
            float var26 = var22 == 1 ? (var23 ? 1.0F : 0.74F) : (var22 == 0 ? 0.86F : 0.93F);
            float var27 = var22 == 0 ? (var23 ? 0.004F : -0.004F) : 0.0F;
            float var28 = var22 == 1 ? (var23 ? 0.004F : -0.004F) : 0.0F;
            float var29 = var22 == 2 ? (var23 ? 0.004F : -0.004F) : 0.0F;
            var0.fill(
               (float)(var3[var20] - var13) + var27,
               (float)(var3[var20 + 1] - var15) + var28,
               (float)(var3[var20 + 2] - var17) + var29,
               (float)(var3[var20 + 3] - var13) + var27,
               (float)(var3[var20 + 4] - var15) + var28,
               (float)(var3[var20 + 5] - var17) + var29,
               (float)(var3[var20 + 6] - var13) + var27,
               (float)(var3[var20 + 7] - var15) + var28,
               (float)(var3[var20 + 8] - var17) + var29,
               (float)(var3[var20 + 9] - var13) + var27,
               (float)(var3[var20 + 10] - var15) + var28,
               (float)(var3[var20 + 11] - var17) + var29,
               var10,
               var26,
               var11,
               var12,
               var9
            );
         }
      }

      for (int var30 = 0; var30 < var7; var30++) {
         int var31 = var30 * 6;
         glow(
            var0,
            var1,
            var2,
            (float)(var6[var31] - var13),
            (float)(var6[var31 + 1] - var15),
            (float)(var6[var31 + 2] - var17),
            (float)(var6[var31 + 3] - var13),
            (float)(var6[var31 + 4] - var15),
            (float)(var6[var31 + 5] - var17),
            var10
         );
      }
   }

   private static int tint(int var0, q var1) {
      return dev.uwuclient.er.v.withAlpha(var0, var1.fill * (dev.uwuclient.er.v.alpha(var0) / 255.0F));
   }

   private static void glow(s var0, x var1, q var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = Math.max(1.0F, var1.height / 1080.0F);
      var0.glow(var3, var4, var5, var6, var7, var8, var9, var2.glowWorld, 0.9F * var10, var2.glowMax * var10, var2.fillSeen, var2.fillHidden, var2.glowPeak);
   }

   private static float bracket(float var0, q var1) {
      return Math.min(var0 * var1.bracket, 0.4F);
   }

   static float easeOut(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, (var2 - var0) / (var1 - var0)));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
