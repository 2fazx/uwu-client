package dev.uwuclient.qe;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class dv {
   private static final int[][] SIDES = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final double WALK = 4.4;
   private static final double JUMP = 5.0;
   private static final double FALL = 2.0;
   private static final double SWIM = 10.0;
   private static final double SINK = 36.0;
   private static final double DEEP = 9.0;
   private static final double WADE = 18.0;
   private static final double WET = 90.0;
   private static final double HOT = 45.0;
   private static final double LOOSE_ABOVE = 14.0;
   private static final double CLOSE = 5.0;
   private static final double TURN = 13.0;
   private static final double STOOP = 10.0;
   private static final double AXE = 6.0;
   private static final double HURT = 20.0;
   private static final double NO = 1.0E9;
   private static final double MOST = 540.0;
   private static final byte UNREAD = -1;
   private static final byte UP = (byte)dv.d.UP.ordinal();
   private static final int LAVA_1 = 1;
   private static final int LAVA_X = 2;
   private static final int LAVA_Z = 4;
   private static final int WATER_1 = 8;
   private static final int WATER_X = 16;
   private static final int WATER_Z = 32;
   private static final int READ = 64;
   private static final int KEEP_X = 128;
   private static final int KEEP_Z = 256;
   private final q space;
   private final q raw = this::at;
   private final q then = this::now;
   private final dv.f options;
   private final int x0;
   private final int y0;
   private final int z0;
   private final int sx;
   private final int sy;
   private final int sz;
   private final byte[] blocks;
   private final short[] near;
   private final float[] cost;
   private final int[] from;
   private final byte[] how;
   private final boolean[] closed;
   private final byte[] cut;
   private static final int OVER = 1;
   private static final int UNDER = 2;
   private static final int OWN = 3;
   private static final int FEET = 4;
   private static final int HEAD = 8;
   private static final int TOP = 12;
   private static final int NEXT = 12;
   private static final int ALONG_X = 16;
   private static final int MEMORY = 10;
   private final int[] wayX = new int[11];
   private final int[] wayY = new int[11];
   private final int[] wayZ = new int[11];
   private final byte[] wayHow = new byte[10];
   private final byte[] wayCut = new byte[10];
   private int way;
   private boolean water;
   private boolean slow;
   private final byte[] runs;
   private final short[] stands;
   private static final int RUNS = 8;
   private int[] heap = new int[4096];
   private float[] keys = new float[4096];
   private int heaped;
   private int climbCut;

   private dv(q var1, dv.f var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.space = var1;
      this.options = var2;
      this.x0 = var3;
      this.y0 = var4;
      this.z0 = var5;
      this.sx = var6 - var3 + 1;
      this.sy = var7 - var4 + 1;
      this.sz = var8 - var5 + 1;
      int var9 = this.sx * this.sy * this.sz;
      this.blocks = new byte[var9];
      Arrays.fill(this.blocks, (byte)-1);
      this.near = new short[var9];
      this.cost = new float[var9];
      Arrays.fill(this.cost, Float.POSITIVE_INFINITY);
      this.from = new int[var9];
      this.how = new byte[var9];
      this.closed = new boolean[var9];
      this.cut = new byte[var9];
      this.runs = new byte[var9];
      this.stands = new short[var9];
   }

   static dv.m to(q var0, dv.f var1, int var2, int var3, int var4, final int var5, final int var6, final int var7, final int var8) {
      int var9 = var1.reach();
      final double var10 = var1.drill() && var3 < 0 && var6 < 0 ? 9.0 : 4.4;
      return search(
         var0,
         var1,
         var2,
         var3,
         var4,
         Math.min(var2, var5) - var9,
         Math.min(var4, var7) - var9,
         Math.max(var2, var5) + var9,
         Math.max(var4, var7) + var9,
         new dv.o() {
            @Override
            public boolean done(int var1, int var2x, int var3x) {
               return Math.abs(var1 - var5) + Math.abs(var3x - var7) <= var8 && Math.abs(var2x - var6) <= var8;
            }

            @Override
            public double ahead(int var1, int var2x, int var3x) {
               return Math.max(0, Math.abs(var1 - var5) + Math.abs(var3x - var7) - var8) * var10 + Math.max(0, Math.abs(var2x - var6) - var8) * 2.0;
            }
         }
      );
   }

   static dv.m down(q var0, dv.f var1, int var2, int var3, int var4, final int var5) {
      int var6 = var1.reach();
      final double var7 = Math.min(var1.drill() ? var1.dig() / 2.0 : var1.dig(), 4.4) + 2.0;
      dv.o var9 = new dv.o() {
         @Override
         public boolean done(int var1, int var2x, int var3x) {
            return var2x <= var5;
         }

         @Override
         public double ahead(int var1, int var2x, int var3x) {
            return Math.max(0, var2x - var5) * var7;
         }
      };
      if (!var1.drill() && var6 > 0 && var3 > var5 && var5 >= var1.lowest() && solidShaft(var0, var2, var3, var4, var5)) {
         dv.m var10 = search(var0, var1, var2, var3, var4, var2, var4, var2, var4, var9);
         if (var10.reached()) {
            return var10;
         }
      }

      return search(var0, var1, var2, var3, var4, var2 - var6, var4 - var6, var2 + var6, var4 + var6, var9);
   }

   private static boolean solidShaft(q var0, int var1, int var2, int var3, int var4) {
      for (int var5 = var2 - 1; var5 >= var4 - 1; var5--) {
         if (var0.at(var1, var5, var3) != 1) {
            return false;
         }

         for (int[] var9 : SIDES) {
            if (var0.at(var1 + var9[0], var5, var3 + var9[1]) != 1) {
               return false;
            }
         }
      }

      return true;
   }

   static dv.m search(q var0, dv.f var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, dv.o var9) {
      int var10 = Math.max(var3, var1.highest()) + 4;
      int var11 = Math.min(var3, var1.lowest()) - 5;
      return new dv(var0, var1, var5 - 3, var11, var6 - 3, var7 + 3, var10, var8 + 3).run(var2, var3, var4, var9);
   }

   private dv.m run(int var1, int var2, int var3, dv.o var4) {
      int var5 = this.index(var1, var2, var3);
      this.cost[var5] = 0.0F;
      this.from[var5] = -1;
      this.push(var5, (float)var4.ahead(var1, var2, var3));
      int var6 = var5;
      int var7 = 0;
      double var8 = var4.ahead(var1, var2, var3);

      while (this.heaped > 0 && var7 < this.options.maxNodes()) {
         int var10 = this.pop();
         if (!this.closed[var10]) {
            this.closed[var10] = true;
            var7++;
            int var11 = var10 % this.sx + this.x0;
            int var12 = var10 / this.sx % this.sz + this.z0;
            int var13 = var10 / (this.sx * this.sz) + this.y0;
            if (var4.done(var11, var13, var12)) {
               return this.plan(var10, true);
            }

            double var14 = var4.ahead(var11, var13, var12);
            if (var14 < var8 - 0.001 || var14 < var8 + 0.001 && this.cost[var10] < this.cost[var6]) {
               var8 = var14;
               var6 = var10;
            }

            this.spread(var10, var11, var13, var12, var4);
         }
      }

      return this.plan(var6, false);
   }

   private void spread(int var1, int var2, int var3, int var4, dv.o var5) {
      double var6 = this.cost[var1];
      this.remember(var1);
      boolean var8 = this.options.drill();
      boolean var9 = this.at(var2, var3, var4) == 8;
      boolean var10 = this.way > 0 && this.wayCut[0] != 0;
      boolean var11 = var10 && (this.wayCut[0] & 16) != 0;
      boolean var12 = this.soak(var1, var2, var3, var4);
      this.slow = var12;
      if (var9) {
         if (this.at(var2, var3 + 1, var4) == 8 && wet(this.now(var2, var3 + 2, var4)) && var3 + 1 <= this.options.highest()) {
            this.offer(var1, var2, var3 + 1, var4, var6 + 10.0, dv.d.SWIM, 0, var5);
         }

         if (this.at(var2, var3 - 1, var4) == 8 && var3 - 1 >= this.options.lowest()) {
            this.offer(var1, var2, var3 - 1, var4, var6 + 36.0, dv.d.SWIM, 0, var5);
         }
      }

      for (int[] var16 : SIDES) {
         int var17 = var2 + var16[0];
         int var18 = var4 + var16[1];
         if (var17 >= this.x0 + 3 && var18 >= this.z0 + 3 && var17 <= this.x0 + this.sx - 4 && var18 <= this.z0 + this.sz - 4) {
            boolean var19 = var16[0] != 0;
            int var20 = var19 ? 16 : 0;
            double var21 = (var10 && var11 != var19 ? 13.0 : 0.0) + (var12 && !var9 ? 18.0 : 0.0);
            byte var23 = this.now(var17, var3 + 1, var18);
            byte var24 = this.now(var17, var3, var18);
            byte var25 = this.now(var17, var3 - 1, var18);
            if (var9 && var24 == 8 && wet(var23)) {
               this.offer(var1, var17, var3, var18, var6 + 10.0 + this.heat(var17, var3, var18), dv.d.SWIM, 0, var5);
            }

            if (var3 + 1 <= this.options.highest() && this.carries(var24, var17, var3, var18)) {
               double var26 = this.climb(var2, var3, var4, var17, var18, var19);
               if (var26 < 540.0) {
                  this.offer(var1, var17, var3 + 1, var18, var6 + 5.0 + 4.4 + var26 + var21 + this.heat(var17, var3 + 1, var18), dv.d.UP, this.climbCut, var5);
               }
            }

            int var31 = 0;
            if (var8 && q.diggable(var24) && q.diggable(var25)) {
               double var27 = this.open(var17, var3, var18, var19) + (shut(var23) ? 1.0E9 : (q.solid(var23) ? 0.0 : this.open(var17, var3 + 1, var18, var19)));
               this.edge(var1, var17, var3, var18, var6 + var27 + var21 + 10.0 + (var12 ? 1.0E9 : this.flood(var17, var3, var18, var19)), 1, 4 | var20, var5);
               if (!q.solid(var23)) {
                  continue;
               }
            }

            double var32;
            if (var8 && q.solid(var23)) {
               var32 = this.open(var17, var3 + 1, var18, var19) + (shut(var24) ? 1.0E9 : (q.solid(var24) ? 0.0 : this.open(var17, var3, var18, var19)));
               var31 = 8 | var20;
            } else {
               var32 = this.open(var17, var3 + 1, var18, var19) + this.open(var17, var3, var18, var19);
               if (var8 && q.solid(var24)) {
                  var31 = 4 | var20;
                  var32 += 10.0;
               }
            }

            if (!(var32 >= 540.0)) {
               var32 += var21;
               if (this.carries(var25, var17, var3 - 1, var18)) {
                  this.offer(var1, var17, var3, var18, var6 + 4.4 + var32 + this.heat(var17, var3, var18), dv.d.WALK, var31, var5);
               } else {
                  double var29 = var31 == 0 ? 0.0 : (var12 ? 1.0E9 : this.flood(var17, (var31 & 12) == 8 ? var3 + 1 : var3, var18, var19));
                  this.edge(var1, var17, var3, var18, var6 + var32 + var29, 0, var31, var5);
               }
            }
         }
      }

      if (!var12 && var3 - 1 >= this.options.lowest() && q.diggable(this.now(var2, var3 - 1, var4))) {
         if (!var8) {
            this.hole(var1, var2, var3, var4, var6 + this.open(var2, var3 - 1, var4, false) + this.flood(var2, var3 - 1, var4, false), 1, 0, var5);
            return;
         }

         this.hole(
            var1, var2, var3, var4, var6 + this.open(var2, var3 - 1, var4, var11) + this.flood(var2, var3 - 1, var4, var11), 2, 2 | (var11 ? 16 : 0), var5
         );
         this.hole(
            var1,
            var2,
            var3,
            var4,
            var6 + this.open(var2, var3 - 1, var4, !var11) + this.flood(var2, var3 - 1, var4, !var11) + (var10 ? 13.0 : 0.0),
            2,
            2 | (var11 ? 0 : 16),
            var5
         );
      }
   }

   private double flood(int var1, int var2, int var3, boolean var4) {
      return (this.near(var1, var2, var3) & this.wetSides(var4)) != 0 ? 1.0E9 : 0.0;
   }

   private int wetSides(boolean var1) {
      return !this.options.drill() ? 8 : (a.odd ? 48 : (var1 ? 16 : 32));
   }

   private boolean soak(int var1, int var2, int var3, int var4) {
      if (!this.water) {
         return false;
      } else {
         int var5 = 0;
         int var6 = var3;
         if (this.at(var2, var3, var4) != 8 && this.at(var2, var3 + 1, var4) != 8) {
            if (this.from[var1] >= 0) {
               int var7 = this.from[var1];
               int var8 = var7 % this.sx + this.x0;
               int var9 = var7 / this.sx % this.sz + this.z0;
               int var10 = var7 / (this.sx * this.sz) + this.y0;
               byte var11 = this.runs[var7];
               short var12 = this.stands[var7];
               if (var11 > 0 && var3 < var10) {
                  var5 = 8;
                  var6 = Math.min(var12, var10 + 2);
               } else if (var11 > 1 && var12 >= var3) {
                  var5 = var11 - 1;
                  var6 = Math.min(var12, var3 + 2);
               }

               byte var13 = this.cut[var1];
               int var14 = var13 & 3;
               int var15 = (var13 & 12) >> 2;
               int var16 = this.wetSides((var13 & 16) != 0);
               if (!this.options.drill()) {
                  for (int var17 = var3; var17 <= Math.max(var3, var10) + 1; var17++) {
                     if (q.diggable(this.at(var2, var17, var4)) && (this.near(var2, var17, var4) & var16) != 0) {
                        var5 = 8;
                        var6 = Math.max(var6, var17);
                     }
                  }
               }

               if (var15 != 0 && (this.near(var2, var10 + var15 - 1, var4) & var16) != 0) {
                  var5 = 8;
                  var6 = Math.max(var6, var10 + var15);
               }

               int var18 = var14 == 1 ? var10 + 2 : var10 - 1;
               if (var14 != 0 && (this.near(var8, var18, var9) & var16) != 0) {
                  var5 = 8;
                  var6 = Math.max(var6, var18 + 1);
               }
            }
         } else {
            var5 = 8;

            while (var6 < var3 + 40 && this.at(var2, var6 + 1, var4) == 8) {
               var6++;
            }
         }

         this.runs[var1] = (byte)var5;
         this.stands[var1] = (short)var6;
         return var5 > 0;
      }
   }

   private void edge(int var1, int var2, int var3, int var4, double var5, int var7, int var8, dv.o var9) {
      if (!(var5 - this.cost[var1] >= 540.0)) {
         int var10 = this.fall(var2, var3 - 1, var4, var7, this.options.maxDrop());
         if (var10 > 0 && var3 - var10 >= this.options.lowest()) {
            this.offer(var1, var2, var3 - var10, var4, var5 + 4.4 + 2.0 * var10 + hurt(var10) + this.heat(var2, var3 - var10, var4), dv.d.DROP, var8, var9);
         }
      }
   }

   private void hole(int var1, int var2, int var3, int var4, double var5, int var7, int var8, dv.o var9) {
      if (!(var5 - this.cost[var1] >= 540.0)) {
         int var10 = this.fall(var2, var3 - 1, var4, var7, this.options.maxDrop() + 1);
         if (var10 > 0 && var3 - var10 >= this.options.lowest()) {
            this.offer(var1, var2, var3 - var10, var4, var5 + 2.0 * var10 + hurt(var10) + this.heat(var2, var3 - var10, var4), dv.d.DIG_DOWN, var8, var9);
         }
      }
   }

   private static double hurt(int var0) {
      return var0 > 3 ? 20.0 * (var0 - 3) : 0.0;
   }

   private boolean carries(byte var1, int var2, int var3, int var4) {
      return q.solid(var1) && var1 != 5 && var1 != 4 && (var1 != 3 || q.holds(this.then, var2, var3, var4));
   }

   private static boolean shut(byte var0) {
      return var0 == 6 || var0 == 7;
   }

   private static boolean wet(byte var0) {
      return var0 == 8 || var0 == 0;
   }

   private int fall(int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = 1; var6 <= var5; var6++) {
         byte var7 = this.now(var1, var2 - var6 + 1, var3);
         byte var8 = this.now(var1, var2 - var6, var3);
         if (var7 != 0 && (var6 > var4 || !q.diggable(var7))) {
            return -1;
         }

         if (q.solid(var8) && (var6 >= var4 || !q.diggable(var8))) {
            return this.carries(var8, var1, var2 - var6, var3) ? var6 : -1;
         }
      }

      return -1;
   }

   private double climb(int var1, int var2, int var3, int var4, int var5, boolean var6) {
      byte var7 = this.now(var1, var2 + 2, var3);
      byte var8 = this.now(var4, var2 + 2, var5);
      byte var9 = this.now(var4, var2 + 1, var5);
      double var10 = this.open(var1, var2 + 2, var3, var6);
      this.climbCut = 0;
      if (!this.options.drill()) {
         return var10 + this.open(var4, var2 + 2, var5, var6) + this.open(var4, var2 + 1, var5, var6);
      } else {
         int var12 = var6 ? 16 : 0;
         if (q.solid(var7)) {
            if ((this.near(var1, var2 + 2, var3) & 6) != 0) {
               return 1.0E9;
            }

            this.climbCut = 1 | var12;
         }

         if (q.solid(var8)) {
            this.climbCut |= 12 | var12;
            return var10 + this.open(var4, var2 + 2, var5, var6) + (shut(var9) ? 1.0E9 : (q.solid(var9) ? 0.0 : this.open(var4, var2 + 1, var5, var6)));
         } else {
            return q.solid(var9) ? 1.0E9 : var10 + this.open(var4, var2 + 2, var5, var6) + this.open(var4, var2 + 1, var5, var6);
         }
      }
   }

   private void remember(int var1) {
      int var2 = 0;
      int var3 = var1;

      while (true) {
         this.wayX[var2] = var3 % this.sx + this.x0;
         this.wayZ[var2] = var3 / this.sx % this.sz + this.z0;
         this.wayY[var2] = var3 / (this.sx * this.sz) + this.y0;
         if (var2 == 10 || this.from[var3] < 0) {
            this.way = var2;
            return;
         }

         this.wayHow[var2] = this.how[var3];
         this.wayCut[var2] = this.cut[var3];
         var3 = this.from[var3];
         var2++;
      }
   }

   private byte now(int var1, int var2, int var3) {
      byte var4 = this.at(var1, var2, var3);
      return q.diggable(var4) && this.opened(var1, var2, var3) ? 0 : var4;
   }

   private boolean opened(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < this.way; var4++) {
         int var5 = this.wayX[var4];
         int var6 = this.wayZ[var4];
         if (Math.abs(var1 - var5) <= 2 && Math.abs(var3 - var6) <= 2) {
            int var7 = this.wayY[var4];
            int var8 = this.wayX[var4 + 1];
            int var9 = this.wayY[var4 + 1];
            int var10 = this.wayZ[var4 + 1];
            if (var1 == var5 && var3 == var6 && var2 >= var7 && var2 <= Math.max(var7, var9) + 1
               || var1 == var8 && var3 == var10 && var2 == var9 + 2 && this.wayHow[var4] == UP) {
               return true;
            }

            int var11 = this.wayCut[var4] & 3;
            int var12 = (this.wayCut[var4] & 12) >> 2;
            boolean var13 = (this.wayCut[var4] & 16) != 0;
            if (var11 != 0 && a.takes(var8, var11 == 1 ? var9 + 2 : var9 - 1, var10, var13, var1, var2, var3)
               || var12 != 0 && a.takes(var5, var9 + var12 - 1, var6, var13, var1, var2, var3)) {
               return true;
            }
         }
      }

      return false;
   }

   private double open(int var1, int var2, int var3, boolean var4) {
      byte var5 = this.now(var1, var2, var3);
      if (var5 == 0) {
         return 0.0;
      } else if (!q.diggable(var5)) {
         return var5 == 8 ? 180.0 : 1.0E9;
      } else {
         int var6 = this.near(var1, var2, var3);
         boolean var7 = this.options.drill();
         if ((var6 & (!var7 ? 1 : (a.odd ? 390 : (var4 ? 130 : 260)))) != 0) {
            return 1.0E9;
         } else {
            double var8 = this.options.dig() * (this.slow ? 5.0 : 1.0) * (var5 != 2 && var5 != 5 ? 1.0 : 6.0);
            if (var7 && (var6 & 6) != 0) {
               var8 += 5.0;
            }

            if ((var6 & (!var7 ? 8 : (var4 ? 16 : 32))) != 0) {
               var8 += 90.0;
            }

            if (this.at(var1, var2 + 1, var3) == 3 || var7 && this.at(var1, var2 + 2, var3) == 3) {
               var8 += 14.0;
            }

            return var8;
         }
      }
   }

   private double heat(int var1, int var2, int var3) {
      return (this.near(var1, var2, var3) & 1) != 0 ? 45.0 : 0.0;
   }

   private void offer(int var1, int var2, int var3, int var4, double var5, dv.d var7, int var8, dv.o var9) {
      if (var3 >= this.y0 + 3 && var3 <= this.y0 + this.sy - 4) {
         int var10 = this.index(var2, var3, var4);
         if (!this.closed[var10] && var5 < this.cost[var10] - 1.0E-4) {
            this.cost[var10] = (float)var5;
            this.from[var10] = var1;
            this.how[var10] = (byte)var7.ordinal();
            this.cut[var10] = (byte)var8;
            this.push(var10, (float)(var5 + var9.ahead(var2, var3, var4)));
         }
      }
   }

   private dv.m plan(int var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      int var4 = var1;

      while (var4 >= 0) {
         int var5 = this.from[var4];
         boolean var6 = this.cut[var4] != 0 ? (this.cut[var4] & 16) != 0 : var5 >= 0 && var4 % this.sx != var5 % this.sx;
         var3.add(
            new dv.i(
               var4 % this.sx + this.x0,
               var4 / (this.sx * this.sz) + this.y0,
               var4 / this.sx % this.sz + this.z0,
               var5 < 0 ? dv.d.START : ((dv.d[])EnumValues.values(dv.d.class))[this.how[var4]],
               var6
            )
         );
         var4 = this.from[var4];
      }

      Collections.reverse(var3);
      return new dv.m(List.copyOf(var3), this.cost[var1], var2);
   }

   private int index(int var1, int var2, int var3) {
      return ((var2 - this.y0) * this.sz + (var3 - this.z0)) * this.sx + (var1 - this.x0);
   }

   private byte at(int var1, int var2, int var3) {
      if (var1 >= this.x0 && var2 >= this.y0 && var3 >= this.z0 && var1 < this.x0 + this.sx && var2 < this.y0 + this.sy && var3 < this.z0 + this.sz) {
         int var4 = this.index(var1, var2, var3);
         byte var5 = this.blocks[var4];
         if (var5 == -1) {
            var5 = this.blocks[var4] = this.space.at(var1, var2, var3);
            this.water |= var5 == 8;
         }

         return var5;
      } else {
         return this.space.at(var1, var2, var3);
      }
   }

   private int near(int var1, int var2, int var3) {
      int var4 = this.index(var1, var2, var3);
      int var5 = this.near[var4];
      if (var5 != 0) {
         return var5;
      } else {
         var5 = 64;

         for (int var6 = -2; var6 <= 2; var6++) {
            for (int var7 = -2; var7 <= 2; var7++) {
               for (int var8 = -2; var8 <= 2; var8++) {
                  byte var9 = this.at(var1 + var8, var2 + var6, var3 + var7);
                  if (var9 == 8 || var9 == 9) {
                     boolean var10 = Math.abs(var8) <= 1;
                     boolean var11 = Math.abs(var7) <= 1;
                     int var12 = (var10 && var11 && Math.abs(var6) <= 1 ? 1 : 0) | (var10 ? 2 : 0) | (var11 ? 4 : 0);
                     var5 |= var9 == 9 ? var12 : var12 * 8;
                  }
               }
            }
         }

         for (int var16 = -1; var16 <= 1; var16++) {
            var5 |= around(q.hangs(this.raw, var1, var2 + 2, var3 + var16), 2) | around(q.hangs(this.raw, var1 + var16, var2 + 2, var3), 4);
         }

         var5 |= around(q.hangs(this.raw, var1, var2 + 1, var3), 1);
         var5 |= (q.takes(this.raw, var1, var2, var3, true, true) ? 128 : 0) | (q.takes(this.raw, var1, var2, var3, true, false) ? 256 : 0);
         this.near[var4] = (short)var5;
         return var5;
      }
   }

   private static int around(byte var0, int var1) {
      return var0 == 9 ? var1 : (var0 == 8 ? var1 * 8 : 0);
   }

   private void push(int var1, float var2) {
      if (this.heaped == this.heap.length) {
         this.heap = Arrays.copyOf(this.heap, this.heaped * 2);
         this.keys = Arrays.copyOf(this.keys, this.heaped * 2);
      }

      int var3 = this.heaped++;

      while (var3 > 0) {
         int var4 = var3 - 1 >> 1;
         if (this.keys[var4] <= var2) {
            break;
         }

         this.heap[var3] = this.heap[var4];
         this.keys[var3] = this.keys[var4];
         var3 = var4;
      }

      this.heap[var3] = var1;
      this.keys[var3] = var2;
   }

   private int pop() {
      int var1 = this.heap[0];
      int var2 = this.heap[--this.heaped];
      float var3 = this.keys[this.heaped];
      int var4 = 0;

      while (true) {
         int var5 = 2 * var4 + 1;
         if (var5 >= this.heaped) {
            break;
         }

         if (var5 + 1 < this.heaped && this.keys[var5 + 1] < this.keys[var5]) {
            var5++;
         }

         if (this.keys[var5] >= var3) {
            break;
         }

         this.heap[var4] = this.heap[var5];
         this.keys[var4] = this.keys[var5];
         var4 = var5;
      }

      this.heap[var4] = var2;
      this.keys[var4] = var3;
      return var1;
   }

   static boolean floods(q var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      int var6 = !var4 || var5 && !a.odd ? 1 : 2;
      int var7 = !var4 || !var5 && !a.odd ? 1 : 2;
      int var8 = var4 ? 2 : 1;

      for (int var9 = -var8; var9 <= var8; var9++) {
         for (int var10 = -var7; var10 <= var7; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               if (var0.at(var1 + var11, var2 + var9, var3 + var10) == 8) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   static boolean safeToOpen(q var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      if (q.takes(var0, var1, var2, var3, var4, var5)) {
         return false;
      } else {
         int var6 = !var4 || var5 && !a.odd ? 1 : 2;
         int var7 = !var4 || !var5 && !a.odd ? 1 : 2;
         int var8 = var4 ? 2 : 1;

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var7; var10 <= var7; var10++) {
               for (int var11 = -var6; var11 <= var6; var11++) {
                  if (var0.at(var1 + var11, var2 + var9, var3 + var10) == 9) {
                     return false;
                  }
               }
            }
         }

         if (!var4) {
            return q.hangs(var0, var1, var2 + 1, var3) != 9;
         } else {
            for (int var12 = -1; var12 <= 1; var12++) {
               if ((var5 || a.odd) && q.hangs(var0, var1, var2 + 2, var3 + var12) == 9 || (!var5 || a.odd) && q.hangs(var0, var1 + var12, var2 + 2, var3) == 9) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   static enum d {
      START,
      WALK,
      UP,
      DROP,
      DIG_DOWN,
      SWIM;
   }

   record f(boolean drill, double dig, int maxDrop, int lowest, int highest, int reach, int maxNodes) {
   }

   record i(int x, int y, int z, dv.d move, boolean alongX) {
   }

   record m(List<dv.i> steps, double ticks, boolean reached) {
      dv.i last() {
         return this.steps.get(this.steps.size() - 1);
      }
   }

   interface o {
      boolean done(int var1, int var2, int var3);

      double ahead(int var1, int var2, int var3);
   }
}
