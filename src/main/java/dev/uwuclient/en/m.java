package dev.uwuclient.en;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;

final class m {
   static final int WIDTH = 2048;
   static final int HEIGHT = 1024;
   static final int GLOW_WIDTH = 1024;
   static final int GLOW_HEIGHT = 512;
   static final int GLOW_EDGE = 0;
   static final int GLOW_FLAME = 1;
   static final int GLOW_TIP = 2;
   static final int GLOW_SOFT = 3;
   static final m.w SERAPH_PRIMARY = new m.w(0, 0, 128, 512);
   static final m.w SERAPH_SECONDARY = new m.w(128, 0, 128, 512);
   static final m.w SERAPH_COVERT = new m.w(256, 0, 128, 256);
   static final m.w SERAPH_DOWN = new m.w(256, 256, 128, 256);
   static final m.w RAVEN_PRIMARY = new m.w(384, 0, 128, 512);
   static final m.w RAVEN_SECONDARY = new m.w(512, 0, 128, 512);
   static final m.w RAVEN_COVERT = new m.w(640, 0, 128, 256);
   static final m.w RAVEN_DOWN = new m.w(640, 256, 128, 256);
   static final m.w PHOENIX_PRIMARY = new m.w(768, 0, 128, 512);
   static final m.w PHOENIX_SECONDARY = new m.w(896, 0, 128, 512);
   static final m.w PHOENIX_COVERT = new m.w(1024, 0, 128, 256);
   static final m.w PHOENIX_DOWN = new m.w(1024, 256, 128, 256);
   static final m.w CLAW = new m.w(1152, 0, 128, 256);
   static final m.w EMBER = new m.w(1152, 256, 128, 128);
   static final m.w DRAGON_SCALE = new m.w(1152, 384, 128, 128);
   static final m.w SERAPH_TERTIAL = new m.w(1280, 0, 128, 512);
   static final m.w RAVEN_TERTIAL = new m.w(1408, 0, 128, 512);
   static final m.w PHOENIX_TERTIAL = new m.w(1536, 0, 128, 512);
   static final m.w ALULA = new m.w(1664, 0, 128, 256);
   static final m.w MEMBRANE = new m.w(0, 512, 512, 512);
   static final m.w FORE = new m.w(512, 512, 512, 512);
   static final m.w HIND = new m.w(1024, 512, 512, 512);
   static final m.w FORE_SPOTS = new m.w(1536, 512, 256, 256);
   static final m.w HIND_SPOTS = new m.w(1792, 512, 256, 256);
   static final m.w LIMB = new m.w(1536, 768, 512, 64);
   static final m.w BLANKET = new m.w(1536, 832, 512, 128);
   static final m.w BONE = new m.w(1536, 960, 512, 64);
   static final m.v SERAPH_P = new m.v(0.4F, 0.25F, 0.5F, 0.07F, 0.13F, 0.1F, 0.3F, 2.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.05F, 0.35F, 0.05F, 0, 11);
   static final m.v SERAPH_S = new m.v(0.44F, 0.36F, 0.5F, 0.06F, 0.12F, 0.03F, 0.22F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.05F, 0.3F, 0.05F, 0, 23);
   static final m.v SERAPH_T = new m.v(0.47F, 0.4F, 0.48F, 0.06F, 0.14F, 0.02F, 0.3F, 2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.04F, 0.3F, 0.08F, 0, 37);
   static final m.v SERAPH_C = new m.v(0.48F, 0.41F, 0.44F, 0.05F, 0.2F, 0.04F, 0.48F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.02F, 0.25F, 0.12F, 0, 41);
   static final m.v SERAPH_D = new m.v(0.5F, 0.42F, 0.42F, 0.04F, 0.24F, 0.0F, 0.55F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F, 0.45F, 0.45F, 3, 53);
   static final m.v RAVEN_P = new m.v(0.4F, 0.26F, 0.5F, 0.07F, 0.11F, 0.08F, 0.2F, 1.7F, 0.56F, 0.55F, 0.4F, 0.0F, 0.0F, 0.07F, 0.35F, 0.04F, 2, 61);
   static final m.v RAVEN_S = new m.v(0.44F, 0.36F, 0.5F, 0.06F, 0.12F, 0.04F, 0.24F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.07F, 0.35F, 0.05F, 2, 67);
   static final m.v RAVEN_T = new m.v(0.46F, 0.4F, 0.48F, 0.06F, 0.13F, 0.04F, 0.3F, 1.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.06F, 0.3F, 0.08F, 2, 71);
   static final m.v RAVEN_C = new m.v(0.48F, 0.41F, 0.44F, 0.05F, 0.2F, 0.06F, 0.45F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.03F, 0.25F, 0.12F, 2, 73);
   static final m.v RAVEN_D = new m.v(0.5F, 0.42F, 0.42F, 0.04F, 0.24F, 0.0F, 0.55F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F, 0.45F, 0.45F, 3, 79);
   static final m.v PHOENIX_P = new m.v(0.46F, 0.34F, 0.42F, 0.05F, 0.2F, 0.5F, 0.5F, 1.25F, 0.0F, 0.0F, 0.0F, 0.12F, 0.12F, 0.3F, 0.75F, 0.08F, 1, 83);
   static final m.v PHOENIX_S = new m.v(0.46F, 0.38F, 0.44F, 0.05F, 0.18F, 0.4F, 0.45F, 1.35F, 0.0F, 0.0F, 0.0F, 0.14F, 0.1F, 0.3F, 0.7F, 0.08F, 1, 89);
   static final m.v PHOENIX_T = new m.v(0.47F, 0.4F, 0.44F, 0.05F, 0.2F, 0.4F, 0.5F, 1.3F, 0.0F, 0.0F, 0.0F, 0.16F, -0.08F, 0.28F, 0.7F, 0.1F, 1, 97);
   static final m.v PHOENIX_C = new m.v(0.48F, 0.4F, 0.44F, 0.05F, 0.22F, 0.35F, 0.6F, 1.3F, 0.0F, 0.0F, 0.0F, 0.12F, 0.06F, 0.25F, 0.65F, 0.12F, 1, 101);
   static final m.v PHOENIX_D = new m.v(0.5F, 0.4F, 0.4F, 0.04F, 0.25F, 0.3F, 0.6F, 1.3F, 0.0F, 0.0F, 0.0F, 0.15F, 0.08F, 0.4F, 0.7F, 0.4F, 1, 103);
   static final m.v ALULA_F = new m.v(0.42F, 0.3F, 0.46F, 0.06F, 0.16F, 0.12F, 0.35F, 1.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3F, 0.06F, 0, 107);
   static final float[] D_SHOULDER = new float[]{0.0F, 0.0F};
   static final float[] D_ELBOW = new float[]{7.5F, -1.2F};
   static final float[] D_WRIST = new float[]{16.5F, -3.6F};
   static final float[] D_BODY = new float[]{1.2F, 15.0F};
   static final float[][] D_TIPS = new float[][]{{33.5F, -1.2F}, {30.8F, 10.2F}, {23.8F, 17.6F}, {13.8F, 20.6F}};
   static final float D_MIN_A = -2.5F;
   static final float D_MIN_B = -9.5F;
   static final float D_SIZE = 38.5F;
   static final float D_SCALLOP = 0.17F;
   static final float[][] FORE_POINTS = new float[][]{
      {0.0F, 0.7F},
      {0.2F, -0.9F},
      {2.5F, -3.7F},
      {6.0F, -7.5F},
      {10.0F, -10.7F},
      {12.9F, -12.1F},
      {14.7F, -11.3F},
      {15.1F, -8.7F},
      {14.1F, -4.9F},
      {12.7F, -1.5F},
      {10.9F, 1.2F},
      {7.0F, 2.3F},
      {3.2F, 2.1F},
      {1.0F, 1.5F}
   };
   static final float[][] HIND_POINTS = new float[][]{
      {0.2F, 0.9F},
      {3.8F, 1.6F},
      {8.2F, 2.8F},
      {11.2F, 5.0F},
      {11.9F, 8.2F},
      {10.7F, 11.1F},
      {8.3F, 13.3F},
      {5.2F, 13.7F},
      {3.0F, 11.7F},
      {1.6F, 8.4F},
      {0.6F, 4.6F},
      {0.0F, 2.3F}
   };
   static final float FORE_MIN_A = -1.0F;
   static final float FORE_MIN_B = -13.2F;
   static final float FORE_SIZE = 17.4F;
   static final float HIND_MIN_A = -1.0F;
   static final float HIND_MIN_B = -0.6F;
   static final float HIND_SIZE = 15.4F;
   static final float[] EYE = new float[]{7.4F, 8.4F};
   static final float[][] APEX_SPOTS = new float[][]{{11.3F, -9.4F, 0.62F}, {12.5F, -7.7F, 0.72F}, {12.9F, -5.7F, 0.6F}};
   private static final float[][] FORE_OUTLINE = spline(FORE_POINTS, 96);
   private static final float[][] HIND_OUTLINE = spline(HIND_POINTS, 96);
   private static final float[][] FORE_DOTS = dots(FORE_OUTLINE, 0.3F, 0.8F, 13);
   private static final float[][] HIND_DOTS = dots(HIND_OUTLINE, 0.08F, 0.86F, 11);

