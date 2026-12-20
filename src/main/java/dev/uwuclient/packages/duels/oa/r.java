package dev.uwuclient.packages.duels.oa;

import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class r {
   private static final int RECOVERED = 9;
   private static final int FULL_RECOVERY = 20;
   private static final float STRONG = 0.9F;
   private static final int ANSWER_TICKS = 4;
   private static class_1297 lastHit;
   private static int lastHitAt;
   private static class_1657 lastAttacker;
   private static class_1297 brokenShield;
   private static int brokenUntil;

   private r() {
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      lastAttacker = var0;
      lastHit = var1;
      lastHitAt = var0.field_6012;
   }

   public static boolean attackedThisTick(class_1657 var0) {
      return lastAttacker == var0 && lastHitAt == var0.field_6012;
   }

   public static int ticksToCount(class_746 var0, class_1309 var1, boolean var2, boolean var3, boolean var4) {
      int var5 = 0;
      boolean var6 = var4 && canCrit(var0) && !var0.method_24828() && var0.field_6017 > 0.0;
      if (var2) {
         float var7 = var0.method_7261(0.5F);
         float var8 = var0.method_7279();
         float var9 = Math.min(1.0F, 0.9F + 1.0F / var8);
         if (var6 && var7 < var9) {
            var5 = Math.max(var5, Math.max(1, class_3532.method_15386((var9 - var7) * var8 + 0.001F)));
         } else if (!var6 && var7 < 1.0F) {
            var5 = Math.max(var5, class_3532.method_15386((1.0F - var7) * var8 - 0.001F));
         }
      }

      if (var3) {
         int var10 = var1.field_6008;
         int var11 = var0.field_6012 - lastHitAt;
         if (var1 == lastHit && var11 >= 0 && var11 <= 4) {
            var10 = Math.max(var10, 20 - var11);
         }

         if (var10 > 9) {
            var5 = Math.max(var5, var10 - 9);
         }
      }

      if (var4 && !var6 && canCrit(var0)) {
         if (!var0.method_24828() && var0.field_6017 <= 0.0) {
            var5 = Math.max(var5, ticksToFall(var0, var0.method_18798().field_1351));
         } else if (var0.method_24828() && class_310.method_1551().field_1690.field_1903.method_1434()) {
            var5 = Math.max(var5, ticksToFall(var0, var0.method_45325(class_5134.field_23728) + var0.method_37416()));
         }
      }

      return var5;
   }

   private static boolean canCrit(class_746 var0) {
      return !var0.method_6101()
         && !var0.method_5799()
         && !var0.method_5771()
         && !var0.method_6059(class_1294.field_5919)
         && !var0.method_6059(class_1294.field_5902)
         && !var0.method_5765()
         && !var0.method_5624()
         && !var0.method_31549().field_7479
         && !var0.method_6128();
   }

   private static int ticksToFall(class_746 var0, double var1) {
      double var3 = var0.method_56989();

      int var5;
      for (var5 = 1; var1 >= 0.0 && var5 < 40; var5++) {
         var1 = (var1 - var3) * 0.98;
      }

      return var5;
   }

   public static boolean shielded(class_746 var0, class_1309 var1) {
      return shielded(var0, var1, 0);
   }

   public static boolean shielded(class_746 var0, class_1309 var1, int var2) {
      if (var1 == brokenShield && var0.field_6012 < brokenUntil) {
         return false;
      } else if (!var1.method_6115()) {
         return false;
      } else {
         class_1799 var3 = var1.method_6030();
         class_10707 var4 = (class_10707)var3.method_58694(class_9334.field_56396);
         if (var4 != null && var1.method_6048() + Math.max(0, var2) >= var4.method_67197()) {
            class_1282 var5 = var0.method_48923().method_48802(var0);
            if (var4.comp_3637().<Boolean>map(var5::method_48789).orElse(false)) {
               return false;
            } else {
               class_243 var6 = var1.method_5631(0.0F, var1.method_5791());
               class_243 var7 = var0.method_73189().method_1020(var1.method_73189());
               var7 = new class_243(var7.field_1352, 0.0, var7.field_1350).method_1029();
               double var8 = Math.acos(class_3532.method_15350(var7.method_1026(var6), -1.0, 1.0));
               return var4.method_67202(var5, 1.0F, var8) > 0.5F;
            }
         } else {
            return false;
         }
      }
   }

   public static boolean breaksShields(class_1799 var0) {
      class_10590 var1 = (class_10590)var0.method_58694(class_9334.field_55878);
      return var1 != null && var1.comp_3602() > 0.0F;
   }

   public static void shieldBroken(class_1657 var0, class_1297 var1, int var2) {
      brokenShield = var1;
      brokenUntil = var0.field_6012 + var2;
   }

}
