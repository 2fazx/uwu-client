package dev.uwuclient.packages.client.f;

import dev.uwuclient.f.c;

final class m {
   static final float CHAIN = 0.2F;
   private static final int SIZE = 4;
   private final double[] start = new double[4];
   private final float[] duration = new float[4];
   private final c[] style = new c[4];
   private final float[] amount = new float[4];
   private int count;
   private final c.j previous = new c.j();

   void push(double var1, float var3, c var4, float var5) {
      for (int var6 = 3; var6 > 0; var6--) {
         this.start[var6] = this.start[var6 - 1];
         this.duration[var6] = this.duration[var6 - 1];
         this.style[var6] = this.style[var6 - 1];
         this.amount[var6] = this.amount[var6 - 1];
      }

      this.start[0] = var1;
      this.duration[0] = var3;
      this.style[0] = var4;
      this.amount[0] = var5;
      this.count = Math.min(4, this.count + 1);
   }

   double lastStart() {
      return this.count == 0 ? Double.NEGATIVE_INFINITY : this.start[0];
   }

   float lastDuration() {
      return this.count == 0 ? 0.0F : this.duration[0];
   }

   boolean within(double var1, float var3) {
      return this.count > 0 && var1 - this.start[0] < this.duration[0] + var3;
   }

   void evaluate(double var1, boolean var3, c.j var4) {
      int var5 = 0;

      while (var5 < this.count && this.start[var5] > var1) {
         var5++;
      }

      if (var5 >= this.count) {
         var4.rest(45.0F);
      } else {
         float var6 = (float)((var1 - this.start[var5]) / this.duration[var5]);
         if (var6 >= 1.0F) {
            var4.rest(this.style[var5].restBase(var3));
         } else {
            this.shape(var5, var6, var3, var4);
            int var7 = var5 + 1;
            if (var7 < this.count) {
               float var8 = (float)((this.start[var5] - this.start[var7]) / this.duration[var7]);
               if (var8 < 1.0F) {
                  float var9 = Math.max(0.02F, 0.2F * this.duration[var5]);
                  float var10 = (float)((var1 - this.start[var5]) / var9);
                  if (var10 < 1.0F) {
                     this.shape(var7, var8 + (1.0F - var8) * var10, var3, this.previous);
                     float var11 = var10 * var10 * (3.0F - 2.0F * var10);
                     var4.set(this.previous.lerp(var4, var11));
                  }
               }
            }
         }
      }
   }

   private void shape(int var1, float var2, boolean var3, c.j var4) {
      if (var3) {
         this.style[var1].arm(var2, this.amount[var1], var4);
      } else {
         this.style[var1].item(var2, this.amount[var1], var4);
      }
   }

}
