package dev.uwuclient.e8.x;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.oq.o;
import org.joml.Vector3f;

public final class u implements i {
   private static final j.c WALK = new j.c(0.75F, 0.85F, 0.08F, 0.3F, 0.1F, 0.45F, 0.05F, 0.08F, 0.3F, 0.25F, 0.06F, 0.08F, 0.5F, 1.0F, 0.02F, 0.2F, 0.02F);
   private static final j.c RUN = new j.c(1.05F, 1.55F, 0.18F, 0.4F, 0.3F, 1.0F, 0.15F, 0.1F, 1.35F, 0.25F, 0.32F, 0.16F, 1.0F, 1.3F, 0.02F, 0.1F, 0.02F);
   private static final j.c CREEP = new j.c(0.35F, 0.5F, 0.0F, 0.3F, 0.3F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.04F, 0.35F, 1.0F, 0.04F, 0.25F, 0.0F);
   private static final int SHOOTER = 1;
   private static final int NECK = 2;
   private static final int LOOK = 3;
   private final o go = new o();
   private final o stance = new o();
   private final o air = new o();
   private static final float PALM = 9.4F;
   private static final Vector3f GROUND = new Vector3f();
   private static final Vector3f OUT = new Vector3f(-1.0F, 0.2F, 0.15F);

   @Override
   public float cadence(float var1) {
      return j.mix(1.0F, 1.0F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 2.6F : (var1 == 2 ? 2.4F : 3.0F);
   }

   @Override
   public void move(o var1, o var2, n var3) {
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, WALK, RUN);
         var1.lerp(this.go, var3.move * (1.0F - var3.crouch));
      }

      if (var3.crouch > 0.0F) {
         this.stance.set(var2);
         stance(this.stance, var3);
         var1.lerp(this.stance, var3.crouch * (1.0F - var3.air));
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      float var4 = var3.landing;
      if (var4 > 0.0F) {
         var1.rightKnee += 1.4F * var4;
         var1.leftKnee += 1.2F * var4;
         var1.rightLegX -= 0.7F * var4;
         var1.leftLegX -= 0.45F * var4;
         var1.rightLegZ += 0.2F * var4;
         var1.leftLegZ -= 0.2F * var4;
         var1.lean += 0.45F * var4;
         var1.headX -= 0.4F * var4;
         if (var3.rightFree) {
            var1.rightArmX = j.mix(var1.rightArmX, -0.85F, var4);
            var1.rightElbow = j.mix(var1.rightElbow, 0.15F, var4);
         }

         if (var3.leftFree) {
            var1.leftArmX = j.mix(var1.leftArmX, 0.5F, var4);
            var1.leftArmZ = j.mix(var1.leftArmZ, -0.7F, var4);
            var1.leftElbow = j.mix(var1.leftElbow, 0.6F, var4);
         }
      }

      r.pose(var1, var3);
      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = j.breath(var1, 3.0F);
      float var3 = (float)Math.sin(var1.time * 0.9F);
      if (var1.rightFree) {
         var0.rightArmX = -0.05F;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.08F + 0.02F * var2;
         var0.rightElbow = 0.18F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -0.05F;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.08F - 0.02F * var2;
         var0.leftElbow = 0.18F;
      }

      var0.hips += 0.45F * var3;
      var0.rightKnee = var0.rightKnee + 0.12F * Math.max(0.0F, -var3);
      var0.leftKnee = var0.leftKnee + 0.12F * Math.max(0.0F, var3);
      var0.headX += 0.02F * var2;
      float var4 = var1.habitTime;
      if (var1.habit == 1 && var1.rightFree) {
         float var7 = j.hold(var4, 0.18F, 0.22F);
         float var8 = j.hold((var4 - 0.55F) / 0.18F, 0.3F, 0.5F);
         var0.rightArmX = j.mix(var0.rightArmX, -1.15F - 0.45F * var8, var7);
         var0.rightArmY = j.mix(var0.rightArmY, -0.55F + 0.3F * var8, var7);
         var0.rightArmZ = j.mix(var0.rightArmZ, 0.05F, var7);
         var0.rightElbow = j.mix(var0.rightElbow, 1.55F - 1.0F * var8, var7);
         var0.headX += 0.32F * var7 * (1.0F - var8);
         var0.headY -= 0.3F * var7 * (1.0F - var8);
      } else if (var1.habit == 2) {
         float var5 = j.hold(var4, 0.15F, 0.15F);
         float var6 = (float)Math.sin(var4 * Math.PI * 2.0 * 1.5);
         var0.headZ += 0.32F * var6 * var5;
         var0.headX = var0.headX + 0.12F * var5 * (float)Math.cos(var4 * Math.PI * 2.0 * 1.5);
      } else if (var1.habit == 3) {
         var0.headY = var0.headY + 0.65F * (float)Math.sin(var4 * Math.PI * 2.0) * j.hold(var4, 0.12F, 0.12F);
      }
   }

