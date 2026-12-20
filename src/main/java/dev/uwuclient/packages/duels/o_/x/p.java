package dev.uwuclient.packages.duels.o_.x;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_3489;
import net.minecraft.class_4081;
import net.minecraft.class_4174;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;

final class p {
   static final p.h[] KINDS = (p.h[])((p.h[])EnumValues.values(p.h.class));
   static final int ROWS_END = 36;
   static final int OFFHAND = 40;
   private final p.h[] kinds = new p.h[36];
   private final int[] counts = new int[36];
   private int offhandCount;
   private final int[] hotbar = new int[KINDS.length];
   private final int[] rows = new int[KINDS.length];
   private p.h offhand = p.h.EMPTY;
   private float healPower = 8.0F;

   static p read(class_746 var0) {
      p var1 = new p();
      class_1661 var2 = var0.method_31548();
      float var3 = 0.0F;

      for (int var4 = 0; var4 < 36; var4++) {
         class_1799 var5 = var2.method_5438(var4);
         p.h var6 = kind(var5);
         var1.kinds[var4] = var6;
         var1.counts[var4] = var5.method_7947();
         if (var4 < 9) {
            var1.hotbar[var6.ordinal()] += var6 == p.h.EMPTY ? 1 : var5.method_7947();
         } else {
            var1.rows[var6.ordinal()] += var6 == p.h.EMPTY ? 1 : var5.method_7947();
         }

         if (var6 == p.h.HEAL) {
            var3 = Math.max(var3, healPower(var5));
         }
      }

      var1.offhand = kind(var0.method_6079());
      var1.offhandCount = var0.method_6079().method_7947();
      if (var3 > 0.0F) {
         var1.healPower = var3;
      }

      return var1;
   }

   static p none() {
      p var0 = new p();
      Arrays.fill(var0.kinds, p.h.EMPTY);
      return var0;
   }

   p.h at(int var1) {
      return var1 == 40 ? this.offhand : (var1 >= 0 && var1 < 36 ? this.kinds[var1] : p.h.EMPTY);
   }

   int count(int var1) {
      return var1 == 40 ? this.offhandCount : (var1 >= 0 && var1 < 36 ? this.counts[var1] : 0);
   }

   int useSlot(p.h var1, int var2) {
      return this.offhand == var1 ? 40 : this.hotbarSlot(var1, var2);
   }

   p.h offhand() {
      return this.offhand;
   }

   int hotbar(p.h var1) {
      return this.hotbar[var1.ordinal()];
   }

   int rows(p.h var1) {
      return this.rows[var1.ordinal()];
   }

   int all(p.h var1) {
      return this.hotbar(var1) + this.rows(var1);
   }

   float healPower() {
      return this.healPower;
   }

