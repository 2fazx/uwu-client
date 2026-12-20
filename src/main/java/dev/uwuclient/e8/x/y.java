package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class y implements i {
   private static final j.c WALK = new j.c(0.42F, 0.5F, 0.05F, 0.3F, 0.1F, 0.22F, 0.24F, 0.16F, 0.5F, 0.2F, -0.03F, 0.07F, 0.35F, 1.0F, 0.05F, 0.4F, 0.025F);
   private static final j.c RUN = new j.c(0.8F, 1.1F, 0.15F, 0.35F, 0.25F, 0.85F, 0.1F, 0.12F, 1.35F, 0.15F, 0.2F, 0.14F, 1.0F, 1.4F, 0.04F, 0.3F, 0.04F);
   private static final j.c SNEAK = new j.c(0.55F, 1.25F, 0.35F, 0.2F, 0.45F, 0.1F, 0.8F, 0.06F, 1.05F, 0.1F, 0.42F, 0.04F, 0.6F, 0.8F, 0.03F, 0.2F, 0.02F);
   private static final int LOOK = 1;
   private static final int RUB = 2;
   private final o go = new o();
   private final o air = new o();

   @Override
   public float cadence(float var1) {
      return j.mix(1.15F, 1.05F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 2 ? 2.6F : 3.4F;
   }

   @Override
   public void move(o var1, o var2, n var3) {
      float var4 = var3.crouch;
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, j.c.mix(WALK, SNEAK, var4), RUN);
         var1.lerp(this.go, var3.move);
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      land(var1, var3);
      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = j.breath(var1, 3.4F);
      float var3 = var1.crouch;
      if (var1.rightFree) {
         var0.rightArmX = j.mix(-0.12F, -0.75F, var3);
         var0.rightArmY = 0.0F;
         var0.rightArmZ = j.mix(0.13F + 0.025F * var2, 0.05F, var3);
         var0.rightElbow = j.mix(0.25F, 1.05F, var3);
      }

      if (var1.leftFree) {
         var0.leftArmX = j.mix(-0.12F, -0.75F, var3);
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -j.mix(0.13F + 0.025F * var2, 0.05F, var3);
         var0.leftElbow = j.mix(0.25F, 1.05F, var3);
      }

      var0.lean += 0.42F * var3;
      var0.headX -= 0.42F * var3;
      var0.rightKnee += 0.45F * var3;
      var0.leftKnee += 0.45F * var3;
      var0.headX += 0.02F * var2;
      if (var1.habit == 1) {
         float var4 = var1.habitTime;
         float var5 = (float)Math.sin(var4 * Math.PI * 2.0) * j.hold(var4, 0.15F, 0.15F);
         var0.headY += 0.55F * var5;
         var0.headX = var0.headX - 0.06F * Math.abs(var5);
      } else if (var1.habit == 2 && var1.rightFree) {
         float var7 = var1.habitTime;
         float var8 = j.hold(var7, 0.2F, 0.2F);
         float var6 = (float)(var7 * Math.PI * 2.0 * 3.0);
         var0.rightArmX = j.mix(var0.rightArmX, -0.62F + 0.1F * (float)Math.sin(var6), var8);
         var0.rightArmY = j.mix(var0.rightArmY, 0.35F, var8);
         var0.rightArmZ = j.mix(var0.rightArmZ, -0.05F + 0.08F * (float)Math.cos(var6), var8);
         var0.rightElbow = j.mix(var0.rightElbow, 1.05F, var8);
         var0.headX += 0.12F * var8;
      }
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.rising;
      float var3 = (float)Math.sin(var1.time * 16.0F) * 0.14F;
      if (var1.rightFree) {
         var0.rightArmX = -2.2F - 0.35F * (1.0F - var2) + var3;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.55F;
         var0.rightElbow = 0.35F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -2.2F - 0.35F * (1.0F - var2) - var3;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.55F;
         var0.leftElbow = 0.35F;
      }

      float var4 = var1.jumpSide;
      var0.rightLegX = var4 > 0.0F ? -0.45F * var2 : 0.15F;
      var0.leftLegX = var4 > 0.0F ? 0.15F : -0.45F * var2;
      var0.rightKnee = var4 > 0.0F ? 0.8F * var2 + 0.2F : 0.3F;
      var0.leftKnee = var4 > 0.0F ? 0.3F : 0.8F * var2 + 0.2F;
      var0.lean = -0.08F;
      var0.headX += 0.08F;
   }

   private static void land(o var0, n var1) {
      float var2 = var1.landing;
      if (!(var2 <= 0.0F)) {
         var0.rightKnee += 0.55F * var2;
         var0.leftKnee += 0.55F * var2;
         var0.rightLegX -= 0.25F * var2;
         var0.leftLegX -= 0.25F * var2;
         var0.lean += 0.12F * var2;
         var0.headX -= 0.1F * var2;
         if (var0.rightArmZ < 0.5F) {
            var0.rightArmZ += 0.25F * var2;
         }

         if (var0.leftArmZ > -0.5F) {
            var0.leftArmZ -= 0.25F * var2;
         }
      }
   }

   @Override
   public void finish(d var1, n var2) {
      float var3 = j.breath(var2, 3.4F) * var2.idle();
      float var4 = (float)Math.sin(2.0F * var2.phase - 0.6F) * var2.ground() * j.mix(0.012F, 0.03F, var2.sprint);
      var1.xScale[1] = var1.xScale[1] * (1.0F + 0.012F * var3 + var4);
      var1.zScale[1] = var1.zScale[1] * (1.0F + 0.02F * var3 + var4);
   }
}
