package dev.uwuclient.oz;

import dev.uwuclient.ex.t;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class w {
   private static final float FRONT = 160.0F;
   private static final float PITCH = 8.0F;
   private static final float FOV = 50.0F;
   private static final float SWING = 1.0F;
   private static final float BACK = 0.4F;
   private static boolean active;
   private static boolean returning;
   private static boolean steering;
   private static class_5498 before = class_5498.field_26664;
   private static float fromYaw;
   private static float fromPitch;
   private static float yaw;
   private static float pitch;
   private static float offsetYaw;
   private static float offsetPitch;
   private static long began;
   private static long endedAt;
   private static float bodyYaw;
   private static float front = 160.0F;
   private static float far = 1.0F;
   private static float farFrom = 1.0F;
   private static float side;
   private static float sideFrom;
   private static float currentSide;
   private static float devFront = Float.NaN;
   private static float devPitch;
   private static float devDistance;
   private static float devFov;

   private w() {
   }

   public static boolean active() {
      return active;
   }

   static boolean returning() {
      return active && returning;
   }

   static boolean steering() {
      return steering;
   }

   static void begin(class_310 var0, h var1) {
      String var2 = e.module().camera.get();
      if (var0.field_1724 != null && !var2.equals("Stay")) {
         float var3 = !var1.walkable && !var2.equals("Behind you") ? 160.0F : 0.0F;
         if (!active) {
            before = var0.field_1690.method_31044();
            fromYaw = var0.field_1724.method_36454();
            fromPitch = var0.field_1724.method_36455();
            if (before == class_5498.field_26666) {
               fromYaw += 180.0F;
               fromPitch = -fromPitch;
            }

            if (before == class_5498.field_26664) {
               var0.field_1690.method_31043(class_5498.field_26665);
            }

            offsetYaw = 0.0F;
            offsetPitch = 0.0F;
            farFrom = 1.0F;
            currentSide = 0.0F;
            began = System.nanoTime();
         } else if (!returning && front == var3 && steering == var1.walkable) {
            farFrom = far;
         } else {
            fromYaw = yaw;
            fromPitch = pitch;
            offsetYaw = 0.0F;
            offsetPitch = 0.0F;
            farFrom = far;
            began = System.nanoTime();
         }

         far = Math.max(var1.duet ? 1.24F : 0.6F, var1.far);
         front = var3;
         steering = var1.walkable;
         sideFrom = currentSide;
         side = var1.duet ? var1.partnerOffset / 2.0F : 0.0F;
         bodyYaw = var0.field_1724.method_36454();
         active = true;
         returning = false;
      }
   }

   static void end() {
      if (active && !returning) {
         returning = true;
         endedAt = System.nanoTime();
         fromYaw = yaw;
         fromPitch = pitch;
         sideFrom = currentSide;
      }
   }

   static void reset() {
      if (active) {
         restore();
      }
   }

   static void tick(class_310 var0) {
      if (active && var0.field_1690.method_31044() == class_5498.field_26664) {
         active = false;
         returning = false;
      }
   }

   private static void restore() {
      class_310 var0 = class_310.method_1551();
      if (before == class_5498.field_26664 && var0.field_1690.method_31044() == class_5498.field_26665) {
         var0.field_1690.method_31043(class_5498.field_26664);
      }

      active = false;
      returning = false;
   }

   static void turn(double var0, double var2) {
      if (!returning) {
         offsetYaw += (float)var0 * 0.15F;
         offsetPitch = class_3532.method_15363(offsetPitch + (float)var2 * 0.15F, -70.0F, 70.0F);
      }
   }

   private static float quick() {
      return t.reduced() ? 0.65F : 1.0F;
   }

   public static boolean place(class_1937 var0, class_1297 var1, float var2, float[] var3, double[] var4) {
      if (!active) {
         return false;
      } else {
         long var5 = System.nanoTime();
         boolean var7 = !Float.isNaN(devFront);
         float var8 = steering ? var1.method_5705(var2) : bodyYaw;
         float var9 = var8 + (var7 ? devFront : front);
         float var10 = var7 ? devPitch : (steering ? var1.method_5695(var2) : 8.0F);
         float var11 = var7 ? devDistance : e.module().distance.floatValue();
         float var12;
         if (!returning) {
            float var13 = ease((float)(var5 - began) / 1.0E9F / (1.0F * quick()));
            yaw = lerpAngle(fromYaw, var9, var13) + offsetYaw;
            pitch = class_3532.method_16439(var13, fromPitch, var10) + offsetPitch;
            var12 = var11 * class_3532.method_16439(var13, farFrom, far);
            currentSide = class_3532.method_16439(var13, sideFrom, side);
         } else {
            float var22 = ease((float)(var5 - endedAt) / 1.0E9F / (0.4F * quick()));
            yaw = lerpAngle(fromYaw, var1.method_5705(var2), var22);
            pitch = class_3532.method_16439(var22, fromPitch, var1.method_5695(var2));
            if (var22 >= 1.0F) {
               restore();
               return false;
            }

            var12 = class_3532.method_16439(var22, var11 * far, 4.0F);
            currentSide = class_3532.method_16439(var22, sideFrom, 0.0F);
         }

         pitch = class_3532.method_15363(pitch, -80.0F, 80.0F);
         class_243 var23 = var1.method_30950(var2).method_1031(0.0, var1.method_17682() * 0.62, 0.0);
         class_243 var14 = var23.method_1019(class_243.method_1030(0.0F, bodyYaw - 90.0F).method_1021(currentSide));
         class_243 var15 = class_243.method_1030(pitch, yaw);
         class_243 var16 = var14.method_1020(var15.method_1021(var12));
         class_3965 var17 = var0.method_17742(new class_3959(var23, var16, class_3960.field_23142, class_242.field_1348, var1));
         class_243 var18 = var16;
         if (var17.method_17783() != class_240.field_1333) {
            class_243 var19 = var16.method_1020(var23);
            double var20 = Math.max(0.3, var17.method_17784().method_1022(var23) - 0.25);
            var18 = var23.method_1019(var19.method_1029().method_1021(var20));
         }

         var3[0] = yaw;
         var3[1] = pitch;
         var4[0] = var18.field_1352;
         var4[1] = var18.field_1351;
         var4[2] = var18.field_1350;
         return true;
      }
   }

   public static float fov(float var0) {
      if (!active) {
         return var0;
      } else {
         long var1 = System.nanoTime();
         float var3 = returning ? 1.0F - ease((float)(var1 - endedAt) / 1.0E9F / (0.4F * quick())) : ease((float)(var1 - began) / 1.0E9F / (1.0F * quick()));
         float var4 = Float.isNaN(devFront) ? 50.0F : devFov;
         return class_3532.method_16439(var3, var0, Math.min(var0, var4));
      }
   }

   static void dev(String[] var0) {
      if (var0.length < 4) {
         devFront = Float.NaN;
      } else {
         devFront = Float.parseFloat(var0[0]);
         devPitch = Float.parseFloat(var0[1]);
         devDistance = Float.parseFloat(var0[2]);
         devFov = Float.parseFloat(var0[3]);
      }
   }

   private static float ease(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F;
   }

   private static float lerpAngle(float var0, float var1, float var2) {
      return var0 + class_3532.method_15393(var1 - var0) * var2;
   }
}
