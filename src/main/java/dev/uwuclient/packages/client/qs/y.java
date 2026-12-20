package dev.uwuclient.packages.client.qs;


public final class y {
   private float[] view;
   private float[] projection;
   private Object world;
   private double x;
   private double y;
   private double z;
   private long time;
   private long accepted;
   private long skipped;
   private float lastViewChange;
   private float lastProjectionChange;

   public y.z sample(boolean var1, Object var2, long var3, float[] var5, float[] var6, double var7, double var9, double var11) {
      if (var1) {
         this.skipped++;
         return null;
      } else {
         boolean var13 = this.world == var2 && this.view != null && var3 >= this.time && var3 - this.time < 500000000L;
         y.z var14 = new y.z(
            var13 ? this.view : (float[])var5.clone(),
            var13 ? this.projection : (float[])var6.clone(),
            var13 ? (float)(var7 - this.x) : 0.0F,
            var13 ? (float)(var9 - this.y) : 0.0F,
            var13 ? (float)(var11 - this.z) : 0.0F
         );
         this.lastViewChange = difference(var14.view, var5);
         this.lastProjectionChange = difference(var14.projection, var6);
         this.view = (float[])var5.clone();
         this.projection = (float[])var6.clone();
         this.world = var2;
         this.time = var3;
         this.x = var7;
         this.y = var9;
         this.z = var11;
         this.accepted++;
         return var14;
      }
   }

   public void skip() {
      this.skipped++;
   }

   public void reset() {
      this.view = this.projection = null;
      this.world = null;
      this.time = 0L;
      this.lastViewChange = this.lastProjectionChange = 0.0F;
   }

   public long accepted() {
      return this.accepted;
   }

   public long skipped() {
      return this.skipped;
   }

   public float lastViewChange() {
      return this.lastViewChange;
   }

   public float lastProjectionChange() {
      return this.lastProjectionChange;
   }

   private static float difference(float[] var0, float[] var1) {
      float var2 = 0.0F;

      for (int var3 = 0; var3 < 16; var3++) {
         var2 = Math.max(var2, Math.abs(var0[var3] - var1[var3]));
      }

      return var2;
   }

public record z(float[] view, float[] projection, float dx, float dy, float dz) {
}
}
