package dev.uwuclient.packages.duels.o_.h;

import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.duels.oa.r;
import java.util.Arrays;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_3489;
import net.minecraft.class_4174;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_9285;
import net.minecraft.class_9334;

final class g {
   static final int NONE = -1;
   static final int OFFHAND = 40;
   private final class_746 player;
   private final int[] slots = new int[((g.a[])EnumValues.values(g.a.class)).length];
   private final double[] scores = new double[((g.a[])EnumValues.values(g.a.class)).length];
   private final int[] counts = new int[((g.a[])EnumValues.values(g.a.class)).length];
   int lunge;
   int windBurst;

   g(class_746 var1, boolean var2) {
      this.player = var1;
      Arrays.fill(this.slots, -1);
      Arrays.fill(this.scores, Double.NEGATIVE_INFINITY);
      class_1661 var3 = var1.method_31548();

      for (int var4 = 0; var4 < (var2 ? 36 : 9); var4++) {
         this.inspect(var4, var3.method_5438(var4));
      }

      this.inspect(40, var1.method_6079());
      this.lunge = this.has(g.a.SPEAR) ? level(var1, class_1893.field_63420, this.stack(g.a.SPEAR)) : 0;
      this.windBurst = this.has(g.a.MACE) ? level(var1, class_1893.field_50159, this.stack(g.a.MACE)) : 0;
   }

   int slot(g.a var1) {
      return this.slots[var1.ordinal()];
   }

   boolean has(g.a var1) {
      return this.slot(var1) != -1;
   }

   int count(g.a var1) {
      return this.counts[var1.ordinal()];
   }

   class_1799 stack(g.a var1) {
      int var2 = this.slot(var1);
      return var2 == -1 ? class_1799.field_8037 : this.player.method_31548().method_5438(var2);
   }

   boolean ready(g.a var1) {
      int var2 = this.slot(var1);
      return var2 != -1 && (var2 < 9 || var2 == 40);
   }

   boolean inHotbar(g.a var1) {
      int var2 = this.slot(var1);
      return var2 >= 0 && var2 < 9;
   }

   boolean armed() {
      return this.has(g.a.MACE) || this.has(g.a.SPEAR);
   }

   boolean usable(g.a var1) {
      class_1799 var2 = this.stack(var1);
      return !var2.method_7960() && !this.player.method_7357().method_7904(var2);
   }

   int swapSlot() {
      class_1661 var1 = this.player.method_31548();
      if (attackDelay(this.player.method_6047()) <= 5.0) {
         return var1.method_67532();
      } else {
         for (g.a var5 : new g.a[]{g.a.WIND, g.a.PEARL, g.a.FOOD, g.a.GAPPLE, g.a.SHIELD}) {
            if (this.inHotbar(var5)) {
               return this.slot(var5);
            }
         }

         for (int var6 = 0; var6 < 9; var6++) {
            if (attackDelay(var1.method_5438(var6)) <= 5.0) {
               return var6;
            }
         }

         return -1;
      }
   }

   int quickWeapon() {
      class_1661 var1 = this.player.method_31548();
      int var2 = -1;
      double var3 = Double.MAX_VALUE;

      for (int var5 = 0; var5 < 9; var5++) {
         class_1799 var6 = var1.method_5438(var5);
         if (var6.method_31573(class_3489.field_42611) || var6.method_31573(class_3489.field_42612) || var6.method_31573(class_3489.field_63257)) {
            double var7 = attackDelay(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var5;
            }
         }
      }

      return var2;
   }

   static double attackDelay(class_1799 var0) {
      double var1 = ((class_9285)var0.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23723, 4.0, class_1304.field_6173);
      return 20.0 / Math.max(0.1, var1);
   }

   static double attackDamage(class_1799 var0) {
      return ((class_9285)var0.method_58695(class_9334.field_49636, class_9285.field_49326)).method_57481(class_5134.field_23721, 1.0, class_1304.field_6173);
   }

   static int level(class_746 var0, class_5321<class_1887> var1, class_1799 var2) {
      if (var2.method_7960()) {
         return 0;
      } else {
         class_6880 var3 = (class_6880)var0.method_73183().method_30349().method_30530(class_7924.field_41265).method_46746(var1).orElse(null);
         return var3 == null ? 0 : class_1890.method_8225(var3, var2);
      }
   }

