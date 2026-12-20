package dev.uwuclient.e4;

import java.util.ArrayList;
import java.util.List;

final class b {
   static final int TILE = 256;
   static final int COLUMNS = 4;
   static final int ROWS = 2;
   static final int WIDTH = 1024;
   static final int HEIGHT = 512;
   static final float UNIT = 54.0F;
   static final float FINE = 12.0F;
   static final float COARSE = 64.0F;
   static final int POOLS = 4;
   static final int DROPS = 4;
   private static final float[] SLANTS = new float[]{0.85F, 0.55F, 0.12F, 1.0F};
   static final int MIP_LEVELS = 5;

   private b() {
   }

   static byte[][] bake() {
      byte[] var0 = new byte[2097152];

      for (int var1 = 0; var1 < 8; var1++) {
         boolean var2 = var1 < 4;
         b.u var3 = var2 ? pool(new b.l(11 + var1)) : drop(new b.l(101 + var1 - 4), SLANTS[var1 - 4]);
         bakeTile(var3, new b.l(977 + var1), var0, var1 % 4 * 256, var1 / 4 * 256);
      }

      byte[][] var4 = new byte[5][];
      var4[0] = var0;

      for (int var5 = 1; var5 < 5; var5++) {
         var4[var5] = halve(var4[var5 - 1], 1024 >> var5 - 1, 512 >> var5 - 1);
      }

      return var4;
   }

   static float distance(boolean var0, int var1, float var2, float var3) {
      b.u var4 = var0 ? pool(new b.l(11 + var1)) : drop(new b.l(101 + var1), SLANTS[var1]);
      return var4.distance(var2, var3);
   }

   private static void bakeTile(b.u var0, b.l var1, byte[] var2, int var3, int var4) {
      float[] var5 = noise(var1, 6);

      for (int var6 = 0; var6 < 256; var6++) {
         float var7 = (var6 + 0.5F - 128.0F) / 54.0F;

         for (int var8 = 0; var8 < 256; var8++) {
            float var9 = (var8 + 0.5F - 128.0F) / 54.0F;
            float var10 = var0.distance(var9, var7) * 54.0F;
            int var11 = ((var4 + var6) * 1024 + var3 + var8) * 4;
            var2[var11] = encode(var10, 12.0F);
            var2[var11 + 1] = encode(var10, 64.0F);
            var2[var11 + 2] = (byte)Math.round(var5[var6 * 256 + var8] * 255.0F);
            var2[var11 + 3] = -1;
         }
      }
   }

   private static byte encode(float var0, float var1) {
      float var2 = 0.5F - var0 / (2.0F * var1);
      return (byte)Math.round(Math.clamp(var2, 0.0F, 1.0F) * 255.0F);
   }

