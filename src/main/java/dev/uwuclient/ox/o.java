package dev.uwuclient.ox;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.util.Arrays;

public final class o {
   private static final float GREY = 0.02F;
   private final float[] key = new float[3];
   private final float[] to = new float[3];
   private o.z design;
   private float l;
   private float c;
   private float h;
   private float amount;
   private boolean started;
   private float hueTurn;
   private float chromaScale;
   private float lightShift;
   private float spread;
   private float greyChroma;
   private float yellow;
   private int generation;
   private final int[] cacheKeys = new int[64];
   private final int[] cacheValues = new int[64];

   public void follow(c var1, y var2, float var3) {
      c.m var4 = var1.colours.get(var2.ordinal());
      o.z var5 = var2 == y.GALAXY ? a.byName(var1.palette.get()).tint : var2.tint;
      this.follow(var5, !var4.original(), var4.colour(), var3);
   }

   public void followPicture(c var1, y var2, float var3) {
      c.m var4 = var1.colours.get(var2.ordinal());
      this.follow(var2 == y.GALAXY ? a.UWUCLIENT.tint : var2.tint, !var4.original(), var4.colour(), var3);
   }

   private void follow(o.z var1, boolean var2, int var3, float var4) {
      boolean var5 = false;
      if (var1 != this.design) {
         this.design = var1;
         lch(var1.key, this.key);
         var5 = true;
      }

      lch(var3, this.to);
      float var6 = this.l;
      float var7 = this.c;
      float var8 = this.h;
      float var9 = this.amount;
      if (!this.started || var4 >= 1.0F || var2 && this.amount <= 0.001F) {
         this.l = this.to[0];
         this.c = this.to[1];
         if (this.to[1] >= 0.02F || !this.started) {
            this.h = this.to[2];
         }

         this.started = true;
      } else if (var2) {
         this.l = this.l + (this.to[0] - this.l) * var4;
         this.c = this.c + (this.to[1] - this.c) * var4;
         if (this.to[1] >= 0.02F) {
            this.h = var7 < 0.02F ? this.to[2] : wrap360(this.h + wrap(this.to[2] - this.h) * var4);
         }

         if (Math.abs(this.to[0] - this.l) < 1.0E-4F && Math.abs(this.to[1] - this.c) < 1.0E-4F && Math.abs(wrap(this.to[2] - this.h)) < 0.05F) {
            this.l = this.to[0];
            this.c = this.to[1];
            if (this.to[1] >= 0.02F) {
               this.h = this.to[2];
            }
         }
      }

      float var10 = var2 ? 1.0F : 0.0F;
      this.amount = !(var4 >= 1.0F) && !(Math.abs(var10 - this.amount) < 1.0E-4F) ? this.amount + (var10 - this.amount) * var4 : var10;
      if (var5 || var6 != this.l || var7 != this.c || var8 != this.h || var9 != this.amount) {
         this.turn();
      }
   }

   private void turn() {
      o.z var1 = this.design;
      this.hueTurn = wrap(this.h - this.key[2]);
      float var2 = this.c / Math.max(this.key[1], 0.02F);
      this.chromaScale = Math.min(Math.max(var2, var1.floor * smoothstep(0.03F, 0.08F, this.c)), var1.cap);
      this.lightShift = Math.clamp(this.l - this.key[0], -var1.darker, var1.lighter);
      this.spread = 1.0F - (1.0F - var1.spread) * smoothstep(15.0F, 75.0F, Math.abs(this.hueTurn));
      this.greyChroma = this.c * var1.greys;
      this.yellow = yellow(this.h);
      this.generation++;
      Arrays.fill(this.cacheKeys, 0);
   }

   public boolean original() {
      return this.amount <= 0.0F;
   }

   public int generation() {
      return this.generation;
   }

   void write(Std140Builder var1) {
      var1.putVec4((float)Math.toRadians(this.hueTurn), this.chromaScale, this.lightShift, this.spread)
         .putVec4(this.greyChroma, this.amount, (float)Math.toRadians(this.key[2]), this.yellow);
   }

   public int carry(int var1) {
      if (this.amount <= 0.0F) {
         return var1;
      } else {
         int var2 = var1 & 16777215;
         int var3 = var2 * -1640531535 >>> 26;
         if (this.cacheKeys[var3] == (var2 | 16777216)) {
            return var1 & 0xFF000000 | this.cacheValues[var3];
         } else {
            int var4 = this.move(var2);
            this.cacheValues[var3] = var4;
            this.cacheKeys[var3] = var2 | 16777216;
            return var1 & 0xFF000000 | var4;
         }
      }
   }

