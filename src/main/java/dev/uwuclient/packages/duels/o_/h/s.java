package dev.uwuclient.packages.duels.o_.h;

import dev.uwuclient.eb.y;
import dev.uwuclient.oe.h;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class s {
   private final h motion = new h();
   private class_243 point;
   private boolean angles;
   private float yaw;
   private float pitch;
   private boolean keepYaw;
   private double speed;
   private long lastFrame;
   private int frames;
   private boolean following;
   private boolean followed;
   private float lastYaw;
   private float lastPitch;
   private double driftYaw;
   private double driftPitch;

   void reset() {
      this.motion.stop();
      this.clear();
      this.lastFrame = 0L;
   }

   void clear() {
      this.point = null;
      this.angles = false;
      this.keepYaw = false;
      this.following = false;
   }

   void follow(class_243 var1, double var2) {
      this.look(var1, var2);
      this.following = true;
   }

   void look(class_243 var1, double var2) {
      this.point = var1;
      this.angles = false;
      this.keepYaw = false;
      this.speed = var2;
   }

   void direction(class_243 var1, double var2) {
      this.motion.reset();
      double var4 = var1.method_37267();
      if (var4 < 0.0035) {
         this.pitch(var1.field_1351 > 0.0 ? -90.0F : 90.0F, var2);
      } else {
         this.look(
            (float)(Math.toDegrees(Math.atan2(var1.field_1350, var1.field_1352)) - 90.0), (float)(-Math.toDegrees(Math.atan2(var1.field_1351, var4))), var2
         );
      }
   }

   void look(float var1, float var2, double var3) {
      this.point = null;
      this.angles = true;
      this.keepYaw = false;
      this.yaw = var1;
      this.pitch = class_3532.method_15363(var2, -90.0F, 90.0F);
      this.speed = var3;
   }

   void pitch(float var1, double var2) {
      this.look(0.0F, var1, var2);
      this.keepYaw = true;
   }

   boolean active() {
      return this.point != null || this.angles;
   }

   float error(class_746 var1) {
      float[] var2 = this.goal(var1);
      if (var2 == null) {
         return 0.0F;
      } else {
         float var3 = this.keepYaw ? 0.0F : class_3532.method_15393(var2[0] - var1.method_36454());
         float var4 = var2[1] - var1.method_36455();
         var3 *= class_3532.method_15362(var1.method_36455() * (float) (Math.PI / 180.0));
         return class_3532.method_15355(var3 * var3 + var4 * var4);
      }
   }

   private float[] goal(class_746 var1) {
      if (this.angles) {
         return new float[]{this.keepYaw ? var1.method_36454() : this.yaw, this.pitch};
      } else if (this.point == null) {
         return null;
      } else {
         class_243 var2 = this.point.method_1020(var1.method_33571());
         if (var2.method_1027() < 1.0E-8) {
            return null;
         } else {
            float var3 = var2.method_37268() < 1.0E-6 ? var1.method_36454() : (float)(Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0);
            float var4 = (float)(-Math.toDegrees(Math.atan2(var2.field_1351, var2.method_37267())));
            return new float[]{var3, var4};
         }
      }
   }

   void frame(class_310 var1, class_746 var2) {
      this.frames++;
      this.step(var1, var2);
   }

   void tick(class_310 var1, class_746 var2) {
      float[] var3 = this.following ? this.goal(var2) : null;
      if (var3 != null && this.followed) {
         this.driftYaw = class_3532.method_15393(var3[0] - this.lastYaw) * 20.0;
         this.driftPitch = (var3[1] - this.lastPitch) * 20.0;
      } else {
         this.driftYaw = 0.0;
         this.driftPitch = 0.0;
      }

      this.followed = var3 != null;
      if (var3 != null) {
         this.lastYaw = var3[0];
         this.lastPitch = var3[1];
      }

      if (this.frames == 0) {
         this.step(var1, var2);
      }

      this.frames = 0;
   }

   private void step(class_310 var1, class_746 var2) {
      long var3 = System.nanoTime();
      double var5 = this.lastFrame == 0L ? 0.0 : (var3 - this.lastFrame) / 1.0E9;
      this.lastFrame = var3;
      float[] var7 = this.goal(var2);
      if (var7 == null) {
         h.w var10 = this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), y.ZOOM.mouseScale(), Math.min(0.05, Math.max(0.0, var5)));
         if (var10.yaw() != 0.0 || var10.pitch() != 0.0) {
            var2.method_5872(var10.yaw() / 0.15F, var10.pitch() / 0.15F);
         }
      } else {
         if (var5 > 0.25) {
            this.motion.reset();
         }

         boolean var8 = this.following && this.followed;
         this.motion.at(var2.method_36455());
         h.w var9 = this.motion
            .step(
               class_3532.method_15393(var7[0] - var2.method_36454()),
               var7[1] - var2.method_36455(),
               var8 ? this.driftYaw : 0.0,
               var8 ? this.driftPitch : 0.0,
               this.speed,
               (Double)var1.field_1690.method_42495().method_41753(),
               y.ZOOM.mouseScale(),
               true,
               Math.min(0.05, Math.max(0.0, var5))
            );
         if (var9.yaw() != 0.0 || var9.pitch() != 0.0) {
            var2.method_5872(var9.yaw() / 0.15F, var9.pitch() / 0.15F);
         }
      }
   }

}
