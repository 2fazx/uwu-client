package dev.uwuclient.packages.client.u;

import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.u.e;
import dev.uwuclient.u.q;
import java.util.Random;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_6880;
import net.minecraft.class_746;

public final class d {
   private static final float CALM_HIT = 3.0F;
   private static final float CALM_SWING = 1.2F;
   private static final float CALM_HURT = 2.0F;
   private static final double STILL = 4.0E-4;
   private static final double WALKING = 0.01;
   private static final Random RANDOM = new Random();
   private static final Set<class_3414> SWORD_SOUNDS = Set.of(
      class_3417.field_15016, class_3417.field_14999, class_3417.field_14914, class_3417.field_14840, class_3417.field_14706, class_3417.field_14625
   );
   private static final d.k[] HANDS = new d.k[]{new d.k(), new d.k()};
   private static Object level;
   private static Object player;
   private static long calmUntil;
   private static long lastAttack;
   private static float charge = 1.0F;
   private static boolean struck;
   private static int hurtTime;
   private static boolean held;

   private d() {
   }

   public static void reset() {
      for (class_1268 var3 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         HANDS[var3.ordinal()].clear(var3);
      }

      player = null;
      level = null;
   }

   public static void tick(class_310 var0) {
      if (var0.field_1687 != level || var0.field_1724 != player || !q.module().enabled()) {
         reset();
         level = var0.field_1687;
         player = var0.field_1724;
      }

      if (var0.field_1724 != null) {
         if (var0.field_1724.field_6235 > hurtTime) {
            calm(2.0F);
         }

         hurtTime = var0.field_1724.field_6235;
         boolean var1 = var0.field_1690.method_31044().method_31034() && var0.field_1724.method_5805() && !var0.field_1724.method_7325();

         for (class_1268 var5 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
            if (!var1 || !q.shows(var0.field_1724.method_5998(var5), var5)) {
               HANDS[var5.ordinal()].clear(var5);
            }
         }
      }
   }

   public static boolean otherHandFree(class_1268 var0) {
      class_310 var1 = class_310.method_1551();
      return var0 == class_1268.field_5808 && var1.field_1724 != null && var1.field_1724.method_6079().method_7960();
   }

   static float frame(class_1268 var0, class_1799 var1, dev.uwuclient.u.k var2, float var3) {
      d.k var4 = HANDS[var0.ordinal()];
      class_310 var5 = class_310.method_1551();
      e var6 = q.module();
      long var7 = System.nanoTime();
      float var9 = var4.last == 0L ? 0.0F : Math.min(0.1F, (float)(var7 - var4.last) / 1.0E9F);
      var4.last = var7;
      if (var4.item != var1.method_7909() || var4.kind != var2) {
         if (var4.kind != null && var4.kind != var2) {
            var4.kind.reset(var0);
         }

         var2.reset(var0);
         var4.item = var1.method_7909();
         var4.kind = var2;
         var4.idle = 0.0F;
         var4.queued = false;
         if (var6.draw.enabled() && !held()) {
            var2.play(var0, dev.uwuclient.u.k.j.DRAW);
         }
      }

      if (var5.method_1493()) {
         return 0.0F;
      } else if (held()) {
         return var9;
      } else {
         boolean var10 = var3 > 0.001F
            || var5.field_1724 == null
            || var5.field_1724.field_6252
            || var5.field_1724.method_6115()
            || var5.field_1755 != null
            || var5.method_18506() != null
            || !var5.method_1569();
         if (var10) {
            if (!var4.cancelled && var2.busy(var0)) {
               var2.cancel(var0);
            }

            var4.cancelled = true;
            var4.queued = false;
            var4.idle = var4.walked = 0.0F;
            return var9;
         } else {
            var4.cancelled = false;
            double var11 = var5.field_1724.method_18798().method_37268();
            boolean var13 = !fighting() && !var5.field_1690.field_1886.method_1434();
            boolean var14 = var0 == preferredHand(var5);
            boolean var15 = var2.busy(var0);
            if (var15) {
               var4.idle = var4.walked = 0.0F;
               if (var4.queued && var2.canHandOver(var0)) {
                  var4.queued = false;
                  var2.play(var0, dev.uwuclient.u.k.j.INSPECT);
               }

               return var9;
            } else if (var4.queued) {
               var4.queued = false;
               var2.play(var0, dev.uwuclient.u.k.j.INSPECT);
               return var9;
            } else {
               boolean var16 = var11 < 4.0E-4 && var5.field_1724.method_24828();
               var4.idle = var16 ? var4.idle + var9 : 0.0F;
               if (walking(var5)) {
                  var4.walked += var9;
               }

               if (var4.walkWait <= 0.0F) {
                  var4.walkWait = var6.walkInterval.get().floatValue() * (0.75F + 0.6F * RANDOM.nextFloat());
               }

               if (var14 && var13 && var6.idleTricks.enabled() && var4.idle >= var6.interval.get()) {
                  var4.idle = 0.0F;
                  var2.play(var0, dev.uwuclient.u.k.j.IDLE);
               } else if (var14 && var13 && var6.walkTricks.enabled() && var4.walked >= var4.walkWait && walking(var5)) {
                  var4.walked = var4.walkWait = 0.0F;
                  var2.play(var0, dev.uwuclient.u.k.j.WALK);
               }

               return var9;
            }
         }
      }
   }

