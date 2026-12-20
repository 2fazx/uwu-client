package dev.uwuclient.packages.client.oc;

import java.util.Arrays;

final class o {
   static final float OMEGA = 9.0F;
   static final float NEAREST = 0.3F;
   private float dioptre = -1.0F;
   private float velocity;

   static float dioptre(float var0) {
      return !(var0 < Float.POSITIVE_INFINITY) ? 0.0F : 1.0F / Math.max(var0, 0.3F);
   }

   float update(float var1, float var2, float var3) {
      if (this.dioptre < 0.0F) {
         return this.snap(var1);
      } else {
         float var4 = 9.0F * Math.max(var2, 0.05F);
         int var5 = Math.max(1, (int)Math.ceil(var3 * 240.0F));
         float var6 = var3 / var5;

         for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var4 * var4 * (var1 - this.dioptre) - 2.0F * var4 * this.velocity;
            this.velocity += var8 * var6;
            this.dioptre = this.dioptre + this.velocity * var6;
         }

         if (this.dioptre < 0.0F) {
            this.dioptre = 0.0F;
            this.velocity = Math.max(this.velocity, 0.0F);
         }

         return this.dioptre;
      }
   }

   float snap(float var1) {
      this.dioptre = Math.max(var1, 0.0F);
      this.velocity = 0.0F;
      return this.dioptre;
   }

   float value() {
      return Math.max(this.dioptre, 0.0F);
   }

   static float median(float[] var0) {
      Arrays.sort(var0, 0, 5);
      return var0[2];
   }

}
