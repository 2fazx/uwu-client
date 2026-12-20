package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class v {
   private static final int[] TURNS = new int[]{0, 45, -45};
   private int last = -2;
   private double x;
   private double z;
   private float heading;
   private float view;

   void reset() {
      this.last = -2;
   }

   void tick(class_746 var1, q var2, int var3, double var4) {
      double var6 = var1.method_23317();
      double var8 = var1.method_23321();
      if (var3 != this.last + 1) {
         this.x = var6;
         this.z = var8;
         class_243 var10 = var1.method_18798();
         this.view = var1.method_36454();
         this.heading = var10.method_37267() > 0.035 ? (float)Math.toDegrees(Math.atan2(-var10.field_1352, var10.field_1350)) : this.view;
      }

      this.last = var3;
      boolean var12 = var1.method_24828() && !var1.method_5799() && !var1.method_5771() && !var1.method_6101();
      if (var12) {
         step(var1, var2, this.x, this.z, var4, this.heading, 1.0);
      } else {
         B2.m13(false, false, false, false, var1.method_5799(), false);
      }

      float var11 = class_3532.method_15393(this.heading - this.view);
      this.view = this.view + class_3532.method_15363(var11, -4.5F, 4.5F);
      B2.m16(this.view, class_3532.method_16439(0.08F, var1.method_36455(), 9.0F));
   }

   static void step(class_746 var0, q var1, double var2, double var4, double var6, float var8, double var9) {
      class_243 var11 = forward(var1, var0.method_73189(), var0.method_18798(), var0.method_36454(), var2, var4, var6, var8, var9);
      if (var11 != null) {
         dz.walk(var0, var11.field_1352, var11.field_1350, false, false);
      } else {
         B2.m13(false, false, false, false, false, false);
      }
   }

   static class_243 forward(q var0, class_243 var1, class_243 var2, float var3, double var4, double var6, double var8, float var10, double var11) {
      int var13 = class_3532.method_15357(var1.field_1351 + 0.1);
      double var14 = Math.toRadians(var10);

      for (int var19 : TURNS) {
         float var20 = var10 + var19;
         double var21 = Math.toRadians(var3 + 45.0 * Math.round(class_3532.method_15393(var20 - var3) / 45.0F));
         double var23 = -Math.sin(var21) * var11 + var2.field_1352 * 1.2;
         double var25 = Math.cos(var21) * var11 + var2.field_1350 * 1.2;
         if (!(var25 * Math.cos(var14) - var23 * Math.sin(var14) <= 0.0)
            && Math.hypot(var1.field_1352 + var23 - var4, var1.field_1350 + var25 - var6) <= var8
            && clear(var0, var1.field_1352, var13, var1.field_1350, var23, var25)) {
            return var1.method_1031(var23, 0.0, var25);
         }
      }

      return null;
   }

   static boolean clear(q var0, double var1, int var3, double var4, double var6, double var8) {
      int var10 = Math.max(1, (int)Math.ceil(Math.hypot(var6, var8) * 6.0));
      double var11 = var1;
      double var13 = var4;

      for (int var15 = 1; var15 <= var10; var15++) {
         double var16 = var1 + var6 * var15 / var10;
         double var18 = var4 + var8 * var15 / var10;

         for (int var20 = class_3532.method_15357(Math.min(var11, var16) - 0.31); var20 <= class_3532.method_15357(Math.max(var11, var16) + 0.31); var20++) {
            for (int var21 = class_3532.method_15357(Math.min(var13, var18) - 0.31); var21 <= class_3532.method_15357(Math.max(var13, var18) + 0.31); var21++) {
               byte var22 = var0.at(var20, var3 - 1, var21);
               if (var0.at(var20, var3, var21) != 0 || var0.at(var20, var3 + 1, var21) != 0 || var22 == 5 || !q.holds(var0, var20, var3 - 1, var21)) {
                  return false;
               }
            }
         }

         var11 = var16;
         var13 = var18;
      }

      return true;
   }
}
