package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_2902.class_2903;

final class dj {
   private static final float HEIGHT = 27.0F;
   private static final float RADIUS = 9.0F;
   private static final float BADGE = 19.0F;
   private static final int MOST = 44;
   private static final dev.uwuclient.ex.z way = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z goal = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z mark = dev.uwuclient.ex.z.smooth(0.0F);
   private static List<double[]> line = List.of();
   private static int lineTick = -1;
   private static double goalX;
   private static double goalZ;
   private static String goalTitle = "";
   private static String goalIcon = "radar";
   private static z.l site;
   private static boolean found;
   private static final float[] a = new float[2];
   private static final float[] b = new float[2];

   private dj() {
   }

   static void render(class_310 var0, dd var1) {
      if (var0.field_1687 != null && var0.field_1724 != null && !var0.field_1690.field_1842 && B0.m60()) {
         boolean var2 = var1.way.get();
         float var3 = dev.uwuclient.ex.t.PANEL.dt(dev.uwuclient.er.t.get().delta());
         if (var0.field_1724.field_6012 != lineTick) {
            lineTick = var0.field_1724.field_6012;
            List var4 = var2 ? dh.way(var0) : List.of();
            if (!var4.isEmpty()) {
               line = smooth(var4.size() > 44 ? var4.subList(0, 44) : var4);
            }

            way.target(var4.isEmpty() ? 0.0F : 1.0F);
            double[] var5 = var2 && dh.phase() == dh.p.TRAVEL ? dh.goal() : null;
            goal.target(var5 == null ? 0.0F : 1.0F);
            if (var5 != null) {
               goalX = var5[0];
               goalZ = var5[1];
               dh.b var6 = dh.spot();
               goalTitle = var6 == null ? "" : var6.title();
            }

            z.l var16 = var2 ? dh.site() : null;
            mark.target(var16 == null ? 0.0F : 1.0F);
            if (var16 != null) {
               site = var16;
               found = dh.phase() == dh.p.FOUND;
            }
         }

         way.update(var3);
         goal.update(var3);
         mark.update(var3);
         if (!(way.value() < 0.01F) || !(goal.value() < 0.01F) || !(mark.value() < 0.01F)) {
            int var14 = 0xFF000000 | var1.color.get();
            int var15 = dev.uwuclient.er.v.lerp(var14, dev.uwuclient.e7.w.PINK, 0.35F) | 0xFF000000;
            dev.uwuclient.er.t var17 = dev.uwuclient.er.t.get();
            var17.beginWorld();
            dev.uwuclient.er.w var7 = var17.worldCanvas();
            float var8 = var17.time();
            if (way.value() > 0.01F) {
               line(var7, var0, var14, var15, way.value(), var8);
            }

            class_243 var9 = var0.field_1724.method_33571();
            if (goal.value() > 0.01F) {
               double var10 = ground(var0, goalX, goalZ);
               double var12 = Math.hypot(goalX - var9.field_1352, goalZ - var9.field_1350);
               pin(
                  var7,
                  goalX,
                  var10,
                  goalZ,
                  7.0F,
                  goalTitle,
                  var12 < 6.0 ? "here" : Math.round(var12) + " m",
                  goalIcon,
                  var14,
                  var15,
                  goal.value() * (float)Math.clamp((var12 - 3.0) / 8.0, 0.0, 1.0),
                  false,
                  var8
               );
            }

            if (mark.value() > 0.01F && site != null) {
               double var18 = var9.method_1022(new class_243(site.x(), site.y(), site.z()));
               if (B0.m62(site.x(), site.y() + 0.5, site.z(), var7.width(), var7.height(), a)) {
                  float var19 = var8 * 0.7F % 1.0F;
                  float var13 = (float)Math.clamp(90.0 / Math.max(3.0, var18), 4.0, 16.0);
                  var7.ring(a[0], a[1], var13 * (0.5F + var19), 1.4F, dev.uwuclient.er.v.withAlpha(var15, 0.8F * (1.0F - var19) * mark.value()));
               }

               pin(
                  var7,
                  site.x(),
                  site.y() + 0.5,
                  site.z(),
                  2.2F,
                  found ? "Base" : "Something here",
                  site.shown(),
                  found ? "house" : "scan-eye",
                  var14,
                  var15,
                  mark.value(),
                  found,
                  var8
               );
            }

            var17.flushWorld();
         }
      }
   }