   private static boolean walking(class_310 var0) {
      class_746 var1 = var0.field_1724;
      double var2 = var1.method_23317() - var1.field_6014;
      double var4 = var1.method_23321() - var1.field_5969;
      return var1.method_24828()
         && var2 * var2 + var4 * var4 > 0.01
         && !var1.method_5765()
         && !var1.method_5799()
         && !var1.method_6128()
         && !var1.method_5681();
   }

   private static class_1268 preferredHand(class_310 var0) {
      return q.shows(var0.field_1724.method_6047(), class_1268.field_5808) ? class_1268.field_5808 : class_1268.field_5810;
   }

   public static void onKey(int var0) {
      if (q.module().enabled() && q.module().inspectKey.matches(var0)) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1724 != null && var1.field_1755 == null && var1.field_1690.method_31044().method_31034() && !var1.field_1724.method_6115()) {
            class_1268 var2 = preferredHand(var1);
            d.k var3 = HANDS[var2.ordinal()];
            if (var3.kind != null) {
               if (var3.kind.busy(var2)) {
                  var3.queued = true;
               } else {
                  var3.kind.play(var2, dev.uwuclient.u.k.j.INSPECT);
               }
            }
         }
      }
   }

   public static void onSwing() {
      for (class_1268 var3 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         d.k var4 = HANDS[var3.ordinal()];
         if (var4.kind != null && var4.kind.busy(var3)) {
            var4.kind.cancel(var3);
         }

         var4.queued = false;
      }
   }

   private static boolean knifeAttacks(class_1657 var0) {
      return var0 != null && var0 == class_310.method_1551().field_1724 && q.shows(var0.method_6047(), class_1268.field_5808);
   }

   private static void calm(float var0) {
      long var1 = System.nanoTime() + (long)(var0 * 1.0E9);
      if (calmUntil == 0L || var1 - calmUntil > 0L) {
         calmUntil = var1;
      }
   }

   public static boolean fighting() {
      return calmUntil != 0L && System.nanoTime() - calmUntil < 0L;
   }

   public static void attackStarts() {
      class_746 var0 = class_310.method_1551().field_1724;
      charge = var0 != null ? var0.method_7261(0.5F) : 1.0F;
      struck = false;
   }

   public static void attackSwings() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (!struck && knifeAttacks(var0)) {
         calm(1.2F);
         lastAttack = System.nanoTime();
         swish(charge);
         dev.uwuclient.u.k var1 = HANDS[class_1268.field_5808.ordinal()].kind;
         if (var1 != null) {
            var1.attack(class_1268.field_5808, false, false, charge);
         }
      }

      struck = false;
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      if (knifeAttacks(var0)) {
         struck = true;
         float var2 = var0.method_7261(0.5F);
         boolean var3 = var2 > 0.9F;
         boolean var4 = var3
            && var0.field_6017 > 0.0
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && var1 instanceof class_1309
            && !var0.method_5624();
         calm(3.0F);
         lastAttack = System.nanoTime();
         swish(var2);
         s.attack("hit", var3 ? 0.95F : 0.45F + 0.4F * var2, var3 && var0.method_5624() ? 0.92F : (var3 ? 1.0F : 1.1F));
         if (var4) {
            s.attack("crit", 0.8F, 1.0F);
         }

         dev.uwuclient.u.k var5 = HANDS[class_1268.field_5808.ordinal()].kind;
         if (var5 != null) {
            var5.attack(class_1268.field_5808, true, var4, var2);
         }
      }
   }

   private static void swish(float var0) {
      s.attack("swing", var0 > 0.9F ? 0.85F : 0.4F + 0.4F * var0, var0 > 0.9F ? 1.0F : 1.08F);
   }

   public static boolean mutes(class_6880<class_3414> var0, double var1, double var3, double var5) {
      class_310 var7 = class_310.method_1551();
      e var8 = q.module();
      return lastAttack != 0L && System.nanoTime() - lastAttack <= 1500000000L && var7.field_1724 != null && var8.enabled() && var8.attackSounds.is("Knife")
         ? SWORD_SOUNDS.contains(var0.comp_349()) && var7.field_1724.method_5649(var1, var3, var5) < 9.0
         : false;
   }

   public static void hold(boolean var0) {
      held = var0;
   }

   public static boolean held() {
      return held;
   }

   public static boolean play(dev.uwuclient.u.k.j var0) {
      d.k var1 = HANDS[class_1268.field_5808.ordinal()];
      return var1.kind != null && var1.kind.play(class_1268.field_5808, var0);
   }

private static final class k {
      Object item;
      dev.uwuclient.u.k kind;
      long last;
      float idle;
      float walked;
      float walkWait;
      boolean queued;
      boolean cancelled;

      void clear(class_1268 var1) {
         if (this.kind != null) {
            this.kind.reset(var1);
         }

         this.item = null;
         this.kind = null;
         this.last = 0L;
         this.idle = this.walked = this.walkWait = 0.0F;
         this.queued = this.cancelled = false;
      }

}
}
