package dev.uwuclient.o6;

import dev.uwuclient.e8.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class s {
   private static final int SEGMENTS = 64;
   boolean known;
   double feetX;
   double feetY;
   double feetZ;
   float tall;
   double forwardX;
   double forwardZ;
   final float[] across = new float[2];
   double sideX;
   double sideZ;
   float x;
   float top;
   float bottom;
   final float[][] spots = new float[((d.n[])EnumValues.values(d.n.class)).length][4];
   private float width;
   private float height;
   private final float[] p = new float[2];
   private final float[] q = new float[2];

   void find(class_746 var1, float var2, float var3, float var4) {
      this.width = var3;
      this.height = var4;
      this.known = false;
      if (B0.m60()) {
         class_243 var5 = var1.method_30950(var2);
         this.feetX = var5.field_1352;
         this.feetY = var5.field_1351;
         this.feetZ = var5.field_1350;
         this.tall = var1.method_17682() * w.drawnHeight(var1);
         float var6 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283) * (float) (Math.PI / 180.0);
         this.forwardX = -class_3532.method_15374(var6);
         this.forwardZ = class_3532.method_15362(var6);
         B0.m61(var5.field_1352, var5.field_1350, this.across);
         double var7 = -this.forwardZ;
         double var9 = this.forwardX;
         boolean var11 = var7 * this.across[0] + var9 * this.across[1] < 0.0;
         this.sideX = var11 ? -var7 : var7;
         this.sideZ = var11 ? -var9 : var9;
         if (this.project(var5.field_1352, var5.field_1351, var5.field_1350, this.p)
            && this.project(var5.field_1352, var5.field_1351 + this.tall, var5.field_1350, this.q)) {
            this.x = (this.p[0] + this.q[0]) / 2.0F;
            this.bottom = this.p[1];
            this.top = this.q[1];
            double var12 = this.feetY + this.tall;
            this.spot(d.n.HEAD, this.feetX, var12 + 0.27, this.feetZ, 0.36, 0.36);
            this.spot(d.n.BACK, this.feetX - this.forwardX * 0.28, this.feetY + this.tall * 0.68, this.feetZ - this.forwardZ * 0.28, 0.42, 0.42);
            this.spot(d.n.BODY, this.feetX + this.forwardX * 0.08, this.feetY + this.tall * 0.5, this.feetZ + this.forwardZ * 0.08, 0.32, this.tall * 0.4);
            this.spot(d.n.AROUND, this.feetX, this.feetY + this.tall * 0.5, this.feetZ, 0.95, this.tall * 0.64);
            this.ground(d.n.FEET, 0.62);
            this.ground(d.n.PATH, 1.45);
            this.known = true;
         }
      }
   }

   private void spot(d.n var1, double var2, double var4, double var6, double var8, double var10) {
      float[] var12 = this.spots[var1.ordinal()];
      if (this.project(var2, var4, var6, this.p)) {
         var12[0] = this.p[0];
         var12[1] = this.p[1];
         var12[2] = this.project(var2 + this.across[0] * var8, var4, var6 + this.across[1] * var8, this.q) ? Math.abs(this.q[0] - this.p[0]) : 20.0F;
         var12[3] = this.project(var2, var4 + var10, var6, this.q) ? Math.abs(this.q[1] - this.p[1]) : var12[2];
      }
   }

   private void ground(d.n var1, double var2) {
      float[] var4 = this.spots[var1.ordinal()];
      float var5 = Float.MAX_VALUE;
      float var6 = -Float.MAX_VALUE;
      float var7 = Float.MAX_VALUE;
      float var8 = -Float.MAX_VALUE;

      for (int var9 = 0; var9 < 16; var9++) {
         double var10 = var9 * Math.PI * 2.0 / 16.0;
         if (this.project(this.feetX + Math.cos(var10) * var2, this.feetY + 0.03, this.feetZ + Math.sin(var10) * var2, this.p)) {
            var5 = Math.min(var5, this.p[0]);
            var6 = Math.max(var6, this.p[0]);
            var7 = Math.min(var7, this.p[1]);
            var8 = Math.max(var8, this.p[1]);
         }
      }

      if (!(var5 > var6)) {
         var4[0] = (var5 + var6) / 2.0F;
         var4[1] = (var7 + var8) / 2.0F;
         var4[2] = (var6 - var5) / 2.0F;
         var4[3] = Math.max(4.0F, (var8 - var7) / 2.0F);
      }
   }

   boolean project(double var1, double var3, double var5, float[] var7) {
      return B0.m62(var1, var3, var5, this.width, this.height, var7);
   }

   float inside(d.n var1, float var2, float var3) {
      float[] var4 = this.spots[var1.ordinal()];
      float var5 = (var2 - var4[0]) / Math.max(1.0F, var4[2]);
      float var6 = (var3 - var4[1]) / Math.max(1.0F, var4[3]);
      float var7 = (float)Math.sqrt(var5 * var5 + var6 * var6);
      return var1 == d.n.PATH ? Math.abs(var7 - 1.0F) * 3.2F : var7;
   }

   void circle(dev.uwuclient.er.w var1, double var2, double var4, double var6, double var8, float var10, float var11, float var12, int var13) {
      int var14 = Math.max(2, Math.round(64.0F * (var11 - var10)));
      boolean var15 = false;
      float var16 = 0.0F;
      float var17 = 0.0F;

      for (int var18 = 0; var18 <= var14; var18++) {
         double var19 = (var10 + (var11 - var10) * var18 / var14) * Math.PI * 2.0;
         if (this.project(var2 + Math.cos(var19) * var8, var4, var6 + Math.sin(var19) * var8, this.p)) {
            if (var15) {
               var1.line(var16, var17, this.p[0], this.p[1], var12, var13);
            }

            var16 = this.p[0];
            var17 = this.p[1];
            var15 = true;
         } else {
            var15 = false;
         }
      }
   }

   float spotX(d.n var1) {
      return this.spots[var1.ordinal()][0];
   }

   float spotY(d.n var1) {
      return this.spots[var1.ordinal()][1];
   }

   float spotR(d.n var1) {
      float[] var2 = this.spots[var1.ordinal()];
      return Math.max(var2[2], var2[3]);
   }
}