   private static List<double[]> smooth(List<double[]> var0) {
      List<double[]> var1 = var0;

      for (int var2 = 0; var2 < 2 && var1.size() > 2; var2++) {
         ArrayList<double[]> var3 = new ArrayList<>(var1.size() * 2);
         var3.add((double[])var1.getFirst());

         for (int var4 = 0; var4 + 1 < var1.size(); var4++) {
            double[] var5 = (double[])var1.get(var4);
            double[] var6 = (double[])var1.get(var4 + 1);
            var3.add(mix(var5, var6, 0.25));
            var3.add(mix(var5, var6, 0.75));
         }

         var3.add((double[])var1.getLast());
         var1 = var3;
      }

      return (List<double[]>)var1;
   }

   private static double[] mix(double[] var0, double[] var1, double var2) {
      return new double[]{var0[0] + (var1[0] - var0[0]) * var2, var0[1] + (var1[1] - var0[1]) * var2, var0[2] + (var1[2] - var0[2]) * var2};
   }

   private static void line(dev.uwuclient.er.w var0, class_310 var1, int var2, int var3, float var4, float var5) {
      int var6 = line.size();
      if (var6 >= 2) {
         float var7 = B0.m69() * var0.height() * 0.5F;
         double var8 = 0.0;
         double var10 = 0.0;

         for (int var12 = 0; var12 + 1 < var6; var12++) {
            var10 += gap(line.get(var12), line.get(var12 + 1));
         }

         var10 = Math.max(var10, 0.01);

         for (int var27 = 0; var27 + 1 < var6; var27++) {
            double[] var13 = line.get(var27);
            double[] var14 = line.get(var27 + 1);
            double var15 = gap(var13, var14);
            float var17 = fade(var8 / var10);
            float var18 = fade((var8 + var15) / var10);
            float var19 = B0.m70(var13[0], var13[1], var13[2]);
            boolean var20 = B0.m62(var13[0], var13[1], var13[2], var0.width(), var0.height(), a)
               && B0.m62(var14[0], var14[1], var14[2], var0.width(), var0.height(), b);
            if (var20 && var19 > 0.6F) {
               float var21 = class_3532.method_15363(var7 * 0.035F / var19, 0.9F, 3.2F);
               float var22 = Math.min(1.0F, (var19 - 0.6F) / 1.6F) * var4;
               int var23 = dev.uwuclient.er.v.lerp(var2, var3, (float)(var8 / var10));
               int var24 = dev.uwuclient.er.v.lerp(var2, var3, (float)((var8 + var15) / var10));
               var0.line(
                  a[0],
                  a[1],
                  b[0],
                  b[1],
                  var21 * 3.6F,
                  dev.uwuclient.er.v.withAlpha(var23, 0.1F * var17 * var22),
                  dev.uwuclient.er.v.withAlpha(var24, 0.1F * var18 * var22)
               );
               var0.line(
                  a[0],
                  a[1],
                  b[0],
                  b[1],
                  var21,
                  dev.uwuclient.er.v.withAlpha(var23, 0.75F * var17 * var22),
                  dev.uwuclient.er.v.withAlpha(var24, 0.75F * var18 * var22)
               );
            }

            var8 += var15;
         }

         double var28 = var5 * 7.0 % 9.0;
         var8 = 0.0;

         for (int var29 = 0; var29 + 1 < var6; var29++) {
            double[] var30 = line.get(var29);
            double[] var16 = line.get(var29 + 1);
            double var31 = gap(var30, var16);

            for (double var32 = var28 + Math.ceil((var8 - var28) / 9.0) * 9.0; var32 < var8 + var31; var32 += 9.0) {
               if (!(var32 < var8) && !(var31 < 1.0E-6)) {
                  double[] var33 = mix(var30, var16, (var32 - var8) / var31);
                  float var34 = B0.m70(var33[0], var33[1], var33[2]);
                  if (var34 > 1.0F && B0.m62(var33[0], var33[1], var33[2], var0.width(), var0.height(), a)) {
                     float var35 = class_3532.method_15363(var7 * 0.05F / var34, 1.0F, 3.4F);
                     float var36 = fade(var32 / var10) * var4 * Math.min(1.0F, (var34 - 1.0F) / 1.5F);
                     var0.glowCircle(a[0], a[1], var35, var35 * 3.0F, dev.uwuclient.er.v.withAlpha(var3, 0.55F * var36));
                     var0.circle(a[0], a[1], var35 * 0.8F, dev.uwuclient.er.v.withAlpha(-1, 0.9F * var36));
                  }
               }
            }

            var8 += var31;
         }
      }
   }

