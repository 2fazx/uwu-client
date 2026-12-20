package dev.uwuclient.qu;

import dev.uwuclient.eb.y;
import dev.uwuclient.oe.h;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class r {
   private final h motion = new h();
   private long lastFrame;
   private float leftYaw = Float.NaN;
   private float leftPitch = Float.NaN;
   private float keptYaw = Float.NaN;
   private boolean touched;

   public void frame(class_310 var1, class_746 var2, float var3, float var4, double var5) {
      long var7 = System.nanoTime();
      double var9 = this.lastFrame == 0L ? 0.0 : (var7 - this.lastFrame) / 1.0E9;
      this.lastFrame = var7;
      float var11 = Float.isNaN(this.leftYaw) ? 0.0F : class_3532.method_15393(var2.method_36454() - this.leftYaw);
      if (!Float.isNaN(this.leftYaw) && (Math.abs(var11) > 0.01F || Math.abs(var2.method_36455() - this.leftPitch) > 0.01F)) {
         this.touched = true;
      }

      if (var9 > 0.1) {
         this.motion.reset();
      }

      double var12;
      if (Float.isNaN(var3)) {
         this.keptYaw = Float.isNaN(this.keptYaw) ? var2.method_36454() : this.keptYaw + var11;
         var12 = class_3532.method_15393(this.keptYaw - var2.method_36454());
      } else {
         this.keptYaw = Float.NaN;
         var12 = class_3532.method_15393(var3 - var2.method_36454());
      }

      this.motion.at(var2.method_36455());
      h.w var14 = this.motion
         .step(
            var12,
            class_3532.method_15363(var4, -90.0F, 90.0F) - var2.method_36455(),
            0.0,
            0.0,
            var5,
            (Double)var1.field_1690.method_42495().method_41753(),
            y.ZOOM.mouseScale(),
            true,
            Math.min(0.05, var9)
         );
      this.turn(var2, var14);
   }

   public void coast(class_310 var1, class_746 var2) {
      if (this.lastFrame != 0L) {
         long var3 = System.nanoTime();
         double var5 = (var3 - this.lastFrame) / 1.0E9;
         this.lastFrame = var3;
         this.turn(var2, this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), y.ZOOM.mouseScale(), Math.min(0.05, var5)));
         if (!this.motion.moving()) {
            this.stop();
         }
      }
   }

   private void turn(class_746 var1, h.w var2) {
      if (var2.yaw() != 0.0 || var2.pitch() != 0.0) {
         var1.method_5872(var2.yaw() / 0.15F, var2.pitch() / 0.15F);
      }

      this.leftYaw = var1.method_36454();
      this.leftPitch = var1.method_36455();
   }

   public void retarget() {
      this.motion.reset();
   }

   public boolean touched() {
      return this.touched;
   }

   public boolean moving() {
      return this.motion.moving();
   }

   public void stop() {
      this.motion.stop();
      this.lastFrame = 0L;
      this.leftYaw = this.leftPitch = this.keptYaw = Float.NaN;
      this.touched = false;
   }
}
