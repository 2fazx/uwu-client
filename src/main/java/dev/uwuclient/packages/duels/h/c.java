package dev.uwuclient.packages.duels.h;

import net.minecraft.class_3532;

public final class c {
   private float handYaw;
   private float handPitch;
   private float yawSpeed;
   private float pitchSpeed;
   private float yaw;
   private float pitch;

   public void reset(float var1, float var2) {
      this.yaw = this.handYaw = var1;
      this.pitch = this.handPitch = var2;
      this.yawSpeed = this.pitchSpeed = 0.0F;
   }

   public float yaw() {
      return this.yaw;
   }

   public float pitch() {
      return this.pitch;
   }

   public void advance(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.yaw = var1;
      this.pitch = var2;
      int var7 = Math.max(1, (int)Math.ceil(var6 * 240.0F));
      float var8 = var6 / var7;
      float var9 = 13.0F * var5;
      float var10 = (float)Math.exp(-var9 * var8);
      float var11 = (float)Math.exp(-0.5F * var8 * var5 / 0.035F);
      float var12 = 720.0F * var5;

      for (int var13 = 0; var13 < var7; var13++) {
         float var14 = class_3532.method_15393(var3 - this.handYaw);
         float var15 = var4 - this.handPitch;
         float var16 = class_3532.method_15393(this.handYaw + var14 * (1.0F - var11) - this.yaw);
         float var17 = this.handPitch + var15 * (1.0F - var11) - this.pitch;
         this.handYaw += var14 * (1.0F - var11 * var11);
         this.handPitch += var15 * (1.0F - var11 * var11);
         float var18 = this.yawSpeed - var9 * var16;
         float var19 = this.pitchSpeed - var9 * var17;
         float var20 = var16 + (var18 * var8 - var16) * var10;
         float var21 = var17 + (var19 * var8 - var17) * var10;
         this.yawSpeed = (this.yawSpeed - var9 * var18 * var8) * var10;
         this.pitchSpeed = (this.pitchSpeed - var9 * var19 * var8) * var10;
         float var22 = (float)Math.hypot(this.yawSpeed, this.pitchSpeed);
         if (var22 > var12) {
            this.yawSpeed *= var12 / var22;
            this.pitchSpeed *= var12 / var22;
         }

         float var23 = (float)Math.hypot(var20, var21);
         if (var23 > var12 * var8) {
            var20 *= var12 * var8 / var23;
            var21 *= var12 * var8 / var23;
         }

         this.yaw += var20;
         this.pitch = class_3532.method_15363(this.pitch + var21, -90.0F, 90.0F);
         if (Math.abs(this.pitch) == 90.0F) {
            this.pitchSpeed = 0.0F;
         }
      }
   }

}
