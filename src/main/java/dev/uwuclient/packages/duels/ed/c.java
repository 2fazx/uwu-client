package dev.uwuclient.packages.duels.ed;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.class_10584;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_243;
import net.minecraft.class_3483;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_9304;

final class c {
   private static final class_1304[] ARMOUR = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};

   private c() {
   }

   static class_243 serverPosition(class_1309 var0) {
      class_10584 var1 = var0.method_66233();
      return var1 != null && var1.method_66270() ? var1.method_66265() : var0.method_73189();
   }

   static double resistance(class_1309 var0) {
      double[] var1 = new double[]{var0.method_45326(class_5134.field_23718), 0.0, 1.0};

      for (class_1304 var5 : (class_1304[])((class_1304[])EnumValues.values(class_1304.class))) {
         class_1799 var6 = var0.method_6118(var5);
         if (!var6.method_7960()) {
            var6.method_57354(var5, (var1x, var2) -> {
               if (var1x.comp_349() == class_5134.field_23718.comp_349()) {
                  switch (var2.comp_2450()) {
                     case field_6328:
                        var1[0] += var2.comp_2449();
                        break;
                     case field_6330:
                        var1[1] += var2.comp_2449();
                        break;
                     case field_6331:
                        var1[2] *= 1.0 + var2.comp_2449();
                  }
               }
            });
         }
      }

      return class_3532.method_15350(var1[0] * (1.0 + var1[1]) * var1[2], 0.0, 1.0);
   }

   static float life(class_1309 var0) {
      float var1 = var0.method_6032();
      return (Float.isNaN(var1) ? var0.method_6063() : var1) + Math.max(0.0F, var0.method_6067());
   }

   static boolean totem(class_1309 var0) {
      return var0.method_6047().method_31574(class_1802.field_8288) || var0.method_6079().method_31574(class_1802.field_8288);
   }

   static void describe(class_1309 var0, r.i var1) {
      var1.halfWidth = var0.method_17681() / 2.0;
      var1.height = var0.method_17682();
      var1.player = var0.method_5864() == class_1299.field_6097;
      var1.gravity = var0.method_56989();
      var1.safeFall = var0.method_45325(class_5134.field_49079);
      var1.fallMultiplier = var0.method_45325(class_5134.field_49077);
      var1.fallImmune = var0.method_5864().method_20210(class_3483.field_42971);
      var1.fireImmune = var0.method_5753() || var0.method_6059(class_1294.field_5918);
      var1.sneaking = var0.method_5715();
      var1.stepHeight = var0.method_49476();
      var1.life = life(var0);
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      for (class_1304 var8 : ARMOUR) {
         class_9304 var9 = var0.method_6118(var8).method_58657();

         for (Entry var11 : var9.method_57539()) {
            if (((class_6880)var11.getKey()).method_40225(class_1893.field_9111)) {
               var2 += var11.getIntValue();
            } else if (((class_6880)var11.getKey()).method_40225(class_1893.field_9129)) {
               var3 += var11.getIntValue();
            } else if (((class_6880)var11.getKey()).method_40225(class_1893.field_9095)) {
               var4 += var11.getIntValue();
            }
         }
      }

      var1.fallKept = 1.0F - Math.min(20, var2 + 3 * var3) / 25.0F;
      float var12 = var0.method_6096();
      float var13 = (float)var0.method_45325(class_5134.field_23725);
      var1.lavaHit = throughArmour(4.0F, var12, var13) * (1.0F - Math.min(20, var2 + 2 * var4) / 25.0F);
      var1.pointHit = throughArmour(1.0F, var12, var13) * (1.0F - Math.min(20, var2) / 25.0F);
   }

   private static float throughArmour(float var0, float var1, float var2) {
      float var3 = class_3532.method_15363(var1 - var0 / (2.0F + var2 / 4.0F), var1 * 0.2F, 20.0F);
      return var0 * (1.0F - var3 / 25.0F);
   }

   static int knockbackLevel(class_1799 var0) {
      for (Entry var2 : var0.method_58657().method_57539()) {
         if (((class_6880)var2.getKey()).method_40225(class_1893.field_9121)) {
            return var2.getIntValue();
         }
      }

      return 0;
   }

}
