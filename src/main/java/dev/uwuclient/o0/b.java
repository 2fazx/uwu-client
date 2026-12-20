package dev.uwuclient.o0;

import net.minecraft.class_4588;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class b {
   private static final int WHITE = -1;
   private static final int SANTA_RED = -2939345;
   private static final int ELF_GREEN = -13657531;
   private static final int ELF_RED = -2604225;
   private static final int GOLD = -736189;
   private static final int ICE = -1640705;
   private static final int FROST_FELT = -1806;
   private static final int ANTLER = -3695509;
   private static final int BAND = -6411467;
   private static final int NOSE = -1890771;
   private static final int NOSE_GLOW = -4709604;
   private static final int STRIPE = -724502;
   private static final float[] SANTA_LENGTHS = new float[]{1.9F, 1.85F, 1.75F, 1.65F, 1.55F, 1.45F};
   private static final float[] SANTA_WIDTHS = new float[]{4.0F, 3.45F, 2.85F, 2.25F, 1.7F, 1.2F};
   private static final float[] SANTA_SHARE = new float[]{0.02F, 0.07F, 0.13F, 0.2F, 0.26F, 0.32F};
   private static final float[] ELF_LENGTHS = new float[]{2.0F, 2.0F, 1.95F, 1.9F, 1.8F, 1.7F, 1.6F};
   private static final float[] ELF_WIDTHS = new float[]{3.9F, 3.3F, 2.7F, 2.15F, 1.6F, 1.1F, 0.7F};
   private static final float[] ELF_SHARE = new float[]{0.02F, 0.06F, 0.1F, 0.15F, 0.2F, 0.22F, 0.25F};
   private static final Matrix4f BASE = new Matrix4f();
   private static final Matrix4f T = new Matrix4f();
   private static final Matrix4f A = new Matrix4f();
   private static final Vector3f P = new Vector3f();
   private static final Vector3f N = new Vector3f();
   private static final float[][] CORNER = new float[4][3];

   private b() {
   }

   static void build(b.r var0, i var1, float[] var2, w var3, int var4) {
      float var5 = (var2[0] + var2[3]) / 2.0F;
      float var6 = (var2[2] + var2[5]) / 2.0F;
      float var7 = (var2[3] - var2[0]) / 2.0F;
      float var8 = (var2[5] - var2[2]) / 2.0F;
      float var9 = Math.max(0.8F, Math.min(1.45F, Math.min(var7, var8) / 4.5F));
      float var10 = var7 / var9;
      float var11 = var8 / var9;
      BASE.identity().translate(var5, var2[1], var6).scale(var9);
      int var12 = 0xFF000000 | var4 & 16777215;
      switch (var1) {
         case SANTA:
            brim(var0, var10, var11, -1, var9);
            cone(var0, var3, SANTA_LENGTHS, SANTA_WIDTHS, SANTA_SHARE, -2939345, var9);
            tip(var0, 1.35F, -1, 0, var9);
            break;
         case FROST:
            brim(var0, var10, var11, var12, var9);
            cone(var0, var3, SANTA_LENGTHS, SANTA_WIDTHS, SANTA_SHARE, -1806, var9);
            tip(var0, 1.3F, -1640705, glow(var12), var9);
            break;
         case ELF:
            brim(var0, var10, var11, -2604225, var9);
            cone(var0, var3, ELF_LENGTHS, ELF_WIDTHS, ELF_SHARE, -13657531, var9);
            tip(var0, 0.85F, -736189, 0, var9);
            break;
         case REINDEER:
            reindeer(var0, var3, var2, var10, var9);
            break;
         case BEANIE:
            beanie(var0, var3, var10, var11, var12, var9);
      }
   }

   private static void brim(b.r var0, float var1, float var2, int var3, float var4) {
      box(var0, BASE, -var1 - 0.45F, -1.5F, -var2 - 0.45F, var1 + 0.45F, 1.0F, var2 + 0.45F, var3, 0, 0, var4);
   }

   private static void cone(b.r var0, w var1, float[] var2, float[] var3, float[] var4, int var5, float var6) {
      T.set(BASE).translate(0.0F, -1.5F, 0.0F);

      for (int var7 = 0; var7 < var2.length; var7++) {
         T.rotateX(-var1.leanZ * var4[var7]).rotateZ(var1.leanX * var4[var7]);
         float var8 = var3[var7];
         float var9 = var2[var7];
         box(var0, T, -var8, -var9, -var8, var8, 0.35F, var8, var5, 0, var7 + 1, var6);
         T.translate(0.0F, -var9, 0.0F);
      }
   }

   private static void tip(b.r var0, float var1, int var2, int var3, float var4) {
      box(var0, T, -var1, -var1 * 1.3F, -var1, var1, var1 * 0.7F, var1, var2, var3, 11, var4);
   }

   private static void reindeer(b.r var0, w var1, float[] var2, float var3, float var4) {
      box(var0, BASE, -var3 - 0.6F, -0.6F, -0.7F, var3 + 0.6F, 0.0F, 0.7F, -6411467, 0, 0, var4);
      box(var0, BASE, var3, 0.0F, -0.7F, var3 + 0.6F, 3.2F, 0.7F, -6411467, 0, 1, var4);
      box(var0, BASE, -var3 - 0.6F, 0.0F, -0.7F, -var3, 3.2F, 0.7F, -6411467, 0, 2, var4);
      float var5 = (float)Math.sin(var1.time * 1.7F) * 0.03F;

      for (byte var6 = -1; var6 <= 1; var6 += 2) {
         A.set(BASE).translate(var6 * 2.3F, -0.6F, 0.0F).rotateX(-var1.leanZ * 0.6F - 0.12F + var5).rotateZ(var6 * (0.3F + var1.leanX * 0.5F));
         float[] var7 = new float[]{2.4F, 2.15F, 1.9F};
         float[] var8 = new float[]{0.7F, 0.6F, 0.52F};

         for (int var9 = 0; var9 < 3; var9++) {
            box(var0, A, -var8[var9], -var7[var9], -var8[var9], var8[var9], 0.3F, var8[var9], -3695509, 0, 3 + var9, var4);
            if (var9 == 0 || var9 == 1) {
               T.set(A).translate(0.0F, -var7[var9] * 0.8F, 0.0F);
               if (var9 == 0) {
                  T.rotateX(1.0F).rotateZ(var6 * 0.35F);
               } else {
                  T.rotateZ(-var6 * 0.75F);
               }

               float var10 = var9 == 0 ? 2.1F : 1.75F;
               float var11 = var9 == 0 ? 0.5F : 0.44F;
               box(var0, T, -var11, -var10, -var11, var11, 0.2F, var11, -3695509, 0, 7 + var9, var4);
            }

            A.translate(0.0F, -var7[var9], 0.0F).rotateZ(var6 * 0.22F);
         }
      }

      T.identity().translate((var2[0] + var2[3]) / 2.0F, -2.6F, var2[2]).scale(var4);
      box(var0, T, -0.75F, -0.75F, -1.2F, 0.75F, 0.75F, 0.05F, -1890771, -4709604, 9, var4);
   }

   private static void beanie(b.r var0, w var1, float var2, float var3, int var4, float var5) {
      int var6 = darker(var4, 0.82F);
      box(var0, BASE, -var2 - 0.3F, -2.2F, -var3 - 0.3F, var2 + 0.3F, -1.2F, var3 + 0.3F, var4, 0, 0, var5);
      box(var0, BASE, -var2 - 0.3F, -1.2F, -var3 - 0.3F, var2 + 0.3F, -0.45F, var3 + 0.3F, -724502, 0, 1, var5);
      box(var0, BASE, -var2 - 0.3F, -0.45F, -var3 - 0.3F, var2 + 0.3F, 0.25F, var3 + 0.3F, var4, 0, 2, var5);
      box(var0, BASE, -var2 - 0.62F, 0.25F, -var3 - 0.62F, var2 + 0.62F, 1.9F, var3 + 0.62F, var6, 0, 3, var5);
      box(var0, BASE, -var2 + 0.8F, -2.85F, -var3 + 0.8F, var2 - 0.8F, -2.2F, var3 - 0.8F, var4, 0, 4, var5);
      T.set(BASE).translate(0.0F, -2.85F, 0.0F).rotateX(-var1.leanZ * 0.9F).rotateZ(var1.leanX * 0.9F);
      float var7 = 1.55F;
      float var8 = var1.bob;
      box(var0, T, -var7, -2.0F * var7 + 0.2F + var8, -var7, var7, 0.2F + var8, var7, -724502, 0, 5, var5);
   }

   private static int glow(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      var1 = (int)(var1 + (255 - var1) * 0.25F);
      var2 = (int)(var2 + (255 - var2) * 0.25F);
      var3 = (int)(var3 + (255 - var3) * 0.25F);
      return 0xFF000000 | var1 << 16 | var2 << 8 | var3;
   }

   private static int darker(int var0, float var1) {
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private static void box(
      b.r var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, float var11
   ) {
      face(var0, var1, var8, var9, var10, var11, -1.0F, 0.0F, 0.0F, var2, var3, var4, var2, var6, var4, var2, var6, var7, var2, var3, var7);
      face(var0, var1, var8, var9, var10 + 1, var11, 1.0F, 0.0F, 0.0F, var5, var3, var7, var5, var6, var7, var5, var6, var4, var5, var3, var4);
      face(var0, var1, var8, var9, var10 + 2, var11, 0.0F, -1.0F, 0.0F, var2, var3, var7, var5, var3, var7, var5, var3, var4, var2, var3, var4);
      face(var0, var1, var8, var9, var10 + 3, var11, 0.0F, 1.0F, 0.0F, var2, var6, var4, var5, var6, var4, var5, var6, var7, var2, var6, var7);
      face(var0, var1, var8, var9, var10 + 4, var11, 0.0F, 0.0F, -1.0F, var5, var3, var4, var5, var6, var4, var2, var6, var4, var2, var3, var4);
      face(var0, var1, var8, var9, var10 + 5, var11, 0.0F, 0.0F, 1.0F, var2, var3, var7, var2, var6, var7, var5, var6, var7, var5, var3, var7);
   }

   private static void face(b.r var0, Matrix4f var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float... var9) {
      for (int var10 = 0; var10 < 4; var10++) {
         CORNER[var10][0] = var9[var10 * 3];
         CORNER[var10][1] = var9[var10 * 3 + 1];
         CORNER[var10][2] = var9[var10 * 3 + 2];
      }

      float var16 = distance(CORNER[0], CORNER[1]) * var5 / 16.0F;
      float var11 = distance(CORNER[1], CORNER[2]) * var5 / 16.0F;
      float var12 = var4 * 5 % 7 / 16.0F;
      float var13 = var4 * 3 % 7 / 16.0F;
      var11 = Math.min(var11, 1.0F - var12);
      var16 = Math.min(var16, 1.0F - var13);
      float[][] var14 = new float[][]{{var12, var13}, {var12, var13 + var16}, {var12 + var11, var13 + var16}, {var12 + var11, var13}};
      var1.transformDirection(N.set(var6, var7, var8)).normalize();

      for (int var15 = 0; var15 < 4; var15++) {
         var1.transformPosition(P.set(CORNER[var15][0], CORNER[var15][1], CORNER[var15][2]));
         var0.vertex(P, N, var14[var15][0], var14[var15][1], var2, var3);
         if (var3 >>> 24 > 2) {
            var0.glows = true;
         }
      }
   }

   private static float distance(float[] var0, float[] var1) {
      float var2 = var0[0] - var1[0];
      float var3 = var0[1] - var1[1];
      float var4 = var0[2] - var1[2];
      return (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   static final class r {
      private static final int MAX = 1920;
      final float[] position = new float[5760];
      final float[] normal = new float[5760];
      final float[] uv = new float[3840];
      final int[] colour = new int[1920];
      final int[] glow = new int[1920];
      int vertices;
      boolean glows;

      void clear() {
         this.vertices = 0;
         this.glows = false;
      }

      void emit(class_4665 var1, class_4588 var2, int var3, int var4) {
         for (int var5 = 0; var5 < this.vertices; var5++) {
            var2.method_56824(var1, this.position[var5 * 3] / 16.0F, this.position[var5 * 3 + 1] / 16.0F, this.position[var5 * 3 + 2] / 16.0F)
               .method_39415(this.colour[var5])
               .method_22913(this.uv[var5 * 2], this.uv[var5 * 2 + 1])
               .method_22922(var4)
               .method_60803(var3)
               .method_60831(var1, this.normal[var5 * 3], this.normal[var5 * 3 + 1], this.normal[var5 * 3 + 2]);
         }
      }

      void emitGlow(class_4665 var1, class_4588 var2, int var3) {
         for (byte var4 = 0; var4 < this.vertices; var4 += 4) {
            if (this.glow[var4] >>> 24 > 2) {
               for (int var5 = var4; var5 < var4 + 4; var5++) {
                  var2.method_56824(var1, this.position[var5 * 3] / 16.0F, this.position[var5 * 3 + 1] / 16.0F, this.position[var5 * 3 + 2] / 16.0F)
                     .method_39415(this.glow[var5])
                     .method_22913(this.uv[var5 * 2], this.uv[var5 * 2 + 1])
                     .method_22922(0)
                     .method_60803(var3)
                     .method_60831(var1, this.normal[var5 * 3], this.normal[var5 * 3 + 1], this.normal[var5 * 3 + 2]);
               }
            }
         }
      }

      private void vertex(Vector3f var1, Vector3f var2, float var3, float var4, int var5, int var6) {
         if (this.vertices < 1920) {
            int var7 = this.vertices++;
            this.position[var7 * 3] = var1.x;
            this.position[var7 * 3 + 1] = var1.y;
            this.position[var7 * 3 + 2] = var1.z;
            this.normal[var7 * 3] = var2.x;
            this.normal[var7 * 3 + 1] = var2.y;
            this.normal[var7 * 3 + 2] = var2.z;
            this.uv[var7 * 2] = var3;
            this.uv[var7 * 2 + 1] = var4;
            this.colour[var7] = var5;
            this.glow[var7] = var6;
         }
      }
   }
}
