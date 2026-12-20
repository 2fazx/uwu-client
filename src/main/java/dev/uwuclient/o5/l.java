package dev.uwuclient.o5;

import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_638;

final class l {
   private final class_1309 entity;
   private final i motion = new i();
   private class_243 now;
   private double groundY;
   private boolean onGround;

   l(class_1309 var1) {
      this.entity = var1;
      this.now = server(var1);
   }

   class_1309 entity() {
      return this.entity;
   }

   static class_243 server(class_1309 var0) {
      return var0.method_66233().method_66265();
   }

   void update(class_638 var1, int var2) {
      class_243 var3 = server(this.entity);
      this.motion.update(var3, var2);
      this.now = var3;
      this.onGround = this.entity.method_24828();
      this.groundY = this.onGround ? var3.field_1351 : dev.uwuclient.h.p.floor(var1, var3, this.entity);
   }

   class_243 motion() {
      return this.motion.velocity();
   }

   double speed() {
      return this.motion().method_37267();
   }

   double groundY() {
      return this.groundY;
   }

   boolean airborne() {
      return !this.onGround && this.now.field_1351 - this.groundY > 1.5;
   }

   class_243 feet(double var1) {
      double var3 = Math.max(0.0, var1);
      double var5 = i.carried(var3);
      class_243 var7 = this.motion();
      double var8 = this.now.field_1351;
      if (this.entity.method_6128()) {
         var8 += var7.field_1351 * var5;
      } else if (!this.onGround) {
         double var10 = var7.field_1351;

         for (int var12 = 0; var12 < Math.min(160.0, var3); var12++) {
            var8 += var10 * Math.min(1.0, var3 - var12);
            var10 = (var10 - 0.08) * 0.98;
            if (var8 <= this.groundY) {
               var8 = this.groundY;
               break;
            }
         }
      }

      return new class_243(this.now.field_1352 + var7.field_1352 * var5, var8, this.now.field_1350 + var7.field_1350 * var5);
   }

   class_238 box(double var1) {
      class_243 var3 = this.feet(var1);
      double var4 = this.entity.method_17681() / 2.0;
      return new class_238(
         var3.field_1352 - var4,
         var3.field_1351,
         var3.field_1350 - var4,
         var3.field_1352 + var4,
         var3.field_1351 + this.entity.method_17682(),
         var3.field_1350 + var4
      );
   }

   double top() {
      return this.now.field_1351 + this.entity.method_17682();
   }

   class_243 position() {
      return this.now;
   }
}
