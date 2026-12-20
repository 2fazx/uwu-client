package dev.uwuclient.oh;

import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

final class i {
   static final int STRIDE = 40;
   static final int STATIC = 255;
   static final int LOG = 254;
   static final int LEAF = 253;
   static final int SAPLING = 252;
   static final int PLANT = 251;
   static final int DECOR = 250;
   static final int PLANT_GROW = 249;
   static final int GLOW = 248;
   static final int CLOUD = 247;
   static final int ICE = 246;
   static final int DOWN = 0;
   static final int UP = 1;
   static final int NORTH = 2;
   static final int SOUTH = 3;
   static final int WEST = 4;
   static final int EAST = 5;
   private static final int[][] NORMALS = new int[][]{{0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0}};
   private static final int[][][] CORNERS = new int[][][]{
      {{0, 0, 1}, {0, 0, 0}, {1, 0, 0}, {1, 0, 1}},
      {{0, 1, 0}, {0, 1, 1}, {1, 1, 1}, {1, 1, 0}},
      {{1, 1, 0}, {1, 0, 0}, {0, 0, 0}, {0, 1, 0}},
      {{0, 1, 1}, {0, 0, 1}, {1, 0, 1}, {1, 1, 1}},
      {{0, 1, 0}, {0, 0, 0}, {0, 0, 1}, {0, 1, 1}},
      {{1, 1, 1}, {1, 0, 1}, {1, 0, 0}, {1, 1, 0}}
   };
   private static final float[][] FACE_UV = new float[][]{{0.0F, 0.0F}, {0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}};
   static final float[] SHADE = new float[]{0.5F, 1.0F, 0.8F, 0.8F, 0.6F, 0.6F};
   private static final float[] OCCLUSION = new float[]{0.56F, 0.71F, 0.85F, 1.0F};
   private ByteBuffer data;
   private int vertices;

   i(int var1) {
      this.data = MemoryUtil.memAlloc(Math.max(64, var1) * 4 * 40);
   }

   void reset() {
      this.vertices = 0;
   }

   int vertices() {
      return this.vertices;
   }

   int quads() {
      return this.vertices / 4;
   }

   ByteBuffer data() {
      return this.data.slice(0, this.vertices * 40);
   }

   void free() {
      if (this.data != null) {
         MemoryUtil.memFree(this.data);
         this.data = null;
      }
   }

   private void ensure(int var1) {
      int var2 = (this.vertices + var1) * 40;
      if (var2 > this.data.capacity()) {
         int var3 = this.data.capacity();

         while (var3 < var2) {
            var3 *= 2;
         }

         this.data = MemoryUtil.memRealloc(this.data, var3);
      }
   }

   void vertex(float var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10, float var11) {
      this.ensure(1);
      int var12 = this.vertices * 40;
      ByteBuffer var13 = this.data;
      var13.putFloat(var12, var1).putFloat(var12 + 4, var2).putFloat(var12 + 8, var3);
      var13.putFloat(var12 + 12, var4).putFloat(var12 + 16, var5);
      var13.put(var12 + 20, (byte)(var6 >> 16)).put(var12 + 21, (byte)(var6 >> 8)).put(var12 + 22, (byte)var6).put(var12 + 23, (byte)var7);
      var13.putFloat(var12 + 24, var8).putFloat(var12 + 28, var9).putFloat(var12 + 32, var10).putFloat(var12 + 36, var11);
      this.vertices++;
   }

   void face(
      int var1, int var2, int var3, int var4, float[] var5, int var6, boolean var7, i.n var8, int var9, float var10, float var11, float var12, float var13
   ) {
      int[] var14 = NORMALS[var4];
      int var15 = var1 + var14[0];
      int var16 = var2 + var14[1];
      int var17 = var3 + var14[2];
      float[] var18 = new float[4];
      int[] var19 = new int[4];

      for (int var20 = 0; var20 < 4; var20++) {
         int[] var21 = CORNERS[var4][var20];
         int var22;
         byte var23;
         int var24;
         byte var25;
         int var26;
         int var27;
         if (var14[1] != 0) {
            var22 = var21[0] * 2 - 1;
            var23 = 0;
            var24 = 0;
            var25 = 0;
            var26 = 0;
            var27 = var21[2] * 2 - 1;
         } else if (var14[2] != 0) {
            var22 = var21[0] * 2 - 1;
            var23 = 0;
            var24 = 0;
            var25 = 0;
            var26 = var21[1] * 2 - 1;
            var27 = 0;
         } else {
            var22 = 0;
            var23 = 0;
            var24 = var21[2] * 2 - 1;
            var25 = 0;
            var26 = var21[1] * 2 - 1;
            var27 = 0;
         }

         boolean var28 = var8.at(var15 + var22, var16 + var23, var17 + var24);
         boolean var29 = var8.at(var15 + var25, var16 + var26, var17 + var27);
         boolean var30 = var8.at(var15 + var22 + var25, var16 + var23 + var26, var17 + var24 + var27);
         int var31 = var28 && var29 ? 0 : 3 - ((var28 ? 1 : 0) + (var29 ? 1 : 0) + (var30 ? 1 : 0));
         var19[var20] = var31;
         var18[var20] = OCCLUSION[var31] * SHADE[var4];
      }

      int var32 = var19[0] + var19[2] < var19[1] + var19[3] ? 1 : 0;
      this.ensure(4);

      for (int var33 = 0; var33 < 4; var33++) {
         int var34 = var32 + var33 & 3;
         int[] var35 = CORNERS[var4][var34];
         float[] var36 = FACE_UV[var34];
         float var37 = var36[0];
         float var38 = var36[1];
         if (var7) {
            float var39 = var37;
            var37 = var38;
            var38 = 1.0F - var39;
         }

         this.vertex(
            var1 + var35[0],
            var2 + var35[1],
            var3 + var35[2],
            lerp(var5[0], var5[2], var37),
            lerp(var5[1], var5[3], var38),
            scale(var6, var18[var34]),
            var9,
            var10,
            var11,
            var12,
            var13
         );
      }
   }

