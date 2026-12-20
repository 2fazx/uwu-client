package dev.uwuclient.qe;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2561;
import net.minecraft.class_3489;
import net.minecraft.class_4174;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

final class dp {
   static final int NONE = -1;
   static final int OFFHAND = 40;
   private static final Set<class_1792> NOT_FOOD = Set.of(
      class_1802.field_8511,
      class_1802.field_8680,
      class_1802.field_8635,
      class_1802.field_8323,
      class_1802.field_8726,
      class_1802.field_8233,
      class_1802.field_8766,
      class_1802.field_8463,
      class_1802.field_8367
   );
   private static final Set<class_1792> RUBBLE = Set.of(
      class_1802.field_29025,
      class_1802.field_20412,
      class_1802.field_28866,
      class_1802.field_20391,
      class_1802.field_27021,
      class_1802.field_8831,
      class_1802.field_8110,
      class_1802.field_20394,
      class_1802.field_20401,
      class_1802.field_20407,
      class_1802.field_27020,
      class_1802.field_8145,
      class_1802.field_8858,
      class_1802.field_20384,
      class_1802.field_28043,
      class_1802.field_28042,
      class_1802.field_28654,
      class_1802.field_8696,
      class_1802.field_8511,
      class_1802.field_8328,
      class_1802.field_8270,
      class_1802.field_29024,
      class_1802.field_8354
   );
   static final double WORN = 0.02;
   static final int THIN = 40;
   int tool = -1;
   boolean drill;
   double toolLeft;
   int rockets;
   int rocketSlot = -1;
   int totems;
   boolean totemReady;
   int totemSlot = -1;
   boolean gliding;
   double elytraLeft = -1.0;
   int elytraUses;
   int spareElytra = -1;
   int spareUses;
   int trident = -1;
   int riptide;
   int food;
   int foodSlot = -1;
   int apples;
   int appleSlot = -1;
   int blockSlot = -1;
   int free;
   int rubble;
   int sword = -1;

   String words() {
      return (this.tool == -1 ? "no pickaxe" : (this.drill ? "drill " : "pickaxe ") + Math.round(this.toolLeft * 100.0) + "%")
         + ", "
         + (this.gliding ? "elytra " + Math.round(this.elytraLeft * 100.0) + "%" : "no elytra on")
         + ", "
         + this.rockets
         + " fireworks, "
         + this.totems
         + " totems, "
         + (this.trident == -1 ? "no trident" : "trident with Riptide " + this.riptide)
         + ", "
         + this.food
         + " food, "
         + this.free
         + " free slots";
   }

   void read(class_746 var1, boolean var2) {
      class_1661 var3 = var1.method_31548();
      this.tool = this.rocketSlot = this.totemSlot = this.spareElytra = this.trident = this.foodSlot = this.appleSlot = this.blockSlot = this.sword = -1;
      this.rockets = this.totems = this.riptide = this.food = this.apples = this.free = this.rubble = this.spareUses = 0;
      boolean var4 = false;
      this.drill = false;
      this.toolLeft = 0.0;
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.03;

      for (int var11 = 0; var11 < 36; var11++) {
         class_1799 var12 = var3.method_5438(var11);
         if (var12.method_7960()) {
            this.free++;
         } else {
            boolean var13 = var11 < 9;
            if (var12.method_31573(class_3489.field_42614)) {
               double var23 = left(var12);
               boolean var16 = drill(var12);
               double var17 = (var23 > 0.02 ? 100 : 1) * (var16 ? (var2 ? 40.0 : 0.5) : 1.0) * speed(var1, var12) * (var13 ? 1.02 : 1.0);
               if (var17 > var5) {
                  var5 = var17;
                  this.tool = var11;
                  this.drill = var16;
                  this.toolLeft = var23;
               }
            } else if (!var12.method_31573(class_3489.field_42611) && !var12.method_31573(class_3489.field_42612)) {
               if (dev.uwuclient.h.u.rocket(var12)) {
                  this.rockets = this.rockets + var12.method_7947();
                  this.rocketSlot = prefer(this.rocketSlot, var11);
               } else if (dev.uwuclient.h.u.totem(var12)) {
                  this.totems = this.totems + var12.method_7947();
                  this.totemSlot = this.totemSlot == -1 ? var11 : this.totemSlot;
               } else if (dev.uwuclient.h.u.elytra(var12)) {
                  if (left(var12) > var9) {
                     var9 = left(var12);
                     this.spareElytra = var11;
                     this.spareUses = uses(var12);
                  }
               } else if (var12.method_31574(class_1802.field_8547)) {
                  int var22 = level(var1, var12, class_1893.field_9104);
                  if (var22 > this.riptide && left(var12) > 0.03) {
                     this.riptide = var22;
                     this.trident = var11;
                  }
               } else if (var12.method_31574(class_1802.field_8463) || var12.method_31574(class_1802.field_8367)) {
                  this.apples = this.apples + var12.method_7947();
                  boolean var21 = var12.method_31574(class_1802.field_8463);
                  this.appleSlot = var21 == var4 ? prefer(this.appleSlot, var11) : (var21 ? var11 : this.appleSlot);
                  var4 |= var21;
               } else if (food(var12)) {
                  this.food = this.food + var12.method_7947();
                  double var14 = ((class_4174)var12.method_58694(class_9334.field_50075)).comp_2491() + (var13 ? 0.5 : 0.0);
                  if (var14 > var7) {
                     var7 = var14;
                     this.foodSlot = var11;
                  }
               }
            } else {
               this.sword = this.sword != -1 && (!var13 || this.sword < 9) ? this.sword : var11;
            }

            if (rubble(var12)) {
               this.rubble++;
               if (var12.method_31574(class_1802.field_29025)
                  || var12.method_31574(class_1802.field_20412)
                  || var12.method_31574(class_1802.field_28866)
                  || var12.method_31574(class_1802.field_20391)
                  || var12.method_31574(class_1802.field_8328)) {
                  this.blockSlot = prefer(this.blockSlot, var11);
               }
            }
         }
      }

      class_1799 var19 = var3.method_5438(40);
      this.totemReady = dev.uwuclient.h.u.totem(var19);
      if (this.totemReady) {
         this.totems = this.totems + var19.method_7947();
      } else if (dev.uwuclient.h.u.rocket(var19)) {
         this.rockets = this.rockets + var19.method_7947();
         this.rocketSlot = 40;
      }

      class_1799 var20 = dev.uwuclient.h.u.chest(var1);
      this.gliding = dev.uwuclient.h.u.elytra(var20);
      this.elytraLeft = this.gliding ? left(var20) : -1.0;
      this.elytraUses = this.gliding ? uses(var20) : 0;
   }

