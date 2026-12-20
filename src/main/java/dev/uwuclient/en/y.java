package dev.uwuclient.en;

final class y {
   int root;
   int middle;
   int tip;
   int covert;
   int covertTip;
   int sheen;
   int glow;
   int bone;
   int claw;
   int spots;
   private int colour = 1;
   private f design;

   y of(f var1, int var2) {
      int var3 = var2 & 16777215;
      if (var3 == this.colour && var1 == this.design) {
         return this;
      } else {
         this.colour = var3;
         this.design = var1;
         float[] var4 = new float[3];
         toLab(var3, var4);
         float var5 = var4[0];
         float var6 = (float)Math.hypot(var4[1], var4[2]);
         float var7 = (float)Math.atan2(var4[2], var4[1]);
         switch (var1) {
            case SERAPH:
               this.covert = lch(lighter(var5, 0.42F), var6 * 0.55F, var7);
               this.covertTip = lch(lighter(var5, 0.22F), var6 * 0.78F, var7);
               this.root = lch(lighter(var5, 0.3F), var6 * 0.7F, var7);
               this.middle = lch(lighter(var5, 0.06F), var6 * 0.95F, var7);
               this.tip = lch(darker(var5, 0.1F), var6 * 1.08F, var7);
               this.sheen = lch(lighter(var5, 0.55F), var6 * 0.45F, var7);
               this.glow = lch(lighter(var5, 0.4F), var6 * 1.05F + 0.02F, var7);
               this.bone = lch(lighter(var5, 0.3F), var6 * 0.6F, var7);
               this.spots = this.glow;
               this.claw = this.covert;
               break;
            case RAVEN:
               float var8 = 0.15F + 0.28F * var5;
               this.root = lch(var8 + 0.03F, var6 * 0.34F + 0.006F, var7);
               this.middle = lch(var8, var6 * 0.42F + 0.008F, var7);
               this.tip = lch(var8 - 0.035F, var6 * 0.46F + 0.01F, var7 + 0.12F);
               this.covert = lch(var8 + 0.05F, var6 * 0.5F + 0.01F, var7 + 0.18F);
               this.covertTip = lch(var8 + 0.015F, var6 * 0.55F + 0.01F, var7 + 0.25F);
               this.sheen = lch(0.36F + 0.42F * var5, var6 * 0.95F + 0.035F, var7 + 0.35F);
               this.glow = lch(0.55F + 0.35F * var5, var6 * 0.9F + 0.03F, var7 + 0.35F);
               this.bone = this.middle;
               this.spots = this.sheen;
               this.claw = this.covert;
               break;
            case PHOENIX:
               this.root = lch(lighter(var5, 0.72F), var6 * 0.5F, var7 + 0.45F);
               this.middle = lch(var5, var6, var7 + 0.08F);
               this.tip = lch(darker(var5, 0.22F), var6 * 1.18F, var7 - 0.55F);
               this.covert = lch(lighter(var5, 0.55F), var6 * 0.68F, var7 + 0.35F);
               this.covertTip = lch(lighter(var5, 0.18F), var6 * 0.95F, var7 + 0.15F);
               this.sheen = lch(lighter(var5, 0.85F), var6 * 0.35F, var7 + 0.5F);
               this.glow = lch(lighter(var5, 0.45F), var6 * 1.05F, var7 + 0.2F);
               this.spots = lch(lighter(var5, 0.8F), var6 * 0.8F, var7 + 0.6F);
               this.bone = this.covert;
               this.claw = this.covert;
               break;
            case DRAGON:
               this.root = lch(darker(var5, 0.12F), var6 * 0.92F, var7);
               this.middle = lch(darker(var5, 0.28F), var6, var7 - 0.06F);
               this.tip = lch(darker(var5, 0.52F), var6 * 1.02F, var7 - 0.14F);
               this.bone = lch(0.17F + 0.24F * var5, var6 * 0.45F, var7);
               this.covert = lch(darker(var5, 0.4F), var6 * 0.8F, var7);
               this.covertTip = lch(darker(var5, 0.55F), var6 * 0.75F, var7);
               this.claw = lch(0.86F, 0.022F, var7 + 0.9F);
               this.sheen = lch(lighter(var5, 0.2F), var6 * 0.8F, var7);
               this.glow = lch(lighter(var5, 0.5F), var6 * 1.1F + 0.02F, var7 + 0.1F);
               this.spots = this.glow;
               break;
            case BUTTERFLY:
               this.root = lch(lighter(var5, 0.4F), var6 * 0.68F, var7 - 0.3F);
               this.middle = lch(var5, var6, var7);
               this.tip = lch(darker(var5, 0.06F), var6 * 1.15F, var7 + 0.35F);
               this.bone = lch(0.12F + 0.1F * var5, var6 * 0.25F, var7);
               this.spots = lch(0.97F, 0.012F, var7);
               this.covert = lch(lighter(var5, 0.15F), var6 * 1.05F, var7 + (float) Math.PI);
               this.covertTip = this.covert;
               this.sheen = lch(lighter(var5, 0.5F), var6 * 0.6F, var7);
               this.glow = lch(lighter(var5, 0.55F), var6 * 0.95F, var7);
               this.claw = this.bone;
         }

         return this;
      }
   }

