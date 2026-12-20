package dev.uwuclient.od;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

final class e {
   static final int MAX_BODIES = 32;
   final Matrix4f viewProj = new Matrix4f();
   final Matrix4f inverse = new Matrix4f();
   int style;
   float glow;
   float skin;
   float time;
   float focal = 1.0F;
   boolean scan;
   boolean walls;
   final float[] palette = new float[9];
   boolean terrain = true;
   float fade = 1.0F;
   int bodies;
   final Matrix4f[] parts = new Matrix4f[192];
   final Vector4f[] eyes = new Vector4f[192];
   final float[] info = new float[256];
   private final boolean[] posed = new boolean[32];
   private final Matrix4f scratch = new Matrix4f();
   private final Vector3f point = new Vector3f();

   e() {
      for (int var1 = 0; var1 < this.parts.length; var1++) {
         this.parts[var1] = new Matrix4f();
         this.eyes[var1] = new Vector4f();
      }
   }

   void clear() {
      this.bodies = 0;
   }

   int addBody() {
      if (this.bodies >= 32) {
         return -1;
      } else {
         int var1 = this.bodies++;
         this.posed[var1] = false;

         for (int var2 = 0; var2 < 6; var2++) {
            this.eyes[var1 * 6 + var2].set(0.0F, 0.0F, 0.0F, 0.0F);
         }

         for (int var3 = 0; var3 < 8; var3++) {
            this.info[var1 * 8 + var3] = 0.0F;
         }

         this.info[var1 * 8 + 5] = 1.0F;
         this.info[var1 * 8 + 7] = 1.0F;
         return var1;
      }
   }

   boolean posed(int var1) {
      return this.posed[var1];
   }

   void markPosed(int var1) {
      this.posed[var1] = true;
   }

   void part(int var1, int var2, Matrix4f var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float[] var10 = j.CANONICAL[var2];
      float var11 = (var7 - var4) / (var10[3] - var10[0]);
      float var12 = (var8 - var5) / (var10[4] - var10[1]);
      float var13 = (var9 - var6) / (var10[5] - var10[2]);
      if (var11 > 0.01F && var12 > 0.01F && var13 > 0.01F) {
         int var14 = var1 * 6 + var2;
         Matrix4f var15 = this.parts[var14]
            .set(var3)
            .scale(0.0625F)
            .translate(var4, var5, var6)
            .scale(var11, var12, var13)
            .translate(-var10[0], -var10[1], -var10[2]);
         var15.invert(this.scratch).transformPosition(this.point.set(0.0F, 0.0F, 0.0F));
         if (Float.isFinite(this.point.x) && Float.isFinite(this.point.y) && Float.isFinite(this.point.z)) {
            this.eyes[var14].set(this.point.x, this.point.y, this.point.z, 1.0F);
         }
      }
   }

   void body(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      int var10 = var1 * 8;
      this.info[var10] = var2;
      this.info[var10 + 1] = var3;
      this.info[var10 + 2] = var4;
      this.info[var10 + 3] = Math.max(0.1F, var5);
      this.info[var10 + 4] = var6;
      this.info[var10 + 5] = var7;
      this.info[var10 + 6] = var8;
      this.info[var10 + 7] = var9;
   }
}
