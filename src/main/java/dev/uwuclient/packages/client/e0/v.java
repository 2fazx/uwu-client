package dev.uwuclient.packages.client.e0;

import dev.uwuclient.packages.client.e7.x;

public final class v {
   public static final String VIOLET = "Violet";
   public static final String ACCENT = "Accent";
   public static final String HEAT = "Heat";
   private static final int[][] ACCENT_STOPS = new int[][]{
      {0, 2757968}, {3, 4137336}, {6, 6306232}, {9, 9265390}, {12, 12162047}, {14, 14469375}, {15, 16249087}
   };
   private static final int[][] HEAT_STOPS = new int[][]{
      {0, 1837878}, {3, 4920441}, {6, 10626686}, {9, 15160395}, {12, 16753980}, {14, 16769930}, {15, 16776170}
   };
   private static final int[] ACCENT_DESIGN = ramp(ACCENT_STOPS);
   private static final int[] HEAT_RAMP = ramp(HEAT_STOPS);
   private static int[] accentNow = ACCENT_DESIGN;
   private static int tintedFor = Integer.MIN_VALUE;

   private v() {
   }

   public static String[] names() {
      return new String[]{"Violet", "Accent", "Heat"};
   }

   public static int[] colours(String var0) {
      if ("Heat".equals(var0)) {
         return HEAT_RAMP;
      } else if (!"Accent".equals(var0)) {
         return ACCENT_DESIGN;
      } else {
         if (tintedFor != x.generation()) {
            tintedFor = x.generation();
            int[] var1 = new int[16];

            for (int var2 = 0; var2 < 16; var2++) {
               var1[var2] = x.tint(0xFF000000 | ACCENT_DESIGN[var2]) & 16777215;
            }

            accentNow = var1;
         }

         return accentNow;
      }
   }

   private static int[] ramp(int[][] var0) {
      int[] var1 = new int[16];

      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = 0;

         while (var3 < var0.length - 2 && var0[var3 + 1][0] <= var2) {
            var3++;
         }

         int[] var4 = var0[var3];
         int[] var5 = var0[var3 + 1];
         float var6 = Math.clamp((float)(var2 - var4[0]) / (var5[0] - var4[0]), 0.0F, 1.0F);
         var1[var2] = mixOklab(var4[1], var5[1], var6);
      }

      return var1;
   }

   static int mixOklab(int var0, int var1, float var2) {
      float[] var3 = oklab(var0);
      float[] var4 = oklab(var1);
      return fromOklab(var3[0] + (var4[0] - var3[0]) * var2, var3[1] + (var4[1] - var3[1]) * var2, var3[2] + (var4[2] - var3[2]) * var2);
   }

   private static float toLinear(int var0) {
      float var1 = var0 / 255.0F;
      return var1 <= 0.04045F ? var1 / 12.92F : (float)Math.pow((var1 + 0.055F) / 1.055F, 2.4F);
   }

   private static int toSrgb(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      float var2 = var1 <= 0.0031308F ? var1 * 12.92F : 1.055F * (float)Math.pow(var1, 0.41666666F) - 0.055F;
      return Math.round(Math.clamp(var2, 0.0F, 1.0F) * 255.0F);
   }

   private static float[] oklab(int var0) {
      float var1 = toLinear(var0 >> 16 & 0xFF);
      float var2 = toLinear(var0 >> 8 & 0xFF);
      float var3 = toLinear(var0 & 0xFF);
      float var4 = (float)Math.cbrt(0.41222146F * var1 + 0.53633255F * var2 + 0.051445995F * var3);
      float var5 = (float)Math.cbrt(0.2119035F * var1 + 0.6806995F * var2 + 0.10739696F * var3);
      float var6 = (float)Math.cbrt(0.08830246F * var1 + 0.28171885F * var2 + 0.6299787F * var3);
      return new float[]{
         0.21045426F * var4 + 0.7936178F * var5 - 0.004072047F * var6,
         1.9779985F * var4 - 2.4285922F * var5 + 0.4505937F * var6,
         0.025904037F * var4 + 0.78277177F * var5 - 0.80867577F * var6
      };
   }

   private static int fromOklab(float var0, float var1, float var2) {
      float var3 = var0 + 0.39633778F * var1 + 0.21580376F * var2;
      float var4 = var0 - 0.105561346F * var1 - 0.06385417F * var2;
      float var5 = var0 - 0.08948418F * var1 - 1.2914855F * var2;
      var3 = var3 * var3 * var3;
      var4 = var4 * var4 * var4;
      var5 = var5 * var5 * var5;
      int var6 = toSrgb(4.0767417F * var3 - 3.3077116F * var4 + 0.23096994F * var5);
      int var7 = toSrgb(-1.268438F * var3 + 2.6097574F * var4 - 0.34131938F * var5);
      int var8 = toSrgb(-0.0041960864F * var3 - 0.7034186F * var4 + 1.7076147F * var5);
      return var6 << 16 | var7 << 8 | var8;
   }

}