   int hotbarSlot(p.h var1, int var2) {
      if (var2 >= 0 && var2 < 9 && this.kinds[var2] == var1) {
         return var2;
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            if (this.kinds[var3] == var1) {
               return var3;
            }
         }

         return -1;
      }
   }

   int rowSlot(p.h var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (this.kinds[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   int freeHotbarSlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.kinds[var1] == p.h.EMPTY) {
            return var1;
         }
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (this.kinds[var2] == p.h.JUNK) {
            return var2;
         }
      }

      return -1;
   }

   static p.h kind(class_1799 var0) {
      if (var0.method_7960()) {
         return p.h.EMPTY;
      } else if (var0.method_31573(class_3489.field_42611)) {
         return p.h.SWORD;
      } else if (var0.method_31573(class_3489.field_42612)) {
         return p.h.AXE;
      } else if (var0.method_31574(class_1802.field_8288)) {
         return p.h.TOTEM;
      } else if (var0.method_31574(class_1802.field_8463) || var0.method_31574(class_1802.field_8367)) {
         return p.h.GAPPLE;
      } else if (!var0.method_31574(class_1802.field_8469) && !var0.method_31574(class_1802.field_8428)) {
         boolean var1 = var0.method_31574(class_1802.field_8436) || var0.method_31574(class_1802.field_8150);
         if (!var1 && !var0.method_31574(class_1802.field_8574)) {
            class_4174 var2 = (class_4174)var0.method_58694(class_9334.field_50075);
            return var2 != null
                  && var2.comp_2491() > 0
                  && !var0.method_31574(class_1802.field_8511)
                  && !var0.method_31574(class_1802.field_8680)
                  && !var0.method_31574(class_1802.field_8323)
                  && !var0.method_31574(class_1802.field_8635)
                  && !var0.method_31574(class_1802.field_8233)
                  && !var0.method_31574(class_1802.field_8766)
               ? p.h.FOOD
               : p.h.OTHER;
         } else {
            return potion(var0, var1);
         }
      } else {
         return p.h.JUNK;
      }
   }

   private static p.h potion(class_1799 var0, boolean var1) {
      class_1844 var2 = (class_1844)var0.method_58694(class_9334.field_49651);
      if (var2 == null) {
         return p.h.OTHER;
      } else {
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = false;
         boolean var6 = false;
         boolean var7 = false;
         boolean var8 = false;
         boolean var9 = false;

         for (class_1293 var11 : var2.method_57397()) {
            var9 = true;
            if (((class_1291)var11.method_5579().comp_349()).method_18792() == class_4081.field_18272) {
               var8 = true;
            } else if (var11.method_55654(class_1294.field_5915)) {
               var3 = true;
            } else if (var11.method_55654(class_1294.field_5904)) {
               var4 = true;
            } else if (var11.method_55654(class_1294.field_5910)) {
               var5 = true;
            } else if (var11.method_55654(class_1294.field_5918)) {
               var6 = true;
            } else if (var11.method_55654(class_1294.field_5924)) {
               var7 = true;
            }
         }

         if (!var9) {
            return p.h.OTHER;
         } else if (var8) {
            return var1 ? p.h.HARM : p.h.OTHER;
         } else if (var3) {
            return var1 ? p.h.HEAL : p.h.DRINK_HEAL;
         } else if (var4) {
            return var1 ? p.h.SPLASH_SPEED : p.h.DRINK_SPEED;
         } else if (var5) {
            return var1 ? p.h.SPLASH_STRENGTH : p.h.DRINK_STRENGTH;
         } else if (var6) {
            return var1 ? p.h.SPLASH_FIRE : p.h.DRINK_FIRE;
         } else if (var7) {
            return var1 ? p.h.SPLASH_REGEN : p.h.DRINK_REGEN;
         } else {
            return p.h.OTHER;
         }
      }
   }

   private static float healPower(class_1799 var0) {
      class_1844 var1 = (class_1844)var0.method_58694(class_9334.field_49651);
      if (var1 == null) {
         return 0.0F;
      } else {
         float var2 = 0.0F;

         for (class_1293 var4 : var1.method_57397()) {
            if (var4.method_55654(class_1294.field_5915)) {
               var2 += 4 << Math.min(4, var4.method_5578());
            }
         }

         return var2;
      }
   }

static enum h {
      HEAL,
      SPLASH_SPEED,
      SPLASH_STRENGTH,
      SPLASH_FIRE,
      SPLASH_REGEN,
      DRINK_SPEED,
      DRINK_STRENGTH,
      DRINK_FIRE,
      DRINK_REGEN,
      DRINK_HEAL,
      HARM,
      GAPPLE,
      FOOD,
      TOTEM,
      SWORD,
      AXE,
      JUNK,
      OTHER,
      EMPTY;

      boolean splash() {
         return this == HEAL || this == SPLASH_SPEED || this == SPLASH_STRENGTH || this == SPLASH_FIRE || this == SPLASH_REGEN;
      }

      boolean drink() {
         return this == DRINK_SPEED || this == DRINK_STRENGTH || this == DRINK_FIRE || this == DRINK_REGEN || this == DRINK_HEAL;
      }

      class_6880<class_1291> effect() {
         return switch (this) {
            case SPLASH_SPEED, DRINK_SPEED -> class_1294.field_5904;
            case SPLASH_STRENGTH, DRINK_STRENGTH -> class_1294.field_5910;
            case SPLASH_FIRE, DRINK_FIRE -> class_1294.field_5918;
            case SPLASH_REGEN, DRINK_REGEN -> class_1294.field_5924;
            default -> null;
         };
      }

}
}
