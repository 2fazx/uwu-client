package dev.uwuclient.o5;

import dev.uwuclient.h.h;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class p {
   static final int HORIZON = 48;
   static final int PULL_UP = 10;
   static final int STAB_PUSH = 2;

   private p() {
   }

   static p.j elytra(
      class_638 var0, class_746 var1, l var2, class_12392 var3, int var4, int var5, double var6, dev.uwuclient.o5.j.g var8, int var9, boolean var10, p.d var11
   ) {
      p.j var12 = fly(var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, p.d.EARLY);
      return var12.safe() && var12.contact() >= 0 ? fly(var0, var1, var2, var3, var4, var5, var6, var8, var9, var10, var11) : var12;
   }

   private static p.j fly(
      class_638 var0, class_746 var1, l var2, class_12392 var3, int var4, int var5, double var6, dev.uwuclient.o5.j.g var8, int var9, boolean var10, p.d var11
   ) {
      double[] var12 = h.state(var1.method_73189(), var1.method_18798());
      double var13 = var1.method_5751();
      double var15 = var1.method_17681() / 2.0;
      double var17 = var1.method_17682();
      float var19 = var1.method_36454();
      class_243 var20 = null;
      int var21 = -1;
      double var22 = 0.0;
      double var24 = 0.0;
      int var26 = -1;
      float var27 = var19;
      float var28 = var1.method_36455();
      float var29 = var19;
      float var30 = var28;

      for (int var31 = 1; var31 <= 48 + var11.line() + 10; var31++) {
         boolean var32 = var21 >= 0 && var31 > var21 + var11.line();
         if (var21 < 0 && var31 > 48 || var32 && var31 > var21 + var11.line() + 10) {
            break;
         }

         double var33 = var12[0];
         double var35 = var12[1];
         double var37 = var12[2];
         class_243 var39 = new class_243(var12[0], var12[1] + var13, var12[2]);
         float var40;
         float var41;
         if (var32) {
            if (var31 == var21 + var11.line() + 1) {
               var29 = var19;
               var30 = var28;
            }

            double var42 = var11.quick() ? 1.0 : dev.uwuclient.o5.j.turned(var31 - var21 - var11.line());
            var40 = (float)(var29 + class_3532.method_15393(var27 + var8.turn() - var29) * var42);
            var41 = (float)(var30 + (var8.pitch() - var30) * var42);
         } else {
            class_243 var52 = intercept(
               var2, var39, Math.max(1.2, Math.sqrt(var12[3] * var12[3] + var12[4] * var12[4] + var12[5] * var12[5])), var31 + var4, var6
            );
            if (var20 == null) {
               var20 = var52;
            }

            var40 = yawTo(var39, var52);
            var41 = pitchTo(var39, var52);
            var27 = var40;
         }

         boolean var53 = var31 <= var5 && (var21 < 0 || var31 <= var21 + 2)
            || var21 >= 0 && var31 <= var21 + var9
            || var32 && var10 && var31 - var21 >= var11.rocket();
         h.glide(var12, var40, var41, var53);
         var28 = var41;
         class_238 var43 = new class_238(var12[0] - var15, var12[1], var12[2] - var15, var12[0] + var15, var12[1] + var17, var12[2] + var15);
         class_238 var44 = var43.method_1012(var33 - var12[0], var35 - var12[1], var37 - var12[2]).method_1014(var32 ? 0.1 : 0.25);
         if (var26 < 0 && !var0.method_52569(var1, var44)) {
            var26 = var31;
         }

         if (var21 < 0) {
            class_243 var45 = h.direction(var19, var41);
            double var46 = (var12[0] - var33) * var45.field_1352 + (var12[1] - var35) * var45.field_1351 + (var12[2] - var37) * var45.field_1350;
            class_243 var48 = new class_243(var12[0], var12[1] + var13, var12[2]);
            class_238 var49 = var2.box(var31 + var4);
            if (var46 > 0.0 && n.reaches(var48, var45, var46, var3, var49) && clear(var0, var1, var48, var49)) {
               var21 = var31;
               var22 = var46 * 20.0;
               var24 = motion(var2, var31 + var4).method_1026(var45) * 20.0;
               var20 = var20 == null ? var49.method_1005() : var20;
            }
         }

         var19 = var40;
      }

      class_243 var50 = var20 != null ? var20 : var2.entity().method_5829().method_1005();
      boolean var51 = var26 < 0;
      return new p.j(var21, var50, var22, var24, var51, var26);
   }

   static p.j mount(class_638 var0, class_746 var1, l var2, class_12392 var3, int var4, double var5, double var7, double var9) {
      class_1297 var11 = var1.method_5854();
      class_243 var12 = var1.method_33571();
      class_243 var13 = null;
      float var14 = var1.method_36454();
      double var15 = var5;

      for (int var17 = 1; var17 <= 48; var17++) {
         class_243 var18 = intercept(var2, var12, Math.max(0.2, var15), var17 + var4, var9);
         if (var13 == null) {
            var13 = var18;
         }

         float var19 = yawTo(var12, var18);
         float var20 = pitchTo(var12, var18);
         var15 += (var7 - var15) * 0.25;
         double var21 = var19 * (float) (Math.PI / 180.0);
         class_243 var23 = new class_243(-Math.sin(var21) * var15, 0.0, Math.cos(var21) * var15);
         var12 = var12.method_1019(var23);
         class_243 var24 = h.direction(var14, var20);
         double var25 = var23.method_1026(var24);
         class_238 var27 = var2.box(var17 + var4);
         if (n.reaches(var12, var24, var25, var3, var27) && clear(var0, var1, var12, var27)) {
            double var28 = motion(var2, var17 + var4).method_1026(var24) * 20.0;
            return new p.j(var17, var13, var25 * 20.0, var28, true, -1);
         }

         var14 = var19;
         if (var11 != null
            && !var0.method_52569(
               var11,
               var11.method_5829().method_997(var12.method_1020(var1.method_33571())).method_989(0.0, var11.method_49476() + 0.05, 0.0).method_1011(0.05)
            )) {
            return new p.j(-1, var13, 0.0, 0.0, false, var17);
         }
      }

      return new p.j(-1, var13, 0.0, 0.0, true, -1);
   }

   static class_243 intercept(l var0, class_243 var1, double var2, int var4, double var5) {
      return t.intercept(var0::box, var1, var2, var4, var5);
   }

   static class_243 aimPoint(class_238 var0, double var1) {
      return t.point(var0, var1);
   }

   static class_243 motion(l var0, int var1) {
      class_238 var2 = var0.box(var1);
      class_238 var3 = var0.box(var1 + 1);
      return var3.method_1005().method_1020(var2.method_1005());
   }

   private static boolean clear(class_638 var0, class_746 var1, class_243 var2, class_238 var3) {
      return var3.method_1006(var2)
         ? true
         : var0.method_17742(new class_3959(var2, var3.method_1005(), class_3960.field_17558, class_242.field_1348, var1)).method_17783()
            == class_240.field_1333;
   }

   static float yawTo(class_243 var0, class_243 var1) {
      return (float)(class_3532.method_15349(var1.field_1350 - var0.field_1350, var1.field_1352 - var0.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
   }

   static float pitchTo(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      return (float)(-(class_3532.method_15349(var4, Math.sqrt(var2 * var2 + var6 * var6)) * 180.0F / (float)Math.PI));
   }

   record d(int line, int rocket, boolean quick) {
      static final p.d EARLY = new p.d(0, 2, true);

      static p.d late(int var0) {
         return new p.d(2, 3 + 2 * Math.max(1, var0), false);
      }
   }

   record j(int contact, class_243 aim, double yours, double theirs, boolean safe, int blockedAt) {
   }
}
