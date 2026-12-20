package dev.uwuclient.packages.duels.o_.m;

import dev.uwuclient.eb.y;
import dev.uwuclient.oe.h;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class u {
   private final h motion = new h();
   private class_243 point;
   private class_243 heading;
   private class_1297 tracked;
   private int kind;
   private int lastKind;
   private long lastFrame;

   void reset() {
      this.motion.stop();
      this.beginTick();
      this.lastKind = 0;
      this.lastFrame = 0L;
   }

   void beginTick() {
      this.point = this.heading = null;
      this.tracked = null;
      this.kind = 0;
   }

   boolean idle() {
      return this.kind == 0;
   }

   void look(class_243 var1) {
      this.point = var1;
      this.heading = null;
      this.tracked = null;
      this.kind = 1;
   }

   void track(class_1297 var1) {
      this.tracked = var1;
      this.point = this.heading = null;
      this.kind = 2;
   }

   void heading(class_243 var1) {
      this.heading = var1;
      this.point = null;
      this.tracked = null;
      this.kind = 3;
   }

   class_243 point(class_746 var1) {
      return this.tracked != null ? (this.tracked.method_31481() ? null : body(var1, this.tracked)) : this.point;
   }

   float[] angles(class_746 var1) {
      class_243 var2 = this.tracked != null ? (this.tracked.method_31481() ? null : body(var1, this.tracked)) : this.point;
      if (var2 == null) {
         return null;
      } else {
         class_243 var3 = var2.method_1020(var1.method_33571());
         return var3.method_1027() < 1.0E-8
            ? null
            : new float[]{
               (float)(Math.toDegrees(Math.atan2(var3.field_1350, var3.field_1352)) - 90.0),
               (float)(-Math.toDegrees(Math.atan2(var3.field_1351, var3.method_37267())))
            };
      }
   }

   void rest() {
      this.motion.stop();
      this.lastFrame = 0L;
   }

   void frame(class_310 var1, class_746 var2, double var3) {
      long var5 = System.nanoTime();
      double var7 = this.lastFrame == 0L ? 0.0 : (var5 - this.lastFrame) / 1.0E9;
      this.lastFrame = var5;
      if (this.kind == 0) {
         this.coast(var1, var2, var7);
      } else {
         if (this.kind != this.lastKind || var7 > 0.1) {
            this.motion.reset();
            this.lastKind = this.kind;
         }

         class_243 var9;
         if (this.heading != null) {
            var9 = new class_243(this.heading.field_1352, -0.12 * this.heading.method_37267(), this.heading.field_1350);
         } else {
            class_243 var10 = this.tracked != null ? (this.tracked.method_31481() ? null : body(var2, this.tracked)) : this.point;
            if (var10 == null) {
               this.coast(var1, var2, var7);
               return;
            }

            var9 = var10.method_1020(var2.method_33571());
         }

         if (!(var9.method_1027() < 1.0E-8)) {
            double var15 = Math.toDegrees(Math.atan2(var9.field_1350, var9.field_1352)) - 90.0;
            double var12 = -Math.toDegrees(Math.atan2(var9.field_1351, var9.method_37267()));
            h.w var14 = this.motion
               .step(
                  class_3532.method_15338(var15 - var2.method_36454()),
                  var12 - var2.method_36455(),
                  0.0,
                  0.0,
                  var3,
                  (Double)var1.field_1690.method_42495().method_41753(),
                  y.ZOOM.mouseScale(),
                  true,
                  Math.min(0.05, Math.max(0.0, var7))
               );
            var2.method_5872(var14.yaw() / 0.15F, var14.pitch() / 0.15F);
         }
      }
   }

   private void coast(class_310 var1, class_746 var2, double var3) {
      h.w var5 = this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), y.ZOOM.mouseScale(), Math.min(0.05, Math.max(0.0, var3)));
      if (var5.yaw() != 0.0 || var5.pitch() != 0.0) {
         var2.method_5872(var5.yaw() / 0.15F, var5.pitch() / 0.15F);
      }
   }

   static class_243 body(class_746 var0, class_1297 var1) {
      class_238 var2 = var1.method_5829();
      double var3 = class_3532.method_15350(var0.method_23320(), var2.field_1322 + var2.method_17940() * 0.35, var2.field_1325 - 0.2);
      return new class_243(var1.method_23317(), var3, var1.method_23321());
   }

}
