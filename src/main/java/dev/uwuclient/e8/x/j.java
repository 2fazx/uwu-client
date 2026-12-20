package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class j {
   private j() {
   }

   public static void stride(o var0, n var1, j.c var2, j.c var3) {
      float var4 = var1.sprint;
      float var5 = var1.phase;
      float var6 = (float)Math.cos(var5);
      float var7 = (float)Math.sin(var5);
      float var8 = mix(var2.kneeLead(), var3.kneeLead(), var4);
      float var9 = Math.max(0.0F, (float)Math.sin(var5 + var8));
      float var10 = Math.max(0.0F, -((float)Math.sin(var5 + var8)));
      float var11 = mix(var2.legSwing(), var3.legSwing(), var4);
      float var12 = mix(var2.lift(), var3.lift(), var4);
      var0.rightLegX = var11 * var6 - var12 * var9 * var9;
      var0.leftLegX = -var11 * var6 - var12 * var10 * var10;
      float var13 = mix(var2.knee(), var3.knee(), var4);
      float var14 = mix(var2.kneeRest(), var3.kneeRest(), var4);
      var0.rightKnee = var14 + var13 * var9;
      var0.leftKnee = var14 + var13 * var10;
      float var15 = mix(var2.armSwing(), var3.armSwing(), var4);
      float var16 = mix(var2.armForward(), var3.armForward(), var4);
      float var17 = mix(var2.armOut(), var3.armOut(), var4);
      float var18 = mix(var2.elbow(), var3.elbow(), var4);
      float var19 = mix(var2.pump(), var3.pump(), var4);
      if (var1.rightFree) {
         var0.rightArmX = -var16 - var15 * var6;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = var17;
         var0.rightElbow = var18 + var19 * Math.max(0.0F, var6);
      }

      if (var1.leftFree) {
         var0.leftArmX = -var16 + var15 * var6;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -var17;
         var0.leftElbow = var18 + var19 * Math.max(0.0F, -var6);
      }

      float var20 = mix(var2.lean(), var3.lean(), var4);
      float var21 = -mix(var2.twist(), var3.twist(), var4) * var6;
      var0.lean += var20;
      var0.twist += var21;
      float var22 = mix(var2.snap(), var3.snap(), var4);
      var0.bob = var0.bob + mix(var2.bounce(), var3.bounce(), var4) * (float)Math.pow(Math.abs(var7), 1.0F / Math.max(0.2F, var22));
      var0.roll = var0.roll + mix(var2.roll(), var3.roll(), var4) * var7;
      var0.hips = var0.hips + mix(var2.hips(), var3.hips(), var4) * var7;
      var0.headX -= var20;
      var0.headY -= var21;
      var0.headX = var0.headX + mix(var2.nod(), var3.nod(), var4) * (float)Math.cos(2.0F * var5);
   }

   public static void busyArms(o var0, o var1, n var2) {
      if (!var2.rightFree) {
         var0.rightArmX = var1.rightArmX;
         var0.rightArmY = var1.rightArmY;
         var0.rightArmZ = var1.rightArmZ;
         var0.rightElbow = 0.0F;
      }

      if (!var2.leftFree) {
         var0.leftArmX = var1.leftArmX;
         var0.leftArmY = var1.leftArmY;
         var0.leftArmZ = var1.leftArmZ;
         var0.leftElbow = 0.0F;
      }
   }

   public static float breath(n var0, float var1) {
      return (float)Math.sin(var0.time * 2.0F * Math.PI / var1);
   }

   public static float mix(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static float clamp01(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static float smooth(float var0) {
      var0 = clamp01(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static float easeOut(float var0) {
      var0 = clamp01(var0);
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   public static float easeIn(float var0) {
      var0 = clamp01(var0);
      return var0 * var0 * var0;
   }

   public static float easeInOut(float var0) {
      var0 = clamp01(var0);
      return var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F;
   }

   public static float hold(float var0, float var1, float var2) {
      if (var0 <= 0.0F || var0 >= 1.0F) {
         return 0.0F;
      } else if (var0 < var1) {
         return easeInOut(var0 / var1);
      } else {
         return var0 > 1.0F - var2 ? easeInOut((1.0F - var0) / var2) : 1.0F;
      }
   }

   public static float spring(float var0) {
      var0 = clamp01(var0);
      return 1.0F - (float)(Math.cos(var0 * Math.PI * 2.5) * Math.exp(-5.0F * var0));
   }

   public record c(
      float legSwing,
      float knee,
      float kneeRest,
      float kneeLead,
      float lift,
      float armSwing,
      float armForward,
      float armOut,
      float elbow,
      float pump,
      float lean,
      float twist,
      float bounce,
      float snap,
      float roll,
      float hips,
      float nod
   ) {
      public static j.c mix(j.c var0, j.c var1, float var2) {
         if (var2 <= 0.0F) {
            return var0;
         } else {
            return var2 >= 1.0F
               ? var1
               : new j.c(
                  j.mix(var0.legSwing, var1.legSwing, var2),
                  j.mix(var0.knee, var1.knee, var2),
                  j.mix(var0.kneeRest, var1.kneeRest, var2),
                  j.mix(var0.kneeLead, var1.kneeLead, var2),
                  j.mix(var0.lift, var1.lift, var2),
                  j.mix(var0.armSwing, var1.armSwing, var2),
                  j.mix(var0.armForward, var1.armForward, var2),
                  j.mix(var0.armOut, var1.armOut, var2),
                  j.mix(var0.elbow, var1.elbow, var2),
                  j.mix(var0.pump, var1.pump, var2),
                  j.mix(var0.lean, var1.lean, var2),
                  j.mix(var0.twist, var1.twist, var2),
                  j.mix(var0.bounce, var1.bounce, var2),
                  j.mix(var0.snap, var1.snap, var2),
                  j.mix(var0.roll, var1.roll, var2),
                  j.mix(var0.hips, var1.hips, var2),
                  j.mix(var0.nod, var1.nod, var2)
               );
         }
      }
   }
}
