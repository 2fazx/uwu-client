package dev.uwuclient.packages.client.o.v;

import dev.uwuclient.er.t;
import dev.uwuclient.o.q;
import dev.uwuclient.o5.z;
import dev.uwuclient.packages.client.qr.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents.Load;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_11890;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1531;
import net.minecraft.class_1665;
import net.minecraft.class_1675;
import net.minecraft.class_1676;
import net.minecraft.class_1683;
import net.minecraft.class_1684;
import net.minecraft.class_1686;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_9236;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class i {
   private static final float SWITCH_DWELL = 0.25F;
   private static final float SWITCH_DWELL_FIGHTING = 0.6F;
   private static final float FIGHT_HOLD = 6.0F;
   public static final float DEATH_HOLD = 2.4F;
   private static final float ELIMINATION_FIRST = 0.9F;
   private static final float COMBO_WINDOW = 3.0F;
   private static final int GAPPLE_TICKS = 28;
   private static final float FORGET = 300.0F;
   private static final double NEAR = 32.0;
   private static final Map<UUID, dev.uwuclient.o.v.m> STATS = new HashMap<>();
   private static final List<i.m> PENDING = new ArrayList<>();
   private static class_1309 target;
   private static float acquiredAt = -1000.0F;
   private static float aimedAt = -1000.0F;
   private static float fightAt = -1000.0F;
   private static class_1309 candidate;
   private static float candidateSince;
   private static class_638 level;
   private static float lastTick;
   private static long ticks;
   private static float lastAttackAt = -1000.0F;
   private static float lastAttackDisables;
   private static float lastForget;

   private i() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(i::tick);
      ClientEntityEvents.ENTITY_LOAD.register((Load)(var0, var1) -> onEntityLoad(var0));
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(var0, var1, var2, var3, var4) -> {
         if (var1.method_8608()) {
            onAttack(var3);
         }

         return class_1269.field_5811;
      });
   }

   public static class_1309 target() {
      return target;
   }

   public static float acquiredAt() {
      return acquiredAt;
   }

   public static float fightAt() {
      return fightAt;
   }

   public static dev.uwuclient.o.v.m stats(class_1309 var0) {
      return STATS.computeIfAbsent(var0.method_5667(), dev.uwuclient.o.v.m::new);
   }

   private static dev.uwuclient.o.i.u hud() {
      return q.target;
   }

   private static boolean active() {
      dev.uwuclient.o.i.u var0 = hud();
      return var0 != null && var0.enabled() && level != null;
   }

   private static float now() {
      return t.get().time();
   }

   private static void tick(class_310 var0) {
      float var1 = now();
      float var2 = lastTick == 0.0F ? 0.05F : Math.max(0.0F, Math.min(0.25F, var1 - lastTick));
      lastTick = var1;
      ticks++;
      if (var0.field_1687 != level) {
         clear();
         level = var0.field_1687;
      }

      class_746 var3 = var0.field_1724;
      dev.uwuclient.o.i.u var4 = hud();
      if (var4 != null && var4.enabled() && var3 != null && level != null) {
         classify(var3, var1);
         aim(var0, var3, var4, var1);
         if (target != null) {
            watch(target, var1, var2);
         }

         u.tick(var2, var3, target, var4::detects, var1);
         if (var1 - lastForget > 30.0F) {
            lastForget = var1;
            STATS.values().removeIf(var1x -> var1 - var1x.touchedAt > 300.0F && (target == null || !target.method_5667().equals(var1x.uuid)));
         }
      } else {
         target = null;
         candidate = null;
         PENDING.clear();
      }
   }

   private static void clear() {
      STATS.clear();
      PENDING.clear();
      target = null;
      candidate = null;
      fightAt = -1000.0F;
      u.reset();
   }

   private static void aim(class_310 var0, class_746 var1, dev.uwuclient.o.i.u var2, float var3) {
      class_1309 var4 = pick(var0, var1, var2);
      if (var4 == null) {
         candidate = null;
      } else if (var4 == target) {
         aimedAt = var3;
         candidate = null;
      } else if (target == null || gone(target, var3)) {
         lockOn(var4, var3);
      } else if (!justDied(target, var3)) {
         if (candidate != var4) {
            candidate = var4;
            candidateSince = var3;
         }

         if (var3 - candidateSince >= (fighting(var3) ? 0.6F : 0.25F)) {
            lockOn(var4, var3);
         }
      }

      class_1309 var5 = target;
      if (var5 != null) {
         dev.uwuclient.o.v.m var6 = stats(var5);
         if (var6.diedAt >= acquiredAt) {
            if (var3 - var6.diedAt > 2.4F) {
               release();
            }
         } else if (!var5.method_31481() && var5.method_73183() == var0.field_1687) {
            if (var1.method_5739(var5) > var2.range() * 1.5F + 4.0F) {
               release();
            } else if (var3 - aimedAt > var2.holdSeconds() && (!var2.locksInFights() || !fighting(var3))) {
               release();
            }
         } else {
            release();
         }
      }
   }

   private static boolean gone(class_1309 var0, float var1) {
      dev.uwuclient.o.v.m var2 = stats(var0);
      return var2.diedAt >= acquiredAt ? var1 - var2.diedAt > 0.9F : var0.method_31481();
   }

   private static boolean justDied(class_1309 var0, float var1) {
      dev.uwuclient.o.v.m var2 = stats(var0);
      return var2.diedAt >= acquiredAt && var1 - var2.diedAt <= 0.9F;
   }

   private static boolean fighting(float var0) {
      return var0 - fightAt < 6.0F;
   }

   private static void lockOn(class_1309 var0, float var1) {
      if (var0 != target) {
         target = var0;
         acquiredAt = var1;
         fightAt = -1000.0F;
      }

      aimedAt = var1;
      candidate = null;
      stats(var0).touchedAt = var1;
   }

   private static void release() {
      target = null;
      candidate = null;
      fightAt = -1000.0F;
   }

   private static class_1309 pick(class_310 var0, class_746 var1, dev.uwuclient.o.i.u var2) {
      class_1297 var3 = var0.method_1560();
      if (var3 != null && level != null) {
         class_1309 var4 = dev.uwuclient.h.t.target();
         if (var4 != null && targetable(var1, var2, var4)) {
            return var4;
         } else {
            class_1309 var5 = z.target();
            if (var5 != null && targetable(var1, var2, var5)) {
               return var5;
            } else {
               class_1309 var6 = e.target();
               if (var6 != null && targetable(var1, var2, var6)) {
                  return var6;
               } else {
                  double var7 = var2.range();
                  class_243 var9 = var3.method_5836(1.0F);
                  class_243 var10 = var3.method_5828(1.0F);
                  class_243 var11 = var9.method_1031(var10.field_1352 * var7, var10.field_1351 * var7, var10.field_1350 * var7);
                  class_3965 var12 = level.method_17742(new class_3959(var9, var11, class_3960.field_17558, class_242.field_1348, var3));
                  double var13 = var12.method_17783() == class_240.field_1333 ? var7 * var7 : var12.method_17784().method_1025(var9);
                  class_238 var15 = var3.method_5829().method_18804(var10.method_1021(var7)).method_1014(1.0);
                  class_3966 var16 = class_1675.method_18075(var3, var9, var11, var15, var2x -> targetable(var1, var2, var2x), var13);
                  return var16 != null && var16.method_17782() instanceof class_1309 var17 ? var17 : null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private static boolean targetable(class_746 var0, dev.uwuclient.o.i.u var1, class_1297 var2) {
      return var2 instanceof class_1309 var3
         && var3 != var0
         && var3.method_5805()
         && !var3.method_7325()
         && !(var3 instanceof class_1531)
         && !var3.method_5756(var0)
         && (var1.includesMobs() || var3 instanceof class_11890);
   }

   private static void watch(class_1309 var0, float var1, float var2) {
      dev.uwuclient.o.v.m var3 = stats(var0);
      var3.touchedAt = var1;
      if (var0.method_29504()) {
         died(var0, var1);
      } else {
         class_1799 var4 = var0.method_6115() ? var0.method_6030() : class_1799.field_8037;
         if (!var4.method_31574(class_1802.field_8463) && !var4.method_31574(class_1802.field_8367)) {
            if (var3.eatTicks >= 28) {
               var3.gapples++;
               var3.gappleAt = var1;
               u.gapple();
            }

            var3.eatTicks = 0;
         } else {
            var3.eatTicks++;
         }

         if (var0.method_6039()) {
            u.blocking(var2);
         }
      }
   }

   private static void died(class_1309 var0, float var1) {
      dev.uwuclient.o.v.m var2 = stats(var0);
      if (var1 - var2.diedAt > 3.4F) {
         var2.died(var1);
      }
   }

   private static void classify(class_746 var0, float var1) {
      Iterator var2 = PENDING.iterator();

      while (var2.hasNext()) {
         i.m var3 = (i.m)var2.next();
         if (var3.tick() < ticks) {
            var2.remove();
            class_1676 var4 = var3.projectile();
            if (var4.method_24921() instanceof class_1309 var5) {
               boolean var10 = var5.method_5858(var0) < 1024.0;
               dev.uwuclient.o.v.m var7 = stats(var5);
               var7.touchedAt = var1;
               if (var4 instanceof class_1686 var8) {
                  boolean var9 = u.healing(var8.method_7495());
                  var7.potions++;
                  var7.throwAt = var1;
                  if (var9) {
                     var7.healingPotions++;
                  }

                  if (var10) {
                     u.potion(var9);
                  }
               } else if (var4 instanceof class_1683) {
                  var7.xpBottles++;
                  var7.throwAt = var1;
                  if (var10) {
                     u.xpBottle();
                  }
               } else if (var4 instanceof class_1684) {
                  var7.pearls++;
                  var7.throwAt = var1;
                  if (var10) {
                     u.pearl();
                  }
               } else if (var4 instanceof class_9236) {
                  var7.windCharges++;
                  var7.throwAt = var1;
                  if (var10) {
                     u.windCharge();
                  }
               } else if (var4 instanceof class_1665) {
                  var7.arrows++;
               }
            }
         }
      }
   }

   private static void onEntityLoad(class_1297 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      if (active() && var1 != null) {
         if (var0 instanceof class_1676 var2) {
            PENDING.add(new i.m(var2, ticks));
         } else if (var0 instanceof class_1511 && var0.method_5858(var1) < 256.0) {
            u.crystalPlaced();
         }
      }
   }

   private static void onAttack(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      class_746 var2 = var1.field_1724;
      dev.uwuclient.o.i.u var3 = hud();
      if (active() && var2 != null && var0 instanceof class_1309 var4 && targetable(var2, var3, var4)) {
         float var5 = now();
         lastAttackAt = var5;
         class_10590 var6 = (class_10590)var2.method_6047().method_58694(class_9334.field_55878);
         lastAttackDisables = var6 != null ? var6.comp_3602() : 0.0F;
         if (var4 == target) {
            aimedAt = var5;
         } else if (var3.locksInFights()) {
            lockOn(var4, var5);
         }
      }
   }

   public static void onEntityEvent(class_1297 var0, byte var1) {
      if (active() && var0 instanceof class_1309 var2) {
         float var3 = now();
         switch (var1) {
            case 2:
               if (near(var2)) {
                  u.spearHit();
               }
               break;
            case 3:
               died(var2, var3);
               break;
            case 35:
               dev.uwuclient.o.v.m var4 = stats(var2);
               var4.pops++;
               var4.popAt = var3;
               var4.touchedAt = var3;
               if (near(var2)) {
                  u.totemPop();
               }
               break;
            case 49:
            case 50:
            case 51:
            case 52:
               stats(var2).armorBrokeAt[var1 - 49] = var3;
         }
      }
   }

   public static void onDamage(class_1297 var0, class_6880<class_8110> var1, int var2) {
      class_310 var3 = class_310.method_1551();
      class_746 var4 = var3.field_1724;
      if (active() && var4 != null && level != null && var0 instanceof class_1309 var5) {
         float var6 = now();
         if (var5 == var4 || near(var5)) {
            if (var1.method_40225(class_8111.field_42332) || var1.method_40225(class_8111.field_42331) || var1.method_40225(class_8111.field_42334)) {
               u.explosion();
            } else if (var1.method_40225(class_8111.field_52431)) {
               u.maceSmash();
            } else if (var1.method_40225(class_8111.field_63287)) {
               u.spearHit();
            } else if (var1.method_40225(class_8111.field_42321) || var1.method_40225(class_8111.field_42322)) {
               u.arrowHit();
            } else if (var1.method_40225(class_8111.field_42320)) {
               u.melee();
            }
         }

         class_1297 var7 = var2 >= 0 ? level.method_8469(var2) : null;
         boolean var8 = var1.method_40225(class_8111.field_42321) || var1.method_40225(class_8111.field_42322);
         if (var7 == var4 && var5 != var4) {
            dev.uwuclient.o.v.m var11 = stats(var5);
            var11.hitsDealt++;
            if (var8) {
               var11.arrowHits++;
            } else {
               var11.combo = var6 - var11.hitAt > 3.0F ? 1 : var11.combo + 1;
               var11.bestCombo = Math.max(var11.bestCombo, var11.combo);
            }

            var11.hitAt = var6;
            var11.touchedAt = var6;
            fight(var4, var5, var6);
         } else if (var5 == var4 && var7 instanceof class_1309 var9 && var9 != var4) {
            dev.uwuclient.o.v.m var10 = stats(var9);
            var10.hitsTaken++;
            var10.combo = 0;
            var10.hurtYouAt = var6;
            var10.touchedAt = var6;
            fight(var4, var9, var6);
         }
      }
   }

   public static void onSound(class_6880<class_3414> var0, double var1, double var3, double var5) {
      class_1309 var7 = target;
      if (active() && var7 != null && var0.comp_349() == class_3417.field_15239.comp_349() && !(var7.method_5649(var1, var3, var5) > 2.5)) {
         float var8 = now();
         float var9 = var8 - lastAttackAt < 1.5F && lastAttackDisables > 0.0F ? lastAttackDisables : 5.0F;
         class_10707 var10 = shield(var7);
         if (var10 != null) {
            var9 *= var10.comp_3587();
         }

         dev.uwuclient.o.v.m var11 = stats(var7);
         var11.shieldDisabledAt = var8;
         var11.shieldDisabledUntil = var8 + var9 + latency();
         u.shieldDisabled();
      }
   }

   private static void fight(class_746 var0, class_1309 var1, float var2) {
      dev.uwuclient.o.i.u var3 = hud();
      if (var1 == target) {
         fightAt = var2;
      } else if (var3.locksInFights() && targetable(var0, var3, var1) && (target == null || !fighting(var2))) {
         lockOn(var1, var2);
         fightAt = var2;
      }
   }

   private static boolean near(class_1297 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return var1 != null && var0.method_5858(var1) < 1024.0;
   }

   public static class_10707 shield(class_1309 var0) {
      class_10707 var1 = (class_10707)var0.method_6079().method_58694(class_9334.field_56396);
      return var1 != null ? var1 : (class_10707)var0.method_6047().method_58694(class_9334.field_56396);
   }

   private static float latency() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_1562() != null && var0.field_1724 != null && !var0.method_1496()) {
         class_640 var1 = var0.method_1562().method_2871(var0.field_1724.method_5667());
         return var1 == null ? 0.0F : Math.min(0.5F, var1.method_2959() / 2000.0F);
      } else {
         return 0.0F;
      }
   }

private record m(class_1676 projectile, long tick) {
}
}
