package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1702;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_5354;
import net.minecraft.class_7260;
import net.minecraft.class_746;

final class di {
   private static final double WARDEN = 48.0;
   private static final int BREATH = 70;
   private static final double FIGHT = 3.4;
   private static final int PLAYER_TICKS = 12;
   private static final int STILL = 3;
   private static final int STILLER = 5;
   private static final int WAIT = 60;
   private static final int OFTEN = 4;
   private final List<di.a> alarms = new ArrayList<>();
   private String who = "";
   private UUID watching;
   private boolean below;
   private boolean hadTotem;
   private k bite;
   private class_1792 food;
   private int ticks;
   private int playerTicks;
   private int fightTicks;
   private int rest;
   private int ready;
   private int waits;
   private int eatSlot;
   private int broken;
   private float yaw;
   private float pitch;
   private int waited;
   private int later;
   private boolean warden;
   private int hot;
   private class_1308 foe;
   private final di.f click = new di.f();

   void reset() {
      this.click.cancel();
      this.alarms.clear();
      this.hadTotem = false;
      this.warden = false;
      this.playerTicks = 0;
      this.watching = null;
      this.below = false;
      this.fightTicks = 0;
      this.foe = null;
   }

   List<di.a> alarms() {
      return this.alarms;
   }

   String who() {
      return this.who;
   }

   boolean below() {
      return this.below;
   }

   static boolean eligible(double var0, double var2, double var4, boolean var6, boolean var7) {
      return var7 && var0 < 0.0 || var6 && var2 <= var4 * var4;
   }

   boolean eating() {
      return this.bite != null;
   }

   boolean feeding() {
      return this.eating() || this.waits > 0;
   }

   class_1308 foe() {
      return this.foe;
   }

   void stop(class_310 var1) {
      this.cancelStrike();
      if (this.eating()) {
         this.bite = null;
         i.hold(var1, false);
      }

      this.ready = this.waits = 0;
      this.foe = null;
   }

   void look(class_310 var1, class_746 var2, dp var3, dd var4) {
      this.ticks++;
      this.watch(var1, var2, var3, var4);
   }

   boolean tick(class_310 var1, class_746 var2, dp var3, dd var4, boolean var5) {
      this.ticks++;
      this.watch(var1, var2, var3, var4);
      if (!var3.totemReady && var3.totemSlot != -1 && !this.eating() && !o.busy() && this.ticks >= this.later && (var5 || var2.method_24828())) {
         B2.m13(false, false, false, false, false, false);
         if (this.fetched(o.toOffhand(var1, var2, var3.totemSlot))) {
            return true;
         }
      }

      return this.eat(var1, var2, var3, var5) ? true : !var5 && var4.fight.get() && this.fight(var1, var2, var3);
   }

   private boolean fetched(boolean var1) {
      if (var1) {
         this.waited = 0;
         return true;
      } else if (++this.waited > 14) {
         this.waited = 0;
         this.later = this.ticks + 80;
         return false;
      } else {
         return true;
      }
   }

   boolean burns(class_746 var1) {
      if (var1.method_5771()) {
         this.hot = 30;
      } else if (this.hot <= 0 || !var1.method_24828() && !var1.method_5799()) {
         this.hot = Math.max(0, this.hot - 1);
      } else {
         this.hot = 0;
      }

      return this.hot > 0;
   }

   boolean burning() {
      return this.hot > 0;
   }

   boolean endure(class_310 var1, class_746 var2, dp var3) {
      return !this.eating() && !var3.totemReady && var3.totemSlot != -1 && this.ticks >= this.later && this.fetched(o.toOffhand(var1, var2, var3.totemSlot))
         ? true
         : (this.eating() || var3.appleSlot != -1 && meal(var2, var3) == var3.appleSlot) && this.eat(var1, var2, var3, true);
   }

   private void watch(class_310 var1, class_746 var2, dp var3, dd var4) {
      this.alarms.clear();
      if (var2.method_6032() <= var4.health.get() * 2.0 && !var2.method_68878()) {
         this.alarms.add(di.a.HEALTH);
      }

      if (var2.method_5869() && var2.method_5669() < 70 && !var2.method_68878() && !var2.method_6059(class_1294.field_5923)) {
         this.alarms.add(di.a.AIR);
      }

      if (this.ticks % 5 == 0 && var1.field_1687 != null) {
         this.warden = false;

         for (class_1297 var6 : var1.field_1687.method_18112()) {
            this.warden = this.warden | (var6 instanceof class_7260 && var6.method_5858(var2) < 2304.0);
         }
      }

      if (this.warden && !var2.method_68878()) {
         this.alarms.add(di.a.WARDEN);
      }

      if (var3.totems > 0) {
         this.hadTotem = true;
      } else if (this.hadTotem) {
         this.alarms.add(di.a.TOTEM);
      }

      class_1657 var12 = null;
      boolean var13 = !var4.players.is("Go on");
      boolean var7 = var4.underground.is("Set home + RTP");
      if ((var13 || var7) && var1.field_1687 != null) {
         double var8 = var4.playerRange.get();

         for (class_1657 var11 : var1.field_1687.method_18456()) {
            if (var11 != var2
               && var11.method_5805()
               && !var11.method_7325()
               && !dev.uwuclient.ec.i.is(var11)
               && eligible(var11.method_23318(), var11.method_5858(var2), var8, var13, var7)
               && (
                  var12 == null
                     || var7 && var11.method_23318() < 0.0 && var12.method_23318() >= 0.0
                     || (!var7 || var11.method_23318() < 0.0 == var12.method_23318() < 0.0) && var11.method_5667().equals(this.watching)
               )) {
               var12 = var11;
            }
         }
      }

      this.playerTicks = var12 == null ? 0 : (var12.method_5667().equals(this.watching) ? this.playerTicks + 1 : 1);
      this.watching = var12 == null ? null : var12.method_5667();
      this.below = var7 && var12 != null && var12.method_23318() < 0.0;
      if (var12 != null && this.playerTicks >= 12) {
         this.alarms.add(di.a.PLAYER);
         this.who = var12.method_7334().name();
      }
   }

