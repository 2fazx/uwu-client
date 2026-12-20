package dev.uwuclient.q;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class s {
   public static final int CHUNK = 16;
   public static final int UNITS = 8;
   public static final float MIN_RADIUS = 1.0F;
   public static final float MAX_RADIUS = 24.0F;
   public static final float MAX_ROUNDNESS = 0.9F;
   public static final int MAX_GRID = 640;
   public static final int PRIMITIVE_TEXTURE_WIDTH = 256;
   public static final int NONE = 65535;
   public static final int MAX_CELLS = 250;
   public static final s EMPTY = new s();
   private static final int[] STEP_X = new int[]{1, 0, -1, 0};
   private static final int[] STEP_Z = new int[]{0, 1, 0, -1};
   private final int cellX0;
   private final int cellZ0;
   private final int cellsX;
   private final int cellsZ;
   private final boolean[] cells;
   private final float roundness;
   public final int originX;
   public final int originZ;
   public final int texel;
   public final int gridX;
   public final int gridZ;
   private final boolean[] arc;
   private final float[] ax;
   private final float[] az;
   private final float[] bx;
   private final float[] bz;
   private final int[] codes;
   private final int count;
   private final int[] nearest;
   public final float maxDepth;
   private final List<s.z> components;

   private s() {
      this.cellX0 = this.cellZ0 = 0;
      this.cellsX = this.cellsZ = 0;
      this.cells = new boolean[0];
      this.roundness = 0.0F;
      this.originX = this.originZ = 0;
      this.texel = 1;
      this.gridX = this.gridZ = 1;
      this.arc = new boolean[0];
      this.ax = this.az = this.bx = this.bz = new float[0];
      this.codes = new int[0];
      this.count = 0;
      this.nearest = new int[]{65535};
      this.maxDepth = 0.0F;
      this.components = List.of();
   }

   private s(int var1, int var2, int var3, int var4, boolean[] var5, float var6, s.v var7) {
      this.cellX0 = var1;
      this.cellZ0 = var2;
      this.cellsX = var3;
      this.cellsZ = var4;
      this.cells = var5;
      this.roundness = var6;
      this.originX = var1 * 16;
      this.originZ = var2 * 16;
      int var8 = texelFor(var3, var4);
      this.texel = var8;
      this.gridX = Math.max(1, var3 * 16 / var8);
      this.gridZ = Math.max(1, var4 * 16 / var8);
      this.count = var7.size();
      this.arc = new boolean[this.count];
      this.ax = new float[this.count];
      this.az = new float[this.count];
      this.bx = new float[this.count];
      this.bz = new float[this.count];
      this.codes = new int[this.count];

      for (int var9 = 0; var9 < this.count; var9++) {
         this.arc[var9] = var7.arc.get(var9);
         this.ax[var9] = var7.ax.get(var9);
         this.az[var9] = var7.az.get(var9);
         this.bx[var9] = var7.bx.get(var9);
         this.bz[var9] = var7.bz.get(var9);
         this.codes[var9] = var7.codes.get(var9);
      }

      this.nearest = new int[this.gridX * this.gridZ];
      float[] var15 = new float[this.gridX * this.gridZ];
      this.bake(var15);
      float var10 = 0.0F;

      for (float var14 : var15) {
         var10 = Math.max(var10, -var14);
      }

      this.maxDepth = var10;
      this.components = this.findComponents(var15);
   }

   public static s build(List<s.t> var0, float var1) {
      if (var0.isEmpty()) {
         return EMPTY;
      } else {
         var0 = within(var0);
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MIN_VALUE;

         for (s.t var7 : var0) {
            var2 = Math.min(var2, var7.minX());
            var3 = Math.min(var3, var7.minZ());
            var4 = Math.max(var4, var7.maxX());
            var5 = Math.max(var5, var7.maxZ());
         }

         int var16 = var2 - 1;
         int var17 = var3 - 1;
         int var8 = var4 - var2 + 3;
         int var9 = var5 - var3 + 3;
         boolean[] var10 = new boolean[var8 * var9];

         for (s.t var12 : var0) {
            for (int var13 = var12.minZ(); var13 <= var12.maxZ(); var13++) {
               for (int var14 = var12.minX(); var14 <= var12.maxX(); var14++) {
                  var10[(var13 - var17) * var8 + (var14 - var16)] = true;
               }
            }
         }

         float var18 = Math.clamp(var1, 0.0F, 0.9F);
         return new s(var16, var17, var8, var9, var10, var18, outline(var10, var8, var9, var18, Math.max(1.0F, (float)texelFor(var8, var9))));
      }
   }

   private static int texelFor(int var0, int var1) {
      int var2 = Math.max(var0, var1) * 16;
      byte var3 = 1;

      while (var2 / var3 > 640) {
         var3 *= 2;
      }

      return var3;
   }

   private static List<s.t> within(List<s.t> var0) {
      long var1 = 0L;
      long var3 = 0L;
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MIN_VALUE;
      int var8 = Integer.MIN_VALUE;

      for (s.t var10 : var0) {
         var1 += var10.minX() + var10.maxX();
         var3 += var10.minZ() + var10.maxZ();
         var5 = Math.min(var5, var10.minX());
         var6 = Math.min(var6, var10.minZ());
         var7 = Math.max(var7, var10.maxX());
         var8 = Math.max(var8, var10.maxZ());
      }

      if (var7 - var5 < 250 && var8 - var6 < 250) {
         return var0;
      } else {
         int var22 = (int)(var1 / (2L * var0.size()));
         int var23 = (int)(var3 / (2L * var0.size()));
         int var11 = var22 - 125;
         int var12 = var23 - 125;
         int var13 = var11 + 250 - 1;
         int var14 = var12 + 250 - 1;
         ArrayList var15 = new ArrayList();

         for (s.t var17 : var0) {
            int var18 = Math.max(var17.minX(), var11);
            int var19 = Math.max(var17.minZ(), var12);
            int var20 = Math.min(var17.maxX(), var13);
            int var21 = Math.min(var17.maxZ(), var14);
            if (var18 <= var20 && var19 <= var21) {
               var15.add(new s.t(var18, var19, var20, var21));
            }
         }

         return (List<s.t>)(var15.isEmpty() ? List.of((s.t)var0.getFirst()) : var15);
      }
   }

   public boolean sameAs(s var1) {
      return var1 != null
         && this.cellX0 == var1.cellX0
         && this.cellZ0 == var1.cellZ0
         && this.cellsX == var1.cellsX
         && this.cellsZ == var1.cellsZ
         && this.roundness == var1.roundness
         && Arrays.equals(this.cells, var1.cells);
   }

   public boolean covers(List<s.t> var1, float var2) {
      return !var1.isEmpty() && this.count != 0 ? Math.clamp(var2, 0.0F, 0.9F) == this.roundness && this.sameCells(var1) : var1.isEmpty() && this.count == 0;
   }

   private boolean sameCells(List<s.t> var1) {
      int var2 = 0;

      for (boolean var6 : this.cells) {
         if (var6) {
            var2++;
         }
      }

      boolean[] var12 = new boolean[this.cells.length];
      int var13 = 0;

      for (s.t var15 : var1) {
         for (int var7 = var15.minZ(); var7 <= var15.maxZ(); var7++) {
            for (int var8 = var15.minX(); var8 <= var15.maxX(); var8++) {
               int var9 = var8 - this.cellX0;
               int var10 = var7 - this.cellZ0;
               if (var9 < 0 || var10 < 0 || var9 >= this.cellsX || var10 >= this.cellsZ) {
                  return false;
               }

               int var11 = var10 * this.cellsX + var9;
               if (!this.cells[var11]) {
                  return false;
               }

               if (!var12[var11]) {
                  var12[var11] = true;
                  var13++;
               }
            }
         }
      }

      return var13 == var2;
   }

   public boolean isEmpty() {
      return this.count == 0;
   }

   public List<s.z> components() {
      return this.components;
   }

   public int primitives() {
      return this.count;
   }

   public boolean hasChunk(int var1, int var2) {
      int var3 = var1 - this.cellX0;
      int var4 = var2 - this.cellZ0;
      return var3 >= 0 && var4 >= 0 && var3 < this.cellsX && var4 < this.cellsZ && this.cells[var4 * this.cellsX + var3];
   }

   public List<int[]> chunks() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.cellsZ; var2++) {
         for (int var3 = 0; var3 < this.cellsX; var3++) {
            if (this.cells[var2 * this.cellsX + var3]) {
               var1.add(new int[]{this.cellX0 + var3, this.cellZ0 + var2});
            }
         }
      }

      return var1;
   }

   public int[] bounds() {
      return new int[]{this.originX, this.originZ, this.originX + this.cellsX * 16, this.originZ + this.cellsZ * 16};
   }

   public float margin() {
      return 16.0F;
   }

   private static s.v outline(boolean[] var0, int var1, int var2, float var3, float var4) {
      int var5 = var1 + 1;
      int[] var6 = new int[var5 * (var2 + 1)];

      for (int var7 = 0; var7 < var2; var7++) {
         for (int var8 = 0; var8 < var1; var8++) {
            if (var0[var7 * var1 + var8]) {
               if (!cell(var0, var1, var2, var8, var7 - 1)) {
                  var6[var7 * var5 + var8] = var6[var7 * var5 + var8] | 1;
               }

               if (!cell(var0, var1, var2, var8 + 1, var7)) {
                  var6[var7 * var5 + var8 + 1] = var6[var7 * var5 + var8 + 1] | 2;
               }

               if (!cell(var0, var1, var2, var8, var7 + 1)) {
                  var6[(var7 + 1) * var5 + var8 + 1] = var6[(var7 + 1) * var5 + var8 + 1] | 4;
               }

               if (!cell(var0, var1, var2, var8 - 1, var7)) {
                  var6[(var7 + 1) * var5 + var8] = var6[(var7 + 1) * var5 + var8] | 8;
               }
            }
         }
      }

      s.v var20 = new s.v();
      int[] var21 = new int[var6.length];
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < var6.length; var10++) {
         for (int var11 = 0; var11 < 4; var11++) {
            if ((var6[var10] & 1 << var11) != 0 && (var21[var10] & 1 << var11) == 0) {
               var9.clear();
               int var12 = var10;
               int var13 = var11;

               while (true) {
                  var21[var12] |= 1 << var13;
                  var9.add(new int[]{var12 % var5, var12 / var5, var13});
                  int var14 = var12 % var5 + STEP_X[var13] + (var12 / var5 + STEP_Z[var13]) * var5;
                  int var15 = -1;

                  for (int var19 : new int[]{var13 + 1 & 3, var13, var13 + 3 & 3}) {
                     if ((var6[var14] & 1 << var19) != 0) {
                        var15 = var19;
                        break;
                     }
                  }

                  if (var15 < 0 || (var21[var14] & 1 << var15) != 0) {
                     addLoop(var20, var9, var3, var4);
                     break;
                  }

                  var12 = var14;
                  var13 = var15;
               }
            }
         }
      }

      return var20;
   }

   private static boolean cell(boolean[] var0, int var1, int var2, int var3, int var4) {
      return var3 >= 0 && var4 >= 0 && var3 < var1 && var4 < var2 && var0[var4 * var1 + var3];
   }

   private static void addLoop(s.v var0, List<int[]> var1, float var2, float var3) {
      int var4 = var1.size();
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var4; var6++) {
         int var7 = ((int[])var1.get((var6 + var4 - 1) % var4))[2];
         if (((int[])var1.get(var6))[2] != var7) {
            var5.add(var6);
         }
      }

      int var25 = var5.size();
      if (var25 >= 4) {
         float[] var26 = new float[var25];
         float[] var8 = new float[var25];
         float[] var9 = new float[var25];
         int[] var10 = new int[var25];
         int[] var11 = new int[var25];
         float[] var12 = new float[var25];

         for (int var13 = 0; var13 < var25; var13++) {
            int[] var14 = (int[])var1.get((Integer)var5.get(var13));
            var26[var13] = var14[0] * 16;
            var8[var13] = var14[1] * 16;
            var11[var13] = var14[2];
            var10[var13] = ((int[])var1.get(((Integer)var5.get(var13) + var4 - 1) % var4))[2];
            int var15 = (Integer)var5.get((var13 + 1) % var25);
            int var16 = (var15 - (Integer)var5.get(var13) + var4) % var4;
            var12[var13] = (var16 == 0 ? var4 : var16) * 16;
         }

         for (int var27 = 0; var27 < var25; var27++) {
            float var29 = Math.min(var12[(var27 + var25 - 1) % var25], var12[var27]);
            float var31 = Math.min(24.0F, var2 * var29 / 2.0F);
            var31 = (float)Math.floor(var31 * 8.0F) / 8.0F;
            var9[var27] = Math.max(var3, var31);
         }

         for (int var28 = 0; var28 < var25; var28++) {
            int var30 = var10[var28];
            int var33 = var11[var28];
            float var34 = var9[var28];
            boolean var17 = var33 == (var30 + 1 & 3);
            float var18 = var26[var28] - var34 * STEP_X[var30] + var34 * STEP_X[var33];
            float var19 = var8[var28] - var34 * STEP_Z[var30] + var34 * STEP_Z[var33];
            var0.corner(var18, var19, var34, var30, var33, var17);
            int var20 = (var28 + 1) % var25;
            float var21 = var26[var28] + var34 * STEP_X[var33];
            float var22 = var8[var28] + var34 * STEP_Z[var33];
            float var23 = var26[var20] - var9[var20] * STEP_X[var33];
            float var24 = var8[var20] - var9[var20] * STEP_Z[var33];
            var0.segment(var21, var22, var23, var24, var33);
         }
      }
   }

   public float pieceDistance(int var1, float var2, float var3) {
      if (!this.arc[var1]) {
         float var23 = this.ax[var1];
         float var24 = this.az[var1];
         float var25 = this.bx[var1];
         float var26 = this.bz[var1];
         int var27 = this.codes[var1];
         float var28 = STEP_X[var27];
         float var29 = STEP_Z[var27];
         float var30 = Math.abs(var25 - var23) + Math.abs(var26 - var24);
         float var31 = Math.clamp((var2 - var23) * var28 + (var3 - var24) * var29, 0.0F, var30);
         float var32 = var2 - (var23 + var28 * var31);
         float var33 = var3 - (var24 + var29 * var31);
         float var35 = (float)Math.sqrt(var32 * var32 + var33 * var33);
         float var36 = var28 * (var3 - var24) - var29 * (var2 - var23);
         return var36 > 0.0F ? -var35 : var35;
      } else {
         float var4 = this.ax[var1];
         float var5 = this.az[var1];
         float var6 = this.bx[var1];
         int var7 = this.codes[var1];
         int var8 = var7 & 3;
         int var9 = var7 >> 2 & 3;
         boolean var10 = (var7 & 16) != 0;
         float var11 = var2 - var4;
         float var12 = var3 - var5;
         float var13 = var11 * STEP_X[var8] + var12 * STEP_Z[var8];
         float var14 = -(var11 * STEP_X[var9] + var12 * STEP_Z[var9]);
         if (var13 >= 0.0F && var14 >= 0.0F) {
            float var34 = (float)Math.sqrt(var11 * var11 + var12 * var12) - var6;
            return var10 ? var34 : -var34;
         } else {
            float var15 = var4 - var6 * STEP_X[var9];
            float var16 = var5 - var6 * STEP_Z[var9];
            float var17 = var4 + var6 * STEP_X[var8];
            float var18 = var5 + var6 * STEP_Z[var8];
            float var19 = (float)Math.hypot(var2 - var15, var3 - var16);
            float var20 = (float)Math.hypot(var2 - var17, var3 - var18);
            float var21;
            float var22;
            if (var19 <= var20) {
               var22 = var19;
               var21 = STEP_X[var8] * (var3 - var16) - STEP_Z[var8] * (var2 - var15);
            } else {
               var22 = var20;
               var21 = STEP_X[var9] * (var3 - var18) - STEP_Z[var9] * (var2 - var17);
            }

            return var21 > 0.0F ? -var22 : var22;
         }
      }
   }

   public float distance(double var1, double var3) {
      if (this.count == 0) {
         return Float.POSITIVE_INFINITY;
      } else {
         float var5 = (float)(var1 - this.originX);
         float var6 = (float)(var3 - this.originZ);
         float var7 = Float.POSITIVE_INFINITY;

         for (int var8 = 0; var8 < this.count; var8++) {
            float var9 = this.pieceDistance(var8, var5, var6);
            if (Math.abs(var9) < Math.abs(var7)) {
               var7 = var9;
            }
         }

         return var7;
      }
   }

   public float fieldDistance(double var1, double var3) {
      if (this.count == 0) {
         return Float.POSITIVE_INFINITY;
      } else {
         float var5 = (float)(var1 - this.originX);
         float var6 = (float)(var3 - this.originZ);
         float var7 = this.gridX * this.texel;
         float var8 = this.gridZ * this.texel;
         float var9 = Math.max(Math.max(-var5, var5 - var7), 0.0F);
         float var10 = Math.max(Math.max(-var6, var6 - var8), 0.0F);
         if (!(var9 > 0.0F) && !(var10 > 0.0F)) {
            float var11 = var5 / this.texel - 0.5F;
            float var12 = var6 / this.texel - 0.5F;
            int var13 = (int)Math.floor(var11);
            int var14 = (int)Math.floor(var12);
            float var15 = Float.POSITIVE_INFINITY;

            for (int var16 = 0; var16 < 4; var16++) {
               int var17 = Math.clamp((long)(var13 + (var16 & 1)), 0, this.gridX - 1);
               int var18 = Math.clamp((long)(var14 + (var16 >> 1)), 0, this.gridZ - 1);
               int var19 = this.nearest[var18 * this.gridX + var17];
               if (var19 != 65535) {
                  float var20 = this.pieceDistance(var19, var5, var6);
                  if (Math.abs(var20) < Math.abs(var15)) {
                     var15 = var20;
                  }
               }
            }

            return var15;
         } else {
            return (float)Math.sqrt(var9 * var9 + var10 * var10) + this.margin();
         }
      }
   }

   private void bake(float[] var1) {
      int var2 = this.gridX;
      int var3 = this.gridZ;
      Arrays.fill(this.nearest, 65535);
      Arrays.fill(var1, Float.POSITIVE_INFINITY);
      if (this.count != 0) {
         float var4 = this.texel;

         for (int var5 = 0; var5 < this.count; var5++) {
            float var6;
            float var7;
            float var8;
            float var9;
            if (this.arc[var5]) {
               float var10 = this.bx[var5];
               var6 = this.ax[var5] - var10;
               var8 = this.ax[var5] + var10;
               var7 = this.az[var5] - var10;
               var9 = this.az[var5] + var10;
            } else {
               var6 = Math.min(this.ax[var5], this.bx[var5]);
               var8 = Math.max(this.ax[var5], this.bx[var5]);
               var7 = Math.min(this.az[var5], this.bz[var5]);
               var9 = Math.max(this.az[var5], this.bz[var5]);
            }

            int var29 = Math.max(0, (int)Math.floor(var6 / var4 - 0.5F) - 2);
            int var11 = Math.min(var2 - 1, (int)Math.ceil(var8 / var4 - 0.5F) + 2);
            int var12 = Math.max(0, (int)Math.floor(var7 / var4 - 0.5F) - 2);
            int var13 = Math.min(var3 - 1, (int)Math.ceil(var9 / var4 - 0.5F) + 2);

            for (int var14 = var12; var14 <= var13; var14++) {
               for (int var15 = var29; var15 <= var11; var15++) {
                  this.offer(var1, var14 * var2 + var15, var5, (var15 + 0.5F) * var4, (var14 + 0.5F) * var4);
               }
            }
         }

         for (int var16 = 0; var16 < 2; var16++) {
            for (int var17 = 0; var17 < var3; var17++) {
               for (int var19 = 0; var19 < var2; var19++) {
                  int var23 = var17 * var2 + var19;
                  float var27 = (var19 + 0.5F) * var4;
                  float var30 = (var17 + 0.5F) * var4;
                  if (var19 > 0) {
                     this.offer(var1, var23, this.nearest[var23 - 1], var27, var30);
                  }

                  if (var17 > 0) {
                     this.offer(var1, var23, this.nearest[var23 - var2], var27, var30);
                     if (var19 > 0) {
                        this.offer(var1, var23, this.nearest[var23 - var2 - 1], var27, var30);
                     }

                     if (var19 < var2 - 1) {
                        this.offer(var1, var23, this.nearest[var23 - var2 + 1], var27, var30);
                     }
                  }
               }

               for (int var20 = var2 - 2; var20 >= 0; var20--) {
                  int var24 = var17 * var2 + var20;
                  this.offer(var1, var24, this.nearest[var24 + 1], (var20 + 0.5F) * var4, (var17 + 0.5F) * var4);
               }
            }

            for (int var18 = var3 - 1; var18 >= 0; var18--) {
               for (int var21 = var2 - 1; var21 >= 0; var21--) {
                  int var25 = var18 * var2 + var21;
                  float var28 = (var21 + 0.5F) * var4;
                  float var31 = (var18 + 0.5F) * var4;
                  if (var21 < var2 - 1) {
                     this.offer(var1, var25, this.nearest[var25 + 1], var28, var31);
                  }

                  if (var18 < var3 - 1) {
                     this.offer(var1, var25, this.nearest[var25 + var2], var28, var31);
                     if (var21 < var2 - 1) {
                        this.offer(var1, var25, this.nearest[var25 + var2 + 1], var28, var31);
                     }

                     if (var21 > 0) {
                        this.offer(var1, var25, this.nearest[var25 + var2 - 1], var28, var31);
                     }
                  }
               }

               for (int var22 = 1; var22 < var2; var22++) {
                  int var26 = var18 * var2 + var22;
                  this.offer(var1, var26, this.nearest[var26 - 1], (var22 + 0.5F) * var4, (var18 + 0.5F) * var4);
               }
            }
         }
      }
   }

   private void offer(float[] var1, int var2, int var3, float var4, float var5) {
      if (var3 != 65535 && var3 != this.nearest[var2]) {
         float var6 = this.pieceDistance(var3, var4, var5);
         if (Math.abs(var6) < Math.abs(var1[var2])) {
            var1[var2] = var6;
            this.nearest[var2] = var3;
         }
      }
   }

   private List<s.z> findComponents(float[] var1) {
      int var2 = this.cellsX;
      int var3 = this.cellsZ;
      int[] var4 = new int[var2 * var3];
      Arrays.fill(var4, -1);
      ArrayList var5 = new ArrayList();
      int[] var6 = new int[var2 * var3];

      for (int var7 = 0; var7 < var2 * var3; var7++) {
         if (this.cells[var7] && var4[var7] < 0) {
            int var8 = var5.size();
            int[] var9 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 0};
            int var10 = 0;
            var6[var10++] = var7;
            var4[var7] = var8;

            while (var10 > 0) {
               int var11 = var6[--var10];
               int var12 = var11 % var2;
               int var13 = var11 / var2;
               var9[0] = Math.min(var9[0], var12);
               var9[1] = Math.min(var9[1], var13);
               var9[2] = Math.max(var9[2], var12);
               var9[3] = Math.max(var9[3], var13);
               var9[4]++;

               for (int var14 = 0; var14 < 4; var14++) {
                  int var15 = var12 + STEP_X[var14];
                  int var16 = var13 + STEP_Z[var14];
                  if (var15 >= 0 && var16 >= 0 && var15 < var2 && var16 < var3) {
                     int var17 = var16 * var2 + var15;
                     if (this.cells[var17] && var4[var17] < 0) {
                        var4[var17] = var8;
                        var6[var10++] = var17;
                     }
                  }
               }
            }

            var5.add(var9);
         }
      }

      int var18 = var5.size();
      float[] var19 = new float[var18];
      int[] var20 = new int[var18];
      Arrays.fill(var20, -1);

      for (int var22 = 0; var22 < this.gridZ; var22++) {
         for (int var24 = 0; var24 < this.gridX; var24++) {
            float var26 = var1[var22 * this.gridX + var24];
            if (var26 < 0.0F) {
               int var28 = (int)Math.floor((var24 + 0.5F) * this.texel / 16.0F);
               int var30 = (int)Math.floor((var22 + 0.5F) * this.texel / 16.0F);
               if (var28 >= 0 && var30 >= 0 && var28 < var2 && var30 < var3) {
                  int var31 = var4[var30 * var2 + var28];
                  if (var31 >= 0 && -var26 > var19[var31]) {
                     var19[var31] = -var26;
                     var20[var31] = var22 * this.gridX + var24;
                  }
               }
            }
         }
      }

      ArrayList var23 = new ArrayList(var18);

      for (int var25 = 0; var25 < var18; var25++) {
         int[] var27 = (int[])var5.get(var25);
         double var29;
         double var32;
         if (var20[var25] >= 0) {
            var29 = this.originX + (var20[var25] % this.gridX + 0.5) * this.texel;
            var32 = this.originZ + (var20[var25] / this.gridX + 0.5) * this.texel;
         } else {
            var29 = (this.cellX0 + (var27[0] + var27[2] + 1) / 2.0) * 16.0;
            var32 = (this.cellZ0 + (var27[1] + var27[3] + 1) / 2.0) * 16.0;
         }

         var23.add(
            new s.z(this.cellX0 + var27[0], this.cellZ0 + var27[1], this.cellX0 + var27[2], this.cellZ0 + var27[3], var27[4], var29, var32, var19[var25])
         );
      }

      return List.copyOf(var23);
   }

   public byte[] nearestBytes() {
      byte[] var1 = new byte[this.gridX * this.gridZ * 4];

      for (int var2 = 0; var2 < this.nearest.length; var2++) {
         int var3 = this.nearest[var2];
         var1[var2 * 4] = (byte)(var3 >> 8);
         var1[var2 * 4 + 1] = (byte)var3;
      }

      return var1;
   }

   public int primitiveRows() {
      return Math.max(1, (this.count * 2 + 256 - 1) / 256);
   }

   public byte[] primitiveBytes() {
      byte[] var1 = new byte[256 * this.primitiveRows() * 4];

      for (int var2 = 0; var2 < this.count; var2++) {
         int var3 = var2 * 8;
         put16(var1, var3, units(this.ax[var2]));
         put16(var1, var3 + 2, units(this.az[var2]));
         if (this.arc[var2]) {
            put16(var1, var3 + 4, units(this.bx[var2]) | 32768);
            var1[var3 + 6] = (byte)this.codes[var2];
         } else {
            put16(var1, var3 + 4, units(this.bx[var2]));
            put16(var1, var3 + 6, units(this.bz[var2]));
         }
      }

      return var1;
   }

   private static int units(float var0) {
      return Math.clamp((long)Math.round(var0 * 8.0F), 0, 32767);
   }

   private static void put16(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >> 8);
      var0[var1 + 1] = (byte)var2;
   }

   public record t(int minX, int minZ, int maxX, int maxZ) {
      public t(int minX, int minZ, int maxX, int maxZ) {
         if (maxX >= minX && maxZ >= minZ) {
            this.minX = minX;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxZ = maxZ;
         } else {
            throw new IllegalArgumentException("Empty chunk rectangle " + minX + "," + minZ + " .. " + maxX + "," + maxZ);
         }
      }
   }

   private static final class v {
      final List<Boolean> arc = new ArrayList<>();
      final List<Float> ax = new ArrayList<>();
      final List<Float> az = new ArrayList<>();
      final List<Float> bx = new ArrayList<>();
      final List<Float> bz = new ArrayList<>();
      final List<Integer> codes = new ArrayList<>();

      int size() {
         return this.arc.size();
      }

      void segment(float var1, float var2, float var3, float var4, int var5) {
         this.arc.add(false);
         this.ax.add(var1);
         this.az.add(var2);
         this.bx.add(var3);
         this.bz.add(var4);
         this.codes.add(var5);
      }

      void corner(float var1, float var2, float var3, int var4, int var5, boolean var6) {
         this.arc.add(true);
         this.ax.add(var1);
         this.az.add(var2);
         this.bx.add(var3);
         this.bz.add(0.0F);
         this.codes.add(var4 | var5 << 2 | (var6 ? 16 : 0));
      }
   }

   public record z(int minChunkX, int minChunkZ, int maxChunkX, int maxChunkZ, int chunks, double anchorX, double anchorZ, float depth) {
      public boolean rectangular() {
         return this.chunks == (this.maxChunkX - this.minChunkX + 1) * (this.maxChunkZ - this.minChunkZ + 1);
      }

      public int widthChunks() {
         return this.maxChunkX - this.minChunkX + 1;
      }

      public int depthChunks() {
         return this.maxChunkZ - this.minChunkZ + 1;
      }
   }
}
