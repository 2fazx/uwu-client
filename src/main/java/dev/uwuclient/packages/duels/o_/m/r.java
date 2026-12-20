package dev.uwuclient.packages.duels.o_.m;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_9285;
import net.minecraft.class_9334;

final class r {
   private static final int ROLES = ((r.i[])EnumValues.values(r.i.class)).length;
   private final class_746 player;
   private final int[] hotbar = new int[ROLES];
   private final int[] stored = new int[ROLES];
   private final int[] count = new int[ROLES];
   private final double[] best = new double[ROLES];
   private int hotbarGlowstone;

   r(class_746 var1) {
      this.player = var1;
      Arrays.fill(this.hotbar, -1);
      Arrays.fill(this.stored, -1);
      Arrays.fill(this.best, Double.NEGATIVE_INFINITY);
      int var2 = var1.method_31548().method_67532();

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = var1.method_31548().method_5438(var3);
         r.i var5 = role(var4);
         if (var5 != r.i.NONE) {
            this.count[var5.ordinal()] += var4.method_7947();
            if (var3 < 9) {
               if (var5 == r.i.GLOWSTONE) {
                  this.hotbarGlowstone = this.hotbarGlowstone + var4.method_7947();
               }

               double var6 = var5 == r.i.WEAPON ? weaponValue(var4) : var4.method_7947() * 0.001;
               if (var3 == var2) {
                  var6 += 0.5;
               }

               if (var6 > this.best[var5.ordinal()]) {
                  this.best[var5.ordinal()] = var6;
                  this.hotbar[var5.ordinal()] = var3;
               }
            } else if (this.stored[var5.ordinal()] < 0) {
               this.stored[var5.ordinal()] = var3;
            }
         }
      }

      r.i var8 = role(var1.method_6079());
      if (var8 != r.i.NONE) {
         this.count[var8.ordinal()] += var1.method_6079().method_7947();
      }

      int var9 = this.hotbar[r.i.TOTEM.ordinal()];
      if (var9 < 0) {
         var9 = this.hotbar[r.i.WEAPON.ordinal()];
      }

      for (int var10 = 0; var10 < 9 && var9 < 0; var10++) {
         if (!var1.method_31548().method_5438(var10).method_31574(class_1802.field_8801)) {
            var9 = var10;
         }
      }

      this.hotbar[r.i.DETONATOR.ordinal()] = var9;
   }

   static r.i role(class_1799 var0) {
      if (var0.method_7960()) {
         return r.i.NONE;
      } else if (var0.method_31574(class_1802.field_8301)) {
         return r.i.CRYSTAL;
      } else if (var0.method_31574(class_1802.field_8281)) {
         return r.i.OBSIDIAN;
      } else if (var0.method_31574(class_1802.field_23141)) {
         return r.i.ANCHOR;
      } else if (var0.method_31574(class_1802.field_8801)) {
         return r.i.GLOWSTONE;
      } else if (var0.method_57826(class_9334.field_54274)) {
         return r.i.TOTEM;
      } else if (var0.method_31574(class_1802.field_8463) || var0.method_31574(class_1802.field_8367)) {
         return r.i.GAPPLE;
      } else if (var0.method_31574(class_1802.field_8634)) {
         return r.i.PEARL;
      } else if (var0.method_31574(class_1802.field_8287)) {
         return r.i.XP;
      } else if (var0.method_31574(class_1802.field_8255)) {
         return r.i.SHIELD;
      } else {
         return dev.uwuclient.packages.duels.oa.p.weapon(var0) && !var0.method_31574(class_1802.field_8547) ? r.i.WEAPON : r.i.NONE;
      }
   }

   private static double weaponValue(class_1799 var0) {
      double var1 = ((class_9285)var0.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23721, 1.0, class_1304.field_6173);
      return (Double.isFinite(var1) ? var1 : 0.0) + (var0.method_31573(class_3489.field_42611) ? 100.0 : 0.0);
   }

   int hotbar(r.i var1) {
      return this.hotbar[var1.ordinal()];
   }

   int stored(r.i var1) {
      return this.stored[var1.ordinal()];
   }

   boolean has(r.i var1) {
      return this.hotbar[var1.ordinal()] >= 0;
   }

   int count(r.i var1) {
      return this.count[var1.ordinal()];
   }

   boolean fightKit() {
      return this.count(r.i.CRYSTAL) > 0 || this.count(r.i.ANCHOR) > 0 && this.count(r.i.GLOWSTONE) > 0;
   }

   r.i shieldMaterial(boolean var1) {
      return shieldMaterial(this.hotbarGlowstone, this.has(r.i.OBSIDIAN), var1);
   }

   static r.i shieldMaterial(int var0, boolean var1, boolean var2) {
      int var3 = var0 - (var2 ? 1 : 0);
      if (var3 > 4) {
         return r.i.GLOWSTONE;
      } else if (var1) {
         return r.i.OBSIDIAN;
      } else {
         return var3 > 0 ? r.i.GLOWSTONE : r.i.NONE;
      }
   }

   int spareSlot(int var1) {
      if (var1 >= 0 && var1 < 9 && this.player.method_31548().method_5438(var1).method_7960()) {
         return var1;
      } else {
         for (int var2 = 8; var2 >= 0; var2--) {
            if (this.player.method_31548().method_5438(var2).method_7960()) {
               return var2;
            }
         }

         for (int var3 = 8; var3 >= 0; var3--) {
            if (role(this.player.method_31548().method_5438(var3)) == r.i.NONE) {
               return var3;
            }
         }

         return -1;
      }
   }

   float armourWear() {
      float var1 = 0.0F;

      for (class_1304 var5 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         class_1799 var6 = this.player.method_6118(var5);
         if (!var6.method_7960() && var6.method_7963() && var6.method_7936() > 0) {
            var1 = Math.max(var1, (float)var6.method_7919() / var6.method_7936());
         }
      }

      return var1;
   }

   boolean wearsArmour() {
      for (class_1304 var4 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         if (!this.player.method_6118(var4).method_7960()) {
            return true;
         }
      }

      return false;
   }

static enum i {
      NONE,
      CRYSTAL,
      OBSIDIAN,
      ANCHOR,
      GLOWSTONE,
      TOTEM,
      WEAPON,
      GAPPLE,
      PEARL,
      XP,
      SHIELD,
      DETONATOR;

}
}
