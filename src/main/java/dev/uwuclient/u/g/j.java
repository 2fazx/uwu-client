package dev.uwuclient.u.g;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.joml.Vector3fc;

public final class j {
   public static final int RATE = 240;
   public final String name;
   public final j.o sort;
   public final float length;
   public final boolean rare;
   public final float weight;
   public final String label;
   public final List<j.k> sounds;
   public final List<j.q> flights;
   public final float strike;
   final float springHz;
   final float springZeta;
   final float[][] times = new float[18][];
   final float[][] values = new float[18][];
   private float[][] baked;
   private int samples;

   j(String var1, j.o var2, float var3, boolean var4, float var5, String var6, List<j.k> var7, List<j.q> var8, float var9, float var10, float var11) {
      this.name = var1;
      this.sort = var2;
      this.length = var3;
      this.rare = var4;
      this.weight = var5;
      this.label = var6;
      this.sounds = List.copyOf(var7);
      this.flights = List.copyOf(var8);
      this.strike = var9;
      this.springHz = var10;
      this.springZeta = var11;
   }

   public j.q flight(float var1) {
      for (j.q var3 : this.flights) {
         if (var1 > var3.from && var1 < var3.to) {
            return var3;
         }
      }

      return null;
   }

   public void sample(float var1, float[] var2) {
      float var3 = Math.clamp(var1, 0.0F, this.length) * 240.0F;
      int var4 = Math.min((int)var3, this.samples - 2);
      float var5 = var3 - var4;

      for (int var6 = 0; var6 < 18; var6++) {
         float[] var7 = this.baked[var6];
         var2[var6] = d.stepped(var6) ? var7[var5 < 0.999F ? var4 : var4 + 1] : var7[var4] + (var7[var4 + 1] - var7[var4]) * var5;
      }
   }

   public boolean moves(int var1) {
      return this.times[var1] != null;
   }

   void bake(float var1, float var2, float[] var3) {
      if (!Float.isNaN(this.springHz)) {
         var1 = this.springHz;
         var2 = this.springZeta;
      }

      this.samples = Math.max(2, (int)Math.ceil(this.length * 240.0F) + 1);
      this.baked = new float[18][this.samples];

      for (int var4 = 0; var4 < 18; var4++) {
         float[] var5 = this.baked[var4];
         float[] var6 = this.times[var4];
         float[] var7 = this.values[var4];
         if (var6 == null) {
            Arrays.fill(var5, var3[var4]);
         } else if (d.stepped(var4)) {
            for (int var11 = 0; var11 < this.samples; var11++) {
               float var12 = var11 / 240.0F;
               int var10 = 0;

               while (var10 < var6.length - 1 && var6[var10 + 1] <= var12 + 1.0E-6F) {
                  var10++;
               }

               var5[var11] = var7[var10];
            }
         } else {
            float[] var8 = slopes(var6, var7);

            for (int var9 = 0; var9 < this.samples; var9++) {
               var5[var9] = curve(var6, var7, var8, Math.min(this.length, var9 / 240.0F));
            }

            if (var1 > 0.0F && d.body(var4)) {
               spring(var5, var1, var2);
            }
         }
      }
   }

   private static void spring(float[] var0, float var1, float var2) {
      double var3 = (Math.PI * 2) * var1;
      double var5 = 0.0010416666666666667;
      double var7 = var0[0];
      double var9 = 0.0;

      for (int var11 = 0; var11 < var0.length; var11++) {
         double var12 = var0[var11];

         for (int var14 = 0; var14 < 4; var14++) {
            double var15 = var3 * var3 * (var12 - var7) - 2.0F * var2 * var3 * var9;
            var9 += var15 * var5;
            var7 += var9 * var5;
         }

         var0[var11] = (float)var7;
      }
   }

   static float[] slopes(float[] var0, float[] var1) {
      int var2 = var0.length;
      float[] var3 = new float[var2];

      for (int var4 = 1; var4 < var2 - 1; var4++) {
         float var5 = var0[var4] - var0[var4 - 1];
         float var6 = var0[var4 + 1] - var0[var4];
         float var7 = (var1[var4] - var1[var4 - 1]) / var5;
         float var8 = (var1[var4 + 1] - var1[var4]) / var6;
         if (var7 * var8 <= 0.0F) {
            var3[var4] = 0.0F;
         } else {
            float var9 = 2.0F * var6 + var5;
            float var10 = var6 + 2.0F * var5;
            var3[var4] = (var9 + var10) / (var9 / var7 + var10 / var8);
         }
      }

      return var3;
   }

   static float curve(float[] var0, float[] var1, float[] var2, float var3) {
      int var4 = var0.length;
      if (var3 <= var0[0]) {
         return var1[0];
      } else if (var3 >= var0[var4 - 1]) {
         return var1[var4 - 1];
      } else {
         int var5 = 0;

         while (var5 < var4 - 2 && var3 > var0[var5 + 1]) {
            var5++;
         }

         float var6 = var0[var5 + 1] - var0[var5];
         float var7 = (var3 - var0[var5]) / var6;
         float var8 = var7 * var7;
         float var9 = var8 * var7;
         return (2.0F * var9 - 3.0F * var8 + 1.0F) * var1[var5]
            + (var9 - 2.0F * var8 + var7) * var6 * var2[var5]
            + (-2.0F * var9 + 3.0F * var8) * var1[var5 + 1]
            + (var9 - var8) * var6 * var2[var5 + 1];
      }
   }

   public record k(float time, String name, float volume, float pitch) {
   }

   public static enum o {
      DRAW,
      INSPECT,
      IDLE,
      WALK,
      SLASH,
      STAB,
      QUICK;
   }

   public record q(float from, float to, float height, float tumble, float spin, float roll, Vector3fc at) {
      public float progress(float var1) {
         return Math.clamp((var1 - this.from) / (this.to - this.from), 0.0F, 1.0F);
      }
   }

   static final class x {
      final List<float[]> keys = new ArrayList<>();

      void put(float var1, float var2) {
         for (int var3 = 0; var3 < this.keys.size(); var3++) {
            float[] var4 = this.keys.get(var3);
            if (Math.abs(var4[0] - var1) < 1.0E-5F) {
               var4[1] = var2;
               return;
            }

            if (var4[0] > var1) {
               this.keys.add(var3, new float[]{var1, var2});
               return;
            }
         }

         this.keys.add(new float[]{var1, var2});
      }

      boolean has(float var1) {
         for (float[] var3 : this.keys) {
            if (Math.abs(var3[0] - var1) < 1.0E-5F) {
               return true;
            }
         }

         return false;
      }
   }
}
