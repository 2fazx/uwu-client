package dev.uwuclient.o5;

import dev.uwuclient.h.h;
import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2902.class_2903;

final class j {
   private static final int SIDES = 16;
   private static final double[] HEIGHTS = new double[]{6.0, 9.0, 13.0};
   private static final double SLOPE = Math.tan(Math.toRadians(13.0));
   private static final double TURN_RADIUS = 5.0;
   private static final double LINE_ROOM = 0.35;
   private static final double ESCAPE_ROOM = 0.2;
   private static final double TURN_SPACE = 0.6;
   private static final double BODY = 0.6;
   private static final double GLIDE_EYE = 0.4;
   static final j.g STRAIGHT = new j.g(-40.0F, 0.0F);
   static final j.g[] ESCAPES = new j.g[]{
      STRAIGHT, new j.g(-62.0F, 0.0F), new j.g(-42.0F, 55.0F), new j.g(-42.0F, -55.0F), new j.g(-50.0F, 100.0F), new j.g(-50.0F, -100.0F)
   };
   private static final int ESCAPE_TICKS = 10;
   private static final double STAB_BEFORE = 4.0;
   private static final double STAB_PITCH = 16.5;
   private static final double STAB_SPEED = 1.75;

   private j() {
   }

   static j.c find(class_638 var0, class_746 var1, class_243 var2, class_243 var3, double var4, p.d var6) {
      double var7 = Math.atan2(var3.field_1350, var3.field_1352);
      j.c var9 = null;

      for (double var13 : HEIGHTS) {
         double var15 = Math.max(var4, var13 / SLOPE);

         for (int var17 = 0; var17 < 16; var17++) {
            int var18 = (var17 + 1) / 2 * (var17 % 2 == 0 ? 1 : -1);
            double var19 = var7 + var18 * (Math.PI / 8);
            class_243 var21 = new class_243(Math.cos(var19), 0.0, Math.sin(var19));
            j.g var22 = clear(var0, var1, var2, var21, var13, var15, var6);
            if (var22 != null) {
               j.c var23 = new j.c(var21, var13, var15, var22, true);
               if (reachable(var0, var1, var23.start(var2))) {
                  return var23;
               }

               if (var9 == null) {
                  var9 = new j.c(var21, var13, var15, var22, false);
               }
            }
         }

         if (var9 != null) {
            return var9;
         }
      }

      return null;
   }

   private static j.g clear(class_638 var0, class_746 var1, class_243 var2, class_243 var3, double var4, double var6, p.d var8) {
      class_243 var9 = new class_243(var2.field_1352 + var3.field_1352 * var6, var2.field_1351 + var4, var2.field_1350 + var3.field_1350 * var6);
      class_243 var10 = var9.method_1031(0.0, 0.4, 0.0);
      class_243 var11 = var2.method_1020(var10);
      double var12 = var11.method_1033();
      class_243 var14 = var11.method_1021(1.0 / var12);

      for (double var15 = 0.0; var15 <= var12 - 1.0; var15 += 0.8) {
         if (!room(var0, var1, var10.method_1019(var14.method_1021(var15)), 0.35)) {
            return null;
         }
      }

      for (int var19 = 0; var19 < 8; var19++) {
         double var16 = var19 * Math.PI / 4.0;
         class_243 var18 = var9.method_1031(Math.cos(var16) * 5.0, 0.4, Math.sin(var16) * 5.0);
         if (!room(var0, var1, var18, 0.6)) {
            return null;
         }
      }

      if (!room(var0, var1, var9.method_1031(0.0, 0.4, 0.0), 0.6)) {
         return null;
      } else {
         for (j.g var22 : ESCAPES) {
            if (escapes(var0, var1, var2, var14, var22, p.d.EARLY) && escapes(var0, var1, var2, var14, var22, var8)) {
               return var22;
            }
         }

         return null;
      }
   }

