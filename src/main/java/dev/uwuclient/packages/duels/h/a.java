package dev.uwuclient.packages.duels.h;

import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.h.h;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class a {
   static final float STIFFNESS = 13.0F;
   static final float TOP_SPEED = 720.0F;
   private static final float TICK = 0.05F;
   private static final float HURRY = 2.5F;
   static final float ONSET = 0.035F;
   private static boolean holding;
   private static t camera;
   private static boolean hurry;
   private static float goalYaw;
   private static float goalPitch;
   private static float handYaw;
   private static float handPitch;
   private static float yawSpeed;
   private static float pitchSpeed;
   private static float turned;
   private static final c travelView = new c();
   private static boolean travelling;
   private static int travelTick;
   private static boolean driving;
   private static boolean forward;
   private static boolean back;
   private static boolean left;
   private static boolean right;
   private static boolean jump;
   private static boolean sprint;

   private a() {
   }

   public static void take(class_746 var0, t var1) {
      take(var0, var1, false);
   }

   public static void takeForTravel(class_310 var0, class_746 var1, t var2) {
      take(var1, var2, true);
      tick(var0);
      hurry = false;
   }

   public static void resetTravelView(class_746 var0) {
      if (travelling) {
         goalYaw = var0.method_36454();
         goalPitch = var0.method_36455();
         travelView.reset(goalYaw, goalPitch);
         keys(false, false, false, false, false, false);
      }
   }

   private static void take(class_746 var0, t var1, boolean var2) {
      camera = var1;
      if (!holding || travelling != var2) {
         B0.m81();
         holding = true;
         travelling = var2;
         goalYaw = handYaw = var0.method_36454();
         goalPitch = handPitch = var0.method_36455();
         yawSpeed = 0.0F;
         pitchSpeed = 0.0F;
         if (var2) {
            travelView.reset(goalYaw, goalPitch);
            travelTick = var0.field_6012 - 1;
         }

         turned = 0.05F;
      }

      driving = true;
      keys(false, false, false, false, false, false);
   }

   public static void release() {
      holding = false;
      travelling = false;
      hurry = false;
      driving = false;
      keys(false, false, false, false, false, false);
   }

   public static void hurry(boolean var0) {
      hurry = var0;
   }

   public static float hurriedStiffness() {
      return 13.0F * camera.floatValue() * (dev.uwuclient.ex.t.reduced() ? 0.7F : 1.0F) * 2.5F;
   }

   public static boolean holdsView() {
      return holding;
   }

   public static void look(float var0, float var1) {
      goalYaw = var0;
      goalPitch = class_3532.method_15363(var1, -90.0F, 90.0F);
   }

   public static void lookPitch(float var0) {
      goalPitch = class_3532.method_15363(var0, -90.0F, 90.0F);
   }

   public static float goalYaw() {
      return goalYaw;
   }

   public static float goalPitch() {
      return goalPitch;
   }

   public static void snap(class_746 var0) {
      if (holding) {
         turn(var0, class_3532.method_15393(goalYaw - var0.method_36454()), goalPitch - var0.method_36455());
         handYaw = goalYaw;
         handPitch = goalPitch;
         yawSpeed *= 0.5F;
         pitchSpeed *= 0.5F;
      }
   }

   public static float offAngle(class_746 var0) {
      class_243 var1 = h.direction(var0.method_36454(), var0.method_36455());
      class_243 var2 = h.direction(goalYaw, goalPitch);
      return (float)Math.toDegrees(Math.acos(class_3532.method_15350(var1.method_1026(var2), -1.0, 1.0)));
   }

   public static float offGoal(class_746 var0) {
      float var1 = class_3532.method_15393(goalYaw - var0.method_36454());
      float var2 = goalPitch - var0.method_36455();
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   public static void frame(class_310 var0) {
      float var1 = Math.min(var0.method_61966().method_60637(true), 1.0F) * 0.05F - turned;
      if (var1 > 0.0F) {
         step(var0, var1);
         turned += var1;
      }
   }

   public static void tick(class_310 var0) {
      if (travelling && var0.field_1724 != null) {
         if (travelTick == var0.field_1724.field_6012) {
            return;
         }

         travelTick = var0.field_1724.field_6012;
      }

      float var1 = 0.05F - turned;
      turned = 0.0F;
      if (var1 > 0.0F) {
         step(var0, var1);
      }
   }

   private static void step(class_310 var0, float var1) {
      class_746 var2 = var0.field_1724;
      if (holding && var2 != null) {
         float var3 = camera.floatValue() * (dev.uwuclient.ex.t.reduced() ? 0.7F : 1.0F) * (hurry ? 2.5F : 1.0F);
         if (travelling) {
            float var12 = var2.method_36454();
            float var13 = var2.method_36455();
            travelView.advance(var12, var13, goalYaw, goalPitch, var3, var1);
            turn(var2, travelView.yaw() - var12, travelView.pitch() - var13);
         } else {
            float var4 = 13.0F * var3;
            float var5 = 720.0F * var3;
            float var6 = 1.0F - (float)Math.exp(-var1 * var3 / 0.035F);
            handYaw = handYaw + class_3532.method_15393(goalYaw - handYaw) * var6;
            handPitch = handPitch + (goalPitch - handPitch) * var6;
            float var7 = class_3532.method_15393(handYaw - var2.method_36454());
            float var8 = handPitch - var2.method_36455();
            yawSpeed = yawSpeed + (var4 * var4 * var7 - 2.0F * var4 * yawSpeed) * var1;
            pitchSpeed = pitchSpeed + (var4 * var4 * var8 - 2.0F * var4 * pitchSpeed) * var1;
            float var9 = (float)Math.sqrt(yawSpeed * yawSpeed + pitchSpeed * pitchSpeed);
            if (var9 > var5) {
               yawSpeed *= var5 / var9;
               pitchSpeed *= var5 / var9;
            }

            float var10 = yawSpeed * var1;
            float var11 = pitchSpeed * var1;
            if (Math.abs(var10) > Math.abs(var7)) {
               var10 = var7;
               yawSpeed = 0.0F;
            }

            if (Math.abs(var11) > Math.abs(var8)) {
               var11 = var8;
               pitchSpeed = 0.0F;
            }

            turn(var2, var10, var11);
         }
      }
   }

   private static void turn(class_746 var0, float var1, float var2) {
      if (Math.abs(var1) > 1.0E-5F || Math.abs(var2) > 1.0E-5F) {
         var0.method_5872(var1 / 0.15F, var2 / 0.15F);
      }
   }

   public static void keys(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      forward = var0;
      back = var1;
      left = var2;
      right = var3;
      jump = var4;
      sprint = var5;
   }

   public static boolean jumpHeld() {
      return jump;
   }

   public static String key(char var0) {
      boolean var1 = switch (var0) {
         case 'A' -> left;
         case 'D' -> right;
         case 'J' -> jump;
         case 'S' -> back;
         case 'W' -> forward;
         default -> sprint;
      };
      return var1 ? String.valueOf(var0) : "-";
   }

   public static class_10185 shape(class_10185 var0) {
      return !driving ? var0 : new class_10185(forward, back, left, right, jump, false, sprint);
   }

   public static boolean driving() {
      return driving;
   }

   public static class_241 moveVector(class_10185 var0) {
      return new class_241(impulse(var0.comp_3161(), var0.comp_3162()), impulse(var0.comp_3159(), var0.comp_3160())).method_35581();
   }

   private static float impulse(boolean var0, boolean var1) {
      return var0 == var1 ? 0.0F : (var0 ? 1.0F : -1.0F);
   }

   static {
      camera = y.MACE_BOT.camera;
   }
}
