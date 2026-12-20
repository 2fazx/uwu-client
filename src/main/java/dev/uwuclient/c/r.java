package dev.uwuclient.c;

final class r {
   double minX;
   double minY;
   double minZ;
   double maxX;
   double maxY;
   double maxZ;
   double tx;
   double ty;
   double tz;
   int color;
   float appear;
   boolean present;
   float strength = 1.0F;
   float flash;
   double distance;
   Object data;

   void box(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.minX = var1;
      this.minY = var3;
      this.minZ = var5;
      this.maxX = var7;
      this.maxY = var9;
      this.maxZ = var11;
      this.tx = (var1 + var7) * 0.5;
      this.ty = (var3 + var9) * 0.5;
      this.tz = (var5 + var11) * 0.5;
   }

   void step(float var1) {
      this.appear = this.present ? 1.0F : 0.0F;
      this.flash = Math.max(0.0F, this.flash - var1 * 2.6F);
   }

   boolean gone() {
      return !this.present;
   }
}
