package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class d6 {
   static final byte UNKNOWN = 0;
   static final byte OPEN = 1;
   static final byte THIN = 2;
   static final byte FULL = 3;
   static final byte WET = 8;
   static final byte CUBE = 16;
   private static final float WIDE = 78.0F;
   private static final float CALM = 58.0F;
   private static final double ASPECT = 1.7777777777777777;
   private static final double ROUND = 15.0;
   private static final int THINGS = 56;
   private static final int CELLS = 900;
   private static final int BEST = 26;
   private static final int PARTS = 4;
   private static final double ALSO = 6.0;
   private static final double FAR = 40.0;
   private static final double LEAST_TALL = 4.6;
   private static final double LEAST_FOV = 22.0;

   private d6() {
   }

   static List<d6.l> find(d6.w var0, List<d6.o> var1, double var2, double var4, double var6) {
      ArrayList<d6.o> var8 = new ArrayList<>(var1);
      var8.removeIf(var1x -> !shows(var0, var1x));
      ArrayList<d6.l> var9 = new ArrayList<>();
      double var10 = 0.0;

      for (int var12 = 0; var12 < 4; var12++) {
         double[] var13 = new double[]{var2, var4, var6};
         List<d6.o> var14 = pick(var8, var13);
         double var15 = 0.0;

         for (d6.o var18 : var14) {
            var15 += var18.worth;
         }

         if (var14.isEmpty() || !var9.isEmpty() && var15 < Math.min(6.0, var10 * 0.35)) {
            break;
         }

         List<d6.l> var19 = round(var0, var14, var15, var13);
         if (var9.isEmpty()) {
            var9.addAll(var19);
            var10 = var15;
         } else if (!var19.isEmpty()) {
            if (var9.size() > 1) {
               var9.removeLast();
            }

            var9.add((d6.l)var19.getFirst());
            break;
         }

         var8.removeIf(var1x -> away(var1x, var13) < 15.0);
      }

      return var9;
   }

   private static boolean shows(d6.w var0, d6.o var1) {
      byte var2 = var0.at(var1.x, var1.y, var1.z);
      return (var2 & 7) != 3 && (var2 & 16) == 0
         || bare(var0, var1.x + 1, var1.y, var1.z)
         || bare(var0, var1.x - 1, var1.y, var1.z)
         || bare(var0, var1.x, var1.y + 1, var1.z)
         || bare(var0, var1.x, var1.y - 1, var1.z)
         || bare(var0, var1.x, var1.y, var1.z + 1)
         || bare(var0, var1.x, var1.y, var1.z - 1);
   }

   private static boolean bare(d6.w var0, int var1, int var2, int var3) {
      byte var4 = var0.at(var1, var2, var3);
      return var4 != 0 && (var4 & 7) != 3;
   }

   private static List<d6.l> round(d6.w var0, List<d6.o> var1, double var2, double[] var4) {
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      int var7 = floor(var4[0]);
      int var8 = floor(var4[1]);
      int var9 = floor(var4[2]);
      ArrayList var10 = new ArrayList();

      for (int var11 = -7; var11 <= 8; var11++) {
         for (int var12 = -14; var12 <= 14; var12++) {
            for (int var13 = -14; var13 <= 14; var13++) {
               if (var0.at(var7 + var13, var8 + var11, var9 + var12) == 1) {
                  var10.add(new int[]{var7 + var13, var8 + var11, var9 + var12});
               }
            }
         }
      }

      int var33 = Math.max(1, (var10.size() + 900 - 1) / 900);

      for (int var34 = 0; var34 < var10.size(); var34 += var33) {
         int[] var37 = (int[])var10.get(var34);
         add(var5, look(var0, var1, var2, var37[0] + 0.5, var37[1] + 0.5, var37[2] + 0.5, 78.0F, true));
      }

      for (int var35 = 0; var35 < 24; var35++) {
         for (double var16 : new double[]{18.0, 28.0, 40.0, 54.0}) {
            for (double var21 : new double[]{8.0, 11.0, 14.0, 18.0, 22.0}) {
               double var23 = Math.toRadians(var35 * 15.0);
               double var25 = Math.toRadians(var16);
               double var27 = var4[0] + Math.cos(var23) * Math.cos(var25) * var21;
               double var29 = var4[1] + Math.sin(var25) * var21;
               double var31 = var4[2] + Math.sin(var23) * Math.cos(var25) * var21;
               if ((var0.at(floor(var27), floor(var29), floor(var31)) & 7) == 3) {
                  add(var6, look(var0, var1, var2, var27, var29, var31, 58.0F, false));
               }
            }
         }
      }

      d6.l var36 = closer(var0, var1, best(var0, var5));
      d6.l var39 = closer(var0, var1, best(var0, var6));
      ArrayList var40 = new ArrayList();
      if (var36 != null && var39 != null) {
         d6.l var41 = var36.score >= var39.score ? var36 : var39;
         d6.l var42 = var41 == var36 ? var39 : var36;
         var40.add(var41);
         if (var42.score > var41.score * 0.45 && var42.share > 0.2) {
            var40.add(var42);
         }
      } else if (var36 != null || var39 != null) {
         var40.add(var36 != null ? var36 : var39);
      }

      return var40;
   }

   private static void add(List<d6.l> var0, d6.l var1) {
      if (var1 != null) {
         var0.add(var1);
      }
   }

   private static List<d6.o> pick(List<d6.o> var0, double[] var1) {
      ArrayList<d6.o> var2 = new ArrayList<>();

      for (d6.o var4 : var0) {
         if (away(var4, var1) < 26.0) {
            var2.add(var4);
         }
      }

      if (var2.isEmpty()) {
         return var2;
      } else {
         int var22 = Math.max(1, var2.size() / 400);
         d6.o var23 = null;
         double var5 = -1.0;

         for (int var7 = 0; var7 < var2.size(); var7 += var22) {
            d6.o var8 = (d6.o)var2.get(var7);
            double var9 = 0.0;

            for (int var11 = 0; var11 < var2.size(); var11 += var22) {
               d6.o var12 = (d6.o)var2.get(var11);
               double var13 = Math.pow(var8.x - var12.x, 2.0) + Math.pow(var8.y - var12.y, 2.0) * 2.0 + Math.pow(var8.z - var12.z, 2.0);
               var9 += var12.worth * Math.exp(-var13 / 72.0);
            }

            if (var9 > var5) {
               var5 = var9;
               var23 = var8;
            }
         }

         double[] var24 = new double[]{var23.x + 0.5, var23.y + 0.5, var23.z + 0.5};
         double var25 = 0.0;
         double var10 = 0.0;
         double var26 = 0.0;
         double var14 = 0.0;

         for (d6.o var17 : var2) {
            double var18 = away(var17, var24);
            if (var18 < 10.0) {
               double var20 = var17.worth * (1.2 - var18 / 10.0);
               var25 += (var17.x + 0.5) * var20;
               var10 += (var17.y + 0.5) * var20;
               var26 += (var17.z + 0.5) * var20;
               var14 += var20;
            }
         }

         var1[0] = var25 / var14;
         var1[1] = var10 / var14;
         var1[2] = var26 / var14;
         ArrayList var27 = new ArrayList<>(
            var2.stream()
               .filter(var1x -> away(var1x, var1) < 15.0)
               .map(var1x -> new d6.o(var1x.x, var1x.y, var1x.z, var1x.worth * (1.15 - away(var1x, var1) / 15.0)))
               .toList()
         );
         var27.sort(Comparator.<d6.o>comparingDouble(var0x -> var0x.worth).reversed());
         return var27.size() > 56 ? new ArrayList<>(var27.subList(0, 56)) : var27;
      }
   }

   private static double away(d6.o var0, double[] var1) {
      return Math.sqrt(Math.pow(var0.x + 0.5 - var1[0], 2.0) + Math.pow(var0.y + 0.5 - var1[1], 2.0) + Math.pow(var0.z + 0.5 - var1[2], 2.0));
   }

   private static d6.l look(d6.w var0, List<d6.o> var1, double var2, double var4, double var6, double var8, float var10, boolean var11) {
      double var12 = 0.0;
      double var14 = 0.0;
      double var16 = 0.0;
      double var18 = 0.0;
      double[] var20 = new double[var1.size()];

      for (int var21 = 0; var21 < var20.length; var21++) {
         d6.o var22 = (d6.o)var1.get(var21);
         double var23 = var22.x + 0.5 - var4;
         double var25 = var22.y + 0.5 - var6;
         double var27 = var22.z + 0.5 - var8;
         double var29 = Math.sqrt(var23 * var23 + var25 * var25 + var27 * var27);
         if (!(var29 < 1.6) && !(var29 > 40.0) && sees(var0, var4, var6, var8, var22)) {
            var20[var21] = var22.worth * Math.max(0.3, Math.min(1.0, 1.3 - var29 / 30.0));
            var12 += var23 / var29 * var20[var21];
            var14 += var25 / var29 * var20[var21];
            var16 += var27 / var29 * var20[var21];
            var18 += var20[var21];
         }
      }

      double var50 = Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
      if (!(var18 <= var2 * 0.03) && !(var50 < 1.0E-6)) {
         double var51 = Math.atan2(-var12, var16);
         double var52 = -Math.asin(var14 / var50);
         double var53 = Math.tan(Math.toRadians(var10 / 2.0));
         double var54 = var53 * 1.7777777777777777;
         double[] var31 = forward(var51, var52);
         double[] var32 = new double[]{-Math.cos(var51), 0.0, -Math.sin(var51)};
         double[] var33 = cross(var32, var31);
         double var34 = 0.0;

         for (int var36 = 0; var36 < var20.length; var36++) {
            if (var20[var36] > 0.0) {
               d6.o var37 = (d6.o)var1.get(var36);
               double var38 = var37.x + 0.5 - var4;
               double var40 = var37.y + 0.5 - var6;
               double var42 = var37.z + 0.5 - var8;
               double var44 = var38 * var31[0] + var40 * var31[1] + var42 * var31[2];
               if (var44 > 0.5) {
                  double var46 = Math.abs(var38 * var32[0] + var40 * var32[1] + var42 * var32[2]) / var44 / var54;
                  double var48 = Math.abs(var38 * var33[0] + var40 * var33[1] + var42 * var33[2]) / var44 / var53;
                  var34 += var46 < 0.94 && var48 < 0.92 ? var20[var36] * (1.0 - 0.3 * Math.max(var46, var48)) : 0.0;
               }
            }
         }

         double var55 = var34 / var2;
         double var56 = Math.toDegrees(var52);
         double var57 = var56 > 6.0 && var56 < 46.0 ? 0.07 : (!(var56 < -12.0) && !(var56 > 62.0) ? 0.0 : -0.08);
         return new d6.l(var4, var6, var8, (float)Math.toDegrees(var51), (float)var56, var10, var55, var55 + var57, var11);
      } else {
         return null;
      }
   }

   private static d6.l best(d6.w var0, List<d6.l> var1) {
      var1.sort(Comparator.comparingDouble(d6.l::score).reversed());
      d6.l var2 = null;

      for (d6.l var4 : var1.subList(0, Math.min(26, var1.size()))) {
         double var5 = Math.tan(Math.toRadians(var4.fov / 2.0));
         double var7 = var5 * 1.7777777777777777;
         double var9 = Math.toRadians(var4.yaw);
         double var11 = Math.toRadians(var4.pitch);
         double[] var13 = forward(var9, var11);
         double[] var14 = new double[]{-Math.cos(var9), 0.0, -Math.sin(var9)};
         double[] var15 = cross(var14, var13);
         int var16 = 0;
         int var17 = 0;
         int var18 = 0;
         double var19 = 0.0;

         for (int var21 = -4; var21 <= 4; var21++) {
            for (int var22 = -2; var22 <= 2; var22++) {
               double var23 = var21 / 4.5 * var7;
               double var25 = var22 / 2.5 * var5;
               double var27 = var13[0] + var14[0] * var23 + var15[0] * var25;
               double var29 = var13[1] + var14[1] * var23 + var15[1] * var25;
               double var31 = var13[2] + var14[2] * var23 + var15[2] * var25;
               double var33 = depth(var0, var4.x, var4.y, var4.z, var27, var29, var31);
               var18++;
               var16 += var33 < 1.5 ? 1 : 0;
               var17 += var33 >= 40.0 ? 1 : 0;
               var19 += Math.min(var33, 12.0) / 12.0;
            }
         }

         double var35 = (double)var16 / var18;
         double var36 = (double)var17 / var18;
         double var37 = var4.score - var35 * 0.7 + (var4.inside ? var19 / var18 * 0.25 - var36 * 0.15 : 0.12 - Math.max(0.0, var36 - 0.3) * 0.5);
         if (var2 == null || var37 > var2.score) {
            var2 = new d6.l(var4.x, var4.y, var4.z, var4.yaw, var4.pitch, var4.fov, var4.share, var37, var4.inside);
         }
      }

      return var2;
   }

   private static d6.l closer(d6.w var0, List<d6.o> var1, d6.l var2) {
      if (var2 == null) {
         return null;
      } else {
         double var3 = Math.tan(Math.toRadians(var2.fov / 2.0));
         double var5 = Math.toRadians(var2.yaw);
         double var7 = Math.toRadians(var2.pitch);
         double var9 = 0.0;
         double var11 = 0.0;
         double var13 = 0.0;
         double var15 = 0.0;
         double[] var17 = forward(var5, var7);
         double[] var18 = new double[]{-Math.cos(var5), 0.0, -Math.sin(var5)};
         double[] var19 = cross(var18, var17);

         for (d6.o var21 : var1) {
            double var22 = var21.x + 0.5 - var2.x;
            double var24 = var21.y + 0.5 - var2.y;
            double var26 = var21.z + 0.5 - var2.z;
            double var28 = var22 * var17[0] + var24 * var17[1] + var26 * var17[2];
            if (!(var28 < 1.0) && !(var21.worth < var9 * 0.25) && sees(var0, var2.x, var2.y, var2.z, var21)) {
               double var30 = Math.abs(var22 * var18[0] + var24 * var18[1] + var26 * var18[2]) / var28 / 1.7777777777777777;
               double var32 = Math.abs(var22 * var19[0] + var24 * var19[1] + var26 * var19[2]) / var28;
               double var34 = 0.8 / var28;
               if (var30 < var3 && var32 < var3) {
                  var9 = Math.max(var9, var21.worth);
                  var11 = Math.max(var11, Math.max((var30 + var34 / 1.7777777777777777) / 0.9, (var32 + var34) / 0.86));
                  var13 += var28 * var21.worth;
                  var15 += var21.worth;
               }
            }
         }

         if (var15 <= 0.0) {
            return var2;
         } else {
            double var36 = Math.max(var11, 2.3 / (var13 / var15));
            return var36 >= var3
               ? var2
               : new d6.l(
                  var2.x,
                  var2.y,
                  var2.z,
                  var2.yaw,
                  var2.pitch,
                  (float)Math.max(22.0, Math.toDegrees(Math.atan(var36)) * 2.0),
                  var2.share,
                  var2.score,
                  var2.inside
               );
         }
      }
   }

   private static double[] forward(double var0, double var2) {
      return new double[]{-Math.sin(var0) * Math.cos(var2), -Math.sin(var2), Math.cos(var0) * Math.cos(var2)};
   }

   private static double[] cross(double[] var0, double[] var1) {
      return new double[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   static boolean sees(d6.w var0, double var1, double var3, double var5, d6.o var7) {
      d6.r var8 = new d6.r(var1, var3, var5, var7.x + 0.5 - var1, var7.y + 0.5 - var3, var7.z + 0.5 - var5);
      boolean var9 = (var0.at(var8.x, var8.y, var8.z) & 7) == 3;

      for (int var10 = 0; var10 < 160; var10++) {
         var8.next();
         byte var11 = var0.at(var8.x, var8.y, var8.z);
         boolean var12 = (var11 & 7) == 3;
         if (var8.x == var7.x && var8.y == var7.y && var8.z == var7.z) {
            return !var12 && (var11 & 16) == 0 || !var9;
         }

         if (var12 && !var9) {
            return false;
         }

         var9 = var12;
      }

      return false;
   }

   private static double depth(d6.w var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
      d6.r var15 = new d6.r(var1, var3, var5, var7 / var13, var9 / var13, var11 / var13);
      boolean var16 = (var0.at(var15.x, var15.y, var15.z) & 7) == 3;

      while (true) {
         var15.next();
         if (var15.far >= 40.0) {
            return 40.0;
         }

         byte var17 = var0.at(var15.x, var15.y, var15.z);
         if (var17 == 0) {
            return 40.0;
         }

         boolean var18 = (var17 & 7) == 3;
         if (var18 && !var16) {
            return var15.far;
         }

         var16 = var18;
      }
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   public record l(double x, double y, double z, float yaw, float pitch, float fov, double share, double score, boolean inside) {
   }

   record o(int x, int y, int z, double worth) {
   }

   private static final class r {
      private final int sx;
      private final int sy;
      private final int sz;
      private final double stepX;
      private final double stepY;
      private final double stepZ;
      private double nextX;
      private double nextY;
      private double nextZ;
      int x;
      int y;
      int z;
      double far;

      r(double var1, double var3, double var5, double var7, double var9, double var11) {
         this.x = d6.floor(var1);
         this.y = d6.floor(var3);
         this.z = d6.floor(var5);
         this.sx = var7 > 0.0 ? 1 : -1;
         this.sy = var9 > 0.0 ? 1 : -1;
         this.sz = var11 > 0.0 ? 1 : -1;
         this.stepX = var7 == 0.0 ? 1.0E9 : 1.0 / Math.abs(var7);
         this.stepY = var9 == 0.0 ? 1.0E9 : 1.0 / Math.abs(var9);
         this.stepZ = var11 == 0.0 ? 1.0E9 : 1.0 / Math.abs(var11);
         this.nextX = (var7 > 0.0 ? this.x + 1 - var1 : var1 - this.x) * this.stepX;
         this.nextY = (var9 > 0.0 ? this.y + 1 - var3 : var3 - this.y) * this.stepY;
         this.nextZ = (var11 > 0.0 ? this.z + 1 - var5 : var5 - this.z) * this.stepZ;
      }

      void next() {
         if (this.nextX <= this.nextY && this.nextX <= this.nextZ) {
            this.far = this.nextX;
            this.nextX = this.nextX + this.stepX;
            this.x = this.x + this.sx;
         } else if (this.nextY <= this.nextZ) {
            this.far = this.nextY;
            this.nextY = this.nextY + this.stepY;
            this.y = this.y + this.sy;
         } else {
            this.far = this.nextZ;
            this.nextZ = this.nextZ + this.stepZ;
            this.z = this.z + this.sz;
         }
      }
   }

   interface w {
      byte at(int var1, int var2, int var3);
   }
}
