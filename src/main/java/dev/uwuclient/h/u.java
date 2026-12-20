package dev.uwuclient.h;

import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1600;
import java.util.function.Predicate;
import net.minecraft.class_10192;
import net.minecraft.class_10590;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1671;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_8956;
import net.minecraft.class_9284;
import net.minecraft.class_9334;
import net.minecraft.class_9701;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;

public final class u {
   public static final int NONE = -1;
   public static final int OFFHAND = 40;
   static final int MENU_CHEST = 6;
   private static boolean waitingForInventory;

   private u() {
   }

   public static void beginTick() {
      waitingForInventory = false;
   }

   public static boolean waitingForInventory() {
      return waitingForInventory;
   }

   public static boolean mace(class_1799 var0) {
      return var0.method_31574(class_1802.field_49814);
   }

   public static boolean elytra(class_1799 var0) {
      return class_1309.method_63624(var0, class_1304.field_6174);
   }

   public static boolean chestplate(class_1799 var0) {
      class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
      return var1 != null && var1.comp_3174() == class_1304.field_6174 && !var0.method_57826(class_9334.field_54197);
   }

   public static boolean rocket(class_1799 var0) {
      if (!var0.method_31574(class_1802.field_8639)) {
         return false;
      } else {
         class_9284 var1 = (class_9284)var0.method_58694(class_9334.field_49616);
         return var1 == null || var1.comp_2392().isEmpty();
      }
   }

   public static boolean windCharge(class_1799 var0) {
      return var0.method_31574(class_1802.field_49098);
   }

   public static boolean pearl(class_1799 var0) {
      return var0.method_31574(class_1802.field_8634);
   }

   public static boolean totem(class_1799 var0) {
      return var0.method_31574(class_1802.field_8288);
   }

   public static boolean shieldBreaker(class_1799 var0) {
      class_10590 var1 = (class_10590)var0.method_58694(class_9334.field_55878);
      return var1 != null && var1.comp_3602() > 0.0F;
   }

   public static boolean waterBucket(class_1799 var0) {
      return var0.method_31574(class_1802.field_8705);
   }

   public static boolean emptyBucket(class_1799 var0) {
      return var0.method_31574(class_1802.field_8550);
   }

   public static class_1799 item(class_746 var0, int var1) {
      return var1 == -1 ? class_1799.field_8037 : var0.method_31548().method_5438(var1);
   }

   public static int find(class_746 var0, Predicate<class_1799> var1, boolean var2) {
      class_1661 var3 = var0.method_31548();
      if (usable(var0, var3.method_5438(40), var1)) {
         return 40;
      } else {
         int var4 = var3.method_67532();
         if (usable(var0, var3.method_5438(var4), var1)) {
            return var4;
         } else {
            for (int var5 = 0; var5 < 9; var5++) {
               if (usable(var0, var3.method_5438(var5), var1)) {
                  return var5;
               }
            }

            if (var2) {
               for (int var6 = 9; var6 < 36; var6++) {
                  if (usable(var0, var3.method_5438(var6), var1)) {
                     return var6;
                  }
               }
            }

            return -1;
         }
      }
   }

   private static boolean usable(class_746 var0, class_1799 var1, Predicate<class_1799> var2) {
      return !var1.method_7960() && var2.test(var1) && !var0.method_7357().method_7904(var1);
   }

   public static int bestMace(class_746 var0, class_1309 var1, double var2, boolean var4, boolean var5) {
      if (!var4) {
         return find(var0, u::mace, var5);
      } else {
         class_1661 var6 = var0.method_31548();
         int var7 = -1;
         double var8 = Double.NEGATIVE_INFINITY;
         int var10 = var5 ? 36 : 9;

         for (int var11 = 0; var11 < var10; var11++) {
            class_1799 var12 = var6.method_5438(var11);
            if (mace(var12)) {
               double var13 = x.score(var0, var12, var1, var2) + (var11 == var6.method_67532() ? 0.5 : 0.0);
               if (var13 > var8) {
                  var8 = var13;
                  var7 = var11;
               }
            }
         }

         return var7;
      }
   }

   public static int bestChestplate(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      int var2 = -1;
      double var3 = -1.0;

      for (int var5 = 0; var5 < 36; var5++) {
         class_1799 var6 = var1.method_5438(var5);
         if (chestplate(var6) && !class_1890.method_60142(var6, class_9701.field_51656)) {
            double var7 = armorOf(var6);
            if (var7 > var3) {
               var3 = var7;
               var2 = var5;
            }
         }
      }

      return var2;
   }

   private static double armorOf(class_1799 var0) {
      double[] var1 = new double[]{0.0};
      var0.method_57354(class_1304.field_6174, (var1x, var2) -> {
         if (var1x.comp_349() == class_5134.field_23724.comp_349() || var1x.comp_349() == class_5134.field_23725.comp_349()) {
            var1[0] += var2.comp_2449();
         }
      });
      return var1[0];
   }

   public static class_1799 chest(class_746 var0) {
      return var0.method_6118(class_1304.field_6174);
   }

   public static boolean wearingElytra(class_746 var0) {
      return elytra(chest(var0));
   }

