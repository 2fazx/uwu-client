package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class w implements i {
   private static final j.c WALK = new j.c(0.5F, 0.0F, 0.0F, 0.0F, 0.15F, 0.22F, 0.55F, 0.12F, 0.0F, 0.0F, 0.1F, 0.06F, 0.6F, 1.2F, 0.09F, 0.25F, 0.04F);
   private static final float BOUND_LEAN = 1.0F;
   private static final int TILT = 1;
   private static final int LOOK = 2;
   private static final int CHEER = 3;
   private final o go = new o();
   private final o bound = new o();
   private final o air = new o();

   @Override
   public float cadence(float var1) {
      return j.mix(1.7F, 1.25F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 3 ? 1.4F : (var1 == 2 ? 3.0F : 2.6F);
   }

   @Override
   public void move(o var1, o var2, n var3) {
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, WALK, WALK);
         crouch(this.go, var3);
         if (var3.sprint > 0.0F) {
            this.bound.set(var2);
            bound(this.bound, var3);
            this.go.lerp(this.bound, var3.sprint * (1.0F - var3.crouch));
         }

         var1.lerp(this.go, var3.move);
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      float var4 = var3.landing;
      if (var4 > 0.0F) {
         var1.rightLegZ += 0.3F * var4;
         var1.leftLegZ -= 0.3F * var4;
         var1.lean += 0.2F * var4;
         var1.headX -= 0.2F * var4;
      }

      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = j.breath(var1, 2.2F);
      if (var1.rightFree) {
         var0.rightArmX = -0.45F - 0.04F * var2;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.05F;
         var0.rightElbow = 0.0F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -0.45F - 0.04F * var2;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.05F;
         var0.leftElbow = 0.0F;
      }

      var0.headX += 0.03F * var2;
      crouch(var0, var1);
      if (var1.habit == 1) {
         float var3 = var1.habitTime;
         float var4 = j.hold(var3, 0.25F, 0.25F);
         var0.headZ += 0.38F * var4;
         var0.headX -= 0.06F * var4;
      } else if (var1.habit == 2) {
         float var5 = var1.habitTime;
         var0.headY = var0.headY + 0.65F * (float)Math.sin(var5 * Math.PI * 2.0) * j.hold(var5, 0.12F, 0.12F);
      } else if (var1.habit == 3) {
         float var6 = var1.habitTime;
         float var7 = j.hold(var6, 0.18F, 0.3F);
         if (var1.rightFree) {
            var0.rightArmX = j.mix(var0.rightArmX, -2.6F, var7);
            var0.rightArmZ = j.mix(var0.rightArmZ, 0.45F, var7);
         }

         if (var1.leftFree) {
            var0.leftArmX = j.mix(var0.leftArmX, -2.6F, var7);
            var0.leftArmZ = j.mix(var0.leftArmZ, -0.45F, var7);
         }

         var0.bob = var0.bob + 2.2F * (float)Math.sin(Math.PI * j.clamp01((var6 - 0.12F) / 0.38F));
         var0.headX -= 0.2F * var7;
      }
   }

   private static void crouch(o var0, n var1) {
      float var2 = var1.crouch;
      if (!(var2 <= 0.0F)) {
         var0.lean += 0.5F * var2;
         var0.headX -= 0.45F * var2;
         if (var1.rightFree) {
            var0.rightArmX = j.mix(var0.rightArmX, -0.55F, var2);
         }

         if (var1.leftFree) {
            var0.leftArmX = j.mix(var0.leftArmX, -0.55F, var2);
         }

         var0.rightLegZ += 0.45F * var2;
         var0.leftLegZ -= 0.45F * var2;
      }
   }

   private static void bound(o var0, n var1) {
      float var2 = var1.phase;
      float var3 = 1.0F + 0.14F * (float)Math.sin(var2 + 1.2F);
      var0.lean = var3;
      var0.twist = 0.0F;
      var0.headX = var0.headX - var3 * 0.85F - 0.12F;
      var0.headY *= 0.5F;
      if (var1.rightFree) {
         var0.rightArmX = -var3 + 0.85F * (float)Math.sin(var2);
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.12F;
         var0.rightElbow = 0.0F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -var3 + 0.85F * (float)Math.sin(var2 - 0.35F);
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.12F;
         var0.leftElbow = 0.0F;
      }

      var0.rightLegX = -0.1F + 0.9F * (float)Math.sin(var2 + 2.6F);
      var0.leftLegX = -0.1F + 0.9F * (float)Math.sin(var2 + 2.25F);
      var0.rightLegZ = 0.05F;
      var0.leftLegZ = -0.05F;
      var0.rightKnee = var0.leftKnee = 0.0F;
      var0.bob = 1.6F * Math.max(0.0F, (float)Math.sin(var2 + 0.4F));
      var0.roll = 0.0F;
      var0.hips = 0.0F;
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.sprint * (1.0F - var1.crouch);
      float var3 = var1.rising;
      float var4 = j.mix(-2.4F, -2.0F, var2);
      float var5 = j.mix(0.45F, 0.12F, var2);
      if (var1.rightFree) {
         var0.rightArmX = var4;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = var5;
      }

      if (var1.leftFree) {
         var0.leftArmX = var4;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -var5;
      }

      float var6 = j.mix(-0.7F * var3, 1.0F, var2);
      var0.rightLegX = var6;
      var0.leftLegX = var6;
      var0.lean = j.mix(0.05F, 0.85F, var2);
      var0.headX = var0.headX - var0.lean * 0.85F;
      var0.bob = 0.0F;
   }
}