   void cross(float var1, float var2, float var3, float var4, float[] var5, int var6, int var7, float var8) {
      this.cross(var1, var2, var3, var4, var5, var6, var7, var8, var2);
   }

   void cross(float var1, float var2, float var3, float var4, float[] var5, int var6, int var7, float var8, float var9) {
      float var10 = 0.06F;
      float var11 = 0.94F;
      float var12 = var1 + 0.5F;
      float var13 = var3 + 0.5F;
      this.ensure(8);
      this.quad(var1 + var10, var2, var3 + var10, var1 + var11, var2 + var4, var3 + var11, var5, var6, var7, var12, var9, var13, var8);
      this.quad(var1 + var10, var2, var3 + var11, var1 + var11, var2 + var4, var3 + var10, var5, var6, var7, var12, var9, var13, var8);
   }

   private void quad(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float[] var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      this.vertex(var1, var5, var3, var7[0], var7[1], var8, var9, var10, var11, var12, var13);
      this.vertex(var1, var2, var3, var7[0], var7[3], var8, var9, var10, var11, var12, var13);
      this.vertex(var4, var2, var6, var7[2], var7[3], var8, var9, var10, var11, var12, var13);
      this.vertex(var4, var5, var6, var7[2], var7[1], var8, var9, var10, var11, var12, var13);
   }

   void flat(float var1, float var2, float var3, float[] var4, int var5, int var6, int var7, float var8) {
      float[][] var9 = new float[][]{{0.0F, 0.0F}, {0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}};
      float[][] var10 = new float[][]{{var4[0], var4[1]}, {var4[0], var4[3]}, {var4[2], var4[3]}, {var4[2], var4[1]}};
      this.ensure(4);

      for (int var11 = 0; var11 < 4; var11++) {
         float[] var12 = var9[var11];
         float[] var13 = var10[var11 + var6 & 3];
         this.vertex(var1 + var12[0], var2, var3 + var12[1], var13[0], var13[1], var5, var7, var1 + 0.5F, var2, var3 + 0.5F, var8);
      }
   }

   void texturedBox(float var1, float var2, float var3, float var4, float var5, float var6, float[] var7, int var8, int var9) {
      float[] var10 = new float[]{var1, var2, var3};
      float[] var11 = new float[]{var4, var5, var6};
      float[][] var12 = new float[4][3];

      for (int var13 = 0; var13 < 6; var13++) {
         int[][] var14 = CORNERS[var13];

         for (int var15 = 0; var15 < 4; var15++) {
            for (int var16 = 0; var16 < 3; var16++) {
               var12[var15][var16] = var14[var15][var16] == 0 ? var10[var16] : var11[var16];
            }
         }

         float var21 = Math.min(1.0F, distance(var12[0], var12[3]));
         float var22 = Math.min(1.0F, distance(var12[0], var12[1]));
         int var17 = scale(var8, SHADE[var13]);
         this.ensure(4);

         for (int var18 = 0; var18 < 4; var18++) {
            float var19 = FACE_UV[var18][0] * var21;
            float var20 = FACE_UV[var18][1] * var22;
            this.vertex(
               var12[var18][0],
               var12[var18][1],
               var12[var18][2],
               lerp(var7[0], var7[2], var19),
               lerp(var7[1], var7[3], var20),
               var17,
               var9,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );
         }
      }
   }

   private static float distance(float[] var0, float[] var1) {
      float var2 = var0[0] - var1[0];
      float var3 = var0[1] - var1[1];
      float var4 = var0[2] - var1[2];
      return (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   void box(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float[][] var9 = new float[][]{{var1, var2, var3}, {var4, var5, var6}};

      for (int var10 = 0; var10 < 6; var10++) {
         if ((var7 & 1 << var10) != 0) {
            int var11 = scale(16777215, SHADE[var10] * 0.3F + 0.7F);
            this.ensure(4);

            for (int var12 = 0; var12 < 4; var12++) {
               int[] var13 = CORNERS[var10][var12];
               this.vertex(var9[var13[0]][0], var9[var13[1]][1], var9[var13[2]][2], 0.0F, 0.0F, var11, var8, 0.0F, 0.0F, 0.0F, 0.0F);
            }
         }
      }
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static int scale(int var0, float var1) {
      int var2 = Math.min(255, Math.round((var0 >> 16 & 0xFF) * var1));
      int var3 = Math.min(255, Math.round((var0 >> 8 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((var0 & 0xFF) * var1));
      return var2 << 16 | var3 << 8 | var4;
   }

   interface n {
      boolean at(int var1, int var2, int var3);
   }
}