   private static void stance(o var0, n var1) {
      float var2 = var1.move;
      float var3 = var1.phase;
      float var4 = (float)Math.cos(var3);
      float var5 = Math.max(0.0F, (float)Math.sin(var3 + 0.3F));
      float var6 = Math.max(0.0F, -((float)Math.sin(var3 + 0.3F)));
      var0.lean = 0.78F;
      var0.twist = 0.14F;
      var0.headX = var0.headX - 0.78F - 0.18F;
      var0.headY -= 0.14F;
      var0.rightLegX = -1.3F + CREEP.legSwing() * var4 * var2 - CREEP.lift() * var5 * var2;
      var0.leftLegX = -1.0F - CREEP.legSwing() * var4 * var2 - CREEP.lift() * var6 * var2;
      var0.rightLegZ = 0.7F;
      var0.leftLegZ = -0.7F;
      var0.rightLegY = 0.3F;
      var0.leftLegY = -0.3F;
      var0.rightKnee = 2.25F + CREEP.knee() * var5 * var2;
      var0.leftKnee = 2.0F + CREEP.knee() * var6 * var2;
      if (var1.rightFree) {
         var0.rightArmX = -1.1F;
         var0.rightArmY = 0.15F;
         var0.rightArmZ = -0.05F;
         var0.rightElbow = 0.2F;
      }

      if (var1.leftFree) {
         var0.leftArmX = 0.75F - 0.25F * var4 * var2;
         var0.leftArmY = -0.2F;
         var0.leftArmZ = -1.05F;
         var0.leftElbow = 0.95F;
      }

      var0.bob = CREEP.bounce() * Math.abs((float)Math.sin(var3)) * var2;
      var0.roll = CREEP.roll() * (float)Math.sin(var3) * var2;
      var0.hips = CREEP.hips() * (float)Math.sin(var3) * var2;
   }

   @Override
   public void finish(d var1, n var2) {
      float var3 = var2.crouch * (1.0F - var2.air) * (var2.rightFree && var2.mask == 0 ? 1 : 0);
      if (!(var3 <= 0.0F)) {
         float var4 = (float)Math.sin(var2.phase) * var2.move;
         GROUND.set(-1.6F, 24.0F - var1.y[6] - 0.35F, -5.2F - 1.6F * var4);
         B0.m431(var1, 2, GROUND, 9.4F, OUT, var3);
      }
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.rising;
      float var3 = 1.0F - var2;
      boolean var4 = var1.jumpSide > 0.0F;
      if (var1.rightFree) {
         var0.rightArmX = j.mix(-1.45F, -0.9F, var3);
         var0.rightArmY = 0.0F;
         var0.rightArmZ = j.mix(1.05F, 1.25F, var3);
         var0.rightElbow = 0.3F;
      }

      if (var1.leftFree) {
         var0.leftArmX = j.mix(-1.45F, -0.9F, var3);
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -j.mix(1.05F, 1.25F, var3);
         var0.leftElbow = 0.3F;
      }

      float var5 = j.mix(-1.2F, -0.5F, var3);
      float var6 = j.mix(1.6F, 0.9F, var3);
      float var7 = j.mix(0.45F, 0.15F, var3);
      float var8 = j.mix(0.45F, 0.6F, var3);
      var0.rightLegX = var4 ? var5 : var7;
      var0.rightKnee = var4 ? var6 : var8;
      var0.leftLegX = var4 ? var7 : var5;
      var0.leftKnee = var4 ? var8 : var6;
      var0.lean = 0.12F;
      var0.headX -= 0.12F;
   }
}
