package dev.uwuclient.oo;

import java.util.List;

public final class f {
   public static final f ROSE = new f(
      "Rose", 16753612, 13808895, 16761768, 0.55F, 16771312, 16757390, 2757936, "Soft pink, lilac far away and peach drifting through it"
   );
   public static final f LILAC = new f(
      "Lilac", 14066423, 12760575, 16758494, 0.55F, 16116991, 16758482, 1774901, "uwu client's own lilac, with a blush of pink"
   );
   public static final f PEACH = new f(
      "Peach", 16760474, 16766662, 16752824, 0.5F, 16773854, 16753766, 2824212, "Warm apricot and cream, like a summer evening"
   );
   public static final f SUNSET = new f("Sunset", 16752318, 16762250, 16748166, 0.45F, 16770744, 16751196, 2888226, "Pink around you, gold towards the horizon");
   public static final f MINT = new f("Mint", 10154196, 10673407, 13828030, 0.5F, 15794168, 16771256, 861218, "Cool mint and aqua, fresh as the morning");
   public static final f OCEAN = new f("Ocean", 8830975, 9033721, 9235183, 0.5F, 15660287, 16765620, 988722, "Soft sky blue, turning to aqua in the distance");
   public static final f AURORA = new f(
      "Aurora", 8843980, 12096255, 16750290, 0.9F, 15920383, 16762068, 924716, "Mint, violet and pink drifting through each other"
   );
   public static final String CUSTOM = "Custom";
   private static final String CUSTOM_LINE = "Your own colour; the rest of the haze is drawn from it";
   static final List<f> ALL = List.of(ROSE, LILAC, PEACH, SUNSET, MINT, OCEAN, AURORA);
   private static volatile f lastCustom;
   private static volatile int lastRgb;
   public final String name;
   public final int low;
   public final int high;
   public final int pocket;
   public final float pocketShare;
   public final int sun;
   public final int lowSun;
   public final int night;
   public final String line;

   private f(String var1, int var2, int var3, int var4, float var5, int var6, int var7, int var8, String var9) {
      this.name = var1;
      this.low = var2;
      this.high = var3;
      this.pocket = var4;
      this.pocketShare = var5;
      this.sun = var6;
      this.lowSun = var7;
      this.night = var8;
      this.line = var9;
   }

   public static String[] names() {
      String[] var0 = new String[ALL.size() + 1];

      for (int var1 = 0; var1 < ALL.size(); var1++) {
         var0[var1] = ALL.get(var1).name;
      }

      var0[ALL.size()] = "Custom";
      return var0;
   }

   public static f byName(String var0, int var1) {
      for (f var3 : ALL) {
         if (var3.name.equals(var0)) {
            return var3;
         }
      }

      return "Custom".equals(var0) ? from(var1) : ROSE;
   }

   public static f from(int var0) {
      f var1 = lastCustom;
      if (var1 != null && lastRgb == (var0 & 16777215)) {
         return var1;
      } else {
         f var2 = make(var0 & 16777215);
         lastRgb = var0 & 16777215;
         lastCustom = var2;
         return var2;
      }
   }

   private static f make(int var0) {
      float[] var1 = lch(var0);
      float var2 = Math.clamp(var1[0], 0.62F, 0.9F);
      float var3 = Math.min(var1[1], 0.16F);
      float var4 = var1[2];
      int var5 = fromLch(var2, var3, var4);
      int var6 = fromLch(Math.min(var2 + 0.03F, 0.92F), var3 * 0.85F, var4 + 28.0F);
      int var7 = fromLch(Math.min(var2 + 0.02F, 0.92F), var3 * 0.9F, var4 - 32.0F);
      int var8 = fromLch(0.95F, var3 * 0.25F, var4);
      int var9 = mix(fromLch(0.84F, var3 * 0.8F, var4), 16756848, 0.5F);
      int var10 = fromLch(0.2F, var3 * 0.45F, var4);
      return new f("Custom", var5, var6, var7, 0.5F, var8, var9, var10, "Your own colour; the rest of the haze is drawn from it");
   }

   static float channel(int var0, int var1) {
      return (var0 >> 16 - 8 * var1 & 0xFF) / 255.0F;
   }

   static int mix(int var0, int var1, float var2) {
      float[] var3 = oklab(var0);
      float[] var4 = oklab(var1);
      return fromOklab(var3[0] + (var4[0] - var3[0]) * var2, var3[1] + (var4[1] - var3[1]) * var2, var3[2] + (var4[2] - var3[2]) * var2);
   }

   static float[] lch(int var0) {
      float[] var1 = oklab(var0);
      float var2 = (float)Math.toDegrees(Math.atan2(var1[2], var1[1]));
      return new float[]{var1[0], (float)Math.hypot(var1[1], var1[2]), var2 < 0.0F ? var2 + 360.0F : var2};
   }

   static int fromLch(float var0, float var1, float var2) {
      float var3 = (float)Math.cos(Math.toRadians(var2));
      float var4 = (float)Math.sin(Math.toRadians(var2));
      float var5 = 0.0F;
      float var6 = var1;
      if (!fits(var0, var1 * var3, var1 * var4)) {
         for (int var7 = 0; var7 < 14; var7++) {
            float var8 = (var5 + var6) * 0.5F;
            if (fits(var0, var8 * var3, var8 * var4)) {
               var5 = var8;
            } else {
               var6 = var8;
            }
         }

         var1 = var5;
      }

      return fromOklab(var0, var1 * var3, var1 * var4);
   }

   private static boolean fits(float var0, float var1, float var2) {
      float[] var3 = linear(var0, var1, var2);

      for (float var7 : var3) {
         if (var7 < -1.0E-4F || var7 > 1.0001F) {
            return false;
         }
      }

      return true;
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

   private static float[] linear(float var0, float var1, float var2) {
      float var3 = var0 + 0.39633778F * var1 + 0.21580376F * var2;
      float var4 = var0 - 0.105561346F * var1 - 0.06385417F * var2;
      float var5 = var0 - 0.08948418F * var1 - 1.2914855F * var2;
      var3 = var3 * var3 * var3;
      var4 = var4 * var4 * var4;
      var5 = var5 * var5 * var5;
      return new float[]{
         4.0767417F * var3 - 3.3077116F * var4 + 0.23096994F * var5,
         -1.268438F * var3 + 2.6097574F * var4 - 0.34131938F * var5,
         -0.0041960864F * var3 - 0.7034186F * var4 + 1.7076147F * var5
      };
   }

   private static int fromOklab(float var0, float var1, float var2) {
      float[] var3 = linear(var0, var1, var2);
      return toSrgb(var3[0]) << 16 | toSrgb(var3[1]) << 8 | toSrgb(var3[2]);
   }
}