   private m() {
   }

   static int[][] paint() {
      int[] var0 = new int[2097152];
      int[] var1 = new int[524288];
      Arrays.fill(var0, 14211288);
      Arrays.fill(var1, 16777215);
      Runnable[] var2 = new Runnable[]{
         () -> feather(var0, var1, SERAPH_PRIMARY, SERAPH_P),
         () -> feather(var0, var1, SERAPH_SECONDARY, SERAPH_S),
         () -> feather(var0, var1, SERAPH_TERTIAL, SERAPH_T),
         () -> feather(var0, var1, SERAPH_COVERT, SERAPH_C),
         () -> feather(var0, var1, SERAPH_DOWN, SERAPH_D),
         () -> feather(var0, var1, RAVEN_PRIMARY, RAVEN_P),
         () -> feather(var0, var1, RAVEN_SECONDARY, RAVEN_S),
         () -> feather(var0, var1, RAVEN_TERTIAL, RAVEN_T),
         () -> feather(var0, var1, RAVEN_COVERT, RAVEN_C),
         () -> feather(var0, var1, RAVEN_DOWN, RAVEN_D),
         () -> feather(var0, var1, PHOENIX_PRIMARY, PHOENIX_P),
         () -> feather(var0, var1, PHOENIX_SECONDARY, PHOENIX_S),
         () -> feather(var0, var1, PHOENIX_TERTIAL, PHOENIX_T),
         () -> feather(var0, var1, PHOENIX_COVERT, PHOENIX_C),
         () -> feather(var0, var1, PHOENIX_DOWN, PHOENIX_D),
         () -> feather(var0, var1, ALULA, ALULA_F),
         () -> claw(var0, var1),
         () -> ember(var1),
         () -> scales(var0, var1, DRAGON_SCALE, 3.2F, 1.0F, false),
         () -> limb(var0, var1),
         () -> scales(var0, var1, BLANKET, 7.5F, 0.9F, true),
         () -> bone(var0, var1),
         () -> membrane(var0, var1),
         () -> butterfly(var0, var1, true),
         () -> butterfly(var0, var1, false)
      };
      IntStream.range(0, var2.length).parallel().forEach(var1x -> var2[var1x].run());
      return new int[][]{var0, var1};
   }

