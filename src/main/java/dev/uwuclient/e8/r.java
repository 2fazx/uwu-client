package dev.uwuclient.e8;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

public final class r {
   public static final int HEAD = 0;
   public static final int BODY = 1;
   public static final int RIGHT_ARM = 2;
   public static final int LEFT_ARM = 3;
   public static final int RIGHT_LEG = 4;
   public static final int LEFT_LEG = 5;
   public static final int PARTS = 6;
   public static final int QUAD_INTS = 5;
   public static final float[] THICKNESS = new float[]{1.0F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F};
   public static final float[] SHADE = new float[]{1.0F, 0.8F, 0.68F, 0.6F};
   static final int ALPHA_MIN = 26;
   static final int SOLID = 250;
   public static final int[][] NORMALS = new int[][]{{-1, 0, 0}, {1, 0, 0}, {0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}};
   private static final int[][] WIDE = new int[][]{
      {-4, -8, -4, 8, 8, 8, 32, 0},
      {-4, 0, -2, 8, 12, 4, 16, 32},
      {-3, -2, -2, 4, 12, 4, 40, 32},
      {-1, -2, -2, 4, 12, 4, 48, 48},
      {-2, 0, -2, 4, 12, 4, 0, 32},
      {-2, 0, -2, 4, 12, 4, 0, 48}
   };
   private static final int[][] SLIM = new int[][]{WIDE[0], WIDE[1], {-2, -2, -2, 3, 12, 4, 40, 32}, {-1, -2, -2, 3, 12, 4, 48, 48}, WIDE[4], WIDE[5]};
   public static final int[][] BASE_TEX = new int[][]{{0, 0}, {16, 16}, {40, 16}, {32, 48}, {0, 16}, {16, 48}};
   public static final float[][] PIVOT = new float[][]{
      {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {-5.0F, 2.0F, 0.0F}, {5.0F, 2.0F, 0.0F}, {-1.9F, 12.0F, 0.0F}, {1.9F, 12.0F, 0.0F}
   };
   private static final int[] CCW = new int[]{-1, -1, 1, -1, 1, 1, -1, 1};
   private static final int[] CW = new int[]{-1, -1, -1, 1, 1, 1, 1, -1};

   private r() {
   }

   public static int[] box(int var0, boolean var1) {
      return (var1 ? SLIM : WIDE)[var0];
   }

   public static r.c build(int[] var0, boolean var1) {
      if (var0.length < 4096) {
         throw new IllegalArgumentException("A skin has 64x64 pixels, got " + var0.length);
      } else {
         r.p[] var2 = new r.p[6];

         for (int var3 = 0; var3 < 6; var3++) {
            var2[var3] = layer(var0, var3, box(var3, var1));
         }

         return new r.c(var2, var1);
      }
   }

   public static r.c readModel(InputStream var0, boolean var1) throws IOException {
      r.c var19;
      try (DataInputStream var2 = new DataInputStream(new GZIPInputStream(var0))) {
         if (var2.readInt() != 1448627506) {
            throw new IOException("Invalid voxel model signature");
         }

         float var3 = var2.readFloat();
         if (!Float.isFinite(var3) || var3 < 0.0078125F || var3 > 1.0F) {
            throw new IOException("Invalid voxel grid size");
         }

         float[][] var4 = new float[6][3];

         for (float[] var8 : var4) {
            for (int var9 = 0; var9 < 3; var9++) {
               var8[var9] = var2.readFloat();
               if (!Float.isFinite(var8[var9]) || Math.abs(var8[var9]) > 128.0F) {
                  throw new IOException("Invalid voxel joint");
               }
            }
         }

         r.p[] var16 = new r.p[6];
         int var17 = 0;

         for (int var18 = 0; var18 < 6; var18++) {
            int[] var20 = new int[8];

            for (int var21 = 0; var21 < 3; var21++) {
               var20[var21] = var2.readInt();
               if (Math.abs((long)var20[var21]) > 128L) {
                  throw new IOException("Voxel origin outside model bounds");
               }
            }

            int var22 = var2.readInt();
            if (var22 < 0 || var22 > 100000 - var17) {
               throw new IOException("Too many voxel faces");
            }

            var17 += var22;
            int[] var10 = new int[var22 * 5];

            for (int var11 = 0; var11 < var22; var11++) {
               int var12 = var11 * 5;
               var10[var12] = var2.readInt();
               if ((var10[var12] & 7) >= NORMALS.length) {
                  throw new IOException("Invalid voxel normal");
               }

               for (int var13 = 1; var13 <= 4; var13++) {
                  var10[var12 + var13] = var2.readInt();
                  if ((var10[var12 + var13] & 0xFF000000) != 0) {
                     throw new IOException("A sculpture cannot grow with the shell depth");
                  }
               }
            }

            var16[var18] = new r.p(var18, var20, var10, var22, var3);
         }

         if (var2.read() != -1) {
            throw new IOException("Trailing voxel model data");
         }

         var19 = new r.c(var16, var1, true, var4);
      }

      return var19;
   }

   static int texel(int[] var0, int var1, boolean var2, int var3, int var4) {
      int var5 = var0[3];
      int var6 = var0[5];
      int var7 = var0[6];
      int var8 = var0[7];

      return switch (var1) {
         case 0 -> var2 ? var7 + var6 + var5 + var3 + 64 * (var8 + var6 + var4) : var7 + var6 - 1 - var3 + 64 * (var8 + var6 + var4);
         case 1 -> var2 ? var7 + var6 + var5 + var3 + 64 * (var8 + var6 - 1 - var4) : var7 + var6 + var3 + 64 * (var8 + var6 - 1 - var4);
         default -> var2 ? var7 + 2 * var6 + var5 + var5 - 1 - var3 + 64 * (var8 + var6 + var4) : var7 + var6 + var3 + 64 * (var8 + var6 + var4);
      };
   }

   private static r.p layer(int[] var0, int var1, int[] var2) {
      int var3 = var2[3];
      int var4 = var2[4];
      int var5 = var2[5];
      int var6 = var3 + 2;
      int var7 = var4 + 2;
      int var8 = var5 + 2;
      int var9 = var6 * var7 * var8;
      int[][] var10 = new int[][]{new int[var9], new int[var9], new int[var9]};
      byte[] var11 = new byte[var9];
      boolean var12 = true;
      byte var13 = 2;
      byte var14 = 3;
      int[] var15 = new int[3];
      int[] var16 = new int[3];

      for (int var17 = -1; var17 <= var3; var17++) {
         for (int var18 = -1; var18 <= var4; var18++) {
            for (int var19 = -1; var19 <= var5; var19++) {
               int var20 = var17 + 1 + var6 * (var18 + 1 + var7 * (var19 + 1));
               var15[0] = var17 < 0 ? -1 : (var17 >= var3 ? 1 : 0);
               var15[1] = var18 < 0 ? -1 : (var18 >= var4 ? 1 : 0);
               var15[2] = var19 < 0 ? -1 : (var19 >= var5 ? 1 : 0);
               if (var15[0] == 0 && var15[1] == 0 && var15[2] == 0) {
                  var11[var20] = 1;
               } else {
                  int var21 = Math.clamp((long)var17, 0, var3 - 1);
                  int var22 = Math.clamp((long)var18, 0, var4 - 1);
                  int var23 = Math.clamp((long)var19, 0, var5 - 1);
                  boolean var24 = true;
                  boolean var25 = true;

                  for (int var26 = 0; var26 < 3; var26++) {
                     var16[var26] = -1;
                     if (var15[var26] != 0) {
                        int var27 = var26 == 0 ? var23 : var21;
                        int var28 = var26 == 1 ? var23 : var22;
                        int var29 = texel(var2, var26, var15[var26] > 0, var27, var28);
                        int var30 = var0[var29] >>> 24;
                        if (var30 < 26) {
                           var24 = false;
                           break;
                        }

                        var25 &= var30 >= 250;
                        var16[var26] = var29;
                     }
                  }

                  if (!var24) {
                     var10[0][var20] = var10[1][var20] = var10[2][var20] = -1;
                  } else {
                     for (int var50 = 0; var50 < 3; var50++) {
                        int var52 = var16[var50];
                        if (var52 < 0) {
                           var52 = var16[1] >= 0 ? var16[1] : (var16[2] >= 0 ? var16[2] : var16[0]);
                        }

                        var10[var50][var20] = var52;
                     }

                     var11[var20] = (byte)(var25 ? 3 : 2);
                  }
               }
            }
         }
      }

      int[] var41 = new int[320];
      int var42 = 0;
      int[] var43 = new int[3];
      int[] var44 = new int[3];
      int[] var45 = new int[4];
      int[] var46 = new int[4];
      int[] var47 = new int[4];

      for (int var48 = -1; var48 <= var3; var48++) {
         for (int var49 = -1; var49 <= var4; var49++) {
            for (int var51 = -1; var51 <= var5; var51++) {
               int var53 = var48 + 1 + var6 * (var49 + 1 + var7 * (var51 + 1));
               if (var11[var53] >= 2) {
                  for (int var54 = 0; var54 < 6; var54++) {
                     int var55 = var54 >> 1;
                     int var56 = (var54 & 1) == 0 ? -1 : 1;
                     var43[0] = var48;
                     var43[1] = var49;
                     var43[2] = var51;
                     var43[var55] += var56;
                     byte var31 = kindAt(var11, var43, var3, var4, var5);
                     if (var31 != 1 && var31 != 3) {
                        int var32 = (var55 + 1) % 3;
                        int var33 = (var55 + 2) % 3;
                        int[] var34 = var56 > 0 ? CCW : CW;

                        for (int var35 = 0; var35 < 4; var35++) {
                           int var36 = var34[2 * var35];
                           int var37 = var34[2 * var35 + 1];
                           var44[var55] = var56 > 0 ? 1 : 0;
                           var44[var32] = var36 > 0 ? 1 : 0;
                           var44[var33] = var37 > 0 ? 1 : 0;
                           var46[var35] = pack(var48, var49, var51, var44, var3, var4, var5);
                           boolean var38 = filled(var11, var43, var32, var36, -1, 0, var3, var4, var5);
                           boolean var39 = filled(var11, var43, var33, var37, -1, 0, var3, var4, var5);
                           boolean var40 = filled(var11, var43, var32, var36, var33, var37, var3, var4, var5);
                           var45[var35] = var38 && var39 ? 3 : (var38 ? 1 : 0) + (var39 ? 1 : 0) + (var40 ? 1 : 0);
                           var47[var35] = var44[var32] | var44[var33] << 1;
                        }

                        int var57 = Math.abs(var45[0] - var45[2]) > Math.abs(var45[1] - var45[3]) ? 1 : 0;
                        int var58 = var10[var55][var53];
                        int var59 = var54 | (var58 & 63) << 3 | var58 >>> 6 << 9;
                        if (var42 * 5 + 5 > var41.length) {
                           var41 = Arrays.copyOf(var41, var41.length * 2);
                        }

                        int var61 = var42 * 5;

                        for (int var62 = 0; var62 < 4; var62++) {
                           int var63 = var62 + var57 & 3;
                           var59 |= var45[var63] << 15 + 2 * var62;
                           var59 |= var47[var63] << 23 + 2 * var62;
                           var41[var61 + 1 + var62] = var46[var63];
                        }

                        var41[var61] = var59;
                        var42++;
                     }
                  }
               }
            }
         }
      }

      return new r.p(var1, var2, Arrays.copyOf(var41, var42 * 5), var42);
   }

   private static byte kindAt(byte[] var0, int[] var1, int var2, int var3, int var4) {
      return var1[0] >= -1 && var1[0] <= var2 && var1[1] >= -1 && var1[1] <= var3 && var1[2] >= -1 && var1[2] <= var4
         ? var0[var1[0] + 1 + (var2 + 2) * (var1[1] + 1 + (var3 + 2) * (var1[2] + 1))]
         : 0;
   }

   private static boolean filled(byte[] var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = var1[0];
      int var10 = var1[1];
      int var11 = var1[2];
      int[] var12 = new int[]{var9, var10, var11};
      var12[var2] += var3;
      if (var4 >= 0) {
         var12[var4] += var5;
      }

      return kindAt(var0, var12, var6, var7, var8) != 0;
   }

   private static int pack(int var0, int var1, int var2, int[] var3, int var4, int var5, int var6) {
      int var7 = 0;
      int[] var8 = new int[]{var0, var1, var2};
      int[] var9 = new int[]{var4, var5, var6};

      for (int var10 = 0; var10 < 3; var10++) {
         int var11 = var8[var10];
         int var12 = var9[var10];
         int var13 = var3[var10];
         int var14;
         int var15;
         if (var11 < 0) {
            var14 = 0;
            var15 = var13 == 0 ? 1 : 0;
         } else if (var11 >= var12) {
            var14 = var12;
            var15 = var13 == 1 ? 2 : 0;
         } else {
            var14 = var11 + var13;
            var15 = 0;
         }

         var7 |= var14 << 8 * var10;
         var7 |= var15 << 24 + 2 * var10;
      }

      return var7;
   }

   public static final class c {
      public final r.p[] layers;
      public final boolean slim;
      public final boolean fullModel;
      public final float[][] pivots;
      public final boolean rigidHead;

      c(r.p[] var1, boolean var2) {
         this(var1, var2, false);
      }

      c(r.p[] var1, boolean var2, boolean var3) {
         this(var1, var2, var3, r.PIVOT);
      }

      c(r.p[] var1, boolean var2, boolean var3, float[][] var4) {
         this.layers = var1;
         this.slim = var2;
         this.fullModel = var3;
         this.pivots = var4;
         this.rigidHead = var3 && Arrays.equals(var4[0], var4[1]);
      }

      public int quads() {
         int var1 = 0;

         for (r.p var5 : this.layers) {
            var1 += var5.quads;
         }

         return var1;
      }
   }

   public record g(float minX, float maxX, float maxY, float minZ, float maxZ) {
   }

   public static final class p {
      public final int part;
      public final int[] box;
      public final int[] data;
      public final int quads;
      public final float cellSize;
      public final float maxY;
      public final float joint;
      public final r.g hand;

      p(int var1, int[] var2, int[] var3, int var4) {
         this(var1, var2, var3, var4, 1.0F);
      }

      p(int var1, int[] var2, int[] var3, int var4, float var5) {
         this.part = var1;
         this.box = var2;
         this.data = var3;
         this.quads = var4;
         this.cellSize = var5;
         float var6 = Float.NEGATIVE_INFINITY;
         float var7 = Float.POSITIVE_INFINITY;

         for (int var8 = 0; var8 < var4; var8++) {
            for (int var9 = 1; var9 <= 4; var9++) {
               float var10 = var2[1] + (var3[var8 * 5 + var9] >>> 8 & 0xFF) * var5;
               var6 = Math.max(var6, var10);
               var7 = Math.min(var7, var10);
            }
         }

         this.maxY = var4 == 0 ? var2[1] + var2[4] : var6;
         boolean var11 = var1 == 4 || var1 == 5;
         this.joint = var11 && var5 < 1.0F && var4 > 0 ? (Math.max(0.0F, var7) + var6) / 2.0F : Float.NaN;
         this.hand = (var1 == 2 || var1 == 3) && var5 < 1.0F && var4 > 0 ? this.handBounds() : null;
      }

      private r.g handBounds() {
         float var1 = Float.POSITIVE_INFINITY;
         float var2 = Float.NEGATIVE_INFINITY;
         float var3 = Float.POSITIVE_INFINITY;
         float var4 = Float.NEGATIVE_INFINITY;

         for (int var5 = 0; var5 < this.quads; var5++) {
            for (int var6 = 0; var6 < 4; var6++) {
               if (!(this.coordinate(var5, var6, 1, 0.0F) < this.maxY - 2.5F)) {
                  float var7 = this.coordinate(var5, var6, 0, 0.0F);
                  float var8 = this.coordinate(var5, var6, 2, 0.0F);
                  var1 = Math.min(var1, var7);
                  var2 = Math.max(var2, var7);
                  var3 = Math.min(var3, var8);
                  var4 = Math.max(var4, var8);
               }
            }
         }

         return new r.g(var1, var2, this.maxY, var3, var4);
      }

      public int normal(int var1) {
         return this.data[var1 * 5] & 7;
      }

      public int texelU(int var1) {
         return this.data[var1 * 5] >>> 3 & 63;
      }

      public int texelV(int var1) {
         return this.data[var1 * 5] >>> 9 & 63;
      }

      public int shade(int var1, int var2) {
         return this.data[var1 * 5] >>> 15 + 2 * var2 & 3;
      }

      public int uvCorner(int var1, int var2) {
         return this.data[var1 * 5] >>> 23 + 2 * var2 & 3;
      }

      public float coordinate(int var1, int var2, int var3, float var4) {
         int var5 = this.data[var1 * 5 + 1 + var2];
         int var6 = var5 >>> 8 * var3 & 0xFF;
         int var7 = var5 >>> 24 + 2 * var3 & 3;
         return this.box[var3] + var6 * this.cellSize + (var7 == 1 ? -var4 : (var7 == 2 ? var4 : 0.0F));
      }
   }
}
