package dev.uwuclient.ei;

import dev.uwuclient.qo;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_156;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;

final class j {
   private static final Map<class_2960, Integer> TONES = new ConcurrentHashMap<>();
   private static final int NONE = 0;
   private static final int READING = 1;
   private static final int[][] REGIONS = new int[][]{
      {8, 0, 16, 8, 15},
      {0, 8, 8, 12, 10},
      {16, 8, 24, 12, 10},
      {24, 8, 32, 16, 12},
      {8, 8, 16, 10, 8},
      {32, 0, 64, 16, 16},
      {20, 20, 28, 32, 12},
      {20, 36, 28, 48, 12},
      {44, 20, 48, 32, 6},
      {44, 36, 48, 48, 6},
      {36, 52, 40, 64, 6},
      {52, 52, 56, 64, 6},
      {4, 20, 8, 32, 5},
      {4, 36, 8, 48, 5},
      {20, 52, 24, 64, 5},
      {4, 52, 8, 64, 5}
   };
   private static final boolean[] BARE = new boolean[]{
      false, false, false, false, true, false, false, false, true, false, true, false, false, false, false, false
   };

   private j() {
   }

   static int of(class_2960 var0) {
      dev.uwuclient.e8.g var1 = dev.uwuclient.eb.y.SKINS_3D.enabled() ? dev.uwuclient.eb.y.SKINS_3D.preset() : dev.uwuclient.e8.g.OWN;
      if (var1 != dev.uwuclient.e8.g.OWN) {
         return soften(var1.accent);
      } else {
         Integer var2 = TONES.get(var0);
         if (var2 != null) {
            return var2 == 1 ? 0 : var2;
         } else {
            TONES.put(var0, 1);
            start(var0);
            return 0;
         }
      }
   }

   private static void start(class_2960 var0) {
      class_1044 var1;
      try {
         var1 = class_310.method_1551().method_1531().method_4619(var0);
      } catch (RuntimeException var5) {
         TONES.put(var0, 0);
         return;
      }

      int[] var2 = null;
      if (var1 instanceof class_1043 var3) {
         class_1011 var4 = var3.method_4525();
         if (var4 != null && var4.method_4307() == 64 && var4.method_4323() == 64) {
            var2 = var4.method_61942();
         }
      }

      int[] var6 = var2;
      CompletableFuture.<Integer>supplyAsync(() -> analyse(var6 != null ? var6 : read(var0)), class_156.method_18349()).whenComplete((var1x, var2x) -> {
         if (var2x != null) {
            qo.LOGGER.debug("Halo: no colour from skin {}: {}", var0, var2x.toString());
         }

         TONES.put(var0, var1x == null ? 0 : var1x);
      });
   }

