package dev.uwuclient.f;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public enum c {
   VANILLA,
   SMOOTH,
   CHOP,
   SLASH,
   PUNCH;

   private static final float PI = (float) Math.PI;

   public void item(float var1, float var2, c.j var3) {
      var1 = clamp01(var1);
      switch (this) {
         case VANILLA:
            float var10 = (float)Math.sqrt(var1);
            float var14 = sin(var10 * (float) Math.PI);
            var3.tx = -0.4F * var14;
            var3.ty = 0.2F * sin(var10 * 2.0F * (float) Math.PI);
            var3.tz = -0.2F * sin(var1 * (float) Math.PI);
            var3.base = 45.0F;
            var3.yaw = -20.0F * sin(var1 * var1 * (float) Math.PI);
            var3.roll = -20.0F * var14;
            var3.pitch = -80.0F * var14;
            break;
         case SMOOTH:
            float var9 = easeOut(var1, 2.1F);
            float var13 = sin(var9 * (float) Math.PI);
            var3.tx = -0.4F * var13;
            var3.ty = 0.2F * sin(var9 * 2.0F * (float) Math.PI);
            var3.tz = -0.2F * sin(var1 * (float) Math.PI);
            var3.base = 45.0F;
            var3.yaw = -20.0F * sin(var9 * var9 * (float) Math.PI);
            var3.roll = -20.0F * var13;
            var3.pitch = -80.0F * var13;
            break;
         case CHOP:
            float var8 = easeOut(var1, 2.6F);
            float var12 = sin(var8 * (float) Math.PI);
            var3.tx = -0.14F * var12;
            var3.ty = -0.16F * var12 + 0.07F * sin(var8 * 2.0F * (float) Math.PI);
            var3.tz = -0.3F * var12;
            var3.base = 18.0F;
            var3.yaw = -6.0F * var12;
            var3.roll = -10.0F * var12;
            var3.pitch = -108.0F * var12;
            break;
         case SLASH:
            float var7 = easeOut(var1, 2.3F);
            float var11 = sin(var7 * (float) Math.PI);
            var3.tx = -0.34F * var11;
            var3.ty = 0.07F * sin(var7 * 2.0F * (float) Math.PI) - 0.03F * var11;
            var3.tz = -0.16F * sin(var1 * (float) Math.PI);
            var3.base = 70.0F;
            var3.yaw = 8.0F * var11;
            var3.roll = -22.0F * var11;
            var3.pitch = -52.0F * var11;
            break;
         case PUNCH:
            float var4 = easeOut(var1, 3.0F);
            float var5 = sin(var4 * (float) Math.PI);
            var3.tx = -0.1F * var5;
            var3.ty = 0.05F * var5;
            var3.tz = -0.42F * var5;
            var3.base = 0.0F;
            var3.yaw = 0.0F;
            var3.roll = -4.0F * var5;
            var3.pitch = -9.0F * var5;
      }

      var3.scale(var2);
   }

   public void arm(float var1, float var2, c.j var3) {
      var1 = clamp01(var1);
      var3.base = 45.0F;
      switch (this) {
         case VANILLA:
            float var10 = (float)Math.sqrt(var1);
            var3.tx = -0.3F * sin(var10 * (float) Math.PI);
            var3.ty = 0.4F * sin(var10 * 2.0F * (float) Math.PI);
            var3.tz = -0.4F * sin(var1 * (float) Math.PI);
            var3.yaw = 70.0F * sin(var10 * (float) Math.PI);
            var3.roll = -20.0F * sin(var1 * var1 * (float) Math.PI);
            var3.pitch = 0.0F;
            break;
         case SMOOTH:
            float var9 = easeOut(var1, 2.1F);
            var3.tx = -0.3F * sin(var9 * (float) Math.PI);
            var3.ty = 0.4F * sin(var9 * 2.0F * (float) Math.PI);
            var3.tz = -0.4F * sin(var1 * (float) Math.PI);
            var3.yaw = 70.0F * sin(var9 * (float) Math.PI);
            var3.roll = -20.0F * sin(var9 * var9 * (float) Math.PI);
            var3.pitch = 0.0F;
            break;
         case CHOP:
            float var8 = easeOut(var1, 2.6F);
            float var12 = sin(var8 * (float) Math.PI);
            var3.tx = -0.18F * var12;
            var3.ty = 0.18F * sin(var8 * 2.0F * (float) Math.PI) - 0.12F * var12;
            var3.tz = -0.42F * var12;
            var3.yaw = 34.0F * var12;
            var3.roll = -26.0F * var12;
            var3.pitch = -18.0F * var12;
            break;
         case SLASH:
            float var7 = easeOut(var1, 2.3F);
            float var11 = sin(var7 * (float) Math.PI);
            var3.tx = -0.42F * var11;
            var3.ty = 0.26F * sin(var7 * 2.0F * (float) Math.PI);
            var3.tz = -0.3F * sin(var1 * (float) Math.PI);
            var3.yaw = 95.0F * var11;
            var3.roll = -12.0F * var11;
            var3.pitch = 0.0F;
            break;
         case PUNCH:
            float var4 = easeOut(var1, 3.0F);
            float var5 = sin(var4 * (float) Math.PI);
            var3.tx = -0.22F * var5;
            var3.ty = 0.1F * var5;
            var3.tz = -0.62F * var5;
            var3.yaw = 26.0F * var5;
            var3.roll = -6.0F * var5;
            var3.pitch = 0.0F;
      }

      var3.scale(var2);
   }

   public float restBase(boolean var1) {
      float var10000;
      if (var1) {
         var10000 = 45.0F;
      } else {
         switch (this) {
            case CHOP:
               var10000 = 18.0F;
               break;
            case SLASH:
               var10000 = 70.0F;
               break;
            case PUNCH:
               var10000 = 0.0F;
               break;
            default:
               var10000 = 45.0F;
         }
      }

      return var10000;
   }

   static float easeOut(float var0, float var1) {
      return 1.0F - (float)Math.pow(1.0F - var0, var1);
   }

   private static float sin(float var0) {
      return (float)Math.sin(var0);
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   public static final class j {
      public float tx;
      public float ty;
      public float tz;
      public float base;
      public float yaw;
      public float roll;
      public float pitch;

      public c.j set(c.j var1) {
         this.tx = var1.tx;
         this.ty = var1.ty;
         this.tz = var1.tz;
         this.base = var1.base;
         this.yaw = var1.yaw;
         this.roll = var1.roll;
         this.pitch = var1.pitch;
         return this;
      }

      public c.j rest(float var1) {
         this.tx = this.ty = this.tz = this.yaw = this.roll = this.pitch = 0.0F;
         this.base = var1;
         return this;
      }

      public c.j lerp(c.j var1, float var2) {
         this.tx = this.tx + (var1.tx - this.tx) * var2;
         this.ty = this.ty + (var1.ty - this.ty) * var2;
         this.tz = this.tz + (var1.tz - this.tz) * var2;
         this.base = this.base + (var1.base - this.base) * var2;
         this.yaw = this.yaw + (var1.yaw - this.yaw) * var2;
         this.roll = this.roll + (var1.roll - this.roll) * var2;
         this.pitch = this.pitch + (var1.pitch - this.pitch) * var2;
         return this;
      }

      c.j scale(float var1) {
         this.tx *= var1;
         this.ty *= var1;
         this.tz *= var1;
         this.yaw *= var1;
         this.roll *= var1;
         this.pitch *= var1;
         return this;
      }

      public void applyItem(class_4587 var1, int var2) {
         var1.method_46416(var2 * this.tx, this.ty, this.tz);
         var1.method_22907(class_7833.field_40716.rotationDegrees(var2 * (this.base + this.yaw)));
         var1.method_22907(class_7833.field_40718.rotationDegrees(var2 * this.roll));
         var1.method_22907(class_7833.field_40714.rotationDegrees(this.pitch));
         var1.method_22907(class_7833.field_40716.rotationDegrees(var2 * -this.base));
      }

      public void applyArm(class_4587 var1, int var2) {
         var1.method_46416(var2 * this.tx, this.ty, this.tz);
         var1.method_22907(class_7833.field_40716.rotationDegrees(var2 * this.base));
         var1.method_22907(class_7833.field_40716.rotationDegrees(var2 * this.yaw));
         var1.method_22907(class_7833.field_40718.rotationDegrees(var2 * this.roll));
         var1.method_22907(class_7833.field_40714.rotationDegrees(this.pitch));
      }
   }
}
