package dev.uwuclient.h;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_746;

public final class o {
   private o() {
   }

   public static o.l pearlCatch(class_243 var0, class_243 var1, int var2, class_243 var3, class_243 var4, int var5) {
      b.i var6 = b.aim(var0, var1, var2, var3, var4, var5);
      return var6 == null ? null : new o.l(var6.direction(), var6.position(), var6.ticks());
   }

   public static o.l followPearl(class_243 var0, class_243 var1, int var2, class_243 var3, class_243 var4, int var5, class_243 var6) {
      b.i var7 = b.follow(var0, var1, var2, var3, var4, var5, var6);
      return var7 == null ? null : new o.l(var7.direction(), var7.position(), var7.ticks());
   }

   public static double smashBonus(class_746 var0, class_1799 var1, double var2) {
      return x.raw(var0, var1, var2, 0.0F, false) - 1.2000000000000002;
   }

   public static double taken(class_746 var0, class_1799 var1, class_1309 var2, double var3) {
      return x.taken(var0, var1, var2, var3);
   }

   public static double left(class_1309 var0) {
      return x.left(var0);
   }

   public record l(class_243 direction, class_243 position, int ticks) {
   }
}