   private void offer(g.a var1, int var2, double var3, int var5) {
      this.counts[var1.ordinal()] += var5;
      var3 += var2 >= 9 && var2 != 40 ? 0.0 : 1000.0;
      if (var2 == this.player.method_31548().method_67532()) {
         var3 += 0.01;
      }

      if (var3 > this.scores[var1.ordinal()]) {
         this.scores[var1.ordinal()] = var3;
         this.slots[var1.ordinal()] = var2;
      }
   }

   private void inspect(int var1, class_1799 var2) {
      if (!var2.method_7960() && (!var2.method_7963() || var2.method_7919() < var2.method_7936() - 1)) {
         boolean var3 = var1 != 40;
         if (var2.method_31574(class_1802.field_49814) && var3) {
            this.offer(
               g.a.MACE,
               var1,
               level(this.player, class_1893.field_50157, var2) * 3.0
                  + level(this.player, class_1893.field_50158, var2) * 2.0
                  + level(this.player, class_1893.field_50159, var2),
               1
            );
         }

         if (var2.method_31573(class_3489.field_63257) && var3) {
            this.offer(g.a.SPEAR, var1, level(this.player, class_1893.field_63420, var2) * 10.0 + attackDamage(var2), 1);
         }

         if (r.breaksShields(var2) && var3) {
            this.offer(g.a.AXE, var1, attackDamage(var2), 1);
         }

         if (var2.method_31573(class_3489.field_42611) && var3) {
            this.offer(g.a.SWORD, var1, attackDamage(var2), 1);
         }

         if (var2.method_31574(class_1802.field_49098)) {
            this.offer(g.a.WIND, var1, var2.method_7947() * 0.001, var2.method_7947());
         }

         if (var2.method_31574(class_1802.field_8634)) {
            this.offer(g.a.PEARL, var1, var2.method_7947() * 0.001, var2.method_7947());
         }

         if (var2.method_31574(class_1802.field_8463) || var2.method_31574(class_1802.field_8367)) {
            this.offer(g.a.GAPPLE, var1, var2.method_31574(class_1802.field_8367) ? 2.0 : 1.0, var2.method_7947());
         } else if (var2.method_57826(class_9334.field_50075)
            && !var2.method_31574(class_1802.field_8511)
            && !var2.method_31574(class_1802.field_8680)
            && !var2.method_31574(class_1802.field_8323)
            && !var2.method_31574(class_1802.field_8635)
            && !var2.method_31574(class_1802.field_8233)
            && !var2.method_31574(class_1802.field_8766)) {
            this.offer(g.a.FOOD, var1, ((class_4174)var2.method_58694(class_9334.field_50075)).comp_2491(), var2.method_7947());
         }

         if (var2.method_57826(class_9334.field_54274)) {
            this.offer(g.a.TOTEM, var1, var1 == 40 ? 5.0 : 0.0, var2.method_7947());
         }

         if (var2.method_57826(class_9334.field_56396) && !var2.method_31573(class_3489.field_42611)) {
            this.offer(g.a.SHIELD, var1, var1 == 40 ? 5.0 : 0.0, 1);
         }

         if (var2.method_31574(class_1802.field_8705)) {
            this.offer(g.a.WATER, var1, 1.0, 1);
         }

         if (var2.method_31574(class_1802.field_8436)) {
            class_1844 var4 = (class_1844)var2.method_58694(class_9334.field_49651);
            if (var4 != null) {
               for (class_1293 var6 : var4.method_57397()) {
                  if (var6.method_5579().equals(class_1294.field_5910)) {
                     this.offer(g.a.STRENGTH, var1, var6.method_5578(), var2.method_7947());
                  } else if (var6.method_5579().equals(class_1294.field_5904)) {
                     this.offer(g.a.SPEED, var1, var6.method_5578(), var2.method_7947());
                  }
               }
            }
         }
      }
   }

static enum a {
      MACE,
      SPEAR,
      AXE,
      SWORD,
      WIND,
      PEARL,
      GAPPLE,
      TOTEM,
      SHIELD,
      WATER,
      FOOD,
      STRENGTH,
      SPEED;

}
}