   private static float lighter(float var0, float var1) {
      return var0 + (1.0F - var0) * var1 * (0.35F + 0.65F * var0);
   }

   private static float darker(float var0, float var1) {
      return var0 * (1.0F - var1);
   }

   static void toLab(int var0, float[] var1) {
      double var2 = linear(var0 >> 16 & 0xFF);
      double var4 = linear(var0 >> 8 & 0xFF);
      double var6 = linear(var0 & 0xFF);
      double var8 = Math.cbrt(0.4122214708 * var2 + 0.5363325363 * var4 + 0.0514459929 * var6);
      double var10 = Math.cbrt(0.2119034982 * var2 + 0.6806995451 * var4 + 0.1073969566 * var6);
      double var12 = Math.cbrt(0.0883024619 * var2 + 0.2817188376 * var4 + 0.6299787005 * var6);
      var1[0] = (float)(0.2104542553 * var8 + 0.793617785 * var10 - 0.0040720468 * var12);
      var1[1] = (float)(1.9779984951 * var8 - 2.428592205 * var10 + 0.4505937099 * var12);
      var1[2] = (float)(0.0259040371 * var8 + 0.7827717662 * var10 - 0.808675766 * var12);
   }

   static int lch(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var0));
      float var4 = Math.max(0.0F, var1);
      double var5 = Math.cos(var2);
      double var7 = Math.sin(var2);
      double[] var9 = new double[3];
      if (!rgb(var3, var4 * var5, var4 * var7, var9)) {
         double var10 = 0.0;
         double var12 = var4;

         for (int var14 = 0; var14 < 14; var14++) {
            double var15 = (var10 + var12) / 2.0;
            if (rgb(var3, var15 * var5, var15 * var7, var9)) {
               var10 = var15;
            } else {
               var12 = var15;
            }
         }

         rgb(var3, var10 * var5, var10 * var7, var9);
      }

      return 0xFF000000 | encode(var9[0]) << 16 | encode(var9[1]) << 8 | encode(var9[2]);
   }

   private static boolean rgb(double var0, double var2, double var4, double[] var6) {
      double var7 = var0 + 0.3963377774 * var2 + 0.2158037573 * var4;
      double var9 = var0 - 0.1055613458 * var2 - 0.0638541728 * var4;
      double var11 = var0 - 0.0894841775 * var2 - 1.291485548 * var4;
      var7 = var7 * var7 * var7;
      var9 = var9 * var9 * var9;
      var11 = var11 * var11 * var11;
      var6[0] = 4.0767416621 * var7 - 3.3077115913 * var9 + 0.2309699292 * var11;
      var6[1] = -1.2684380046 * var7 + 2.6097574011 * var9 - 0.3413193965 * var11;
      var6[2] = -0.0041960863 * var7 - 0.7034186147 * var9 + 1.707614701 * var11;
      double var13 = 5.0E-4;
      return var6[0] >= -var13 && var6[0] <= 1.0 + var13 && var6[1] >= -var13 && var6[1] <= 1.0 + var13 && var6[2] >= -var13 && var6[2] <= 1.0 + var13;
   }

   private static double linear(int var0) {
      double var1 = var0 / 255.0;
      return var1 <= 0.04045 ? var1 / 12.92 : Math.pow((var1 + 0.055) / 1.055, 2.4);
   }

   private static int encode(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      var2 = var2 <= 0.0031308 ? var2 * 12.92 : 1.055 * Math.pow(var2, 0.4166666666666667) - 0.055;
      return (int)Math.round(var2 * 255.0);
   }

   static int scale(int var0, float var1) {
      int var2 = Math.min(255, Math.round((var0 >> 16 & 0xFF) * var1));
      int var3 = Math.min(255, Math.round((var0 >> 8 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((var0 & 0xFF) * var1));
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   static int mix(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var0 >>> 24;
      int var7 = var1 >> 16 & 0xFF;
      int var8 = var1 >> 8 & 0xFF;
      int var9 = var1 & 0xFF;
      int var10 = var1 >>> 24;
      return Math.round(var6 + (var10 - var6) * var2) << 24
         | Math.round(var3 + (var7 - var3) * var2) << 16
         | Math.round(var4 + (var8 - var4) * var2) << 8
         | Math.round(var5 + (var9 - var5) * var2);
   }

   static int along(int var0, int var1, int var2, float var3) {
      return var3 < 0.5F ? mix(var0, var1, var3 * 2.0F) : mix(var1, var2, var3 * 2.0F - 1.0F);
   }
}
