package dev.uwuclient.ei;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector4f;

final class g {
   static final int MAX_PIECES = 64;
   static final int MAX_POINTS = 288;
   static final int BYTES = 15984;
   private final float[] mx = new float[256];
   private final float[] my = new float[256];
   private final float[] mDist = new float[256];
   private final float[] mScale = new float[256];
   private final float[] mSide = new float[256];
   private final float[] x = new float[288];
   private final float[] y = new float[288];
   private final float[] dist = new float[288];
   private final float[] width = new float[288];
   private final float[] reach = new float[288];
   private final float[] core = new float[288];
   private final float[] glow = new float[288];
   private final float[] opacity = new float[288];
   private final float[] white = new float[288];
   private final int[] coreColour = new int[288];
   private final int[] glowColour = new int[288];
   private int points;
   private final int[] first = new int[64];
   private final int[] count = new int[64];
   private final int[] kind = new int[64];
   private final int[] order = new int[64];
   private final float[] sparkle = new float[64];
   private final float[] depth = new float[64];
   private final float[] rect = new float[256];
   private int pieces;
   private float x0;
   private float y0;
   private float x1;
   private float y1;
   private final Vector4f clip = new Vector4f();
   private final float[] matrix = new float[16];

   boolean project(b var1, g.o var2) {
      this.points = 0;
      this.pieces = 0;
      if (var1.strokes != 0 && !(var2.fade <= 0.003F) && var2.width > 0 && var2.height > 0) {
         float var3 = var2.centreX - var2.camX;
         float var4 = var2.centreY - var2.camY;
         float var5 = var2.centreZ - var2.camZ;

         for (int var6 = 0; var6 < var1.points; var6++) {
            this.clip.set(var1.x[var6], var1.y[var6], var1.z[var6], 1.0F);
            var2.viewProj.transform(this.clip);
            if (this.clip.w < 0.02F) {
               return false;
            }

            this.mx[var6] = (this.clip.x / this.clip.w * 0.5F + 0.5F) * var2.width;
            this.my[var6] = (this.clip.y / this.clip.w * 0.5F + 0.5F) * var2.height;
            this.mScale[var6] = var2.focal / this.clip.w;
            float var7 = var1.x[var6] - var2.camX;
            float var8 = var1.y[var6] - var2.camY;
            float var9 = var1.z[var6] - var2.camZ;
            this.mDist[var6] = (float)Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
            this.mSide[var6] = (var1.x[var6] - var2.centreX) * var3 + (var1.y[var6] - var2.centreY) * var4 + (var1.z[var6] - var2.centreZ) * var5;
         }

         for (int var10 = 0; var10 < var1.strokes; var10++) {
            if (var1.kind[var10] == 1) {
               if (this.beginPiece(1, var1.sparkle[var10])) {
                  this.copy(var1, var1.first[var10]);
                  this.endPiece();
               }
            } else {
               this.cut(var1, var10);
            }
         }

         if (this.pieces == 0) {
            return false;
         } else {
            int var11 = 0;

            while (var11 < this.pieces) {
               this.order[var11] = var11++;
            }

            for (int var12 = 1; var12 < this.pieces; var12++) {
               int var13 = this.order[var12];
               float var14 = this.depth[var13];

               int var15;
               for (var15 = var12 - 1; var15 >= 0 && this.depth[this.order[var15]] < var14; var15--) {
                  this.order[var15 + 1] = this.order[var15];
               }

               this.order[var15 + 1] = var13;
            }

            this.x0 = Math.max(0.0F, this.x0);
            this.y0 = Math.max(0.0F, this.y0);
            this.x1 = Math.min((float)var2.width, this.x1);
            this.y1 = Math.min((float)var2.height, this.y1);
            return this.x1 > this.x0 && this.y1 > this.y0;
         }
      } else {
         return false;
      }
   }