   private static void vane(m.v var0, float var1, float[] var2) {
      float var3 = 0.0F;
      if (var1 > var0.base) {
         float var4 = clamp01((var1 - var0.base) / var0.rise);
         var3 = (float)Math.sqrt(var4 * (2.0F - var4));
         var3 *= 1.0F - var0.taper * smooth(0.1F, 1.0F, var1);
         float var5 = 1.0F - var0.cap;
         if (var1 > var5) {
            float var6 = clamp01((var1 - var5) / var0.cap);
            var3 *= (float)Math.pow(Math.max(0.0, 1.0 - Math.pow(var6, var0.round)), 1.0F / var0.round);
         }
      }

      float var8 = var0.wave == 0.0F ? 0.0F : var0.wave * (float)Math.sin(var1 * 19.0F + var0.seed) * smooth(0.15F, 0.45F, var1);
      float var9 = var0.outer * var3 * (1.0F + var8);
      float var10 = var0.inner * var3 * (1.0F - var8 * 0.8F);
      if (var0.notch > 0.0F) {
         var9 *= 1.0F - var0.notchOuter * smooth(var0.notch - 0.02F, var0.notch + 0.07F, var1);
         var10 *= 1.0F - var0.notchInner * smooth(var0.notch - 0.08F, var0.notch + 0.05F, var1);
      }

      var2[0] = var9;
      var2[1] = var10;
      var2[2] = var0.shaft + var0.bend * var1 * var1;
   }

   private static float barb(float var0, float var1, float var2, float var3, float var4) {
      return (var0 * var3 - Math.abs(var1) * var2 * 1.05F) / var4;
   }