   private static double gap(double[] var0, double[] var1) {
      return Math.sqrt((var0[0] - var1[0]) * (var0[0] - var1[0]) + (var0[1] - var1[1]) * (var0[1] - var1[1]) + (var0[2] - var1[2]) * (var0[2] - var1[2]));
   }

   private static float fade(double var0) {
      return (float)Math.clamp((1.0 - var0) * 1.7, 0.0, 1.0);
   }

   private static void pin(
      dev.uwuclient.er.w var0,
      double var1,
      double var3,
      double var5,
      float var7,
      String var8,
      String var9,
      String var10,
      int var11,
      int var12,
      float var13,
      boolean var14,
      float var15
   ) {
      if (!(var13 < 0.01F) && B0.m62(var1, var3 + var7, var5, var0.width(), var0.height(), a)) {
         float var16 = a[0];
         float var17 = a[1];
         if (!(var16 < -180.0F) && !(var16 > var0.width() + 180.0F) && !(var17 < -90.0F) && !(var17 > var0.height() + 140.0F)) {
            float var18 = B0.m71(B0.m70(var1, var3 + var7, var5), B0.m69(), 0.35F);
            var0.push();
            var0.translate(var16, var17);
            var0.scale(var18);
            var0.pushAlpha(var13);
            if (B0.m62(var1, var3, var5, var0.width(), var0.height(), b)) {
               float var19 = (b[0] - var16) / var18;
               float var20 = (b[1] - var17) / var18;
               if (var20 > 2.0F && Math.hypot(var19, var20) < 260.0) {
                  var0.line(0.0F, 0.0F, var19, var20, 1.2F, dev.uwuclient.er.v.withAlpha(var11, 0.85F), dev.uwuclient.er.v.withAlpha(var12, 0.0F));
                  var0.glowCircle(var19, var20, 3.0F, 6.0F, dev.uwuclient.er.v.withAlpha(var12, 0.55F));
                  var0.circle(var19, var20, 2.4F, var12);
                  var0.circle(var19, var20, 1.0F, -1);
               }
            }

            String var23 = var9.length() > 48 ? var9.substring(0, 47) + "…" : var9;
            float var24 = 29.0F;
            float var21 = var24
               + Math.max(var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var8, 8.5F), var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var23, 7.0F))
               + 10.0F;
            var0.translate(-var21 / 2.0F, -30.0F);
            var0.shadow(0.0F, 0.0F, var21, 27.0F, 9.0F, 10.0F, 0.0F, 0.0F, 2.0F, dev.uwuclient.er.v.withAlpha(-16777216, 0.3F));
            if (var14) {
               float var22 = 0.5F + 0.5F * (float)Math.sin(var15 * 2.2F);
               var0.glow(0.0F, 0.0F, var21, 27.0F, 9.0F, 12.0F, dev.uwuclient.er.v.withAlpha(var12, 0.16F + 0.14F * var22));
            }

            var0.glass(0.0F, 0.0F, var21, 27.0F, 9.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
            var0.roundRectCorners(0.0F, 0.0F, var21, 27.0F, 9.0F, 352321535, 184549375, 16777215, 16777215);
            var0.roundRectOutlineGradient(0.0F, 0.0F, var21, 27.0F, 9.0F, 1.0F, 90.0F, dev.uwuclient.er.v.withAlpha(var11, var14 ? 0.7F : 0.42F), 218103807);
            float var25 = 4.0F;
            var0.glow(var25, var25, 19.0F, 19.0F, 9.5F, 8.0F, dev.uwuclient.er.v.withAlpha(var12, 0.35F));
            var0.roundRectGradient(var25, var25, 19.0F, 19.0F, 9.5F, 135.0F, var11, var12);
            var0.icon(var10, var25 + 9.5F, var25 + 9.5F, 10.64F, -1);
            var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var8, var24, 9.5F, 8.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
            var0.text(dev.uwuclient.er.o.y.MEDIUM, var23, var24, 18.5F, 7.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
            var0.popAlpha();
            var0.pop();
         }
      }
   }

   private static double ground(class_310 var0, double var1, double var3) {
      int var5 = class_3532.method_15357(var1);
      int var6 = class_3532.method_15357(var3);
      class_2818 var7 = var0.field_1687 == null ? null : var0.field_1687.method_2935().method_12126(var5 >> 4, var6 >> 4, false);
      if (var7 != null && !var7.method_12223()) {
         return var7.method_12005(class_2903.field_13203, var5 & 15, var6 & 15) + 1;
      } else {
         return var0.field_1724 == null ? 64.0 : Math.max(62.0, var0.field_1724.method_23318() - 4.0);
      }
   }
}
