package dev.uwuclient.packages.client.o.v;

import dev.uwuclient.o.v.o;
import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import java.util.function.Predicate;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_1893;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class u {
   private static final o[] MODES = (o[])((o[])EnumValues.values(o.class));
   private static final class_1304[] ARMOR = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
   private static final float HALF_LIFE = 45.0F;
   private static final float THRESHOLD = 4.0F;
   private static final float SWITCH_DELAY = 1.2F;
   private static final float EVENT_CAP = 24.0F;
   private static final float[] EVENTS = new float[MODES.length];
   private static final float[] GEAR = new float[MODES.length];
   private static final float[] SCORE = new float[MODES.length];
   private static final u.f MINE = new u.f();
   private static final u.f THEIRS = new u.f();
   private static o mode = o.GENERAL;
   private static o challenger;
   private static float challengerSince;

   private u() {
   }

   public static o mode() {
      return mode;
   }

   public static float score(o var0) {
      return SCORE[var0.ordinal()];
   }

   static void reset() {
      Arrays.fill(EVENTS, 0.0F);
      Arrays.fill(SCORE, 0.0F);
      mode = o.GENERAL;
      challenger = null;
   }

   private static void event(o var0, float var1) {
      int var2 = var0.ordinal();
      EVENTS[var2] = Math.min(24.0F, EVENTS[var2] + var1);
   }

   static void totemPop() {
      event(o.CRYSTAL, 2.0F);
      event(o.SMP, 1.5F);
      event(o.NETHOP, 1.5F);
      event(o.MACE, 1.5F);
   }

   static void explosion() {
      event(o.CRYSTAL, 5.0F);
   }

   static void crystalPlaced() {
      event(o.CRYSTAL, 3.0F);
   }

   static void maceSmash() {
      event(o.MACE, 6.0F);
   }

   static void windCharge() {
      event(o.MACE, 2.0F);
   }

   static void spearHit() {
      event(o.SPEAR, 6.0F);
   }

   static void arrowHit() {
      event(o.UHC, 2.0F);
      event(o.AXE, 0.5F);
   }

   static void potion(boolean var0) {
      if (var0) {
         event(o.POT, 2.5F);
         event(o.NETHOP, 2.5F);
      } else {
         event(o.SMP, 1.0F);
         event(o.NETHOP, 0.5F);
         event(o.POT, 0.5F);
         event(o.MACE, 0.5F);
      }
   }

   static void xpBottle() {
      event(o.NETHOP, 2.0F);
      event(o.SMP, 2.0F);
      event(o.CRYSTAL, 1.0F);
   }

   static void pearl() {
      event(o.SMP, 1.5F);
      event(o.CRYSTAL, 1.0F);
      event(o.MACE, 1.0F);
   }

   static void gapple() {
      event(o.UHC, 2.0F);
      event(o.SMP, 1.0F);
      event(o.CRYSTAL, 0.5F);
      event(o.NETHOP, 0.5F);
      event(o.MACE, 0.5F);
   }

   static void blocking(float var0) {
      event(o.AXE, 1.5F * var0);
      event(o.SMP, 0.4F * var0);
   }

   static void shieldDisabled() {
      event(o.AXE, 4.0F);
   }

   static void melee() {
      event(o.SWORD, 0.2F);
   }

   static void tick(float var0, class_1657 var1, class_1309 var2, Predicate<o> var3, float var4) {
      float var5 = (float)Math.pow(0.5, var0 / 45.0F);

      for (int var6 = 0; var6 < EVENTS.length; var6++) {
         EVENTS[var6] = EVENTS[var6] * var5;
      }

      Arrays.fill(GEAR, 0.0F);
      MINE.clear();
      class_1661 var13 = var1.method_31548();

      for (int var7 = 0; var7 < 9; var7++) {
         MINE.add(var13.method_5438(var7));
      }

      MINE.add(var1.method_6079());
      MINE.wear(var1);
      weigh(MINE, 1.0F, true);
      if (var2 != null) {
         THEIRS.clear();
         THEIRS.add(var2.method_6047());
         THEIRS.add(var2.method_6079());
         THEIRS.wear(var2);
         weigh(THEIRS, 0.8F, false);
      }

      for (int var14 = 0; var14 < SCORE.length; var14++) {
         SCORE[var14] = GEAR[var14] + EVENTS[var14];
      }

      o var15 = o.GENERAL;
      float var8 = 4.0F;

      for (o var12 : MODES) {
         if (var12 != o.GENERAL && var3.test(var12) && SCORE[var12.ordinal()] >= var8) {
            var15 = var12;
            var8 = SCORE[var12.ordinal()];
         }
      }

      if (var15 == mode) {
         challenger = null;
      } else {
         boolean var16 = mode != o.GENERAL && var3.test(mode) && SCORE[mode.ordinal()] >= 2.0F;
         if (mode != o.GENERAL && var16) {
            if (var15 != o.GENERAL && !(var8 < SCORE[mode.ordinal()] * 1.2F + 1.0F)) {
               if (challenger != var15) {
                  challenger = var15;
                  challengerSince = var4;
               } else if (var4 - challengerSince >= 1.2F) {
                  mode = var15;
                  challenger = null;
               }
            } else {
               challenger = null;
            }
         } else {
            mode = var15;
            challenger = null;
         }
      }
   }

   private static void add(o var0, float var1) {
      GEAR[var0.ordinal()] += var1;
   }

   private static void weigh(u.f var0, float var1, boolean var2) {
      if (var0.crystal) {
         add(o.CRYSTAL, 7.0F * var1);
      }

      if (var0.glowstone) {
         add(o.CRYSTAL, 2.0F * var1);
      }

      if (var0.obsidian) {
         add(o.CRYSTAL, 2.0F * var1);
      }

      if (var0.mace) {
         add(o.MACE, 7.0F * var1);
      }

      if (var0.windCharge) {
         add(o.MACE, 3.0F * var1);
      }

      if (var0.spear) {
         add(o.SPEAR, 7.0F * var1);
      }

      if (var0.healing) {
         add(o.POT, 3.5F * var1);
         add(o.NETHOP, 3.5F * var1);
      }

      if (var0.potion) {
         add(o.SMP, 1.5F * var1);
         add(o.NETHOP, var1);
         add(o.POT, var1);
         add(o.MACE, var1);
      }

      if (var0.xp) {
         add(o.NETHOP, 2.5F * var1);
         add(o.SMP, 2.5F * var1);
         add(o.CRYSTAL, var1);
      }

      if (var0.pearl) {
         add(o.SMP, 2.0F * var1);
         add(o.CRYSTAL, 1.5F * var1);
         add(o.MACE, 1.5F * var1);
      }

      if (var0.shield) {
         add(o.AXE, 3.0F * var1);
         add(o.SMP, 2.0F * var1);
         add(o.UHC, 1.5F * var1);
         add(o.MACE, var1);
      }

      if (var0.axe) {
         add(o.AXE, 2.5F * var1);
         add(o.SMP, 1.5F * var1);
         add(o.UHC, var1);
         add(o.MACE, 0.5F * var1);
      }

      if (var0.bow) {
         add(o.UHC, 2.5F * var1);
         add(o.AXE, 1.5F * var1);
      }

      if (var0.uhc) {
         add(o.UHC, 3.5F * var1);
      }

      if (var0.gapple) {
         add(o.UHC, 1.5F * var1);
         add(o.SMP, var1);
         add(o.CRYSTAL, var1);
         add(o.NETHOP, var1);
         add(o.MACE, var1);
      }

      if (var0.totem) {
         add(o.CRYSTAL, 1.5F * var1);
         add(o.SMP, 1.5F * var1);
         add(o.NETHOP, 1.5F * var1);
         add(o.MACE, 1.5F * var1);
      }

      if (var0.elytra) {
         add(o.MACE, 2.0F * var1);
         add(o.CRYSTAL, var1);
      }

      if (var0.sword) {
         add(o.SWORD, 1.5F * var1);
      }

      if (var2 && var0.sword && !var0.signature()) {
         add(o.SWORD, 6.0F * var1);
      }

      if (var2 && var0.healing && !var0.totem && !var0.xp && !var0.gapple) {
         add(o.POT, 2.0F * var1);
      }

      if (var0.diamond >= 2) {
         add(o.SWORD, var1);
         add(o.AXE, var1);
         add(o.UHC, var1);
         add(o.POT, 1.5F * var1);
      }

      if (var0.netherite >= 2) {
         add(o.CRYSTAL, var1);
         add(o.NETHOP, 1.5F * var1);
         add(o.SMP, var1);
         add(o.MACE, var1);
      }

      if (var0.blastProtection >= 2) {
         add(o.CRYSTAL, 3.0F * var1);
      }
   }

   static boolean healing(class_1799 var0) {
      class_1844 var1 = (class_1844)var0.method_58694(class_9334.field_49651);
      if (var1 == null) {
         return false;
      } else {
         for (class_1293 var3 : var1.method_57397()) {
            if (var3.method_55654(class_1294.field_5915)) {
               return true;
            }
         }

         return false;
      }
   }

private static final class f {
      boolean crystal;
      boolean glowstone;
      boolean obsidian;
      boolean mace;
      boolean windCharge;
      boolean spear;
      boolean healing;
      boolean potion;
      boolean xp;
      boolean pearl;
      boolean shield;
      boolean axe;
      boolean sword;
      boolean bow;
      boolean uhc;
      boolean gapple;
      boolean totem;
      boolean elytra;
      int diamond;
      int netherite;
      int blastProtection;

      void clear() {
         this.crystal = this.glowstone = this.obsidian = this.mace = this.windCharge = this.spear = this.healing = this.potion = false;
         this.xp = this.pearl = this.shield = this.axe = this.sword = this.bow = this.uhc = this.gapple = this.totem = this.elytra = false;
         this.diamond = this.netherite = this.blastProtection = 0;
      }

      boolean signature() {
         return this.crystal
            || this.glowstone
            || this.obsidian
            || this.mace
            || this.windCharge
            || this.spear
            || this.healing
            || this.potion
            || this.xp
            || this.pearl
            || this.shield
            || this.axe
            || this.bow
            || this.uhc
            || this.gapple
            || this.totem;
      }

      void add(class_1799 var1) {
         if (!var1.method_7960()) {
            this.crystal = this.crystal | (var1.method_31574(class_1802.field_8301) || var1.method_31574(class_1802.field_23141));
            this.glowstone = this.glowstone | var1.method_31574(class_1802.field_8801);
            this.obsidian = this.obsidian | var1.method_31574(class_1802.field_8281);
            this.mace = this.mace | var1.method_31574(class_1802.field_49814);
            this.windCharge = this.windCharge | var1.method_31574(class_1802.field_49098);
            this.spear = this.spear | var1.method_31573(class_3489.field_63257);
            this.xp = this.xp | var1.method_31574(class_1802.field_8287);
            this.pearl = this.pearl | var1.method_31574(class_1802.field_8634);
            this.shield = this.shield | var1.method_57826(class_9334.field_56396);
            this.axe = this.axe | var1.method_31573(class_3489.field_42612);
            this.sword = this.sword | var1.method_31573(class_3489.field_42611);
            this.bow = this.bow | (var1.method_31574(class_1802.field_8102) || var1.method_31574(class_1802.field_8399));
            this.uhc = this.uhc
               | (var1.method_31574(class_1802.field_8187) || var1.method_31574(class_1802.field_8705) || var1.method_31574(class_1802.field_8786));
            this.gapple = this.gapple | (var1.method_31574(class_1802.field_8463) || var1.method_31574(class_1802.field_8367));
            this.totem = this.totem | var1.method_57826(class_9334.field_54274);
            if (var1.method_31574(class_1802.field_8436) || var1.method_31574(class_1802.field_8150)) {
               if (u.healing(var1)) {
                  this.healing = true;
               } else {
                  this.potion = true;
               }
            }
         }
      }

      void wear(class_1309 var1) {
         for (class_1304 var5 : u.ARMOR) {
            class_1799 var6 = var1.method_6118(var5);
            if (!var6.method_7960()) {
               if (var6.method_57826(class_9334.field_54197)) {
                  this.elytra = true;
               }

               if (var6.method_31574(class_1802.field_22027)
                  || var6.method_31574(class_1802.field_22028)
                  || var6.method_31574(class_1802.field_22029)
                  || var6.method_31574(class_1802.field_22030)) {
                  this.netherite++;
               } else if (var6.method_31574(class_1802.field_8805)
                  || var6.method_31574(class_1802.field_8058)
                  || var6.method_31574(class_1802.field_8348)
                  || var6.method_31574(class_1802.field_8285)) {
                  this.diamond++;
               }

               class_9304 var7 = (class_9304)var6.method_58695(class_9334.field_49633, class_9304.field_49385);

               for (class_6880 var9 : var7.method_57534()) {
                  if (var9.method_40225(class_1893.field_9107)) {
                     this.blastProtection++;
                  }
               }
            }
         }
      }

}
}
