package dev.uwuclient.packages.duels.eg;

import dev.uwuclient.eb.y;
import dev.uwuclient.oe.h;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class l {
   private final h motion = new h();
   private class_243 point;
   private class_243 heading;
   private class_1309 tracked;
   private Object owner;
   private Object desiredOwner;
   private long lastFrame;

   void reset() {
      this.motion.stop();
      this.beginTick();
      this.owner = this.desiredOwner = null;
      this.lastFrame = 0L;
   }

   void beginTick() {
      this.point = this.heading = null;
      this.tracked = null;
   }

   void look(class_243 var1, Object var2) {
      this.point = var1;
      this.heading = null;
      this.desiredOwner = var2;
      this.tracked = var2 instanceof class_1309 var3 ? var3 : null;
   }

   void heading(class_243 var1, Object var2) {
      this.heading = var1;
      this.point = null;
      this.tracked = null;
      this.desiredOwner = var2;
   }

   void frame(class_310 var1, class_746 var2, double var3) {
      long var5 = System.nanoTime();
      double var7 = this.lastFrame == 0L ? 0.0 : (var5 - this.lastFrame) / 1.0E9;
      this.lastFrame = var5;
      if (this.point == null && this.heading == null) {
         this.coast(var1, var2, var7);
      } else {
         if (this.owner != this.desiredOwner) {
            this.motion.reset();
            this.owner = this.desiredOwner;
         }

         if (var7 > 0.1) {
            this.motion.reset();
         }

         class_243 var9 = this.tracked == null ? this.point : (this.tracked.method_31481() ? null : t.meleeAim(var1, this.tracked));
         if (this.heading == null && var9 == null) {
            this.coast(var1, var2, var7);
         } else {
            class_243 var10 = this.heading != null ? this.heading : var9.method_1020(var2.method_33571());
            if (!(var10.method_1027() < 1.0E-8)) {
               double var11 = var10.method_37268() < 1.0E-6 ? var2.method_36454() : Math.toDegrees(Math.atan2(var10.field_1350, var10.field_1352)) - 90.0;
               double var13 = -Math.toDegrees(Math.atan2(var10.field_1351, var10.method_37267()));
               h.w var15 = this.motion
                  .step(
                     class_3532.method_15338(var11 - var2.method_36454()),
                     var13 - var2.method_36455(),
                     0.0,
                     0.0,
                     var3,
                     (Double)var1.field_1690.method_42495().method_41753(),
                     y.ZOOM.mouseScale(),
                     true,
                     Math.min(0.05, Math.max(0.0, var7))
                  );
               var2.method_5872(var15.yaw() / 0.15F, var15.pitch() / 0.15F);
            }
         }
      }
   }

   private void coast(class_310 var1, class_746 var2, double var3) {
      h.w var5 = this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), y.ZOOM.mouseScale(), Math.min(0.05, Math.max(0.0, var3)));
      if (var5.yaw() != 0.0 || var5.pitch() != 0.0) {
         var2.method_5872(var5.yaw() / 0.15F, var5.pitch() / 0.15F);
      }
   }

}
