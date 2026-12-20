package dev.uwuclient.ot;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class o {
   static final int LEAST_REACH = 3;
   static final int MOST_REACH = 8;
   static final double MOST_NEAR = 0.8;
   static final double MOST_OF_RING = 0.6;
   static final int REACHED = 2;
   static final int COMPANY = 4;
   static final int AROUND = 5;
   static final double ONE_SHOW = 1.5;
   static final int MAX_SHOWS = 60;
   static final int LOG_BELOW = 24;
   static final int MAX_SIGHTS = 60;
   static final int MAX_CHUNKS = 200000;
   static final int MAX_SIDE = 512;
   private static final int HANDS = 6;
   static final int CUBE = 4;
   static final int CUBES = 64;
   static final int MOST_AROUND = 40;
   private static final int SHELLS = 10;
   static final int ROOM = 12;
   static final double MOST_OF_SHELL = 0.6;
   private static final int LEAST_SHELL = 8;
   private static final double OUTER = 0.25;
   private static final int LATELY = 512;
   static final int MARGIN = 4;
   static final int MOST_CUBES = 58;
   static final int GREW = 4;
   static final int PIECES = 3;
   private static final int HARDLY = 204;
   private static final int WHOLESALE = 12;
   private static final int WHOLE_FOR_PART = 3;
   private static final int WIDTH = 19;
   private static final int[][] RINGS = rings();
   private final int layers;
   private final int all;
   private final Map<Long, o.f> chunks = new HashMap<>();
   private final List<o.t> shows = new ArrayList<>();
   private final List<o.e> sights = new ArrayList<>();
   private int meX;
   private int meZ;
   private int meY;
   private double eyeX = Double.NaN;
   private double eyeY = Double.NaN;
   private double eyeZ = Double.NaN;
   private int version;
   private int asAir;
   private int asGround;
   private int pieces;
   private int whole;
   private int partly;
   private final int[] cameOut = new int[10];
   private int reach;
   private int furthest;

   public o(int var1) {
      this.layers = Math.clamp((long)var1, 1, 30);
      this.all = (1 << this.layers) - 1;
   }

   public int version() {
      return this.version;
   }

   public void me(int var1, int var2, int var3) {
      this.meX = var1;
      this.meZ = var2;
      this.meY = var3;
   }

   public void eyes(double var1, double var3, double var5) {
      this.eyeX = var1;
      this.eyeY = var3;
      this.eyeZ = var5;
   }

   public void visit() {
      this.shows.clear();
      this.sights.clear();
      this.furthest = 0;
   }

   public void hidden(boolean var1, int var2) {
      if (var1) {
         this.asAir = Math.min(this.asAir + var2, 1048576);
      } else {
         this.asGround = Math.min(this.asGround + var2, 1048576);
      }
   }

   private int distance(int var1, int var2) {
      return Math.max(Math.abs(var1 - this.meX), Math.abs(var2 - this.meZ));
   }

   void look(int var1, int var2, int var3, r var4, double var5) {
      if (var3 >= 0 && var3 < this.layers) {
         int var7 = 1 << var3;
         boolean var8 = var4.real();
         r.q var9 = var4.thing();
         o.f var10 = this.chunks.get(dev.uwuclient.ot.a.key(var1, var2));
         if (!var8 && var9 == r.q.NOTHING) {
            this.hidden(var4.airy(), 1);
         }

         if (var10 == null) {
            if (!var8 && var9 == r.q.NOTHING) {
               return;
            }

            if (this.chunks.size() >= 200000) {
               this.chunks.clear();
               this.version++;
            }

            var10 = new o.f(this.layers);
            this.chunks.put(dev.uwuclient.ot.a.key(var1, var2), var10);
         }

         long var11 = var8 ? var4.cubes & ~var10.ground[var3] : 0L;
         if ((var10.looks & var7) != 0 && Long.bitCount(var11) >= 4) {
            this.pieces = Math.min(this.pieces + 1, 3);
         }

         this.cameOut(var1, var2, var3, var11);
         var10.ground[var3] = var8 ? var4.cubes : 0L;
         var10.airy = var4.airy() ? var10.airy | var7 : var10.airy & ~var7;
         var10.solid = var8 && var4.count(r.x.AIR) <= 204 ? var10.solid | var7 : var10.solid & ~var7;
         boolean var13 = (var10.things & var7) != 0;
         boolean var14 = (var10.natural & var7) != 0;
         if (var9 == r.q.PLACED) {
            var10.things |= var7;
         } else if (var9 == r.q.NATURAL) {
            var10.things &= ~var7;
            var10.natural |= var7;
         } else if (var8 && this.beside(var1, var2, var3)) {
            var10.things &= ~var7;
         }

         if (var13 != ((var10.things & var7) != 0)) {
            this.version++;
         }

         if ((var9 == r.q.PLACED && !var13 || var9 == r.q.NATURAL && !var14) && this.sights.size() < 60) {
            this.sights.add(new o.e(var5, var1, var2, var3, this.distance(var1, var2), var4.names(), var9 == r.q.NATURAL, var4.nearest));
         }

         if (var8 != ((var10.looks & var7) != 0)) {
            var10.looks ^= var7;
            if (var8) {
               this.log(var1, var2, var3, var5);
               if (this.eyeY < 40.0 && this.away(var1, var2, var3) < 40.0) {
                  boolean var15 = Long.bitCount(var4.cubes) >= 58;
                  this.whole += var15 ? 1 : 0;
                  this.partly += var15 ? 0 : 1;
               }
            }
         }
      }
   }

   private void cameOut(int var1, int var2, int var3, long var4) {
      if (var4 != 0L && this.eyeY < 40.0 && !(this.away(var1, var2, var3) >= 40.0)) {
         int var6 = 0;

         for (int var7 = 0; var7 < 64; var7++) {
            int var8 = (var4 >>> var7 & 1L) == 0L ? 10 : (int)(this.away(var1, var2, var3, var7) / 4.0);
            if (var8 < 10) {
               this.cameOut[var8]++;
            }
         }

         for (int var10 : this.cameOut) {
            var6 += var10;
         }

         for (int var12 = 0; var6 > 512 && var12 < 10; var12++) {
            this.cameOut[var12] = this.cameOut[var12] / 2;
         }
      }
   }

   private int outer() {
      int var1 = 0;
      int var2 = 0;

      for (int var6 : this.cameOut) {
         var1 += var6;
      }

      for (int var7 = 9; var7 >= 0 && var1 >= 8; var7--) {
         var2 += this.cameOut[var7];
         if (var2 >= 0.25 * var1) {
            return (var7 + 1) * 4;
         }
      }

      return 0;
   }

   private boolean beside(int var1, int var2, int var3) {
      return this.distance(var1, var2) <= 1 && this.meY >= top(var3) - 15 - 6 && this.meY <= top(var3) + 6;
   }

   static int top(int var0) {
      return -16 * var0 - 1;
   }

   private void log(int var1, int var2, int var3, double var4) {
      if (this.meY < 24) {
         o.t var6 = null;

         for (int var7 = this.shows.size() - 1; var7 >= 0 && var6 == null; var7--) {
            o.t var8 = this.shows.get(var7);
            if (var8.layer == var3 && var4 - var8.last <= 1.5) {
               var6 = var8;
            }
         }

         if (var6 == null) {
            if (this.shows.size() >= 60) {
               return;
            }

            var6 = new o.t(var4, var3, this.meY);
            this.shows.add(var6);
         }

         int var9 = this.distance(var1, var2);
         var6.last = var4;
         var6.chunks++;
         var6.near = Math.min(var6.near, var9);
         var6.far = Math.max(var6.far, var9);
      }
   }

   public void count(j.x var1) {
      if (this.meY < 0 && !this.chunks.isEmpty() && this.pieces < 3) {
         o.f[] var2 = new o.f[361];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = this.chunks.get(dev.uwuclient.ot.a.key(this.cellX(var3), this.cellZ(var3)));
         }

         for (int var12 = 0; var12 < this.layers && this.meY <= top(var12) + 2; var12++) {
            int var4 = 1 << var12;
            int var5 = reach(var2, var4);
            boolean var6 = var5 > 0;

            while (var6) {
               var6 = false;

               for (int var7 = 3; var7 <= var5; var7++) {
                  for (int var11 : RINGS[var7]) {
                     if (counts(var2, var11, var4) && (var2[var11] != null || var1.at(this.cellX(var11), this.cellZ(var11)))) {
                        if (var2[var11] == null) {
                           var2[var11] = new o.f(this.layers);
                           this.chunks.put(dev.uwuclient.ot.a.key(this.cellX(var11), this.cellZ(var11)), var2[var11]);
                        }

                        var2[var11].shown |= var4;
                        this.version++;
                        var6 = true;
                     }
                  }
               }
            }
         }
      }
   }

   private static int reach(o.f[] var0, int var1) {
      int var2 = 0;

      for (int var3 = 3; var3 <= 8; var2 = var3++) {
         int var4 = 0;

         for (int var8 : RINGS[var3]) {
            var4 += var0[var8] != null && (var0[var8].looks & var1) != 0 ? 1 : 0;
         }

         if (var4 < (var3 == 3 ? 0.8 : 0.6) * RINGS[var3].length) {
            break;
         }
      }

      return var2;
   }

   private static boolean counts(o.f[] var0, int var1, int var2) {
      o.f var3 = var0[var1];
      if (var3 != null && (var3.shown & var2) != 0) {
         return false;
      } else {
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;

         for (byte var7 = -19; var7 <= 19; var7 += 19) {
            for (int var8 = -1; var8 <= 1; var8++) {
               o.f var9 = var0[var1 + var7 + var8];
               if (var7 != 0 || var8 != 0) {
                  var4 += var9 != null && ((var9.looks | var9.shown) & var2) != 0 ? 1 : 0;
                  var5 += var9 != null && (var9.shown & var2) != 0 ? 1 : 0;
                  var6 += var9 != null && (var9.airy & var2) == 0 ? 0 : 1;
               }
            }
         }

         return var3 != null && (var3.looks & var2) != 0 ? var4 >= 4 : (var3 == null || (var3.airy & var2) != 0) && var5 >= 5 && var6 >= 5;
      }
   }

   static boolean within(int var0, int var1, int var2) {
      int var3 = Math.max(0, Math.abs(var0) - 2);
      int var4 = Math.max(0, Math.abs(var1) - 2);
      return Math.max(Math.abs(var0), Math.abs(var1)) <= var2 && var3 * var3 + var4 * var4 < (var2 - 1) * (var2 - 1);
   }

   private static int[][] rings() {
      int[][] var0 = new int[9][];

      for (int var1 = 3; var1 <= 8; var1++) {
         int[] var2 = new int[361];
         int var3 = 0;

         for (int var4 = 0; var4 < var2.length; var4++) {
            int var5 = var4 % 19 - 8 - 1;
            int var6 = var4 / 19 - 8 - 1;
            if (within(var5, var6, var1) && (var1 == 3 || !within(var5, var6, var1 - 1))) {
               var2[var3++] = var4;
            }
         }

         var0[var1] = Arrays.copyOf(var2, var3);
      }

      return var0;
   }

   private int cellX(int var1) {
      return this.meX + var1 % 19 - 8 - 1;
   }

   private int cellZ(int var1) {
      return this.meZ + var1 / 19 - 8 - 1;
   }

   public void around(j.x var1) {
      this.reach = 0;
      if (this.eyeY < 40.0 && !this.chunks.isEmpty() && this.asGround <= this.asAir) {
         int[] var2 = new int[10];
         int[] var3 = new int[10];
         int var4 = (int)Math.floor(this.eyeX) >> 4;
         int var5 = (int)Math.floor(this.eyeZ) >> 4;
         byte var6 = 3;

         for (int var7 = var5 - var6; var7 <= var5 + var6; var7++) {
            for (int var8 = var4 - var6; var8 <= var4 + var6; var8++) {
               o.f var9 = this.chunks.get(dev.uwuclient.ot.a.key(var8, var7));

               for (int var10 = 0; var10 < this.layers; var10++) {
                  if (!(this.away(var8, var7, var10) >= 40.0)) {
                     long var11 = var9 == null ? 0L : var9.ground[var10];

                     for (int var13 = 0; var13 < 64; var13++) {
                        int var14 = (int)(this.away(var8, var7, var10, var13) / 4.0);
                        if (var14 < 10) {
                           var2[var14]++;
                           var3[var14] += (int)(var11 >>> var13 & 1L);
                        }
                     }
                  }
               }
            }
         }

         int var15 = 0;
         int var16 = 0;

         for (int var17 = 3; var17 < 10; var17++) {
            var15 += var2[var17];
            var16 += var3[var17];
            if (var2[var17] >= 8 && var3[var17] >= 0.6 * var2[var17] && var16 >= 0.6 * var15) {
               this.reach = (var17 + 1) * 4;
            }
         }

         this.reach = Math.min(this.reach, this.outer());
         this.furthest = Math.max(this.furthest, this.reach);
         int var18 = this.reach - 4;
         if (var18 > 0) {
            for (int var19 = var5 - var6; var19 <= var5 + var6; var19++) {
               for (int var20 = var4 - var6; var20 <= var4 + var6; var20++) {
                  for (int var12 = 0; var12 < this.layers; var12++) {
                     if (this.away(var20, var19, var12) < this.reach) {
                        this.see(var20, var19, var12, var18, var1);
                     }
                  }
               }
            }
         }
      }
   }

   private void see(int var1, int var2, int var3, int var4, j.x var5) {
      o.f var6 = this.chunks.get(dev.uwuclient.ot.a.key(var1, var2));
      long var7 = var6 == null ? 0L : var6.ground[var3];
      long var9 = 0L;
      long var11 = 0L;

      for (int var13 = 0; var13 < 64; var13++) {
         double var14 = this.away(var1, var2, var3, var13);
         if (var14 <= var4) {
            var9 |= 1L << var13;
            if (var14 <= 12.0 || (var7 >>> var13 & 1L) != 0L) {
               var11 |= 1L << var13;
            }
         }
      }

      int var16 = Long.bitCount(var9 & var7);
      if (var16 >= 8 && var16 * 2 >= Long.bitCount(var9)) {
         var11 = var9;
      }

      if (var6 != null && ((this.wholesale() ? var6.looks : var6.solid) & 1 << var3) != 0) {
         var11 = -1L;
      }

      if (var11 != 0L && (var6 != null || var5.at(var1, var2))) {
         if (var6 == null) {
            var6 = new o.f(this.layers);
            this.chunks.put(dev.uwuclient.ot.a.key(var1, var2), var6);
         }

         var6.seen[var3] = var6.seen[var3] | var11;
         if ((var6.shown & 1 << var3) == 0 && Long.bitCount(var6.seen[var3]) >= 58) {
            var6.shown |= 1 << var3;
            this.version++;
         }
      }
   }

   private boolean wholesale() {
      return this.pieces == 0 && this.whole >= 12 && this.whole >= 3 * this.partly;
   }

   private double away(int var1, int var2, int var3) {
      double var4 = Math.max(0.0, Math.max(var1 * 16 - this.eyeX, this.eyeX - var1 * 16 - 16.0));
      double var6 = Math.max(0.0, Math.max(var2 * 16 - this.eyeZ, this.eyeZ - var2 * 16 - 16.0));
      double var8 = Math.max(0.0, Math.max(-16 * var3 - 16 - this.eyeY, this.eyeY + 16 * var3));
      return Math.sqrt(var4 * var4 + var8 * var8 + var6 * var6);
   }

   private double away(int var1, int var2, int var3, int var4) {
      double var5 = var1 * 16 + (var4 & 3) * 4 + 2 - this.eyeX;
      double var7 = var2 * 16 + (var4 >> 2 & 3) * 4 + 2 - this.eyeZ;
      double var9 = -16 * var3 - 16 + (var4 >> 4) * 4 + 2 - this.eyeY;
      return Math.sqrt(var5 * var5 + var9 * var9 + var7 * var7);
   }

   public int reach() {
      return this.reach;
   }

   public int furthest() {
      return this.furthest;
   }

   public boolean inPieces() {
      return this.pieces >= 3;
   }

   public int[] cameOutAs() {
      return new int[]{this.whole, this.partly};
   }

   public int[] hiddenAs() {
      return new int[]{this.asAir, this.asGround};
   }

   public boolean known(int var1, int var2) {
      return this.chunks.containsKey(dev.uwuclient.ot.a.key(var1, var2));
   }

   public o.a state(int var1, int var2) {
      o.f var3 = this.chunks.get(dev.uwuclient.ot.a.key(var1, var2));
      if (var3 != null && var3.shown != 0 && var3.things == 0) {
         return (var3.shown & this.all) == this.all ? o.a.DONE : o.a.PART;
      } else {
         return o.a.OPEN;
      }
   }

   public boolean things(int var1, int var2, int var3) {
      o.f var4 = this.chunks.get(dev.uwuclient.ot.a.key(var1, var2));
      return var4 != null && var3 >= 0 && (var4.things & 1 << var3) != 0;
   }

   public o.h split(List<dev.uwuclient.ot.f.c> var1) {
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;
      int var5 = Integer.MIN_VALUE;

      for (dev.uwuclient.ot.f.c var7 : var1) {
         var2 = Math.min(var2, var7.minX());
         var3 = Math.min(var3, var7.minZ());
         var4 = Math.max(var4, var7.maxX());
         var5 = Math.max(var5, var7.maxZ());
      }

      if (!var1.isEmpty() && (long)var4 - var2 < 512L && (long)var5 - var3 < 512L) {
         int var16 = var4 - var2 + 1;
         int var17 = var5 - var3 + 1;
         boolean[][] var8 = new boolean[((o.a[])EnumValues.values(o.a.class)).length][var16 * var17];
         int[] var9 = new int[var8.length];

         for (dev.uwuclient.ot.f.c var11 : var1) {
            for (int var12 = var11.minZ(); var12 <= var11.maxZ(); var12++) {
               for (int var13 = var11.minX(); var13 <= var11.maxX(); var13++) {
                  int var14 = this.state(var13, var12).ordinal();
                  int var15 = (var12 - var3) * var16 + var13 - var2;
                  if (!var8[var14][var15]) {
                     var8[var14][var15] = true;
                     var9[var14]++;
                  }
               }
            }
         }

         int var18 = var9[o.a.OPEN.ordinal()];
         int var19 = var9[o.a.PART.ordinal()];
         int var20 = var9[o.a.DONE.ordinal()];
         return var19 + var20 == 0
            ? new o.h(var1, List.of(), List.of(), var18, 0, 0)
            : new o.h(
               dev.uwuclient.ot.f.rects(var8[o.a.OPEN.ordinal()], var16, var17, var2, var3),
               dev.uwuclient.ot.f.rects(var8[o.a.PART.ordinal()], var16, var17, var2, var3),
               dev.uwuclient.ot.f.rects(var8[o.a.DONE.ordinal()], var16, var17, var2, var3),
               var18,
               var19,
               var20
            );
      } else {
         return new o.h(var1, List.of(), List.of(), 0, 0, 0);
      }
   }

   public int chunks(o.a var1) {
      int var2 = 0;

      for (Long var4 : this.chunks.keySet()) {
         if (this.state(dev.uwuclient.ot.a.keyX(var4), dev.uwuclient.ot.a.keyZ(var4)) == var1) {
            var2++;
         }
      }

      return var2;
   }

   public List<o.t> shows() {
      return this.shows;
   }

   public List<o.e> sights() {
      return this.sights;
   }

   public static enum a {
      OPEN,
      PART,
      DONE;
   }

   public record e(double time, int x, int z, int layer, int distance, String what, boolean natural, int blocks) {
   }

   private static final class f {
      int looks;
      int airy = -1;
      int solid;
      int shown;
      int things;
      int natural;
      final long[] ground;
      final long[] seen;

      f(int var1) {
         this.ground = new long[var1];
         this.seen = new long[var1];
      }
   }

   public record h(
      List<dev.uwuclient.ot.f.c> open, List<dev.uwuclient.ot.f.c> part, List<dev.uwuclient.ot.f.c> done, int openChunks, int partChunks, int doneChunks
   ) {
   }

   public static final class t {
      public final double time;
      public final int layer;
      public final int y;
      public int chunks;
      public int near = Integer.MAX_VALUE;
      public int far;
      private double last;

      private t(double var1, int var3, int var4) {
         this.time = var1;
         this.layer = var3;
         this.y = var4;
      }
   }
}