   public static boolean boosting(class_310 var0, class_746 var1) {
      if (var0.field_1687 == null) {
         return false;
      } else {
         for (class_1297 var3 : var0.field_1687.method_18112()) {
            if (var3 instanceof class_1671 var4 && !var4.method_31481() && ((M1600)var4).uwuclient$attachedTo() == var1) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean windChargeFlying(class_310 var0, class_746 var1) {
      if (var0.field_1687 == null) {
         return false;
      } else {
         for (class_1297 var3 : var0.field_1687.method_18112()) {
            if (var3 instanceof class_8956 var4 && !var4.method_31481() && var4.method_24921() == var1) {
               return true;
            }
         }

         return false;
      }
   }

   public static int menuSlot(int var0) {
      if (var0 == 40) {
         return 45;
      } else {
         return var0 < 9 ? 36 + var0 : var0;
      }
   }

   public static int toHand(class_310 var0, class_746 var1, int var2, int var3) {
      if (var2 != -1 && var2 != 40 && var2 >= 9) {
         int var4 = freeHotbarSlot(var1, var3);
         int var5 = B2.m55(var0, var1, var2, var3, () -> {
            var0.field_1761.method_2906(var1.field_7498.field_7763, menuSlot(var2), var4, class_1713.field_7791, var1);
            return var4;
         });
         waitingForInventory = var5 == -1;
         return var5;
      } else {
         return var2;
      }
   }

   private static int freeHotbarSlot(class_746 var0, int var1) {
      class_1661 var2 = var0.method_31548();

      for (int var3 = 0; var3 < 9; var3++) {
         if (var3 != var1 && var2.method_5438(var3).method_7960()) {
            return var3;
         }
      }

      for (int var5 = 8; var5 >= 0; var5--) {
         class_1799 var4 = var2.method_5438(var5);
         if (var5 != var1
            && var5 != var2.method_67532()
            && !mace(var4)
            && !var4.method_31574(class_1802.field_8288)
            && !var4.method_31573(class_3489.field_42611)) {
            return var5;
         }
      }

      return var1 == 8 ? 0 : 8;
   }

   public static void select(class_746 var0, int var1) {
      if (var1 >= 0 && var1 < 9) {
         var0.method_31548().method_61496(var1);
      }
   }

   public static class_1268 hand(class_746 var0, int var1) {
      return var1 == 40 ? class_1268.field_5810 : class_1268.field_5808;
   }

   public static boolean use(class_310 var0, class_746 var1, class_1268 var2) {
      if (var0.field_1761 != null && var0.field_1755 == null && !B2.m43()) {
         if (var0.field_1761.method_2919(var1, var2) instanceof class_9860 var4) {
            if (var4.comp_2909() == class_9861.field_52427) {
               var1.method_6104(var2);
               var1.method_7350();
            }

            var0.field_1773.field_4012.method_3215(var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean wear(class_310 var0, class_746 var1, int var2) {
      if (var2 != -1 && var0.field_1761 != null) {
         boolean var3 = B2.m56(var0, var1, var2, () -> {
            int var3x = var1.field_7498.field_7763;
            if (var2 >= 9 && var2 != 40) {
               var0.field_1761.method_2906(var3x, menuSlot(var2), 0, class_1713.field_7790, var1);
               var0.field_1761.method_2906(var3x, 6, 0, class_1713.field_7790, var1);
               var0.field_1761.method_2906(var3x, menuSlot(var2), 0, class_1713.field_7790, var1);
            } else {
               var0.field_1761.method_2906(var3x, 6, var2 == 40 ? 40 : var2, class_1713.field_7791, var1);
            }

            return var2;
         });
         waitingForInventory = !var3;
         return var3;
      } else {
         return false;
      }
   }

   public static boolean totemToOffhand(class_310 var0, class_746 var1) {
      if (var0.field_1761 != null && !totem(var1.method_6079())) {
         int var2 = find(var1, u::totem, true);
         return var2 != -1 && var2 != 40 ? B2.m57(var0, var1, var2, () -> {
            var0.field_1761.method_2906(var1.field_7498.field_7763, menuSlot(var2), 40, class_1713.field_7791, var1);
            return var2;
         }) : false;
      } else {
         return false;
      }
   }

   public static boolean takeOffChest(class_310 var0, class_746 var1) {
      if (var0.field_1761 != null && !chest(var1).method_7960()) {
         class_1661 var2 = var1.method_31548();

         for (int var3 = 9; var3 < 36; var3++) {
            if (var2.method_5438(var3).method_7960()) {
               return B2.m58(var0, var1, -1, () -> {
                  var0.field_1761.method_2906(var1.field_7498.field_7763, 6, 0, class_1713.field_7794, var1);
                  return 6;
               });
            }
         }

         for (int var5 = 0; var5 < 9; var5++) {
            if (var2.method_5438(var5).method_7960()) {
               int var4 = var5;
               return B2.m58(var0, var1, menuSlot(var4), () -> {
                  var0.field_1761.method_2906(var1.field_7498.field_7763, 6, var4, class_1713.field_7791, var1);
                  return 6;
               });
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int windBurst(class_746 var0, class_1799 var1) {
      return x.level(var0, class_1893.field_50159, var1);
   }
}
