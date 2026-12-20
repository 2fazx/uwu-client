package dev.uwuclient.packages.client.e3;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.util.SplittableRandom;

final class a {
   private static final int MAX = 96;
   private final float[] x = new float[96];
   private final float[] y = new float[96];
   private final float[] vx = new float[96];
   private final float[] vy = new float[96];
   private final float[] age = new float[96];
   private final float[] life = new float[96];
   private final float[] size = new float[96];
   private final float[] depth = new float[96];
   private final float[] seed = new float[96];
   private final float[] heat = new float[96];
   private final float[] cooling = new float[96];
   private final float[] sx = new float[96];
   private final float[] sy = new float[96];
   private final SplittableRandom random = new SplittableRandom();
   private int count;
   private float debt;
   private float clock;

   int count() {
      return this.count;
   }

   void clear() {
      this.count = 0;
      this.debt = 0.0F;
   }

   void update(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.clock += var1;
      this.debt += var2 * var1;

      while (this.debt >= 1.0F) {
         this.debt--;
         this.spawn(var3, var4, 1.0F);
      }

      for (int var9 = 0; var9 < this.count; var9++) {
         this.age[var9] = this.age[var9] + var1;
         float var10 = this.depth[var9];
         this.vy[var9] = this.vy[var9] + 0.035F * var1;
         float var11 = (float)Math.sin(this.age[var9] * (1.7F + 2.2F * this.seed[var9]) + this.seed[var9] * 40.0F) * 0.055F;
         this.vx[var9] = this.vx[var9] + (var11 - this.vx[var9]) * (1.0F - (float)Math.exp(-var1 * 1.8F));
         float var12 = this.vx[var9] + var5 * var10;
         float var13 = this.vy[var9] + var6 * var10;
         this.x[var9] = this.x[var9] + (var12 * var1 + var7 * var10);
         this.y[var9] = this.y[var9] + (var13 * var1 + var8 * var10);
         float var14 = Math.max(var1, 0.004166667F);
         this.sx[var9] = var12 + var7 * var10 / var14;
         this.sy[var9] = var13 + var8 * var10 / var14;
         this.heat[var9] = Math.max(0.0F, this.heat[var9] - var1 * this.cooling[var9]);
      }

      for (int var15 = this.count - 1; var15 >= 0; var15--) {
         if (this.age[var15] >= this.life[var15] || this.y[var15] > 1.15F || this.y[var15] < -0.1F || this.x[var15] < -0.08F || this.x[var15] > var3 + 0.08F) {
            this.remove(var15);
         }
      }
   }

   void burst(int var1, float var2, float var3, float var4) {
      for (int var5 = 0; var5 < var1; var5++) {
         this.spawn(var2, var3, 1.0F + var4 * (0.6F + this.random.nextFloat() * 0.9F));
      }
   }

   void quench() {
      for (int var1 = 0; var1 < this.count; var1++) {
         this.life[var1] = Math.min(this.life[var1], this.age[var1] + 0.25F + 0.35F * this.seed[var1]);
         this.heat[var1] = this.heat[var1] * 0.25F;
         this.vy[var1] = this.vy[var1] * 0.6F;
      }
   }

   private void spawn(float var1, float var2, float var3) {
      if (this.count < 96) {
         int var4 = this.count++;
         SplittableRandom var5 = this.random;
         float var6 = 0.35F + 0.65F * var5.nextFloat();
         this.depth[var4] = var6;
         this.x[var4] = var5.nextFloat() * var1;
         this.y[var4] = var5.nextFloat() * Math.max(var2, 0.03F) * 0.55F;
         this.vx[var4] = (var5.nextFloat() - 0.5F) * 0.05F;
         this.vy[var4] = (0.09F + 0.15F * var5.nextFloat()) * (0.6F + 0.4F * var6) * var3;
         this.age[var4] = 0.0F;
         this.life[var4] = 1.2F + 1.5F * var5.nextFloat();
         this.size[var4] = (1.3F + 2.1F * var5.nextFloat()) * (0.55F + 0.45F * var6);
         this.seed[var4] = var5.nextFloat();
         this.heat[var4] = 0.55F + 0.45F * var5.nextFloat();
         this.cooling[var4] = 0.25F + 0.3F * var5.nextFloat();
         this.sx[var4] = this.vx[var4];
         this.sy[var4] = this.vy[var4];
      }
   }

   private void remove(int var1) {
      int var2 = --this.count;
      this.x[var1] = this.x[var2];
      this.y[var1] = this.y[var2];
      this.vx[var1] = this.vx[var2];
      this.vy[var1] = this.vy[var2];
      this.age[var1] = this.age[var2];
      this.life[var1] = this.life[var2];
      this.size[var1] = this.size[var2];
      this.depth[var1] = this.depth[var2];
      this.seed[var1] = this.seed[var2];
      this.heat[var1] = this.heat[var2];
      this.cooling[var1] = this.cooling[var2];
      this.sx[var1] = this.sx[var2];
      this.sy[var1] = this.sy[var2];
   }

   void write(Std140Builder var1, float var2, float var3) {
      for (int var4 = 0; var4 < 96; var4++) {
         if (var4 >= this.count) {
            var1.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            float var5 = this.age[var4] / this.life[var4];
            float var6 = smoothstep(0.0F, 0.08F, var5) * (1.0F - smoothstep(0.55F, 1.0F, var5));
            float var7 = 0.78F + 0.22F * (float)Math.sin(this.clock * (9.0F + 7.0F * this.seed[var4]) + this.seed[var4] * 23.0F);
            float var8 = var6 * var7 * (0.55F + 0.45F * this.depth[var4]);
            var1.putVec4(this.x[var4] * var2, this.y[var4] * var2, this.size[var4] * var3, var8);
            var1.putVec4(this.sx[var4] * var2, this.sy[var4] * var2, this.heat[var4], this.seed[var4]);
         }
      }
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

}