   private void cut(b var1, int var2) {
      int var3 = var1.first[var2];
      int var4 = var1.count[var2];
      boolean var5 = var1.closed[var2] && var4 > 2;
      int var6 = 0;
      if (var5) {
         var6 = -1;

         for (int var7 = 0; var7 < var4; var7++) {
            if (near(this.mSide[var3 + var7]) != near(this.mSide[var3 + (var7 + var4 - 1) % var4])) {
               var6 = var7;
               break;
            }
         }

         if (var6 < 0) {
            if (this.beginPiece(0, 0.0F)) {
               for (int var12 = 0; var12 <= var4; var12++) {
                  this.copy(var1, var3 + var12 % var4);
               }

               this.endPiece();
            }

            return;
         }
      }

      int var11 = var5 ? var4 : var4 - 1;
      int var8 = var3 + var6;
      if (this.beginPiece(0, 0.0F)) {
         if (var5) {
            this.crossing(var1, var3 + (var6 + var4 - 1) % var4, var8);
         }

         this.copy(var1, var8);

         for (int var9 = 1; var9 <= var11; var9++) {
            int var10 = var3 + (var6 + var9) % var4;
            if (near(this.mSide[var8]) != near(this.mSide[var10])) {
               this.crossing(var1, var8, var10);
               this.endPiece();
               if (!this.beginPiece(0, 0.0F)) {
                  return;
               }

               this.crossing(var1, var8, var10);
            }

            if (!var5 || var9 != var11) {
               this.copy(var1, var10);
            }

            var8 = var10;
         }

         this.endPiece();
      }
   }

   private static boolean near(float var0) {
      return var0 < 0.0F;
   }

   private boolean beginPiece(int var1, float var2) {
      if (this.pieces < 64 && this.points < 288) {
         int var3 = this.pieces;
         this.first[var3] = this.points;
         this.count[var3] = 0;
         this.kind[var3] = var1;
         this.sparkle[var3] = var2;
         return true;
      } else {
         return false;
      }
   }

   private void endPiece() {
      int var1 = this.pieces;
      int var2 = this.count[var1];
      if (var2 != 0 && (this.kind[var1] != 0 || var2 >= 2)) {
         float var3 = 0.0F;
         float var4 = Float.MAX_VALUE;
         float var5 = Float.MAX_VALUE;
         float var6 = -Float.MAX_VALUE;
         float var7 = -Float.MAX_VALUE;
         boolean var8 = this.kind[var1] == 1 && this.sparkle[var1] > 0.0F;

         for (int var9 = this.first[var1]; var9 < this.first[var1] + var2; var9++) {
            var3 += this.dist[var9];
            float var10 = this.width[var9] + this.reach[var9] * (var8 ? 1.4F : 1.0F) + 1.5F;
            var4 = Math.min(var4, this.x[var9] - var10);
            var5 = Math.min(var5, this.y[var9] - var10);
            var6 = Math.max(var6, this.x[var9] + var10);
            var7 = Math.max(var7, this.y[var9] + var10);
         }

         this.depth[var1] = var3 / var2;
         this.rect[var1 * 4] = var4;
         this.rect[var1 * 4 + 1] = var5;
         this.rect[var1 * 4 + 2] = var6;
         this.rect[var1 * 4 + 3] = var7;
         if (this.pieces == 0) {
            this.x0 = var4;
            this.y0 = var5;
            this.x1 = var6;
            this.y1 = var7;
         } else {
            this.x0 = Math.min(this.x0, var4);
            this.y0 = Math.min(this.y0, var5);
            this.x1 = Math.max(this.x1, var6);
            this.y1 = Math.max(this.y1, var7);
         }

         this.pieces++;
      } else {
         this.points = this.first[var1];
      }
   }

   private void copy(b var1, int var2) {
      if (this.points < 288) {
         int var3 = this.points++;
         float var4 = this.mScale[var2];
         this.x[var3] = this.mx[var2];
         this.y[var3] = this.my[var2];
         this.dist[var3] = this.mDist[var2];
         this.width[var3] = var1.width[var2] * var4;
         this.reach[var3] = var1.reach[var2] * var4;
         this.core[var3] = var1.core[var2];
         this.glow[var3] = var1.glow[var2];
         this.opacity[var3] = var1.opacity[var2];
         this.white[var3] = var1.white[var2];
         this.coreColour[var3] = var1.coreColour[var2];
         this.glowColour[var3] = var1.glowColour[var2];
         this.count[this.pieces]++;
      }
   }

