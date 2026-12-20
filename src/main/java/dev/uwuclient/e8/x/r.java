package dev.uwuclient.e8.x;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.oq.o;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class r {
   public static final int NONE = 0;
   public static final int OFF = 1;
   public static final int ON = 2;
   public static final float GRIP = 0.3F;
   public static final float FREE = 0.95F;
   public static final float RELEASE = 1.85F;
   public static final float OFF_END = 2.3F;
   public static final float THWIP = 0.3F;
   public static final float CATCH = 0.6F;
   public static final float LIFTED = 0.95F;
   public static final float SEATED = 1.35F;
   public static final float ON_END = 1.95F;
   private static final float PULL = 0.42F;
   private static final float PALM = 9.4F;
   private static final Vector3f GRIP_POINT = new Vector3f(-0.6F, -7.7F, 1.2F);
   private static final float SHELL_DROP = 1.0F;
   private static final Vector3f RIGHT_EDGE = new Vector3f(-3.0F, -1.8F, -0.2F);
   private static final Vector3f LEFT_EDGE = new Vector3f(3.0F, -1.8F, -0.2F);
   private static final Vector3f RIGHT_JAW = new Vector3f(-2.6F, -1.6F, -1.0F);
   private static final Vector3f LEFT_JAW = new Vector3f(2.6F, -1.6F, -1.0F);
   private static final Vector3f RIGHT_ELBOW = new Vector3f(-1.0F, 0.35F, 0.3F);
   private static final Vector3f LEFT_ELBOW = new Vector3f(1.0F, 0.35F, 0.3F);
   private static final Vector3f PULLED = new Vector3f(-2.4F, -2.6F, -8.6F);
   private static final Vector3f FOLD_GRIP = new Vector3f(0.0F, -0.5F, -3.9F);
   private static final Quaternionf HANG = new Quaternionf().rotationY((float) Math.PI).rotateX((float) (-Math.PI / 2));
   private static final float BUNCH = 0.12F;
   private static final float OPEN = 0.18F;
   private static final Vector3f CAUGHT = new Vector3f(-2.8F, 3.8F, -6.6F);
   private static final Matrix4f HEAD = new Matrix4f();
   private static final Matrix4f M = new Matrix4f();
   private static final Vector3f TARGET = new Vector3f();
   private static final Vector3f REST = new Vector3f();
   private static final Vector3f V = new Vector3f();
   private static final Vector3f W = new Vector3f();
   private static final Vector3f S = new Vector3f();
   private static final Vector3f E = new Vector3f();
   private static final Quaternionf HEAD_TURN = new Quaternionf();
   private static final Quaternionf R = new Quaternionf();
   private static final Quaternionf R2 = new Quaternionf();
   private static final Quaternionf FOREARM = new Quaternionf();

   private r() {
   }

   public static boolean bare(int var0, float var1) {
      return var0 == 1 ? var1 >= 0.3F : var0 == 2 && var1 < 1.35F;
   }

   public static float length(int var0) {
      return var0 == 1 ? 2.3F : (var0 == 2 ? 1.95F : 0.0F);
   }

   public static void pose(o var0, n var1) {
      float var2 = var1.maskTime;
      if (var1.mask == 1) {
         float var3 = 0.5F * j.easeInOut(var2 / 0.3F) + 0.14F * j.smooth((var2 - 0.42F) / 0.53F);
         float var4 = j.spring((var2 - 0.95F + 0.05F) / 0.45F);
         var0.headX = j.mix(var0.headX + var3, var0.headX - 0.04F, var4);
         var0.headY = var0.headY - 0.12F * j.hold(var2 / 0.95F, 0.3F, 0.2F);
         float var5 = j.clamp01((var2 - 0.95F - 0.12F) / 0.55F);
         if (var5 > 0.0F && var5 < 1.0F) {
            var0.headY = var0.headY + 0.34F * (float)Math.sin(var5 * Math.PI * 2.0 * 2.5) * (1.0F - var5);
            var0.headZ = var0.headZ + 0.08F * (float)Math.sin(var5 * Math.PI * 2.0 * 2.5 + 0.8F) * (1.0F - var5);
         }

         var0.lean = var0.lean + 0.12F * j.hold(var2 / 0.95F, 0.35F, 0.15F);
         var0.twist = var0.twist - 0.1F * j.hold(var2 / 0.95F, 0.4F, 0.2F);
         var0.twist = var0.twist + 0.16F * j.hold((var2 - 1.62F) / 0.5F, 0.4F, 0.6F);
         if (var1.rightFree) {
            float var6 = j.hold(var2 / 1.15F, 0.3F, 0.3F);
            var0.rightArmX = j.mix(var0.rightArmX, -2.6F, var6);
            var0.rightArmZ = j.mix(var0.rightArmZ, -0.2F, var6);
            var0.rightElbow = j.mix(var0.rightElbow, 0.6F, var6);
         }

         if (var1.leftFree) {
            float var9 = j.hold(var2 / 1.25F, 0.35F, 0.3F);
            var0.leftArmZ = j.mix(var0.leftArmZ, -0.32F, var9);
            var0.leftArmX = j.mix(var0.leftArmX, -0.3F, var9);
            var0.leftElbow = j.mix(var0.leftElbow, 0.55F, var9);
         }
      } else if (var1.mask == 2) {
         float var7 = j.hold(var2 / 0.70000005F, 0.35F, 0.25F);
         var0.headY = j.mix(var0.headY, var1.maskYaw, var7 * 0.8F);
         var0.headX = j.mix(var0.headX, var1.maskPitch, var7 * 0.7F);
         var0.twist = var0.twist + 0.35F * var1.maskYaw * var7;
         var0.headX = var0.headX + 0.28F * j.hold((var2 - 0.95F + 0.1F) / 0.50000006F, 0.5F, 0.3F);
         var0.headX = var0.headX + 0.12F * j.hold((var2 - 1.35F) / 0.45F, 0.3F, 0.6F);
         float var8 = j.hold((var2 - 0.6F) / 1.35F, 0.2F, 0.3F);
         if (var1.rightFree) {
            var0.rightArmX = j.mix(var0.rightArmX, -1.5F, j.hold(var2 / 1.95F, 0.12F, 0.2F));
            var0.rightElbow = j.mix(var0.rightElbow, 0.8F, var8);
         }

         if (var1.leftFree) {
            var0.leftArmX = j.mix(var0.leftArmX, -2.4F, var8);
            var0.leftArmZ = j.mix(var0.leftArmZ, 0.2F, var8);
            var0.leftElbow = j.mix(var0.leftElbow, 1.2F, var8);
         }
      }
   }

   public static void figure(d var0, n var1, r.e var2, Vector3f var3) {
      var2.shown = false;
      var2.folded = false;
      float var4 = var1.maskTime;
      head(var0);
      byte var5 = 2;
      byte var6 = 3;
      B0.m430(var0, var5, 9.4F, REST);
      if (var1.mask == 1) {
         off(var0, var1, var4, var2);
      } else if (var1.mask == 2) {
         on(var0, var1, var4, var2);
      }

      B0.m430(var0, var5, 9.4F, var3);
   }

   private static void off(d var0, n var1, float var2, r.e var3) {
      byte var4 = 2;
      Vector3f var5 = onHead(GRIP_POINT, 0.0F, 0.0F, V);
      float var6 = j.hold(var2 / 0.95F, 0.3F, 0.2F);
      var0.y[var4] = var0.y[var4] - 1.3F * var6;
      if (var2 < 0.3F) {
         float var13 = j.easeInOut(var2 / 0.3F);
         TARGET.set(REST).lerp(var5, var13).add(0.3F, -2.4F * (float)Math.sin(Math.PI * var13), -0.8F * (float)Math.sin(Math.PI * var13));
         reach(var0, var4, TARGET, j.smooth(var2 / 0.18F) * (var1.rightFree ? 1 : 0));
      } else if (var2 < 0.42F) {
         float var12 = (var2 - 0.3F) / 0.119999975F;
         TARGET.set(var5).add(0.0F, -0.25F * j.smooth(var12), -0.1F * j.smooth(var12));
         reach(var0, var4, TARGET, var1.rightFree ? 1.0F : 0.0F);
         place(var3, GRIP_POINT, TARGET, HEAD_TURN, 1.0F, 1.0F + 0.05F * j.smooth(var12), 1.0F);
      } else if (var2 < 0.95F) {
         float var11 = (var2 - 0.42F) / 0.53F;
         float var14 = j.easeInOut(var11);
         TARGET.set(var5).add(0.0F, -0.25F, 0.0F).lerp(PULLED, var14).add(0.0F, -2.4F * (float)Math.sin(Math.PI * var11), 0.0F);
         reach(var0, var4, TARGET, var1.rightFree ? 1.0F : 0.0F);
         float var17 = (float)Math.sin(Math.PI * var11);
         R.set(HEAD_TURN).rotateX(-1.85F * j.easeIn(Math.min(1.0F, var11 * 1.1F)) - 0.25F * var14);
         B0.m430(var0, var4, 9.4F, TARGET);
         place(var3, GRIP_POINT, TARGET, R, 1.0F - 0.07F * var17, 1.05F + 0.3F * var17 - 0.05F * var11, 1.0F - 0.05F * var17);
      } else {
         float var7 = j.easeInOut((var2 - 0.95F) / 0.3F);
         Vector3f var8 = W.set(-3.4F, 4.2F, -6.2F);
         if (var2 < 1.62F) {
            TARGET.set(PULLED).lerp(var8, var7).add(0.0F, 0.35F * (float)Math.sin(var2 * 9.0F) * var7, 0.0F);
         } else if (var2 < 1.85F) {
            float var9 = (var2 - 1.62F) / 0.23000002F;
            TARGET.set(var8).lerp(V.set(-4.8F, 9.2F, -0.6F), j.easeInOut(var9 / 0.45F));
            TARGET.lerp(V.set(-3.0F, 6.4F, -9.0F), j.easeOut((var9 - 0.45F) / 0.45F));
         } else {
            float var15 = (var2 - 1.85F) / 0.44999993F;
            TARGET.set(-3.0F, 6.4F, -9.0F).lerp(V.set(-3.6F, 9.6F, -5.0F), j.easeOut(var15 * 1.6F));
         }

         float var16 = var2 < 1.85F ? 1.0F : 1.0F - j.smooth((var2 - 1.85F - 0.1F) / 0.34999993F);
         reach(var0, var4, TARGET, var16 * (var1.rightFree ? 1 : 0));
         if (var2 < 1.85F) {
            B0.m430(var0, var4, 9.4F, TARGET);
            if (var2 < 1.0699999F) {
               float var10 = j.easeIn((var2 - 0.95F) / 0.12F);
               R.set(HEAD_TURN).rotateX(-2.1F - 0.5F * var10);
               place(var3, GRIP_POINT, TARGET, R, j.mix(0.93F, 0.55F, var10), j.mix(1.0F, 0.45F, var10), j.mix(0.95F, 0.55F, var10));
            } else {
               hang(var3, TARGET, var2 - 0.95F - 0.12F);
            }
         }
      }
   }

   private static void on(d var0, n var1, float var2, r.e var3) {
      byte var4 = 2;
      byte var5 = 3;
      boolean var6 = var1.rightFree;
      boolean var7 = var1.leftFree;
      if (var2 < 0.6F) {
         float var17 = j.smooth(var2 / 0.22F);
         V.set(var1.maskDir[0], var1.maskDir[1], var1.maskDir[2]);
         Vector3f var18 = W.set(var0.x[var4], var0.y[var4], var0.z[var4]).add(V.mul(9.7F));
         float var19 = j.easeIn((var2 - 0.3F - 0.04F) / 0.26000002F);
         float var20 = j.hold((var2 - 0.3F + 0.03F) / 0.1F, 0.3F, 0.7F);
         TARGET.set(var18).add(0.0F, -0.9F * var20, 0.0F).lerp(CAUGHT, var19);
         reach(var0, var4, TARGET, var17 * (var6 ? 1 : 0));
      } else {
         float var8 = j.easeInOut((var2 - 0.6F - 0.08F) / 0.26999998F);
         float var9 = j.easeInOut((var2 - 0.95F) / 0.40000004F);
         float var10 = 7.2F * (1.0F - var9);
         float var11 = j.mix(1.14F, 1.0F, var9);
         float var12 = j.mix(1.05F, 1.0F, var9);
         if (var2 < 1.35F) {
            TARGET.set(CAUGHT).lerp(shellPoint(RIGHT_EDGE, var10, 0.8F * (1.0F - var9), var12, var11, S), var8);
            reach(var0, var4, TARGET, var6 ? 1.0F : 0.0F);
            B0.m430(var0, var4, 9.4F, TARGET);
            if (var2 < 0.78000003F) {
               hang(var3, TARGET, var2 - 0.6F + 0.3F);
            } else {
               float var21 = 0.25F * (float)Math.sin((var2 - 0.6F) * 10.0F) * (1.0F - var8);
               R.identity().rotateX(0.35F + var21).rotateZ(0.25F);
               R.slerp(HEAD_TURN, var8);
               float var22 = j.mix(0.6F, var12, var8);
               float var23 = j.mix(0.55F, var11, var8);
               place(var3, RIGHT_EDGE, TARGET, R, var22, var23, var22);
               if (var7) {
                  float var16 = j.smooth((var2 - 0.6F - 0.12F) / 0.22999996F);
                  W.set(LEFT_EDGE).sub(RIGHT_EDGE).mul(var22, var23, var22);
                  reach(var0, var5, R.transform(W).add(TARGET), var16);
               }
            }
         } else {
            float var13 = (var2 - 1.35F) / 0.6F;
            float var14 = 0.9F * j.hold(var13 / 0.5F, 0.4F, 0.6F);
            float var15 = 1.0F - j.smooth((var13 - 0.35F) / 0.65F);
            reach(var0, var4, onHead(RIGHT_JAW, -var14, 0.0F, TARGET, false), var15 * (var6 ? 1 : 0));
            if (var7) {
               reach(var0, var5, onHead(LEFT_JAW, -var14, 0.0F, TARGET, false), var15);
            }
         }
      }
   }

   private static void hang(r.e var0, Vector3f var1, float var2) {
      float var3 = 0.45F * (float)Math.sin(var2 * 9.0F) * (float)Math.exp(-var2 * 3.2F);
      R.set(HANG).premul(R2.rotationX(var3).rotateZ(0.2F * var3));
      place(var0, FOLD_GRIP, var1, R, 0.92F, 1.0F, 0.82F);
      var0.folded = true;
   }

   private static void reach(d var0, int var1, Vector3f var2, float var3) {
      B0.m431(var0, var1, var2, 9.4F, var1 == 2 ? RIGHT_ELBOW : LEFT_ELBOW, var3);
   }

   private static void head(d var0) {
      byte var1 = 0;
      HEAD.translation(var0.x[var1], var0.y[var1], var0.z[var1])
         .rotateZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1])
         .scale(var0.xScale[var1], var0.yScale[var1], var0.zScale[var1]);
      HEAD_TURN.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]);
   }

   private static Vector3f onHead(Vector3f var0, float var1, float var2, Vector3f var3) {
      return onHead(var0, var1, var2, var3, true);
   }

   private static Vector3f onHead(Vector3f var0, float var1, float var2, Vector3f var3, boolean var4) {
      var3.set(var0.x, var0.y - (var4 ? 1.0F : 0.0F) - var1, var0.z + var2);
      return HEAD.transformPosition(var3);
   }

   private static Vector3f shellPoint(Vector3f var0, float var1, float var2, float var3, float var4, Vector3f var5) {
      var5.set(GRIP_POINT.x + (var0.x - GRIP_POINT.x) * var3, GRIP_POINT.y + (var0.y - GRIP_POINT.y) * var4, GRIP_POINT.z + (var0.z - GRIP_POINT.z) * var3);
      var5.y -= 1.0F + var1;
      var5.z += var2;
      return HEAD.transformPosition(var5);
   }

   private static void place(r.e var0, Vector3f var1, Vector3f var2, Quaternionf var3, float var4, float var5, float var6) {
      M.translation(var2).rotate(var3).scale(var4, var5, var6).translate(-var1.x, -var1.y, -var1.z);
      M.mulLocal(HEAD.invert(new Matrix4f()));
      M.getTranslation(V);
      M.getScale(S);
      B0.m432(M.getNormalizedRotation(R2), E);
      var0.shown = true;
      var0.x = V.x;
      var0.y = V.y;
      var0.z = V.z;
      var0.xRot = E.x;
      var0.yRot = E.y;
      var0.zRot = E.z;
      var0.xScale = S.x;
      var0.yScale = S.y;
      var0.zScale = S.z;
   }

   public static final class e {
      public boolean shown;
      public boolean folded;
      public float x;
      public float y;
      public float z;
      public float xRot;
      public float yRot;
      public float zRot;
      public float xScale = 1.0F;
      public float yScale = 1.0F;
      public float zScale = 1.0F;
   }
}