   private static int meal(class_746 var0, dp var1) {
      float var2 = var0.method_6032();
      float var3 = var0.method_6063();
      int var4 = var0.method_7344().method_7586();
      if (var1.appleSlot != -1 && var2 <= var3 * 0.5F && !var0.method_6059(class_1294.field_5924)) {
         return var1.appleSlot;
      } else {
         return var1.foodSlot == -1 || var4 > 14 && (!(var2 < var3 * 0.7F) || var4 >= 18) ? -1 : var1.foodSlot;
      }
   }

   boolean needed(class_310 var1, class_746 var2, dp var3, dd var4) {
      return this.eating()
         || this.foe != null
         || !var3.totemReady && var3.totemSlot != -1
         || this.ticks >= this.rest && meal(var2, var3) != -1
         || var4.fight.get() && nearest(var1, var2) != null;
   }

   private boolean eat(class_310 var1, class_746 var2, dp var3, boolean var4) {
      if (this.eating()) {
         return this.chew(var1, var2, var4);
      } else {
         int var5 = this.ticks >= this.rest && !var2.method_6115() && !var2.method_5799() && !var2.method_68878() ? meal(var2, var3) : -1;
         if (var5 != -1 && (var4 || var2.method_24828() || this.waits != 0) && (var5 < 9 || this.ticks >= this.later)) {
            B2.m13(false, false, false, false, false, false);
            if (var5 >= 9) {
               this.ready = 0;
               return this.fetched(o.toHotbar(var1, var2, var5, var3.hotbarRoom(var2)));
            } else if (B2.m2(var2)) {
               return true;
            } else {
               class_1799 var6 = var2.method_31548().method_5438(var5);
               if (!dp.food(var6) && !var6.method_31574(class_1802.field_8463) && !var6.method_31574(class_1802.field_8367)) {
                  this.ready = this.waits = 0;
                  return false;
               } else {
                  if (!var4) {
                     if (this.waits++ == 0) {
                        this.yaw = var2.method_36454();
                        this.pitch = var2.method_36455();
                     }

                     B2.m16(this.yaw, this.pitch);
                     boolean var7 = i.letGo(var1);
                     boolean var8 = !var2.method_24828() || var2.method_18798().method_37268() > 4.0E-4 || B2.m19(var2) > 1.0F;
                     boolean var9 = var2.method_31548().method_67532() == var5;
                     dev.uwuclient.h.u.select(var2, var5);
                     this.ready = !var7 && !var8 && var9 ? this.ready + 1 : 0;
                     if (this.ready < 3 + 5 * this.broken && this.waits < 60) {
                        return true;
                     }
                  }

                  dev.uwuclient.h.u.select(var2, var5);
                  this.ready = this.waits = 0;
                  this.eatSlot = var5;
                  this.food = var6.method_7909();
                  k var10 = new k(var6.method_7947(), var2.method_7344().method_7586(), var6.method_7935(var2));
                  if (i.use(var1, var2, class_1268.field_5808) && var2.method_6115()) {
                     this.bite = var10;
                     i.hold(var1, true);
                     return true;
                  } else {
                     return this.retry("could not start", 0, var2);
                  }
               }
            }
         } else {
            this.ready = this.waits = 0;
            return false;
         }
      }
   }

