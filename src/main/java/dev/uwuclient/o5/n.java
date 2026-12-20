package dev.uwuclient.o5;

import java.util.Optional;
import net.minecraft.class_12123;
import net.minecraft.class_12392;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3483;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_9334;
import net.minecraft.class_12123.class_12124;

public final class n {
   private static final double PLAYER_FACTOR = 1.0;
   private static final class_12392 SPEAR_RANGE = new class_12392(2.0F, 4.5F, 2.0F, 6.5F, 0.125F, 0.5F);

   private n() {
   }

   public static boolean spear(class_1799 var0) {
      return !var0.method_7960() && var0.method_57826(class_9334.field_63632);
   }

   public static class_12123 kinetic(class_1799 var0) {
      return (class_12123)var0.method_58694(class_9334.field_63632);
   }

   public static int delay(class_1799 var0) {
      class_12123 var1 = kinetic(var0);
      return var1 == null ? 0 : var1.comp_4957();
   }

   public static int damageWindow(class_1799 var0) {
      class_12123 var1 = kinetic(var0);
      return var1 == null ? 0 : var1.comp_4960().<Integer>map(class_12124::comp_4965).orElse(0);
   }

   public static class_12392 range(class_1799 var0) {
      class_12392 var1 = (class_12392)var0.method_58694(class_9334.field_64680);
      return var1 != null ? var1 : SPEAR_RANGE;
   }

   public static boolean reaches(class_243 var0, class_243 var1, double var2, class_12392 var4, class_238 var5) {
      class_243 var6 = var0.method_1019(var1.method_1021(var4.comp_5260()));
      class_243 var7 = var0.method_1019(var1.method_1021(var4.comp_5261() + Math.max(0.0, var2)));
      if (!var5.method_1006(var6) && !var5.method_992(var6, var7).isPresent()) {
         Optional var8 = var5.method_1014(var4.comp_5262()).method_992(var6, var7);
         return var8.isPresent();
      } else {
         return true;
      }
   }

   public static double along(class_243 var0, class_243 var1, class_238 var2) {
      class_243 var3 = var2.method_1005();
      return var3.method_1020(var0).method_1026(var1) - Math.max(var2.method_17939(), var2.method_17941()) * 0.5;
   }

   public static n.b stab(class_746 var0, class_1799 var1, class_1309 var2, double var3, double var5, int var7) {
      class_12123 var8 = kinetic(var1);
      if (var8 != null && var7 >= 0) {
         double var9 = Math.max(0.0, var3 - var5);
         boolean var11 = var8.comp_4958().map(var5x -> test(var5x, var7, var3, var9)).orElse(false);
         boolean var12 = var8.comp_4959().map(var5x -> test(var5x, var7, var3, var9)).orElse(false);
         boolean var13 = var8.comp_4960().map(var5x -> test(var5x, var7, var3, var9)).orElse(false);
         if (!var13) {
            return new n.b(false, var12, var11, 0.0, 0.0);
         } else {
            double var14 = raw(var0, var1, var2, var9);
            return new n.b(true, var12, var11, var14, taken(var0, var2, var14));
         }
      } else {
         return n.b.NONE;
      }
   }

   public static double raw(class_746 var0, class_1799 var1, class_1309 var2, double var3) {
      class_12123 var5 = kinetic(var1);
      if (var5 == null) {
         return 0.0;
      } else {
         double var6 = var0.method_45326(class_5134.field_23721) + class_3532.method_15357(var3 * var5.comp_4962());
         return var6 + bonus(var0, var1, var2);
      }
   }

   private static double bonus(class_746 var0, class_1799 var1, class_1309 var2) {
      double var3 = 0.0;
      int var5 = level(var0, class_1893.field_9118, var1);
      if (var5 > 0) {
         var3 += 0.5 * var5 + 0.5;
      }

      if (var2.method_5864().method_20210(class_3483.field_49931)) {
         var3 += 2.5 * level(var0, class_1893.field_9123, var1);
      }

      if (var2.method_5864().method_20210(class_3483.field_48285)) {
         var3 += 2.5 * level(var0, class_1893.field_9112, var1);
      }

      return var3;
   }

   public static double taken(class_746 var0, class_1309 var1, double var2) {
      double var4 = var1.method_6096();
      double var6 = var1.method_45325(class_5134.field_23725);
      double var8 = class_3532.method_15350(var4 - var2 / (2.0 + var6 / 4.0), var4 * 0.2, 20.0) / 25.0;
      double var10 = var2 * (1.0 - var8);
      class_1293 var12 = var1.method_6112(class_1294.field_5907);
      if (var12 != null) {
         var10 *= Math.max(0.0, 1.0 - 0.2 * (var12.method_5578() + 1));
      }

      int var13 = 0;

      for (class_1304 var17 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         var13 += level(var0, class_1893.field_9111, var1.method_6118(var17));
      }

      return var10 * (1.0 - Math.min(20, var13) / 25.0);
   }

   public static double left(class_1309 var0) {
      return var0.method_6032() + var0.method_6067();
   }

   private static boolean test(class_12124 var0, int var1, double var2, double var4) {
      return var1 <= var0.comp_4965() && var2 >= var0.comp_4966() * 1.0 && var4 >= var0.comp_4967() * 1.0;
   }

   private static int level(class_746 var0, class_5321<class_1887> var1, class_1799 var2) {
      if (var2.method_7960()) {
         return 0;
      } else {
         class_6880 var3 = (class_6880)var0.method_73183().method_30349().method_30530(class_7924.field_41265).method_46746(var1).orElse(null);
         return var3 == null ? 0 : class_1890.method_8225(var3, var2);
      }
   }

   public static double score(class_746 var0, class_1799 var1, class_1309 var2, double var3) {
      return taken(var0, var2, raw(var0, var1, var2, var3)) - delay(var1) * 0.05 + var1.method_7936() * 1.0E-6 - var1.method_7919() * 1.0E-6;
   }

   public record b(boolean damage, boolean knockback, boolean dismount, double raw, double taken) {
      public static final n.b NONE = new n.b(false, false, false, 0.0, 0.0);
   }
}
