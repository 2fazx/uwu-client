package dev.uwuclient.qw;


public final class k {
   public static final int STREET = 0;
   public static final int WALL = 1;
   public static final int LANTERN = 2;
   public final int kind;
   public final e.o model;
   public final double x;
   public final double y;
   public final double z;
   public final float yaw;
   public final int chain;
   public final float scale;
   final long cell;
   public final float seed;
   final float[] heads;
   long born;
   long gone;
   boolean onTarget = true;
   float on = 1.0F;
   long switchedAt;
   int blockLight;
   int skyLight = 15;
   volatile c.j spread;
   int stamp;
   int spreadStamp = -1;
   int pendingStamp = -1;

   k(int var1, e.o var2, double var3, double var5, double var7, float var9, int var10, float var11, long var12, float var14) {
      this.kind = var1;
      this.model = var2;
      this.x = var3;
      this.y = var5;
      this.z = var7;
      this.yaw = var9;
      this.chain = var10;
      this.scale = var11;
      this.cell = var12;
      this.seed = var14;
      this.heads = new float[var2.heads.size() * 3];
      float var15 = (float)Math.sin(var9);
      float var16 = (float)Math.cos(var9);
      float var17 = var1 == 2 ? -var10 : 0.0F;

      for (int var18 = 0; var18 < var2.heads.size(); var18++) {
         e.j var19 = var2.heads.get(var18);
         float var20 = var19.x() * var11;
         float var21 = var19.y() * var11;
         float var22 = var19.z() * var11;
         this.heads[var18 * 3] = (float)(var3 + var20 * var16 + var22 * var15);
         this.heads[var18 * 3 + 1] = (float)(var5 + var21 + var17);
         this.heads[var18 * 3 + 2] = (float)(var7 - var20 * var15 + var22 * var16);
      }
   }

   public int headCount() {
      return this.heads.length / 3;
   }

   public double lightX() {
      return this.mean(0, this.x);
   }

   public double lightY() {
      return this.mean(1, this.y);
   }

   public double lightZ() {
      return this.mean(2, this.z);
   }

   private double mean(int var1, double var2) {
      int var4 = this.headCount();
      if (var4 == 0) {
         return var2;
      } else {
         double var5 = 0.0;

         for (int var7 = 0; var7 < var4; var7++) {
            var5 += this.heads[var7 * 3 + var1];
         }

         return var5 / var4;
      }
   }

   boolean same(k var1) {
      return var1.kind == this.kind
         && var1.model == this.model
         && var1.chain == this.chain
         && var1.scale == this.scale
         && Math.abs(var1.x - this.x) < 0.001
         && Math.abs(var1.y - this.y) < 0.001
         && Math.abs(var1.z - this.z) < 0.001
         && Math.abs(var1.yaw - this.yaw) < 0.001;
   }

   public boolean street() {
      return this.kind == 0;
   }

   boolean small() {
      return this.scale < 0.99F;
   }
}
