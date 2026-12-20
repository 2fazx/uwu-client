package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class m implements i {
   private static final j.c WALK = new j.c(0.6F, 1.0F, 0.08F, 0.35F, 0.35F, 0.5F, 0.12F, 0.22F, 0.5F, 0.45F, 0.0F, 0.05F, 1.3F, 1.6F, 0.07F, 0.0F, 0.0F);
   private static final j.c RUN = new j.c(0.95F, 1.6F, 0.15F, 0.4F, 0.45F, 0.95F, 0.2F, 0.35F, 0.9F, 0.4F, 0.22F, 0.08F, 1.8F, 2.0F, 0.06F, 0.0F, 0.0F);
   private static final j.c SNEAK = new j.c(0.6F, 1.35F, 0.4F, 0.2F, 0.6F, 0.1F, 0.95F, 0.12F, 0.95F, 0.1F, 0.22F, 0.02F, 0.9F, 0.8F, 0.04F, 0.0F, 0.0F);
   private static final int WAVE = 1;
   private static final int READY = 2;
   private static final float SPONGE_BOTTOM = 7.1F;
   private final o go = new o();
   private final o air = new o();

   @Override
   public float cadence(float var1) {
      return j.mix(1.0F, 1.2F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 2.4F : 2.0F;
   }

   @Override
   public void move(o var1, o var2, n var3) {
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, j.c.mix(WALK, SNEAK, var3.crouch), RUN);
         var1.lerp(this.go, var3.move);
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      float var4 = var3.landing;
      if (var4 > 0.0F) {
         var1.rightKnee += 0.9F * var4;
         var1.leftKnee += 0.9F * var4;
         var1.rightLegX -= 0.4F * var4;
         var1.leftLegX -= 0.4F * var4;
      }

      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = var1.crouch;
      float var3 = 0.5F + 0.5F * (float)Math.sin(var1.time * 2.0F * Math.PI * 1.3);
      if (var1.rightFree) {
         var0.rightArmX = j.mix(-0.05F, -0.95F, var2);
         var0.rightArmY = 0.0F;
         var0.rightArmZ = j.mix(0.2F + 0.04F * var3, 0.12F, var2);
         var0.rightElbow = j.mix(0.15F, 1.0F, var2);
      }

      if (var1.leftFree) {
         var0.leftArmX = j.mix(-0.05F, -0.95F, var2);
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -j.mix(0.2F + 0.04F * var3, 0.12F, var2);
         var0.leftElbow = j.mix(0.15F, 1.0F, var2);
      }

      var0.rightKnee = var0.rightKnee + j.mix(0.08F + 0.16F * var3, 0.7F, var2);
      var0.leftKnee = var0.leftKnee + j.mix(0.08F + 0.16F * var3, 0.7F, var2);
      var0.rightLegX -= 0.35F * var2;
      var0.leftLegX -= 0.35F * var2;
      var0.lean += 0.22F * var2;
      if (var1.habit == 1 && var1.rightFree) {
         float var7 = var1.habitTime;
         float var8 = j.hold(var7, 0.18F, 0.2F);
         float var9 = (float)Math.sin(var7 * Math.PI * 2.0 * 5.0);
         var0.rightArmX = j.mix(var0.rightArmX, -2.55F, var8);
         var0.rightArmZ = j.mix(var0.rightArmZ, 0.55F + 0.32F * var9, var8);
         var0.rightElbow = j.mix(var0.rightElbow, 0.35F + 0.15F * var9, var8);
      } else if (var1.habit == 2) {
         float var4 = var1.habitTime;
         float var5 = j.hold(var4, 0.15F, 0.2F);
         float var6 = (float)Math.sin(var4 * Math.PI * 2.0 * 4.0);
         if (var1.rightFree) {
            var0.rightArmX = j.mix(var0.rightArmX, -0.55F - 0.35F * var6, var5);
            var0.rightArmZ = j.mix(var0.rightArmZ, 0.35F, var5);
            var0.rightElbow = j.mix(var0.rightElbow, 1.7F, var5);
         }

         if (var1.leftFree) {
            var0.leftArmX = j.mix(var0.leftArmX, -0.55F + 0.35F * var6, var5);
            var0.leftArmZ = j.mix(var0.leftArmZ, -0.35F, var5);
            var0.leftElbow = j.mix(var0.leftElbow, 1.7F, var5);
         }

         var0.bob = var0.bob + 0.8F * var5 * Math.abs(var6);
      }
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.rising;
      if (var1.rightFree) {
         var0.rightArmX = -2.7F;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.6F;
         var0.rightElbow = 0.2F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -2.7F;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.6F;
         var0.leftElbow = 0.2F;
      }

      var0.rightLegX = -0.35F * var2;
      var0.leftLegX = -0.35F * var2;
      var0.rightKnee = 1.3F * var2 + 0.2F;
      var0.leftKnee = 1.1F * var2 + 0.2F;
      var0.rightLegZ = 0.08F;
      var0.leftLegZ = -0.08F;
   }

   @Override
   public void finish(d var1, n var2) {
      float var3 = (float)Math.pow(Math.abs(Math.cos(var2.phase)), 4.0) * var2.ground();
      float var4 = 0.04F * var3 - 0.02F * (1.0F - var3) * var2.ground() + 0.12F * var2.landing - 0.04F * var2.air * var2.rising;
      float var5 = 1.0F - var4;
      float var6 = 1.0F + var4 * 0.6F;
      var1.yScale[0] = var1.yScale[0] * var5;
      var1.xScale[0] = var1.xScale[0] * var6;
      var1.zScale[0] = var1.zScale[0] * var6;
      var1.y[0] = var1.y[0] + 7.1F * (1.0F - var5);
   }
}
