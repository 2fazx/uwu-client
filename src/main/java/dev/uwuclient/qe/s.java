package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

final class s {
   static final int CUBE = 2;
   static final double PACE = 1.4;
   private static final int LAVA_UNDER = 3;
   private static final byte MOST_ROOM = 12;
   final int x0;
   final int y0;
   final int z0;
   final int sx;
   final int sy;
   final int sz;
   final byte[] room;
   private final boolean[] hot;
   private final boolean[] lava;
   private final boolean[] dry;
   private static final int SMALLEST = 150;

   s(q var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.x0 = Math.floorDiv(var2, 2);
      this.y0 = Math.floorDiv(var3, 2);
      this.z0 = Math.floorDiv(var4, 2);
      this.sx = Math.floorDiv(var5, 2) - this.x0 + 1;
      this.sy = Math.floorDiv(var6, 2) - this.y0 + 1;
      this.sz = Math.floorDiv(var7, 2) - this.z0 + 1;
      int var8 = this.sx * this.sy * this.sz;
      this.room = new byte[var8];
      boolean[] var9 = new boolean[var8];
      boolean[] var10 = new boolean[var8];
      int var11 = 0;

      for (int var12 = 0; var12 < this.sy; var12++) {
         for (int var13 = 0; var13 < this.sz; var13++) {
            for (int var14 = 0; var14 < this.sx; var11++) {
               boolean var15 = true;

               for (int var16 = 0; var16 < 8; var16++) {
                  byte var17 = var1.at((this.x0 + var14) * 2 + (var16 & 1), (this.y0 + var12) * 2 + (var16 >> 2), (this.z0 + var13) * 2 + (var16 >> 1 & 1));
                  if (var17 != 0) {
                     var15 = false;
                     var9[var11] |= var17 == 9;
                     var10[var11] |= var17 == 8;
                     if (var17 != 9 && var17 != 8) {
                        break;
                     }
                  }
               }

               boolean var24 = var14 == 0 || var13 == 0 || var14 == this.sx - 1 || var13 == this.sz - 1 || var12 == 0 || var12 == this.sy - 1;
               this.room[var11] = (byte)(var15 && !var24 ? 12 : 0);
               var14++;
            }
         }
      }

      this.spread();
      this.hot = new boolean[var8];
      this.dry = new boolean[var8];
      this.lava = var9;
      int var19 = this.sx * this.sz;

      for (int var20 = 0; var20 < var8; var20++) {
         if (this.room[var20] > 0) {
            if (this.room[var20 - var19] == 0 && !var9[var20 - var19] && !var10[var20 - var19]) {
               int var21 = (var20 % this.sx + this.x0) * 2;
               int var23 = (var20 / this.sx % this.sz + this.z0) * 2;
               int var25 = (var20 / var19 - 1 + this.y0) * 2 + 1;

               for (int var26 = 0; var26 < 4; var26++) {
                  byte var18 = var1.at(var21 + (var26 & 1), var25, var23 + (var26 >> 1));
                  var9[var20 - var19] = var9[var20 - var19] | var18 == 9;
                  var10[var20 - var19] = var10[var20 - var19] | var18 == 8;
               }
            }

            this.dry[var20] = this.room[var20 - var19] > 0 ? this.dry[var20 - var19] : !var10[var20 - var19] && !var9[var20 - var19];

            for (int var22 = 1; var22 <= 3 && var20 - var22 * var19 >= 0; var22++) {
               if (var9[var20 - var22 * var19]) {
                  this.hot[var20] = true;
                  break;
               }
            }
         }
      }
   }

   private void spread() {
      int var1 = this.sx * this.sz;

      for (int var2 = 0; var2 < 2; var2++) {
         for (int var3 = 0; var3 < this.room.length; var3++) {
            int var4 = var2 == 0 ? var3 : this.room.length - 1 - var3;
            if (this.room[var4] != 0) {
               int var5 = this.room[var4];
               int var6 = var2 == 0 ? -1 : 1;

               for (int var7 = -1; var7 <= 1; var7++) {
                  for (int var8 = -1; var8 <= 1; var8++) {
                     var5 = Math.min(var5, this.room[var4 + var6 * var1 + var7 * this.sx + var8] + 1);
                  }
               }

               for (int var10 = -1; var10 <= 1; var10++) {
                  var5 = Math.min(var5, this.room[var4 + var6 * this.sx + var10] + 1);
               }

               var5 = Math.min(var5, this.room[var4 + var6] + 1);
               this.room[var4] = (byte)var5;
            }
         }
      }
   }