   private int move(int var1) {
      double[] var2 = oklab(var1);
      double var3 = Math.hypot(var2[1], var2[2]);
      double var5 = Math.toRadians(this.key[2]);
      double var7 = var3 > 1.0E-5 ? Math.atan2(var2[2], var2[1]) : var5;
      double var9 = smoothstep(0.02F, 0.08F, (float)var3);
      double var11 = Math.min((double)this.chromaScale, 1.15);
      double var13 = var11 + (this.chromaScale - var11) * var9;
      double var15 = wrapRadians(var7 - var5) * this.spread;
      if (var15 > 0.0) {
         var15 *= 1.0 - 0.75 * this.yellow;
      }

      double var17 = var5 + Math.toRadians(this.hueTurn);
      double var19 = smoothstep(0.12F, 0.6F, (float)var2[0]) * (1.0 - 0.55 * smoothstep(0.8F, 1.0F, (float)var2[0]));
      double var21 = Math.cos(var17 + var15) * var3 * var13 + Math.cos(var17) * this.greyChroma * var19;
      double var23 = Math.sin(var17 + var15) * var3 * var13 + Math.sin(var17) * this.greyChroma * var19;
      double var25 = Math.clamp(var2[0] + this.lightShift * smoothstep(0.25F, 0.5F, (float)var2[0]), 0.0, 1.0);
      double var27 = Math.hypot(var21, var23);
      double var29 = var27 > 1.0E-5 ? Math.atan2(var23, var21) : var17;
      var29 -= Math.toRadians(30.0) * yellow((float)Math.toDegrees(var29)) * (1.0 - smoothstep(0.55F, 0.85F, (float)var25));
      int var31 = fromLab(var25, var27, var29);
      if (this.amount >= 1.0F) {
         return var31;
      } else {
         int var32 = 0;

         for (byte var33 = 16; var33 >= 0; var33 -= 8) {
            float var34 = var1 >> var33 & 0xFF;
            float var35 = var31 >> var33 & 0xFF;
            var32 |= Math.round(var34 + (var35 - var34) * this.amount) << var33;
         }

         return var32;
      }
   }

   private static void lch(int var0, float[] var1) {
      double[] var2 = oklab(var0);
      double var3 = Math.toDegrees(Math.atan2(var2[2], var2[1]));
      var1[0] = (float)var2[0];
      var1[1] = (float)Math.hypot(var2[1], var2[2]);
      var1[2] = (float)(var3 < 0.0 ? var3 + 360.0 : var3);
   }

   private static double[] oklab(int var0) {
      double var1 = linear(var0 >> 16 & 0xFF);
      double var3 = linear(var0 >> 8 & 0xFF);
      double var5 = linear(var0 & 0xFF);
      double var7 = Math.cbrt(0.4122214708 * var1 + 0.5363325363 * var3 + 0.0514459929 * var5);
      double var9 = Math.cbrt(0.2119034982 * var1 + 0.6806995451 * var3 + 0.1073969566 * var5);
      double var11 = Math.cbrt(0.0883024619 * var1 + 0.2817188376 * var3 + 0.6299787005 * var5);
      return new double[]{
         0.2104542553 * var7 + 0.793617785 * var9 - 0.0040720468 * var11,
         1.9779984951 * var7 - 2.428592205 * var9 + 0.4505937099 * var11,
         0.0259040371 * var7 + 0.7827717662 * var9 - 0.808675766 * var11
      };
   }

   private static int fromLab(double var0, double var2, double var4) {
      double var6 = Math.cos(var4);
      double var8 = Math.sin(var4);
      double[] var10 = new double[3];
      if (!linear(var0, var2 * var6, var2 * var8, var10)) {
         double var11 = 0.0;
         double var13 = var2;

         for (int var15 = 0; var15 < 16; var15++) {
            double var16 = (var11 + var13) * 0.5;
            if (linear(var0, var16 * var6, var16 * var8, var10)) {
               var11 = var16;
            } else {
               var13 = var16;
            }
         }

         linear(var0, var11 * var6, var11 * var8, var10);
      }

      return encode(var10[0]) << 16 | encode(var10[1]) << 8 | encode(var10[2]);
   }

   private static boolean linear(double var0, double var2, double var4, double[] var6) {
      double var7 = var0 + 0.3963377774 * var2 + 0.2158037573 * var4;
      double var9 = var0 - 0.1055613458 * var2 - 0.0638541728 * var4;
      double var11 = var0 - 0.0894841775 * var2 - 1.291485548 * var4;
      var7 = var7 * var7 * var7;
      var9 = var9 * var9 * var9;
      var11 = var11 * var11 * var11;
      var6[0] = 4.0767416621 * var7 - 3.3077115913 * var9 + 0.2309699292 * var11;
      var6[1] = -1.2684380046 * var7 + 2.6097574011 * var9 - 0.3413193965 * var11;
      var6[2] = -0.0041960863 * var7 - 0.7034186147 * var9 + 1.707614701 * var11;
      double var13 = 1.0E-4;
      return var6[0] >= -var13 && var6[0] <= 1.0 + var13 && var6[1] >= -var13 && var6[1] <= 1.0 + var13 && var6[2] >= -var13 && var6[2] <= 1.0 + var13;
   }

   private static double linear(int var0) {
      double var1 = var0 / 255.0;
      return var1 <= 0.04045 ? var1 / 12.92 : Math.pow((var1 + 0.055) / 1.055, 2.4);
   }

   private static int encode(double var0) {
      double var2 = Math.clamp(var0, 0.0, 1.0);
      var2 = var2 <= 0.0031308 ? 12.92 * var2 : 1.055 * Math.pow(var2, 0.4166666666666667) - 0.055;
      return (int)Math.round(Math.clamp(var2, 0.0, 1.0) * 255.0);
   }

   private static float yellow(float var0) {
      float var1 = wrap360(var0);
      return smoothstep(50.0F, 80.0F, var1) * (1.0F - smoothstep(105.0F, 125.0F, var1));
   }

   private static float wrap(float var0) {
      return (var0 % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   private static float wrap360(float var0) {
      return (var0 % 360.0F + 360.0F) % 360.0F;
   }

   private static double wrapRadians(double var0) {
      return var0 - (Math.PI * 2) * Math.floor((var0 + Math.PI) / (Math.PI * 2));
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public record z(int key, float spread, float floor, float cap, float greys, float darker, float lighter) {
   }
}
