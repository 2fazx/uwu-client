package dev.uwuclient.packages.client.qr;


public final class t {
   private boolean silent;
   private double viewOffset;

   public float movement(float var1, float var2, boolean var3, float var4) {
      if (var3) {
         this.silent = true;
         return nearest(var1, var4);
      } else {
         if (this.silent) {
            this.viewOffset = (double)nearest(var1, var2) - var2;
            this.silent = false;
         }

         return (float)(var2 + this.viewOffset);
      }
   }

   public float camera(float var1, float var2, boolean var3) {
      return !var3 && !this.silent ? (float)(var2 + this.viewOffset) : nearest(var1, var2);
   }

   public void reset() {
      this.silent = false;
      this.viewOffset = 0.0;
   }

   public static float nearest(float var0, float var1) {
      if (Float.isFinite(var0) && Float.isFinite(var1)) {
         double var2 = ((double)var1 - var0) % 360.0;
         if (var2 >= 180.0) {
            var2 -= 360.0;
         }

         if (var2 < -180.0) {
            var2 += 360.0;
         }

         return (float)(var0 + var2);
      } else {
         return var1;
      }
   }

}