   int cube(double var1, double var3, double var5) {
      int var7 = Math.floorDiv((int)Math.floor(var1), 2) - this.x0;
      int var8 = Math.floorDiv((int)Math.floor(var3), 2) - this.y0;
      int var9 = Math.floorDiv((int)Math.floor(var5), 2) - this.z0;
      return var7 >= 0 && var8 >= 0 && var9 >= 0 && var7 < this.sx && var8 < this.sy && var9 < this.sz ? (var8 * this.sz + var9) * this.sx + var7 : -1;
   }

   void middle(int var1, double[] var2) {
      var2[0] = (var1 % this.sx + this.x0) * 2 + 1.0;
      var2[1] = (var1 / (this.sx * this.sz) + this.y0) * 2 + 1.0;
      var2[2] = (var1 / this.sx % this.sz + this.z0) * 2 + 1.0;
   }

   int near(double var1, double var3, double var5) {
      int var7 = this.cube(var1, var3, var5);
      if (var7 >= 0 && this.room[var7] <= 0) {
         int var8 = -1;
         byte var9 = 0;
         int var10 = this.sx * this.sz;

         for (int var11 = -1; var11 <= 1; var11++) {
            for (int var12 = -1; var12 <= 1; var12++) {
               for (int var13 = -1; var13 <= 1; var13++) {
                  int var14 = var7 + var11 * var10 + var12 * this.sx + var13;
                  if (var14 >= 0 && var14 < this.room.length && this.room[var14] > var9) {
                     var9 = this.room[var14];
                     var8 = var14;
                  }
               }
            }
         }

         return var8;
      } else {
         return var7;
      }
   }

   int nearest(double var1, double var3, double var5, int var7, int var8) {
      int var9 = var8 / 2;
      int var10 = Math.floorDiv((int)Math.floor(var1), 2) - this.x0;
      int var11 = Math.floorDiv((int)Math.floor(var3), 2) - this.y0;
      int var12 = Math.floorDiv((int)Math.floor(var5), 2) - this.z0;
      int var13 = -1;
      int var14 = Integer.MAX_VALUE;

      for (int var15 = Math.max(-var9, -var11); var15 <= Math.min(var9, this.sy - 1 - var11); var15++) {
         for (int var16 = Math.max(-var9, -var12); var16 <= Math.min(var9, this.sz - 1 - var12); var16++) {
            for (int var17 = Math.max(-var9, -var10); var17 <= Math.min(var9, this.sx - 1 - var10); var17++) {
               int var18 = var17 * var17 + var15 * var15 + var16 * var16;
               if (var18 < var14 && this.room[((var11 + var15) * this.sz + var12 + var16) * this.sx + var10 + var17] >= var7) {
                  var14 = var18;
                  var13 = ((var11 + var15) * this.sz + var12 + var16) * this.sx + var10 + var17;
               }
            }
         }
      }

      return var13;
   }

   int landing(double var1, double var3, double var5, int var7, double var8, s.j var10) {
      int var11 = var7 / 2;
      int var12 = Math.floorDiv((int)Math.floor(var1), 2) - this.x0;
      int var13 = Math.floorDiv((int)Math.floor(var3), 2) - this.y0;
      int var14 = Math.floorDiv((int)Math.floor(var5), 2) - this.z0;
      int var15 = -1;
      int var16 = this.sx * this.sz;
      double var17 = Double.MAX_VALUE;

      for (int var19 = Math.max(-var11, 1 - var13); var19 <= Math.min(var11, this.sy - 1 - var13); var19++) {
         for (int var20 = Math.max(-var11, -var14); var20 <= Math.min(var11, this.sz - 1 - var14); var20++) {
            for (int var21 = Math.max(-var11, -var12); var21 <= Math.min(var11, this.sx - 1 - var12); var21++) {
               int var22 = ((var13 + var19) * this.sz + var14 + var20) * this.sx + var12 + var21;
               if (this.room[var22] != 0
                  && this.room[var22 - var16] == 0
                  && var10.togo[var22] != Float.POSITIVE_INFINITY
                  && !this.hot[var22]
                  && !((var13 + var19 + this.y0) * 2 > var8)) {
                  double var23 = Math.sqrt(var21 * var21 + var19 * var19 + var20 * var20) * 2.0;
                  double var25 = var23
                     - Math.min(3, this.roomOver(var22)) * 2.5
                     + var10.togo[var22] * 0.04
                     + (this.dry[var22] ? 0.0 : 30.0)
                     + this.lavaBeside(var22) * 9.0;
                  if (var23 <= var7 && var25 < var17) {
                     var17 = var25;
                     var15 = var22;
                  }
               }
            }
         }
      }

      return var15;
   }

