package dev.uwuclient.packages.client.ou;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class k {
   public static final float TAU = (float) (Math.PI * 2);
   public static final int WISPS = 3;
   public static final float GHOST_ORBIT = 1.3F;
   public static final float GHOST_PRECESSION = 11.0F;
   public static final float GHOST_TAIL = 3.1F;
   public static final float GHOST_TILT = 0.6F;
   public static final float CIRCLE_SWEEP = 2.6F;
   public static final float CIRCLE_TAIL = 0.7F;
   public static final float MARKER_ARCS = 0.42F;
   public static final float MARKER_ARROWS = -0.06F;
   public static final float MARKER_BREATH = 1.9F;
   public static final int CRYSTALS = 4;
   public static final float CRYSTAL_ORBIT = 7.5F;
   public static final float CRYSTAL_SPIN = 3.2F;
   public static final float CRYSTAL_BOB = 2.6F;
   public static final float CRYSTAL_HALF = 0.19F;
   public static final float CRYSTAL_GIRDLE = 0.074F;
   public static final float ORBIT_LEAN = 0.44F;
   public static final float ORBIT_ROLL = 0.3F;
   public static final float ORBIT_LEAN_SWAY = 7.0F;
   public static final float ORBIT_ROLL_SWAY = 9.5F;
   public static final float ORBIT_STAR = 2.2F;
   public static final float ORBIT_TRAIL = 2.4F;
   public static final float SQUARE_ROCK = 4.6F;
   public static final float SQUARE_BREATH = 2.0F;
   public static final float SQUARE_TILT = 0.785398F;
   public static final float SQUARE_SWAY = 0.32F;
   public static final float SQUARE_BREATHE = 0.13F;
   public static final float SQUARE_LIFT = 0.06F;
   public static final float HELIX_SPIN = 3.2F;
   public static final float HELIX_RUN = 1.7F;
   public static final float HELIX_TURNS = 1.2F;
   public static final float FOCUS_BREATH = 2.4F;
   public static final float PULSE_BEAT = 1.35F;
   public static final float PULSE_SECOND = 0.26F;
   public static final float PULSE_WAVE = 1.2F;
   public static final float PULSE_ECHO = 0.6F;
   public static final float PULSE_LIFT = 0.12F;
   public static final int SPARKLES = 12;
   public static final float SPARKLE_LIFE = 1.9F;
   public static final float SPARKLE_RISE = 0.24F;
   public static final float SPARKLE_SIZE = 0.16F;

   public static float ghostRadius(float var0) {
      return var0 * 1.35F + 0.14F;
   }

   public static Vector3f ghost(int var0, float var1, float var2, float var3, Vector3f var4) {
      float var5 = var2 + var0 * (float) (Math.PI * 2) / 3.0F;
      float var6 = var1 + var0 * (float) (Math.PI * 2) / 3.0F;
      float var7 = (float)Math.cos(var6) * var3;
      float var8 = (float)Math.sin(var6) * var3;
      float var9 = (float)Math.cos(var5);
      float var10 = (float)Math.sin(var5);
      float var11 = (float)Math.cos(0.6F);
      float var12 = (float)Math.sin(0.6F);
      float var13 = var9 * var7 + var10 * var8;
      float var14 = 0.0F;
      float var15 = var10 * var7 - var9 * var8;
      float var16 = 0.0F;
      return var4.set(
         var7 * var11 + var14 * var12 + var9 * var13 * (1.0F - var11), var15 * var12, var8 * var11 + var16 * var12 + var10 * var13 * (1.0F - var11)
      );
   }

   public static float circleHeight(float var0) {
      return 0.5F - 0.44F * (float)Math.cos(var0);
   }

   public static float circleRadius(float var0) {
      return var0 * 1.45F + 0.05F;
   }

   public static float markerSize(float var0) {
      return Math.clamp(var0 * 0.34F, 0.28F, 1.1F);
   }

   public static float crystalRadius(float var0) {
      return var0 * 1.35F + 0.16F;
   }

   public static Vector3f crystal(int var0, float var1, float var2, float var3, Quaternionf var4, Vector3f var5) {
      float var6 = var1 / 7.5F * (float) (Math.PI * 2) + var0 * (float) (Math.PI * 2) / 4.0F;
      float var7 = (float)Math.sin(var1 / 2.6F * (float) (Math.PI * 2) + var0 * 1.7F);
      float var8 = (var0 % 2 == 0 ? 0.16F : -0.1F) * var3 + var7 * 0.07F;
      float var9 = var1 / 3.2F * (float) (Math.PI * 2) + var0 * 1.3F;
      var4.identity().rotateY(-var6).rotateZ(-0.26F).rotateY(var9);
      return var5.set((float)Math.cos(var6) * var2, var8, (float)Math.sin(var6) * var2);
   }

   public static float orbitRadius(float var0) {
      return var0 * 1.9F + 0.16F;
   }

   public static void orbitAxes(float var0, float var1, float var2, Vector3f var3, Vector3f var4) {
      float var5 = 0.44F + 0.06F * (float)Math.sin(var2 / 7.0F * (float) (Math.PI * 2));
      float var6 = 0.3F + 0.08F * (float)Math.sin(var2 / 9.5F * (float) (Math.PI * 2) + 1.3F);
      float var7 = (float)Math.cos(var6);
      float var8 = (float)Math.sin(var6);
      float var9 = (float)Math.cos(var5);
      float var10 = (float)Math.sin(var5);
      float var13 = var10 * var8;
      float var14 = -var10 * var7;
      float var17 = -var0;
      var3.set(var7 * var1, var8, var7 * var17);
      var4.set(var13 * var1 + var9 * var0, var14, var13 * var17 + var9 * var1);
   }

   public static float squareSize(float var0) {
      return Math.clamp(var0 * 0.16F, 0.15F, 0.65F);
   }

   public static float squareTurn(float var0) {
      return 0.785398F + 0.32F * (float)Math.sin(var0 / 4.6F * (float) (Math.PI * 2));
   }

   public static float squareInnerTurn(float var0) {
      return -0.544F * (float)Math.sin(var0 / 4.6F * (float) (Math.PI * 2) - 0.45F);
   }

   public static float squareBreath(float var0) {
      return 1.0F + 0.13F * (float)Math.sin(var0 / 2.0F * (float) (Math.PI * 2));
   }

   public static float squareInner(float var0) {
      return 0.5F + 0.05F * (float)Math.sin(var0 / 2.0F * (float) (Math.PI * 2) - 0.9F);
   }

   public static float squareCorners(float var0) {
      return 0.5F + 0.5F * (float)Math.sin(var0 / 2.0F * (float) (Math.PI * 2));
   }

   public static float helixRadius(float var0) {
      return var0 * 1.3F + 0.13F;
   }

   public static Vector3f helix(int var0, float var1, float var2, float var3, float var4, float var5, Vector3f var6) {
      float var7 = var1 * 1.2F * (float) (Math.PI * 2) - var2 + var0 * (float) Math.PI;
      return var6.set((float)Math.cos(var7) * var3, var4 + var1 * var5, (float)Math.sin(var7) * var3);
   }

   public static float focusMargin(float var0) {
      return 0.2F + 0.3F * var0;
   }

   public static float focusSnap(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F + 0.55F * (float)Math.exp(-4.6F * var1) * (float)Math.cos(9.738936926522737 * var1) * (1.0F - var1 * var1 * var1);
   }

   public static float focusBreath(float var0) {
      return 1.0F + 0.022F * (float)Math.sin(var0 / 2.4F * (float) (Math.PI * 2));
   }

   public static float focusArms(float var0) {
      return 1.0F - 0.1F * (float)Math.sin(var0 / 2.4F * (float) (Math.PI * 2) + 0.6F);
   }

   public static float pulseReach(float var0) {
      return Math.clamp(var0 * 0.5F, 0.38F, 1.4F);
   }

   public static float pulseHeart(float var0) {
      return Math.clamp(var0 * 0.026F, 0.03F, 0.09F);
   }

   public static float pulseAge(int var0, float var1) {
      float var2 = (float)Math.floor(var1 / 1.35F) - (var0 >> 1);
      return var1 - var2 * 1.35F - ((var0 & 1) == 1 ? 0.26F : 0.0F);
   }

   public static float pulseSpread(float var0) {
      float var1 = Math.clamp(var0 / 1.2F, 0.0F, 1.0F);
      return 0.1F + 0.9F * (1.0F - (float)Math.pow(1.0F - var1, 2.3F));
   }

   public static float pulseFade(float var0) {
      if (!(var0 < 0.0F) && !(var0 >= 1.2F)) {
         float var1 = var0 / 1.2F;
         return (float)Math.pow(1.0F - var1, 1.7F) * smoothstep(0.0F, 0.06F, var1);
      } else {
         return 0.0F;
      }
   }

   public static float pulseSwell(float var0) {
      float var1 = 0.0F;

      for (int var2 = 0; var2 < 2; var2++) {
         float var3 = pulseAge(var2, var0);
         if (var3 >= 0.0F) {
            var1 = Math.max(var1, (float)Math.exp(-var3 / 0.16F) * (var2 == 1 ? 0.6F : 1.0F));
         }
      }

      return var1;
   }

   public static float sparkleRadius(float var0) {
      return var0 * 1.2F + 0.15F;
   }

   public static float sparkle(int var0, float var1, float var2, float var3, float var4, Vector3f var5) {
      float var6 = var1 / 1.9F + (var0 + 0.6F * hash(var0 * 3.17F + var2 * 7.3F)) / 12.0F;
      float var7 = (float)Math.floor(var6);
      float var8 = var6 - var7;
      float var9 = var0 * 7.131F + var7 * 1.733F + var2 * 13.7F;
      float var10 = (float) (Math.PI * 2) * fract(var0 * 0.618034F + var7 * 0.381966F + 0.3F * hash(var9));
      float var11 = 0.03F + 0.99F * fract(var0 * 0.7548777F + var7 * 0.5698403F + 0.25F * hash(var9 + 1.0F));
      float var12 = var3 * (0.86F + 0.32F * hash(var9 + 2.0F));
      var5.set((float)Math.cos(var10) * var12, var11 * var4 + var8 * 0.24F, (float)Math.sin(var10) * var12);
      float var13 = smoothstep(0.0F, 0.2F, var8) * (1.0F - smoothstep(0.42F, 1.0F, var8));
      return var13 * (0.7F + 0.5F * hash(var9 + 3.0F));
   }

   public static float sparkleTurn(int var0, float var1) {
      return 0.32F * (float)Math.sin(var1 * 1.3F + var0 * 2.17F);
   }

   public static float hash(float var0) {
      double var1 = Math.sin(var0 * 12.9898) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   private static float fract(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   public static float easeOut(float var0) {
      float var1 = 1.0F - Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1;
   }

   public static float easeOutBack(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.3F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private k() {
   }

}
