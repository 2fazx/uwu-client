package dev.uwuclient.packages.client.t;

import dev.uwuclient.er.v;
import java.util.Arrays;

public final class z {
   public static final float DEFAULT_FOCAL = 1.428148F;
   public static final float REFERENCE_DISTANCE = 10.0F;
   public static final float MIN_SCALE = 0.6F;
   public static final float MAX_SCALE = 1.5F;
   public static final double PILE_RADIUS = 1.25;
   public static final float MIN_LIGHTNESS = 0.46F;

   private z() {
   }

   public static float scale(float var0, float var1, float var2) {
      float var3 = var1 / 1.428148F * 10.0F / Math.max(0.05F, var0);
      float var4 = 1.0F + (var3 - 1.0F) * clamp01(var2);
      return Math.max(0.6F, Math.min(1.5F, var4));
   }

   public static int readable(int var0, int var1) {
      int var2 = var0 | 0xFF000000;
      if (lightness(var2) < 0.46F) {
         float[] var3 = hsl(var2);
         float var4 = var3[1] * 0.9F;
         float var5 = var3[2];
         float var6 = 1.0F;

         for (int var7 = 0; var7 < 16; var7++) {
            float var8 = (var5 + var6) / 2.0F;
            if (lightness(fromHsl(var3[0], var4, var8)) < 0.46F) {
               var5 = var8;
            } else {
               var6 = var8;
            }
         }

         var2 = fromHsl(var3[0], var4, var6);
      }

      var2 = v.lerp(var2, var1, 0.12F);
      return var0 & 0xFF000000 | var2 & 16777215;
   }

   static float[] hsl(int var0) {
      float var1 = v.red(var0) / 255.0F;
      float var2 = v.green(var0) / 255.0F;
      float var3 = v.blue(var0) / 255.0F;
      float var4 = Math.max(var1, Math.max(var2, var3));
      float var5 = Math.min(var1, Math.min(var2, var3));
      float var6 = (var4 + var5) / 2.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = var4 - var5;
      if (var9 > 1.0E-6F) {
         var8 = var6 > 0.5F ? var9 / (2.0F - var4 - var5) : var9 / (var4 + var5);
         if (var4 == var1) {
            var7 = (var2 - var3) / var9 + (var2 < var3 ? 6 : 0);
         } else if (var4 == var2) {
            var7 = (var3 - var1) / var9 + 2.0F;
         } else {
            var7 = (var1 - var2) / var9 + 4.0F;
         }

         var7 /= 6.0F;
      }

      return new float[]{var7, var8, var6};
   }

   static int fromHsl(float var0, float var1, float var2) {
      if (var1 <= 1.0E-6F) {
         return v.argb(1.0F, var2, var2, var2);
      } else {
         float var3 = var2 < 0.5F ? var2 * (1.0F + var1) : var2 + var1 - var2 * var1;
         float var4 = 2.0F * var2 - var3;
         return v.argb(1.0F, hue(var4, var3, var0 + 0.33333334F), hue(var4, var3, var0), hue(var4, var3, var0 - 0.33333334F));
      }
   }

   private static float hue(float var0, float var1, float var2) {
      var2 = var2 < 0.0F ? var2 + 1.0F : (var2 > 1.0F ? var2 - 1.0F : var2);
      if (var2 < 0.16666667F) {
         return var0 + (var1 - var0) * 6.0F * var2;
      } else if (var2 < 0.5F) {
         return var1;
      } else {
         return var2 < 0.6666667F ? var0 + (var1 - var0) * (0.6666667F - var2) * 6.0F : var0;
      }
   }

   public static float lightness(int var0) {
      return (0.299F * v.red(var0) + 0.587F * v.green(var0) + 0.114F * v.blue(var0)) / 255.0F;
   }

   public static float contrast(int var0, int var1) {
      float var2 = luminance(var0);
      float var3 = luminance(var1);
      return (Math.max(var2, var3) + 0.05F) / (Math.min(var2, var3) + 0.05F);
   }

   private static float luminance(int var0) {
      return 0.2126F * linear(v.red(var0)) + 0.7152F * linear(v.green(var0)) + 0.0722F * linear(v.blue(var0));
   }

   private static float linear(int var0) {
      float var1 = var0 / 255.0F;
      return var1 <= 0.04045F ? var1 / 12.92F : (float)Math.pow((var1 + 0.055F) / 1.055F, 2.4F);
   }

   public static int cluster(double[] var0, double[] var1, double[] var2, int var3, double var4, int[] var6) {
      int[] var7 = new int[var3];
      int var8 = 0;

      while (var8 < var3) {
         var7[var8] = var8++;
      }

      double var18 = var4 * var4;

      for (int var10 = 0; var10 < var3; var10++) {
         for (int var11 = var10 + 1; var11 < var3; var11++) {
            double var12 = var0[var10] - var0[var11];
            double var14 = var2[var10] - var2[var11];
            if (var12 * var12 + var14 * var14 <= var18 && Math.abs(var1[var10] - var1[var11]) <= 1.0) {
               int var16 = root(var7, var10);
               int var17 = root(var7, var11);
               if (var16 != var17) {
                  var7[Math.max(var16, var17)] = Math.min(var16, var17);
               }
            }
         }
      }

      int var19 = 0;
      int[] var20 = new int[var3];
      Arrays.fill(var20, -1);

      for (int var21 = 0; var21 < var3; var21++) {
         int var13 = root(var7, var21);
         if (var20[var13] < 0) {
            var20[var13] = var19++;
         }

         var6[var21] = var20[var13];
      }

      return var19;
   }

   private static int root(int[] var0, int var1) {
      while (var0[var1] != var1) {
         var0[var1] = var0[var0[var1]];
         var1 = var0[var1];
      }

      return var1;
   }

   public static String count(int var0) {
      if (var0 < 1000) {
         return Integer.toString(var0);
      } else if (var0 < 10000) {
         int var1 = Math.round(var0 / 100.0F);
         return var1 % 10 == 0 ? var1 / 10 + "k" : var1 / 10 + "." + var1 % 10 + "k";
      } else {
         return Math.round(var0 / 1000.0F) + "k";
      }
   }

   public static String hearts(float var0) {
      int var1 = Math.max(0, Math.round(var0));
      return var1 % 2 == 0 ? Integer.toString(var1 / 2) : var1 / 2 + ".5";
   }

   public static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

}