   private static boolean inFeather(m.v var0, float var1, float var2, float[] var3, float var4, float var5) {
      if (!(var2 < 0.012F) && !(var2 > 0.997F)) {
         float var6 = var1 - var3[2];
         float var7 = 0.018F * (1.0F - 0.6F * var2);
         if (var2 < var0.base + 0.12F && Math.abs(var6) < var7) {
            return true;
         } else {
            float var8 = var6 < 0.0F ? var3[0] : var3[1];
            float var9 = Math.abs(var6);
            if (var9 >= var8) {
               return false;
            } else {
               float var10 = var9 / var8;
               float var11 = var5 / 64.0F;
               float var12 = barb(var2, var6, var4, var5, var11);
               if (var0.splits > 0.0F && var2 > var0.base + 0.08F) {
                  int var13 = (int)Math.floor(var12);
                  int var14 = var6 < 0.0F ? 0 : 1;
                  if (hash(var13 * 2 + var14, var0.seed) < var0.splits) {
                     float var15 = 1.0F - var0.splitDepth * (0.35F + 0.65F * hash(var13 * 2 + var14, var0.seed + 7));
                     if (var10 > var15) {
                        float var16 = Math.abs(fract(var12) - 0.5F);
                        float var17 = (var10 - var15) / Math.max(0.05F, 1.0F - var15);
                        if (var16 < 0.05F + 0.2F * var17) {
                           return false;
                        }
                     }
                  }
               }

               if (var0.fluff > 0.0F && var2 < var0.base + var0.fluff) {
                  float var18 = (var2 - var0.base) / var0.fluff;
                  float var19 = hash((int)Math.floor(var12 * 2.3F) * 2 + (var6 < 0.0F ? 0 : 1), var0.seed + 13);
                  if (var10 > 0.45F + 0.55F * var18 + 0.25F * var19) {
                     return false;
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static void feather(int[] var0, int[] var1, m.w var2, m.v var3) {
      int var4 = var2.w;
      int var5 = var2.h;
      float[][] var6 = new float[var5 * 3][3];

      for (int var7 = 0; var7 < var6.length; var7++) {
         float var8 = 1.0F - (var7 + 0.5F) / (var5 * 3.0F);
         vane(var3, var8, var6[var7]);
      }

      float[] var29 = new float[3];
      float[] var30 = new float[3];
      float[] var9 = new float[3];

      for (int var10 = 0; var10 < var5; var10++) {
         float var11 = 1.0F - (var10 + 0.5F) / var5;
         vane(var3, var11, var29);
         vane(var3, Math.min(1.0F, var11 + 0.004F), var30);
         vane(var3, Math.max(0.0F, var11 - 0.004F), var9);

         for (int var12 = 0; var12 < var4; var12++) {
            float var13 = (var12 + 0.5F) / var4;
            int var14 = 0;

            for (int var15 = 0; var15 < 3; var15++) {
               float[] var16 = var6[var10 * 3 + var15];
               float var17 = 1.0F - (var10 * 3 + var15 + 0.5F) / (var5 * 3.0F);

               for (int var18 = 0; var18 < 3; var18++) {
                  if (inFeather(var3, (var12 + (var18 + 0.5F) / 3.0F) / var4, var17, var16, var4, var5)) {
                     var14++;
                  }
               }
            }

            float var36 = var14 / 9.0F;
            float var38 = var13 - var29[2];
            float var40 = Math.max(1.0E-4F, var38 < 0.0F ? var29[0] : var29[1]);
            float var42 = Math.abs(var38);
            float var19 = Math.min(1.0F, var42 / var40);
            int var20 = var38 < 0.0F ? 0 : 1;
            float var21 = (var30[var20] - var9[var20]) / 0.008F * var4 / var5;
            float var22 = (var40 - var42) * var4 / (float)Math.sqrt(1.0F + var21 * var21);
            float var23 = barb(var11, var38, var4, var5, var5 / 64.0F);
            float var24 = 0.5F + 0.5F * (float)Math.cos((Math.PI * 2) * var23);
            var24 *= var24;
            var24 *= var24;
            float var25 = 0.93F + 0.045F * (float)Math.sin(Math.PI * var19) - 0.07F * var19 * var19 * var19 - 0.05F * var24;
            var25 -= 0.075F * (1.0F - smooth(0.0F, 2.4F, var22));
            float var26 = 0.024F - 0.016F * var11;
            boolean var27 = var42 < var26 && var11 > 0.01F;
            if (var27) {
               float var28 = var42 / var26;
               var25 = 0.99F - 0.22F * var28 * var28;
            }

            if (var11 < var3.base + var3.fluff) {
               var25 = lerp(var25, 0.97F, 0.5F * (1.0F - clamp01((var11 - var3.base) / Math.max(0.01F, var3.fluff))));
            }

            var25 -= 0.035F * smooth(0.86F, 1.0F, var11);
            put(var0, 2048, var2.x + var12, var2.y + var10, var36 > 0.0F ? var25 : 0.85F, var36);
         }
      }

      int var31 = var4 / 2;
      int var32 = var5 / 2;
      int var33 = var2.x / 2;
      int var34 = var2.y / 2;
      float[] var35 = new float[3];

      for (int var37 = 0; var37 < var32; var37++) {
         for (int var39 = 0; var39 < var31; var39++) {
            int var41 = 0;
            float var43 = 0.0F;

            for (int var44 = 0; var44 < 2; var44++) {
               float var46 = 1.0F - (var37 * 2 + var44 + 0.5F) / var5;
               vane(var3, var46, var35);

               for (int var47 = 0; var47 < 2; var47++) {
                  float var48 = (var39 * 2 + var47 + 0.5F) / var4;
                  if (inFeather(var3, var48, var46, var35, var4, var5)) {
                     var41++;
                     float var49 = var48 - var35[2];
                     float var52 = Math.max(1.0E-4F, var49 < 0.0F ? var35[0] : var35[1]);
                     float var55 = Math.min(1.0F, Math.abs(var49) / var52);
                     float var56 = Math.abs(var49) < 0.03F ? 1.0F - Math.abs(var49) / 0.03F : 0.0F;

                     float var57 = switch (var3.glow) {
                        case 0 -> 0.18F + 0.95F * (float)Math.pow(smooth(0.45F, 1.0F, var55), 1.3) + 0.35F * var56;
                        case 1 -> 0.55F + 0.45F * smooth(0.2F, 1.0F, var55) + 0.08F * (float)Math.sin(var46 * 40.0F + var3.seed);
                        case 2 -> 0.75F * smooth(0.55F, 1.0F, var55) * smooth(0.45F, 0.95F, var46) + 0.15F * var56;
                        default -> 0.3F * smooth(0.2F, 1.0F, var55);
                     };
                     var43 += clamp01(var57);
                  }
               }
            }

            float var45 = var41 == 0 ? 0.0F : var43 / 4.0F;
            put(var1, 1024, var33 + var39, var34 + var37, 1.0F, var45);
         }
      }
   }

   private static void scales(int[] var0, int[] var1, m.w var2, float var3, float var4, boolean var5) {
      for (int var6 = 0; var6 < var2.h; var6++) {
         for (int var7 = 0; var7 < var2.w; var7++) {
            float var8 = (var6 + 0.5F) / var2.h;
            float[] var9 = scale(var7 + 0.5F, var6 + 0.5F, var3 * (var5 ? 1.0F + 0.6F * var8 : 1.0F), var4);
            float var10 = 1.0F;
            if (var5) {
               float var11 = var3 * 1.6F * 0.75F;
               float var12 = var2.h - var11 * 0.55F - var11 * 0.45F * var9[2];
               var10 = clamp01(var12 - var6 + 0.5F);
            }

            put(var0, 2048, var2.x + var7, var2.y + var6, var9[0], var10);
         }
      }

      for (int var13 = 0; var13 < var2.h / 2; var13++) {
         for (int var14 = 0; var14 < var2.w / 2; var14++) {
            float[] var15 = scale(var14 * 2 + 1, var13 * 2 + 1, var3, var4);
            put(var1, 1024, var2.x / 2 + var14, var2.y / 2 + var13, 1.0F, 0.08F + 0.5F * var15[1]);
         }
      }
   }

   private static float[] scale(float var0, float var1, float var2, float var3) {
      float var4 = var2 * 2.0F * var3;
      float var5 = var2 * 1.6F * 0.75F;
      float var6 = (float)Math.floor(var1 / var5);
      float var7 = var0 / var4 + (((int)var6 & 1) == 0 ? 0.0F : 0.5F);
      float var8 = fract(var7) - 0.5F;
      float var9 = fract(var1 / var5);
      float var10 = 1.0F - 4.0F * var8 * var8;
      float var11 = 0.62F + 0.38F * var10;
      float var12 = var9 / Math.max(0.2F, var11);
      float var13 = 0.94F - 0.1F * smooth(0.55F, 1.0F, var12) + 0.03F * (1.0F - Math.abs(var8) * 2.0F) - 0.05F * (1.0F - smooth(0.0F, 0.2F, var9));
      float var14 = smooth(0.75F, 1.0F, var12) * (var12 < 1.08F ? 1 : 0);
      return new float[]{var13, var14, var10};
   }

   private static void limb(int[] var0, int[] var1) {
      m.w var2 = LIMB;

      for (int var3 = 0; var3 < var2.h; var3++) {
         float var4 = (var3 + 0.5F) / var2.h;

         for (int var5 = 0; var5 < var2.w; var5++) {
            float[] var6 = scale(var5 + 0.5F, var3 + 0.5F, 3.6F, 1.0F);
            float var7 = var6[0] * (0.92F + 0.08F * (float)Math.sin(Math.PI * var4));
            put(var0, 2048, var2.x + var5, var2.y + var3, var7, 1.0F);
         }
      }

      for (int var8 = 0; var8 < var2.h / 2; var8++) {
         for (int var9 = 0; var9 < var2.w / 2; var9++) {
            float var10 = (var8 * 2 + 1.0F) / var2.h;
            put(var1, 1024, var2.x / 2 + var9, var2.y / 2 + var8, 1.0F, 0.25F + 0.45F * (1.0F - Math.abs(var10 - 0.5F) * 2.0F));
         }
      }
   }

   private static void bone(int[] var0, int[] var1) {
      m.w var2 = BONE;

      for (int var3 = 0; var3 < var2.h; var3++) {
         float var4 = (var3 + 0.5F) / var2.h;

         for (int var5 = 0; var5 < var2.w; var5++) {
            float var6 = (var5 + 0.5F) / var2.w;
            float var7 = 0.0F;

            for (float var11 : new float[]{0.22F, 0.5F, 0.74F}) {
               float var12 = Math.abs(var6 - var11) * 40.0F;
               var7 = Math.max(var7, (float)Math.exp(-var12 * var12));
            }

            float var15 = 0.62F + 0.36F * (float)Math.sin(Math.PI * var4) - 0.16F * var7 + 0.04F * (noise(var5 * 0.08F, var3 * 0.3F, 5) - 0.5F);
            put(var0, 2048, var2.x + var5, var2.y + var3, var15, 1.0F);
         }
      }

      for (int var13 = 0; var13 < var2.h / 2; var13++) {
         for (int var14 = 0; var14 < var2.w / 2; var14++) {
            put(var1, 1024, var2.x / 2 + var14, var2.y / 2 + var13, 1.0F, 0.0F);
         }
      }
   }

   private static void claw(int[] var0, int[] var1) {
      m.w var2 = CLAW;

      for (int var3 = 0; var3 < var2.h; var3++) {
         for (int var4 = 0; var4 < var2.w; var4++) {
            int var5 = 0;

            for (int var6 = 0; var6 < 3; var6++) {
               for (int var7 = 0; var7 < 3; var7++) {
                  float var8 = 1.0F - (var3 + (var6 + 0.5F) / 3.0F) / var2.h;
                  float var9 = (var4 + (var7 + 0.5F) / 3.0F) / var2.w;
                  float var10 = 0.42F * (float)Math.pow(Math.max(0.0F, 1.0F - var8), 0.85);
                  float var11 = 0.38F + 0.3F * var8 * var8;
                  if (var8 > 0.02F && Math.abs(var9 - var11) < var10 / 2.0F) {
                     var5++;
                  }
               }
            }

            float var14 = 1.0F - (var3 + 0.5F) / var2.h;
            float var15 = (var4 + 0.5F) / var2.w;
            float var16 = Math.max(0.01F, 0.42F * (float)Math.pow(Math.max(0.0F, 1.0F - var14), 0.85));
            float var17 = (var15 - (0.38F + 0.3F * var14 * var14)) / (var16 / 2.0F);
            float var18 = 0.97F - 0.25F * var17 * var17 - 0.18F * (1.0F - smooth(0.0F, 0.3F, var14)) - 0.05F * (0.5F + 0.5F * (float)Math.cos(var14 * 70.0F));
            put(var0, 2048, var2.x + var4, var2.y + var3, var18, var5 / 9.0F);
         }
      }

      for (int var12 = 0; var12 < var2.h / 2; var12++) {
         for (int var13 = 0; var13 < var2.w / 2; var13++) {
            put(var1, 1024, var2.x / 2 + var13, var2.y / 2 + var12, 1.0F, 0.0F);
         }
      }
   }

   private static void ember(int[] var0) {
      m.w var1 = EMBER;

      for (int var2 = 0; var2 < var1.h / 2; var2++) {
         for (int var3 = 0; var3 < var1.w / 2; var3++) {
            float var4 = (var3 + 0.5F) / (var1.w / 2.0F) * 2.0F - 1.0F;
            float var5 = (var2 + 0.5F) / (var1.h / 2.0F) * 2.0F - 1.0F;
            float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
            float var7 = clamp01(1.0F - var6);
            put(var0, 1024, var1.x / 2 + var3, var1.y / 2 + var2, 1.0F, var7 * var7 * (0.6F + 0.4F * var7));
         }
      }
   }

   private static void membrane(int[] var0, int[] var1) {
      m.w var2 = MEMBRANE;
      float[][] var3 = dragonOutline();
      float[][] var4 = dragonVeins();

      for (int var5 = 0; var5 < 2; var5++) {
         int var6 = var5 == 0 ? var2.w : var2.w / 2;
         int var7 = var5 == 0 ? var2.h : var2.h / 2;
         int var8 = var5 == 0 ? var2.x : var2.x / 2;
         int var9 = var5 == 0 ? var2.y : var2.y / 2;
         float var10 = 38.5F / var6;

         for (int var11 = 0; var11 < var7; var11++) {
            for (int var12 = 0; var12 < var6; var12++) {
               float var13 = -2.5F + (var12 + 0.5F) * var10;
               float var14 = -9.5F + (var11 + 0.5F) * var10;
               float var15 = dragonDistance(var13, var14, var3);
               float var16 = clamp01(0.5F + var15 / var10);
               if (var16 <= 0.0F) {
                  if (var5 == 0) {
                     put(var0, 2048, var8 + var12, var9 + var11, 0.8F, 0.0F);
                  } else {
                     put(var1, 1024, var8 + var12, var9 + var11, 1.0F, 0.0F);
                  }
               } else {
                  float var17 = 99.0F;

                  for (float[] var21 : var4) {
                     var17 = Math.min(var17, segment(var13, var14, var21[0], var21[1], var21[2], var21[3]) - var21[4]);
                  }

                  float var22 = trailingDistance(var13, var14);
                  if (var5 == 0) {
                     float var23 = noise(var13 * 1.4F, var14 * 1.4F, 3) * 0.6F + noise(var13 * 3.1F, var14 * 3.1F, 4) * 0.4F;
                     float var25 = 0.86F + 0.08F * (var23 - 0.5F);
                     var25 -= 0.025F * (0.5F + 0.5F * (float)Math.sin(var22 * 9.0F));
                     var25 -= 0.3F * (1.0F - smooth(0.0F, 0.16F, var17));
                     var25 += 0.05F * (1.0F - smooth(0.0F, 0.5F, var17 + 0.1F));
                     var25 *= 0.78F + 0.22F * smooth(0.0F, 1.1F, var22);
                     put(var0, 2048, var8 + var12, var9 + var11, var25, var16);
                  } else {
                     float var24 = 0.9F * (1.0F - smooth(0.0F, 0.42F, var17)) + 0.25F * (1.0F - smooth(0.0F, 0.45F, var22));
                     put(var1, 1024, var8 + var12, var9 + var11, 1.0F, var16 * clamp01(var24));
                  }
               }
            }
         }
      }
   }

   static float[][] dragonOutline() {
      return new float[][]{D_SHOULDER, D_ELBOW, D_WRIST, D_TIPS[0], D_TIPS[1], D_TIPS[2], D_TIPS[3], D_BODY};
   }

   private static float dragonDistance(float var0, float var1, float[][] var2) {
      float var3 = polygonDistance(var0, var1, var2);

      for (int var4 = 3; var4 < 7; var4++) {
         float[] var5 = var2[var4];
         float[] var6 = var2[(var4 + 1) % var2.length];
         float[] var7 = scallop(var5, var6);
         float var8 = var7[2] - (float)Math.hypot(var0 - var7[0], var1 - var7[1]);
         var3 = Math.min(var3, -var8);
      }

      return var3;
   }

   private static float trailingDistance(float var0, float var1) {
      float var2 = 99.0F;
      float[][] var3 = dragonOutline();

      for (int var4 = 3; var4 < 7; var4++) {
         float[] var5 = scallop(var3[var4], var3[(var4 + 1) % var3.length]);
         var2 = Math.min(var2, Math.abs((float)Math.hypot(var0 - var5[0], var1 - var5[1]) - var5[2]));
      }

      return var2;
   }

   static float[] scallop(float[] var0, float[] var1) {
      float var2 = (var0[0] + var1[0]) / 2.0F;
      float var3 = (var0[1] + var1[1]) / 2.0F;
      float var4 = var1[0] - var0[0];
      float var5 = var1[1] - var0[1];
      float var6 = (float)Math.hypot(var4, var5);
      float var7 = 0.17F * var6;
      float var8 = (var6 * var6 / 4.0F + var7 * var7) / (2.0F * var7);
      float var9 = var5 / var6;
      float var10 = -var4 / var6;
      float[] var11 = new float[]{(D_WRIST[0] + D_SHOULDER[0] + D_TIPS[2][0]) / 3.0F, (D_WRIST[1] + D_SHOULDER[1] + D_TIPS[2][1]) / 3.0F};
      if ((var11[0] - var2) * var9 + (var11[1] - var3) * var10 > 0.0F) {
         var9 = -var9;
         var10 = -var10;
      }

      float var12 = var8 - var7;
      return new float[]{var2 + var9 * var12, var3 + var10 * var12, var8};
   }

   private static float[][] dragonVeins() {
      ArrayList<float[]> var0 = new ArrayList<>();
      float[] var1 = D_WRIST;

      for (int var2 = 0; var2 < 3; var2++) {
         float[] var3 = D_TIPS[var2];
         float[] var4 = D_TIPS[var2 + 1];

         for (float var8 : new float[]{0.3F, 0.62F}) {
            float var9 = var3[0] + (var4[0] - var3[0]) * var8;
            float var10 = var3[1] + (var4[1] - var3[1]) * var8;
            float var11 = var1[0] + (var9 - var1[0]) * 0.86F;
            float var12 = var1[1] + (var10 - var1[1]) * 0.86F;
            var0.add(new float[]{var1[0] + (var9 - var1[0]) * 0.12F, var1[1] + (var10 - var1[1]) * 0.12F, var11, var12, 0.05F});
         }
      }

      for (float var16 : new float[]{0.25F, 0.5F, 0.75F}) {
         float var17 = D_ELBOW[0] + (D_WRIST[0] - D_ELBOW[0]) * var16;
         float var18 = D_ELBOW[1] + (D_WRIST[1] - D_ELBOW[1]) * var16;
         float var19 = D_BODY[0] + (D_TIPS[3][0] - D_BODY[0]) * (0.35F + 0.5F * var16);
         float var20 = D_BODY[1] + (D_TIPS[3][1] - D_BODY[1]) * (0.35F + 0.5F * var16);
         var0.add(new float[]{var17, var18 + 0.6F, var17 + (var19 - var17) * 0.82F, var18 + (var20 - var18) * 0.82F, 0.05F});
      }

      var0.add(new float[]{D_SHOULDER[0] + 1.2F, D_SHOULDER[1] + 1.0F, D_BODY[0] + 3.0F, D_BODY[1] - 3.0F, 0.05F});
      return var0.toArray(new float[0][]);
   }

   private static void butterfly(int[] var0, int[] var1, boolean var2) {
      m.w var3 = var2 ? FORE : HIND;
      m.w var4 = var2 ? FORE_SPOTS : HIND_SPOTS;
      float[][] var5 = var2 ? FORE_OUTLINE : HIND_OUTLINE;
      float var6 = var2 ? -1.0F : -1.0F;
      float var7 = var2 ? -13.2F : -0.6F;
      float var8 = var2 ? 17.4F : 15.4F;
      float var9 = 0.0F;

      for (float[] var13 : var5) {
         var9 = Math.max(var9, (float)Math.hypot(var13[0], var13[1]));
      }

      float[][] var31 = rays(var5, var2);

      for (int var32 = 0; var32 < 3; var32++) {
         m.w var33 = var32 == 2 ? var4 : var3;
         int var34 = var32 == 1 ? var3.w / 2 : var33.w;
         int var14 = var32 == 1 ? var3.h / 2 : var33.h;
         int var15 = var32 == 1 ? var3.x / 2 : var33.x;
         int var16 = var32 == 1 ? var3.y / 2 : var33.y;
         float var17 = var8 / var34;

         for (int var18 = 0; var18 < var14; var18++) {
            for (int var19 = 0; var19 < var34; var19++) {
               float var20 = var6 + (var19 + 0.5F) * var17;
               float var21 = var7 + (var18 + 0.5F) * var17;
               float var22 = polygonDistance(var20, var21, var5);
               float var23 = clamp01(0.5F + var22 / var17);
               float var24 = smooth(0.42F, 0.62F, (float)Math.hypot(var20, var21) / var9);
               float var25 = var24 * (1.0F - smooth(1.15F, 1.45F, var22));
               float var26 = 99.0F;

               for (float[] var30 : var31) {
                  var26 = Math.min(var26, segment(var20, var21, var30[0], var30[1], var30[2], var30[3]) - 0.07F);
               }

               float var35 = spot(var20, var21, var22, var24, var2, var5);
               if (var32 == 0) {
                  float var36 = 0.5F + 0.5F * (float)Math.sin(var20 * 9.0F) * (float)Math.sin(var21 * 9.0F);
                  float var38 = 0.95F + 0.03F * (var36 - 0.5F);
                  var38 = lerp(var38, 0.3F, 1.0F - smooth(0.0F, 0.09F, var26));
                  var38 = lerp(var38, 0.085F, var25);
                  if (!var2) {
                     float var42 = (float)Math.hypot(var20 - EYE[0], var21 - EYE[1]);
                     var38 = lerp(var38, 0.07F, 1.0F - smooth(1.45F, 1.6F, var42));
                  }

                  put(var0, 2048, var15 + var19, var16 + var18, var23 > 0.0F ? var38 : 0.9F, var23);
               } else if (var32 == 1) {
                  float var37 = 1.0F - smooth(0.05F, 0.35F, var22);
                  float var41 = Math.max(var35, 0.55F * var37 * var24) + 0.12F * (1.0F - smooth(0.0F, 0.12F, var26)) * (1.0F - var25);
                  put(var1, 1024, var15 + var19, var16 + var18, 1.0F, var23 * clamp01(var41));
               } else {
                  put(var0, 2048, var15 + var19, var16 + var18, 1.0F, var23 * var35);
               }
            }
         }
      }
   }

   private static float spot(float var0, float var1, float var2, float var3, boolean var4, float[][] var5) {
      float var6 = 0.0F;
      float[][] var7 = var4 ? FORE_DOTS : HIND_DOTS;

      for (float[] var11 : var7) {
         float var12 = (float)Math.hypot(var0 - var11[0], var1 - var11[1]);
         var6 = Math.max(var6, clamp01((var11[2] - var12) * 9.0F));
      }

      if (var4) {
         for (float[] var18 : APEX_SPOTS) {
            float var19 = (float)Math.hypot(var0 - var18[0], var1 - var18[1]);
            var6 = Math.max(var6, clamp01((var18[2] - var19) * 10.0F));
         }
      } else {
         float var15 = (float)Math.hypot(var0 - EYE[0], var1 - EYE[1]);
         var6 = Math.max(var6, clamp01((var15 - 1.5F) * 12.0F) * clamp01((2.05F - var15) * 12.0F));
         var6 = Math.max(var6, clamp01((0.42F - (float)Math.hypot(var0 - EYE[0] + 0.35F, var1 - EYE[1] + 0.35F)) * 12.0F));
      }

      return var6;
   }

   private static float[][] dots(float[][] var0, float var1, float var2, int var3) {
      int var4 = var0.length;
      float var5 = 0.0F;
      float var6 = 0.0F;

      for (float[] var10 : var0) {
         var5 += var10[0] / var4;
         var6 += var10[1] / var4;
      }

      float[][] var20 = new float[var3][];

      for (int var21 = 0; var21 < var3; var21++) {
         float var22 = var1 + (var2 - var1) * (var21 + 0.5F) / var3;
         int var23 = Math.min(var4 - 1, Math.round(var22 * var4));
         float[] var11 = var0[var23];
         float[] var12 = var0[(var23 + 1) % var4];
         float[] var13 = var0[(var23 - 1 + var4) % var4];
         float var14 = var12[0] - var13[0];
         float var15 = var12[1] - var13[1];
         float var16 = (float)Math.hypot(var14, var15);
         float var17 = -var15 / var16;
         float var18 = var14 / var16;
         if ((var5 - var11[0]) * var17 + (var6 - var11[1]) * var18 < 0.0F) {
            var17 = -var17;
            var18 = -var18;
         }

         float var19 = 0.26F + 0.1F * (float)Math.sin(var21 * 2.4F);
         var20[var21] = new float[]{var11[0] + var17 * 0.72F, var11[1] + var18 * 0.72F, var19};
      }

      return var20;
   }

   private static float[][] rays(float[][] var0, boolean var1) {
      int var2 = var1 ? 9 : 7;
      float[][] var3 = new float[var2 + 2][];
      int var4 = var0.length;
      int var5 = var1 ? var4 * 18 / 96 : var4 * 10 / 96;
      int var6 = var1 ? var4 * 70 / 96 : var4 * 82 / 96;

      for (int var7 = 0; var7 < var2; var7++) {
         float[] var8 = var0[var5 + (var6 - var5) * var7 / (var2 - 1)];
         float var9 = var8[0] * 0.18F;
         float var10 = var8[1] * 0.18F + (var1 ? -0.1F : 1.4F);
         var3[var7] = new float[]{var9, var10, var8[0], var8[1]};
      }

      float var11 = var1 ? 6.5F : 5.0F;
      float var12 = var1 ? -4.0F : 5.4F;
      var3[var2] = new float[]{var11 - 1.3F, var12 - 1.4F, var11 + 1.4F, var12 + 0.9F};
      var3[var2 + 1] = new float[]{var1 ? 0.6F : 0.5F, var1 ? -0.2F : 1.8F, var11, var12};
      return var3;
   }

   private static float[][] spline(float[][] var0, int var1) {
      int var2 = var0.length;
      float[][] var3 = new float[var1][2];

      for (int var4 = 0; var4 < var1; var4++) {
         float var5 = (float)(var4 * var2) / var1;
         int var6 = (int)Math.floor(var5);
         float var7 = var5 - var6;
         float[] var8 = var0[(var6 - 1 + var2) % var2];
         float[] var9 = var0[var6 % var2];
         float[] var10 = var0[(var6 + 1) % var2];
         float[] var11 = var0[(var6 + 2) % var2];

         for (int var12 = 0; var12 < 2; var12++) {
            var3[var4][var12] = 0.5F
               * (
                  2.0F * var9[var12]
                     + (-var8[var12] + var10[var12]) * var7
                     + (2.0F * var8[var12] - 5.0F * var9[var12] + 4.0F * var10[var12] - var11[var12]) * var7 * var7
                     + (-var8[var12] + 3.0F * var9[var12] - 3.0F * var10[var12] + var11[var12]) * var7 * var7 * var7
               );
         }
      }

      return var3;
   }

   static float polygonDistance(float var0, float var1, float[][] var2) {
      float var3 = Float.MAX_VALUE;
      boolean var4 = false;
      int var5 = var2.length;
      int var6 = 0;

      for (int var7 = var5 - 1; var6 < var5; var7 = var6++) {
         float[] var8 = var2[var6];
         float[] var9 = var2[var7];
         var3 = Math.min(var3, segment(var0, var1, var8[0], var8[1], var9[0], var9[1]));
         if (var8[1] > var1 != var9[1] > var1 && var0 < (var9[0] - var8[0]) * (var1 - var8[1]) / (var9[1] - var8[1]) + var8[0]) {
            var4 = !var4;
         }
      }

      return var4 ? var3 : -var3;
   }

   static float segment(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - var2;
      float var7 = var5 - var3;
      float var8 = var6 * var6 + var7 * var7;
      float var9 = var8 == 0.0F ? 0.0F : clamp01(((var0 - var2) * var6 + (var1 - var3) * var7) / var8);
      return (float)Math.hypot(var0 - var2 - var6 * var9, var1 - var3 - var7 * var9);
   }

   private static void put(int[] var0, int var1, int var2, int var3, float var4, float var5) {
      int var6 = Math.round(clamp01(var4) * 255.0F);
      int var7 = Math.round(clamp01(var5) * 255.0F);
      var0[var3 * var1 + var2] = var7 << 24 | var6 << 16 | var6 << 8 | var6;
   }

   static int[] halve(int[] var0, int var1, int var2) {
      int var3 = Math.max(1, var1 / 2);
      int var4 = Math.max(1, var2 / 2);
      int[] var5 = new int[var3 * var4];

      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            int var8 = 0;
            int var9 = 0;
            int var10 = 0;
            int var11 = 0;
            int var12 = 0;
            int var13 = 0;
            int var14 = 0;
            int var15 = 0;

            for (int var16 = 0; var16 < 4; var16++) {
               int var17 = Math.min(var1 - 1, var7 * 2 + (var16 & 1));
               int var18 = Math.min(var2 - 1, var6 * 2 + (var16 >> 1));
               int var19 = var0[var18 * var1 + var17];
               int var20 = var19 >>> 24;
               var8 += var20;
               var9 += (var19 >> 16 & 0xFF) * var20;
               var10 += (var19 >> 8 & 0xFF) * var20;
               var11 += (var19 & 0xFF) * var20;
               var13 += var19 >> 16 & 0xFF;
               var14 += var19 >> 8 & 0xFF;
               var15 += var19 & 0xFF;
               var12++;
            }

            int var21 = (var8 + 2) / 4;
            int var22 = var8 > 0 ? var9 / var8 : var13 / var12;
            int var23 = var8 > 0 ? var10 / var8 : var14 / var12;
            int var24 = var8 > 0 ? var11 / var8 : var15 / var12;
            var5[var6 * var3 + var7] = var21 << 24 | var22 << 16 | var23 << 8 | var24;
         }
      }

      return var5;
   }

   static float noise(float var0, float var1, int var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = (int)Math.floor(var1);
      float var5 = var0 - var3;
      float var6 = var1 - var4;
      var5 = var5 * var5 * (3.0F - 2.0F * var5);
      var6 = var6 * var6 * (3.0F - 2.0F * var6);
      float var7 = hash(var3 + var4 * 7919, var2);
      float var8 = hash(var3 + 1 + var4 * 7919, var2);
      float var9 = hash(var3 + (var4 + 1) * 7919, var2);
      float var10 = hash(var3 + 1 + (var4 + 1) * 7919, var2);
      return lerp(lerp(var7, var8, var5), lerp(var9, var10, var5), var6);
   }

   static float hash(int var0, int var1) {
      int var2 = var0 * 668265261 ^ var1 * 374761393;
      var2 ^= var2 >>> 15;
      var2 *= -2048144789;
      var2 ^= var2 >>> 13;
      var2 *= -1028477387;
      var2 ^= var2 >>> 16;
      return (var2 & 16777215) / 1.6777216E7F;
   }

   static float fract(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = clamp01((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   record v(
      float shaft,
      float outer,
      float inner,
      float base,
      float rise,
      float taper,
      float cap,
      float round,
      float notch,
      float notchOuter,
      float notchInner,
      float wave,
      float bend,
      float splits,
      float splitDepth,
      float fluff,
      int glow,
      int seed
   ) {
   }

   static final class w {
      final int x;
      final int y;
      final int w;
      final int h;
      final float u0;
      final float v0;
      final float u1;
      final float v1;

      w(int var1, int var2, int var3, int var4) {
         this.x = var1;
         this.y = var2;
         this.w = var3;
         this.h = var4;
         this.u0 = var1 / 2048.0F;
         this.v0 = var2 / 1024.0F;
         this.u1 = (var1 + var3) / 2048.0F;
         this.v1 = (var2 + var4) / 1024.0F;
      }

      float u(float var1) {
         return this.u0 + (this.u1 - this.u0) * var1;
      }

      float v(float var1) {
         return this.v1 + (this.v0 - this.v1) * var1;
      }

      float vDown(float var1) {
         return this.v0 + (this.v1 - this.v0) * var1;
      }
   }
}
