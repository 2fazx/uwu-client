package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class c implements i {
   private static final j.c WALK = new j.c(0.65F, 0.9F, 0.1F, 0.3F, 0.15F, 0.55F, 0.1F, 0.12F, 0.45F, 0.4F, 0.05F, 0.08F, 0.55F, 1.0F, 0.03F, 0.2F, 0.02F);
   private static final j.c RUN = new j.c(1.0F, 1.5F, 0.2F, 0.55F, 0.3F, 1.2F, 0.15F, 0.32F, 1.3F, 0.35F, 0.22F, 0.17F, 1.2F, 1.3F, 0.03F, 0.15F, 0.03F);
   private static final j.c SNEAK = new j.c(0.5F, 1.1F, 1.0F, 0.2F, 0.2F, 0.25F, 0.4F, 0.2F, 0.8F, 0.1F, 0.3F, 0.05F, 0.4F, 1.0F, 0.02F, 0.1F, 0.0F);
   private static final int LOOK = 1;
   private static final int FIST = 2;
   private final o go = new o();
   private final o air = new o();

   @Override
   public float cadence(float var1) {
      return j.mix(1.1F, 1.0F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 3.2F : 1.6F;
   }

   @Override
   public void move(o var1, o var2, n var3) {
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, j.c.mix(WALK, SNEAK, var3.crouch), RUN);
         float var4 = (float)Math.cos(var3.phase);
         float var5 = var3.sprint * (1.0F - var3.crouch);
         if (var3.rightFree) {
            this.go.rightArmY = this.go.rightArmY - 0.38F * var5 * Math.max(0.0F, var4);
            this.go.rightArmZ = this.go.rightArmZ + 0.25F * var5 * Math.max(0.0F, -var4);
         }

         if (var3.leftFree) {
            this.go.leftArmY = this.go.leftArmY + 0.38F * var5 * Math.max(0.0F, -var4);
            this.go.leftArmZ = this.go.leftArmZ - 0.25F * var5 * Math.max(0.0F, var4);
         }

         var1.lerp(this.go, var3.move);
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      float var6 = var3.landing;
      if (var6 > 0.0F) {
         var1.rightKnee += 1.0F * var6;
         var1.leftKnee += 1.0F * var6;
         var1.rightLegX -= 0.45F * var6;
         var1.leftLegX -= 0.45F * var6;
         var1.lean += 0.25F * var6;
         var1.headX -= 0.2F * var6;
      }

      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = var1.crouch;
      float var3 = j.breath(var1, 2.8F);
      if (var1.rightFree) {
         var0.rightArmX = j.mix(-0.06F, -0.75F, var2);
         var0.rightArmY = 0.0F;
         var0.rightArmZ = j.mix(0.1F + 0.02F * var3, 0.25F, var2);
         var0.rightElbow = j.mix(0.2F, 0.6F, var2);
      }

      if (var1.leftFree) {
         var0.leftArmX = j.mix(-0.06F, -0.75F, var2);
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -j.mix(0.1F + 0.02F * var3, 0.25F, var2);
         var0.leftElbow = j.mix(0.2F, 0.6F, var2);
      }

      var0.rightKnee = var0.rightKnee + j.mix(0.06F, 1.9F, var2);
      var0.leftKnee = var0.leftKnee + j.mix(0.06F, 1.9F, var2);
      var0.rightLegX -= 0.95F * var2;
      var0.leftLegX -= 0.95F * var2;
      var0.rightLegZ += 0.12F * var2;
      var0.leftLegZ -= 0.12F * var2;
      var0.lean += 0.35F * var2;
      var0.headX -= 0.35F * var2;
      var0.bob += 0.15F * var3;
      if (var1.habit == 1) {
         float var4 = var1.habitTime;
         float var5 = (float)Math.sin(var4 * Math.PI * 2.0) * j.hold(var4, 0.12F, 0.12F);
         var0.headY += 0.6F * var5;
      } else if (var1.habit == 2 && var1.rightFree) {
         float var6 = var1.habitTime;
         float var7 = j.hold(var6, 0.22F, 0.35F);
         var0.rightArmX = j.mix(var0.rightArmX, -2.95F, var7);
         var0.rightArmZ = j.mix(var0.rightArmZ, 0.15F, var7);
         var0.rightElbow = j.mix(var0.rightElbow, 0.15F, var7);
         if (var1.leftFree) {
            var0.leftArmZ = j.mix(var0.leftArmZ, -0.35F, var7);
         }

         var0.bob = var0.bob + 1.2F * (float)Math.sin(Math.PI * j.clamp01((var6 - 0.15F) / 0.4F));
         var0.headX -= 0.15F * var7;
      }
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.rising;
      float var3 = 1.0F - var2;
      boolean var4 = var1.jumpSide > 0.0F;
      float var5 = j.mix(-3.0F, -1.5F, var3);
      float var6 = j.mix(0.12F, 0.9F, var3);
      float var7 = j.mix(0.12F, 0.4F, var3);
      float var8 = j.mix(0.35F, -0.6F, var3);
      float var9 = j.mix(0.35F, 0.9F, var3);
      if (var4 ? var1.rightFree : var1.leftFree) {
         if (var4) {
            var0.rightArmX = var5;
            var0.rightArmY = 0.0F;
            var0.rightArmZ = var6;
            var0.rightElbow = var7;
         } else {
            var0.leftArmX = var5;
            var0.leftArmY = 0.0F;
            var0.leftArmZ = -var6;
            var0.leftElbow = var7;
         }
      }

      if (var4 ? var1.leftFree : var1.rightFree) {
         if (var4) {
            var0.leftArmX = var8;
            var0.leftArmY = 0.0F;
            var0.leftArmZ = -var9;
            var0.leftElbow = 0.3F;
         } else {
            var0.rightArmX = var8;
            var0.rightArmY = 0.0F;
            var0.rightArmZ = var9;
            var0.rightElbow = 0.3F;
         }
      }

      float var10 = j.mix(-1.1F, -0.2F, var3);
      float var11 = j.mix(1.45F, 0.35F, var3);
      float var12 = j.mix(0.25F, 0.05F, var3);
      float var13 = j.mix(0.25F, 0.3F, var3);
      var0.rightLegX = var4 ? var10 : var12;
      var0.rightKnee = var4 ? var11 : var13;
      var0.leftLegX = var4 ? var12 : var10;
      var0.leftKnee = var4 ? var13 : var11;
      var0.lean = 0.05F * var2;
      var0.headX -= 0.1F * var2;
   }
}