   private static int uses(class_1799 var0) {
      return var0.method_7963() ? var0.method_7936() - var0.method_7919() - 1 : 9999;
   }

   boolean change() {
      return this.spareElytra != -1 && (!this.gliding || this.elytraUses < 40 && this.spareUses >= 40);
   }

   boolean flies() {
      return this.gliding && this.elytraUses >= 40 || this.spareElytra != -1 && this.spareUses >= 40;
   }

   private static int prefer(int var0, int var1) {
      return var0 != -1 && (var0 < 9 || var1 >= 9) ? var0 : var1;
   }

   static boolean food(class_1799 var0) {
      return var0.method_57826(class_9334.field_50075) && var0.method_57826(class_9334.field_53964) && !NOT_FOOD.contains(var0.method_7909());
   }

   static boolean rubble(class_1799 var0) {
      return RUBBLE.contains(var0.method_7909());
   }

   static double left(class_1799 var0) {
      return var0.method_7963() && var0.method_7936() > 0 ? (double)(var0.method_7936() - var0.method_7919()) / var0.method_7936() : 1.0;
   }

   static boolean drill(class_1799 var0) {
      if (!var0.method_31573(class_3489.field_42614)) {
         return false;
      } else {
         String var1 = ds.plain(var0.method_7964().getString());
         if (!var1.contains("drill") && !var1.contains("shard pickaxe")) {
            class_9290 var2 = (class_9290)var0.method_58694(class_9334.field_49632);
            if (var2 != null) {
               for (class_2561 var4 : var2.comp_2400()) {
                  String var5 = ds.plain(var4.getString());
                  if (var5.contains("3x3") || var5.contains("3×3") || var5.contains("3 x 3") || var5.contains("drill")) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   static int level(class_746 var0, class_1799 var1, class_5321<class_1887> var2) {
      class_6880 var3 = (class_6880)var0.method_56673().method_30530(class_7924.field_41265).method_46746(var2).orElse(null);
      return var3 == null ? 0 : class_1890.method_8225(var3, var1);
   }

   private static double speed(class_746 var0, class_1799 var1) {
      double var2 = var1.method_7924(class_2246.field_28888.method_9564());
      int var4 = level(var0, var1, class_1893.field_9131);
      return var2 > 1.0 && var4 > 0 ? var2 + var4 * var4 + 1.0 : var2;
   }

   double digTicks(class_746 var1) {
      if (this.tool == -1) {
         return 120.0;
      } else {
         double var2 = speed(var1, var1.method_31548().method_5438(this.tool));
         class_1293 var4 = var1.method_6112(class_1294.field_5917);
         if (var4 != null) {
            var2 *= 1.0 + 0.2 * (var4.method_5578() + 1);
         }

         return Math.ceil(90.0 / Math.max(0.5, var2)) + 6.0;
      }
   }

   static int find(class_746 var0, Predicate<class_1799> var1) {
      return dev.uwuclient.h.u.find(var0, var1, true);
   }

   int hotbarRoom(class_746 var1) {
      class_1661 var2 = var1.method_31548();

      for (int var3 = 0; var3 < 9; var3++) {
         if (var2.method_5438(var3).method_7960()) {
            return var3;
         }
      }

      for (int var5 = 8; var5 >= 0; var5--) {
         if (rubble(var2.method_5438(var5))) {
            return var5;
         }
      }

      List var6 = List.of(this.tool, this.rocketSlot, this.foodSlot, this.appleSlot, this.trident, this.sword);

      for (int var4 = 8; var4 >= 0; var4--) {
         if (!var6.contains(var4)) {
            return var4;
         }
      }

      return 8;
   }
}
