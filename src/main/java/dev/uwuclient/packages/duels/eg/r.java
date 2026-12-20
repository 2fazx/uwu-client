package dev.uwuclient.packages.duels.eg;

import java.util.EnumMap;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1747;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_4174;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_9285;
import net.minecraft.class_9334;

final class r {
   private final EnumMap<r.m, Integer> slots = new EnumMap<>(r.m.class);
   private final EnumMap<r.m, Double> scores = new EnumMap<>(r.m.class);
   private final class_746 player;
   private final boolean manageInventory;
   private int headCount;

   r(class_746 var1, boolean var2) {
      this.player = var1;
      this.manageInventory = var2;

      for (int var3 = 0; var3 < (var2 ? 36 : 9); var3++) {
         this.inspect(var3, var1.method_31548().method_5438(var3));
      }

      this.inspect(40, var1.method_6079());
   }

   int slot(r.m var1) {
      return this.slots.getOrDefault(var1, -1);
   }

   boolean has(r.m var1) {
      return this.slot(var1) >= 0;
   }

   int heads() {
      return this.headCount;
   }

   class_1799 stack(r.m var1) {
      int var2 = this.slot(var1);
      return var2 < 0 ? class_1799.field_8037 : this.player.method_31548().method_5438(var2);
   }

   private void offer(r.m var1, int var2, double var3) {
      var3 += var2 >= 9 && var2 != 40 ? 0.0 : 1000.0;
      if (var2 == this.player.method_31548().method_67532()) {
         var3 += 0.01;
      }

      if (var3 > this.scores.getOrDefault(var1, Double.NEGATIVE_INFINITY)) {
         this.scores.put(var1, var3);
         this.slots.put(var1, var2);
      }
   }

   private void inspect(int var1, class_1799 var2) {
      if (!var2.method_7960() && (!var2.method_7963() || var2.method_7919() < var2.method_7936() - 1)) {
         double var3 = ((class_9285)var2.method_58695(class_9334.field_49636, class_9285.field_49326))
            .method_57481(class_5134.field_23721, 1.0, class_1304.field_6173);
         if (var2.method_31573(class_3489.field_42611) && var1 != 40) {
            this.offer(r.m.SWORD, var1, var3);
            this.offer(r.m.CUTTER, var1, 10.0);
         }

         if (var2.method_31573(class_3489.field_42612) && var1 != 40) {
            this.offer(r.m.AXE, var1, var3);
         }

         if (var2.method_31573(class_3489.field_42614) && var1 != 40) {
            class_2680 var5 = class_2246.field_10540.method_9564();
            this.offer(r.m.PICKAXE, var1, (var2.method_7951(var5) ? 2000 : 0) + var2.method_7924(var5));
         }

         if (var2.method_31574(class_1802.field_8868) && var1 != 40) {
            this.offer(r.m.CUTTER, var1, 20.0);
         }

         if (var1 != 40 && (var2.method_31574(class_1802.field_8102) || var2.method_31574(class_1802.field_8399))) {
            List var9 = ((class_9278)var2.method_58695(class_9334.field_49649, class_9278.field_49298)).method_57437();
            if (class_1764.method_7781(var2)) {
               if (var9.size() == 1 && ((class_1799)var9.getFirst()).method_31573(class_3489.field_18317)) {
                  this.offer(r.m.BOW, var1, 5.0);
               }
            } else if (this.player.method_18808(var2).method_31573(class_3489.field_18317)) {
               this.offer(r.m.BOW, var1, var2.method_31574(class_1802.field_8102) ? 3.0 : 1.0);
            }
         }

         if (var2.method_31574(class_1802.field_8786)) {
            this.offer(r.m.WEB, var1, var2.method_7947() * 0.01);
         }

         if (var2.method_31574(class_1802.field_8705)) {
            this.offer(r.m.WATER, var1, 1.0);
         }

         if (var2.method_31574(class_1802.field_8550)) {
            this.offer(r.m.EMPTY_BUCKET, var1, 1.0);
         }

         if (var2.method_31574(class_1802.field_8187)) {
            this.offer(r.m.LAVA, var1, 1.0);
         }

         if (var2.method_31574(class_1802.field_8463) || var2.method_31574(class_1802.field_8367)) {
            this.offer(r.m.HEAL, var1, var2.method_31574(class_1802.field_8463) ? 2.0 : 1.0);
         }

         boolean var10 = (var2.method_57826(class_9334.field_49631) || var2.method_57826(class_9334.field_50239))
            && x.goldenHead(var2.method_7964().getString());
         if (var10) {
            this.offer(r.m.HEAD, var1, 1.0);
            this.headCount = this.headCount + var2.method_7947();
         }

         class_4174 var6 = (class_4174)var2.method_58694(class_9334.field_50075);
         if (var6 != null
            && !var10
            && !var2.method_31574(class_1802.field_8463)
            && !var2.method_31574(class_1802.field_8367)
            && !var2.method_31574(class_1802.field_8511)
            && !var2.method_31574(class_1802.field_8680)
            && !var2.method_31574(class_1802.field_8323)
            && !var2.method_31574(class_1802.field_8635)
            && !var2.method_31574(class_1802.field_8233)
            && !var2.method_31574(class_1802.field_8766)
            && !var2.method_31574(class_1802.field_8726)) {
            this.offer(r.m.FOOD, var1, var6.comp_2491());
         }

         if (var2.method_31574(class_1802.field_8255)) {
            this.offer(r.m.SHIELD, var1, 1.0);
         }

         if (var2.method_57826(class_9334.field_54274)) {
            this.offer(r.m.TOTEM, var1, 1.0);
         }

         if (var2.method_7909() instanceof class_1747 var7
            && (
               var7.method_7711() == class_2246.field_10445
                  || var7.method_7711() == class_2246.field_10340
                  || var7.method_7711() == class_2246.field_10566
                  || var2.method_31573(class_3489.field_15537)
            )) {
            this.offer(r.m.BLOCK, var1, var2.method_7947());
         }
      }
   }

   void chooseDigTool(class_2680 var1) {
      int var2 = this.player.method_31548().method_67532();
      double var3 = -1.0;

      for (int var5 = 0; var5 < (this.manageInventory ? 36 : 9); var5++) {
         class_1799 var6 = this.player.method_31548().method_5438(var5);
         if (!var6.method_7963() || var6.method_7919() < var6.method_7936() - 1) {
            double var7 = var6.method_7924(var1);
            if (var5 < 9) {
               var7 *= 1.1;
            }

            if (var7 > var3) {
               var3 = var7;
               var2 = var5;
            }
         }
      }

      this.slots.put(r.m.DIG, var2);
   }

   int stagingSlot() {
      for (int var1 = 8; var1 >= 0; var1--) {
         if (this.player.method_31548().method_5438(var1).method_7960()) {
            return var1;
         }
      }

      for (int var2 = 8; var2 >= 0; var2--) {
         if (var2 != this.slot(r.m.SWORD)
            && var2 != this.slot(r.m.AXE)
            && var2 != this.slot(r.m.WATER)
            && var2 != this.slot(r.m.HEAL)
            && var2 != this.slot(r.m.HEAD)) {
            return var2;
         }
      }

      return 8;
   }

static enum m {
      SWORD,
      AXE,
      CUTTER,
      DIG,
      PICKAXE,
      WEB,
      WATER,
      EMPTY_BUCKET,
      LAVA,
      HEAL,
      HEAD,
      FOOD,
      BLOCK,
      SHIELD,
      TOTEM,
      BOW;

}
}
