package dev.uwuclient.h;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class h {
   public static final double GRAVITY = 0.08;
   public static final double DRAG_Y = 0.98F;
   public static final double DRAG_XZ = 0.91F;
   public static final double AIR_PUSH = 0.02F;
   public static final double AIR_PUSH_SPRINT = 0.026F;
   public static final int HORIZON = 160;

   private h() {
   }

   public static double[] state(class_243 var0, class_243 var1) {
      return new double[]{var0.field_1352, var0.field_1351, var0.field_1350, var1.field_1352, var1.field_1351, var1.field_1350};
   }

   public static void fall(double[] var0, double var1, double var3) {
      var0[3] += var1;
      var0[5] += var3;
      var0[0] += var0[3];
      var0[1] += var0[4];
      var0[2] += var0[5];
      var0[4] = (var0[4] - 0.08) * 0.98F;
      var0[3] *= 0.91F;
      var0[5] *= 0.91F;
   }

   public static void glide(double[] var0, float var1, float var2, boolean var3) {
      class_243 var4 = direction(var1, var2);
      double var5 = var2 * (float) (Math.PI / 180.0);
      double var7 = Math.sqrt(var4.field_1352 * var4.field_1352 + var4.field_1350 * var4.field_1350);
      double var9 = Math.sqrt(var0[3] * var0[3] + var0[5] * var0[5]);
      double var11 = class_3532.method_33723(Math.cos(var5));
      var0[4] += 0.08 * (-1.0 + var11 * 0.75);
      if (var0[4] < 0.0 && var7 > 0.0) {
         double var13 = var0[4] * -0.1 * var11;
         var0[3] += var4.field_1352 * var13 / var7;
         var0[4] += var13;
         var0[5] += var4.field_1350 * var13 / var7;
      }

      if (var5 < 0.0 && var7 > 0.0) {
         double var15 = var9 * -class_3532.method_15374((float)var5) * 0.04;
         var0[3] += -var4.field_1352 * var15 / var7;
         var0[4] += var15 * 3.2;
         var0[5] += -var4.field_1350 * var15 / var7;
      }

      if (var7 > 0.0) {
         var0[3] += (var4.field_1352 / var7 * var9 - var0[3]) * 0.1;
         var0[5] += (var4.field_1350 / var7 * var9 - var0[5]) * 0.1;
      }

      var0[3] *= 0.99F;
      var0[4] *= 0.98F;
      var0[5] *= 0.99F;
      var0[0] += var0[3];
      var0[1] += var0[4];
      var0[2] += var0[5];
      if (var3) {
         push(var0, var4);
      }
   }

   public static void push(double[] var0, class_243 var1) {
      var0[3] += var1.field_1352 * 0.1 + (var1.field_1352 * 1.5 - var0[3]) * 0.5;
      var0[4] += var1.field_1351 * 0.1 + (var1.field_1351 * 1.5 - var0[4]) * 0.5;
      var0[5] += var1.field_1350 * 0.1 + (var1.field_1350 * 1.5 - var0[5]) * 0.5;
   }

   public static class_243 direction(float var0, float var1) {
      float var2 = var1 * (float) (Math.PI / 180.0);
      float var3 = -var0 * (float) (Math.PI / 180.0);
      float var4 = class_3532.method_15362(var2);
      return new class_243(class_3532.method_15374(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
   }

   public static h.m drop(double[] var0, double var1, double var3, int var5, float var6, float var7, boolean var8) {
      double[] var9 = (double[])var0.clone();
      double var10 = var9[1];
      int var12 = 0;

      for (int var13 = 1; var13 <= 160; var13++) {
         if (var13 <= var5) {
            glide(var9, var6, var7, var8);
         } else {
            fall(var9, 0.0, 0.0);
         }

         if (var9[1] > var10) {
            var10 = var9[1];
            var12 = var13;
         }

         if (var9[4] < 0.0 && var9[1] + var1 <= var3) {
            return new h.m(var10, var12, var13, var9[0], var9[2], var9[1], Math.sqrt(var9[3] * var9[3] + var9[5] * var9[5]));
         }
      }

      return new h.m(var10, var12, 160, var9[0], var9[2], var9[1], Math.sqrt(var9[3] * var9[3] + var9[5] * var9[5]));
   }

   public static int ticksToFloor(double var0, double var2, double var4) {
      for (int var6 = 1; var6 <= 160; var6++) {
         var0 += var2;
         var2 = (var2 - 0.08) * 0.98F;
         if (var0 <= var4) {
            return var6;
         }
      }

      return 160;
   }

   public static double heightAfter(double var0, double var2, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         var0 += var2;
         var2 = (var2 - 0.08) * 0.98F;
      }

      return var0;
   }

   public static double motionAfter(double var0, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var0;
   }

   public static double rise(double var0) {
      double var2 = 0.0;

      while (var0 > 0.0) {
         var2 += var0;
         var0 = (var0 - 0.08) * 0.98F;
      }

      return var2;
   }

   public static double reach(int var0, boolean var1) {
      double var2 = var1 ? 0.026F : 0.02F;
      double var4 = 0.0;
      double var6 = 0.0;

      for (int var8 = 0; var8 < var0; var8++) {
         var4 += var2;
         var6 += var4;
         var4 *= 0.91F;
      }

      return var6;
   }

   public record m(double apex, int apexTick, int ticks, double x, double z, double y, double speed) {
   }
}
