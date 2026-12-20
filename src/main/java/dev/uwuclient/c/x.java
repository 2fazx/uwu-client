package dev.uwuclient.c;

import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

final class x {
   final Matrix4f viewProj = new Matrix4f();
   final Matrix4f inverse = new Matrix4f();
   final Vector3f right = new Vector3f(1.0F, 0.0F, 0.0F);
   final Vector3f up = new Vector3f(0.0F, 1.0F, 0.0F);
   final Vector3f forward = new Vector3f(0.0F, 0.0F, -1.0F);
   double camX;
   double camY;
   double camZ;
   float partialTick;
   int width = 1;
   int height = 1;
   float originX;
   float originY;
   float stub = 24.0F;
   float focal = 600.0F;
   float projectionY = 1.0F;
   float time;
   float dt;
   private final Vector4f clip = new Vector4f();
   final FrustumIntersection frustum = new FrustumIntersection();

   boolean inView(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      float var15 = 1.0F + (float)var13 * 0.06F;
      return this.frustum
         .testAab(
            (float)(var1 - this.camX) - var15,
            (float)(var3 - this.camY) - var15,
            (float)(var5 - this.camZ) - var15,
            (float)(var7 - this.camX) + var15,
            (float)(var9 - this.camY) + var15,
            (float)(var11 - this.camZ) + var15
         );
   }

   float way(float var1, float var2, float var3, float[] var4) {
      this.viewProj.transform(this.clip.set(var1, var2, var3, 1.0F));
      if (!(this.clip.w > 0.05F)) {
         float var10 = this.forward.dot(var1, var2, var3);
         float var11 = this.right.dot(var1, var2, var3);
         float var12 = this.up.dot(var1, var2, var3);
         float var13 = o.smoothstep(0.75F, 1.0F, -var10 / Math.max((float)Math.sqrt(var10 * var10 + var11 * var11), 1.0E-4F));
         float var14 = var12 + (-Math.abs(var10) - var12) * var13;
         var4[0] = -1.0F;
         return var11 * var11 + var14 * var14 > 1.0E-10F ? (float)Math.atan2(var14, var11) : (float) (-Math.PI / 2);
      } else {
         float var5 = (this.clip.x / this.clip.w * 0.5F + 0.5F) * this.width;
         float var6 = (this.clip.y / this.clip.w * 0.5F + 0.5F) * this.height;
         float var7 = var5 - this.originX;
         float var8 = var6 - this.originY;
         float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
         var4[0] = var5 >= 0.0F && var5 <= this.width && var6 >= 0.0F && var6 <= this.height ? var9 : -1.0F;
         return var9 > 1.0E-4F ? (float)Math.atan2(var8, var7) : (float) (Math.PI / 2);
      }
   }

   boolean project(float var1, float var2, float var3, float[] var4) {
      this.viewProj.transform(this.clip.set(var1, var2, var3, 1.0F));
      if (this.clip.w < 0.05F) {
         return false;
      } else {
         var4[0] = (this.clip.x / this.clip.w * 0.5F + 0.5F) * this.width;
         var4[1] = (1.0F - (this.clip.y / this.clip.w * 0.5F + 0.5F)) * this.height;
         var4[2] = this.clip.w;
         return true;
      }
   }
}