   private void crossing(b var1, int var2, int var3) {
      if (this.points < 288) {
         float var4 = this.mSide[var2];
         float var5 = this.mSide[var3];
         float var6 = Math.abs(var4 - var5) < 1.0E-9F ? 0.5F : Math.clamp(var4 / (var4 - var5), 0.0F, 1.0F);
         int var7 = this.points++;
         float var8 = lerp(this.mScale[var2], this.mScale[var3], var6);
         this.x[var7] = lerp(this.mx[var2], this.mx[var3], var6);
         this.y[var7] = lerp(this.my[var2], this.my[var3], var6);
         this.dist[var7] = lerp(this.mDist[var2], this.mDist[var3], var6);
         this.width[var7] = lerp(var1.width[var2], var1.width[var3], var6) * var8;
         this.reach[var7] = lerp(var1.reach[var2], var1.reach[var3], var6) * var8;
         this.core[var7] = lerp(var1.core[var2], var1.core[var3], var6);
         this.glow[var7] = lerp(var1.glow[var2], var1.glow[var3], var6);
         this.opacity[var7] = lerp(var1.opacity[var2], var1.opacity[var3], var6);
         this.white[var7] = lerp(var1.white[var2], var1.white[var3], var6);
         this.coreColour[var7] = var6 < 0.5F ? var1.coreColour[var2] : var1.coreColour[var3];
         this.glowColour[var7] = var6 < 0.5F ? var1.glowColour[var2] : var1.glowColour[var3];
         this.count[this.pieces]++;
      }
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   ByteBuffer pack(g.o var1, ByteBuffer var2) {
      var2.order(ByteOrder.nativeOrder());
      var1.inverse.get(this.matrix);

      for (float var6 : this.matrix) {
         var2.putFloat(var6);
      }

      vec4(var2, var1.width, var1.height, this.pieces, var1.depth ? 1.0F : 0.0F);
      vec4(var2, this.x0, this.y0, this.x1, this.y1);
      vec4(var2, var1.centreX - var1.camX, var1.centreY - var1.camY, var1.centreZ - var1.camZ, Math.clamp(var1.fade, 0.0F, 1.0F));

      for (int var7 = 0; var7 < 64; var7++) {
         if (var7 >= this.pieces) {
            vec4(var2, 0.0F, 0.0F, 0.0F, 0.0F);
            vec4(var2, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            int var9 = this.order[var7];
            vec4(var2, this.first[var9], this.count[var9], this.kind[var9], this.sparkle[var9]);
            vec4(var2, this.rect[var9 * 4], this.rect[var9 * 4 + 1], this.rect[var9 * 4 + 2], this.rect[var9 * 4 + 3]);
         }
      }

      for (int var8 = 0; var8 < this.points; var8++) {
         vec4(var2, this.x[var8], this.y[var8], this.dist[var8], this.width[var8]);
         vec4(var2, this.reach[var8], this.core[var8], this.glow[var8], this.opacity[var8]);
         vec4(var2, packed(this.coreColour[var8]), packed(this.glowColour[var8]), this.white[var8], 0.0F);
      }

      return var2.flip();
   }

   private static void vec4(ByteBuffer var0, float var1, float var2, float var3, float var4) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
   }

   private static float packed(int var0) {
      return (var0 >>> 16 & 0xFF) + (var0 >>> 8 & 0xFF) * 256.0F + (var0 & 0xFF) * 65536.0F;
   }

   String stats() {
      return this.pieces + " pieces, " + this.points + " points, " + Math.round(this.x1 - this.x0) + "x" + Math.round(this.y1 - this.y0) + " px";
   }

   static final class o {
      final Matrix4f viewProj = new Matrix4f();
      final Matrix4f inverse = new Matrix4f();
      float camX;
      float camY;
      float camZ;
      float focal;
      int width;
      int height;
      boolean depth;
      float centreX;
      float centreY;
      float centreZ;
      float fade = 1.0F;
   }
}