   private int lavaBeside(int var1) {
      int var2 = this.sx * this.sz;
      int var3 = 0;

      for (int var4 = -2; var4 <= 2; var4++) {
         for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -1; var6 <= 0; var6++) {
               int var7 = var1 + var6 * var2 + var4 * this.sx + var5;
               var3 += var7 >= 0 && var7 < this.lava.length && this.lava[var7] ? 1 : 0;
            }
         }
      }

      return Math.min(var3, 4);
   }

   private int roomOver(int var1) {
      int var2 = this.sx * this.sz;
      int var3 = 0;

      for (int var4 = 0; var4 < 4 && var1 + var4 * var2 < this.room.length && this.room[var1 + var4 * var2] > 0; var4++) {
         var3 = Math.max(var3, this.room[var1 + var4 * var2]);
      }

      return var3;
   }

   s.i door(double var1, double var3, double var5, int var7, double var8, boolean var10, s.m var11) {
      BitSet var12 = new BitSet(this.room.length);
      int var13 = this.sx * this.sz;
      int[] var14 = new int[]{1, -1, this.sx, -this.sx, var13, -var13};
      int var15 = this.sx * 2 / 8 + 8;
      int var16 = this.sz * 2 / 8 + 8;
      int var17 = Math.floorDiv(this.x0 * 2, 8) - 3;
      int var18 = Math.floorDiv(this.z0 * 2, 8) - 3;
      int[] var19 = new int[var15 * var16 * 4];
      int[] var20 = new int[var15 * var16 * 4];
      int[] var21 = new int[4096];
      int[] var22 = new int[1024];
      double[] var23 = new double[3];
      s.i var24 = null;
      int var25 = 0;

      for (int var26 = this.seenNext(var12, 0); var26 >= 0; var26 = this.seenNext(var12, var26 + 1)) {
         var25++;
         int var27 = 0;
         int var28 = 0;
         int var29 = -1;
         double var30 = Double.MAX_VALUE;
         var21[var27++] = var26;
         var12.set(var26);

         for (int var32 = 0; var32 < var27; var32++) {
            int var33 = var21[var32];
            this.middle(var33, var23);
            if (var23[1] < 0.0) {
               int var34 = (((int)Math.floor(var23[1]) >> 4) + 4) * var15 * var16
                  + (Math.floorDiv((int)var23[2], 8) - var18) * var15
                  + Math.floorDiv((int)var23[0], 8)
                  - var17;
               if (var19[var34] != var25) {
                  var19[var34] = var25;
                  if (var28 == var22.length) {
                     var22 = Arrays.copyOf(var22, var28 * 2);
                  }

                  var22[var28++] = var34;
               }
            }

            if (this.room[var33] >= var7 && !this.hot[var33] && this.dry[var33]) {
               double var44 = Math.hypot(var23[0] - var1, var23[2] - var5);
               double var36 = Math.min(var44 / 3.2, var10 ? 14.0 + var44 / 26.0 : 1.0E9) + Math.abs(var23[1] - var3) / 1.9 + (var23[1] > -6.0 ? 12.0 : 0.0);
               if (var36 < var30) {
                  var30 = var36;
                  var29 = var33;
               }
            }

            for (int var37 : var14) {
               int var38 = var33 + var37;
               if (this.room[var38] >= 2 && !var12.get(var38)) {
                  var12.set(var38);
                  if (var27 == var21.length) {
                     var21 = Arrays.copyOf(var21, var27 * 2);
                  }

                  var21[var27++] = var38;
               }
            }
         }

         if (var29 >= 0 && var27 >= 150) {
            double var43 = 0.0;

            for (int var46 = 0; var46 < var28; var46++) {
               int var48 = var22[var46] / (var15 * var16);
               int var51 = var22[var46] / var15 % var16;
               int var52 = var22[var46] % var15;

               for (int var53 = Math.max(-1, -var48); var53 <= Math.min(1, 3 - var48); var53++) {
                  for (int var39 = -2; var39 <= 2; var39++) {
                     for (int var40 = -2; var40 <= 2; var40++) {
                        int var41 = var22[var46] + (var53 * var16 + var39) * var15 + var40;
                        if (var40 * var40 + var39 * var39 < 8 && var20[var41] != var25) {
                           var20[var41] = var25;
                           var43 += var11.at(var52 + var40 + var17, var48 + var53 - 4, var51 + var39 + var18);
                        }
                     }
                  }
               }
            }

            if (!(var43 < var8)) {
               int var47 = var29;

               while (this.room[var47 - var13] > 0) {
                  var47 -= var13;
               }

               this.middle(var47, var23);
               s.i var49 = new s.i(var23[0], var23[1], var23[2], var43, var30);
               if (var24 == null || var49.score() > var24.score()) {
                  var24 = var49;
               }
            }
         }
      }

      return var24;
   }

   private int seenNext(BitSet var1, int var2) {
      for (int var3 = var2; var3 < this.room.length; var3++) {
         if (this.room[var3] >= 2 && !var1.get(var3)) {
            return var3;
         }
      }

      return -1;
   }

   int room(double var1, double var3, double var5) {
      int var7 = this.cube(var1, var3, var5);
      return var7 < 0 ? 0 : this.room[var7];
   }

   boolean hot(int var1) {
      return this.hot[var1];
   }

   private double drag(int var1) {
      double var2 = switch (this.room[var1]) {
         case 1 -> 3.2;
         case 2 -> 1.35;
         case 3 -> 1.08;
         default -> 1.0;
      };
      return this.hot[var1] ? var2 * 1.5 : var2;
   }

   s.j flow(int var1, double var2) {
      float[] var4 = new float[this.room.length];
      int[] var5 = new int[this.room.length];
      this.walk(var1, var2, var4, var5, null);
      return new s.j(var1, var4, var5);
   }

   private void walk(int var1, double var2, float[] var4, int[] var5, s.x var6) {
      Arrays.fill(var4, Float.POSITIVE_INFINITY);
      Arrays.fill(var5, -1);
      s.r var7 = new s.r();
      var4[var1] = 0.0F;
      var7.push(var1, 0.0F);
      int var8 = this.sx * this.sz;
      double[] var9 = new double[]{0.0, 1.4285714285714286, 2.0 * Math.sqrt(2.0) / 1.4, 2.0 * Math.sqrt(3.0) / 1.4};

      while (var7.size > 0) {
         float var10 = var7.keys[0];
         int var11 = var7.pop();
         if (!(var10 > var4[var11])) {
            if (var10 > var2) {
               return;
            }

            if (var6 != null) {
               var6.at(var11, var10, var5[var11]);
            }

            double var12 = this.drag(var11);

            for (int var14 = -1; var14 <= 1; var14++) {
               for (int var15 = -1; var15 <= 1; var15++) {
                  for (int var16 = -1; var16 <= 1; var16++) {
                     int var17 = Math.abs(var16) + Math.abs(var14) + Math.abs(var15);
                     int var18 = var11 + var14 * var8 + var15 * this.sx + var16;
                     if (var17 != 0
                        && this.room[var18] != 0
                        && (
                           var17 <= 1
                              || (var16 == 0 || this.room[var11 + var16] != 0)
                                 && (var14 == 0 || this.room[var11 + var14 * var8] != 0)
                                 && (var15 == 0 || this.room[var11 + var15 * this.sx] != 0)
                                 && (
                                    var17 != 3
                                       || this.room[var18 - var16] != 0 && this.room[var18 - var14 * var8] != 0 && this.room[var18 - var15 * this.sx] != 0
                                 )
                        )) {
                        float var19 = (float)(
                           var10 + var9[var17] * (var12 + this.drag(var18)) * 0.5 * ((var6 == null || var14 <= 0) && (var6 != null || var14 >= 0) ? 1.0 : 1.25)
                        );
                        if (var19 < var4[var18] - 1.0E-4F) {
                           var4[var18] = var19;
                           var5[var18] = var11;
                           var7.push(var18, var19);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   s.v explore(int var1, s.m var2, double var3, double var5, double var7, double var9) {
      float[] var11 = new float[this.room.length];
      int[] var12 = new int[this.room.length];
      int[] var13 = new int[this.room.length];
      float[] var14 = new float[this.room.length];
      double[] var15 = new double[3];
      double[] var16 = new double[3];
      double[] var17 = new double[]{0.0, -1.0, 0.0, 0.0};
      this.walk(var1, var7, var11, var12, (var11x, var12x, var13x) -> {
         if (var13x < 0) {
            var13[var11x] = var11x;
         } else {
            int var14x = var13[var13x];
            this.middle(var14x, var15);
            this.middle(var11x, var16);
            double var15x = Math.abs(var15[0] - var16[0]) + Math.abs(var15[1] - var16[1]) + Math.abs(var15[2] - var16[2]);
            if (var15x < 10.0) {
               var13[var11x] = var14x;
               var14[var11x] = var14[var13x];
            } else {
               var13[var11x] = var11x;
               var14[var11x] = var14[var13x] + (float)fresh(var2, var15, var16, var3);
               if (var12x >= var5 && var14[var11x] > 0.0F) {
                  double var17x = var14[var11x] / (var12x + 50.0);
                  if (var17x > var17[0]) {
                     var17[0] = var17x;
                     var17[1] = var11x;
                     var17[2] = var12x;
                     var17[3] = var14[var11x];
                  }
               }
            }
         }
      });
      return !(var17[1] < 0.0) && !(var17[0] < var9) ? new s.v((int)var17[1], var17[2], var17[3]) : null;
   }

   private static double fresh(s.m var0, double[] var1, double[] var2, double var3) {
      double var5 = 0.0;
      double var7 = var3 * var3;
      int var9 = (int)Math.ceil(var3 / 8.0);
      int var10 = Math.floorDiv((int)Math.floor(var2[0]), 8);
      int var11 = Math.floorDiv((int)Math.floor(var2[2]), 8);

      for (int var12 = -4; var12 < 0; var12++) {
         double var13 = var12 * 16 + 8;

         for (int var15 = var10 - var9; var15 <= var10 + var9; var15++) {
            for (int var16 = var11 - var9; var16 <= var11 + var9; var16++) {
               double var17 = var15 * 8 + 4;
               double var19 = var16 * 8 + 4;
               double var21 = sq(var17 - var2[0]) + sq(var13 - var2[1]) + sq(var19 - var2[2]);
               if (var21 <= var7 && sq(var17 - var1[0]) + sq(var13 - var1[1]) + sq(var19 - var1[2]) > var7) {
                  var5 += var0.at(var15, var12, var16);
               }
            }
         }
      }

      return var5;
   }

   private static double sq(double var0) {
      return var0 * var0;
   }

   record i(double x, double y, double z, double fresh, double seconds) {
      double score() {
         return this.fresh / (this.seconds + this.fresh / 9.0 + 12.0);
      }
   }

   final class j {
      final int goal;
      final float[] togo;
      final int[] next;

      j(int var2, float[] var3, int[] var4) {
         this.goal = var2;
         this.togo = var3;
         this.next = var4;
      }

      double togo(double var1, double var3, double var5) {
         int var7 = s.this.near(var1, var3, var5);
         return var7 < 0 ? Double.POSITIVE_INFINITY : this.togo[var7];
      }

      void ahead(int var1, int var2, double[] var3) {
         int var4 = var1;

         for (int var5 = 0; var5 < var2 && this.next[var4] >= 0; var5++) {
            var4 = this.next[var4];
         }

         s.this.middle(var4, var3);
      }

      List<double[]> way(double var1, double var3, double var5, int var7) {
         ArrayList var8 = new ArrayList();
         int var9 = s.this.near(var1, var3, var5);

         for (int var10 = 0; var10 < var7 && var9 >= 0; var10++) {
            double[] var11 = new double[3];
            s.this.middle(var9, var11);
            var8.add(var11);
            var9 = this.next[var9];
         }

         return var8;
      }

      s map() {
         return s.this;
      }
   }

   interface m {
      double at(int var1, int var2, int var3);
   }

   private static final class r {
      int[] nodes = new int[4096];
      float[] keys = new float[4096];
      int size;

      void push(int var1, float var2) {
         if (this.size == this.nodes.length) {
            this.nodes = Arrays.copyOf(this.nodes, this.size * 2);
            this.keys = Arrays.copyOf(this.keys, this.size * 2);
         }

         int var3 = this.size++;

         while (var3 > 0) {
            int var4 = var3 - 1 >> 1;
            if (this.keys[var4] <= var2) {
               break;
            }

            this.nodes[var3] = this.nodes[var4];
            this.keys[var3] = this.keys[var4];
            var3 = var4;
         }

         this.nodes[var3] = var1;
         this.keys[var3] = var2;
      }

      int pop() {
         int var1 = this.nodes[0];
         int var2 = this.nodes[--this.size];
         float var3 = this.keys[this.size];
         int var4 = 0;

         while (true) {
            int var5 = 2 * var4 + 1;
            if (var5 >= this.size) {
               break;
            }

            if (var5 + 1 < this.size && this.keys[var5 + 1] < this.keys[var5]) {
               var5++;
            }

            if (this.keys[var5] >= var3) {
               break;
            }

            this.nodes[var4] = this.nodes[var5];
            this.keys[var4] = this.keys[var5];
            var4 = var5;
         }

         this.nodes[var4] = var2;
         this.keys[var4] = var3;
         return var1;
      }
   }

   record v(int cube, double ticks, double gain) {
   }

   private interface x {
      void at(int var1, float var2, int var3);
   }
}
