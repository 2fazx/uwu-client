package dev.uwuclient.packages.duels.o_.u;

import dev.uwuclient.h.o;
import dev.uwuclient.h.u;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.duels.oa.r;
import java.util.Arrays;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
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
import net.minecraft.class_9701;

final class d {
   static final int NONE = -1;
   static final int OFFHAND = 40;
   private final class_746 player;
   private final int[] slots = new int[((d.j[])EnumValues.values(d.j.class)).length];
   private final double[] scores = new double[((d.j[])EnumValues.values(d.j.class)).length];
   private final int[] counts = new int[((d.j[])EnumValues.values(d.j.class)).length];
   int windBurst;

   d(class_746 var1, boolean var2) {
      this.player = var1;
      Arrays.fill(this.slots, -1);
      Arrays.fill(this.scores, Double.NEGATIVE_INFINITY);
      class_1661 var3 = var1.method_31548();

      for (int var4 = 0; var4 < (var2 ? 36 : 9); var4++) {
         this.inspect(var4, var3.method_5438(var4));
      }

      this.inspect(40, var1.method_6079());
      this.windBurst = this.has(d.j.MACE) ? level(var1, class_1893.field_50159, this.stack(d.j.MACE)) : 0;
   }

   int slot(d.j var1) {
      return this.slots[var1.ordinal()];
   }

   boolean has(d.j var1) {
      return this.slot(var1) != -1;
   }

   int count(d.j var1) {
      return this.counts[var1.ordinal()];
   }

   class_1799 stack(d.j var1) {
      int var2 = this.slot(var1);
      return var2 == -1 ? class_1799.field_8037 : this.player.method_31548().method_5438(var2);
   }

   boolean ready(d.j var1) {
      int var2 = this.slot(var1);
      return var2 != -1 && (var2 < 9 || var2 == 40);
   }

   boolean inHotbar(d.j var1) {
      int var2 = this.slot(var1);
      return var2 >= 0 && var2 < 9;
   }

   boolean armed() {
      return this.has(d.j.MACE);
   }

   boolean usable(d.j var1) {
      class_1799 var2 = this.stack(var1);
      return !var2.method_7960() && !this.player.method_7357().method_7904(var2);
   }

   int swapSlot() {
      for (d.j var4 : new d.j[]{d.j.WIND, d.j.PEARL, d.j.FOOD, d.j.GAPPLE}) {
         if (this.inHotbar(var4)) {
            return this.slot(var4);
         }
      }

      return -1;
   }

   int bestMace(class_1309 var1, double var2) {
      class_1661 var4 = this.player.method_31548();
      int var5 = -1;
      double var6 = Double.NEGATIVE_INFINITY;

      for (int var8 = 0; var8 < 9; var8++) {
         class_1799 var9 = var4.method_5438(var8);
         if (u.mace(var9) && !worn(var9)) {
            double var10 = (6.0 + o.smashBonus(this.player, var9, Math.max(1.6, var2))) * 1.5;
            double var12 = o.taken(this.player, var9, var1, var10) + (var8 == var4.method_67532() ? 0.01 : 0.0);
            if (var12 > var6) {
               var6 = var12;
               var5 = var8;
            }
         }
      }

      return var5;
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

   private static boolean worn(class_1799 var0) {
      return var0.method_7963() && var0.method_7919() >= var0.method_7936() - 1;
   }

   private void offer(d.j var1, int var2, double var3, int var5) {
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
      if (!var2.method_7960() && !worn(var2)) {
         boolean var3 = var1 != 40;
         if (var2.method_31574(class_1802.field_49814) && var3) {
            this.offer(
               d.j.MACE,
               var1,
               level(this.player, class_1893.field_50157, var2) * 3.0
                  + level(this.player, class_1893.field_50158, var2) * 2.0
                  + level(this.player, class_1893.field_50159, var2),
               1
            );
         }

         if (r.breaksShields(var2) && var3) {
            this.offer(d.j.AXE, var1, attackDamage(var2), 1);
         }

         if (var2.method_31573(class_3489.field_42611) && var3) {
            this.offer(d.j.SWORD, var1, attackDamage(var2), 1);
         }

         if (var2.method_31574(class_1802.field_49098)) {
            this.offer(d.j.WIND, var1, var2.method_7947() * 0.001, var2.method_7947());
         }

         if (var2.method_31574(class_1802.field_8634)) {
            this.offer(d.j.PEARL, var1, var2.method_7947() * 0.001, var2.method_7947());
         }

         if (var2.method_31574(class_1802.field_8463) || var2.method_31574(class_1802.field_8367)) {
            this.offer(d.j.GAPPLE, var1, var2.method_31574(class_1802.field_8367) ? 2.0 : 1.0, var2.method_7947());
         } else if (var2.method_57826(class_9334.field_50075)
            && !var2.method_31574(class_1802.field_8511)
            && !var2.method_31574(class_1802.field_8680)
            && !var2.method_31574(class_1802.field_8323)
            && !var2.method_31574(class_1802.field_8635)
            && !var2.method_31574(class_1802.field_8233)
            && !var2.method_31574(class_1802.field_8766)) {
            this.offer(d.j.FOOD, var1, ((class_4174)var2.method_58694(class_9334.field_50075)).comp_2491(), var2.method_7947());
         }

         if (var2.method_57826(class_9334.field_54274)) {
            this.offer(d.j.TOTEM, var1, var1 == 40 ? 5.0 : 0.0, var2.method_7947());
         }

         if (var2.method_57826(class_9334.field_56396) && !var2.method_31573(class_3489.field_42611)) {
            this.offer(d.j.SHIELD, var1, var1 == 40 ? 5.0 : 0.0, 1);
         }

         if (var2.method_31574(class_1802.field_8705)) {
            this.offer(d.j.WATER, var1, 1.0, 1);
         }

         if (u.elytra(var2) && var3) {
            this.offer(d.j.ELYTRA, var1, var2.method_7936() - var2.method_7919(), 1);
         }

         if (u.chestplate(var2) && var3 && !class_1890.method_60142(var2, class_9701.field_51656)) {
            this.offer(d.j.CHEST, var1, armour(var2), 1);
         }

         if (var2.method_31574(class_1802.field_8436)) {
            class_1844 var4 = (class_1844)var2.method_58694(class_9334.field_49651);
            if (var4 != null) {
               for (class_1293 var6 : var4.method_57397()) {
                  if (var6.method_5579().equals(class_1294.field_5910)) {
                     this.offer(d.j.STRENGTH, var1, var6.method_5578(), var2.method_7947());
                  } else if (var6.method_5579().equals(class_1294.field_5904)) {
                     this.offer(d.j.SPEED, var1, var6.method_5578(), var2.method_7947());
                  }
               }
            }
         }
      }
   }

   private static double armour(class_1799 var0) {
      double[] var1 = new double[]{0.0};
      var0.method_57354(class_1304.field_6174, (var1x, var2) -> {
         if (var1x.comp_349() == class_5134.field_23724.comp_349() || var1x.comp_349() == class_5134.field_23725.comp_349()) {
            var1[0] += var2.comp_2449();
         }
      });
      return var1[0];
   }

static enum j {
      MACE,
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
      SPEED,
      ELYTRA,
      CHEST;

}
}
