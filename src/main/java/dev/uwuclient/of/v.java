package dev.uwuclient.of;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1454;
import dev.uwuclient.mixin.M1456;
import dev.uwuclient.mixin.M1518;
import dev.uwuclient.mixin.M1706;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1511;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2846;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_490;
import net.minecraft.class_4969;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2846.class_2847;

public final class v {
   private static final int ANSWER_TICKS = 3;
   private static final int ANSWER_TIMEOUT = 20;
   private static final int TOTEM_ANSWER = 4;
   private static final float FACE = 1.0F;
   static final double NO_CAP = 20.0;
   private static final int WEAPON_TICKS = 2;
   private static final List<class_1792> KIT = List.of(class_1802.field_8301, class_1802.field_8281, class_1802.field_8801, class_1802.field_23141);
   private static final double TARGET_RANGE = 12.0;
   private static final float SAVING = 0.6F;
   private static final int SEARCH_TICKS = 1;
   private static final double REACH_MARGIN = 0.3;
   private static int tick;
   private static class_746 sessionPlayer;
   private static class_638 sessionLevel;
   private static int correctedUntil;
   private static int handledTick = Integer.MIN_VALUE;
   private static v.j blast;
   private static int blastTick = -1073741824;
   private static boolean holding;
   private static v.z holdingKit = v.z.NONE;
   private static boolean automaticCrystals;
   private static int home = -1;
   private static int chosen = -1;
   private static v.n pendingAction;
   private static class_2338 pending;
   private static int pendingUntil;
   private static int pendingSequence;
   private static int answered = -1;
   private static class_638 answeredLevel;
   private static long lastHit;
   private static class_1297 struck;
   private static int struckUntil;
   private static long offhandEmptySince;
   private static int totemWaitUntil;
   private static int swapStage;
   private static int swapFrom = -1;
   private static int swapSlot = -1;
   private static int weaponReadyAt;
   private static final class_1792[] stocked = new class_1792[9];
   private static final int[] stockedCount = new int[9];
   private static int restockWaitUntil;
   private static int searchedAt = -1073741824;
   private static v.q searched;
   private static v.q aimed;
   private static v.q lastAimed;
   private static class_2338 activeAnchor;
   private static class_2338 lastAnchorSpot;
   private static class_2338 placedAnchorSpot;
   private static class_243 placedAnchorPoint;
   private static class_243 lastAnchorPoint;
   private static int devPlaced;
   private static int devBroken;
   private static int devCharged;
   private static int devDetonated;
   private static int devTotems;
   private static int devHeldBack;
   private static int devWaited;
   private static int devObsidian;
   private static int devShields;
   private static int devSilent;
   private static int devSwaps;
   private static int devRefills;
   private static int devRestocks;
   private static int devWeapons;
   private static boolean devTrace;

   private v() {
   }

   private static b module() {
      return y.CRYSTAL_ASSIST;
   }

   public static v.j blast() {
      return tick - blastTick <= 1 ? blast : null;
   }

   static void letGo() {
      if (holding && lastAimed != null) {
         B0.m81();
      }

      releaseCombat();
      restockWaitUntil = 0;
      weaponReadyAt = 0;
   }

   static void releaseTotems() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (swapStage != 0 && var0 != null && var0 == sessionPlayer) {
         swapBack(var0);
      }

