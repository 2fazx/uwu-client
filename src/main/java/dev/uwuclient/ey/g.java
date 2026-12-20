package dev.uwuclient.ey;

import dev.uwuclient.e8.w;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class g {
   private static final float OUT = 1.55F;
   private static final float BACK = 1.1F;
   static final float LENS = 46.0F;
   private static final float FILL = 0.47F;
   private static final float ANGLE = 27.0F;
   private static final float PITCH = 6.0F;
   private static final float[] SIDES = new float[]{27.0F, -27.0F, 0.0F, 70.0F, -70.0F, 115.0F, -115.0F, 180.0F};
   private static final float[] TILTS = new float[]{6.0F, 24.0F, 42.0F};
   private static final double INSIDE = 0.9;
   private static final double NEAREST = 0.7;
   private static final double MARGIN = 0.2;
   private static final float WIDEST = 0.42F;
   private static final float FRONT_ROOM = 0.5F;
   private static final float ZOOM_MIN = 0.55F;
   private static final float ZOOM_MAX = 1.9F;
   private static final float PITCH_MIN = -28.0F;
   private static final float PITCH_MAX = 62.0F;
   private static final s FLY_OUT = bezier(0.42F, 0.0F, 0.12F, 1.0F);
   private static final s FLY_BACK = bezier(0.45F, 0.0F, 0.25F, 1.0F);
   private static boolean wanted;
   private static boolean engaged;
   private static class_5498 before;
   private static float path;
   private static float from;
   private static float to;
   private static float tween;
   private static float tweenLength = 1.0F;
   private static long lastNanos;
   private static float frameDt;
   private static float held = -1.0F;
   private static boolean fromThirdPerson;
   private static boolean straight;
   private static boolean pathChecked;
   private static class_243 startOffset = class_243.field_1353;
   private static float startYaw;
   private static float startPitch;
   private static float faced;
   private static float side = 27.0F;
   private static float tilt = 6.0F;
   private static float frameX = -0.3F;
   private static float frameY = 0.08F;
   private static float frameTargetX = -0.3F;
   private static float frameTargetY = 0.08F;
   private static boolean framed;
   private static float gameFov = 70.0F;
   private static float orbitYaw;
   private static float orbitPitch;
   private static float orbitYawTarget;
   private static float orbitPitchTarget;
   private static float zoom = 1.0F;
   private static float zoomTarget = 1.0F;
   private static float turntable = -1.0F;
   private static float turntableLength = 1.0F;
   private static float room = 1.0F;
   private static final double[] at = new double[3];
   private static float atYaw;
   private static float atPitch;
   private static boolean placed;
   private static boolean clearing;
   private static class_243 clearedFor;
   private static float clearedTurn = -1.0F;
   private static boolean clearAll;
   private static final int BEHIND_COST = 8;
   private static final float CLEAR_TURN = 12.0F;
   private static final float CLEAR_MOVE = 0.5F;
   private static final float CLEAR_LEAD = 30.0F;

   private g() {
   }

   public static boolean active() {
      return engaged;
   }

   public static float progress() {
      return path;
   }

   public static boolean settled() {
      return engaged && wanted && path >= 0.999F;
   }

   public static class_243 position() {
      return new class_243(at[0], at[1], at[2]);
   }

   static void open() {
      open(false);
   }

   public static void open(boolean var0) {
      class_310 var1 = class_310.method_1551();
      class_746 var2 = var1.field_1724;
      if (var2 != null && var1.field_1687 != null) {
         if (var0) {
            f.begin(var1.field_1687);
         } else if (clearing) {
            f.end();
         }

         clearing = var0;
         clearedFor = null;
         if (!engaged) {
            before = var1.field_1690.method_31044();
            class_4184 var3 = var1.field_1773.method_19418();
            float var4 = var1.method_61966().method_60637(false);
            startOffset = var3.method_71156().method_1020(var2.method_30950(var4));
            startYaw = var3.method_19330();
            startPitch = var3.method_19329();
            fromThirdPerson = !before.method_31034() && startOffset.method_37267() > 1.0;
            pathChecked = false;
            var1.field_1690.method_31043(class_5498.field_26665);
            engaged = true;
            path = 0.0F;
            faced = var2.method_36454();
            var2.method_5636(faced);
            var2.field_6220 = faced;
            var2.method_5847(faced);
            var2.field_6259 = faced;
            B0.m400();
            pickSide(var1.field_1687, var2);
            orbitYawTarget = 0.0F;
            orbitYaw = 0.0F;
            orbitPitchTarget = 0.0F;
            orbitPitch = 0.0F;
            zoomTarget = 1.0F;
            zoom = 1.0F;
            turntable = -1.0F;
            room = 1.0F;
            framed = false;
            lastNanos = 0L;
         }

         wanted = true;
         start(1.0F, 1.55F);
      }
   }

   public static void close(boolean var0) {
      if (engaged) {
         if (wanted) {
            orbitYaw = class_3532.method_15393(orbitYaw);
            orbitYawTarget = class_3532.method_15393(orbitYawTarget);
            turntable = -1.0F;
         }

         wanted = false;
         start(0.0F, var0 ? 0.55F : 1.1F);
      }
   }

   static void hurry() {
      if (engaged && !wanted && !(held >= 0.0F)) {
         float var0 = tweenLength - tween;
         float var1 = 0.3F * Math.max(0.35F, path);
         if (var0 > var1) {
            from = path;
            to = 0.0F;
            tween = 0.0F;
            tweenLength = var1;
         }
      }
   }

   public static void reset() {
      if (engaged) {
         class_310 var0 = class_310.method_1551();
         if (before != null && var0.field_1690.method_31044() == class_5498.field_26665) {
            var0.field_1690.method_31043(before);
         }

         before = null;
         engaged = false;
         wanted = false;
         path = 0.0F;
         held = -1.0F;
         stopClearing();
      }
   }

   private static void stopClearing() {
      if (clearing) {
         clearing = false;
         f.end();
      }

      clearedFor = null;
   }

   private static void start(float var0, float var1) {
      from = path;
      to = var0;
      tween = 0.0F;
      float var2 = Math.abs(var0 - path);
      tweenLength = var1 * Math.max(0.35F, var2) / Math.max(0.1F, t.MENU.speed());
   }

   private static void advance() {
      long var0 = System.nanoTime();
      float var2 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var0 - lastNanos) / 1.0E9F);
      lastNanos = var0;
      frameDt = var2;
      if (held >= 0.0F) {
         path = held;
      } else {
         tween = Math.min(tweenLength, tween + var2);
         float var3 = tweenLength <= 0.0F ? 1.0F : tween / tweenLength;
         path = from + (to - from) * (to > from ? FLY_OUT : FLY_BACK).apply(var3);
      }

      float var5 = 1.0F - (float)Math.exp(-var2 * 9.0);
      orbitYaw = orbitYaw + (orbitYawTarget - orbitYaw) * var5;
      orbitPitch = orbitPitch + (orbitPitchTarget - orbitPitch) * var5;
      zoom = zoom + (zoomTarget - zoom) * (1.0F - (float)Math.exp(-var2 * 7.0));
      float var4 = framed ? 1.0F - (float)Math.exp(-var2 * 6.0) : 1.0F;
      frameX = frameX + (frameTargetX - frameX) * var4;
      frameY = frameY + (frameTargetY - frameY) * var4;
      framed = true;
      if (turntable >= 0.0F) {
         turntable += var2;
         if (turntable >= turntableLength) {
            turntable = -1.0F;
         }
      }

      if (!wanted && path <= 5.0E-4F && tween >= tweenLength && held < 0.0F) {
         finish();
      }
   }

   private static void finish() {
      class_310 var0 = class_310.method_1551();
      if (before != null && var0.field_1690.method_31044() == class_5498.field_26665) {
         var0.field_1690.method_31043(before);
      }

      if (before == class_5498.field_26664) {
         var0.field_1773.field_4012.method_3215(class_1268.field_5808);
         var0.field_1773.field_4012.method_3215(class_1268.field_5810);
      }

      before = null;
      engaged = false;
      stopClearing();
   }

   public static void frame(float var0, float var1) {
      frameTargetX = var0;
      frameTargetY = var1;
   }

   public static void drag(float var0, float var1) {
      orbitYawTarget -= var0 * 0.32F;
      orbitPitchTarget = class_3532.method_15363(orbitPitchTarget + var1 * 0.24F, -28.0F - tilt, 62.0F - tilt);
      turntable = -1.0F;
   }

   public static void zoom(double var0) {
      zoomTarget = class_3532.method_15363(zoomTarget * (float)Math.pow(0.88, var0), 0.55F, 1.9F);
   }

   static void resetView() {
      orbitYawTarget = Math.round(orbitYawTarget / 360.0F) * 360.0F;
      orbitPitchTarget = 0.0F;
      zoomTarget = 1.0F;
      turntable = -1.0F;
   }

   static boolean moved() {
      return Math.abs(class_3532.method_15393(orbitYawTarget)) > 0.5F || Math.abs(orbitPitchTarget) > 0.5F || Math.abs(zoomTarget - 1.0F) > 0.01F;
   }

   static void overlook(float var0, float var1) {
      orbitPitchTarget = class_3532.method_15363(var0, -28.0F - tilt, 62.0F - tilt);
      zoomTarget = class_3532.method_15363(var1, 0.55F, 1.9F);
      turntable = -1.0F;
   }

   static void turntable(float var0) {
      orbitYawTarget = orbitYaw = class_3532.method_15393(orbitYaw);
      turntable = 0.0F;
      turntableLength = var0 / Math.max(0.1F, t.MENU.speed());
   }

   static boolean turning() {
      return turntable >= 0.0F;
   }

   public static void aim(float var0, float var1, float var2) {
      orbitYawTarget = orbitYawTarget + class_3532.method_15393(var0 - orbitYawTarget);
      orbitPitchTarget = class_3532.method_15363(var1, -28.0F - tilt, 62.0F - tilt);
      zoomTarget = class_3532.method_15363(var2, 0.55F, 1.9F);
      turntable = -1.0F;
   }

   public static void clearAround() {
      clearAll = clearing;
   }

   public static float side() {
      return side;
   }

   static float orbit() {
      return orbitYaw;
   }

   static void hold(float var0) {
      held = var0 < 0.0F ? -1.0F : Math.min(1.0F, var0);
      if (held < 0.0F) {
         from = path;
         tween = 0.0F;
         tweenLength = 0.4F;
      }
   }

   public static float fov(float var0) {
      if (!engaged) {
         return var0;
      } else {
         gameFov = var0;
         return class_3532.method_16439(lens(path), var0, portraitLens());
      }
   }

   private static float portraitLens() {
      double var0 = Math.tan(Math.toRadians(23.0)) / Math.max(0.42F, room);
      return (float)Math.toDegrees(2.0 * Math.atan(var0));
   }

   public static boolean hides(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (!engaged) {
         return false;
      } else if (var0 == var1.field_1724) {
         if (!placed) {
            return false;
         } else {
            class_243 var2 = var0.method_5836(var1.method_61966().method_60637(false));
            double var3 = at[0] - var2.field_1352;
            double var5 = at[1] - var2.field_1351;
            double var7 = at[2] - var2.field_1350;
            double var9 = 0.9 * Math.max(0.05, var0.method_17682() / 1.8);
            return var3 * var3 + var5 * var5 + var7 * var7 < var9 * var9;
         }
      } else {
         return clearing && f.hides(var0);
      }
   }

   public static boolean place(class_4184 var0, class_1937 var1, class_1297 var2, float var3, double[] var4, float[] var5) {
      class_310 var6 = class_310.method_1551();
      if (!engaged) {
         return false;
      } else if (var0 != var6.field_1773.method_19418()) {
         return false;
      } else if (var6.field_1724 != null && var2 == var6.field_1724 && var1 == var6.field_1687) {
         advance();
         if (!engaged) {
            return false;
         } else {
            class_746 var7 = var6.field_1724;
            float var8 = path;
            class_243 var9 = var7.method_30950(var3);
            float var10 = var7.method_17682() * w.drawnHeight(var7);
            class_243 var11 = var9.method_1031(0.0, var10 * 0.53, 0.0);
            float var12 = s.SMOOTHSTEP.apply(clamp01((var8 - 0.72F) / 0.28F));
            float var13 = turntable >= 0.0F ? 360.0F * s.SINE_IN_OUT.apply(turntable / turntableLength) : 0.0F;
            float var14 = faced + side + (orbitYaw + var13) * var12;
            float var15 = tilt + orbitPitch * var12;
            float var16 = (float)(var10 * 1.12F / 0.47F / (2.0 * Math.tan(Math.toRadians(23.0)))) * zoom;
            class_243 var17 = class_243.method_1030(var15, var14 + 180.0F);
            class_243 var18 = var17.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
            class_243 var19 = var18.method_1036(var17);
            double var20 = Math.tan(Math.toRadians(23.0));
            double var22 = var20 * aspect(var6);
            class_243 var24 = var11.method_1020(var17.method_1021(var16))
               .method_1020(var18.method_1021(frameX * var16 * var22))
               .method_1020(var19.method_1021(frameY * var16 * var20));
            if (clearing && wanted) {
               followClearing(var1, var7, var11, var10, var16 / Math.max(0.001F, zoom), var22, var20);
            }

            float var25 = clearance(var1, var7, var11, var24);
            room = var25 < room ? var25 : room + (var25 - room) * (1.0F - (float)Math.exp(-frameDt * 4.0));
            float var26 = Math.max(0.42F, room);
            class_243 var27 = var11.method_1020(var17.method_1021(var16 * var26))
               .method_1020(var18.method_1021(frameX * var16 * var22))
               .method_1020(var19.method_1021(frameY * var16 * var20));
            if (var26 > room + 0.001F || room < 0.999F) {
               float var28 = clearance(var1, var7, var11, var27);
               if (var28 < 1.0F) {
                  var27 = var11.method_1019(var27.method_1020(var11).method_1021(var28));
               }
            }

            float var45 = (orbitYaw + var13) * var12;
            if (fromThirdPerson) {
               class_243 var46 = var9.method_1019(startOffset).method_1020(var11);
               class_243 var47 = var27.method_1020(var11);
               double var48 = Math.atan2(var46.field_1350, var46.field_1352);
               double var49 = Math.atan2(var47.field_1350, var47.field_1352);
               double var50 = class_3532.method_15338(Math.toDegrees(var49 - var48)) * (float) (Math.PI / 180.0);
               double var51 = var48 + var50 * var8;
               double var52 = class_3532.method_16436(var8, var46.method_37267(), var47.method_37267());
               class_243 var53 = var11.method_1031(
                  Math.cos(var51) * var52, class_3532.method_16436(var8, var46.field_1351, var47.field_1351), Math.sin(var51) * var52
               );
               float var54 = clearance(var1, var7, var11, var53);
               if (var54 < 1.0F) {
                  var53 = var11.method_1019(var53.method_1020(var11).method_1021(var54));
               }

               return put(
                  var53,
                  startYaw + (class_3532.method_15393(faced + side + 180.0F - startYaw) + var45) * var8,
                  class_3532.method_16439(var8, startPitch, var15),
                  var4,
                  var5
               );
            } else {
               class_243 var29 = var7.method_5836(var3);
               float var30 = var7.method_5705(var3);
               float var31 = var7.method_5695(var3);
               class_243 var32 = class_243.method_1030(0.0F, var30);
               double var33 = var27.method_1022(var29);
               class_243 var35 = var29.method_1019(var32.method_1021(var33 * 0.42)).method_1031(0.0, var33 * 0.06, 0.0);
               class_243 var36 = var27.method_1020(var11);
               class_243 var37 = var27.method_1020(var36.method_1027() < 1.0E-6 ? class_243.field_1353 : var36.method_1029().method_1021(var33 * 0.15));
               if (!pathChecked && wanted) {
                  pathChecked = true;
                  straight = crosses(var1, var7, var29, var35, var37, var27);
               }

               if (straight) {
                  var35 = var11.method_1019(var36.method_1021(0.35));
                  var37 = var11.method_1019(var36.method_1021(0.7));
               }

               float var38 = 1.0F - (float)Math.pow(1.0F - var8, 2.2);
               class_243 var39 = bezier(var29, var35, var37, var27, var38);
               float var40 = clearance(var1, var7, var11, var39);
               if (var40 < 1.0F) {
                  var39 = var11.method_1019(var39.method_1020(var11).method_1021(var40));
               }

               float var41 = s.SINE_IN_OUT.apply(clamp01((var8 - 0.02F) / 0.86F));
               float var42 = class_3532.method_15393(faced + side + 180.0F - var30);
               if (var42 > 0.0F) {
                  var42 -= 360.0F;
               }

               float var43 = var30 + (var42 + var45) * var41;
               float var44 = class_3532.method_16439(var41, var31, var15);
               return put(var39, var43, var44, var4, var5);
            }
         }
      } else {
         reset();
         return false;
      }
   }

   private static void followClearing(class_1937 var0, class_746 var1, class_243 var2, float var3, float var4, double var5, double var7) {
      float var9 = faced + side + orbitYawTarget;
      float var10 = tilt + orbitPitchTarget;
      float var11 = var4 * zoomTarget;
      class_243 var12 = portraitAt(var2, var9, var10, var11, var5, var7, frameTargetX, frameTargetY);
      boolean var13 = turntable >= 0.0F && clearedTurn < 0.0F || clearAll;
      clearAll = false;
      if (turntable < 0.0F) {
         clearedTurn = -1.0F;
      }

      if (var13 || clearedFor == null || !(clearedFor.method_1025(var12) < 0.25)) {
         clearedFor = var12;
         ArrayList var14 = new ArrayList();
         float var15 = faced + side + orbitYaw;
         float var16 = tilt + orbitPitch;
         float var17 = var4 * zoom;
         float var18 = var9 - var15;
         int var19 = class_3532.method_15340((int)Math.ceil(Math.abs(var18) / 12.0F), 1, 30);

         for (int var20 = 0; var20 <= var19; var20++) {
            float var21 = (float)var20 / var19;
            var14.add(
               view(
                  var2,
                  var15 + var18 * var21,
                  class_3532.method_16439(var21, var16, var10),
                  class_3532.method_16439(var21, var17, var11),
                  var5,
                  var7,
                  class_3532.method_16439(var21, frameX, frameTargetX),
                  class_3532.method_16439(var21, frameY, frameTargetY)
               )
            );
         }

         var14.add(view(var2, var9 - 30.0F, var10, var11, var5, var7, frameTargetX, frameTargetY));
         var14.add(view(var2, var9 + 30.0F, var10, var11, var5, var7, frameTargetX, frameTargetY));
         if (var13) {
            clearedTurn = 1.0F;

            for (int var22 = 1; var22 < 12; var22++) {
               var14.add(view(var2, var9 + 30 * var22, var10, var11, var5, var7, frameTargetX, frameTargetY));
            }
         }

         f.clearFor(var0, var1, var3, var14);
      }
   }

   private static f.j view(class_243 var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9) {
      return new f.j(portraitAt(var0, var1, var2, var3, var4, var6, var8, var9), class_243.method_1030(var2, var1 + 180.0F), var4, var6);
   }

   private static boolean put(class_243 var0, float var1, float var2, double[] var3, float[] var4) {
      if (clearing) {
         class_310 var5 = class_310.method_1551();
         double var6 = Math.tan(Math.toRadians(23.0));
         f.frame(
            path > 0.6F && var5.field_1724 != null ? new f.j(var0, class_243.method_1030(var2, var1), var6 * aspect(var5), var6) : null,
            var5.field_1724,
            var5.field_1724 != null ? var5.field_1724.method_17682() * w.drawnHeight(var5.field_1724) : 1.8F
         );
      }

      at[0] = var0.field_1352;
      at[1] = var0.field_1351;
      at[2] = var0.field_1350;
      atYaw = var1;
      atPitch = var2;
      placed = true;
      var3[0] = var0.field_1352;
      var3[1] = var0.field_1351;
      var3[2] = var0.field_1350;
      var4[0] = var1;
      var4[1] = var2;
      return true;
   }

   private static boolean crosses(class_1937 var0, class_1297 var1, class_243 var2, class_243 var3, class_243 var4, class_243 var5) {
      class_243 var6 = var2;

      for (int var7 = 1; var7 <= 12; var7++) {
         class_243 var8 = bezier(var2, var3, var4, var5, 1.0F - (float)Math.pow(1.0F - var7 / 12.0F, 2.2));
         if (var0.method_17742(f.clip(var6, var8, var1)).method_17783() != class_240.field_1333) {
            return true;
         }

         var6 = var8;
      }

      return false;
   }

   private static float lens(float var0) {
      return s.SMOOTHSTEP.apply(clamp01(var0 * 1.15F));
   }

   private static void pickSide(class_1937 var0, class_746 var1) {
      class_310 var2 = class_310.method_1551();
      float var3 = var1.method_17682() * w.drawnHeight(var1);
      class_243 var4 = var1.method_73189().method_1031(0.0, var3 * 0.53, 0.0);
      float var5 = (float)(var3 * 1.12F / 0.47F / (2.0 * Math.tan(Math.toRadians(23.0))));
      double var6 = Math.tan(Math.toRadians(23.0));
      double var8 = var6 * aspect(var2);
      float[][] var10 = new float[TILTS.length][SIDES.length];

      for (int var11 = 0; var11 < TILTS.length; var11++) {
         for (int var12 = 0; var12 < SIDES.length; var12++) {
            class_243 var13 = portraitAt(var4, var1.method_36454() + SIDES[var12], TILTS[var11], var5 * 1.1F, var8, var6);
            var10[var11][var12] = clearance(var0, var1, var4, var13);
         }
      }

      for (float var14 : clearing ? new float[]{0.92F} : new float[]{0.92F, 0.5F}) {
         for (int var15 = 0; var15 < TILTS.length; var15++) {
            for (int var16 = 0; var16 < SIDES.length; var16++) {
               if (Math.abs(SIDES[var16]) <= 90.0F && var10[var15][var16] >= var14) {
                  side = SIDES[var16];
                  tilt = TILTS[var15];
                  return;
               }
            }
         }
      }

      if (clearing) {
         int var21 = 0;
         int var24 = 0;
         int var27 = Integer.MAX_VALUE;

         for (int var29 = 0; var29 < TILTS.length; var29++) {
            for (int var30 = 0; var30 < SIDES.length; var30++) {
               float var31 = var1.method_36454() + SIDES[var30];
               f.j var17 = view(var4, var31, TILTS[var29], var5, var8, var6, frameX, frameY);
               int var18 = f.cost(var0, var1, var3, var17) + (Math.abs(SIDES[var30]) > 90.0F ? 8 : 0) + 3 * var29;
               if (var18 < var27) {
                  var27 = var18;
                  var21 = var29;
                  var24 = var30;
               }
            }
         }

         side = SIDES[var24];
         tilt = TILTS[var21];
      } else {
         int var20 = 0;
         int var23 = 0;

         for (int var26 = 0; var26 < TILTS.length; var26++) {
            for (int var28 = 0; var28 < SIDES.length; var28++) {
               if (var10[var26][var28] > var10[var20][var23] + 0.05F) {
                  var20 = var26;
                  var23 = var28;
               }
            }
         }

         side = SIDES[var23];
         tilt = TILTS[var20];
      }
   }

   private static class_243 portraitAt(class_243 var0, float var1, float var2, float var3, double var4, double var6) {
      return portraitAt(var0, var1, var2, var3, var4, var6, frameX, frameY);
   }

   private static class_243 portraitAt(class_243 var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9) {
      class_243 var10 = class_243.method_1030(var2, var1 + 180.0F);
      class_243 var11 = var10.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var12 = var11.method_1036(var10);
      return var0.method_1020(var10.method_1021(var3)).method_1020(var11.method_1021(var8 * var3 * var4)).method_1020(var12.method_1021(var9 * var3 * var6));
   }

   private static float clearance(class_1937 var0, class_1297 var1, class_243 var2, class_243 var3) {
      class_243 var4 = var3.method_1020(var2);
      double var5 = var4.method_1033();
      if (var5 < 1.0E-4) {
         return 1.0F;
      } else {
         double var7 = var5;

         for (int var9 = 0; var9 < 5; var9++) {
            double var10 = var9 == 1 ? 0.1 : (var9 == 2 ? -0.1 : 0.0);
            double var12 = var9 == 3 ? 0.1 : (var9 == 4 ? -0.1 : 0.0);
            double var14 = var9 != 1 && var9 != 2 ? (var9 == 3 ? -0.1 : 0.0) : 0.1;
            class_243 var16 = var2.method_1031(var10, var12, var14);
            class_243 var17 = var3.method_1031(var10, var12, var14);
            class_3965 var18 = var0.method_17742(f.clip(var16, var17, var1));
            if (var18.method_17783() != class_240.field_1333) {
               var7 = Math.min(var7, var18.method_17784().method_1022(var16) - 0.2);
            }
         }

         return (float)Math.clamp(var7 / var5, Math.min(1.0, 0.7 / var5), 1.0);
      }
   }

   private static double aspect(class_310 var0) {
      return Math.max(0.2, (double)var0.method_22683().method_4489() / Math.max(1, var0.method_22683().method_4506()));
   }

   private static class_243 bezier(class_243 var0, class_243 var1, class_243 var2, class_243 var3, float var4) {
      float var5 = 1.0F - var4;
      double var6 = var5 * var5 * var5;
      double var8 = 3.0F * var5 * var5 * var4;
      double var10 = 3.0F * var5 * var4 * var4;
      double var12 = var4 * var4 * var4;
      return new class_243(
         var0.field_1352 * var6 + var1.field_1352 * var8 + var2.field_1352 * var10 + var3.field_1352 * var12,
         var0.field_1351 * var6 + var1.field_1351 * var8 + var2.field_1351 * var10 + var3.field_1351 * var12,
         var0.field_1350 * var6 + var1.field_1350 * var8 + var2.field_1350 * var10 + var3.field_1350 * var12
      );
   }

   private static s bezier(float var0, float var1, float var2, float var3) {
      return s.bezier(var0, var1, var2, var3);
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   public static String describe() {
      return String.format(
         Locale.ROOT,
         "faced %.1f, engaged %s, wanted %s, path %.3f, side %.0f, orbit %.1f/%.1f, zoom %.2f, room %.2f, at %.2f %.2f %.2f yaw %.1f pitch %.1f, frame %.2f/%.2f, game fov %.1f",
         faced,
         engaged,
         wanted,
         path,
         side,
         orbitYaw,
         orbitPitch,
         zoom,
         room,
         at[0],
         at[1],
         at[2],
         atYaw,
         atPitch,
         frameX,
         frameY,
         gameFov
      );
   }
}
