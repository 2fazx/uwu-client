package dev.uwuclient.packages.client.qr;

import dev.uwuclient.mixin.M1706;
import java.lang.ref.WeakReference;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class p {
   private static final float HANDOVER = 0.5F;
   private static final float GAIN = 0.42F;
   private static final float ACCELERATION = 0.4F;
   private static final float PITCH_SPEED = 0.65F;
   private static boolean active;
   private static boolean claimed;
   private static float yaw;
   private static float pitch;
   private static float yawO;
   private static float pitchO;
   private static float yawVelocity;
   private static float pitchVelocity;
   private static final y AURA_TURN = new y();
   private static boolean auraTurning;
   private static final t NETWORK_YAW = new t();
   private static WeakReference<class_746> networkPlayer = new WeakReference<>(null);
   private static float body;
   private static float bodyO;
   private static boolean bodySeeded;
   private static boolean worldPass;

   private p() {
   }

   public static boolean active() {
      return active;
   }

   public static float sentYaw(float var0) {
      return active ? yaw : var0;
   }

   public static float packetYaw(class_746 var0, float var1) {
      t var2 = networkYaw(var0);
      if (var0.method_5765()) {
         var2.reset();
         return var1;
      } else {
         return var2.movement(((M1706)var0).uwuclient$yRotLast(), var1, active, yaw);
      }
   }

   public static float packetViewYaw(class_746 var0, float var1) {
      return var0.method_5765() ? var1 : networkYaw(var0).camera(((M1706)var0).uwuclient$yRotLast(), var1, active);
   }

   private static t networkYaw(class_746 var0) {
      if (networkPlayer.get() != var0) {
         networkPlayer = new WeakReference<>(var0);
         NETWORK_YAW.reset();
      }

      return NETWORK_YAW;
   }

   public static float sentPitch(float var0) {
      return active ? pitch : var0;
   }

   public static float yaw(class_746 var0) {
      return active ? yaw : var0.method_36454();
   }

   public static float pitch(class_746 var0) {
      return active ? pitch : var0.method_36455();
   }

   public static class_243 look(class_746 var0) {
      return direction(yaw(var0), pitch(var0));
   }

   public static class_243 direction(float var0, float var1) {
      float var2 = var1 * (float) (Math.PI / 180.0);
      float var3 = -var0 * (float) (Math.PI / 180.0);
      float var4 = class_3532.method_15362(var2);
      return new class_243(class_3532.method_15374(var3) * var4, -class_3532.method_15374(var2), class_3532.method_15362(var3) * var4);
   }

   public static void claim() {
      claimed = true;
   }

   public static boolean takeClaim() {
      boolean var0 = claimed;
      claimed = false;
      return var0;
   }

   public static void turnTowards(class_746 var0, float var1, float var2, float var3, float var4, float var5) {
      if (auraTurning) {
         auraTurning = false;
         AURA_TURN.reset();
         pitchVelocity = 0.0F;
         yawVelocity = 0.0F;
      }

      start(var0);
      step(var0, var1, var2, var3, var4, var5);
   }

   public static void turnAuraTowards(class_746 var0, float var1, float var2, float var3, float var4, float var5) {
      if (!auraTurning || !active) {
         AURA_TURN.reset();
         auraTurning = true;
      }

      start(var0);
      auraStep(var1, var2, var3, var4, var5);
   }

   private static void start(class_746 var0) {
      if (!active) {
         active = true;
         yaw = packetViewYaw(var0, var0.method_36454());
         pitch = var0.method_36455();
         yawVelocity = 0.0F;
         pitchVelocity = 0.0F;
      }
   }

   private static void auraStep(float var0, float var1, float var2, float var3, float var4) {
      yawO = yaw;
      pitchO = pitch;
      y.e var5 = AURA_TURN.step(yaw, pitch, var0, var1, var2, var3, var4, (Double)class_310.method_1551().field_1690.method_42495().method_41753());
      yaw = var5.yaw();
      pitch = var5.pitch();
   }

   public static void release(class_746 var0, float var1) {
      if (!active) {
         yaw = yawO = var0.method_36454();
         pitch = pitchO = var0.method_36455();
      } else {
         if (auraTurning) {
            auraStep(var0.method_36454(), var0.method_36455(), 0.0F, 0.0F, var1);
         } else {
            step(var0, var0.method_36454(), var0.method_36455(), 0.0F, 0.0F, var1);
         }

         float var2 = auraTurning
            ? (float)Math.min(
               0.5, y.quantum((Double)class_310.method_1551().field_1690.method_42495().method_41753()) * 0.51 + Math.max(Math.ulp(yaw), Math.ulp(pitch)) * 4.0
            )
            : 0.5F;
         if (Math.abs(class_3532.method_15393(var0.method_36454() - yaw)) < var2 && Math.abs(var0.method_36455() - pitch) < var2) {
            active = false;
            auraTurning = false;
            AURA_TURN.reset();
            yawVelocity = 0.0F;
            pitchVelocity = 0.0F;
         }
      }
   }

   public static void turnDirect(class_746 var0, float var1, float var2, float var3) {
      if (auraTurning) {
         auraTurning = false;
         AURA_TURN.reset();
      }

      start(var0);
      yawO = yaw;
      pitchO = pitch;
      float var4 = class_3532.method_15393(var1 - yaw);
      float var5 = class_3532.method_15363(var2, -90.0F, 90.0F) - pitch;
      float var6 = (float)Math.sqrt(var4 * var4 + var5 * var5);
      float var7 = var6 > var3 && var6 > 1.0E-4F ? var3 / var6 : 1.0F;
      yaw += var4 * var7;
      pitch = class_3532.method_15363(pitch + var5 * var7, -90.0F, 90.0F);
      pitchVelocity = 0.0F;
      yawVelocity = 0.0F;
   }

   public static void hold() {
      yawO = yaw;
      pitchO = pitch;
      pitchVelocity = 0.0F;
      yawVelocity = 0.0F;
      AURA_TURN.reset();
   }

   private static void step(class_746 var0, float var1, float var2, float var3, float var4, float var5) {
      yawO = yaw;
      pitchO = pitch;
      float var6 = class_3532.method_15393(var1 - yaw);
      float var7 = var2 - pitch;
      float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
      float var9 = class_3532.method_15363(var3, -var5, var5);
      float var10 = class_3532.method_15363(var4, -var5, var5);
      if (var8 > 1.0E-4F) {
         float var11 = Math.min(var5, var8 * 0.42F);
         var9 += var6 / var8 * var11;
         var10 += var7 / var8 * var11;
      }

      float var16 = (float)Math.sqrt(var9 * var9 + var10 * var10);
      if (var16 > var5) {
         var9 *= var5 / var16;
         var10 *= var5 / var16;
      }

      float var12 = var9 - yawVelocity;
      float var13 = var10 - pitchVelocity;
      float var14 = (float)Math.sqrt(var12 * var12 + var13 * var13);
      float var15 = var5 * 0.4F;
      if (var14 > var15) {
         var12 *= var15 / var14;
         var13 *= var15 / var14;
      }

      yawVelocity += var12;
      pitchVelocity = class_3532.method_15363(pitchVelocity + var13, -var5 * 0.65F, var5 * 0.65F);
      yaw = yaw + yawVelocity;
      pitch = class_3532.method_15363(pitch + pitchVelocity, -90.0F, 90.0F);
   }

   public static void serverHasView(class_746 var0) {
      networkYaw(var0).reset();
      alignAimWithView(var0, var0.method_36454());
      M1706 var1 = (M1706)var0;
      var1.uwuclient$setYRotLast(var0.method_36454());
      var1.uwuclient$setXRotLast(var0.method_36455());
   }

   public static void serverHasItemView(class_746 var0) {
      alignAimWithView(var0, packetViewYaw(var0, var0.method_36454()));
   }

   private static void alignAimWithView(class_746 var0, float var1) {
      AURA_TURN.reset();
      if (active) {
         yawO = var1;
         yaw = var1;
         pitch = pitchO = var0.method_36455();
         yawVelocity = 0.0F;
         pitchVelocity = 0.0F;
      }
   }

   public static void reset() {
      active = false;
      claimed = false;
      auraTurning = false;
      AURA_TURN.reset();
      yawVelocity = 0.0F;
      pitchVelocity = 0.0F;
      bodySeeded = false;
   }

   public static void tickBody(class_746 var0) {
      if (bodySeeded && (active || !(Math.abs(class_3532.method_15393(body - var0.field_6283)) < 0.5F))) {
         bodyO = body;
         float var1 = active ? yaw : var0.method_36454();
         float var2 = body;
         double var3 = var0.method_23317() - var0.field_6014;
         double var5 = var0.method_23321() - var0.field_5969;
         if (var3 * var3 + var5 * var5 > 0.0025000002F) {
            float var7 = (float)class_3532.method_15349(var5, var3) * (180.0F / (float)Math.PI) - 90.0F;
            float var8 = Math.abs(class_3532.method_15393(var1) - var7);
            var2 = 95.0F < var8 && var8 < 265.0F ? var7 - 180.0F : var7;
         }

         if (var0.field_6251 > 0.0F) {
            var2 = var1;
         }

         body = body + class_3532.method_15393(var2 - body) * 0.3F;
         float var9 = class_3532.method_15393(var1 - body);
         float var10 = var0.method_6039() ? 15.0F : 50.0F;
         if (Math.abs(var9) > var10) {
            body = body + (var9 - Math.signum(var9) * var10);
         }
      } else {
         body = var0.field_6283;
         bodyO = var0.field_6220;
         bodySeeded = true;
      }
   }

   public static void bodyTurned() {
      if (!active) {
         bodySeeded = false;
      }
   }

   public static void setWorldPass(boolean var0) {
      worldPass = var0;
   }

   public static void pose(class_1309 var0, class_10042 var1, float var2) {
      boolean var3 = bodySeeded && Math.abs(class_3532.method_15393(body - var0.field_6283)) >= 0.5F;
      if (worldPass && (active || var3) && !var0.method_6113() && !var0.method_6128() && !var0.method_6123()) {
         boolean var4 = var1.field_53455;
         float var5 = var1.field_53446 + (var4 ? -var1.field_53447 : var1.field_53447);
         float var6 = var4 ? -var1.field_53448 : var1.field_53448;
         if (active) {
            var5 = class_3532.method_17821(var2, yawO, yaw);
            var6 = class_3532.method_16439(var2, pitchO, pitch);
         }

         float var7 = var0.method_5765() ? var1.field_53446 : class_3532.method_17821(var2, bodyO, body);
         float var8 = class_3532.method_15393(var5 - var7);
         if (var0.method_5765()) {
            var8 = class_3532.method_15363(var8, -85.0F, 85.0F);
         }

         var1.field_53446 = var7;
         var1.field_53447 = var4 ? -var8 : var8;
         var1.field_53448 = var4 ? -var6 : var6;
      }
   }

}
