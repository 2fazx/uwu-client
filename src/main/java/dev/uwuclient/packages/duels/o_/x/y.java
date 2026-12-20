package dev.uwuclient.packages.duels.o_.x;

import dev.uwuclient.oe.h;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class y {
   static final float DOWN = 88.5F;
   static final float DOWN_ENOUGH = 82.0F;
   private final h motion = new h();
   private class_1309 entity;
   private class_243 point;
   private boolean down;
   private class_243 facing;
   private Object eased;
   private long lastFrame;
   private float centreYaw;
   private float centrePitch;
   private boolean centreKnown;

   void track(class_1309 var1) {
      this.entity = var1;
      this.point = null;
      this.down = false;
   }

   void look(class_243 var1) {
      this.point = var1;
      this.entity = null;
      this.down = false;
   }

   void down(class_1309 var1, class_243 var2) {
      this.down = true;
      this.entity = var1;
      this.facing = var2;
      this.point = null;
   }

   void none() {
      this.entity = null;
      this.point = null;
      this.down = false;
   }

   void reset() {
      this.none();
      this.motion.stop();
      this.eased = null;
      this.lastFrame = 0L;
      this.centreKnown = false;
   }

   void frame(class_310 var1, class_746 var2, double var3) {
      long var5 = System.nanoTime();
      double var7 = this.lastFrame == 0L ? 0.0 : (var5 - this.lastFrame) / 1.0E9;
      this.lastFrame = var5;
      class_1309 var9 = this.entity;
      if (var9 != null && var9.method_31481()) {
         var9 = null;
      }

      if (var9 == null && this.point == null && !this.down) {
         this.eased = null;
         this.centreKnown = false;
         h.w var22 = this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), dev.uwuclient.eb.y.ZOOM.mouseScale(), Math.min(0.05, var7));
         if (var22.yaw() != 0.0 || var22.pitch() != 0.0) {
            var2.method_5872(var22.yaw() / 0.15F, var22.pitch() / 0.15F);
         }
      } else {
         Object var10 = this.down ? Boolean.TRUE : (var9 != null ? var9 : class_243.class);
         if (var10 != this.eased || var7 > 0.1) {
            this.motion.reset();
            this.eased = var10;
            this.centreKnown = false;
         }

         double var11 = Math.min(0.05, var7);
         if (!(var11 <= 0.0)) {
            class_243 var13 = var2.method_33571();
            if (this.down) {
               double var23 = 0.0;
               if (this.facing != null) {
                  var23 = class_3532.method_15393(
                     (float)(class_3532.method_15349(this.facing.field_1350, this.facing.field_1352) * 180.0F / (float)Math.PI) - 90.0F - var2.method_36454()
                  );
               } else if (var9 != null) {
                  var23 = class_3532.method_15393(angles(var13, var9.method_5829().method_1005())[0] - var2.method_36454());
               }

               this.turn(var1, var2, var23, 88.5F - var2.method_36455(), 0.0, 0.0, var3, var11);
            } else {
               double var15 = 0.0;
               double var17 = 0.0;
               class_243 var14;
               if (var9 != null) {
                  float var19 = var1.method_61966().method_60637(true);
                  class_238 var20 = var9.method_5829().method_997(var9.method_30950(var19).method_1020(var9.method_73189()));
                  float[] var21 = angles(var2.method_5836(var19), var20.method_1005());
                  if (this.centreKnown) {
                     var15 = class_3532.method_15393(var21[0] - this.centreYaw) / var11;
                     var17 = (var21[1] - this.centrePitch) / var11;
                  }

                  this.centreYaw = var21[0];
                  this.centrePitch = var21[1];
                  this.centreKnown = true;
                  var14 = bodyPoint(var2, var13, var9.method_5829());
               } else {
                  var14 = this.point;
               }

               class_243 var24 = var14.method_1020(var13);
               if (!(var24.method_1027() < 1.0E-6)) {
                  float[] var25 = angles(var13, var14);
                  this.turn(var1, var2, class_3532.method_15393(var25[0] - var2.method_36454()), var25[1] - var2.method_36455(), var15, var17, var3, var11);
               }
            }
         }
      }
   }

   private void turn(class_310 var1, class_746 var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      this.motion.at(var2.method_36455());
      h.w var15 = this.motion
         .step(var3, var5, var7, var9, var11, (Double)var1.field_1690.method_42495().method_41753(), dev.uwuclient.eb.y.ZOOM.mouseScale(), true, var13);
      if (var15.yaw() != 0.0 || var15.pitch() != 0.0) {
         var2.method_5872(var15.yaw() / 0.15F, var15.pitch() / 0.15F);
      }
   }

   static class_243 bodyPoint(class_746 var0, class_243 var1, class_238 var2) {
      double var3 = var2.method_17939();
      double var5 = var2.method_17940();
      double var7 = var2.method_17941();
      class_243 var9 = var1.method_1019(var0.method_5828(1.0F).method_1021(var1.method_1022(var2.method_1005())));
      return new class_243(
         class_3532.method_15350(var9.field_1352, var2.field_1323 + var3 * 0.3, var2.field_1320 - var3 * 0.3),
         class_3532.method_15350(var1.field_1351, var2.field_1322 + var5 * 0.15, var2.field_1325 - var5 * 0.1),
         class_3532.method_15350(var9.field_1350, var2.field_1321 + var7 * 0.3, var2.field_1324 - var7 * 0.3)
      );
   }

   static float[] angles(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return new float[]{
         (float)(class_3532.method_15349(var6, var2) * 180.0F / (float)Math.PI) - 90.0F,
         (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI))
      };
   }

}
