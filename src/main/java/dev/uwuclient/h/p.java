package dev.uwuclient.h;

import java.util.Arrays;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class p {
   private final class_1309 entity;
   private final l motion = new l();
   private final class_243[] predicted = new class_243[161];
   private double groundY;
   private boolean onGround;

   public p(class_1309 var1) {
      this.entity = var1;
   }

   public class_1309 entity() {
      return this.entity;
   }

   public void update(class_638 var1) {
      this.motion.observe(this.entity.method_73189());
      Arrays.fill(this.predicted, null);
      this.onGround = this.entity.method_24828();
      this.groundY = this.onGround ? this.entity.method_23318() : floor(var1, this.entity.method_73189(), this.entity);
   }

   public double vx() {
      return this.motion.velocity().field_1352;
   }

   public double vz() {
      return this.motion.velocity().field_1350;
   }

   public double speed() {
      return this.motion.velocity().method_37267();
   }

   public double groundY() {
      return this.groundY;
   }

   public class_243 feet(int var1) {
      int var2 = Math.max(0, Math.min(var1, 160));
      class_243 var3 = this.predicted[var2];
      if (var3 != null) {
         return var3;
      } else {
         boolean var4 = this.entity.method_6128()
            || this.entity.method_5740()
            || this.entity.method_5799()
            || this.entity.method_5771()
            || this.entity.method_6059(class_1294.field_5902);
         class_243 var5 = this.motion.predict(this.entity.method_73189(), var2, this.onGround, var4, this.groundY);
         this.predicted[var2] = var5;
         return var5;
      }
   }

   public class_238 box(int var1) {
      class_243 var2 = this.entity.method_73189();
      class_243 var3 = this.feet(var1);
      return this.entity.method_5829().method_997(var3.method_1020(var2));
   }

   public double top() {
      return this.entity.method_5829().field_1325;
   }

   public static double floor(class_638 var0, class_243 var1, class_1309 var2) {
      class_243 var3 = var1.method_1031(0.0, 0.05, 0.0);
      class_243 var4 = var1.method_1031(0.0, -64.0, 0.0);
      class_3965 var5 = var0.method_17742(new class_3959(var3, var4, class_3960.field_17558, class_242.field_1347, var2));
      return var5.method_17783() == class_240.field_1333 ? var4.field_1351 : var5.method_17784().field_1351;
   }
}
