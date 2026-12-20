package dev.uwuclient.of;

import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1454;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class t {
   private static final x.p PRESSURE = new x.p();
   private static final u MOTION = new u();
   private static final Map<class_2338, Integer> REJECTED = new HashMap<>();
   private static final Map<Integer, Integer> REJECTED_CRYSTALS = new HashMap<>();
   private static class_746 sessionPlayer;
   private static class_638 sessionLevel;
   private static class_1309 target;
   private static t.b action;
   private static t.n pending;
   private static class_243 waypoint;
   private static List<class_1511> crystals = List.of();
   private static List<class_243> threats = List.of();
   private static boolean running;
   private static boolean equipping;
   private static int tick;
   private static int lastAction = -1000;
   private static int lastExecuted = -1000;
   private static int pauseUntil;
   private static int answered = -1;
   private static int home = -1;
   private static int chosen = -1;
   private static int totemUntil;
   private static int targetSeen;
   private static int weaponSelectedTick = -1000;
   private static float lastLife;
   private static String status = "Idle";
   private static int placed;
   private static int broken;
   private static int covered;
   private static int equipped;

   private t() {
   }

   private static d module() {
      return y.CRYSTAL_AURA;
   }

   public static boolean active() {
      return running;
   }

   public static boolean controlling() {
      return running && module().enabled() && (equipping || target != null || action != null || pending != null || waypoint != null || !threats.isEmpty());
   }

   public static boolean controllingMovement() {
      return controlling() && (equipping || module().move.enabled());
   }

   public static String status() {
      return status;
   }

   public static void beforeTick(class_310 var0) {
      tick++;
      if (var0.field_1724 != sessionPlayer || var0.field_1687 != sessionLevel) {
         chosen = -1;
         home = -1;
         stop();
         sessionPlayer = var0.field_1724;
         sessionLevel = var0.field_1687;
         answered = -1;
         lastLife = var0.field_1724 == null ? 0.0F : w.life(var0.field_1724);
      }

      if (!module().enabled()) {
         if (running) {
            stop();
         }
      } else if (d.conflicts()) {
         module().setEnabled(false);
         status = "Another combat module took control";
      } else if (ready(var0) && tick >= pauseUntil) {
         class_746 var1 = var0.field_1724;
         running = true;
         if (home < 0 || var1.method_31548().method_67532() != chosen) {
            home = chosen = var1.method_31548().method_67532();
         }

         observe(var0);
         finishPending(var0);
         REJECTED.values().removeIf(var0x -> var0x <= tick);
         REJECTED_CRYSTALS.values().removeIf(var0x -> var0x <= tick);
         class_1309 var2 = target;
         target = chooseTarget(var0);
         t.b var3 = target == var2 ? action : null;
         class_243 var4 = waypoint;
         action = null;
         waypoint = null;
         equipping = module().totem.enabled() && !var1.method_6079().method_57826(class_9334.field_54274) && totemSlot(var1) >= 0;
         if (equipping) {
            status = "Equipping totem";
            var1.method_5728(false);
            MOTION.reset();
         } else if (target == null && threats.isEmpty() && pending == null) {
            status = "Looking for a target";
            MOTION.reset();
            restoreSlot();
         } else {
            if (module().move.enabled()) {
               var1.method_5728(false);
            }

            class_1309 var5 = target == null ? var1 : target;
            boolean var6 = var5.method_23318() < var1.method_23318() - 0.65;
            boolean var7 = !threats.isEmpty() || var6 && PRESSURE.recent(tick, 30) || w.life(var1) <= module().keep.get() * 2.0 + 2.0;
            boolean var8 = PRESSURE.quiet(tick, module().quiet.intValue()) && threats.isEmpty();
            if (!var1.method_24828() && var4 != null && module().move.enabled()) {
               if (threats.isEmpty() && !PRESSURE.recent(tick, 0)) {
                  waypoint = var4;
               }

               status = waypoint == null ? "Stopping for crystal pressure" : "Completing movement";
               if (waypoint != null) {
                  turn(var1, waypoint.method_1031(0.0, var1.method_5751(), 0.0));
               }
            } else {
               if (var7 && module().cover.enabled() && slot(var1, class_1802.field_8281) >= 0 && pending == null) {
                  List<class_243> var9 = threats.isEmpty() ? List.of(var5.method_73189().method_1031(0.0, 1.0, 0.0)) : threats;
                  class_2338 var10 = g.cover(var0, (class_1309)var5, var9);
                  class_3965 var11 = var10 != null && !REJECTED.containsKey(var10) ? support(var0, var10) : null;
                  if (var11 != null) {
                     action = new t.b(t.k.COVER, var10, var11.method_17784(), null, 1000.0);
                  }
               }

               if (action == null && pending == null && !var7 && target != null && target.field_6008 <= 9) {
                  action = offense(var0);
               }

               if (action == null && pending == null && var7 && target != null && target.field_6008 <= 9) {
                  action = bestBreak(var0);
               }

               if (pending == null && var3 != null && target != null && target.field_6008 <= 9 && (!var7 || var3.kind == t.k.BREAK || var3.kind == t.k.COVER)) {
                  t.b var12 = refresh(var0, var3);
                  if (var12 != null && x.retainAction(var12.score, action == null ? Double.NEGATIVE_INFINITY : action.score)) {
                     action = var12;
                  }
               }

               if (module().move.enabled() && action == null && pending == null) {
                  boolean var13 = module().holes.enabled() && var8;
                  if (var4 != null
                     && !PRESSURE.recent(tick, 0)
                     && (!MOTION.arrived() || var1.method_18798().method_37268() >= 6.25E-4)
                     && g.continueStep(var0, var4, (class_1309)var5, var7, var13)) {
                     waypoint = var4;
                  } else {
                     waypoint = g.step(var0, (class_1309)var5, var7, var13);
                  }
               }

               String var10000;
               if (action != null) {
                  switch (action.kind) {
                     case BREAK:
                        var10000 = "Breaking crystal";
                        break;
                     case CRYSTAL:
                        var10000 = "Placing crystal";
                        break;
                     case BASE:
                        var10000 = "Preparing obsidian";
                        break;
                     case COVER:
                        var10000 = "Building cover";
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               } else {
                  var10000 = pending != null
                     ? "Waiting for server"
                     : (
                        var7
                           ? (var8 ? "Seeking shelter" : "Avoiding crystal pressure")
                           : (waypoint != null ? "Approaching target" : "Waiting for a safe attack")
                     );
               }

               status = var10000;
               if (action != null) {
                  turn(var1, action.aim);
               } else if (waypoint != null && waypoint.method_1020(var1.method_73189()).method_37268() > 0.0169) {
                  turn(var1, waypoint.method_1031(0.0, var1.method_5751(), 0.0));
               } else {
                  MOTION.resetTurn();
               }
            }
         }
      } else {
         suspend();
      }
   }

   private static boolean ready(class_310 var0) {
      class_746 var1 = var0.field_1724;
      return var1 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && B2.m1(var0)
         && !var0.method_1493()
         && !d.conflicts()
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_68878()
         && !var1.method_5765()
         && !var1.method_6128()
         && !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1761.method_2923()
         && var1.field_7512 == var1.field_7498
         && var1.field_7498.method_34255().method_7960()
         && var0.method_1560() == var1
         && !B0.m41()
         && !B0.m40();
   }

   private static void observe(class_310 var0) {
      class_746 var1 = var0.field_1724;
      crystals = var0.field_1687.method_8390(class_1511.class, var1.method_5829().method_1014(12.0), var0x -> var0x.method_5805());
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (class_1511 var5 : crystals) {
         float var6 = w.damage(var0.field_1687, var1, var5.method_73189(), 6.0F, null);
         if (var6 >= 2.0F) {
            var3.add(var5.method_5628());
         }

         if (var6 > module().maxSelf.get() * 2.0 || !safe(var6, var1)) {
            var2.add(var5.method_73189());
         }
      }

      float var7 = w.life(var1);
      PRESSURE.observe(tick, var3, var7 < lastLife - 0.5F);
      lastLife = var7;
      threats = var2;
   }

   private static class_1309 chooseTarget(class_310 var0) {
      class_746 var1 = var0.field_1724;
      double var2 = module().range.get();
      List<class_1309> var4 = var0.field_1687
         .method_8390(
            class_1309.class,
            var1.method_5829().method_1014(var2),
            var4x -> B2.m8(var1, var4x, true, false)
               && !B2.m4(var4x, module().friends.enabled())
               && var1.method_5858(var4x) <= var2 * var2
               && B2.m29(var0, var1, var1.method_33571(), var4x.method_5829())
         );
      class_1309 var5 = var4.stream().min(Comparator.comparingDouble(var1x -> var1.method_5858(var1x) - (var1x == target ? 4.0 : 0.0))).orElse(null);
      if (var5 != null) {
         targetSeen = tick;
         return var5;
      } else {
         return target != null
               && tick - targetSeen <= 20
               && B2.m8(var1, target, true, false)
               && !B2.m4(target, module().friends.enabled())
               && var1.method_5858(target) <= var2 * var2
            ? target
            : null;
      }
   }

   private static t.b offense(class_310 var0) {
      t.b var1 = bestBreak(var0);
      class_746 var2 = var0.field_1724;
      if (var1 != null && var2.method_45325(class_5134.field_23721) <= 0.0) {
         return var1;
      } else if (slot(var2, class_1802.field_8301) < 0 && !var2.method_6079().method_31574(class_1802.field_8301)) {
         return var1;
      } else {
         ArrayList<class_2338> var3 = new ArrayList();
         class_2338 var4 = target.method_24515();

         for (int var5 = -3; var5 <= 3; var5++) {
            for (int var6 = -3; var6 <= 3; var6++) {
               for (int var7 = -2; var7 <= 0; var7++) {
                  class_2338 var8 = var4.method_10069(var5, var7, var6);
                  if (var8.method_19770(var2.method_33571()) <= class_3532.method_33723(var2.method_55754()) && loaded(var0, var8)) {
                     var3.add(var8);
                  }
               }
            }
         }

         var3.sort(Comparator.comparingDouble(var0x -> var0x.method_19770(target.method_73189())));
         int var14 = 0;

         for (class_2338 var16 : var3) {
            if (!REJECTED.containsKey(var16)) {
               class_2680 var17 = var0.field_1687.method_8320(var16);
               boolean var9 = var17.method_27852(class_2246.field_10540) || var17.method_27852(class_2246.field_9987);
               if ((var9 || var17.method_45474() && slot(var2, class_1802.field_8281) >= 0 && clearBlock(var0, var16)) && crystalSpace(var0, var16)) {
                  class_3965 var10 = var9 ? blockAim(var0, var16) : support(var0, var16);
                  if (var10 != null) {
                     if (++var14 <= 48) {
                        class_243 var11 = crystalCenter(var16);
                        double var12 = blastScore(var0, var11, var9 ? null : var16);
                        if (Double.isFinite(var12)) {
                           if (!var9) {
                              var12 -= 2.0;
                           }

                           if (var1 == null || var12 > var1.score) {
                              var1 = new t.b(var9 ? t.k.CRYSTAL : t.k.BASE, var16, var10.method_17784(), null, var12);
                           }
                        }
                     }
                  }
               }
            }
         }

         return var1;
      }
   }

   private static t.b bestBreak(class_310 var0) {
      if (!canBreak(var0)) {
         return null;
      } else {
         t.b var1 = null;

         for (class_1511 var3 : crystals) {
            if (!REJECTED_CRYSTALS.containsKey(var3.method_5628())) {
               class_243 var4 = entityAim(var0, var3);
               if (var4 != null) {
                  double var5 = blastScore(var0, var3.method_73189());
                  if (Double.isFinite(var5) && (var1 == null || var5 > var1.score)) {
                     var1 = new t.b(t.k.BREAK, var3.method_24515().method_10074(), var4, var3, var5 + 0.5);
                  }
               }
            }
         }

         return var1;
      }
   }

   private static boolean canBreak(class_310 var0) {
      if (var0.field_1724.method_45325(class_5134.field_23721) > 0.0) {
         return true;
      } else {
         int var1 = breakWeaponSlot(var0.field_1724);
         return var1 >= 0 && (var1 != var0.field_1724.method_31548().method_67532() || tick <= weaponSelectedTick + answerTicks(var0));
      }
   }

   private static double blastScore(class_310 var0, class_243 var1) {
      return blastScore(var0, var1, null);
   }

   private static double blastScore(class_310 var0, class_243 var1, class_2338 var2) {
      float var3 = w.damage(var0.field_1687, var0.field_1724, var1, 6.0F, null, var2);
      if (safe(var3, var0.field_1724) && target != null) {
         boolean var4 = module().friends.enabled();

         for (class_1309 var6 : var0.field_1687
            .method_8390(
               class_1309.class, new class_238(var1, var1).method_1014(12.0), var2x -> var2x != var0.field_1724 && B2.m9(var0.field_1724, var2x, var4)
            )) {
            if (w.damage(var0.field_1687, var6, var1, 6.0F, null, var2) > 1.0F) {
               return Double.NEGATIVE_INFINITY;
            }
         }

         float var8 = w.damage(var0.field_1687, target, var1, 6.0F, null, var2);
         double var9 = x.score(var8, var3, w.life(target), module().minDamage.get() * 2.0);
         return var9 > 0.0 ? var9 : Double.NEGATIVE_INFINITY;
      } else {
         return Double.NEGATIVE_INFINITY;
      }
   }

   private static t.b refresh(class_310 var0, t.b var1) {
      if (var1.kind == t.k.COVER) {
         return null;
      } else if (var1.kind == t.k.BREAK) {
         if (!canBreak(var0)) {
            return null;
         } else {
            class_1511 var7 = var1.crystal;
            if (var7 != null && var7.method_5805() && !var7.method_31481() && !REJECTED_CRYSTALS.containsKey(var7.method_5628())) {
               class_243 var8 = entityAim(var0, var7);
               double var9 = blastScore(var0, var7.method_73189());
               return var8 != null && Double.isFinite(var9) ? new t.b(t.k.BREAK, var1.pos, var8, var7, var9 + 0.5) : null;
            } else {
               return null;
            }
         }
      } else if (!REJECTED.containsKey(var1.pos)
         && loaded(var0, var1.pos)
         && crystalSpace(var0, var1.pos)
         && (slot(var0.field_1724, class_1802.field_8301) >= 0 || var0.field_1724.method_6079().method_31574(class_1802.field_8301))) {
         class_2680 var2 = var0.field_1687.method_8320(var1.pos);
         boolean var3 = var2.method_27852(class_2246.field_10540) || var2.method_27852(class_2246.field_9987);
         if (var3 || slot(var0.field_1724, class_1802.field_8281) >= 0 && clearBlock(var0, var1.pos)) {
            class_3965 var4 = var3 ? blockAim(var0, var1.pos) : support(var0, var1.pos);
            double var5 = blastScore(var0, crystalCenter(var1.pos), var3 ? null : var1.pos) - (var3 ? 0.0 : 2.0);
            return var4 != null && Double.isFinite(var5) ? new t.b(var3 ? t.k.CRYSTAL : t.k.BASE, var1.pos, var4.method_17784(), null, var5) : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean safe(double var0, class_746 var2) {
      return x.safe(var0, w.life(var2), module().maxSelf.get() * 2.0, module().keep.get() * 2.0);
   }

   public static void beforeKeys(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (running && var1 == sessionPlayer && ready(var0) && module().enabled() && lastExecuted != var1.field_6012) {
         if (!B2.m5(var1)
            && !var0.field_1690.field_1886.method_1434()
            && !var0.field_1690.field_1904.method_1434()
            && ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() <= 0
            && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() <= 0) {
            lastExecuted = var1.field_6012;
            if (equipping) {
               equipTotem(var0);
            } else if (action != null && pending == null && tick - lastAction >= module().delay.intValue() && !B2.m2(var1)) {
               t.b var2 = action;
               if (var2.kind == t.k.COVER
                  || target != null
                     && B2.m8(var1, target, true, false)
                     && !B2.m4(target, module().friends.enabled())
                     && !(var1.method_5858(target) > class_3532.method_33723(module().range.get()))) {
                  if (var2.kind == t.k.BREAK) {
                     if (var1.method_45325(class_5134.field_23721) <= 0.0) {
                        int var10 = breakWeaponSlot(var1);
                        if (var10 >= 0 && var10 != var1.method_31548().method_67532()) {
                           var1.method_31548().method_61496(var10);
                           chosen = var10;
                           weaponSelectedTick = tick;
                        }

                        return;
                     }

                     class_1511 var3 = var2.crystal;
                     if (var3 == null
                        || !var3.method_5805()
                        || !rayEntity(var0, var3)
                        || !B2.m6(var1, var3)
                        || !Double.isFinite(blastScore(var0, var3.method_73189()))
                        || target.field_6008 > 9) {
                        return;
                     }

                     var0.field_1761.method_2918(var1, var3);
                     var1.method_6104(class_1268.field_5808);
                     pending = new t.n(var2, -1, tick + answerTicks(var0));
                     broken++;
                  } else {
                     M1706 var11 = (M1706)var1;
                     if (Math.abs(class_3532.method_15393(var1.method_36454() - var11.uwuclient$yRotLast())) > 1.0E-4F
                        || Math.abs(var1.method_36455() - var11.uwuclient$xRotLast()) > 1.0E-4F) {
                        return;
                     }

                     class_3965 var4 = viewBlock(var0);
                     class_3965 var5 = sentViewBlock(var0);
                     if (var4 == null || var5 == null || !var4.method_17777().equals(var5.method_17777()) || var4.method_17780() != var5.method_17780()) {
                        return;
                     }

                     class_1792 var6 = var2.kind == t.k.CRYSTAL ? class_1802.field_8301 : class_1802.field_8281;
                     if (var2.kind == t.k.CRYSTAL) {
                        class_2680 var7 = var0.field_1687.method_8320(var2.pos);
                        if (!var5.method_17777().equals(var2.pos)
                           || !var7.method_27852(class_2246.field_10540) && !var7.method_27852(class_2246.field_9987)
                           || !crystalSpace(var0, var2.pos)
                           || !Double.isFinite(blastScore(var0, crystalCenter(var2.pos)))) {
                           return;
                        }
                     } else {
                        if (!var5.method_17777().method_10093(var5.method_17780()).equals(var2.pos)
                           || !clearBlock(var0, var2.pos)
                           || !inertSupport(var0, var5.method_17777())) {
                           return;
                        }

                        if (var2.kind == t.k.BASE && (!crystalSpace(var0, var2.pos) || !Double.isFinite(blastScore(var0, crystalCenter(var2.pos), var2.pos)))) {
                           return;
                        }
                     }

                     class_1268 var12 = var1.method_6079().method_31574(var6) ? class_1268.field_5810 : class_1268.field_5808;
                     if (var12 == class_1268.field_5808) {
                        int var8 = slot(var1, var6);
                        if (var8 < 0) {
                           return;
                        }

                        var1.method_31548().method_61496(var8);
                        chosen = var8;
                     }

                     if (var1.method_7357().method_7904(var1.method_5998(var12))) {
                        return;
                     }

                     class_1269 var13 = var0.field_1761.method_2896(var1, var12, var5);
                     int var9 = ((M1454)var0.field_1687).uwuclient$predictions().method_41942();
                     if (var13.method_23665()) {
                        pending = new t.n(var2, var9, tick + answerTicks(var0));
                        var1.method_6104(var12);
                        if (var2.kind == t.k.COVER) {
                           covered++;
                        } else {
                           placed++;
                        }
                     } else {
                        REJECTED.put(var2.pos, tick + answerTicks(var0));
                     }
                  }

                  lastAction = tick;
                  action = null;
               }
            }
         }
      }
   }

   private static void finishPending(class_310 var0) {
      if (pending != null) {
         t.b var1 = pending.action;
         if (var1.kind != t.k.BASE && var1.kind != t.k.COVER || answered >= pending.sequence) {
            boolean var2 = switch (var1.kind) {
               case BREAK -> var1.crystal == null || var1.crystal.method_31481();
               case CRYSTAL -> crystals.stream().anyMatch(var1x -> var1x.method_73189().method_1025(crystalCenter(var1.pos)) < 0.1);
               case BASE, COVER -> answered >= pending.sequence;
            };
            if (var2 || tick >= pending.until) {
               if (var1.kind == t.k.BREAK && !var2 && var1.crystal != null) {
                  REJECTED_CRYSTALS.put(var1.crystal.method_5628(), tick + answerTicks(var0));
               }

               boolean var3 = var1.kind == t.k.CRYSTAL && !var2
                  || (var1.kind == t.k.BASE || var1.kind == t.k.COVER) && !var0.field_1687.method_8320(var1.pos).method_27852(class_2246.field_10540);
               if (var3) {
                  REJECTED.put(var1.pos, tick + 40);
               }

               pending = null;
            }
         }
      }
   }

   public static void onAnswer(class_638 var0, int var1) {
      if (var0 == sessionLevel) {
         answered = Math.max(answered, var1);
      }
   }

   public static void corrected() {
      if (module().enabled()) {
         pauseUntil = tick + 10;
         suspend();
      }
   }

   public static class_10185 input(class_10185 var0) {
      class_310 var1 = class_310.method_1551();
      if (!controlling() || !ready(var1)) {
         return var0;
      } else if (!equipping && (!module().move.enabled() || waypoint != null && action == null)) {
         if (module().move.enabled() && waypoint != null) {
            class_746 var2 = var1.field_1724;
            class_243 var3 = var2.method_18798();
            u.p var4 = MOTION.move(
               tick,
               var2.method_23317(),
               var2.method_23318(),
               var2.method_23321(),
               var3.field_1352,
               var3.field_1351,
               var3.field_1350,
               var2.method_36454(),
               waypoint.field_1352,
               waypoint.field_1351,
               waypoint.field_1350,
               var2.method_24828(),
               var1.field_1687.method_8320(var2.method_23314()).method_26204().method_9499() * 0.91
            );
            return new class_10185(var4.forward(), false, false, false, var4.jump(), false, false);
         } else {
            MOTION.resetMovement();
            return var0;
         }
      } else {
         MOTION.resetMovement();
         return class_10185.field_54098;
      }
   }

   private static void turn(class_746 var0, class_243 var1) {
      class_243 var2 = var1.method_1020(var0.method_33571());
      float var3 = (float)Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0F;
      float var4 = (float)(-Math.toDegrees(Math.atan2(var2.field_1351, Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350))));
      u.q var5 = MOTION.turn(
         var0.method_36454(),
         var0.method_36455(),
         var3,
         var4,
         module().turnSpeed.floatValue(),
         (Double)class_310.method_1551().field_1690.method_42495().method_41753()
      );
      var0.method_36456(var5.yaw());
      var0.method_36457(var5.pitch());
   }

   private static boolean loaded(class_310 var0, class_2338 var1) {
      return var0.field_1687.method_22340(var1) && !var0.field_1687.method_31606(var1) && var0.field_1687.method_8621().method_11952(var1);
   }

   private static boolean clearBlock(class_310 var0, class_2338 var1) {
      return loaded(var0, var1)
         && var0.field_1687.method_8320(var1).method_45474()
         && var0.field_1687.method_8316(var1).method_15769()
         && var0.field_1687.method_8628(class_2246.field_10540.method_9564(), var1, class_3726.method_67715(var0.field_1724));
   }

   private static boolean crystalSpace(class_310 var0, class_2338 var1) {
      class_2338 var2 = var1.method_10084();
      return loaded(var0, var2.method_10084())
         && var0.field_1687.method_22347(var2)
         && var0.field_1687
            .method_8335(
               null,
               new class_238(
                  var2.method_10263(), var2.method_10264(), var2.method_10260(), var2.method_10263() + 1, var2.method_10264() + 2, var2.method_10260() + 1
               )
            )
            .isEmpty();
   }

   private static class_243 crystalCenter(class_2338 var0) {
      return new class_243(var0.method_10263() + 0.5, var0.method_10264() + 1, var0.method_10260() + 0.5);
   }

   private static boolean inertSupport(class_310 var0, class_2338 var1) {
      if (!loaded(var0, var1)) {
         return false;
      } else {
         class_2680 var2 = var0.field_1687.method_8320(var1);
         return var2.method_26234(var0.field_1687, var1)
            && !var2.method_31709()
            && !var2.method_27852(class_2246.field_23152)
            && !var2.method_27852(class_2246.field_9980)
            && !var2.method_27852(class_2246.field_16336)
            && !var2.method_27852(class_2246.field_16329)
            && !var2.method_27852(class_2246.field_10083)
            && !var2.method_27852(class_2246.field_10179);
      }
   }

   private static class_3965 support(class_310 var0, class_2338 var1) {
      if (!clearBlock(var0, var1)) {
         return null;
      } else {
         class_3965 var2 = null;

         for (class_2350 var6 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_2338 var7 = var1.method_10093(var6);
            if (inertSupport(var0, var7)) {
               class_2350 var8 = var6.method_10153();
               class_243 var9 = var7.method_46558().method_1031(var8.method_10148() * 0.499, var8.method_10164() * 0.499, var8.method_10165() * 0.499);
               class_3965 var10 = clip(var0, var9);
               if (var10.method_17783() == class_240.field_1332
                  && var10.method_17777().equals(var7)
                  && var10.method_17780() == var8
                  && inBlockReach(var0, var10)
                  && (
                     var2 == null
                        || var10.method_17784().method_1025(var0.field_1724.method_33571()) < var2.method_17784().method_1025(var0.field_1724.method_33571())
                  )) {
                  var2 = var10;
               }
            }
         }

         return var2;
      }
   }

   private static class_3965 blockAim(class_310 var0, class_2338 var1) {
      for (class_2350 var5 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         class_243 var6 = var1.method_46558().method_1031(var5.method_10148() * 0.499, var5.method_10164() * 0.499, var5.method_10165() * 0.499);
         class_3965 var7 = clip(var0, var6);
         if (var7.method_17783() == class_240.field_1332 && var7.method_17777().equals(var1) && inBlockReach(var0, var7)) {
            return var7;
         }
      }

      return null;
   }

   private static class_3965 clip(class_310 var0, class_243 var1) {
      return var0.field_1687.method_17742(new class_3959(var0.field_1724.method_33571(), var1, class_3960.field_17559, class_242.field_1348, var0.field_1724));
   }

   private static boolean inBlockReach(class_310 var0, class_3965 var1) {
      return var0.field_1724.method_33571().method_1025(var1.method_17784()) <= class_3532.method_33723(var0.field_1724.method_55754() - 0.05);
   }

   private static class_3965 viewBlock(class_310 var0) {
      class_243 var1 = var0.field_1724.method_33571();
      class_3965 var2 = clip(var0, var1.method_1019(var0.field_1724.method_5828(1.0F).method_1021(var0.field_1724.method_55754() - 0.05)));
      if (var2.method_17783() == class_240.field_1332 && inBlockReach(var0, var2)) {
         return obstructingEntity(var0, var1, var2.method_17784(), null) ? null : var2;
      } else {
         return null;
      }
   }

   private static class_3965 sentViewBlock(class_310 var0) {
      class_746 var1 = var0.field_1724;
      M1706 var2 = (M1706)var1;
      class_243 var3 = new class_243(var2.uwuclient$xLast(), var2.uwuclient$yLast() + var1.method_5751(), var2.uwuclient$zLast());
      class_243 var4 = var3.method_1019(class_243.method_1030(var2.uwuclient$xRotLast(), var2.uwuclient$yRotLast()).method_1021(var1.method_55754() - 0.05));
      class_3965 var5 = var0.field_1687.method_17742(new class_3959(var3, var4, class_3960.field_17559, class_242.field_1348, var1));
      return var5.method_17783() == class_240.field_1332 && inBlockReach(var0, var5) && !obstructingEntity(var0, var3, var5.method_17784(), null) ? var5 : null;
   }

   private static class_243 entityAim(class_310 var0, class_1511 var1) {
      class_238 var2 = var1.method_5829();
      if (!var0.field_1724.method_76729(var2, 0.0)) {
         return null;
      } else {
         for (double var6 : new double[]{0.2, 0.5, 0.8}) {
            class_243 var8 = new class_243(var1.method_23317(), var2.field_1322 + var2.method_17940() * var6, var1.method_23321());
            class_243 var9 = var0.field_1724.method_33571();
            class_243 var10 = var2.method_992(var9, var8).orElse(var8);
            if (!(var9.method_1025(var10) > class_3532.method_33723(var0.field_1724.method_55755() - 0.05))) {
               class_3965 var11 = clip(var0, var10);
               if (var11.method_17783() == class_240.field_1333 && !obstructingEntity(var0, var9, var10, var1)) {
                  return var8;
               }
            }
         }

         return null;
      }
   }

   private static boolean rayEntity(class_310 var0, class_1511 var1) {
      if (!var0.field_1724.method_76729(var1.method_5829(), 0.0)) {
         return false;
      } else {
         class_243 var2 = var0.field_1724.method_33571();
         class_243 var3 = var2.method_1019(var0.field_1724.method_5828(1.0F).method_1021(var0.field_1724.method_55755() - 0.05));
         class_243 var4 = (class_243)var1.method_5829().method_992(var2, var3).orElse(null);
         return var4 != null && clip(var0, var4).method_17783() == class_240.field_1333 && !obstructingEntity(var0, var2, var4, var1);
      }
   }

   private static boolean obstructingEntity(class_310 var0, class_243 var1, class_243 var2, class_1297 var3) {
      for (class_1297 var5 : var0.field_1687
         .method_8333(var0.field_1724, new class_238(var1, var2).method_1014(1.0), var1x -> var1x != var3 && var1x.method_5863() && !var1x.method_7325())) {
         class_238 var6 = var5.method_5829().method_1014(var5.method_5871());
         if (var6.method_1006(var1) || var6.method_992(var1, var2).isPresent()) {
            return true;
         }
      }

      return false;
   }

   private static int slot(class_746 var0, class_1792 var1) {
      if (var0.method_6047().method_31574(var1)) {
         return var0.method_31548().method_67532();
      } else {
         for (int var2 = 0; var2 < class_1661.method_7368(); var2++) {
            if (var0.method_31548().method_5438(var2).method_31574(var1)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private static int breakWeaponSlot(class_746 var0) {
      int var1 = -1;
      double var2 = Double.NEGATIVE_INFINITY;

      for (int var4 = 0; var4 < class_1661.method_7368(); var4++) {
         class_1799 var5 = var0.method_31548().method_5438(var4);
         if (B2.m28(var5)) {
            double var6 = ((class_9285)var5.method_58695(class_9334.field_49636, class_9285.field_49326))
               .method_57481(class_5134.field_23721, 1.0, class_1304.field_6173);
            if (Double.isFinite(var6) && var6 > var2) {
               var1 = var4;
               var2 = var6;
            }
         }
      }

      return var1;
   }

   private static int totemSlot(class_746 var0) {
      for (int var1 = 0; var1 < 36; var1++) {
         if (var0.method_31548().method_5438(var1).method_57826(class_9334.field_54274)) {
            return var1;
         }
      }

      return -1;
   }

   private static void equipTotem(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (tick >= totemUntil && B2.m21(var0, var1) && !B2.m2(var1)) {
         class_243 var2 = var1.method_18798();
         if (x.stationary(var1.method_24828(), var2.field_1352, var2.field_1351, var2.field_1350)) {
            int var3 = totemSlot(var1);
            if (var3 >= 0 && !var1.method_6079().method_57826(class_9334.field_54274)) {
               var0.field_1761.method_2906(var1.field_7498.field_7763, var3 < 9 ? 36 + var3 : var3, 40, class_1713.field_7791, var1);
               B2.m22(var1);
               totemUntil = tick + answerTicks(var0);
               equipped++;
            }
         }
      }
   }

   private static int answerTicks(class_310 var0) {
      class_640 var1 = var0.field_1724.field_3944.method_2871(var0.field_1724.method_5667());
      return 10 + (var1 == null ? 0 : Math.min(30, Math.max(0, var1.method_2959()) / 50));
   }

   private static void restoreSlot() {
      if (sessionPlayer != null
         && class_310.method_1551().field_1724 == sessionPlayer
         && home >= 0
         && chosen >= 0
         && sessionPlayer.method_31548().method_67532() == chosen) {
         sessionPlayer.method_31548().method_61496(home);
      }

      chosen = -1;
      home = -1;
   }

   private static void suspend() {
      if (running) {
         PRESSURE.reset();
      }

      running = false;
      action = null;
      waypoint = null;
      equipping = false;
      MOTION.reset();
      status = "Paused";
      restoreSlot();
   }

   public static void stop() {
      suspend();
      target = null;
      class_310 var0 = class_310.method_1551();
      if (pending == null
         || pending.action.kind == t.k.BREAK
         || pending.action.kind == t.k.CRYSTAL
         || var0.field_1687 != sessionLevel
         || var0.field_1724 != sessionPlayer) {
         pending = null;
      }

      crystals = List.of();
      threats = List.of();
      PRESSURE.reset();
      REJECTED.clear();
      REJECTED_CRYSTALS.clear();
      lastExecuted = -1000;
      lastAction = -1000;
      weaponSelectedTick = -1000;
      pauseUntil = 0;
      totemUntil = 0;
      status = "Idle";
   }

   public static String diagnostics() {
      return "status=" + status + ", placed=" + placed + ", broken=" + broken + ", cover=" + covered + ", totems=" + equipped;
   }

   private record b(t.k kind, class_2338 pos, class_243 aim, class_1511 crystal, double score) {
   }

   private static enum k {
      BREAK,
      CRYSTAL,
      BASE,
      COVER;
   }

   private record n(t.b action, int sequence, int until) {
   }
}