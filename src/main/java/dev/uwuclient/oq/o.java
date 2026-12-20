package dev.uwuclient.oq;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class o {
   public float headX;
   public float headY;
   public float headZ;
   public float rightArmX;
   public float rightArmY;
   public float rightArmZ;
   public float leftArmX;
   public float leftArmY;
   public float leftArmZ;
   public float rightLegX;
   public float rightLegY;
   public float rightLegZ;
   public float leftLegX;
   public float leftLegY;
   public float leftLegZ;
   public float rightElbow;
   public float leftElbow;
   public float rightKnee;
   public float leftKnee;
   public float lean;
   public float twist;
   public float bend;
   public float hips;
   public float bob;
   public float shiftX;
   public float shiftZ;
   public float turn;
   public float roll;
   public float pitch;
   private static final Quaternionf QA = new Quaternionf();
   private static final Quaternionf QB = new Quaternionf();
   private static final Vector3f E = new Vector3f();

   public o zero() {
      this.headX = this.headY = this.headZ = 0.0F;
      this.rightArmX = this.rightArmY = this.rightArmZ = this.leftArmX = this.leftArmY = this.leftArmZ = 0.0F;
      this.rightLegX = this.rightLegY = this.rightLegZ = this.leftLegX = this.leftLegY = this.leftLegZ = 0.0F;
      this.rightElbow = this.leftElbow = this.rightKnee = this.leftKnee = 0.0F;
      this.lean = this.twist = this.bend = this.hips = 0.0F;
      this.bob = this.shiftX = this.shiftZ = this.turn = this.roll = this.pitch = 0.0F;
      return this;
   }

   public o set(o var1) {
      this.headX = var1.headX;
      this.headY = var1.headY;
      this.headZ = var1.headZ;
      this.rightArmX = var1.rightArmX;
      this.rightArmY = var1.rightArmY;
      this.rightArmZ = var1.rightArmZ;
      this.leftArmX = var1.leftArmX;
      this.leftArmY = var1.leftArmY;
      this.leftArmZ = var1.leftArmZ;
      this.rightLegX = var1.rightLegX;
      this.rightLegY = var1.rightLegY;
      this.rightLegZ = var1.rightLegZ;
      this.leftLegX = var1.leftLegX;
      this.leftLegY = var1.leftLegY;
      this.leftLegZ = var1.leftLegZ;
      this.rightElbow = var1.rightElbow;
      this.leftElbow = var1.leftElbow;
      this.rightKnee = var1.rightKnee;
      this.leftKnee = var1.leftKnee;
      this.lean = var1.lean;
      this.twist = var1.twist;
      this.bend = var1.bend;
      this.hips = var1.hips;
      this.bob = var1.bob;
      this.shiftX = var1.shiftX;
      this.shiftZ = var1.shiftZ;
      this.turn = var1.turn;
      this.roll = var1.roll;
      this.pitch = var1.pitch;
      return this;
   }

   public o lerp(o var1, float var2) {
      if (var2 <= 0.0F) {
         return this;
      } else if (var2 >= 1.0F) {
         return this.set(var1);
      } else {
         slerp(this.headX, this.headY, this.headZ, var1.headX, var1.headY, var1.headZ, var2);
         this.headX = E.x;
         this.headY = E.y;
         this.headZ = E.z;
         slerp(this.rightArmX, this.rightArmY, this.rightArmZ, var1.rightArmX, var1.rightArmY, var1.rightArmZ, var2);
         this.rightArmX = E.x;
         this.rightArmY = E.y;
         this.rightArmZ = E.z;
         slerp(this.leftArmX, this.leftArmY, this.leftArmZ, var1.leftArmX, var1.leftArmY, var1.leftArmZ, var2);
         this.leftArmX = E.x;
         this.leftArmY = E.y;
         this.leftArmZ = E.z;
         slerp(this.rightLegX, this.rightLegY, this.rightLegZ, var1.rightLegX, var1.rightLegY, var1.rightLegZ, var2);
         this.rightLegX = E.x;
         this.rightLegY = E.y;
         this.rightLegZ = E.z;
         slerp(this.leftLegX, this.leftLegY, this.leftLegZ, var1.leftLegX, var1.leftLegY, var1.leftLegZ, var2);
         this.leftLegX = E.x;
         this.leftLegY = E.y;
         this.leftLegZ = E.z;
         this.rightElbow = this.rightElbow + (var1.rightElbow - this.rightElbow) * var2;
         this.leftElbow = this.leftElbow + (var1.leftElbow - this.leftElbow) * var2;
         this.rightKnee = this.rightKnee + (var1.rightKnee - this.rightKnee) * var2;
         this.leftKnee = this.leftKnee + (var1.leftKnee - this.leftKnee) * var2;
         this.lean = this.lean + (var1.lean - this.lean) * var2;
         this.twist = this.twist + (var1.twist - this.twist) * var2;
         this.bend = this.bend + (var1.bend - this.bend) * var2;
         this.hips = this.hips + (var1.hips - this.hips) * var2;
         this.bob = this.bob + (var1.bob - this.bob) * var2;
         this.shiftX = this.shiftX + (var1.shiftX - this.shiftX) * var2;
         this.shiftZ = this.shiftZ + (var1.shiftZ - this.shiftZ) * var2;
         this.turn = this.turn + (float)Math.IEEEremainder(var1.turn - this.turn, Math.PI * 2) * var2;
         this.roll = this.roll + (var1.roll - this.roll) * var2;
         this.pitch = this.pitch + (var1.pitch - this.pitch) * var2;
         return this;
      }
   }

   private static void slerp(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (var0 == var3 && var1 == var4 && var2 == var5) {
         E.set(var0, var1, var2);
      } else {
         QA.rotationZYX(var2, var1, var0);
         QB.rotationZYX(var5, var4, var3);
         QA.slerp(QB, var6).getEulerAnglesZYX(E);
      }
   }

   public o mirror() {
      float var1 = this.rightArmX;
      float var2 = this.rightArmY;
      float var3 = this.rightArmZ;
      this.rightArmX = this.leftArmX;
      this.rightArmY = -this.leftArmY;
      this.rightArmZ = -this.leftArmZ;
      this.leftArmX = var1;
      this.leftArmY = -var2;
      this.leftArmZ = -var3;
      float var4 = this.rightLegX;
      float var5 = this.rightLegY;
      float var6 = this.rightLegZ;
      this.rightLegX = this.leftLegX;
      this.rightLegY = -this.leftLegY;
      this.rightLegZ = -this.leftLegZ;
      this.leftLegX = var4;
      this.leftLegY = -var5;
      this.leftLegZ = -var6;
      float var7 = this.rightElbow;
      this.rightElbow = this.leftElbow;
      this.leftElbow = var7;
      float var8 = this.rightKnee;
      this.rightKnee = this.leftKnee;
      this.leftKnee = var8;
      this.headY = -this.headY;
      this.headZ = -this.headZ;
      this.twist = -this.twist;
      this.bend = -this.bend;
      this.hips = -this.hips;
      this.shiftX = -this.shiftX;
      this.turn = -this.turn;
      this.roll = -this.roll;
      return this;
   }
}
