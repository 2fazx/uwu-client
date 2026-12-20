package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public final class v implements i {
   private static final j.c WALK = new j.c(0.55F, 0.75F, 0.06F, 0.3F, 0.08F, 0.35F, 0.05F, 0.17F, 0.3F, 0.2F, 0.0F, 0.06F, 0.45F, 1.0F, 0.035F, 0.7F, 0.02F);
   private static final j.c RUN = new j.c(0.7F, 1.45F, 0.15F, 0.65F, 0.1F, 0.45F, 0.3F, 0.55F, 1.25F, 0.2F, 0.14F, 0.06F, 0.9F, 1.4F, 0.03F, 0.4F, 0.03F);
   private static final j.c SNEAK = new j.c(0.4F, 0.9F, 0.9F, 0.25F, 0.1F, 0.15F, 0.5F, 0.05F, 1.0F, 0.1F, 0.25F, 0.03F, 0.3F, 1.0F, 0.02F, 0.3F, 0.0F);
   public static final int UWU = 1;
   public static final int TWIRL = 2;
   public static final int SWAY = 3;
   private final o go = new o();
   private final o air = new o();

   @Override
   public float cadence(float var1) {
      return j.mix(1.1F, 1.3F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 1.8F : (var1 == 2 ? 3.0F : 3.2F);
   }

   @Override
   public void move(o var1, o var2, n var3) {
      stand(var1, var3);
      if (var3.move > 0.0F) {
         this.go.set(var2);
         j.stride(this.go, var3, j.c.mix(WALK, SNEAK, var3.crouch), RUN);
         float var4 = (float)Math.sin(var3.phase);
         float var5 = (1.0F - var3.sprint) * (1.0F - var3.crouch);
         this.go.rightLegZ -= 0.06F * var5;
         this.go.leftLegZ += 0.06F * var5;
         this.go.headZ += 0.05F * var4 * var5;
         var1.lerp(this.go, var3.move);
      }

      if (var3.air > 0.0F) {
         this.air.set(var1);
         jump(this.air, var3);
         var1.lerp(this.air, var3.air);
      }

      float var6 = var3.landing;
      if (var6 > 0.0F) {
         var1.rightKnee += 0.8F * var6;
         var1.leftKnee += 0.8F * var6;
         var1.rightLegX -= 0.35F * var6;
         var1.leftLegX -= 0.35F * var6;
         var1.rightLegZ -= 0.1F * var6;
         var1.leftLegZ += 0.1F * var6;
      }

      j.busyArms(var1, var2, var3);
   }

   private static void stand(o var0, n var1) {
      float var2 = j.breath(var1, 3.2F);
      float var3 = var1.crouch;
      if (var1.rightFree) {
         var0.rightArmX = j.mix(-0.38F, -0.85F, var3);
         var0.rightArmY = -0.32F;
         var0.rightArmZ = -0.08F;
         var0.rightElbow = j.mix(0.85F, 1.1F, var3);
      }

      if (var1.leftFree) {
         var0.leftArmX = j.mix(-0.38F, -0.85F, var3);
         var0.leftArmY = 0.32F;
         var0.leftArmZ = 0.08F;
         var0.leftElbow = j.mix(0.85F, 1.1F, var3);
      }

      var0.hips += 0.55F * (1.0F - var3);
      var0.leftKnee += 0.28F * (1.0F - var3);
      var0.leftLegZ -= 0.04F * (1.0F - var3);
      var0.headZ += 0.06F * (1.0F - var3) + 0.02F * var2;
      var0.headX += 0.02F * var2;
      var0.rightKnee += 1.3F * var3;
      var0.leftKnee += 1.3F * var3;
      var0.rightLegX -= 0.6F * var3;
      var0.leftLegX -= 0.6F * var3;
      var0.rightLegZ -= 0.14F * var3;
      var0.leftLegZ += 0.14F * var3;
      var0.lean += 0.25F * var3;
      var0.headX -= 0.25F * var3;
      float var4 = var1.habitTime;
      if (var1.habit == 1) {
         float var5 = j.hold(var4, 0.2F, 0.25F);
         float var6 = (float)Math.sin(var4 * Math.PI * 2.0 * 2.0);
         if (var1.rightFree) {
            var0.rightArmX = j.mix(var0.rightArmX, -2.25F, var5);
            var0.rightArmY = j.mix(var0.rightArmY, -0.6F, var5);
            var0.rightArmZ = j.mix(var0.rightArmZ, -0.12F, var5);
            var0.rightElbow = j.mix(var0.rightElbow, 2.15F, var5);
         }

         if (var1.leftFree) {
            var0.leftArmX = j.mix(var0.leftArmX, -2.25F, var5);
            var0.leftArmY = j.mix(var0.leftArmY, 0.6F, var5);
            var0.leftArmZ = j.mix(var0.leftArmZ, 0.12F, var5);
            var0.leftElbow = j.mix(var0.leftElbow, 2.15F, var5);
         }

         var0.headZ += (0.22F + 0.06F * var6) * var5;
         var0.headX += 0.06F * var5;
      } else if (var1.habit == 2 && var1.rightFree) {
         float var8 = j.hold(var4, 0.2F, 0.2F);
         float var10 = (float)(var4 * Math.PI * 2.0 * 3.0);
         var0.rightArmX = j.mix(var0.rightArmX, -2.15F + 0.08F * (float)Math.sin(var10), var8);
         var0.rightArmY = j.mix(var0.rightArmY, 0.1F, var8);
         var0.rightArmZ = j.mix(var0.rightArmZ, 0.42F + 0.06F * (float)Math.cos(var10), var8);
         var0.rightElbow = j.mix(var0.rightElbow, 1.95F, var8);
         var0.headZ -= 0.15F * var8;
      } else if (var1.habit == 3) {
         float var7 = j.hold(var4, 0.15F, 0.15F);
         float var9 = (float)Math.sin(var4 * Math.PI * 2.0 * 1.5);
         var0.hips += 0.6F * var9 * var7;
         var0.headZ -= 0.12F * var9 * var7;
         var0.roll += 0.04F * var9 * var7;
      }
   }

   private static void jump(o var0, n var1) {
      float var2 = var1.rising;
      if (var1.rightFree) {
         var0.rightArmX = -1.8F;
         var0.rightArmY = 0.0F;
         var0.rightArmZ = 0.35F;
         var0.rightElbow = 0.85F;
      }

      if (var1.leftFree) {
         var0.leftArmX = -1.8F;
         var0.leftArmY = 0.0F;
         var0.leftArmZ = -0.35F;
         var0.leftElbow = 0.85F;
      }

      var0.rightLegX = 0.3F;
      var0.leftLegX = 0.2F;
      var0.rightKnee = 1.55F * var2 + 0.5F;
      var0.leftKnee = 1.35F * var2 + 0.5F;
      var0.rightLegZ = -0.05F;
      var0.leftLegZ = 0.05F;
      var0.headX -= 0.1F;
   }
}
