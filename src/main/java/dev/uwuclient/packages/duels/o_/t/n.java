package dev.uwuclient.packages.duels.o_.t;

import dev.uwuclient.eb.y;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class n {
   private final dev.uwuclient.oe.h motion = new dev.uwuclient.oe.h();
   private class_1309 entity;
   private class_243 point;
   private Object eased;
   private long lastFrame;
   private float centreYaw;
   private float centrePitch;
   private boolean centreKnown;

   void track(class_1309 var1) {
      this.entity = var1;
      this.point = null;
   }

   void look(class_243 var1) {
      this.point = var1;
      this.entity = null;
   }

   void none() {
      this.entity = null;
      this.point = null;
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

      Object var10 = var9 != null ? var9 : this.point;
      if (var10 == null) {
         this.eased = null;
         this.centreKnown = false;
         dev.uwuclient.oe.h.w var23 = this.motion.coast((Double)var1.field_1690.method_42495().method_41753(), y.ZOOM.mouseScale(), Math.min(0.05, var7));
         if (var23.yaw() != 0.0 || var23.pitch() != 0.0) {
            var2.method_5872(var23.yaw() / 0.15F, var23.pitch() / 0.15F);
         }
      } else {
         Object var11 = var9 != null ? var9 : class_243.class;
         if (var11 != this.eased || var7 > 0.1) {
            this.motion.reset();
            this.eased = var11;
            this.centreKnown = false;
         }

         double var12 = Math.min(0.05, var7);
         if (!(var12 <= 0.0)) {
            class_243 var14 = var2.method_33571();
            double var16 = 0.0;
            double var18 = 0.0;
            class_243 var15;
            if (var9 != null) {
               float var20 = var1.method_61966().method_60637(true);
               class_238 var21 = var9.method_5829().method_997(var9.method_30950(var20).method_1020(var9.method_73189()));
               float[] var22 = angles(var2.method_5836(var20), var21.method_1005());
               if (this.centreKnown) {
                  var16 = class_3532.method_15393(var22[0] - this.centreYaw) / var12;
                  var18 = (var22[1] - this.centrePitch) / var12;
               }

               this.centreYaw = var22[0];
               this.centrePitch = var22[1];
               this.centreKnown = true;
               var15 = bodyPoint(var2, var14, var9.method_5829());
            } else {
               var15 = this.point;
            }

            class_243 var24 = var15.method_1020(var14);
            if (!(var24.method_1027() < 1.0E-6)) {
               float[] var25 = angles(var14, var15);
               dev.uwuclient.oe.h.w var26 = this.motion
                  .step(
                     class_3532.method_15393(var25[0] - var2.method_36454()),
                     var25[1] - var2.method_36455(),
                     var16,
                     var18,
                     var3,
                     (Double)var1.field_1690.method_42495().method_41753(),
                     y.ZOOM.mouseScale(),
                     true,
                     var12
                  );
               if (var26.yaw() != 0.0 || var26.pitch() != 0.0) {
                  var2.method_5872(var26.yaw() / 0.15F, var26.pitch() / 0.15F);
               }
            }
         }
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