      swapStage = 0;
      swapSlot = -1;
      swapFrom = -1;
      offhandEmptySince = 0L;
      totemWaitUntil = 0;
   }

   private static void releaseCombat() {
      class_310 var0 = class_310.method_1551();
      if (holding && var0.field_1724 != null) {
         goHome(var0.field_1724);
      }

      holding = false;
      holdingKit = v.z.NONE;
      automaticCrystals = false;
      blast = null;
      pending = null;
      pendingAction = null;
      pendingSequence = -1;
      struck = null;
      lastHit = 0L;
      chosen = -1;
      home = -1;
      searched = null;
      searchedAt = -1073741824;
      aimed = null;
      lastAimed = null;
      activeAnchor = null;
      lastAnchorSpot = null;
      placedAnchorSpot = null;
      lastAnchorPoint = null;
      placedAnchorPoint = null;
   }

   public static void corrected() {
      if (module().enabled() || y.AUTO_TOTEM.enabled()) {
         letGo();
         releaseTotems();
         correctedUntil = tick + 3 + pingTicks(class_310.method_1551());
      }
   }

   public static void beforeKeys(class_310 var0) {
      b var1 = module();
      class_746 var2 = var0.field_1724;
      class_638 var3 = var0.field_1687;
      aimed = null;
      if (var2 != null && var3 != null && var0.field_1761 != null && swapStage == 1) {
         swapHands(var0, var2);
         if (var0.field_1690.field_1904.method_1434()) {
            holdUse(var0);
         }
      } else {
         if (var2 != null && B2.m2(var2) && var0.field_1690.field_1904.method_1434()) {
            holdUse(var0);
         }

         if (!var1.enabled() || var2 == null || var3 == null || var0.field_1761 == null) {
            releaseCombat();
         } else if (handledTick != tick) {
            handledTick = tick;
            if (pending != null && (var3 == answeredLevel && answered >= pendingSequence || tick > pendingUntil)) {
               pending = null;
               pendingAction = null;
            }

            boolean var4 = var0.field_1690.field_1904.method_1434()
               && B2.m1(var0)
               && ready(var2)
               && !var0.field_1761.method_2923()
               && !var0.method_1493()
               && var0.method_1560() == var2;
            class_1661 var5 = var2.method_31548();
            if (var4 && !holding) {
               holding = true;
               home = var5.method_67532();
               chosen = home;
               holdingKit = pressKit(var3, var2, var1);
               automaticCrystals = holdingKit == v.z.CRYSTALS && crystalStarter(var5.method_5438(home));
            } else if (!var4 && holding) {
               holding = false;
               holdingKit = v.z.NONE;
               automaticCrystals = false;
               activeAnchor = null;
               lastAnchorSpot = null;
               placedAnchorSpot = null;
               lastAnchorPoint = null;
               placedAnchorPoint = null;
               goHome(var2);
            }

            if (holding && var5.method_67532() != chosen) {
               home = var5.method_67532();
               chosen = home;
               holdingKit = v.z.NONE;
               holdingKit = pressKit(var3, var2, var1);
               automaticCrystals = holdingKit == v.z.CRYSTALS && crystalStarter(var5.method_5438(home));
               activeAnchor = null;
               lastAnchorSpot = null;
               placedAnchorSpot = null;
               lastAnchorPoint = null;
               placedAnchorPoint = null;
               searched = null;
               searchedAt = -1073741824;
            }

            if (holding && holdingKit == v.z.NONE) {
               holdingKit = pressKit(var3, var2, var1);
               automaticCrystals = holdingKit == v.z.CRYSTALS && crystalStarter(var5.method_5438(home));
            }

            if (!automaticCrystals
               || var1.weapon.enabled()
                  && var1.place.enabled()
                  && crystalStarter(var5.method_5438(home))
                  && !ordinaryUse(var2, var5.method_5438(home))
                  && target(var3, var2, var1.switchRange.get()) != null) {
               v.z var6 = kit(var2);
               if (B2.m2(var2)) {
                  if (holding) {
                     holdUse(var0);
                  }
               } else {
                  v.j var7 = v.j.of(var3, var2, var0.field_1765, var6, var1);
                  blast = var7;
                  blastTick = tick;
                  if (var7 != null && var7.kind == v.e.CRYSTAL && waiting(v.n.PLACE, var7.spot)) {
                     pending = null;
                     pendingAction = null;
                  }

                  if (var7 != null && !var7.selfSafe) {
                     guard(var0, var7);
                  }

                  boolean var8 = holding && (var6 == v.z.CRYSTALS && var1.place.enabled() || var6 == v.z.ANCHORS && var1.anchors.enabled());
                  if (var8) {
                     holdUse(var0);
                     if (tick >= correctedUntil) {
                        if (!totemAvailable(var2, var1, var6 == v.z.ANCHORS)) {
                           if (lastAimed != null) {
                              B0.m81();
                           }

                           lastAimed = null;
                           aimed = null;
                        } else if (manualConflict(var0)) {
                           if (lastAimed != null) {
                              B0.m81();
                              lastAimed = null;
                              aimed = null;
                           }
                        } else if (var6 == v.z.ANCHORS) {
                           silentAnchorCycle(var0, var3, var2, var1);
                        } else {
                           activeAnchor = null;
                           if (lastAimed != null) {
                              B0.m81();
                              lastAimed = null;
                           } else if (pending == null) {
                              if (!B0.m40()) {
                                 crystals(var0, var3, var2, var7, var1);
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               goHome(var2);
               holdingKit = v.z.NONE;
               automaticCrystals = false;
               if (lastAimed != null) {
                  B0.m81();
                  lastAimed = null;
                  aimed = null;
                  holdUse(var0);
               }
            }
         }
      }
   }

   private static void guard(class_310 var0, v.j var1) {
      if (var1.kind == v.e.CRYSTAL) {
         ((M1384)var0.field_1690.field_1886).uwuclient$setClickCount(0);
      } else if (var1.kind == v.e.ANCHOR && var1.charge > 0) {
         holdUse(var0);
      }
   }

   private static void holdUse(class_310 var0) {
      ((M1384)var0.field_1690.field_1904).uwuclient$setClickCount(0);
      M1456 var1 = (M1456)var0;
      var1.uwuclient$setRightClickDelay(Math.max(1, var1.uwuclient$rightClickDelay()));
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      b var1 = module();
      class_746 var2 = var0.field_1724;
      if (var2 != sessionPlayer || var0.field_1687 != sessionLevel) {
         holding = false;
         swapStage = 0;
         swapSlot = -1;
         swapFrom = -1;
         offhandEmptySince = 0L;
         totemWaitUntil = 0;
         letGo();
         answeredLevel = null;
         answered = -1;
         correctedUntil = 0;
         sessionPlayer = var2;
         sessionLevel = var0.field_1687;
         Arrays.fill(stocked, null);
         Arrays.fill(stockedCount, 0);
      }

      if (var2 != null && (var0.field_1755 != null || var0.method_18506() != null || var0.method_1493() || !ready(var2) || var0.method_1560() != var2)) {
         releaseCombat();
      }

      if (var2 != null && var0.field_1761 != null && var0.field_1687 != null) {
         if (swapStage != 0) {
            swapBack(var2);
         }

         if (var1.enabled() && var1.restock.enabled()) {
            stock(var0, var2);
         } else {
            Arrays.fill(stocked, null);
            Arrays.fill(stockedCount, 0);
         }

         if (tick >= correctedUntil) {
            i var3 = y.AUTO_TOTEM;
            if (var3.enabled()) {
               totem(var0, var2, var3);
            } else {
               offhandEmptySince = 0L;
            }

            if (var1.enabled() && var1.restock.enabled()) {
               restock(var0, var2, var1);
            }
         }
      }
   }

   private static boolean ready(class_746 var0) {
      return var0.method_5805() && !var0.method_7325() && !var0.method_6113() && !var0.method_5765() && !var0.method_6115() && !var0.method_3144() && !B0.m41();
   }

   private static v.z kit(class_746 var0) {
      return holding ? holdingKit : heldKit(var0, var0.method_6047());
   }

   private static v.z heldKit(class_746 var0, class_1799 var1) {
      if (ordinaryUse(var0, var1)) {
         return v.z.NONE;
      } else if (var1.method_31574(class_1802.field_8301)) {
         return v.z.CRYSTALS;
      } else if (!var1.method_31574(class_1802.field_23141) && !var1.method_31574(class_1802.field_8801)) {
         return (var1.method_7960() || var1.method_57826(class_9334.field_54274)) && var0.method_6079().method_31574(class_1802.field_8301)
            ? v.z.CRYSTALS
            : v.z.NONE;
      } else {
         return v.z.ANCHORS;
      }
   }

   private static v.z pressKit(class_638 var0, class_746 var1, b var2) {
      class_1799 var3 = holding && home >= 0 ? var1.method_31548().method_5438(home) : var1.method_6047();
      if (ordinaryUse(var1, var3)) {
         return v.z.NONE;
      } else {
         v.z var4 = heldKit(var1, var3);
         return var4 == v.z.NONE
               && var2.place.enabled()
               && var2.weapon.enabled()
               && crystalStarter(var3)
               && (hotbar(var1.method_31548(), class_1802.field_8301) >= 0 || var1.method_6079().method_31574(class_1802.field_8301))
               && target(var0, var1, var2.switchRange.get()) != null
            ? v.z.CRYSTALS
            : var4;
      }
   }

   private static boolean crystalStarter(class_1799 var0) {
      return hitsFrom(var0) || var0.method_31574(class_1802.field_8281);
   }

   private static boolean ordinaryUse(class_746 var0, class_1799 var1) {
      return var1.method_7935(var0) > 0 || crystalStarter(var1) && var0.method_6079().method_7935(var0) > 0;
   }

   private static boolean hitsFrom(class_1799 var0) {
      return var0.method_31573(class_3489.field_42611) || var0.method_31573(class_3489.field_42612) || var0.method_31574(class_1802.field_49814);
   }

   private static void crystals(class_310 var0, class_638 var1, class_746 var2, v.j var3, b var4) {
      if (var3 != null && (var3.kind == v.e.CRYSTAL || var3.kind == v.e.CRYSTAL_SPOT)) {
         if (var3.crystal != null) {
            if (!var4.breaking.enabled() || var3.crystal == struck && tick <= struckUntil) {
               return;
            }

            if (!var3.safe) {
               devHeldBack++;
               return;
            }

            boolean var7 = armed(var0, var2, var4);
            if (var3.crystal.field_6012 * 50.0 < var4.breakDelay.get()) {
               return;
            }

            if (!var7) {
               return;
            }

            if (clicks(var0.field_1690.field_1886) == 0) {
               B2.m27(var0);
            }
         } else {
            placeCrystal(var0, var2, var3, var4);
         }
      } else {
         if (var4.obsidian.enabled() && var0.field_1765 instanceof class_3965 var5 && var5.method_17783() == class_240.field_1332) {
            obsidianAtCrosshair(var0, var1, var2, var5, var4);
         }
      }
   }

   private static void placeCrystal(class_310 var0, class_746 var1, v.j var2, b var3) {
      if (var3.place.enabled() && var2.safe && !waiting(v.n.PLACE, var2.spot) && !((System.nanoTime() - lastHit) / 1000000.0 < var3.placeDelay.get())) {
         select(var1, crystalSlot(var1));
         if (use(var0, v.n.PLACE, var2.spot)) {
            devPlaced++;
         }
      }
   }

   private static void obsidianAtCrosshair(class_310 var0, class_638 var1, class_746 var2, class_3965 var3, b var4) {
      int var5 = hotbar(var2.method_31548(), class_1802.field_8281);
      class_2338 var6 = l.placed(var1, var3);
      if (var5 >= 0
         && !waiting(v.n.OBSIDIAN, var6)
         && l.free(var1, var6, class_2246.field_10540.method_9564())
         && l.crystalRoom(var1, var6)
         && crystalReachable(var2, var6)) {
         v.j var7 = v.j.planned(var1, var2, v.e.CRYSTAL_SPOT, var6, crystalCentre(var6), 6.0F, var6, var4);
         if (var7.safe) {
            blast = var7;
            select(var2, var5);
            if (use(var0, v.n.OBSIDIAN, var6)) {
               devObsidian++;
            }
         }
      }
   }

   private static boolean canBreak(class_746 var0) {
      return attackDamage(var0, var0.method_6047()) > 0.0;
   }

   private static boolean canHit(class_746 var0, b var1) {
      return canBreak(var0) || var1.weakness.enabled() && breakerSlot(var0) >= 0;
   }

   private static boolean armed(class_310 var0, class_746 var1, b var2) {
      if (tick < weaponReadyAt) {
         return false;
      } else if (canBreak(var1)) {
         return true;
      } else {
         int var3 = var2.weakness.enabled() ? breakerSlot(var1) : -1;
         if (var3 >= 0 && var3 != var1.method_31548().method_67532()) {
            select(var1, var3);
            ((M1518)var0.field_1761).uwuclient$grimSyncSelectedSlot();
            weaponReadyAt = tick + 2;
            devWeapons++;
            return false;
         } else {
            return false;
         }
      }
   }

   private static int breakerSlot(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      int var2 = -1;
      double var3 = 0.0;

      for (int var5 = 0; var5 < class_1661.method_7368(); var5++) {
         double var6 = attackDamage(var0, var1.method_5438(var5));
         if (var6 > var3 + 1.0E-6) {
            var3 = var6;
            var2 = var5;
         }
      }

      return var2;
   }

   private static double attackDamage(class_746 var0, class_1799 var1) {
      class_1324 var2 = var0.method_5996(class_5134.field_23721);
      if (var2 == null) {
         return 0.0;
      } else {
         HashSet var3 = new HashSet();
         var0.method_6047().method_57354(class_1304.field_6173, (var1x, var2x) -> {
            if (var1x.comp_349() == class_5134.field_23721.comp_349()) {
               var3.add(var2x.comp_2447());
            }
         });
         HashMap<Object, class_1322> var4 = new HashMap<>();

         for (class_1322 var6 : var2.method_6195()) {
            if (!var3.contains(var6.comp_2447())) {
               var4.put(var6.comp_2447(), var6);
            }
         }

         for (class_1293 var13 : var0.method_6026()) {
            ((class_1291)var13.method_5579().comp_349()).method_55650(var13.method_5578(), (var1x, var2x) -> {
               if (var1x.comp_349() == class_5134.field_23721.comp_349()) {
                  var4.putIfAbsent(var2x.comp_2447(), var2x);
               }
            });
         }

         var1.method_57354(class_1304.field_6173, (var1x, var2x) -> {
            if (var1x.comp_349() == class_5134.field_23721.comp_349()) {
               var4.put(var2x.comp_2447(), var2x);
            }
         });
         double var12 = var2.method_6201();

         for (class_1322 var8 : var4.values()) {
            if (var8.comp_2450() == class_1323.field_6328) {
               var12 += var8.comp_2449();
            }
         }

         double var14 = var12;

         for (class_1322 var10 : var4.values()) {
            if (var10.comp_2450() == class_1323.field_6330) {
               var14 += var12 * var10.comp_2449();
            }
         }

         for (class_1322 var16 : var4.values()) {
            if (var16.comp_2450() == class_1323.field_6331) {
               var14 *= 1.0 + var16.comp_2449();
            }
         }

         return ((class_1320)var2.method_6198().comp_349()).method_6165(var14);
      }
   }

   public static void afterAttack(class_310 var0, class_1297 var1) {
      b var2 = module();
      class_746 var3 = var0.field_1724;
      if (var2.enabled() && var1 instanceof class_1511 var4 && var3 != null && var0.field_1687 != null) {
         lastHit = System.nanoTime();
         if (holding) {
            holdUse(var0);
         }

         struck = var4;
         struckUntil = tick + 3 + pingTicks(var0);
         devBroken++;
         if (var2.fast.enabled() && var0.method_1496() && canBreak(var3)) {
            var0.field_1687.method_2945(var4.method_5628(), class_5529.field_26998);
            ((M1384)var0.field_1690.field_1886).uwuclient$setClickCount(0);
         }
      }
   }

   private static void anchors(class_310 var0, class_638 var1, class_746 var2, v.j var3, b var4) {
      if (!var2.method_21823()) {
         if (var3 != null && (var3.kind == v.e.ANCHOR || var3.kind == v.e.ANCHOR_SPOT)) {
            class_1661 var5 = var2.method_31548();
            if (!var3.safe) {
               devHeldBack++;
            } else if (var3.kind == v.e.ANCHOR_SPOT) {
               if (var4.place.enabled()
                  && var5.method_5438(home).method_31574(class_1802.field_23141)
                  && !waiting(v.n.PLACE, var3.spot)
                  && !((System.nanoTime() - lastHit) / 1000000.0 < var4.placeDelay.get())) {
                  select(var2, home);
                  if (use(var0, v.n.PLACE, var3.spot)) {
                     devPlaced++;
                  }
               }
            } else if (var3.charge == 0) {
               int var7 = slot(var5, class_1802.field_8801);
               if (var7 >= 0 && !waiting(v.n.CHARGE, var3.spot)) {
                  select(var2, var7);
                  if (use(var0, v.n.CHARGE, var3.spot)) {
                     devCharged++;
                  }
               }
            } else if (!waiting(v.n.DETONATE, var3.spot) && (!var2.method_6079().method_31574(class_1802.field_8801) || var3.charge >= 4)) {
               int var6 = detonator(var5, var4);
               if (var6 >= 0) {
                  select(var2, var6);
                  if (use(var0, v.n.DETONATE, var3.spot)) {
                     lastHit = System.nanoTime();
                     devDetonated++;
                  }
               }
            }
         }
      }
   }

   private static v.q shield(class_638 var0, class_746 var1, v.j var2, b var3) {
      if (var3.save.enabled() && !(var2.self < var3.saveFrom.get() * 2.0) && !waiting(v.n.SHIELD, null)) {
         int var4 = hotbar(var1.method_31548(), class_1802.field_8801);
         if (var4 < 0) {
            return null;
         } else {
            class_2338 var5 = var2.spot;
            v.q var6 = null;
            float var7 = var2.self * 0.6F;

            for (int var8 = -1; var8 <= 1; var8++) {
               for (int var9 = -1; var9 <= 1; var9++) {
                  class_2338 var10 = var5.method_10069(var8, 0, var9);
                  if ((var8 != 0 || var9 != 0) && l.free(var0, var10, class_2246.field_10171.method_9564())) {
                     float var11 = w.damage(var0, var1, var2.center, var2.power, var5, var10);
                     if (!(var11 >= var7)
                        && (
                           var2.target == null
                              || !(w.damage(var0, var2.target, var2.center, var2.power, var5, var10) < Math.min(useful(var2.target, var3), var2.damage * 0.7F))
                        )) {
                        l.j var12 = l.support(var0, var1, var10, var5);
                        if (var12 != null) {
                           var7 = var11;
                           var6 = new v.q(v.n.SHIELD, var10, var12.point(), var4, var2, true);
                        }
                     }
                  }
               }
            }

            return var6;
         }
      } else {
         return null;
      }
   }

   private static void silentAnchorCycle(class_310 var0, class_638 var1, class_746 var2, b var3) {
      if (!var2.method_21823()) {
         if (pending != null && lastAimed != null) {
            v.q var6 = var3.save.enabled() ? pendingAnchorAim(var1, var2, var3) : null;
            if (var6 != null) {
               silently(var0, var1, var2, var6.waiting(), var3);
            } else {
               aimed = lastAimed.waiting();
               B0.m79();
               B0.m95();
            }
         } else {
            class_1309 var4 = target(var1, var2);
            v.q var5 = silentAnchors(var1, var2, var4, var3);
            if (var5 == null && activeAnchor == null) {
               var5 = crosshairAnchorIntent(var0, var1, var2, var3);
            }

            if (var5 != null) {
               if (var5.blast() != null) {
                  blast = var5.blast();
                  blastTick = tick;
               }

               silently(var0, var1, var2, var5, var3);
            }
         }
      }
   }

   private static v.q pendingAnchorAim(class_638 var0, class_746 var1, b var2) {
      if (pendingAction == v.n.DETONATE) {
         class_1309 var7 = target(var0, var1);
         if (var7 != null && lastAnchorSpot != null && lastAnchorPoint != null) {
            int var8 = anchorSlot(var1.method_31548());
            double var9 = var1.method_55754();
            if (var8 >= 0 && var1.method_33571().method_1025(lastAnchorPoint) <= var9 * var9) {
               return new v.q(v.n.ANCHOR, lastAnchorSpot, lastAnchorPoint, var8, lastAimed.blast(), false);
            }
         }

         return var7 == null ? null : repeatAnchor(var0, var1, var7, var2);
      } else if (activeAnchor == null) {
         return null;
      } else {
         class_2680 var3 = var0.method_8320(activeAnchor);
         if (!var3.method_27852(class_2246.field_23152)) {
            return null;
         } else {
            v.j var4 = v.j.anchor(var0, var1, activeAnchor, (Integer)var3.method_11654(class_4969.field_23153), var2);
            v.q var5 = anchorStep(var0, var1, var4, var2);
            return var5 != null && var5.action() != pendingAction ? var5 : null;
         }
      }
   }

   private static void silently(class_310 var0, class_638 var1, class_746 var2, v.q var3, b var4) {
      if (var3 != null) {
         aimed = var3;
         lastAimed = var3;
         if (var3.action() == v.n.DETONATE && var3.slot() >= 0) {
            select(var2, var3.slot());
         }

         if (lands(var1, var3, alongAim(var2, B0.m76(var2), B0.m77(var2)))) {
            B0.m79();
            B0.m95();
         } else if (var4.save.enabled()) {
            turnAnchor(var2, var3.point(), var4.anchorTurnSpeed.floatValue());
         } else {
            turn(var2, var3.point(), var4.anchorTurnSpeed.floatValue());
         }

         click(var0, var1, var2, var3);
      }
   }

   private static v.q crosshairAnchorIntent(class_310 var0, class_638 var1, class_746 var2, b var3) {
      v.j var4 = v.j.of(var1, var2, var0.field_1765, v.z.ANCHORS, var3);
      if (var4 == null) {
         return null;
      } else if (var4.kind == v.e.ANCHOR) {
         return anchorStep(var1, var2, var4, var3);
      } else if (var4.kind == v.e.ANCHOR_SPOT && var3.anchors.enabled() && var4.safe) {
         int var5 = anchorSlot(var2.method_31548());
         l.j var6 = l.support(var1, var2, var4.spot, null);
         if (var5 >= 0 && var6 != null) {
            boolean var7 = (System.nanoTime() - lastHit) / 1000000.0 >= var3.placeDelay.get();
            return new v.q(v.n.ANCHOR, var4.spot, var6.point(), var5, var4, var7);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static v.q silentAnchors(class_638 var0, class_746 var1, class_1309 var2, b var3) {
      class_1661 var4 = var1.method_31548();
      if (activeAnchor != null) {
         class_2680 var5 = var0.method_8320(activeAnchor);
         if (var5.method_27852(class_2246.field_23152) && anchorsExplode(var0, activeAnchor)) {
            v.j var6 = v.j.anchor(var0, var1, activeAnchor, (Integer)var5.method_11654(class_4969.field_23153), var3);
            v.q var7 = anchorStep(var0, var1, var6, var3);
            if (var7 != null) {
               return var7;
            }
         }

         activeAnchor = null;
      }

      if (var2 == null) {
         return null;
      } else {
         if (var3.save.enabled()) {
            v.q var12 = alignedAnchor(var0, var1, var2, var3);
            if (var12 != null) {
               return var12;
            }

            v.q var14 = repeatAnchor(var0, var1, var2, var3);
            if (var14 != null) {
               return var14;
            }
         }

         v.q var13 = null;
         class_2338 var15 = class_2338.method_49638(var1.method_33571());

         for (class_2338 var8 : class_2338.method_10097(var15.method_10069(-5, -5, -5), var15.method_10069(5, 5, 5))) {
            class_2680 var9 = var0.method_8320(var8);
            if (var9.method_27852(class_2246.field_23152) && anchorsExplode(var0, var8) && l.anyFace(var0, var1, var8) != null) {
               v.j var10 = v.j.anchor(var0, var1, var8.method_10062(), (Integer)var9.method_11654(class_4969.field_23153), var3);
               if (var10.target != null
                  && (!(var10.damage < useful(var10.target, var3)) || var10.lethal())
                  && (var13 == null || !(var10.damage <= var13.blast().damage))) {
                  v.q var11 = anchorStep(var0, var1, var10, var3);
                  if (var11 != null) {
                     var13 = var11;
                  }
               }
            }
         }

         if (var13 != null) {
            return var13;
         } else {
            v.q var17 = hotbar(var4, class_1802.field_23141) >= 0 && var3.anchors.enabled() ? searchAnchor(var0, var1, var2, var3) : null;
            return var17 != null && (System.nanoTime() - lastHit) / 1000000.0 < var3.placeDelay.get() ? var17.waiting() : var17;
         }
      }
   }

   private static v.q alignedAnchor(class_638 var0, class_746 var1, class_1309 var2, b var3) {
      int var4 = anchorSlot(var1.method_31548());
      if (var4 >= 0 && var3.anchors.enabled()) {
         M1706 var5 = (M1706)var1;
         class_239 var6 = alongAim(var1, var5.uwuclient$yRotLast(), var5.uwuclient$xRotLast());
         if (var6 instanceof class_3965 var7
            && var7.method_17783() == class_240.field_1332
            && !var0.method_8320(var7.method_17777()).method_27852(class_2246.field_23152)) {
            class_2338 var8 = l.placed(var0, var7);
            if (anchorsExplode(var0, var8) && l.free(var0, var8, class_2246.field_23152.method_9564())) {
               l.j var9 = l.support(var0, var1, var8, null);
               if (var9 == null) {
                  return null;
               } else {
                  v.j var10 = v.j.planned(var0, var1, v.e.ANCHOR_SPOT, var8, var8.method_46558(), 5.0F, null, var3);
                  float var11 = var10.target == var2 ? var10.damage : w.damage(var0, var2, var10.center, var10.power, var8);
                  if (var10.safe && !(var11 < useful(var2, var3))) {
                     v.q var12 = new v.q(v.n.ANCHOR, var8, var9.point(), var4, var10, (System.nanoTime() - lastHit) / 1000000.0 >= var3.placeDelay.get());
                     return lands(var0, var12, var6) && lands(var0, var12, alongAim(var1, B0.m76(var1), B0.m77(var1))) ? var12 : null;
                  } else {
                     return null;
                  }
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static v.q repeatAnchor(class_638 var0, class_746 var1, class_1309 var2, b var3) {
      class_2338 var4 = lastAnchorSpot;
      int var5 = anchorSlot(var1.method_31548());
      if (var4 != null && var5 >= 0 && var3.anchors.enabled() && anchorsExplode(var0, var4) && l.free(var0, var4, class_2246.field_23152.method_9564())) {
         l.j var6 = l.support(var0, var1, var4, null);
         if (var6 == null) {
            return null;
         } else {
            v.j var7 = v.j.planned(var0, var1, v.e.ANCHOR_SPOT, var4, var4.method_46558(), 5.0F, null, var3);
            float var8 = var7.target == var2 ? var7.damage : w.damage(var0, var2, var7.center, var7.power, var4);
            if (var7.safe && !(var8 < useful(var2, var3))) {
               boolean var9 = (System.nanoTime() - lastHit) / 1000000.0 >= var3.placeDelay.get();
               return new v.q(v.n.ANCHOR, var4, var6.point(), var5, var7, var9);
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private static v.q anchorStep(class_638 var0, class_746 var1, v.j var2, b var3) {
      v.q var4 = shield(var0, var1, var2, var3);
      if (var4 != null) {
         return var4;
      } else if (!var2.safe) {
         devHeldBack++;
         return null;
      } else {
         l.j var5 = l.anyFace(var0, var1, var2.spot);
         if (var5 == null) {
            return null;
         } else {
            class_1661 var6 = var1.method_31548();
            if (var2.charge == 0) {
               int var9 = hotbar(var6, class_1802.field_8801);
               return var9 < 0 ? null : new v.q(v.n.CHARGE, var2.spot, var5.point(), var9, var2, !waiting(v.n.CHARGE, var2.spot));
            } else if (var1.method_6079().method_31574(class_1802.field_8801) && var2.charge < 4) {
               return null;
            } else {
               int var7 = detonator(var6, var3);
               if (var7 < 0) {
                  return null;
               } else {
                  boolean var8 = !waiting(v.n.DETONATE, var2.spot);
                  if (!var8) {
                     devWaited++;
                  }

                  return new v.q(v.n.DETONATE, var2.spot, var5.point(), var7, var2, var8);
               }
            }
         }
      }
   }

   private static boolean crystalReachable(class_746 var0, class_2338 var1) {
      double var2 = var1.method_10263() + 0.5;
      double var4 = var1.method_10264() + 1.0;
      double var6 = var1.method_10260() + 0.5;
      double var8 = var0.method_55755() - 0.3;
      return new class_238(var2 - 1.0, var4, var6 - 1.0, var2 + 1.0, var4 + 2.0, var6 + 1.0).method_49271(var0.method_33571()) <= var8 * var8;
   }

   private static v.q searchAnchor(class_638 var0, class_746 var1, class_1309 var2, b var3) {
      if (tick - searchedAt < 1 && searched != null && still(var0, searched)) {
         return waiting(searched.action(), searched.spot()) ? searched.waiting() : searched;
      } else {
         searchedAt = tick;
         searched = null;
         int var4 = anchorSlot(var1.method_31548());
         if (var4 < 0) {
            return null;
         } else {
            class_2680 var5 = class_2246.field_23152.method_9564();
            class_2338 var6 = var2.method_24515();
            float var7 = useful(var2, var3);
            v.q var8 = null;

            for (int var9 = 0; var9 <= 1; var9++) {
               for (int var10 = -3; var10 <= 3; var10++) {
                  for (int var11 = -3; var11 <= 3; var11++) {
                     class_2338 var12 = var6.method_10069(var10, var9, var11);
                     if (l.free(var0, var12, var5) && anchorsExplode(var0, var12)) {
                        l.j var13 = l.support(var0, var1, var12, null);
                        if (var13 != null) {
                           class_243 var14 = var12.method_46558();
                           float var15 = w.damage(var0, var2, var14, 5.0F, var12);
                           if (!(var15 < var7) && (var8 == null || !(var15 <= var8.blast().damage))) {
                              v.j var16 = v.j.planned(var0, var1, v.e.ANCHOR_SPOT, var12, var14, 5.0F, null, var3);
                              if (var16.safe) {
                                 var8 = new v.q(v.n.ANCHOR, var12, var13.point(), var4, var16, true);
                              }
                           }
                        }
                     }
                  }
               }
            }

            searched = var8;
            return var8;
         }
      }
   }

   private static boolean still(class_638 var0, v.q var1) {
      return l.free(var0, var1.spot(), class_2246.field_23152.method_9564());
   }

   static class_1309 target(class_638 var0, class_746 var1) {
      return target(var0, var1, 12.0);
   }

   private static class_1309 target(class_638 var0, class_746 var1, double var2) {
      b var4 = module();
      class_1309 var5 = null;
      double var6 = Double.MAX_VALUE;
      boolean var8 = var4.friends.enabled();
      boolean var9 = var4.target.is("Crosshair");
      boolean var10 = var4.target.is("Lowest health");
      class_243 var11 = var1.method_33571();
      class_243 var12 = var1.method_5828(1.0F);

      for (class_1309 var14 : var0.method_8390(
         class_1309.class, var1.method_5829().method_1014(var2), var2x -> B2.m8(var1, var2x, true, false) && !B2.m4(var2x, var8)
      )) {
         double var15 = var14.method_5858(var1);
         if (!(var15 > var2 * var2)) {
            double var17 = var15;
            if (var9) {
               class_243 var19 = var14.method_5829().method_1005().method_1020(var11).method_1029();
               var17 = Math.acos(class_3532.method_15350(var12.method_1026(var19), -1.0, 1.0)) * 10000.0 + var15;
            } else if (var10) {
               float var20 = w.life(var14);
               var17 = (Float.isFinite(var20) ? var20 : 10000.0) * 1000.0 + var15;
            }

            if (var17 < var6) {
               var6 = var17;
               var5 = var14;
            }
         }
      }

      return var5;
   }

   static float useful(class_1309 var0, b var1) {
      float var2 = var1.minDamage.floatValue() * 2.0F;
      return var0 != null && var1.facePlace.get() > 0.0 && w.life(var0) <= var1.facePlace.get() * 2.0 ? Math.min(var2, 1.0F) : var2;
   }

   private static void turn(class_746 var0, class_243 var1, float var2) {
      class_243 var3 = var0.method_33571();
      double var4 = var1.field_1352 - var3.field_1352;
      double var6 = var1.field_1351 - var3.field_1351;
      double var8 = var1.field_1350 - var3.field_1350;
      float var10 = (float)(class_3532.method_15349(var8, var4) * 180.0F / (float)Math.PI) - 90.0F;
      float var11 = (float)(-(class_3532.method_15349(var6, Math.sqrt(var4 * var4 + var8 * var8)) * 180.0F / (float)Math.PI));
      B0.m79();
      B0.m96(var0, var10, var11, 0.0F, 0.0F, var2 / 20.0F);
   }

   private static void turnAnchor(class_746 var0, class_243 var1, float var2) {
      class_243 var3 = var1.method_1020(var0.method_33571());
      float var4 = (float)(class_3532.method_15349(var3.field_1350, var3.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
      float var5 = (float)(
         -(class_3532.method_15349(var3.field_1351, Math.sqrt(var3.field_1352 * var3.field_1352 + var3.field_1350 * var3.field_1350)) * 180.0F / (float)Math.PI)
      );
      B0.m79();
      B0.m97(var0, var4, var5, 0.0F, 0.0F, var2 / 20.0F);
   }

   private static void click(class_310 var0, class_638 var1, class_746 var2, v.q var3) {
      if (var3.click() && pending == null && kit(var2) == v.z.ANCHORS) {
         if (totemAvailable(var2, module(), var3.blast() != null && (var3.blast().kind == v.e.ANCHOR || var3.blast().kind == v.e.ANCHOR_SPOT))) {
            M1706 var4 = (M1706)var2;
            class_239 var5 = alongAim(var2, var4.uwuclient$yRotLast(), var4.uwuclient$xRotLast());
            if (lands(var1, var3, var5) && lands(var1, var3, alongAim(var2, B0.m76(var2), B0.m77(var2)))) {
               if (var3.slot() >= 0) {
                  select(var2, var3.slot());
               }

               class_239 var6 = var0.field_1765;
               var0.field_1765 = var5;

               try {
                  if (!use(var0, var3.action(), var3.spot())) {
                     return;
                  }
               } finally {
                  var0.field_1765 = var6;
               }

               devSilent++;
               trace("silent", var3.action(), var3.spot(), var3.blast());
               switch (var3.action()) {
                  case PLACE:
                  case OBSIDIAN:
                     throw new IllegalStateException("Crystals must use the crosshair");
                  case CHARGE:
                     devCharged++;
                     activeAnchor = var3.spot();
                     break;
                  case DETONATE:
                     devDetonated++;
                     lastAnchorSpot = var3.spot();
                     lastAnchorPoint = var3.spot().equals(placedAnchorSpot) ? placedAnchorPoint : null;
                     lastHit = System.nanoTime();
                     break;
                  case ANCHOR:
                     devPlaced++;
                     activeAnchor = var3.spot();
                     placedAnchorSpot = var3.spot();
                     placedAnchorPoint = var3.point();
                     break;
                  case SHIELD:
                     devShields++;
                     activeAnchor = var3.blast().spot;
               }

               searched = null;
            }
         }
      }
   }

   private static boolean lands(class_638 var0, v.q var1, class_239 var2) {
      if (var2 instanceof class_3965 var3 && var3.method_17783() == class_240.field_1332) {
         class_2338 var4 = var3.method_17777();

         return switch (var1.action()) {
            case PLACE, CHARGE, DETONATE -> var4.equals(var1.spot());
            default -> l.placementSupport(var0, var4)
               && l.placed(var0, var3).equals(var1.spot())
               && !var0.method_8320(var4).method_27852(class_2246.field_23152);
         };
      } else {
         return false;
      }
   }

   private static class_239 alongAim(class_746 var0, float var1, float var2) {
      float var3 = var0.method_36454();
      float var4 = var0.method_36455();
      float var5 = var0.field_5982;
      float var6 = var0.field_6004;
      float var7 = var0.field_6241;
      float var8 = var0.field_6259;

      class_239 var9;
      try {
         var0.method_36456(var1);
         var0.method_36457(var2);
         var0.field_5982 = var1;
         var0.field_6004 = var2;
         var0.field_6241 = var1;
         var0.field_6259 = var1;
         var9 = var0.method_76762(1.0F, var0);
      } finally {
         var0.method_36456(var3);
         var0.method_36457(var4);
         var0.field_5982 = var5;
         var0.field_6004 = var6;
         var0.field_6241 = var7;
         var0.field_6259 = var8;
      }

      return var9;
   }

   static v.q aimed() {
      return aimed;
   }

   private static boolean use(class_310 var0, v.n var1, class_2338 var2) {
      if (var0.field_1765 instanceof class_3965 var3 && var3.method_17783() == class_240.field_1332) {
         class_746 var13 = var0.field_1724;
         class_638 var5 = var0.field_1687;
         if (!totemAvailable(var13, module(), kit(var13) == v.z.ANCHORS)) {
            return false;
         } else {
            class_1268 var6 = var1 == v.n.PLACE
                  && kit(var13) == v.z.CRYSTALS
                  && !var13.method_6047().method_31574(class_1802.field_8301)
                  && var13.method_6079().method_31574(class_1802.field_8301)
               ? class_1268.field_5810
               : class_1268.field_5808;
            class_1799 var7 = var13.method_5998(var6);
            if (var1 == v.n.PLACE && kit(var13) == v.z.CRYSTALS && !var7.method_31574(class_1802.field_8301)) {
               return false;
            } else if (var1 == v.n.DETONATE
               && module().anchorTotem.enabled()
               && anchorTotemSlot(var13.method_31548(), module()) >= 0
               && (!var7.method_57826(class_9334.field_54274) || var13.method_31548().method_67532() != anchorTotemSlot(var13.method_31548(), module()))) {
               return false;
            } else if (!var13.method_7357().method_7904(var7) && var7.method_45435(var5.method_45162()) && var5.method_8621().method_11952(var3.method_17777())
               )
             {
               int var8 = ((M1454)var5).uwuclient$predictions().method_41942();
               int var9 = var7.method_7947();
               class_1269 var10 = var0.field_1761.method_2896(var13, var6, var3);
               int var11 = ((M1454)var5).uwuclient$predictions().method_41942();
               if (var11 == var8) {
                  return false;
               } else {
                  if (var10 instanceof class_9860 var12 && var12.comp_2909() == class_9861.field_52427) {
                     var13.method_6104(var6);
                     if (!var7.method_7960() && (var7.method_7947() != var9 || var13.method_56992())) {
                        var0.field_1773.field_4012.method_3215(var6);
                     }
                  }

                  trace("crosshair", var1, var2, blast);
                  pendingAction = var1;
                  pending = var2.method_10062();
                  pendingSequence = var11;
                  pendingUntil = tick + 20 + pingTicks(var0);
                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static void onAnswer(class_638 var0, int var1) {
      if (var0 != answeredLevel) {
         answeredLevel = var0;
         answered = -1;
      }

      answered = Math.max(answered, var1);
   }

   private static boolean waiting(v.n var0, class_2338 var1) {
      return pendingAction == var0 && (var1 == null || var1.equals(pending));
   }

   private static int slot(class_1661 var0, class_1792 var1) {
      return var0.method_7391().method_31574(var1) ? var0.method_67532() : hotbar(var0, var1);
   }

   private static int hotbar(class_1661 var0, class_1792 var1) {
      if (home >= 0 && var0.method_5438(home).method_31574(var1)) {
         return home;
      } else {
         for (int var2 = 0; var2 < class_1661.method_7368(); var2++) {
            if (var0.method_5438(var2).method_31574(var1)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private static int crystalSlot(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      int var2 = hotbar(var1, class_1802.field_8301);
      return var2 < 0 ? home : var2;
   }

   private static int anchorSlot(class_1661 var0) {
      return hotbar(var0, class_1802.field_23141);
   }

   private static int anchorTotemSlot(class_1661 var0, b var1) {
      i var2 = y.AUTO_TOTEM;
      int var3 = var2.enabled() && var2.hotbarTotem.enabled() ? var2.hotbarTotemSlot.intValue() - 1 : -1;
      return p.chooseHotbar(var1.anchorTotemSlot.intValue(), var3, var0.method_67532(), var1x -> var0.method_5438(var1x).method_57826(class_9334.field_54274));
   }

   static boolean totemAvailable(class_746 var0, b var1, boolean var2) {
      int var3 = (var2 ? var1.anchorGuardSlot : var1.guardSlot).intValue() - 1;
      return k.totemAllowed(
         (var2 ? var1.anchorRequireTotem : var1.requireTotem).enabled(),
         var0.method_6079().method_57826(class_9334.field_54274),
         var3 >= 0 && var3 < class_1661.method_7368() && var0.method_31548().method_5438(var3).method_57826(class_9334.field_54274)
      );
   }

   private static int detonator(class_1661 var0, b var1) {
      if (var1.anchorTotem.enabled()) {
         int var2 = anchorTotemSlot(var0, var1);
         if (var2 >= 0) {
            return var2;
         }
      }

      if (home >= 0 && !var0.method_5438(home).method_31574(class_1802.field_8801)) {
         return home;
      } else {
         int var7 = -1;
         int var3 = -1;

         for (int var4 = 0; var4 < class_1661.method_7368(); var4++) {
            class_1799 var5 = var0.method_5438(var4);
            if (!var5.method_31574(class_1802.field_8801)) {
               int var6 = var5.method_57826(class_9334.field_54274) ? 3 : (B2.m28(var5) ? 2 : (var5.method_7960() ? 1 : 0));
               if (var6 > var3) {
                  var7 = var4;
                  var3 = var6;
               }
            }
         }

         return var7 < 0 ? home : var7;
      }
   }

   static boolean anchorsExplode(class_1937 var0, class_2338 var1) {
      return !(Boolean)var0.method_75728().method_75697(class_12206.field_63757, var1);
   }

   private static void totem(class_310 var0, class_746 var1, i var2) {
      if (var1.method_5805() && !var1.method_7325() && !var1.method_68878()) {
         boolean var3 = var1.method_6079().method_7960();
         long var4 = System.nanoTime();
         if (!var3) {
            offhandEmptySince = 0L;
         } else if (offhandEmptySince == 0L) {
            offhandEmptySince = var4;
         }

         if (swapStage == 0 && var1.field_6012 >= totemWaitUntil) {
            boolean var6 = var3 && (var4 - offhandEmptySince) / 1000000.0 >= var2.totemDelay.get();
            int var7 = var6 ? totemSlot(var1.method_31548(), var2) : -1;
            if (inventoryClick(var0, var1, var2.inventoryOnly())) {
               if (var6 && var7 >= 0) {
                  var0.field_1761.method_2906(var1.field_7498.field_7763, p.menuSlot(var7), 40, class_1713.field_7791, var1);
                  B2.m22(var1);
                  totemWaitUntil = var1.field_6012 + 4 + pingTicks(var0);
                  devTotems++;
                  return;
               }

               if (!var3 && var2.hotbarTotem.enabled() && refillHotbar(var0, var1, var2)) {
                  return;
               }
            }

            if (var6 && !var2.inventoryOnly() && var2.hotbarTotem.enabled() && var2.swapMoving.enabled() && var7 >= 0 && var7 < class_1661.method_7368()) {
               startSwap(var0, var1, var7);
            }
         }
      } else {
         offhandEmptySince = 0L;
      }
   }

   private static boolean inventoryClick(class_310 var0, class_746 var1, boolean var2) {
      boolean var3 = var0.field_1755 instanceof class_490;
      boolean var4 = var1.field_7512 == var1.field_7498 && (var0.field_1755 == null || var3);
      boolean var5 = !var2 || var3;
      boolean var6 = movementHeld(var0) || !var3 && manualConflict(var0);
      return var4 && var5 && !dev.uwuclient.h.t.driving() && ready(var1) && !var6 && var0.method_1560() == var1 && B2.m21(var0, var1) && !B2.m2(var1);
   }

   private static int totemSlot(class_1661 var0, i var1) {
      int var2 = reservedTotem(class_310.method_1551(), var0, module());
      return p.choose(
         var1.totemSlot.intValue(),
         var1.totemFallback.enabled(),
         var0.method_67532(),
         var2x -> var2x != var2 && var0.method_5438(var2x).method_57826(class_9334.field_54274)
      );
   }

   private static int reservedTotem(class_310 var0, class_1661 var1, b var2) {
      boolean var3 = var2.enabled()
         && var2.anchors.enabled()
         && var2.anchorTotem.enabled()
         && var0.field_1755 == null
         && var0.field_1690.field_1904.method_1434()
         && var0.field_1724 != null
         && kit(var0.field_1724) == v.z.ANCHORS;
      return var3 ? anchorTotemSlot(var1, var2) : -1;
   }

   private static boolean refillHotbar(class_310 var0, class_746 var1, i var2) {
      class_1661 var3 = var1.method_31548();
      int var4 = var2.hotbarTotemSlot.intValue() - 1;
      if (var4 >= 0 && var4 < class_1661.method_7368()) {
         class_1799 var5 = var3.method_5438(var4);
         if (!var5.method_57826(class_9334.field_54274) && (var5.method_7960() || var2.inventoryOnly())) {
            int var6 = p.chooseRefill(
               var2.totemSlot.intValue(), var2.totemFallback.enabled(), var1x -> var3.method_5438(var1x).method_57826(class_9334.field_54274)
            );
            if (var6 < 0) {
               return false;
            } else {
               var0.field_1761.method_2906(var1.field_7498.field_7763, p.menuSlot(var6), var4, class_1713.field_7791, var1);
               B2.m22(var1);
               totemWaitUntil = var1.field_6012 + 4 + pingTicks(var0);
               devRefills++;
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void startSwap(class_310 var0, class_746 var1, int var2) {
      class_1661 var3 = var1.method_31548();
      if (var2 >= 0
         && var2 < class_1661.method_7368()
         && var3.method_5438(var2).method_57826(class_9334.field_54274)
         && var2 != reservedTotem(var0, var3, module())
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.method_1493()
         && var0.method_1560() == var1
         && ready(var1)
         && !dev.uwuclient.h.t.driving()
         && !var0.field_1761.method_2923()
         && !manualConflict(var0)
         && !B2.m2(var1)) {
         swapFrom = var3.method_67532();
         swapSlot = var2;
         if (swapFrom != var2) {
            var3.method_61496(var2);
            if (holding) {
               chosen = var2;
            }
         }

         swapStage = 1;
      }
   }

   private static void swapHands(class_310 var0, class_746 var1) {
      if (y.AUTO_TOTEM.enabled()
         && !y.AUTO_TOTEM.inventoryOnly()
         && var1.method_31548().method_67532() == swapSlot
         && !var1.method_7325()
         && var1.method_6079().method_7960()
         && !manualConflict(var0)) {
         ((M1518)var0.field_1761).uwuclient$grimSyncSelectedSlot();
         var1.field_3944.method_52787(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
         swapStage = 2;
         totemWaitUntil = var1.field_6012 + 4 + pingTicks(var0);
         devSwaps++;
      }
   }

   private static void swapBack(class_746 var0) {
      class_1661 var1 = var0.method_31548();
      if (swapFrom >= 0 && swapFrom != swapSlot && var1.method_67532() == swapSlot) {
         var1.method_61496(swapFrom);
         if (holding) {
            chosen = swapFrom;
         }
      }

      swapStage = 0;
      swapSlot = -1;
      swapFrom = -1;
   }

   private static void stock(class_310 var0, class_746 var1) {
      class_1661 var2 = var1.method_31548();

      for (int var3 = 0; var3 < class_1661.method_7368(); var3++) {
         class_1799 var4 = var2.method_5438(var3);
         if (KIT.contains(var4.method_7909())) {
            stocked[var3] = var4.method_7909();
            stockedCount[var3] = var4.method_7947();
         } else {
            if (!var4.method_7960() || stockedCount[var3] > 0 && var0.field_1755 != null) {
               stocked[var3] = null;
            }

            stockedCount[var3] = 0;
         }
      }
   }

   private static void restock(class_310 var0, class_746 var1, b var2) {
      if (swapStage == 0 && var1.field_6012 >= restockWaitUntil && !var1.method_68878() && inventoryClick(var0, var1, false)) {
         class_1661 var3 = var1.method_31548();
         int var4 = var2.restockBelow.intValue();

         for (int var5 = 0; var5 < class_1661.method_7368(); var5++) {
            class_1792 var6 = stocked[var5];
            class_1799 var7 = var3.method_5438(var5);
            if (var6 != null && (var7.method_7960() || var7.method_31574(var6) && var7.method_7947() < Math.min(var4, var7.method_7914()))) {
               int var8 = -1;
               int var9 = var7.method_7947();

               for (int var10 = class_1661.method_7368(); var10 < 36; var10++) {
                  class_1799 var11 = var3.method_5438(var10);
                  if (var11.method_31574(var6) && var11.method_7947() > var9) {
                     var9 = var11.method_7947();
                     var8 = var10;
                  }
               }

               if (var8 >= 0) {
                  var0.field_1761.method_2906(var1.field_7498.field_7763, var8, var5, class_1713.field_7791, var1);
                  B2.m22(var1);
                  restockWaitUntil = var1.field_6012 + 4 + pingTicks(var0);
                  devRestocks++;
                  return;
               }
            }
         }
      }
   }

   private static int clicks(class_304 var0) {
      return ((M1384)var0).uwuclient$clickCount();
   }

   private static boolean manualConflict(class_310 var0) {
      if (!var0.field_1690.field_1886.method_1434()
         && clicks(var0.field_1690.field_1886) <= 0
         && clicks(var0.field_1690.field_1871) <= 0
         && clicks(var0.field_1690.field_1831) <= 0
         && clicks(var0.field_1690.field_1869) <= 0
         && clicks(var0.field_1690.field_1822) <= 0
         && clicks(var0.field_1690.field_1890) <= 0
         && clicks(var0.field_1690.field_1845) <= 0
         && clicks(var0.field_1690.field_1844) <= 0
         && clicks(var0.field_1690.field_26845) <= 0
         && clicks(var0.field_1690.field_60985) <= 0) {
         for (class_304 var4 : var0.field_1690.field_1852) {
            if (clicks(var4) > 0) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static boolean movementHeld(class_310 var0) {
      return var0.field_1690.field_1894.method_1434()
         || var0.field_1690.field_1881.method_1434()
         || var0.field_1690.field_1913.method_1434()
         || var0.field_1690.field_1849.method_1434()
         || var0.field_1690.field_1903.method_1434()
         || var0.field_1690.field_1832.method_1434()
         || var0.field_1690.field_1867.method_1434();
   }

   private static int pingTicks(class_310 var0) {
      class_640 var1 = var0.field_1724 == null ? null : var0.field_1724.field_3944.method_2871(var0.field_1724.method_5667());
      return var1 == null ? 0 : Math.min(20, var1.method_2959() / 50);
   }

   private static void select(class_746 var0, int var1) {
      if (var1 >= 0 && var0.method_31548().method_67532() != var1) {
         var0.method_31548().method_61496(var1);
      }

      if (var1 >= 0) {
         chosen = var1;
      }
   }

   private static void goHome(class_746 var0) {
      if (home >= 0 && chosen != home && var0.method_31548().method_67532() == chosen) {
         var0.method_31548().method_61496(home);
      }

      chosen = home;
   }

   private static class_243 crystalCentre(class_2338 var0) {
      return new class_243(var0.method_10263() + 0.5, var0.method_10264() + 1.0, var0.method_10260() + 0.5);
   }

   static boolean crystalBase(class_1937 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      return (var2.method_27852(class_2246.field_10540) || var2.method_27852(class_2246.field_9987)) && l.crystalRoom(var0, var1);
   }

   public static void dev(String var0) {
      if (var0.equals("state")) {
         class_310 var1 = class_310.method_1551();
         class_746 var2 = var1.field_1724;
         qo.LOGGER
            .info(
               "Crystal Assist state: holding {} kit {} home {} chosen {} pending {} {} sequence {} answered {} active {} aim {} totem {} target {}",
               new Object[]{
                  holding,
                  holdingKit,
                  home,
                  chosen,
                  pendingAction,
                  pending,
                  pendingSequence,
                  answered,
                  activeAnchor,
                  aimed,
                  var2 != null && totemAvailable(var2, module(), kit(var2) == v.z.ANCHORS),
                  var2 != null && var1.field_1687 != null ? target(var1.field_1687, var2) : null
               }
            );
      } else if (var0.startsWith("trace")) {
         devTrace = !var0.endsWith("false");
      } else if (var0.equals("log")) {
         qo.LOGGER
            .info(
               "Crystal Assist: placed {} broken {} charged {} detonated {} totems {} held back {} waited {} obsidian {} shields {} silent clicks {} hand swaps {} spare refills {} restocks {} weapons {} aim {}",
               new Object[]{
                  devPlaced,
                  devBroken,
                  devCharged,
                  devDetonated,
                  devTotems,
                  devHeldBack,
                  devWaited,
                  devObsidian,
                  devShields,
                  devSilent,
                  devSwaps,
                  devRefills,
                  devRestocks,
                  devWeapons,
                  aimed
               }
            );
      }
   }

   private static void trace(String var0, v.n var1, class_2338 var2, v.j var3) {
      if (devTrace) {
         qo.LOGGER
            .info(
               "Crystal Assist tick {}: {} {} at {} (you {} of {}, target {})",
               new Object[]{
                  tick,
                  var0,
                  var1,
                  var2.method_23854(),
                  var3 == null ? "-" : String.format(Locale.ROOT, "%.2f", var3.self),
                  var3 == null ? "-" : String.format(Locale.ROOT, "%.1f", var3.life),
                  var3 == null ? "-" : String.format(Locale.ROOT, "%.2f", var3.damage)
               }
            );
      }
   }

   static int devPlaced() {
      return devPlaced;
   }

   static int devBroken() {
      return devBroken;
   }

   static int devCharged() {
      return devCharged;
   }

   static int devDetonated() {
      return devDetonated;
   }

   static int devTotems() {
      return devTotems;
   }

   static int devHeldBack() {
      return devHeldBack;
   }

   static int devObsidian() {
      return devObsidian;
   }

   static int devShields() {
      return devShields;
   }

   static int devSilent() {
      return devSilent;
   }

   static int devSwaps() {
      return devSwaps;
   }

   static int devRefills() {
      return devRefills;
   }

   static int devRestocks() {
      return devRestocks;
   }

   static int devWeapons() {
      return devWeapons;
   }

   static int devSwapStage() {
      return swapStage;
   }

   static enum e {
      CRYSTAL,
      CRYSTAL_SPOT,
      ANCHOR,
      ANCHOR_SPOT;
   }

   public static final class j {
      private static final float FRIEND_HURT = 1.0F;
      final v.e kind;
      final class_2338 spot;
      final class_243 center;
      final float power;
      final class_1511 crystal;
      final int charge;
      float self;
      float life;
      boolean selfSafe = true;
      float friendHurt;
      boolean safe = true;
      class_1309 target;
      float damage;
      float targetLife;

      private j(v.e var1, class_2338 var2, class_243 var3, float var4, class_1511 var5, int var6) {
         this.kind = var1;
         this.spot = var2.method_10062();
         this.center = var3;
         this.power = var4;
         this.crystal = var5;
         this.charge = var6;
      }

      static v.j of(class_638 var0, class_746 var1, class_239 var2, v.z var3, b var4) {
         if (var2 instanceof class_3966 var5 && var5.method_17782() instanceof class_1511 var6 && !var6.method_31481()) {
            return crystal(var0, var1, var6, var4);
         } else if (var2 instanceof class_3965 var10 && var10.method_17783() == class_240.field_1332) {
            class_2338 var11 = var10.method_17777();
            class_2680 var12 = var0.method_8320(var11);
            v.j var8 = null;
            if (var12.method_27852(class_2246.field_23152)) {
               int var9 = (Integer)var12.method_11654(class_4969.field_23153);
               if ((var9 > 0 || var3 == v.z.ANCHORS) && v.anchorsExplode(var0, var11)) {
                  var8 = new v.j(v.e.ANCHOR, var11, var11.method_46558(), 5.0F, null, var9);
               }
            } else if (var3 == v.z.CRYSTALS) {
               if (v.crystalBase(var0, var11)) {
                  var8 = new v.j(v.e.CRYSTAL_SPOT, var11, v.crystalCentre(var11), 6.0F, null, 0);
               }
            } else if (var3 == v.z.ANCHORS
               && (
                  var1.method_6047().method_31574(class_1802.field_23141)
                     || v.holding && v.home >= 0 && var1.method_31548().method_5438(v.home).method_31574(class_1802.field_23141)
               )) {
               class_2338 var13 = var12.method_45474() ? var11 : var11.method_10093(var10.method_17780());
               if (v.anchorsExplode(var0, var13)
                  && var0.method_8320(var13).method_45474()
                  && var0.method_8628(class_2246.field_23152.method_9564(), var13, class_3726.method_16194())) {
                  var8 = new v.j(v.e.ANCHOR_SPOT, var13, var13.method_46558(), 5.0F, null, 0);
               }
            }

            if (var8 != null) {
               var8.work(var0, var1, var4, null);
            }

            return var8;
         } else {
            return null;
         }
      }

      static v.j crystal(class_638 var0, class_746 var1, class_1511 var2, b var3) {
         v.j var4 = new v.j(v.e.CRYSTAL, var2.method_24515().method_10074(), var2.method_73189(), 6.0F, var2, 0);
         var4.work(var0, var1, var3, null);
         return var4;
      }

      static v.j spot(class_638 var0, class_746 var1, class_2338 var2, b var3) {
         v.j var4 = new v.j(v.e.CRYSTAL_SPOT, var2, v.crystalCentre(var2), 6.0F, null, 0);
         var4.work(var0, var1, var3, null);
         return var4;
      }

      static v.j anchor(class_638 var0, class_746 var1, class_2338 var2, int var3, b var4) {
         v.j var5 = new v.j(v.e.ANCHOR, var2, var2.method_46558(), 5.0F, null, var3);
         var5.work(var0, var1, var4, null);
         return var5;
      }

      static v.j planned(class_638 var0, class_746 var1, v.e var2, class_2338 var3, class_243 var4, float var5, class_2338 var6, b var7) {
         v.j var8 = new v.j(var2, var3, var4, var5, null, 0);
         var8.work(var0, var1, var7, var6);
         return var8;
      }

      private void work(class_638 var1, class_746 var2, b var3, class_2338 var4) {
         class_2338 var5 = this.kind != v.e.ANCHOR && this.kind != v.e.ANCHOR_SPOT ? null : this.spot;
         this.self = w.damage(var1, var2, this.center, this.power, var5, var4);
         this.life = w.life(var2);
         this.selfSafe = v.totemAvailable(var2, var3, this.kind == v.e.ANCHOR || this.kind == v.e.ANCHOR_SPOT);
         double var6 = this.power * 2.0;
         class_238 var8 = new class_238(this.center, this.center).method_1014(var6);
         boolean var9 = var3.friends.enabled() && dev.uwuclient.ec.i.count() > 0;
         if (var9) {
            for (class_1309 var11 : var1.method_8390(class_1309.class, var8, var1x -> var1x != var2 && dev.uwuclient.ec.i.is(var1x))) {
               this.friendHurt = Math.max(this.friendHurt, w.damage(var1, var11, this.center, this.power, var5, var4));
            }
         }

         List<class_1309> var18 = var1.method_8390(class_1309.class, var8, var2x -> B2.m8(var2, var2x, true, false) && (!var9 || !dev.uwuclient.ec.i.is(var2x)));
         double var19 = Double.MAX_VALUE;

         for (class_1309 var14 : var18) {
            float var15 = w.damage(var1, var14, this.center, this.power, var5, var4);
            double var16 = var14.method_5707(this.center);
            if (var15 > this.damage + 0.01F || var15 > 0.0F && Math.abs(var15 - this.damage) <= 0.01F && var16 < var19) {
               this.target = var14;
               this.damage = var15;
               this.targetLife = w.life(var14);
               var19 = var16;
            }
         }

         this.safe = this.selfSafe && this.friendHurt <= 1.0F;
      }

      boolean lethal() {
         return this.target != null && this.damage >= this.targetLife;
      }

      boolean totem() {
         class_1309 var1 = this.target;
         return var1 != null && (var1.method_6047().method_57826(class_9334.field_54274) || var1.method_6079().method_57826(class_9334.field_54274));
      }
   }

   static enum n {
      PLACE,
      CHARGE,
      DETONATE,
      OBSIDIAN,
      ANCHOR,
      SHIELD;
   }

   record q(v.n action, class_2338 spot, class_243 point, int slot, v.j blast, boolean click) {
      q(v.n action, class_2338 spot, class_243 point, int slot, v.j blast, boolean click) {
         spot = spot.method_10062();
         this.action = action;
         this.spot = spot;
         this.point = point;
         this.slot = slot;
         this.blast = blast;
         this.click = click;
      }

      v.q waiting() {
         return new v.q(this.action, this.spot, this.point, this.slot, this.blast, false);
      }
   }

   static enum z {
      NONE,
      CRYSTALS,
      ANCHORS;
   }
}