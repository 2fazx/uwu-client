package dev.uwuclient.ot;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class l {
   static final double LOOK_SECONDS = 4.0;
   static final double REACH = 9.5;
   static final double WINDOW = 45.0;
   static final double SPOT = 2.5;
   static final double MIN_ANGLE = 18.0;
   static final int MOBS = 3;
   public static final double LEVEL = 0.7;
   static final double HEIGHT = 1.2;
   private final Map<Integer, double[]> looks = new HashMap<>();
   private final ArrayDeque<double[]> crossings = new ArrayDeque<>();
   private final List<double[]> reported = new ArrayList<>();

   public void visit() {
      this.looks.clear();
      this.crossings.clear();
      this.reported.clear();
   }

   public m look(int var1, double var2, double var4, double var6, float var8, float var9, double var10) {
      if (Math.abs(var9) < 0.7) {
         this.looks.remove(var1);
         return null;
      } else {
         double var12 = Math.toRadians(var8);
         double var14 = -Math.sin(var12);
         double var16 = Math.cos(var12);
         double[] var18 = new double[]{var2, var4, var6, var14, var16, var10, var1, Math.tan(Math.toRadians(var9))};
         Iterator var19 = this.looks.entrySet().iterator();

         while (var19.hasNext()) {
            Entry var20 = (Entry)var19.next();
            double[] var21 = (double[])var20.getValue();
            if (var10 - var21[5] > 4.0) {
               var19.remove();
            } else if ((Integer)var20.getKey() != var1) {
               double[] var22 = cross(var18, var21);
               if (var22 != null) {
                  this.crossings.addLast(new double[]{var22[0], var22[1], var22[2], var10, var1, ((Integer)var20.getKey()).intValue()});
               }
            }
         }

         this.looks.put(var1, var18);

         while (!this.crossings.isEmpty() && ((double[])this.crossings.peekFirst())[3] < var10 - 45.0) {
            this.crossings.pollFirst();
         }

         return this.spot(var10);
      }
   }

   public void forget(int var1) {
      this.looks.remove(var1);
   }

   public static double[] cross(double[] var0, double[] var1) {
      double var2 = var0[0];
      double var4 = var0[2];
      double var6 = var0[3];
      double var8 = var0[4];
      double var10 = var1[0];
      double var12 = var1[2];
      double var14 = var1[3];
      double var16 = var1[4];
      double var18 = var6 * var16 - var8 * var14;
      double var20 = Math.abs(var18);
      if (var20 < Math.sin(Math.toRadians(18.0))) {
         return null;
      } else {
         double var22 = var10 - var2;
         double var24 = var12 - var4;
         double var26 = (var22 * var16 - var24 * var14) / var18;
         double var28 = (var22 * var8 - var24 * var6) / var18;
         if (!(var26 < 0.8) && !(var28 < 0.8) && !(var26 > 9.5) && !(var28 > 9.5)) {
            double var30 = (var0[1] + var1[1]) / 2.0;
            if (var0.length > 7 && var1.length > 7) {
               double var32 = var0[1] - var0[7] * var26;
               double var34 = var1[1] - var1[7] * var28;
               if (Math.abs(var32 - var34) > 1.2) {
                  return null;
               }

               var30 = (var32 + var34) / 2.0;
            }

            return new double[]{var2 + var6 * var26, var4 + var8 * var26, var30};
         } else {
            return null;
         }
      }
   }

   private m spot(double var1) {
      double[] var3 = this.crossings.peekLast();
      if (var3 == null) {
         return null;
      } else {
         double var4 = 0.0;
         double var6 = 0.0;
         double var8 = 0.0;
         int var10 = 0;
         HashSet var11 = new HashSet();

         for (double[] var13 : this.crossings) {
            if (Math.hypot(var13[0] - var3[0], var13[1] - var3[1]) <= 2.5) {
               var4 += var13[0];
               var6 += var13[1];
               var8 += var13[2];
               var10++;
               var11.add((int)var13[4]);
               var11.add((int)var13[5]);
            }
         }

         if (var11.size() >= 3 && var10 >= 3) {
            double var20 = var4 / var10;
            double var14 = var6 / var10;
            double var16 = var8 / var10;

            for (double[] var19 : this.reported) {
               if (Math.hypot(var19[0] - var20, var19[1] - var14) <= 5.0 && var1 - var19[2] < 20.0) {
                  return null;
               }
            }

            this.reported.add(new double[]{var20, var14, var1});
            if (this.reported.size() > 64) {
               this.reported.removeFirst();
            }

            return new m(
               m.l.GAZE, (int)Math.floor(var20), (int)Math.floor(var16 - 1.62 + 0.25), (int)Math.floor(var14), 0, 3.0, var1, var11.size() + " mobs stare"
            );
         } else {
            return null;
         }
      }
   }

   public int crossings() {
      return this.crossings.size();
   }
}