   private static boolean escapes(class_638 var0, class_746 var1, class_243 var2, class_243 var3, j.g var4, p.d var5) {
      double var6 = Math.max(1.0E-6, Math.sqrt(var3.field_1352 * var3.field_1352 + var3.field_1350 * var3.field_1350));
      double var8 = var3.field_1352 / var6;
      double var10 = var3.field_1350 / var6;
      double var12 = Math.max(-var3.field_1351 / var6, Math.tan(Math.toRadians(16.5)));
      class_243 var14 = new class_243(var2.field_1352 - var8 * 4.0, var2.field_1351 + var12 * 4.0, var2.field_1350 - var10 * 4.0);
      class_243 var15 = new class_243(var8, -var12, var10).method_1029();
      double[] var16 = h.state(var14.method_1023(0.0, 0.4, 0.0), var15.method_1021(1.75));
      float var17 = (float)(class_3532.method_15349(var15.field_1350, var15.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
      float var18 = (float)(-(Math.asin(class_3532.method_15350(var15.field_1351, -1.0, 1.0)) * 180.0F / (float)Math.PI));
      float var19 = var17;
      float var20 = var18;
      double var21 = 0.3;

      for (int var23 = 1; var23 <= var5.line() + 10; var23++) {
         if (var23 > var5.line()) {
            double var24 = var5.quick() ? 1.0 : turned(var23 - var5.line());
            var19 = (float)(var17 + var4.turn() * var24);
            var20 = (float)(var18 + (var4.pitch() - var18) * var24);
         }

         boolean var26 = var23 <= 2 || var4.steered() && var23 >= var5.rocket();
         h.glide(var16, var19, var20, var26);
         class_238 var25 = new class_238(var16[0] - var21, var16[1], var16[2] - var21, var16[0] + var21, var16[1] + 0.6, var16[2] + var21).method_1014(0.2);
         if (!var0.method_52569(var1, var25)) {
            return false;
         }
      }

      return true;
   }

   static double turned(int var0) {
      double var1 = B2.m18() * 0.05 * Math.max(0, var0);
      return 1.0 - (1.0 + var1) * Math.exp(-var1);
   }

   private static boolean reachable(class_638 var0, class_746 var1, class_243 var2) {
      class_243 var3 = var1.method_73189().method_1031(0.0, 0.3, 0.0);
      class_243 var4 = var2.method_1031(0.0, 0.3, 0.0);
      double var5 = var3.method_1022(var4);
      class_243 var7 = var4.method_1020(var3).method_1021(1.0 / Math.max(1.0E-6, var5));

      for (double var8 = 1.5; var8 <= var5; var8++) {
         if (!room(var0, var1, var3.method_1019(var7.method_1021(var8)), 0.35)) {
            return false;
         }
      }

      return true;
   }

   private static boolean room(class_638 var0, class_746 var1, class_243 var2, double var3) {
      double var5 = 0.3;
      double var7 = var2.field_1351 - 0.4;
      class_238 var9 = new class_238(var2.field_1352 - var5, var7, var2.field_1350 - var5, var2.field_1352 + var5, var7 + 0.6, var2.field_1350 + var5)
         .method_1014(var3);
      return var0.method_52569(var1, var9);
   }

   static double clearHeight(class_638 var0, class_243 var1, class_243 var2, double var3) {
      double var5 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350);
      double var7 = var5 < 1.0E-6 ? 0.0 : var2.field_1352 / var5;
      double var9 = var5 < 1.0E-6 ? 0.0 : var2.field_1350 / var5;
      int var11 = Integer.MIN_VALUE;

      for (double var12 = 0.0; var12 <= var3; var12++) {
         int var14 = class_3532.method_15357(var1.field_1352 + var7 * var12);
         int var15 = class_3532.method_15357(var1.field_1350 + var9 * var12);
         var11 = Math.max(var11, var0.method_8624(class_2903.field_13197, var14, var15));
      }

      return var11 + 2.5;
   }

   record c(class_243 out, double height, double length, j.g escape, boolean reachable) {
      class_243 start(class_243 var1) {
         return new class_243(
            var1.field_1352 + this.out.field_1352 * this.length, var1.field_1351 + this.height, var1.field_1350 + this.out.field_1350 * this.length
         );
      }
   }

   record g(float pitch, float turn) {
      boolean steered() {
         return this.turn != 0.0F || this.pitch < j.STRAIGHT.pitch;
      }
   }
}