   private static byte[] halve(byte[] var0, int var1, int var2) {
      int var3 = var1 / 2;
      int var4 = var2 / 2;
      byte[] var5 = new byte[var3 * var4 * 4];

      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            for (int var8 = 0; var8 < 4; var8++) {
               int var9 = var0[(2 * var6 * var1 + 2 * var7) * 4 + var8] & 255;
               int var10 = var0[(2 * var6 * var1 + 2 * var7 + 1) * 4 + var8] & 255;
               int var11 = var0[((2 * var6 + 1) * var1 + 2 * var7) * 4 + var8] & 255;
               int var12 = var0[((2 * var6 + 1) * var1 + 2 * var7 + 1) * 4 + var8] & 255;
               var5[(var6 * var3 + var7) * 4 + var8] = (byte)((var9 + var10 + var11 + var12 + 2) / 4);
            }
         }
      }

      return var5;
   }

   private static float[] noise(b.l var0, int var1) {
      float[] var2 = new float[var1 * var1];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var0.next();
      }

      float[] var16 = new float[65536];

      for (int var4 = 0; var4 < 256; var4++) {
         float var5 = var4 * var1 / 256.0F;
         int var6 = (int)var5;
         float var7 = smooth(var5 - var6);

         for (int var8 = 0; var8 < 256; var8++) {
            float var9 = var8 * var1 / 256.0F;
            int var10 = (int)var9;
            float var11 = smooth(var9 - var10);
            float var12 = var2[var6 % var1 * var1 + var10 % var1];
            float var13 = var2[var6 % var1 * var1 + (var10 + 1) % var1];
            float var14 = var2[(var6 + 1) % var1 * var1 + var10 % var1];
            float var15 = var2[(var6 + 1) % var1 * var1 + (var10 + 1) % var1];
            var16[var4 * 256 + var8] = (var12 + (var13 - var12) * var11) * (1.0F - var7) + (var14 + (var15 - var14) * var11) * var7;
         }
      }

      return var16;
   }

   private static float smooth(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float thrown(b.l var0, float var1, float var2) {
      return var0.next() < var1 ? Math.clamp(var0.gauss() * var2, -2.4F, 2.4F) : var0.range((float) -Math.PI, (float) Math.PI);
   }

   private static b.u pool(b.l var0) {
      b.u var1 = new b.u();
      int var2 = (int)var0.range(6.0F, 9.0F);

      for (int var3 = 0; var3 < var2; var3++) {
         float var4 = var0.range((float) -Math.PI, (float) Math.PI);
         float var5 = var0.range(0.0F, 0.32F);
         var1.circle(var5 * cos(var4) + 0.05F, var5 * sin(var4), var0.range(0.26F, 0.42F), var3 == 0 ? -1.0F : 0.3F);
      }

      int var16 = (int)var0.range(10.0F, 16.0F);

      for (int var17 = 0; var17 < var16; var17++) {
         float var19 = var0.range((float) -Math.PI, (float) Math.PI);
         float var6 = var0.range(0.38F, 0.5F);
         var1.circle(var6 * cos(var19) + 0.05F, var6 * sin(var19), var0.range(0.05F, 0.11F), 0.1F);
      }

      int var18 = (int)var0.range(9.0F, 14.0F);

      for (int var20 = 0; var20 < var18; var20++) {
         float var22 = thrown(var0, 0.7F, 0.8F);
         float var7 = cos(var22);
         float var8 = sin(var22);
         float var9 = 1.0F + 0.22F * var7;
         float var10 = var0.next();
         if (var10 < 0.4F) {
            float var11 = var0.range(0.95F, 1.4F) * var9;
            boolean var12 = var0.next() < 0.4F;
            float var13 = var11 - (var12 ? var0.range(0.1F, 0.18F) : 0.0F);
            var1.capsule(0.28F * var7, 0.28F * var8, var13 * var7, var13 * var8, var0.range(0.1F, 0.14F), var0.range(0.022F, 0.035F), 0.18F);
            float var14 = var0.range(0.05F, 0.085F);
            float var15 = var11 + var14 * 0.5F;
            var1.circle(var15 * var7, var15 * var8, var14, var12 ? 0.0F : 0.05F);
         } else if (var10 < 0.75F) {
            float var28 = var0.range(0.58F, 0.82F) * var9;
            var1.capsule(0.3F * var7, 0.3F * var8, var28 * var7, var28 * var8, var0.range(0.13F, 0.18F), var0.range(0.07F, 0.1F), 0.18F);
         } else {
            float var29 = var0.range(0.8F, 1.15F) * var9;
            var1.capsule(0.3F * var7, 0.3F * var8, var29 * var7, var29 * var8, var0.range(0.05F, 0.075F), var0.range(0.012F, 0.02F), 0.14F);
         }
      }

      int var21 = (int)var0.range(14.0F, 24.0F);

      for (int var23 = 0; var23 < var21; var23++) {
         float var24 = thrown(var0, 0.65F, 0.75F);
         float var25 = var0.range(1.0F, 1.85F) * (1.0F + 0.1F * cos(var24));
         float var26 = var0.range(0.016F, 0.05F) * (var0.next() < 0.15F ? 1.6F : 1.0F);
         float var27 = cos(var24);
         float var30 = sin(var24);
         if (var0.next() < 0.4F) {
            float var31 = var0.range(0.05F, 0.14F);
            var1.capsule((var25 - var31) * var27, (var25 - var31) * var30, var25 * var27, var25 * var30, var26 * 0.45F, var26, 0.0F);
         } else {
            var1.circle(var25 * var27, var25 * var30, var26, 0.0F);
         }
      }

      return var1;
   }

   private static b.u drop(b.l var0, float var1) {
      b.u var2 = new b.u();
      float var3 = 0.06F + 0.3F * var1;
      float var4 = var0.range(0.29F, 0.33F);
      float var5 = var4 * (0.86F - 0.14F * var1);
      var2.capsule(-var3, 0.0F, var3, var0.range(-0.03F, 0.03F), var4, var5, -1.0F);
      float var6 = var3 + var4 * 0.95F;
      float var7 = var4 * 0.95F;
      int var8 = (int)var0.range(8.0F, 13.0F);

      for (int var9 = 0; var9 < var8; var9++) {
         float var10 = var0.range((float) -Math.PI, (float) Math.PI);
         float var11 = edge(var6, var7, var10) * 0.92F;
         var2.circle(var11 * cos(var10), var11 * sin(var10), var0.range(0.04F, 0.075F), 0.06F);
      }

      int var18 = (int)var0.range(5.0F, 9.0F);

      for (int var19 = 0; var19 < var18; var19++) {
         float var21 = var1 > 0.4F ? thrown(var0, 0.75F, 0.95F) : var0.range((float) -Math.PI, (float) Math.PI);
         float var12 = cos(var21);
         float var13 = sin(var21);
         float var14 = edge(var6, var7, var21);
         float var15 = var14 + var0.range(0.05F, 0.18F) * (1.0F + 0.8F * var1 * Math.max(var12, 0.0F));
         var2.capsule(var14 * 0.75F * var12, var14 * 0.75F * var13, var15 * var12, var15 * var13, var0.range(0.055F, 0.08F), var0.range(0.014F, 0.022F), 0.1F);
         if (var0.next() < 0.35F) {
            float var16 = var0.range(0.02F, 0.034F);
            float var17 = var15 + var16 * 0.5F;
            var2.circle(var17 * var12, var17 * var13, var16, 0.025F);
         }
      }

      int var20 = (int)var0.range(3.0F, 7.0F);

      for (int var22 = 0; var22 < var20; var22++) {
         float var25 = var1 > 0.4F ? thrown(var0, 0.7F, 0.9F) : var0.range((float) -Math.PI, (float) Math.PI);
         float var28 = edge(var6, var7, var25) + var0.range(0.1F, 0.32F);
         var2.circle(var28 * cos(var25), var28 * sin(var25), var0.range(0.016F, 0.034F), 0.0F);
      }

      if (var1 > 0.3F) {
         float var23 = var6 + var0.range(0.1F, 0.18F);
         float var26 = var0.range(-0.04F, 0.04F);
         float var29 = var0.range(0.07F, 0.1F) * var1;
         float var31 = var0.range(-0.14F, 0.14F);
         int var33 = (int)var0.range(1.0F, 4.0F);

         for (int var34 = 0; var34 < var33; var34++) {
            if (var34 == 0 && var0.next() < 0.5F) {
               var2.capsule(var6 - 0.05F, 0.0F, var23, var26, 0.035F, var29 * 0.6F, 0.04F);
            }

            var2.circle(var23, var26, var29, 0.0F);
            float var35 = var0.range(0.18F, 0.3F);
            var23 += var35;
            var26 += var35 * var31 + var0.range(-0.03F, 0.03F);
            var29 *= var0.range(0.6F, 0.78F);
         }
      }

      int var24 = (int)var0.range(3.0F, 8.0F);

      for (int var27 = 0; var27 < var24; var27++) {
         float var30 = var1 > 0.4F ? var0.range(-1.5F, 1.5F) : var0.range((float) -Math.PI, (float) Math.PI);
         float var32 = var0.range(0.7F, 1.35F);
         var2.circle(var32 * cos(var30), var32 * sin(var30), var0.range(0.012F, 0.028F), 0.0F);
      }

      return var2;
   }

   private static float edge(float var0, float var1, float var2) {
      float var3 = cos(var2) / var0;
      float var4 = sin(var2) / var1;
      return 1.0F / (float)Math.sqrt(var3 * var3 + var4 * var4);
   }

   private static float cos(float var0) {
      return (float)Math.cos(var0);
   }

   private static float sin(float var0) {
      return (float)Math.sin(var0);
   }

   static float smin(float var0, float var1, float var2) {
      if (var2 <= 0.0F) {
         return Math.min(var0, var1);
      } else {
         float var3 = Math.max(var2 - Math.abs(var0 - var1), 0.0F) / var2;
         return Math.min(var0, var1) - var3 * var3 * var2 * 0.25F;
      }
   }

   static float unevenCapsule(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      var0 -= var2;
      var1 -= var3;
      var4 -= var2;
      var5 -= var3;
      float var8 = var4 * var4 + var5 * var5;
      float var9 = Math.abs((var0 * var5 - var1 * var4) / var8);
      float var10 = (var0 * var4 + var1 * var5) / var8;
      float var11 = var6 - var7;
      float var12 = (float)Math.sqrt(Math.max(var8 - var11 * var11, 1.0E-9F));
      float var13 = var12 * var10 - var11 * var9;
      float var14 = var12 * var9 + var11 * var10;
      float var15 = var9 * var9 + var10 * var10;
      if (var13 < 0.0F) {
         return (float)Math.sqrt(var8 * var15) - var6;
      } else {
         return var13 > var12 ? (float)Math.sqrt(Math.max(var8 * (var15 + 1.0F - 2.0F * var10), 0.0F)) - var7 : var14 - var6;
      }
   }

   static final class l {
      private long state;

      l(long var1) {
         this.state = mix(var1 ^ 7146057691288625177L);
      }

      float next() {
         this.state += -7046029254386353131L;
         return (float)(mix(this.state) >>> 40) / 1.6777216E7F;
      }

      float range(float var1, float var2) {
         return var1 + (var2 - var1) * this.next();
      }

      float gauss() {
         float var1 = Math.max(this.next(), 1.0E-7F);
         float var2 = this.next();
         return (float)(Math.sqrt(-2.0 * Math.log(var1)) * Math.cos((Math.PI * 2) * var2));
      }

      private static long mix(long var0) {
         var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
         var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
         return var0 ^ var0 >>> 31;
      }
   }

   private static final class u {
      private final List<float[]> parts = new ArrayList<>();

      void circle(float var1, float var2, float var3, float var4) {
         this.parts.add(new float[]{0.0F, var1, var2, var3, var4, var1, var2, var3});
      }

      void capsule(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         float var8 = (var1 + var3) * 0.5F;
         float var9 = (var2 + var4) * 0.5F;
         float var10 = (float)Math.hypot(var3 - var1, var4 - var2) * 0.5F + Math.max(var5, var6);
         this.parts.add(new float[]{1.0F, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      }

      float distance(float var1, float var2) {
         float var3 = Float.MAX_VALUE;

         for (float[] var5 : this.parts) {
            float var6 = var5[0] == 0.0F ? var5[4] : var5[7];
            float var7 = var5[0] == 0.0F ? var5[5] : var5[8];
            float var8 = var5[0] == 0.0F ? var5[6] : var5[9];
            float var9 = var5[0] == 0.0F ? var5[7] : var5[10];
            float var10 = (float)Math.hypot(var1 - var7, var2 - var8) - var9;
            if (var3 == Float.MAX_VALUE || !(var10 >= var3 + Math.max(var6, 0.0F))) {
               float var11 = var5[0] == 0.0F
                  ? (float)Math.hypot(var1 - var5[1], var2 - var5[2]) - var5[3]
                  : b.unevenCapsule(var1, var2, var5[1], var5[2], var5[3], var5[4], var5[5], var5[6]);
               var3 = var3 == Float.MAX_VALUE ? var11 : b.smin(var3, var11, var6);
            }
         }

         return var3;
      }
   }
}