   private boolean chew(class_310 var1, class_746 var2, boolean var3) {
      k var4 = this.bite;
      if (var4 == null) {
         return false;
      } else {
         if (!var3) {
            B2.m13(false, false, false, false, false, false);
            B2.m16(this.yaw, this.pitch);
         }

         class_1799 var5 = var2.method_31548().method_5438(this.eatSlot);
         boolean var6 = var2.method_31548().method_67532() == this.eatSlot && var5.method_7909() == this.food;
         boolean var7 = var6
            && var2.method_6115()
            && var2.method_6058() == class_1268.field_5808
            && var2.method_6030().method_7909() == this.food
            && i.free(var1);
         k.q var8 = var4.tick(!var5.method_7960() && !var6 ? Integer.MAX_VALUE : var5.method_7947(), var2.method_7344().method_7586(), var7);
         i.hold(var1, var8 == k.q.HOLD);
         if (var8 != k.q.HOLD && var8 != k.q.WAIT) {
            this.bite = null;
            if (var8 == k.q.ATE) {
               this.broken = 0;
               this.rest = this.ticks + 6;
               return true;
            } else {
               return this.retry(!var6 ? "another slot or item" : (var8 == k.q.STALLED ? "no confirmation" : "use ended"), var4.ticks(), var2);
            }
         } else {
            return true;
         }
      }
   }

   private boolean retry(String var1, int var2, class_746 var3) {
      this.broken++;
      d0.say(
         "Auto Base Finder: eating broken off after {} ticks ({}), {} in a row, hunger {}, health {}",
         var2,
         var1,
         this.broken,
         var3.method_7344().method_7586(),
         Math.round(var3.method_6032())
      );
      if (this.broken >= 4) {
         this.broken = 0;
         this.rest = this.ticks + 600;
      }

      return true;
   }

   private boolean fight(class_310 var1, class_746 var2, dp var3) {
      class_1308 var4 = this.foe;
      if (var4 == null
         || !hostile(var4)
         || var4.method_73183() != var1.field_1687
         || !var2.method_6057(var4)
         || var4.method_5858(var2) > 21.159999999999997
         || this.fightTicks > 200) {
         if (this.fightTicks > 200) {
            this.rest = this.ticks + 60;
         }

         this.fightTicks = 0;
         class_1308 var10001 = this.ticks >= this.rest && this.ticks % 3 == 0 ? nearest(var1, var2) : null;
         var4 = var10001;
         this.foe = var10001;
      }

      if (var4 == null) {
         return false;
      } else {
         this.fightTicks++;
         class_243 var5 = var2.method_33571();
         class_243 var6 = var4.method_5829().method_1005().method_1031(0.0, var4.method_17682() * 0.2, 0.0);
         dz.lookAt(var2, var5, var6);
         B2.m13(false, false, false, false, false, false);
         if (!i.ready(var1, var2)) {
            return true;
         } else {
            int var7 = var2.method_31548().method_67532();
            if (var3.sword >= 0 && var3.sword < 9 && var7 != var3.sword) {
               dev.uwuclient.h.u.select(var2, var3.sword);
            } else {
               this.click.plan(var4.method_5628(), var7);
            }

            return true;
         }
      }
   }

   void cancelStrike() {
      this.click.cancel();
   }

   boolean strike(class_310 var1, class_746 var2) {
      if (this.click.slot < 0) {
         return false;
      } else if (var1.field_1765 instanceof class_3966 var3 && var3.method_17782() instanceof class_1308 var4) {
         M1702 var7 = (M1702)var1;
         if (this.click
               .consume(
                  var4.method_5628(), var2.method_31548().method_67532(), var2.method_7261(0.5F), var7.uwuclient$missTime(), var1.field_1761.method_2923()
               )
            && var4 == this.foe
            && hostile(var4)
            && var2.method_56094(var4, 0.0)
            && var2.method_6057(var4)) {
            var7.uwuclient$startAttack();
         }

         return true;
      } else {
         this.cancelStrike();
         return true;
      }
   }

   private static boolean hostile(class_1308 var0) {
      return var0 instanceof class_1569 && var0.method_5805() && !var0.method_31481() && (!(var0 instanceof class_5354) || var0.method_6510());
   }

   private static class_1308 nearest(class_310 var0, class_746 var1) {
      if (var0.field_1687 == null) {
         return null;
      } else {
         ArrayList<class_1308> var2 = new ArrayList();

         for (class_1297 var4 : var0.field_1687.method_8335(var1, var1.method_5829().method_1014(3.4))) {
            if (var4 instanceof class_1308 var5 && hostile(var5) && var5.method_5858(var1) < 11.559999999999999 && var1.method_6057(var5)) {
               var2.add(var5);
            }
         }

         class_1308 var6 = null;

         for (class_1308 var8 : var2) {
            if (var6 == null || var8.method_5858(var1) < var6.method_5858(var1)) {
               var6 = var8;
            }
         }

         return var6;
      }
   }

   static enum a {
      HEALTH,
      WARDEN,
      AIR,
      TOTEM,
      PLAYER;
   }

   static final class f {
      private int target;
      private int slot = -1;

      void plan(int var1, int var2) {
         this.target = var1;
         this.slot = var2;
      }

      void cancel() {
         this.slot = -1;
      }

      boolean consume(int var1, int var2, float var3, int var4, boolean var5) {
         boolean var6 = this.slot >= 0 && this.slot == var2 && this.target == var1 && var3 >= 1.0F && var4 <= 0 && !var5;
         this.cancel();
         return var6;
      }
   }
}