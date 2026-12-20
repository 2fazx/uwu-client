package dev.uwuclient.u.g;

import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class z {
   private static final float TILT = 0.1F;
   private static final Matrix3f VANILLA = new Matrix3f(
      new Matrix4f().rotateY(rad(45.0F)).rotateZ(rad(120.0F)).rotateX(rad(200.0F)).rotateY(rad(-135.0F)).rotateZ(0.1F)
   );
   final Vector3f fist = new Vector3f(0.45F, -0.42F, -0.85F);
   float yaw = 30.0F;
   float pitch = 30.0F;
   float twist;
   float reach = 0.9F;
   float lean = 30.0F;
   float tilt = 25.0F;
   float face;
   final Vector3f hold = new Vector3f();
   final Vector3f grip = new Vector3f();
   final Vector3f along = new Vector3f(0.0F, 1.0F, 0.0F);
   final Vector3f flat = new Vector3f(0.0F, 0.0F, 1.0F);
   float scale = 1.0F;
   final Vector3f spinAt = new Vector3f();
   final Vector3f tumbleAt = new Vector3f();
   final Vector3f rollAt = new Vector3f();
   float springHz = 7.5F;
   float springZeta = 0.62F;
   final Vector3f elbow = new Vector3f();
   float elbowHz = 4.5F;
   float elbowZeta = 0.8F;
   final float[] rest = new float[18];
   i assembly = i.RIGID;
   private final Vector3f along0 = new Vector3f();
   private final Vector3f shoulder = new Vector3f();
   private final Matrix3f armRest = new Matrix3f();
   private final Matrix3f wrist = new Matrix3f();
   private final Matrix4f canon = new Matrix4f();
   private final Vector3f spinC = new Vector3f();
   private final Vector3f tumbleC = new Vector3f();
   private final Vector3f rollC = new Vector3f();
   private final Vector3f scratchA = new Vector3f();
   private final Vector3f scratchB = new Vector3f();
   private final Vector3f scratchC = new Vector3f();
   private final Vector3f scratchHandA = new Vector3f();
   private final Vector3f scratchForeA = new Vector3f();
   private final Vector3f scratchForeB = new Vector3f();
   private final Vector3f scratchFlyP = new Vector3f();
   private final Vector3f scratchFlyA = new Vector3f();
   private final Vector3f scratchFlyB = new Vector3f();
   private final Vector3f scratchFlyC = new Vector3f();
   private final Matrix3f scratchM3a = new Matrix3f();
   private final Matrix3f scratchM3b = new Matrix3f();
   private final Matrix3f scratchM3c = new Matrix3f();
   private final Matrix4f scratchM4a = new Matrix4f();
   private final Matrix4f scratchM4b = new Matrix4f();
   private final Matrix4f scratchM4c = new Matrix4f();
   private final Matrix4f scratchM4d = new Matrix4f();
   private final Matrix4f scratchM4e = new Matrix4f();
   private final Matrix4f scratchLocal = new Matrix4f();
   private final Matrix4f scratchRootLocal = new Matrix4f();
   private final Quaternionf scratchQ1 = new Quaternionf();
   private final Quaternionf scratchQ2 = new Quaternionf();
   private final Quaternionf scratchQ3 = new Quaternionf();
   private final Quaternionf scratchQ4 = new Quaternionf();
   private final Quaternionf scratchQ5 = new Quaternionf();
   private final float[] scratchPose = new float[18];

   private static float rad(float var0) {
      return (float)Math.toRadians(var0);
   }

   static Vector3f direction(float var0, float var1, Vector3f var2) {
      float var3 = rad(var0);
      float var4 = rad(var1);
      return var2.set(-Math.sin(var3) * Math.cos(var4), Math.sin(var4), -Math.cos(var3) * Math.cos(var4));
   }

   void prepare() {
      direction(this.yaw, this.pitch, this.along0);
      this.shoulder.set(this.along0).mul(-this.reach).add(this.fist);
      Vector3f var1 = VANILLA.getColumn(1, new Vector3f()).normalize();
      Quaternionf var2 = new Quaternionf().rotationAxis(rad(this.twist), this.along0).mul(new Quaternionf().rotationTo(var1, this.along0));
      this.armRest.set(var2).mul(VANILLA);
      float var3 = rad(this.lean);
      float var4 = rad(this.tilt);
      float var5 = rad(this.face);
      Vector3f var6 = new Vector3f((float)(-Math.sin(var3) * Math.cos(var4)), (float)(Math.cos(var3) * Math.cos(var4)), (float)(-Math.sin(var4))).normalize();
      Vector3f var7 = new Vector3f(0.0F, 0.0F, 1.0F).sub(new Vector3f(var6).mul(var6.z)).normalize();
      Vector3f var8 = new Vector3f(var6).cross(var7);
      var7.mul((float)Math.cos(var5)).add(var8.mul((float)Math.sin(var5)));
      var8 = new Vector3f(var6).cross(var7);
      Matrix3f var9 = new Matrix3f(var8, var6, var7);
      this.wrist.set(this.armRest).transpose().mul(var9);
      Vector3f var10 = new Vector3f(this.along).normalize();
      Vector3f var11 = new Vector3f(this.flat).normalize();
      Vector3f var12 = new Vector3f(var10).cross(var11);
      Matrix3f var13 = new Matrix3f(var12, var10, var11).transpose();
      this.canon.identity().scale(this.scale).mul(new Matrix4f().set(var13)).translate(-this.hold.x, -this.hold.y, -this.hold.z);
      this.canon.transformPosition(this.spinAt, this.spinC);
      this.canon.transformPosition(this.tumbleAt, this.tumbleC);
      this.canon.transformPosition(this.rollAt, this.rollC);
   }

   private static Vector3f fistOnPart(boolean var0, Vector3f var1) {
      return var1.set((var0 ? -0.5F : -1.0F) / 16.0F, 0.5F, 0.0F);
   }

   public z.h solve(float[] var1, boolean var2, float var3, z.h var4) {
      return this.solve(var1, var2, var3, var4, null, null, 0.0F, null, null);
   }

   public z.h solve(float[] var1, boolean var2, float var3, z.h var4, Vector3f var5, j.q var6, float var7, float[] var8, float[] var9) {
      Vector3f var10 = this.scratchA.set(var1[0], var1[1], var1[2]).add(this.fist);
      Matrix3f var11 = this.forearm(var1, var10, null, this.scratchM3a);
      Matrix3f var12 = var5 == null ? var11 : this.forearm(var1, var10, var5, this.scratchM3b);
      Vector3f var13 = var12.transform(fistOnPart(var2, this.scratchB));
      Matrix4f var14 = this.scratchM4a.set(var12).setTranslation(this.scratchC.set(var10).sub(var13));
      var4.arm.set(var14).rotateZ(-0.1F).translate(0.3125F, -(var2 ? 2.5F : 2.0F) / 16.0F, 0.0F);
      var4.fist.set(var12).setTranslation(var10);
      Matrix4f var15 = this.hand(var1, var10, var11, var4.canon);
      float[] var16 = var1;
      if (var6 != null && var8 != null && var9 != null) {
         this.fly(this.hand(var8, null, null, this.scratchM4b), this.hand(var9, null, null, this.scratchM4c), var6, var7, var3, var15);
         System.arraycopy(var1, 0, this.scratchPose, 0, 18);
         var16 = this.scratchPose;

         for (int var17 = 9; var17 <= 14; var17++) {
            var16[var17] = var8[var17] + (var9[var17] - var8[var17]) * var7;
         }
      }

      var15.translate(var16[9], var16[10], var16[11]).scale(var3);
      about(var15, this.spinC, 2, var16[12]);
      about(var15, this.tumbleC, 0, var16[13]);
      about(var15, this.rollC, 1, var16[14]);
      var4.held.set(var15).mul(this.canon);
      var4.root.set(var4.held).mul(this.assembly.root(var1, this.scratchM4d));
      return var4;
   }

   private Matrix3f forearm(float[] var1, Vector3f var2, Vector3f var3, Matrix3f var4) {
      Vector3f var5 = this.scratchForeA.set(var1[6], var1[7], var1[8]).add(this.shoulder);
      if (var3 != null) {
         var5.add(var3);
      }

      Vector3f var6 = this.scratchForeB.set(var2).sub(var5).normalize();
      Quaternionf var7 = this.scratchQ4.rotationAxis(rad(var1[3]), var6).mul(this.scratchQ5.rotationTo(this.along0, var6));
      return var4.set(var7).mul(this.armRest);
   }

   private Matrix4f hand(float[] var1, Vector3f var2, Matrix3f var3, Matrix4f var4) {
      if (var2 == null) {
         var2 = this.scratchHandA.set(var1[0], var1[1], var1[2]).add(this.fist);
      }

      if (var3 == null) {
         var3 = this.forearm(var1, var2, null, this.scratchM3c);
      }

      return var4.set(var3).setTranslation(var2).mul(this.scratchM4e.set(this.wrist)).rotateX(rad(var1[4])).rotateZ(rad(var1[5])).translate(this.grip);
   }

   private void fly(Matrix4f var1, Matrix4f var2, j.q var3, float var4, float var5, Matrix4f var6) {
      Vector3f var7 = (var3.at() == null ? this.scratchFlyP.set(this.tumbleC) : this.canon.transformPosition(var3.at(), this.scratchFlyP)).mul(var5);
      Vector3f var8 = var1.transformPosition(var7, this.scratchFlyA);
      Vector3f var9 = var2.transformPosition(var7, this.scratchFlyB);
      float var10 = var9.y - var8.y;
      float var11 = Math.max(var3.height(), Math.max(var10, 0.0F) + 0.01F);
      float var12 = (float)(Math.sqrt(2.0F * var11) + Math.sqrt(2.0F * (var11 - var10)));
      float var13 = var8.y + (float)Math.sqrt(2.0F * var11) * var12 * var4 - 0.5F * var12 * var12 * var4 * var4;
      Vector3f var14 = this.scratchFlyC.set(var8).lerp(var9, var4);
      var14.y = var13;
      Quaternionf var15 = var1.getNormalizedRotation(this.scratchQ1);
      Quaternionf var16 = var2.getNormalizedRotation(this.scratchQ2);
      Quaternionf var17 = var15.slerp(var16, var4, this.scratchQ3);
      float var18 = (float)((Math.PI * 2) * var4);
      var17.rotateX(var18 * var3.tumble()).rotateZ(var18 * var3.spin()).rotateY(var18 * var3.roll());
      var6.translation(var14).rotate(var17).translate(-var7.x, -var7.y, -var7.z);
   }

   public Matrix4f local(float[] var1, Matrix4f var2) {
      Matrix4f var3 = this.scratchLocal
         .identity()
         .translation(-this.grip.x, -this.grip.y, -this.grip.z)
         .rotateX(rad(var1[4]))
         .rotateZ(rad(var1[5]))
         .translate(this.grip)
         .translate(var1[9], var1[10], var1[11]);
      about(var3, this.spinC, 2, var1[12]);
      about(var3, this.tumbleC, 0, var1[13]);
      about(var3, this.rollC, 1, var1[14]);
      return var2.set(this.canon).invertAffine().mul(var3).mul(this.canon).mul(this.assembly.root(var1, this.scratchRootLocal));
   }

   private static void about(Matrix4f var0, Vector3f var1, int var2, float var3) {
      if (var3 != 0.0F) {
         float var4 = rad(var3);
         var0.translate(var1);
         switch (var2) {
            case 0:
               var0.rotateX(var4);
               break;
            case 1:
               var0.rotateY(var4);
               break;
            default:
               var0.rotateZ(var4);
         }

         var0.translate(-var1.x, -var1.y, -var1.z);
      }
   }

   public i assembly() {
      return this.assembly;
   }

   public float[] rest() {
      return this.rest;
   }

   public static final class h {
      public final Matrix4f arm = new Matrix4f();
      public final Matrix4f fist = new Matrix4f();
      public final Matrix4f canon = new Matrix4f();
      public final Matrix4f held = new Matrix4f();
      public final Matrix4f root = new Matrix4f();
   }
}