   private static int[] read(class_2960 var0) {
      Optional var1 = class_310.method_1551().method_1478().method_14486(var0);
      if (var1.isEmpty()) {
         return null;
      } else {
         try {
            int[] var4;
            try (InputStream var2 = ((class_3298)var1.get()).method_14482()) {
               class_1011 var3 = class_1011.method_4309(var2);

               try {
                  var4 = var3.method_4307() == 64 && var3.method_4323() == 64 ? var3.method_61942() : null;
               } catch (Throwable var8) {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var7) {
                        var8.addSuppressed(var7);
                     }
                  }

                  throw var8;
               }

               if (var3 != null) {
                  var3.close();
               }
            }

            return var4;
         } catch (IOException var10) {
            return null;
         }
      }
   }

   static int analyse(int[] var0) {
      if (var0 != null && var0.length >= 4096) {
         byte var1 = 36;
         float[] var2 = new float[var1];
         float[] var3 = new float[var1];
         float[] var4 = new float[var1];
         float[] var5 = new float[var1];
         float[] var6 = new float[3];

         for (int var7 = 0; var7 < REGIONS.length; var7++) {
            int[] var8 = REGIONS[var7];
            float var9 = var8[4] / 10.0F;

            for (int var10 = var8[1]; var10 < var8[3]; var10++) {
               for (int var11 = var8[0]; var11 < var8[2]; var11++) {
                  int var12 = var0[var10 * 64 + var11];
                  if (var12 >>> 24 >= 128) {
                     oklab(var12, var6);
                     float var13 = (float)Math.hypot(var6[1], var6[2]);
                     if (!(var13 < 0.035F) && !(var6[0] < 0.2F)) {
                        float var14 = (float)Math.toDegrees(Math.atan2(var6[2], var6[1]));
                        if (var14 < 0.0F) {
                           var14 += 360.0F;
                        }

                        float var15 = var9 * Math.min(1.0F, (var13 - 0.035F) / 0.07F) * (var6[0] > 0.97F ? 0.4F : 1.0F);
                        if (BARE[var7] && var14 > 35.0F && var14 < 85.0F && var13 < 0.13F) {
                           var15 *= 0.15F;
                        }

                        int var16 = Math.min(var1 - 1, (int)(var14 / (360.0F / var1)));
                        var2[var16] += var15;
                        var3[var16] += var6[1] * var15;
                        var4[var16] += var6[2] * var15;
                        var5[var16] += var13 * var15;
                     }
                  }
               }
            }
         }

         int var17 = -1;
         float var18 = 0.0F;
         float var19 = 0.0F;

         for (int var20 = 0; var20 < var1; var20++) {
            var19 += var2[var20];
            float var22 = var2[var20] + 0.6F * (var2[(var20 + 1) % var1] + var2[(var20 + var1 - 1) % var1]);
            if (var22 > var18) {
               var18 = var22;
               var17 = var20;
            }
         }

         if (var17 >= 0 && !(var19 < 6.0F)) {
            float var21 = 0.0F;
            float var23 = 0.0F;
            float var24 = 0.0F;
            float var25 = 0.0F;

            for (int var26 = -1; var26 <= 1; var26++) {
               int var28 = (var17 + var26 + var1) % var1;
               var21 += var3[var28];
               var23 += var4[var28];
               var24 += var5[var28];
               var25 += var2[var28];
            }

            float var27 = (float)Math.atan2(var23 / var25, var21 / var25);
            float var29 = Math.clamp(var24 / var25 * 0.85F, 0.075F, 0.15F);
            return fromOklch(0.8F, var29, var27);
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   static int soften(int var0) {
      float[] var1 = new float[3];
      oklab(var0, var1);
      float var2 = (float)Math.hypot(var1[1], var1[2]);
      if (var2 < 0.03F) {
         return var0 | 0xFF000000;
      } else {
         float var3 = (float)Math.atan2(var1[2], var1[1]);
         return fromOklch(Math.clamp(var1[0], 0.74F, 0.84F), Math.clamp(var2 * 0.8F, 0.08F, 0.16F), var3);
      }
   }

   private static void oklab(int var0, float[] var1) {
      double var2 = linear((var0 >>> 16 & 0xFF) / 255.0);
      double var4 = linear((var0 >>> 8 & 0xFF) / 255.0);
      double var6 = linear((var0 & 0xFF) / 255.0);
      double var8 = Math.cbrt(0.4122214708 * var2 + 0.5363325363 * var4 + 0.0514459929 * var6);
      double var10 = Math.cbrt(0.2119034982 * var2 + 0.6806995451 * var4 + 0.1073969566 * var6);
      double var12 = Math.cbrt(0.0883024619 * var2 + 0.2817188376 * var4 + 0.6299787005 * var6);
      var1[0] = (float)(0.2104542553 * var8 + 0.793617785 * var10 - 0.0040720468 * var12);
      var1[1] = (float)(1.9779984951 * var8 - 2.428592205 * var10 + 0.4505937099 * var12);
      var1[2] = (float)(0.0259040371 * var8 + 0.7827717662 * var10 - 0.808675766 * var12);
   }

   private static int fromOklch(float var0, float var1, float var2) {
      for (int var3 = 0; var3 < 24; var3++) {
         double var4 = var1 * Math.cos(var2);
         double var6 = var1 * Math.sin(var2);
         double var8 = var0 + 0.3963377774 * var4 + 0.2158037573 * var6;
         double var10 = var0 - 0.1055613458 * var4 - 0.0638541728 * var6;
         double var12 = var0 - 0.0894841775 * var4 - 1.291485548 * var6;
         var8 = var8 * var8 * var8;
         var10 = var10 * var10 * var10;
         var12 = var12 * var12 * var12;
         double var14 = 4.0767416621 * var8 - 3.3077115913 * var10 + 0.2309699292 * var12;
         double var16 = -1.2684380046 * var8 + 2.6097574011 * var10 - 0.3413193965 * var12;
         double var18 = -0.0041960863 * var8 - 0.7034186147 * var10 + 1.707614701 * var12;
         if (var14 >= -1.0E-4 && var14 <= 1.0001 && var16 >= -1.0E-4 && var16 <= 1.0001 && var18 >= -1.0E-4 && var18 <= 1.0001 || var3 == 23) {
            return 0xFF000000 | channel(var14) << 16 | channel(var16) << 8 | channel(var18);
         }

         var1 *= 0.9F;
      }

      return -1;
   }

   private static double linear(double var0) {
      return var0 <= 0.04045 ? var0 / 12.92 : Math.pow((var0 + 0.055) / 1.055, 2.4);
   }

   private static int channel(double var0) {
      double var2 = Math.clamp(var0, 0.0, 1.0);
      double var4 = var2 <= 0.0031308 ? var2 * 12.92 : 1.055 * Math.pow(var2, 0.4166666666666667) - 0.055;
      return (int)Math.round(Math.clamp(var4, 0.0, 1.0) * 255.0);
   }
}
